package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends M0.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.l<java.lang.Object, kotlin.Unit> f11876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M0.g f11877f;

    public d(long r1, M0.l r3, p308oi.l<java.lang.Object, kotlin.Unit> r4, M0.g r5) {
            r0 = this;
            r0.<init>(r1, r3)
            r0.f11876e = r4
            r0.f11877f = r5
            r5.k()
            return
    }

    @Override // M0.g
    public final void c() {
            r5 = this;
            boolean r0 = r5.f11882c
            if (r0 != 0) goto L19
            long r0 = r5.f11881b
            M0.g r2 = r5.f11877f
            long r3 = r2.g()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 == 0) goto L13
            r5.a()
        L13:
            r2.l()
            super.c()
        L19:
            return
    }

    @Override // M0.g
    public final p308oi.l e() {
            r0 = this;
            oi.l<java.lang.Object, kotlin.Unit> r0 = r0.f11876e
            return r0
    }

    @Override // M0.g
    public final boolean f() {
            r0 = this;
            r0 = 1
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
            return
    }

    @Override // M0.g
    public final void n(M0.w r1) {
            r0 = this;
            Ck.J r0 = M0.n.f11906a
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot modify a state object in a read-only snapshot"
            r0.<init>(r1)
            throw r0
    }

    @Override // M0.g
    public final M0.g u(p308oi.l r7) {
            r6 = this;
            M0.d r0 = new M0.d
            long r1 = r6.f11881b
            M0.l r3 = r6.f11880a
            r4 = 1
            oi.l<java.lang.Object, kotlin.Unit> r5 = r6.f11876e
            oi.l r4 = M0.n.k(r7, r5, r4)
            M0.g r5 = r6.f11877f
            r0.<init>(r1, r3, r4, r5)
            return r0
    }
}
