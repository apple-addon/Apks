package p202ja;

/* JADX INFO: renamed from: ja.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$concertSelectedLocationDisplayNameFlow$1", f = "ConcertsPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5144v extends p150gi.i implements p308oi.p<java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60992a;

    public C5144v() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            ja.v r1 = new ja.v
            r0 = 2
            r1.<init>(r0, r3)
            r1.f60992a = r2
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.String r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.String r1 = (java.lang.String) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.v r0 = (p202ja.C5144v) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.lang.Object r1 = r1.f60992a
            java.lang.String r1 = (java.lang.String) r1
            ja.r r2 = p202ja.r.f60901a
            p202ja.r.f60915p = r1
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
