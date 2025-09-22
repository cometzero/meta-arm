SUMMARY = "Arm SystemReady Versions"
DESCRIPTION = "Arm SystemReady Version Definitions"
LICENSE = "MIT"

PV_ACS = "3.1.0"
PV_ACS_DATE = "25.10"
ARM_SYSTEMREADY_DEVICETREE_ACS_TAG ?= "v${PV_ACS_DATE}_DT_${PV_ACS}"
DISTRO_LOGS_DIR = "${TOPDIR}/acs_distros_results/os-logs"
