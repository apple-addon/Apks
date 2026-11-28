package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements Ig.d<Kd.e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hd.h f6242a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f6243b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f6244c = null;

    static {
            Hd.h r0 = new Hd.h
            r0.<init>()
            Hd.h.f6242a = r0
            Lg.a r0 = Lg.a.b()
            r1 = 1
            r0.f11734a = r1
            Lg.a$a r0 = r0.a()
            java.lang.Class<Lg.d> r1 = Lg.d.class
            java.util.HashMap r0 = Hd.a.f(r1, r0)
            Ig.c r2 = new Ig.c
            java.util.Map r0 = Hd.b.b(r0)
            java.lang.String r3 = "currentCacheSizeBytes"
            r2.<init>(r3, r0)
            Hd.h.f6243b = r2
            Lg.a r0 = Lg.a.b()
            r2 = 2
            r0.f11734a = r2
            Lg.a$a r0 = r0.a()
            java.util.HashMap r0 = Hd.a.f(r1, r0)
            Ig.c r1 = new Ig.c
            java.util.Map r0 = Hd.b.b(r0)
            java.lang.String r2 = "maxCacheSizeBytes"
            r1.<init>(r2, r0)
            Hd.h.f6244c = r1
            return
    }

    @Override // Ig.a
    public final void encode(java.lang.Object r3, Ig.e r4) throws java.io.IOException {
            r2 = this;
            Kd.e r3 = (Kd.e) r3
            Ig.e r4 = (Ig.e) r4
            long r0 = r3.f10976a
            Ig.c r2 = Hd.h.f6243b
            r4.b(r2, r0)
            Ig.c r2 = Hd.h.f6244c
            long r0 = r3.f10977b
            r4.b(r2, r0)
            return
    }
}
