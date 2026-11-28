package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4793n0 implements com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.C4797o0 f54145b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f54146a;

    static {
            com.google.android.gms.internal.play_billing.o0 r0 = new com.google.android.gms.internal.play_billing.o0
            java.lang.Class<com.google.android.gms.internal.play_billing.n0> r1 = com.google.android.gms.internal.play_billing.C4793n0.class
            r0.<init>(r1)
            com.google.android.gms.internal.play_billing.C4793n0.f54145b = r0
            return
    }

    public C4793n0(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f54146a = r1
            return
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() {
            r0 = this;
            java.lang.Object r0 = r0.f54146a
            return r0
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long r1, java.util.concurrent.TimeUnit r3) throws java.util.concurrent.ExecutionException {
            r0 = this;
            r3.getClass()
            java.lang.Object r0 = r0.f54146a
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0
    public final void p(java.lang.Runnable r7, java.util.concurrent.Executor r8) {
            r6 = this;
            if (r8 == 0) goto L28
            r8.execute(r7)     // Catch: java.lang.Exception -> L6
            return
        L6:
            r0 = move-exception
            r5 = r0
            com.google.android.gms.internal.play_billing.o0 r6 = com.google.android.gms.internal.play_billing.C4793n0.f54145b
            java.util.logging.Logger r0 = r6.a()
            java.util.logging.Level r1 = java.util.logging.Level.SEVERE
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = java.lang.String.valueOf(r8)
            java.lang.String r8 = "RuntimeException while executing runnable "
            java.lang.String r2 = " with executor "
            java.lang.String r4 = J4.C1480w1.d(r8, r6, r2, r7)
            java.lang.String r2 = "com.google.common.util.concurrent.ImmediateFuture"
            java.lang.String r3 = "addListener"
            r0.logp(r1, r2, r3, r4, r5)
            return
        L28:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r7 = "Executor was null."
            r6.<init>(r7)
            throw r6
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = super.toString()
            java.lang.Object r3 = r3.f54146a
            java.lang.String r3 = r3.toString()
            java.lang.String r1 = "[status=SUCCESS, result=["
            java.lang.String r2 = "]]"
            java.lang.String r3 = I3.C1283d.d(r0, r1, r3, r2)
            return r3
    }
}
