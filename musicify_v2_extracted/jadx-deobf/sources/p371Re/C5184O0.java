package p371Re;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ne.C20856m;

/* JADX INFO: renamed from: Re.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5184O0 extends AbstractC5382x1 {

    /* JADX INFO: renamed from: l */
    public static final AtomicLong f17715l = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c */
    public C5203S0 f17716c;

    /* JADX INFO: renamed from: d */
    public C5203S0 f17717d;

    /* JADX INFO: renamed from: e */
    public final PriorityBlockingQueue<C5189P0<?>> f17718e;

    /* JADX INFO: renamed from: f */
    public final LinkedBlockingQueue f17719f;

    /* JADX INFO: renamed from: g */
    public final C5194Q0 f17720g;

    /* JADX INFO: renamed from: h */
    public final C5194Q0 f17721h;

    /* JADX INFO: renamed from: j */
    public final Object f17722j;

    /* JADX INFO: renamed from: k */
    public final Semaphore f17723k;

    public C5184O0(C5198R0 c5198r0) {
        super(c5198r0);
        this.f17722j = new Object();
        this.f17723k = new Semaphore(2);
        this.f17718e = new PriorityBlockingQueue<>();
        this.f17719f = new LinkedBlockingQueue();
        this.f17720g = new C5194Q0(this, "Thread death: Uncaught exception on worker thread");
        this.f17721h = new C5194Q0(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // p371Re.C5364u1
    /* JADX INFO: renamed from: g */
    public final void mo7517g() {
        if (Thread.currentThread() != this.f17716c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // p371Re.AbstractC5382x1
    /* JADX INFO: renamed from: l */
    public final boolean mo7410l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final C5189P0 m7521m(Callable callable) throws IllegalStateException {
        m7992h();
        C5189P0<?> c5189p0 = new C5189P0<>(this, callable, false);
        if (Thread.currentThread() != this.f17716c) {
            m7523o(c5189p0);
            return c5189p0;
        }
        if (!this.f17718e.isEmpty()) {
            mo7589j().f18227j.m7868b("Callable skipped the worker queue.");
        }
        c5189p0.run();
        return c5189p0;
    }

    /* JADX INFO: renamed from: n */
    public final <T> T m7522n(AtomicReference<T> atomicReference, long j10, String str, Runnable runnable) {
        synchronized (atomicReference) {
            mo7590k().m7526r(runnable);
            try {
                atomicReference.wait(j10);
            } catch (InterruptedException unused) {
                mo7589j().f18227j.m7868b("Interrupted waiting for ".concat(str));
                return null;
            }
        }
        T t9 = atomicReference.get();
        if (t9 == null) {
            mo7589j().f18227j.m7868b("Timed out waiting for ".concat(str));
        }
        return t9;
    }

    /* JADX INFO: renamed from: o */
    public final void m7523o(C5189P0<?> c5189p0) {
        synchronized (this.f17722j) {
            try {
                this.f17718e.add(c5189p0);
                C5203S0 c5203s0 = this.f17716c;
                if (c5203s0 == null) {
                    C5203S0 c5203s1 = new C5203S0(this, "Measurement Worker", this.f17718e);
                    this.f17716c = c5203s1;
                    c5203s1.setUncaughtExceptionHandler(this.f17720g);
                    this.f17716c.start();
                } else {
                    synchronized (c5203s0.f17851a) {
                        c5203s0.f17851a.notifyAll();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m7524p(Runnable runnable) throws IllegalStateException {
        m7992h();
        C5189P0 c5189p0 = new C5189P0(this, runnable, false, "Task exception on network thread");
        synchronized (this.f17722j) {
            try {
                this.f17719f.add(c5189p0);
                C5203S0 c5203s0 = this.f17717d;
                if (c5203s0 == null) {
                    C5203S0 c5203s1 = new C5203S0(this, "Measurement Network", this.f17719f);
                    this.f17717d = c5203s1;
                    c5203s1.setUncaughtExceptionHandler(this.f17721h);
                    this.f17717d.start();
                } else {
                    synchronized (c5203s0.f17851a) {
                        c5203s0.f17851a.notifyAll();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final C5189P0 m7525q(Callable callable) throws IllegalStateException {
        m7992h();
        C5189P0<?> c5189p0 = new C5189P0<>(this, callable, true);
        if (Thread.currentThread() == this.f17716c) {
            c5189p0.run();
            return c5189p0;
        }
        m7523o(c5189p0);
        return c5189p0;
    }

    /* JADX INFO: renamed from: r */
    public final void m7526r(Runnable runnable) throws IllegalStateException {
        m7992h();
        C20856m.m27427h(runnable);
        m7523o(new C5189P0<>(this, runnable, false, "Task exception on worker thread"));
    }

    /* JADX INFO: renamed from: s */
    public final void m7527s(Runnable runnable) throws IllegalStateException {
        m7992h();
        m7523o(new C5189P0<>(this, runnable, true, "Task exception on worker thread"));
    }

    /* JADX INFO: renamed from: t */
    public final boolean m7528t() {
        return Thread.currentThread() == this.f17716c;
    }

    /* JADX INFO: renamed from: u */
    public final void m7529u() {
        if (Thread.currentThread() != this.f17717d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }
}
