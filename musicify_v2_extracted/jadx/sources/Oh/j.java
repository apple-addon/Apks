package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends a implements Runnable {
    private static final long serialVersionUID = 1811839108042568751L;

    @Override // java.lang.Runnable
    public final void run() {
        this.f15070c = Thread.currentThread();
        try {
            this.f15068a.run();
            this.f15070c = null;
        } catch (Throwable th2) {
            dispose();
            this.f15070c = null;
            Vh.a.a(th2);
            throw th2;
        }
    }
}
