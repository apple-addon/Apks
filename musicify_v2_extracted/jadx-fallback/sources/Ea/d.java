package Ea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f3317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> f3318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f3319c;

    public d(java.lang.String r1, kotlin.jvm.internal.F<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f3317a = r1
            r0.f3318b = r2
            r0.f3319c = r3
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            r8 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r9
            r10 = 0
            if (r9 == 0) goto La
            java.lang.Integer r0 = r9.getQueryCmdStatus()
            goto Lb
        La:
            r0 = r10
        Lb:
            if (r0 != 0) goto Le
            goto L14
        Le:
            int r1 = r0.intValue()
            if (r1 == 0) goto L1f
        L14:
            if (r0 != 0) goto L18
            goto La2
        L18:
            int r0 = r0.intValue()
            r1 = -1
            if (r0 != r1) goto La2
        L1f:
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getData()
            if (r9 == 0) goto La2
            kotlin.jvm.internal.b r9 = D1.c.s(r9)
        L29:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r0 = r9.next()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.util.Map r1 = r0.getRelationships()
            if (r1 == 0) goto L4a
            java.lang.String r2 = "tracks"
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L4a
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            goto L4b
        L4a:
            r1 = r10
        L4b:
            Ea.b r2 = Ea.b.f3295a
            r0.getId()
            r0.getTitle()
            r0.getType()
            if (r1 == 0) goto L5e
            int r0 = r1.length
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r0)
        L5e:
            if (r1 == 0) goto L29
            int r0 = r1.length
            r2 = 0
            r3 = r2
        L63:
            if (r2 >= r0) goto L29
            r4 = r1[r2]
            int r5 = r3 + 1
            Ea.b r6 = Ea.b.f3295a
            java.lang.String r6 = r4.getId()
            java.lang.String r7 = r8.f3317a
            kotlin.jvm.internal.l.c(r7, r6)
            r4.getId()
            r4.getTitle()
            java.lang.String r4 = r4.getId()
            boolean r4 = kotlin.jvm.internal.l.c(r7, r4)
            if (r4 == 0) goto L9e
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r9 = new com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder
            java.lang.String r10 = r8.f3319c
            java.lang.String[] r10 = new java.lang.String[]{r10}
            r9.<init>(r10)
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r9 = r9.startItemIndex(r3)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r9 = r9.build()
            kotlin.jvm.internal.F<com.apple.android.music.playback.queue.PlaybackQueueItemProvider> r8 = r8.f3318b
            r8.f62969a = r9
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L9e:
            int r2 = r2 + 1
            r3 = r5
            goto L63
        La2:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
