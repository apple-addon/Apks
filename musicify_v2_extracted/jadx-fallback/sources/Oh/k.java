package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends Oh.a implements java.util.concurrent.Callable<java.lang.Void> {
    private static final long serialVersionUID = 1811839108042568751L;

    @Override // java.util.concurrent.Callable
    public final java.lang.Void call() throws java.lang.Exception {
            r3 = this;
            java.util.concurrent.FutureTask<java.lang.Void> r0 = Oh.a.f15066d
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r3.f15070c = r1
            r1 = 0
            java.lang.Runnable r2 = r3.f15068a     // Catch: java.lang.Throwable -> L14
            r2.run()     // Catch: java.lang.Throwable -> L14
            r3.lazySet(r0)     // Catch: java.lang.Throwable -> L1b
            r3.f15070c = r1     // Catch: java.lang.Throwable -> L1b
            return r1
        L14:
            r2 = move-exception
            r3.lazySet(r0)     // Catch: java.lang.Throwable -> L1b
            r3.f15070c = r1     // Catch: java.lang.Throwable -> L1b
            throw r2     // Catch: java.lang.Throwable -> L1b
        L1b:
            r3 = move-exception
            Vh.a.a(r3)
            throw r3
    }
}
