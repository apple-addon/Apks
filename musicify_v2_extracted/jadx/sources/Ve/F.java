package Ve;

import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F<TResult> extends k<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f24179a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f24180b = new C();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f24182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f24183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Exception f24184f;

    @Override // Ve.k
    public final void a(Executor executor, InterfaceC2601d interfaceC2601d) {
        this.f24180b.a(new u(executor, interfaceC2601d));
        w();
    }

    @Override // Ve.k
    public final void b(InterfaceC2602e interfaceC2602e) {
        this.f24180b.a(new v(m.f24188a, interfaceC2602e));
        w();
    }

    @Override // Ve.k
    public final void c(Executor executor, InterfaceC2602e interfaceC2602e) {
        this.f24180b.a(new v(executor, interfaceC2602e));
        w();
    }

    @Override // Ve.k
    public final F d(InterfaceC2603f interfaceC2603f) {
        e(m.f24188a, interfaceC2603f);
        return this;
    }

    @Override // Ve.k
    public final F e(Executor executor, InterfaceC2603f interfaceC2603f) {
        this.f24180b.a(new x(executor, interfaceC2603f));
        w();
        return this;
    }

    @Override // Ve.k
    public final F f(g gVar) {
        g(m.f24188a, gVar);
        return this;
    }

    @Override // Ve.k
    public final F g(Executor executor, g gVar) {
        this.f24180b.a(new z(executor, gVar));
        w();
        return this;
    }

    @Override // Ve.k
    public final <TContinuationResult> k<TContinuationResult> h(Executor executor, InterfaceC2599b<TResult, TContinuationResult> interfaceC2599b) {
        F f10 = new F();
        this.f24180b.a(new q(executor, interfaceC2599b, f10));
        w();
        return f10;
    }

    @Override // Ve.k
    public final <TContinuationResult> k<TContinuationResult> i(Executor executor, InterfaceC2599b<TResult, k<TContinuationResult>> interfaceC2599b) {
        F f10 = new F();
        this.f24180b.a(new s(executor, interfaceC2599b, f10));
        w();
        return f10;
    }

    @Override // Ve.k
    public final Exception j() {
        Exception exc;
        synchronized (this.f24179a) {
            exc = this.f24184f;
        }
        return exc;
    }

    @Override // Ve.k
    public final TResult k() {
        TResult tresult;
        synchronized (this.f24179a) {
            try {
                C5538m.j("Task is not yet complete", this.f24181c);
                if (this.f24182d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f24184f;
                if (exc != null) {
                    throw new i(exc);
                }
                tresult = (TResult) this.f24183e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // Ve.k
    public final Object l() throws Throwable {
        Object obj;
        synchronized (this.f24179a) {
            try {
                C5538m.j("Task is not yet complete", this.f24181c);
                if (this.f24182d) {
                    throw new CancellationException("Task is already canceled.");
                }
                if (IOException.class.isInstance(this.f24184f)) {
                    throw ((Throwable) IOException.class.cast(this.f24184f));
                }
                Exception exc = this.f24184f;
                if (exc != null) {
                    throw new i(exc);
                }
                obj = this.f24183e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    @Override // Ve.k
    public final boolean m() {
        return this.f24182d;
    }

    @Override // Ve.k
    public final boolean n() {
        boolean z10;
        synchronized (this.f24179a) {
            z10 = this.f24181c;
        }
        return z10;
    }

    @Override // Ve.k
    public final boolean o() {
        boolean z10;
        synchronized (this.f24179a) {
            try {
                z10 = false;
                if (this.f24181c && !this.f24182d && this.f24184f == null) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // Ve.k
    public final <TContinuationResult> k<TContinuationResult> p(j<TResult, TContinuationResult> jVar) {
        E e10 = m.f24188a;
        F f10 = new F();
        this.f24180b.a(new A(e10, jVar, f10));
        w();
        return f10;
    }

    @Override // Ve.k
    public final <TContinuationResult> k<TContinuationResult> q(Executor executor, j<TResult, TContinuationResult> jVar) {
        F f10 = new F();
        this.f24180b.a(new A(executor, jVar, f10));
        w();
        return f10;
    }

    public final void r(Object obj) {
        synchronized (this.f24179a) {
            v();
            this.f24181c = true;
            this.f24183e = obj;
        }
        this.f24180b.b(this);
    }

    public final boolean s(Object obj) {
        synchronized (this.f24179a) {
            try {
                if (this.f24181c) {
                    return false;
                }
                this.f24181c = true;
                this.f24183e = obj;
                this.f24180b.b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void t(Exception exc) {
        C5538m.i(exc, "Exception must not be null");
        synchronized (this.f24179a) {
            v();
            this.f24181c = true;
            this.f24184f = exc;
        }
        this.f24180b.b(this);
    }

    public final void u() {
        synchronized (this.f24179a) {
            try {
                if (this.f24181c) {
                    return;
                }
                this.f24181c = true;
                this.f24182d = true;
                this.f24180b.b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void v() {
        String strConcat;
        if (this.f24181c) {
            int i10 = C2600c.f24186a;
            if (!n()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excJ = j();
            if (excJ != null) {
                strConcat = "failure";
            } else if (o()) {
                strConcat = "result ".concat(String.valueOf(k()));
            } else {
                strConcat = this.f24182d ? "cancellation" : "unknown issue";
            }
        }
    }

    public final void w() {
        synchronized (this.f24179a) {
            try {
                if (this.f24181c) {
                    this.f24180b.b(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
