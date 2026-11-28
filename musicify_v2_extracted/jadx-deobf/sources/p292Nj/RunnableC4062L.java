package p292Nj;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Nj.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC4062L extends AbstractC4100f0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: j */
    public static final RunnableC4062L f13745j;

    /* JADX INFO: renamed from: k */
    public static final long f13746k;

    static {
        Long l;
        RunnableC4062L runnableC4062L = new RunnableC4062L();
        f13745j = runnableC4062L;
        runnableC4062L.m6209D0(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        f13746k = timeUnit.toNanos(l.longValue());
    }

    @Override // p292Nj.AbstractC4102g0
    /* JADX INFO: renamed from: N0 */
    public final Thread mo6163N0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(f13745j.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // p292Nj.AbstractC4102g0
    /* JADX INFO: renamed from: O0 */
    public final void mo6164O0(long j10, AbstractC4100f0.c cVar) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // p292Nj.AbstractC4100f0
    /* JADX INFO: renamed from: P0 */
    public final void mo6165P0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.mo6165P0(runnable);
    }

    /* JADX INFO: renamed from: U0 */
    public final synchronized void m6166U0() {
        int i10 = debugStatus;
        if (i10 == 2 || i10 == 3) {
            debugStatus = 3;
            AbstractC4100f0.f13795f.set(this, null);
            AbstractC4100f0.f13796g.set(this, null);
            notifyAll();
        }
    }

    @Override // p292Nj.AbstractC4100f0, p292Nj.InterfaceC4070P
    /* JADX INFO: renamed from: h */
    public final InterfaceC4090a0 mo6167h(long j10, Runnable runnable, InterfaceC18310e interfaceC18310e) {
        long j11 = 0;
        if (j10 > 0) {
            j11 = j10 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j10;
        }
        if (j11 >= 4611686018427387903L) {
            return C4047D0.f13736a;
        }
        long jNanoTime = System.nanoTime();
        AbstractC4100f0.b bVar = new AbstractC4100f0.b(runnable, j11 + jNanoTime);
        m6216T0(jNanoTime, bVar);
        return bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4067N0.f13748a.set(this);
        try {
            synchronized (this) {
                int i10 = debugStatus;
                if (i10 == 2 || i10 == 3) {
                    _thread = null;
                    m6166U0();
                    if (m6215S0()) {
                        return;
                    }
                    mo6163N0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j10 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jMo6210L0 = mo6210L0();
                    if (jMo6210L0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j10 == Long.MAX_VALUE) {
                            j10 = f13746k + jNanoTime;
                        }
                        long j11 = j10 - jNanoTime;
                        if (j11 <= 0) {
                            _thread = null;
                            m6166U0();
                            if (m6215S0()) {
                                return;
                            }
                            mo6163N0();
                            return;
                        }
                        if (jMo6210L0 > j11) {
                            jMo6210L0 = j11;
                        }
                    } else {
                        j10 = Long.MAX_VALUE;
                    }
                    if (jMo6210L0 > 0) {
                        int i11 = debugStatus;
                        if (i11 == 2 || i11 == 3) {
                            _thread = null;
                            m6166U0();
                            if (m6215S0()) {
                                return;
                            }
                            mo6163N0();
                            return;
                        }
                        LockSupport.parkNanos(this, jMo6210L0);
                    }
                }
            }
        } catch (Throwable th2) {
            _thread = null;
            m6166U0();
            if (!m6215S0()) {
                mo6163N0();
            }
            throw th2;
        }
    }

    @Override // p292Nj.AbstractC4100f0, p292Nj.AbstractC4098e0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // p292Nj.AbstractC4044C
    public final String toString() {
        return "DefaultExecutor";
    }
}
