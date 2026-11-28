package p146ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends p283ne.AbstractC5532g {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final java.lang.Object f58741A0 = null;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final p146ge.C4993b f58742y0 = null;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final java.lang.Object f58743z0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public p038be.C3115d f58744f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.google.android.gms.cast.CastDevice f58745g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final p060ce.W f58746h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final java.util.HashMap f58747i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final long f58748j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final android.os.Bundle f58749k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public p146ge.I f58750l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public java.lang.String f58751m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f58752n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f58753o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f58754p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public double f58755q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public p038be.C3135y f58756r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f58757s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f58758t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public java.lang.String f58759u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public java.lang.String f58760v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public android.os.Bundle f58761w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final java.util.HashMap f58762x0;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "CastClientImpl"
            r0.<init>(r2, r1)
            p146ge.J.f58742y0 = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p146ge.J.f58743z0 = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p146ge.J.f58741A0 = r0
            return
    }

    public J(android.content.Context r8, android.os.Looper r9, p283ne.C5529d r10, com.google.android.gms.cast.CastDevice r11, long r12, p060ce.W r14, android.os.Bundle r15, p245le.C5419y r16, p245le.C5419y r17) {
            r7 = this;
            r3 = 10
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r10
            r5 = r16
            r6 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f58745g0 = r11
            r7.f58746h0 = r14
            r7.f58748j0 = r12
            r7.f58749k0 = r15
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            r7.f58747i0 = r8
            java.util.concurrent.atomic.AtomicLong r8 = new java.util.concurrent.atomic.AtomicLong
            r9 = 0
            r8.<init>(r9)
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            r7.f58762x0 = r8
            r8 = -1
            r7.f58757s0 = r8
            r7.f58758t0 = r8
            r8 = 0
            r7.f58744f0 = r8
            r7.f58751m0 = r8
            r9 = 0
            r7.f58755q0 = r9
            r7.I()
            r9 = 0
            r7.f58752n0 = r9
            r7.f58756r0 = r8
            r7.I()
            return
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String A() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.cast.internal.ICastDeviceController"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final void D(p206je.C5155b r1) {
            r0 = this;
            super.D(r1)
            r0.K()
            return
    }

    @Override // p283ne.AbstractC5527b
    public final void E(int r4, android.os.IBinder r5, android.os.Bundle r6, int r7) {
            r3 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "in onPostInitHandler; statusCode=%d"
            ge.b r2 = p146ge.J.f58742y0
            r2.a(r1, r0)
            r0 = 2300(0x8fc, float:3.223E-42)
            r1 = 1
            if (r4 == 0) goto L16
            if (r4 != r0) goto L1a
        L16:
            r3.f58753o0 = r1
            r3.f58754p0 = r1
        L1a:
            if (r4 != r0) goto L29
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r3.f58761w0 = r4
            java.lang.String r0 = "com.google.android.gms.cast.EXTRA_APP_NO_LONGER_RUNNING"
            r4.putBoolean(r0, r1)
            r4 = 0
        L29:
            super.E(r4, r5, r6, r7)
            return
    }

    public final void I() {
            r2 = this;
            com.google.android.gms.cast.CastDevice r2 = r2.f58745g0
            java.lang.String r0 = "device should not be null"
            p283ne.C5538m.i(r2, r0)
            r0 = 2048(0x800, float:2.87E-42)
            ge.D r1 = r2.f52757j
            boolean r0 = r1.a(r0)
            if (r0 == 0) goto L12
            goto L27
        L12:
            r0 = 4
            boolean r0 = r1.a(r0)
            if (r0 == 0) goto L27
            r0 = 1
            boolean r0 = r1.a(r0)
            if (r0 != 0) goto L27
            java.lang.String r0 = "Chromecast Audio"
            java.lang.String r2 = r2.f52753e
            r0.equals(r2)
        L27:
            return
    }

    public final void J(int r1, long r2) {
            r0 = this;
            java.util.HashMap r0 = r0.f58762x0
            monitor-enter(r0)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r2 = r0.remove(r2)     // Catch: java.lang.Throwable -> L1a
            le.c r2 = (p245le.InterfaceC5398c) r2     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            if (r2 == 0) goto L19
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r3 = 0
            r0.<init>(r1, r3, r3, r3)
            r2.a(r0)
        L19:
            return
        L1a:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r1
    }

    public final void K() {
            r3 = this;
            ge.b r0 = p146ge.J.f58742y0
            java.lang.String r1 = "removing all MessageReceivedCallbacks"
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.a(r1, r2)
            java.util.HashMap r3 = r3.f58747i0
            monitor-enter(r3)
            r3.clear()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            throw r0
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final void j() {
            r6 = this;
            ge.I r0 = r6.f58750l0
            boolean r1 = r6.k()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            ge.b r1 = p146ge.J.f58742y0
            java.lang.String r2 = "disconnect(); ServiceListener=%s, isConnected=%b"
            r1.a(r2, r0)
            ge.I r0 = r6.f58750l0
            r2 = 0
            r6.f58750l0 = r2
            r3 = 0
            if (r0 == 0) goto L6a
            java.util.concurrent.atomic.AtomicReference r0 = r0.f58739f
            java.lang.Object r0 = r0.getAndSet(r2)
            ge.J r0 = (p146ge.J) r0
            if (r0 != 0) goto L28
            goto L3d
        L28:
            r4 = -1
            r0.f58757s0 = r4
            r0.f58758t0 = r4
            r0.f58744f0 = r2
            r0.f58751m0 = r2
            r4 = 0
            r0.f58755q0 = r4
            r0.I()
            r0.f58752n0 = r3
            r0.f58756r0 = r2
            r2 = r0
        L3d:
            if (r2 != 0) goto L40
            goto L6a
        L40:
            r6.K()
            android.os.IInterface r0 = r6.z()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b
            ge.j r0 = (p146ge.C5001j) r0     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b
            ke.c r2 = com.google.android.gms.internal.cast.C4498s2.a()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b
            android.os.Parcel r4 = r0.s()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b
            com.google.android.gms.internal.cast.C4369c0.b(r4, r2)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b
            r2 = 1
            r0.M3(r4, r2)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b
            goto L62
        L59:
            r0 = move-exception
            goto L66
        L5b:
            java.lang.String r0 = "Error while disconnecting the controller interface"
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L59
            r1.b(r0, r2)     // Catch: java.lang.Throwable -> L59
        L62:
            super.j()
            return
        L66:
            super.j()
            throw r0
        L6a:
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r0 = "already disposed, so short-circuiting"
            r1.a(r0, r6)
            return
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
            r0 = this;
            r0 = 12800000(0xc35000, float:1.793662E-38)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final /* synthetic */ android.os.IInterface s(android.os.IBinder r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r1 = 0
            return r1
        L4:
            java.lang.String r1 = "com.google.android.gms.cast.internal.ICastDeviceController"
            android.os.IInterface r1 = r2.queryLocalInterface(r1)
            boolean r0 = r1 instanceof p146ge.C5001j
            if (r0 == 0) goto L11
            ge.j r1 = (p146ge.C5001j) r1
            return r1
        L11:
            ge.j r1 = new ge.j
            r1.<init>(r2)
            return r1
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.Bundle w() {
            r2 = this;
            android.os.Bundle r0 = r2.f58761w0
            r1 = 0
            if (r0 == 0) goto L8
            r2.f58761w0 = r1
            return r0
        L8:
            return r1
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.Bundle x() {
            r4 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = r4.f58759u0
            java.lang.String r2 = r4.f58760v0
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "getRemoteService(): mLastApplicationId=%s, mLastSessionId=%s"
            ge.b r3 = p146ge.J.f58742y0
            r3.a(r2, r1)
            com.google.android.gms.cast.CastDevice r1 = r4.f58745g0
            r1.getClass()
            java.lang.String r2 = "com.google.android.gms.cast.EXTRA_CAST_DEVICE"
            r0.putParcelable(r2, r1)
            java.lang.String r1 = "com.google.android.gms.cast.EXTRA_CAST_FLAGS"
            long r2 = r4.f58748j0
            r0.putLong(r1, r2)
            android.os.Bundle r1 = r4.f58749k0
            if (r1 == 0) goto L2c
            r0.putAll(r1)
        L2c:
            ge.I r1 = new ge.I
            r1.<init>(r4)
            r4.f58750l0 = r1
            com.google.android.gms.common.internal.BinderWrapper r2 = new com.google.android.gms.common.internal.BinderWrapper
            r2.<init>(r1)
            java.lang.String r1 = "listener"
            r0.putParcelable(r1, r2)
            java.lang.String r1 = r4.f58759u0
            if (r1 == 0) goto L4f
            java.lang.String r2 = "last_application_id"
            r0.putString(r2, r1)
            java.lang.String r4 = r4.f58760v0
            if (r4 == 0) goto L4f
            java.lang.String r1 = "last_session_id"
            r0.putString(r1, r4)
        L4f:
            return r0
    }
}
