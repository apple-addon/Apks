package S5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends S5.i<Q5.f> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.net.ConnectivityManager f19135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Object f19136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f19137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final S5.k f19138i;

    public l(android.content.Context r1, V5.c r2) {
            r0 = this;
            r0.<init>(r1, r2)
            android.content.Context r1 = r0.f19129b
            java.lang.String r2 = "connectivity"
            java.lang.Object r1 = r1.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.net.ConnectivityManager"
            kotlin.jvm.internal.l.e(r1, r2)
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
            r0.f19135f = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f19136g = r1
            S5.k r1 = new S5.k
            r1.<init>(r0)
            r0.f19138i = r1
            return
    }

    @Override // S5.i
    public final Q5.f a() {
            r7 = this;
            android.net.ConnectivityManager r0 = r7.f19135f
            android.net.Network r1 = r0.getActiveNetwork()
            android.net.NetworkCapabilities r0 = r0.getNetworkCapabilities(r1)
            if (r0 == 0) goto L13
            boolean r7 = r7.f19137h
            Q5.f r7 = S5.m.a(r0, r7)
            return r7
        L13:
            android.net.ConnectivityManager r0 = r7.f19135f
            boolean r6 = r7.f19137h
            java.lang.String r7 = "connectivityManager"
            kotlin.jvm.internal.l.g(r0, r7)
            android.net.NetworkInfo r7 = r0.getActiveNetworkInfo()     // Catch: java.lang.SecurityException -> L60
            r1 = 1
            r2 = 0
            if (r7 == 0) goto L2d
            boolean r3 = r7.isConnected()     // Catch: java.lang.SecurityException -> L60
            if (r3 == 0) goto L2d
            r3 = r2
            r2 = r1
            goto L2e
        L2d:
            r3 = r2
        L2e:
            android.net.Network r4 = r0.getActiveNetwork()     // Catch: java.lang.SecurityException -> L41
            android.net.NetworkCapabilities r4 = r0.getNetworkCapabilities(r4)     // Catch: java.lang.SecurityException -> L41
            if (r4 == 0) goto L3f
            r5 = 16
            boolean r4 = r4.hasCapability(r5)     // Catch: java.lang.SecurityException -> L41
            goto L49
        L3f:
            r4 = r3
            goto L49
        L41:
            M5.r r4 = M5.r.a()     // Catch: java.lang.SecurityException -> L60
            r4.getClass()     // Catch: java.lang.SecurityException -> L60
            goto L3f
        L49:
            boolean r0 = r0.isActiveNetworkMetered()     // Catch: java.lang.SecurityException -> L60
            if (r7 == 0) goto L57
            boolean r7 = r7.isRoaming()     // Catch: java.lang.SecurityException -> L60
            if (r7 != 0) goto L57
            r5 = r1
            goto L58
        L57:
            r5 = r3
        L58:
            Q5.f r1 = new Q5.f     // Catch: java.lang.SecurityException -> L60
            r3 = r4
            r4 = r0
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.SecurityException -> L60
            goto L70
        L60:
            M5.r r7 = M5.r.a()
            r7.getClass()
            Q5.f r1 = new Q5.f
            r4 = 0
            r5 = 1
            r2 = 0
            r3 = 0
            r1.<init>(r2, r3, r4, r5, r6)
        L70:
            return r1
    }

    @Override // S5.i
    public final void c() {
            r2 = this;
            M5.r r0 = M5.r.a()     // Catch: java.lang.SecurityException -> L1b java.lang.IllegalArgumentException -> L25
            int r1 = S5.m.f19139a     // Catch: java.lang.SecurityException -> L1b java.lang.IllegalArgumentException -> L25
            r0.getClass()     // Catch: java.lang.SecurityException -> L1b java.lang.IllegalArgumentException -> L25
            android.net.ConnectivityManager r0 = r2.f19135f     // Catch: java.lang.SecurityException -> L1b java.lang.IllegalArgumentException -> L25
            S5.k r2 = r2.f19138i     // Catch: java.lang.SecurityException -> L1b java.lang.IllegalArgumentException -> L25
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)     // Catch: java.lang.SecurityException -> L1b java.lang.IllegalArgumentException -> L25
            java.lang.String r1 = "networkCallback"
            kotlin.jvm.internal.l.g(r2, r1)     // Catch: java.lang.SecurityException -> L1b java.lang.IllegalArgumentException -> L25
            r0.registerDefaultNetworkCallback(r2)     // Catch: java.lang.SecurityException -> L1b java.lang.IllegalArgumentException -> L25
            return
        L1b:
            M5.r r2 = M5.r.a()
            int r0 = S5.m.f19139a
            r2.getClass()
            goto L2e
        L25:
            M5.r r2 = M5.r.a()
            int r0 = S5.m.f19139a
            r2.getClass()
        L2e:
            return
    }

    @Override // S5.i
    public final void d() {
            r2 = this;
            M5.r r0 = M5.r.a()     // Catch: java.lang.SecurityException -> L11 java.lang.IllegalArgumentException -> L1b
            int r1 = S5.m.f19139a     // Catch: java.lang.SecurityException -> L11 java.lang.IllegalArgumentException -> L1b
            r0.getClass()     // Catch: java.lang.SecurityException -> L11 java.lang.IllegalArgumentException -> L1b
            android.net.ConnectivityManager r0 = r2.f19135f     // Catch: java.lang.SecurityException -> L11 java.lang.IllegalArgumentException -> L1b
            S5.k r2 = r2.f19138i     // Catch: java.lang.SecurityException -> L11 java.lang.IllegalArgumentException -> L1b
            r0.unregisterNetworkCallback(r2)     // Catch: java.lang.SecurityException -> L11 java.lang.IllegalArgumentException -> L1b
            return
        L11:
            M5.r r2 = M5.r.a()
            int r0 = S5.m.f19139a
            r2.getClass()
            goto L24
        L1b:
            M5.r r2 = M5.r.a()
            int r0 = S5.m.f19139a
            r2.getClass()
        L24:
            return
    }
}
