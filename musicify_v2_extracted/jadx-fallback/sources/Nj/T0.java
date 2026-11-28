package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T0 extends Nj.C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Nj.T0 f13587b = null;

    static {
            Nj.T0 r0 = new Nj.T0
            r0.<init>()
            Nj.T0.f13587b = r0
            return
    }

    @Override // Nj.C
    public final void c0(p108ei.e r1, java.lang.Runnable r2) {
            r0 = this;
            Nj.X0$a r0 = Nj.X0.f13594b
            ei.e$a r0 = r1.get(r0)
            Nj.X0 r0 = (Nj.X0) r0
            if (r0 == 0) goto Le
            r1 = 1
            r0.f13595a = r1
            return
        Le:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls."
            r0.<init>(r1)
            throw r0
    }

    @Override // Nj.C
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "Dispatchers.Unconfined"
            return r0
    }

    @Override // Nj.C
    public final Nj.C v0(int r1, java.lang.String r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "limitedParallelism is not supported for Dispatchers.Unconfined"
            r0.<init>(r1)
            throw r0
    }
}
