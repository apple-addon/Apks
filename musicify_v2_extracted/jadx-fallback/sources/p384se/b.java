package p384se;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static java.lang.Boolean f75676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static java.lang.Boolean f75677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static java.lang.Boolean f75678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static java.lang.Boolean f75679d;

    @android.annotation.TargetApi(26)
    public static boolean a(android.content.Context r2) {
            android.content.pm.PackageManager r0 = r2.getPackageManager()
            java.lang.Boolean r1 = p384se.b.f75676a
            if (r1 != 0) goto L14
            java.lang.String r1 = "android.hardware.type.watch"
            boolean r0 = r0.hasSystemFeature(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            p384se.b.f75676a = r0
        L14:
            java.lang.Boolean r0 = p384se.b.f75676a
            r0.booleanValue()
            java.lang.Boolean r0 = p384se.b.f75677b
            if (r0 != 0) goto L2d
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.lang.String r0 = "cn.google"
            boolean r2 = r2.hasSystemFeature(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            p384se.b.f75677b = r2
        L2d:
            java.lang.Boolean r2 = p384se.b.f75677b
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L37
            r2 = 1
            return r2
        L37:
            r2 = 0
            return r2
    }
}
