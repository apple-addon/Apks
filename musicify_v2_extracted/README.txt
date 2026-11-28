musicify_v2.apk — full extraction
=================================

Source APK : /root/Apks/musicify_v2.apk
Package    : com.apple.android.music
Version    : 7.0.3 (versionCode 1626)
minSdk 30 / targetSdk 36
DEX        : classes.dex, classes2.dex, classes3.dex, classes4.dex

Folders
-------
raw/      Exact ZIP contents, byte-for-byte. 5,331 files.
          Includes classes*.dex, AndroidManifest.xml (binary), resources.arsc,
          assets/, lib/, META-INF/, res/ (binary XML), unknown files.

apktool/  Apktool 2.12.1 decode. 593 MB.
          AndroidManifest.xml (text), apktool.yml, res/ (4,381 decoded XML,
          incl. 1,778 layouts), assets/, lib/ (25 .so), original/,
          unknown/, smali/ + smali_classes2/3/4/ (41,870 .smali files).

jadx/     JADX 1.5.7 decompile. 356 MB, 24,565 .java files + 5,633 resources.
          jadx.log contains the run log; 426 per-class decompile errors.
          Those classes are still fully present in apktool/smali*.

Notes
-----
- No ProGuard/R8 mapping file exists inside the APK, so library/app class
  names remain obfuscated (a, b, A0, ...). No mapping = no full deobfuscation.
- Nothing was removed or skipped: raw/ is the authoritative full copy.
- DRM/playback secrets are not stored in the APK; radio keys are fetched at
  runtime from Apple's license service.

Added
-----
jadx-deobf/   Second JADX pass with --deobf --show-bad-code.
              24,565 .java files, 15,495 obfuscated classes renamed to
              unique C###### names; real app class names preserved
              (RadioFragment, LibraryFragment, ListenNow, etc.).
              jadx-deobf.log has the run log; 426 per-class errors (same as
              the plain pass, all covered by smali).

MANIFEST.txt  Every raw file with its size.
DEX_INFO.txt  Per-dex class/field/method counts.
NATIVE_INFO.txt  25 native libs, sizes and dynamic symbol counts.
SCREENS.txt   Radio / Library / Listen Now source and layout index.

Naming pass
-----------
jadx-named/      Third JADX pass: --deobf --show-bad-code
                 --use-source-name-as-class-name-alias always
                 --deobf-cfg-file jadx-named.jobf --deobf-cfg-file-mode read-or-save
                 24,565 .java files. The 15,495 generated names are mostly
                 synthetic lambdas; the SourceFile in this APK is the generic
                 "MusicApp", so no extra original names could be recovered.

jadx-named.jobf  Complete 33,757-line class mapping (obfuscated -> generated).

AUDIT.txt        Encryption/obfuscation/accessibility audit with evidence.

Fallback pass
-------------
jadx-fallback/  --decompilation-mode fallback --show-bad-code.
                24,567 .java files, exit 0, no decompile errors: methods that
                failed restructuring now appear as raw instructions instead of
                being omitted.
CLASS_HINTS.tsv Context for every C* class: original obfuscated FQCN, kind,
                synthetic flag, superclass, interface, public methods, path.
SEMANTIC_MAP.tsv  Best-effort alias candidates (informational only).
