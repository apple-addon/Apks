package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y<T> implements Qj.InterfaceC1833h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pj.t f18543a;

    public y(Pj.t r1) {
            r0 = this;
            r0.<init>()
            r0.f18543a = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(T r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.t r0 = r0.f18543a
            java.lang.Object r0 = r0.I(r1, r2)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto Lb
            return r0
        Lb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
