package p146ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends p146ge.AbstractBinderC5002k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference f58739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.HandlerC4496s0 f58740g;

    public I(p146ge.J r2) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>(r2)
            r1.f58739f = r0
            com.google.android.gms.internal.cast.s0 r0 = new com.google.android.gms.internal.cast.s0
            android.os.Looper r2 = r2.f65952d
            r0.<init>(r2)
            r1.f58740g = r0
            return
    }

    @Override // p146ge.l
    public final void A0(p146ge.C4994c r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r4.f58739f
            java.lang.Object r0 = r0.get()
            ge.J r0 = (p146ge.J) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            ge.b r1 = p146ge.J.f58742y0
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "onApplicationStatusChanged"
            r1.a(r3, r2)
            ge.G r1 = new ge.G
            r1.<init>(r4, r0, r5)
            com.google.android.gms.internal.cast.s0 r4 = r4.f58740g
            r4.post(r1)
            return
    }

    @Override // p146ge.l
    public final void C0(int r1) {
            r0 = this;
            return
    }

    @Override // p146ge.l
    public final void D3(long r2) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference r1 = r1.f58739f
            java.lang.Object r1 = r1.get()
            ge.J r1 = (p146ge.J) r1
            if (r1 != 0) goto Lb
            return
        Lb:
            r0 = 0
            r1.J(r0, r2)
            return
    }

    @Override // p146ge.l
    public final void I0() {
            r2 = this;
            ge.b r2 = p146ge.J.f58742y0
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "Deprecated callback: \"onStatusreceived\""
            r2.a(r1, r0)
            return
    }

    @Override // p146ge.l
    public final void N1(int r1) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r0.f58739f
            java.lang.Object r0 = r0.get()
            ge.J r0 = (p146ge.J) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Object r0 = p146ge.J.f58741A0
            monitor-enter(r0)
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return
        L10:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r1
    }

    @Override // p146ge.l
    public final void Q1(p038be.C3115d r1, java.lang.String r2, java.lang.String r3, boolean r4) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r0.f58739f
            java.lang.Object r0 = r0.get()
            ge.J r0 = (p146ge.J) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            r0.f58744f0 = r1
            java.lang.String r1 = r1.f35977a
            r0.f58759u0 = r1
            r0.f58760v0 = r3
            r0.f58751m0 = r2
            java.lang.Object r0 = p146ge.J.f58743z0
            monitor-enter(r0)
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            return
        L1a:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r1
    }

    @Override // p146ge.l
    public final void T(java.lang.String r1, byte[] r2) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r0.f58739f
            java.lang.Object r0 = r0.get()
            ge.J r0 = (p146ge.J) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            ge.b r0 = p146ge.J.f58742y0
            int r0 = r2.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r0}
            ge.b r1 = p146ge.J.f58742y0
            java.lang.String r2 = "IGNORING: Receive (type=binary, ns=%s) <%d bytes>"
            r1.a(r2, r0)
            return
    }

    @Override // p146ge.l
    public final void l3(int r1, long r2) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r0.f58739f
            java.lang.Object r0 = r0.get()
            ge.J r0 = (p146ge.J) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            r0.J(r1, r2)
            return
    }

    @Override // p146ge.l
    public final void m(int r1) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r0.f58739f
            java.lang.Object r0 = r0.get()
            ge.J r0 = (p146ge.J) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Object r0 = p146ge.J.f58743z0
            monitor-enter(r0)
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return
        L10:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r1
    }

    @Override // p146ge.l
    public final void m0(int r4) {
            r3 = this;
            java.util.concurrent.atomic.AtomicReference r3 = r3.f58739f
            r0 = 0
            java.lang.Object r3 = r3.getAndSet(r0)
            ge.J r3 = (p146ge.J) r3
            if (r3 != 0) goto Lc
            goto L22
        Lc:
            r1 = -1
            r3.f58757s0 = r1
            r3.f58758t0 = r1
            r3.f58744f0 = r0
            r3.f58751m0 = r0
            r1 = 0
            r3.f58755q0 = r1
            r3.I()
            r1 = 0
            r3.f58752n0 = r1
            r3.f58756r0 = r0
            r0 = r3
        L22:
            if (r0 != 0) goto L25
            goto L47
        L25:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            ge.b r1 = p146ge.J.f58742y0
            java.lang.String r2 = "ICastDeviceControllerListener.onDisconnected: %d"
            r1.a(r2, r3)
            if (r4 == 0) goto L47
            java.util.concurrent.atomic.AtomicInteger r3 = r0.f65949a0
            int r3 = r3.get()
            ne.Q r4 = r0.f65955g
            r0 = 6
            r1 = 2
            android.os.Message r3 = r4.obtainMessage(r0, r3, r1)
            r4.sendMessage(r3)
        L47:
            return
    }

    @Override // p146ge.l
    public final void m2(java.lang.String r5, java.lang.String r6) {
            r4 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r4.f58739f
            java.lang.Object r0 = r0.get()
            ge.J r0 = (p146ge.J) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Object[] r1 = new java.lang.Object[]{r5, r6}
            ge.b r2 = p146ge.J.f58742y0
            java.lang.String r3 = "Receive (type=text, ns=%s) %s"
            r2.a(r3, r1)
            ge.H r1 = new ge.H
            r1.<init>(r4, r0, r5, r6)
            com.google.android.gms.internal.cast.s0 r4 = r4.f58740g
            r4.post(r1)
            return
    }

    @Override // p146ge.l
    public final void p(int r1) {
            r0 = this;
            return
    }

    @Override // p146ge.l
    public final void q(int r4) {
            r3 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r3.f58739f
            java.lang.Object r0 = r0.get()
            ge.J r0 = (p146ge.J) r0
            if (r0 != 0) goto Lb
            goto L22
        Lb:
            r1 = 0
            r0.f58759u0 = r1
            r0.f58760v0 = r1
            java.lang.Object r1 = p146ge.J.f58741A0
            monitor-enter(r1)
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
            ce.W r1 = r0.f58746h0
            if (r1 == 0) goto L22
            com.google.android.gms.internal.cast.s0 r1 = r3.f58740g
            ge.F r2 = new ge.F
            r2.<init>(r3, r0, r4)
            r1.post(r2)
        L22:
            return
        L23:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
            throw r3
    }

    @Override // p146ge.l
    public final void t0(p146ge.C4997f r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r4.f58739f
            java.lang.Object r0 = r0.get()
            ge.J r0 = (p146ge.J) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            ge.b r1 = p146ge.J.f58742y0
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "onDeviceStatusChanged"
            r1.a(r3, r2)
            Re.Q1 r1 = new Re.Q1
            r1.<init>(r4, r0, r5)
            com.google.android.gms.internal.cast.s0 r4 = r4.f58740g
            r4.post(r1)
            return
    }

    @Override // p146ge.l
    public final void z1(int r1) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r0.f58739f
            java.lang.Object r0 = r0.get()
            ge.J r0 = (p146ge.J) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Object r0 = p146ge.J.f58741A0
            monitor-enter(r0)
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return
        L10:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r1
    }
}
