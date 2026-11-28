package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T0 extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T0 f13587b = new T0();

    @Override // Nj.C
    public final void c0(p108ei.e eVar, Runnable runnable) {
        X0 x10 = (X0) eVar.get(X0.f13594b);
        if (x10 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        x10.f13595a = true;
    }

    @Override // Nj.C
    public final String toString() {
        return "Dispatchers.Unconfined";
    }

    @Override // Nj.C
    public final C v0(int i10, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }
}
