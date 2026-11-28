package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.PlayerHelper$playNext$4", f = "PlayerHelper.kt", l = {745}, m = "invokeSuspend")
public final class S0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f46218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.BaseActivity f46220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ F9.a f46222f;

    public S0(com.apple.android.music.model.CollectionItemView r1, com.apple.android.music.common.activity.BaseActivity r2, com.apple.android.music.model.CollectionItemView r3, F9.a r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f46219c = r1
            r0.f46220d = r2
            r0.f46221e = r3
            r0.f46222f = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.player.S0 r0 = new com.apple.android.music.player.S0
            com.apple.android.music.model.CollectionItemView r3 = r6.f46221e
            com.apple.android.music.model.CollectionItemView r1 = r6.f46219c
            com.apple.android.music.common.activity.BaseActivity r2 = r6.f46220d
            F9.a r4 = r6.f46222f
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f46218b = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.S0 r0 = (com.apple.android.music.player.S0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f46217a
            com.apple.android.music.common.activity.BaseActivity r2 = r5.f46220d
            com.apple.android.music.model.CollectionItemView r3 = r5.f46219c
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 != r4) goto L15
            java.lang.Object r0 = r5.f46218b
            Nj.G r0 = (Nj.G) r0
            p020ai.r.b(r6)
            goto L32
        L15:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1d:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f46218b
            Nj.G r6 = (Nj.G) r6
            r5.f46218b = r6
            r5.f46217a = r4
            r1 = 0
            java.lang.Object r1 = com.apple.android.music.utils.C4153i.b(r3, r2, r1, r4, r5)
            if (r1 != r0) goto L30
            return r0
        L30:
            r0 = r6
            r6 = r1
        L32:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            java.lang.String r1 = "<this>"
            if (r6 != 0) goto L42
            kotlin.jvm.internal.l.g(r0, r1)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L42:
            com.apple.android.music.model.CollectionItemView r6 = r5.f46221e
            boolean r6 = r6.isInLibrary()
            if (r6 == 0) goto L7b
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r6 = new com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder
            r6.<init>(r3)
            java.lang.String r2 = com.apple.android.music.player.L0.o(r2)
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r6 = r6.playActivityFeatureName(r2)
            F9.a r5 = r5.f46222f
            if (r5 == 0) goto L6a
            boolean r2 = r5.f4103a
            r6.filterOfflineContent(r2)
            int r2 = r5.f4104b
            r6.filterByContentType(r2)
            long r2 = r5.f4106d
            r6.filterById(r2)
        L6a:
            com.apple.android.music.player.L0 r5 = com.apple.android.music.player.L0.f45981a
            r5.getClass()
            boolean r5 = com.apple.android.music.player.L0.p()
            r6.isMirroringRemoteQueue(r5)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = r6.build()
            goto La5
        L7b:
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r5 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder
            r5.<init>()
            boolean r6 = r3 instanceof com.apple.android.music.model.PlaybackItem
            if (r6 == 0) goto L87
            com.apple.android.music.model.PlaybackItem r3 = (com.apple.android.music.model.PlaybackItem) r3
            goto L88
        L87:
            r3 = 0
        L88:
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r5 = r5.item(r3)
            java.lang.String r6 = com.apple.android.music.player.L0.o(r2)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r5 = r5.playActivityFeatureName(r6)
            com.apple.android.music.player.L0 r6 = com.apple.android.music.player.L0.f45981a
            r6.getClass()
            boolean r6 = com.apple.android.music.player.L0.p()
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r5 = r5.isMirroringRemoteQueue(r6)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r5 = r5.build()
        La5:
            if (r5 != 0) goto Lad
            kotlin.jvm.internal.l.g(r0, r1)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lad:
            com.apple.android.music.player.L0 r6 = com.apple.android.music.player.L0.f45981a
            r0 = 3
            com.apple.android.music.player.L0.a(r6, r5, r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
