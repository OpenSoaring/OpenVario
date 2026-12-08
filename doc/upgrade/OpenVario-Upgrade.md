# Upgrading the OpenVario firmware

This manual describes how a new firmware image (the SD card image built
from this repository) gets onto an OpenVario, and which of the four ways
to do it applies to your device. It belongs to the image itself and is
kept next to the recipes so that it changes together with them; the
release pages link to it.

The short version: an OpenVario that runs firmware 3.24 or later, which
comes with OpenSoar 7.44.24 or later, and has an internet connection
updates itself from inside OpenSoar in a few taps, keeps all data, and
needs neither a PC nor a USB stick. Everything else in this document is
for devices that are not there yet.

## What a firmware image is, and what an upgrade keeps

The SD card of an OpenVario has three partitions. Partition 1 holds the
boot loader and the kernel, partition 2 the Linux system with XCSoar and
OpenSoar, and partition 3, the data partition, holds everything you
produce or configure: flight logs, maps, profiles, waypoints, the
OpenSoar and XCSoar data folders, downloaded firmware images and the
saved system state. A firmware image (`OV-<version>-CB2-<display>.img.gz`)
contains partitions 1 and 2 only. An upgrade writes those two and leaves
partition 3 alone, so your data survives. The system settings that live
on partitions 1 and 2 are saved before the write and restored afterwards:
display rotation and brightness, the program that starts after boot
(OpenSoar or XCSoar), SSH on or off, the Wi-Fi configuration, the touch
screen calibration and the sensord and variod configuration.

Firmware built before the data partition existed (OpenVario images from
2019 and earlier, such as 17119 or 20xxx, and images from the upstream
Openvario/meta-openvario repository) keeps its data on partition 2. On
such a device the first upgrade to this firmware creates the data
partition and moves the data there; see way 2.

## Which image is the right one

The image has to match the display of your OpenVario. The name of the
image carries the display type; the same name appears in OpenSoar under
Config > System > OpenVario in the field "Firmware", and in the shell
menu under "System info".

| Display            | Image name part | Old machine name        |
|--------------------|-----------------|-------------------------|
| 7" CH070           | CH70            | openvario-7-CH070       |
| 7" PQ070           | PQ70            | openvario-7-PQ070       |
| 5.7" LVDS          | CH57            | openvario-57-lvds       |
| 4.3" RGB           | AM43            | openvario-43-rgb        |
| 7" CH070, DS2 board| CH70s           | openvario-7-CH070-DS2   |
| 7" AM070, DS2 board| AM70s           | openvario-7-AM070-DS2   |
| 5.7" LVDS, DS2 board | CH57s         | openvario-57-lvds-DS2   |
| HDMI               | HDMI            | -                       |

"DS2" is the adapter board by Daniel Smolka. Upgrading to the image of
another display type is possible but not supported; expect to redo the
touch calibration and the display settings afterwards.

## Way 4: update from inside OpenSoar, over the internet

This is the normal way from now on. It needs firmware 3.24 or later,
which comes with OpenSoar 7.44.24 or later, and a network connection:
Wi-Fi to a hotspot (a phone will do) or an Ethernet cable. The download
is about 70 MB.

1. In OpenSoar open the configuration (Config > System > OpenVario). The
   field "Firmware" shows the image your device is running. Tap it.
2. The dialog "Upgrade firmware" lists the images already on the device
   and on a USB stick, if one is plugged in. Tap "Download".
3. The next list shows the images available in the OpenSoar repository.
   Only the images for your display are shown; "Show all" lists the
   others as well. Pick the version you want and tap "Download".
4. When the download has finished, OpenSoar asks "Upgrade the firmware
   to <image>?" in a message box titled "Upgrade firmware". Confirm with
   "OK" and the upgrade starts at once. "Cancel" leads back to the list
   of images on the device; the downloaded image is in it and can be
   started later with "Select".
5. OpenSoar closes and the upgrade script takes over the screen. It
   saves the system settings, writes partitions 1 and 2, restores the
   settings and reboots. Timers run through the confirmations on their
   own, so the device can be left alone. After the reboot OpenSoar
   starts with the new firmware, with your data and settings in place.

Downloaded images stay in `data/download` on the data partition and can
be deleted from the same list ("Delete") when they are no longer
needed. The repository the device reads is set in the OpenSoar file
manager settings; the images and the repository file are published with
every release.

## Way 3: update from inside OpenSoar, image from a USB stick

