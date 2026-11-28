package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k0<T> implements Qj.n0<T>, Qj.InterfaceC1832g, Rj.r<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.i0 f16132a;

    public k0(Qj.i0 r1, Nj.J0 r2) {
            r0 = this;
            r0.<init>()
            r0.f16132a = r1
            return
    }

    @Override // Rj.r
    public final Qj.InterfaceC1832g<T> c(p108ei.e r1, int r2, Pj.a r3) {
            r0 = this;
            Qj.g r0 = Qj.q0.d(r0, r1, r2, r3)
            return r0
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super T> r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Qj.i0 r0 = r0.f16132a
            java.lang.Object r0 = r0.collect(r1, r2)
            return r0
    }

    @Override // Qj.n0
    public final java.util.List<T> d() {
            r0 = this;
            Qj.i0 r0 = r0.f16132a
            java.util.List r0 = r0.d()
            return r0
    }
}
