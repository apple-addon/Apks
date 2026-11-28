package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$CastSessionManagerListener$onSessionSuspended$1", f = "MediaSessionManager.kt", l = {}, m = "invokeSuspend")
public final class C3944l0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3946m0.a f46977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3946m0 f46978b;

    public C3944l0(com.apple.android.music.player.C3946m0.a r1, com.apple.android.music.player.C3946m0 r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3944l0> r3) {
            r0 = this;
            r0.f46977a = r1
            r0.f46978b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.player.l0 r2 = new com.apple.android.music.player.l0
            com.apple.android.music.player.m0$a r0 = r1.f46977a
            com.apple.android.music.player.m0 r1 = r1.f46978b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.l0 r0 = (com.apple.android.music.player.C3944l0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            com.apple.android.music.player.m0$a r2 = r1.f46977a
            java.lang.String r0 = r2.f47009a
            r0 = 1
            r2.f47010b = r0
            com.apple.android.music.player.m0 r1 = r1.f46978b
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            boolean r2 = r1 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            if (r2 == 0) goto L17
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r1 = (com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController) r1
            goto L18
        L17:
            r1 = 0
        L18:
            if (r1 == 0) goto L1d
            r1.onSessionSuspended()
        L1d:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
