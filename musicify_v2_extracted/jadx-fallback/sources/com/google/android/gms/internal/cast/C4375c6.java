package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.c6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4375c6 extends com.google.android.gms.internal.cast.V5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f53094a;

    public C4375c6(java.util.concurrent.ExecutorService r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f53094a = r1
            return
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long r1, java.util.concurrent.TimeUnit r3) throws java.lang.InterruptedException {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f53094a
            boolean r0 = r0.awaitTermination(r1, r3)
            return r0
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f53094a
            r0.execute(r1)
            return
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f53094a
            boolean r0 = r0.isShutdown()
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f53094a
            boolean r0 = r0.isTerminated()
            return r0
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f53094a
            r0.shutdown()
            return
    }

    @Override // java.util.concurrent.ExecutorService
    public final java.util.List shutdownNow() {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f53094a
            java.util.List r0 = r0.shutdownNow()
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = super.toString()
            java.util.concurrent.ExecutorService r4 = r4.f53094a
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            int r2 = r4.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r1 = r1 + 1
            int r1 = r1 + r2
            int r1 = r1 + 1
            r3.<init>(r1)
            java.lang.String r1 = "["
            java.lang.String r2 = "]"
            java.lang.String r4 = I3.C1283d.e(r3, r0, r1, r4, r2)
            return r4
    }
}
