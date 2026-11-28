package p345qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements java.util.concurrent.ScheduledExecutorService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f74358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ScheduledExecutorService f74359b;

    public i(java.util.concurrent.ExecutorService r1, java.util.concurrent.ScheduledExecutorService r2) {
            r0 = this;
            r0.<init>()
            r0.f74358a = r1
            r0.f74359b = r2
            return
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long r1, java.util.concurrent.TimeUnit r3) throws java.lang.InterruptedException {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f74358a
            boolean r0 = r0.awaitTermination(r1, r3)
            return r0
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f74358a
            r0.execute(r1)
            return
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> java.util.List<java.util.concurrent.Future<T>> invokeAll(java.util.Collection<? extends java.util.concurrent.Callable<T>> r1) throws java.lang.InterruptedException {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f74358a
            java.util.List r0 = r0.invokeAll(r1)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> java.util.List<java.util.concurrent.Future<T>> invokeAll(java.util.Collection<? extends java.util.concurrent.Callable<T>> r1, long r2, java.util.concurrent.TimeUnit r4) throws java.lang.InterruptedException {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f74358a
            java.util.List r0 = r0.invokeAll(r1, r2, r4)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(java.util.Collection<? extends java.util.concurrent.Callable<T>> r1) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f74358a
            java.lang.Object r0 = r0.invokeAny(r1)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(java.util.Collection<? extends java.util.concurrent.Callable<T>> r1, long r2, java.util.concurrent.TimeUnit r4) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f74358a
            java.lang.Object r0 = r0.invokeAny(r1, r2, r4)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f74358a
            boolean r0 = r0.isShutdown()
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f74358a
            boolean r0 = r0.isTerminated()
            return r0
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final java.util.concurrent.ScheduledFuture<?> schedule(java.lang.Runnable r8, long r9, java.util.concurrent.TimeUnit r11) {
            r7 = this;
            qg.j r0 = new qg.j
            qg.b r1 = new qg.b
            r2 = r7
            r3 = r8
            r4 = r9
            r6 = r11
            r1.<init>(r2, r3, r4, r6)
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final <V> java.util.concurrent.ScheduledFuture<V> schedule(java.util.concurrent.Callable<V> r8, long r9, java.util.concurrent.TimeUnit r11) {
            r7 = this;
            qg.j r0 = new qg.j
            qg.e r1 = new qg.e
            r2 = r7
            r3 = r8
            r4 = r9
            r6 = r11
            r1.<init>(r2, r3, r4, r6)
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final java.util.concurrent.ScheduledFuture<?> scheduleAtFixedRate(java.lang.Runnable r10, long r11, long r13, java.util.concurrent.TimeUnit r15) {
            r9 = this;
            qg.j r0 = new qg.j
            qg.c r1 = new qg.c
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r13
            r8 = r15
            r1.<init>(r2, r3, r4, r6, r8)
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final java.util.concurrent.ScheduledFuture<?> scheduleWithFixedDelay(java.lang.Runnable r10, long r11, long r13, java.util.concurrent.TimeUnit r15) {
            r9 = this;
            qg.j r0 = new qg.j
            qg.d r1 = new qg.d
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r13
            r8 = r15
            r1.<init>(r2, r3, r4, r6, r8)
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Shutting down is not allowed."
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.concurrent.ExecutorService
    public final java.util.List<java.lang.Runnable> shutdownNow() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Shutting down is not allowed."
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.concurrent.ExecutorService
    public final java.util.concurrent.Future<?> submit(java.lang.Runnable r1) {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f74358a
            java.util.concurrent.Future r0 = r0.submit(r1)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> java.util.concurrent.Future<T> submit(java.lang.Runnable r1, T r2) {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f74358a
            java.util.concurrent.Future r0 = r0.submit(r1, r2)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> java.util.concurrent.Future<T> submit(java.util.concurrent.Callable<T> r1) {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f74358a
            java.util.concurrent.Future r0 = r0.submit(r1)
            return r0
    }
}
