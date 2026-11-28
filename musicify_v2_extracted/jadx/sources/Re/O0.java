package Re;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O0 extends AbstractC2002x1 {
    public static final AtomicLong l = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public S0 f17490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S0 f17491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PriorityBlockingQueue<P0<?>> f17492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedBlockingQueue f17493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Q0 f17494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Q0 f17495h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f17496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Semaphore f17497k;

    public O0(R0 r10) {
        super(r10);
        this.f17496j = new Object();
        this.f17497k = new Semaphore(2);
        this.f17492e = new PriorityBlockingQueue<>();
        this.f17493f = new LinkedBlockingQueue();
        this.f17494g = new Q0(this, "Thread death: Uncaught exception on worker thread");
        this.f17495h = new Q0(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // Re.C1987u1
    public final void g() {
        if (Thread.currentThread() != this.f17490c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // Re.AbstractC2002x1
    public final boolean l() {
        return false;
    }

    public final P0 m(Callable callable) throws IllegalStateException {
        h();
        P0<?> p8 = new P0<>(this, callable, false);
        if (Thread.currentThread() != this.f17490c) {
            o(p8);
            return p8;
        }
        if (!this.f17492e.isEmpty()) {
            j().f17994j.b("Callable skipped the worker queue.");
        }
        p8.run();
        return p8;
    }

    public final <T> T n(AtomicReference<T> atomicReference, long j10, String str, Runnable runnable) {
        synchronized (atomicReference) {
            k().r(runnable);
            try {
                atomicReference.wait(j10);
            } catch (InterruptedException unused) {
                j().f17994j.b("Interrupted waiting for ".concat(str));
                return null;
            }
        }
        T t9 = atomicReference.get();
        if (t9 == null) {
            j().f17994j.b("Timed out waiting for ".concat(str));
        }
        return t9;
    }

    public final void o(P0<?> p8) {
        synchronized (this.f17496j) {
            try {
                this.f17492e.add(p8);
                S0 s10 = this.f17490c;
                if (s10 == null) {
                    S0 s11 = new S0(this, "Measurement Worker", this.f17492e);
                    this.f17490c = s11;
                    s11.setUncaughtExceptionHandler(this.f17494g);
                    this.f17490c.start();
                } else {
                    synchronized (s10.f17622a) {
                        s10.f17622a.notifyAll();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void p(Runnable runnable) throws IllegalStateException {
        h();
        P0 p8 = new P0(this, runnable, false, "Task exception on network thread");
        synchronized (this.f17496j) {
            try {
                this.f17493f.add(p8);
                S0 s10 = this.f17491d;
                if (s10 == null) {
                    S0 s11 = new S0(this, "Measurement Network", this.f17493f);
                    this.f17491d = s11;
                    s11.setUncaughtExceptionHandler(this.f17495h);
                    this.f17491d.start();
                } else {
                    synchronized (s10.f17622a) {
                        s10.f17622a.notifyAll();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final P0 q(Callable callable) throws IllegalStateException {
        h();
        P0<?> p8 = new P0<>(this, callable, true);
        if (Thread.currentThread() == this.f17490c) {
            p8.run();
            return p8;
        }
        o(p8);
        return p8;
    }

    public final void r(Runnable runnable) throws IllegalStateException {
        h();
        C5538m.h(runnable);
        o(new P0<>(this, runnable, false, "Task exception on worker thread"));
    }

    public final void s(Runnable runnable) throws IllegalStateException {
        h();
        o(new P0<>(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean t() {
        return Thread.currentThread() == this.f17490c;
    }

    public final void u() {
        if (Thread.currentThread() != this.f17491d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }
}
