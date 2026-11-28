package Oh;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends a implements Callable<Void> {
    private static final long serialVersionUID = 1811839108042568751L;

    @Override // java.util.concurrent.Callable
    public final Void call() throws Exception {
        FutureTask<Void> futureTask = a.f15066d;
        this.f15070c = Thread.currentThread();
        try {
            try {
                this.f15068a.run();
                return null;
            } finally {
                lazySet(futureTask);
                this.f15070c = null;
            }
        } catch (Throwable th2) {
            Vh.a.a(th2);
            throw th2;
        }
    }
}
