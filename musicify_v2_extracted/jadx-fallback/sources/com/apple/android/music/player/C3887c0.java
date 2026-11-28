package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$onAddMediaItems$2", f = "MediaSessionCallbacks.kt", l = {383}, m = "invokeSuspend")
public final class C3887c0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.util.List<p509z3.C7059w>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f46346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f46347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3891e0 f46348d;

    public C3887c0(java.lang.String r1, android.os.Bundle r2, com.apple.android.music.player.C3891e0 r3, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3887c0> r4) {
            r0 = this;
            r0.f46346b = r1
            r0.f46347c = r2
            r0.f46348d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.player.c0 r3 = new com.apple.android.music.player.c0
            android.os.Bundle r0 = r2.f46347c
            com.apple.android.music.player.e0 r1 = r2.f46348d
            java.lang.String r2 = r2.f46346b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.util.List<p509z3.C7059w>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.c0 r0 = (com.apple.android.music.player.C3887c0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f46345a
            r2 = 0
            java.lang.String r3 = ""
            android.os.Bundle r4 = r8.f46347c
            r5 = 1
            if (r1 == 0) goto L1a
            if (r1 != r5) goto L12
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> Lb7
            goto L51
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1a:
            p020ai.r.b(r9)
            if (r4 == 0) goto L25
            java.lang.String r9 = "android.intent.extra.focus"
            java.lang.String r9 = r4.getString(r9)
        L25:
            java.lang.String r9 = r8.f46346b     // Catch: java.lang.Exception -> Lb7
            r8.f46345a = r5     // Catch: java.lang.Exception -> Lb7
            Ea.b r1 = Ea.b.f3295a     // Catch: java.lang.Exception -> Lb7
            r1.getClass()     // Catch: java.lang.Exception -> Lb7
            if (r4 == 0) goto L44
            Ea.b.l(r4)     // Catch: java.lang.Exception -> Lb7
            Ea.b$c$a r6 = Ea.b.c.Companion     // Catch: java.lang.Exception -> Lb7
            java.lang.String r7 = Ea.b.j(r4)     // Catch: java.lang.Exception -> Lb7
            if (r7 != 0) goto L3c
            r7 = r3
        L3c:
            r6.getClass()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r6 = Ea.b.c.a.a(r7)     // Catch: java.lang.Exception -> Lb7
            goto L45
        L44:
            r6 = r2
        L45:
            java.lang.String r9 = Ea.b.g(r9, r6, r4)     // Catch: java.lang.Exception -> Lb7
            r7 = 0
            java.lang.Object r9 = r1.m(r9, r6, r7, r8)     // Catch: java.lang.Exception -> Lb7
            if (r9 != r0) goto L51
            return r0
        L51:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r9     // Catch: java.lang.Exception -> Lb7
            if (r9 == 0) goto L62
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getData()     // Catch: java.lang.Exception -> Lb7
            if (r9 == 0) goto L62
            java.lang.Object r9 = p042bi.n.S(r9)     // Catch: java.lang.Exception -> Lb7
            r2 = r9
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2     // Catch: java.lang.Exception -> Lb7
        L62:
            if (r2 == 0) goto Lb1
            int r9 = r2.getContentType()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r0 = r2.getId()     // Catch: java.lang.Exception -> Lb7
            if (r0 != 0) goto L6f
            goto L70
        L6f:
            r3 = r0
        L70:
            r2.getTitle()     // Catch: java.lang.Exception -> Lb7
            r0 = 9
            if (r9 != r0) goto L89
            com.apple.android.music.model.CollectionItemView r9 = r2.toCollectionItemView(r4)     // Catch: java.lang.Exception -> Lb7
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r0 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder     // Catch: java.lang.Exception -> Lb7
            r0.<init>()     // Catch: java.lang.Exception -> Lb7
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r9 = r0.sourceItem(r9)     // Catch: java.lang.Exception -> Lb7
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r9 = r9.build()     // Catch: java.lang.Exception -> Lb7
            goto L96
        L89:
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r9 = new com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder     // Catch: java.lang.Exception -> Lb7
            java.lang.String[] r0 = new java.lang.String[]{r3}     // Catch: java.lang.Exception -> Lb7
            r9.<init>(r0)     // Catch: java.lang.Exception -> Lb7
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r9 = r9.build()     // Catch: java.lang.Exception -> Lb7
        L96:
            com.apple.android.music.player.e0 r8 = r8.f46348d     // Catch: java.lang.Exception -> Lb7
            com.apple.android.music.player.m0 r8 = r8.f46374a     // Catch: java.lang.Exception -> Lb7
            com.apple.android.music.playback.controller.MediaPlayerController r8 = r8.f46992h     // Catch: java.lang.Exception -> Lb7
            r8.prepare(r9, r5, r5)     // Catch: java.lang.Exception -> Lb7
            com.apple.android.music.player.P r8 = com.apple.android.music.player.P.f46089a     // Catch: java.lang.Exception -> Lb7
            r8.getClass()     // Catch: java.lang.Exception -> Lb7
            z3.w r8 = com.apple.android.music.player.P.d(r2)     // Catch: java.lang.Exception -> Lb7
            z3.w[] r8 = new p509z3.C7059w[]{r8}     // Catch: java.lang.Exception -> Lb7
            java.util.ArrayList r8 = p042bi.o.v(r8)     // Catch: java.lang.Exception -> Lb7
            return r8
        Lb1:
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lb7
            r8.<init>()     // Catch: java.lang.Exception -> Lb7
            return r8
        Lb7:
            r8 = move-exception
            r8.getMessage()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            return r8
    }
}
