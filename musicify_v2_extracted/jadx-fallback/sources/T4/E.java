package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.MulticastedPagingData$asPagingData$1", f = "CachedPagingData.kt", l = {51}, m = "invokeSuspend")
public final class E extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super androidx.paging.C<java.lang.Object>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T4.G<java.lang.Object> f20847a;

    public E(T4.G<java.lang.Object> r1, kotlin.coroutines.Continuation<? super T4.E> r2) {
            r0 = this;
            r0.f20847a = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            T4.E r1 = new T4.E
            T4.G<java.lang.Object> r0 = r0.f20847a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super androidx.paging.C<java.lang.Object>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            T4.E r0 = (T4.E) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            T4.G<java.lang.Object> r1 = r1.f20847a
            r1.getClass()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
