"""Running bitbake for one or more machines."""

from __future__ import annotations

from . import hostcheck, proc
from .config import Config

RECOVERY_TARGETS = ["openvario-recovery-initramfs", "openvario-recovery-image"]


def targets_for(cfg: Config) -> list[str]:
    """The recipes to build, in the order they depend on each other.

    The recovery initramfs has to exist before the recovery image can pack it,
    and the OpenVario image comes last because it is the longest job; a failure
    in one of the small ones should surface before an hour of compiling.
    """
    targets = []
    if cfg.build_recovery:
        targets.extend(RECOVERY_TARGETS)
    targets.append(cfg.image)
    return targets


def clean_recipes(cfg: Config, machine: str) -> None:
    """Throw away the sstate of the recipes in cfg.clean, once per machine.

    bitbake reuses a recipe from the sstate cache whenever its signature is
    unchanged, and the signature does not see everything: a kernel that moved
    to another branch, a program whose DEPENDS gained a library, a patch
    added to SRC_URI all change the signature, but a stale tmp/work from a
    previous run of the same recipe can still get in the way, and a recipe
    whose fetch or configure went wrong keeps its half-finished state.
    cleansstate removes the recipe's work directory and its sstate entries,
    so the next build starts it from the fetch.  It is a per-machine
    operation because the work directories are per machine.
    """
    if not cfg.clean:
        return
    recipes = " ".join(cfg.clean)
    proc.say(f"--- cleansstate {recipes} ({machine}) ---")
    proc.run_in_bitbake_env(f"bitbake -c cleansstate {recipes}", cfg.repo,
                            dry_run=cfg.dry_run,
                            env_vars={"MACHINE": machine}, cfg=cfg)


def build_machine(cfg: Config, machine: str) -> None:
    proc.headline(f"Building for MACHINE={machine}")
    clean_recipes(cfg, machine)
    for target in targets_for(cfg):
        proc.say(f"--- {target} ({machine}) ---")
        proc.run_in_bitbake_env(f"bitbake {target}", cfg.repo,
                                dry_run=cfg.dry_run,
                                env_vars={"MACHINE": machine}, cfg=cfg)


def run(cfg: Config, *, host_check: bool = True) -> None:
    if not cfg.machines:
        proc.die("no machines selected; set OV_MACHINES or pass --machines")
    # A container brings its own userspace, so the host does not have to match.
    if host_check and not cfg.container:
        hostcheck.run(cfg, fatal=not cfg.dry_run)
    for machine in cfg.machines:
        conf = cfg.repo / "meta-openvario" / "conf" / "machine" / f"{machine}.conf"
        if not cfg.dry_run and not conf.is_file():
            proc.die(f"unknown machine {machine}: {conf} does not exist")
    for machine in cfg.machines:
        build_machine(cfg, machine)
