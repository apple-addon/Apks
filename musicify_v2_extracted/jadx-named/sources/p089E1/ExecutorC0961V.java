package p089E1;

import android.view.Choreographer;
import java.util.concurrent.Executor;
import p047C3.C0519d0;
import p196J4.C2554D;

/* JADX INFO: renamed from: E1.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC0961V implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3103a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3104b;

    public /* synthetic */ ExecutorC0961V(Object obj, int i10) {
        this.f3103a = i10;
        this.f3104b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        switch (this.f3103a) {
            case 0:
                ((Choreographer) this.f3104b).postFrameCallback(new Choreographer.FrameCallback() { // from class: E1.W
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j10) {
                        runnable.run();
                    }
                });
                break;
            default:
                C0519d0.m974S(((C2554D) this.f3104b).f8116h, runnable);
                break;
        }
    }
}
