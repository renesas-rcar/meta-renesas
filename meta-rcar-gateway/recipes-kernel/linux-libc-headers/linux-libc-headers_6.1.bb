require recipes-kernel/linux-libc-headers/linux-libc-headers.inc

RENESAS_BSP_URL = " \
    git://github.com/renesas-rcar/linux-bsp.git"
BRANCH = "v6.1.166/rcar-5.3.9.rc2"
SRCREV = "8b96dd8a62bca4c74b4817b63e3f5d6920ba9d89"

SRC_URI = "${RENESAS_BSP_URL};branch=${BRANCH};protocol=https"

LIC_FILES_CHKSUM = "file://COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"

S = "${UNPACKDIR}/${BPN}-${PV}"
