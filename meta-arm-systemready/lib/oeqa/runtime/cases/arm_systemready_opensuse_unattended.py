from oeqa.runtime.case import OERuntimeTestCase
from oeqa.core.decorator.depends import OETestDepends
from oeqa.utils.linux_sniff_utils import LinuxSniffUtils


class SystemReadyOpenSUSEUnattendedTest(OERuntimeTestCase):
    def setUp(self):
        super().setUp()
        self.console = self.target.DEFAULT_CONSOLE

    def test_opensuse_unattended(self):
        # Turn on the FVP.
        self.target.transition('on')

        # Timeout value = elapsed time * 2; where elapsed time was collected
        # from the elapsed time in the log.do_testimage for each function after
        # the build is finished on the development machine.

        self.target.expect(self.console,
                           r'\r\s*Booting `Install Leap 16\.0.*aarch64.*\r',
                           timeout=(2 * 60))
        bb.plain('Installation status: Loading the kernel, initrd and basic drivers...')

        self.target.expect(self.console,
                           r'Welcome to (?:\x1b\[[0-9;]*m)*Agama(?:\x1b\[[0-9;]*m)* installer version',
                           timeout=(100 * 60))
        bb.plain('Installation status: Agama Installer has successfully booted...')

        self.target.expect(self.console,
                           r'.*agama.*login:.*',
                           timeout=(30))
        self.target.sendline(self.console, 'root')

        self.target.expect(self.console,
                           r'Password:\s*$',
                           timeout=(60))
        self.target.sendline(self.console, 'unsafe')

        self.target.expect(self.console,
                           r'\s*Have a lot of fun\.*\s*$',
                           timeout=(10 * 60))
        bb.plain('Installation status: Logged into Agama installer as root...')

        self.target.expect(self.console,
                           r'(?:\x1b\[[0-9;]*m)*[A-Za-z0-9._:-]+:~ #(?:\x1b\[[0-9;]*m)*',
                           timeout=(60))

        self.target.sendline(self.console, '\nagama config validate /run/initramfs/live/profile.json')

        self.target.expect(self.console,
                           r'(?:\x1b\[[0-9;]*m)*\s*The profile is valid\.(?:\x1b\[[0-9;]*m)*\s*',
                           timeout=(10 * 60))

        bb.plain('Installation status: JSON profile provided is valid...')

        self.target.sendline(self.console, '\nagama config load /run/initramfs/live/profile.json')

        self.target.expect(self.console,
                           r'(?:\x1b\[[0-9;]*m)*\s*The profile is valid\.(?:\x1b\[[0-9;]*m)*\s*',
                           timeout=(10 * 60))

        bb.plain('Installation status: JSON profile is loaded for installation...')

        bb.plain('Installation status: Initiating installation...')

        self.target.sendline(self.console, '\nagama install')

        self.target.expect(self.console,
                           r'(?:\x1b\[[0-9;]*m)*\s*Prepare disks(?:\x1b\[[0-9;]*m)*\s*',
                           timeout=(1 * 60 * 60))

        bb.plain('Installation status: Preparing disks...')

        self.target.expect(self.console,
                           r'(?:\x1b\[[0-9;]*m)*\s*Install software(?:\x1b\[[0-9;]*m)*\s*',
                           timeout=(1 * 60 * 60))

        bb.plain('Installation status: Installing software...')

        self.target.expect(self.console,
                           r'(?:\x1b\[[0-9;]*m)*\s*Configure the system(?:\x1b\[[0-9;]*m)*\s*',
                           timeout=(6 * 60 * 60))

        bb.plain('Installation status: Configuring the system...')

        self.target.expect(self.console,
                           r'(?:\x1b\[[0-9;]*m)*[A-Za-z0-9._:-]+:~ #(?:\x1b\[[0-9;]*m)*',
                           timeout=(6 * 60 * 60))

        self.target.sendline(self.console, '\nagama finish')

        bb.plain('Installation status: Finishing the installation...')

        self.target.expect(self.console,
                           r'(?:\x1b\[[0-9;]*m)*\s*openSUSE Leap 16.0(?:\x1b\[[0-9;]*m)*\s*',
                           timeout=(6 * 60 * 60))

        self.target.sendline(self.console, '0')

        # Waiting till the installation is finished.
        self.target.transition('linux', timeout=(2 * 60 * 60))

        bb.plain('Installation status: openSUSE installation finished successfully.')

    @OETestDepends(['arm_systemready_opensuse_unattended.SystemReadyOpenSUSEUnattendedTest.test_opensuse_unattended'])
    def test_linux_sniff(self):
        systemready_acs_version = self.td.get("PV_ACS")
        systemready_acs_tag = self.td.get("ARM_SYSTEMREADY_DEVICETREE_ACS_TAG")
        test_runner = LinuxSniffUtils(target=self.target, prompt=r"user@([A-Za-z0-9._-]+):~>", pkg_mgr='zypper', systemready_acs_version=systemready_acs_version, systemready_acs_tag=systemready_acs_tag)
        test_runner.run_linux_sniff()
