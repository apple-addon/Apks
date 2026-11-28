package Uj;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class w {
    public static final v a(Object obj) {
        if (obj != C2503b.f22920a) {
            return (v) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void b(p108ei.e eVar, Throwable th2) {
        Throwable runtimeException;
        Iterator<Nj.D> it = C2506e.f22924a.iterator();
        while (it.hasNext()) {
            try {
                it.next().handleException(eVar, th2);
            } catch (Throwable th3) {
                if (th2 == th3) {
                    runtimeException = th2;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                    L0.a.g(runtimeException, th2);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            L0.a.g(th2, new C2507f(eVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
    }

    public static final boolean c(Object obj) {
        return obj == C2503b.f22920a;
    }
}
