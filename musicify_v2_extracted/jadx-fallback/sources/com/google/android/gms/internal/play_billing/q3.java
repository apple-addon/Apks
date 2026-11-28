package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q3 implements com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.ref.WeakReference f54162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.p3 f54163b;

    public q3(com.google.android.gms.internal.play_billing.n3 r2) {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.play_billing.p3 r0 = new com.google.android.gms.internal.play_billing.p3
            r0.<init>(r1)
            r1.f54163b = r0
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.f54162a = r0
            return
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r2) {
            r1 = this;
            java.lang.ref.WeakReference r0 = r1.f54162a
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.play_billing.n3 r0 = (com.google.android.gms.internal.play_billing.n3) r0
            com.google.android.gms.internal.play_billing.p3 r1 = r1.f54163b
            boolean r1 = r1.cancel(r2)
            if (r1 == 0) goto L1d
            if (r0 == 0) goto L1d
            r1 = 0
            r0.f54147a = r1
            r0.f54148b = r1
            com.google.android.gms.internal.play_billing.r3 r2 = r0.f54149c
            r2.g(r1)
            r1 = 1
        L1d:
            return r1
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
            r0 = this;
            com.google.android.gms.internal.play_billing.p3 r0 = r0.f54163b
            java.lang.Object r0 = r0.get()
            return r0
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long r1, java.util.concurrent.TimeUnit r3) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
            r0 = this;
            com.google.android.gms.internal.play_billing.p3 r0 = r0.f54163b
            java.lang.Object r0 = r0.get(r1, r3)
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
            r0 = this;
            com.google.android.gms.internal.play_billing.p3 r0 = r0.f54163b
            java.lang.Object r0 = r0.f54142a
            boolean r0 = r0 instanceof com.google.android.gms.internal.play_billing.C4820u0
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
            r0 = this;
            com.google.android.gms.internal.play_billing.p3 r0 = r0.f54163b
            boolean r0 = r0.isDone()
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0
    public final void p(java.lang.Runnable r1, java.util.concurrent.Executor r2) {
            r0 = this;
            com.google.android.gms.internal.play_billing.p3 r0 = r0.f54163b
            r0.p(r1, r2)
            return
    }

    public final java.lang.String toString() {
            r0 = this;
            com.google.android.gms.internal.play_billing.p3 r0 = r0.f54163b
            java.lang.String r0 = r0.toString()
            return r0
    }
}
