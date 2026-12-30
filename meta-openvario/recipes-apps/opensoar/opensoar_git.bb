# Copyright (C) 2014 Unknow User <unknow@user.org>
# Released under the MIT license (see COPYING.MIT for the terms)

PR="r27.8"

# The version is set in VERSION.inc in the repository root, not by the
# name of this file, so a new OpenSoar test build changes SRCREV here
# and OPENSOAR_VERSION there, and nothing has to be renamed.
require VERSION.inc
PV = "${OPENSOAR_VERSION}"

# This branch (work-ov27) builds the 7.47 line of OpenSoar, work27,
# which is based on the released XCSoar 7.47 and heads for 7.47.27.
# Each test version is a single commit on top of work27 that is kept as
# a tag, and the next test version is built without it, so the SRCREV
# of a test build leaves the branch later.  nobranch=1 lets the fetcher
# take it from the tag then, which the full clone also fetches.  The
# 7.46 line is built by work-ov26, the development line (work) by
# work-ov.
SRC_URI = "git://github.com/OpenSoaring/OpenSoar.git;protocol=https;branch=work27;nobranch=1 " 
# OpenSoar 7.47.27.t04 (the state of 7.46.26 on the development line):
# SRCREV = "aeeb8a91ae00436e83d1d334aa65715287bc83eb"
# OpenSoar 7.47.27.t05 (the same state as a new test version):
# SRCREV = "a2eb6796cfd6d52b348ddfcbabaa21a2603ee4e0"
# OpenSoar 7.47.27.t08 (on XCSoar master of 2026-11-11, tag
# v7.47.27.t08):
# SRCREV = "2c9141d273091ade96c4d2bf9a5b0748e8a921ac"
# OpenSoar 7.47.27.t09 (tag v7.47.27.t09):
# SRCREV = "d143b07e4ea217f70dea5c966d5291288398404c"
# OpenSoar 7.47.27.t10 (the AR62xx frequency command and the
# configuration group "OpenVario"):
# SRCREV = "c6f6c9d4db7dbb4555cf97d0f7ad074c59f962e6"
# the same test version with the service switches as check boxes
# named after their daemons (sensord, variod); this commit was
# replaced when the stack moved onto XCSoar 7.47 and is only kept in
# the backups of the delivery opensoar-v550:
# SRCREV = "cfcfe55bd0614f39e408095f43efb37b7511e4a9"
# OpenSoar 7.47.27.t11 (the stack on the tag v7.47 of XCSoar, the
# replay on XCSoar's seek engine):
# SRCREV = "b44da7feec751f73f8acccffac15dd2c21767405"
# the same test version with the Android build fixed (ic_launcher.xml
# was cut off behind a one-line comment); the image itself is the same:
# SRCREV = "476ece46b06f929363833e63fdf9df67368baf3d"
# OpenSoar 7.47.27.t12, the same program with the Android
# resources built afresh on a complete run of MakeAll.sh:
# SRCREV = "5dbba58ec66728af4654fabbd976bd9f09a74cad"
# the same test version with the CMake source lists of XCSoar 7.47:
# SRCREV = "cbbac97bb7fe454f5e77e70baac5f2f5c3464efc"
# the same test version with the news of 7.47.27:
# SRCREV = "c7e0d29ca42851a011ce95ff7d48a2406442db6b"
# the same test version with the progress bar text of 7.46.26.2 and
# the add-on list of 7.47.27:
# SRCREV = "6d4d55f701a5b8626f6a7b198adfe51d0f9badc5"
# the same test version with the gesture icons of the CMake build,
# one ParseComPortNumber() and Compile-CMakeProject.cmd:
# SRCREV = "e299c20d68c3101c24018cb8c4026ca2d2e48494"
# the same test version with the AR62xx send fix of MomoRC:
# SRCREV = "3e08f513f2d9ab40c628b50f0f2ef3b1cdb138ae"
# the same test version reporting the host system to SteFly devices:
# SRCREV = "459cfa0e702b5a3b2efc762c8fe88703709aef1a"
# the same test version, buildable for Android again:
# SRCREV = "839c81ebded2f74ab8218a6773fe9a54c1f60b09"
# the same test version reopening a silent SteFly device:
# SRCREV = "c1a9cf535bc4768e696b336aef2175bfb4f91585"
# the same test version reopening a silent SteFly device after 20 s:
# SRCREV = "26c295e61714d53e096260bb15c6fbc3e8c5d9bb"
# the same test version reopening a USB serial port at once when its
# reads fail (Android only, so the image itself does not change):
# SRCREV = "53a8f619a854f84433bd898121c626fb92f6c939"
# the same test version reading the Windows port names as UTF-8
# (Windows only, so the image itself does not change):
# SRCREV = "60d093ca6bf9d3db194b87883014c4bb1c6c5ece"
# the same test version continuing a flight after a restart with its
# takeoff and its IGC file:
SRCREV = "345137c2e4af5ad493979f6a1b95cf7c8852ae35"


# The 7.46 sources use boost 1.92 (build/libboost.mk); the hash is the
# one that file checks the tarball against.
BOOST_VERSION = "1.92.0"
BOOST_SHA256HASH = "5c1d40cb8e19adbf740a4ec2da35b3e58f3f5804b1dce44deb53df72193cbc6c"
                    
require opensoar.inc

