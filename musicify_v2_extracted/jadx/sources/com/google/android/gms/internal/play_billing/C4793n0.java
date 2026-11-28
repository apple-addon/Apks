package com.google.android.gms.internal.play_billing;

import I3.C1283d;
import J4.C1480w1;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4793n0 implements InterfaceFutureC4801p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4797o0 f54145b = new C4797o0(C4793n0.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f54146a;

    public C4793n0(Object obj) {
        this.f54146a = obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f54146a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0
    public final void p(Runnable runnable, Executor executor) {
        if (executor == null) {
            throw new NullPointerException("Executor was null.");
        }
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f54145b.a().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", C1480w1.d("RuntimeException while executing runnable ", runnable.toString(), " with executor ", String.valueOf(executor)), (Throwable) e10);
        }
    }

    public final String toString() {
        return C1283d.d(super.toString(), "[status=SUCCESS, result=[", this.f54146a.toString(), "]]");
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException {
        timeUnit.getClass();
        return this.f54146a;
    }
}
