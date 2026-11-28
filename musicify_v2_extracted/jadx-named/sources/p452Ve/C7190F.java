package p452Ve;

import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import ne.C20856m;

/* JADX INFO: renamed from: Ve.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7190F<TResult> extends AbstractC7201k<TResult> {

    /* JADX INFO: renamed from: a */
    public final Object f24498a = new Object();

    /* JADX INFO: renamed from: b */
    public final C7187C f24499b = new C7187C();

    /* JADX INFO: renamed from: c */
    public boolean f24500c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f24501d;

    /* JADX INFO: renamed from: e */
    public Object f24502e;

    /* JADX INFO: renamed from: f */
    public Exception f24503f;

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: a */
    public final void mo9661a(Executor executor, InterfaceC7194d interfaceC7194d) {
        this.f24499b.m9659a(new C7211u(executor, interfaceC7194d));
        m9683w();
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: b */
    public final void mo9662b(InterfaceC7195e interfaceC7195e) {
        this.f24499b.m9659a(new C7212v(C7203m.f24507a, interfaceC7195e));
        m9683w();
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: c */
    public final void mo9663c(Executor executor, InterfaceC7195e interfaceC7195e) {
        this.f24499b.m9659a(new C7212v(executor, interfaceC7195e));
        m9683w();
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: d */
    public final C7190F mo9664d(InterfaceC7196f interfaceC7196f) {
        mo9665e(C7203m.f24507a, interfaceC7196f);
        return this;
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: e */
    public final C7190F mo9665e(Executor executor, InterfaceC7196f interfaceC7196f) {
        this.f24499b.m9659a(new C7214x(executor, interfaceC7196f));
        m9683w();
        return this;
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: f */
    public final C7190F mo9666f(InterfaceC7197g interfaceC7197g) {
        mo9667g(C7203m.f24507a, interfaceC7197g);
        return this;
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: g */
    public final C7190F mo9667g(Executor executor, InterfaceC7197g interfaceC7197g) {
        this.f24499b.m9659a(new C7216z(executor, interfaceC7197g));
        m9683w();
        return this;
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: h */
    public final <TContinuationResult> AbstractC7201k<TContinuationResult> mo9668h(Executor executor, InterfaceC7192b<TResult, TContinuationResult> interfaceC7192b) {
        C7190F c7190f = new C7190F();
        this.f24499b.m9659a(new C7207q(executor, interfaceC7192b, c7190f));
        m9683w();
        return c7190f;
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: i */
    public final <TContinuationResult> AbstractC7201k<TContinuationResult> mo9669i(Executor executor, InterfaceC7192b<TResult, AbstractC7201k<TContinuationResult>> interfaceC7192b) {
        C7190F c7190f = new C7190F();
        this.f24499b.m9659a(new C7209s(executor, interfaceC7192b, c7190f));
        m9683w();
        return c7190f;
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: j */
    public final Exception mo9670j() {
        Exception exc;
        synchronized (this.f24498a) {
            exc = this.f24503f;
        }
        return exc;
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: k */
    public final TResult mo9671k() {
        TResult tresult;
        synchronized (this.f24498a) {
            try {
                C20856m.m27429j("Task is not yet complete", this.f24500c);
                if (this.f24501d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f24503f;
                if (exc != null) {
                    throw new C7199i(exc);
                }
                tresult = (TResult) this.f24502e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: l */
    public final Object mo9672l() throws Throwable {
        Object obj;
        synchronized (this.f24498a) {
            try {
                C20856m.m27429j("Task is not yet complete", this.f24500c);
                if (this.f24501d) {
                    throw new CancellationException("Task is already canceled.");
                }
                if (IOException.class.isInstance(this.f24503f)) {
                    throw ((Throwable) IOException.class.cast(this.f24503f));
                }
                Exception exc = this.f24503f;
                if (exc != null) {
                    throw new C7199i(exc);
                }
                obj = this.f24502e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: m */
    public final boolean mo9673m() {
        return this.f24501d;
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: n */
    public final boolean mo9674n() {
        boolean z10;
        synchronized (this.f24498a) {
            z10 = this.f24500c;
        }
        return z10;
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: o */
    public final boolean mo9675o() {
        boolean z10;
        synchronized (this.f24498a) {
            try {
                z10 = false;
                if (this.f24500c && !this.f24501d && this.f24503f == null) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: p */
    public final <TContinuationResult> AbstractC7201k<TContinuationResult> mo9676p(InterfaceC7200j<TResult, TContinuationResult> interfaceC7200j) {
        ExecutorC7189E executorC7189E = C7203m.f24507a;
        C7190F c7190f = new C7190F();
        this.f24499b.m9659a(new C7185A(executorC7189E, interfaceC7200j, c7190f));
        m9683w();
        return c7190f;
    }

    @Override // p452Ve.AbstractC7201k
    /* JADX INFO: renamed from: q */
    public final <TContinuationResult> AbstractC7201k<TContinuationResult> mo9677q(Executor executor, InterfaceC7200j<TResult, TContinuationResult> interfaceC7200j) {
        C7190F c7190f = new C7190F();
        this.f24499b.m9659a(new C7185A(executor, interfaceC7200j, c7190f));
        m9683w();
        return c7190f;
    }

    /* JADX INFO: renamed from: r */
    public final void m9678r(Object obj) {
        synchronized (this.f24498a) {
            m9682v();
            this.f24500c = true;
            this.f24502e = obj;
        }
        this.f24499b.m9660b(this);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m9679s(Object obj) {
        synchronized (this.f24498a) {
            try {
                if (this.f24500c) {
                    return false;
                }
                this.f24500c = true;
                this.f24502e = obj;
                this.f24499b.m9660b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m9680t(Exception exc) {
        C20856m.m27428i(exc, "Exception must not be null");
        synchronized (this.f24498a) {
            m9682v();
            this.f24500c = true;
            this.f24503f = exc;
        }
        this.f24499b.m9660b(this);
    }

    /* JADX INFO: renamed from: u */
    public final void m9681u() {
        synchronized (this.f24498a) {
            try {
                if (this.f24500c) {
                    return;
                }
                this.f24500c = true;
                this.f24501d = true;
                this.f24499b.m9660b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m9682v() {
        String strConcat;
        if (this.f24500c) {
            int i10 = C7193c.f24505a;
            if (!mo9674n()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excMo9670j = mo9670j();
            if (excMo9670j != null) {
                strConcat = "failure";
            } else if (mo9675o()) {
                strConcat = "result ".concat(String.valueOf(mo9671k()));
            } else {
                strConcat = this.f24501d ? "cancellation" : "unknown issue";
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m9683w() {
        synchronized (this.f24498a) {
            try {
                if (this.f24500c) {
                    this.f24499b.m9660b(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
