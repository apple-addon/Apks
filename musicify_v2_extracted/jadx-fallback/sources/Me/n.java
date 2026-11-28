package Me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final java.util.HashMap f12471n = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f12472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Me.d f12473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f12474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f12475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashSet f12476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Object f12477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.content.Intent f12479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.ref.WeakReference f12480i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Me.f f12481j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f12482k;
    public Me.m l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Lf.b f12483m;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Me.n.f12471n = r0
            return
    }

    public n(android.content.Context r3, Me.d r4, android.content.Intent r5) {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f12475d = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r2.f12476e = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f12477f = r0
            Me.f r0 = new Me.f
            r0.<init>(r2)
            r2.f12481j = r0
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r1 = 0
            r0.<init>(r1)
            r2.f12482k = r0
            r2.f12472a = r3
            r2.f12473b = r4
            java.lang.String r3 = "AgeSignalsService"
            r2.f12474c = r3
            r2.f12479h = r5
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r4 = 0
            r3.<init>(r4)
            r2.f12480i = r3
            return
    }

    public static void b(Me.n r6, Me.e r7) {
            Lf.b r0 = r6.f12483m
            java.util.ArrayList r1 = r6.f12475d
            r2 = 0
            Me.d r3 = r6.f12473b
            if (r0 != 0) goto L51
            boolean r0 = r6.f12478g
            if (r0 != 0) goto L51
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.String r4 = "Initiate binding to the service."
            r3.c(r4, r0)
            r1.add(r7)
            Me.m r7 = new Me.m
            r7.<init>(r6)
            r6.l = r7
            r0 = 1
            r6.f12478g = r0
            android.content.Context r4 = r6.f12472a
            android.content.Intent r5 = r6.f12479h
            boolean r7 = r4.bindService(r5, r7, r0)
            if (r7 != 0) goto L50
            java.lang.Object[] r7 = new java.lang.Object[r2]
            java.lang.String r0 = "Failed to bind to the service."
            r3.c(r0, r7)
            r6.f12478g = r2
            java.util.Iterator r6 = r1.iterator()
        L38:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L4d
            java.lang.Object r7 = r6.next()
            Me.e r7 = (Me.e) r7
            Me.o r2 = new Me.o
            r2.<init>(r0)
            r7.a(r2)
            goto L38
        L4d:
            r1.clear()
        L50:
            return
        L51:
            boolean r6 = r6.f12478g
            if (r6 == 0) goto L60
            java.lang.Object[] r6 = new java.lang.Object[r2]
            java.lang.String r0 = "Waiting to bind to the service."
            r3.c(r0, r6)
            r1.add(r7)
            return
        L60:
            r7.run()
            return
    }

    public final android.os.Handler a() {
            r3 = this;
            java.util.HashMap r0 = Me.n.f12471n
            monitor-enter(r0)
            java.lang.String r3 = r3.f12474c     // Catch: java.lang.Throwable -> L22
            boolean r1 = r0.containsKey(r3)     // Catch: java.lang.Throwable -> L22
            if (r1 != 0) goto L24
            android.os.HandlerThread r1 = new android.os.HandlerThread     // Catch: java.lang.Throwable -> L22
            r2 = 10
            r1.<init>(r3, r2)     // Catch: java.lang.Throwable -> L22
            r1.start()     // Catch: java.lang.Throwable -> L22
            android.os.Handler r2 = new android.os.Handler     // Catch: java.lang.Throwable -> L22
            android.os.Looper r1 = r1.getLooper()     // Catch: java.lang.Throwable -> L22
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L22
            r0.put(r3, r2)     // Catch: java.lang.Throwable -> L22
            goto L24
        L22:
            r3 = move-exception
            goto L2c
        L24:
            java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.Throwable -> L22
            android.os.Handler r3 = (android.os.Handler) r3     // Catch: java.lang.Throwable -> L22
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            return r3
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            throw r3
    }

    public final void c(Ve.l r3) {
            r2 = this;
            java.lang.Object r0 = r2.f12477f
            monitor-enter(r0)
            java.util.HashSet r1 = r2.f12476e     // Catch: java.lang.Throwable -> L16
            r1.remove(r3)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            Me.i r3 = new Me.i
            r3.<init>(r2)
            android.os.Handler r2 = r2.a()
            r2.post(r3)
            return
        L16:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r2
    }
}
