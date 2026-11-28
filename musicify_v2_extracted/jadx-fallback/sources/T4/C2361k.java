package T4;

/* JADX INFO: renamed from: T4.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CachedPagingDataKt$cachedIn$5", f = "CachedPagingData.kt", l = {111}, m = "invokeSuspend")
public final class C2361k extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super androidx.paging.W<java.lang.Object>>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    @Override // p308oi.q
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super androidx.paging.W<java.lang.Object>> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            T4.k r0 = new T4.k
            r1 = 3
            r0.<init>(r1, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r1) {
            r0 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
