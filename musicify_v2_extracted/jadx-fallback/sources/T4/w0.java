package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.SuspendingPagingSourceFactory$create$2", f = "SuspendingPagingSourceFactory.kt", l = {}, m = "invokeSuspend")
public final class w0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super androidx.paging.b0<java.lang.Object, java.lang.Object>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T4.x0<java.lang.Object, java.lang.Object> f21133a;

    public w0(T4.x0<java.lang.Object, java.lang.Object> r1, kotlin.coroutines.Continuation<? super T4.w0> r2) {
            r0 = this;
            r0.f21133a = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            T4.w0 r1 = new T4.w0
            T4.x0<java.lang.Object, java.lang.Object> r0 = r0.f21133a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super androidx.paging.b0<java.lang.Object, java.lang.Object>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            T4.w0 r0 = (T4.w0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            T4.x0<java.lang.Object, java.lang.Object> r1 = r1.f21133a
            androidx.paging.i r1 = r1.f21136b
            java.lang.Object r1 = r1.invoke()
            return r1
    }
}
