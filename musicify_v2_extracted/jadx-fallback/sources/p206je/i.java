package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @java.lang.Deprecated
    public static final java.util.concurrent.atomic.AtomicBoolean f61157a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f61158b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f61159c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicBoolean f61160d = null;

    static {
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>()
            p206je.i.f61157a = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>()
            p206je.i.f61160d = r0
            return
    }

    public static boolean a(android.content.Context r5) {
            boolean r0 = p206je.i.f61159c
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L33
            ue.b r0 = p423ue.c.a(r5)     // Catch: java.lang.Throwable -> L27 android.content.pm.PackageManager.NameNotFoundException -> L31
            java.lang.String r3 = "com.google.android.gms"
            r4 = 134217792(0x8000040, float:3.8518893E-34)
            android.content.pm.PackageInfo r0 = r0.b(r4, r3)     // Catch: java.lang.Throwable -> L27 android.content.pm.PackageManager.NameNotFoundException -> L31
            p206je.j.a(r5)     // Catch: java.lang.Throwable -> L27 android.content.pm.PackageManager.NameNotFoundException -> L31
            if (r0 == 0) goto L29
            boolean r5 = p206je.j.c(r0, r1)     // Catch: java.lang.Throwable -> L27 android.content.pm.PackageManager.NameNotFoundException -> L31
            if (r5 != 0) goto L29
            boolean r5 = p206je.j.c(r0, r2)     // Catch: java.lang.Throwable -> L27 android.content.pm.PackageManager.NameNotFoundException -> L31
            if (r5 == 0) goto L29
            p206je.i.f61158b = r2     // Catch: java.lang.Throwable -> L27 android.content.pm.PackageManager.NameNotFoundException -> L31
            goto L2b
        L27:
            r5 = move-exception
            goto L2e
        L29:
            p206je.i.f61158b = r1     // Catch: java.lang.Throwable -> L27 android.content.pm.PackageManager.NameNotFoundException -> L31
        L2b:
            p206je.i.f61159c = r2
            goto L33
        L2e:
            p206je.i.f61159c = r2
            throw r5
        L31:
            p206je.i.f61159c = r2
        L33:
            boolean r5 = p206je.i.f61158b
            if (r5 != 0) goto L43
            java.lang.String r5 = "user"
            java.lang.String r0 = android.os.Build.TYPE
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L42
            goto L43
        L42:
            return r1
        L43:
            return r2
    }

    public static boolean b(android.content.Context r3) {
            android.content.pm.PackageManager r0 = r3.getPackageManager()     // Catch: java.lang.Throwable -> L37
            android.content.pm.PackageInstaller r0 = r0.getPackageInstaller()     // Catch: java.lang.Throwable -> L37
            java.util.List r0 = r0.getAllSessions()     // Catch: java.lang.Throwable -> L37
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            java.lang.String r2 = "com.google.android.gms"
            if (r1 == 0) goto L2a
            java.lang.Object r1 = r0.next()
            android.content.pm.PackageInstaller$SessionInfo r1 = (android.content.pm.PackageInstaller.SessionInfo) r1
            java.lang.String r1 = r1.getAppPackageName()
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L10
            r3 = 1
            return r3
        L2a:
            android.content.pm.PackageManager r3 = r3.getPackageManager()
            r0 = 8192(0x2000, float:1.148E-41)
            android.content.pm.ApplicationInfo r3 = r3.getApplicationInfo(r2, r0)
            boolean r3 = r3.enabled
            return r3
        L37:
            r3 = 0
            return r3
    }
}
