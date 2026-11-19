# In openembedded-core, REPRODUCIBLE_HEADERS_TARGETS ?= "api bpf perf subcmd symbol"
# "libapi" and "libsymbol" have no "install_headers" target in Kernel 6.1.166
# Remove "api" and "symbol" into REPRODUCIBLE_HEADERS_TARGETS
REPRODUCIBLE_HEADERS_TARGETS = "bpf perf subcmd"

# In openembedded-core, PACKAGECONFIG[bpf-skel] = ",BUILD_BPF_SKEL=0"
# perf 6.1 uses "ifdef BUILD_BPF_SKEL", so BUILD_BPF_SKEL=0 still enables
# BPF skeletons (and demands clang). Newer perf tests for =1 instead.
# Set BUILD_BPF_SKEL is empty to disable BPF skeleton
PACKAGECONFIG[bpf-skel] = ",BUILD_BPF_SKEL="

do_configure:append() {
    # Newer GCC warns on 6.1 code, and the lib Makefiles hardcode -Werror
    sed -i -E 's/[[:space:]]-Werror([[:space:]]|$)/\1/g' \
        ${S}/tools/lib/bpf/Makefile \
        ${S}/tools/lib/api/Makefile \
        ${S}/tools/lib/subcmd/Makefile \
        ${S}/tools/lib/perf/Makefile
}
