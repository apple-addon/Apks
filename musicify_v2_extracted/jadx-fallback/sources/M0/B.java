package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends M0.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final M0.g f11857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f11859g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p308oi.l<java.lang.Object, kotlin.Unit> f11860h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f11861i;

    public B(M0.g r4, p308oi.l<java.lang.Object, kotlin.Unit> r5, boolean r6, boolean r7) {
            r3 = this;
            Ck.J r0 = M0.n.f11906a
            M0.l r0 = M0.l.f11892e
            r1 = 0
            r3.<init>(r1, r0)
            r3.f11857e = r4
            r3.f11858f = r6
            r3.f11859g = r7
            if (r4 == 0) goto L17
            oi.l r4 = r4.e()
            if (r4 != 0) goto L1b
        L17:
            M0.a r4 = M0.n.f11915j
            oi.l<java.lang.Object, kotlin.Unit> r4 = r4.f11866e
        L1b:
            oi.l r4 = M0.n.k(r5, r4, r6)
            r3.f11860h = r4
            long r4 = F2.a.e()
            r3.f11861i = r4
            return
    }

    @Override // M0.g
    public final void c() {
            r1 = this;
            r0 = 1
            r1.f11882c = r0
            boolean r0 = r1.f11859g
            if (r0 == 0) goto Le
            M0.g r1 = r1.f11857e
            if (r1 == 0) goto Le
            r1.c()
        Le:
            return
    }

    @Override // M0.g
    public final M0.l d() {
            r0 = this;
            M0.g r0 = r0.v()
            M0.l r0 = r0.d()
            return r0
    }

    @Override // M0.g
    public final p308oi.l e() {
            r0 = this;
            oi.l<java.lang.Object, kotlin.Unit> r0 = r0.f11860h
            return r0
    }

    @Override // M0.g
    public final boolean f() {
            r0 = this;
            M0.g r0 = r0.v()
            boolean r0 = r0.f()
            return r0
    }

    @Override // M0.g
    public final long g() {
            r2 = this;
            M0.g r2 = r2.v()
            long r0 = r2.g()
            return r0
    }

    @Override // M0.g
    public final p308oi.l<java.lang.Object, kotlin.Unit> i() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // M0.g
    public final void k() {
            r0 = this;
            H1.a.p()
            r0 = 0
            throw r0
    }

    @Override // M0.g
    public final void l() {
            r0 = this;
            H1.a.p()
            r0 = 0
            throw r0
    }

    @Override // M0.g
    public final void m() {
            r0 = this;
            M0.g r0 = r0.v()
            r0.m()
            return
    }

    @Override // M0.g
    public final void n(M0.w r1) {
            r0 = this;
            M0.g r0 = r0.v()
            r0.n(r1)
            return
    }

    @Override // M0.g
    public final M0.g u(p308oi.l<java.lang.Object, kotlin.Unit> r3) {
            r2 = this;
            oi.l<java.lang.Object, kotlin.Unit> r0 = r2.f11860h
            r1 = 1
            oi.l r3 = M0.n.k(r3, r0, r1)
            boolean r0 = r2.f11858f
            if (r0 != 0) goto L19
            M0.g r2 = r2.v()
            r0 = 0
            M0.g r2 = r2.u(r0)
            M0.g r2 = M0.n.g(r2, r3, r1)
            return r2
        L19:
            M0.g r2 = r2.v()
            M0.g r2 = r2.u(r3)
            return r2
    }

    public final M0.g v() {
            r0 = this;
            M0.g r0 = r0.f11857e
            if (r0 != 0) goto L6
            M0.a r0 = M0.n.f11915j
        L6:
            return r0
    }
}
