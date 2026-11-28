package Nj;

import Uj.C2502a;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Nj.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1706j0 extends AbstractC1704i0 implements P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f13634b;

    public C1706j0(Executor executor) {
        Method method;
        this.f13634b = executor;
        Method method2 = C2502a.f22919a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = C2502a.f22919a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // Nj.C
    public final void c0(p108ei.e eVar, Runnable runnable) {
        try {
            this.f13634b.execute(runnable);
        } catch (RejectedExecutionException e10) {
            C1727u0.e(eVar, L0.a.c("The task was rejected", e10));
            Xj.c cVar = Y.f13596a;
            Xj.b.f26480b.c0(eVar, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f13634b;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1706j0) && ((C1706j0) obj).f13634b == this.f13634b;
    }

    @Override // Nj.P
    public final InterfaceC1688a0 h(long j10, Runnable runnable, p108ei.e eVar) {
        Executor executor = this.f13634b;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j10, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e10) {
                C1727u0.e(eVar, L0.a.c("The task was rejected", e10));
            }
        }
        return scheduledFutureSchedule != null ? new Z(scheduledFutureSchedule) : L.f13571j.h(j10, runnable, eVar);
    }

    public final int hashCode() {
        return System.identityHashCode(this.f13634b);
    }

    @Override // Nj.P
    public final void n(long j10, C1709l c1709l) {
        Executor executor = this.f13634b;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(new I0(this, c1709l), j10, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e10) {
                C1727u0.e(c1709l.f13641e, L0.a.c("The task was rejected", e10));
            }
        }
        if (scheduledFutureSchedule != null) {
            c1709l.v(new C1701h(scheduledFutureSchedule));
        } else {
            L.f13571j.n(j10, c1709l);
        }
    }

    @Override // Nj.C
    public final String toString() {
        return this.f13634b.toString();
    }

    @Override // Nj.AbstractC1704i0
    public final Executor z0() {
        return this.f13634b;
    }
}
