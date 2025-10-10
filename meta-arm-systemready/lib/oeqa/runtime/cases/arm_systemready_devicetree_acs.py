#
# SPDX-FileCopyrightText: <text>Copyright 2025 Arm Limited and/or its
# affiliates <open-source-office@arm.com></text>
#
# SPDX-License-Identifier: MIT


from oeqa.runtime.case import OERuntimeTestCase


class SystemReadyACSTest(OERuntimeTestCase):
    def setUp(self):
        self.console = self.td.get("ARM_SYSTEMREADY_ACS_CONSOLE")
        self.assertNotEqual(
            self.console, "", msg="ARM_SYSTEMREADY_ACS_CONSOLE is not set"
        )

    def parse_log(self, completion_str):
        test_patterns = [
            r"([a-zA-Z0-9_ ]+): \[([a-zA-Z_ ]+)\]",
            completion_str,
        ]  # Signifies successful completion

        while True:
            match_id = self.target.expect(
                self.console, test_patterns, timeout=10 * 60 * 60
            )
            if match_id == 0:
                # A test group's result has been printed
                matches = self.target.match(self.console)
                group_name = matches[1].decode().strip()
                status = matches[2].decode().strip()
                self.logger.info(f"Test Group ({group_name}): {status}")
            elif match_id == 1:
                break

    def test_acs(self):
        """
        The purpose of this test case is to detect any issues with the ACS
        tests themselves. The intention is to fail only if there is an issue
        running the tests, not if an ACS test fails
        """
        self.target.transition("on")

        self.parse_log("ACS automated test suites run is completed.")

        self.target.transition("off")
        self.target.transition("on")

        # Start BBSR test suite (the 3rd entry of Grub)
        if 'acs-bbsr' in self.td['MACHINE_FEATURES'].split():
            # Make sure it is in the grub menu
            self.target.expect(self.console, r'GNU\ GRUB', timeout=90)

            # Type a `c` key to open the grub console
            self.target.sendline(self.console, 'c')
            # Check the prompt 'grub>' to guarantee it is in the console
            self.target.expect(self.console, r'grub>', timeout=30)

            # The grub console cannot receive a long string at once.
            # A long command has to be broken into small segments.
            # Send the previous ones with `send`, the last one with `sendline`.
            self.target.send(self.console, r'chainloader /EFI/BOOT/Shell.efi')
            self.target.send(self.console, r' -nostartup')
            self.target.sendline(self.console, r' bbsr_startup.nsh')

            # After issuing the previous command, before continuing with the
            # `boot` command, we have to wait until the shell gives some
            # output. The last line of the output contains "\EFI\BOOT".
            self.target.expect(self.console, r'\\EFI\\BOOT', timeout=30)
            self.target.sendline(self.console, 'boot')
            self.logger.info('ACS BBSR running')

            self.parse_log("BBSR ACS run is completed")

        # Workaround to ensure the model syncs the log files to disk
        self.target.sendline(self.console, r"sync /mnt")
        self.target.expect(self.console, r"root@genericarm64:~#")

        self.logger.info("Linux tests complete")
