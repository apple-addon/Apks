package Nj;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L extends AbstractC1698f0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final L f13571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f13572k;

    static {
        Long l;
        L l10 = new L();
        f13571j = l10;
        l10.D0(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        f13572k = timeUnit.toNanos(l.longValue());
    }

    @Override // Nj.AbstractC1700g0
    public final Thread N0() {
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
                thread.setContextClassLoader(f13571j.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // Nj.AbstractC1700g0
    public final void O0(long j10, AbstractC1698f0.c cVar) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // Nj.AbstractC1698f0
    public final void P0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.P0(runnable);
    }

    public final synchronized void U0() {
        int i10 = debugStatus;
        if (i10 == 2 || i10 == 3) {
            debugStatus = 3;
            AbstractC1698f0.f13621f.set(this, null);
            AbstractC1698f0.f13622g.set(this, null);
            notifyAll();
        }
    }

    @Override // Nj.AbstractC1698f0, Nj.P
    public final InterfaceC1688a0 h(long j10, Runnable runnable, p108ei.e eVar) {
        long j11 = 0;
        if (j10 > 0) {
            j11 = j10 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j10;
        }
        if (j11 >= 4611686018427387903L) {
            return D0.f13562a;
        }
        long jNanoTime = System.nanoTime();
        AbstractC1698f0.b bVar = new AbstractC1698f0.b(runnable, j11 + jNanoTime);
        T0(jNanoTime, bVar);
        return bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        N0.f13574a.set(this);
        try {
            synchronized (this) {
                int i10 = debugStatus;
                if (i10 == 2 || i10 == 3) {
                    _thread = null;
                    U0();
                    if (S0()) {
                        return;
                    }
                    N0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j10 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jL0 = L0();
                    if (jL0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j10 == Long.MAX_VALUE) {
                            j10 = f13572k + jNanoTime;
                        }
                        long j11 = j10 - jNanoTime;
                        if (j11 <= 0) {
                            _thread = null;
                            U0();
                            if (S0()) {
                                return;
                            }
                            N0();
                            return;
                        }
                        if (jL0 > j11) {
                            jL0 = j11;
                        }
                    } else {
                        j10 = Long.MAX_VALUE;
                    }
                    if (jL0 > 0) {
                        int i11 = debugStatus;
                        if (i11 == 2 || i11 == 3) {
                            _thread = null;
                            U0();
                            if (S0()) {
                                return;
                            }
                            N0();
                            return;
                        }
                        LockSupport.parkNanos(this, jL0);
                    }
                }
            }
        } catch (Throwable th2) {
            _thread = null;
            U0();
            if (!S0()) {
                N0();
            }
            throw th2;
        }
    }

    @Override // Nj.AbstractC1698f0, Nj.AbstractC1696e0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // Nj.C
    public final String toString() {
        return "DefaultExecutor";
    }
}
