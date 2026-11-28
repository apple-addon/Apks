package Nj;

/* JADX INFO: renamed from: Nj.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1706j0 extends Nj.AbstractC1704i0 implements Nj.P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.Executor f13634b;

    public C1706j0(java.util.concurrent.Executor r2) {
            r1 = this;
            r1.<init>()
            r1.f13634b = r2
            java.lang.reflect.Method r1 = Uj.C2502a.f22919a
            boolean r1 = r2 instanceof java.util.concurrent.ScheduledThreadPoolExecutor     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto Le
            java.util.concurrent.ScheduledThreadPoolExecutor r2 = (java.util.concurrent.ScheduledThreadPoolExecutor) r2     // Catch: java.lang.Throwable -> L20
            goto Lf
        Le:
            r2 = 0
        Lf:
            if (r2 != 0) goto L12
            goto L20
        L12:
            java.lang.reflect.Method r1 = Uj.C2502a.f22919a     // Catch: java.lang.Throwable -> L20
            if (r1 != 0) goto L17
            goto L20
        L17:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L20
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L20
            r1.invoke(r2, r0)     // Catch: java.lang.Throwable -> L20
        L20:
            return
    }

    @Override // Nj.C
    public final void c0(p108ei.e r2, java.lang.Runnable r3) {
            r1 = this;
            java.util.concurrent.Executor r1 = r1.f13634b     // Catch: java.util.concurrent.RejectedExecutionException -> L6
            r1.execute(r3)     // Catch: java.util.concurrent.RejectedExecutionException -> L6
            return
        L6:
            r1 = move-exception
            java.lang.String r0 = "The task was rejected"
            java.util.concurrent.CancellationException r1 = L0.a.c(r0, r1)
            Nj.C1727u0.e(r2, r1)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            r1.c0(r2, r3)
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r1 = this;
            java.util.concurrent.Executor r1 = r1.f13634b
            boolean r0 = r1 instanceof java.util.concurrent.ExecutorService
            if (r0 == 0) goto L9
            java.util.concurrent.ExecutorService r1 = (java.util.concurrent.ExecutorService) r1
            goto La
        L9:
            r1 = 0
        La:
            if (r1 == 0) goto Lf
            r1.shutdown()
        Lf:
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Nj.C1706j0
            if (r0 == 0) goto Le
            Nj.j0 r2 = (Nj.C1706j0) r2
            java.util.concurrent.Executor r2 = r2.f13634b
            java.util.concurrent.Executor r1 = r1.f13634b
            if (r2 != r1) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    @Override // Nj.P
    public final Nj.InterfaceC1688a0 h(long r3, java.lang.Runnable r5, p108ei.e r6) {
            r2 = this;
            java.util.concurrent.Executor r2 = r2.f13634b
            boolean r0 = r2 instanceof java.util.concurrent.ScheduledExecutorService
            r1 = 0
            if (r0 == 0) goto La
            java.util.concurrent.ScheduledExecutorService r2 = (java.util.concurrent.ScheduledExecutorService) r2
            goto Lb
        La:
            r2 = r1
        Lb:
            if (r2 == 0) goto L1e
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.util.concurrent.RejectedExecutionException -> L14
            java.util.concurrent.ScheduledFuture r1 = r2.schedule(r5, r3, r0)     // Catch: java.util.concurrent.RejectedExecutionException -> L14
            goto L1e
        L14:
            r2 = move-exception
            java.lang.String r0 = "The task was rejected"
            java.util.concurrent.CancellationException r2 = L0.a.c(r0, r2)
            Nj.C1727u0.e(r6, r2)
        L1e:
            if (r1 == 0) goto L26
            Nj.Z r2 = new Nj.Z
            r2.<init>(r1)
            return r2
        L26:
            Nj.L r2 = Nj.L.f13571j
            Nj.a0 r2 = r2.h(r3, r5, r6)
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.util.concurrent.Executor r0 = r0.f13634b
            int r0 = java.lang.System.identityHashCode(r0)
            return r0
    }

    @Override // Nj.P
    public final void n(long r4, Nj.C1709l r6) {
            r3 = this;
            java.util.concurrent.Executor r0 = r3.f13634b
            boolean r1 = r0 instanceof java.util.concurrent.ScheduledExecutorService
            r2 = 0
            if (r1 == 0) goto La
            java.util.concurrent.ScheduledExecutorService r0 = (java.util.concurrent.ScheduledExecutorService) r0
            goto Lb
        La:
            r0 = r2
        Lb:
            if (r0 == 0) goto L25
            Nj.I0 r1 = new Nj.I0
            r1.<init>(r3, r6)
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.util.concurrent.RejectedExecutionException -> L19
            java.util.concurrent.ScheduledFuture r2 = r0.schedule(r1, r4, r3)     // Catch: java.util.concurrent.RejectedExecutionException -> L19
            goto L25
        L19:
            r3 = move-exception
            java.lang.String r0 = "The task was rejected"
            java.util.concurrent.CancellationException r3 = L0.a.c(r0, r3)
            ei.e r0 = r6.f13641e
            Nj.C1727u0.e(r0, r3)
        L25:
            if (r2 == 0) goto L30
            Nj.h r3 = new Nj.h
            r3.<init>(r2)
            r6.v(r3)
            return
        L30:
            Nj.L r3 = Nj.L.f13571j
            r3.n(r4, r6)
            return
    }

    @Override // Nj.C
    public final java.lang.String toString() {
            r0 = this;
            java.util.concurrent.Executor r0 = r0.f13634b
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // Nj.AbstractC1704i0
    public final java.util.concurrent.Executor z0() {
            r0 = this;
            java.util.concurrent.Executor r0 = r0.f13634b
            return r0
    }
}
