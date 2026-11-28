package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends O0.i.c implements S0.c, p291o1.InterfaceC5572k0, S0.b {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final S0.f f18913L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f18914M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public S0.t f18915Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p308oi.l<? super S0.f, p248lh.f> f18916T;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<V0.I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ S0.d f18917a;

        public a(S0.d r1) {
                r0 = this;
                r0.f18917a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final V0.I invoke() {
                r2 = this;
                S0.d r2 = r2.f18917a
                S0.t r0 = r2.f18915Q
                if (r0 != 0) goto Ld
                S0.t r0 = new S0.t
                r0.<init>()
                r2.f18915Q = r0
            Ld:
                V0.I r1 = r0.f18953b
                if (r1 != 0) goto L1e
                o1.q0 r2 = p291o1.C5571k.h(r2)
                V0.I r2 = r2.getGraphicsContext()
                r0.d()
                r0.f18953b = r2
            L1e:
                return r0
        }
    }

    public d(S0.f r1, p308oi.l<? super S0.f, p248lh.f> r2) {
            r0 = this;
            r0.<init>()
            r0.f18913L = r1
            r0.f18916T = r2
            r1.f18920a = r0
            S0.d$a r2 = new S0.d$a
            r2.<init>(r0)
            r1.f18923d = r2
            return
    }

    @Override // S0.c
    public final void W0() {
            r2 = this;
            S0.t r0 = r2.f18915Q
            if (r0 == 0) goto L7
            r0.d()
        L7:
            r0 = 0
            r2.f18914M = r0
            S0.f r0 = r2.f18913L
            r1 = 0
            r0.f18921b = r1
            p291o1.C5583s.a(r2)
            return
    }

    @Override // p291o1.InterfaceC5569j
    public final void Z() {
            r0 = this;
            r0.W0()
            return
    }

    @Override // S0.b
    public final long c() {
            r2 = this;
            r0 = 4
            o1.d0 r2 = p291o1.C5571k.e(r2, r0)
            long r0 = r2.f65021c
            long r0 = O1.m.c(r0)
            return r0
    }

    @Override // S0.b
    public final O1.c getDensity() {
            r0 = this;
            o1.E r0 = p291o1.C5571k.g(r0)
            O1.c r0 = r0.f66481b0
            return r0
    }

    @Override // S0.b
    public final O1.n getLayoutDirection() {
            r0 = this;
            o1.E r0 = p291o1.C5571k.g(r0)
            O1.n r0 = r0.f66483c0
            return r0
    }

    @Override // p291o1.r
    public final void i(p291o1.H r3) {
            r2 = this;
            boolean r0 = r2.f18914M
            S0.f r1 = r2.f18913L
            if (r0 != 0) goto L22
            r0 = 0
            r1.f18921b = r0
            r1.f18922c = r3
            S0.e r0 = new S0.e
            r0.<init>(r2, r1)
            p291o1.C5574l0.a(r2, r0)
            lh.f r0 = r1.f18921b
            if (r0 == 0) goto L1b
            r0 = 1
            r2.f18914M = r0
            goto L22
        L1b:
            java.lang.String r2 = "DrawResult not defined, did you forget to call onDraw?"
            ai.h r2 = J3.C1336f.a(r2)
            throw r2
        L22:
            lh.f r2 = r1.f18921b
            kotlin.jvm.internal.l.d(r2)
            java.lang.Object r2 = r2.f64508a
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r3)
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r0 = this;
            S0.t r0 = r0.f18915Q
            if (r0 == 0) goto L7
            r0.d()
        L7:
            return
    }

    @Override // O0.i.c
    public final void l2() {
            r0 = this;
            r0.W0()
            return
    }

    @Override // p291o1.r
    public final void o1() {
            r0 = this;
            r0.W0()
            return
    }

    @Override // p291o1.InterfaceC5569j, p291o1.D0
    public final void p() {
            r0 = this;
            r0.W0()
            return
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
            r0 = this;
            r0.W0()
            return
    }
}
