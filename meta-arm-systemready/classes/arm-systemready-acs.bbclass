#
# SPDX-FileCopyrightText: <text>Copyright 2025 Arm Limited and/or its
# affiliates <open-source-office@arm.com></text>
#
# SPDX-License-Identifier: MIT

# This class contains the common logic to deploy the SystemReady ACS pre-built
# image and set up the testimage environment. It is to be inherited by recipes
# which contains the URI to download the SystemReady ACS image.
# This class also contains a testimage "postfunc" called acs_logs_handle which
# performs the following functions after the tests have completed:
#   * Extract the acs_results directory from the Wic image to
#     ${WORKDIR}/testimage
#   * Create a symlink to the acs_results in ${TMPDIR}/log/oeqa for ease of
#     access
#   * Run the test parser, format results, and check results routines

# nooelint: oelint.var.improperinherit
inherit nopackages deploy rootfs-postcommands ${IMAGE_CLASSES} python3native testimage

INHIBIT_DEFAULT_DEPS = "1"
COMPATIBLE_HOST = "aarch64-*"
PACKAGE_ARCH = "${MACHINE_ARCH}"

do_configure[noexec] = "1"
do_compile[noexec] = "1"
do_install[noexec] = "1"

# The deploy task writes to the FVP conf via IMAGE_POSTPROCESS_COMMAND
# which can cause the cache to be corrupted
do_deploy[nostamp] = "1"
# Ensure wic copying works:
do_deploy[depends] += "mtools-native:do_populate_sysroot \
                       parted-native:do_populate_sysroot"

# Deploy with this suffix so it is picked up in the machine configuration
IMAGE_DEPLOY_SUFFIX ?= ".wic"

# Post-process commands may write to IMGDEPLOYDIR
IMGDEPLOYDIR = "${DEPLOYDIR}"
# Write the test data in IMAGE_POSTPROCESS_COMMAND
IMAGE_POSTPROCESS_COMMAND += "write_image_test_data; "

do_deploy[postfuncs] += "modify_acs_image"

# Create env file for wic cp
# Place distro installation results onto the ACS wic image if they exist
WIC_ENV_FILE = "${DEPLOYDIR}/${IMAGE_BASENAME}.env"

modify_acs_image() {
    cat > ${WIC_ENV_FILE} <<EOF
WIC_SECTOR_SIZE="512"
EOF
    if [ -d ${DISTRO_LOGS_DIR} ]; then
        wic cp -e ${IMAGE_BASENAME} -v ${DEPLOYDIR} ${DISTRO_LOGS_DIR}/ ${DEPLOYDIR}/${IMAGE_NAME}.wic:1/acs_results_template/
    fi

    if [ -f ${UNPACKDIR}/waiver.json ]; then
        wic cp -e ${IMAGE_BASENAME} -v ${DEPLOYDIR} ${UNPACKDIR}/waiver.json ${DEPLOYDIR}/${IMAGE_NAME}.wic:1/acs_tests/config/acs_waiver.json
    fi
}

modify_acs_image[doc] = "Copy distro installation test results to the pre-built ACS image."

python do_deploy() {
    deploydir = d.getVar('DEPLOYDIR')
    suffix = d.getVar('IMAGE_DEPLOY_SUFFIX')
    imgfile = os.path.join(d.getVar('UNPACKDIR'), d.getVar('IMAGE_FILENAME'))
    deployfile = os.path.join(deploydir, d.getVar('IMAGE_NAME') + suffix)
    linkfile = os.path.join(deploydir, d.getVar('IMAGE_LINK_NAME') + suffix)

    # Install the image file in the deploy directory
    import shutil
    shutil.copyfile(imgfile, deployfile)
    if os.path.lexists(linkfile):
        os.remove(manifest_link)
    os.symlink(os.path.basename(deployfile), linkfile)

    # Run the image post-process commands
    from oe.utils import execute_pre_post_process
    post_process_cmds = d.getVar("IMAGE_POSTPROCESS_COMMAND")
    execute_pre_post_process(d, post_process_cmds)

    # Ensure an empty rootfs manifest exists (required by testimage)
    fname = os.path.join(deploydir, d.getVar('IMAGE_LINK_NAME') + ".manifest")
    open(fname, 'w').close()
}
addtask deploy after do_install before do_image_complete

do_image_complete() {
    true
}
# nooelint: oelint.task.addnotaskbody
addtask image_complete after do_deploy before do_build
addtask deploy after do_install before do_image_complete

do_image_complete[depends] += "arm-systemready-firmware:do_image_complete"

ACS_LOG_NAME = "acs_results_${DATETIME}"
ACS_LOG_NAME[vardepsexclude] += "DATETIME"
ACS_LOG_DIR = "${TEST_LOG_DIR}/${ACS_LOG_NAME}"
ACS_LOG_LINK = "${TEST_LOG_DIR}/acs_results"
TEST_LOG_DIR = "${WORKDIR}/testimage"
RM_WORK_EXCLUDE_ITEMS += "${@ os.path.basename(d.getVar('TEST_LOG_DIR')) }"
RM_WORK_EXCLUDE_ITEMS += "${@ os.path.basename(d.getVar('UNPACKDIR')) }"

do_testimage[postfuncs] += "acs_logs_handle"
do_testimage[depends] += "mtools-native:do_populate_sysroot \
                          parted-native:do_populate_sysroot"

python acs_logs_handle() {
    import acs.analyze
    import logging
    from oeqa.utils import make_logger_bitbake_compatible, get_json_result_dir
    import shutil

    deploy_dir_image = d.getVar('DEPLOY_DIR_IMAGE')
    deployfile = os.path.join(deploy_dir_image, d.getVar('IMAGE_LINK_NAME')
                              + d.getVar('IMAGE_DEPLOY_SUFFIX'))

    testimage_dir = d.getVar('TEST_LOG_DIR')
    logdir = d.getVar('ACS_LOG_DIR')
    loglink = d.getVar('ACS_LOG_LINK')
    image_basename = d.getVar('IMAGE_BASENAME')
    deploy_dir = d.getVar('DEPLOYDIR')

    # Extract the JSON results from the Wic image to the testimage logs directory
    resultspath = deployfile + ':1/acs_results_template/acs_results/acs_summary/acs_jsons'
    import subprocess
    subprocess.run(
        ['wic', 'cp', '-e', image_basename, '-v', deploy_dir, resultspath, logdir],
        check=True
    )

    # Create a symlink to the acs_results directory
    if os.path.lexists(loglink):
        os.remove(loglink)
    os.symlink(os.path.basename(logdir), loglink)

    # Create a top-level symlink to the acs_results directory
    top_logdir = os.path.join(get_json_result_dir(d), d.getVar("PN"))
    log_name = d.getVar('ACS_LOG_NAME')
    top_link = os.path.join(top_logdir, log_name)
    log_target = os.path.relpath(logdir, top_logdir)
    os.symlink(log_target, top_link)

    if oe.utils.vartrue('ENABLE_ACS_ANALYSIS', True, False, d):
        logger = make_logger_bitbake_compatible(logging.getLogger("BitBake"))

        acs.analyze.compare_with_baseline(logdir,
                                          d.getVar('UNPACKDIR'),
                                          logger)
}
acs_logs_handle[doc] = "Extract and analyze the Arm SystemReady ACS logs"
