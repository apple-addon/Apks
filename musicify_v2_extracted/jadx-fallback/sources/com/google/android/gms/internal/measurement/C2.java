package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class C2<T> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.Object f53411g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile com.google.android.gms.internal.measurement.C4680r2 f53412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final O2.j f53413i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicInteger f53414j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.K2 f53415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f53416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f53417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f53418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile T f53419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f53420f;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.android.gms.internal.measurement.C2.f53411g = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            O2.j r0 = new O2.j
            r0.<init>()
            com.google.android.gms.internal.measurement.C2.f53413i = r0
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r0.<init>()
            com.google.android.gms.internal.measurement.C2.f53414j = r0
            return
    }

    public C2(com.google.android.gms.internal.measurement.K2 r2, java.lang.String r3, java.lang.Object r4) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f53418d = r0
            r2.getClass()
            android.net.Uri r0 = r2.f53469a
            if (r0 == 0) goto L17
            r1.f53415a = r2
            r1.f53416b = r3
            r1.f53417c = r4
            r2 = 1
            r1.f53420f = r2
            return
        L17:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Must pass a valid SharedPreferences file name or ContentProvider URI"
            r1.<init>(r2)
            throw r1
    }

    public final T a() {
            r7 = this;
            boolean r0 = r7.f53420f
            if (r0 != 0) goto L10
            O2.j r0 = com.google.android.gms.internal.measurement.C2.f53413i
            java.lang.String r1 = r7.f53416b
            r0.getClass()
            java.lang.String r0 = "flagName must not be null"
            F3.m.u(r1, r0)
        L10:
            java.util.concurrent.atomic.AtomicInteger r0 = com.google.android.gms.internal.measurement.C2.f53414j
            int r0 = r0.get()
            int r1 = r7.f53418d
            if (r1 >= r0) goto L84
            monitor-enter(r7)
            int r1 = r7.f53418d     // Catch: java.lang.Throwable -> L4c
            if (r1 >= r0) goto L80
            com.google.android.gms.internal.measurement.r2 r1 = com.google.android.gms.internal.measurement.C2.f53412h     // Catch: java.lang.Throwable -> L4c
            Tf.a<java.lang.Object> r2 = Tf.a.f21469a     // Catch: java.lang.Throwable -> L4c
            r3 = 0
            if (r1 == 0) goto L4e
            Tf.r<Tf.h<com.google.android.gms.internal.measurement.A2>> r4 = r1.f53872b     // Catch: java.lang.Throwable -> L4c
            if (r4 == 0) goto L4e
            r4.getClass()     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r2 = r4.get()     // Catch: java.lang.Throwable -> L4c
            Tf.h r2 = (Tf.h) r2     // Catch: java.lang.Throwable -> L4c
            boolean r4 = r2.b()     // Catch: java.lang.Throwable -> L4c
            if (r4 == 0) goto L4e
            java.lang.Object r3 = r2.a()     // Catch: java.lang.Throwable -> L4c
            com.google.android.gms.internal.measurement.A2 r3 = (com.google.android.gms.internal.measurement.A2) r3     // Catch: java.lang.Throwable -> L4c
            com.google.android.gms.internal.measurement.K2 r4 = r7.f53415a     // Catch: java.lang.Throwable -> L4c
            android.net.Uri r5 = r4.f53469a     // Catch: java.lang.Throwable -> L4c
            java.lang.String r4 = r4.f53471c     // Catch: java.lang.Throwable -> L4c
            java.lang.String r6 = r7.f53416b     // Catch: java.lang.Throwable -> L4c
            java.lang.String r3 = r3.a(r5, r4, r6)     // Catch: java.lang.Throwable -> L4c
            goto L4e
        L4c:
            r0 = move-exception
            goto L82
        L4e:
            if (r1 == 0) goto L52
            r4 = 1
            goto L53
        L52:
            r4 = 0
        L53:
            java.lang.String r5 = "Must call PhenotypeFlagInitializer.maybeInit() first"
            F3.m.x(r5, r4)     // Catch: java.lang.Throwable -> L4c
            com.google.android.gms.internal.measurement.K2 r4 = r7.f53415a     // Catch: java.lang.Throwable -> L4c
            r4.getClass()     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r4 = r7.d(r1)     // Catch: java.lang.Throwable -> L4c
            if (r4 == 0) goto L64
            goto L6d
        L64:
            java.lang.Object r4 = r7.b(r1)     // Catch: java.lang.Throwable -> L4c
            if (r4 == 0) goto L6b
            goto L6d
        L6b:
            java.lang.Object r4 = r7.f53417c     // Catch: java.lang.Throwable -> L4c
        L6d:
            boolean r1 = r2.b()     // Catch: java.lang.Throwable -> L4c
            if (r1 == 0) goto L7c
            if (r3 != 0) goto L78
            java.lang.Object r4 = r7.f53417c     // Catch: java.lang.Throwable -> L4c
            goto L7c
        L78:
            java.lang.Object r4 = r7.c(r3)     // Catch: java.lang.Throwable -> L4c
        L7c:
            r7.f53419e = r4     // Catch: java.lang.Throwable -> L4c
            r7.f53418d = r0     // Catch: java.lang.Throwable -> L4c
        L80:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4c
            goto L84
        L82:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4c
            throw r0
        L84:
            T r7 = r7.f53419e
            return r7
    }

    public final java.lang.Object b(com.google.android.gms.internal.measurement.C4680r2 r6) {
            r5 = this;
            com.google.android.gms.internal.measurement.K2 r0 = r5.f53415a
            boolean r0 = r0.f53472d
            r1 = 0
            if (r0 != 0) goto L78
            android.content.Context r6 = r6.f53871a
            java.lang.Class<com.google.android.gms.internal.measurement.x2> r0 = com.google.android.gms.internal.measurement.C4722x2.class
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.x2 r2 = com.google.android.gms.internal.measurement.C4722x2.f53925d     // Catch: java.lang.Throwable -> L1e
            if (r2 != 0) goto L27
            java.lang.String r2 = "com.google.android.providers.gsf.permission.READ_GSERVICES"
            int r2 = L0.a.i(r6, r2)     // Catch: java.lang.Throwable -> L1e
            if (r2 != 0) goto L20
            com.google.android.gms.internal.measurement.x2 r2 = new com.google.android.gms.internal.measurement.x2     // Catch: java.lang.Throwable -> L1e
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L1e
            goto L25
        L1e:
            r5 = move-exception
            goto L76
        L20:
            com.google.android.gms.internal.measurement.x2 r2 = new com.google.android.gms.internal.measurement.x2     // Catch: java.lang.Throwable -> L1e
            r2.<init>()     // Catch: java.lang.Throwable -> L1e
        L25:
            com.google.android.gms.internal.measurement.C4722x2.f53925d = r2     // Catch: java.lang.Throwable -> L1e
        L27:
            com.google.android.gms.internal.measurement.x2 r2 = com.google.android.gms.internal.measurement.C4722x2.f53925d     // Catch: java.lang.Throwable -> L1e
            if (r2 == 0) goto L48
            com.google.android.gms.internal.measurement.y2 r3 = r2.f53927b     // Catch: java.lang.Throwable -> L1e
            if (r3 == 0) goto L48
            boolean r2 = r2.f53928c     // Catch: java.lang.Throwable -> L1e
            if (r2 != 0) goto L48
            android.content.ContentResolver r6 = r6.getContentResolver()     // Catch: java.lang.Throwable -> L1e java.lang.SecurityException -> L48
            android.net.Uri r2 = com.google.android.gms.internal.measurement.C4611h2.f53768a     // Catch: java.lang.Throwable -> L1e java.lang.SecurityException -> L48
            com.google.android.gms.internal.measurement.x2 r3 = com.google.android.gms.internal.measurement.C4722x2.f53925d     // Catch: java.lang.Throwable -> L1e java.lang.SecurityException -> L48
            com.google.android.gms.internal.measurement.y2 r3 = r3.f53927b     // Catch: java.lang.Throwable -> L1e java.lang.SecurityException -> L48
            r4 = 1
            r6.registerContentObserver(r2, r4, r3)     // Catch: java.lang.Throwable -> L1e java.lang.SecurityException -> L48
            com.google.android.gms.internal.measurement.x2 r6 = com.google.android.gms.internal.measurement.C4722x2.f53925d     // Catch: java.lang.Throwable -> L1e java.lang.SecurityException -> L48
            r6.getClass()     // Catch: java.lang.Throwable -> L1e java.lang.SecurityException -> L48
            r6.f53928c = r4     // Catch: java.lang.Throwable -> L1e java.lang.SecurityException -> L48
        L48:
            com.google.android.gms.internal.measurement.x2 r6 = com.google.android.gms.internal.measurement.C4722x2.f53925d     // Catch: java.lang.Throwable -> L1e
            r6.getClass()     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
            com.google.android.gms.internal.measurement.K2 r0 = r5.f53415a
            boolean r2 = r0.f53472d
            if (r2 == 0) goto L56
            r2 = r1
            goto L67
        L56:
            java.lang.String r0 = r0.f53470b
            java.lang.String r2 = r5.f53416b
            if (r0 == 0) goto L63
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L63
            goto L67
        L63:
            java.lang.String r2 = A.c.d(r0, r2)
        L67:
            if (r2 == 0) goto L78
            java.lang.Object r6 = r6.n(r2)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L78
            java.lang.Object r5 = r5.c(r6)
            return r5
        L76:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
            throw r5
        L78:
            return r1
    }

    public abstract T c(java.lang.Object r1);

    public final java.lang.Object d(com.google.android.gms.internal.measurement.C4680r2 r8) {
            r7 = this;
            com.google.android.gms.internal.measurement.K2 r0 = r7.f53415a
            android.net.Uri r1 = r0.f53469a
            r2 = 0
            if (r1 == 0) goto Ld8
            android.content.Context r0 = r8.f53871a
            Tf.h<java.lang.Boolean> r3 = com.google.android.gms.internal.measurement.B2.f53389a
            java.lang.String r1 = r1.getAuthority()
            java.lang.String r3 = "com.google.android.gms.phenotype"
            boolean r1 = r3.equals(r1)
            r3 = 0
            if (r1 != 0) goto L1a
            goto L99
        L1a:
            Tf.h<java.lang.Boolean> r1 = com.google.android.gms.internal.measurement.B2.f53389a
            boolean r1 = r1.b()
            if (r1 == 0) goto L2f
            Tf.h<java.lang.Boolean> r0 = com.google.android.gms.internal.measurement.B2.f53389a
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r3 = r0.booleanValue()
            goto L99
        L2f:
            java.lang.Object r1 = com.google.android.gms.internal.measurement.B2.f53390b
            monitor-enter(r1)
            Tf.h<java.lang.Boolean> r4 = com.google.android.gms.internal.measurement.B2.f53389a     // Catch: java.lang.Throwable -> L48
            boolean r4 = r4.b()     // Catch: java.lang.Throwable -> L48
            if (r4 == 0) goto L4b
            Tf.h<java.lang.Boolean> r0 = com.google.android.gms.internal.measurement.B2.f53389a     // Catch: java.lang.Throwable -> L48
            java.lang.Object r0 = r0.a()     // Catch: java.lang.Throwable -> L48
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L48
            boolean r3 = r0.booleanValue()     // Catch: java.lang.Throwable -> L48
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L48
            goto L99
        L48:
            r7 = move-exception
            goto Ld6
        L4b:
            java.lang.String r4 = "com.google.android.gms"
            java.lang.String r5 = r0.getPackageName()     // Catch: java.lang.Throwable -> L48
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L48
            if (r4 == 0) goto L58
            goto L70
        L58:
            android.content.pm.PackageManager r4 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L48
            java.lang.String r5 = "com.google.android.gms.phenotype"
            r6 = 268435456(0x10000000, float:2.524355E-29)
            android.content.pm.ProviderInfo r4 = r4.resolveContentProvider(r5, r6)     // Catch: java.lang.Throwable -> L48
            if (r4 == 0) goto L81
            java.lang.String r5 = "com.google.android.gms"
            java.lang.String r4 = r4.packageName     // Catch: java.lang.Throwable -> L48
            boolean r4 = r5.equals(r4)     // Catch: java.lang.Throwable -> L48
            if (r4 == 0) goto L81
        L70:
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L48
            java.lang.String r4 = "com.google.android.gms"
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo(r4, r3)     // Catch: java.lang.Throwable -> L48 android.content.pm.PackageManager.NameNotFoundException -> L81
            int r0 = r0.flags     // Catch: java.lang.Throwable -> L48
            r0 = r0 & 129(0x81, float:1.81E-43)
            if (r0 == 0) goto L81
            r3 = 1
        L81:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L48
            Tf.m r3 = new Tf.m     // Catch: java.lang.Throwable -> L48
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L48
            com.google.android.gms.internal.measurement.B2.f53389a = r3     // Catch: java.lang.Throwable -> L48
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L48
            Tf.h<java.lang.Boolean> r0 = com.google.android.gms.internal.measurement.B2.f53389a
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r3 = r0.booleanValue()
        L99:
            if (r3 == 0) goto Lb4
            com.google.android.gms.internal.measurement.K2 r0 = r7.f53415a
            r0.getClass()
            android.content.Context r8 = r8.f53871a
            android.content.ContentResolver r8 = r8.getContentResolver()
            com.google.android.gms.internal.measurement.K2 r0 = r7.f53415a
            android.net.Uri r0 = r0.f53469a
            com.google.android.gms.internal.measurement.F2 r1 = new com.google.android.gms.internal.measurement.F2
            r1.<init>()
            com.google.android.gms.internal.measurement.q2 r8 = com.google.android.gms.internal.measurement.C4674q2.a(r8, r0, r1)
            goto Lb5
        Lb4:
            r8 = r2
        Lb5:
            if (r8 == 0) goto Ld5
            com.google.android.gms.internal.measurement.K2 r0 = r7.f53415a
            java.lang.String r0 = r0.f53471c
            java.lang.String r1 = r7.f53416b
            if (r0 == 0) goto Lc6
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto Lc6
            goto Lca
        Lc6:
            java.lang.String r1 = A.c.d(r0, r1)
        Lca:
            java.lang.Object r8 = r8.n(r1)
            if (r8 == 0) goto Ld5
            java.lang.Object r7 = r7.c(r8)
            return r7
        Ld5:
            return r2
        Ld6:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L48
            throw r7
        Ld8:
            android.content.Context r7 = r8.f53871a
            r0.getClass()
            throw r2
    }
}
