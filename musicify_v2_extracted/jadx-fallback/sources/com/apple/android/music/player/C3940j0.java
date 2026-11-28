package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$CastSessionManagerListener$onSessionResumed$1", f = "MediaSessionManager.kt", l = {}, m = "invokeSuspend")
public final class C3940j0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3946m0.a f46970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3946m0 f46971b;

    public C3940j0(com.apple.android.music.player.C3946m0.a r1, com.apple.android.music.player.C3946m0 r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3940j0> r3) {
            r0 = this;
            r0.f46970a = r1
            r0.f46971b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.player.j0 r2 = new com.apple.android.music.player.j0
            com.apple.android.music.player.m0$a r0 = r1.f46970a
            com.apple.android.music.player.m0 r1 = r1.f46971b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.j0 r0 = (com.apple.android.music.player.C3940j0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            com.apple.android.music.player.m0$a r2 = r1.f46970a
            r0 = 0
            r2.f47010b = r0
            java.lang.String r2 = r2.f47009a
            com.apple.android.music.player.m0 r1 = r1.f46971b
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r1.f46992h
            java.util.Objects.toString(r2)
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r1.f46992h
            boolean r0 = r2 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            if (r0 == 0) goto L1c
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r2 = (com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController) r2
            goto L1d
        L1c:
            r2 = 0
        L1d:
            if (r2 == 0) goto L23
            r2.sendBag()
            goto L26
        L23:
            com.apple.android.music.player.C3946m0.a(r1)
        L26:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
