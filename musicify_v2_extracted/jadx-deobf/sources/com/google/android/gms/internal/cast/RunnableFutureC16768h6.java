package com.google.android.gms.internal.cast;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;
import p118F9.C1365k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.h6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableFutureC16768h6 extends C16672W5 implements RunnableFuture {

    /* JADX INFO: renamed from: j */
    public volatile C16759g6 f54588j;

    public RunnableFutureC16768h6(Callable callable) {
        this.f54588j = new C16759g6(this, callable);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16577K5
    /* JADX INFO: renamed from: n */
    public final void mo20411n() {
        C16759g6 c16759g6;
        Object obj = this.f54432b;
        if ((obj instanceof C16537F5) && ((C16537F5) obj).f54340a && (c16759g6 = this.f54588j) != null) {
            RunnableC16688Y5 runnableC16688Y5 = AbstractRunnableC16696Z5.f54486b;
            RunnableC16688Y5 runnableC16688Y6 = AbstractRunnableC16696Z5.f54485a;
            Runnable runnable = (Runnable) c16759g6.get();
            if (runnable instanceof Thread) {
                RunnableC16680X5 runnableC16680X5 = new RunnableC16680X5(c16759g6);
                runnableC16680X5.m20472a(Thread.currentThread());
                if (c16759g6.compareAndSet(runnable, runnableC16680X5)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) c16759g6.getAndSet(runnableC16688Y6)) == runnableC16688Y5) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th2) {
                        if (((Runnable) c16759g6.getAndSet(runnableC16688Y6)) == runnableC16688Y5) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th2;
                    }
                }
            }
        }
        this.f54588j = null;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16577K5
    /* JADX INFO: renamed from: q */
    public final String mo20412q() {
        C16759g6 c16759g6 = this.f54588j;
        if (c16759g6 == null) {
            return super.mo20412q();
        }
        String string = c16759g6.toString();
        return C1365k.m2299c(new StringBuilder(string.length() + 7), "task=[", string, "]");
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        C16759g6 c16759g6 = this.f54588j;
        if (c16759g6 != null) {
            c16759g6.run();
        }
        this.f54588j = null;
    }
}
