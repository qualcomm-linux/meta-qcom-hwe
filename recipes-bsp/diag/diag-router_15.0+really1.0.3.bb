inherit qprebuilt pkgconfig systemd

LICENSE          = "LICENSE.qcom-2"
LIC_FILES_CHKSUM = "file://${QCOM_COMMON_LICENSE_DIR}${LICENSE};md5=165287851294f2fb8ac8cbc5e24b02b0"

DESCRIPTION = "Library and routing applications for diagnostic traffic"

DEPENDS += "syslog-plumber glib-2.0 qmi-framework diag"

QCM6490_SHA256SUM = "fb0a9965856551de7e7841996462d7fc6363c3ef8990cb0c97786805b6f5b06d"
QCS9100_SHA256SUM = "cd60a0ebe6b794085a0ca9f4681f84d9ab9c493da0a3ef40066b044817c49f0d"
QCS8300_SHA256SUM = "bdb691f6f8abfc9e9f891eee4f5d3c418a712217a18c801c79a0e58a772f4e4c"
QCS615_SHA256SUM = "58b5bb8a8ceb246c497ebb43a116f2e49d478a6786d49b0936e2a5c9f65105c0"

SRC_URI[qcm6490.sha256sum] = "${QCM6490_SHA256SUM}"
SRC_URI[qcs9100.sha256sum] = "${QCS9100_SHA256SUM}"
SRC_URI[qcs8300.sha256sum] = "${QCS8300_SHA256SUM}"
SRC_URI[qcs615.sha256sum] = "${QCS615_SHA256SUM}"

SRC_URI = "${PBT_ARTIFACTORY}/${PBT_BUILD_ID}/${PBT_BIN_PATH}/${BPN}_${PV}_${PBT_ARCH}.tar.gz;name=${PBT_ARCH}"

FILES:${PN} += "${systemd_unitdir}/system/"
