package p835qg;

import com.google.android.exoplayer2.source.RunnableC16424d;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p196J4.RunnableC2567F2;
import p196J4.RunnableC2571G1;
import p359R2.RunnableC4945e;

/* JADX INFO: renamed from: qg.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ScheduledExecutorServiceC22820i implements ScheduledExecutorService {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f76072a;

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f76073b;

    public ScheduledExecutorServiceC22820i(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.f76072a = executorService;
        this.f76073b = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.f76072a.awaitTermination(j10, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f76072a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f76072a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f76072a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f76072a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f76072a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> schedule(final Runnable runnable, final long j10, final TimeUnit timeUnit) {
        return new ScheduledFutureC22821j(new ScheduledFutureC22821j.b() { // from class: qg.b
            @Override // p835qg.ScheduledFutureC22821j.b
            /* JADX INFO: renamed from: a */
            public final ScheduledFuture mo29130a(ScheduledFutureC22821j.a aVar) {
                ScheduledExecutorServiceC22820i scheduledExecutorServiceC22820i = this.f76046a;
                return scheduledExecutorServiceC22820i.f76073b.schedule(new RunnableC4945e(scheduledExecutorServiceC22820i, runnable, aVar, 1), j10, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleAtFixedRate(final Runnable runnable, final long j10, final long j11, final TimeUnit timeUnit) {
        return new ScheduledFutureC22821j(new ScheduledFutureC22821j.b() { // from class: qg.c
            @Override // p835qg.ScheduledFutureC22821j.b
            /* JADX INFO: renamed from: a */
            public final ScheduledFuture mo29130a(ScheduledFutureC22821j.a aVar) {
                ScheduledExecutorServiceC22820i scheduledExecutorServiceC22820i = this.f76050a;
                return scheduledExecutorServiceC22820i.f76073b.scheduleAtFixedRate(new RunnableC16424d(scheduledExecutorServiceC22820i, runnable, aVar, 1), j10, j11, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleWithFixedDelay(final Runnable runnable, final long j10, final long j11, final TimeUnit timeUnit) {
        return new ScheduledFutureC22821j(new ScheduledFutureC22821j.b() { // from class: qg.d
            @Override // p835qg.ScheduledFutureC22821j.b
            /* JADX INFO: renamed from: a */
            public final ScheduledFuture mo29130a(final ScheduledFutureC22821j.a aVar) {
                final ScheduledExecutorServiceC22820i scheduledExecutorServiceC22820i = this.f76055a;
                final Runnable runnable2 = runnable;
                return scheduledExecutorServiceC22820i.f76073b.scheduleWithFixedDelay(new Runnable() { // from class: qg.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        ScheduledExecutorServiceC22820i scheduledExecutorServiceC22820i2 = scheduledExecutorServiceC22820i;
                        scheduledExecutorServiceC22820i2.f76072a.execute(new RunnableC2567F2(runnable2, 1, aVar));
                    }
                }, j10, j11, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public final List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Callable<T> callable) {
        return this.f76072a.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.f76072a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f76072a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final <V> ScheduledFuture<V> schedule(final Callable<V> callable, final long j10, final TimeUnit timeUnit) {
        return new ScheduledFutureC22821j(new ScheduledFutureC22821j.b() { // from class: qg.e
            @Override // p835qg.ScheduledFutureC22821j.b
            /* JADX INFO: renamed from: a */
            public final ScheduledFuture mo29130a(final ScheduledFutureC22821j.a aVar) {
                final ScheduledExecutorServiceC22820i scheduledExecutorServiceC22820i = this.f76060a;
                final Callable callable2 = callable;
                return scheduledExecutorServiceC22820i.f76073b.schedule(new Callable() { // from class: qg.f
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ScheduledExecutorServiceC22820i scheduledExecutorServiceC22820i2 = scheduledExecutorServiceC22820i;
                        return scheduledExecutorServiceC22820i2.f76072a.submit(new RunnableC2571G1(callable2, 1, aVar));
                    }
                }, j10, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Runnable runnable, T t9) {
        return this.f76072a.submit(runnable, t9);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future<?> submit(Runnable runnable) {
        return this.f76072a.submit(runnable);
    }
}
