require arm-systemready-linux-distros.inc

# The Rocky Linux project does not provide a license manifest for the distributed ISO images.
# The following list only contains the SPDX license identifiers found on the rpm
# packages from the Rocky Linux minimal ISO image and is not exhaustive.
# For more information about Rocky Linux licensing, refer to
# https://rockylinux.org/legal/licensing.

LICENSE = "0BSD & AFL-2.1 & AGPL-3.0-only & AGPL-3.0-or-later \
           & AMD-newlib & Apache-2.0 & Apache-2.0-with-LLVM-exception \
           & APSL-2.0 & Artistic-1.0-Perl & Artistic-2.0 \
           & blessing & BSL-1.0 \
           & BSD-1-Clause & BSD-2-Clause & BSD-2-Clause-Darwin \
           & BSD-3-Clause & BSD-3-Clause-Clear & BSD-3-Clause-Modification \
           & BSD-4-Clause & BSD-4-Clause-UC \
           & Brian-Gladman-2-Clause \
           & CC-BY-3.0 & CC-BY-4.0 & CC-BY-SA-4.0 & CC0-1.0 \
           & CDDL-1.0 & CMU-Mach & CMU-Mach-nodoc \
           & copyleft-next-0.3.1 \
           & curl & dtoa \
           & EUPL-1.1 & EUPL-1.2 \
           & FTL & FSFAP & FSFUL & FSFULLR & FSFULLRWD \
           & GFDL-1.1-only & GFDL-1.1-or-later \
           & GFDL-1.2-or-later & GFDL-1.2-no-invariants-only \
           & GFDL-1.3 & GFDL-1.3-only & GFDL-1.3-or-later \
           & GFDL-1.3-invariants-or-later & GFDL-1.3-no-invariants-or-later \
           & GPL-1.0-only & GPL-1.0-or-later \
           & GPL-2.0-only & GPL-2.0-or-later \
           & GPL-2.0-with-font-exception \
           & GPL-2.0-with-GCC-exception \
           & GPL-2.0-with-classpath-exception \
           & GPL-2.0-with-Linux-syscall-note \
           & GPL-3.0-only & GPL-3.0-or-later \
           & GPL-3-with-bison-exception \
           & GPL-3.0-with-GCC-exception \
           & HPND & HPND-Intel & HPND-Markus-Kuhn \
           & HPND-export-US & HPND-export-US-acknowledgement \
           & HPND-export-US-modify & HPND-export2-US \
           & HPND-merchantability-variant & HPND-sell-variant \
           & IJG & Info-ZIP & Inner-Net-2.0 \
           & Interbase-1.0 & ISC & ISC-Veillard \
           & Linux-OpenIB & Linux-man-pages-copyleft \
           & Linux-man-pages-copyleft-2-para \
           & LGPL-2.0-only & LGPL-2.0-or-later \
           & LGPL-2.1-only & LGPL-2.1-or-later \
           & LGPL-3.0-only & LGPL-3.0-or-later \
           & libtiff & LPPL-1.3a \
           & MIT & MIT-CMU & MIT-open-group & MIT-Modern-Variant \
           & MPL-1.1 & MPL-2.0 \
           & NCSA & NIST-PD & NPL-1.1 & NTP \
           & OAR & OFL-1.1 & OFL-1.1-RFN \
           & OLDAP-2.8 \
           & OPUBL-1.0 & PostgreSQL \
           & PSF-2.0 & Python-2.0.1 \
           & Sendmail & SGI-B-2.0 \
           & SISSL & Sleepycat & SMLNJ \
           & SSH-OpenSSH & ssh-keyscan \
           & TGPPL-1.0 \
           & Unicode-DFS-2015 & Unicode-DFS-2016 \
           & Unlicense & Vim & W3C \
           & X11 & X11-distribute-modifications-variant \
           & Zlib & zlib-acknowledgement \
           & ZPL-2.1"

