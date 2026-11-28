package com.google.android.gms.internal.cast;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Z5 extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y5 f53048a = new Y5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y5 f53049b = new Y5();

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        X5 x10 = null;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            boolean z11 = runnable instanceof X5;
            Y5 y10 = f53049b;
            if (!z11) {
                if (runnable != y10) {
                    break;
                }
            } else {
                x10 = (X5) runnable;
            }
            i10++;
            if (i10 <= 1000) {
                Thread.yield();
            } else if (runnable == y10 || compareAndSet(runnable, y10)) {
                z10 = Thread.interrupted() || z10;
                LockSupport.park(x10);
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
            RunnableFutureC4415h6 runnableFutureC4415h6 = ((C4407g6) this).f53142d;
            boolean zIsDone = runnableFutureC4415h6.isDone();
            Y5 y10 = f53048a;
            if (zIsDone) {
                objCall = null;
            } else {
                try {
                    objCall = ((C4407g6) this).f53141c.call();
                } catch (Throwable th2) {
                    try {
                        if (th2 instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, y10)) {
                            a(threadCurrentThread);
                        }
                        boolean zG = T5.f52995h.g(runnableFutureC4415h6, null, new H5(th2));
                        if (zG) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        if (!compareAndSet(threadCurrentThread, y10)) {
                            a(threadCurrentThread);
                        }
                        runnableFutureC4415h6.getClass();
                        if (T5.f52995h.g(runnableFutureC4415h6, null, T5.f52992e)) {
                            K5.s(runnableFutureC4415h6);
                        }
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, y10)) {
                a(threadCurrentThread);
            }
            if (zIsDone) {
                return;
            }
            runnableFutureC4415h6.getClass();
            if (objCall == null) {
                objCall = T5.f52992e;
            }
            if (T5.f52995h.g(runnableFutureC4415h6, null, objCall)) {
                K5.s(runnableFutureC4415h6);
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String strC;
        Runnable runnable = (Runnable) get();
        if (runnable == f53048a) {
            strC = "running=[DONE]";
        } else if (runnable instanceof X5) {
            strC = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            strC = F9.k.c(new StringBuilder(String.valueOf(name).length() + 21), "running=[RUNNING ON ", name, "]");
        } else {
            strC = "running=[NOT STARTED YET]";
        }
        String string = ((C4407g6) this).f53141c.toString();
        return F9.k.c(new StringBuilder(strC.length() + 2 + String.valueOf(string).length()), strC, ", ", string);
    }
}
