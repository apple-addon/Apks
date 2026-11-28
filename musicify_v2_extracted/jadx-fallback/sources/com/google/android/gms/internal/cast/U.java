package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends N4.m.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p146ge.C4993b f53000f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.S f53001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Set f53002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Map f53003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashSet f53004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4353a0 f53005e;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "MRDiscoveryCallback"
            r0.<init>(r2, r1)
            com.google.android.gms.internal.cast.U.f53000f = r0
            return
    }

    public U(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.cast.a0 r0 = new com.google.android.gms.internal.cast.a0
            r0.<init>(r2)
            r1.f53005e = r0
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.util.Map r2 = java.util.Collections.synchronizedMap(r2)
            r1.f53003c = r2
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            r1.f53004d = r2
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.Set r2 = java.util.Collections.synchronizedSet(r2)
            r1.f53002b = r2
            com.google.android.gms.internal.cast.S r2 = new com.google.android.gms.internal.cast.S
            r2.<init>(r1)
            r1.f53001a = r2
            return
    }

    public final void a(N4.m.g r17, boolean r18) {
            r16 = this;
            r0 = r16
            r1 = r17
            ge.b r2 = com.google.android.gms.internal.cast.U.f53000f
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r18)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r1}
            java.lang.String r4 = "MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s"
            r2.a(r4, r3)
            java.util.Map r3 = r0.f53003c
            java.lang.String r4 = " already removed from appId "
            java.lang.String r5 = " already exists for appId "
            java.lang.String r6 = "Adding/updating route for appId "
            java.lang.String r7 = "Removing route for appId "
            java.lang.String r8 = "appIdToRouteInfo has these appId route keys: "
            monitor-enter(r3)
            java.util.Set r9 = r3.keySet()     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> Lc4
            int r10 = r9.length()     // Catch: java.lang.Throwable -> Lc4
            int r10 = r10 + 45
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc4
            r11.<init>(r10)     // Catch: java.lang.Throwable -> Lc4
            r11.append(r8)     // Catch: java.lang.Throwable -> Lc4
            r11.append(r9)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r8 = r11.toString()     // Catch: java.lang.Throwable -> Lc4
            r9 = 0
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch: java.lang.Throwable -> Lc4
            r2.a(r8, r10)     // Catch: java.lang.Throwable -> Lc4
            java.util.Set r8 = r3.entrySet()     // Catch: java.lang.Throwable -> Lc4
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> Lc4
            r10 = r9
        L4c:
            boolean r11 = r8.hasNext()     // Catch: java.lang.Throwable -> Lc4
            if (r11 == 0) goto L11d
            java.lang.Object r11 = r8.next()     // Catch: java.lang.Throwable -> Lc4
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11     // Catch: java.lang.Throwable -> Lc4
            java.lang.Object r12 = r11.getKey()     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r12 = (java.lang.String) r12     // Catch: java.lang.Throwable -> Lc4
            java.lang.Object r11 = r11.getValue()     // Catch: java.lang.Throwable -> Lc4
            com.google.android.gms.internal.cast.Q r11 = (com.google.android.gms.internal.cast.Q) r11     // Catch: java.lang.Throwable -> Lc4
            N4.l r13 = r11.f52969b     // Catch: java.lang.Throwable -> Lc4
            boolean r13 = r1.h(r13)     // Catch: java.lang.Throwable -> Lc4
            if (r13 == 0) goto L4c
            java.lang.String r10 = "Route "
            if (r18 == 0) goto Lc9
            java.lang.String r13 = java.lang.String.valueOf(r12)     // Catch: java.lang.Throwable -> Lc4
            int r13 = r13.length()     // Catch: java.lang.Throwable -> Lc4
            int r13 = r13 + 32
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc4
            r14.<init>(r13)     // Catch: java.lang.Throwable -> Lc4
            r14.append(r6)     // Catch: java.lang.Throwable -> Lc4
            r14.append(r12)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r13 = r14.toString()     // Catch: java.lang.Throwable -> Lc4
            java.lang.Object[] r14 = new java.lang.Object[r9]     // Catch: java.lang.Throwable -> Lc4
            r2.a(r13, r14)     // Catch: java.lang.Throwable -> Lc4
            java.util.LinkedHashSet r11 = r11.f52968a     // Catch: java.lang.Throwable -> Lc4
            boolean r11 = r11.add(r1)     // Catch: java.lang.Throwable -> Lc4
            if (r11 != 0) goto Lc7
            java.lang.String r13 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> Lc4
            int r14 = r13.length()     // Catch: java.lang.Throwable -> Lc4
            int r14 = r14 + 32
            java.lang.String r15 = java.lang.String.valueOf(r12)     // Catch: java.lang.Throwable -> Lc4
            int r15 = r15.length()     // Catch: java.lang.Throwable -> Lc4
            int r14 = r14 + r15
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc4
            r15.<init>(r14)     // Catch: java.lang.Throwable -> Lc4
            r15.append(r10)     // Catch: java.lang.Throwable -> Lc4
            r15.append(r13)     // Catch: java.lang.Throwable -> Lc4
            r15.append(r5)     // Catch: java.lang.Throwable -> Lc4
            r15.append(r12)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r10 = r15.toString()     // Catch: java.lang.Throwable -> Lc4
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch: java.lang.Throwable -> Lc4
            r2.c(r10, r12)     // Catch: java.lang.Throwable -> Lc4
            goto Lc7
        Lc4:
            r0 = move-exception
            goto L19b
        Lc7:
            r10 = r11
            goto L4c
        Lc9:
            java.lang.String r13 = java.lang.String.valueOf(r12)     // Catch: java.lang.Throwable -> Lc4
            int r13 = r13.length()     // Catch: java.lang.Throwable -> Lc4
            int r13 = r13 + 25
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc4
            r14.<init>(r13)     // Catch: java.lang.Throwable -> Lc4
            r14.append(r7)     // Catch: java.lang.Throwable -> Lc4
            r14.append(r12)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r13 = r14.toString()     // Catch: java.lang.Throwable -> Lc4
            java.lang.Object[] r14 = new java.lang.Object[r9]     // Catch: java.lang.Throwable -> Lc4
            r2.a(r13, r14)     // Catch: java.lang.Throwable -> Lc4
            java.util.LinkedHashSet r11 = r11.f52968a     // Catch: java.lang.Throwable -> Lc4
            boolean r11 = r11.remove(r1)     // Catch: java.lang.Throwable -> Lc4
            if (r11 != 0) goto Lc7
            java.lang.String r13 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> Lc4
            int r14 = r13.length()     // Catch: java.lang.Throwable -> Lc4
            int r14 = r14 + 34
            java.lang.String r15 = java.lang.String.valueOf(r12)     // Catch: java.lang.Throwable -> Lc4
            int r15 = r15.length()     // Catch: java.lang.Throwable -> Lc4
            int r14 = r14 + r15
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc4
            r15.<init>(r14)     // Catch: java.lang.Throwable -> Lc4
            r15.append(r10)     // Catch: java.lang.Throwable -> Lc4
            r15.append(r13)     // Catch: java.lang.Throwable -> Lc4
            r15.append(r4)     // Catch: java.lang.Throwable -> Lc4
            r15.append(r12)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r10 = r15.toString()     // Catch: java.lang.Throwable -> Lc4
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch: java.lang.Throwable -> Lc4
            r2.c(r10, r12)     // Catch: java.lang.Throwable -> Lc4
            goto Lc7
        L11d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc4
            if (r10 == 0) goto L19a
            ge.b r1 = com.google.android.gms.internal.cast.U.f53000f
            java.lang.Object[] r2 = new java.lang.Object[r9]
            java.lang.String r3 = "Invoking callback.onRouteUpdated."
            r1.a(r3, r2)
            java.util.Set r1 = r0.f53002b
            monitor-enter(r1)
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L192
            r2.<init>()     // Catch: java.lang.Throwable -> L192
            java.util.Map r3 = r0.f53003c     // Catch: java.lang.Throwable -> L192
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L192
            java.util.Set r4 = r3.keySet()     // Catch: java.lang.Throwable -> L170
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L170
        L13c:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L170
            if (r5 == 0) goto L172
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L170
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L170
            java.lang.String r6 = com.google.android.gms.internal.cast.A2.a(r5)     // Catch: java.lang.Throwable -> L170
            java.lang.Object r6 = r3.get(r6)     // Catch: java.lang.Throwable -> L170
            com.google.android.gms.internal.cast.Q r6 = (com.google.android.gms.internal.cast.Q) r6     // Catch: java.lang.Throwable -> L170
            if (r6 != 0) goto L159
            int r6 = com.google.android.gms.internal.cast.AbstractC4418i1.f53161c     // Catch: java.lang.Throwable -> L170
            com.google.android.gms.internal.cast.s1 r6 = com.google.android.gms.internal.cast.C4497s1.f53279k     // Catch: java.lang.Throwable -> L170
            goto L166
        L159:
            java.util.LinkedHashSet r6 = r6.f52968a     // Catch: java.lang.Throwable -> L170
            int r7 = com.google.android.gms.internal.cast.AbstractC4418i1.f53161c     // Catch: java.lang.Throwable -> L170
            java.lang.Object[] r6 = r6.toArray()     // Catch: java.lang.Throwable -> L170
            int r7 = r6.length     // Catch: java.lang.Throwable -> L170
            com.google.android.gms.internal.cast.i1 r6 = com.google.android.gms.internal.cast.AbstractC4418i1.r(r7, r6)     // Catch: java.lang.Throwable -> L170
        L166:
            boolean r7 = r6.isEmpty()     // Catch: java.lang.Throwable -> L170
            if (r7 != 0) goto L13c
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L170
            goto L13c
        L170:
            r0 = move-exception
            goto L196
        L172:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L170
            java.util.Set r2 = r2.entrySet()     // Catch: java.lang.Throwable -> L192
            java.util.Set r2 = (java.util.Set) r2     // Catch: java.lang.Throwable -> L192
            com.google.android.gms.internal.cast.AbstractC4410h1.a(r2)     // Catch: java.lang.Throwable -> L192
            java.util.Set r0 = r0.f53002b     // Catch: java.lang.Throwable -> L192
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L192
        L182:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L192
            if (r2 == 0) goto L194
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L192
            ce.I r2 = (p060ce.I) r2     // Catch: java.lang.Throwable -> L192
            r2.a()     // Catch: java.lang.Throwable -> L192
            goto L182
        L192:
            r0 = move-exception
            goto L198
        L194:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L192
            return
        L196:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L170
            throw r0     // Catch: java.lang.Throwable -> L192
        L198:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L192
            throw r0
        L19a:
            return
        L19b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc4
            throw r0
    }

    public final void b() {
            r4 = this;
            java.util.LinkedHashSet r0 = r4.f53004d
            int r0 = r0.size()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = r1 + 33
            r2.<init>(r1)
            java.lang.String r1 = "Starting RouteDiscovery with "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = " IDs"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            ge.b r3 = com.google.android.gms.internal.cast.U.f53000f
            r3.a(r0, r2)
            java.util.Map r0 = r4.f53003c
            java.util.Set r0 = r0.keySet()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r2 = "appIdToRouteInfo has these appId route keys: "
            java.lang.String r0 = r2.concat(r0)
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r3.a(r0, r1)
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 != r1) goto L51
            r4.c()
            return
        L51:
            com.google.android.gms.internal.cast.s0 r0 = new com.google.android.gms.internal.cast.s0
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            com.google.android.gms.internal.cast.T r1 = new com.google.android.gms.internal.cast.T
            r1.<init>(r4)
            r0.post(r1)
            return
    }

    public final void c() {
            r10 = this;
            com.google.android.gms.internal.cast.a0 r0 = r10.f53005e
            N4.m r1 = r0.f53057b
            if (r1 != 0) goto Le
            android.content.Context r1 = r0.f53056a
            N4.m r1 = N4.m.d(r1)
            r0.f53057b = r1
        Le:
            N4.m r1 = r0.f53057b
            if (r1 == 0) goto L15
            r1.j(r10)
        L15:
            java.util.LinkedHashSet r1 = r10.f53004d
            java.lang.String r2 = "Adding mediaRouter callback for control category "
            monitor-enter(r1)
            java.util.Iterator r3 = r1.iterator()     // Catch: java.lang.Throwable -> L61
        L1e:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L61
            r5 = 0
            if (r4 == 0) goto L9e
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L61
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L61
            java.lang.String r6 = p038be.C3117f.a(r4)     // Catch: java.lang.Throwable -> L61
            if (r6 == 0) goto L96
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L61
            r7.<init>()     // Catch: java.lang.Throwable -> L61
            boolean r8 = r7.contains(r6)     // Catch: java.lang.Throwable -> L61
            if (r8 != 0) goto L3f
            r7.add(r6)     // Catch: java.lang.Throwable -> L61
        L3f:
            android.os.Bundle r6 = new android.os.Bundle     // Catch: java.lang.Throwable -> L61
            r6.<init>()     // Catch: java.lang.Throwable -> L61
            java.lang.String r8 = "controlCategories"
            r6.putStringArrayList(r8, r7)     // Catch: java.lang.Throwable -> L61
            N4.l r8 = new N4.l     // Catch: java.lang.Throwable -> L61
            r8.<init>(r6, r7)     // Catch: java.lang.Throwable -> L61
            java.util.Map r6 = r10.f53003c     // Catch: java.lang.Throwable -> L61
            java.lang.Object r7 = r6.get(r4)     // Catch: java.lang.Throwable -> L61
            com.google.android.gms.internal.cast.Q r7 = (com.google.android.gms.internal.cast.Q) r7     // Catch: java.lang.Throwable -> L61
            if (r7 != 0) goto L63
            com.google.android.gms.internal.cast.Q r7 = new com.google.android.gms.internal.cast.Q     // Catch: java.lang.Throwable -> L61
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L61
            r6.put(r4, r7)     // Catch: java.lang.Throwable -> L61
            goto L63
        L61:
            r10 = move-exception
            goto Lb7
        L63:
            ge.b r6 = com.google.android.gms.internal.cast.U.f53000f     // Catch: java.lang.Throwable -> L61
            java.lang.String r4 = p038be.C3117f.a(r4)     // Catch: java.lang.Throwable -> L61
            int r7 = r4.length()     // Catch: java.lang.Throwable -> L61
            int r7 = r7 + 49
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L61
            r9.append(r2)     // Catch: java.lang.Throwable -> L61
            r9.append(r4)     // Catch: java.lang.Throwable -> L61
            java.lang.String r4 = r9.toString()     // Catch: java.lang.Throwable -> L61
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L61
            r6.a(r4, r5)     // Catch: java.lang.Throwable -> L61
            N4.m r4 = r0.f53057b     // Catch: java.lang.Throwable -> L61
            if (r4 != 0) goto L8f
            android.content.Context r4 = r0.f53056a     // Catch: java.lang.Throwable -> L61
            N4.m r4 = N4.m.d(r4)     // Catch: java.lang.Throwable -> L61
            r0.f53057b = r4     // Catch: java.lang.Throwable -> L61
        L8f:
            N4.m r4 = r0.f53057b     // Catch: java.lang.Throwable -> L61
            r5 = 4
            r4.a(r8, r10, r5)     // Catch: java.lang.Throwable -> L61
            goto L1e
        L96:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = "category must not be null"
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L61
            throw r10     // Catch: java.lang.Throwable -> L61
        L9e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L61
            java.util.Map r10 = r10.f53003c
            ge.b r0 = com.google.android.gms.internal.cast.U.f53000f
            java.util.Set r10 = r10.keySet()
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.String r2 = "appIdToRouteInfo has these appId route keys: "
            java.lang.String r10 = r2.concat(r10)
            r0.a(r10, r1)
            return
        Lb7:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L61
            throw r10
    }

    @Override // N4.m.a
    public final void onRouteAdded(N4.m r3, N4.m.g r4) {
            r2 = this;
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            ge.b r0 = com.google.android.gms.internal.cast.U.f53000f
            java.lang.String r1 = "MediaRouterDiscoveryCallback.onRouteAdded."
            r0.a(r1, r3)
            r3 = 1
            r2.a(r4, r3)
            return
    }

    @Override // N4.m.a
    public final void onRouteChanged(N4.m r3, N4.m.g r4) {
            r2 = this;
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            ge.b r0 = com.google.android.gms.internal.cast.U.f53000f
            java.lang.String r1 = "MediaRouterDiscoveryCallback.onRouteChanged."
            r0.a(r1, r3)
            r3 = 1
            r2.a(r4, r3)
            return
    }

    @Override // N4.m.a
    public final void onRouteRemoved(N4.m r4, N4.m.g r5) {
            r3 = this;
            r4 = 0
            java.lang.Object[] r0 = new java.lang.Object[r4]
            ge.b r1 = com.google.android.gms.internal.cast.U.f53000f
            java.lang.String r2 = "MediaRouterDiscoveryCallback.onRouteRemoved."
            r1.a(r2, r0)
            r3.a(r5, r4)
            return
    }
}
