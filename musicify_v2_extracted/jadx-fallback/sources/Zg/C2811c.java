package Zg;

/* JADX INFO: renamed from: Zg.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2811c implements Ig.d<Zg.C2809a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Zg.C2811c f28484a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f28485b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f28486c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ig.c f28487d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ig.c f28488e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ig.c f28489f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ig.c f28490g = null;

    static {
            Zg.c r0 = new Zg.c
            r0.<init>()
            Zg.C2811c.f28484a = r0
            java.lang.String r0 = "packageName"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2811c.f28485b = r0
            java.lang.String r0 = "versionName"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2811c.f28486c = r0
            java.lang.String r0 = "appBuildVersion"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2811c.f28487d = r0
            java.lang.String r0 = "deviceManufacturer"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2811c.f28488e = r0
            java.lang.String r0 = "currentProcessDetails"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2811c.f28489f = r0
            java.lang.String r0 = "appProcessDetails"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2811c.f28490g = r0
            return
    }

    @Override // Ig.a
    public final void encode(java.lang.Object r2, Ig.e r3) throws java.io.IOException {
            r1 = this;
            Zg.a r2 = (Zg.C2809a) r2
            Ig.e r3 = (Ig.e) r3
            java.lang.String r1 = r2.f28476a
            Ig.c r0 = Zg.C2811c.f28485b
            r3.d(r0, r1)
            Ig.c r1 = Zg.C2811c.f28486c
            java.lang.String r0 = r2.f28477b
            r3.d(r1, r0)
            Ig.c r1 = Zg.C2811c.f28487d
            java.lang.String r0 = r2.f28478c
            r3.d(r1, r0)
            Ig.c r1 = Zg.C2811c.f28488e
            java.lang.String r0 = android.os.Build.MANUFACTURER
            r3.d(r1, r0)
            Zg.q r1 = r2.f28479d
            Ig.c r0 = Zg.C2811c.f28489f
            r3.d(r0, r1)
            java.util.ArrayList r1 = r2.f28480e
            Ig.c r2 = Zg.C2811c.f28490g
            r3.d(r2, r1)
            return
    }
}
