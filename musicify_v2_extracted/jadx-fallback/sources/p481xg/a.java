package p481xg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Ig.d<p481xg.l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p481xg.a f83847a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f83848b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f83849c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ig.c f83850d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ig.c f83851e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ig.c f83852f = null;

    static {
            xg.a r0 = new xg.a
            r0.<init>()
            p481xg.a.f83847a = r0
            java.lang.String r0 = "rolloutId"
            Ig.c r0 = Ig.c.a(r0)
            p481xg.a.f83848b = r0
            java.lang.String r0 = "parameterKey"
            Ig.c r0 = Ig.c.a(r0)
            p481xg.a.f83849c = r0
            java.lang.String r0 = "parameterValue"
            Ig.c r0 = Ig.c.a(r0)
            p481xg.a.f83850d = r0
            java.lang.String r0 = "variantId"
            Ig.c r0 = Ig.c.a(r0)
            p481xg.a.f83851e = r0
            java.lang.String r0 = "templateVersion"
            Ig.c r0 = Ig.c.a(r0)
            p481xg.a.f83852f = r0
            return
    }

    @Override // Ig.a
    public final void encode(java.lang.Object r3, Ig.e r4) throws java.io.IOException {
            r2 = this;
            xg.l r3 = (p481xg.l) r3
            Ig.e r4 = (Ig.e) r4
            java.lang.String r2 = r3.d()
            Ig.c r0 = p481xg.a.f83848b
            r4.d(r0, r2)
            Ig.c r2 = p481xg.a.f83849c
            java.lang.String r0 = r3.b()
            r4.d(r2, r0)
            Ig.c r2 = p481xg.a.f83850d
            java.lang.String r0 = r3.c()
            r4.d(r2, r0)
            Ig.c r2 = p481xg.a.f83851e
            java.lang.String r0 = r3.f()
            r4.d(r2, r0)
            Ig.c r2 = p481xg.a.f83852f
            long r0 = r3.e()
            r4.b(r2, r0)
            return
    }
}
