# See https://git.yoctoproject.org/poky/tree/meta/files/common-licenses
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

# TODO: Set this  with the path to your assignments repo.  Use https protocol and a public
# repo, or see assignment instructions for use with ssh keys
SRC_URI = "git://github.com/PratikAher20/aeld-assignment-3-and-later.git;protocol=https;branch=main \
		file://aesdchar-init \
		"

PV = "1.0+git${SRCPV}"
# TODO: set to reference a specific commit hash in your assignment repo
SRCREV = "e6e5a8b0d2574c75e146cdab70877770c2e07f9c"

S = "${UNPACKDIR}/${BP}/aesd-char-driver"

inherit module

EXTRA_OEMAKE:append:task-install = " -C ${STAGING_KERNEL_DIR} M=${S}/aesd-char-driver"
EXTRA_OEMAKE += "KERNELDIR=${STAGING_KERNEL_DIR}"

INSANE_SKIP:kernel-module-aesdchar-${KERNEL_VERSION} += "buildpaths"
INSANE_SKIP:${PN}-dbg += "buildpaths"

# TODO: Add the aesdsocket application and any other files you will install in do_install below
# See https://github.com/openembedded/openembedded-core/blob/wrynose/meta/conf/bitbake.conf for path prefixes like ${bindir}
# or ${sysconfdir}"
FILES:${PN} += "${sysconfdir}/*"
FILES:${PN} += "${base_bindir}/aesdchar_load"
FILES:${PN} += "${base_bindir}/aesdchar_unload"

inherit update-rc.d
INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "aesdchar-init"


# TODO: customize these as necessary for any libraries you need for your application
TARGET_LDFLAGS += "-pthread -lrt"



do_configure () {
	:
}

do_compile () {
    # TODO: switch to the server directory where your source code to be built is located
	oe_runmake	
	
}

#TODO: add initscript necessary changes here

KERNEL_VERSION = "6.18.59-yocto-standard"

do_install () {
	# TODO: Install your binaries/scripts here.
	# Be sure to install the target directory with install -d first
	# Yocto variables ${D} and ${S} are useful here, which you can read about at 
	# https://docs.yoctoproject.org/ref-manual/variables.html?highlight=workdir#term-D
	# and
	# https://docs.yoctoproject.org/ref-manual/variables.html?highlight=workdir#term-S
	# See examples at https://github.com/cu-ecen-aeld/yocto-hello-world for your relevant build as well
	# Remember to copy files relative to their location after building, which may be under the server subdirectory

	# Create the /etc/init.d directory in the target rootfs
	install -d ${D}${sysconfdir}/init.d
	# install start script
	install -m 0755 ${WORKDIR}/sources/aesdchar-init ${D}${sysconfdir}/init.d/
	
	install -d ${D}${base_bindir}
    	install -m 0755 ${S}/aesdchar_load ${D}${base_bindir}/
	install -m 0755 ${S}/aesdchar_unload ${D}${base_bindir}/

	install -d ${D}${base_libdir}/modules/${KERNEL_VERSION}
	install -m 0755 ${S}/aesdchar.ko ${D}${base_libdir}/modules/${KERNEL_VERSION}/

}
