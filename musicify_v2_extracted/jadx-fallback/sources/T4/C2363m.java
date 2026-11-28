package T4;

/* JADX INFO: renamed from: T4.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2363m<T> implements Qj.InterfaceC1833h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pj.w<T> f21018a;

    public C2363m(Pj.w<? super T> r2) {
            r1 = this;
            java.lang.String r0 = "channel"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f21018a = r2
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(T r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.w<T> r0 = r0.f21018a
            java.lang.Object r0 = r0.I(r1, r2)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto Lb
            return r0
        Lb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
