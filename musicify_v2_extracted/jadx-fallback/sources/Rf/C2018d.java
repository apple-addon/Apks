package Rf;

/* JADX INFO: renamed from: Rf.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2018d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final java.util.HashMap f18258o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f18259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rf.B f18260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f18261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f18262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashSet f18263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Object f18264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.content.Intent f18266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final E5.c f18267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.ref.WeakReference f18268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Rf.D f18269k;
    public final java.util.concurrent.atomic.AtomicInteger l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rf.ServiceConnectionC2017c f18270m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rf.y f18271n;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Rf.C2018d.f18258o = r0
            return
    }

    public C2018d(android.content.Context r3, Rf.B r4, android.content.Intent r5, E5.c r6) {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f18262d = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r2.f18263e = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f18264f = r0
            Rf.D r0 = new Rf.D
            r0.<init>(r2)
            r2.f18269k = r0
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r1 = 0
            r0.<init>(r1)
            r2.l = r0
            r2.f18259a = r3
            r2.f18260b = r4
            java.lang.String r3 = "ExpressIntegrityService"
            r2.f18261c = r3
            r2.f18266h = r5
            r2.f18267i = r6
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r4 = 0
            r3.<init>(r4)
            r2.f18268j = r3
            return
    }

    public static void b(Rf.C2018d r6, Mf.o r7) {
            Rf.y r0 = r6.f18271n
            java.util.ArrayList r1 = r6.f18262d
            r2 = 0
            Rf.B r3 = r6.f18260b
            if (r0 != 0) goto L51
            boolean r0 = r6.f18265g
            if (r0 != 0) goto L51
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.String r4 = "Initiate binding to the service."
            r3.b(r4, r0)
            r1.add(r7)
            Rf.c r7 = new Rf.c
            r7.<init>(r6)
            r6.f18270m = r7
            r0 = 1
            r6.f18265g = r0
            android.content.Context r4 = r6.f18259a
            android.content.Intent r5 = r6.f18266h
            boolean r7 = r4.bindService(r5, r7, r0)
            if (r7 != 0) goto L50
            java.lang.Object[] r7 = new java.lang.Object[r2]
            java.lang.String r0 = "Failed to bind to the service."
            r3.b(r0, r7)
            r6.f18265g = r2
            java.util.Iterator r6 = r1.iterator()
        L38:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L4d
            java.lang.Object r7 = r6.next()
            Rf.C r7 = (Rf.C) r7
            Rf.e r2 = new Rf.e
            r2.<init>(r0)
            r7.a(r2)
            goto L38
        L4d:
            r1.clear()
        L50:
            return
        L51:
            boolean r6 = r6.f18265g
            if (r6 == 0) goto L60
            java.lang.Object[] r6 = new java.lang.Object[r2]
            java.lang.String r0 = "Waiting to bind to the service."
            r3.b(r0, r6)
            r1.add(r7)
            return
        L60:
            r7.run()
            return
    }

    public final android.os.Handler a() {
            r3 = this;
            java.util.HashMap r0 = Rf.C2018d.f18258o
            monitor-enter(r0)
            java.lang.String r3 = r3.f18261c     // Catch: java.lang.Throwable -> L22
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
            java.lang.Object r0 = r2.f18264f
            monitor-enter(r0)
            java.util.HashSet r1 = r2.f18263e     // Catch: java.lang.Throwable -> L16
            r1.remove(r3)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            Rf.F r3 = new Rf.F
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
