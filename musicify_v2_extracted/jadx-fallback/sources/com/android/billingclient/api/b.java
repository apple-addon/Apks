package com.android.billingclient.api;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b extends com.android.billingclient.api.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f37625A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f37626B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f37627C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Bh.b f37628D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public com.google.android.gms.internal.play_billing.H f37629E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public java.util.concurrent.ExecutorService f37630F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final java.lang.Long f37631G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.AbstractC4827w f37632H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f37633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f37634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f37635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f37636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.os.Handler f37637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile p377s6.a0 f37638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.content.Context f37639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p377s6.T f37640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile com.google.android.gms.internal.play_billing.InterfaceC4760f f37641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile p377s6.D f37642j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f37643k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f37644m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f37645n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f37646o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f37647p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f37648q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f37649r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f37650s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f37651t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f37652u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f37653v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f37654x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f37655y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f37656z;

    public b(Bh.b r8, android.content.Context r9, com.android.billingclient.api.a.C0456a r10) {
            r7 = this;
            java.lang.String r0 = "BillingClient"
            r7.<init>()
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r7.f37633a = r1
            r1 = 0
            r7.f37634b = r1
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r2.<init>(r3)
            r7.f37637e = r2
            r7.f37644m = r1
            int r2 = com.google.android.gms.internal.play_billing.H.f53957c
            com.google.android.gms.internal.play_billing.P r2 = com.google.android.gms.internal.play_billing.P.f54002k
            r7.f37629E = r2
            java.util.Random r2 = new java.util.Random
            r2.<init>()
            long r2 = r2.nextLong()
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            r7.f37631G = r4
            com.google.android.gms.internal.play_billing.w r4 = com.google.android.gms.internal.play_billing.C4804q.f54156a
            r7.f37632H = r4
            java.lang.String r4 = "9.1.0"
            r7.f37635c = r4
            java.lang.String r4 = n()
            r7.f37636d = r4
            android.content.Context r5 = r9.getApplicationContext()
            r7.f37639g = r5
            com.google.android.gms.internal.play_billing.K2 r5 = com.google.android.gms.internal.play_billing.L2.D()
            r5.n()
            if (r4 == 0) goto L58
            r5.e()
            com.google.android.gms.internal.play_billing.p1 r6 = r5.f54127b
            com.google.android.gms.internal.play_billing.L2 r6 = (com.google.android.gms.internal.play_billing.L2) r6
            com.google.android.gms.internal.play_billing.L2.C(r6, r4)
        L58:
            android.content.Context r4 = r7.f37639g
            java.lang.String r4 = r4.getPackageName()
            r5.l(r4)
            r5.e()
            com.google.android.gms.internal.play_billing.p1 r4 = r5.f54127b
            com.google.android.gms.internal.play_billing.L2 r4 = (com.google.android.gms.internal.play_billing.L2) r4
            com.google.android.gms.internal.play_billing.L2.H(r4, r2)
            r10.getClass()
            r5.e()
            com.google.android.gms.internal.play_billing.p1 r10 = r5.f54127b
            com.google.android.gms.internal.play_billing.L2 r10 = (com.google.android.gms.internal.play_billing.L2) r10
            com.google.android.gms.internal.play_billing.L2.A(r10)
            int r10 = android.os.Build.VERSION.SDK_INT
            r5.g(r10)
            r5.j()
            r(r5, r9)
            android.content.Context r9 = r7.f37639g     // Catch: java.lang.Throwable -> L99
            android.content.pm.PackageManager r9 = r9.getPackageManager()     // Catch: java.lang.Throwable -> L99
            android.content.Context r10 = r7.f37639g     // Catch: java.lang.Throwable -> L99
            java.lang.String r10 = r10.getPackageName()     // Catch: java.lang.Throwable -> L99
            android.content.pm.PackageInfo r9 = r9.getPackageInfo(r10, r1)     // Catch: java.lang.Throwable -> L99
            int r9 = r9.versionCode     // Catch: java.lang.Throwable -> L99
            r5.h(r9)     // Catch: java.lang.Throwable -> L99
            goto L9c
        L99:
            com.google.android.gms.internal.play_billing.C.h(r0)
        L9c:
            android.content.Context r9 = r7.f37639g
            com.google.android.gms.internal.play_billing.p1 r10 = r5.b()
            com.google.android.gms.internal.play_billing.L2 r10 = (com.google.android.gms.internal.play_billing.L2) r10
            s6.T r1 = new s6.T
            r1.<init>(r9, r10)
            r7.f37640h = r1
            int r9 = com.google.android.gms.internal.play_billing.C.f53942a
            r9 = 5
            android.util.Log.isLoggable(r0, r9)
            android.content.Context r9 = r7.f37639g
            s6.T r10 = r7.f37640h
            s6.a0 r0 = new s6.a0
            r1 = 0
            r0.<init>(r9, r1, r10)
            r7.f37638f = r0
            r7.f37628D = r8
            android.content.Context r7 = r7.f37639g
            r7.getPackageName()
            return
    }

    public b(Bh.b r8, android.content.Context r9, p377s6.InterfaceC6270n r10, com.android.billingclient.api.a.C0456a r11) {
            r7 = this;
            r7.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r7.f37633a = r0
            r0 = 0
            r7.f37634b = r0
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r1.<init>(r2)
            r7.f37637e = r1
            r7.f37644m = r0
            int r1 = com.google.android.gms.internal.play_billing.H.f53957c
            com.google.android.gms.internal.play_billing.P r1 = com.google.android.gms.internal.play_billing.P.f54002k
            r7.f37629E = r1
            java.util.Random r1 = new java.util.Random
            r1.<init>()
            long r1 = r1.nextLong()
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            r7.f37631G = r3
            com.google.android.gms.internal.play_billing.w r3 = com.google.android.gms.internal.play_billing.C4804q.f54156a
            r7.f37632H = r3
            java.lang.String r3 = "9.1.0"
            r7.f37635c = r3
            java.lang.String r3 = n()
            r7.f37636d = r3
            java.lang.String r4 = "BillingClient"
            android.content.Context r5 = r9.getApplicationContext()
            r7.f37639g = r5
            com.google.android.gms.internal.play_billing.K2 r5 = com.google.android.gms.internal.play_billing.L2.D()
            r5.n()
            if (r3 == 0) goto L58
            r5.e()
            com.google.android.gms.internal.play_billing.p1 r6 = r5.f54127b
            com.google.android.gms.internal.play_billing.L2 r6 = (com.google.android.gms.internal.play_billing.L2) r6
            com.google.android.gms.internal.play_billing.L2.C(r6, r3)
        L58:
            android.content.Context r3 = r7.f37639g
            java.lang.String r3 = r3.getPackageName()
            r5.l(r3)
            r5.e()
            com.google.android.gms.internal.play_billing.p1 r3 = r5.f54127b
            com.google.android.gms.internal.play_billing.L2 r3 = (com.google.android.gms.internal.play_billing.L2) r3
            com.google.android.gms.internal.play_billing.L2.H(r3, r1)
            r11.getClass()
            r5.e()
            com.google.android.gms.internal.play_billing.p1 r11 = r5.f54127b
            com.google.android.gms.internal.play_billing.L2 r11 = (com.google.android.gms.internal.play_billing.L2) r11
            com.google.android.gms.internal.play_billing.L2.A(r11)
            int r11 = android.os.Build.VERSION.SDK_INT
            r5.g(r11)
            r5.j()
            r(r5, r9)
            android.content.Context r9 = r7.f37639g     // Catch: java.lang.Throwable -> L99
            android.content.pm.PackageManager r9 = r9.getPackageManager()     // Catch: java.lang.Throwable -> L99
            android.content.Context r11 = r7.f37639g     // Catch: java.lang.Throwable -> L99
            java.lang.String r11 = r11.getPackageName()     // Catch: java.lang.Throwable -> L99
            android.content.pm.PackageInfo r9 = r9.getPackageInfo(r11, r0)     // Catch: java.lang.Throwable -> L99
            int r9 = r9.versionCode     // Catch: java.lang.Throwable -> L99
            r5.h(r9)     // Catch: java.lang.Throwable -> L99
            goto L9c
        L99:
            com.google.android.gms.internal.play_billing.C.h(r4)
        L9c:
            android.content.Context r9 = r7.f37639g
            com.google.android.gms.internal.play_billing.p1 r11 = r5.b()
            com.google.android.gms.internal.play_billing.L2 r11 = (com.google.android.gms.internal.play_billing.L2) r11
            s6.T r0 = new s6.T
            r0.<init>(r9, r11)
            r7.f37640h = r0
            if (r10 != 0) goto Lb3
            int r9 = com.google.android.gms.internal.play_billing.C.f53942a
            r9 = 5
            android.util.Log.isLoggable(r4, r9)
        Lb3:
            android.content.Context r9 = r7.f37639g
            s6.T r11 = r7.f37640h
            s6.a0 r0 = new s6.a0
            r0.<init>(r9, r10, r11)
            r7.f37638f = r0
            r7.f37628D = r8
            android.content.Context r7 = r7.f37639g
            r7.getPackageName()
            return
    }

    public static java.util.concurrent.Future h(java.util.concurrent.Callable r2, long r3, java.lang.Runnable r5, android.os.Handler r6, java.util.concurrent.ExecutorService r7) {
            java.util.concurrent.Future r2 = r7.submit(r2)     // Catch: java.lang.Exception -> L15
            double r3 = (double) r3
            Re.p3 r7 = new Re.p3
            r7.<init>(r2, r5)
            r0 = 4606732058837280358(0x3fee666666666666, double:0.95)
            double r3 = r3 * r0
            long r3 = (long) r3
            r6.postDelayed(r7, r3)
            return r2
        L15:
            java.lang.String r2 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r2)
            r2 = 0
            return r2
    }

    @android.annotation.SuppressLint({"PrivateApi"})
    public static java.lang.String n() {
            r0 = 0
            java.lang.String r1 = "com.android.billingclient.ktx.BuildConfig"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> L14
            java.lang.String r2 = "VERSION_NAME"
            java.lang.reflect.Field r1 = r1.getField(r2)     // Catch: java.lang.Exception -> L14
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L14
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L14
            return r1
        L14:
            return r0
    }

    public static /* bridge */ /* synthetic */ void p(com.android.billingclient.api.b r3, int r4) {
            r3.f37644m = r4
            r0 = 28
            r1 = 0
            r2 = 1
            if (r4 < r0) goto La
            r0 = r2
            goto Lb
        La:
            r0 = r1
        Lb:
            r3.f37627C = r0
            r0 = 26
            if (r4 < r0) goto L13
            r0 = r2
            goto L14
        L13:
            r0 = r1
        L14:
            r3.f37626B = r0
            r0 = 24
            if (r4 < r0) goto L1c
            r0 = r2
            goto L1d
        L1c:
            r0 = r1
        L1d:
            r3.f37625A = r0
            r0 = 23
            if (r4 < r0) goto L25
            r0 = r2
            goto L26
        L25:
            r0 = r1
        L26:
            r3.f37656z = r0
            r0 = 21
            if (r4 < r0) goto L2e
            r0 = r2
            goto L2f
        L2e:
            r0 = r1
        L2f:
            r3.f37655y = r0
            r0 = 20
            if (r4 < r0) goto L37
            r0 = r2
            goto L38
        L37:
            r0 = r1
        L38:
            r3.f37654x = r0
            r0 = 19
            if (r4 < r0) goto L40
            r0 = r2
            goto L41
        L40:
            r0 = r1
        L41:
            r3.w = r0
            r0 = 18
            if (r4 < r0) goto L49
            r0 = r2
            goto L4a
        L49:
            r0 = r1
        L4a:
            r3.f37653v = r0
            r0 = 17
            if (r4 < r0) goto L52
            r0 = r2
            goto L53
        L52:
            r0 = r1
        L53:
            r3.f37652u = r0
            r0 = 16
            if (r4 < r0) goto L5b
            r0 = r2
            goto L5c
        L5b:
            r0 = r1
        L5c:
            r3.f37651t = r0
            r0 = 15
            if (r4 < r0) goto L64
            r0 = r2
            goto L65
        L64:
            r0 = r1
        L65:
            r3.f37650s = r0
            r0 = 14
            if (r4 < r0) goto L6d
            r0 = r2
            goto L6e
        L6d:
            r0 = r1
        L6e:
            r3.f37649r = r0
            r0 = 12
            if (r4 < r0) goto L76
            r0 = r2
            goto L77
        L76:
            r0 = r1
        L77:
            r3.f37648q = r0
            r0 = 9
            if (r4 < r0) goto L7f
            r0 = r2
            goto L80
        L7f:
            r0 = r1
        L80:
            r3.f37647p = r0
            r0 = 8
            if (r4 < r0) goto L88
            r0 = r2
            goto L89
        L88:
            r0 = r1
        L89:
            r3.f37646o = r0
            r0 = 6
            if (r4 < r0) goto L8f
            r1 = r2
        L8f:
            r3.f37645n = r1
            return
    }

    public static void q(com.android.billingclient.api.b r9, int r10) {
            if (r10 != 0) goto L72
            java.lang.Object r10 = r9.f37633a
            monitor-enter(r10)
            int r0 = r9.f37634b     // Catch: java.lang.Throwable -> Lc
            r1 = 3
            if (r0 != r1) goto Lf
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            r9 = r0
            goto L70
        Lf:
            r0 = 2
            r9.E(r0)     // Catch: java.lang.Throwable -> Lc
            s6.a0 r1 = r9.f37638f     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            if (r1 == 0) goto L1b
            s6.a0 r1 = r9.f37638f     // Catch: java.lang.Throwable -> Lc
            goto L1c
        L1b:
            r1 = r2
        L1c:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lc
            if (r1 == 0) goto L6f
            boolean r9 = r9.f37655y
            android.content.IntentFilter r5 = new android.content.IntentFilter
            java.lang.String r10 = "com.android.vending.billing.PURCHASES_UPDATED"
            r5.<init>(r10)
            android.content.IntentFilter r10 = new android.content.IntentFilter
            java.lang.String r3 = "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"
            r10.<init>(r3)
            java.lang.String r3 = "com.android.vending.billing.ALTERNATIVE_BILLING"
            r10.addAction(r3)
            r1.f75281f = r9
            s6.Z r9 = r1.f75280e
            android.content.Context r3 = r1.f75276a
            r9.a(r3, r10)
            boolean r9 = r1.f75281f
            if (r9 == 0) goto L6a
            s6.Z r4 = r1.f75279d
            monitor-enter(r4)
            boolean r9 = r4.f75271a     // Catch: java.lang.Throwable -> L5e
            if (r9 == 0) goto L4a
            monitor-exit(r4)
            return
        L4a:
            int r9 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L5e
            java.lang.String r6 = "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST"
            r10 = 33
            r1 = 1
            if (r9 < r10) goto L61
            boolean r9 = r4.f75272b     // Catch: java.lang.Throwable -> L5e
            if (r1 == r9) goto L58
            r0 = 4
        L58:
            r8 = r0
            r7 = 0
            r3.registerReceiver(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L5e
            goto L64
        L5e:
            r0 = move-exception
            r9 = r0
            goto L68
        L61:
            r3.registerReceiver(r4, r5, r6, r2)     // Catch: java.lang.Throwable -> L5e
        L64:
            r4.f75271a = r1     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r4)
            return
        L68:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5e
            throw r9
        L6a:
            s6.Z r9 = r1.f75279d
            r9.a(r3, r5)
        L6f:
            return
        L70:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lc
            throw r9
        L72:
            r10 = 0
            r9.E(r10)
            return
    }

    public static final void r(com.google.android.gms.internal.play_billing.K2 r4, android.content.Context r5) {
            java.lang.String r0 = "activity"
            java.lang.Object r5 = r5.getSystemService(r0)     // Catch: java.lang.RuntimeException -> L54
            android.app.ActivityManager r5 = (android.app.ActivityManager) r5     // Catch: java.lang.RuntimeException -> L54
            if (r5 == 0) goto L53
            android.app.ActivityManager$MemoryInfo r0 = new android.app.ActivityManager$MemoryInfo     // Catch: java.lang.RuntimeException -> L54
            r0.<init>()     // Catch: java.lang.RuntimeException -> L54
            r5.getMemoryInfo(r0)     // Catch: java.lang.RuntimeException -> L54
            long r0 = r0.totalMem     // Catch: java.lang.RuntimeException -> L54
            r2 = 1048576(0x100000, double:5.180654E-318)
            long r0 = r0 / r2
            int r5 = (int) r0     // Catch: java.lang.RuntimeException -> L54
            r4.e()     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.p1 r0 = r4.f54127b     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.L2 r0 = (com.google.android.gms.internal.play_billing.L2) r0     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.L2.z(r0, r5)     // Catch: java.lang.RuntimeException -> L54
            java.lang.String r5 = android.os.Build.BRAND     // Catch: java.lang.RuntimeException -> L54
            r4.e()     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.p1 r5 = r4.f54127b     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.L2 r5 = (com.google.android.gms.internal.play_billing.L2) r5     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.L2.v(r5)     // Catch: java.lang.RuntimeException -> L54
            java.lang.String r5 = android.os.Build.MODEL     // Catch: java.lang.RuntimeException -> L54
            r4.e()     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.p1 r5 = r4.f54127b     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.L2 r5 = (com.google.android.gms.internal.play_billing.L2) r5     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.L2.y(r5)     // Catch: java.lang.RuntimeException -> L54
            java.lang.String r5 = android.os.Build.MANUFACTURER     // Catch: java.lang.RuntimeException -> L54
            r4.e()     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.p1 r5 = r4.f54127b     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.L2 r5 = (com.google.android.gms.internal.play_billing.L2) r5     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.L2.x(r5)     // Catch: java.lang.RuntimeException -> L54
            java.lang.String r5 = android.os.Build.FINGERPRINT     // Catch: java.lang.RuntimeException -> L54
            r4.e()     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.p1 r4 = r4.f54127b     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.L2 r4 = (com.google.android.gms.internal.play_billing.L2) r4     // Catch: java.lang.RuntimeException -> L54
            com.google.android.gms.internal.play_billing.L2.w(r4)     // Catch: java.lang.RuntimeException -> L54
        L53:
            return
        L54:
            java.lang.String r4 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r4)
            return
    }

    public final void A(int r2, com.google.android.gms.internal.play_billing.A2 r3, java.lang.Exception r4) {
            r1 = this;
            java.lang.String r0 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r0)
            s6.T r1 = r1.f37640h
            java.lang.String r4 = p377s6.O.a(r4)
            com.google.android.gms.internal.play_billing.y2 r0 = com.google.android.gms.internal.play_billing.B2.u()     // Catch: java.lang.Throwable -> L36
            r0.h(r2)     // Catch: java.lang.Throwable -> L36
            if (r3 == 0) goto L17
            r0.g(r3)     // Catch: java.lang.Throwable -> L36
        L17:
            if (r4 == 0) goto L23
            r0.e()     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.internal.play_billing.p1 r2 = r0.f54127b     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.internal.play_billing.B2 r2 = (com.google.android.gms.internal.play_billing.B2) r2     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.internal.play_billing.B2.v(r2, r4)     // Catch: java.lang.Throwable -> L36
        L23:
            com.google.android.gms.internal.play_billing.t2 r2 = com.google.android.gms.internal.play_billing.C4822u2.w()     // Catch: java.lang.Throwable -> L36
            r2.g(r0)     // Catch: java.lang.Throwable -> L36
            r3 = 30
            r2.i(r3)     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.internal.play_billing.p1 r2 = r2.b()     // Catch: java.lang.Throwable -> L36
            com.google.android.gms.internal.play_billing.u2 r2 = (com.google.android.gms.internal.play_billing.C4822u2) r2     // Catch: java.lang.Throwable -> L36
            goto L3c
        L36:
            java.lang.String r2 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r2)
            r2 = 0
        L3c:
            r1.a(r2)
            return
    }

    public final void B(com.google.android.gms.internal.play_billing.C4822u2 r2) {
            r1 = this;
            s6.T r0 = r1.f37640h     // Catch: java.lang.Throwable -> L8
            int r1 = r1.f37644m     // Catch: java.lang.Throwable -> L8
            r0.b(r2, r1)     // Catch: java.lang.Throwable -> L8
            return
        L8:
            java.lang.String r1 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r1)
            return
    }

    public final void C(com.google.android.gms.internal.play_billing.C4834x2 r5) {
            r4 = this;
            java.lang.String r0 = "BillingLogger"
            s6.T r1 = r4.f37640h     // Catch: java.lang.Throwable -> L2f
            int r4 = r4.f37644m     // Catch: java.lang.Throwable -> L2f
            r1.getClass()     // Catch: java.lang.Throwable -> L2f
            com.google.android.gms.internal.play_billing.L2 r2 = r1.f75264b     // Catch: java.lang.Throwable -> L2b
            com.google.android.gms.internal.play_billing.l1 r2 = r2.l()     // Catch: java.lang.Throwable -> L2b
            com.google.android.gms.internal.play_billing.K2 r2 = (com.google.android.gms.internal.play_billing.K2) r2     // Catch: java.lang.Throwable -> L2b
            r2.e()     // Catch: java.lang.Throwable -> L2b
            com.google.android.gms.internal.play_billing.p1 r3 = r2.f54127b     // Catch: java.lang.Throwable -> L2b
            com.google.android.gms.internal.play_billing.L2 r3 = (com.google.android.gms.internal.play_billing.L2) r3     // Catch: java.lang.Throwable -> L2b
            com.google.android.gms.internal.play_billing.L2.G(r3, r4)     // Catch: java.lang.Throwable -> L2b
            com.google.android.gms.internal.play_billing.p1 r4 = r2.b()     // Catch: java.lang.Throwable -> L2b
            com.google.android.gms.internal.play_billing.L2 r4 = (com.google.android.gms.internal.play_billing.L2) r4     // Catch: java.lang.Throwable -> L2b
            r1.f75264b = r4     // Catch: java.lang.Throwable -> L2b
            r1.j(r5, r4)     // Catch: java.lang.Throwable -> L27
            goto L2e
        L27:
            com.google.android.gms.internal.play_billing.C.h(r0)     // Catch: java.lang.Throwable -> L2b
            goto L2e
        L2b:
            com.google.android.gms.internal.play_billing.C.h(r0)     // Catch: java.lang.Throwable -> L2f
        L2e:
            return
        L2f:
            java.lang.String r4 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r4)
            return
    }

    public final void D(com.android.billingclient.api.d r4, com.google.android.gms.internal.play_billing.A2 r5) {
            r3 = this;
            int r0 = p377s6.O.f75262a     // Catch: java.lang.Throwable -> L28
            com.google.android.gms.internal.play_billing.F2 r0 = com.google.android.gms.internal.play_billing.F2.zza     // Catch: java.lang.Throwable -> L28
            r1 = 6
            r2 = 0
            com.google.android.gms.internal.play_billing.u2 r4 = p377s6.O.b(r5, r1, r4, r2, r0)     // Catch: java.lang.Throwable -> L28
            com.google.android.gms.internal.play_billing.l1 r4 = r4.l()     // Catch: java.lang.Throwable -> L28
            com.google.android.gms.internal.play_billing.t2 r4 = (com.google.android.gms.internal.play_billing.C4818t2) r4     // Catch: java.lang.Throwable -> L28
            com.google.android.gms.internal.play_billing.j3 r5 = com.google.android.gms.internal.play_billing.k3.t()     // Catch: java.lang.Throwable -> L28
            r0 = 0
            r5.g(r0)     // Catch: java.lang.Throwable -> L28
            r5.h()     // Catch: java.lang.Throwable -> L28
            r4.h(r5)     // Catch: java.lang.Throwable -> L28
            com.google.android.gms.internal.play_billing.p1 r4 = r4.b()     // Catch: java.lang.Throwable -> L28
            com.google.android.gms.internal.play_billing.u2 r4 = (com.google.android.gms.internal.play_billing.C4822u2) r4     // Catch: java.lang.Throwable -> L28
            r3.B(r4)     // Catch: java.lang.Throwable -> L28
            return
        L28:
            java.lang.String r3 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r3)
            return
    }

    public final void E(int r7) {
            r6 = this;
            java.lang.String r0 = "Setting clientState from "
            java.lang.Object r1 = r6.f37633a
            monitor-enter(r1)
            int r2 = r6.f37634b     // Catch: java.lang.Throwable -> Lc
            r3 = 3
            if (r2 != r3) goto Le
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r6 = move-exception
            goto L51
        Le:
            java.lang.String r2 = "BillingClient"
            int r3 = r6.f37634b     // Catch: java.lang.Throwable -> Lc
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L23
            if (r3 == r5) goto L20
            if (r3 == r4) goto L1d
            java.lang.String r3 = "CLOSED"
            goto L25
        L1d:
            java.lang.String r3 = "CONNECTED"
            goto L25
        L20:
            java.lang.String r3 = "CONNECTING"
            goto L25
        L23:
            java.lang.String r3 = "DISCONNECTED"
        L25:
            if (r7 == 0) goto L34
            if (r7 == r5) goto L31
            if (r7 == r4) goto L2e
            java.lang.String r4 = "CLOSED"
            goto L36
        L2e:
            java.lang.String r4 = "CONNECTED"
            goto L36
        L31:
            java.lang.String r4 = "CONNECTING"
            goto L36
        L34:
            java.lang.String r4 = "DISCONNECTED"
        L36:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc
            r5.<init>(r0)     // Catch: java.lang.Throwable -> Lc
            r5.append(r3)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r0 = " to "
            r5.append(r0)     // Catch: java.lang.Throwable -> Lc
            r5.append(r4)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> Lc
            com.google.android.gms.internal.play_billing.C.g(r2, r0)     // Catch: java.lang.Throwable -> Lc
            r6.f37634b = r7     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            return
        L51:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r6
    }

    public final void F(p377s6.InterfaceC6260d r8) {
            r7 = this;
            java.lang.Object r0 = r7.f37633a
            monitor-enter(r0)
            boolean r1 = r7.J()     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto L13
            com.android.billingclient.api.d r7 = r7.k()     // Catch: java.lang.Throwable -> L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            goto L116
        L10:
            r7 = move-exception
            goto L11f
        L13:
            int r1 = r7.f37634b     // Catch: java.lang.Throwable -> L10
            r2 = 1
            r3 = 5
            if (r1 != r2) goto L2b
            java.lang.String r1 = "BillingClient"
            int r2 = com.google.android.gms.internal.play_billing.C.f53942a     // Catch: java.lang.Throwable -> L10
            android.util.Log.isLoggable(r1, r3)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzK     // Catch: java.lang.Throwable -> L10
            com.android.billingclient.api.d r2 = com.android.billingclient.api.i.f37731d     // Catch: java.lang.Throwable -> L10
            r7.D(r2, r1)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
        L28:
            r7 = r2
            goto L116
        L2b:
            int r1 = r7.f37634b     // Catch: java.lang.Throwable -> L10
            r4 = 3
            if (r1 != r4) goto L40
            java.lang.String r1 = "BillingClient"
            int r2 = com.google.android.gms.internal.play_billing.C.f53942a     // Catch: java.lang.Throwable -> L10
            android.util.Log.isLoggable(r1, r3)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzL     // Catch: java.lang.Throwable -> L10
            com.android.billingclient.api.d r2 = com.android.billingclient.api.i.f37737j     // Catch: java.lang.Throwable -> L10
            r7.D(r2, r1)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            goto L28
        L40:
            r7.E(r2)     // Catch: java.lang.Throwable -> L10
            r7.G()     // Catch: java.lang.Throwable -> L10
            java.lang.String r1 = "BillingClient"
            java.lang.String r4 = "Starting in-app billing setup."
            com.google.android.gms.internal.play_billing.C.g(r1, r4)     // Catch: java.lang.Throwable -> L10
            s6.D r1 = new s6.D     // Catch: java.lang.Throwable -> L10
            r1.<init>(r7, r8)     // Catch: java.lang.Throwable -> L10
            r7.f37642j = r1     // Catch: java.lang.Throwable -> L10
            s6.D r1 = r7.f37642j     // Catch: java.lang.Throwable -> L10
            com.android.billingclient.api.b r4 = r1.f75238d     // Catch: java.lang.Throwable -> L10
            java.lang.Object r4 = r4.f37633a     // Catch: java.lang.Throwable -> L10
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.internal.play_billing.t r1 = r1.f75236b     // Catch: java.lang.Throwable -> L11c
            r5 = 0
            r1.f54169c = r5     // Catch: java.lang.Throwable -> L11c
            r5 = 0
            r1.f54168b = r5     // Catch: java.lang.Throwable -> L11c
            r1.a()     // Catch: java.lang.Throwable -> L11c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "com.android.vending.billing.InAppBillingService.BIND"
            r0.<init>(r1)
            java.lang.String r1 = "com.android.vending"
            r0.setPackage(r1)
            android.content.Context r1 = r7.f37639g
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            java.util.List r1 = r1.queryIntentServices(r0, r5)
            if (r1 == 0) goto L104
            boolean r4 = r1.isEmpty()
            if (r4 != 0) goto L104
            java.lang.Object r1 = r1.get(r5)
            android.content.pm.ResolveInfo r1 = (android.content.pm.ResolveInfo) r1
            android.content.pm.ServiceInfo r1 = r1.serviceInfo
            if (r1 == 0) goto Lfc
            java.lang.String r4 = r1.packageName
            java.lang.String r1 = r1.name
            java.lang.String r6 = "com.android.vending"
            boolean r6 = java.util.Objects.equals(r4, r6)
            if (r6 == 0) goto Lf4
            if (r1 == 0) goto Lf4
            android.content.ComponentName r6 = new android.content.ComponentName
            r6.<init>(r4, r1)
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r0)
            r1.setComponent(r6)
            java.lang.String r0 = r7.f37635c
            java.lang.String r4 = "playBillingLibraryVersion"
            r1.putExtra(r4, r0)
            java.lang.Object r0 = r7.f37633a
            monitor-enter(r0)
            int r4 = r7.f37634b     // Catch: java.lang.Throwable -> Lc1
            r6 = 2
            if (r4 != r6) goto Lc3
            com.android.billingclient.api.d r7 = r7.k()     // Catch: java.lang.Throwable -> Lc1
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc1
            goto L116
        Lc1:
            r7 = move-exception
            goto Lf2
        Lc3:
            int r4 = r7.f37634b     // Catch: java.lang.Throwable -> Lc1
            if (r4 == r2) goto Ld6
            java.lang.String r1 = "BillingClient"
            android.util.Log.isLoggable(r1, r3)     // Catch: java.lang.Throwable -> Lc1
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzba     // Catch: java.lang.Throwable -> Lc1
            com.android.billingclient.api.d r2 = com.android.billingclient.api.i.f37737j     // Catch: java.lang.Throwable -> Lc1
            r7.D(r2, r1)     // Catch: java.lang.Throwable -> Lc1
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc1
            goto L28
        Ld6:
            s6.D r4 = r7.f37642j     // Catch: java.lang.Throwable -> Lc1
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc1
            android.content.Context r0 = r7.f37639g
            boolean r0 = r0.bindService(r1, r4, r2)
            if (r0 == 0) goto Lea
            java.lang.String r7 = "BillingClient"
            java.lang.String r0 = "Service was bonded successfully."
            com.google.android.gms.internal.play_billing.C.g(r7, r0)
            r7 = 0
            goto L116
        Lea:
            java.lang.String r0 = "BillingClient"
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzM
            android.util.Log.isLoggable(r0, r3)
            goto L106
        Lf2:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc1
            throw r7
        Lf4:
            java.lang.String r0 = "BillingClient"
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzN
            android.util.Log.isLoggable(r0, r3)
            goto L106
        Lfc:
            java.lang.String r0 = "BillingClient"
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzN
            android.util.Log.isLoggable(r0, r3)
            goto L106
        L104:
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzO
        L106:
            r7.E(r5)
            java.lang.String r0 = "BillingClient"
            java.lang.String r2 = "Billing service unavailable on device."
            com.google.android.gms.internal.play_billing.C.g(r0, r2)
            com.android.billingclient.api.d r0 = com.android.billingclient.api.i.f37729b
            r7.D(r0, r1)
            r7 = r0
        L116:
            if (r7 == 0) goto L11b
            r8.onBillingSetupFinished(r7)
        L11b:
            return
        L11c:
            r7 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11c
            throw r7     // Catch: java.lang.Throwable -> L10
        L11f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r7
    }

    public final void G() {
            r4 = this;
            java.lang.Object r0 = r4.f37633a
            monitor-enter(r0)
            s6.D r1 = r4.f37642j     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L26
            r1 = 0
            android.content.Context r2 = r4.f37639g     // Catch: java.lang.Throwable -> L16
            s6.D r3 = r4.f37642j     // Catch: java.lang.Throwable -> L16
            r2.unbindService(r3)     // Catch: java.lang.Throwable -> L16
            r4.f37641i = r1     // Catch: java.lang.Throwable -> L14
            r4.f37642j = r1     // Catch: java.lang.Throwable -> L14
            goto L26
        L14:
            r4 = move-exception
            goto L28
        L16:
            java.lang.String r2 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r2)     // Catch: java.lang.Throwable -> L20
            r4.f37641i = r1     // Catch: java.lang.Throwable -> L14
            r4.f37642j = r1     // Catch: java.lang.Throwable -> L14
            goto L26
        L20:
            r2 = move-exception
            r4.f37641i = r1     // Catch: java.lang.Throwable -> L14
            r4.f37642j = r1     // Catch: java.lang.Throwable -> L14
            throw r2     // Catch: java.lang.Throwable -> L14
        L26:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L28:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r4
    }

    public final boolean H() {
            r4 = this;
            java.lang.String r0 = "BillingClient"
            java.lang.String r1 = "Reconnection succeeded with result: "
            java.lang.String r2 = "Already connected or not opted into auto reconnection."
            com.google.android.gms.internal.play_billing.C.g(r0, r2)     // Catch: java.lang.Exception -> L26
            com.android.billingclient.api.d r2 = com.android.billingclient.api.i.f37736i     // Catch: java.lang.Exception -> L26
            com.google.android.gms.internal.play_billing.n0 r3 = new com.google.android.gms.internal.play_billing.n0     // Catch: java.lang.Exception -> L26
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L26
            r3.getClass()     // Catch: java.lang.Exception -> L26
            int r2 = r2.f37672a     // Catch: java.lang.Exception -> L26
            if (r2 != 0) goto L28
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L26
            r3.<init>(r1)     // Catch: java.lang.Exception -> L26
            r3.append(r2)     // Catch: java.lang.Exception -> L26
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> L26
            com.google.android.gms.internal.play_billing.C.g(r0, r1)     // Catch: java.lang.Exception -> L26
            goto L3b
        L26:
            r1 = move-exception
            goto L2d
        L28:
            r1 = 5
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Exception -> L26
            goto L3b
        L2d:
            boolean r1 = r1 instanceof java.lang.InterruptedException
            if (r1 == 0) goto L38
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L38:
            com.google.android.gms.internal.play_billing.C.h(r0)
        L3b:
            boolean r4 = r4.J()
            return r4
    }

    public final boolean I(long r20) {
            r19 = this;
            r2 = r19
            com.google.android.gms.internal.play_billing.w r3 = r2.f37632H
            if (r3 == 0) goto Lc7
            long r4 = r3.a()
            int r6 = Gj.C1149a.f5513d
            r8 = r20
            r7 = 1
        Lf:
            java.lang.String r10 = "BillingClient"
            r11 = 5
            if (r7 > r6) goto Lbd
            r12 = 0
            long r8 = java.lang.Math.max(r12, r8)     // Catch: java.lang.Exception -> L28
            int r0 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r0 > 0) goto L2a
            int r0 = com.google.android.gms.internal.play_billing.C.f53942a     // Catch: java.lang.Exception -> L28
            android.util.Log.isLoggable(r10, r11)     // Catch: java.lang.Exception -> L28
            boolean r0 = r2.J()     // Catch: java.lang.Exception -> L28
            return r0
        L28:
            r0 = move-exception
            goto L59
        L2a:
            java.lang.String r0 = "Already connected or not opted into auto reconnection."
            com.google.android.gms.internal.play_billing.C.g(r10, r0)     // Catch: java.lang.Exception -> L28
            com.android.billingclient.api.d r0 = com.android.billingclient.api.i.f37736i     // Catch: java.lang.Exception -> L28
            com.google.android.gms.internal.play_billing.n0 r8 = new com.google.android.gms.internal.play_billing.n0     // Catch: java.lang.Exception -> L28
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L28
            r8.getClass()     // Catch: java.lang.Exception -> L28
            int r0 = r0.f37672a     // Catch: java.lang.Exception -> L28
            if (r0 != 0) goto L55
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L28
            r8.<init>()     // Catch: java.lang.Exception -> L28
            java.lang.String r9 = "Reconnection succeeded with result: "
            r8.append(r9)     // Catch: java.lang.Exception -> L28
            r8.append(r0)     // Catch: java.lang.Exception -> L28
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Exception -> L28
            com.google.android.gms.internal.play_billing.C.g(r10, r0)     // Catch: java.lang.Exception -> L28
            boolean r0 = r2.J()     // Catch: java.lang.Exception -> L28
            return r0
        L55:
            android.util.Log.isLoggable(r10, r11)     // Catch: java.lang.Exception -> L28
            goto L67
        L59:
            boolean r0 = r0 instanceof java.lang.InterruptedException
            if (r0 == 0) goto L64
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L64:
            com.google.android.gms.internal.play_billing.C.h(r10)
        L67:
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r8 = r3.a()
            long r8 = r8 - r4
            long r8 = r8 + r12
            java.util.concurrent.TimeUnit r14 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r8 = r0.convert(r8, r14)
            long r8 = r20 - r8
            int r15 = r7 + (-1)
            r16 = 1
            double r1 = (double) r15
            r17 = r12
            r12 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r1 = java.lang.Math.pow(r12, r1)
            long r1 = (long) r1
            r12 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r12
            int r12 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r12 >= 0) goto L94
            android.util.Log.isLoggable(r10, r11)
            boolean r0 = r19.J()
            return r0
        L94:
            if (r7 >= r6) goto Lb7
            int r12 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r12 <= 0) goto Lb7
            java.lang.Thread.sleep(r1)     // Catch: java.lang.InterruptedException -> Lac
            long r1 = r3.a()     // Catch: java.lang.InterruptedException -> Lac
            long r1 = r1 - r4
            long r1 = r1 + r17
            long r0 = r0.convert(r1, r14)     // Catch: java.lang.InterruptedException -> Lac
            long r0 = r20 - r0
            r8 = r0
            goto Lb7
        Lac:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            com.google.android.gms.internal.play_billing.C.h(r10)
            goto Lbd
        Lb7:
            int r7 = r7 + 1
            r2 = r19
            goto Lf
        Lbd:
            int r0 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r10, r11)
            boolean r0 = r19.J()
            return r0
        Lc7:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "ticker"
            r0.<init>(r1)
            throw r0
    }

    public final boolean J() {
            r4 = this;
            java.lang.Object r0 = r4.f37633a
            monitor-enter(r0)
            int r1 = r4.f37634b     // Catch: java.lang.Throwable -> L13
            r2 = 2
            r3 = 0
            if (r1 != r2) goto L15
            com.google.android.gms.internal.play_billing.f r1 = r4.f37641i     // Catch: java.lang.Throwable -> L13
            if (r1 == 0) goto L15
            s6.D r4 = r4.f37642j     // Catch: java.lang.Throwable -> L13
            if (r4 == 0) goto L15
            r3 = 1
            goto L15
        L13:
            r4 = move-exception
            goto L17
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            return r3
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r4
    }

    public final void K(com.android.billingclient.api.d r2) {
            r1 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 == 0) goto L7
            return
        L7:
            ge.G r0 = new ge.G
            r0.<init>(r1, r2)
            android.os.Handler r1 = r1.f37637e
            r1.post(r0)
            return
    }

    @Override // com.android.billingclient.api.a
    public void a(p377s6.C6258b r7, p377s6.InterfaceC6259c r8) {
            r6 = this;
            s6.t r0 = new s6.t
            r0.<init>(r6, r8, r7)
            Re.m3 r3 = new Re.m3
            r7 = 2
            r3.<init>(r6, r7, r8)
            android.os.Handler r4 = r6.i()
            java.util.concurrent.ExecutorService r5 = r6.g()
            r1 = 30000(0x7530, double:1.4822E-319)
            java.util.concurrent.Future r7 = h(r0, r1, r3, r4, r5)
            if (r7 != 0) goto L28
            com.android.billingclient.api.d r7 = r6.l()
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzy
            r1 = 3
            r6.u(r1, r7, r0)
            r8.onAcknowledgePurchaseResponse(r7)
        L28:
            return
    }

    @Override // com.android.billingclient.api.a
    public void b() {
            r4 = this;
            int r0 = p377s6.O.f75262a     // Catch: java.lang.Throwable -> Le
            com.google.android.gms.internal.play_billing.F2 r0 = com.google.android.gms.internal.play_billing.F2.zza     // Catch: java.lang.Throwable -> Le
            r1 = 12
            com.google.android.gms.internal.play_billing.x2 r0 = p377s6.O.c(r1, r0)     // Catch: java.lang.Throwable -> Le
            r4.C(r0)     // Catch: java.lang.Throwable -> Le
            goto L13
        Le:
            java.lang.String r0 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r0)
        L13:
            java.lang.Object r0 = r4.f37633a
            monitor-enter(r0)
            s6.a0 r1 = r4.f37638f     // Catch: java.lang.Throwable -> L29
            if (r1 == 0) goto L2e
            s6.a0 r1 = r4.f37638f     // Catch: java.lang.Throwable -> L29
            s6.Z r2 = r1.f75279d     // Catch: java.lang.Throwable -> L29
            android.content.Context r3 = r1.f75276a     // Catch: java.lang.Throwable -> L29
            r2.b(r3)     // Catch: java.lang.Throwable -> L29
            s6.Z r1 = r1.f75280e     // Catch: java.lang.Throwable -> L29
            r1.b(r3)     // Catch: java.lang.Throwable -> L29
            goto L2e
        L29:
            java.lang.String r1 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r1)     // Catch: java.lang.Throwable -> L52
        L2e:
            java.lang.String r1 = "BillingClient"
            java.lang.String r2 = "Unbinding from service."
            com.google.android.gms.internal.play_billing.C.g(r1, r2)     // Catch: java.lang.Throwable -> L39
            r4.G()     // Catch: java.lang.Throwable -> L39
            goto L3e
        L39:
            java.lang.String r1 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r1)     // Catch: java.lang.Throwable -> L52
        L3e:
            r1 = 3
            r2 = 0
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L56
            java.util.concurrent.ExecutorService r3 = r4.f37630F     // Catch: java.lang.Throwable -> L4c
            if (r3 == 0) goto L4a
            r3.shutdownNow()     // Catch: java.lang.Throwable -> L4c
            r4.f37630F = r2     // Catch: java.lang.Throwable -> L4c
        L4a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L56
            goto L4e
        L4c:
            r2 = move-exception
            goto L54
        L4e:
            r4.E(r1)     // Catch: java.lang.Throwable -> L52
            goto L5c
        L52:
            r4 = move-exception
            goto L63
        L54:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4c
            throw r2     // Catch: java.lang.Throwable -> L56
        L56:
            java.lang.String r2 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r2)     // Catch: java.lang.Throwable -> L5e
            goto L4e
        L5c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L52
            return
        L5e:
            r2 = move-exception
            r4.E(r1)     // Catch: java.lang.Throwable -> L52
            throw r2     // Catch: java.lang.Throwable -> L52
        L63:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L52
            throw r4
    }

    @Override // com.android.billingclient.api.a
    public com.android.billingclient.api.d c(android.app.Activity r29, com.android.billingclient.api.c r30) {
            r28 = this;
            r1 = r28
            r7 = r29
            r5 = r30
            r0 = 0
            r8 = 5
            r2 = 1
            java.util.Random r3 = new java.util.Random
            r3.<init>()
            long r3 = r3.nextLong()
            s6.a0 r6 = r1.f37638f
            if (r6 == 0) goto L74a
            s6.a0 r6 = r1.f37638f
            s6.n r6 = r6.f75277b
            if (r6 == 0) goto L74a
            r5.getClass()
            boolean r6 = r1.H()
            if (r6 != 0) goto L30
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzb
            com.android.billingclient.api.d r2 = com.android.billingclient.api.i.f37737j
            r1.v(r0, r2, r3)
            r1.K(r2)
            return r2
        L30:
            java.lang.Object r6 = r1.f37633a
            monitor-enter(r6)
            s6.D r10 = r1.f37642j     // Catch: java.lang.Throwable -> L3d
            if (r10 == 0) goto L40
            s6.D r10 = r1.f37642j     // Catch: java.lang.Throwable -> L3d
            r10.getClass()     // Catch: java.lang.Throwable -> L3d
            goto L40
        L3d:
            r0 = move-exception
            goto L748
        L40:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L3d
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r10 = r5.f37660d
            r6.addAll(r10)
            com.google.android.gms.internal.play_billing.D r10 = r5.f37659c
            java.util.Iterator r11 = r6.iterator()
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L5c
            java.lang.Object r11 = r11.next()
            goto L5d
        L5c:
            r11 = 0
        L5d:
            s6.X r11 = (p377s6.X) r11
            java.util.Iterator r12 = r10.iterator()
            com.google.android.gms.internal.play_billing.A r12 = (com.google.android.gms.internal.play_billing.A) r12
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L70
            java.lang.Object r12 = r12.next()
            goto L71
        L70:
            r12 = 0
        L71:
            com.android.billingclient.api.c$b r12 = (com.android.billingclient.api.c.b) r12
            if (r11 != 0) goto L745
            com.android.billingclient.api.e r11 = r12.f37663a
            r13 = r5
            r4 = r3
            java.lang.String r3 = r11.f37680c
            java.lang.String r11 = r11.f37681d
            java.lang.String r14 = "subs"
            boolean r14 = r11.equals(r14)
            r15 = r6
            r6 = 0
            if (r14 == 0) goto L9e
            boolean r14 = r1.f37643k
            if (r14 == 0) goto L8c
            goto L9e
        L8c:
            java.lang.String r0 = "BillingClient"
            int r2 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r0, r8)
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzi
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.l
            r1.x(r2, r3, r4, r6)
            r1.K(r3)
            return r3
        L9e:
            com.android.billingclient.api.c$c r14 = r13.f37658b
            r14.getClass()
            int r14 = r14.f37668b
            if (r14 != 0) goto Lc7
            boolean r14 = r13.f37657a
            if (r14 != 0) goto Lc7
            com.google.android.gms.internal.play_billing.D r14 = r13.f37659c
            if (r14 == 0) goto Lc3
            int r6 = r14.size()
            r9 = r0
            r17 = 0
        Lb6:
            if (r9 >= r6) goto Lc5
            java.lang.Object r18 = r14.get(r9)
            com.android.billingclient.api.c$b r18 = (com.android.billingclient.api.c.b) r18
            r18.getClass()
            int r9 = r9 + r2
            goto Lb6
        Lc3:
            r17 = 0
        Lc5:
            r6 = 0
            goto Le0
        Lc7:
            r17 = 0
            boolean r6 = r1.f37645n
            if (r6 != 0) goto Lc5
            java.lang.String r0 = "BillingClient"
            int r2 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r0, r8)
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzr
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37733f
            r6 = 0
            r1.x(r2, r3, r4, r6)
            r1.K(r3)
            return r3
        Le0:
            int r9 = r15.size()
            if (r9 <= r2) goto Lfc
            boolean r9 = r1.f37651t
            if (r9 != 0) goto Lfc
            java.lang.String r0 = "BillingClient"
            int r2 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r0, r8)
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzs
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37742p
            r1.x(r2, r3, r4, r6)
            r1.K(r3)
            return r3
        Lfc:
            boolean r9 = r10.isEmpty()
            if (r9 != 0) goto L118
            boolean r9 = r1.f37652u
            if (r9 != 0) goto L118
            java.lang.String r0 = "BillingClient"
            int r2 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r0, r8)
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzt
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37745s
            r1.x(r2, r3, r4, r6)
            r1.K(r3)
            return r3
        L118:
            com.google.android.gms.internal.play_billing.A r9 = r10.A(r0)
        L11c:
            boolean r14 = r9.hasNext()
            if (r14 == 0) goto L14d
            java.lang.Object r14 = r9.next()
            com.android.billingclient.api.c$b r14 = (com.android.billingclient.api.c.b) r14
            java.lang.String r14 = r14.f37664b
            if (r14 == 0) goto L11c
            java.lang.String r6 = ":"
            boolean r6 = r14.contains(r6)
            if (r6 == 0) goto L14b
            boolean r6 = r1.f37627C
            if (r6 != 0) goto L14b
            java.lang.String r0 = "BillingClient"
            int r2 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r0, r8)
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzbM
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37744r
            r6 = 0
            r1.x(r2, r3, r4, r6)
            r1.K(r3)
            return r3
        L14b:
            r6 = 0
            goto L11c
        L14d:
            com.google.android.gms.internal.play_billing.D r9 = r13.f37659c
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L162
            com.android.billingclient.api.d r9 = com.android.billingclient.api.i.f37736i
            r19 = r2
        L159:
            r20 = r3
            r21 = r4
            r3 = r9
            r23 = r11
            goto L2c8
        L162:
            com.google.android.gms.internal.play_billing.D r9 = r13.f37659c
            java.lang.Object r9 = r9.get(r0)
            com.android.billingclient.api.c$b r9 = (com.android.billingclient.api.c.b) r9
            r14 = r2
        L16b:
            com.google.android.gms.internal.play_billing.D r6 = r13.f37659c
            int r6 = r6.size()
            java.lang.String r0 = "play_pass_subs"
            if (r14 >= r6) goto L1a6
            com.google.android.gms.internal.play_billing.D r6 = r13.f37659c
            java.lang.Object r6 = r6.get(r14)
            com.android.billingclient.api.c$b r6 = (com.android.billingclient.api.c.b) r6
            r19 = r2
            com.android.billingclient.api.e r2 = r6.f37663a
            java.lang.String r2 = r2.f37681d
            com.android.billingclient.api.e r8 = r9.f37663a
            java.lang.String r8 = r8.f37681d
            boolean r2 = r2.equals(r8)
            if (r2 != 0) goto L19f
            com.android.billingclient.api.e r2 = r6.f37663a
            java.lang.String r2 = r2.f37681d
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L19f
            java.lang.String r0 = "All products should have same ProductType."
            r2 = 5
            com.android.billingclient.api.d r9 = com.android.billingclient.api.i.a(r2, r0)
            goto L159
        L19f:
            int r14 = r14 + 1
            r2 = r19
            r0 = 0
            r8 = 5
            goto L16b
        L1a6:
            r19 = r2
            com.android.billingclient.api.e r2 = r9.f37663a
            org.json.JSONObject r2 = r2.f37679b
            java.lang.String r6 = "packageName"
            java.lang.String r2 = r2.optString(r6)
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.util.HashSet r14 = new java.util.HashSet
            r14.<init>()
            com.google.android.gms.internal.play_billing.D r1 = r13.f37659c
            r20 = r3
            int r3 = r1.size()
            r21 = r4
            r4 = 0
        L1c7:
            java.lang.String r5 = "."
            r23 = r11
            com.android.billingclient.api.e r11 = r9.f37663a
            if (r4 >= r3) goto L259
            java.lang.Object r24 = r1.get(r4)
            r25 = r1
            r1 = r24
            com.android.billingclient.api.c$b r1 = (com.android.billingclient.api.c.b) r1
            r1.getClass()
            r24 = r3
            com.android.billingclient.api.e r3 = r1.f37663a
            r26 = r4
            java.util.ArrayList r4 = r3.f37687j
            r27 = r4
            java.lang.String r4 = r3.f37680c
            if (r27 == 0) goto L206
            r27 = r14
            java.lang.String r14 = r1.f37664b
            if (r14 != 0) goto L208
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r2 = 5
            com.android.billingclient.api.d r9 = com.android.billingclient.api.i.a(r2, r0)
        L203:
            r3 = r9
            goto L2c8
        L206:
            r27 = r14
        L208:
            boolean r14 = r8.containsKey(r4)
            if (r14 == 0) goto L225
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ProductId can not be duplicated. Invalid product id: "
            r0.<init>(r1)
            r0.append(r4)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r2 = 5
            com.android.billingclient.api.d r9 = com.android.billingclient.api.i.a(r2, r0)
            goto L203
        L225:
            r8.put(r4, r1)
            java.lang.String r1 = r11.f37681d
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L24d
            java.lang.String r1 = r3.f37681d
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L24d
            org.json.JSONObject r1 = r3.f37679b
            java.lang.String r1 = r1.optString(r6)
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L245
            goto L24d
        L245:
            java.lang.String r0 = "All products must have the same package name."
            r2 = 5
            com.android.billingclient.api.d r9 = com.android.billingclient.api.i.a(r2, r0)
            goto L203
        L24d:
            int r4 = r26 + 1
            r11 = r23
            r3 = r24
            r1 = r25
            r14 = r27
            goto L1c7
        L259:
            r27 = r14
            java.util.Iterator r0 = r27.iterator()
        L25f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L292
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = r8.containsKey(r1)
            if (r2 == 0) goto L25f
            java.lang.Object r0 = r8.get(r1)
            com.android.billingclient.api.c$b r0 = (com.android.billingclient.api.c.b) r0
            r0.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "OldProductId must not be one of the products to be purchased. Invalid old product id: "
            r0.<init>(r2)
            r0.append(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r2 = 5
            com.android.billingclient.api.d r9 = com.android.billingclient.api.i.a(r2, r0)
            goto L203
        L292:
            java.util.ArrayList r0 = r11.f37688k
            java.lang.String r1 = r9.f37664b
            if (r1 == 0) goto L2c4
            if (r0 == 0) goto L2c4
            java.util.Iterator r0 = r0.iterator()
        L29e:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2b3
            java.lang.Object r2 = r0.next()
            com.android.billingclient.api.e$a r2 = (com.android.billingclient.api.e.a) r2
            java.lang.String r3 = r2.f37692d
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L29e
            goto L2b5
        L2b3:
            r2 = r17
        L2b5:
            if (r2 == 0) goto L2c4
            com.android.billingclient.api.j r0 = r2.f37695g
            if (r0 == 0) goto L2c4
            java.lang.String r0 = "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay."
            r2 = 5
            com.android.billingclient.api.d r9 = com.android.billingclient.api.i.a(r2, r0)
            goto L203
        L2c4:
            com.android.billingclient.api.d r9 = com.android.billingclient.api.i.f37736i
            goto L203
        L2c8:
            com.android.billingclient.api.d r0 = com.android.billingclient.api.i.f37736i
            if (r3 == r0) goto L2da
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzbd
            r6 = 0
            r1 = r28
            r4 = r21
            r1.x(r2, r3, r4, r6)
            r1.K(r3)
            return r3
        L2da:
            r6 = 0
            r1 = r28
            r4 = r21
            boolean r0 = r1.f37645n
            if (r0 == 0) goto L60c
            boolean r0 = r1.f37647p
            Bh.b r2 = r1.f37628D
            r2.getClass()
            Bh.b r2 = r1.f37628D
            r2.getClass()
            java.lang.String r2 = r1.f37636d
            java.lang.Long r3 = r1.f37631G
            long r8 = r3.longValue()
            android.content.Context r3 = r1.f37639g
            r3.getPackageName()
            int r3 = com.google.android.gms.internal.play_billing.C.f53942a
            r16 = r6
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            com.google.android.gms.internal.play_billing.C.b(r6, r2, r8)
            java.lang.String r2 = "billingClientTransactionId"
            r6.putLong(r2, r4)
            com.android.billingclient.api.c$c r2 = r13.f37658b
            int r2 = r2.f37668b
            if (r2 == 0) goto L318
            java.lang.String r3 = "prorationMode"
            r6.putInt(r3, r2)
        L318:
            boolean r2 = android.text.TextUtils.isEmpty(r17)
            if (r2 != 0) goto L326
            java.lang.String r2 = "accountId"
            r3 = r17
            r6.putString(r2, r3)
            goto L328
        L326:
            r3 = r17
        L328:
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L333
            java.lang.String r2 = "obfuscatedProfileId"
            r6.putString(r2, r3)
        L333:
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L34b
            java.util.ArrayList r2 = new java.util.ArrayList
            java.lang.String[] r8 = new java.lang.String[]{r3}
            java.util.List r3 = java.util.Arrays.asList(r8)
            r2.<init>(r3)
            java.lang.String r3 = "skusToReplace"
            r6.putStringArrayList(r3, r2)
        L34b:
            com.android.billingclient.api.c$c r2 = r13.f37658b
            java.lang.String r2 = r2.f37667a
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L35e
            com.android.billingclient.api.c$c r2 = r13.f37658b
            java.lang.String r2 = r2.f37667a
            java.lang.String r3 = "oldSkuPurchaseToken"
            r6.putString(r3, r2)
        L35e:
            r3 = 0
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L36a
            java.lang.String r2 = "oldSkuPurchaseId"
            r6.putString(r2, r3)
        L36a:
            com.android.billingclient.api.c$c r2 = r13.f37658b
            r2.getClass()
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L37f
            com.android.billingclient.api.c$c r2 = r13.f37658b
            r2.getClass()
            java.lang.String r2 = "originalExternalTransactionId"
            r6.putString(r2, r3)
        L37f:
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L38a
            java.lang.String r2 = "paymentsPurchaseParams"
            r6.putString(r2, r3)
        L38a:
            if (r0 == 0) goto L393
            java.lang.String r0 = "enablePendingPurchases"
            r2 = r19
            r6.putBoolean(r0, r2)
        L393:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.gms.internal.play_billing.D r2 = r13.f37659c
            r3 = 0
            com.google.android.gms.internal.play_billing.A r2 = r2.A(r3)
        L39f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3af
            java.lang.Object r3 = r2.next()
            com.android.billingclient.api.c$b r3 = (com.android.billingclient.api.c.b) r3
            r3.getClass()
            goto L39f
        L3af:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L3d2
            com.google.android.gms.internal.play_billing.z0 r2 = com.google.android.gms.internal.play_billing.A0.t()
            r2.e()
            com.google.android.gms.internal.play_billing.p1 r3 = r2.f54127b
            com.google.android.gms.internal.play_billing.A0 r3 = (com.google.android.gms.internal.play_billing.A0) r3
            com.google.android.gms.internal.play_billing.A0.u(r3, r0)
            com.google.android.gms.internal.play_billing.p1 r0 = r2.b()
            com.google.android.gms.internal.play_billing.A0 r0 = (com.google.android.gms.internal.play_billing.A0) r0
            byte[] r0 = r0.b()
            java.lang.String r2 = "subscriptionProductReplacementParamsList"
            r6.putByteArray(r2, r0)
        L3d2:
            boolean r0 = r15.isEmpty()
            if (r0 != 0) goto L44e
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r2 = r15.iterator()
            boolean r3 = r2.hasNext()
            if (r3 != 0) goto L445
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L406
            java.lang.String r2 = "skuDetailsTokens"
            r6.putStringArrayList(r2, r0)
        L406:
            int r0 = r15.size()
            r2 = 1
            if (r0 <= r2) goto L442
            java.util.ArrayList r0 = new java.util.ArrayList
            int r3 = r15.size()
            int r3 = r3 + (-1)
            r0.<init>(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            int r8 = r15.size()
            int r8 = r8 + (-1)
            r3.<init>(r8)
            int r8 = r15.size()
            if (r8 > r2) goto L439
            java.lang.String r8 = "additionalSkus"
            r6.putStringArrayList(r8, r0)
            java.lang.String r0 = "additionalSkuTypes"
            r6.putStringArrayList(r0, r3)
        L433:
            r19 = r2
            r21 = r4
            goto L542
        L439:
            java.lang.Object r0 = r15.get(r2)
            s6.X r0 = (p377s6.X) r0
            r17 = 0
            throw r17
        L442:
            r17 = 0
            goto L433
        L445:
            r17 = 0
            java.lang.Object r0 = r2.next()
            s6.X r0 = (p377s6.X) r0
            throw r17
        L44e:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r10.size()
            int r2 = r2 + (-1)
            r0.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r10.size()
            int r3 = r3 + (-1)
            r2.<init>(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r14 = 0
        L479:
            int r15 = r10.size()
            if (r14 >= r15) goto L508
            java.lang.Object r15 = r10.get(r14)
            com.android.billingclient.api.c$b r15 = (com.android.billingclient.api.c.b) r15
            r21 = r4
            com.android.billingclient.api.e r4 = r15.f37663a
            java.lang.String r5 = r4.f37685h
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L496
            java.lang.String r5 = r4.f37685h
            r3.add(r5)
        L496:
            java.lang.String r5 = r15.f37664b
            r8.add(r5)
            boolean r15 = android.text.TextUtils.isEmpty(r5)
            if (r15 != 0) goto L4d7
            java.util.ArrayList r15 = r4.f37688k
            if (r15 == 0) goto L4d7
            boolean r24 = r15.isEmpty()
            if (r24 != 0) goto L4d7
            java.util.Iterator r15 = r15.iterator()
        L4af:
            boolean r24 = r15.hasNext()
            if (r24 == 0) goto L4d7
            java.lang.Object r24 = r15.next()
            r13 = r24
            com.android.billingclient.api.e$a r13 = (com.android.billingclient.api.e.a) r13
            r24 = r15
            java.lang.String r15 = r13.f37694f
            boolean r15 = android.text.TextUtils.isEmpty(r15)
            if (r15 != 0) goto L4d2
            java.lang.String r15 = r13.f37692d
            boolean r15 = java.util.Objects.equals(r15, r5)
            if (r15 == 0) goto L4d2
            java.lang.String r4 = r13.f37694f
            goto L4d9
        L4d2:
            r13 = r30
            r15 = r24
            goto L4af
        L4d7:
            java.lang.String r4 = r4.f37686i
        L4d9:
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L4e2
            r9.add(r4)
        L4e2:
            if (r14 <= 0) goto L4fe
            java.lang.Object r4 = r10.get(r14)
            com.android.billingclient.api.c$b r4 = (com.android.billingclient.api.c.b) r4
            com.android.billingclient.api.e r4 = r4.f37663a
            java.lang.String r4 = r4.f37680c
            r0.add(r4)
            java.lang.Object r4 = r10.get(r14)
            com.android.billingclient.api.c$b r4 = (com.android.billingclient.api.c.b) r4
            com.android.billingclient.api.e r4 = r4.f37663a
            java.lang.String r4 = r4.f37681d
            r2.add(r4)
        L4fe:
            r19 = 1
            int r14 = r14 + 1
            r13 = r30
            r4 = r21
            goto L479
        L508:
            r21 = r4
            r19 = 1
            java.lang.String r4 = "SKU_OFFER_ID_TOKEN_LIST"
            r6.putStringArrayList(r4, r8)
            boolean r4 = r11.isEmpty()
            if (r4 != 0) goto L51c
            java.lang.String r4 = "autoPayBalanceThresholdList"
            r6.putIntegerArrayList(r4, r11)
        L51c:
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L527
            java.lang.String r4 = "skuDetailsTokens"
            r6.putStringArrayList(r4, r3)
        L527:
            boolean r3 = r9.isEmpty()
            if (r3 != 0) goto L532
            java.lang.String r3 = "SKU_SERIALIZED_DOCID_LIST"
            r6.putStringArrayList(r3, r9)
        L532:
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L542
            java.lang.String r3 = "additionalSkus"
            r6.putStringArrayList(r3, r0)
            java.lang.String r0 = "additionalSkuTypes"
            r6.putStringArrayList(r0, r2)
        L542:
            java.lang.String r0 = "SKU_OFFER_ID_TOKEN_LIST"
            boolean r0 = r6.containsKey(r0)
            if (r0 == 0) goto L55d
            boolean r0 = r1.f37649r
            if (r0 != 0) goto L55d
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzu
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37743q
            r6 = r16
            r4 = r21
            r1.x(r2, r3, r4, r6)
            r1.K(r3)
            return r3
        L55d:
            com.android.billingclient.api.e r0 = r12.f37663a
            org.json.JSONObject r0 = r0.f37679b
            java.lang.String r2 = "packageName"
            java.lang.String r0 = r0.optString(r2)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L580
            com.android.billingclient.api.e r0 = r12.f37663a
            org.json.JSONObject r0 = r0.f37679b
            java.lang.String r2 = "packageName"
            java.lang.String r0 = r0.optString(r2)
            java.lang.String r2 = "skuPackageName"
            r6.putString(r2, r0)
            r2 = r19
        L57e:
            r3 = 0
            goto L582
        L580:
            r2 = 0
            goto L57e
        L582:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L58d
            java.lang.String r0 = "accountName"
            r6.putString(r0, r3)
        L58d:
            android.content.Intent r0 = r7.getIntent()
            if (r0 != 0) goto L59a
            java.lang.String r0 = "BillingClient"
            r3 = 5
            android.util.Log.isLoggable(r0, r3)
            goto L5cb
        L59a:
            java.lang.String r3 = "PROXY_PACKAGE"
            java.lang.String r3 = r0.getStringExtra(r3)
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L5cb
            java.lang.String r3 = "PROXY_PACKAGE"
            java.lang.String r0 = r0.getStringExtra(r3)
            java.lang.String r3 = "proxyPackage"
            r6.putString(r3, r0)
            android.content.Context r3 = r1.f37639g     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c4
            android.content.pm.PackageManager r3 = r3.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c4
            r4 = 0
            android.content.pm.PackageInfo r0 = r3.getPackageInfo(r0, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c4
            java.lang.String r0 = r0.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c4
            java.lang.String r3 = "proxyPackageVersion"
            r6.putString(r3, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c4
            goto L5cb
        L5c4:
            java.lang.String r0 = "proxyPackageVersion"
            java.lang.String r3 = "package not found"
            r6.putString(r0, r3)
        L5cb:
            boolean r0 = r1.f37627C
            if (r0 == 0) goto L5d3
            r0 = 28
        L5d1:
            r2 = r0
            goto L5f2
        L5d3:
            boolean r0 = r1.f37652u
            if (r0 == 0) goto L5e0
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto L5e0
            r0 = 17
            goto L5d1
        L5e0:
            boolean r0 = r1.f37650s
            if (r0 == 0) goto L5e9
            if (r2 == 0) goto L5e9
            r0 = 15
            goto L5d1
        L5e9:
            boolean r0 = r1.f37647p
            if (r0 == 0) goto L5f0
            r0 = 9
            goto L5d1
        L5f0:
            r0 = 6
            goto L5d1
        L5f2:
            s6.r r0 = new s6.r
            r5 = r30
            r3 = r20
            r4 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6)
            android.os.Handler r12 = r1.f37637e
            java.util.concurrent.ExecutorService r13 = r1.g()
            r9 = 5000(0x1388, double:2.4703E-320)
            r11 = 0
            r8 = r0
            java.util.concurrent.Future r0 = h(r8, r9, r11, r12, r13)
            goto L626
        L60c:
            r21 = r4
            r16 = r6
            r3 = r20
            r4 = r23
            s6.s r8 = new s6.s
            r8.<init>(r1, r3, r4)
            android.os.Handler r12 = r1.f37637e
            java.util.concurrent.ExecutorService r13 = r1.g()
            r9 = 5000(0x1388, double:2.4703E-320)
            r11 = 0
            java.util.concurrent.Future r0 = h(r8, r9, r11, r12, r13)
        L626:
            if (r0 != 0) goto L64b
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzy     // Catch: java.lang.Exception -> L63d java.lang.Throwable -> L644
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37730c     // Catch: java.lang.Exception -> L63d java.lang.Throwable -> L644
            r6 = r16
            r4 = r21
            r1.x(r2, r3, r4, r6)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a
            r1.K(r3)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a
            return r3
        L637:
            r0 = move-exception
            goto L717
        L63a:
            r0 = move-exception
            goto L72e
        L63d:
            r0 = move-exception
            r6 = r16
            r4 = r21
            goto L717
        L644:
            r0 = move-exception
            r6 = r16
            r4 = r21
            goto L72e
        L64b:
            r6 = r16
            r4 = r21
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a
            r8 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r0 = r0.get(r8, r2)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a
            r2 = r0
            android.os.Bundle r2 = (android.os.Bundle) r2     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a
            java.lang.String r0 = "BillingClient"
            int r0 = com.google.android.gms.internal.play_billing.C.a(r0, r2)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a
            java.lang.String r3 = "BillingClient"
            java.lang.String r3 = com.google.android.gms.internal.play_billing.C.f(r3, r2)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a
            if (r0 == 0) goto L6f3
            java.lang.String r7 = "BillingClient"
            java.lang.String r8 = "Unable to buy item, Error response code: "
            Bi.e.m(r0, r8)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a
            r8 = 5
            android.util.Log.isLoggable(r7, r8)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.a(r0, r3)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a
            java.lang.String r7 = "BillingClient"
            if (r2 != 0) goto L680
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zza     // Catch: java.lang.Throwable -> L67e
            goto L6b4
        L67e:
            r0 = move-exception
            goto L6a1
        L680:
            java.lang.String r0 = "LOG_REASON"
            java.lang.Object r0 = r2.get(r0)     // Catch: java.lang.Throwable -> L67e
            if (r0 != 0) goto L68b
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zza     // Catch: java.lang.Throwable -> L67e
            goto L6b4
        L68b:
            boolean r8 = r0 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L67e
            if (r8 == 0) goto L69a
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L67e
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L67e
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.e(r0)     // Catch: java.lang.Throwable -> L67e
            goto L6b4
        L69a:
            r8 = 5
            android.util.Log.isLoggable(r7, r8)     // Catch: java.lang.Throwable -> L67e
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zza     // Catch: java.lang.Throwable -> L67e
            goto L6b4
        L6a1:
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            java.lang.String r8 = "Failed to get log reason from bundle: "
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            r8.concat(r0)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            r8 = 5
            android.util.Log.isLoggable(r7, r8)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zza     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
        L6b4:
            com.google.android.gms.internal.play_billing.A2 r7 = com.google.android.gms.internal.play_billing.A2.zza     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            if (r0 != r7) goto L6ba
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzw     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
        L6ba:
            r7 = r0
            java.lang.String r8 = "BillingClient"
            if (r2 != 0) goto L6c4
        L6bf:
            r2 = r7
            r7 = r6
            r5 = r4
            r4 = 0
            goto L6e2
        L6c4:
            java.lang.String r0 = "ADDITIONAL_LOG_DETAILS"
            java.lang.String r9 = r2.getString(r0)     // Catch: java.lang.Throwable -> L6cf
            r2 = r7
            r7 = r6
            r5 = r4
            r4 = r9
            goto L6e2
        L6cf:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            java.lang.String r2 = "Failed to get additional log details from bundle: "
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            r2.concat(r0)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            r2 = 5
            android.util.Log.isLoggable(r8, r2)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            goto L6bf
        L6e2:
            r1.y(r2, r3, r4, r5, r7)     // Catch: java.lang.Exception -> L6eb java.lang.Throwable -> L6ef
            r4 = r5
            r6 = r7
            r1.K(r3)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            return r3
        L6eb:
            r0 = move-exception
            r4 = r5
            r6 = r7
            goto L717
        L6ef:
            r0 = move-exception
            r4 = r5
            r6 = r7
            goto L72e
        L6f3:
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            java.lang.Class<com.android.billingclient.api.ProxyBillingActivity> r3 = com.android.billingclient.api.ProxyBillingActivity.class
            r0.<init>(r7, r3)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            java.lang.String r3 = "BUY_INTENT"
            android.os.Parcelable r2 = r2.getParcelable(r3)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            android.app.PendingIntent r2 = (android.app.PendingIntent) r2     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            java.lang.String r3 = "BUY_INTENT"
            r0.putExtra(r3, r2)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            java.lang.String r2 = "billingClientTransactionId"
            r0.putExtra(r2, r4)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            java.lang.String r2 = "wasServiceAutoReconnected"
            r0.putExtra(r2, r6)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            r7.startActivity(r0)     // Catch: java.lang.Exception -> L637 java.lang.Throwable -> L63a java.lang.Throwable -> L63a
            com.android.billingclient.api.d r0 = com.android.billingclient.api.i.f37736i
            return r0
        L717:
            java.lang.String r2 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r2)
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zze
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37737j
            java.lang.String r0 = p377s6.O.a(r0)
            r7 = r6
            r5 = r4
            r4 = r0
            r1.y(r2, r3, r4, r5, r7)
            r1.K(r3)
            return r3
        L72e:
            java.lang.String r2 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r2)
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzd
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37738k
            java.lang.String r0 = p377s6.O.a(r0)
            r7 = r6
            r5 = r4
            r4 = r0
            r1.y(r2, r3, r4, r5, r7)
            r1.K(r3)
            return r3
        L745:
            r17 = 0
            throw r17
        L748:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L3d
            throw r0
        L74a:
            r4 = r3
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzl
            com.android.billingclient.api.d r2 = com.android.billingclient.api.i.f37726E
            r1.v(r0, r2, r4)
            return r2
    }

    @Override // com.android.billingclient.api.a
    public void d(com.android.billingclient.api.f r7, p377s6.InterfaceC6266j r8) {
            r6 = this;
            s6.v r0 = new s6.v
            r0.<init>(r6, r8, r7)
            s6.w r3 = new s6.w
            r3.<init>(r6, r8)
            android.os.Handler r4 = r6.i()
            java.util.concurrent.ExecutorService r5 = r6.g()
            r1 = 30000(0x7530, double:1.4822E-319)
            java.util.concurrent.Future r7 = h(r0, r1, r3, r4, r5)
            if (r7 != 0) goto L30
            com.android.billingclient.api.d r7 = r6.l()
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzy
            r1 = 7
            r6.u(r1, r7, r0)
            s6.o r6 = new s6.o
            com.google.android.gms.internal.play_billing.A r0 = com.google.android.gms.internal.play_billing.D.f53943b
            com.google.android.gms.internal.play_billing.J r0 = com.google.android.gms.internal.play_billing.J.f53966e
            r6.<init>(r0, r0)
            r8.onProductDetailsResponse(r7, r6)
        L30:
            return
    }

    @Override // com.android.billingclient.api.a
    public final void e(p377s6.C6272p r7, p377s6.InterfaceC6269m r8) {
            r6 = this;
            s6.z r0 = new s6.z
            java.lang.String r7 = r7.f75291a
            r0.<init>(r6, r8, r7)
            Re.N1 r3 = new Re.N1
            r3.<init>(r6, r8)
            android.os.Handler r4 = r6.i()
            java.util.concurrent.ExecutorService r5 = r6.g()
            r1 = 30000(0x7530, double:1.4822E-319)
            java.util.concurrent.Future r7 = h(r0, r1, r3, r4, r5)
            if (r7 != 0) goto L2e
            com.android.billingclient.api.d r7 = r6.l()
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzy
            r1 = 9
            r6.u(r1, r7, r0)
            com.google.android.gms.internal.play_billing.A r6 = com.google.android.gms.internal.play_billing.D.f53943b
            com.google.android.gms.internal.play_billing.J r6 = com.google.android.gms.internal.play_billing.J.f53966e
            r8.onQueryPurchasesResponse(r7, r6)
        L2e:
            return
    }

    @Override // com.android.billingclient.api.a
    public void f(p377s6.InterfaceC6260d r1) {
            r0 = this;
            r0.F(r1)
            return
    }

    public final synchronized java.util.concurrent.ExecutorService g() {
            r2 = this;
            monitor-enter(r2)
            java.util.concurrent.ExecutorService r0 = r2.f37630F     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L15
            int r0 = com.google.android.gms.internal.play_billing.C.f53942a     // Catch: java.lang.Throwable -> L13
            s6.y r1 = new s6.y     // Catch: java.lang.Throwable -> L13
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L13
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newFixedThreadPool(r0, r1)     // Catch: java.lang.Throwable -> L13
            r2.f37630F = r0     // Catch: java.lang.Throwable -> L13
            goto L15
        L13:
            r0 = move-exception
            goto L19
        L15:
            java.util.concurrent.ExecutorService r0 = r2.f37630F     // Catch: java.lang.Throwable -> L13
            monitor-exit(r2)
            return r0
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r0
    }

    public final android.os.Handler i() {
            r1 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            if (r0 != 0) goto L9
            android.os.Handler r1 = r1.f37637e
            return r1
        L9:
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.myLooper()
            r1.<init>(r0)
            return r1
    }

    public final p377s6.G j(com.android.billingclient.api.d r2, com.google.android.gms.internal.play_billing.A2 r3, java.lang.Exception r4) {
            r1 = this;
            java.lang.String r0 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r0)
            r0 = 7
            java.lang.String r4 = p377s6.O.a(r4)
            r1.w(r3, r0, r2, r4)
            s6.G r1 = new s6.G
            int r3 = r2.f37672a
            java.lang.String r2 = r2.f37674c
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.<init>(r3, r2, r4, r0)
            return r1
    }

    public final com.android.billingclient.api.d k() {
            r3 = this;
            java.lang.String r0 = "BillingClient"
            java.lang.String r1 = "Service connection is valid. No need to re-initialize."
            com.google.android.gms.internal.play_billing.C.g(r0, r1)
            com.google.android.gms.internal.play_billing.w2 r0 = com.google.android.gms.internal.play_billing.C4834x2.u()
            r0.e()
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54127b
            com.google.android.gms.internal.play_billing.x2 r1 = (com.google.android.gms.internal.play_billing.C4834x2) r1
            r2 = 6
            com.google.android.gms.internal.play_billing.C4834x2.t(r1, r2)
            com.google.android.gms.internal.play_billing.j3 r1 = com.google.android.gms.internal.play_billing.k3.t()
            r1.e()
            com.google.android.gms.internal.play_billing.p1 r2 = r1.f54127b
            com.google.android.gms.internal.play_billing.k3 r2 = (com.google.android.gms.internal.play_billing.k3) r2
            com.google.android.gms.internal.play_billing.k3.y(r2)
            r2 = 0
            r1.g(r2)
            r1.h()
            r0.e()
            com.google.android.gms.internal.play_billing.p1 r2 = r0.f54127b
            com.google.android.gms.internal.play_billing.x2 r2 = (com.google.android.gms.internal.play_billing.C4834x2) r2
            com.google.android.gms.internal.play_billing.p1 r1 = r1.b()
            com.google.android.gms.internal.play_billing.k3 r1 = (com.google.android.gms.internal.play_billing.k3) r1
            com.google.android.gms.internal.play_billing.C4834x2.z(r2, r1)
            com.google.android.gms.internal.play_billing.p1 r0 = r0.b()
            com.google.android.gms.internal.play_billing.x2 r0 = (com.google.android.gms.internal.play_billing.C4834x2) r0
            r3.C(r0)
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37736i
            return r3
    }

    public final com.android.billingclient.api.d l() {
            r5 = this;
            r0 = 0
            r1 = 3
            int[] r1 = new int[]{r0, r1}
            java.lang.Object r2 = r5.f37633a
            monitor-enter(r2)
        L9:
            r3 = 2
            if (r0 >= r3) goto L1b
            r3 = r1[r0]     // Catch: java.lang.Throwable -> L16
            int r4 = r5.f37634b     // Catch: java.lang.Throwable -> L16
            if (r4 != r3) goto L18
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            com.android.billingclient.api.d r5 = com.android.billingclient.api.i.f37737j
            return r5
        L16:
            r5 = move-exception
            goto L1f
        L18:
            int r0 = r0 + 1
            goto L9
        L1b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            com.android.billingclient.api.d r5 = com.android.billingclient.api.i.f37735h
            return r5
        L1f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            throw r5
    }

    public final void m() {
            r1 = this;
            r0 = 0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L8
            return
        L8:
            android.content.Context r1 = r1.f37639g
            r1.getPackageName()
            return
    }

    public final void o(p377s6.InterfaceC6259c r2, com.android.billingclient.api.d r3, com.google.android.gms.internal.play_billing.A2 r4, java.lang.Exception r5) {
            r1 = this;
            java.lang.String r0 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r0)
            r0 = 3
            java.lang.String r5 = p377s6.O.a(r5)
            r1.w(r4, r0, r3, r5)
            r2.onAcknowledgePurchaseResponse(r3)
            return
    }

    public final N5.C1671w s(com.android.billingclient.api.d r2, com.google.android.gms.internal.play_billing.A2 r3, java.lang.Exception r4) {
            r1 = this;
            r0 = 9
            java.lang.String r4 = p377s6.O.a(r4)
            r1.w(r3, r0, r2, r4)
            java.lang.String r1 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r1)
            N5.w r1 = new N5.w
            r3 = 0
            r1.<init>(r2, r3)
            return r1
    }

    public final void t(int r7, com.android.billingclient.api.d r8, com.google.android.gms.internal.play_billing.A2 r9) {
            r6 = this;
            int r0 = r8.f37672a
            r1 = 0
            java.lang.String r2 = "BillingLogger"
            r3 = 5
            if (r0 == 0) goto L59
            int r0 = p377s6.O.f75262a
            com.google.android.gms.internal.play_billing.t2 r0 = com.google.android.gms.internal.play_billing.C4822u2.w()     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.y2 r4 = com.google.android.gms.internal.play_billing.B2.u()     // Catch: java.lang.Exception -> L52
            int r5 = r8.f37672a     // Catch: java.lang.Exception -> L52
            r4.h(r5)     // Catch: java.lang.Exception -> L52
            java.lang.String r8 = r8.f37674c     // Catch: java.lang.Exception -> L52
            r4.e()     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.p1 r5 = r4.f54127b     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.B2 r5 = (com.google.android.gms.internal.play_billing.B2) r5     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.B2.w(r5, r8)     // Catch: java.lang.Exception -> L52
            r4.g(r9)     // Catch: java.lang.Exception -> L52
            r0.g(r4)     // Catch: java.lang.Exception -> L52
            r0.i(r3)     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.O2 r8 = com.google.android.gms.internal.play_billing.Q2.t()     // Catch: java.lang.Exception -> L52
            r8.e()     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.p1 r9 = r8.f54127b     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.Q2 r9 = (com.google.android.gms.internal.play_billing.Q2) r9     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.Q2.u(r9, r7)     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.p1 r7 = r8.b()     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.Q2 r7 = (com.google.android.gms.internal.play_billing.Q2) r7     // Catch: java.lang.Exception -> L52
            r0.e()     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.p1 r8 = r0.f54127b     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.u2 r8 = (com.google.android.gms.internal.play_billing.C4822u2) r8     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.C4822u2.B(r8, r7)     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.p1 r7 = r0.b()     // Catch: java.lang.Exception -> L52
            com.google.android.gms.internal.play_billing.u2 r7 = (com.google.android.gms.internal.play_billing.C4822u2) r7     // Catch: java.lang.Exception -> L52
            r1 = r7
            goto L55
        L52:
            com.google.android.gms.internal.play_billing.C.h(r2)
        L55:
            r6.B(r1)
            return
        L59:
            int r8 = p377s6.O.f75262a
            com.google.android.gms.internal.play_billing.w2 r8 = com.google.android.gms.internal.play_billing.C4834x2.u()     // Catch: java.lang.Exception -> L8f
            r8.e()     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.p1 r9 = r8.f54127b     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.x2 r9 = (com.google.android.gms.internal.play_billing.C4834x2) r9     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.C4834x2.t(r9, r3)     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.O2 r9 = com.google.android.gms.internal.play_billing.Q2.t()     // Catch: java.lang.Exception -> L8f
            r9.e()     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.p1 r0 = r9.f54127b     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.Q2 r0 = (com.google.android.gms.internal.play_billing.Q2) r0     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.Q2.u(r0, r7)     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.p1 r7 = r9.b()     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.Q2 r7 = (com.google.android.gms.internal.play_billing.Q2) r7     // Catch: java.lang.Exception -> L8f
            r8.e()     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.p1 r9 = r8.f54127b     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.x2 r9 = (com.google.android.gms.internal.play_billing.C4834x2) r9     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.C4834x2.x(r9, r7)     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.p1 r7 = r8.b()     // Catch: java.lang.Exception -> L8f
            com.google.android.gms.internal.play_billing.x2 r7 = (com.google.android.gms.internal.play_billing.C4834x2) r7     // Catch: java.lang.Exception -> L8f
            r1 = r7
            goto L92
        L8f:
            com.google.android.gms.internal.play_billing.C.h(r2)
        L92:
            r6.C(r1)
            return
    }

    public final void u(int r3, com.android.billingclient.api.d r4, com.google.android.gms.internal.play_billing.A2 r5) {
            r2 = this;
            int r0 = p377s6.O.f75262a     // Catch: java.lang.Throwable -> Ld
            com.google.android.gms.internal.play_billing.F2 r0 = com.google.android.gms.internal.play_billing.F2.zza     // Catch: java.lang.Throwable -> Ld
            r1 = 0
            com.google.android.gms.internal.play_billing.u2 r3 = p377s6.O.b(r5, r3, r4, r1, r0)     // Catch: java.lang.Throwable -> Ld
            r2.B(r3)     // Catch: java.lang.Throwable -> Ld
            return
        Ld:
            java.lang.String r2 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r2)
            return
    }

    public final void v(com.google.android.gms.internal.play_billing.A2 r5, com.android.billingclient.api.d r6, long r7) {
            r4 = this;
            java.lang.String r0 = "BillingClient"
            int r1 = p377s6.O.f75262a     // Catch: java.lang.Throwable -> L18
            com.google.android.gms.internal.play_billing.F2 r1 = com.google.android.gms.internal.play_billing.F2.zza     // Catch: java.lang.Throwable -> L18
            r2 = 2
            r3 = 0
            com.google.android.gms.internal.play_billing.u2 r5 = p377s6.O.b(r5, r2, r6, r3, r1)     // Catch: java.lang.Throwable -> L18
            s6.T r6 = r4.f37640h     // Catch: java.lang.Throwable -> L14
            int r4 = r4.f37644m     // Catch: java.lang.Throwable -> L14
            r6.c(r5, r4, r7)     // Catch: java.lang.Throwable -> L14
            return
        L14:
            com.google.android.gms.internal.play_billing.C.h(r0)     // Catch: java.lang.Throwable -> L18
            return
        L18:
            com.google.android.gms.internal.play_billing.C.h(r0)
            return
    }

    public final void w(com.google.android.gms.internal.play_billing.A2 r2, int r3, com.android.billingclient.api.d r4, java.lang.String r5) {
            r1 = this;
            int r0 = p377s6.O.f75262a     // Catch: java.lang.Throwable -> Lc
            com.google.android.gms.internal.play_billing.F2 r0 = com.google.android.gms.internal.play_billing.F2.zza     // Catch: java.lang.Throwable -> Lc
            com.google.android.gms.internal.play_billing.u2 r2 = p377s6.O.b(r2, r3, r4, r5, r0)     // Catch: java.lang.Throwable -> Lc
            r1.B(r2)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            java.lang.String r1 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r1)
            return
    }

    public final void x(com.google.android.gms.internal.play_billing.A2 r5, com.android.billingclient.api.d r6, long r7, boolean r9) {
            r4 = this;
            java.lang.String r0 = "BillingClient"
            int r1 = p377s6.O.f75262a     // Catch: java.lang.Throwable -> L19
            com.google.android.gms.internal.play_billing.F2 r1 = com.google.android.gms.internal.play_billing.F2.zza     // Catch: java.lang.Throwable -> L19
            r2 = 2
            r3 = 0
            com.google.android.gms.internal.play_billing.u2 r5 = p377s6.O.b(r5, r2, r6, r3, r1)     // Catch: java.lang.Throwable -> L19
            r6 = r4
            s6.T r4 = r6.f37640h     // Catch: java.lang.Throwable -> L15
            int r6 = r6.f37644m     // Catch: java.lang.Throwable -> L15
            r4.e(r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L15
            goto L18
        L15:
            com.google.android.gms.internal.play_billing.C.h(r0)     // Catch: java.lang.Throwable -> L19
        L18:
            return
        L19:
            com.google.android.gms.internal.play_billing.C.h(r0)
            return
    }

    public final void y(com.google.android.gms.internal.play_billing.A2 r4, com.android.billingclient.api.d r5, java.lang.String r6, long r7, boolean r9) {
            r3 = this;
            java.lang.String r0 = "BillingClient"
            int r1 = p377s6.O.f75262a     // Catch: java.lang.Throwable -> L1a
            com.google.android.gms.internal.play_billing.F2 r1 = com.google.android.gms.internal.play_billing.F2.zza     // Catch: java.lang.Throwable -> L1a
            r2 = 2
            com.google.android.gms.internal.play_billing.u2 r4 = p377s6.O.b(r4, r2, r5, r6, r1)     // Catch: java.lang.Throwable -> L1a
            r5 = r3
            s6.T r3 = r5.f37640h     // Catch: java.lang.Throwable -> L16
            int r5 = r5.f37644m     // Catch: java.lang.Throwable -> L16
            r6 = r7
            r8 = r9
            r3.e(r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L16
            goto L19
        L16:
            com.google.android.gms.internal.play_billing.C.h(r0)     // Catch: java.lang.Throwable -> L1a
        L19:
            return
        L1a:
            com.google.android.gms.internal.play_billing.C.h(r0)
            return
    }

    public final void z(p377s6.InterfaceC6262f r2, com.android.billingclient.api.d r3, com.google.android.gms.internal.play_billing.A2 r4, java.lang.Exception r5) {
            r1 = this;
            java.lang.String r0 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r0)
            r0 = 13
            java.lang.String r5 = p377s6.O.a(r5)
            r1.w(r4, r0, r3, r5)
            r1 = 0
            r2.onBillingConfigResponse(r3, r1)
            return
    }
}
