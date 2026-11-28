package com.google.android.gms.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.google.android.gms.measurement.AppMeasurement.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Re.R0 f54210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Re.I1 f54211b;

    public b(Re.R0 r1) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            r0.f54210a = r1
            Re.I1 r1 = r1.f17574M
            Re.R0.e(r1)
            r0.f54211b = r1
            return
    }

    @Override // Re.InterfaceC1978s2
    public final long e() {
            r2 = this;
            Re.R0 r2 = r2.f54210a
            Re.o4 r2 = r2.f17602x
            Re.R0.g(r2)
            long r0 = r2.r0()
            return r0
    }

    @Override // Re.InterfaceC1978s2
    public final java.lang.String g() {
            r0 = this;
            Re.I1 r0 = r0.f54211b
            Re.R0 r0 = r0.f18141a
            Re.F2 r0 = r0.f17573L
            Re.R0.e(r0)
            Re.D2 r0 = r0.f17247c
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.f17226b
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // Re.InterfaceC1978s2
    public final java.lang.String h() {
            r0 = this;
            Re.I1 r0 = r0.f54211b
            java.util.concurrent.atomic.AtomicReference<java.lang.String> r0 = r0.f17429g
            java.lang.Object r0 = r0.get()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // Re.InterfaceC1978s2
    public final java.lang.String i() {
            r0 = this;
            Re.I1 r0 = r0.f54211b
            Re.R0 r0 = r0.f18141a
            Re.F2 r0 = r0.f17573L
            Re.R0.e(r0)
            Re.D2 r0 = r0.f17247c
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.f17225a
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // Re.InterfaceC1978s2
    public final java.lang.String j() {
            r0 = this;
            Re.I1 r0 = r0.f54211b
            java.util.concurrent.atomic.AtomicReference<java.lang.String> r0 = r0.f17429g
            java.lang.Object r0 = r0.get()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // Re.InterfaceC1978s2
    public final int n(java.lang.String r1) {
            r0 = this;
            p283ne.C5538m.e(r1)
            r0 = 25
            return r0
    }

    @Override // Re.InterfaceC1978s2
    public final void o(android.os.Bundle r3) {
            r2 = this;
            Re.I1 r2 = r2.f54211b
            Re.R0 r0 = r2.f18141a
            se.a r0 = r0.f17572H
            r0.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            r2.w(r3, r0)
            return
    }

    @Override // Re.InterfaceC1978s2
    public final void p(java.lang.String r1, java.lang.String r2, android.os.Bundle r3) {
            r0 = this;
            Re.R0 r0 = r0.f54210a
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            r0.z(r1, r2, r3)
            return
    }

    @Override // Re.InterfaceC1978s2
    public final void q(java.lang.String r4) {
            r3 = this;
            Re.R0 r3 = r3.f54210a
            Re.w r0 = r3.f17575Q
            Re.R0.d(r0)
            se.a r3 = r3.f17572H
            r3.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.r(r1, r4)
            return
    }

    @Override // Re.InterfaceC1978s2
    public final void r(java.lang.String r9, java.lang.String r10, android.os.Bundle r11) {
            r8 = this;
            Re.I1 r0 = r8.f54211b
            Re.R0 r8 = r0.f18141a
            se.a r8 = r8.f17572H
            r8.getClass()
            long r6 = java.lang.System.currentTimeMillis()
            r4 = 1
            r5 = 1
            r1 = r9
            r2 = r10
            r3 = r11
            r0.A(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // Re.InterfaceC1978s2
    public final void s(java.lang.String r4) {
            r3 = this;
            Re.R0 r3 = r3.f54210a
            Re.w r0 = r3.f17575Q
            Re.R0.d(r0)
            se.a r3 = r3.f17572H
            r3.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.o(r1, r4)
            return
    }

    @Override // Re.InterfaceC1978s2
    public final java.util.Map<java.lang.String, java.lang.Object> t(java.lang.String r7, java.lang.String r8, boolean r9) {
            r6 = this;
            Re.I1 r1 = r6.f54211b
            Re.O0 r6 = r1.k()
            boolean r6 = r6.t()
            if (r6 == 0) goto L1a
            Re.m0 r6 = r1.j()
            java.lang.String r7 = "Cannot get user properties from analytics worker thread"
            Re.o0 r6 = r6.f17991f
            r6.b(r7)
            java.util.Map r6 = java.util.Collections.EMPTY_MAP
            return r6
        L1a:
            boolean r6 = Re.C1906e.g()
            if (r6 == 0) goto L2e
            Re.m0 r6 = r1.j()
            java.lang.String r7 = "Cannot get user properties from main thread"
            Re.o0 r6 = r6.f17991f
            r6.b(r7)
            java.util.Map r6 = java.util.Collections.EMPTY_MAP
            return r6
        L2e:
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            r2.<init>()
            Re.R0 r6 = r1.f18141a
            Re.O0 r6 = r6.f17601k
            Re.R0.h(r6)
            Re.m2 r0 = new Re.m2
            r3 = r7
            r4 = r8
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r8 = r1
            r1 = r2
            r7 = r5
            r2 = 5000(0x1388, double:2.4703E-320)
            java.lang.String r4 = "get user properties"
            r5 = r0
            r0 = r6
            r0.n(r1, r2, r4, r5)
            java.lang.Object r6 = r1.get()
            java.util.List r6 = (java.util.List) r6
            if (r6 != 0) goto L68
            Re.m0 r6 = r8.j()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            Re.o0 r6 = r6.f17991f
            java.lang.String r8 = "Timed out waiting for handle get user properties, includeInternal"
            r6.a(r7, r8)
            java.util.Map r6 = java.util.Collections.EMPTY_MAP
            return r6
        L68:
            F.a r7 = new F.a
            int r8 = r6.size()
            r7.<init>(r8)
            java.util.Iterator r6 = r6.iterator()
        L75:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L8d
            java.lang.Object r8 = r6.next()
            Re.i4 r8 = (Re.i4) r8
            java.lang.Object r9 = r8.a()
            if (r9 == 0) goto L75
            java.lang.String r8 = r8.f17890b
            r7.put(r8, r9)
            goto L75
        L8d:
            return r7
    }

    @Override // Re.InterfaceC1978s2
    public final java.util.List<android.os.Bundle> u(java.lang.String r9, java.lang.String r10) {
            r8 = this;
            Re.I1 r8 = r8.f54211b
            Re.O0 r0 = r8.k()
            boolean r0 = r0.t()
            r1 = 0
            if (r0 == 0) goto L1e
            Re.m0 r8 = r8.j()
            java.lang.String r9 = "Cannot get conditional user properties from analytics worker thread"
            Re.o0 r8 = r8.f17991f
            r8.b(r9)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r1)
            return r8
        L1e:
            boolean r0 = Re.C1906e.g()
            if (r0 == 0) goto L35
            Re.m0 r8 = r8.j()
            java.lang.String r9 = "Cannot get conditional user properties from main thread"
            Re.o0 r8 = r8.f17991f
            r8.b(r9)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r1)
            return r8
        L35:
            java.util.concurrent.atomic.AtomicReference r3 = new java.util.concurrent.atomic.AtomicReference
            r3.<init>()
            Re.R0 r0 = r8.f18141a
            Re.O0 r2 = r0.f17601k
            Re.R0.h(r2)
            Re.j2 r7 = new Re.j2
            r7.<init>(r8, r3, r9, r10)
            r4 = 5000(0x1388, double:2.4703E-320)
            java.lang.String r6 = "get conditional user properties"
            r2.n(r3, r4, r6, r7)
            java.lang.Object r9 = r3.get()
            java.util.List r9 = (java.util.List) r9
            if (r9 != 0) goto L67
            Re.m0 r8 = r8.j()
            Re.o0 r8 = r8.f17991f
            java.lang.String r9 = "Timed out waiting for get conditional user properties"
            r10 = 0
            r8.a(r10, r9)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            return r8
        L67:
            java.util.ArrayList r8 = Re.o4.c0(r9)
            return r8
    }
}
