package androidx.profileinstaller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends android.content.BroadcastReceiver {

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.profileinstaller.c.InterfaceC0396c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.profileinstaller.ProfileInstallReceiver f33025a;

        public a(androidx.profileinstaller.ProfileInstallReceiver r1) {
                r0 = this;
                r0.<init>()
                r0.f33025a = r1
                return
        }

        @Override // androidx.profileinstaller.c.InterfaceC0396c
        public final void a(int r2, java.io.Serializable r3) {
                r1 = this;
                r0 = 6
                if (r2 == r0) goto Lb
                r0 = 7
                if (r2 == r0) goto Lb
                r0 = 8
                if (r2 == r0) goto Lb
                goto Ld
            Lb:
                java.lang.Throwable r3 = (java.lang.Throwable) r3
            Ld:
                androidx.profileinstaller.ProfileInstallReceiver r1 = r1.f33025a
                r1.setResultCode(r2)
                return
        }
    }

    public ProfileInstallReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r4, android.content.Intent r5) {
            r3 = this;
            if (r5 != 0) goto L4
            goto Ldb
        L4:
            java.lang.String r0 = r5.getAction()
            java.lang.String r1 = "androidx.profileinstaller.action.INSTALL_PROFILE"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L1f
            a5.i r5 = new a5.i
            r5.<init>()
            androidx.profileinstaller.ProfileInstallReceiver$a r0 = new androidx.profileinstaller.ProfileInstallReceiver$a
            r0.<init>(r3)
            r3 = 1
            androidx.profileinstaller.c.b(r4, r5, r0, r3)
            return
        L1f:
            java.lang.String r1 = "androidx.profileinstaller.action.SKIP_FILE"
            boolean r1 = r1.equals(r0)
            r2 = 10
            if (r1 == 0) goto L7c
            android.os.Bundle r5 = r5.getExtras()
            if (r5 == 0) goto Ldb
            java.lang.String r0 = "EXTRA_SKIP_FILE_OPERATION"
            java.lang.String r5 = r5.getString(r0)
            java.lang.String r0 = "WRITE_SKIP_FILE"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L60
            android.content.Context r5 = r4.getApplicationContext()
            java.lang.String r5 = r5.getPackageName()
            android.content.pm.PackageManager r0 = r4.getPackageManager()
            r1 = 0
            android.content.pm.PackageInfo r5 = r0.getPackageInfo(r5, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5a
            java.io.File r4 = r4.getFilesDir()
            androidx.profileinstaller.c.a(r5, r4)
            r3.setResultCode(r2)
            goto Ldb
        L5a:
            r4 = 7
            r3.setResultCode(r4)
            goto Ldb
        L60:
            java.lang.String r0 = "DELETE_SKIP_FILE"
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto Ldb
            java.io.File r4 = r4.getFilesDir()
            java.io.File r5 = new java.io.File
            java.lang.String r0 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat"
            r5.<init>(r4, r0)
            r5.delete()
            r4 = 11
            r3.setResultCode(r4)
            return
        L7c:
            java.lang.String r1 = "androidx.profileinstaller.action.SAVE_PROFILE"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L91
            int r4 = android.os.Process.myPid()
            android.os.Process.sendSignal(r4, r2)
            r4 = 12
            r3.setResultCode(r4)
            return
        L91:
            java.lang.String r1 = "androidx.profileinstaller.action.BENCHMARK_OPERATION"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Ldb
            android.os.Bundle r5 = r5.getExtras()
            if (r5 == 0) goto Ldb
            java.lang.String r0 = "EXTRA_BENCHMARK_OPERATION"
            java.lang.String r5 = r5.getString(r0)
            java.lang.String r0 = "DROP_SHADER_CACHE"
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto Ld6
            int r5 = android.os.Build.VERSION.SDK_INT
            r0 = 34
            if (r5 < r0) goto Lbc
            android.content.Context r4 = r4.createDeviceProtectedStorageContext()
            java.io.File r4 = r4.getCacheDir()
            goto Lc4
        Lbc:
            android.content.Context r4 = r4.createDeviceProtectedStorageContext()
            java.io.File r4 = r4.getCodeCacheDir()
        Lc4:
            boolean r4 = androidx.profileinstaller.a.a(r4)
            if (r4 == 0) goto Ld0
            r4 = 14
            r3.setResultCode(r4)
            return
        Ld0:
            r4 = 15
            r3.setResultCode(r4)
            return
        Ld6:
            r4 = 16
            r3.setResultCode(r4)
        Ldb:
            return
    }
}
