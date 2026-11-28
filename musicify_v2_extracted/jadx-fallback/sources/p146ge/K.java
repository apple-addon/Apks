package p146ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends p283ne.AbstractC5532g {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final p146ge.C4993b f58763j0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.google.android.gms.cast.CastDevice f58764f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final long f58765g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final android.os.Bundle f58766h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final java.lang.String f58767i0;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "CastClientImplCxless"
            r0.<init>(r2, r1)
            p146ge.K.f58763j0 = r0
            return
    }

    public K(android.content.Context r8, android.os.Looper r9, p283ne.C5529d r10, com.google.android.gms.cast.CastDevice r11, long r12, android.os.Bundle r14, java.lang.String r15, p245le.C5419y r16, p245le.C5419y r17) {
            r7 = this;
            r3 = 10
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r10
            r5 = r16
            r6 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f58764f0 = r11
            r7.f58765g0 = r12
            r7.f58766h0 = r14
            r7.f58767i0 = r15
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
    public final boolean F() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final void j() {
            r3 = this;
            android.os.IInterface r0 = r3.z()     // Catch: java.lang.Throwable -> L16 java.lang.Throwable -> L18
            ge.j r0 = (p146ge.C5001j) r0     // Catch: java.lang.Throwable -> L16 java.lang.Throwable -> L18
            ke.c r1 = com.google.android.gms.internal.cast.C4498s2.a()     // Catch: java.lang.Throwable -> L16 java.lang.Throwable -> L18
            android.os.Parcel r2 = r0.s()     // Catch: java.lang.Throwable -> L16 java.lang.Throwable -> L18
            com.google.android.gms.internal.cast.C4369c0.b(r2, r1)     // Catch: java.lang.Throwable -> L16 java.lang.Throwable -> L18
            r1 = 1
            r0.M3(r2, r1)     // Catch: java.lang.Throwable -> L16 java.lang.Throwable -> L18
            goto L22
        L16:
            r0 = move-exception
            goto L26
        L18:
            ge.b r0 = p146ge.K.f58763j0     // Catch: java.lang.Throwable -> L16
            java.lang.String r1 = "Error while disconnecting the controller interface"
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L16
            r0.b(r1, r2)     // Catch: java.lang.Throwable -> L16
        L22:
            super.j()
            return
        L26:
            super.j()
            throw r0
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
            r0 = this;
            r0 = 19390000(0x127de30, float:3.0832467E-38)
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
    public final p206je.C5157d[] u() {
            r0 = this;
            je.d[] r0 = p038be.A.f35899e
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.Bundle x() {
            r4 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            ge.b r2 = p146ge.K.f58763j0
            java.lang.String r3 = "getRemoteService()"
            r2.a(r3, r1)
            com.google.android.gms.cast.CastDevice r1 = r4.f58764f0
            r1.getClass()
            java.lang.String r2 = "com.google.android.gms.cast.EXTRA_CAST_DEVICE"
            r0.putParcelable(r2, r1)
            java.lang.String r1 = "com.google.android.gms.cast.EXTRA_CAST_FLAGS"
            long r2 = r4.f58765g0
            r0.putLong(r1, r2)
            java.lang.String r1 = "connectionless_client_record_id"
            java.lang.String r2 = r4.f58767i0
            r0.putString(r1, r2)
            android.os.Bundle r4 = r4.f58766h0
            if (r4 == 0) goto L2e
            r0.putAll(r4)
        L2e:
            return r0
    }
}
