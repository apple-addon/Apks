package Oh;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends AtomicReference<Future<?>> implements Ah.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FutureTask<Void> f15066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FutureTask<Void> f15067e;
    private static final long serialVersionUID = 1811839108042568751L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f15068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Thread f15070c;

    static {
        Fh.a.g gVar = Fh.a.f4429b;
        f15066d = new FutureTask<>(gVar, null);
        f15067e = new FutureTask<>(gVar, null);
    }

    public a(Runnable runnable, boolean z10) {
        this.f15068a = runnable;
        this.f15069b = z10;
    }

    public final void a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f15066d) {
                return;
            }
            if (future2 == f15067e) {
                if (this.f15070c == Thread.currentThread()) {
                    future.cancel(false);
                    return;
                } else {
                    future.cancel(this.f15069b);
                    return;
                }
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // Ah.b
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == f15066d || future == (futureTask = f15067e) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        if (this.f15070c == Thread.currentThread()) {
            future.cancel(false);
        } else {
            future.cancel(this.f15069b);
        }
    }

    @Override // Ah.b
    public final boolean e() {
        Future<?> future = get();
        return future == f15066d || future == f15067e;
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Future<?> future = get();
        if (future == f15066d) {
            str = "Finished";
        } else if (future == f15067e) {
            str = "Disposed";
        } else if (this.f15070c != null) {
            str = "Running on " + this.f15070c;
        } else {
            str = "Waiting";
        }
        return getClass().getSimpleName() + "[" + str + "]";
    }
}
