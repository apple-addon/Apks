package Zf;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p<T> extends AtomicReference<Runnable> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f28429a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f28430b = new b();

    public abstract void a(Throwable th2);

    public abstract void b(T t9);

    public abstract boolean c();

    public abstract T d() throws Exception;

    public abstract String e();

    public final void f(Thread thread) {
        Runnable runnable = get();
        a aVar = null;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            boolean z11 = runnable instanceof a;
            b bVar = f28430b;
            if (!z11 && runnable != bVar) {
                break;
            }
            if (z11) {
                aVar = (a) runnable;
            }
            i10++;
            if (i10 <= 1000) {
                Thread.yield();
            } else if (runnable == bVar || compareAndSet(runnable, bVar)) {
                z10 = Thread.interrupted() || z10;
                LockSupport.park(aVar);
            }
            runnable = get();
        }
        if (z10) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        T tD = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zC = c();
            b bVar = f28429a;
            if (!zC) {
                try {
                    tD = d();
                } catch (Throwable th2) {
                    if (!compareAndSet(threadCurrentThread, bVar)) {
                        f(threadCurrentThread);
                    }
                    if (zC) {
                        return;
                    }
                    a(th2);
                    return;
                }
            }
            if (!compareAndSet(threadCurrentThread, bVar)) {
                f(threadCurrentThread);
            }
            if (zC) {
                return;
            }
            b(tD);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String string;
        Runnable runnable = get();
        if (runnable == f28429a) {
            string = "running=[DONE]";
        } else if (runnable instanceof a) {
            string = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            StringBuilder sb2 = new StringBuilder(A.c.c(21, name));
            sb2.append("running=[RUNNING ON ");
            sb2.append(name);
            sb2.append("]");
            string = sb2.toString();
        } else {
            string = "running=[NOT STARTED YET]";
        }
        String strE = e();
        StringBuilder sb3 = new StringBuilder(A.c.c(A.c.c(2, string), strE));
        sb3.append(string);
        sb3.append(", ");
        sb3.append(strE);
        return sb3.toString();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractOwnableSynchronizer implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p<?> f28431a;

        public a() {
            throw null;
        }

        public a(p pVar) {
            this.f28431a = pVar;
        }

        public static void a(a aVar, Thread thread) {
            aVar.setExclusiveOwnerThread(thread);
        }

        public final String toString() {
            return this.f28431a.toString();
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }
    }
}
