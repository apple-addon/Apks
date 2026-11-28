package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements Ig.d<Kd.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hd.d f6232a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f6233b = null;

    static {
            Hd.d r0 = new Hd.d
            r0.<init>()
            Hd.d.f6232a = r0
            Lg.a r0 = Lg.a.b()
            r1 = 1
            r0.f11734a = r1
            Lg.a$a r0 = r0.a()
            java.lang.Class<Lg.d> r1 = Lg.d.class
            java.util.HashMap r0 = Hd.a.f(r1, r0)
            Ig.c r1 = new Ig.c
            java.util.Map r0 = Hd.b.b(r0)
            java.lang.String r2 = "storageMetrics"
            r1.<init>(r2, r0)
            Hd.d.f6233b = r1
            return
    }

    @Override // Ig.a
    public final void encode(java.lang.Object r1, Ig.e r2) throws java.io.IOException {
            r0 = this;
            Kd.b r1 = (Kd.b) r1
            Ig.e r2 = (Ig.e) r2
            Kd.e r0 = r1.f10970a
            Ig.c r1 = Hd.d.f6233b
            r2.d(r1, r0)
            return
    }
}
