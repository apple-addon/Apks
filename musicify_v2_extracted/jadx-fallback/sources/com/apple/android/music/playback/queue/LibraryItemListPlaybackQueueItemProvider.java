package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LibraryItemListPlaybackQueueItemProvider extends com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider {
    public static final android.os.Parcelable.Creator<com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider> CREATOR = null;
    private static final java.lang.String TAG = "LibraryItemPlaybackQue";
    private static final long serialVersionUID = 1;
    private java.lang.String cloudAlbumId;
    private java.lang.String cloudLibraryUniversalId;
    private java.lang.String cloudPlaylistId;
    private long containerPersistentId;
    boolean containerPlayCountReported;
    private java.lang.String containerStoreId;
    private p080dc.a coroutineScopeHolder;
    private Nj.InterfaceC1721r0 favoriteListenerJob;
    private boolean isCollaborative;
    private boolean isSmartPlaylist;
    private volatile java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> items;
    private int mediaContainerType;
    private java.lang.String playlistGlobalId;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        com.apple.android.music.mediaapi.models.MediaEntity containerItem;
        private long containerPersistentId;
        private java.lang.String containerStoreId;
        private java.lang.String containerTitle;
        private int containerType;
        int globalShuffleMode;
        private java.util.List<com.apple.android.music.playback.model.LibraryMediaItem> items;
        java.lang.String playActivityFeatureName;

        @java.lang.Deprecated
        java.lang.String playlistVersionHash;
        java.lang.String recommendationId;
        int shuffleMode;
        int startItemIndex;

        public Builder() {
                r2 = this;
                r2.<init>()
                r0 = -1
                r2.startItemIndex = r0
                r1 = 0
                r2.shuffleMode = r1
                r2.globalShuffleMode = r0
                return
        }

        public static /* bridge */ /* synthetic */ long a(com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder r2) {
                long r0 = r2.containerPersistentId
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.String b(com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder r0) {
                java.lang.String r0 = r0.containerStoreId
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.String c(com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder r0) {
                java.lang.String r0 = r0.containerTitle
                return r0
        }

        public static /* bridge */ /* synthetic */ int d(com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder r0) {
                int r0 = r0.containerType
                return r0
        }

        public static /* bridge */ /* synthetic */ java.util.List e(com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder r0) {
                java.util.List<com.apple.android.music.playback.model.LibraryMediaItem> r0 = r0.items
                return r0
        }

        public com.apple.android.music.playback.queue.PlaybackQueueItemProvider build() {
                r2 = this;
                com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider r0 = new com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder containerItem(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                r0 = this;
                r0.containerItem = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder dataSource(Z6.f r8, com.apple.android.music.model.CollectionItemView r9) {
                r7 = this;
                r0 = 0
                r7.containerType = r0
                r1 = 0
                r7.recommendationId = r1
                boolean r1 = r8 instanceof p318p7.a
                if (r1 == 0) goto L89
                r1 = r8
                p7.a r1 = (p318p7.a) r1
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r1.f68117c
                if (r2 == 0) goto L13
                r7.containerItem = r2
            L13:
                android.os.Bundle r1 = r1.f68116b
                if (r1 == 0) goto L24
                java.lang.String r2 = new java.lang.String
                r2.<init>()
                java.lang.String r3 = "titleOfPage"
                java.lang.String r2 = r1.getString(r3, r2)
                if (r2 != 0) goto L29
            L24:
                java.lang.String r2 = new java.lang.String
                r2.<init>()
            L29:
                r7.containerTitle = r2
                if (r1 == 0) goto L3a
                java.lang.String r2 = new java.lang.String
                r2.<init>()
                java.lang.String r3 = "intent_key_recommendation_id"
                java.lang.String r2 = r1.getString(r3, r2)
                if (r2 != 0) goto L3f
            L3a:
                java.lang.String r2 = new java.lang.String
                r2.<init>()
            L3f:
                r7.recommendationId = r2
                r2 = 0
                if (r1 == 0) goto L4b
                java.lang.String r4 = "medialibrary_pid"
                long r2 = r1.getLong(r4, r2)
            L4b:
                r7.containerPersistentId = r2
                if (r1 == 0) goto L5c
                java.lang.String r2 = new java.lang.String
                r2.<init>()
                java.lang.String r3 = "adamId"
                java.lang.String r2 = r1.getString(r3, r2)
                if (r2 != 0) goto L61
            L5c:
                java.lang.String r2 = new java.lang.String
                r2.<init>()
            L61:
                r7.containerStoreId = r2
                if (r1 == 0) goto L6c
                java.lang.String r2 = "intent_key_content_type"
                int r2 = r1.getInt(r2)
                goto L6d
            L6c:
                r2 = r0
            L6d:
                int r2 = com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider.convertContainerTypeToMediaContainerType(r2)
                r7.containerType = r2
                if (r1 == 0) goto L82
                java.lang.String r2 = new java.lang.String
                r2.<init>()
                java.lang.String r3 = "cloudVersionHash"
                java.lang.String r1 = r1.getString(r3, r2)
                if (r1 != 0) goto L87
            L82:
                java.lang.String r1 = new java.lang.String
                r1.<init>()
            L87:
                r7.playlistVersionHash = r1
            L89:
                int r1 = r8.getItemCount()
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r7.items = r2
                boolean r2 = r8.isGroupedCollectionItemDataSource()
                if (r2 == 0) goto Lce
                r2 = r0
            L9b:
                if (r0 >= r1) goto Lf1
                java.util.List r3 = r8.getGroupedCollectionItemAtIndex(r0)
                java.util.Iterator r3 = r3.iterator()
            La5:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto Lcb
                java.lang.Object r4 = r3.next()
                com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
                boolean r5 = r4 instanceof com.apple.android.music.model.PlaybackItem
                if (r5 == 0) goto La5
                com.apple.android.music.playback.model.LibraryMediaItem r5 = new com.apple.android.music.playback.model.LibraryMediaItem
                r6 = r4
                com.apple.android.music.model.PlaybackItem r6 = (com.apple.android.music.model.PlaybackItem) r6
                r5.<init>(r6)
                java.util.List<com.apple.android.music.playback.model.LibraryMediaItem> r6 = r7.items
                r6.add(r5)
                if (r9 == 0) goto Lc8
                if (r4 != r9) goto Lc8
                r7.startItemIndex = r2
            Lc8:
                int r2 = r2 + 1
                goto La5
            Lcb:
                int r0 = r0 + 1
                goto L9b
            Lce:
                r2 = r0
            Lcf:
                if (r0 >= r1) goto Lf1
                com.apple.android.music.model.CollectionItemView r3 = r8.getItemAtIndex(r0)
                boolean r4 = r3 instanceof com.apple.android.music.model.PlaybackItem
                if (r4 == 0) goto Lee
                java.util.List<com.apple.android.music.playback.model.LibraryMediaItem> r4 = r7.items
                com.apple.android.music.playback.model.LibraryMediaItem r5 = new com.apple.android.music.playback.model.LibraryMediaItem
                r6 = r3
                com.apple.android.music.model.PlaybackItem r6 = (com.apple.android.music.model.PlaybackItem) r6
                r5.<init>(r6)
                r4.add(r5)
                if (r9 == 0) goto Lec
                if (r3 != r9) goto Lec
                r7.startItemIndex = r2
            Lec:
                int r2 = r2 + 1
            Lee:
                int r0 = r0 + 1
                goto Lcf
            Lf1:
                return r7
        }

        public com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder globalShuffleMode(int r1) {
                r0 = this;
                r0.globalShuffleMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder playActivityFeatureName(java.lang.String r1) {
                r0 = this;
                r0.playActivityFeatureName = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder recommendationId(java.lang.String r1) {
                r0 = this;
                r0.recommendationId = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder shuffleMode(int r1) {
                r0 = this;
                r0.shuffleMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder startItemIndex(int r1) {
                r0 = this;
                r0.startItemIndex = r1
                return r0
        }
    }

    static {
            com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider$1 r0 = new com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider$1
            r0.<init>()
            com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.CREATOR = r0
            return
    }

    public LibraryItemListPlaybackQueueItemProvider() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.containerStoreId = r0
            return
    }

    private LibraryItemListPlaybackQueueItemProvider(android.os.Parcel r4) {
            r3 = this;
            r3.<init>(r4)
            java.lang.String r0 = ""
            r3.containerStoreId = r0
            int r0 = r4.readInt()
            r3.mediaContainerType = r0
            java.util.Vector r0 = new java.util.Vector
            r0.<init>()
            r3.items = r0
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r0 = r3.items
            android.os.Parcelable$Creator<com.apple.android.music.playback.model.LibraryMediaItem> r1 = com.apple.android.music.playback.model.LibraryMediaItem.CREATOR
            r4.readTypedList(r0, r1)
            java.lang.String r0 = r4.readString()
            r3.containerStoreId = r0
            long r0 = r4.readLong()
            r3.containerPersistentId = r0
            java.lang.String r0 = r4.readString()
            r3.cloudAlbumId = r0
            java.lang.String r0 = r4.readString()
            r3.cloudPlaylistId = r0
            java.lang.String r0 = r4.readString()
            r3.cloudLibraryUniversalId = r0
            java.lang.String r0 = r4.readString()
            r3.playlistGlobalId = r0
            byte r0 = r4.readByte()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L49
            r0 = r2
            goto L4a
        L49:
            r0 = r1
        L4a:
            r3.isSmartPlaylist = r0
            byte r4 = r4.readByte()
            if (r4 != r2) goto L53
            r1 = r2
        L53:
            r3.isCollaborative = r1
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r3 = r3.items
            r3.size()
            return
    }

    public /* synthetic */ LibraryItemListPlaybackQueueItemProvider(android.os.Parcel r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private LibraryItemListPlaybackQueueItemProvider(com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder r5) {
            r4 = this;
            r4.<init>()
            java.lang.String r0 = ""
            r4.containerStoreId = r0
            int r0 = com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder.d(r5)
            r4.mediaContainerType = r0
            int r0 = r5.startItemIndex
            r4.startItemIndex = r0
            int r0 = r5.shuffleMode
            r4.shuffleMode = r0
            int r0 = r5.globalShuffleMode
            r4.globalShuffleMode = r0
            java.lang.String r0 = r5.playActivityFeatureName
            r4.playActivityFeatureName = r0
            java.lang.String r0 = r5.recommendationId
            r4.recommendationId = r0
            java.lang.String r0 = com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder.b(r5)
            r4.containerStoreId = r0
            long r0 = com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder.a(r5)
            r4.containerPersistentId = r0
            java.lang.String r0 = com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder.c(r5)
            r4.containerTitle = r0
            r0 = 0
            r4.containerPlayCountReported = r0
            java.util.Vector r1 = new java.util.Vector
            r1.<init>()
            r4.items = r1
            java.util.List r1 = com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder.e(r5)
            int r1 = r1.size()
        L45:
            if (r0 >= r1) goto L59
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r2 = r4.items
            java.util.List r3 = com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder.e(r5)
            java.lang.Object r3 = r3.get(r0)
            com.apple.android.music.playback.model.LibraryMediaItem r3 = (com.apple.android.music.playback.model.LibraryMediaItem) r3
            r2.add(r3)
            int r0 = r0 + 1
            goto L45
        L59:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r5.containerItem
            if (r0 == 0) goto Ldc
            java.lang.Long r1 = r0.getPersistentId()
            if (r1 == 0) goto L68
            long r1 = r1.longValue()
            goto L6a
        L68:
            r1 = 0
        L6a:
            r4.containerPersistentId = r1
            java.lang.String r1 = r0.getId()
            r4.containerStoreId = r1
            java.lang.String r5 = r5.playlistVersionHash
            r4.playlistVersionHash = r5
            boolean r5 = r0 instanceof com.apple.android.music.mediaapi.models.Album
            if (r5 == 0) goto L83
            com.apple.android.music.mediaapi.models.Album r0 = (com.apple.android.music.mediaapi.models.Album) r0
            java.lang.String r5 = r0.getCloudId()
            r4.cloudAlbumId = r5
            goto Ldc
        L83:
            boolean r5 = r0 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r5 == 0) goto Ldc
            com.apple.android.music.mediaapi.models.Playlist r0 = (com.apple.android.music.mediaapi.models.Playlist) r0
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r0.getLibraryAttributes()
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r5
            java.util.Objects.requireNonNull(r5)
            boolean r0 = r5.isPublic()
            if (r0 != 0) goto L9e
            boolean r0 = r5.isSubscribed()
            if (r0 == 0) goto La4
        L9e:
            java.lang.String r0 = r5.getGlobalId()
            r4.playlistGlobalId = r0
        La4:
            java.lang.String r0 = r5.getUniversalCloudId()
            r4.cloudLibraryUniversalId = r0
            java.lang.String r0 = r5.getCloudId()
            r4.cloudPlaylistId = r0
            boolean r0 = r5.isSmart()
            r4.isSmartPlaylist = r0
            boolean r0 = r5.isCollaborative()
            r4.isCollaborative = r0
            java.lang.String r0 = r4.playlistVersionHash
            if (r0 == 0) goto Lc6
            int r0 = r0.length()
            if (r0 != 0) goto Ldc
        Lc6:
            java.lang.String r0 = r5.getCloudVersionHash()
            if (r0 == 0) goto Ldc
            java.lang.String r0 = r5.getCloudVersionHash()
            int r0 = r0.length()
            if (r0 <= 0) goto Ldc
            java.lang.String r5 = r5.getCloudVersionHash()
            r4.playlistVersionHash = r5
        Ldc:
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r5 = r4.items
            r5.size()
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r4 = r4.items
            r4.size()
            return
    }

    public /* synthetic */ LibraryItemListPlaybackQueueItemProvider(com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.Builder r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider r0, com.apple.android.music.common.v0 r1) {
            kotlin.Unit r0 = r0.lambda$listenForEntityChangeNotifications$0(r1)
            return r0
    }

    private kotlin.Unit lambda$listenForEntityChangeNotifications$0(com.apple.android.music.common.v0 r3) {
            r2 = this;
            int r0 = r3.f41791b
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            int r1 = r0.getCurrentIndex()
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getItemAtIndex(r1)
            if (r0 == 0) goto L31
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r0.getItem()
            java.lang.String r1 = r1.getPlaybackStoreId()
            java.lang.String r3 = r3.f41790a
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L31
            long r0 = r0.getPlaybackQueueId()
            int r3 = com.apple.android.music.playback.queue.LocalPlaybackQueueManager.providerIndex(r0)
            android.os.Handler r2 = r2.eventHandler
            r0 = 4
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r3, r1)
            r2.sendToTarget()
        L31:
            r2 = 0
            return r2
    }

    public java.lang.String getCloudAlbumId() {
            r0 = this;
            java.lang.String r0 = r0.containerStoreId
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getContainerCloudLibraryUniversalId() {
            r0 = this;
            java.lang.String r0 = r0.cloudLibraryUniversalId
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public long getContainerPersistentId() {
            r2 = this;
            long r0 = r2.containerPersistentId
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getContainerStoreId() {
            r0 = this;
            java.lang.String r0 = r0.containerStoreId
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getContainerType() {
            r0 = this;
            int r0 = r0.mediaContainerType
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public com.apple.android.music.playback.model.PlayerMediaItem getItemAtIndex(int r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r0 = r1.items     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            if (r0 == 0) goto L1d
            if (r2 < 0) goto L1d
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r0 = r1.items     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            if (r2 >= r0) goto L1d
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r0 = r1.items     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            com.apple.android.music.playback.model.PlayerMediaItem r2 = (com.apple.android.music.playback.model.PlayerMediaItem) r2     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            return r2
        L19:
            r2 = move-exception
            goto L33
        L1b:
            r2 = move-exception
            goto L2d
        L1d:
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r2 = r1.items     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r2 = r1.items     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            if (r2 != 0) goto L27
            goto L30
        L27:
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r2 = r1.items     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            r2.size()     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1b
            goto L30
        L2d:
            r2.getMessage()     // Catch: java.lang.Throwable -> L19
        L30:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            r1 = 0
            return r1
        L33:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            throw r2
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getItemCount() {
            r1 = this;
            monitor-enter(r1)
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r0 = r1.items     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            if (r0 == 0) goto L13
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r0 = r1.items     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            int r0 = r0.size()     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            return r0
        Ld:
            r0 = move-exception
            goto L16
        Lf:
            r0 = move-exception
            r0.getMessage()     // Catch: java.lang.Throwable -> Ld
        L13:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            r1 = 0
            return r1
        L16:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isCollaborative() {
            r0 = this;
            boolean r0 = r0.isCollaborative
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isEditable() {
            r0 = this;
            boolean r0 = r0.isDynamic()
            r0 = r0 ^ 1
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
            Vb.A0 r1 = new Vb.A0
            r2 = 3
            r1.<init>(r3, r2)
            Nj.J0 r0 = com.apple.android.music.common.activity.H.a.a(r0, r1)
            r3.favoriteListenerJob = r0
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r13, int r14) {
            r12 = this;
            super.populatePlayActivityEventForIndex(r13, r14)
            com.apple.android.music.playback.model.PlayerMediaItem r14 = r12.getItemAtIndex(r14)
            r0 = 1
            if (r14 == 0) goto L58
            int r1 = r12.mediaContainerType
            int r2 = com.apple.android.music.common.C3494u0.f41785a
            r2 = 3
            if (r1 == r0) goto L1d
            r3 = 2
            r4 = 4
            if (r1 == r3) goto L22
            if (r1 == r2) goto L1f
            r2 = 6
            if (r1 == r4) goto L1d
            if (r1 == r2) goto L1f
            r2 = 0
        L1d:
            r10 = r2
            goto L23
        L1f:
            r2 = 9
            goto L1d
        L22:
            r10 = r4
        L23:
            boolean r1 = r12.containerPlayCountReported
            if (r1 != 0) goto L2c
            long r1 = r12.containerPersistentId
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.updateContainerPlayCountIfNeeded(r13, r10, r1)
        L2c:
            com.apple.android.music.playback.queue.LibraryContainerItemInfo r3 = new com.apple.android.music.playback.queue.LibraryContainerItemInfo
            java.lang.String r4 = r12.cloudAlbumId
            java.lang.String r5 = r12.cloudPlaylistId
            java.lang.String r6 = r12.cloudLibraryUniversalId
            java.lang.String r7 = r12.playlistGlobalId
            boolean r8 = r12.isSmartPlaylist
            java.lang.String r9 = r12.getContainerStoreId()
            java.lang.String r11 = r12.playlistVersionHash
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.populatePlayActivityForContainer(r14, r13, r3)
            com.apple.android.music.playback.model.LibraryMediaItem r14 = (com.apple.android.music.playback.model.LibraryMediaItem) r14
            java.lang.String r14 = com.apple.android.music.playback.queue.UtilsKt.collectDebugInformation(r14)
            r13.debugInformation(r14)
            int r14 = r13.eventType
            if (r14 != 0) goto L58
            boolean r14 = r12.isCollaborative()
            r13.isCollaborative(r14)
        L58:
            r12.containerPlayCountReported = r0
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() throws java.lang.Exception {
            r2 = this;
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r0 = r2.items
            r1 = 1
            if (r0 == 0) goto L10
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r0 = r2.items
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Le
            goto L10
        Le:
            r0 = 0
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 == 0) goto L1a
            android.os.Handler r2 = r2.eventHandler
            r0 = 2
            r2.sendEmptyMessage(r0)
            return
        L1a:
            dc.a r0 = new dc.a
            r0.<init>()
            r2.coroutineScopeHolder = r0
            r2.listenForEntityChangeNotifications()
            android.os.Handler r2 = r2.eventHandler
            r2.sendEmptyMessage(r1)
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void readExternal(java.io.ObjectInput r3) throws java.io.IOException, java.lang.ClassNotFoundException {
            r2 = this;
            super.readExternal(r3)
            int r0 = r3.readInt()
            r2.mediaContainerType = r0
            java.lang.Object r0 = r3.readObject()
            java.util.Vector r0 = (java.util.Vector) r0
            r2.items = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.containerStoreId = r0
            long r0 = r3.readLong()
            r2.containerPersistentId = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.cloudAlbumId = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.cloudPlaylistId = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.cloudLibraryUniversalId = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.playlistGlobalId = r0
            boolean r0 = r3.readBoolean()
            r2.isSmartPlaylist = r0
            boolean r3 = r3.readBoolean()
            r2.isCollaborative = r3
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean r2) {
            r1 = this;
            super.release(r2)
            dc.a r1 = r1.coroutineScopeHolder
            if (r1 == 0) goto Lf
            Uj.d r1 = r1.f56728a
            java.lang.String r2 = "Provider released"
            r0 = 0
            Nj.H.c(r1, r2, r0)
        Lf:
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LibraryItemListPlaybackQueueItemProvider, mediaContainerType = "
            r0.<init>(r1)
            int r2 = r2.mediaContainerType
            java.lang.String r1 = "}"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r3) throws java.io.IOException {
            r2 = this;
            super.writeExternal(r3)
            int r0 = r2.mediaContainerType
            r3.writeInt(r0)
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r0 = r2.items
            r3.writeObject(r0)
            java.lang.String r0 = r2.containerStoreId
            r3.writeObject(r0)
            long r0 = r2.containerPersistentId
            r3.writeLong(r0)
            java.lang.String r0 = r2.cloudAlbumId
            r3.writeObject(r0)
            java.lang.String r0 = r2.cloudPlaylistId
            r3.writeObject(r0)
            java.lang.String r0 = r2.cloudLibraryUniversalId
            r3.writeObject(r0)
            java.lang.String r0 = r2.playlistGlobalId
            r3.writeObject(r0)
            boolean r0 = r2.isSmartPlaylist
            r3.writeBoolean(r0)
            boolean r2 = r2.isCollaborative
            r3.writeBoolean(r2)
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, android.os.Parcelable
    public void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            super.writeToParcel(r3, r4)
            int r4 = r2.mediaContainerType
            r3.writeInt(r4)
            java.util.Vector<com.apple.android.music.playback.model.LibraryMediaItem> r4 = r2.items
            r3.writeTypedList(r4)
            java.lang.String r4 = r2.containerStoreId
            r3.writeString(r4)
            long r0 = r2.containerPersistentId
            r3.writeLong(r0)
            java.lang.String r4 = r2.cloudAlbumId
            r3.writeString(r4)
            java.lang.String r4 = r2.cloudPlaylistId
            r3.writeString(r4)
            java.lang.String r4 = r2.cloudLibraryUniversalId
            r3.writeString(r4)
            java.lang.String r4 = r2.playlistGlobalId
            r3.writeString(r4)
            boolean r4 = r2.isSmartPlaylist
            r3.writeByte(r4)
            boolean r2 = r2.isCollaborative
            r3.writeByte(r2)
            return
    }
}
