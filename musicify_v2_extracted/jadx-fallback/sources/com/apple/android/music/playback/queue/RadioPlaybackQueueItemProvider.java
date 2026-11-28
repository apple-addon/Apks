package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RadioPlaybackQueueItemProvider extends com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider {
    public static final android.os.Parcelable.Creator<com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider> CREATOR = null;
    private static final java.lang.String LOG_TAG = "RadioPlaybackQueue";
    private static final long serialVersionUID = 3;
    byte[] adamIdBlob;
    private Nj.InterfaceC1721r0 favoriteListenerJob;
    byte[] jingleBlob;
    private com.apple.android.music.model.RadioStation station;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder {
        private com.apple.android.music.model.CollectionItemView sourceItem;

        public Builder() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder
        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider build() {
                r4 = this;
                com.apple.android.music.model.CollectionItemView r0 = r4.sourceItem
                r1 = 0
                if (r0 != 0) goto Lb
                com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider r0 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider
                r0.<init>(r4, r1)
                return r0
            Lb:
                boolean r2 = r0 instanceof com.apple.android.music.model.PlaybackItem
                if (r2 == 0) goto L45
                com.apple.android.music.model.PlaybackItem r0 = (com.apple.android.music.model.PlaybackItem) r0
                r2 = 1
                super.isPlaybackItem(r2)
                java.lang.String r2 = r0.getSubscriptionStoreId()
                if (r2 == 0) goto L1f
                super.stationId(r2)
                goto L28
            L1f:
                com.apple.android.music.model.CollectionItemView r2 = r4.sourceItem
                java.lang.String r2 = r2.getId()
                super.stationId(r2)
            L28:
                java.lang.String r2 = r0.getContainerId()
                if (r2 != 0) goto L36
                java.lang.String r2 = r0.getCollectionId()
                super.containerId(r2)
                goto L3d
            L36:
                java.lang.String r2 = r0.getContainerId()
                super.containerId(r2)
            L3d:
                java.lang.String r0 = r0.getCollectionName()
                super.title(r0)
                goto L55
            L45:
                java.lang.String r0 = r0.getId()
                super.stationId(r0)
                com.apple.android.music.model.CollectionItemView r0 = r4.sourceItem
                java.lang.String r0 = r0.getTitle()
                super.title(r0)
            L55:
                com.apple.android.music.model.CollectionItemView r0 = r4.sourceItem
                int r0 = r0.getContentType()
                r2 = 9
                r3 = 3
                if (r0 != r2) goto L63
                super.containerType(r3)
            L63:
                com.apple.android.music.model.CollectionItemView r0 = r4.sourceItem
                java.lang.String r0 = r0.getUrl()
                super.itemUrl(r0)
                com.apple.android.music.model.CollectionItemView r0 = r4.sourceItem
                java.lang.String r0 = r0.getImageUrl()
                super.imageUrl(r0)
                com.apple.android.music.model.CollectionItemView r0 = r4.sourceItem
                java.lang.String r0 = r0.getStationProviderName()
                super.stationProviderName(r0)
                com.apple.android.music.model.CollectionItemView r0 = r4.sourceItem
                java.lang.String r0 = r0.getRecommendationId()
                super.recommendationId(r0)
                com.apple.android.music.model.CollectionItemView r0 = r4.sourceItem
                boolean r0 = r0.getIsMediaKindVideo()
                super.isMediaKindVideo(r0)
                com.apple.android.music.model.CollectionItemView r0 = r4.sourceItem
                boolean r2 = r0 instanceof com.apple.android.music.model.RadioStation
                if (r2 == 0) goto L9f
                com.apple.android.music.model.RadioStation r0 = (com.apple.android.music.model.RadioStation) r0
                boolean r0 = r0.isLiveRadio()
                super.isLiveRadio(r0)
            L9f:
                int r0 = r4.containerType
                if (r0 == r3) goto Lb5
                boolean r0 = r4.continuePlayback
                if (r0 == 0) goto Lb5
                boolean r0 = r4.isPlaybackItem
                if (r0 == 0) goto Lb5
                com.apple.android.music.model.CollectionItemView r0 = r4.sourceItem
                com.apple.android.music.model.PlaybackItem r0 = (com.apple.android.music.model.PlaybackItem) r0
                com.apple.android.music.playback.model.StoreMediaItem r0 = com.apple.android.music.playback.model.StoreMediaItemConverter.fromPlaybackItem(r0)
                r4.sourceMediaItem = r0
            Lb5:
                com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider r0 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider
                r0.<init>(r4, r1)
                return r0
        }

        public com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider.Builder sourceItem(com.apple.android.music.model.CollectionItemView r1) {
                r0 = this;
                r0.sourceItem = r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class FetchMetaDataTask implements java.lang.Runnable {
        final byte[] adamIdBlob;
        final /* synthetic */ com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider this$0;

        public FetchMetaDataTask(com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider r1, byte[] r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.adamIdBlob = r2
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r1 = this;
                com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider r0 = r1.this$0
                byte[] r1 = r1.adamIdBlob
                com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider.h(r0, r1)
                return
        }
    }

    static {
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$1 r0 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$1
            r0.<init>()
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider.CREATOR = r0
            return
    }

    public RadioPlaybackQueueItemProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    private RadioPlaybackQueueItemProvider(android.os.Parcel r1) {
            r0 = this;
            r0.<init>(r1)
            java.io.Serializable r1 = r1.readSerializable()
            com.apple.android.music.model.RadioStation r1 = (com.apple.android.music.model.RadioStation) r1
            r0.station = r1
            return
    }

    public /* synthetic */ RadioPlaybackQueueItemProvider(android.os.Parcel r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private RadioPlaybackQueueItemProvider(com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider.Builder r4) {
            r3 = this;
            r3.<init>(r4)
            com.apple.android.music.model.RadioStation r0 = new com.apple.android.music.model.RadioStation
            r0.<init>()
            r3.station = r0
            int r1 = r4.containerType
            r2 = 3
            if (r1 != r2) goto L45
            java.lang.String r1 = r4.stationId
            r0.setId(r1)
            com.apple.android.music.model.RadioStation r0 = r3.station
            java.lang.String r1 = r4.title
            r0.setTitle(r1)
            com.apple.android.music.model.RadioStation r0 = r3.station
            java.lang.String r1 = r4.url
            r0.setUrl(r1)
            com.apple.android.music.model.RadioStation r0 = r3.station
            java.lang.String r1 = r4.imageUrl
            r0.setImageUrl(r1)
            com.apple.android.music.model.RadioStation r0 = r3.station
            java.lang.String r1 = r4.stationProviderName
            r0.setStationProviderName(r1)
            com.apple.android.music.model.RadioStation r0 = r3.station
            java.lang.String r1 = r4.recommendationId
            r0.setRecommendationId(r1)
            com.apple.android.music.model.RadioStation r0 = r3.station
            boolean r1 = r4.isMediaKindVideo
            r0.setIsMediaKindVideo(r1)
            com.apple.android.music.model.RadioStation r3 = r3.station
            boolean r4 = r4.isLiveRadio
            r3.setIsLiveRadio(r4)
        L45:
            return
    }

    public /* synthetic */ RadioPlaybackQueueItemProvider(com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider.Builder r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider r0, com.apple.android.music.common.v0 r1) {
            kotlin.Unit r0 = r0.lambda$listenForEntityChangeNotifications$0(r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider r0, com.apple.android.music.playback.model.RadioMediaItem r1, com.apple.android.music.playback.model.StoreMediaItem r2, kotlin.Unit r3) {
            kotlin.Unit r0 = r0.lambda$fetchStoreMetadata$1(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider r0, com.apple.android.music.playback.model.RadioMediaItem r1, com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse r2) {
            kotlin.Unit r0 = r0.lambda$fetchStoreMetadata$3(r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(java.lang.Throwable r0) {
            kotlin.Unit r0 = lambda$fetchStoreMetadata$2(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit f(java.lang.Throwable r0) {
            kotlin.Unit r0 = lambda$fetchStoreMetadata$4(r0)
            return r0
    }

    private void fetchStoreMetadata(byte[] r4) {
            r3 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r3.playerContext
            boolean r0 = r0.canMakeNetworkRequestWithCurrentConditions()
            if (r0 != 0) goto L9
            goto L24
        L9:
            monitor-enter(r3)
            com.apple.android.music.playback.model.RadioMediaItem r0 = r3.streamItem     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            D1.v.e()     // Catch: java.lang.Exception -> L24
            Y9.h r1 = new Y9.h     // Catch: java.lang.Exception -> L24
            r2 = 2
            r1.<init>(r3, r2, r0)     // Catch: java.lang.Exception -> L24
            Sb.O4 r3 = new Sb.O4     // Catch: java.lang.Exception -> L24
            r0 = 3
            r3.<init>(r0)     // Catch: java.lang.Exception -> L24
            Pb.b r0 = new Pb.b     // Catch: java.lang.Exception -> L24
            r0.<init>(r1, r3)     // Catch: java.lang.Exception -> L24
            Ib.b.a(r4, r0)     // Catch: java.lang.Exception -> L24
        L24:
            return
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider r0, byte[] r1) {
            r0.fetchStoreMetadata(r1)
            return
    }

    private /* synthetic */ kotlin.Unit lambda$fetchStoreMetadata$1(com.apple.android.music.playback.model.RadioMediaItem r1, com.apple.android.music.playback.model.StoreMediaItem r2, kotlin.Unit r3) {
            r0 = this;
            monitor-enter(r0)
            com.apple.android.music.playback.model.RadioMediaItem r3 = r0.streamItem     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L1c
            com.apple.android.music.playback.model.RadioMediaItem r3 = r0.streamItem     // Catch: java.lang.Throwable -> L1a
            if (r3 != r1) goto L1c
            com.apple.android.music.playback.model.RadioMediaItem r1 = r0.streamItem     // Catch: java.lang.Throwable -> L1a
            r1.updateStoreMetadata(r2)     // Catch: java.lang.Throwable -> L1a
            android.os.Handler r1 = r0.eventHandler     // Catch: java.lang.Throwable -> L1a
            r2 = 4
            r3 = 0
            android.os.Message r1 = r1.obtainMessage(r2, r3, r3)     // Catch: java.lang.Throwable -> L1a
            r1.sendToTarget()     // Catch: java.lang.Throwable -> L1a
            goto L1c
        L1a:
            r1 = move-exception
            goto L20
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r1
    }

    private static /* synthetic */ kotlin.Unit lambda$fetchStoreMetadata$2(java.lang.Throwable r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private kotlin.Unit lambda$fetchStoreMetadata$3(com.apple.android.music.playback.model.RadioMediaItem r3, com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse r4) {
            r2 = this;
            com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse$Companion r0 = com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse.Companion
            java.util.Map r4 = r0.getFirstTrackMetadata(r4)
            if (r4 != 0) goto Lb
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        Lb:
            com.apple.android.music.playback.model.StoreMediaItemRadioMapParser r0 = com.apple.android.music.playback.model.StoreMediaItemRadioMapParser.INSTANCE
            com.apple.android.music.playback.model.StoreMediaItem r4 = r0.deserializeFromMap(r4)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r4)
            com.apple.android.music.playback.queue.h r1 = new com.apple.android.music.playback.queue.h
            r1.<init>(r2, r3, r4)
            K.D r2 = new K.D
            r3 = 4
            r2.<init>(r3)
            Pb.b r3 = new Pb.b
            r3.<init>(r1, r2)
            java.lang.String r2 = "songs"
            com.apple.android.music.playback.queue.UtilsKt.enrichMediaItems(r2, r0, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static /* synthetic */ kotlin.Unit lambda$fetchStoreMetadata$4(java.lang.Throwable r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private kotlin.Unit lambda$listenForEntityChangeNotifications$0(com.apple.android.music.common.v0 r7) {
            r6 = this;
            com.apple.android.music.playback.model.RadioMediaItem r0 = r6.streamItem
            r1 = 4
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L11
            android.os.Handler r6 = r6.eventHandler
            android.os.Message r6 = r6.obtainMessage(r1, r3, r3)
            r6.sendToTarget()
            return r2
        L11:
            int r0 = r7.f41791b
            java.lang.String r7 = r7.f41790a
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r6.playbackQueueManager
            int r4 = r0.getCurrentIndex()
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getItemAtIndex(r4)
            if (r0 == 0) goto L8f
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r0.getItem()
            if (r4 != 0) goto L28
            goto L8f
        L28:
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r0.getItem()
            java.lang.String r4 = r4.getPlaybackStoreId()
            if (r4 == 0) goto L52
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r0.getItem()
            java.lang.String r4 = r4.getPlaybackStoreId()
            boolean r4 = r4.equals(r7)
            if (r4 == 0) goto L52
            long r4 = r0.getPlaybackQueueId()
            int r7 = com.apple.android.music.playback.queue.LocalPlaybackQueueManager.providerIndex(r4)
            android.os.Handler r6 = r6.eventHandler
            android.os.Message r6 = r6.obtainMessage(r1, r7, r3)
            r6.sendToTarget()
            return r2
        L52:
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r0.getItem()
            java.lang.String r6 = r6.getPlaybackStoreId()
            if (r6 != 0) goto L8f
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r0.getItem()
            java.lang.Class r6 = r6.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RadioPlaybackQueue listenForEntityChangeNotifications(): no ID for currentItem during favorite event of "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = " item "
            r0.append(r6)
            r0.append(r7)
            java.lang.String r6 = r0.toString()
            java.lang.Exception r7 = new java.lang.Exception
            r7.<init>(r6)
            r7.toString()
            com.google.firebase.crashlytics.FirebaseCrashlytics r6 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r6 == 0) goto L8f
            com.google.firebase.crashlytics.FirebaseCrashlytics r6 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r6.recordException(r7)
        L8f:
            return r2
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean canAddToPlaybackQueue(int r1) {
            r0 = this;
            boolean r1 = super.canAddToPlaybackQueue(r1)
            if (r1 == 0) goto Lc
            com.apple.android.music.playback.model.RadioMediaItem r0 = r0.streamItem
            if (r0 != 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public com.apple.android.music.playback.model.PlayerMediaItem getItemAtIndex(int r3) {
            r2 = this;
            monitor-enter(r2)
            com.apple.android.music.playback.model.RadioMediaItem r0 = r2.streamItem     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L10
            if (r0 == 0) goto L12
            com.apple.android.music.playback.model.RadioMediaItem r3 = r2.streamItem     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L10
            r3.getTitle()     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L10
            com.apple.android.music.playback.model.RadioMediaItem r3 = r2.streamItem     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L10
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            return r3
        Le:
            r3 = move-exception
            goto L2e
        L10:
            r3 = move-exception
            goto L28
        L12:
            com.apple.android.music.playback.model.PlayerMediaItem r3 = super.getItemAtIndex(r3)     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L10
            boolean r0 = r3 instanceof com.apple.android.music.playback.model.StoreMediaItem     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L10
            if (r0 == 0) goto L26
            r0 = r3
            com.apple.android.music.playback.model.StoreMediaItem r0 = (com.apple.android.music.playback.model.StoreMediaItem) r0     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L10
            com.apple.android.music.model.RadioStation r1 = r2.station     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L10
            java.lang.String r1 = r1.getStationProviderName()     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L10
            r0.setStationProviderName(r1)     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L10
        L26:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            return r3
        L28:
            r3.getMessage()     // Catch: java.lang.Throwable -> Le
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            r2 = 0
            return r2
        L2e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r3
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getItemCount() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.RadioMediaItem r0 = r1.streamItem     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L10
            if (r0 == 0) goto La
            r0 = 1
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            return r0
        L8:
            r0 = move-exception
            goto L17
        La:
            int r0 = super.getItemCount()     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L10
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            return r0
        L10:
            r0 = move-exception
            r0.getMessage()     // Catch: java.lang.Throwable -> L8
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            r1 = 0
            return r1
        L17:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isEditable() {
            r0 = this;
            com.apple.android.music.playback.model.RadioMediaItem r0 = r0.streamItem
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void listenForEntityChangeNotifications() {
            r3 = this;
            dc.a r0 = r3.coroutineScopeHolder
            if (r0 != 0) goto L5
            return
        L5:
            Nj.r0 r0 = r3.favoriteListenerJob
            if (r0 == 0) goto Ld
            r1 = 0
            r0.a(r1)
        Ld:
            dc.a r0 = r3.coroutineScopeHolder
            Uj.d r0 = r0.f56728a
            Ba.f0 r1 = new Ba.f0
            r2 = 5
            r1.<init>(r3, r2)
            Nj.J0 r0 = com.apple.android.music.common.activity.H.a.a(r0, r1)
            r3.favoriteListenerJob = r0
            return
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r4, int r5) {
            r3 = this;
            super.populatePlayActivityEventForIndex(r4, r5)
            monitor-enter(r3)
            com.apple.android.music.playback.model.RadioMediaItem r5 = r3.streamItem     // Catch: java.lang.Throwable -> L2d
            if (r5 == 0) goto L4c
            r5 = 4
            r4.itemType(r5)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r5 = r3.getContainerStoreId()     // Catch: java.lang.Throwable -> L2d
            if (r5 == 0) goto L34
            java.lang.String r0 = "\\D+"
            java.lang.String r1 = ""
            java.lang.String r5 = r5.replaceAll(r0, r1)     // Catch: java.lang.Throwable -> L2d
            com.apple.android.music.playback.model.RadioMediaItem r0 = r3.streamItem     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = r0.getSubscriptionStoreId()     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L2f
            com.apple.android.music.playback.model.RadioMediaItem r0 = r3.streamItem     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = r0.getSubscriptionStoreId()     // Catch: java.lang.Throwable -> L2d
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Throwable -> L2d
            goto L36
        L2d:
            r4 = move-exception
            goto L4e
        L2f:
            long r0 = java.lang.Long.parseLong(r5)     // Catch: java.lang.Throwable -> L2d
            goto L36
        L34:
            r0 = 0
        L36:
            java.util.Map<java.lang.String, java.util.Map<?, ?>> r2 = r3.trackInfoById     // Catch: java.lang.Throwable -> L2d
            boolean r2 = r2.containsKey(r5)     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L49
            java.util.Map<java.lang.String, java.util.Map<?, ?>> r2 = r3.trackInfoById     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r5 = r2.get(r5)     // Catch: java.lang.Throwable -> L2d
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Throwable -> L2d
            r4.trackInfo(r5)     // Catch: java.lang.Throwable -> L2d
        L49:
            r4.itemSubscriptionId(r0)     // Catch: java.lang.Throwable -> L2d
        L4c:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2d
            return
        L4e:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2d
            throw r4
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() throws java.lang.Exception {
            r3 = this;
            com.apple.android.music.model.RadioStation r0 = r3.station
            java.util.Objects.toString(r0)
            r3.getContainerStoreId()
            com.apple.android.music.model.RadioStation r0 = r3.station
            r0.getTitle()
            com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser r0 = new com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser
            com.apple.android.music.model.RadioStation r1 = r3.station
            java.lang.String r2 = r3.getContainerStoreId()
            r0.<init>(r1, r2)
            r3.responseParser = r0
            super.prepareInternal()
            return
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void readExternal(java.io.ObjectInput r1) throws java.io.IOException, java.lang.ClassNotFoundException {
            r0 = this;
            super.readExternal(r1)
            monitor-enter(r0)
            java.lang.Object r1 = r1.readObject()     // Catch: java.lang.Throwable -> Le
            com.apple.android.music.model.RadioStation r1 = (com.apple.android.music.model.RadioStation) r1     // Catch: java.lang.Throwable -> Le
            r0.station = r1     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return
        Le:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r1
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean r1) {
            r0 = this;
            monitor-enter(r0)
            super.release(r1)     // Catch: java.lang.Throwable -> L6
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6
            return
        L6:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6
            throw r1
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public boolean shouldFetchMoreTracks() {
            r2 = this;
            com.apple.android.music.playback.model.RadioMediaItem r0 = r2.streamItem
            java.util.Objects.toString(r0)
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            int r1 = r0.getCurrentIndex()
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getItemAtIndex(r1)
            monitor-enter(r2)
            com.apple.android.music.playback.model.RadioMediaItem r1 = r2.streamItem     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            r0 = 0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            return r0
        L17:
            r0 = move-exception
            goto L1f
        L19:
            boolean r0 = super.shouldFetchMoreTracks(r0)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            return r0
        L1f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider
    public java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = "RadioPlaybackQueueItemProvider {id = "
            monitor-enter(r3)
            java.lang.String r1 = r3.getContainerStoreId()     // Catch: java.lang.Throwable -> L1a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1a
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L1a
            r2.append(r1)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r0 = "}"
            r2.append(r0)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            return r0
        L1a:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void updatePlaybackMetadataForIndex(int r5, java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r6) {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.playback.model.RadioMediaItem r0 = r4.streamItem     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L8a
            if (r5 != 0) goto L8a
            com.apple.android.music.playback.model.RadioMediaItem r5 = r4.streamItem     // Catch: java.lang.Throwable -> L59
            boolean r5 = r5.updatePlaybackMetadata(r6)     // Catch: java.lang.Throwable -> L59
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L59
        L11:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r6.next()     // Catch: java.lang.Throwable -> L59
            com.apple.android.music.playback.player.metadata.MetadataItem r0 = (com.apple.android.music.playback.player.metadata.MetadataItem) r0     // Catch: java.lang.Throwable -> L59
            java.lang.String r1 = "PRIV"
            java.lang.String r2 = r0.getId()     // Catch: java.lang.Throwable -> L59
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L59
            if (r1 == 0) goto L11
            java.lang.String r1 = "com.apple.radio.adamid"
            java.lang.String r2 = r0.getInfo()     // Catch: java.lang.Throwable -> L59
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L59
            r2 = 0
            if (r1 == 0) goto L5d
            byte[] r0 = r0.rawValue()     // Catch: java.lang.Throwable -> L59
            byte[] r1 = r4.adamIdBlob     // Catch: java.lang.Throwable -> L59
            boolean r1 = java.util.Arrays.equals(r1, r0)     // Catch: java.lang.Throwable -> L59
            if (r1 != 0) goto L11
            com.apple.android.music.playback.model.RadioMediaItem r5 = r4.streamItem     // Catch: java.lang.Throwable -> L59
            r5.updateStoreMetadata(r2)     // Catch: java.lang.Throwable -> L59
            r4.adamIdBlob = r0     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L5b
            int r5 = r0.length     // Catch: java.lang.Throwable -> L59
            if (r5 <= 0) goto L5b
            java.util.concurrent.ExecutorService r5 = r4.backgroundExecutorService     // Catch: java.lang.Throwable -> L59
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$FetchMetaDataTask r6 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$FetchMetaDataTask     // Catch: java.lang.Throwable -> L59
            r6.<init>(r4, r0)     // Catch: java.lang.Throwable -> L59
            r5.submit(r6)     // Catch: java.lang.Throwable -> L59
            goto L5b
        L59:
            r5 = move-exception
            goto L8c
        L5b:
            r5 = 1
            goto L7d
        L5d:
            java.lang.String r1 = "com.apple.radio.ping.jingle"
            java.lang.String r3 = r0.getInfo()     // Catch: java.lang.Throwable -> L59
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> L59
            if (r1 == 0) goto L11
            byte[] r0 = r0.rawValue()     // Catch: java.lang.Throwable -> L59
            byte[] r1 = r4.jingleBlob     // Catch: java.lang.Throwable -> L59
            boolean r1 = java.util.Arrays.equals(r1, r0)     // Catch: java.lang.Throwable -> L59
            if (r1 != 0) goto L11
            com.apple.android.music.playback.model.RadioMediaItem r1 = r4.streamItem     // Catch: java.lang.Throwable -> L59
            r1.updateStoreMetadata(r2)     // Catch: java.lang.Throwable -> L59
            r4.jingleBlob = r0     // Catch: java.lang.Throwable -> L59
            goto L11
        L7d:
            if (r5 == 0) goto L8a
            android.os.Handler r5 = r4.eventHandler     // Catch: java.lang.Throwable -> L59
            r6 = 4
            r0 = 0
            android.os.Message r5 = r5.obtainMessage(r6, r0, r0)     // Catch: java.lang.Throwable -> L59
            r5.sendToTarget()     // Catch: java.lang.Throwable -> L59
        L8a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L59
            return
        L8c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L59
            throw r5
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r2) throws java.io.IOException {
            r1 = this;
            super.writeExternal(r2)
            monitor-enter(r1)
            com.apple.android.music.model.RadioStation r0 = r1.station     // Catch: java.lang.Throwable -> Lb
            r2.writeObject(r0)     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            return
        Lb:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r2
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            super.writeToParcel(r1, r2)
            monitor-enter(r0)
            com.apple.android.music.model.RadioStation r2 = r0.station     // Catch: java.lang.Throwable -> Lb
            r1.writeSerializable(r2)     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return
        Lb:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
    }
}
