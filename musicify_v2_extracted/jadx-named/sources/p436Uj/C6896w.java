package p436Uj;

import java.util.Iterator;
import ni.InterfaceC20884b;
import p234L0.C3408a;
import p292Nj.InterfaceC4046D;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Uj.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C6896w {
    /* JADX INFO: renamed from: a */
    public static final AbstractC6895v m9274a(Object obj) {
        if (obj != C6875b.f23212a) {
            return (AbstractC6895v) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    /* JADX INFO: renamed from: b */
    public static final void m9275b(InterfaceC18310e interfaceC18310e, Throwable th2) {
        Throwable runtimeException;
        Iterator<InterfaceC4046D> it = C6878e.f23216a.iterator();
        while (it.hasNext()) {
            try {
                it.next().handleException(interfaceC18310e, th2);
            } catch (Throwable th3) {
                if (th2 == th3) {
                    runtimeException = th2;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                    C3408a.m5302g(runtimeException, th2);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            C3408a.m5302g(th2, new C6879f(interfaceC18310e));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m9276c(Object obj) {
        return obj == C6875b.f23212a;
    }
}
