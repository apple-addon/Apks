package p292Nj;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p234L0.C3408a;
import p436Uj.C6874a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Nj.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4108j0 extends AbstractC4106i0 implements InterfaceC4070P {

    /* JADX INFO: renamed from: b */
    public final Executor f13808b;

    public C4108j0(Executor executor) {
        Method method;
        this.f13808b = executor;
        Method method2 = C6874a.f23211a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = C6874a.f23211a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: c0 */
    public final void mo6124c0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        try {
            this.f13808b.execute(runnable);
        } catch (RejectedExecutionException e10) {
            C4130u0.m6261e(interfaceC18310e, C3408a.m5298c("The task was rejected", e10));
            C7858c c7858c = C4087Y.f13770a;
            ExecutorC7857b.f26834b.mo6124c0(interfaceC18310e, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f13808b;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C4108j0) && ((C4108j0) obj).f13808b == this.f13808b;
    }

    @Override // p292Nj.InterfaceC4070P
    /* JADX INFO: renamed from: h */
    public final InterfaceC4090a0 mo6167h(long j10, Runnable runnable, InterfaceC18310e interfaceC18310e) {
        Executor executor = this.f13808b;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j10, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e10) {
                C4130u0.m6261e(interfaceC18310e, C3408a.m5298c("The task was rejected", e10));
            }
        }
        return scheduledFutureSchedule != null ? new C4088Z(scheduledFutureSchedule) : RunnableC4062L.f13745j.mo6167h(j10, runnable, interfaceC18310e);
    }

    public final int hashCode() {
        return System.identityHashCode(this.f13808b);
    }

    @Override // p292Nj.InterfaceC4070P
    /* JADX INFO: renamed from: n */
    public final void mo6173n(long j10, C4111l c4111l) {
        Executor executor = this.f13808b;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(new RunnableC4057I0(this, c4111l), j10, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e10) {
                C4130u0.m6261e(c4111l.f13815e, C3408a.m5298c("The task was rejected", e10));
            }
        }
        if (scheduledFutureSchedule != null) {
            c4111l.m6248v(new C4103h(scheduledFutureSchedule));
        } else {
            RunnableC4062L.f13745j.mo6173n(j10, c4111l);
        }
    }

    @Override // p292Nj.AbstractC4044C
    public final String toString() {
        return this.f13808b.toString();
    }

    @Override // p292Nj.AbstractC4106i0
    /* JADX INFO: renamed from: z0 */
    public final Executor mo6225z0() {
        return this.f13808b;
    }
}