LIC_FILES_CHKSUM = "\
file://${COMMON_LICENSE_DIR}/GPL-1.0-only;md5=e9e36a9de734199567a4d769498f743d \
file://${COMMON_LICENSE_DIR}/GPL-1.0-or-later;md5=30c0b8a5048cc2f4be5ff15ef0d8cf61 \
file://${COMMON_LICENSE_DIR}/GPL-2.0-only;md5=801f80980d171dd6425610833a22dbe6 \
file://${COMMON_LICENSE_DIR}/GPL-2.0-or-later;md5=fed54355545ffd980b814dab4a3b312c \
file://${COMMON_LICENSE_DIR}/GPL-2.0-with-font-exception;md5=bf93e21a513f6f923474e62fb920434d \
file://${COMMON_LICENSE_DIR}/GPL-2.0-with-GCC-exception;md5=14c42911132e8c9008911385aede6449 \
file://${COMMON_LICENSE_DIR}/GPL-2.0-with-classpath-exception;md5=6133e6794362eff6641708cfcc075b80 \
file://${COMMON_LICENSE_DIR}/GPL-2.0-with-Linux-syscall-note;md5=0bad96c422c41c3a94009dcfe1bff992 \
file://${COMMON_LICENSE_DIR}/GPL-3.0-only;md5=c79ff39f19dfec6d293b95dea7b07891 \
file://${COMMON_LICENSE_DIR}/GPL-3.0-or-later;md5=1c76c4cc354acaac30ed4d5eefea7245 \
file://${COMMON_LICENSE_DIR}/GPL-3-with-bison-exception;md5=6e1bac3dc21fcc4fa049cf5c407eb7a2 \
file://${COMMON_LICENSE_DIR}/GPL-3.0-with-GCC-exception;md5=aef5f35c9272f508be848cd99e0151df \
file://${COMMON_LICENSE_DIR}/LGPL-2.0-only;md5=9427b8ccf5cf3df47c29110424c9641a \
file://${COMMON_LICENSE_DIR}/LGPL-2.0-or-later;md5=6d2d9952d88b50a51a5c73dc431d06c7 \
file://${COMMON_LICENSE_DIR}/LGPL-2.1-only;md5=1a6d268fd218675ffea8be556788b780 \
file://${COMMON_LICENSE_DIR}/LGPL-2.1-or-later;md5=2a4f4fd2128ea2f65047ee63fbca9f68 \
file://${COMMON_LICENSE_DIR}/LGPL-3.0-only;md5=bfccfe952269fff2b407dd11f2f3083b \
file://${COMMON_LICENSE_DIR}/LGPL-3.0-or-later;md5=c51d3eef3be114124d11349ca0d7e117 \
file://${COMMON_LICENSE_DIR}/0BSD;md5=f667a3c3830a55a17ec3067709f4526c \
file://${COMMON_LICENSE_DIR}/BSD-2-Clause;md5=cb641bc04cda31daea161b1bc15da69f \
file://${COMMON_LICENSE_DIR}/BSD-3-Clause;md5=550794465ba0ec5312d6919e203a55f9 \
file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Modification;md5=27b46022df7bdef61a1e404fc3573f83 \
file://${COMMON_LICENSE_DIR}/BSD-4-Clause;md5=624d9e67e8ac41a78f6b6c2c55a83a2b \
file://${COMMON_LICENSE_DIR}/BSD-4-Clause-UC;md5=1da3cf8ad50cd8d5d1de3cfc53196d01 \
file://${COMMON_LICENSE_DIR}/Artistic-2.0;md5=8bbc66f0ba93cec26ef526117e280266 \
file://${COMMON_LICENSE_DIR}/Artistic-1.0-Perl;md5=8feedd169dbd5738981843bd7d931f9f \
file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10 \
file://${COMMON_LICENSE_DIR}/Apache-2.0-with-LLVM-exception;md5=0bcd48c3bdfef0c9d9fd17726e4b7dab \
file://${COMMON_LICENSE_DIR}/Zlib;md5=87f239f408daca8a157858e192597633 \
file://${COMMON_LICENSE_DIR}/zlib-acknowledgement;md5=c76c64e2cf99efcfb5e2b26aa86b12e6 \
file://${COMMON_LICENSE_DIR}/Sleepycat;md5=1cbb64231c94198653282f3ccab88ffb \
file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302 \
file://${COMMON_LICENSE_DIR}/MIT-open-group;md5=a7c50bba311e4b09d48a526eedcef837 \
file://${COMMON_LICENSE_DIR}/MIT-Modern-Variant;md5=272dea2b67586002978254bc04648ab2 \
file://${COMMON_LICENSE_DIR}/Unlicense;md5=7246f848faa4e9c9fc0ea91122d6e680 \
file://${COMMON_LICENSE_DIR}/ISC;md5=f3b90e78ea0cffb20bf5cca7947a896d \
file://${COMMON_LICENSE_DIR}/AFL-2.1;md5=e40039b90e182a056bcd9ad3e47ddd71 \
file://${COMMON_LICENSE_DIR}/AGPL-3.0-only;md5=73f1eb20517c55bf9493b7dd6e480788 \
file://${COMMON_LICENSE_DIR}/AGPL-3.0-or-later;md5=a4af3f9f0c0fc9de318e4df46665906e \
file://${COMMON_LICENSE_DIR}/FSFAP;md5=232368338ef6dc99de71c2e05ff12176 \
file://${COMMON_LICENSE_DIR}/MPL-1.1;md5=1d38e87ed8d522c49f04e1efe0fab3ab \
file://${COMMON_LICENSE_DIR}/MPL-2.0;md5=815ca599c9df247a0c7f619bab123dad \
file://${COMMON_LICENSE_DIR}/CC-BY-3.0;md5=dfa02b5755629022e267f10b9c0a2ab7 \
file://${COMMON_LICENSE_DIR}/CC-BY-4.0;md5=9b33bbd06fb58995fb0e299cd38d1838 \
file://${COMMON_LICENSE_DIR}/CC-BY-SA-4.0;md5=4084714af41157e38872e798eb3fe1b1 \
file://${COMMON_LICENSE_DIR}/CC0-1.0;md5=0ceb3372c9595f0a8067e55da801e4a1 \
file://${COMMON_LICENSE_DIR}/NCSA;md5=1b5fdec70ee13ad8a91667f16c1959d7 \
file://${COMMON_LICENSE_DIR}/APSL-2.0;md5=f9e4701d9a216a87ba145bbe25f54c58 \
file://${COMMON_LICENSE_DIR}/IJG;md5=d9fc5ebaa95c14466091d25e0d34e688 \
file://${COMMON_LICENSE_DIR}/Sendmail;md5=8037c42e05a5d4bfce06a44729fb6f1a \
file://${COMMON_LICENSE_DIR}/blessing;md5=d5407b61870d6dc19d0bdc04ae4cc654 \
file://${COMMON_LICENSE_DIR}/NTP;md5=0926fd147301b2a65e45e21adb3a6f14 \
file://${COMMON_LICENSE_DIR}/BSL-1.0;md5=65a7df9ad57aacf825fd252c4c33288c \
file://${COMMON_LICENSE_DIR}/GFDL-1.1-or-later;md5=03322744a1a73f36ebf29f98cced39a4 \
file://${COMMON_LICENSE_DIR}/GFDL-1.2-or-later;md5=9f58808219e9a42ff1228309d6f83dc6 \
file://${COMMON_LICENSE_DIR}/GFDL-1.3;md5=1083add59b39991c748ea70a92166959 \
file://${COMMON_LICENSE_DIR}/GFDL-1.3-or-later;md5=e0771ae6a62dc8a2e50b1d450fea66b7 \
file://${COMMON_LICENSE_DIR}/GFDL-1.3-no-invariants-or-later;md5=e0771ae6a62dc8a2e50b1d450fea66b7 \
file://${COMMON_LICENSE_DIR}/NPL-1.1;md5=f9c017c062c1b02462efb915d9f2cb63 \
file://${COMMON_LICENSE_DIR}/libtiff;md5=b99383975855adc28712577c9cd56485 \
file://${COMMON_LICENSE_DIR}/Vim;md5=676d28582e2dca824e7e309a9865eeb1 \
file://${COMMON_LICENSE_DIR}/curl;md5=f7adb1397db248527ffed14d947e445c \
file://${COMMON_LICENSE_DIR}/EUPL-1.1;md5=3f12b8134016fd7ba5a010afd690abaa \
file://${COMMON_LICENSE_DIR}/OFL-1.1;md5=fac3a519e5e9eb96316656e0ca4f2b90 \
file://${COMMON_LICENSE_DIR}/OFL-1.1-RFN;md5=2680fce30f17e5fed9bcebd9336e5b78 \
file://${COMMON_LICENSE_DIR}/FTL;md5=f0bf6b09ee8b02121ed10709d9e49d8b \
file://${COMMON_LICENSE_DIR}/Info-ZIP;md5=83a1c8ea099b3b58beb6e55dcbe4c15f \
file://${COMMON_LICENSE_DIR}/Interbase-1.0;md5=f65304bc0e87e6700fe1e4ab5affdc6f \
file://${COMMON_LICENSE_DIR}/Unicode-DFS-2016;md5=907371994d651afe53e98adc27824669 \
file://${COMMON_LICENSE_DIR}/SISSL;md5=fded06bff75eb4a2899bd051e2e128f5 \
file://${COMMON_LICENSE_DIR}/LPPL-1.3a;md5=8e2e8e1428b39cd78927c2ad28734ff7 \
file://${COMMON_LICENSE_DIR}/SGI-B-2.0;md5=5f5dd7bd973dff1594131b1e9c7981f1 \
file://${COMMON_LICENSE_DIR}/PSF-2.0;md5=76c1502273262a5ebefb50dfb20d7c4f \
file://${COMMON_LICENSE_DIR}/X11;md5=87f08485cf6ba3c63a00eda8ecba7f1d \
file://${COMMON_LICENSE_DIR}/OLDAP-2.8;md5=bb28ada4fbb5c3f52c233899b2e410a5 \
file://${COMMON_LICENSE_DIR}/PostgreSQL;md5=a9c78964f52e27f4c01140a1a16da8e2 \
file://${COMMON_LICENSE_DIR}/OPUBL-1.0;md5=99367d4750dbf0ae6cc74209ddd52f6d \
file://${COMMON_LICENSE_DIR}/AMD-newlib;md5=468af53ba3709485581b835c3144bc47 \
file://${COMMON_LICENSE_DIR}/Brian-Gladman-2-Clause;md5=e6c1b2a8e1473cb07da49cbf8ee9473d \
file://${COMMON_LICENSE_DIR}/BSD-1-Clause;md5=fb195e1b4b5cc0cb2c17c5a4fd793cd8 \
file://${COMMON_LICENSE_DIR}/BSD-2-Clause-Darwin;md5=0251eaec1188b20d9a72c502ecfdda1b \
file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a \
file://${COMMON_LICENSE_DIR}/CDDL-1.0;md5=d63dcc9297f2efd6c18d1e560b807bc6 \
file://${COMMON_LICENSE_DIR}/CMU-Mach;md5=cf408d61106c47b36709bc34a6a11b06 \
file://${COMMON_LICENSE_DIR}/CMU-Mach-nodoc;md5=05889c72562f06247a60566567778858 \
file://${COMMON_LICENSE_DIR}/copyleft-next-0.3.1;md5=963c6a9e5347d93674eda37494dee7f8 \
file://${COMMON_LICENSE_DIR}/dtoa;md5=be6fc1d823096aae1cf8ef94b3993684 \
file://${COMMON_LICENSE_DIR}/EUPL-1.2;md5=41fa1e32337666d37d19786aebbf3923 \
file://${COMMON_LICENSE_DIR}/FSFUL;md5=dc74327e8d4dca295527a090d2af4ba4 \
file://${COMMON_LICENSE_DIR}/FSFULLR;md5=f0aa4b452548cc5d53a7772a9a90b3c0 \
file://${COMMON_LICENSE_DIR}/FSFULLRWD;md5=546c2b17f1a20be593935a4babd275f2 \
file://${COMMON_LICENSE_DIR}/GFDL-1.1-only;md5=03322744a1a73f36ebf29f98cced39a4 \
file://${COMMON_LICENSE_DIR}/GFDL-1.2-no-invariants-only;md5=9f58808219e9a42ff1228309d6f83dc6 \
file://${COMMON_LICENSE_DIR}/GFDL-1.3-invariants-or-later;md5=e0771ae6a62dc8a2e50b1d450fea66b7 \
file://${COMMON_LICENSE_DIR}/GFDL-1.3-only;md5=e0771ae6a62dc8a2e50b1d450fea66b7 \
file://${COMMON_LICENSE_DIR}/HPND;md5=faa364b3e3c6db0f74cc0e704ddf6b9c \
file://${COMMON_LICENSE_DIR}/HPND-export-US;md5=b6405a09c65be809fe8255dce3147729 \
file://${COMMON_LICENSE_DIR}/HPND-export-US-acknowledgement;md5=0d0dfdb8d027eefaf2a4a039622e5077 \
file://${COMMON_LICENSE_DIR}/HPND-export-US-modify;md5=432f6d5a8810035526dcbd74ff2b6c9d \
file://${COMMON_LICENSE_DIR}/HPND-export2-US;md5=72c547a8cd0cea28b7dd6357f44e9c9a \
file://${COMMON_LICENSE_DIR}/HPND-Intel;md5=8c2ad6eda88a19cd687fb39b18d2a381 \
file://${COMMON_LICENSE_DIR}/HPND-Markus-Kuhn;md5=5a1d801548c23958ccd88a8b268884f3 \
file://${COMMON_LICENSE_DIR}/HPND-merchantability-variant;md5=d948969d402c1792f21b497addfd87c2 \
file://${COMMON_LICENSE_DIR}/HPND-sell-variant;md5=2a45f725f5ea99a831c06aa6be09f368 \
file://${COMMON_LICENSE_DIR}/Inner-Net-2.0;md5=f179e6175372e6e2c06b6c2794a1a478 \
file://${COMMON_LICENSE_DIR}/ISC-Veillard;md5=250ec29b2decd76847fe880e5c0e83e4 \
file://${COMMON_LICENSE_DIR}/Linux-man-pages-copyleft;md5=173b960c686ff2d26f043ddaeb63f6ce \
file://${COMMON_LICENSE_DIR}/Linux-man-pages-copyleft-2-para;md5=1cafc230857da5e43f3d509c425d3c64 \
file://${COMMON_LICENSE_DIR}/Linux-OpenIB;md5=448c42d4ca4be6f8fb40e0620c8b145f \
file://${COMMON_LICENSE_DIR}/MIT-CMU;md5=91b70218e0db8e063ed88cd532cb801d \
file://${COMMON_LICENSE_DIR}/NIST-PD;md5=e3cdd21422615e65cfb61d66efb6695b \
file://${COMMON_LICENSE_DIR}/OAR;md5=2574c2cdf097d0fab1203762469ea2ee \
file://${COMMON_LICENSE_DIR}/Python-2.0.1;md5=8be2c269848c9d3043b76f2367c5c18a \
file://${COMMON_LICENSE_DIR}/SMLNJ;md5=0a05801c8261ddd5a92e1d9b764d5ad3 \
file://${COMMON_LICENSE_DIR}/ssh-keyscan;md5=b195ba35061e1e01334392047ccb0da5 \
file://${COMMON_LICENSE_DIR}/SSH-OpenSSH;md5=3af632aae8cf01feb6ce2ed44bb7ed2e \
file://${COMMON_LICENSE_DIR}/TGPPL-1.0;md5=1be547628b0c0cf4022622da86257bce \
file://${COMMON_LICENSE_DIR}/Unicode-DFS-2015;md5=0cf627bfee18ca2ff60e2988ac0feab0 \
file://${COMMON_LICENSE_DIR}/W3C;md5=4b1d0384b406508a63e51f7c69687700 \
file://${COMMON_LICENSE_DIR}/X11-distribute-modifications-variant;md5=c2e3edd9db5f153aea61684e5b37cfbf \
file://${COMMON_LICENSE_DIR}/ZPL-2.1;md5=5166e505dd5e2073ab1f97b1a6b31755 \
"

