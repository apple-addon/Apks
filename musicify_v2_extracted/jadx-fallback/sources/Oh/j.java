package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends Oh.a implements java.lang.Runnable {
    private static final long serialVersionUID = 1811839108042568751L;

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r2.f15070c = r0
            r0 = 0
            java.lang.Runnable r1 = r2.f15068a     // Catch: java.lang.Throwable -> Lf
            r1.run()     // Catch: java.lang.Throwable -> Lf
            r2.f15070c = r0     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r1 = move-exception
            r2.dispose()
            r2.f15070c = r0
            Vh.a.a(r1)
            throw r1
    }
}
