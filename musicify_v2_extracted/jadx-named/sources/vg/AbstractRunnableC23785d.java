package vg;

import android.os.Process;

/* JADX INFO: renamed from: vg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractRunnableC23785d implements Runnable {
    /* JADX INFO: renamed from: a */
    public abstract void mo30128a();

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        mo30128a();
    }
}
