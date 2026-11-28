package com.google.firebase.crashlytics.ndk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class JniNativeApi implements Fg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f55555b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.firebase.crashlytics.ndk.c f55556c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f55557a;

    static {
            com.google.firebase.crashlytics.ndk.c r0 = new com.google.firebase.crashlytics.ndk.c
            r0.<init>()
            com.google.firebase.crashlytics.ndk.JniNativeApi.f55556c = r0
            java.lang.String r0 = "crashlytics"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.UnsatisfiedLinkError -> Le
            r0 = 1
            goto L13
        Le:
            r0 = move-exception
            r0.getLocalizedMessage()
            r0 = 0
        L13:
            com.google.firebase.crashlytics.ndk.JniNativeApi.f55555b = r0
            return
    }

    public JniNativeApi(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f55557a = r1
            return
    }

    @android.annotation.TargetApi(21)
    public static void a(java.util.ArrayList r5, android.content.pm.PackageInfo r6) {
            android.content.pm.ApplicationInfo r0 = r6.applicationInfo
            java.lang.String[] r1 = r0.splitSourceDirs
            if (r1 == 0) goto L9
            java.util.Collections.addAll(r5, r1)
        L9:
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r0.dataDir
            long r2 = r6.getLongVersionCode()
            java.lang.String r6 = java.lang.Long.toString(r2)
            java.lang.String r2 = "files/splitcompat/"
            java.lang.String r3 = "/verified-splits"
            java.lang.String r6 = F9.j.c(r2, r6, r3)
            r1.<init>(r0, r6)
            boolean r6 = r1.exists()
            java.lang.String r0 = "FirebaseCrashlytics"
            r2 = 3
            if (r6 != 0) goto L30
            r1.getAbsolutePath()
            android.util.Log.isLoggable(r0, r2)
            return
        L30:
            com.google.firebase.crashlytics.ndk.c r6 = com.google.firebase.crashlytics.ndk.JniNativeApi.f55556c
            java.io.File[] r6 = r1.listFiles(r6)
            r3 = 0
            if (r6 != 0) goto L3b
            java.io.File[] r6 = new java.io.File[r3]
        L3b:
            r1.getAbsolutePath()
            android.util.Log.isLoggable(r0, r2)
            int r1 = r6.length
        L42:
            if (r3 >= r1) goto L56
            r4 = r6[r3]
            r4.getName()
            android.util.Log.isLoggable(r0, r2)
            java.lang.String r4 = r4.getAbsolutePath()
            r5.add(r4)
            int r3 = r3 + 1
            goto L42
        L56:
            return
    }

    private native boolean nativeInit(java.lang.String[] r1, java.lang.Object r2);

    public final boolean b(android.content.res.AssetManager r9, java.lang.String r10) {
            r8 = this;
            java.lang.String r0 = android.os.Build.CPU_ABI
            java.lang.String r1 = "arm"
            java.lang.String r2 = "arm64"
            android.content.Context r3 = r8.f55557a
            android.content.pm.PackageManager r4 = r3.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r3 = r3.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r5 = 9216(0x2400, float:1.2914E-41)
            android.content.pm.PackageInfo r3 = r4.getPackageInfo(r3, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r5 = 10
            r4.<init>(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            android.content.pm.ApplicationInfo r6 = r3.applicationInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r6 = r6.sourceDir     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r4.add(r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            a(r4, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            android.content.pm.ApplicationInfo r6 = r3.applicationInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String[] r6 = r6.sharedLibraryFiles     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            if (r6 == 0) goto L30
            java.util.Collections.addAll(r4, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
        L30:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r6.<init>(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.io.File r5 = new java.io.File     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            android.content.pm.ApplicationInfo r7 = r3.applicationInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r7 = r7.nativeLibraryDir     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r5.<init>(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.io.File r5 = r5.getParentFile()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            if (r5 == 0) goto L75
            java.io.File r7 = new java.io.File     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r7.<init>(r5, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r7 = r7.getPath()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r6.add(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            boolean r7 = r0.startsWith(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            if (r7 == 0) goto L63
            java.io.File r1 = new java.io.File     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r1.<init>(r5, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r1 = r1.getPath()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r6.add(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            goto L75
        L63:
            boolean r2 = r0.startsWith(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            if (r2 == 0) goto L75
            java.io.File r2 = new java.io.File     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r2.<init>(r5, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r1 = r2.getPath()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r6.add(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
        L75:
            java.util.Iterator r1 = r4.iterator()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
        L79:
            boolean r2 = r1.hasNext()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            if (r2 == 0) goto La5
            java.lang.Object r2 = r1.next()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r2 = (java.lang.String) r2     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r5 = ".apk"
            boolean r5 = r2.endsWith(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            if (r5 == 0) goto L79
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r5.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r5.append(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r2 = "!/lib/"
            r5.append(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r5.append(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r2 = r5.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r6.add(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            goto L79
        La5:
            java.lang.String r0 = "java.library.path"
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r6.add(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            android.content.pm.ApplicationInfo r0 = r3.applicationInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r0 = r0.nativeLibraryDir     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r6.add(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r0 = java.io.File.pathSeparator     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r1 = android.text.TextUtils.join(r0, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String r0 = android.text.TextUtils.join(r0, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld9
            r1 = 0
            r2 = r0[r1]
            r3 = 1
            r0 = r0[r3]
            boolean r4 = com.google.firebase.crashlytics.ndk.JniNativeApi.f55555b
            if (r4 == 0) goto Ld8
            java.lang.String[] r10 = new java.lang.String[]{r2, r0, r10}
            boolean r8 = r8.nativeInit(r10, r9)
            if (r8 == 0) goto Ld8
            return r3
        Ld8:
            return r1
        Ld9:
            r8 = move-exception
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            r9.<init>(r8)
            throw r9
    }
}
