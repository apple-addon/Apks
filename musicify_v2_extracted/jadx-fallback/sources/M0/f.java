package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends M0.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.l<java.lang.Object, kotlin.Unit> f11878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11879f;

    public f(long r1, M0.l r3, p308oi.l<java.lang.Object, kotlin.Unit> r4) {
            r0 = this;
            r0.<init>(r1, r3)
            r0.f11878e = r4
            r1 = 1
            r0.f11879f = r1
            return
    }

    @Override // M0.g
    public final void c() {
            r1 = this;
            boolean r0 = r1.f11882c
            if (r0 != 0) goto La
            r1.l()
            super.c()
        La:
            return
    }

    @Override // M0.g
    public final p308oi.l e() {
            r0 = this;
            oi.l<java.lang.Object, kotlin.Unit> r0 = r0.f11878e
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
            r1 = this;
            int r0 = r1.f11879f
            int r0 = r0 + 1
            r1.f11879f = r0
            return
    }

    @Override // M0.g
    public final void l() {
            r1 = this;
            int r0 = r1.f11879f
            int r0 = r0 + (-1)
            r1.f11879f = r0
            if (r0 != 0) goto Lb
            r1.a()
        Lb:
            return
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
    public final M0.g u(p308oi.l<java.lang.Object, kotlin.Unit> r7) {
            r6 = this;
            M0.n.c(r6)
            M0.d r0 = new M0.d
            long r1 = r6.f11881b
            M0.l r3 = r6.f11880a
            r4 = 1
            oi.l<java.lang.Object, kotlin.Unit> r5 = r6.f11878e
            oi.l r4 = M0.n.k(r7, r5, r4)
            r5 = r6
            r0.<init>(r1, r3, r4, r5)
            return r0
    }
}
