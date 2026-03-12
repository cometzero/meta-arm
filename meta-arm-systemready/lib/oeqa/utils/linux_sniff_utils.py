import re
import time


class LinuxSniffUtils:
    def __init__(self, target, prompt, pkg_mgr, systemready_acs_version, systemready_acs_tag):
        self.target = target
        self.console = self.target.DEFAULT_CONSOLE
        self.prompt = prompt
        self.pkg_mgr = pkg_mgr
        self.systemready_acs_version = systemready_acs_version
        self.systemready_acs_tag = systemready_acs_tag

    def _run_cmd(self, cmd, sudo_perm, timeout):
        if sudo_perm:
            cmd = f'echo "unsafe" | sudo -S {cmd}'
        self.target.sendline(self.console, cmd)
        self.target.expect(self.console, self.prompt, timeout)
        output = self.target.before(self.console).decode()

        self.target.sendline(self.console, "echo $?")
        self.target.expect(self.console, self.prompt, timeout=30)
        output_str = self.target.before(self.console).decode()
        output_code = int(re.search(r'\b(\d+)\b', output_str).group(1))

        return output_code, output
    
    def _ca_update_command(self):
        if self.pkg_mgr=="dnf":
            return 'update-ca-trust'
        return 'update-ca-certificates'

    def run_linux_sniff(self):
        self.target.sendline(self.console, 'user')
        self.target.expect(self.console, 'Password:', timeout=120)
        self.target.sendline(self.console, 'unsafe')
        self.target.expect(self.console, self.prompt, timeout=240)
        time.sleep(5 * 60)

        self._run_cmd('mkdir -p ~/os-logs', False, timeout=60)

        script_url = f"https://github.com/ARM-software/arm-systemready/raw/{self.systemready_acs_tag}/SystemReady-devicetree-band/Yocto/meta-woden/recipes-acs/install-files/files"
        commands = [
            (self._ca_update_command(), True),
            ('dmesg', True),
            ('lspci -vvv', False),
            ('lscpu', False),
            ('lsblk', False),
            ('dmidecode', True),
            ('uname -a', False),
            ('cat /etc/os-release', False),
            ('efibootmgr', True),
            ('cp -r /sys/firmware ~/firmware || true', True),  # Force exit code to 0 to suppress known warning linked to illegal lseek
            ('tar czf ~/sys-firmware.tar.gz ~/firmware', True),
            (f'wget --quiet --timeout=5 --tries=20 --retry-on-host-error --retry-connrefused {script_url}/read_write_check_blk_devices.py', False),
            ('python3 -u read_write_check_blk_devices.py | tee ~/boot_sources.log', False),
            (f'wget --quiet --timeout=5 --tries=20 --retry-on-host-error --retry-connrefused -O - "{script_url}/ethtool-test.py" | sed \'s/"ip route get 8.8.8.8"/f"dhclient -r {{intrf}}; dhclient {{intrf}}; ip route get 8.8.8.8"/g\' > ethtool-test.py', False),
            ('python3 -u ethtool-test.py | tee ~/ethtool_test.log', True),
            ('cp ~/sys-firmware.tar.gz ~/ethtool_test.log ~/boot_sources.log ~/os-logs/', False),
            ('sync', False)
        ]

        for cmd, sudo_perm in commands:
            output_code, output = self._run_cmd(cmd, sudo_perm, timeout=(20*60))
            if output_code != 0:
                bb.warn(f"{cmd} failed: {output}")
