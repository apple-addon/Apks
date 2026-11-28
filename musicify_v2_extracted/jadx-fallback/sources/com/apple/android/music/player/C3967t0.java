package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$switchToLocalController$1", f = "MediaSessionManager.kt", l = {529}, m = "invokeSuspend")
public final class C3967t0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.playback.controller.MediaPlayerController f47079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f47081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3946m0 f47082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueItemProvider f47083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f47084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f47085h;

    public C3967t0(boolean r1, com.apple.android.music.player.C3946m0 r2, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3, int r4, int r5, kotlin.coroutines.Continuation r6) {
            r0 = this;
            r0.f47081d = r1
            r0.f47082e = r2
            r0.f47083f = r3
            r0.f47084g = r4
            r0.f47085h = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.android.music.player.t0 r0 = new com.apple.android.music.player.t0
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = r7.f47083f
            int r4 = r7.f47084g
            boolean r1 = r7.f47081d
            com.apple.android.music.player.m0 r2 = r7.f47082e
            int r5 = r7.f47085h
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.t0 r0 = (com.apple.android.music.player.C3967t0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f47080c
            r2 = 1
            r3 = 0
            com.apple.android.music.player.m0 r4 = r7.f47082e
            if (r1 == 0) goto L1c
            if (r1 != r2) goto L14
            int r0 = r7.f47078a
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r7.f47079b
            p020ai.r.b(r8)
            goto L4b
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1c:
            p020ai.r.b(r8)
            com.apple.android.music.playback.controller.MediaPlayerController r8 = r4.f46992h
            boolean r1 = r8 instanceof Y9.f
            if (r1 != 0) goto L2c
            boolean r1 = r8 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            if (r1 == 0) goto L2a
            goto L2c
        L2a:
            r1 = r3
            goto L2d
        L2c:
            r1 = r2
        L2d:
            if (r1 == 0) goto L4d
            android.os.Handler r8 = r4.f46985a
            com.apple.android.music.playback.controller.MediaPlayerController r8 = com.apple.android.music.playback.controller.MediaPlayerControllerFactory.createLocalController(r8)
            com.apple.android.music.playback.RecentlyPlayedMediaProvider r5 = r4.f46995k
            r8.addListener(r5)
            r7.f47079b = r8
            r7.f47078a = r1
            r7.f47080c = r2
            boolean r5 = r7.f47081d
            java.lang.Object r5 = r4.h(r8, r5, r7)
            if (r5 != r0) goto L49
            return r0
        L49:
            r0 = r1
            r1 = r8
        L4b:
            r8 = r1
            r1 = r0
        L4d:
            kotlin.jvm.internal.l.d(r8)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r7.f47083f
            if (r0 == 0) goto L63
            r5 = -1
            int r6 = r7.f47085h
            int r7 = r7.f47084g
            if (r7 == r5) goto L5f
            r8.prepare(r0, r6, r2, r7)
            goto L66
        L5f:
            r8.prepare(r0, r6, r2)
            goto L66
        L63:
            r8.restoreState(r2, r3)
        L66:
            if (r1 == 0) goto L9a
            Y9.f r7 = r4.f46993i
            if (r7 == 0) goto L6f
            r7.release()
        L6f:
            r7 = 0
            r4.f46993i = r7
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            J4.A1$b r8 = r4.f46986b
            if (r8 == 0) goto L84
            J4.G2 r8 = r8.f8937a
            android.os.Bundle r8 = r8.f8076D
            if (r8 == 0) goto L84
            r7.putAll(r8)
        L84:
            java.lang.String r8 = "com.apple.android.music.EXTRA_REMOTE_PARTY_CONNECTED"
            r7.putBoolean(r8, r3)
            java.lang.String r8 = "com.apple.android.music.IS_REMOTE_PLAYBACK"
            r7.remove(r8)
            java.lang.String r8 = "com.apple.android.music.EXTRA_REMOTE_PARTY_ROUTE_TYPE"
            r7.remove(r8)
            J4.A1$b r8 = r4.f46986b
            if (r8 == 0) goto L9a
            r8.e(r7)
        L9a:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
