package p721jk;

import com.google.android.exoplayer2.util.Log;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p739kk.C19958b;
import p739kk.ThreadFactoryC19957a;
import p783nk.C20913e;

/* JADX INFO: renamed from: jk.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19593n {

    /* JADX INFO: renamed from: a */
    public ThreadPoolExecutor f63027a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque<C20913e.a> f63028b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c */
    public final ArrayDeque<C20913e.a> f63029c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    public final ArrayDeque<C20913e> f63030d = new ArrayDeque<>();

    /* JADX INFO: renamed from: a */
    public final synchronized ExecutorService m26015a() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (this.f63027a == null) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                SynchronousQueue synchronousQueue = new SynchronousQueue();
                String name = C19958b.f64581g + " Dispatcher";
                C19981l.m26525g(name, "name");
                this.f63027a = new ThreadPoolExecutor(0, Log.LOG_LEVEL_OFF, 60L, timeUnit, synchronousQueue, new ThreadFactoryC19957a(name, false));
            }
            threadPoolExecutor = this.f63027a;
            C19981l.m26522d(threadPoolExecutor);
        } catch (Throwable th2) {
            throw th2;
        }
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: b */
    public final void m26016b(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            Unit unit = Unit.f64582a;
        }
        m26018d();
    }

    /* JADX INFO: renamed from: c */
    public final void m26017c(C20913e.a aVar) {
        aVar.f67862b.decrementAndGet();
        m26016b(this.f63029c, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX INFO: renamed from: d */
    public final void m26018d() {
        int size;
        int i10;
        C20913e.a aVar;
        byte[] bArr = C19958b.f64575a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator<C20913e.a> it = this.f63028b.iterator();
                C19981l.m26524f(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    C20913e.a next = it.next();
                    if (this.f63029c.size() >= 64) {
                        break;
                    }
                    if (next.f67862b.get() < 5) {
                        it.remove();
                        next.f67862b.incrementAndGet();
                        arrayList.add(next);
                        this.f63029c.add(next);
                    }
                }
                synchronized (this) {
                    this.f63029c.size();
                    this.f63030d.size();
                }
                size = arrayList.size();
                for (i10 = 0; i10 < size; i10++) {
                    aVar = (C20913e.a) arrayList.get(i10);
                    ExecutorService executorServiceM26015a = m26015a();
                    aVar.getClass();
                    C20913e c20913e = C20913e.this;
                    C19593n c19593n = c20913e.f67848a.f63098a;
                    byte[] bArr2 = C19958b.f64575a;
                    try {
                        try {
                            ((ThreadPoolExecutor) executorServiceM26015a).execute(aVar);
                        } catch (Throwable th2) {
                            c20913e.f67848a.f63098a.m26017c(aVar);
                            throw th2;
                        }
                    } catch (RejectedExecutionException e10) {
                        InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                        interruptedIOException.initCause(e10);
                        c20913e.m27482h(interruptedIOException);
                        aVar.f67861a.onFailure(c20913e, interruptedIOException);
                        c20913e.f67848a.f63098a.m26017c(aVar);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        Unit unit = Unit.f64582a;
        size = arrayList.size();
        while (i10 < size) {
            aVar = (C20913e.a) arrayList.get(i10);
            ExecutorService executorServiceM26015a2 = m26015a();
            aVar.getClass();
            C20913e c20913e2 = C20913e.this;
            C19593n c19593n2 = c20913e2.f67848a.f63098a;
            byte[] bArr3 = C19958b.f64575a;
            ((ThreadPoolExecutor) executorServiceM26015a2).execute(aVar);
        }
    }
}
