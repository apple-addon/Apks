package p533Zf;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;
import p000A.C0002c;

/* JADX INFO: renamed from: Zf.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractRunnableC8296p<T> extends AtomicReference<Runnable> implements Runnable {

    /* JADX INFO: renamed from: a */
    public static final b f28836a = new b();

    /* JADX INFO: renamed from: b */
    public static final b f28837b = new b();

    /* JADX INFO: renamed from: a */
    public abstract void mo10851a(Throwable th2);

    /* JADX INFO: renamed from: b */
    public abstract void mo10852b(T t9);

    /* JADX INFO: renamed from: c */
    public abstract boolean mo10853c();

    /* JADX INFO: renamed from: d */
    public abstract T mo10854d() throws Exception;

    /* JADX INFO: renamed from: e */
    public abstract String mo10855e();

    /* JADX INFO: renamed from: f */
    public final void m10856f(Thread thread) {
        Runnable runnable = get();
        a aVar = null;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            boolean z11 = runnable instanceof a;
            b bVar = f28837b;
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
        T tMo10854d = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zMo10853c = mo10853c();
            b bVar = f28836a;
            if (!zMo10853c) {
                try {
                    tMo10854d = mo10854d();
                } catch (Throwable th2) {
                    if (!compareAndSet(threadCurrentThread, bVar)) {
                        m10856f(threadCurrentThread);
                    }
                    if (zMo10853c) {
                        return;
                    }
                    mo10851a(th2);
                    return;
                }
            }
            if (!compareAndSet(threadCurrentThread, bVar)) {
                m10856f(threadCurrentThread);
            }
            if (zMo10853c) {
                return;
            }
            mo10852b(tMo10854d);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String string;
        Runnable runnable = get();
        if (runnable == f28836a) {
            string = "running=[DONE]";
        } else if (runnable instanceof a) {
            string = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            StringBuilder sb2 = new StringBuilder(C0002c.m9c(21, name));
            sb2.append("running=[RUNNING ON ");
            sb2.append(name);
            sb2.append("]");
            string = sb2.toString();
        } else {
            string = "running=[NOT STARTED YET]";
        }
        String strMo10855e = mo10855e();
        StringBuilder sb3 = new StringBuilder(C0002c.m9c(C0002c.m9c(2, string), strMo10855e));
        sb3.append(string);
        sb3.append(", ");
        sb3.append(strMo10855e);
        return sb3.toString();
    }

    /* JADX INFO: renamed from: Zf.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractOwnableSynchronizer implements Runnable {

        /* JADX INFO: renamed from: a */
        public final AbstractRunnableC8296p<?> f28838a;

        public a() {
            throw null;
        }

        public a(AbstractRunnableC8296p abstractRunnableC8296p) {
            this.f28838a = abstractRunnableC8296p;
        }

        /* JADX INFO: renamed from: a */
        public static void m10857a(a aVar, Thread thread) {
            aVar.setExclusiveOwnerThread(thread);
        }

        public final String toString() {
            return this.f28838a.toString();
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* JADX INFO: renamed from: Zf.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }
    }
}
