package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static java.lang.Boolean f32154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static java.lang.Boolean f32155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static java.lang.Boolean f32156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static java.lang.Boolean f32157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static java.lang.Boolean f32158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static java.lang.Boolean f32159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static java.lang.Boolean f32160g;

    public static boolean a(android.content.res.Resources r3) {
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            java.lang.Boolean r1 = androidx.mediarouter.app.a.f32157d
            if (r1 != 0) goto L20
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r1 = r3.screenLayout
            r1 = r1 & 15
            r2 = 3
            if (r1 > r2) goto L1a
            int r3 = r3.smallestScreenWidthDp
            r1 = 600(0x258, float:8.41E-43)
            if (r3 < r1) goto L1a
            r0 = 1
        L1a:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            androidx.mediarouter.app.a.f32157d = r3
        L20:
            java.lang.Boolean r3 = androidx.mediarouter.app.a.f32157d
            boolean r3 = r3.booleanValue()
            return r3
    }

    public static boolean b(android.content.Context r3) {
            android.content.res.Resources r3 = r3.getResources()
            r0 = 0
            if (r3 != 0) goto L8
            return r0
        L8:
            java.lang.Boolean r1 = androidx.mediarouter.app.a.f32155b
            if (r1 != 0) goto L25
            android.content.res.Configuration r1 = r3.getConfiguration()
            int r1 = r1.screenLayout
            r1 = r1 & 15
            r2 = 3
            if (r1 <= r2) goto L18
            goto L1e
        L18:
            boolean r3 = a(r3)
            if (r3 == 0) goto L1f
        L1e:
            r0 = 1
        L1f:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            androidx.mediarouter.app.a.f32155b = r3
        L25:
            java.lang.Boolean r3 = androidx.mediarouter.app.a.f32155b
            boolean r3 = r3.booleanValue()
            return r3
    }

    public static boolean c(android.content.Context r1) {
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            java.lang.Boolean r0 = androidx.mediarouter.app.a.f32160g
            if (r0 != 0) goto L2a
            java.lang.String r0 = "com.google.android.tv"
            boolean r0 = r1.hasSystemFeature(r0)
            if (r0 != 0) goto L23
            java.lang.String r0 = "android.hardware.type.television"
            boolean r0 = r1.hasSystemFeature(r0)
            if (r0 != 0) goto L23
            java.lang.String r0 = "android.software.leanback"
            boolean r1 = r1.hasSystemFeature(r0)
            if (r1 == 0) goto L21
            goto L23
        L21:
            r1 = 0
            goto L24
        L23:
            r1 = 1
        L24:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.mediarouter.app.a.f32160g = r1
        L2a:
            java.lang.Boolean r1 = androidx.mediarouter.app.a.f32160g
            boolean r1 = r1.booleanValue()
            return r1
    }
}
