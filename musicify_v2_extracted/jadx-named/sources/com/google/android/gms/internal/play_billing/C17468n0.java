package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import p174I3.C2212d;
import p196J4.C2802w1;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17468n0 implements InterfaceFutureC17478p0 {

    /* JADX INFO: renamed from: b */
    public static final C17473o0 f55590b = new C17473o0(C17468n0.class);

    /* JADX INFO: renamed from: a */
    public final Object f55591a;

    public C17468n0(Object obj) {
        this.f55591a = obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f55591a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC17478p0
    /* JADX INFO: renamed from: p */
    public final void mo22008p(Runnable runnable, Executor executor) {
        if (executor == null) {
            throw new NullPointerException("Executor was null.");
        }
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f55590b.m22124a().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", C2802w1.m4655d("RuntimeException while executing runnable ", runnable.toString(), " with executor ", String.valueOf(executor)), (Throwable) e10);
        }
    }

    public final String toString() {
        return C2212d.m3577d(super.toString(), "[status=SUCCESS, result=[", this.f55591a.toString(), "]]");
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException {
        timeUnit.getClass();
        return this.f55591a;
    }
}
