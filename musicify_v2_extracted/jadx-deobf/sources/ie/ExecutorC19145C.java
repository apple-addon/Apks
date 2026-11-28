package ie;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ie.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ExecutorC19145C implements Executor {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ ExecutorC19145C f61354a = new ExecutorC19145C();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
