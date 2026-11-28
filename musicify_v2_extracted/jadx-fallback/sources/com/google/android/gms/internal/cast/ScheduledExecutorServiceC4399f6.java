package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ScheduledExecutorServiceC4399f6 extends com.google.android.gms.internal.cast.C4375c6 implements java.util.concurrent.ScheduledExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ScheduledExecutorService f53134b;

    public ScheduledExecutorServiceC4399f6(java.util.concurrent.ScheduledExecutorService r1) {
            r0 = this;
            r0.<init>(r1)
            r0.f53134b = r1
            return
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final java.util.concurrent.ScheduledFuture schedule(java.lang.Runnable r3, long r4, java.util.concurrent.TimeUnit r6) {
            r2 = this;
            com.google.android.gms.internal.cast.h6 r0 = new com.google.android.gms.internal.cast.h6
            r1 = 0
            java.util.concurrent.Callable r3 = java.util.concurrent.Executors.callable(r3, r1)
            r0.<init>(r3)
            java.util.concurrent.ScheduledExecutorService r2 = r2.f53134b
            java.util.concurrent.ScheduledFuture r2 = r2.schedule(r0, r4, r6)
            com.google.android.gms.internal.cast.d6 r3 = new com.google.android.gms.internal.cast.d6
            r3.<init>(r0, r2)
            return r3
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ java.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable r2, long r3, java.util.concurrent.TimeUnit r5) {
            r1 = this;
            com.google.android.gms.internal.cast.h6 r0 = new com.google.android.gms.internal.cast.h6
            r0.<init>(r2)
            java.util.concurrent.ScheduledExecutorService r1 = r1.f53134b
            java.util.concurrent.ScheduledFuture r1 = r1.schedule(r0, r3, r5)
            com.google.android.gms.internal.cast.d6 r2 = new com.google.android.gms.internal.cast.d6
            r2.<init>(r0, r1)
            return r2
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ java.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable r2, long r3, long r5, java.util.concurrent.TimeUnit r7) {
            r1 = this;
            r0 = r2
            com.google.android.gms.internal.cast.e6 r2 = new com.google.android.gms.internal.cast.e6
            r2.<init>(r0)
            java.util.concurrent.ScheduledExecutorService r1 = r1.f53134b
            java.util.concurrent.ScheduledFuture r1 = r1.scheduleAtFixedRate(r2, r3, r5, r7)
            com.google.android.gms.internal.cast.d6 r3 = new com.google.android.gms.internal.cast.d6
            r3.<init>(r2, r1)
            return r3
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ java.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable r2, long r3, long r5, java.util.concurrent.TimeUnit r7) {
            r1 = this;
            r0 = r2
            com.google.android.gms.internal.cast.e6 r2 = new com.google.android.gms.internal.cast.e6
            r2.<init>(r0)
            java.util.concurrent.ScheduledExecutorService r1 = r1.f53134b
            java.util.concurrent.ScheduledFuture r1 = r1.scheduleWithFixedDelay(r2, r3, r5, r7)
            com.google.android.gms.internal.cast.d6 r3 = new com.google.android.gms.internal.cast.d6
            r3.<init>(r2, r1)
            return r3
    }
}
