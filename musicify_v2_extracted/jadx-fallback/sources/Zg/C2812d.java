package Zg;

/* JADX INFO: renamed from: Zg.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2812d implements Ig.d<Zg.C2810b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Zg.C2812d f28491a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f28492b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f28493c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ig.c f28494d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ig.c f28495e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ig.c f28496f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ig.c f28497g = null;

    static {
            Zg.d r0 = new Zg.d
            r0.<init>()
            Zg.C2812d.f28491a = r0
            java.lang.String r0 = "appId"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2812d.f28492b = r0
            java.lang.String r0 = "deviceModel"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2812d.f28493c = r0
            java.lang.String r0 = "sessionSdkVersion"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2812d.f28494d = r0
            java.lang.String r0 = "osVersion"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2812d.f28495e = r0
            java.lang.String r0 = "logEnvironment"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2812d.f28496f = r0
            java.lang.String r0 = "androidAppInfo"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2812d.f28497g = r0
            return
    }

    @Override // Ig.a
    public final void encode(java.lang.Object r2, Ig.e r3) throws java.io.IOException {
            r1 = this;
            Zg.b r2 = (Zg.C2810b) r2
            Ig.e r3 = (Ig.e) r3
            java.lang.String r1 = r2.f28481a
            Ig.c r0 = Zg.C2812d.f28492b
            r3.d(r0, r1)
            Ig.c r1 = Zg.C2812d.f28493c
            java.lang.String r0 = android.os.Build.MODEL
            r3.d(r1, r0)
            Ig.c r1 = Zg.C2812d.f28494d
            java.lang.String r0 = "2.0.9"
            r3.d(r1, r0)
            Ig.c r1 = Zg.C2812d.f28495e
            java.lang.String r0 = android.os.Build.VERSION.RELEASE
            r3.d(r1, r0)
            Ig.c r1 = Zg.C2812d.f28496f
            Zg.p r0 = r2.f28482b
            r3.d(r1, r0)
            Zg.a r1 = r2.f28483c
            Ig.c r2 = Zg.C2812d.f28497g
            r3.d(r2, r1)
            return
    }
}
