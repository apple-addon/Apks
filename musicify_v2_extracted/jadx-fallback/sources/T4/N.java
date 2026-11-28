package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.H<java.lang.Object, java.lang.Object> f20873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T4.D f20874b;

    public N(androidx.paging.H<java.lang.Object, java.lang.Object> r1, T4.D r2) {
            r0 = this;
            r0.<init>()
            r0.f20873a = r1
            r0.f20874b = r2
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
            r1 = this;
            T4.y r2 = (T4.C2374y) r2
            androidx.paging.H<java.lang.Object, java.lang.Object> r0 = r1.f20873a
            T4.D r1 = r1.f20874b
            java.lang.Object r1 = androidx.paging.H.b(r0, r1, r2, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto Lf
            return r1
        Lf:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
