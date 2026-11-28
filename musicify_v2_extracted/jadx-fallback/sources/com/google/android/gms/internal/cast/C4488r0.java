package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4488r0 {
    public static final p146ge.C4993b l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.InterfaceExecutorServiceC4367b6 f53258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4465o0 f53259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.net.ConnectivityManager f53260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f53261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f53262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f53263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.content.Context f53264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.Object f53265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f53266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4473p0 f53267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.HashSet f53268k;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "ConnectivityMonitor"
            r0.<init>(r2, r1)
            com.google.android.gms.internal.cast.C4488r0.l = r0
            return
    }

    public C4488r0(android.content.Context r3, com.google.android.gms.internal.cast.InterfaceExecutorServiceC4367b6 r4) {
            r2 = this;
            r2.<init>()
            com.google.android.gms.internal.cast.o0 r0 = new com.google.android.gms.internal.cast.o0
            r0.<init>(r2)
            r2.f53259b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f53261d = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f53262e = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f53265h = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L27
            r0 = 1
            goto L28
        L27:
            r0 = 0
        L28:
            r2.f53266i = r0
            com.google.android.gms.internal.cast.p0 r0 = new com.google.android.gms.internal.cast.p0
            r0.<init>(r2)
            r2.f53267j = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r2.f53268k = r0
            r2.f53258a = r4
            r2.f53264g = r3
            java.lang.String r4 = "connectivity"
            java.lang.Object r3 = r3.getSystemService(r4)
            android.net.ConnectivityManager r3 = (android.net.ConnectivityManager) r3
            r2.f53260c = r3
            return
    }

    public final void a(android.net.Network r5, android.net.LinkProperties r6) {
            r4 = this;
            java.lang.Object r0 = r4.f53265h
            monitor-enter(r0)
            ge.b r1 = com.google.android.gms.internal.cast.C4488r0.l     // Catch: java.lang.Throwable -> L1b
            java.lang.String r2 = "a new network is available"
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L1b
            r1.a(r2, r3)     // Catch: java.lang.Throwable -> L1b
            java.util.HashMap r1 = r4.f53261d     // Catch: java.lang.Throwable -> L1b
            boolean r2 = r1.containsKey(r5)     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L1d
            java.util.ArrayList r2 = r4.f53262e     // Catch: java.lang.Throwable -> L1b
            r2.remove(r5)     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r4 = move-exception
            goto L2a
        L1d:
            r1.put(r5, r6)     // Catch: java.lang.Throwable -> L1b
            java.util.ArrayList r6 = r4.f53262e     // Catch: java.lang.Throwable -> L1b
            r6.add(r5)     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            r4.b()
            return
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r4
    }

    public final void b() {
            r5 = this;
            com.google.android.gms.internal.cast.b6 r0 = r5.f53258a
            if (r0 != 0) goto L5
            return
        L5:
            java.util.HashSet r1 = r5.f53268k
            monitor-enter(r1)
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Throwable -> L27
        Lc:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L27
            if (r3 == 0) goto L29
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L27
            com.google.android.gms.internal.cast.n0 r3 = (com.google.android.gms.internal.cast.InterfaceC4457n0) r3     // Catch: java.lang.Throwable -> L27
            boolean r4 = r0.isShutdown()     // Catch: java.lang.Throwable -> L27
            if (r4 != 0) goto Lc
            com.google.android.gms.internal.cast.q0 r4 = new com.google.android.gms.internal.cast.q0     // Catch: java.lang.Throwable -> L27
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L27
            r0.execute(r4)     // Catch: java.lang.Throwable -> L27
            goto Lc
        L27:
            r5 = move-exception
            goto L2b
        L29:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L27
            return
        L2b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L27
            throw r5
    }
}
