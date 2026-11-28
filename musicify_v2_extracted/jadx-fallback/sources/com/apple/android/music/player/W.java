package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaPlaybackService$handleLogout$1", f = "MediaPlaybackService.kt", l = {266}, m = "invokeSuspend")
public final class W extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.MediaPlaybackService f46285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.playback.controller.MediaPlayerController f46286c;

    public W(com.apple.android.music.player.MediaPlaybackService r1, com.apple.android.music.playback.controller.MediaPlayerController r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.W> r3) {
            r0 = this;
            r0.f46285b = r1
            r0.f46286c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.player.W r2 = new com.apple.android.music.player.W
            com.apple.android.music.player.MediaPlaybackService r0 = r1.f46285b
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46286c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.W r0 = (com.apple.android.music.player.W) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f46284a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L2a
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            com.apple.android.music.player.MediaPlaybackService r4 = r3.f46285b
            com.apple.android.music.player.m0 r4 = r4.f46073Q
            if (r4 == 0) goto L2d
            r3.f46284a = r2
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r3.f46286c
            r2 = 0
            java.lang.Object r3 = r4.h(r1, r2, r3)
            if (r3 != r0) goto L2a
            return r0
        L2a:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L2d:
            java.lang.String r3 = "mediaSessionManager"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
    }
}
