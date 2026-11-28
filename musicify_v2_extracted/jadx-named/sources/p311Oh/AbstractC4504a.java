package p311Oh;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p126Fh.C1434a;

/* JADX INFO: renamed from: Oh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4504a extends AtomicReference<Future<?>> implements InterfaceC0136b {

    /* JADX INFO: renamed from: d */
    public static final FutureTask<Void> f15255d;

    /* JADX INFO: renamed from: e */
    public static final FutureTask<Void> f15256e;
    private static final long serialVersionUID = 1811839108042568751L;

    /* JADX INFO: renamed from: a */
    public final Runnable f15257a;

    /* JADX INFO: renamed from: b */
    public final boolean f15258b;

    /* JADX INFO: renamed from: c */
    public Thread f15259c;

    static {
        C1434a.g gVar = C1434a.f4449b;
        f15255d = new FutureTask<>(gVar, null);
        f15256e = new FutureTask<>(gVar, null);
    }

    public AbstractC4504a(Runnable runnable, boolean z10) {
        this.f15257a = runnable;
        this.f15258b = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m6832a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f15255d) {
                return;
            }
            if (future2 == f15256e) {
                if (this.f15259c == Thread.currentThread()) {
                    future.cancel(false);
                    return;
                } else {
                    future.cancel(this.f15258b);
                    return;
                }
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == f15255d || future == (futureTask = f15256e) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        if (this.f15259c == Thread.currentThread()) {
            future.cancel(false);
        } else {
            future.cancel(this.f15258b);
        }
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        Future<?> future = get();
        return future == f15255d || future == f15256e;
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Future<?> future = get();
        if (future == f15255d) {
            str = "Finished";
        } else if (future == f15256e) {
            str = "Disposed";
        } else if (this.f15259c != null) {
            str = "Running on " + this.f15259c;
        } else {
            str = "Waiting";
        }
        return getClass().getSimpleName() + "[" + str + "]";
    }
}
