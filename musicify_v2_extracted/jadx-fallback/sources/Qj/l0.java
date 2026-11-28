package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l0<T> implements Qj.x0<T>, Qj.InterfaceC1832g, Rj.r<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.j0 f16135a;

    public l0(Qj.j0 r1, Nj.J0 r2) {
            r0 = this;
            r0.<init>()
            r0.f16135a = r1
            return
    }

    @Override // Rj.r
    public final Qj.InterfaceC1832g<T> c(p108ei.e r2, int r3, Pj.a r4) {
            r1 = this;
            if (r3 < 0) goto L6
            r0 = 2
            if (r3 >= r0) goto L6
            goto L9
        L6:
            r0 = -2
            if (r3 != r0) goto Le
        L9:
            Pj.a r0 = Pj.a.DROP_OLDEST
            if (r4 != r0) goto Le
            return r1
        Le:
            Qj.g r1 = Qj.q0.d(r1, r2, r3, r4)
            return r1
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super T> r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Qj.j0 r0 = r0.f16135a
            java.lang.Object r0 = r0.collect(r1, r2)
            return r0
    }

    @Override // Qj.n0
    public final java.util.List<T> d() {
            r0 = this;
            Qj.j0 r0 = r0.f16135a
            java.util.List r0 = r0.d()
            return r0
    }

    @Override // Qj.x0
    public final T getValue() {
            r0 = this;
            Qj.j0 r0 = r0.f16135a
            java.lang.Object r0 = r0.getValue()
            return r0
    }
}
