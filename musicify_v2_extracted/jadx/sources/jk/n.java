package jk;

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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadPoolExecutor f61432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<nk.e.a> f61433b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque<nk.e.a> f61434c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque<nk.e> f61435d = new ArrayDeque<>();

    public final synchronized ExecutorService a() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (this.f61432a == null) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                SynchronousQueue synchronousQueue = new SynchronousQueue();
                String name = kk.b.f62963g + " Dispatcher";
                kotlin.jvm.internal.l.g(name, "name");
                this.f61432a = new ThreadPoolExecutor(0, Log.LOG_LEVEL_OFF, 60L, timeUnit, synchronousQueue, new kk.a(name, false));
            }
            threadPoolExecutor = this.f61432a;
            kotlin.jvm.internal.l.d(threadPoolExecutor);
        } catch (Throwable th2) {
            throw th2;
        }
        return threadPoolExecutor;
    }

    public final void b(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            Unit unit = Unit.f62964a;
        }
        d();
    }

    public final void c(nk.e.a aVar) {
        aVar.f66200b.decrementAndGet();
        b(this.f61434c, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    public final void d() {
        int size;
        int i10;
        nk.e.a aVar;
        byte[] bArr = kk.b.f62957a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator<nk.e.a> it = this.f61433b.iterator();
                kotlin.jvm.internal.l.f(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    nk.e.a next = it.next();
                    if (this.f61434c.size() >= 64) {
                        break;
                    }
                    if (next.f66200b.get() < 5) {
                        it.remove();
                        next.f66200b.incrementAndGet();
                        arrayList.add(next);
                        this.f61434c.add(next);
                    }
                }
                synchronized (this) {
                    this.f61434c.size();
                    this.f61435d.size();
                }
                size = arrayList.size();
                for (i10 = 0; i10 < size; i10++) {
                    aVar = (nk.e.a) arrayList.get(i10);
                    ExecutorService executorServiceA = a();
                    aVar.getClass();
                    nk.e eVar = nk.e.this;
                    n nVar = eVar.f66187a.f61503a;
                    byte[] bArr2 = kk.b.f62957a;
                    try {
                        try {
                            ((ThreadPoolExecutor) executorServiceA).execute(aVar);
                        } catch (Throwable th2) {
                            eVar.f66187a.f61503a.c(aVar);
                            throw th2;
                        }
                    } catch (RejectedExecutionException e10) {
                        InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                        interruptedIOException.initCause(e10);
                        eVar.h(interruptedIOException);
                        aVar.f66199a.onFailure(eVar, interruptedIOException);
                        eVar.f66187a.f61503a.c(aVar);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        Unit unit = Unit.f62964a;
        size = arrayList.size();
        while (i10 < size) {
            aVar = (nk.e.a) arrayList.get(i10);
            ExecutorService executorServiceA2 = a();
            aVar.getClass();
            nk.e eVar2 = nk.e.this;
            n nVar2 = eVar2.f66187a.f61503a;
            byte[] bArr3 = kk.b.f62957a;
            ((ThreadPoolExecutor) executorServiceA2).execute(aVar);
        }
    }
}
