package E1;

import C3.d0;
import android.view.Choreographer;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3100b;

    public /* synthetic */ V(Object obj, int i10) {
        this.f3099a = i10;
        this.f3100b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        switch (this.f3099a) {
            case 0:
                ((Choreographer) this.f3100b).postFrameCallback(new Choreographer.FrameCallback() { // from class: E1.W
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j10) {
                        runnable.run();
                    }
                });
                break;
            default:
                d0.S(((J4.D) this.f3100b).f8025h, runnable);
                break;
        }
    }
}
