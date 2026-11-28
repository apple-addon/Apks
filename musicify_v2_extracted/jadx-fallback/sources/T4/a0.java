package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.Pager$flow$2", f = "Pager.kt", l = {}, m = "invokeSuspend")
public final class a0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super androidx.paging.b0<java.lang.Object, java.lang.Object>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E7.m f20924a;

    public a0(E7.m r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f20924a = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            T4.a0 r0 = new T4.a0
            E7.m r1 = r1.f20924a
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super androidx.paging.b0<java.lang.Object, java.lang.Object>> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            T4.a0 r0 = (T4.a0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            E7.m r1 = r1.f20924a
            java.lang.Object r1 = r1.invoke()
            return r1
    }
}
