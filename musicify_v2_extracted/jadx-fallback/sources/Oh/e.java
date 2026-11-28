package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements java.util.concurrent.Callable<java.lang.Void>, Ah.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.concurrent.FutureTask<java.lang.Void> f15100f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Runnable f15101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<java.util.concurrent.Future<?>> f15102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<java.util.concurrent.Future<?>> f15103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.ScheduledExecutorService f15104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Thread f15105e;

    static {
            java.util.concurrent.FutureTask r0 = new java.util.concurrent.FutureTask
            Fh.a$g r1 = Fh.a.f4429b
            r2 = 0
            r0.<init>(r1, r2)
            Oh.e.f15100f = r0
            return
    }

    public e(java.lang.Runnable r1, java.util.concurrent.ScheduledExecutorService r2) {
            r0 = this;
            r0.<init>()
            r0.f15101a = r1
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
            r0.f15103c = r1
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
            r0.f15102b = r1
            r0.f15104d = r2
            return
    }

    @Override // java.util.concurrent.Callable
    public final java.lang.Void call() throws java.lang.Exception {
            r5 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r5.f15105e = r0
            r0 = 0
            java.lang.Runnable r1 = r5.f15101a     // Catch: java.lang.Throwable -> L3d
            r1.run()     // Catch: java.lang.Throwable -> L3d
            r5.f15105e = r0     // Catch: java.lang.Throwable -> L3d
            java.util.concurrent.ScheduledExecutorService r1 = r5.f15104d     // Catch: java.lang.Throwable -> L3d
            java.util.concurrent.Future r1 = r1.submit(r5)     // Catch: java.lang.Throwable -> L3d
        L14:
            java.util.concurrent.atomic.AtomicReference<java.util.concurrent.Future<?>> r2 = r5.f15102b     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r3 = r2.get()     // Catch: java.lang.Throwable -> L3d
            java.util.concurrent.Future r3 = (java.util.concurrent.Future) r3     // Catch: java.lang.Throwable -> L3d
            java.util.concurrent.FutureTask<java.lang.Void> r4 = Oh.e.f15100f     // Catch: java.lang.Throwable -> L3d
            if (r3 != r4) goto L2f
            java.lang.Thread r2 = r5.f15105e     // Catch: java.lang.Throwable -> L3d
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L3d
            if (r2 == r3) goto L2a
            r2 = 1
            goto L2b
        L2a:
            r2 = 0
        L2b:
            r1.cancel(r2)     // Catch: java.lang.Throwable -> L3d
            return r0
        L2f:
            boolean r4 = r2.compareAndSet(r3, r1)     // Catch: java.lang.Throwable -> L3d
            if (r4 == 0) goto L36
            return r0
        L36:
            java.lang.Object r4 = r2.get()     // Catch: java.lang.Throwable -> L3d
            if (r4 == r3) goto L2f
            goto L14
        L3d:
            r1 = move-exception
            r5.f15105e = r0
            Vh.a.a(r1)
            throw r1
    }

    @Override // Ah.b
    public final void dispose() {
            r6 = this;
            java.util.concurrent.atomic.AtomicReference<java.util.concurrent.Future<?>> r0 = r6.f15103c
            java.util.concurrent.FutureTask<java.lang.Void> r1 = Oh.e.f15100f
            java.lang.Object r0 = r0.getAndSet(r1)
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L1e
            if (r0 == r1) goto L1e
            java.lang.Thread r4 = r6.f15105e
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            if (r4 == r5) goto L1a
            r4 = r3
            goto L1b
        L1a:
            r4 = r2
        L1b:
            r0.cancel(r4)
        L1e:
            java.util.concurrent.atomic.AtomicReference<java.util.concurrent.Future<?>> r0 = r6.f15102b
            java.lang.Object r0 = r0.getAndSet(r1)
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            if (r0 == 0) goto L36
            if (r0 == r1) goto L36
            java.lang.Thread r6 = r6.f15105e
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            if (r6 == r1) goto L33
            r2 = r3
        L33:
            r0.cancel(r2)
        L36:
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<java.util.concurrent.Future<?>> r1 = r1.f15103c
            java.lang.Object r1 = r1.get()
            java.util.concurrent.FutureTask<java.lang.Void> r0 = Oh.e.f15100f
            if (r1 != r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }
}
