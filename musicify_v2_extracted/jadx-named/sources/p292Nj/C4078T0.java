package p292Nj;

import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Nj.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4078T0 extends AbstractC4044C {

    /* JADX INFO: renamed from: b */
    public static final C4078T0 f13761b = new C4078T0();

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: c0 */
    public final void mo6124c0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        C4086X0 c4086x0 = (C4086X0) interfaceC18310e.get(C4086X0.f13768b);
        if (c4086x0 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        c4086x0.f13769a = true;
    }

    @Override // p292Nj.AbstractC4044C
    public final String toString() {
        return "Dispatchers.Unconfined";
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: v0 */
    public final AbstractC4044C mo6127v0(int i10, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }
}
