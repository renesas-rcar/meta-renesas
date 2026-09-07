DESCRIPTION = "OSAL library"
LICENSE = "LicenseRef-Renesas-Proprietary"
LIC_FILES_CHKSUM = "file://${RENESAS_LICENSE_DIR}/LicenseRef-Renesas-Proprietary;md5=64fdae4c9ea886495109ff542c136143"

inherit features_check

COMPATIBLE_MACHINE = "(salvator-x|ulcb|ebisu|draak)"
PACKAGE_ARCH = "${MACHINE_ARCH}"

DEPENDS += "kernel-module-cmemdrv"

REQUIRED_DISTRO_FEATURES = "osal"

SRC_URI = " \
    file://RTM8RC0000ZSAL2S00JPL3E.tar.bz2 \
    file://51-uio.rules \
"
S = "${UNPACKDIR}/os"

do_configure[noexec] = "1"

EXTRA_OEMAKE = "INCSHARED=${STAGING_INCDIR}"

do_install() {
    install -d ${D}/${libdir}
    install -d ${D}${includedir}/rcar-xos/osal

    install -m 644 ${S}/libosal_wrapper.a ${D}/${libdir}
    install -m 644 ${S}/osal/include/rcar-xos/osal/*.h ${D}${includedir}/rcar-xos/osal

    # Create udev rules for renaming uio drivers
    install -d ${D}${sysconfdir}/udev/rules.d
    install -m 644 ${UNPACKDIR}/51-uio.rules ${D}${sysconfdir}/udev/rules.d

}

PACKAGES = " \
    ${PN} \
    ${PN}-dev \
    ${PN}-staticdev \
"

FILES:${PN} = " \
    ${sysconfdir}/udev/rules.d/51-uio.rules \
"

FILES:${PN}-dev = " \
    /usr/include/rcar-xos/osal/*.h \
"

FILES:${PN}-staticdev = " \
    /usr/lib/libosal_wrapper.a \
"
