package Ve;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A<TResult, TContinuationResult> implements g<TContinuationResult>, InterfaceC2603f, InterfaceC2601d, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f24172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f24173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f24174c;

    public A(Executor executor, j jVar, F f10) {
        this.f24172a = executor;
        this.f24173b = jVar;
        this.f24174c = f10;
    }

    @Override // Ve.B
    public final void a(k kVar) {
        this.f24172a.execute(new Ak.u(this, kVar));
    }

    @Override // Ve.InterfaceC2601d
    public final void onCanceled() {
        this.f24174c.u();
    }

    @Override // Ve.InterfaceC2603f
    public final void onFailure(Exception exc) {
        this.f24174c.t(exc);
    }

    @Override // Ve.g
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f24174c.r(tcontinuationresult);
    }
}
