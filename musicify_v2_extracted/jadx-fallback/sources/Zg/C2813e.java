package Zg;

/* JADX INFO: renamed from: Zg.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2813e implements Ig.d<Zg.C2818j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Zg.C2813e f28498a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f28499b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f28500c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ig.c f28501d = null;

    static {
            Zg.e r0 = new Zg.e
            r0.<init>()
            Zg.C2813e.f28498a = r0
            java.lang.String r0 = "performance"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2813e.f28499b = r0
            java.lang.String r0 = "crashlytics"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2813e.f28500c = r0
            java.lang.String r0 = "sessionSamplingRate"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2813e.f28501d = r0
            return
    }

    @Override // Ig.a
    public final void encode(java.lang.Object r3, Ig.e r4) throws java.io.IOException {
            r2 = this;
            Zg.j r3 = (Zg.C2818j) r3
            Ig.e r4 = (Ig.e) r4
            Zg.i r2 = r3.f28519a
            Ig.c r0 = Zg.C2813e.f28499b
            r4.d(r0, r2)
            Ig.c r2 = Zg.C2813e.f28500c
            Zg.i r0 = r3.f28520b
            r4.d(r2, r0)
            Ig.c r2 = Zg.C2813e.f28501d
            double r0 = r3.f28521c
            r4.a(r2, r0)
            return
    }
}
