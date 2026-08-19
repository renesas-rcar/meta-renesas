FILESEXTRAPATHS:prepend:rcar-gen3 := "${THISDIR}/${PN}:"


do_install:append:rcar-gen3() {
    rm -f ${D}${libdir}/systemd/profile.d/80-systemd-osc-context.sh
    rm -f ${D}${sysconfdir}/profile.d/80-systemd-osc-context.sh
    ln -s /dev/null ${D}${sysconfdir}/tmpfiles.d/20-systemd-osc-context.conf
}
