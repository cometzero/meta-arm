#
# SPDX-FileCopyrightText: <text>Copyright 2025 Arm Limited and/or its
# affiliates <open-source-office@arm.com></text>
#
# SPDX-License-Identifier: MIT


from difflib import HtmlDiff
import pathlib
import os
import re


def normalize_file(filepath):
    with open(filepath) as f:
        content = f.read()

    substitutions = {
        # Replace "reason" fields
        r'"reason": "([^"]*)"': '"reason": ""',

        # Replace "sub_Test_Path fields
        r'"sub_Test_Path": "([^"]*)"': '"sub_Test_Path": ""',

        # Replace line numbers
        r'at line ([0-9]+)': '',
    }

    for pattern, sub in substitutions.items():
        content = re.sub(pattern, sub, content)

    return content.splitlines()


def generate_html_diff(baseline_filepath,
                       results_filepath,
                       output_filepath,
                       logger):
    """
    Generate an HTML file of the diff between the baseline and result file
    within the specified output directory with the specified filename.

    Parameters:
        baseline_filepath (string): Baseline filepath.
        results_filepath (string): Results filepath.
        output_filepath (string): Output HTML filepath.
        logger: Logger.

    Returns:
        bool: Whether or not the files match.
    """
    if not os.path.exists(results_filepath):
        logger.error(f"Results file not found {results_filepath}")
        return False

    if not os.path.exists(baseline_filepath):
        logger.error(f"Baseline file not found {baseline_filepath}")
        return False

    baseline_lines = normalize_file(baseline_filepath)
    results_lines = normalize_file(results_filepath)
    if baseline_lines == results_lines:
        return True

    diff = HtmlDiff().make_file(
        baseline_lines, results_lines, "baseline", "results",
        context=True, numlines=3
    )

    with open(output_filepath, "w") as f:
        f.write(diff)
        return False


def compare_with_baseline(acs_results_path,
                          baseline_path,
                          bbsr,
                          logger):
    """
    Compare the ACS results with the expected baseline files.

    Parameters:
        acs_results_path (string): Baseline directory path.
        baseline_path (string): Results directory path.
        bbsr (bool): Whether or not to expect BBSR results.
        logger (logger): Logger.

    Returns: None

    Raises:
        BBHandledException: The results files do not match the baseline files.
    """
    json_files = [
        "bsa",
        "capsule_update",
        "dt_kselftest",
        "dt_validate",
        "edk2_test_parser",
        "ethtool_test",
        "fwts",
        "post_script",
        "psci",
        "read_write_check_blk_devices",
        "sct",
        "ethtool_test_linux-debian-12.8.0",
        "pfdi"
    ]

    if bbsr:
        json_files.extend(["bbsr_fwts", "bbsr_sct"])

    matches = [
        generate_html_diff(
            os.path.join(baseline_path, f"{json_file}.json"),
            os.path.join(acs_results_path, f"{json_file}.json"),
            os.path.join(acs_results_path, f"{json_file}.html"),
            logger,
        )
        for json_file in json_files
    ]

    if all(matches):
        logger.info("ACS test suite results are consistent with baseline.")
    else:
        logger.info("ACS test suite results are inconsistent with baseline.")
        logger.info(f"Please check the HTML diff files in {acs_results_path}")
        # This exception fails the task without printing a stack trace
        raise bb.BBHandledException()
