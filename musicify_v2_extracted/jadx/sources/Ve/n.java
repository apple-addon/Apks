package Ve;

import Re.U2;
import android.os.Looper;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public static <TResult> TResult a(k<TResult> kVar) throws ExecutionException, InterruptedException {
        C5538m.g("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
        }
        C5538m.i(kVar, "Task must not be null");
        if (kVar.n()) {
            return (TResult) g(kVar);
        }
        O6.a aVar = new O6.a();
        D d10 = m.f24189b;
        kVar.g(d10, aVar);
        kVar.e(d10, aVar);
        kVar.a(d10, aVar);
        ((CountDownLatch) aVar.f14777a).await();
        return (TResult) g(kVar);
    }

    public static <TResult> TResult b(k<TResult> kVar, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        C5538m.g("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
        }
        C5538m.i(kVar, "Task must not be null");
        C5538m.i(timeUnit, "TimeUnit must not be null");
        if (kVar.n()) {
            return (TResult) g(kVar);
        }
        O6.a aVar = new O6.a();
        D d10 = m.f24189b;
        kVar.g(d10, aVar);
        kVar.e(d10, aVar);
        kVar.a(d10, aVar);
        if (((CountDownLatch) aVar.f14777a).await(j10, timeUnit)) {
            return (TResult) g(kVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    @Deprecated
    public static F c(Executor executor, Callable callable) {
        C5538m.i(executor, "Executor must not be null");
        F f10 = new F();
        executor.execute(new U2(f10, 1, callable));
        return f10;
    }

    public static F d(Exception exc) {
        F f10 = new F();
        f10.t(exc);
        return f10;
    }

    public static F e(Object obj) {
        F f10 = new F();
        f10.r(obj);
        return f10;
    }

    public static F f(List list) {
        if (list == null || list.isEmpty()) {
            return e(null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((k) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        F f10 = new F();
        o oVar = new o(list.size(), f10);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            k kVar = (k) it2.next();
            D d10 = m.f24189b;
            kVar.g(d10, oVar);
            kVar.e(d10, oVar);
            kVar.a(d10, oVar);
        }
        return f10;
    }

    public static Object g(k kVar) throws ExecutionException {
        if (kVar.o()) {
            return kVar.k();
        }
        if (kVar.m()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(kVar.j());
    }
}
