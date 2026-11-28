package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17486q3 implements InterfaceFutureC17478p0 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f55607a;

    /* JADX INFO: renamed from: b */
    public final C17481p3 f55608b = new C17481p3(this);

    public C17486q3(C17471n3 c17471n3) {
        this.f55607a = new WeakReference(c17471n3);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        C17471n3 c17471n3 = (C17471n3) this.f55607a.get();
        boolean zCancel = this.f55608b.cancel(z10);
        if (!zCancel || c17471n3 == null) {
            return zCancel;
        }
        c17471n3.f55592a = null;
        c17471n3.f55593b = null;
        c17471n3.f55594c.m22152g(null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.f55608b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f55608b.f55587a instanceof C17501u0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f55608b.isDone();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC17478p0
    /* JADX INFO: renamed from: p */
    public final void mo22008p(Runnable runnable, Executor executor) {
        this.f55608b.mo22008p(runnable, executor);
    }

    public final String toString() {
        return this.f55608b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f55608b.get(j10, timeUnit);
    }
}
