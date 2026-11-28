package com.google.android.gms.internal.cast;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.h6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableFutureC4415h6 extends W5 implements RunnableFuture {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile C4407g6 f53149j;

    public RunnableFutureC4415h6(Callable callable) {
        this.f53149j = new C4407g6(this, callable);
    }

    @Override // com.google.android.gms.internal.cast.K5
    public final void n() {
        C4407g6 c4407g6;
        Object obj = this.f52996b;
        if ((obj instanceof F5) && ((F5) obj).f52904a && (c4407g6 = this.f53149j) != null) {
            Y5 y10 = Z5.f53049b;
            Y5 y11 = Z5.f53048a;
            Runnable runnable = (Runnable) c4407g6.get();
            if (runnable instanceof Thread) {
                X5 x10 = new X5(c4407g6);
                x10.a(Thread.currentThread());
                if (c4407g6.compareAndSet(runnable, x10)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) c4407g6.getAndSet(y11)) == y10) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th2) {
                        if (((Runnable) c4407g6.getAndSet(y11)) == y10) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th2;
                    }
                }
            }
        }
        this.f53149j = null;
    }

    @Override // com.google.android.gms.internal.cast.K5
    public final String q() {
        C4407g6 c4407g6 = this.f53149j;
        if (c4407g6 == null) {
            return super.q();
        }
        String string = c4407g6.toString();
        return F9.k.c(new StringBuilder(string.length() + 7), "task=[", string, "]");
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        C4407g6 c4407g6 = this.f53149j;
        if (c4407g6 != null) {
            c4407g6.run();
        }
        this.f53149j = null;
    }
}
