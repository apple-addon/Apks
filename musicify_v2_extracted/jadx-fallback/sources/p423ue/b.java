package p423ue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f76877a;

    public b(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f76877a = r1
            return
    }

    public final android.content.pm.ApplicationInfo a(int r1, java.lang.String r2) throws android.content.pm.PackageManager.NameNotFoundException {
            r0 = this;
            android.content.Context r0 = r0.f76877a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo(r2, r1)
            return r0
    }

    public final android.content.pm.PackageInfo b(int r1, java.lang.String r2) throws android.content.pm.PackageManager.NameNotFoundException {
            r0 = this;
            android.content.Context r0 = r0.f76877a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r2, r1)
            return r0
    }

    public final boolean c() {
            r2 = this;
            int r0 = android.os.Binder.getCallingUid()
            int r1 = android.os.Process.myUid()
            android.content.Context r2 = r2.f76877a
            if (r0 != r1) goto L11
            boolean r2 = p423ue.a.i(r2)
            return r2
        L11:
            android.content.pm.PackageManager r0 = r2.getPackageManager()
            int r1 = android.os.Binder.getCallingUid()
            java.lang.String r0 = r0.getNameForUid(r1)
            if (r0 == 0) goto L28
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            boolean r2 = r2.isInstantApp(r0)
            return r2
        L28:
            r2 = 0
            return r2
    }
}
