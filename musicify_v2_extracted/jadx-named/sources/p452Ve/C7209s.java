package p452Ve;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Ve.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7209s<TResult, TContinuationResult> implements InterfaceC7197g<TContinuationResult>, InterfaceC7196f, InterfaceC7194d, InterfaceC7186B {

    /* JADX INFO: renamed from: a */
    public final Executor f24525a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7192b f24526b;

    /* JADX INFO: renamed from: c */
    public final C7190F f24527c;

    public C7209s(Executor executor, InterfaceC7192b interfaceC7192b, C7190F c7190f) {
        this.f24525a = executor;
        this.f24526b = interfaceC7192b;
        this.f24527c = c7190f;
    }

    @Override // p452Ve.InterfaceC7186B
    /* JADX INFO: renamed from: a */
    public final void mo9658a(AbstractC7201k abstractC7201k) {
        this.f24525a.execute(new RunnableC7208r(this, abstractC7201k));
    }

    @Override // p452Ve.InterfaceC7194d
    public final void onCanceled() {
        this.f24527c.m9681u();
    }

    @Override // p452Ve.InterfaceC7196f
    public final void onFailure(Exception exc) {
        this.f24527c.m9680t(exc);
    }

    @Override // p452Ve.InterfaceC7197g
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f24527c.m9678r(tcontinuationresult);
    }
}
