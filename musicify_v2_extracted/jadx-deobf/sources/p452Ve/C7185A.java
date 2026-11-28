package p452Ve;

import java.util.concurrent.Executor;
import p020Ak.RunnableC0203u;

/* JADX INFO: renamed from: Ve.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7185A<TResult, TContinuationResult> implements InterfaceC7197g<TContinuationResult>, InterfaceC7196f, InterfaceC7194d, InterfaceC7186B {

    /* JADX INFO: renamed from: a */
    public final Executor f24491a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7200j f24492b;

    /* JADX INFO: renamed from: c */
    public final C7190F f24493c;

    public C7185A(Executor executor, InterfaceC7200j interfaceC7200j, C7190F c7190f) {
        this.f24491a = executor;
        this.f24492b = interfaceC7200j;
        this.f24493c = c7190f;
    }

    @Override // p452Ve.InterfaceC7186B
    /* JADX INFO: renamed from: a */
    public final void mo9658a(AbstractC7201k abstractC7201k) {
        this.f24491a.execute(new RunnableC0203u(this, abstractC7201k));
    }

    @Override // p452Ve.InterfaceC7194d
    public final void onCanceled() {
        this.f24493c.m9681u();
    }

    @Override // p452Ve.InterfaceC7196f
    public final void onFailure(Exception exc) {
        this.f24493c.m9680t(exc);
    }

    @Override // p452Ve.InterfaceC7197g
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f24493c.m9678r(tcontinuationresult);
    }
}
