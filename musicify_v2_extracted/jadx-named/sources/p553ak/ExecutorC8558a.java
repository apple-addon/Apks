package p553ak;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ak.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC8558a implements Executor {

    /* JADX INFO: renamed from: a */
    public static final ExecutorC8558a f29599a = new ExecutorC8558a();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
