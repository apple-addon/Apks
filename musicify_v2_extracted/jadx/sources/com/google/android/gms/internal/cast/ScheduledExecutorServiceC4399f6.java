package com.google.android.gms.internal.cast;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ScheduledExecutorServiceC4399f6 extends C4375c6 implements ScheduledExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f53134b;

    public ScheduledExecutorServiceC4399f6(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f53134b = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        RunnableFutureC4415h6 runnableFutureC4415h6 = new RunnableFutureC4415h6(Executors.callable(runnable, null));
        return new ScheduledFutureC4383d6(runnableFutureC4415h6, this.f53134b.schedule(runnableFutureC4415h6, j10, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        RunnableC4391e6 runnableC4391e6 = new RunnableC4391e6(runnable);
        return new ScheduledFutureC4383d6(runnableC4391e6, this.f53134b.scheduleAtFixedRate(runnableC4391e6, j10, j11, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        RunnableC4391e6 runnableC4391e6 = new RunnableC4391e6(runnable);
        return new ScheduledFutureC4383d6(runnableC4391e6, this.f53134b.scheduleWithFixedDelay(runnableC4391e6, j10, j11, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j10, TimeUnit timeUnit) {
        RunnableFutureC4415h6 runnableFutureC4415h6 = new RunnableFutureC4415h6(callable);
        return new ScheduledFutureC4383d6(runnableFutureC4415h6, this.f53134b.schedule(runnableFutureC4415h6, j10, timeUnit));
    }
}
