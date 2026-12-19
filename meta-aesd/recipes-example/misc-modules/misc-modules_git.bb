# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# WARNING: the following LICENSE and LIC_FILES_CHKSUM values are best guesses - it is
# your responsibility to verify that the values are complete and correct.
#
# The following license files were not able to be identified and are
# represented as "Unknown" below, you will need to check them yourself:
#   LICENSE
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://github.com/PratikAher20/aeld-assignment-7;protocol=https;branch=main \
		file://misc-modules-init \
"

# Modify these as desired

SRCREV = "18b4c53b5a30263843434ea59399730084947b1a"

PV = "1.0+git${SRCPV}"

S = "${UNPACKDIR}/${BP}"

inherit module
inherit update-rc.d

INITSCRIPT_NAME = "misc-modules-init"
INITSCRIPT_PARAMS = "defaults 98"

EXTRA_OEMAKE += " -C ${STAGING_KERNEL_DIR} M=${S}/misc-modules"

do_install:append() {
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${UNPACKDIR}/misc-modules-init ${D}${sysconfdir}/init.d/misc-modules-init
			
}

FILES:${PN} += "${sysconfdir}/init.d/misc-modules-init"

RDEPENDS:${PN} += "kernel-module-hello kernel-module-faulty"
