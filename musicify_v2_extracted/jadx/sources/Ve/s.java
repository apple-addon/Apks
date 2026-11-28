package Ve;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s<TResult, TContinuationResult> implements g<TContinuationResult>, InterfaceC2603f, InterfaceC2601d, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f24206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC2599b f24207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f24208c;

    public s(Executor executor, InterfaceC2599b interfaceC2599b, F f10) {
        this.f24206a = executor;
        this.f24207b = interfaceC2599b;
        this.f24208c = f10;
    }

    @Override // Ve.B
    public final void a(k kVar) {
        this.f24206a.execute(new r(this, kVar));
    }

    @Override // Ve.InterfaceC2601d
    public final void onCanceled() {
        this.f24208c.u();
    }

    @Override // Ve.InterfaceC2603f
    public final void onFailure(Exception exc) {
        this.f24208c.t(exc);
    }

    @Override // Ve.g
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f24208c.r(tcontinuationresult);
    }
}
