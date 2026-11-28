package p884te;

import android.os.Looper;
import java.util.concurrent.Executor;
import p185Ie.HandlerC2392k;

/* JADX INFO: renamed from: te.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC23326a implements Executor {

    /* JADX INFO: renamed from: a */
    public final HandlerC2392k f77992a;

    public ExecutorC23326a(Looper looper) {
        this.f77992a = new HandlerC2392k(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f77992a.post(runnable);
    }
}
