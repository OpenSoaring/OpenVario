DESCRIPTION = "OpenSoar glide computer"
HOMEPAGE = "www.opensoar.de"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=393a5ca445f6965873eca0259a17f833"
SECTION = "base/app"
inherit pkgconfig update-alternatives

DEPENDS = "	\
		curl \
		pkgconfig-native \
		libxslt-native \
		librsvg-native \
		imagemagick-native \
		libinput \
		libxkbcommon \
		lua \
		udev \
		ttf-dejavu \
		jpeg \
		freetype \
		libpng \
		glm \
		virtual/egl \
		virtual/mesa \
		virtual/libgles2 \
		alsa-lib \
		libsodium \
		sqlite3 \
		c-ares \
		fmt \
		dbus \
		wpa-supplicant \
		tiff \
		libgeotiff \
		netcdf-c \
		netcdf-cxx4 \
		zxing-cpp \
    "


RDEPENDS:${PN} = "\
        ttf-dejavu-sans-condensed \
        ttf-dejavu-sans-mono \
        xkeyboard-config \
"

S = "${WORKDIR}/git"

LC_LOCALE_PATH = "${datadir}/locale"

BOOST_URL = "https://archives.boost.io/release/${BOOST_VERSION}/source/${BOOST_FILE}"
BOOST_HASH = "${BOOST_SHA256HASH}"
BOOST_FILE = "boost_${@'${BOOST_VERSION}'.replace('.','_')}.tar.bz2"
SRC_URI += " \
	${BOOST_URL};sha256sum=${BOOST_HASH};unpack=0 \
	file://0001-build-zxing-use-the-system-library-on-Linux.patch \
"
# SRC_URI += " ${SQLITE_URL};sha256sum=${SQLITE_HASH};unpack=0 "
# SRC_URI += " ${LIBTIFF_URL};sha256sum=${LIBTIFF_HASH};unpack=0 "
# SRC_URI += " ${PROJ_URL};sha256sum=${PROJ_HASH};unpack=0 \
# SRC_URI += " ${GEOTIFF_URL};sha256sum=${GEOTIFF_HASH};unpack=0 "


inherit pkgconfig
addtask do_package_write_ipk after do_package

EXTRA_OEMAKE = " \
	HOSTCC='${BUILD_CC}' \
	HOSTCXX='${BUILD_CXX}' \
	AR='${AR}' \
	RANLIB='${RANLIB}' \
	CXX='${CXX}' \
	CC='${CC}' \
	AS='${AS}' \
	LD='${LD}' \
	STRIP='${STRIP}' \
	CCACHE='' \
	\
	TARGET=CUBIE2 \
	DEBUG=n DEBUG_GLIBCXX=n \
	ENABLE_MESA_KMS=y GLES2=y \
	GEOTIFF=y \
"

# Since 7.46 a Linux build draws task QR codes with zxing-cpp.  The
# library comes from the zxing-cpp recipe; the patch above makes
# build/zxing.mk take it from pkg-config instead of downloading and
# building its own copy, which bitbake could not do.  The same change
# can move into the OpenSoar sources, after which the patch here can go.

do_configure() {
	install -d ${B}/output/download
	cp ${WORKDIR}/${BOOST_FILE} ${B}/output/download/
	oe_runmake boost
}

do_compile() {
	export PATH=$PATH:/usr/bin
	ln -sf convert.im7 ${STAGING_DIR_NATIVE}/usr/bin/convert
	export FONTCONFIG_PATH=/etc/fonts
	oe_runmake
	# oe_runmake output/OPENVARIO/bin/OpenVarioBaseMenu
	# oe_runmake output/UNIX/bin/OpenVarioBaseMenu
}

do_install() {
	oe_runmake install-bin install-mo DESTDIR=${D}
	# install -m755 ${S}/output/OPENVARIO/bin/OpenVarioBaseMenu ${D}${bindir}
	# install -m755 ${S}/output/UNIX/bin/OpenVarioBaseMenu ${D}${bindir}
}

FILES:${PN} = " \
	${bindir}/OpenSoar \
	${bindir}/vali-xcs* \
	${LC_LOCALE_PATH}/*/LC_MESSAGES/opensoar.mo \
"

# vali-xcs is identical to the one from XCSoar; OpenSoar is assigned the
# lower priority.
ALTERNATIVE:${PN} = "vali-xcs"
ALTERNATIVE_LINK_NAME[vali-xcs] = "${bindir}/vali-xcs"
ALTERNATIVE_PRIORITY[vali-xcs] = "10"
