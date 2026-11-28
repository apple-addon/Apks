package p196J4;

import java.util.concurrent.Executor;
import p047C3.C0519d0;

/* JADX INFO: renamed from: J4.y2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC2815y2 implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2572G2 f9242a;

    public /* synthetic */ ExecutorC2815y2(C2572G2 c2572g2) {
        this.f9242a = c2572g2;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        C0519d0.m974S(this.f9242a.f8179l, runnable);
    }
}
