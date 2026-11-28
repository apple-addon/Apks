package p060ce;

/* JADX INFO: renamed from: ce.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3202b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p146ge.C4993b f37221n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final java.lang.Object f37222o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile p060ce.C3202b f37223p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f37224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p060ce.InterfaceC3218s f37225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p060ce.C3210j f37226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p060ce.C3214n f37227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p060ce.C3203c f37228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p146ge.B f37229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.F f37230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.Z f37231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.U f37232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.List f37233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4377d0 f37234k;
    public final com.google.android.gms.internal.cast.J l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p060ce.C3204d f37235m;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "CastContext"
            r0.<init>(r2, r1)
            p060ce.C3202b.f37221n = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p060ce.C3202b.f37222o = r0
            return
    }

    public C3202b(android.content.Context r8, p060ce.C3203c r9, java.util.List r10, com.google.android.gms.internal.cast.Z r11, p146ge.B r12) throws p060ce.C3206f {
            r7 = this;
            r7.<init>()
            r7.f37224a = r8
            r7.f37228e = r9
            r7.f37231h = r11
            r7.f37229f = r12
            r7.f37233j = r10
            com.google.android.gms.internal.cast.U r0 = new com.google.android.gms.internal.cast.U
            r0.<init>(r8)
            r7.f37232i = r0
            com.google.android.gms.internal.cast.d0 r0 = r11.f53041i
            r7.f37234k = r0
            java.lang.String r0 = r9.f37244a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L28
            com.google.android.gms.internal.cast.J r0 = new com.google.android.gms.internal.cast.J
            r0.<init>(r8, r9, r11)
        L25:
            r7.l = r0
            goto L2a
        L28:
            r0 = 0
            goto L25
        L2a:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.gms.internal.cast.J r1 = r7.l
            if (r1 == 0) goto L3a
            java.lang.String r2 = r1.f37275b
            ce.L r1 = r1.f37276c
            r0.put(r2, r1)
        L3a:
            r1 = 1
            if (r10 == 0) goto L7a
            java.util.Iterator r10 = r10.iterator()
        L41:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L7a
            java.lang.Object r2 = r10.next()
            ce.l r2 = (p060ce.AbstractC3212l) r2
            java.lang.String r3 = "Additional SessionProvider must not be null."
            p283ne.C5538m.i(r2, r3)
            java.lang.String r3 = "Category for SessionProvider must not be null or empty string."
            java.lang.String r4 = r2.f37275b
            p283ne.C5538m.f(r4, r3)
            boolean r3 = r0.containsKey(r4)
            r3 = r3 ^ r1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "SessionProvider for category "
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r6 = " already added"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            p283ne.C5538m.a(r5, r3)
            ce.L r2 = r2.f37276c
            r0.put(r4, r2)
            goto L41
        L7a:
            ce.Q r10 = new ce.Q
            r10.<init>(r1)
            r9.f37241M = r10
            com.google.android.gms.internal.cast.L r10 = com.google.android.gms.internal.cast.G.a(r8)     // Catch: android.os.RemoteException -> L2a9
            android.content.Context r2 = r8.getApplicationContext()     // Catch: android.os.RemoteException -> L2a9
            ve.b r3 = new ve.b     // Catch: android.os.RemoteException -> L2a9
            r3.<init>(r2)     // Catch: android.os.RemoteException -> L2a9
            ce.s r10 = r10.U1(r3, r9, r11, r0)     // Catch: android.os.RemoteException -> L2a9
            r7.f37225b = r10
            ce.x r11 = r10.g()     // Catch: android.os.RemoteException -> L29f
            ce.n r0 = new ce.n
            r0.<init>(r11)
            r7.f37227d = r0
            ce.F r11 = r10.h()     // Catch: android.os.RemoteException -> L295
            ce.j r0 = new ce.j
            r0.<init>(r11, r8)
            r7.f37226c = r0
            java.lang.String r11 = "The log tag cannot be null or empty."
            java.lang.String r2 = "PrecacheManager"
            p283ne.C5538m.f(r2, r11)
            com.google.android.gms.internal.cast.d0 r11 = r7.f37234k
            if (r11 == 0) goto Lc5
            r11.f53107g = r0
            com.google.android.gms.internal.cast.s0 r0 = r11.f53103c
            p283ne.C5538m.h(r0)
            com.apple.android.music.common.views.b r2 = new com.apple.android.music.common.views.b
            r3 = 1
            r2.<init>(r11, r3)
            r0.post(r2)
        Lc5:
            com.google.android.gms.internal.cast.r0 r11 = new com.google.android.gms.internal.cast.r0
            r0 = 3
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newFixedThreadPool(r0)
            boolean r2 = r0 instanceof com.google.android.gms.internal.cast.InterfaceExecutorServiceC4367b6
            if (r2 == 0) goto Ld3
            com.google.android.gms.internal.cast.b6 r0 = (com.google.android.gms.internal.cast.InterfaceExecutorServiceC4367b6) r0
            goto Le6
        Ld3:
            boolean r2 = r0 instanceof java.util.concurrent.ScheduledExecutorService
            if (r2 == 0) goto Le0
            com.google.android.gms.internal.cast.f6 r2 = new com.google.android.gms.internal.cast.f6
            java.util.concurrent.ScheduledExecutorService r0 = (java.util.concurrent.ScheduledExecutorService) r0
            r2.<init>(r0)
        Lde:
            r0 = r2
            goto Le6
        Le0:
            com.google.android.gms.internal.cast.c6 r2 = new com.google.android.gms.internal.cast.c6
            r2.<init>(r0)
            goto Lde
        Le6:
            r11.<init>(r8, r0)
            java.lang.String r8 = "BaseNetUtils"
            java.lang.String r0 = "The log tag cannot be null or empty."
            p283ne.C5538m.f(r8, r0)
            r8 = 0
            java.lang.Object[] r0 = new java.lang.Object[r8]
            ge.b r2 = com.google.android.gms.internal.cast.C4488r0.l
            java.lang.String r3 = "Start monitoring connectivity changes"
            r2.a(r3, r0)
            boolean r0 = r11.f53263f
            if (r0 == 0) goto Lff
            goto L144
        Lff:
            android.net.ConnectivityManager r0 = r11.f53260c
            if (r0 == 0) goto L144
            java.lang.String r2 = "android.permission.ACCESS_NETWORK_STATE"
            android.content.Context r3 = r11.f53264g
            int r2 = p235l2.a.a(r3, r2)
            if (r2 != 0) goto L144
            android.net.Network r2 = r0.getActiveNetwork()
            if (r2 == 0) goto L11c
            android.net.LinkProperties r4 = r0.getLinkProperties(r2)
            if (r4 == 0) goto L11c
            r11.a(r2, r4)
        L11c:
            android.net.NetworkRequest$Builder r2 = new android.net.NetworkRequest$Builder
            r2.<init>()
            android.net.NetworkRequest$Builder r2 = r2.addTransportType(r1)
            boolean r4 = r11.f53266i
            if (r4 == 0) goto L12d
            J3.x0.c(r2)
            goto L139
        L12d:
            com.google.android.gms.internal.cast.p0 r4 = r11.f53267j
            android.content.IntentFilter r5 = new android.content.IntentFilter
            java.lang.String r6 = "android.net.wifi.STATE_CHANGE"
            r5.<init>(r6)
            r3.registerReceiver(r4, r5)
        L139:
            android.net.NetworkRequest r2 = r2.build()
            com.google.android.gms.internal.cast.o0 r3 = r11.f53259b
            r0.registerNetworkCallback(r2, r3)
            r11.f53263f = r1
        L144:
            com.google.android.gms.internal.cast.F r11 = new com.google.android.gms.internal.cast.F
            r11.<init>()
            r7.f37230g = r11
            r10.v1(r11)     // Catch: android.os.RemoteException -> L28b
            com.google.android.gms.internal.cast.U r10 = r7.f37232i
            com.google.android.gms.internal.cast.S r10 = r10.f53001a
            java.util.Set r11 = r11.f52898f
            r11.add(r10)
            java.util.ArrayList r9 = r9.f37254x
            java.util.List r9 = java.util.Collections.unmodifiableList(r9)
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L23d
            ge.b r9 = p060ce.C3202b.f37221n
            ce.c r10 = r7.f37228e
            java.util.ArrayList r10 = r10.f37254x
            java.util.List r10 = java.util.Collections.unmodifiableList(r10)
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.Object[] r11 = new java.lang.Object[r8]
            java.lang.String r0 = "Setting Route Discovery for appIds: "
            java.lang.String r10 = r0.concat(r10)
            r9.c(r10, r11)
            com.google.android.gms.internal.cast.U r9 = r7.f37232i
            ce.c r10 = r7.f37228e
            java.util.ArrayList r10 = r10.f37254x
            java.util.List r10 = java.util.Collections.unmodifiableList(r10)
            r9.getClass()
            ge.b r11 = com.google.android.gms.internal.cast.U.f53000f
            int r0 = r10.size()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = r1 + 26
            r2.<init>(r1)
            java.lang.String r1 = "SetRouteDiscovery for "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = " IDs"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.Object[] r1 = new java.lang.Object[r8]
            r11.a(r0, r1)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.Iterator r10 = r10.iterator()
        L1bd:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L1d1
            java.lang.Object r1 = r10.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = com.google.android.gms.internal.cast.A2.a(r1)
            r0.add(r1)
            goto L1bd
        L1d1:
            java.util.Map r10 = r9.f53003c
            java.util.Set r1 = r10.keySet()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[r8]
            java.lang.String r3 = "resetting routes. appIdToRouteInfo has these appId route keys: "
            java.lang.String r1 = r3.concat(r1)
            r11.a(r1, r2)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            monitor-enter(r10)
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L20c
        L1f0:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L20c
            if (r3 == 0) goto L20f
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L20c
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L20c
            java.lang.String r4 = com.google.android.gms.internal.cast.A2.a(r3)     // Catch: java.lang.Throwable -> L20c
            java.lang.Object r4 = r10.get(r4)     // Catch: java.lang.Throwable -> L20c
            com.google.android.gms.internal.cast.Q r4 = (com.google.android.gms.internal.cast.Q) r4     // Catch: java.lang.Throwable -> L20c
            if (r4 == 0) goto L1f0
            r1.put(r3, r4)     // Catch: java.lang.Throwable -> L20c
            goto L1f0
        L20c:
            r0 = move-exception
            r7 = r0
            goto L23b
        L20f:
            r10.clear()     // Catch: java.lang.Throwable -> L20c
            r10.putAll(r1)     // Catch: java.lang.Throwable -> L20c
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L20c
            java.util.Set r10 = r10.keySet()
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.String r1 = "Routes reset. appIdToRouteInfo has these appId route keys: "
            java.lang.String r10 = r1.concat(r10)
            java.lang.Object[] r1 = new java.lang.Object[r8]
            r11.a(r10, r1)
            java.util.LinkedHashSet r11 = r9.f53004d
            monitor-enter(r11)
            r11.clear()     // Catch: java.lang.Throwable -> L237
            r11.addAll(r0)     // Catch: java.lang.Throwable -> L237
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L237
            r9.b()
            goto L23d
        L237:
            r0 = move-exception
            r7 = r0
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L237
            throw r7
        L23b:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L20c
            throw r7
        L23d:
            java.lang.String r0 = "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED"
            java.lang.String r1 = "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE"
            java.lang.String r2 = "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE"
            java.lang.String r3 = "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"
            java.lang.String r4 = "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"
            java.lang.String r5 = "com.google.android.gms.cast.FLAG_CLIENT_ANALYTICS_ENABLED"
            java.lang.String r6 = "com.google.android.gms.cast.FLAG_ANALYTICS_CONSENT_TIMEOUT_SECONDS"
            java.lang.String[] r9 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6}
            Ve.F r9 = r12.e(r9)
            Re.E0 r10 = new Re.E0
            r10.<init>(r7)
            r9.f(r10)
            java.lang.String r9 = "com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"
            java.lang.String[] r9 = new java.lang.String[]{r9}
            le.p$a r10 = p245le.AbstractC5411p.a()
            Od.n r11 = new Od.n
            r11.<init>(r12, r9)
            r10.f64446a = r11
            je.d r9 = p038be.A.f35898d
            je.d[] r9 = new p206je.C5157d[]{r9}
            r10.f64448c = r9
            r10.f64447b = r8
            r9 = 8427(0x20eb, float:1.1809E-41)
            r10.f64449d = r9
            le.P r9 = r10.a()
            Ve.F r8 = r12.d(r8, r9)
            ce.M r9 = new ce.M
            r9.<init>(r7)
            r8.f(r9)
            return
        L28b:
            r0 = move-exception
            r7 = r0
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Failed to call addAppVisibilityListener"
            r8.<init>(r9, r7)
            throw r8
        L295:
            r0 = move-exception
            r7 = r0
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Failed to call getSessionManagerImpl"
            r8.<init>(r9, r7)
            throw r8
        L29f:
            r0 = move-exception
            r7 = r0
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Failed to call getDiscoveryManagerImpl"
            r8.<init>(r9, r7)
            throw r8
        L2a9:
            r0 = move-exception
            r7 = r0
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Failed to call newCastContextImpl"
            r8.<init>(r9, r7)
            throw r8
    }

    public static Ve.F d(android.content.Context r7, java.util.concurrent.ExecutorService r8) {
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            ce.b r0 = p060ce.C3202b.f37223p
            if (r0 != 0) goto L2d
            android.content.Context r2 = r7.getApplicationContext()
            ce.g r4 = g(r2)
            ce.c r3 = r4.getCastOptions(r2)
            ge.B r6 = new ge.B
            r6.<init>(r2)
            com.google.android.gms.internal.cast.Z r5 = new com.google.android.gms.internal.cast.Z
            N4.m r7 = N4.m.d(r2)
            r5.<init>(r2, r7, r3, r6)
            ce.N r1 = new ce.N
            r1.<init>(r2, r3, r4, r5, r6)
            Ve.F r7 = Ve.n.c(r8, r1)
            return r7
        L2d:
            ce.b r7 = p060ce.C3202b.f37223p
            Ve.F r7 = Ve.n.e(r7)
            return r7
    }

    public static p060ce.C3202b e(android.content.Context r8) throws java.lang.IllegalStateException {
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            ce.b r0 = p060ce.C3202b.f37223p
            if (r0 != 0) goto L45
            java.lang.Object r1 = p060ce.C3202b.f37222o
            monitor-enter(r1)
            ce.b r0 = p060ce.C3202b.f37223p     // Catch: java.lang.Throwable -> L36
            if (r0 != 0) goto L41
            android.content.Context r3 = r8.getApplicationContext()     // Catch: java.lang.Throwable -> L36
            ce.g r8 = g(r3)     // Catch: java.lang.Throwable -> L36
            ce.c r4 = r8.getCastOptions(r3)     // Catch: java.lang.Throwable -> L36
            ge.B r7 = new ge.B     // Catch: java.lang.Throwable -> L36
            r7.<init>(r3)     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.internal.cast.Z r6 = new com.google.android.gms.internal.cast.Z     // Catch: java.lang.Throwable -> L36
            N4.m r0 = N4.m.d(r3)     // Catch: java.lang.Throwable -> L36
            r6.<init>(r3, r0, r4, r7)     // Catch: java.lang.Throwable -> L36
            ce.b r2 = new ce.b     // Catch: java.lang.Throwable -> L36 p060ce.C3206f -> L39
            java.util.List r5 = r8.getAdditionalSessionProviders(r3)     // Catch: java.lang.Throwable -> L36 p060ce.C3206f -> L39
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L36 p060ce.C3206f -> L39
            p060ce.C3202b.f37223p = r2     // Catch: java.lang.Throwable -> L36 p060ce.C3206f -> L39
            goto L41
        L36:
            r0 = move-exception
            r8 = r0
            goto L43
        L39:
            r0 = move-exception
            r8 = r0
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L36
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L36
            throw r0     // Catch: java.lang.Throwable -> L36
        L41:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L36
            goto L45
        L43:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L36
            throw r8
        L45:
            ce.b r8 = p060ce.C3202b.f37223p
            return r8
    }

    public static p060ce.InterfaceC3207g g(android.content.Context r4) throws java.lang.IllegalStateException {
            ue.b r0 = p423ue.c.a(r4)     // Catch: java.lang.Throwable -> L45
            java.lang.String r4 = r4.getPackageName()     // Catch: java.lang.Throwable -> L45
            r1 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r4 = r0.a(r1, r4)     // Catch: java.lang.Throwable -> L45
            android.os.Bundle r4 = r4.metaData     // Catch: java.lang.Throwable -> L45
            r0 = 0
            if (r4 != 0) goto L1c
            ge.b r1 = p060ce.C3202b.f37221n     // Catch: java.lang.Throwable -> L45
            java.lang.String r2 = "Bundle is null"
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L45
            r1.c(r2, r3)     // Catch: java.lang.Throwable -> L45
        L1c:
            java.lang.String r1 = "com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME"
            java.lang.String r4 = r4.getString(r1)     // Catch: java.lang.Throwable -> L45
            if (r4 == 0) goto L3d
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch: java.lang.Throwable -> L45
            java.lang.Class<ce.g> r1 = p060ce.InterfaceC3207g.class
            java.lang.Class r4 = r4.asSubclass(r1)     // Catch: java.lang.Throwable -> L45
            java.lang.Class[] r1 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> L45
            java.lang.reflect.Constructor r4 = r4.getDeclaredConstructor(r1)     // Catch: java.lang.Throwable -> L45
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L45
            java.lang.Object r4 = r4.newInstance(r0)     // Catch: java.lang.Throwable -> L45
            ce.g r4 = (p060ce.InterfaceC3207g) r4     // Catch: java.lang.Throwable -> L45
            return r4
        L3d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = "The fully qualified name of the implementation of OptionsProvider must be provided as a metadata in the AndroidManifest.xml with key com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME."
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L45
            throw r4     // Catch: java.lang.Throwable -> L45
        L45:
            r4 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Failed to initialize CastContext."
            r0.<init>(r1, r4)
            throw r0
    }

    public final int a(int r3) {
            r2 = this;
            ce.d r2 = r2.f37235m
            r0 = 0
            if (r2 != 0) goto Lf
            java.lang.Object[] r2 = new java.lang.Object[r0]
            ge.b r3 = p060ce.C3202b.f37221n
            java.lang.String r1 = "castReasonCodes hasn't been initialized yet"
            r3.c(r1, r2)
            return r0
        Lf:
            java.util.Map r2 = r2.f37256a
            if (r2 == 0) goto L2b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r1 = r2.containsKey(r3)
            if (r1 != 0) goto L1e
            goto L2b
        L1e:
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L2b
            int r2 = r2.intValue()
            return r2
        L2b:
            return r0
    }

    public final N4.l b() throws java.lang.IllegalStateException {
            r2 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            ce.s r2 = r2.f37225b     // Catch: android.os.RemoteException -> L10
            android.os.Bundle r2 = r2.d()     // Catch: android.os.RemoteException -> L10
            N4.l r2 = N4.l.b(r2)     // Catch: android.os.RemoteException -> L10
            return r2
        L10:
            java.lang.Class<ce.s> r2 = p060ce.InterfaceC3218s.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r0 = "getMergedSelectorAsBundle"
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r2}
            java.lang.String r0 = "Unable to call %s on %s."
            ge.b r1 = p060ce.C3202b.f37221n
            r1.b(r0, r2)
            r2 = 0
            return r2
    }

    public final p060ce.C3210j c() throws java.lang.IllegalStateException {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            ce.j r1 = r1.f37226c
            return r1
    }

    public final void f(p060ce.AbstractC3213m r6) {
            r5 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            p283ne.C5538m.h(r6)
            com.google.android.gms.internal.cast.Z r5 = r5.f37231h
            com.google.android.gms.internal.cast.d0 r1 = r5.f53041i
            if (r1 == 0) goto L30
            java.lang.Object[] r2 = new java.lang.Object[]{r6}
            java.lang.String r3 = "unregister callback = %s"
            ge.b r4 = com.google.android.gms.internal.cast.C4377d0.f53100j
            r4.a(r3, r2)
            p283ne.C5538m.d(r0)
            java.util.Set r0 = r1.f53102b
            r0.remove(r6)
            N4.m r5 = r5.f53038f
            r5.getClass()
            N4.m.b()
            N4.a r5 = N4.m.c()
            r6 = 0
            r5.f12722f = r6
        L30:
            return
    }
}
