package p452Ve;

import android.os.Looper;
import java.util.concurrent.Executor;
import p308Oe.HandlerC4492a;

/* JADX INFO: renamed from: Ve.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC7189E implements Executor {

    /* JADX INFO: renamed from: a */
    public final HandlerC4492a f24497a;

    public ExecutorC7189E() {
        HandlerC4492a handlerC4492a = new HandlerC4492a(Looper.getMainLooper());
        Looper.getMainLooper();
        this.f24497a = handlerC4492a;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f24497a.post(runnable);
    }
}
