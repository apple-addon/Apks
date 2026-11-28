package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements Ig.d<Kd.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hd.f f6237a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f6238b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f6239c = null;

    static {
            Hd.f r0 = new Hd.f
            r0.<init>()
            Hd.f.f6237a = r0
            Lg.a r0 = Lg.a.b()
            r1 = 1
            r0.f11734a = r1
            Lg.a$a r0 = r0.a()
            java.lang.Class<Lg.d> r1 = Lg.d.class
            java.util.HashMap r0 = Hd.a.f(r1, r0)
            Ig.c r2 = new Ig.c
            java.util.Map r0 = Hd.b.b(r0)
            java.lang.String r3 = "logSource"
            r2.<init>(r3, r0)
            Hd.f.f6238b = r2
            Lg.a r0 = Lg.a.b()
            r2 = 2
            r0.f11734a = r2
            Lg.a$a r0 = r0.a()
            java.util.HashMap r0 = Hd.a.f(r1, r0)
            Ig.c r1 = new Ig.c
            java.util.Map r0 = Hd.b.b(r0)
            java.lang.String r2 = "logEventDropped"
            r1.<init>(r2, r0)
            Hd.f.f6239c = r1
            return
    }

    @Override // Ig.a
    public final void encode(java.lang.Object r2, Ig.e r3) throws java.io.IOException {
            r1 = this;
            Kd.d r2 = (Kd.d) r2
            Ig.e r3 = (Ig.e) r3
            java.lang.String r1 = r2.f10974a
            Ig.c r0 = Hd.f.f6238b
            r3.d(r0, r1)
            Ig.c r1 = Hd.f.f6239c
            java.util.List<Kd.c> r2 = r2.f10975b
            r3.d(r1, r2)
            return
    }
}
