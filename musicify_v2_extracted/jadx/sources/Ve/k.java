package Ve;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k<TResult> {
    public void a(Executor executor, InterfaceC2601d interfaceC2601d) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    public void b(InterfaceC2602e interfaceC2602e) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public void c(Executor executor, InterfaceC2602e interfaceC2602e) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public abstract F d(InterfaceC2603f interfaceC2603f);

    public abstract F e(Executor executor, InterfaceC2603f interfaceC2603f);

    public abstract F f(g gVar);

    public abstract F g(Executor executor, g gVar);

    public <TContinuationResult> k<TContinuationResult> h(Executor executor, InterfaceC2599b<TResult, TContinuationResult> interfaceC2599b) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public <TContinuationResult> k<TContinuationResult> i(Executor executor, InterfaceC2599b<TResult, k<TContinuationResult>> interfaceC2599b) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    public abstract Exception j();

    public abstract TResult k();

    public abstract Object l() throws Throwable;

    public abstract boolean m();

    public abstract boolean n();

    public abstract boolean o();

    public <TContinuationResult> k<TContinuationResult> p(j<TResult, TContinuationResult> jVar) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    public <TContinuationResult> k<TContinuationResult> q(Executor executor, j<TResult, TContinuationResult> jVar) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
