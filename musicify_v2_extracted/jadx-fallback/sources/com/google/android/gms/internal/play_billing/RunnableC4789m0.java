package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC4789m0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0 f54131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p377s6.L f54132b;

    public RunnableC4789m0(com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0 r1, p377s6.L r2) {
            r0 = this;
            r0.<init>()
            r0.f54131a = r1
            r0.f54132b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            com.google.android.gms.internal.play_billing.p0 r0 = r4.f54131a
            boolean r1 = r0 instanceof com.google.android.gms.internal.play_billing.AbstractC4816t0
            s6.L r4 = r4.f54132b
            if (r1 == 0) goto L16
            r1 = r0
            com.google.android.gms.internal.play_billing.t0 r1 = (com.google.android.gms.internal.play_billing.AbstractC4816t0) r1
            java.lang.Throwable r1 = r1.a()
            if (r1 != 0) goto L12
            goto L16
        L12:
            r4.a(r1)
            return
        L16:
            boolean r1 = r0.isDone()     // Catch: java.lang.Throwable -> L2b java.util.concurrent.ExecutionException -> L2d
            if (r1 == 0) goto L67
            r1 = 0
        L1d:
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L59 java.lang.InterruptedException -> L65
            if (r1 == 0) goto L2f
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2b java.util.concurrent.ExecutionException -> L2d
            r1.interrupt()     // Catch: java.lang.Throwable -> L2b java.util.concurrent.ExecutionException -> L2d
            goto L2f
        L2b:
            r0 = move-exception
            goto L77
        L2d:
            r0 = move-exception
            goto L7b
        L2f:
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
            if (r1 <= 0) goto L53
            int r0 = r0.intValue()
            com.android.billingclient.api.h r1 = r4.f75258c
            r1.getClass()
            java.lang.String r2 = "Billing override value was set by a license tester."
            com.android.billingclient.api.d r0 = com.android.billingclient.api.i.a(r0, r2)
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzaO
            int r3 = r4.f75259d
            r1.P(r3, r0, r2)
            w2.a r4 = r4.f75256a
            r4.accept(r0)
            goto L58
        L53:
            java.lang.Runnable r4 = r4.f75257b
            r4.run()
        L58:
            return
        L59:
            r0 = move-exception
            if (r1 != 0) goto L5d
            goto L64
        L5d:
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2b java.util.concurrent.ExecutionException -> L2d
            r1.interrupt()     // Catch: java.lang.Throwable -> L2b java.util.concurrent.ExecutionException -> L2d
        L64:
            throw r0     // Catch: java.lang.Throwable -> L2b java.util.concurrent.ExecutionException -> L2d
        L65:
            r1 = 1
            goto L1d
        L67:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2b java.util.concurrent.ExecutionException -> L2d
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L2b java.util.concurrent.ExecutionException -> L2d
            java.lang.String r2 = "Future was expected to be done: %s"
            java.lang.String r0 = com.google.android.gms.internal.play_billing.C4819u.a(r2, r0)     // Catch: java.lang.Throwable -> L2b java.util.concurrent.ExecutionException -> L2d
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L2b java.util.concurrent.ExecutionException -> L2d
            throw r1     // Catch: java.lang.Throwable -> L2b java.util.concurrent.ExecutionException -> L2d
        L77:
            r4.a(r0)
            return
        L7b:
            java.lang.Throwable r0 = r0.getCause()
            r4.a(r0)
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            G1.a r0 = new G1.a
            java.lang.Class<com.google.android.gms.internal.play_billing.m0> r1 = com.google.android.gms.internal.play_billing.RunnableC4789m0.class
            java.lang.String r1 = r1.getSimpleName()
            r0.<init>(r1)
            O.A0 r1 = new O.A0
            r1.<init>()
            java.lang.Object r2 = r0.f4535d
            O.A0 r2 = (O.A0) r2
            r2.f13693b = r1
            r0.f4535d = r1
            s6.L r3 = r3.f54132b
            r1.f13692a = r3
            java.lang.String r3 = r0.toString()
            return r3
    }
}
