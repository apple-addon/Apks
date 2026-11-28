package com.google.android.gms.internal.cast;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import p118F9.C1365k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.Z5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractRunnableC16696Z5 extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: a */
    public static final RunnableC16688Y5 f54485a = new RunnableC16688Y5();

    /* JADX INFO: renamed from: b */
    public static final RunnableC16688Y5 f54486b = new RunnableC16688Y5();

    /* JADX INFO: renamed from: a */
    public final void m20481a(Thread thread) {
        Runnable runnable = (Runnable) get();
        RunnableC16680X5 runnableC16680X5 = null;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            boolean z11 = runnable instanceof RunnableC16680X5;
            RunnableC16688Y5 runnableC16688Y5 = f54486b;
            if (!z11) {
                if (runnable != runnableC16688Y5) {
                    break;
                }
            } else {
                runnableC16680X5 = (RunnableC16680X5) runnable;
            }
            i10++;
            if (i10 <= 1000) {
                Thread.yield();
            } else if (runnable == runnableC16688Y5 || compareAndSet(runnable, runnableC16688Y5)) {
                z10 = Thread.interrupted() || z10;
                LockSupport.park(runnableC16680X5);
            }
            runnable = (Runnable) get();
        }
        if (z10) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        Thread threadCurrentThread = Thread.currentThread();
        if (compareAndSet(null, threadCurrentThread)) {
            RunnableFutureC16768h6 runnableFutureC16768h6 = ((C16759g6) this).f54581d;
            boolean zIsDone = runnableFutureC16768h6.isDone();
            RunnableC16688Y5 runnableC16688Y5 = f54485a;
            if (zIsDone) {
                objCall = null;
            } else {
                try {
                    objCall = ((C16759g6) this).f54580c.call();
                } catch (Throwable th2) {
                    try {
                        if (th2 instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, runnableC16688Y5)) {
                            m20481a(threadCurrentThread);
                        }
                        boolean zMo20432g = AbstractC16648T5.f54431h.mo20432g(runnableFutureC16768h6, null, new C16553H5(th2));
                        if (zMo20432g) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        if (!compareAndSet(threadCurrentThread, runnableC16688Y5)) {
                            m20481a(threadCurrentThread);
                        }
                        runnableFutureC16768h6.getClass();
                        if (AbstractC16648T5.f54431h.mo20432g(runnableFutureC16768h6, null, AbstractC16648T5.f54428e)) {
                            AbstractC16577K5.m20409s(runnableFutureC16768h6);
                        }
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, runnableC16688Y5)) {
                m20481a(threadCurrentThread);
            }
            if (zIsDone) {
                return;
            }
            runnableFutureC16768h6.getClass();
            if (objCall == null) {
                objCall = AbstractC16648T5.f54428e;
            }
            if (AbstractC16648T5.f54431h.mo20432g(runnableFutureC16768h6, null, objCall)) {
                AbstractC16577K5.m20409s(runnableFutureC16768h6);
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String strM2299c;
        Runnable runnable = (Runnable) get();
        if (runnable == f54485a) {
            strM2299c = "running=[DONE]";
        } else if (runnable instanceof RunnableC16680X5) {
            strM2299c = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            strM2299c = C1365k.m2299c(new StringBuilder(String.valueOf(name).length() + 21), "running=[RUNNING ON ", name, "]");
        } else {
            strM2299c = "running=[NOT STARTED YET]";
        }
        String string = ((C16759g6) this).f54580c.toString();
        return C1365k.m2299c(new StringBuilder(strM2299c.length() + 2 + String.valueOf(string).length()), strM2299c, ", ", string);
    }
}
