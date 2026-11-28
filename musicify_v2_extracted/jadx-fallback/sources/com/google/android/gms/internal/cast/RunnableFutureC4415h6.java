package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.h6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableFutureC4415h6 extends com.google.android.gms.internal.cast.W5 implements java.util.concurrent.RunnableFuture {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile com.google.android.gms.internal.cast.C4407g6 f53149j;

    public RunnableFutureC4415h6(java.util.concurrent.Callable r2) {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.cast.g6 r0 = new com.google.android.gms.internal.cast.g6
            r0.<init>(r1, r2)
            r1.f53149j = r0
            return
    }

    @Override // com.google.android.gms.internal.cast.K5
    public final void n() {
            r6 = this;
            java.lang.Object r0 = r6.f52996b
            boolean r1 = r0 instanceof com.google.android.gms.internal.cast.F5
            if (r1 == 0) goto L52
            com.google.android.gms.internal.cast.F5 r0 = (com.google.android.gms.internal.cast.F5) r0
            boolean r0 = r0.f52904a
            if (r0 == 0) goto L52
            com.google.android.gms.internal.cast.g6 r0 = r6.f53149j
            if (r0 == 0) goto L52
            com.google.android.gms.internal.cast.Y5 r1 = com.google.android.gms.internal.cast.Z5.f53049b
            com.google.android.gms.internal.cast.Y5 r2 = com.google.android.gms.internal.cast.Z5.f53048a
            java.lang.Object r3 = r0.get()
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            boolean r4 = r3 instanceof java.lang.Thread
            if (r4 == 0) goto L52
            com.google.android.gms.internal.cast.X5 r4 = new com.google.android.gms.internal.cast.X5
            r4.<init>(r0)
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            r4.a(r5)
            boolean r4 = r0.compareAndSet(r3, r4)
            if (r4 == 0) goto L52
            r4 = r3
            java.lang.Thread r4 = (java.lang.Thread) r4     // Catch: java.lang.Throwable -> L42
            r4.interrupt()     // Catch: java.lang.Throwable -> L42
            java.lang.Object r0 = r0.getAndSet(r2)
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            if (r0 != r1) goto L52
            java.util.concurrent.locks.LockSupport.unpark(r4)
            goto L52
        L42:
            r6 = move-exception
            java.lang.Object r0 = r0.getAndSet(r2)
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            if (r0 == r1) goto L4c
            goto L51
        L4c:
            java.lang.Thread r3 = (java.lang.Thread) r3
            java.util.concurrent.locks.LockSupport.unpark(r3)
        L51:
            throw r6
        L52:
            r0 = 0
            r6.f53149j = r0
            return
    }

    @Override // com.google.android.gms.internal.cast.K5
    public final java.lang.String q() {
            r3 = this;
            com.google.android.gms.internal.cast.g6 r0 = r3.f53149j
            if (r0 == 0) goto L1c
            java.lang.String r3 = r0.toString()
            int r0 = r3.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 7
            r1.<init>(r0)
            java.lang.String r0 = "task=["
            java.lang.String r2 = "]"
            java.lang.String r3 = F9.k.c(r1, r0, r3, r2)
            return r3
        L1c:
            java.lang.String r3 = super.q()
            return r3
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
            r1 = this;
            com.google.android.gms.internal.cast.g6 r0 = r1.f53149j
            if (r0 == 0) goto L7
            r0.run()
        L7:
            r0 = 0
            r1.f53149j = r0
            return
    }
}
