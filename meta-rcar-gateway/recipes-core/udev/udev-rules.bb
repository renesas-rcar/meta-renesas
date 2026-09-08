SUMMARY = "udev rules for R-Car UIO drivers"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = " \
    file://51-uio.rules \
    file://52-cmem.rules \
"

S = "${UNPACKDIR}"

do_install () {
    install -d ${D}${sysconfdir}/udev/rules.d/
    install -m 0644 ${UNPACKDIR}/51-uio.rules ${D}${sysconfdir}/udev/rules.d/
    install -m 0644 ${UNPACKDIR}/52-cmem.rules ${D}${sysconfdir}/udev/rules.d/
}
