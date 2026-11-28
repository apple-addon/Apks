package Pf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final java.util.HashMap f15445n = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f15446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Pf.g f15447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f15448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f15449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashSet f15450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Object f15451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.content.Intent f15453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.ref.WeakReference f15454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Pf.i f15455j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f15456k;
    public Pf.o l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Pf.e f15457m;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Pf.p.f15445n = r0
            return
    }

    public p(android.content.Context r3, Pf.g r4, android.content.Intent r5) {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f15449d = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r2.f15450e = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f15451f = r0
            Pf.i r0 = new Pf.i
            r0.<init>(r2)
            r2.f15455j = r0
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r1 = 0
            r0.<init>(r1)
            r2.f15456k = r0
            r2.f15446a = r3
            r2.f15447b = r4
            java.lang.String r3 = "com.google.android.finsky.inappreviewservice.InAppReviewService"
            r2.f15448c = r3
            r2.f15453h = r5
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r4 = 0
            r3.<init>(r4)
            r2.f15454i = r3
            return
    }

    public final android.os.Handler a() {
            r4 = this;
            java.util.HashMap r0 = Pf.p.f15445n
            monitor-enter(r0)
            java.lang.String r1 = r4.f15448c     // Catch: java.lang.Throwable -> L26
            boolean r1 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> L26
            if (r1 != 0) goto L28
            android.os.HandlerThread r1 = new android.os.HandlerThread     // Catch: java.lang.Throwable -> L26
            java.lang.String r2 = r4.f15448c     // Catch: java.lang.Throwable -> L26
            r3 = 10
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L26
            r1.start()     // Catch: java.lang.Throwable -> L26
            java.lang.String r2 = r4.f15448c     // Catch: java.lang.Throwable -> L26
            android.os.Handler r3 = new android.os.Handler     // Catch: java.lang.Throwable -> L26
            android.os.Looper r1 = r1.getLooper()     // Catch: java.lang.Throwable -> L26
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L26
            r0.put(r2, r3)     // Catch: java.lang.Throwable -> L26
            goto L28
        L26:
            r4 = move-exception
            goto L32
        L28:
            java.lang.String r4 = r4.f15448c     // Catch: java.lang.Throwable -> L26
            java.lang.Object r4 = r0.get(r4)     // Catch: java.lang.Throwable -> L26
            android.os.Handler r4 = (android.os.Handler) r4     // Catch: java.lang.Throwable -> L26
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            return r4
        L32:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            throw r4
    }

    public final void b() {
            r6 = this;
            java.lang.Object r0 = r6.f15451f
            monitor-enter(r0)
            java.util.HashSet r1 = r6.f15450e     // Catch: java.lang.Throwable -> L2a
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L2a
        L9:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L2a
            Ve.l r2 = (Ve.l) r2     // Catch: java.lang.Throwable -> L2a
            android.os.RemoteException r3 = new android.os.RemoteException     // Catch: java.lang.Throwable -> L2a
            java.lang.String r4 = r6.f15448c     // Catch: java.lang.Throwable -> L2a
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r5 = " : Binder has died."
            java.lang.String r4 = r4.concat(r5)     // Catch: java.lang.Throwable -> L2a
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L2a
            r2.c(r3)     // Catch: java.lang.Throwable -> L2a
            goto L9
        L2a:
            r6 = move-exception
            goto L33
        L2c:
            java.util.HashSet r6 = r6.f15450e     // Catch: java.lang.Throwable -> L2a
            r6.clear()     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            return
        L33:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            throw r6
    }
}
