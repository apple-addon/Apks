package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshotState$consumePrependGenerationIdAsFlow$1", f = "PageFetcherSnapshotState.kt", l = {}, m = "invokeSuspend")
public final class U extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super java.lang.Integer>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.N<java.lang.Object, java.lang.Object> f20909a;

    public U(androidx.paging.N<java.lang.Object, java.lang.Object> r1, kotlin.coroutines.Continuation<? super T4.U> r2) {
            r0 = this;
            r0.f20909a = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            T4.U r1 = new T4.U
            androidx.paging.N<java.lang.Object, java.lang.Object> r0 = r0.f20909a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.Integer> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            T4.U r0 = (T4.U) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            androidx.paging.N<java.lang.Object, java.lang.Object> r1 = r1.f20909a
            Pj.c r2 = r1.f32589i
            int r1 = r1.f32587g
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r1)
            r2.e(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
