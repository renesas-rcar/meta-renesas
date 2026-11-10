require include/rcar-bsp-path-common.inc
require include/rcar-kernel-info-common.inc

FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}/:"

SRC_URI:append:rcar-gen5 = " \
    file://fstab \
    file://motd \
"

do_install:append:rcar-gen5 () {
    echo "export LD_LIBRARY_PATH=\"\${LD_LIBRARY_PATH}:${RENESAS_DATADIR}/lib\"" >> ${D}${sysconfdir}/profile

    # Replace motd with custom content
    printf "\nRenesas SDK version: ${SDK_VERSION}\n\n" > ${D}${sysconfdir}/motd
}

inherit module-base

do_install_basefilesissue:append:rcar-gen5 () {
    # Yocto version and codename
    printf "${DISTRO_NAME} " >> ${D}${sysconfdir}/issue.e2

    distro_version_nodate=${@'${DISTRO_VERSION}'.replace('snapshot-${DATE}','snapshot').replace('${DATE}','')}
    printf "%s " $distro_version_nodate >> ${D}${sysconfdir}/issue.e2

    printf "(${DISTRO_CODENAME})" >> ${D}${sysconfdir}/issue.e2
    echo >> ${D}${sysconfdir}/issue.e2

    # Linux kernel
    printf "Linux kernel: ${KERNEL_VERSION} / ${RENESAS_BSP_BRANCH}" >> ${D}${sysconfdir}/issue.e2
    echo >> ${D}${sysconfdir}/issue.e2

    # YBSP version
    printf "BSP Renesas version: ${BSP_RENESAS_VERSION}" >> ${D}${sysconfdir}/issue.e2
    echo >> ${D}${sysconfdir}/issue.e2

    # SDK version
    printf "Renesas SDK version: ${SDK_VERSION}" >> ${D}${sysconfdir}/issue.e2
    echo >> ${D}${sysconfdir}/issue.e2
}

hostname:rcar-gen5 = "RCar-Gen5"
