package p533Zf;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: Zf.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC8299s implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Executor f28839a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC8289i.a f28840b;

    public ExecutorC8299s(Executor executor, AbstractC8289i.a aVar) {
        this.f28839a = executor;
        this.f28840b = aVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.f28839a.execute(runnable);
        } catch (RejectedExecutionException e10) {
            this.f28840b.m10834m(e10);
        }
    }
}
