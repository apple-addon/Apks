package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A extends M0.C1640b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final M0.C1640b f11851o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f11852p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f11853q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p308oi.l<java.lang.Object, kotlin.Unit> f11854r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p308oi.l<java.lang.Object, kotlin.Unit> f11855s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f11856t;

    public A(M0.C1640b r8, p308oi.l<java.lang.Object, kotlin.Unit> r9, p308oi.l<java.lang.Object, kotlin.Unit> r10, boolean r11, boolean r12) {
            r7 = this;
            Ck.J r0 = M0.n.f11906a
            M0.l r4 = M0.l.f11892e
            if (r8 == 0) goto Lc
            oi.l r0 = r8.y()
            if (r0 != 0) goto L10
        Lc:
            M0.a r0 = M0.n.f11915j
            oi.l<java.lang.Object, kotlin.Unit> r0 = r0.f11866e
        L10:
            oi.l r5 = M0.n.k(r9, r0, r11)
            if (r8 == 0) goto L1c
            oi.l r9 = r8.i()
            if (r9 != 0) goto L20
        L1c:
            M0.a r9 = M0.n.f11915j
            oi.l<java.lang.Object, kotlin.Unit> r9 = r9.f11867f
        L20:
            oi.l r6 = M0.n.l(r10, r9)
            r2 = 0
            r1 = r7
            r1.<init>(r2, r4, r5, r6)
            r1.f11851o = r8
            r1.f11852p = r11
            r1.f11853q = r12
            oi.l<java.lang.Object, kotlin.Unit> r7 = r1.f11866e
            r1.f11854r = r7
            oi.l<java.lang.Object, kotlin.Unit> r7 = r1.f11867f
            r1.f11855s = r7
            long r7 = F2.a.e()
            r1.f11856t = r7
            return
    }

    @Override // M0.C1640b
    public final void B(F.L<M0.w> r1) {
            r0 = this;
            H1.a.p()
            r0 = 0
            throw r0
    }

    @Override // M0.C1640b
    public final M0.C1640b C(p308oi.l<java.lang.Object, kotlin.Unit> r9, p308oi.l<java.lang.Object, kotlin.Unit> r10) {
            r8 = this;
            oi.l<java.lang.Object, kotlin.Unit> r0 = r8.f11854r
            r1 = 1
            oi.l r4 = M0.n.k(r9, r0, r1)
            oi.l<java.lang.Object, kotlin.Unit> r9 = r8.f11855s
            oi.l r5 = M0.n.l(r10, r9)
            boolean r9 = r8.f11852p
            if (r9 != 0) goto L22
            M0.b r8 = r8.D()
            r9 = 0
            M0.b r3 = r8.C(r9, r5)
            M0.A r2 = new M0.A
            r6 = 0
            r7 = 1
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        L22:
            M0.b r8 = r8.D()
            M0.b r8 = r8.C(r4, r5)
            return r8
    }

    public final M0.C1640b D() {
            r0 = this;
            M0.b r0 = r0.f11851o
            if (r0 != 0) goto L6
            M0.a r0 = M0.n.f11915j
        L6:
            return r0
    }

    @Override // M0.C1640b, M0.g
    public final void c() {
            r1 = this;
            r0 = 1
            r1.f11882c = r0
            boolean r0 = r1.f11853q
            if (r0 == 0) goto Le
            M0.b r1 = r1.f11851o
            if (r1 == 0) goto Le
            r1.c()
        Le:
            return
    }

    @Override // M0.g
    public final M0.l d() {
            r0 = this;
            M0.b r0 = r0.D()
            M0.l r0 = r0.d()
            return r0
    }

    @Override // M0.C1640b, M0.g
    public final p308oi.l e() {
            r0 = this;
            oi.l<java.lang.Object, kotlin.Unit> r0 = r0.f11854r
            return r0
    }

    @Override // M0.C1640b, M0.g
    public final boolean f() {
            r0 = this;
            M0.b r0 = r0.D()
            boolean r0 = r0.f()
            return r0
    }

    @Override // M0.g
    public final long g() {
            r2 = this;
            M0.b r2 = r2.D()
            long r0 = r2.g()
            return r0
    }

    @Override // M0.C1640b, M0.g
    public final int h() {
            r0 = this;
            M0.b r0 = r0.D()
            int r0 = r0.h()
            return r0
    }

    @Override // M0.C1640b, M0.g
    public final p308oi.l<java.lang.Object, kotlin.Unit> i() {
            r0 = this;
            oi.l<java.lang.Object, kotlin.Unit> r0 = r0.f11855s
            return r0
    }

    @Override // M0.C1640b, M0.g
    public final void k() {
            r0 = this;
            H1.a.p()
            r0 = 0
            throw r0
    }

    @Override // M0.C1640b, M0.g
    public final void l() {
            r0 = this;
            H1.a.p()
            r0 = 0
            throw r0
    }

    @Override // M0.C1640b, M0.g
    public final void m() {
            r0 = this;
            M0.b r0 = r0.D()
            r0.m()
            return
    }

    @Override // M0.C1640b, M0.g
    public final void n(M0.w r1) {
            r0 = this;
            M0.b r0 = r0.D()
            r0.n(r1)
            return
    }

    @Override // M0.g
    public final void r(M0.l r1) {
            r0 = this;
            H1.a.p()
            r0 = 0
            throw r0
    }

    @Override // M0.g
    public final void s(long r1) {
            r0 = this;
            H1.a.p()
            r0 = 0
            throw r0
    }

    @Override // M0.C1640b, M0.g
    public final void t(int r1) {
            r0 = this;
            M0.b r0 = r0.D()
            r0.t(r1)
            return
    }

    @Override // M0.C1640b, M0.g
    public final M0.g u(p308oi.l<java.lang.Object, kotlin.Unit> r3) {
            r2 = this;
            oi.l<java.lang.Object, kotlin.Unit> r0 = r2.f11854r
            r1 = 1
            oi.l r3 = M0.n.k(r3, r0, r1)
            boolean r0 = r2.f11852p
            if (r0 != 0) goto L19
            M0.b r2 = r2.D()
            r0 = 0
            M0.g r2 = r2.u(r0)
            M0.g r2 = M0.n.g(r2, r3, r1)
            return r2
        L19:
            M0.b r2 = r2.D()
            M0.g r2 = r2.u(r3)
            return r2
    }

    @Override // M0.C1640b
    public final M0.i w() {
            r0 = this;
            M0.b r0 = r0.D()
            M0.i r0 = r0.w()
            return r0
    }

    @Override // M0.C1640b
    public final F.L<M0.w> x() {
            r0 = this;
            M0.b r0 = r0.D()
            F.L r0 = r0.x()
            return r0
    }

    @Override // M0.C1640b
    public final p308oi.l<java.lang.Object, kotlin.Unit> y() {
            r0 = this;
            oi.l<java.lang.Object, kotlin.Unit> r0 = r0.f11854r
            return r0
    }
}
