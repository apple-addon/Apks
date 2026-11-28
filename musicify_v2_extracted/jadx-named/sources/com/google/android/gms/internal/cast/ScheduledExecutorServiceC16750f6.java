package com.google.android.gms.internal.cast;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ScheduledExecutorServiceC16750f6 extends C16723c6 implements ScheduledExecutorService {

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f54573b;

    public ScheduledExecutorServiceC16750f6(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f54573b = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        RunnableFutureC16768h6 runnableFutureC16768h6 = new RunnableFutureC16768h6(Executors.callable(runnable, null));
        return new ScheduledFutureC16732d6(runnableFutureC16768h6, this.f54573b.schedule(runnableFutureC16768h6, j10, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        RunnableC16741e6 runnableC16741e6 = new RunnableC16741e6(runnable);
        return new ScheduledFutureC16732d6(runnableC16741e6, this.f54573b.scheduleAtFixedRate(runnableC16741e6, j10, j11, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        RunnableC16741e6 runnableC16741e6 = new RunnableC16741e6(runnable);
        return new ScheduledFutureC16732d6(runnableC16741e6, this.f54573b.scheduleWithFixedDelay(runnableC16741e6, j10, j11, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j10, TimeUnit timeUnit) {
        RunnableFutureC16768h6 runnableFutureC16768h6 = new RunnableFutureC16768h6(callable);
        return new ScheduledFutureC16732d6(runnableFutureC16768h6, this.f54573b.schedule(runnableFutureC16768h6, j10, timeUnit));
    }
}
