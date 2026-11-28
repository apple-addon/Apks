package p371Re;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Re.Y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC5234Y1 implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5155I1 f17910a;

    public ExecutorC5234Y1(C5155I1 c5155i1) {
        this.f17910a = c5155i1;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f17910a.mo7590k().m7526r(runnable);
    }
}
