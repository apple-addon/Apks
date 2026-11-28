package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class V5 extends java.util.concurrent.AbstractExecutorService implements com.google.android.gms.internal.cast.InterfaceExecutorServiceC4367b6 {
    @Override // java.util.concurrent.AbstractExecutorService
    public final java.util.concurrent.RunnableFuture newTaskFor(java.lang.Runnable r1, java.lang.Object r2) {
            r0 = this;
            com.google.android.gms.internal.cast.h6 r0 = new com.google.android.gms.internal.cast.h6
            java.util.concurrent.Callable r1 = java.util.concurrent.Executors.callable(r1, r2)
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final java.util.concurrent.RunnableFuture newTaskFor(java.util.concurrent.Callable r1) {
            r0 = this;
            com.google.android.gms.internal.cast.h6 r0 = new com.google.android.gms.internal.cast.h6
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* synthetic */ java.util.concurrent.Future submit(java.lang.Runnable r1) {
            r0 = this;
            java.util.concurrent.Future r0 = super.submit(r1)
            Zf.q r0 = (Zf.q) r0
            return r0
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* synthetic */ java.util.concurrent.Future submit(java.lang.Runnable r1, java.lang.Object r2) {
            r0 = this;
            java.util.concurrent.Future r0 = super.submit(r1, r2)
            Zf.q r0 = (Zf.q) r0
            return r0
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* synthetic */ java.util.concurrent.Future submit(java.util.concurrent.Callable r1) {
            r0 = this;
            java.util.concurrent.Future r0 = super.submit(r1)
            Zf.q r0 = (Zf.q) r0
            return r0
    }
}
