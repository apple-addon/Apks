package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.lazy.LazyListState$scrollToItem$2", f = "LazyListState.kt", l = {}, m = "invokeSuspend", v = 1)
public final class M extends p150gi.i implements p308oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U.L f21631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f21633c;

    public M(U.L r1, int r2, int r3, kotlin.coroutines.Continuation<? super U.M> r4) {
            r0 = this;
            r0.f21631a = r1
            r0.f21632b = r2
            r0.f21633c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            U.M r3 = new U.M
            int r0 = r2.f21632b
            int r1 = r2.f21633c
            U.L r2 = r2.f21631a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O.O0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O.O0 r1 = (O.O0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            U.M r0 = (U.M) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            int r3 = r2.f21633c
            r0 = 1
            U.L r1 = r2.f21631a
            int r2 = r2.f21632b
            r1.l(r2, r3, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
