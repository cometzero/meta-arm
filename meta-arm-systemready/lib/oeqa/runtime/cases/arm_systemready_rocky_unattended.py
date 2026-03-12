from oeqa.runtime.case import OERuntimeTestCase
from oeqa.core.decorator.depends import OETestDepends
from oeqa.utils.linux_sniff_utils import LinuxSniffUtils


class SystemReadyRockyUnattendedTest(OERuntimeTestCase):
    def setUp(self):
        super().setUp()
        self.console = self.target.DEFAULT_CONSOLE

    def test_rocky_unattended(self):
        rocky_pv = self.td.get("PV")
        if not rocky_pv:
            raise AssertionError("Missing PV in testdata (expected from arm-systemready-linux-distros-rocky)")

        # Turn on the FVP.
        self.target.transition('on')

        # Timeout value = elapsed time * 2; where elapsed time was collected
        # from the elapsed time in the log.do_testimage for each function after
        # the build is finished on the development machine.
        self.target.expect(self.console,
                          f"  Booting `Install Rocky Linux {rocky_pv}'",
                           timeout=(2 * 60))
        bb.plain('Installation status: Loading the installer, kernel and initrd...')

        self.target.expect(self.console,
                           'Setting up the installation environment',
                           timeout=(2 * 60 * 60))
        bb.plain('Installation status: Setting up the installation environment...')

        self.target.expect(self.console,
                           'Installing the software',
                           timeout=(30 * 60))
        bb.plain('Installation status: Installing the software packages...')

        # Waiting to respond to the boot loader prompt error message.
        self.target.expect(self.console,
                           'Please respond \'yes\' or \'no\': ',
                           timeout=(20 * 60 * 60))
        self.target.sendline(self.console, 'yes')

        # Waiting till the installation is finished.
        self.target.expect(self.console, r'.*login: ', timeout=(10 * 60 * 60))
        bb.plain('Installation status: Rocky installation finished successfully.')

    @OETestDepends(['arm_systemready_rocky_unattended.SystemReadyRockyUnattendedTest.test_rocky_unattended'])
    def test_linux_sniff(self):
        systemready_acs_version = self.td.get("PV_ACS")
        systemready_acs_tag = self.td.get("ARM_SYSTEMREADY_DEVICETREE_ACS_TAG")
        test_runner = LinuxSniffUtils(
            target=self.target,
            prompt=r"\[user@([a-z0-9._ -]+)~\]\$",
            pkg_mgr='dnf',
            systemready_acs_version=systemready_acs_version,
            systemready_acs_tag=systemready_acs_tag,
        )
        test_runner.run_linux_sniff()
