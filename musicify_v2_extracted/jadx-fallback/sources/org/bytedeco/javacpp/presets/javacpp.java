package org.bytedeco.javacpp.presets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Properties(global = "org.bytedeco.javacpp.presets.javacpp", value = {@org.bytedeco.javacpp.annotation.Platform(compiler = {"cpp11"}), @org.bytedeco.javacpp.annotation.Platform(preload = {"api-ms-win-crt-locale-l1-1-0", "api-ms-win-crt-string-l1-1-0", "api-ms-win-crt-stdio-l1-1-0", "api-ms-win-crt-math-l1-1-0", "api-ms-win-crt-heap-l1-1-0", "api-ms-win-crt-runtime-l1-1-0", "api-ms-win-crt-convert-l1-1-0", "api-ms-win-crt-environment-l1-1-0", "api-ms-win-crt-time-l1-1-0", "api-ms-win-crt-filesystem-l1-1-0", "api-ms-win-crt-utility-l1-1-0", "api-ms-win-crt-multibyte-l1-1-0", "api-ms-win-crt-conio-l1-1-0", "api-ms-win-crt-private-l1-1-0", "api-ms-win-crt-process-l1-1-0", "api-ms-win-core-console-l1-2-0", "api-ms-win-core-string-l1-1-0", "api-ms-win-core-errorhandling-l1-1-0", "api-ms-win-core-timezone-l1-1-0", "api-ms-win-core-file-l1-1-0", "api-ms-win-core-namedpipe-l1-1-0", "api-ms-win-core-handle-l1-1-0", "api-ms-win-core-file-l2-1-0", "api-ms-win-core-heap-l1-1-0", "api-ms-win-core-libraryloader-l1-1-0", "api-ms-win-core-synch-l1-1-0", "api-ms-win-core-processthreads-l1-1-0", "api-ms-win-core-processenvironment-l1-1-0", "api-ms-win-core-datetime-l1-1-0", "api-ms-win-core-localization-l1-2-0", "api-ms-win-core-sysinfo-l1-1-0", "api-ms-win-core-synch-l1-2-0", "api-ms-win-core-console-l1-1-0", "api-ms-win-core-debug-l1-1-0", "api-ms-win-core-rtlsupport-l1-1-0", "api-ms-win-core-processthreads-l1-1-1", "api-ms-win-core-file-l1-2-0", "api-ms-win-core-profile-l1-1-0", "api-ms-win-core-memory-l1-1-0", "api-ms-win-core-util-l1-1-0", "api-ms-win-core-interlocked-l1-1-0", "ucrtbase", "vcruntime140", "vcruntime140_1", "vcruntime140_threads", "msvcp140", "msvcp140_1", "msvcp140_2", "concrt140", "vcomp140", "libomp140.i386", "libomp140.x86_64"}, value = {"windows"}), @org.bytedeco.javacpp.annotation.Platform(preloadpath = {"C:/Program Files (x86)/Microsoft Visual Studio 14.0/VC/redist/x86/Microsoft.VC140.CRT/", "C:/Program Files (x86)/Microsoft Visual Studio 14.0/VC/redist/x86/Microsoft.VC140.OpenMP/", "C:/Program Files (x86)/Windows Kits/10/Redist/ucrt/DLLs/x86/"}, value = {"windows-x86"}), @org.bytedeco.javacpp.annotation.Platform(preloadpath = {"C:/Program Files (x86)/Microsoft Visual Studio 14.0/VC/redist/x64/Microsoft.VC140.CRT/", "C:/Program Files (x86)/Microsoft Visual Studio 14.0/VC/redist/x64/Microsoft.VC140.OpenMP/", "C:/Program Files (x86)/Windows Kits/10/Redist/ucrt/DLLs/x64/"}, value = {"windows-x86_64"})})
public class javacpp implements org.bytedeco.javacpp.LoadEnabled {
    public javacpp() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // org.bytedeco.javacpp.LoadEnabled
    public void init(org.bytedeco.javacpp.ClassProperties r10) {
            r9 = this;
            java.lang.String r9 = "windows-x86"
            java.lang.String r0 = "windows-x86_64"
            java.lang.String r1 = "platform"
            java.lang.String r1 = r10.getProperty(r1)
            java.lang.String r2 = "platform.preloadpath"
            java.util.List r10 = r10.get(r2)
            java.lang.String r2 = "UniversalCRTSdkDir"
            java.lang.String r2 = java.lang.System.getenv(r2)
            java.lang.String r3 = "UCRTVersion"
            java.lang.String r3 = java.lang.System.getenv(r3)
            r4 = 0
            if (r2 == 0) goto L52
            int r5 = r2.length()
            if (r5 <= 0) goto L52
            if (r3 == 0) goto L52
            int r5 = r3.length()
            if (r5 <= 0) goto L52
            r1.getClass()
            java.lang.String r5 = "\\Redist\\"
            boolean r6 = r1.equals(r0)
            if (r6 != 0) goto L49
            boolean r6 = r1.equals(r9)
            if (r6 != 0) goto L3f
            goto L52
        L3f:
            java.lang.String r6 = "\\ucrt\\DLLs\\x86"
            java.lang.String r2 = I3.C1283d.d(r2, r5, r3, r6)
            r10.add(r4, r2)
            goto L52
        L49:
            java.lang.String r6 = "\\ucrt\\DLLs\\x64"
            java.lang.String r2 = I3.C1283d.d(r2, r5, r3, r6)
            r10.add(r4, r2)
        L52:
            java.lang.String r2 = "VCToolsRedistDir"
            java.lang.String r2 = java.lang.System.getenv(r2)
            if (r2 == 0) goto Le2
            int r3 = r2.length()
            if (r3 <= 0) goto Le2
            r1.getClass()
            r3 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lac
            boolean r9 = r1.equals(r9)
            if (r9 != 0) goto L75
            goto Le2
        L75:
            java.lang.String r9 = "\\x86\\Microsoft.VC143.CRT"
            java.lang.String r9 = r2.concat(r9)
            r10.add(r4, r9)
            java.lang.String r9 = "\\x86\\Microsoft.VC143.OpenMP"
            java.lang.String r9 = r2.concat(r9)
            r10.add(r8, r9)
            java.lang.String r9 = "\\x86\\Microsoft.VC142.CRT"
            java.lang.String r9 = r2.concat(r9)
            r10.add(r7, r9)
            java.lang.String r9 = "\\x86\\Microsoft.VC142.OpenMP"
            java.lang.String r9 = r2.concat(r9)
            r10.add(r6, r9)
            java.lang.String r9 = "\\x86\\Microsoft.VC141.CRT"
            java.lang.String r9 = r2.concat(r9)
            r10.add(r5, r9)
            java.lang.String r9 = "\\x86\\Microsoft.VC141.OpenMP"
            java.lang.String r9 = r2.concat(r9)
            r10.add(r3, r9)
            return
        Lac:
            java.lang.String r9 = "\\x64\\Microsoft.VC143.CRT"
            java.lang.String r9 = r2.concat(r9)
            r10.add(r4, r9)
            java.lang.String r9 = "\\x64\\Microsoft.VC143.OpenMP"
            java.lang.String r9 = r2.concat(r9)
            r10.add(r8, r9)
            java.lang.String r9 = "\\x64\\Microsoft.VC142.CRT"
            java.lang.String r9 = r2.concat(r9)
            r10.add(r7, r9)
            java.lang.String r9 = "\\x64\\Microsoft.VC142.OpenMP"
            java.lang.String r9 = r2.concat(r9)
            r10.add(r6, r9)
            java.lang.String r9 = "\\x64\\Microsoft.VC141.CRT"
            java.lang.String r9 = r2.concat(r9)
            r10.add(r5, r9)
            java.lang.String r9 = "\\x64\\Microsoft.VC141.OpenMP"
            java.lang.String r9 = r2.concat(r9)
            r10.add(r3, r9)
        Le2:
            return
    }
}