For firmware from about 3.2.20 (end of 2023) on with OpenSoar 7.43 or
later, without a network connection.

1. Download the image for your display (`OV-<version>-CB2-<display>.img.gz`)
   from the release page on a PC.
2. Copy it onto a USB stick into the folder `openvario/images/`. The
   stick may hold other files; it does not have to be empty.
3. Plug the stick into the OpenVario, directly and not through a hub,
   and with no other stick plugged in.
4. In OpenSoar open Config > System > OpenVario (on 7.43: Config >
   OpenVario > System) and tap "Upgrade firmware" (on 7.44 and later
   the field "Firmware").
5. Select the image from the stick and confirm. The rest is the same as
   in way 4.

Instead of the stick the image can also be placed in `data/images` on
the data partition, for example by SFTP from a PC; the dialog lists
that folder as well.

## Way 2: update from the shell with a prepared USB stick

For devices that cannot do the above: firmware older than 3.2.20,
firmware built from the upstream Openvario repository, devices that
start XCSoar instead of OpenSoar, or a device whose OpenSoar does not
start any more. This way also works on every newer firmware, so it is
the fallback whenever something else fails.

1. Download the upgrade package for your display,
   `Upgrade-OV-<display>-v<version>.zip`, from the release page.
2. Unpack it into the root of a USB stick. The stick then holds
   `fw-upgrade.sh`, and a folder `openvario` with
   `update-system-config.sh`, `images/<image>.img.gz` and
   `images/<display>/` with the recovery files. Other files on the stick
   do not matter.
3. Plug the stick into the OpenVario (directly, no hub, no second
   stick).
4. Get to the Linux shell: in the OpenVario menu choose "Exit to shell",
   or log in through SSH if it is enabled. On very old firmware the
   stick may have to be mounted by hand first:
   `mount /dev/sda1 /usb`.
5. Start the upgrade script from the stick:

       sudo /usb/usbstick/fw-upgrade.sh

   (on old firmware that mounts the stick under `/usb`, the path is
   `/usb/fw-upgrade.sh`; on firmware that runs as root, `sudo` is not
   needed and does no harm).
6. Select the image and let the script run. It saves the settings it can
   find, writes the firmware, creates the data partition if the SD card
   has none yet and moves the XCSoar and OpenSoar data folders there,
   restores the settings and reboots. Let the timers run.

On firmware that already has a data partition this way keeps the data
exactly like ways 3 and 4. On firmware without one, the data move has
worked in all tested cases, but the device is in an unknown state before
the script runs, so copy the XCSoar or OpenSoar data folder to the PC
first if it matters to you. The old firmware names (17119, 20xxx) and the
old machine names in the table above refer to the same hardware; the
image name is what has to match.

## Way 1: write a new SD card

The original procedure, still needed for a new device, a new SD card, or
a card whose partitions are broken. It writes the whole card and keeps
nothing, so on a device in use the data have to be saved first.

1. If the device holds data: save the XCSoar or OpenSoar data folder,
   and anything else you want, to a PC, by SFTP or by copying to a USB
   stick from the shell menu.
2. Download the image for your display (`OV-<version>-CB2-<display>.img.gz`)
   from the release page.
3. Write it to the SD card with an image writer such as balenaEtcher or
   Raspberry Pi Imager (both accept the `.img.gz` directly), or on Linux
   with `zcat OV-....img.gz | sudo dd of=/dev/sdX bs=4M status=progress`
   where `/dev/sdX` is the card, not a partition of it.
4. Put the card into the OpenVario and start it. On the first boot the
   data partition is created to the size of the card; this takes a
   moment.
5. Copy the saved data back into the data folder, then check the
   display rotation and brightness, the start program and the touch
   calibration in Config > System > OpenVario.

A second card for the new image, keeping the old one as it is, makes it
easy to go back.

## If something goes wrong

The upgrade writes partitions 1 and 2 only, so the data partition is not
at risk in ways 2 to 4. If the device does not boot after an upgrade,
way 2 from a USB stick with a known good image brings it back; if the
card itself is damaged, way 1 does. The upgrade script logs to
`start-debug-1.log` in the home directory, which is the first thing to
look at when asking for help.

A device without a data partition that has been upgraded by way 2 and
shows an empty data folder afterwards has the old data still on the old
partition 2 image on the stick or PC; nothing is deleted by the move.

Planned: a device that updates by way 4 will offer a newer image at
start-up when one is available in the repository.
