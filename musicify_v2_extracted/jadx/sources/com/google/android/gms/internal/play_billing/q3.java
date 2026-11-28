package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q3 implements InterfaceFutureC4801p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f54162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p3 f54163b = new p3(this);

    public q3(n3 n3Var) {
        this.f54162a = new WeakReference(n3Var);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        n3 n3Var = (n3) this.f54162a.get();
        boolean zCancel = this.f54163b.cancel(z10);
        if (!zCancel || n3Var == null) {
            return zCancel;
        }
        n3Var.f54147a = null;
        n3Var.f54148b = null;
        n3Var.f54149c.g(null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.f54163b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f54163b.f54142a instanceof C4820u0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f54163b.isDone();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0
    public final void p(Runnable runnable, Executor executor) {
        this.f54163b.p(runnable, executor);
    }

    public final String toString() {
        return this.f54163b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f54163b.get(j10, timeUnit);
    }
}
