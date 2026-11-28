package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oe.a f24178a;

    public E() {
            r2 = this;
            r2.<init>()
            Oe.a r0 = new Oe.a
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            android.os.Looper.getMainLooper()
            r2.f24178a = r0
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            Oe.a r0 = r0.f24178a
            r0.post(r1)
            return
    }
}
