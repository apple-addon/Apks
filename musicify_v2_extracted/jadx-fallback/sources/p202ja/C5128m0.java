package p202ja;

/* JADX INFO: renamed from: ja.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$lyricsLargerTextOptionFlow$2", f = "LyricsPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5128m0 extends p150gi.i implements p308oi.p<com.apple.android.music.player.O, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60888a;

    public C5128m0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            ja.m0 r1 = new ja.m0
            r0 = 2
            r1.<init>(r0, r3)
            r1.f60888a = r2
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(com.apple.android.music.player.O r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            com.apple.android.music.player.O r1 = (com.apple.android.music.player.O) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.m0 r0 = (p202ja.C5128m0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.lang.Object r1 = r1.f60888a
            com.apple.android.music.player.O r1 = (com.apple.android.music.player.O) r1
            ja.i0 r2 = p202ja.C5120i0.f60834a
            p202ja.C5120i0.f60850r = r1
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
