package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.MulticastedPagingData$asPagingData$2", f = "CachedPagingData.kt", l = {53}, m = "invokeSuspend")
public final class F extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super androidx.paging.C<java.lang.Object>>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T4.G<java.lang.Object> f20848a;

    public F(T4.G<java.lang.Object> r1, kotlin.coroutines.Continuation<? super T4.F> r2) {
            r0 = this;
            r0.f20848a = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super androidx.paging.C<java.lang.Object>> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            T4.F r1 = new T4.F
            T4.G<java.lang.Object> r0 = r0.f20848a
            r1.<init>(r0, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.lang.Object r0 = r1.invokeSuspend(r0)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            T4.G<java.lang.Object> r1 = r1.f20848a
            r1.getClass()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
