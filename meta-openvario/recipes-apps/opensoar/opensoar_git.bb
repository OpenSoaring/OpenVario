# Copyright (C) 2014 Unknow User <unknow@user.org>
# Released under the MIT license (see COPYING.MIT for the terms)

PR="r28.2"

# The version is set in VERSION.inc in the repository root, not by the
# name of this file, so a new OpenSoar test build changes SRCREV here
# and OPENSOAR_VERSION there, and nothing has to be renamed.
require VERSION.inc
PV = "${OPENSOAR_VERSION}"

# This branch (work-ov) builds the development line of OpenSoar, work,
# which heads for 7.48.28.  Each test version is a single commit on top
# of work that is kept as a tag, and the next test version is built
# without it, so the SRCREV of a test build leaves the branch later.
# nobranch=1 lets the fetcher take it from the tag then, which the full
# clone also fetches.  The 7.47 line (work27) is built by work-ov27, the
# 7.46 line by work-ov26; the SRCREVs of 7.47.27 below are kept from the
# time this branch still built it.
SRC_URI = "git://github.com/OpenSoaring/OpenSoar.git;protocol=https;branch=work;nobranch=1 " 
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
# OpenSoar 7.48.28.t01 (the same stack as 7.47.27.t11, on the tag v7.47
# of XCSoar):
# SRCREV = "9439663bfb65551e7c857e55d9c2cd1faf22a210"
# the same test version with the Android build fixed (ic_launcher.xml
# was cut off behind a one-line comment); the image itself is the same:
# SRCREV = "be7460132dcf23fff87d57b4e2af8be06debcf93"
# OpenSoar 7.48.28.t02, the same program with the Android
# resources built afresh on a complete run of MakeAll.sh:
# SRCREV = "c7544e79bcd002b1e9f45501685fcba99c8ccd44"
# the same test version with the CMake source lists of XCSoar 7.47:
# SRCREV = "4f9dc84c442cba424129a3792be67ede99b74119"
# the same test version with the news of 7.47.27:
# SRCREV = "3c99c7a56129d90d882f279e82a0529952416b92"
# the same test version, now on XCSoar master instead of the tag v7.47:
# SRCREV = "826950b2bf8b5c3fd5ef25a3a8fb4c8af1d0c3b9"
# the same test version with the gesture icons of the CMake build,
# one ParseComPortNumber() and Compile-CMakeProject.cmd:
# SRCREV = "60108c01d28596cbaebadaf8fde9e15f29431431"
# the same test version with the AR62xx send fix of MomoRC:
# SRCREV = "8743587ab1be14aec3e878d1a4cbd792af1e1079"
# the same test version reporting the host system to SteFly devices:
# SRCREV = "4da9901941483c40cbeb54737a400cac9ccea34f"
# the same test version, buildable for Android again:
# SRCREV = "3718e15d4338e3512677b065105a26412d6204f7"
# the same test version reopening a silent SteFly device:
# SRCREV = "9e49c12d0252c0525830918655c7025070dee824"
# the same test version reopening a silent SteFly device after 20 s:
# SRCREV = "be0ba1a4a985cc23c75fc6f0cc73b08d416feb26"
# the same test version reopening a USB serial port at once when its
# reads fail (Android only, so the image itself does not change):
# SRCREV = "b6915daf955d8406dd6f5400ef780b36be3d57aa"
# the same test version reading the Windows port names as UTF-8
# (Windows only, so the image itself does not change):
# SRCREV = "32ec473c7898d12ca79ad89b369bec4713dff74a"
# the same test version continuing a flight after a restart with its
# takeoff and its IGC file:
SRCREV = "14e9cc73859aac79bd361d5112cb4d00bd96f4fc"


# The 7.46 sources use boost 1.92 (build/libboost.mk); the hash is the
# one that file checks the tarball against.
BOOST_VERSION = "1.92.0"
BOOST_SHA256HASH = "5c1d40cb8e19adbf740a4ec2da35b3e58f3f5804b1dce44deb53df72193cbc6c"
                    
require opensoar.inc

