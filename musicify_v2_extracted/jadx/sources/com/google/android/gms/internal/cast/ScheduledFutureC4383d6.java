package com.google.android.gms.internal.cast;

import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.d6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ScheduledFutureC4383d6 extends AbstractC4362b1 implements ScheduledFuture, Zf.q, Future {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K5 f53114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledFuture f53115c;

    public ScheduledFutureC4383d6(K5 k10, ScheduledFuture scheduledFuture) {
        super(0);
        this.f53114b = k10;
        this.f53115c = scheduledFuture;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        boolean zCancel = this.f53114b.cancel(z10);
        if (zCancel) {
            this.f53115c.cancel(z10);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.f53115c.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.f53114b.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f53115c.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f53114b.f52996b instanceof F5;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f53114b.isDone();
    }

    @Override // Zf.q
    public final void o(Runnable runnable, Executor executor) {
        this.f53114b.o(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f53114b.get(j10, timeUnit);
    }
}
