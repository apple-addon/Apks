package p443vg;

/* JADX INFO: renamed from: vg.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractRunnableC6349d implements java.lang.Runnable {
    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            r0 = 10
            android.os.Process.setThreadPriority(r0)
            r1.a()
            return
    }
}
