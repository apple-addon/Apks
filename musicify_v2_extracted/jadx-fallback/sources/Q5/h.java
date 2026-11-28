package Q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends android.net.ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q5.h f15676a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Object f15677b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.LinkedHashMap f15678c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static android.net.NetworkCapabilities f15679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f15680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f15681f;

    static {
            Q5.h r0 = new Q5.h
            r0.<init>()
            Q5.h.f15676a = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Q5.h.f15677b = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            Q5.h.f15678c = r0
            return
    }

    public static void a() {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Object r1 = Q5.h.f15677b
            monitor-enter(r1)
            java.util.LinkedHashMap r2 = Q5.h.f15678c     // Catch: java.lang.Throwable -> L45
            java.util.Set r2 = r2.entrySet()     // Catch: java.lang.Throwable -> L45
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L45
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L45
        L14:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L45
            if (r3 == 0) goto L56
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L45
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> L45
            java.lang.Object r4 = r3.getKey()     // Catch: java.lang.Throwable -> L45
            oi.l r4 = (p308oi.l) r4     // Catch: java.lang.Throwable -> L45
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L45
            android.net.NetworkRequest r3 = (android.net.NetworkRequest) r3     // Catch: java.lang.Throwable -> L45
            Q5.h r5 = Q5.h.f15676a     // Catch: java.lang.Throwable -> L45
            android.net.NetworkCapabilities r6 = Q5.h.f15679d     // Catch: java.lang.Throwable -> L45
            r5.getClass()     // Catch: java.lang.Throwable -> L45
            boolean r5 = Q5.h.f15681f     // Catch: java.lang.Throwable -> L45
            if (r5 != 0) goto L3f
            boolean r3 = r3.canBeSatisfiedBy(r6)     // Catch: java.lang.Throwable -> L45
            if (r3 == 0) goto L3f
            r3 = 1
            goto L40
        L3f:
            r3 = 0
        L40:
            if (r3 == 0) goto L47
            Q5.b$a r3 = Q5.b.a.f15658a     // Catch: java.lang.Throwable -> L45
            goto L4d
        L45:
            r0 = move-exception
            goto L7a
        L47:
            Q5.b$b r3 = new Q5.b$b     // Catch: java.lang.Throwable -> L45
            r5 = 7
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L45
        L4d:
            kotlin.Pair r5 = new kotlin.Pair     // Catch: java.lang.Throwable -> L45
            r5.<init>(r4, r3)     // Catch: java.lang.Throwable -> L45
            r0.add(r5)     // Catch: java.lang.Throwable -> L45
            goto L14
        L56:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L45
            monitor-exit(r1)
            java.util.Iterator r0 = r0.iterator()
        L5d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L79
            java.lang.Object r1 = r0.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r2 = r1.component1()
            oi.l r2 = (p308oi.l) r2
            java.lang.Object r1 = r1.component2()
            Q5.b r1 = (Q5.b) r1
            r2.invoke(r1)
            goto L5d
        L79:
            return
        L7a:
            monitor-exit(r1)
            throw r0
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(android.net.Network r1, boolean r2) {
            r0 = this;
            java.lang.String r0 = "network"
            kotlin.jvm.internal.l.g(r1, r0)
            M5.r r0 = M5.r.a()
            int r1 = Q5.k.f15694a
            r0.getClass()
            java.lang.Object r0 = Q5.h.f15677b
            monitor-enter(r0)
            boolean r1 = Q5.h.f15681f     // Catch: java.lang.Throwable -> L20
            if (r1 != r2) goto L17
            monitor-exit(r0)
            return
        L17:
            Q5.h.f15681f = r2     // Catch: java.lang.Throwable -> L20
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L20
            monitor-exit(r0)
            a()
            return
        L20:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(android.net.Network r1, android.net.NetworkCapabilities r2) {
            r0 = this;
            java.lang.String r0 = "network"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "networkCapabilities"
            kotlin.jvm.internal.l.g(r2, r0)
            M5.r r0 = M5.r.a()
            int r1 = Q5.k.f15694a
            r0.getClass()
            java.lang.Object r0 = Q5.h.f15677b
            monitor-enter(r0)
            Q5.h.f15679d = r2     // Catch: java.lang.Throwable -> L1f
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)
            a()
            return
        L1f:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(android.net.Network r4) {
            r3 = this;
            java.lang.String r3 = "network"
            kotlin.jvm.internal.l.g(r4, r3)
            M5.r r3 = M5.r.a()
            int r4 = Q5.k.f15694a
            r3.getClass()
            java.lang.Object r3 = Q5.h.f15677b
            monitor-enter(r3)
            r4 = 0
            Q5.h.f15679d = r4     // Catch: java.lang.Throwable -> L36
            java.util.LinkedHashMap r4 = Q5.h.f15678c     // Catch: java.lang.Throwable -> L36
            java.util.Set r4 = r4.keySet()     // Catch: java.lang.Throwable -> L36
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: java.lang.Throwable -> L36
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L36
        L20:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto L38
            java.lang.Object r0 = r4.next()     // Catch: java.lang.Throwable -> L36
            oi.l r0 = (p308oi.l) r0     // Catch: java.lang.Throwable -> L36
            Q5.b$b r1 = new Q5.b$b     // Catch: java.lang.Throwable -> L36
            r2 = 7
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L36
            r0.invoke(r1)     // Catch: java.lang.Throwable -> L36
            goto L20
        L36:
            r4 = move-exception
            goto L3c
        L38:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L36
            monitor-exit(r3)
            return
        L3c:
            monitor-exit(r3)
            throw r4
    }
}
