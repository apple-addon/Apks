package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionTrackListHelper$buildTrackListFlow$2$1", f = "CollectionTrackListHelper.kt", l = {}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<D7.h, kotlin.coroutines.Continuation<? super D7.p>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f3236a;

    public n() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            E7.n r1 = new E7.n
            r0 = 2
            r1.<init>(r0, r3)
            r1.f3236a = r2
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(D7.h r1, kotlin.coroutines.Continuation<? super D7.p> r2) {
            r0 = this;
            D7.h r1 = (D7.h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            E7.n r0 = (E7.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.lang.Object r1 = r1.f3236a
            D7.h r1 = (D7.h) r1
            D7.p$b r2 = new D7.p$b
            r2.<init>(r1)
            return r2
    }
}
