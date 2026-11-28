package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class StorePlaybackQueueItemProvider extends com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider {
    public static final android.os.Parcelable.Creator<com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider> CREATOR = null;
    private static final java.lang.String TAG = "StorePlaybackQueue";
    private static final long serialVersionUID = 1;
    private volatile java.lang.String containerId;
    private volatile int containerType;
    private java.lang.Boolean isExplicitAllowed;
    private volatile android.database.Cursor itemCursor;
    private volatile java.util.List<com.apple.android.music.playback.model.StoreMediaItem> items;
    private java.lang.String[] subscriptionItemIds;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        int globalShuffleMode;
        int insertionNotificationMode;
        java.lang.Boolean isExplicitAllowed;
        boolean isMirroringRemoteQueue;
        java.lang.String playActivityFeatureName;
        java.lang.String playlistVersionHash;
        java.lang.String recommendationId;
        int shuffleMode;
        int startItemIndex;
        java.lang.String[] subscriptionItemIds;

        public Builder(java.lang.String... r3) {
                r2 = this;
                r2.<init>()
                r0 = -1
                r2.startItemIndex = r0
                r1 = 0
                r2.shuffleMode = r1
                r2.globalShuffleMode = r0
                r0 = 2
                r2.insertionNotificationMode = r0
                r2.isMirroringRemoteQueue = r1
                r2.subscriptionItemIds = r3
                return
        }

        public com.apple.android.music.playback.queue.PlaybackQueueItemProvider build() {
                r2 = this;
                com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider r0 = new com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        public com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider.Builder globalShuffleMode(int r1) {
                r0 = this;
                r0.globalShuffleMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider.Builder isMirroringRemoteQueue(boolean r1) {
                r0 = this;
                r0.isMirroringRemoteQueue = r1
                return r0
        }

        public com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider.Builder playActivityFeatureName(java.lang.String r1) {
                r0 = this;
                r0.playActivityFeatureName = r1
                return r0
        }

        public com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider.Builder playlistVersionHash(java.lang.String r1) {
                r0 = this;
                r0.playlistVersionHash = r1
                return r0
        }

        public com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider.Builder recommendationId(java.lang.String r1) {
                r0 = this;
                r0.recommendationId = r1
                return r0
        }

        public com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider.Builder setInsertionNotificationMode(int r1) {
                r0 = this;
                r0.insertionNotificationMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider.Builder setIsExplicitAllowed(java.lang.Boolean r1) {
                r0 = this;
                r0.isExplicitAllowed = r1
                return r0
        }

        public com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider.Builder shuffleMode(int r1) {
                r0 = this;
                r0.shuffleMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider.Builder startItemIndex(int r1) {
                r0 = this;
                r0.startItemIndex = r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class UpdateDatabaseTask implements java.lang.Runnable {
        final /* synthetic */ com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider this$0;

        private UpdateDatabaseTask(com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public /* synthetic */ UpdateDatabaseTask(com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r0 = this;
                com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider r0 = r0.this$0
                r0.updateDatabase()
                return
        }
    }

    static {
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$1 r0 = new com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$1
            r0.<init>()
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider.CREATOR = r0
            return
    }

    public StorePlaybackQueueItemProvider() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.containerType = r0
            r0 = 0
            r1.containerId = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.isExplicitAllowed = r0
            return
    }

    private StorePlaybackQueueItemProvider(android.os.Parcel r2) {
            r1 = this;
            r1.<init>(r2)
            r0 = 0
            r1.containerType = r0
            r0 = 0
            r1.containerId = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.isExplicitAllowed = r0
            int r0 = r2.readInt()
            java.lang.String[] r0 = new java.lang.String[r0]
            r1.subscriptionItemIds = r0
            r2.readStringArray(r0)
            return
    }

    public /* synthetic */ StorePlaybackQueueItemProvider(android.os.Parcel r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private StorePlaybackQueueItemProvider(com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider.Builder r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.containerType = r0
            r0 = 0
            r1.containerId = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.isExplicitAllowed = r0
            java.lang.String[] r0 = r2.subscriptionItemIds
            r1.subscriptionItemIds = r0
            int r0 = r2.shuffleMode
            r1.shuffleMode = r0
            int r0 = r2.globalShuffleMode
            r1.globalShuffleMode = r0
            int r0 = r2.startItemIndex
            r1.startItemIndex = r0
            java.lang.String r0 = r2.playActivityFeatureName
            r1.playActivityFeatureName = r0
            java.lang.String r0 = r2.recommendationId
            r1.recommendationId = r0
            java.lang.String r0 = r2.playlistVersionHash
            r1.playlistVersionHash = r0
            int r0 = r2.insertionNotificationMode
            r1.insertionNotificationMode = r0
            boolean r0 = r2.isMirroringRemoteQueue
            r1.isMirroringRemoteQueue = r0
            java.lang.Boolean r2 = r2.isExplicitAllowed
            r1.isExplicitAllowed = r2
            return
    }

    public /* synthetic */ StorePlaybackQueueItemProvider(com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider.Builder r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private java.util.List<com.apple.android.music.playback.model.StoreMediaItem> filterExplicitItems(java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r5) {
            r4 = this;
            lb.a r0 = Oc.c.h()
            boolean r0 = r0.m()
            if (r0 == 0) goto L3d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r5.iterator()
        L13:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L36
            java.lang.Object r2 = r1.next()
            com.apple.android.music.playback.model.StoreMediaItem r2 = (com.apple.android.music.playback.model.StoreMediaItem) r2
            boolean r3 = r2.isPlayableContent()
            if (r3 == 0) goto L13
            boolean r3 = r4.isExplicitAllowed()
            if (r3 != 0) goto L32
            boolean r3 = r2.isExplicitContent()
            if (r3 == 0) goto L32
            goto L13
        L32:
            r0.add(r2)
            goto L13
        L36:
            r5.size()
            r0.size()
            return r0
        L3d:
            return r5
    }

    private boolean hasInvalidValues(java.lang.String[] r4) {
            r3 = this;
            int r3 = r4.length
            r0 = 0
            r1 = r0
        L3:
            if (r1 >= r3) goto Le
            r2 = r4[r1]
            if (r2 != 0) goto Lb
            r3 = 1
            return r3
        Lb:
            int r1 = r1 + 1
            goto L3
        Le:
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
            r0 = this;
            java.lang.String r0 = r0.containerId
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getContainerType() {
            r0 = this;
            int r0 = r0.containerType
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public com.apple.android.music.playback.model.PlayerMediaItem getItemAtIndex(int r2) {
            r1 = this;
            monitor-enter(r1)
            android.database.Cursor r0 = r1.itemCursor     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            if (r0 == 0) goto L28
            android.database.Cursor r0 = r1.itemCursor     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            boolean r0 = r0.isClosed()     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            if (r0 != 0) goto L28
            if (r2 < 0) goto L28
            android.database.Cursor r0 = r1.itemCursor     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            int r0 = r0.getCount()     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            if (r2 >= r0) goto L28
            android.database.Cursor r0 = r1.itemCursor     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            r0.moveToPosition(r2)     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            android.database.Cursor r2 = r1.itemCursor     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            com.apple.android.music.playback.model.StoreMediaItem r2 = com.apple.android.music.playback.model.StoreMediaItemMapper.fromCursor(r2)     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            return r2
        L24:
            r2 = move-exception
            goto L65
        L26:
            r2 = move-exception
            goto L5f
        L28:
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r0 = r1.items     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            if (r0 == 0) goto L40
            if (r2 < 0) goto L40
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r0 = r1.items     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            if (r2 >= r0) goto L40
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r0 = r1.items     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            com.apple.android.music.playback.model.PlayerMediaItem r2 = (com.apple.android.music.playback.model.PlayerMediaItem) r2     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            return r2
        L40:
            android.database.Cursor r2 = r1.itemCursor     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            android.database.Cursor r2 = r1.itemCursor     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            if (r2 != 0) goto L4a
            goto L4f
        L4a:
            android.database.Cursor r2 = r1.itemCursor     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            r2.getCount()     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
        L4f:
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r2 = r1.items     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r2 = r1.items     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            if (r2 != 0) goto L59
            goto L62
        L59:
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r2 = r1.items     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            r2.size()     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L26
            goto L62
        L5f:
            r2.getMessage()     // Catch: java.lang.Throwable -> L24
        L62:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            r1 = 0
            return r1
        L65:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            throw r2
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getItemCount() {
            r1 = this;
            monitor-enter(r1)
            android.database.Cursor r0 = r1.itemCursor     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            if (r0 == 0) goto L11
            android.database.Cursor r0 = r1.itemCursor     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            int r0 = r0.getCount()     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            return r0
        Ld:
            r0 = move-exception
            goto L23
        Lf:
            r0 = move-exception
            goto L1d
        L11:
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r0 = r1.items     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            if (r0 == 0) goto L20
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r0 = r1.items     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            int r0 = r0.size()     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            return r0
        L1d:
            r0.getMessage()     // Catch: java.lang.Throwable -> Ld
        L20:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            r1 = 0
            return r1
        L23:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isCollaborative() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isEditable() {
            r0 = this;
            boolean r0 = r0.isDynamic()
            r0 = r0 ^ 1
            return r0
    }

    public boolean isExplicitAllowed() {
            r1 = this;
            java.lang.Boolean r1 = r1.isExplicitAllowed
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r1 = java.util.Objects.requireNonNullElse(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            return r1
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void listenForEntityChangeNotifications() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r4, int r5) {
            r3 = this;
            super.populatePlayActivityEventForIndex(r4, r5)
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r3.getItemAtIndex(r5)
            if (r5 == 0) goto L31
            java.lang.String r0 = r3.getContainerStoreId()
            int r1 = r3.containerType
            r2 = 2
            if (r1 == r2) goto L1c
            if (r0 == 0) goto L24
            long r0 = java.lang.Long.parseLong(r0)
            r4.containerAdamId(r0)
            goto L24
        L1c:
            r4.playlistGlobalId(r0)
            java.lang.String r3 = r3.playlistVersionHash
            r4.playlistVersionHash(r3)
        L24:
            java.lang.String r3 = r5.getSubscriptionStoreId()
            if (r3 == 0) goto L31
            long r0 = java.lang.Long.parseLong(r3)
            r4.itemSubscriptionId(r0)
        L31:
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() throws java.lang.Exception {
            r8 = this;
            java.lang.String[] r0 = r8.subscriptionItemIds
            if (r0 == 0) goto Le0
            int r1 = r0.length
            if (r1 == 0) goto Le0
            boolean r0 = r8.hasInvalidValues(r0)
            if (r0 != 0) goto Le0
            com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao r0 = new com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r8.playbackQueueManager
            r0.<init>(r1)
            android.database.Cursor r0 = r0.queryItems(r8)
            r8.itemCursor = r0
            android.database.Cursor r0 = r8.itemCursor
            if (r0 == 0) goto L26
            android.database.Cursor r0 = r8.itemCursor
            int r0 = r0.getCount()
            if (r0 != 0) goto Ld7
        L26:
            android.database.Cursor r0 = r8.itemCursor
            r1 = 0
            if (r0 == 0) goto L32
            android.database.Cursor r0 = r8.itemCursor
            r0.close()
            r8.itemCursor = r1
        L32:
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r8.playerContext
            boolean r0 = r0.canMakeNetworkRequestWithCurrentConditions()
            if (r0 == 0) goto Ld8
            r0 = 1
            java.lang.String[] r2 = r8.subscriptionItemIds     // Catch: java.lang.Exception -> L73
            java.lang.String r3 = "play"
            java.util.Map r2 = com.apple.android.music.playback.queue.LookupHelper.lookupItemsBlocking(r2, r3)     // Catch: java.lang.Exception -> L73
            r2.size()     // Catch: java.lang.Exception -> L73
            boolean r3 = r2.isEmpty()     // Catch: java.lang.Exception -> L73
            if (r3 != 0) goto Lc7
            java.lang.String[] r3 = r8.subscriptionItemIds     // Catch: java.lang.Exception -> L73
            int r4 = r3.length     // Catch: java.lang.Exception -> L73
            r5 = 0
            if (r4 != r0) goto L7d
            r1 = r3[r5]     // Catch: java.lang.Exception -> L73
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Exception -> L73
            com.apple.android.music.playback.model.StoreMediaItemContainer r1 = (com.apple.android.music.playback.model.StoreMediaItemContainer) r1     // Catch: java.lang.Exception -> L73
            if (r1 == 0) goto L75
            int r2 = r1.getType()     // Catch: java.lang.Exception -> L73
            r8.containerType = r2     // Catch: java.lang.Exception -> L73
            java.lang.String r2 = r1.getId()     // Catch: java.lang.Exception -> L73
            r8.containerId = r2     // Catch: java.lang.Exception -> L73
            java.util.List r1 = r1.getItems()     // Catch: java.lang.Exception -> L73
            java.util.List r1 = r8.filterExplicitItems(r1)     // Catch: java.lang.Exception -> L73
            r8.items = r1     // Catch: java.lang.Exception -> L73
            goto Lab
        L73:
            r1 = move-exception
            goto Lcf
        L75:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L73
            java.lang.String r2 = "prepareInternal() container cannot be null"
            r1.<init>(r2)     // Catch: java.lang.Exception -> L73
            throw r1     // Catch: java.lang.Exception -> L73
        L7d:
            r8.containerType = r5     // Catch: java.lang.Exception -> L73
            r8.containerId = r1     // Catch: java.lang.Exception -> L73
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> L73
            java.lang.String[] r3 = r8.subscriptionItemIds     // Catch: java.lang.Exception -> L73
            int r3 = r3.length     // Catch: java.lang.Exception -> L73
            r1.<init>(r3)     // Catch: java.lang.Exception -> L73
            r8.items = r1     // Catch: java.lang.Exception -> L73
            java.lang.String[] r1 = r8.subscriptionItemIds     // Catch: java.lang.Exception -> L73
            int r3 = r1.length     // Catch: java.lang.Exception -> L73
            r4 = r5
        L8f:
            if (r4 >= r3) goto Lab
            r6 = r1[r4]     // Catch: java.lang.Exception -> L73
            java.lang.Object r6 = r2.get(r6)     // Catch: java.lang.Exception -> L73
            com.apple.android.music.playback.model.StoreMediaItemContainer r6 = (com.apple.android.music.playback.model.StoreMediaItemContainer) r6     // Catch: java.lang.Exception -> L73
            if (r6 == 0) goto La8
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r7 = r8.items     // Catch: java.lang.Exception -> L73
            java.util.List r6 = r6.getItems()     // Catch: java.lang.Exception -> L73
            java.util.List r6 = r8.filterExplicitItems(r6)     // Catch: java.lang.Exception -> L73
            r7.addAll(r6)     // Catch: java.lang.Exception -> L73
        La8:
            int r4 = r4 + 1
            goto L8f
        Lab:
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r1 = r8.items     // Catch: java.lang.Exception -> L73
            if (r1 == 0) goto Lc1
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r1 = r8.items     // Catch: java.lang.Exception -> L73
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Exception -> L73
            if (r1 != 0) goto Lc1
            java.util.concurrent.ExecutorService r1 = r8.backgroundExecutorService     // Catch: java.lang.Exception -> L73
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$UpdateDatabaseTask r2 = new com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$UpdateDatabaseTask     // Catch: java.lang.Exception -> L73
            r2.<init>(r8, r5)     // Catch: java.lang.Exception -> L73
            r1.submit(r2)     // Catch: java.lang.Exception -> L73
        Lc1:
            android.os.Handler r1 = r8.eventHandler     // Catch: java.lang.Exception -> L73
            r1.sendEmptyMessage(r0)     // Catch: java.lang.Exception -> L73
            return
        Lc7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L73
            java.lang.String r2 = "prepareInternal() containersById is empty"
            r1.<init>(r2)     // Catch: java.lang.Exception -> L73
            throw r1     // Catch: java.lang.Exception -> L73
        Lcf:
            r1.getMessage()
            android.os.Handler r8 = r8.eventHandler
            r8.sendEmptyMessage(r0)
        Ld7:
            return
        Ld8:
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r8 = new com.apple.android.music.playback.model.NetworkConnectionDeniedException
            java.lang.String r0 = "Network is unreachable with current settings"
            r8.<init>(r0)
            throw r8
        Le0:
            java.io.IOException r8 = new java.io.IOException
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Subscription item ids cannot be empty"
            r0.<init>(r1)
            r8.<init>(r0)
            throw r8
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void readExternal(java.io.ObjectInput r1) throws java.io.IOException, java.lang.ClassNotFoundException {
            r0 = this;
            super.readExternal(r1)
            java.lang.Object r1 = r1.readObject()
            java.lang.String[] r1 = (java.lang.String[]) r1
            r0.subscriptionItemIds = r1
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean r2) {
            r1 = this;
            super.release(r2)
            android.database.Cursor r0 = r1.itemCursor
            if (r0 == 0) goto Lf
            android.database.Cursor r0 = r1.itemCursor
            r0.close()
            r0 = 0
            r1.itemCursor = r0
        Lf:
            if (r2 == 0) goto L1d
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r1.playbackQueueManager
            if (r2 == 0) goto L1d
            com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao r0 = new com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao
            r0.<init>(r2)
            r0.deleteItems(r1)
        L1d:
            return
    }

    public java.lang.String toString() {
            r1 = this;
            java.lang.String[] r0 = r1.subscriptionItemIds
            java.lang.String r0 = java.util.Arrays.toString(r0)
            int r1 = r1.startItemIndex
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            java.lang.String r0 = "StorePlaybackQueueItemProvider{id(s) = %s, startItemIndex = %d}"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            return r1
    }

    public void updateDatabase() {
            r2 = this;
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r0 = r2.items
            if (r0 == 0) goto L30
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r0 = r2.items
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L30
            com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao r0 = new com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r2.playbackQueueManager
            r0.<init>(r1)
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r1 = r2.items
            int r1 = r0.insertItems(r2, r1)
            if (r1 == 0) goto L30
            monitor-enter(r2)
            android.database.Cursor r0 = r0.queryItems(r2)     // Catch: java.lang.Throwable -> L2a
            r2.itemCursor = r0     // Catch: java.lang.Throwable -> L2a
            android.database.Cursor r0 = r2.itemCursor     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L2c
            r0 = 0
            r2.items = r0     // Catch: java.lang.Throwable -> L2a
            goto L2c
        L2a:
            r0 = move-exception
            goto L2e
        L2c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            return
        L2e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            throw r0
        L30:
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r1) throws java.io.IOException {
            r0 = this;
            super.writeExternal(r1)
            java.lang.String[] r0 = r0.subscriptionItemIds
            r1.writeObject(r0)
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            super.writeToParcel(r1, r2)
            java.lang.String[] r2 = r0.subscriptionItemIds
            int r2 = r2.length
            r1.writeInt(r2)
            java.lang.String[] r0 = r0.subscriptionItemIds
            r1.writeStringArray(r0)
            return
    }
}
