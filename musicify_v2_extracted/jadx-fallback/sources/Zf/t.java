package Zf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class t extends java.util.concurrent.AbstractExecutorService implements Zf.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f28434a;

    public t(java.util.concurrent.ExecutorService r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f28434a = r1
            return
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long r1, java.util.concurrent.TimeUnit r3) throws java.lang.InterruptedException {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f28434a
            boolean r0 = r0.awaitTermination(r1, r3)
            return r0
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f28434a
            r0.execute(r1)
            return
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f28434a
            boolean r0 = r0.isShutdown()
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f28434a
            boolean r0 = r0.isTerminated()
            return r0
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final java.util.concurrent.RunnableFuture newTaskFor(java.lang.Runnable r1, java.lang.Object r2) {
            r0 = this;
            Zf.w r0 = new Zf.w
            java.util.concurrent.Callable r1 = java.util.concurrent.Executors.callable(r1, r2)
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final java.util.concurrent.RunnableFuture newTaskFor(java.util.concurrent.Callable r1) {
            r0 = this;
            Zf.w r0 = new Zf.w
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f28434a
            r0.shutdown()
            return
    }

    @Override // java.util.concurrent.ExecutorService
    public final java.util.List<java.lang.Runnable> shutdownNow() {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f28434a
            java.util.List r0 = r0.shutdownNow()
            return r0
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, Zf.r
    public final Zf.q submit(java.util.concurrent.Callable r1) {
            r0 = this;
            java.util.concurrent.Future r0 = super.submit(r1)
            Zf.q r0 = (Zf.q) r0
            return r0
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final java.util.concurrent.Future submit(java.lang.Runnable r1) {
            r0 = this;
            java.util.concurrent.Future r0 = super.submit(r1)
            Zf.q r0 = (Zf.q) r0
            return r0
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final java.util.concurrent.Future submit(java.lang.Runnable r1, java.lang.Object r2) {
            r0 = this;
            java.util.concurrent.Future r0 = super.submit(r1, r2)
            Zf.q r0 = (Zf.q) r0
            return r0
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final java.util.concurrent.Future submit(java.util.concurrent.Callable r1) {
            r0 = this;
            java.util.concurrent.Future r0 = super.submit(r1)
            Zf.q r0 = (Zf.q) r0
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = super.toString()
            java.util.concurrent.ExecutorService r3 = r3.f28434a
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r1 = 2
            int r1 = A.c.c(r1, r0)
            int r2 = r3.length()
            int r2 = r2 + r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = "["
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = "]"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
