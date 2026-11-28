package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.SearchPreferencesManager$searchNonsubUpsellCloseTimeFlow$1", f = "SearchPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class R0 extends p150gi.i implements p308oi.p<java.lang.Long, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ long f60550a;

    public R0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            ja.R0 r1 = new ja.R0
            r0 = 2
            r1.<init>(r0, r3)
            java.lang.Number r2 = (java.lang.Number) r2
            long r2 = r2.longValue()
            r1.f60550a = r2
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Long r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            java.lang.Number r3 = (java.lang.Number) r3
            long r0 = r3.longValue()
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            kotlin.coroutines.Continuation r2 = r2.create(r3, r4)
            ja.R0 r2 = (p202ja.R0) r2
            kotlin.Unit r3 = kotlin.Unit.f62964a
            java.lang.Object r2 = r2.invokeSuspend(r3)
            return r2
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            long r1 = r1.f60550a
            ja.M0 r0 = p202ja.M0.f60526a
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r1)
            p202ja.M0.f60531f = r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
