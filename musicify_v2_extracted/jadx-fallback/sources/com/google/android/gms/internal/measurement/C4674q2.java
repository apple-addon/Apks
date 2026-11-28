package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4674q2 implements com.google.android.gms.internal.measurement.InterfaceC4715w2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final F.C1093a f53850h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.lang.String[] f53851i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.ContentResolver f53852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.net.Uri f53853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Runnable f53854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4687s2 f53855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Object f53856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile java.util.Map<java.lang.String, java.lang.String> f53857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f53858g;

    static {
            F.a r0 = new F.a
            r0.<init>()
            com.google.android.gms.internal.measurement.C4674q2.f53850h = r0
            java.lang.String r0 = "key"
            java.lang.String r1 = "value"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            com.google.android.gms.internal.measurement.C4674q2.f53851i = r0
            return
    }

    public C4674q2(android.content.ContentResolver r2, android.net.Uri r3, java.lang.Runnable r4) {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f53856e = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f53858g = r0
            r2.getClass()
            r3.getClass()
            r1.f53852a = r2
            r1.f53853b = r3
            r1.f53854c = r4
            com.google.android.gms.internal.measurement.s2 r2 = new com.google.android.gms.internal.measurement.s2
            r2.<init>(r1)
            r1.f53855d = r2
            return
    }

    public static com.google.android.gms.internal.measurement.C4674q2 a(android.content.ContentResolver r4, android.net.Uri r5, java.lang.Runnable r6) {
            java.lang.Class<com.google.android.gms.internal.measurement.q2> r0 = com.google.android.gms.internal.measurement.C4674q2.class
            monitor-enter(r0)
            F.a r1 = com.google.android.gms.internal.measurement.C4674q2.f53850h     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r2 = r1.get(r5)     // Catch: java.lang.Throwable -> L1d
            com.google.android.gms.internal.measurement.q2 r2 = (com.google.android.gms.internal.measurement.C4674q2) r2     // Catch: java.lang.Throwable -> L1d
            if (r2 != 0) goto L1f
            com.google.android.gms.internal.measurement.q2 r3 = new com.google.android.gms.internal.measurement.q2     // Catch: java.lang.Throwable -> L1d java.lang.SecurityException -> L1f
            r3.<init>(r4, r5, r6)     // Catch: java.lang.Throwable -> L1d java.lang.SecurityException -> L1f
            com.google.android.gms.internal.measurement.s2 r6 = r3.f53855d     // Catch: java.lang.SecurityException -> L1b java.lang.Throwable -> L1d
            r2 = 0
            r4.registerContentObserver(r5, r2, r6)     // Catch: java.lang.SecurityException -> L1b java.lang.Throwable -> L1d
            r1.put(r5, r3)     // Catch: java.lang.SecurityException -> L1b java.lang.Throwable -> L1d
        L1b:
            r2 = r3
            goto L1f
        L1d:
            r4 = move-exception
            goto L21
        L1f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            return r2
        L21:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r4
    }

    public static synchronized void c() {
            java.lang.Class<com.google.android.gms.internal.measurement.q2> r0 = com.google.android.gms.internal.measurement.C4674q2.class
            monitor-enter(r0)
            F.a r1 = com.google.android.gms.internal.measurement.C4674q2.f53850h     // Catch: java.lang.Throwable -> L23
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L23
            F.a$e r1 = (F.C1093a.e) r1     // Catch: java.lang.Throwable -> L23
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L23
        Lf:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L23
            if (r2 == 0) goto L25
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L23
            com.google.android.gms.internal.measurement.q2 r2 = (com.google.android.gms.internal.measurement.C4674q2) r2     // Catch: java.lang.Throwable -> L23
            android.content.ContentResolver r3 = r2.f53852a     // Catch: java.lang.Throwable -> L23
            com.google.android.gms.internal.measurement.s2 r2 = r2.f53855d     // Catch: java.lang.Throwable -> L23
            r3.unregisterContentObserver(r2)     // Catch: java.lang.Throwable -> L23
            goto Lf
        L23:
            r1 = move-exception
            goto L2c
        L25:
            F.a r1 = com.google.android.gms.internal.measurement.C4674q2.f53850h     // Catch: java.lang.Throwable -> L23
            r1.clear()     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)
            return
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            throw r1
    }

    public final java.util.Map<java.lang.String, java.lang.String> b() {
            r5 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r5.f53857f
            if (r0 != 0) goto L46
            java.lang.Object r1 = r5.f53856e
            monitor-enter(r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = r5.f53857f     // Catch: java.lang.Throwable -> L3c
            if (r0 != 0) goto L42
            android.os.StrictMode$ThreadPolicy r0 = android.os.StrictMode.allowThreadDiskReads()     // Catch: java.lang.Throwable -> L3c
            com.google.android.gms.internal.measurement.t2 r2 = new com.google.android.gms.internal.measurement.t2     // Catch: java.lang.Throwable -> L2c java.lang.Throwable -> L33
            r2.<init>()     // Catch: java.lang.Throwable -> L2c java.lang.Throwable -> L33
            r2.f53883a = r5     // Catch: java.lang.Throwable -> L2c java.lang.Throwable -> L33
            java.lang.Object r2 = r2.b()     // Catch: java.lang.SecurityException -> L1b java.lang.Throwable -> L2c java.lang.Throwable -> L33 java.lang.Throwable -> L33
            goto L26
        L1b:
            long r3 = android.os.Binder.clearCallingIdentity()     // Catch: java.lang.Throwable -> L2c java.lang.Throwable -> L33 java.lang.Throwable -> L33 java.lang.Throwable -> L33
            java.lang.Object r2 = r2.b()     // Catch: java.lang.Throwable -> L2e
            android.os.Binder.restoreCallingIdentity(r3)     // Catch: java.lang.Throwable -> L2c java.lang.Throwable -> L33 java.lang.Throwable -> L33 java.lang.Throwable -> L33
        L26:
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L2c java.lang.Throwable -> L33 java.lang.Throwable -> L33 java.lang.Throwable -> L33
            android.os.StrictMode.setThreadPolicy(r0)     // Catch: java.lang.Throwable -> L3c
            goto L38
        L2c:
            r5 = move-exception
            goto L3e
        L2e:
            r2 = move-exception
            android.os.Binder.restoreCallingIdentity(r3)     // Catch: java.lang.Throwable -> L2c java.lang.Throwable -> L33 java.lang.Throwable -> L33 java.lang.Throwable -> L33
            throw r2     // Catch: java.lang.Throwable -> L2c java.lang.Throwable -> L33 java.lang.Throwable -> L33 java.lang.Throwable -> L33
        L33:
            java.util.Map r2 = java.util.Collections.EMPTY_MAP     // Catch: java.lang.Throwable -> L2c
            android.os.StrictMode.setThreadPolicy(r0)     // Catch: java.lang.Throwable -> L3c
        L38:
            r5.f53857f = r2     // Catch: java.lang.Throwable -> L3c
            r0 = r2
            goto L42
        L3c:
            r5 = move-exception
            goto L44
        L3e:
            android.os.StrictMode.setThreadPolicy(r0)     // Catch: java.lang.Throwable -> L3c
            throw r5     // Catch: java.lang.Throwable -> L3c
        L42:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3c
            goto L46
        L44:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3c
            throw r5
        L46:
            if (r0 == 0) goto L49
            return r0
        L49:
            java.util.Map r5 = java.util.Collections.EMPTY_MAP
            return r5
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4715w2
    public final /* synthetic */ java.lang.Object n(java.lang.String r1) {
            r0 = this;
            java.util.Map r0 = r0.b()
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }
}
