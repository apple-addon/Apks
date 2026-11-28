package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> implements java.lang.Runnable, java.util.concurrent.Callable<java.lang.Object>, Ah.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Object f15132c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.Object f15133d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.Object f15134e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.Object f15135f = null;
    private static final long serialVersionUID = -6120223772001106981L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Runnable f15136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15137b;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Oh.l.f15132c = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Oh.l.f15133d = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Oh.l.f15134e = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Oh.l.f15135f = r0
            return
    }

    public l(java.lang.Runnable r2, Ah.c r3, boolean r4) {
            r1 = this;
            r0 = 3
            r1.<init>(r0)
            r1.f15136a = r2
            r1.f15137b = r4
            r2 = 0
            r1.lazySet(r2, r3)
            return
    }

    public final void a(java.util.concurrent.Future<?> r4) {
            r3 = this;
        L0:
            r0 = 1
            java.lang.Object r1 = r3.get(r0)
            java.lang.Object r2 = Oh.l.f15135f
            if (r1 != r2) goto La
            goto L23
        La:
            java.lang.Object r2 = Oh.l.f15133d
            if (r1 != r2) goto L13
            r3 = 0
            r4.cancel(r3)
            return
        L13:
            java.lang.Object r2 = Oh.l.f15134e
            if (r1 != r2) goto L1d
            boolean r3 = r3.f15137b
            r4.cancel(r3)
            return
        L1d:
            boolean r0 = r3.compareAndSet(r0, r1, r4)
            if (r0 == 0) goto L0
        L23:
            return
    }

    @Override // java.util.concurrent.Callable
    public final java.lang.Object call() {
            r0 = this;
            r0.run()
            r0 = 0
            return r0
    }

    @Override // Ah.b
    public final void dispose() {
            r8 = this;
        L0:
            r0 = 1
            java.lang.Object r1 = r8.get(r0)
            java.lang.Object r2 = Oh.l.f15135f
            r3 = 0
            if (r1 == r2) goto L39
            java.lang.Object r4 = Oh.l.f15133d
            if (r1 == r4) goto L39
            java.lang.Object r5 = Oh.l.f15134e
            if (r1 != r5) goto L13
            goto L39
        L13:
            r6 = 2
            java.lang.Object r6 = r8.get(r6)
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            if (r6 == r7) goto L20
            r6 = r0
            goto L21
        L20:
            r6 = r3
        L21:
            if (r6 == 0) goto L24
            r4 = r5
        L24:
            boolean r4 = r8.compareAndSet(r0, r1, r4)
            if (r4 == 0) goto L0
            if (r1 == 0) goto L39
            java.util.concurrent.Future r1 = (java.util.concurrent.Future) r1
            if (r6 == 0) goto L35
            boolean r4 = r8.f15137b
            if (r4 == 0) goto L35
            goto L36
        L35:
            r0 = r3
        L36:
            r1.cancel(r0)
        L39:
            java.lang.Object r0 = r8.get(r3)
            if (r0 == r2) goto L51
            java.lang.Object r1 = Oh.l.f15132c
            if (r0 == r1) goto L51
            if (r0 != 0) goto L46
            goto L51
        L46:
            boolean r1 = r8.compareAndSet(r3, r0, r1)
            if (r1 == 0) goto L39
            Ah.c r0 = (Ah.c) r0
            r0.b(r8)
        L51:
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r2 = this;
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            java.lang.Object r1 = Oh.l.f15132c
            if (r2 == r1) goto Lf
            java.lang.Object r1 = Oh.l.f15135f
            if (r2 != r1) goto Le
            goto Lf
        Le:
            return r0
        Lf:
            r2 = 1
            return r2
    }

    @Override // java.lang.Runnable
    public final void run() {
            r10 = this;
            java.lang.Object r0 = Oh.l.f15134e
            java.lang.Object r1 = Oh.l.f15133d
            java.lang.Object r2 = Oh.l.f15132c
            java.lang.Object r3 = Oh.l.f15135f
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            r5 = 2
            r10.lazySet(r5, r4)
            r4 = 0
            r6 = 1
            r7 = 0
            java.lang.Runnable r8 = r10.f15136a     // Catch: java.lang.Throwable -> L3d
            r8.run()     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r8 = r10.get(r7)
            if (r8 == r2) goto L2b
            boolean r2 = r10.compareAndSet(r7, r8, r3)
            if (r2 == 0) goto L2b
            if (r8 == 0) goto L2b
            Ah.c r8 = (Ah.c) r8
            r8.b(r10)
        L2b:
            java.lang.Object r2 = r10.get(r6)
            if (r2 == r1) goto L39
            if (r2 == r0) goto L39
            boolean r2 = r10.compareAndSet(r6, r2, r3)
            if (r2 == 0) goto L2b
        L39:
            r10.lazySet(r5, r4)
            return
        L3d:
            r8 = move-exception
            Vh.a.a(r8)     // Catch: java.lang.Throwable -> L42
            throw r8     // Catch: java.lang.Throwable -> L42
        L42:
            r8 = move-exception
            java.lang.Object r9 = r10.get(r7)
            if (r9 == r2) goto L56
            boolean r2 = r10.compareAndSet(r7, r9, r3)
            if (r2 == 0) goto L56
            if (r9 == 0) goto L56
            Ah.c r9 = (Ah.c) r9
            r9.b(r10)
        L56:
            java.lang.Object r2 = r10.get(r6)
            if (r2 == r1) goto L65
            if (r2 == r0) goto L65
            boolean r2 = r10.compareAndSet(r6, r2, r3)
            if (r2 != 0) goto L65
            goto L56
        L65:
            r10.lazySet(r5, r4)
            throw r8
    }

    @Override // java.util.concurrent.atomic.AtomicReferenceArray
    public final java.lang.String toString() {
            r2 = this;
            r0 = 1
            java.lang.Object r0 = r2.get(r0)
            java.lang.Object r1 = Oh.l.f15135f
            if (r0 != r1) goto Lc
            java.lang.String r2 = "Finished"
            goto L2a
        Lc:
            java.lang.Object r1 = Oh.l.f15133d
            if (r0 != r1) goto L13
            java.lang.String r2 = "Disposed(Sync)"
            goto L2a
        L13:
            java.lang.Object r1 = Oh.l.f15134e
            if (r0 != r1) goto L1a
            java.lang.String r2 = "Disposed(Async)"
            goto L2a
        L1a:
            r0 = 2
            java.lang.Object r2 = r2.get(r0)
            if (r2 != 0) goto L24
            java.lang.String r2 = "Waiting"
            goto L2a
        L24:
            java.lang.String r0 = "Running on "
            java.lang.String r2 = G4.A.b(r2, r0)
        L2a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<Oh.l> r1 = Oh.l.class
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = "["
            r0.append(r1)
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
