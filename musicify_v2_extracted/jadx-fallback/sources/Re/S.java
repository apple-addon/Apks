package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S<V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.Object f17616f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f17617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Re.Q<V> f17618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V f17619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f17620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile V f17621e;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Re.S.f17616f = r0
            return
    }

    public S() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public S(java.lang.String r2, java.lang.Object r3, Re.Q r4) {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f17620d = r0
            r0 = 0
            r1.f17621e = r0
            r1.f17617a = r2
            r1.f17619c = r3
            r1.f17618b = r4
            return
    }

    public final V a(V r4) {
            r3 = this;
            java.lang.Object r0 = r3.f17620d
            monitor-enter(r0)
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6c
            if (r4 == 0) goto L7
            return r4
        L7:
            Re.e r4 = com.google.android.gms.internal.measurement.C4609h0.f53765a
            if (r4 != 0) goto Le
            V r3 = r3.f17619c
            return r3
        Le:
            java.lang.Object r4 = Re.S.f17616f
            monitor-enter(r4)
            boolean r0 = Re.C1906e.g()     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L24
            V r0 = r3.f17621e     // Catch: java.lang.Throwable -> L1e
            if (r0 != 0) goto L20
            V r3 = r3.f17619c     // Catch: java.lang.Throwable -> L1e
            goto L22
        L1e:
            r3 = move-exception
            goto L6a
        L20:
            V r3 = r3.f17621e     // Catch: java.lang.Throwable -> L1e
        L22:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1e
            return r3
        L24:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1e
            java.util.List<Re.S<?>> r4 = Re.I.f17348a     // Catch: java.lang.SecurityException -> L58
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.SecurityException -> L58
        L2b:
            boolean r0 = r4.hasNext()     // Catch: java.lang.SecurityException -> L58
            if (r0 == 0) goto L58
            java.lang.Object r0 = r4.next()     // Catch: java.lang.SecurityException -> L58
            Re.S r0 = (Re.S) r0     // Catch: java.lang.SecurityException -> L58
            boolean r1 = Re.C1906e.g()     // Catch: java.lang.SecurityException -> L58
            if (r1 != 0) goto L50
            r1 = 0
            Re.Q<V> r2 = r0.f17618b     // Catch: java.lang.IllegalStateException -> L46 java.lang.SecurityException -> L58
            if (r2 == 0) goto L46
            java.lang.Object r1 = r2.a()     // Catch: java.lang.IllegalStateException -> L46 java.lang.SecurityException -> L58
        L46:
            java.lang.Object r2 = Re.S.f17616f     // Catch: java.lang.SecurityException -> L58
            monitor-enter(r2)     // Catch: java.lang.SecurityException -> L58
            r0.f17621e = r1     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4d
            goto L2b
        L4d:
            r4 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4d
            throw r4     // Catch: java.lang.SecurityException -> L58
        L50:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.SecurityException -> L58
            java.lang.String r0 = "Refreshing flag cache must be done on a worker thread."
            r4.<init>(r0)     // Catch: java.lang.SecurityException -> L58
            throw r4     // Catch: java.lang.SecurityException -> L58
        L58:
            Re.Q<V> r4 = r3.f17618b
            if (r4 != 0) goto L5f
            V r3 = r3.f17619c
            return r3
        L5f:
            java.lang.Object r3 = r4.a()     // Catch: java.lang.IllegalStateException -> L64 java.lang.SecurityException -> L67
            return r3
        L64:
            V r3 = r3.f17619c
            return r3
        L67:
            V r3 = r3.f17619c
            return r3
        L6a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1e
            throw r3
        L6c:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6c
            throw r3
    }
}
