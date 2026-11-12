DESCRIPTION = "OP-TEE OS"

LICENSE = "BSD-2-Clause AND BSD-3-Clause"
LIC_FILES_CHKSUM = " \
    file://LICENSE;md5=c1f21c4f72f372ef38a5a4aee55ec173 \
"

COMPATIBLE_MACHINE = "(salvator-x|ulcb|ebisu|draak)"
PACKAGE_ARCH = "${MACHINE_ARCH}"

DEPENDS = "python3-pyelftools-native python3-cryptography-native"
inherit deploy python3native

PV = "4.10.0+renesas+git${SRCPV}"

BRANCH = "rcar-gen3_4.10.0"
SRCREV = "a848a097e8e04fd2ece8550e5676064f2097c83c"

SRC_URI = "git://github.com/renesas-rcar/optee_os.git;branch=${BRANCH};protocol=https"

SRC_URI:append = " \
    file://0001-mk-gcc.mk-Change-the-path-to-the-library.patch \
"

PLATFORM = "rcar"

export CROSS_COMPILE64 = "${TARGET_PREFIX}"

# Let the Makefile handle setting up the flags as it is a standalone application
#LD[unexport] = "1"
LDFLAGS[unexport] = "1"
#export CCcore="${CC}"
#export LDcore="${LD}"
libdir[unexport] = "1"

EXTRA_OEMAKE = "-e MAKEFLAGS="

# Avoid compile error with GCC 10.2.0
CFLAGS += "-mno-outline-atomics"

# Avoid compile error "cannot find libgcc.a" with GCC 15.0.2
CFLAGS += "--sysroot=${STAGING_DIR_TARGET}"

do_compile() {
    export CRYPTOGRAPHY_OPENSSL_NO_LEGACY=1
    oe_runmake PLATFORM=${PLATFORM} CFG_ARM64_core=y
}

# do_install() nothing
do_install[noexec] = "1"

do_deploy() {
    # Create deploy folder
    install -d ${DEPLOYDIR}

    # Copy TEE OS to deploy folder
    install -m 0644 ${S}/out/arm-plat-${PLATFORM}/core/tee.elf ${DEPLOYDIR}/tee-${MACHINE}.elf
    install -m 0644 ${S}/out/arm-plat-${PLATFORM}/core/tee-raw.bin ${DEPLOYDIR}/tee-${MACHINE}.bin
    install -m 0644 ${S}/out/arm-plat-${PLATFORM}/core/tee.srec ${DEPLOYDIR}/tee-${MACHINE}.srec
}

addtask deploy before do_build after do_compile
