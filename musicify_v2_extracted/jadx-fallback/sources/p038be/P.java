package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends p146ge.AbstractBinderC5002k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p038be.Q f35929f;

    public P(p038be.Q r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f35929f = r1
            r0.<init>()
            return
    }

    @Override // p146ge.l
    public final void A0(p146ge.C4994c r3) {
            r2 = this;
            be.Q r0 = r2.f35929f
            android.os.Handler r0 = r0.g()
            Re.o2 r1 = new Re.o2
            r1.<init>(r2, r3)
            r0.post(r1)
            return
    }

    @Override // p146ge.l
    public final void C0(int r3) {
            r2 = this;
            be.Q r0 = r2.f35929f
            android.os.Handler r0 = r0.g()
            be.K r1 = new be.K
            r1.<init>(r2, r3)
            r0.post(r1)
            return
    }

    @Override // p146ge.l
    public final void D3(long r2) {
            r1 = this;
            be.Q r1 = r1.f35929f
            r0 = 0
            r1.f(r0, r2)
            return
    }

    @Override // p146ge.l
    public final void I0() {
            r2 = this;
            ge.b r2 = p038be.Q.f35930H
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "Deprecated callback: \"onStatusReceived\""
            r2.a(r1, r0)
            return
    }

    @Override // p146ge.l
    public final void N1(int r1) {
            r0 = this;
            be.Q r0 = r0.f35929f
            r0.e(r1)
            return
    }

    @Override // p146ge.l
    public final void Q1(p038be.C3115d r8, java.lang.String r9, java.lang.String r10, boolean r11) {
            r7 = this;
            be.Q r7 = r7.f35929f
            r7.f35947u = r8
            r7.f35948v = r9
            ge.E r0 = new ge.E
            com.google.android.gms.common.api.Status r1 = new com.google.android.gms.common.api.Status
            r2 = 0
            r6 = 0
            r1.<init>(r2, r6, r6, r6)
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r8 = r7.f35945s
            monitor-enter(r8)
            Ve.l r9 = r7.f35942p     // Catch: java.lang.Throwable -> L21
            if (r9 == 0) goto L24
            r9.b(r0)     // Catch: java.lang.Throwable -> L21
            goto L24
        L21:
            r0 = move-exception
            r7 = r0
            goto L28
        L24:
            r7.f35942p = r6     // Catch: java.lang.Throwable -> L21
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L21
            return
        L28:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L21
            throw r7
    }

    @Override // p146ge.l
    public final void T(java.lang.String r1, byte[] r2) {
            r0 = this;
            ge.b r0 = p038be.Q.f35930H
            int r0 = r2.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r0}
            ge.b r1 = p038be.Q.f35930H
            java.lang.String r2 = "IGNORING: Receive (type=binary, ns=%s) <%d bytes>"
            r1.a(r2, r0)
            return
    }

    @Override // p146ge.l
    public final void l3(int r1, long r2) {
            r0 = this;
            be.Q r0 = r0.f35929f
            r0.f(r1, r2)
            return
    }

    @Override // p146ge.l
    public final void m(int r1) {
            r0 = this;
            be.Q r0 = r0.f35929f
            r0.k(r1)
            return
    }

    @Override // p146ge.l
    public final void m0(int r3) {
            r2 = this;
            be.Q r0 = r2.f35929f
            android.os.Handler r0 = r0.g()
            be.O r1 = new be.O
            r1.<init>(r2, r3)
            r0.post(r1)
            return
    }

    @Override // p146ge.l
    public final void m2(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            java.lang.Object[] r0 = new java.lang.Object[]{r4, r5}
            ge.b r1 = p038be.Q.f35930H
            java.lang.String r2 = "Receive (type=text, ns=%s) %s"
            r1.a(r2, r0)
            be.Q r0 = r3.f35929f
            android.os.Handler r0 = r0.g()
            be.N r1 = new be.N
            r1.<init>(r3, r4, r5)
            r0.post(r1)
            return
    }

    @Override // p146ge.l
    public final void p(int r3) {
            r2 = this;
            be.Q r0 = r2.f35929f
            android.os.Handler r0 = r0.g()
            be.L r1 = new be.L
            r1.<init>(r2, r3)
            r0.post(r1)
            return
    }

    @Override // p146ge.l
    public final void q(int r3) {
            r2 = this;
            be.Q r0 = r2.f35929f
            r0.e(r3)
            ce.W r1 = r0.f35936E
            if (r1 == 0) goto L15
            android.os.Handler r0 = r0.g()
            be.M r1 = new be.M
            r1.<init>(r2, r3)
            r0.post(r1)
        L15:
            return
    }

    @Override // p146ge.l
    public final void t0(p146ge.C4997f r5) {
            r4 = this;
            be.Q r0 = r4.f35929f
            android.os.Handler r0 = r0.g()
            O5.a r1 = new O5.a
            r2 = 3
            r3 = 0
            r1.<init>(r2, r4, r5, r3)
            r0.post(r1)
            return
    }

    @Override // p146ge.l
    public final void z1(int r1) {
            r0 = this;
            be.Q r0 = r0.f35929f
            r0.e(r1)
            return
    }
}
