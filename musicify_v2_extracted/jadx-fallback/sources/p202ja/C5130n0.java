package p202ja;

/* JADX INFO: renamed from: ja.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$lyricsTranslationsBubbleTipDismissedFlow$1", f = "LyricsPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5130n0 extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f60892a;

    public C5130n0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            ja.n0 r1 = new ja.n0
            r0 = 2
            r1.<init>(r0, r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r1.f60892a = r2
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.booleanValue()
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.n0 r0 = (p202ja.C5130n0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            boolean r1 = r1.f60892a
            ja.i0 r2 = p202ja.C5120i0.f60834a
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            p202ja.C5120i0.f60847o = r1
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
