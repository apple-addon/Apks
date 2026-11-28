package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V0 extends Re.T {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Re.c4 f17654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.Boolean f17655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.String f17656h;

    public V0(Re.c4 r2) {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.measurement.internal.IMeasurementService"
            r1.<init>(r0)
            p283ne.C5538m.h(r2)
            r1.f17654f = r2
            r2 = 0
            r1.f17656h = r2
            return
    }

    public final void A(java.lang.Runnable r2) {
            r1 = this;
            Re.c4 r1 = r1.f17654f
            Re.O0 r0 = r1.k()
            boolean r0 = r0.t()
            if (r0 == 0) goto L10
            r2.run()
            return
        L10:
            Re.O0 r1 = r1.k()
            r1.s(r2)
            return
    }

    @Override // Re.U
    public final void B0(long r8, java.lang.String r10, java.lang.String r11, java.lang.String r12) {
            r7 = this;
            Re.e1 r0 = new Re.e1
            r1 = r7
            r5 = r8
            r4 = r10
            r2 = r11
            r3 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r1.N3(r0)
            return
    }

    @Override // Re.U
    public final java.util.List<Re.O3> C(Re.k4 r7, android.os.Bundle r8) {
            r6 = this;
            r6.M3(r7)
            java.lang.String r0 = r7.f17942a
            p283ne.C5538m.h(r0)
            Re.c4 r1 = r6.f17654f
            Re.j r2 = r1.Y()
            Re.S<java.lang.Boolean> r3 = Re.I.f17371h1
            r4 = 0
            boolean r2 = r2.r(r4, r3)
            java.lang.String r3 = "Failed to get trigger URIs. appId"
            if (r2 == 0) goto L42
            Re.O0 r2 = r1.k()
            Re.s1 r4 = new Re.s1
            r4.<init>(r6, r7, r8)
            Re.P0 r6 = r2.q(r4)
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L31
            r4 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r6 = r6.get(r4, r7)     // Catch: java.lang.Throwable -> L31
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L31
            return r6
        L31:
            r6 = move-exception
            Re.m0 r7 = r1.j()
            Re.n0 r8 = Re.C1947m0.m(r0)
            Re.o0 r7 = r7.f17991f
            r7.c(r3, r8, r6)
            java.util.List r6 = java.util.Collections.EMPTY_LIST
            return r6
        L42:
            Re.O0 r2 = r1.k()
            Re.v1 r4 = new Re.v1
            r4.<init>(r6, r7, r8)
            Re.P0 r6 = r2.m(r4)
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L56
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L56
            return r6
        L56:
            r6 = move-exception
            Re.m0 r7 = r1.j()
            Re.n0 r8 = Re.C1947m0.m(r0)
            Re.o0 r7 = r7.f17991f
            r7.c(r3, r8, r6)
            java.util.List r6 = java.util.Collections.EMPTY_LIST
            return r6
    }

    @Override // Re.U
    /* JADX INFO: renamed from: C */
    public final void mo6C(Re.k4 r3, android.os.Bundle r4) {
            r2 = this;
            r2.M3(r3)
            java.lang.String r0 = r3.f17942a
            p283ne.C5538m.h(r0)
            Re.a1 r1 = new Re.a1
            r1.<init>()
            r1.f17695a = r2
            r1.f17696b = r4
            r1.f17697c = r0
            r1.f17698d = r3
            r2.N3(r1)
            return
    }

    @Override // Re.U
    public final void C2(Re.G r2, Re.k4 r3) {
            r1 = this;
            p283ne.C5538m.h(r2)
            r1.M3(r3)
            Re.o1 r0 = new Re.o1
            r0.<init>(r1, r2, r3)
            r1.N3(r0)
            return
    }

    @Override // Re.U
    public final java.util.List<Re.C1926i> E0(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r3 = this;
            r0 = 1
            r3.j1(r4, r0)
            Re.c4 r0 = r3.f17654f
            Re.O0 r1 = r0.k()
            Re.k1 r2 = new Re.k1
            r2.<init>(r3, r4, r5, r6)
            Re.P0 r3 = r1.m(r2)
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L1a
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L1a
            return r3
        L1a:
            r3 = move-exception
            Re.m0 r4 = r0.j()
            java.lang.String r5 = "Failed to get conditional user properties as"
            Re.o0 r4 = r4.f17991f
            r4.a(r3, r5)
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            return r3
    }

    @Override // Re.U
    public final java.util.List<Re.i4> E3(java.lang.String r4, java.lang.String r5, boolean r6, Re.k4 r7) {
            r3 = this;
            r3.M3(r7)
            java.lang.String r7 = r7.f17942a
            p283ne.C5538m.h(r7)
            Re.c4 r0 = r3.f17654f
            Re.O0 r1 = r0.k()
            Re.j1 r2 = new Re.j1
            r2.<init>(r3, r7, r4, r5)
            Re.P0 r3 = r1.m(r2)
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L41
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L41
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L41
            int r5 = r3.size()     // Catch: java.lang.Throwable -> L41
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L41
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L41
        L2a:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L41
            if (r5 == 0) goto L4c
            java.lang.Object r5 = r3.next()     // Catch: java.lang.Throwable -> L41
            Re.l4 r5 = (Re.l4) r5     // Catch: java.lang.Throwable -> L41
            if (r6 != 0) goto L43
            java.lang.String r1 = r5.f17983c     // Catch: java.lang.Throwable -> L41
            boolean r1 = Re.o4.m0(r1)     // Catch: java.lang.Throwable -> L41
            if (r1 != 0) goto L2a
            goto L43
        L41:
            r3 = move-exception
            goto L4d
        L43:
            Re.i4 r1 = new Re.i4     // Catch: java.lang.Throwable -> L41
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L41
            r4.add(r1)     // Catch: java.lang.Throwable -> L41
            goto L2a
        L4c:
            return r4
        L4d:
            Re.m0 r4 = r0.j()
            Re.n0 r5 = Re.C1947m0.m(r7)
            Re.o0 r4 = r4.f17991f
            java.lang.String r6 = "Failed to query user properties. appId"
            r4.c(r6, r5, r3)
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            return r3
    }

    @Override // Re.U
    public final void G3(Re.k4 r5, Re.U3 r6, Re.InterfaceC1887a0 r7) {
            r4 = this;
            Re.c4 r0 = r4.f17654f
            Re.j r1 = r0.Y()
            Re.S<java.lang.Boolean> r2 = Re.I.f17325O0
            r3 = 0
            boolean r1 = r1.r(r3, r2)
            if (r1 != 0) goto L32
            Re.W3 r4 = new Re.W3     // Catch: android.os.RemoteException -> L25
            java.util.List r5 = java.util.Collections.EMPTY_LIST     // Catch: android.os.RemoteException -> L25
            r4.<init>(r5)     // Catch: android.os.RemoteException -> L25
            r7.r1(r4)     // Catch: android.os.RemoteException -> L25
            Re.m0 r4 = r0.j()     // Catch: android.os.RemoteException -> L25
            Re.o0 r4 = r4.f17987H     // Catch: android.os.RemoteException -> L25
            java.lang.String r5 = "[sgtm] Client upload is not enabled on the service side."
            r4.b(r5)     // Catch: android.os.RemoteException -> L25
            return
        L25:
            r4 = move-exception
            Re.m0 r5 = r0.j()
            java.lang.String r6 = "[sgtm] UploadBatchesCallback failed."
            Re.o0 r5 = r5.f17994j
            r5.a(r4, r6)
            return
        L32:
            r4.M3(r5)
            java.lang.String r5 = r5.f17942a
            p283ne.C5538m.h(r5)
            Re.O0 r0 = r0.k()
            Re.Y0 r1 = new Re.Y0
            r1.<init>()
            r1.f17678c = r4
            r1.f17677b = r5
            r1.f17679d = r6
            r1.f17680e = r7
            r0.r(r1)
            return
    }

    @Override // Re.U
    public final void J(Re.k4 r4, Re.C1916g r5) {
            r3 = this;
            Re.c4 r0 = r3.f17654f
            Re.j r0 = r0.Y()
            Re.S<java.lang.Boolean> r1 = Re.I.f17325O0
            r2 = 0
            boolean r0 = r0.r(r2, r1)
            if (r0 != 0) goto L10
            return
        L10:
            r3.M3(r4)
            Re.U0 r0 = new Re.U0
            r0.<init>()
            r0.f17646a = r3
            r0.f17647b = r4
            r0.f17648c = r5
            r3.N3(r0)
            return
    }

    @Override // Re.U
    public final java.util.List<Re.C1926i> J3(java.lang.String r4, java.lang.String r5, Re.k4 r6) {
            r3 = this;
            r3.M3(r6)
            java.lang.String r6 = r6.f17942a
            p283ne.C5538m.h(r6)
            Re.c4 r0 = r3.f17654f
            Re.O0 r1 = r0.k()
            Re.l1 r2 = new Re.l1
            r2.<init>(r3, r6, r4, r5)
            Re.P0 r3 = r1.m(r2)
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L1e
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L1e
            return r3
        L1e:
            r3 = move-exception
            Re.m0 r4 = r0.j()
            java.lang.String r5 = "Failed to get conditional user properties"
            Re.o0 r4 = r4.f17991f
            r4.a(r3, r5)
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            return r3
    }

    @Override // Re.U
    public final void K2(Re.k4 r2) {
            r1 = this;
            java.lang.String r0 = r2.f17942a
            p283ne.C5538m.e(r0)
            java.lang.String r0 = r2.f17938W
            p283ne.C5538m.h(r0)
            O5.a r0 = new O5.a
            r0.<init>()
            r0.f14750b = r1
            r0.f14751c = r2
            r1.A(r0)
            return
    }

    @Override // Re.U
    public final void K3(Re.k4 r3) {
            r2 = this;
            java.lang.String r0 = r3.f17942a
            p283ne.C5538m.e(r0)
            java.lang.String r0 = r3.f17942a
            r1 = 0
            r2.j1(r0, r1)
            Re.m1 r0 = new Re.m1
            r0.<init>(r2, r3)
            r2.N3(r0)
            return
    }

    @Override // Re.U
    public final Re.C1946m L0(Re.k4 r5) {
            r4 = this;
            r4.M3(r5)
            java.lang.String r0 = r5.f17942a
            p283ne.C5538m.e(r0)
            Re.c4 r1 = r4.f17654f
            Re.O0 r2 = r1.k()
            Re.p1 r3 = new Re.p1
            r3.<init>(r4, r5)
            Re.P0 r4 = r2.q(r3)
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L22
            r2 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r4 = r4.get(r2, r5)     // Catch: java.lang.Throwable -> L22
            Re.m r4 = (Re.C1946m) r4     // Catch: java.lang.Throwable -> L22
            return r4
        L22:
            r4 = move-exception
            Re.m0 r5 = r1.j()
            Re.n0 r0 = Re.C1947m0.m(r0)
            Re.o0 r5 = r5.f17991f
            java.lang.String r1 = "Failed to get consent. appId"
            r5.c(r1, r0, r4)
            Re.m r4 = new Re.m
            r5 = 0
            r4.<init>(r5)
            return r4
    }

    @Override // Re.U
    public final void M0(Re.i4 r2, Re.k4 r3) {
            r1 = this;
            p283ne.C5538m.h(r2)
            r1.M3(r3)
            Re.t1 r0 = new Re.t1
            r0.<init>(r1, r2, r3)
            r1.N3(r0)
            return
    }

    public final void M3(Re.k4 r3) {
            r2 = this;
            p283ne.C5538m.h(r3)
            java.lang.String r0 = r3.f17942a
            p283ne.C5538m.e(r0)
            r1 = 0
            r2.j1(r0, r1)
            Re.c4 r2 = r2.f17654f
            Re.o4 r2 = r2.h0()
            java.lang.String r0 = r3.f17944b
            java.lang.String r3 = r3.f17933M
            r2.U(r0, r3)
            return
    }

    public final void N3(java.lang.Runnable r2) {
            r1 = this;
            Re.c4 r1 = r1.f17654f
            Re.O0 r0 = r1.k()
            boolean r0 = r0.t()
            if (r0 == 0) goto L10
            r2.run()
            return
        L10:
            Re.O0 r1 = r1.k()
            r1.r(r2)
            return
    }

    public final void O3(Re.G r1, Re.k4 r2) {
            r0 = this;
            Re.c4 r0 = r0.f17654f
            r0.i0()
            r0.q(r1, r2)
            return
    }

    @Override // Re.U
    public final void Q(Re.k4 r2) {
            r1 = this;
            r1.M3(r2)
            Re.b1 r0 = new Re.b1
            r0.<init>(r1, r2)
            r1.N3(r0)
            return
    }

    @Override // Re.U
    public final void V2(Re.k4 r2) {
            r1 = this;
            r1.M3(r2)
            Re.Z0 r0 = new Re.Z0
            r0.<init>(r1, r2)
            r1.N3(r0)
            return
    }

    @Override // Re.U
    public final java.util.List<Re.i4> b0(java.lang.String r4, java.lang.String r5, java.lang.String r6, boolean r7) {
            r3 = this;
            r0 = 1
            r3.j1(r4, r0)
            Re.c4 r0 = r3.f17654f
            Re.O0 r1 = r0.k()
            Re.i1 r2 = new Re.i1
            r2.<init>(r3, r4, r5, r6)
            Re.P0 r3 = r1.m(r2)
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L3d
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L3d
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3d
            int r6 = r3.size()     // Catch: java.lang.Throwable -> L3d
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L3d
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L3d
        L26:
            boolean r6 = r3.hasNext()     // Catch: java.lang.Throwable -> L3d
            if (r6 == 0) goto L48
            java.lang.Object r6 = r3.next()     // Catch: java.lang.Throwable -> L3d
            Re.l4 r6 = (Re.l4) r6     // Catch: java.lang.Throwable -> L3d
            if (r7 != 0) goto L3f
            java.lang.String r1 = r6.f17983c     // Catch: java.lang.Throwable -> L3d
            boolean r1 = Re.o4.m0(r1)     // Catch: java.lang.Throwable -> L3d
            if (r1 != 0) goto L26
            goto L3f
        L3d:
            r3 = move-exception
            goto L49
        L3f:
            Re.i4 r1 = new Re.i4     // Catch: java.lang.Throwable -> L3d
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L3d
            r5.add(r1)     // Catch: java.lang.Throwable -> L3d
            goto L26
        L48:
            return r5
        L49:
            Re.m0 r5 = r0.j()
            Re.n0 r4 = Re.C1947m0.m(r4)
            Re.o0 r5 = r5.f17991f
            java.lang.String r6 = "Failed to get user properties as. appId"
            r5.c(r6, r4, r3)
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            return r3
    }

    public final void j1(java.lang.String r5, boolean r6) {
            r4 = this;
            java.lang.String r0 = "Unknown calling package name '"
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            Re.c4 r2 = r4.f17654f
            if (r1 != 0) goto L94
            if (r6 == 0) goto L4e
            java.lang.Boolean r6 = r4.f17655g     // Catch: java.lang.SecurityException -> L3d
            if (r6 != 0) goto L46
            java.lang.String r6 = "com.google.android.gms"
            java.lang.String r1 = r4.f17656h     // Catch: java.lang.SecurityException -> L3d
            boolean r6 = r6.equals(r1)     // Catch: java.lang.SecurityException -> L3d
            if (r6 != 0) goto L3f
            Re.R0 r6 = r2.f17778x     // Catch: java.lang.SecurityException -> L3d
            android.content.Context r6 = r6.f17583a     // Catch: java.lang.SecurityException -> L3d
            int r1 = android.os.Binder.getCallingUid()     // Catch: java.lang.SecurityException -> L3d
            boolean r6 = p384se.h.a(r6, r1)     // Catch: java.lang.SecurityException -> L3d
            if (r6 != 0) goto L3f
            Re.R0 r6 = r2.f17778x     // Catch: java.lang.SecurityException -> L3d
            android.content.Context r6 = r6.f17583a     // Catch: java.lang.SecurityException -> L3d
            je.j r6 = p206je.j.a(r6)     // Catch: java.lang.SecurityException -> L3d
            int r1 = android.os.Binder.getCallingUid()     // Catch: java.lang.SecurityException -> L3d
            boolean r6 = r6.b(r1)     // Catch: java.lang.SecurityException -> L3d
            if (r6 == 0) goto L3b
            goto L3f
        L3b:
            r6 = 0
            goto L40
        L3d:
            r4 = move-exception
            goto L84
        L3f:
            r6 = 1
        L40:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.SecurityException -> L3d
            r4.f17655g = r6     // Catch: java.lang.SecurityException -> L3d
        L46:
            java.lang.Boolean r6 = r4.f17655g     // Catch: java.lang.SecurityException -> L3d
            boolean r6 = r6.booleanValue()     // Catch: java.lang.SecurityException -> L3d
            if (r6 != 0) goto L6c
        L4e:
            java.lang.String r6 = r4.f17656h     // Catch: java.lang.SecurityException -> L3d
            if (r6 != 0) goto L64
            Re.R0 r6 = r2.f17778x     // Catch: java.lang.SecurityException -> L3d
            android.content.Context r6 = r6.f17583a     // Catch: java.lang.SecurityException -> L3d
            int r1 = android.os.Binder.getCallingUid()     // Catch: java.lang.SecurityException -> L3d
            java.util.concurrent.atomic.AtomicBoolean r3 = p206je.i.f61157a     // Catch: java.lang.SecurityException -> L3d
            boolean r6 = p384se.h.b(r1, r6, r5)     // Catch: java.lang.SecurityException -> L3d
            if (r6 == 0) goto L64
            r4.f17656h = r5     // Catch: java.lang.SecurityException -> L3d
        L64:
            java.lang.String r4 = r4.f17656h     // Catch: java.lang.SecurityException -> L3d
            boolean r4 = r5.equals(r4)     // Catch: java.lang.SecurityException -> L3d
            if (r4 == 0) goto L6d
        L6c:
            return
        L6d:
            java.lang.SecurityException r4 = new java.lang.SecurityException     // Catch: java.lang.SecurityException -> L3d
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.SecurityException -> L3d
            r6.<init>(r0)     // Catch: java.lang.SecurityException -> L3d
            r6.append(r5)     // Catch: java.lang.SecurityException -> L3d
            java.lang.String r0 = "'."
            r6.append(r0)     // Catch: java.lang.SecurityException -> L3d
            java.lang.String r6 = r6.toString()     // Catch: java.lang.SecurityException -> L3d
            r4.<init>(r6)     // Catch: java.lang.SecurityException -> L3d
            throw r4     // Catch: java.lang.SecurityException -> L3d
        L84:
            Re.m0 r6 = r2.j()
            Re.n0 r5 = Re.C1947m0.m(r5)
            Re.o0 r6 = r6.f17991f
            java.lang.String r0 = "Measurement Service called with invalid calling package. appId"
            r6.a(r5, r0)
            throw r4
        L94:
            Re.m0 r4 = r2.j()
            Re.o0 r4 = r4.f17991f
            java.lang.String r5 = "Measurement Service called without app package"
            r4.b(r5)
            java.lang.SecurityException r4 = new java.lang.SecurityException
            r4.<init>(r5)
            throw r4
    }

    @Override // Re.U
    public final void k3(Re.k4 r2) {
            r1 = this;
            java.lang.String r0 = r2.f17942a
            p283ne.C5538m.e(r0)
            java.lang.String r0 = r2.f17938W
            p283ne.C5538m.h(r0)
            Re.X0 r0 = new Re.X0
            r0.<init>()
            r0.f17670a = r1
            r0.f17671b = r2
            r1.A(r0)
            return
    }

    @Override // Re.U
    public final void l0(Re.k4 r2) {
            r1 = this;
            r1.M3(r2)
            Re.f1 r0 = new Re.f1
            r0.<init>(r1, r2)
            r1.N3(r0)
            return
    }

    @Override // Re.U
    public final byte[] m3(Re.G r12, java.lang.String r13) {
            r11 = this;
            p283ne.C5538m.e(r13)
            p283ne.C5538m.h(r12)
            r0 = 1
            r11.j1(r13, r0)
            Re.c4 r0 = r11.f17654f
            Re.m0 r1 = r0.j()
            Re.R0 r2 = r0.f17778x
            Re.f0 r3 = r2.f17603y
            java.lang.String r4 = r12.f17259a
            java.lang.String r3 = r3.c(r4)
            Re.o0 r1 = r1.f17997y
            java.lang.String r5 = "Log and bundle. event"
            r1.a(r3, r5)
            se.a r1 = r0.b()
            r1.getClass()
            long r5 = java.lang.System.nanoTime()
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r5 = r5 / r7
            Re.O0 r1 = r0.k()
            Re.q1 r3 = new Re.q1
            r3.<init>(r11, r12, r13)
            Re.P0 r11 = r1.q(r3)
            java.lang.Object r11 = r11.get()     // Catch: java.lang.Throwable -> L58
            byte[] r11 = (byte[]) r11     // Catch: java.lang.Throwable -> L58
            if (r11 != 0) goto L5a
            Re.m0 r11 = r0.j()     // Catch: java.lang.Throwable -> L58
            Re.o0 r11 = r11.f17991f     // Catch: java.lang.Throwable -> L58
            java.lang.String r12 = "Log and bundle returned null. appId"
            Re.n0 r1 = Re.C1947m0.m(r13)     // Catch: java.lang.Throwable -> L58
            r11.a(r1, r12)     // Catch: java.lang.Throwable -> L58
            r11 = 0
            byte[] r11 = new byte[r11]     // Catch: java.lang.Throwable -> L58
            goto L5a
        L58:
            r11 = move-exception
            goto L82
        L5a:
            se.a r12 = r0.b()     // Catch: java.lang.Throwable -> L58
            r12.getClass()     // Catch: java.lang.Throwable -> L58
            long r9 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L58
            long r9 = r9 / r7
            Re.m0 r12 = r0.j()     // Catch: java.lang.Throwable -> L58
            Re.o0 r12 = r12.f17997y     // Catch: java.lang.Throwable -> L58
            java.lang.String r1 = "Log and bundle processed. event, size, time_ms"
            Re.f0 r3 = r2.f17603y     // Catch: java.lang.Throwable -> L58
            java.lang.String r3 = r3.c(r4)     // Catch: java.lang.Throwable -> L58
            int r7 = r11.length     // Catch: java.lang.Throwable -> L58
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L58
            long r9 = r9 - r5
            java.lang.Long r5 = java.lang.Long.valueOf(r9)     // Catch: java.lang.Throwable -> L58
            r12.d(r1, r3, r7, r5)     // Catch: java.lang.Throwable -> L58
            return r11
        L82:
            Re.m0 r12 = r0.j()
            Re.n0 r13 = Re.C1947m0.m(r13)
            Re.f0 r0 = r2.f17603y
            java.lang.String r0 = r0.c(r4)
            Re.o0 r12 = r12.f17991f
            java.lang.String r1 = "Failed to log and bundle. appId, event, error"
            r12.d(r1, r13, r0, r11)
            r11 = 0
            return r11
    }

    @Override // Re.U
    public final void o2(Re.C1926i r2, Re.k4 r3) {
            r1 = this;
            p283ne.C5538m.h(r2)
            Re.i4 r0 = r2.f17868c
            p283ne.C5538m.h(r0)
            r1.M3(r3)
            Re.i r0 = new Re.i
            r0.<init>(r2)
            java.lang.String r2 = r3.f17942a
            r0.f17866a = r2
            Re.h1 r2 = new Re.h1
            r2.<init>(r1, r0, r3)
            r1.N3(r2)
            return
    }

    @Override // Re.U
    public final void r3(Re.k4 r2) {
            r1 = this;
            java.lang.String r0 = r2.f17942a
            p283ne.C5538m.e(r0)
            java.lang.String r0 = r2.f17938W
            p283ne.C5538m.h(r0)
            Re.n1 r0 = new Re.n1
            r0.<init>(r1, r2)
            r1.A(r0)
            return
    }

    @Override // Re.U
    public final java.lang.String x0(Re.k4 r5) {
            r4 = this;
            r4.M3(r5)
            Re.c4 r4 = r4.f17654f
            Re.O0 r0 = r4.k()
            Re.f4 r1 = new Re.f4
            r1.<init>(r4, r5)
            Re.P0 r0 = r0.m(r1)
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L1d
            r2 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r0 = r0.get(r2, r1)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L1d
            return r0
        L1d:
            r0 = move-exception
            Re.m0 r4 = r4.j()
            java.lang.String r5 = r5.f17942a
            Re.n0 r5 = Re.C1947m0.m(r5)
            Re.o0 r4 = r4.f17991f
            java.lang.String r1 = "Failed to get app instance id. appId"
            r4.c(r1, r5, r0)
            r4 = 0
            return r4
    }

    @Override // Re.U
    public final void y1(Re.k4 r4, android.os.Bundle r5, Re.V r6) {
            r3 = this;
            r3.M3(r4)
            java.lang.String r0 = r4.f17942a
            p283ne.C5538m.h(r0)
            Re.c4 r1 = r3.f17654f
            Re.O0 r1 = r1.k()
            Re.W0 r2 = new Re.W0
            r2.<init>()
            r2.f17659a = r3
            r2.f17660b = r4
            r2.f17661c = r5
            r2.f17662d = r6
            r2.f17663e = r0
            r1.r(r2)
            return
    }
}
