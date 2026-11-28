package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaPlaybackService$handleIntent$4", f = "MediaPlaybackService.kt", l = {220}, m = "invokeSuspend")
public final class V extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.MediaPlaybackService f46245b;

    public V(com.apple.android.music.player.MediaPlaybackService r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.V> r2) {
            r0 = this;
            r0.f46245b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.player.V r1 = new com.apple.android.music.player.V
            com.apple.android.music.player.MediaPlaybackService r0 = r0.f46245b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.V r0 = (com.apple.android.music.player.V) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f46244a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L36
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            com.apple.android.music.player.MediaPlaybackService r5 = r4.f46245b
            com.apple.android.music.player.m0 r1 = r5.f46073Q
            r3 = 0
            if (r1 == 0) goto L3f
            android.os.Handler r5 = r5.f46075x
            if (r5 == 0) goto L39
            com.apple.android.music.playback.controller.MediaPlayerController r5 = com.apple.android.music.playback.controller.MediaPlayerControllerFactory.createLocalController(r5)
            java.lang.String r3 = "createLocalController(...)"
            kotlin.jvm.internal.l.f(r5, r3)
            r4.f46244a = r2
            r2 = 0
            java.lang.Object r4 = r1.h(r5, r2, r4)
            if (r4 != r0) goto L36
            return r0
        L36:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L39:
            java.lang.String r4 = "serviceHandler"
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L3f:
            java.lang.String r4 = "mediaSessionManager"
            kotlin.jvm.internal.l.m(r4)
            throw r3
    }
}
