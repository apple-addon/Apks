package p461W3;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p163Hd.C1939b;

/* JADX INFO: renamed from: W3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC7398a implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ExecutorService f25061a;

    public ExecutorC7398a(ExecutorService executorService, C1939b c1939b) {
        this.f25061a = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f25061a.execute(runnable);
    }
}
