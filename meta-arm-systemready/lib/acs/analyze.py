#
# SPDX-FileCopyrightText: <text>Copyright 2025-2026 Arm Limited and/or its
# affiliates <open-source-office@arm.com></text>
#
# SPDX-License-Identifier: MIT


from difflib import HtmlDiff
import pathlib
import os
import re
import json

def normalize_recursive(obj):
    """
    Recursively traverse a JSON-like structure and replace any:
      'pass_reasons' fields with an empty list
      'reason' fields with an empty string
      'sub_Test_Path' fields with an empty string
      'Date' fields with an empty string
      'Summary Generated On'  fields with an empty string
      'Overall Compliance Result'  fields with an empty string
    """

    # Substitutions of the form { field name : list }
    subs = {
        "pass_reasons": True,
        "reason": False,
        "sub_Test_Path": False,
        "Date": False,
        "Summary Generated On": False,
        "Overall Compliance Result": False,
        "Device Path": False
    }

    if isinstance(obj, dict):
        # Iterate through dictionary keys
        for key, value in obj.items():
            if key in subs:
                obj[key] = [] if subs[key] else ""
            else:
                normalize_recursive(value)
    elif isinstance(obj, list):
        # Iterate through list items
        for item in obj:
            normalize_recursive(item)

    return obj

def normalize_file(filepath):
    with open(filepath) as f:
        # Order the JSON ahead of comparison
        json_f = json.load(f)
        json_f = normalize_recursive(json_f)
        content = json.dumps(json_f, indent=4)

    return content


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

    baseline_lines = normalize_file(baseline_filepath).splitlines()
    results_lines = normalize_file(results_filepath).splitlines()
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
                          logger):
    """
    Compare the ACS results with the expected baseline file.

    Parameters:
        acs_results_path (string): Baseline directory path.
        baseline_path (string): Results directory path.
        logger (logger): Logger.

    Returns: None

    Raises:
        BBHandledException: The results file does not match the baseline file.
    """

    results_diff = os.path.join(acs_results_path, f"results_diff.html")
    match = generate_html_diff(
        os.path.join(baseline_path, f"merged_results.json"),
        os.path.join(acs_results_path, f"merged_results.json"),
        results_diff,
        logger,
    )

    if match:
        logger.info("ACS test suite results are consistent with baseline.")
    else:
        logger.info("ACS test suite results are inconsistent with baseline.")
        logger.info(f"Please check the HTML diff file {results_diff}")
        # This exception fails the task without printing a stack trace
        raise bb.BBHandledException()
