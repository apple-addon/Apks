package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A<TResult, TContinuationResult> implements Ve.g<TContinuationResult>, Ve.InterfaceC2603f, Ve.InterfaceC2601d, Ve.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.Executor f24172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ve.j f24173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ve.F f24174c;

    public A(java.util.concurrent.Executor r1, Ve.j r2, Ve.F r3) {
            r0 = this;
            r0.<init>()
            r0.f24172a = r1
            r0.f24173b = r2
            r0.f24174c = r3
            return
    }

    @Override // Ve.B
    public final void a(Ve.k r2) {
            r1 = this;
            Ak.u r0 = new Ak.u
            r0.<init>(r1, r2)
            java.util.concurrent.Executor r1 = r1.f24172a
            r1.execute(r0)
            return
    }

    @Override // Ve.InterfaceC2601d
    public final void onCanceled() {
            r0 = this;
            Ve.F r0 = r0.f24174c
            r0.u()
            return
    }

    @Override // Ve.InterfaceC2603f
    public final void onFailure(java.lang.Exception r1) {
            r0 = this;
            Ve.F r0 = r0.f24174c
            r0.t(r1)
            return
    }

    @Override // Ve.g
    public final void onSuccess(TContinuationResult r1) {
            r0 = this;
            Ve.F r0 = r0.f24174c
            r0.r(r1)
            return
    }
}
