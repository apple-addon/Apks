package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements Ig.d<Kd.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hd.e f6234a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f6235b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f6236c = null;

    static {
            Hd.e r0 = new Hd.e
            r0.<init>()
            Hd.e.f6234a = r0
            Lg.a r0 = Lg.a.b()
            r1 = 1
            r0.f11734a = r1
            Lg.a$a r0 = r0.a()
            java.lang.Class<Lg.d> r1 = Lg.d.class
            java.util.HashMap r0 = Hd.a.f(r1, r0)
            Ig.c r2 = new Ig.c
            java.util.Map r0 = Hd.b.b(r0)
            java.lang.String r3 = "eventsDroppedCount"
            r2.<init>(r3, r0)
            Hd.e.f6235b = r2
            Lg.a r0 = Lg.a.b()
            r2 = 3
            r0.f11734a = r2
            Lg.a$a r0 = r0.a()
            java.util.HashMap r0 = Hd.a.f(r1, r0)
            Ig.c r1 = new Ig.c
            java.util.Map r0 = Hd.b.b(r0)
            java.lang.String r2 = "reason"
            r1.<init>(r2, r0)
            Hd.e.f6236c = r1
            return
    }

    @Override // Ig.a
    public final void encode(java.lang.Object r3, Ig.e r4) throws java.io.IOException {
            r2 = this;
            Kd.c r3 = (Kd.c) r3
            Ig.e r4 = (Ig.e) r4
            long r0 = r3.f10971a
            Ig.c r2 = Hd.e.f6235b
            r4.b(r2, r0)
            Ig.c r2 = Hd.e.f6236c
            Kd.c$a r3 = r3.f10972b
            r4.d(r2, r3)
            return
    }
}
