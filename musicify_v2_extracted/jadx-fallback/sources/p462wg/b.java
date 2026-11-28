package p462wg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f82331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f82332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ve.k<?> f82333c;

    public b(java.util.concurrent.ExecutorService r2) {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f82332b = r0
            r0 = 0
            Ve.F r0 = Ve.n.e(r0)
            r1.f82333c = r0
            r1.f82331a = r2
            return
    }

    public final Ve.k<java.lang.Void> a(java.lang.Runnable r5) {
            r4 = this;
            java.lang.Object r0 = r4.f82332b
            monitor-enter(r0)
            Ve.k<?> r1 = r4.f82333c     // Catch: java.lang.Throwable -> L14
            java.util.concurrent.ExecutorService r2 = r4.f82331a     // Catch: java.lang.Throwable -> L14
            I3.z r3 = new I3.z     // Catch: java.lang.Throwable -> L14
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L14
            Ve.k r5 = r1.i(r2, r3)     // Catch: java.lang.Throwable -> L14
            r4.f82333c = r5     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return r5
        L14:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r4
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f82331a
            r0.execute(r1)
            return
    }
}
