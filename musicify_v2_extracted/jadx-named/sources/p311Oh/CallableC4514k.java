package p311Oh;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Oh.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC4514k extends AbstractC4504a implements Callable<Void> {
    private static final long serialVersionUID = 1811839108042568751L;

    @Override // java.util.concurrent.Callable
    public final Void call() throws Exception {
        FutureTask<Void> futureTask = AbstractC4504a.f15255d;
        this.f15259c = Thread.currentThread();
        try {
            try {
                this.f15257a.run();
                return null;
            } finally {
                lazySet(futureTask);
                this.f15259c = null;
            }
        } catch (Throwable th2) {
            C7220a.m9702a(th2);
            throw th2;
        }
    }
}
