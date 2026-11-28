package p452Ve;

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
import ne.C20856m;
import p300O6.C4398a;
import p371Re.RunnableC5215U2;

/* JADX INFO: renamed from: Ve.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7204n {
    /* JADX INFO: renamed from: a */
    public static <TResult> TResult m9689a(AbstractC7201k<TResult> abstractC7201k) throws ExecutionException, InterruptedException {
        C20856m.m27426g("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
        }
        C20856m.m27428i(abstractC7201k, "Task must not be null");
        if (abstractC7201k.mo9674n()) {
            return (TResult) m9695g(abstractC7201k);
        }
        C4398a c4398a = new C4398a();
        ExecutorC7188D executorC7188D = C7203m.f24508b;
        abstractC7201k.mo9667g(executorC7188D, c4398a);
        abstractC7201k.mo9665e(executorC7188D, c4398a);
        abstractC7201k.mo9661a(executorC7188D, c4398a);
        ((CountDownLatch) c4398a.f14966a).await();
        return (TResult) m9695g(abstractC7201k);
    }

    /* JADX INFO: renamed from: b */
    public static <TResult> TResult m9690b(AbstractC7201k<TResult> abstractC7201k, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        C20856m.m27426g("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
        }
        C20856m.m27428i(abstractC7201k, "Task must not be null");
        C20856m.m27428i(timeUnit, "TimeUnit must not be null");
        if (abstractC7201k.mo9674n()) {
            return (TResult) m9695g(abstractC7201k);
        }
        C4398a c4398a = new C4398a();
        ExecutorC7188D executorC7188D = C7203m.f24508b;
        abstractC7201k.mo9667g(executorC7188D, c4398a);
        abstractC7201k.mo9665e(executorC7188D, c4398a);
        abstractC7201k.mo9661a(executorC7188D, c4398a);
        if (((CountDownLatch) c4398a.f14966a).await(j10, timeUnit)) {
            return (TResult) m9695g(abstractC7201k);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public static C7190F m9691c(Executor executor, Callable callable) {
        C20856m.m27428i(executor, "Executor must not be null");
        C7190F c7190f = new C7190F();
        executor.execute(new RunnableC5215U2(c7190f, 1, callable));
        return c7190f;
    }

    /* JADX INFO: renamed from: d */
    public static C7190F m9692d(Exception exc) {
        C7190F c7190f = new C7190F();
        c7190f.m9680t(exc);
        return c7190f;
    }

    /* JADX INFO: renamed from: e */
    public static C7190F m9693e(Object obj) {
        C7190F c7190f = new C7190F();
        c7190f.m9678r(obj);
        return c7190f;
    }

    /* JADX INFO: renamed from: f */
    public static C7190F m9694f(List list) {
        if (list == null || list.isEmpty()) {
            return m9693e(null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((AbstractC7201k) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        C7190F c7190f = new C7190F();
        C7205o c7205o = new C7205o(list.size(), c7190f);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AbstractC7201k abstractC7201k = (AbstractC7201k) it2.next();
            ExecutorC7188D executorC7188D = C7203m.f24508b;
            abstractC7201k.mo9667g(executorC7188D, c7205o);
            abstractC7201k.mo9665e(executorC7188D, c7205o);
            abstractC7201k.mo9661a(executorC7188D, c7205o);
        }
        return c7190f;
    }

    /* JADX INFO: renamed from: g */
    public static Object m9695g(AbstractC7201k abstractC7201k) throws ExecutionException {
        if (abstractC7201k.mo9675o()) {
            return abstractC7201k.mo9671k();
        }
        if (abstractC7201k.mo9673m()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(abstractC7201k.mo9670j());
    }
}
