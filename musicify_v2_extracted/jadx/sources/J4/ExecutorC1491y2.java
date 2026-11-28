package J4;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: J4.y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC1491y2 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G2 f9131a;

    public /* synthetic */ ExecutorC1491y2(G2 g10) {
        this.f9131a = g10;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        C3.d0.S(this.f9131a.l, runnable);
    }
}
