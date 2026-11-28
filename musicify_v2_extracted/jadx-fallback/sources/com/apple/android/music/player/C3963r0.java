package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$switchController$2", f = "MediaSessionManager.kt", l = {}, m = "invokeSuspend")
public final class C3963r0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3946m0 f47063a;

    public C3963r0(com.apple.android.music.player.C3946m0 r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3963r0> r2) {
            r0 = this;
            r0.f47063a = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.player.r0 r1 = new com.apple.android.music.player.r0
            com.apple.android.music.player.m0 r0 = r0.f47063a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.r0 r0 = (com.apple.android.music.player.C3963r0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            com.apple.android.music.player.m0 r1 = r1.f47063a
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
