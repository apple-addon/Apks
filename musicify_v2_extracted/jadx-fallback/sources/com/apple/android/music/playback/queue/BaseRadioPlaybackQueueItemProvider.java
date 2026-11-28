package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseRadioPlaybackQueueItemProvider extends com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider implements com.apple.android.music.playback.model.GetTracksResponseConstants, com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider, com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener {
    private static final java.lang.String LOG_TAG = "BaseRadioItemProvider";
    private static final int MAX_RETRY_COUNT = 3;
    private static final int MIN_ITEMS_TO_MAINTAIN = 3;
    private static final long serialVersionUID = 3;
    private java.lang.String containerId;
    private boolean continuePlayback;
    protected p080dc.a coroutineScopeHolder;
    private int currentIndex;
    private java.lang.String deviceForwarded;
    protected int insertionNotificationMode;
    private boolean isLiveRadio;
    private boolean isMirroringRemoteQueue;
    private volatile android.database.Cursor itemCursor;
    private boolean match;
    private int maxQueueSizeInRequest;
    private int maxRetryCount;
    private int minItemsToMaintain;
    private boolean prepareCompleted;
    protected com.apple.android.music.playback.queue.radio.source.RadioQueueSource radioQueueSource;
    protected com.apple.android.music.playback.queue.radio.parser.ResponseParser responseParser;
    protected com.apple.android.music.playback.model.StoreMediaItem sourceMediaItem;
    private com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType sourceType;
    private java.lang.String stationHash;
    private java.lang.String stationId;
    protected volatile com.apple.android.music.playback.model.RadioMediaItem streamItem;
    java.util.Map<java.lang.String, java.util.Map<?, ?>> trackInfoById;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class Builder {
        protected java.lang.String containerId;
        protected int containerType;
        protected boolean continuePlayback;
        protected java.lang.String imageUrl;
        protected int insertionNotificationMode;
        protected boolean isLiveRadio;
        protected boolean isMediaKindVideo;
        protected boolean isMirroringRemoteQueue;
        protected boolean isPlaybackItem;
        protected int maxRetryCount;
        protected java.lang.String playActivityFeatureName;
        protected com.apple.android.music.playback.queue.radio.source.RadioQueueSource radioQueueSource;
        protected java.lang.String recommendationId;
        protected com.apple.android.music.playback.model.StoreMediaItem sourceMediaItem;
        protected int startItemIndex;
        protected java.lang.String stationHash;
        protected java.lang.String stationId;
        protected java.lang.String stationProviderName;
        protected java.lang.String title;
        protected java.lang.String url;

        public Builder() {
                r2 = this;
                r2.<init>()
                r0 = 0
                r2.containerType = r0
                r1 = 2
                r2.insertionNotificationMode = r1
                r2.isMirroringRemoteQueue = r0
                r0 = 3
                r2.maxRetryCount = r0
                return
        }

        public abstract com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider build();

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder containerId(java.lang.String r1) {
                r0 = this;
                r0.containerId = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder containerType(int r1) {
                r0 = this;
                r0.containerType = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder continuePlayback(boolean r1) {
                r0 = this;
                r0.continuePlayback = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder imageUrl(java.lang.String r1) {
                r0 = this;
                r0.imageUrl = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder isLiveRadio(boolean r1) {
                r0 = this;
                r0.isLiveRadio = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder isMediaKindVideo(boolean r1) {
                r0 = this;
                r0.isMediaKindVideo = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder isMirroringRemoteQueue(boolean r1) {
                r0 = this;
                r0.isMirroringRemoteQueue = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder isPlaybackItem(boolean r1) {
                r0 = this;
                r0.isPlaybackItem = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder item(com.apple.android.music.playback.model.StoreMediaItem r1) {
                r0 = this;
                r0.sourceMediaItem = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder itemUrl(java.lang.String r1) {
                r0 = this;
                r0.url = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder playActivityFeatureName(java.lang.String r1) {
                r0 = this;
                r0.playActivityFeatureName = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder radioQueueSource(com.apple.android.music.playback.queue.radio.source.RadioQueueSource r1) {
                r0 = this;
                r0.radioQueueSource = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder recommendationId(java.lang.String r1) {
                r0 = this;
                r0.recommendationId = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder setInsertionNotificationMode(int r1) {
                r0 = this;
                r0.insertionNotificationMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder setMaxRetryCount(int r1) {
                r0 = this;
                r0.maxRetryCount = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder setStartItemIndex(int r1) {
                r0 = this;
                r0.startItemIndex = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder stationHash(java.lang.String r1) {
                r0 = this;
                r0.stationHash = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder stationId(java.lang.String r1) {
                r0 = this;
                r0.stationId = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder stationProviderName(java.lang.String r1) {
                r0 = this;
                r0.stationProviderName = r1
                return r0
        }

        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder title(java.lang.String r1) {
                r0 = this;
                r0.title = r1
                return r0
        }
    }

    public BaseRadioPlaybackQueueItemProvider() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.isMirroringRemoteQueue = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.trackInfoById = r0
            return
    }

    public BaseRadioPlaybackQueueItemProvider(android.os.Parcel r5) {
            r4 = this;
            r4.<init>(r5)
            r0 = 0
            r4.isMirroringRemoteQueue = r0
            java.lang.String r1 = r5.readString()
            r4.stationId = r1
            int r1 = r5.readInt()
            r2 = 1
            if (r1 != r2) goto L15
            r1 = r2
            goto L16
        L15:
            r1 = r0
        L16:
            r4.match = r1
            int r1 = r5.readInt()
            if (r1 != r2) goto L20
            r1 = r2
            goto L21
        L20:
            r1 = r0
        L21:
            r4.continuePlayback = r1
            java.lang.Class r1 = r4.getClass()
            java.lang.ClassLoader r1 = r1.getClassLoader()
            android.os.Parcelable r1 = r5.readParcelable(r1)
            com.apple.android.music.playback.model.StoreMediaItem r1 = (com.apple.android.music.playback.model.StoreMediaItem) r1
            r4.sourceMediaItem = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r4.trackInfoById = r1
            int r1 = r5.readInt()
            r4.minItemsToMaintain = r1
            java.lang.String r1 = r5.readString()
            r4.deviceForwarded = r1
            int r1 = r5.readInt()
            r4.maxQueueSizeInRequest = r1
            int r1 = r5.readInt()
            r4.maxRetryCount = r1
            int r1 = r5.readInt()
            r4.insertionNotificationMode = r1
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType[] r1 = com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.values()
            int r3 = r5.readInt()
            r1 = r1[r3]
            r4.sourceType = r1
            int r1 = r5.readInt()
            if (r1 != r2) goto L6c
            r1 = r2
            goto L6d
        L6c:
            r1 = r0
        L6d:
            r4.isMirroringRemoteQueue = r1
            int r5 = r5.readInt()
            if (r5 != r2) goto L76
            r0 = r2
        L76:
            r4.isLiveRadio = r0
            return
    }

    public BaseRadioPlaybackQueueItemProvider(com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder r6) {
            r5 = this;
            int r0 = r6.startItemIndex
            r5.<init>(r0)
            r0 = 0
            r5.isMirroringRemoteQueue = r0
            java.lang.String r1 = r6.stationId
            r5.stationId = r1
            java.lang.String r1 = r6.containerId
            r5.containerId = r1
            java.lang.String r1 = r6.title
            r5.containerTitle = r1
            java.lang.String r1 = r6.playActivityFeatureName
            r5.playActivityFeatureName = r1
            java.lang.String r1 = r6.recommendationId
            r5.recommendationId = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r5.trackInfoById = r1
            int r1 = r6.containerType
            r2 = 1
            r3 = 3
            if (r1 == r3) goto L2b
            r4 = r2
            goto L2c
        L2b:
            r4 = r0
        L2c:
            r5.match = r4
            if (r1 == r3) goto L39
            boolean r1 = r6.continuePlayback
            if (r1 == 0) goto L39
            boolean r1 = r6.isPlaybackItem
            if (r1 == 0) goto L39
            goto L3a
        L39:
            r2 = r0
        L3a:
            r5.continuePlayback = r2
            if (r2 == 0) goto L42
            com.apple.android.music.playback.model.StoreMediaItem r1 = r6.sourceMediaItem
            r5.sourceMediaItem = r1
        L42:
            int r1 = r6.maxRetryCount
            r5.maxRetryCount = r1
            r5.minItemsToMaintain = r3
            r5.maxQueueSizeInRequest = r0
            r5.prepareCompleted = r0
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource r0 = r6.radioQueueSource
            r5.radioQueueSource = r0
            if (r0 == 0) goto L58
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r0 = r0.getSourceType()
            r5.sourceType = r0
        L58:
            int r0 = r6.insertionNotificationMode
            r5.insertionNotificationMode = r0
            boolean r0 = r6.isMirroringRemoteQueue
            r5.isMirroringRemoteQueue = r0
            java.lang.String r0 = r6.stationHash
            r5.stationHash = r0
            boolean r6 = r6.isLiveRadio
            r5.isLiveRadio = r6
            return
    }

    private int getRemainingTracksCount(com.apple.android.music.playback.model.PlayerQueueItem r4) {
            r3 = this;
            boolean r4 = r3.queueItemIsFromProvider(r4)
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r3.playbackQueueManager
            java.util.List r0 = r0.getUpcomingItems()
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L29
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.model.PlayerQueueItem r1 = (com.apple.android.music.playback.model.PlayerQueueItem) r1
            boolean r2 = r3.queueItemIsFromProvider(r1)
            if (r2 == 0) goto Le
            boolean r1 = r1.isInQueueSection()
            if (r1 != 0) goto Le
            int r4 = r4 + 1
            goto Le
        L29:
            return r4
    }

    private boolean queueItemIsFromProvider(com.apple.android.music.playback.model.PlayerQueueItem r4) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            long r1 = r4.getPlaybackQueueId()
            r4 = 32
            long r1 = r1 >> r4
            int r4 = (int) r1
            int r3 = r3.f45792id
            if (r4 != r3) goto L12
            r3 = 1
            return r3
        L12:
            return r0
    }

    private int reasonType() {
            r4 = this;
            int r0 = r4.getItemCount()
            java.lang.String r1 = r4.stationHash
            r2 = 0
            r3 = 1
            if (r1 == 0) goto Lc
            r1 = r3
            goto Ld
        Lc:
            r1 = r2
        Ld:
            if (r0 == 0) goto L17
            if (r0 != r3) goto L15
            boolean r0 = r4.continuePlayback
            if (r0 != 0) goto L17
        L15:
            if (r1 != 0) goto L18
        L17:
            r2 = r3
        L18:
            if (r2 == 0) goto L1f
            int r4 = r4.getInitialReasonType()
            return r4
        L1f:
            r4 = 3
            return r4
    }

    private void submitFetchTracksTask() {
            r6 = this;
            boolean r0 = r6 instanceof com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r6.playbackQueueManager
            int r1 = r1.getContinuousPlaybackMode()
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 != r2) goto Lf
            r1 = r4
            goto L10
        Lf:
            r1 = r3
        L10:
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource r2 = r6.radioQueueSource
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r2 = r2.getSourceType()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r5 = r6.sourceType
            if (r2 != r5) goto L1b
            r3 = r4
        L1b:
            if (r0 == 0) goto L1f
            if (r1 == 0) goto L26
        L1f:
            if (r3 == 0) goto L26
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource r6 = r6.radioQueueSource
            r6.fetchItemsIfNeeded()
        L26:
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean canAddToPlaybackQueue(int r2) {
            r1 = this;
            r1 = 1
            if (r2 == r1) goto L11
            r0 = 5
            if (r2 == r0) goto L11
            r0 = 6
            if (r2 == r0) goto L11
            r0 = 7
            if (r2 == r0) goto L11
            r0 = 3
            if (r2 != r0) goto L10
            goto L11
        L10:
            r1 = 0
        L11:
            return r1
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void didMoveItem(int r1) {
            r0 = this;
            r0.submitFetchTracksTask()
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void didRemoveItem(int r1) {
            r0 = this;
            super.didRemoveItem(r1)
            r0.submitFetchTracksTask()
            return
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext getCancellationContext() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r0 = r0.cancellationContext()
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getContainerHashId() {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = r1.stationHash     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public java.lang.String getContainerId() {
            r0 = this;
            java.lang.String r0 = r0.containerId
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public long getContainerPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getContainerStoreId() {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = r1.stationId     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getContainerType() {
            r0 = this;
            r0 = 3
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getCurrentIndex() {
            r0 = this;
            int r0 = r0.currentIndex
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public android.database.Cursor getCursor() {
            r0 = this;
            android.database.Cursor r0 = r0.itemCursor
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public java.lang.String getDeviceForwarded() {
            r0 = this;
            java.lang.String r0 = r0.deviceForwarded
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getGlobalShuffleMode() {
            r0 = this;
            r0 = -1
            return r0
    }

    public int getInitialReasonType() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getInsertionNotificationMode() {
            r0 = this;
            int r0 = r0.insertionNotificationMode
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public com.apple.android.music.playback.model.PlayerMediaItem getItemAtIndex(int r3) {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            android.database.Cursor r1 = r2.itemCursor     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            if (r1 != 0) goto La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8
            return r0
        L8:
            r3 = move-exception
            goto L50
        La:
            android.database.Cursor r1 = r2.itemCursor     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            boolean r1 = r1.isClosed()     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            if (r1 == 0) goto L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8
            return r0
        L14:
            if (r3 < 0) goto L3a
            android.database.Cursor r1 = r2.itemCursor     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            int r1 = r1.getCount()     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            if (r3 < r1) goto L1f
            goto L3a
        L1f:
            android.database.Cursor r1 = r2.itemCursor     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            boolean r3 = r1.moveToPosition(r3)     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            if (r3 != 0) goto L29
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8
            return r0
        L29:
            android.database.Cursor r3 = r2.itemCursor     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            com.apple.android.music.playback.model.StoreMediaItem r3 = com.apple.android.music.playback.model.StoreMediaItemMapper.fromCursor(r3)     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            boolean r1 = r2.isFromContinuousPlayback()     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            r3.setIsFromContinuousPlayback(r1)     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8
            return r3
        L38:
            r3 = move-exception
            goto L4b
        L3a:
            android.database.Cursor r3 = r2.itemCursor     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            java.util.Objects.toString(r3)     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            android.database.Cursor r3 = r2.itemCursor     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            if (r3 != 0) goto L44
            goto L49
        L44:
            android.database.Cursor r3 = r2.itemCursor     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
            r3.getCount()     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> L38
        L49:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8
            return r0
        L4b:
            r3.getMessage()     // Catch: java.lang.Throwable -> L8
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8
            return r0
        L50:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8
            throw r3
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getItemCount() {
            r1 = this;
            monitor-enter(r1)
            android.database.Cursor r0 = r1.itemCursor     // Catch: java.lang.Throwable -> L8
            if (r0 != 0) goto La
            r0 = 0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            return r0
        L8:
            r0 = move-exception
            goto L12
        La:
            android.database.Cursor r0 = r1.itemCursor     // Catch: java.lang.Throwable -> L8
            int r0 = r0.getCount()     // Catch: java.lang.Throwable -> L8
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            return r0
        L12:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public int getMaxRetryCount() {
            r0 = this;
            int r0 = r0.maxRetryCount
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public com.apple.android.music.playback.player.MediaPlayerContext getMediaPlayerContext() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r0.playerContext
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public int getMinTracksToMaintain() {
            r0 = this;
            int r0 = r0.minTracksToMaintain()
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public int getNumTracksToFetch() {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            int r1 = r0.getCurrentIndex()
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getItemAtIndex(r1)
            int r1 = r2.getRemainingTracksCount(r0)
            monitor-enter(r2)
            if (r0 == 0) goto L20
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.getItem()     // Catch: java.lang.Throwable -> L1e
            boolean r0 = r0.isFromContinuousPlayback()     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L20
            int r1 = r1 + (-1)
            goto L20
        L1e:
            r0 = move-exception
            goto L2f
        L20:
            r2.minTracksToMaintain()     // Catch: java.lang.Throwable -> L1e
            int r0 = r2.minTracksToMaintain()     // Catch: java.lang.Throwable -> L1e
            int r0 = r0 - r1
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1e
            return r0
        L2f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1e
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public int getReasonType() {
            r0 = this;
            int r0 = r0.reasonType()
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public int getRequestMaxQueueSize() {
            r0 = this;
            int r0 = r0.maxQueueSizeInRequest
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getShuffleMode() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public java.lang.String getStationHash() {
            r0 = this;
            java.lang.String r0 = r0.stationHash
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public java.lang.String getStationId() {
            r0 = this;
            java.lang.String r0 = r0.stationId
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public boolean hasStreamItem() {
            r0 = this;
            com.apple.android.music.playback.model.RadioMediaItem r0 = r0.streamItem
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isCollaborative() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public boolean isContinuePlayback() {
            r0 = this;
            boolean r0 = r0.continuePlayback
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isDynamic() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isEditable() {
            r0 = this;
            boolean r0 = r0.isDynamic()
            r0 = r0 ^ 1
            return r0
    }

    public boolean isFromContinuousPlayback() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public boolean isLiveRadio() {
            r0 = this;
            boolean r0 = r0.isLiveRadio
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public boolean isMatch() {
            r0 = this;
            boolean r0 = r0.match
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isMirroringRemoteQueue() {
            r0 = this;
            boolean r0 = r0.isMirroringRemoteQueue
            return r0
    }

    public int minTracksToMaintain() {
            r0 = this;
            int r0 = r0.minItemsToMaintain
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void notifyMusickitError(com.apple.android.music.playback.model.MusicKitError r2) {
            r1 = this;
            com.apple.android.music.playback.model.ErrorConditionException r2 = r1.createMusicKitError(r2)
            android.os.Handler r1 = r1.eventHandler
            r0 = 2
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    public void onItemsFetched(java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r4) {
            r3 = this;
            monitor-enter(r3)
            r4.size()     // Catch: java.lang.Throwable -> L1c
            com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao r0 = new com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao     // Catch: java.lang.Throwable -> L1c
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r3.playbackQueueManager     // Catch: java.lang.Throwable -> L1c
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L1c
            boolean r1 = r4.isEmpty()     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L3a
            android.database.Cursor r1 = r3.itemCursor     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L1e
            android.database.Cursor r1 = r3.itemCursor     // Catch: java.lang.Throwable -> L1c
            int r1 = r1.getCount()     // Catch: java.lang.Throwable -> L1c
            goto L1f
        L1c:
            r4 = move-exception
            goto L68
        L1e:
            r1 = 0
        L1f:
            int r1 = r0.insertItems(r3, r4, r1)     // Catch: java.lang.Throwable -> L1c
            r2 = -1
            if (r1 != r2) goto L31
            r4.size()     // Catch: java.lang.Throwable -> L1c
            android.os.Handler r4 = r3.eventHandler     // Catch: java.lang.Throwable -> L1c
            r0 = 2
            r4.sendEmptyMessage(r0)     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1c
            return
        L31:
            android.database.Cursor r1 = r3.itemCursor     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L3a
            android.database.Cursor r1 = r3.itemCursor     // Catch: java.lang.Throwable -> L1c
            r1.close()     // Catch: java.lang.Throwable -> L1c
        L3a:
            android.database.Cursor r0 = r0.queryItems(r3)     // Catch: java.lang.Throwable -> L1c
            r3.itemCursor = r0     // Catch: java.lang.Throwable -> L1c
            android.database.Cursor r0 = r3.itemCursor     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L49
            android.database.Cursor r0 = r3.itemCursor     // Catch: java.lang.Throwable -> L1c
            r0.getCount()     // Catch: java.lang.Throwable -> L1c
        L49:
            boolean r0 = r3.prepareCompleted     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L5a
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L1c
            if (r4 != 0) goto L5a
            android.os.Handler r4 = r3.eventHandler     // Catch: java.lang.Throwable -> L1c
            r0 = 3
            r4.sendEmptyMessage(r0)     // Catch: java.lang.Throwable -> L1c
            goto L66
        L5a:
            boolean r4 = r3.prepareCompleted     // Catch: java.lang.Throwable -> L1c
            if (r4 != 0) goto L66
            r4 = 1
            r3.prepareCompleted = r4     // Catch: java.lang.Throwable -> L1c
            android.os.Handler r0 = r3.eventHandler     // Catch: java.lang.Throwable -> L1c
            r0.sendEmptyMessage(r4)     // Catch: java.lang.Throwable -> L1c
        L66:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1c
            return
        L68:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1c
            throw r4
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void onRadioStreamItemChanged(com.apple.android.music.playback.model.RadioMediaItem r2) {
            r1 = this;
            monitor-enter(r1)
            r1.streamItem = r2     // Catch: java.lang.Throwable -> Ld
            r2 = 1
            r1.prepareCompleted = r2     // Catch: java.lang.Throwable -> Ld
            android.os.Handler r0 = r1.eventHandler     // Catch: java.lang.Throwable -> Ld
            r0.sendEmptyMessage(r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            return
        Ld:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void onSourceError(java.lang.Exception r2) {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            r0 = 2
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void onStationHashChanged(java.lang.String r1) {
            r0 = this;
            monitor-enter(r0)
            r0.stationHash = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            return
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void onStationIdChanged(java.lang.String r1) {
            r0 = this;
            monitor-enter(r0)
            r0.stationId = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            return
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void onStationTrackInfoChanged(java.util.Map<java.lang.String, ? extends java.util.Map<?, ?>> r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> La
            r0.<init>(r2)     // Catch: java.lang.Throwable -> La
            r1.trackInfoById = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            return
        La:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r2
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public com.apple.android.music.playback.queue.PlaybackQueueManager playbackQueueManager() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r4, int r5) {
            r3 = this;
            super.populatePlayActivityEventForIndex(r4, r5)
            monitor-enter(r3)
            java.lang.String r0 = r3.stationHash     // Catch: java.lang.Throwable -> L36
            r4.stationHash(r0)     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = r3.stationId     // Catch: java.lang.Throwable -> L36
            r4.stationId(r0)     // Catch: java.lang.Throwable -> L36
            r0 = 1
            r4.itemType(r0)     // Catch: java.lang.Throwable -> L36
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r3.getItemAtIndex(r5)     // Catch: java.lang.Throwable -> L36
            if (r5 == 0) goto L38
            java.lang.String r5 = r5.getSubscriptionStoreId()     // Catch: java.lang.Throwable -> L36
            if (r5 == 0) goto L38
            long r0 = java.lang.Long.parseLong(r5)     // Catch: java.lang.Throwable -> L36
            java.util.Map<java.lang.String, java.util.Map<?, ?>> r2 = r3.trackInfoById     // Catch: java.lang.Throwable -> L36
            boolean r2 = r2.containsKey(r5)     // Catch: java.lang.Throwable -> L36
            if (r2 == 0) goto L3a
            java.util.Map<java.lang.String, java.util.Map<?, ?>> r2 = r3.trackInfoById     // Catch: java.lang.Throwable -> L36
            java.lang.Object r5 = r2.get(r5)     // Catch: java.lang.Throwable -> L36
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Throwable -> L36
            r4.trackInfo(r5)     // Catch: java.lang.Throwable -> L36
            goto L3a
        L36:
            r4 = move-exception
            goto L3f
        L38:
            r0 = 0
        L3a:
            r4.itemSubscriptionId(r0)     // Catch: java.lang.Throwable -> L36
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L36
            return
        L3f:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L36
            throw r4
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() throws java.lang.Exception {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao r0 = new com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao     // Catch: java.lang.Throwable -> L32
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r4.playbackQueueManager     // Catch: java.lang.Throwable -> L32
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L32
            android.database.Cursor r1 = r0.queryItems(r4)     // Catch: java.lang.Throwable -> L32
            r4.itemCursor = r1     // Catch: java.lang.Throwable -> L32
            android.database.Cursor r1 = r4.itemCursor     // Catch: java.lang.Throwable -> L32
            r2 = 0
            if (r1 == 0) goto L3f
            android.database.Cursor r1 = r4.itemCursor     // Catch: java.lang.Throwable -> L32
            int r1 = r1.getCount()     // Catch: java.lang.Throwable -> L32
            if (r1 != 0) goto L3f
            com.apple.android.music.playback.model.StoreMediaItem r1 = r4.sourceMediaItem     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L3f
            java.util.List r1 = java.util.Collections.singletonList(r1)     // Catch: java.lang.Throwable -> L32
            int r1 = r0.insertItems(r4, r1, r2)     // Catch: java.lang.Throwable -> L32
            r3 = -1
            if (r1 != r3) goto L34
            android.os.Handler r0 = r4.eventHandler     // Catch: java.lang.Throwable -> L32
            r1 = 2
            r0.sendEmptyMessage(r1)     // Catch: java.lang.Throwable -> L32
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L32
            return
        L32:
            r0 = move-exception
            goto La6
        L34:
            android.database.Cursor r1 = r4.itemCursor     // Catch: java.lang.Throwable -> L32
            r1.close()     // Catch: java.lang.Throwable -> L32
            android.database.Cursor r0 = r0.queryItems(r4)     // Catch: java.lang.Throwable -> L32
            r4.itemCursor = r0     // Catch: java.lang.Throwable -> L32
        L3f:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L32
            r4.prepareCompleted = r2
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource r0 = r4.radioQueueSource
            if (r0 != 0) goto L64
            int r0 = r4.getInitialReasonType()
            r1 = 6
            if (r0 != r1) goto L59
            com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl r0 = new com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl
            com.apple.android.music.playback.queue.radio.parser.ResponseParser r1 = r4.responseParser
            java.util.concurrent.ExecutorService r2 = r4.backgroundExecutorService
            r0.<init>(r4, r1, r2)
            r4.radioQueueSource = r0
            goto L64
        L59:
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r0 = new com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl
            com.apple.android.music.playback.queue.radio.parser.ResponseParser r1 = r4.responseParser
            java.util.concurrent.ExecutorService r2 = r4.backgroundExecutorService
            r0.<init>(r4, r1, r2)
            r4.radioQueueSource = r0
        L64:
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r0 = r4.sourceType
            if (r0 != 0) goto L70
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource r0 = r4.radioQueueSource
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r0 = r0.getSourceType()
            r4.sourceType = r0
        L70:
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource r0 = r4.radioQueueSource
            r0.addListener(r4)
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource r0 = r4.radioQueueSource
            r0.getClass()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource r0 = r4.radioQueueSource
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r0 = r0.getSourceType()
            java.util.Objects.toString(r0)
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r0 = r4.sourceType
            java.util.Objects.toString(r0)
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource r0 = r4.radioQueueSource
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r0 = r0.getSourceType()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r1 = r4.sourceType
            if (r0 != r1) goto L9b
            boolean r0 = r4.isMirroringRemoteQueue
            if (r0 != 0) goto L9b
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource r0 = r4.radioQueueSource
            r0.fetchItemsIfNeeded()
        L9b:
            dc.a r0 = new dc.a
            r0.<init>()
            r4.coroutineScopeHolder = r0
            r4.listenForEntityChangeNotifications()
            return
        La6:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L32
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void readExternal(java.io.ObjectInput r3) throws java.io.IOException, java.lang.ClassNotFoundException {
            r2 = this;
            super.readExternal(r3)
            monitor-enter(r2)
            java.lang.Object r0 = r3.readObject()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L5c
            r2.stationId = r0     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r0 = r3.readObject()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L5c
            r2.stationHash = r0     // Catch: java.lang.Throwable -> L5c
            int r0 = r3.readInt()     // Catch: java.lang.Throwable -> L5c
            r2.currentIndex = r0     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r0 = r3.readObject()     // Catch: java.lang.Throwable -> L5c
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: java.lang.Throwable -> L5c
            r2.trackInfoById = r0     // Catch: java.lang.Throwable -> L5c
            int r0 = r3.readInt()     // Catch: java.lang.Throwable -> L5c
            r2.minItemsToMaintain = r0     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r0 = r3.readObject()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L5c
            r2.deviceForwarded = r0     // Catch: java.lang.Throwable -> L5c
            int r0 = r3.readInt()     // Catch: java.lang.Throwable -> L5c
            r2.maxQueueSizeInRequest = r0     // Catch: java.lang.Throwable -> L5c
            int r0 = r3.readInt()     // Catch: java.lang.Throwable -> L5c
            r2.maxRetryCount = r0     // Catch: java.lang.Throwable -> L5c
            int r0 = r3.readInt()     // Catch: java.lang.Throwable -> L5c
            r2.insertionNotificationMode = r0     // Catch: java.lang.Throwable -> L5c
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType[] r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.values()     // Catch: java.lang.Throwable -> L5c
            int r1 = r3.readInt()     // Catch: java.lang.Throwable -> L5c
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L5c
            r2.sourceType = r0     // Catch: java.lang.Throwable -> L5c
            boolean r0 = r3.readBoolean()     // Catch: java.lang.Throwable -> L5c
            r2.isMirroringRemoteQueue = r0     // Catch: java.lang.Throwable -> L5c
            boolean r3 = r3.readBoolean()     // Catch: java.lang.Throwable -> L5c
            r2.isLiveRadio = r3     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5c
            return
        L5c:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5c
            throw r3
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean r3) {
            r2 = this;
            monitor-enter(r2)
            super.release(r3)     // Catch: java.lang.Throwable -> L11
            android.database.Cursor r0 = r2.itemCursor     // Catch: java.lang.Throwable -> L11
            r1 = 0
            if (r0 == 0) goto L13
            android.database.Cursor r0 = r2.itemCursor     // Catch: java.lang.Throwable -> L11
            r0.close()     // Catch: java.lang.Throwable -> L11
            r2.itemCursor = r1     // Catch: java.lang.Throwable -> L11
            goto L13
        L11:
            r3 = move-exception
            goto L35
        L13:
            if (r3 == 0) goto L21
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r2.playbackQueueManager     // Catch: java.lang.Throwable -> L11
            if (r3 == 0) goto L21
            com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao r0 = new com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao     // Catch: java.lang.Throwable -> L11
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L11
            r0.deleteItems(r2)     // Catch: java.lang.Throwable -> L11
        L21:
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource r3 = r2.radioQueueSource     // Catch: java.lang.Throwable -> L11
            if (r3 == 0) goto L28
            r3.release()     // Catch: java.lang.Throwable -> L11
        L28:
            dc.a r3 = r2.coroutineScopeHolder     // Catch: java.lang.Throwable -> L11
            if (r3 == 0) goto L33
            Uj.d r3 = r3.f56728a     // Catch: java.lang.Throwable -> L11
            java.lang.String r0 = "Provider released"
            Nj.H.c(r3, r0, r1)     // Catch: java.lang.Throwable -> L11
        L33:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11
            return
        L35:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11
            throw r3
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void setCurrentIndex(int r1) {
            r0 = this;
            monitor-enter(r0)
            r0.currentIndex = r1     // Catch: java.lang.Throwable -> L8
            r0.submitFetchTracksTask()     // Catch: java.lang.Throwable -> L8
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            return
        L8:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            throw r1
    }

    public void setDeviceForwarded(java.lang.String r1) {
            r0 = this;
            monitor-enter(r0)
            r0.deviceForwarded = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            return
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    public void setMaxQueueSizeInRequest(int r1) {
            r0 = this;
            monitor-enter(r0)
            r0.maxQueueSizeInRequest = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            return
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    public void setMinItemsToMaintain(int r1) {
            r0 = this;
            monitor-enter(r0)
            r0.minItemsToMaintain = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            return
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public boolean shouldFetchMoreTracks() {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            int r1 = r0.getCurrentIndex()
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getItemAtIndex(r1)
            boolean r2 = r2.shouldFetchMoreTracks(r0)
            return r2
    }

    public boolean shouldFetchMoreTracks(com.apple.android.music.playback.model.PlayerQueueItem r3) {
            r2 = this;
            monitor-enter(r2)
            android.database.Cursor r0 = r2.itemCursor     // Catch: java.lang.Throwable -> L8
            r1 = 1
            if (r0 != 0) goto La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8
            return r1
        L8:
            r3 = move-exception
            goto L18
        La:
            int r3 = r2.getRemainingTracksCount(r3)     // Catch: java.lang.Throwable -> L8
            int r0 = r2.minTracksToMaintain()     // Catch: java.lang.Throwable -> L8
            if (r3 >= r0) goto L15
            goto L16
        L15:
            r1 = 0
        L16:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8
            return r1
        L18:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8
            throw r3
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = "BaseRadioPlaybackQueueItemProvider {id = "
            monitor-enter(r3)
            java.lang.String r1 = r3.stationId     // Catch: java.lang.Throwable -> L18
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L18
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L18
            r2.append(r1)     // Catch: java.lang.Throwable -> L18
            java.lang.String r0 = "}"
            r2.append(r0)     // Catch: java.lang.Throwable -> L18
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L18
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L18
            return r0
        L18:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L18
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r3) throws java.io.IOException {
            r2 = this;
            super.writeExternal(r3)
            monitor-enter(r2)
            java.lang.String r0 = r2.stationId     // Catch: java.lang.Throwable -> L3e
            r3.writeObject(r0)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = r2.stationHash     // Catch: java.lang.Throwable -> L3e
            r3.writeObject(r0)     // Catch: java.lang.Throwable -> L3e
            int r0 = r2.currentIndex     // Catch: java.lang.Throwable -> L3e
            r3.writeInt(r0)     // Catch: java.lang.Throwable -> L3e
            java.util.Map<java.lang.String, java.util.Map<?, ?>> r0 = r2.trackInfoById     // Catch: java.lang.Throwable -> L3e
            r3.writeObject(r0)     // Catch: java.lang.Throwable -> L3e
            int r0 = r2.minItemsToMaintain     // Catch: java.lang.Throwable -> L3e
            r3.writeInt(r0)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = r2.deviceForwarded     // Catch: java.lang.Throwable -> L3e
            r3.writeObject(r0)     // Catch: java.lang.Throwable -> L3e
            int r0 = r2.maxQueueSizeInRequest     // Catch: java.lang.Throwable -> L3e
            r3.writeInt(r0)     // Catch: java.lang.Throwable -> L3e
            int r0 = r2.maxRetryCount     // Catch: java.lang.Throwable -> L3e
            r3.writeInt(r0)     // Catch: java.lang.Throwable -> L3e
            int r0 = r2.insertionNotificationMode     // Catch: java.lang.Throwable -> L3e
            r3.writeInt(r0)     // Catch: java.lang.Throwable -> L3e
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r0 = r2.sourceType     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L40
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r1 = com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.CAST     // Catch: java.lang.Throwable -> L3e
            if (r0 == r1) goto L40
        L39:
            int r0 = r0.getValue()     // Catch: java.lang.Throwable -> L3e
            goto L43
        L3e:
            r3 = move-exception
            goto L52
        L40:
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.LOCAL     // Catch: java.lang.Throwable -> L3e
            goto L39
        L43:
            r3.writeInt(r0)     // Catch: java.lang.Throwable -> L3e
            boolean r0 = r2.isMirroringRemoteQueue     // Catch: java.lang.Throwable -> L3e
            r3.writeBoolean(r0)     // Catch: java.lang.Throwable -> L3e
            boolean r0 = r2.isLiveRadio     // Catch: java.lang.Throwable -> L3e
            r3.writeBoolean(r0)     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3e
            return
        L52:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3e
            throw r3
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, android.os.Parcelable
    public void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            super.writeToParcel(r2, r3)
            monitor-enter(r1)
            java.lang.String r3 = r1.stationId     // Catch: java.lang.Throwable -> L3b
            r2.writeString(r3)     // Catch: java.lang.Throwable -> L3b
            boolean r3 = r1.match     // Catch: java.lang.Throwable -> L3b
            r0 = 0
            r2.writeInt(r3)     // Catch: java.lang.Throwable -> L3b
            boolean r3 = r1.continuePlayback     // Catch: java.lang.Throwable -> L3b
            r2.writeInt(r3)     // Catch: java.lang.Throwable -> L3b
            com.apple.android.music.playback.model.StoreMediaItem r3 = r1.sourceMediaItem     // Catch: java.lang.Throwable -> L3b
            r2.writeParcelable(r3, r0)     // Catch: java.lang.Throwable -> L3b
            int r3 = r1.minItemsToMaintain     // Catch: java.lang.Throwable -> L3b
            r2.writeInt(r3)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r3 = r1.deviceForwarded     // Catch: java.lang.Throwable -> L3b
            r2.writeString(r3)     // Catch: java.lang.Throwable -> L3b
            int r3 = r1.maxQueueSizeInRequest     // Catch: java.lang.Throwable -> L3b
            r2.writeInt(r3)     // Catch: java.lang.Throwable -> L3b
            int r3 = r1.maxRetryCount     // Catch: java.lang.Throwable -> L3b
            r2.writeInt(r3)     // Catch: java.lang.Throwable -> L3b
            int r3 = r1.insertionNotificationMode     // Catch: java.lang.Throwable -> L3b
            r2.writeInt(r3)     // Catch: java.lang.Throwable -> L3b
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r3 = r1.sourceType     // Catch: java.lang.Throwable -> L3b
            if (r3 == 0) goto L3d
            int r0 = r3.getValue()     // Catch: java.lang.Throwable -> L3b
            goto L3d
        L3b:
            r2 = move-exception
            goto L4c
        L3d:
            r2.writeInt(r0)     // Catch: java.lang.Throwable -> L3b
            boolean r3 = r1.isMirroringRemoteQueue     // Catch: java.lang.Throwable -> L3b
            r2.writeInt(r3)     // Catch: java.lang.Throwable -> L3b
            boolean r3 = r1.isLiveRadio     // Catch: java.lang.Throwable -> L3b
            r2.writeInt(r3)     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3b
            return
        L4c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3b
            throw r2
    }
}
