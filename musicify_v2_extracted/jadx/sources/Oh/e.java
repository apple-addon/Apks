package Oh;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Callable<Void>, Ah.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FutureTask<Void> f15100f = new FutureTask<>(Fh.a.f4429b, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f15101a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f15104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Thread f15105e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<Future<?>> f15103c = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<Future<?>> f15102b = new AtomicReference<>();

    public e(Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        this.f15101a = runnable;
        this.f15104d = scheduledExecutorService;
    }

    @Override // java.util.concurrent.Callable
    public final Void call() throws Exception {
        this.f15105e = Thread.currentThread();
        try {
            this.f15101a.run();
            this.f15105e = null;
            Future<?> futureSubmit = this.f15104d.submit(this);
            while (true) {
                AtomicReference<Future<?>> atomicReference = this.f15102b;
                Future<?> future = atomicReference.get();
                if (future == f15100f) {
                    futureSubmit.cancel(this.f15105e != Thread.currentThread());
                    return null;
                }
                while (!atomicReference.compareAndSet(future, futureSubmit)) {
                    if (atomicReference.get() != future) {
                    }
                }
                return null;
            }
        } catch (Throwable th2) {
            this.f15105e = null;
            Vh.a.a(th2);
            throw th2;
        }
    }

    @Override // Ah.b
    public final void dispose() {
        AtomicReference<Future<?>> atomicReference = this.f15103c;
        FutureTask<Void> futureTask = f15100f;
        Future<?> andSet = atomicReference.getAndSet(futureTask);
        if (andSet != null && andSet != futureTask) {
            andSet.cancel(this.f15105e != Thread.currentThread());
        }
        Future<?> andSet2 = this.f15102b.getAndSet(futureTask);
        if (andSet2 == null || andSet2 == futureTask) {
            return;
        }
        andSet2.cancel(this.f15105e != Thread.currentThread());
    }

    @Override // Ah.b
    public final boolean e() {
        return this.f15103c.get() == f15100f;
    }
}
