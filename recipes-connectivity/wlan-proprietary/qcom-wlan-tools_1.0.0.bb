inherit qprebuilt pkgconfig

LICENSE          = "LICENSE.qcom-2"
LIC_FILES_CHKSUM = "file://${QCOM_COMMON_LICENSE_DIR}${LICENSE};md5=165287851294f2fb8ac8cbc5e24b02b0"

DESCRIPTION = "Qualcomm Atheros common tools"

DEPENDS += "diag libnl glib-2.0 cld80211-lib libxml2 icu"

PV = "1.0"

QCM6490_SHA256SUM = "9bd74207473d0d3fd26fed4496b308c0e550b68fa65d409f59cf319cbbb59abf"
QCS9100_SHA256SUM = "d4c0aac49224ba046ab60ffa17327818f19a64c13a2af1e56ff89d870e9daaaf"
QCS8300_SHA256SUM = "28cf83ba9880da38aea3506083d4cc12b7e76b1275ec81dcfc9d6b466dac0206"
QCS615_SHA256SUM = "7808a3261d12522195a6fb819895fa68b4fc01788ccc2d3833a760cf306accee"

SRC_URI[qcm6490.sha256sum] = "${QCM6490_SHA256SUM}"
SRC_URI[qcs9100.sha256sum] = "${QCS9100_SHA256SUM}"
SRC_URI[qcs8300.sha256sum] = "${QCS8300_SHA256SUM}"
SRC_URI[qcs615.sha256sum] = "${QCS615_SHA256SUM}"

SRC_URI = "${PBT_ARTIFACTORY}/${PBT_BUILD_ID}/${PBT_BIN_PATH}/${BPN}_${PV}_${PBT_ARCH}.tar.gz;name=${PBT_ARCH}"

FILES:${PN} += " \
	/usr/bin/* \
	/usr/sbin/* \
	/usr/lib/* \
	"
