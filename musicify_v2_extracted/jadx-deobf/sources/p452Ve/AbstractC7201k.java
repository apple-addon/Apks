package p452Ve;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Ve.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC7201k<TResult> {
    /* JADX INFO: renamed from: a */
    public void mo9661a(Executor executor, InterfaceC7194d interfaceC7194d) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    /* JADX INFO: renamed from: b */
    public void mo9662b(InterfaceC7195e interfaceC7195e) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    /* JADX INFO: renamed from: c */
    public void mo9663c(Executor executor, InterfaceC7195e interfaceC7195e) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    /* JADX INFO: renamed from: d */
    public abstract C7190F mo9664d(InterfaceC7196f interfaceC7196f);

    /* JADX INFO: renamed from: e */
    public abstract C7190F mo9665e(Executor executor, InterfaceC7196f interfaceC7196f);

    /* JADX INFO: renamed from: f */
    public abstract C7190F mo9666f(InterfaceC7197g interfaceC7197g);

    /* JADX INFO: renamed from: g */
    public abstract C7190F mo9667g(Executor executor, InterfaceC7197g interfaceC7197g);

    /* JADX INFO: renamed from: h */
    public <TContinuationResult> AbstractC7201k<TContinuationResult> mo9668h(Executor executor, InterfaceC7192b<TResult, TContinuationResult> interfaceC7192b) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    /* JADX INFO: renamed from: i */
    public <TContinuationResult> AbstractC7201k<TContinuationResult> mo9669i(Executor executor, InterfaceC7192b<TResult, AbstractC7201k<TContinuationResult>> interfaceC7192b) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    /* JADX INFO: renamed from: j */
    public abstract Exception mo9670j();

    /* JADX INFO: renamed from: k */
    public abstract TResult mo9671k();

    /* JADX INFO: renamed from: l */
    public abstract Object mo9672l() throws Throwable;

    /* JADX INFO: renamed from: m */
    public abstract boolean mo9673m();

    /* JADX INFO: renamed from: n */
    public abstract boolean mo9674n();

    /* JADX INFO: renamed from: o */
    public abstract boolean mo9675o();

    /* JADX INFO: renamed from: p */
    public <TContinuationResult> AbstractC7201k<TContinuationResult> mo9676p(InterfaceC7200j<TResult, TContinuationResult> interfaceC7200j) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    /* JADX INFO: renamed from: q */
    public <TContinuationResult> AbstractC7201k<TContinuationResult> mo9677q(Executor executor, InterfaceC7200j<TResult, TContinuationResult> interfaceC7200j) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
