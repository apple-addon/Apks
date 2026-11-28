package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<T> extends Rj.i<T, T> {
    public j(Qj.InterfaceC1832g r2, p108ei.e r3, int r4, Pj.a r5, int r6) {
            r1 = this;
            r0 = r6 & 2
            if (r0 == 0) goto L6
            ei.f r3 = p108ei.f.f57341a
        L6:
            r0 = r6 & 4
            if (r0 == 0) goto Lb
            r4 = -3
        Lb:
            r6 = r6 & 8
            if (r6 == 0) goto L11
            Pj.a r5 = Pj.a.SUSPEND
        L11:
            r1.<init>(r4, r5, r2, r3)
            return
    }

    @Override // Rj.g
    public final Rj.g<T> g(p108ei.e r2, int r3, Pj.a r4) {
            r1 = this;
            Rj.j r0 = new Rj.j
            Qj.g<S> r1 = r1.f18480d
            r0.<init>(r3, r4, r1, r2)
            return r0
    }

    @Override // Rj.g
    public final Qj.InterfaceC1832g<T> i() {
            r0 = this;
            Qj.g<S> r0 = r0.f18480d
            return r0
    }

    @Override // Rj.i
    public final java.lang.Object k(Qj.InterfaceC1833h<? super T> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.g<S> r0 = r0.f18480d
            java.lang.Object r0 = r0.collect(r1, r2)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto Lb
            return r0
        Lb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
