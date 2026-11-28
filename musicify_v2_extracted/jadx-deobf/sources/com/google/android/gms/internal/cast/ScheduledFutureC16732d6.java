package com.google.android.gms.internal.cast;

import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.d6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ScheduledFutureC16732d6 extends AbstractC16709b1 implements ScheduledFuture, InterfaceFutureC8297q, Future {

    /* JADX INFO: renamed from: b */
    public final AbstractC16577K5 f54553b;

    /* JADX INFO: renamed from: c */
    public final ScheduledFuture f54554c;

    public ScheduledFutureC16732d6(AbstractC16577K5 abstractC16577K5, ScheduledFuture scheduledFuture) {
        super(0);
        this.f54553b = abstractC16577K5;
        this.f54554c = scheduledFuture;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        boolean zCancel = this.f54553b.cancel(z10);
        if (zCancel) {
            this.f54554c.cancel(z10);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.f54554c.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.f54553b.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f54554c.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f54553b.f54432b instanceof C16537F5;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f54553b.isDone();
    }

    @Override // p533Zf.InterfaceFutureC8297q
    /* JADX INFO: renamed from: o */
    public final void mo8594o(Runnable runnable, Executor executor) {
        this.f54553b.mo8594o(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f54553b.get(j10, timeUnit);
    }
}
