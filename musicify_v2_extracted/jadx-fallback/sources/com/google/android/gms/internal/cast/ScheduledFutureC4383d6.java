package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.d6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ScheduledFutureC4383d6 extends com.google.android.gms.internal.cast.AbstractC4362b1 implements java.util.concurrent.ScheduledFuture, Zf.q, java.util.concurrent.Future {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.K5 f53114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.ScheduledFuture f53115c;

    public ScheduledFutureC4383d6(com.google.android.gms.internal.cast.K5 r2, java.util.concurrent.ScheduledFuture r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.f53114b = r2
            r1.f53115c = r3
            return
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r2) {
            r1 = this;
            com.google.android.gms.internal.cast.K5 r0 = r1.f53114b
            boolean r0 = r0.cancel(r2)
            if (r0 == 0) goto Ld
            java.util.concurrent.ScheduledFuture r1 = r1.f53115c
            r1.cancel(r2)
        Ld:
            return r0
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(java.util.concurrent.Delayed r1) {
            r0 = this;
            java.util.concurrent.ScheduledFuture r0 = r0.f53115c
            java.util.concurrent.Delayed r1 = (java.util.concurrent.Delayed) r1
            int r0 = r0.compareTo(r1)
            return r0
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
            r0 = this;
            com.google.android.gms.internal.cast.K5 r0 = r0.f53114b
            java.lang.Object r0 = r0.get()
            return r0
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long r1, java.util.concurrent.TimeUnit r3) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
            r0 = this;
            com.google.android.gms.internal.cast.K5 r0 = r0.f53114b
            java.lang.Object r0 = r0.get(r1, r3)
            return r0
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(java.util.concurrent.TimeUnit r1) {
            r0 = this;
            java.util.concurrent.ScheduledFuture r0 = r0.f53115c
            long r0 = r0.getDelay(r1)
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
            r0 = this;
            com.google.android.gms.internal.cast.K5 r0 = r0.f53114b
            java.lang.Object r0 = r0.f52996b
            boolean r0 = r0 instanceof com.google.android.gms.internal.cast.F5
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
            r0 = this;
            com.google.android.gms.internal.cast.K5 r0 = r0.f53114b
            boolean r0 = r0.isDone()
            return r0
    }

    @Override // Zf.q
    public final void o(java.lang.Runnable r1, java.util.concurrent.Executor r2) {
            r0 = this;
            com.google.android.gms.internal.cast.K5 r0 = r0.f53114b
            r0.o(r1, r2)
            return
    }
}
