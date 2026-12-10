# Copyright (C) 2014 Unknow User <unknow@user.org>
# Released under the MIT license (see COPYING.MIT for the terms)

PR="r26.12"

# The version is set in VERSION.inc in the repository root, not by the
# name of this file, so a new OpenSoar test build changes SRCREV here
# and OPENSOAR_VERSION there, and nothing has to be renamed.
require VERSION.inc
PV = "${OPENSOAR_VERSION}"

# Each test version is a single commit on top of work26 that is
# kept as a tag, and the next test version is built without it, so the
# SRCREV of a test build leaves the branch later.  nobranch=1 lets the
# fetcher take it from the tag then, which the full clone also fetches.
SRC_URI = "git://github.com/OpenSoaring/OpenSoar.git;protocol=https;branch=work26;nobranch=1 " 
# SRC_URI = "git://github.com/OpenSoaring/OpenSoar.git;protocol=https;branch=work " 
# OpenSoar 7.46.26.t01 (the first test version of the 7.46 line):
# SRCREV = "13d2912327da13b77448eefecacf3b0163816ed9"
# OpenSoar 7.46.26.t02 (the log book directly in the data directory):
# SRCREV = "ed60dbcbc92ff274e57033d677f4e8f0301c09b6"
# OpenSoar 7.46.26.t03 (cleaned history, news and add-on list):
# SRCREV = "f76756a9b2aa2e40f1fd5c9ff2759f8b1f845d3f"
# OpenSoar 7.46.26.t04 (firmware version in the device settings and
# the plain version on the start screen; it replaces 95d192d553, which
# never reached GitHub):
# SRCREV = "bd3f81e67914ecd0c978dd28c7a45ec6369a41f7"
# OpenSoar 7.46.26.t04 with the Larus manage dialog, the OpenVario
# settings under IS_OPENVARIO and one Android package per ABI in
# MakeAll.sh:
# SRCREV = "e57fe342869394e0e483e5f0ed148d5263fc9a35"
# the same, with MakeAll.sh collecting the packages in a folder of the
# caller's choice:
# SRCREV = "fe266d1b3099e9ea1e0bbaa50c23e0924fc8bde0"
# OpenSoar 7.46.26, the release (tag v7.46.26):
# SRCREV = "b2e745cfddfe0150f6ed7db467ac18c321b38d01"
# OpenSoar 7.46.26.1, the bugfix release on XCSoar 7.46.1 (tag
# v7.46.26.1):
# SRCREV = "41342dbabfa89a22b04af3a9ba4c8d9dbe9d52f5"
# OpenSoar 7.46.26.t20, the first test version towards 7.46.26.2 (the
# airspace lines and warning banner, the AR62xx frequency command and
# the configuration group "OpenVario"):
# SRCREV = "65a735e2b98f5ae92a78833b2fc3bcd4a8879d0a"
# the same test version with the service switches as check boxes
# named after their daemons (sensord, variod):
# SRCREV = "658cbf3c78da69ec82f29dbf0d3d3d3f65655953"
# OpenSoar 7.46.26.2, the second bugfix release (tag v7.46.26.2):
SRCREV = "81387bec800cdde861097cb49661e76bf5aaadeb"


# The 7.46 sources use boost 1.92 (build/libboost.mk); the hash is the
# one that file checks the tarball against.
BOOST_VERSION = "1.92.0"
BOOST_SHA256HASH = "5c1d40cb8e19adbf740a4ec2da35b3e58f3f5804b1dce44deb53df72193cbc6c"
                    
require opensoar.inc

