package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext f46240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.BaseContentItem f46241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.playback.controller.MediaPlayerController f46242c;

    public /* synthetic */ U(com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r1, com.apple.android.music.player.Q r2, com.apple.android.music.model.PlaybackItem r3, com.apple.android.music.playback.controller.MediaPlayerController r4) {
            r0 = this;
            r0.<init>()
            r0.f46240a = r1
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            r0.f46241b = r3
            r0.f46242c = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r17, java.lang.Object r18) {
            r16 = this;
            r0 = r16
            r1 = r17
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2 = r18
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r3 = r0.f46240a
            java.util.Objects.toString(r3)
            if (r3 == 0) goto L22
            boolean r4 = r3.isCanceled()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L23
        L22:
            r4 = 0
        L23:
            if (r4 == 0) goto Lce
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L2d
            goto Lce
        L2d:
            com.apple.android.music.playback.controller.MediaPlayerController r4 = r0.f46242c
            int r5 = r4.getPlaybackQueueItemCount()
            com.apple.android.music.model.BaseContentItem r0 = r0.f46241b
            java.lang.String r6 = r0.getSubscriptionStoreId()
            if (r6 != 0) goto L3f
            java.lang.String r6 = r0.getId()
        L3f:
            java.lang.String r7 = r0.getCollectionId()
            if (r7 != 0) goto L49
            java.lang.String r7 = r0.getContainerId()
        L49:
            java.lang.String r8 = r0.getTitle()
            int r9 = r0.getContentType()
            r10 = 9
            if (r9 != r10) goto L57
            r9 = 3
            goto L58
        L57:
            r9 = 0
        L58:
            java.lang.String r10 = r0.getUrl()
            java.lang.String r12 = r0.getImageUrl()
            java.lang.String r13 = r0.getStationProviderName()
            java.lang.String r14 = r0.getRecommendationId()
            boolean r15 = r0.getIsMediaKindVideo()
            boolean r11 = r0 instanceof com.apple.android.music.model.RadioStation
            if (r11 == 0) goto L78
            r11 = r0
            com.apple.android.music.model.RadioStation r11 = (com.apple.android.music.model.RadioStation) r11
            boolean r11 = r11.isLiveRadio()
            goto L79
        L78:
            r11 = 0
        L79:
            com.apple.android.music.playback.model.StoreMediaItem r0 = com.apple.android.music.playback.model.StoreMediaItemConverter.fromPlaybackItem(r0)
            r17 = r4
            com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider$Builder r4 = new com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider$Builder
            r4.<init>()
            r4.setStartItemIndex(r5)
            r5 = 1
            r4.isPlaybackItem(r5)
            r4.stationId(r6)
            r4.containerId(r7)
            r4.title(r8)
            r4.containerType(r9)
            r4.itemUrl(r10)
            r4.imageUrl(r12)
            r4.stationProviderName(r13)
            r4.recommendationId(r14)
            r4.isMediaKindVideo(r15)
            r4.isLiveRadio(r11)
            java.lang.String r5 = "now_playing"
            r4.playActivityFeatureName(r5)
            r4.item(r0)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r0 = r4.build()
            java.lang.String r4 = "null cannot be cast to non-null type com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider"
            kotlin.jvm.internal.l.e(r0, r4)
            com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider r0 = (com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider) r0
            r0.setMinItemsToMaintain(r2)
            r0.setMaxQueueSizeInRequest(r1)
            r0.setCancellationContext(r3)
            r1 = 2
            r2 = r17
            r2.addQueueItems(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lce:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