ARM_SYSTEMREADY_LINUX_DISTRO_INSTALL_SIZE = "10240"
DISTRO_TEST_NAME = "rocky" 
PARTITION_NUM = "3"

TEST_SUITES = "${@oe.utils.vartrue("DISTRO_UNATTENDED_INST_TESTS", "arm_systemready_rocky_unattended", "", d)}"

ISO_LABEL = "${@oe.utils.vartrue("DISTRO_UNATTENDED_INST_TESTS", "Rocky-10-1-aarch64-dvd", "", d)}"
BOOT_CATALOG = "${@oe.utils.vartrue("DISTRO_UNATTENDED_INST_TESTS", "boot.catalog", "", d)}"
BOOT_IMAGE = "${@oe.utils.vartrue("DISTRO_UNATTENDED_INST_TESTS", "EFI/BOOT/BOOTAA64.EFI", "", d)}"
EFI_IMAGE = "${@oe.utils.vartrue("DISTRO_UNATTENDED_INST_TESTS", "images/efiboot.img", "", d)}"

PV = "10.1"
SRC_URI = "\
    https://download.rockylinux.org/pub/rocky/${PV}/isos/aarch64/Rocky-${PV}-aarch64-minimal.iso;unpack=0;downloadfilename=${ISO_IMAGE_NAME}.iso;name=rocky_iso_image \
    file://unattended-boot-conf/Rocky/ks.cfg\
    "
SRC_URI[rocky_iso_image.sha256sum]="8256689e8043a084da4ed0f1465d24d71ccbaa32b78db77c2efa82291b4e49b1"

IMAGE_INSTALL:append = " dhcpcd"

modifyiso() {
    UNATTENDED_CONF_DIR="${UNPACKDIR}/unattended-boot-conf/Rocky"
    cp "${UNATTENDED_CONF_DIR}/ks.cfg" ${EXTRACTED_ISO_TEMP_DIR}
    sed -i 's/set default="1"/set default="0"/g' "${EXTRACTED_ISO_TEMP_DIR}/EFI/BOOT/grub.cfg"
    sed -i 's/set timeout=60/set timeout=0/g' "${EXTRACTED_ISO_TEMP_DIR}/EFI/BOOT/grub.cfg"
    sed -i "0,/vmlinuz/s|vmlinuz|vmlinuz inst.ks=hd:LABEL=Rocky-10-1-aarch64-dvd:/ks.cfg|" \
        "${EXTRACTED_ISO_TEMP_DIR}/EFI/BOOT/grub.cfg"
}
