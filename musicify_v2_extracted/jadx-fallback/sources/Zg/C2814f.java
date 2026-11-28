package Zg;

/* JADX INFO: renamed from: Zg.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2814f implements Ig.d<Zg.q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Zg.C2814f f28502a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f28503b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f28504c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ig.c f28505d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ig.c f28506e = null;

    static {
            Zg.f r0 = new Zg.f
            r0.<init>()
            Zg.C2814f.f28502a = r0
            java.lang.String r0 = "processName"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2814f.f28503b = r0
            java.lang.String r0 = "pid"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2814f.f28504c = r0
            java.lang.String r0 = "importance"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2814f.f28505d = r0
            java.lang.String r0 = "defaultProcess"
            Ig.c r0 = Ig.c.a(r0)
            Zg.C2814f.f28506e = r0
            return
    }

    @Override // Ig.a
    public final void encode(java.lang.Object r2, Ig.e r3) throws java.io.IOException {
            r1 = this;
            Zg.q r2 = (Zg.q) r2
            Ig.e r3 = (Ig.e) r3
            java.lang.String r1 = r2.f28536a
            Ig.c r0 = Zg.C2814f.f28503b
            r3.d(r0, r1)
            Ig.c r1 = Zg.C2814f.f28504c
            int r0 = r2.f28537b
            r3.c(r1, r0)
            Ig.c r1 = Zg.C2814f.f28505d
            int r0 = r2.f28538c
            r3.c(r1, r0)
            Ig.c r1 = Zg.C2814f.f28506e
            boolean r2 = r2.f28539d
            r3.e(r1, r2)
            return
    }
}
