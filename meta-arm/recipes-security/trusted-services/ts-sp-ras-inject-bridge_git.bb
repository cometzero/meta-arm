DESCRIPTION = "Trusted Services service provider for RAS services"

require ts-sp-common.inc

SP_UUID = "${RAS_BRIDGE_UUID}"
TS_SP_RAS_BRIDGE_CONFIG ?= "default"
DEPENDS += "python3-protobuf-native"
OECMAKE_SOURCEPATH="${S}/deployments/ras_inject/config/${TS_SP_RAS_BRIDGE_CONFIG}-${TS_ENV}"
