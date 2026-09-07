SUMMARY = "Recipe for libegl"
LICENSE = "LicenseRef-Renesas-Proprietary"
LIC_FILES_CHKSUM = "file://${RENESAS_LICENSE_DIR}/LicenseRef-Renesas-Proprietary;md5=64fdae4c9ea886495109ff542c136143"

COMPATIBLE_MACHINE = "(salvator-x|ulcb|ebisu)"

DEPENDS = "gles-user-module \
    ${@bb.utils.contains('DISTRO_FEATURES', 'wayland', 'libgbm wayland-kms', '', d)} \
"

PR = "r0"

RDEPENDS:${PN} = " \
    gles-user-module \
    ${@bb.utils.contains('DISTRO_FEATURES', 'wayland', 'libgbm wayland-kms', '', d)} \
"

PROVIDES = "virtual/egl"
RPROVIDES:${PN} += " \
    libegl \
    libegl1 \
"

ALLOW_EMPTY:${PN} = "1"
