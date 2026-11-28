package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$onSetMediaItems$1", f = "MediaSessionCallbacks.kt", l = {336}, m = "invokeSuspend")
public final class C3934g0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super J4.C1452q2.f>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3891e0 f46921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p509z3.C7059w f46922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f46923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f46924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f46925f;

    public C3934g0(com.apple.android.music.player.C3891e0 r1, p509z3.C7059w r2, int r3, int r4, long r5, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3934g0> r7) {
            r0 = this;
            r0.f46921b = r1
            r0.f46922c = r2
            r0.f46923d = r3
            r0.f46924e = r4
            r0.f46925f = r5
            r1 = 2
            r0.<init>(r1, r7)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            com.apple.android.music.player.g0 r0 = new com.apple.android.music.player.g0
            int r4 = r8.f46924e
            long r5 = r8.f46925f
            com.apple.android.music.player.e0 r1 = r8.f46921b
            z3.w r2 = r8.f46922c
            int r3 = r8.f46923d
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r7)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super J4.C1452q2.f> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.g0 r0 = (com.apple.android.music.player.C3934g0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            r0 = 1
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r10.f46920a
            z3.w r3 = r10.f46922c
            com.apple.android.music.player.e0 r4 = r10.f46921b
            java.lang.String r5 = r3.f86989a
            if (r2 == 0) goto L1b
            if (r2 != r0) goto L13
            p020ai.r.b(r11)
            goto L4c
        L13:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1b:
            p020ai.r.b(r11)
            com.apple.android.music.player.m0 r11 = r4.f46374a
            com.apple.android.music.playback.BrowserMediaProvider[] r11 = r11.l
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r6 = r11.length
            r7 = 0
        L29:
            if (r7 >= r6) goto L36
            r8 = r11[r7]
            boolean r9 = r8 instanceof com.apple.android.music.playback.PlaybackMediaIdHandler
            if (r9 == 0) goto L34
            r2.add(r8)
        L34:
            int r7 = r7 + r0
            goto L29
        L36:
            java.lang.Object r11 = p042bi.v.d0(r2)
            com.apple.android.music.playback.PlaybackMediaIdHandler r11 = (com.apple.android.music.playback.PlaybackMediaIdHandler) r11
            if (r11 == 0) goto L51
            java.lang.String r2 = "mediaId"
            kotlin.jvm.internal.l.f(r5, r2)
            r10.f46920a = r0
            java.lang.Object r11 = r11.createProviderForMediaId(r5, r10)
            if (r11 != r1) goto L4c
            return r1
        L4c:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r11 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r11
            if (r11 == 0) goto L51
            goto L5e
        L51:
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r11 = new com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder
            java.lang.String[] r1 = new java.lang.String[]{r5}
            r11.<init>(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r11 = r11.build()
        L5e:
            com.apple.android.music.player.m0 r1 = r4.f46374a
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            int r2 = r10.f46923d
            int r4 = r10.f46924e
            r1.prepare(r11, r2, r0, r4)
            J4.q2$f r11 = new J4.q2$f
            java.util.List r0 = Bd.c.l(r3)
            long r1 = r10.f46925f
            r11.<init>(r0, r4, r1)
            return r11
    }
}
