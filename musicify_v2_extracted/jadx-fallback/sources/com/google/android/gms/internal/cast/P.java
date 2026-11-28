package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends N4.m.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p146ge.C4993b f52963d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.O f52964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.Z f52965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4377d0 f52966c;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "MediaRouterCallback"
            r0.<init>(r2, r1)
            com.google.android.gms.internal.cast.P.f52963d = r0
            return
    }

    public P(com.google.android.gms.internal.cast.O r1, com.google.android.gms.internal.cast.Z r2, com.google.android.gms.internal.cast.C4377d0 r3) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            r0.f52964a = r1
            r0.f52965b = r2
            r0.f52966c = r3
            return
    }

    public final void a(N4.m r3) {
            r2 = this;
            com.google.android.gms.internal.cast.d0 r2 = r2.f52966c
            if (r2 == 0) goto L88
            boolean r0 = r2.f53106f
            if (r0 == 0) goto L88
            ce.c r0 = r2.f53101a
            boolean r0 = r0.f37242Q
            if (r0 == 0) goto L88
            ce.j r2 = r2.f53107g
            r0 = 0
            if (r2 == 0) goto L18
            ce.e r2 = r2.c()
            goto L19
        L18:
            r2 = r0
        L19:
            if (r2 != 0) goto L22
            r3.getClass()
            N4.m.k(r0)
            return
        L22:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3.getClass()
            java.util.ArrayList r3 = N4.m.f()
            java.util.Iterator r3 = r3.iterator()
        L32:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L56
            java.lang.Object r0 = r3.next()
            N4.m$g r0 = (N4.m.g) r0
            android.os.Bundle r1 = r0.f12868s
            com.google.android.gms.cast.CastDevice r1 = com.google.android.gms.cast.CastDevice.a0(r1)
            if (r1 == 0) goto L32
            N4.y$c$a r1 = new N4.y$c$a
            java.lang.String r0 = r0.f12853c
            r1.<init>(r0)
            N4.y$c r0 = new N4.y$c
            r0.<init>(r1)
            r2.add(r0)
            goto L32
        L56:
            int r3 = r2.size()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r0 = "updateRouteListingPreference with %d available routes"
            ge.b r1 = com.google.android.gms.internal.cast.C4377d0.f53100j
            r1.a(r0, r3)
            N4.y$b r3 = new N4.y$b
            r3.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r3.f12966a = r0
            r0 = 1
            r3.f12967b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            java.util.List r2 = java.util.Collections.unmodifiableList(r0)
            r3.f12966a = r2
            N4.y r2 = new N4.y
            r2.<init>(r3)
            N4.m.k(r2)
        L88:
            return
    }

    @Override // N4.m.a
    public final void onRouteAdded(N4.m r3, N4.m.g r4) {
            r2 = this;
            com.google.android.gms.internal.cast.O r0 = r2.f52964a     // Catch: android.os.RemoteException -> La
            java.lang.String r1 = r4.f12853c     // Catch: android.os.RemoteException -> La
            android.os.Bundle r4 = r4.f12868s     // Catch: android.os.RemoteException -> La
            r0.D0(r1, r4)     // Catch: android.os.RemoteException -> La
            goto L1d
        La:
            java.lang.Class<com.google.android.gms.internal.cast.O> r4 = com.google.android.gms.internal.cast.O.class
            java.lang.String r4 = r4.getSimpleName()
            java.lang.String r0 = "onRouteAdded"
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r4}
            java.lang.String r0 = "Unable to call %s on %s."
            ge.b r1 = com.google.android.gms.internal.cast.P.f52963d
            r1.b(r0, r4)
        L1d:
            r2.a(r3)
            return
    }

    @Override // N4.m.a
    public final void onRouteChanged(N4.m r3, N4.m.g r4) {
            r2 = this;
            boolean r0 = r4.g()
            if (r0 != 0) goto L7
            return
        L7:
            com.google.android.gms.internal.cast.O r0 = r2.f52964a     // Catch: android.os.RemoteException -> L11
            java.lang.String r1 = r4.f12853c     // Catch: android.os.RemoteException -> L11
            android.os.Bundle r4 = r4.f12868s     // Catch: android.os.RemoteException -> L11
            r0.s0(r1, r4)     // Catch: android.os.RemoteException -> L11
            goto L24
        L11:
            java.lang.Class<com.google.android.gms.internal.cast.O> r4 = com.google.android.gms.internal.cast.O.class
            java.lang.String r4 = r4.getSimpleName()
            java.lang.String r0 = "onRouteChanged"
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r4}
            java.lang.String r0 = "Unable to call %s on %s."
            ge.b r1 = com.google.android.gms.internal.cast.P.f52963d
            r1.b(r0, r4)
        L24:
            r2.a(r3)
            return
    }

    @Override // N4.m.a
    public final void onRouteConnected(N4.m r5, N4.m.g r6, N4.m.g r7) {
            r4 = this;
            int r5 = r6.l
            r0 = 1
            ge.b r1 = com.google.android.gms.internal.cast.P.f52963d
            java.lang.String r2 = r6.f12853c
            if (r5 == r0) goto L13
            java.lang.Object[] r4 = new java.lang.Object[]{r2}
            java.lang.String r5 = "ignore onRouteConnected for non-remote connected routeId: %s"
            r1.c(r5, r4)
            return
        L13:
            java.lang.Object[] r5 = new java.lang.Object[]{r2}
            java.lang.String r3 = "onRouteConnected with connectedRouteId = %s"
            r1.c(r3, r5)
            com.google.android.gms.internal.cast.Z r5 = r4.f52965b
            r5.l = r0
            com.google.android.gms.internal.cast.O r4 = r4.f52964a     // Catch: android.os.RemoteException -> L3b
            int r5 = r4.d()     // Catch: android.os.RemoteException -> L3b
            r0 = 251600000(0xeff1c80, float:6.2889798E-30)
            if (r5 < r0) goto L33
            java.lang.String r5 = r7.f12853c     // Catch: android.os.RemoteException -> L3b
            android.os.Bundle r6 = r6.f12868s     // Catch: android.os.RemoteException -> L3b
            r4.V1(r5, r2, r6)     // Catch: android.os.RemoteException -> L3b
            return
        L33:
            java.lang.String r5 = r7.f12853c     // Catch: android.os.RemoteException -> L3b
            android.os.Bundle r6 = r6.f12868s     // Catch: android.os.RemoteException -> L3b
            r4.i2(r5, r2, r6)     // Catch: android.os.RemoteException -> L3b
            return
        L3b:
            java.lang.Class<com.google.android.gms.internal.cast.O> r4 = com.google.android.gms.internal.cast.O.class
            java.lang.String r4 = r4.getSimpleName()
            java.lang.String r5 = "onRouteConnected"
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r4}
            java.lang.String r5 = "Unable to call %s on %s."
            r1.b(r5, r4)
            return
    }

    @Override // N4.m.a
    public final void onRouteDisconnected(N4.m r5, N4.m.g r6, N4.m.g r7, int r8) {
            r4 = this;
            r5 = 0
            ge.b r0 = com.google.android.gms.internal.cast.P.f52963d
            if (r6 == 0) goto L4b
            int r1 = r6.l
            r2 = 1
            if (r1 == r2) goto Lb
            goto L4b
        Lb:
            java.lang.String r1 = r7.f12853c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            java.lang.String r3 = r6.f12853c
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r1, r2}
            java.lang.String r2 = "onRouteDisconnected with disconnectedRouteId = %s, requestedRouteId = %s, reason = %d"
            r0.c(r2, r1)
            com.google.android.gms.internal.cast.Z r1 = r4.f52965b
            r1.l = r5
            com.google.android.gms.internal.cast.O r4 = r4.f52964a     // Catch: android.os.RemoteException -> L39
            int r5 = r4.d()     // Catch: android.os.RemoteException -> L39
            r1 = 251600000(0xeff1c80, float:6.2889798E-30)
            if (r5 < r1) goto L33
            java.lang.String r5 = r7.f12853c     // Catch: android.os.RemoteException -> L39
            android.os.Bundle r6 = r6.f12868s     // Catch: android.os.RemoteException -> L39
            r4.L2(r8, r6, r5, r3)     // Catch: android.os.RemoteException -> L39
            return
        L33:
            android.os.Bundle r5 = r6.f12868s     // Catch: android.os.RemoteException -> L39
            r4.s1(r3, r8, r5)     // Catch: android.os.RemoteException -> L39
            return
        L39:
            java.lang.Class<com.google.android.gms.internal.cast.O> r4 = com.google.android.gms.internal.cast.O.class
            java.lang.String r4 = r4.getSimpleName()
            java.lang.String r5 = "onRouteDisconnected"
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r4}
            java.lang.String r5 = "Unable to call %s on %s."
            r0.b(r5, r4)
            return
        L4b:
            java.lang.Object[] r4 = new java.lang.Object[r5]
            java.lang.String r5 = "ignore onRouteDisconnected for invalid or non-remote disconnected route"
            r0.c(r5, r4)
            return
    }

    @Override // N4.m.a
    public final void onRouteRemoved(N4.m r3, N4.m.g r4) {
            r2 = this;
            com.google.android.gms.internal.cast.O r0 = r2.f52964a     // Catch: android.os.RemoteException -> La
            java.lang.String r1 = r4.f12853c     // Catch: android.os.RemoteException -> La
            android.os.Bundle r4 = r4.f12868s     // Catch: android.os.RemoteException -> La
            r0.g0(r1, r4)     // Catch: android.os.RemoteException -> La
            goto L1d
        La:
            java.lang.Class<com.google.android.gms.internal.cast.O> r4 = com.google.android.gms.internal.cast.O.class
            java.lang.String r4 = r4.getSimpleName()
            java.lang.String r0 = "onRouteRemoved"
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r4}
            java.lang.String r0 = "Unable to call %s on %s."
            ge.b r1 = com.google.android.gms.internal.cast.P.f52963d
            r1.b(r0, r4)
        L1d:
            r2.a(r3)
            return
    }

    @Override // N4.m.a
    public final void onRouteSelected(N4.m r5, N4.m.g r6, int r7, N4.m.g r8) {
            r4 = this;
            int r0 = r6.l
            r1 = 1
            ge.b r2 = com.google.android.gms.internal.cast.P.f52963d
            java.lang.String r3 = r6.f12853c
            if (r0 == r1) goto L13
            java.lang.Object[] r4 = new java.lang.Object[]{r3}
            java.lang.String r5 = "ignore onRouteSelected for non-remote selected routeId: %s"
            r2.c(r5, r4)
            return
        L13:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r3}
            java.lang.String r0 = "onRouteSelected with reason = %d, routeId = %s"
            r2.c(r0, r7)
            com.google.android.gms.internal.cast.O r7 = r4.f52964a     // Catch: android.os.RemoteException -> L3b
            int r0 = r7.d()     // Catch: android.os.RemoteException -> L3b
            r1 = 220400000(0xd230980, float:5.023969E-31)
            if (r0 < r1) goto L33
            java.lang.String r8 = r8.f12853c     // Catch: android.os.RemoteException -> L3b
            android.os.Bundle r6 = r6.f12868s     // Catch: android.os.RemoteException -> L3b
            r7.i2(r8, r3, r6)     // Catch: android.os.RemoteException -> L3b
            goto L4c
        L33:
            java.lang.String r8 = r8.f12853c     // Catch: android.os.RemoteException -> L3b
            android.os.Bundle r6 = r6.f12868s     // Catch: android.os.RemoteException -> L3b
            r7.I(r8, r6)     // Catch: android.os.RemoteException -> L3b
            goto L4c
        L3b:
            java.lang.Class<com.google.android.gms.internal.cast.O> r6 = com.google.android.gms.internal.cast.O.class
            java.lang.String r6 = r6.getSimpleName()
            java.lang.String r7 = "onRouteSelected"
            java.lang.Object[] r6 = new java.lang.Object[]{r7, r6}
            java.lang.String r7 = "Unable to call %s on %s."
            r2.b(r7, r6)
        L4c:
            r4.a(r5)
            return
    }

    @Override // N4.m.a
    public final void onRouteUnselected(N4.m r5, N4.m.g r6, int r7) {
            r4 = this;
            int r0 = r6.l
            r1 = 1
            ge.b r2 = com.google.android.gms.internal.cast.P.f52963d
            java.lang.String r3 = r6.f12853c
            if (r0 == r1) goto L13
            java.lang.Object[] r4 = new java.lang.Object[]{r3}
            java.lang.String r5 = "ignore onRouteUnselected for non-remote routeId: %s"
            r2.c(r5, r4)
            return
        L13:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r3}
            java.lang.String r1 = "onRouteUnselected with reason = %d, routeId = %s"
            r2.c(r1, r0)
            com.google.android.gms.internal.cast.O r0 = r4.f52964a     // Catch: android.os.RemoteException -> L28
            android.os.Bundle r6 = r6.f12868s     // Catch: android.os.RemoteException -> L28
            r0.s1(r3, r7, r6)     // Catch: android.os.RemoteException -> L28
            goto L39
        L28:
            java.lang.Class<com.google.android.gms.internal.cast.O> r6 = com.google.android.gms.internal.cast.O.class
            java.lang.String r6 = r6.getSimpleName()
            java.lang.String r7 = "onRouteUnselected"
            java.lang.Object[] r6 = new java.lang.Object[]{r7, r6}
            java.lang.String r7 = "Unable to call %s on %s."
            r2.b(r7, r6)
        L39:
            r4.a(r5)
            return
    }
}
