package p311Oh;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p126Fh.C1434a;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Oh.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC4508e implements Callable<Void>, InterfaceC0136b {

    /* JADX INFO: renamed from: f */
    public static final FutureTask<Void> f15289f = new FutureTask<>(C1434a.f4449b, null);

    /* JADX INFO: renamed from: a */
    public final Runnable f15290a;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f15293d;

    /* JADX INFO: renamed from: e */
    public Thread f15294e;

    /* JADX INFO: renamed from: c */
    public final AtomicReference<Future<?>> f15292c = new AtomicReference<>();

    /* JADX INFO: renamed from: b */
    public final AtomicReference<Future<?>> f15291b = new AtomicReference<>();

    public CallableC4508e(Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        this.f15290a = runnable;
        this.f15293d = scheduledExecutorService;
    }

    @Override // java.util.concurrent.Callable
    public final Void call() throws Exception {
        this.f15294e = Thread.currentThread();
        try {
            this.f15290a.run();
            this.f15294e = null;
            Future<?> futureSubmit = this.f15293d.submit(this);
            while (true) {
                AtomicReference<Future<?>> atomicReference = this.f15291b;
                Future<?> future = atomicReference.get();
                if (future == f15289f) {
                    futureSubmit.cancel(this.f15294e != Thread.currentThread());
                    return null;
                }
                while (!atomicReference.compareAndSet(future, futureSubmit)) {
                    if (atomicReference.get() != future) {
                    }
                }
                return null;
            }
        } catch (Throwable th2) {
            this.f15294e = null;
            C7220a.m9702a(th2);
            throw th2;
        }
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        AtomicReference<Future<?>> atomicReference = this.f15292c;
        FutureTask<Void> futureTask = f15289f;
        Future<?> andSet = atomicReference.getAndSet(futureTask);
        if (andSet != null && andSet != futureTask) {
            andSet.cancel(this.f15294e != Thread.currentThread());
        }
        Future<?> andSet2 = this.f15291b.getAndSet(futureTask);
        if (andSet2 == null || andSet2 == futureTask) {
            return;
        }
        andSet2.cancel(this.f15294e != Thread.currentThread());
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return this.f15292c.get() == f15289f;
    }
}
