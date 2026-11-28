package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LibraryItemPlaybackQueueItemProvider extends com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider {
    public static final android.os.Parcelable.Creator<com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider> CREATOR = null;
    private static final java.lang.String TAG = "LibItmPlaybackQueue";
    private static final java.util.HashMap<java.lang.Integer, com.apple.android.music.model.CollectionItemView> parcelItemStore = null;
    private static final long serialVersionUID = 3;
    private java.lang.String cloudAlbumId;
    private java.lang.String cloudLibraryUniversalId;
    private java.lang.String cloudPlaylistId;
    private java.lang.String containerArtworkToken;
    private boolean containerPlayCountReported;
    private long currentPlaylistItemPersistentId;
    private Ah.b entityChangesDisposable;
    private int filterByContentType;
    private long filterById;
    private boolean filterOfflineContent;
    private boolean isCollaborative;
    private boolean isSmartPlaylist;
    private com.apple.android.music.model.CollectionItemView item;
    private int itemContentType;
    private long itemPersistentId;
    private java.lang.String itemStoreId;
    private java.lang.String playlistGlobalId;
    private int postUpdatedIndex;
    private int preUpdatedIndex;
    private boolean queryOnlyLibraryItems;
    private volatile com.apple.android.medialibrary.results.l queryResults;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        int filterByContentType;
        long filterById;
        boolean filterOfflineContent;
        int globalShuffleMode;
        int insertionNotificationMode;
        boolean isMirroringRemoteQueue;
        com.apple.android.music.model.CollectionItemView item;
        java.lang.String playActivityFeatureName;
        java.lang.String playlistVersionHash;
        java.lang.String recommendationId;
        int shuffleMode;
        int startItemIndex;

        public Builder(com.apple.android.music.model.CollectionItemView r5) {
                r4 = this;
                r4.<init>()
                r0 = -1
                r4.startItemIndex = r0
                r1 = 0
                r4.shuffleMode = r1
                r4.globalShuffleMode = r0
                r4.filterOfflineContent = r1
                r4.filterByContentType = r1
                r2 = 0
                r4.filterById = r2
                r0 = 2
                r4.insertionNotificationMode = r0
                r4.isMirroringRemoteQueue = r1
                r4.item = r5
                return
        }

        public com.apple.android.music.playback.queue.PlaybackQueueItemProvider build() {
                r2 = this;
                com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r0 = new com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.Builder filterByContentType(int r1) {
                r0 = this;
                r0.filterByContentType = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.Builder filterById(long r1) {
                r0 = this;
                r0.filterById = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.Builder filterOfflineContent(boolean r1) {
                r0 = this;
                r0.filterOfflineContent = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.Builder globalShuffleMode(int r1) {
                r0 = this;
                r0.globalShuffleMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.Builder isMirroringRemoteQueue(boolean r1) {
                r0 = this;
                r0.isMirroringRemoteQueue = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.Builder playActivityFeatureName(java.lang.String r1) {
                r0 = this;
                r0.playActivityFeatureName = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.Builder playlistVersionHash(java.lang.String r1) {
                r0 = this;
                r0.playlistVersionHash = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.Builder recommendationId(java.lang.String r1) {
                r0 = this;
                r0.recommendationId = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.Builder setInsertionNotificationMode(int r1) {
                r0 = this;
                r0.insertionNotificationMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.Builder shuffleMode(int r1) {
                r0 = this;
                r0.shuffleMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.Builder startItemIndex(int r1) {
                r0 = this;
                r0.startItemIndex = r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class UpdateItemMetadataTask implements java.lang.Runnable {
        final long itemPersistentId;
        final /* synthetic */ com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider this$0;

        public UpdateItemMetadataTask(com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r1, long r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.itemPersistentId = r2
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r8 = this;
                com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r0 = r8.this$0
                com.apple.android.medialibrary.results.l r0 = com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.n(r0)
                if (r0 != 0) goto L9
                goto L3b
            L9:
                com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r0 = r8.this$0
                com.apple.android.medialibrary.results.l r0 = com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.n(r0)
                long[] r0 = r0.i()
                if (r0 != 0) goto L16
                goto L3b
            L16:
                int r1 = r0.length
                r2 = 0
                r3 = r2
            L19:
                if (r3 >= r1) goto L3b
                r4 = r0[r3]
                long r6 = r8.itemPersistentId
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r4 != 0) goto L38
                com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r4 = r8.this$0
                android.os.Handler r4 = r4.eventHandler
                r5 = 4
                android.os.Message r4 = r4.obtainMessage(r5, r3, r2)
                r4.sendToTarget()
                com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r4 = r8.this$0
                int r4 = com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.m(r4)
                if (r4 == r5) goto L38
                goto L3b
            L38:
                int r3 = r3 + 1
                goto L19
            L3b:
                return
        }
    }

    static {
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$1 r0 = new com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$1
            r0.<init>()
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.CREATOR = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.parcelItemStore = r0
            return
    }

    public LibraryItemPlaybackQueueItemProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    private LibraryItemPlaybackQueueItemProvider(android.os.Parcel r6) {
            r5 = this;
            r5.<init>(r6)
            long r0 = r6.readLong()
            r5.itemPersistentId = r0
            java.lang.String r0 = r6.readString()
            r5.itemStoreId = r0
            int r0 = r6.readInt()
            r5.itemContentType = r0
            byte r0 = r6.readByte()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L1f
            r0 = r2
            goto L20
        L1f:
            r0 = r1
        L20:
            r5.queryOnlyLibraryItems = r0
            byte r0 = r6.readByte()
            if (r0 != r2) goto L2a
            r0 = r2
            goto L2b
        L2a:
            r0 = r1
        L2b:
            r5.filterOfflineContent = r0
            int r0 = r6.readInt()
            r5.filterByContentType = r0
            long r3 = r6.readLong()
            r5.filterById = r3
            java.lang.String r0 = r6.readString()
            r5.cloudAlbumId = r0
            java.lang.String r0 = r6.readString()
            r5.cloudPlaylistId = r0
            java.lang.String r0 = r6.readString()
            r5.cloudLibraryUniversalId = r0
            java.lang.String r0 = r6.readString()
            r5.playlistGlobalId = r0
            byte r0 = r6.readByte()
            if (r0 != r2) goto L59
            r0 = r2
            goto L5a
        L59:
            r0 = r1
        L5a:
            r5.isSmartPlaylist = r0
            int r0 = r6.readInt()
            r5.preUpdatedIndex = r0
            int r0 = r6.readInt()
            r5.postUpdatedIndex = r0
            long r3 = r6.readLong()
            r5.currentPlaylistItemPersistentId = r3
            int r0 = r6.readInt()
            r5.insertionNotificationMode = r0
            byte r0 = r6.readByte()
            if (r0 != r2) goto L7b
            r1 = r2
        L7b:
            r5.isCollaborative = r1
            java.lang.String r6 = r6.readString()
            r5.containerArtworkToken = r6
            java.lang.Class<com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider> r6 = com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.class
            monitor-enter(r6)
            java.util.HashMap<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r0 = com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.parcelItemStore     // Catch: java.lang.Throwable -> La9
            int r1 = r5.f45792id     // Catch: java.lang.Throwable -> La9
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> La9
            boolean r1 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> La9
            if (r1 == 0) goto Lab
            int r1 = r5.f45792id     // Catch: java.lang.Throwable -> La9
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> La9
            java.lang.Object r1 = r0.remove(r1)     // Catch: java.lang.Throwable -> La9
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1     // Catch: java.lang.Throwable -> La9
            r5.item = r1     // Catch: java.lang.Throwable -> La9
            r5.getParcelItemStoreSize()     // Catch: java.lang.Throwable -> La9
            r0.size()     // Catch: java.lang.Throwable -> La9
            goto Lae
        La9:
            r5 = move-exception
            goto Lb0
        Lab:
            r0.size()     // Catch: java.lang.Throwable -> La9
        Lae:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La9
            return
        Lb0:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La9
            throw r5
    }

    public /* synthetic */ LibraryItemPlaybackQueueItemProvider(android.os.Parcel r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private LibraryItemPlaybackQueueItemProvider(com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.Builder r5) {
            r4 = this;
            r4.<init>()
            com.apple.android.music.model.CollectionItemView r0 = r5.item
            long r0 = r0.getPersistentId()
            r4.itemPersistentId = r0
            com.apple.android.music.model.CollectionItemView r0 = r5.item
            int r0 = r0.getContentType()
            r4.itemContentType = r0
            com.apple.android.music.model.CollectionItemView r0 = r5.item
            java.lang.String r0 = r0.getId()
            r4.itemStoreId = r0
            java.lang.String r0 = r5.playlistVersionHash
            r4.playlistVersionHash = r0
            com.apple.android.music.model.CollectionItemView r0 = r5.item
            boolean r1 = r0 instanceof com.apple.android.music.model.AlbumCollectionItem
            r2 = 0
            if (r1 == 0) goto L3a
            r1 = 1
            r4.queryOnlyLibraryItems = r1
            com.apple.android.music.model.AlbumCollectionItem r0 = (com.apple.android.music.model.AlbumCollectionItem) r0
            java.lang.String r0 = r0.getCloudId()
            r4.cloudAlbumId = r0
            com.apple.android.music.model.CollectionItemView r0 = r5.item
            java.lang.String r0 = r0.getTitle()
            r4.containerTitle = r0
            goto L97
        L3a:
            boolean r1 = r0 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r1 == 0) goto L97
            r1 = r0
            com.apple.android.music.model.PlaylistCollectionItem r1 = (com.apple.android.music.model.PlaylistCollectionItem) r1
            r4.queryOnlyLibraryItems = r2
            boolean r3 = r0 instanceof com.apple.android.music.model.Playlist
            if (r3 == 0) goto L7f
            com.apple.android.music.model.Playlist r0 = (com.apple.android.music.model.Playlist) r0
            java.lang.String r3 = r0.getTitle()
            r4.containerTitle = r3
            boolean r3 = r0.isPublic()
            if (r3 != 0) goto L5b
            boolean r3 = r0.isSubscribed()
            if (r3 == 0) goto L61
        L5b:
            java.lang.String r3 = r0.getId()
            r4.playlistGlobalId = r3
        L61:
            java.lang.String r3 = r0.getCloudLibraryUniversalId()
            r4.cloudLibraryUniversalId = r3
            java.lang.String r3 = r0.getCloudId()
            r4.cloudPlaylistId = r3
            boolean r3 = r0.isSmart()
            r4.isSmartPlaylist = r3
            boolean r3 = r0.isCollaborative()
            r4.isCollaborative = r3
            java.lang.String r0 = r0.getArtworkToken()
            r4.containerArtworkToken = r0
        L7f:
            java.lang.String r0 = r4.playlistVersionHash
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L97
            java.lang.String r0 = r1.getVersionHash()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L97
            java.lang.String r0 = r1.getVersionHash()
            r4.playlistVersionHash = r0
        L97:
            int r0 = r5.startItemIndex
            r4.startItemIndex = r0
            int r0 = r5.shuffleMode
            r4.shuffleMode = r0
            int r0 = r5.globalShuffleMode
            r4.globalShuffleMode = r0
            boolean r0 = r5.filterOfflineContent
            r4.filterOfflineContent = r0
            int r0 = r5.filterByContentType
            r4.filterByContentType = r0
            long r0 = r5.filterById
            r4.filterById = r0
            java.lang.String r0 = r5.playActivityFeatureName
            r4.playActivityFeatureName = r0
            java.lang.String r0 = r5.recommendationId
            r4.recommendationId = r0
            r0 = -1
            r4.preUpdatedIndex = r0
            r4.postUpdatedIndex = r0
            r0 = -1
            r4.currentPlaylistItemPersistentId = r0
            r4.containerPlayCountReported = r2
            int r0 = r5.insertionNotificationMode
            r4.insertionNotificationMode = r0
            boolean r0 = r5.isMirroringRemoteQueue
            r4.isMirroringRemoteQueue = r0
            com.apple.android.music.model.CollectionItemView r5 = r5.item
            r4.item = r5
            return
    }

    public /* synthetic */ LibraryItemPlaybackQueueItemProvider(com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.Builder r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void a(java.lang.Throwable r0) {
            lambda$listenForEntityChangeNotifications$2(r0)
            return
    }

    public static /* synthetic */ void b(java.lang.Throwable r0) {
            lambda$getErrorHandler$8(r0)
            return
    }

    public static /* synthetic */ void c(Dh.e r0, com.apple.android.medialibrary.results.l r1) {
            lambda$performQuery$7(r0, r1)
            return
    }

    private M6.d createItemInfo() {
            r4 = this;
            int r0 = r4.itemContentType
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L76
            r1 = 2
            if (r0 == r1) goto L76
            r1 = 3
            if (r0 == r1) goto L52
            r1 = 4
            if (r0 == r1) goto L25
            r1 = 5
            if (r0 == r1) goto L52
            r1 = 26
            if (r0 == r1) goto L52
            r1 = 27
            if (r0 == r1) goto L76
            r1 = 30
            if (r0 == r1) goto L76
            r1 = 36
            if (r0 == r1) goto L76
            r4 = 0
            return r4
        L25:
            long r0 = r4.itemPersistentId
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L35
            com.apple.android.medialibrary.library.MediaLibrary$e r4 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r2 = M6.d.b.ID_TYPE_PID
            M6.d r3 = new M6.d
            r3.<init>(r4, r2, r0)
            return r3
        L35:
            java.lang.String r0 = r4.cloudLibraryUniversalId
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L46
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            java.lang.String r4 = r4.cloudLibraryUniversalId
            M6.d r4 = M6.d.b(r0, r4)
            return r4
        L46:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r1 = M6.d.b.ID_TYPE_STORE_CLOUD_ID
            java.lang.String r4 = r4.itemStoreId
            M6.d r2 = new M6.d
            r2.<init>(r0, r1, r4)
            return r2
        L52:
            long r0 = r4.itemPersistentId
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L62
            com.apple.android.medialibrary.library.MediaLibrary$e r4 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            M6.d$b r2 = M6.d.b.ID_TYPE_PID
            M6.d r3 = new M6.d
            r3.<init>(r4, r2, r0)
            return r3
        L62:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            M6.d$b r1 = M6.d.b.ID_TYPE_STORE_ID
            java.lang.String r4 = r4.itemStoreId
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            long r2 = r4.longValue()
            M6.d r4 = new M6.d
            r4.<init>(r0, r1, r2)
            return r4
        L76:
            long r0 = r4.itemPersistentId
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L86
            com.apple.android.medialibrary.library.MediaLibrary$e r4 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r2 = M6.d.b.ID_TYPE_PID
            M6.d r3 = new M6.d
            r3.<init>(r4, r2, r0)
            return r3
        L86:
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r1 = M6.d.b.ID_TYPE_STORE_ID
            java.lang.String r4 = r4.itemStoreId
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            long r2 = r4.longValue()
            M6.d r4 = new M6.d
            r4.<init>(r0, r1, r2)
            return r4
    }

    public static /* synthetic */ void d(Dh.e r0, com.apple.android.medialibrary.results.l r1) {
            lambda$performQuery$5(r0, r1)
            return
    }

    private void enrichMediaItemWithCatalogMetadata(com.apple.android.music.model.CollectionItemView r2, com.apple.android.music.playback.model.LibraryMediaItem r3) {
            r1 = this;
            java.lang.String r1 = r3.getPlaybackStoreId()
            boolean r0 = r2 instanceof com.apple.android.music.model.CollectionChildrenSource
            if (r0 == 0) goto L33
            com.apple.android.music.model.CollectionChildrenSource r2 = (com.apple.android.music.model.CollectionChildrenSource) r2
            java.util.Map r0 = r2.getChildren()
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L33
            java.util.Map r2 = r2.getChildren()
            java.lang.Object r1 = r2.get(r1)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            boolean r2 = r1 instanceof com.apple.android.music.model.Song
            if (r2 == 0) goto L33
            com.apple.android.music.model.Song r1 = (com.apple.android.music.model.Song) r1
            java.util.Map r1 = r1.getEditorialVideos()
            if (r1 == 0) goto L33
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L33
            com.apple.android.music.playback.model.StoreMediaItemConverter.applyEditorialVideo(r3, r1)
        L33:
            return
    }

    public static /* synthetic */ void f(com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r0, com.apple.android.medialibrary.results.l r1) {
            r0.lambda$waitForQueryResults$0(r1)
            return
    }

    private Dh.e<? super java.lang.Throwable> getErrorHandler() {
            r1 = this;
            F9.j r1 = new F9.j
            r0 = 4
            r1.<init>(r0)
            return r1
    }

    private int getItemPosition(int r3) {
            r2 = this;
            int r0 = r2.preUpdatedIndex
            int r2 = r2.postUpdatedIndex
            if (r0 == r2) goto L11
            r1 = -1
            if (r0 == r1) goto L11
            if (r2 == r1) goto L11
            if (r3 != r0) goto Le
            return r2
        Le:
            if (r3 != r2) goto L11
            return r0
        L11:
            return r3
    }

    private int getParcelItemStoreSize() {
            r1 = this;
            com.apple.android.music.model.CollectionItemView r1 = r1.item
            boolean r0 = r1 instanceof com.apple.android.music.model.CollectionChildrenSource
            if (r0 == 0) goto L11
            com.apple.android.music.model.CollectionChildrenSource r1 = (com.apple.android.music.model.CollectionChildrenSource) r1
            java.util.Map r1 = r1.getChildren()
            int r1 = r1.size()
            return r1
        L11:
            r1 = -1
            return r1
    }

    public static /* synthetic */ void h(Dh.e r0, com.apple.android.medialibrary.results.l r1) {
            lambda$performQuery$6(r0, r1)
            return
    }

    public static /* synthetic */ boolean i(com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r0, p434v6.c r1) {
            boolean r0 = r0.lambda$listenForEntityChangeNotifications$1(r1)
            return r0
    }

    public static /* synthetic */ void j(com.apple.android.medialibrary.results.SVMediaError r0) {
            lambda$updateContainerPlayCountIfNeeded$9(r0)
            return
    }

    public static /* synthetic */ void k(com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r0, p434v6.c r1) {
            r0.lambda$listenForEntityChangeNotifications$3(r1)
            return
    }

    public static /* synthetic */ void l(com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r0, long r1, p434v6.c r3, com.apple.android.medialibrary.results.l r4) {
            r0.lambda$onLibraryEntityChangedEvent$4(r1, r3, r4)
            return
    }

    private static /* synthetic */ void lambda$getErrorHandler$8(java.lang.Throwable r0) throws java.lang.Throwable {
            r0.getMessage()
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L12
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            r0.isReady()
        L12:
            return
    }

    private boolean lambda$listenForEntityChangeNotifications$1(p434v6.c r8) throws java.lang.Throwable {
            r7 = this;
            int r0 = r8.f77403b
            v6.d r0 = r8.f77404c
            java.util.Objects.toString(r0)
            r1 = 1
            r2 = 4
            long r3 = r8.f77402a
            int r8 = r8.f77403b
            if (r8 != r2) goto L19
            long r5 = r7.itemPersistentId
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L19
            boolean r5 = r7.isSmartPlaylist
            if (r5 == 0) goto L2d
        L19:
            if (r8 != r2) goto L25
            long r5 = r7.itemPersistentId
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L25
            v6.d r7 = p434v6.d.MUTATED_PLAYLIST
            if (r0 == r7) goto L2d
        L25:
            if (r8 == r1) goto L2d
            r7 = 2
            if (r8 != r7) goto L2b
            goto L2d
        L2b:
            r7 = 0
            return r7
        L2d:
            return r1
    }

    private static /* synthetic */ void lambda$listenForEntityChangeNotifications$2(java.lang.Throwable r0) throws java.lang.Throwable {
            java.util.Objects.toString(r0)
            return
    }

    private /* synthetic */ void lambda$listenForEntityChangeNotifications$3(p434v6.c r1) throws java.lang.Throwable {
            r0 = this;
            java.util.Objects.toString(r1)
            r0.onLibraryEntityChangedEvent(r1)
            return
    }

    private void lambda$onLibraryEntityChangedEvent$4(long r4, p434v6.c r6, com.apple.android.medialibrary.results.l r7) throws java.lang.Throwable {
            r3 = this;
            long r4 = r3.currentPlaylistItemPersistentId
            monitor-enter(r7)
            boolean r0 = r7.h()     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto L16
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r7.f37826b     // Catch: java.lang.Throwable -> L14
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r0.get()     // Catch: java.lang.Throwable -> L14
            int r4 = r0.indexAtPlaylistItemPersistentID(r4)     // Catch: java.lang.Throwable -> L14
            goto L17
        L14:
            r3 = move-exception
            goto L64
        L16:
            r4 = -1
        L17:
            monitor-exit(r7)
            r3.postUpdatedIndex = r4
            int r5 = r3.preUpdatedIndex
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ProviderItemsUpdate r0 = new com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ProviderItemsUpdate
            r0.<init>(r5, r4)
            v6.d r4 = r6.f77404c
            v6.d r5 = p434v6.d.MUTATED_PLAYLIST
            r6 = 3
            if (r4 != r5) goto L5a
            android.os.Handler r4 = r3.eventHandler
            com.apple.android.music.playback.queue.PlaybackQueueManager r5 = r3.playbackQueueManager
            int r5 = r5.getCurrentIndex()
            r1 = 0
            r2 = 4
            android.os.Message r4 = r4.obtainMessage(r2, r5, r1)
            r4.sendToTarget()
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType r4 = com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeUpdate
            int r4 = r4.ordinal()
            r3.handleQueryResults(r7, r6, r4, r0)
            boolean r4 = r7 instanceof com.apple.android.medialibrary.results.d
            if (r4 == 0) goto L59
            com.apple.android.medialibrary.results.d r7 = (com.apple.android.medialibrary.results.d) r7
            com.apple.android.music.model.CollectionItemView r4 = r7.f37818f
            boolean r5 = r4 instanceof com.apple.android.music.model.Playlist
            if (r5 == 0) goto L59
            com.apple.android.music.model.Playlist r4 = (com.apple.android.music.model.Playlist) r4
            r4.getCloudLibraryUniversalId()
            java.lang.String r4 = r4.getCloudLibraryUniversalId()
            r3.cloudLibraryUniversalId = r4
        L59:
            return
        L5a:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType r4 = com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeMove
            int r4 = r4.ordinal()
            r3.handleQueryResults(r7, r6, r4, r0)
            return
        L64:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L14
            throw r3
    }

    private static /* synthetic */ void lambda$performQuery$5(Dh.e r0, com.apple.android.medialibrary.results.l r1) throws java.lang.Throwable {
            r0.accept(r1)
            return
    }

    private static /* synthetic */ void lambda$performQuery$6(Dh.e r0, com.apple.android.medialibrary.results.l r1) throws java.lang.Throwable {
            r0.accept(r1)
            return
    }

    private static /* synthetic */ void lambda$performQuery$7(Dh.e r0, com.apple.android.medialibrary.results.l r1) throws java.lang.Throwable {
            r0.accept(r1)
            return
    }

    private static /* synthetic */ void lambda$updateContainerPlayCountIfNeeded$9(com.apple.android.medialibrary.results.SVMediaError r0) throws java.lang.Throwable {
            java.util.Objects.toString(r0)
            return
    }

    private /* synthetic */ void lambda$waitForQueryResults$0(com.apple.android.medialibrary.results.l r2) throws java.lang.Throwable {
            r1 = this;
            r0 = 1
            r1.handleQueryResults(r2, r0)
            r1.listenForEntityChangeNotifications()
            return
    }

    public static /* bridge */ /* synthetic */ int m(com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r0) {
            int r0 = r0.itemContentType
            return r0
    }

    public static /* bridge */ /* synthetic */ com.apple.android.medialibrary.results.l n(com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider r0) {
            com.apple.android.medialibrary.results.l r0 = r0.queryResults
            return r0
    }

    private void onLibraryEntityChangedEvent(p434v6.c r7) {
            r6 = this;
            com.apple.android.medialibrary.results.l r0 = r6.queryResults
            if (r0 == 0) goto L72
            boolean r1 = r0.h()
            if (r1 != 0) goto L72
            int r1 = r7.f77403b
            r2 = 1
            r3 = 4
            if (r1 == r2) goto L5f
            r2 = 2
            if (r1 != r2) goto L14
            goto L5f
        L14:
            if (r1 != r3) goto L71
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r6.playbackQueueManager
            int r1 = r1.getCurrentIndex()
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r1)
            if (r0 != 0) goto L23
            goto L71
        L23:
            long r2 = r0.getPlaylistItemPersistentId()
            r4 = -1
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L32
            long r2 = r0.getPersistentId()
            goto L36
        L32:
            long r2 = r0.getPlaylistItemPersistentId()
        L36:
            long r4 = r6.currentPlaylistItemPersistentId
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L40
            r6.preUpdatedIndex = r1
            r6.currentPlaylistItemPersistentId = r2
        L40:
            v6.d r0 = r7.f77404c
            v6.d r1 = p434v6.d.MUTATED_PLAYLIST
            if (r0 != r1) goto L56
            long r0 = r7.f77407f
            r4 = 0
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 <= 0) goto L56
            long r4 = r6.itemPersistentId
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 == 0) goto L56
            r6.itemPersistentId = r0
        L56:
            com.apple.android.music.playback.queue.d r0 = new com.apple.android.music.playback.queue.d
            r0.<init>(r6, r2, r7)
            r6.performQuery(r0)
            return
        L5f:
            long r1 = r7.f77402a
            int r7 = r0.c(r1)
            if (r7 < 0) goto L71
            android.os.Handler r6 = r6.eventHandler
            r0 = 0
            android.os.Message r6 = r6.obtainMessage(r3, r7, r0)
            r6.sendToTarget()
        L71:
            return
        L72:
            java.util.Objects.toString(r0)
            return
    }

    private void performQuery(Dh.e<com.apple.android.medialibrary.results.l> r9) {
            r8 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            N6.f$a r1 = new N6.f$a
            r1.<init>()
            N6.d r2 = new N6.d
            r2.<init>()
            boolean r3 = r8.queryOnlyLibraryItems
            r1.f13181f = r3
            N6.g$c r3 = N6.g.c.MediaTypeSong
            r1.c(r3)
            r3 = 1
            r1.f13182g = r3
            lb.a r4 = Oc.c.h()
            boolean r4 = r4.m()
            if (r4 == 0) goto L3b
            boolean r4 = p202ja.L0.d()
            r3 = r3 ^ r4
            com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r4 = r2.f13147a
            r4.setRestrictExplicitLyrics(r3)
            r1.f13180e = r2
            lb.a r2 = Oc.c.h()
            boolean r2 = r2.m()
            r1.f13156n = r2
            goto L4a
        L3b:
            N6.g$c r2 = N6.g.c.MediaTypeMusicVideo
            r1.b(r2)
            N6.g$c r2 = N6.g.c.MediaTypeMovie
            r1.b(r2)
            N6.g$c r2 = N6.g.c.MediaTypeTVShow
            r1.b(r2)
        L4a:
            boolean r2 = r8.filterOfflineContent
            if (r2 == 0) goto L52
            N6.g$a r2 = N6.g.a.Downloaded
            r1.f13178c = r2
        L52:
            long r2 = r8.filterById
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L79
            int r4 = r8.filterByContentType
            r5 = 7
            if (r4 == r5) goto L60
            goto L79
        L60:
            M6.c r4 = new M6.c
            com.apple.android.medialibrary.library.MediaLibrary$e r5 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeComposer
            M6.d$b r6 = M6.d.b.ID_TYPE_PID
            M6.d r7 = new M6.d
            r7.<init>(r5, r6, r2)
            java.util.List r2 = java.util.Collections.singletonList(r7)
            java.lang.String r3 = "itemInfoList"
            kotlin.jvm.internal.l.g(r2, r3)
            r4.<init>(r2)
            r1.f13159q = r4
        L79:
            int r2 = r8.itemContentType
            r3 = 3
            if (r2 == r3) goto Lc5
            r3 = 4
            if (r2 == r3) goto La8
            r3 = 5
            if (r2 == r3) goto Lc5
            r3 = 26
            if (r2 == r3) goto Lc5
            M6.d r2 = r8.createItemInfo()
            java.util.List r2 = java.util.Collections.singletonList(r2)
            N6.f r3 = new N6.f
            r3.<init>(r1)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r0 = r0.j0(r2, r3)
            J4.n1 r1 = new J4.n1
            r1.<init>(r9)
            Dh.e r9 = r8.getErrorHandler()
            r0.j(r1, r9)
            goto Le1
        La8:
            M6.d r2 = r8.createItemInfo()
            N6.f r3 = new N6.f
            r3.<init>(r1)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r0 = r0.e(r2, r3)
            J4.m1 r1 = new J4.m1
            r2 = 4
            r1.<init>(r9, r2)
            Dh.e r9 = r8.getErrorHandler()
            r0.j(r1, r9)
            goto Le1
        Lc5:
            M6.d r2 = r8.createItemInfo()
            N6.f r3 = new N6.f
            r3.<init>(r1)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r0 = r0.d(r2, r3)
            D9.k r1 = new D9.k
            r2 = 4
            r1.<init>(r9, r2)
            Dh.e r9 = r8.getErrorHandler()
            r0.j(r1, r9)
        Le1:
            lh.b r9 = p248lh.b.b()
            boolean r0 = r9.e(r8)
            if (r0 != 0) goto Lef
            r0 = 0
            r9.j(r0, r8, r0)
        Lef:
            return
    }

    public static void populateAlbumContainerIds(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r2, java.lang.String r3, java.lang.String r4) {
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L9
            r2.containerCloudAlbumId(r3)
        L9:
            if (r4 == 0) goto L1d
            long r3 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> L19
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L1d
            r2.containerAdamId(r3)     // Catch: java.lang.NumberFormatException -> L19
            return
        L19:
            r2 = move-exception
            r2.toString()
        L1d:
            return
    }

    public static com.apple.android.music.playback.reporting.PlayActivityEventBuilder populatePlayActivityForContainer(com.apple.android.music.playback.model.PlayerMediaItem r8, com.apple.android.music.playback.reporting.PlayActivityEventBuilder r9, com.apple.android.music.playback.queue.LibraryContainerItemInfo r10) {
            r0 = r8
            com.apple.android.music.playback.model.LibraryMediaItem r0 = (com.apple.android.music.playback.model.LibraryMediaItem) r0
            long r1 = r0.getCloudId()
            r9.itemCloudId(r1)
            boolean r0 = r0.shouldReportPlayActivity()
            int r1 = r8.getPlaybackEndpointType()
            r2 = 2
            r3 = 1
            if (r1 == r3) goto L1c
            int r1 = r8.getPlaybackEndpointType()
            if (r1 != r2) goto L23
        L1c:
            int r1 = r9.eventType
            if (r1 == r3) goto L22
            if (r1 != r2) goto L23
        L22:
            r0 = r3
        L23:
            int r1 = r9.eventType
            if (r1 != 0) goto L3a
            r8.getTitle()
            r8.getSubscriptionStoreId()
            r8.getPlaybackEndpointType()
            if (r0 != 0) goto L3a
            r8.getTitle()
            r1 = 9
            r9.itemType(r1)
        L3a:
            if (r0 != 0) goto L3d
            return r9
        L3d:
            java.lang.String r0 = r8.getSubscriptionStoreId()
            r1 = 0
            long r3 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L48
            goto L4d
        L48:
            r3 = move-exception
            r3.toString()
            r3 = r1
        L4d:
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            if (r5 != 0) goto L56
            r9.itemSubscriptionId(r3)
        L56:
            long r5 = r8.getReportingAdamId()
            int r7 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r7 == 0) goto L61
            r9.reportingAdamId(r5)
        L61:
            r5 = r8
            com.apple.android.music.playback.model.LibraryMediaItem r5 = (com.apple.android.music.playback.model.LibraryMediaItem) r5
            boolean r6 = r5.inLibrary()
            if (r6 != 0) goto L75
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L75
            if (r7 != 0) goto L75
            r9.reportingAdamId(r3)
        L75:
            int r0 = r10.contentType
            r3 = 3
            if (r0 == r3) goto La6
            r3 = 4
            if (r0 == r3) goto L81
            r8 = 5
            if (r0 == r8) goto La6
            goto Lad
        L81:
            r8.getReportingAdamId()
            java.lang.String r8 = r10.playlistGlobalId
            r9.playlistGlobalId(r8)
            java.lang.String r8 = r10.cloudPlaylistId
            if (r8 == 0) goto L99
            long r1 = java.lang.Long.parseLong(r8)     // Catch: java.lang.NumberFormatException -> L92
            goto L96
        L92:
            r8 = move-exception
            r8.toString()
        L96:
            r9.playlistCloudId(r1)
        L99:
            java.lang.String r8 = r10.cloudLibraryUniversalId
            if (r8 == 0) goto La0
            r9.cloudLibraryUniversalId(r8)
        La0:
            java.lang.String r8 = r10.playlistVersionHash
            r9.playlistVersionHash(r8)
            goto Lad
        La6:
            java.lang.String r8 = r10.cloudAlbumId
            java.lang.String r10 = r10.containerStoreId
            populateAlbumContainerIds(r9, r8, r10)
        Lad:
            java.lang.String r8 = com.apple.android.music.playback.queue.UtilsKt.collectDebugInformation(r5)
            r9.debugInformation(r8)
            return r9
    }

    public static void updateContainerPlayCountIfNeeded(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r2, int r3, long r4) {
            r0 = 4
            if (r3 != r0) goto L94
            int r2 = r2.eventType
            r3 = 1
            if (r2 != r3) goto L94
            r2 = 0
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 == 0) goto L94
            com.apple.android.medialibrary.library.MediaLibrary$e r2 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r3 = M6.d.b.ID_TYPE_PID
            M6.d r0 = new M6.d
            r0.<init>(r2, r3, r4)
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto L94
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r3 = r2.z()
            if (r3 == 0) goto L6a
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r2.f37778g
            I6.S r4 = new I6.S
            E5.b r5 = r2.f37776e
            java.lang.Object r5 = r5.f3194a
            java.util.concurrent.atomic.AtomicInteger r5 = (java.util.concurrent.atomic.AtomicInteger) r5
            int r5 = r5.getAndIncrement()
            java.lang.String r1 = "S"
            r4.<init>(r5, r1, r2)
            r4.f7264f = r3
            r4.f7265g = r0
            java.util.concurrent.ExecutorService r3 = I6.V.f7270e
            Oh.o r5 = Wh.a.f25060a
            Oh.d r5 = new Oh.d
            r5.<init>(r3)
            Mh.o r3 = r4.l(r5)
            G6.i r5 = new G6.i
            E6.a r2 = r2.f37775d
            r5.<init>(r4, r2)
            Mh.f r0 = new Mh.f
            r0.<init>(r3, r5)
            G6.h r3 = new G6.h
            r3.<init>(r4, r2)
            Mh.d r5 = new Mh.d
            r5.<init>(r0, r3)
            G6.j r3 = new G6.j
            r3.<init>(r4, r2)
            Mh.g r2 = new Mh.g
            r2.<init>(r5, r3)
            goto L83
        L6a:
            A6.b r3 = new A6.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "incrementItemPlayCount error, state = "
            r4.<init>(r5)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2)
            Mh.h r2 = p522zh.m.e(r3)
        L83:
            F9.c r3 = new F9.c
            r3.<init>()
            com.apple.android.music.common.D0 r4 = new com.apple.android.music.common.D0
            r4.<init>()
            com.apple.android.music.common.D0$a r4 = r4.a()
            r2.j(r3, r4)
        L94:
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getContainerArtworkToken() {
            r0 = this;
            java.lang.String r0 = r0.containerArtworkToken
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getContainerCloudLibraryUniversalId() {
            r2 = this;
            int r0 = r2.itemContentType
            r1 = 3
            if (r0 == r1) goto L10
            r1 = 4
            if (r0 == r1) goto Ld
            r1 = 5
            if (r0 == r1) goto L10
            r2 = 0
            return r2
        Ld:
            java.lang.String r2 = r2.cloudLibraryUniversalId
            return r2
        L10:
            java.lang.String r2 = r2.cloudAlbumId
            return r2
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public long getContainerPersistentId() {
            r2 = this;
            int r0 = r2.itemContentType
            r1 = 3
            if (r0 == r1) goto Le
            r1 = 4
            if (r0 == r1) goto Le
            r1 = 5
            if (r0 == r1) goto Le
            r0 = 0
            return r0
        Le:
            long r0 = r2.itemPersistentId
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getContainerStoreId() {
            r2 = this;
            int r0 = r2.itemContentType
            r1 = 3
            if (r0 == r1) goto Ld
            r1 = 4
            if (r0 == r1) goto Ld
            r1 = 5
            if (r0 == r1) goto Ld
            r2 = 0
            return r2
        Ld:
            java.lang.String r2 = r2.itemStoreId
            return r2
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getContainerType() {
            r1 = this;
            int r1 = r1.itemContentType
            r0 = 3
            if (r1 == r0) goto Lf
            r0 = 4
            if (r1 == r0) goto Ld
            r0 = 5
            if (r1 == r0) goto Lf
            r1 = 0
            return r1
        Ld:
            r1 = 2
            return r1
        Lf:
            r1 = 1
            return r1
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getInsertionNotificationMode() {
            r0 = this;
            int r0 = r0.insertionNotificationMode
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public com.apple.android.music.playback.model.PlayerMediaItem getItemAtIndex(int r4) {
            r3 = this;
            com.apple.android.medialibrary.results.l r0 = r3.queryResults
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r4 = r3.getItemPosition(r4)
            if (r4 < 0) goto L29
            int r2 = r0.getItemCount()
            if (r4 < r2) goto L13
            goto L29
        L13:
            com.apple.android.music.model.CollectionItemView r4 = r0.getItemAtIndex(r4)
            boolean r0 = r4 instanceof com.apple.android.music.model.PlaybackItem
            if (r0 == 0) goto L28
            com.apple.android.music.playback.model.LibraryMediaItem r0 = new com.apple.android.music.playback.model.LibraryMediaItem
            com.apple.android.music.model.PlaybackItem r4 = (com.apple.android.music.model.PlaybackItem) r4
            r0.<init>(r4)
            com.apple.android.music.model.CollectionItemView r4 = r3.item
            r3.enrichMediaItemWithCatalogMetadata(r4, r0)
            return r0
        L28:
            return r1
        L29:
            r0.getItemCount()
            return r1
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getItemCount() {
            r1 = this;
            com.apple.android.medialibrary.results.l r0 = r1.queryResults
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            com.apple.android.medialibrary.results.l r1 = r1.queryResults
            int r1 = r1.getItemCount()
            return r1
    }

    public void handleQueryResults(com.apple.android.medialibrary.results.l r3, int r4) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.handleQueryResults(r3, r4, r0, r1)
            return
    }

    public void handleQueryResults(com.apple.android.medialibrary.results.l r2, int r3, int r4, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ProviderItemsUpdate r5) {
            r1 = this;
            r2.getItemCount()
            int r0 = r2.getItemCount()
            if (r0 <= 0) goto L16
            r1.queryResults = r2
            android.os.Handler r1 = r1.eventHandler
            r2 = 0
            android.os.Message r1 = r1.obtainMessage(r3, r4, r2, r5)
            r1.sendToTarget()
            return
        L16:
            android.os.Handler r1 = r1.eventHandler
            java.io.IOException r2 = new java.io.IOException
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Media library Error invalid queryResults"
            r3.<init>(r4)
            r2.<init>(r3)
            r3 = 2
            android.os.Message r1 = r1.obtainMessage(r3, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isCollaborative() {
            r2 = this;
            int r0 = r2.itemContentType
            r1 = 4
            if (r0 != r1) goto L8
            boolean r2 = r2.isCollaborative
            return r2
        L8:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isDynamic() {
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

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void listenForEntityChangeNotifications() {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            Xh.b r0 = r0.f37789s
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS
            r0.getClass()
            Oh.b r2 = Wh.a.f25061b
            java.lang.String r3 = "unit is null"
            java.util.Objects.requireNonNull(r1, r3)
            java.lang.String r1 = "scheduler is null"
            java.util.Objects.requireNonNull(r2, r1)
            Kh.x r1 = new Kh.x
            r1.<init>(r0, r2)
            C2.f r0 = new C2.f
            r0.<init>(r4)
            Kh.j r0 = r1.f(r0)
            F9.e r1 = new F9.e
            r2 = 3
            r1.<init>(r2)
            Kh.e r2 = new Kh.e
            r2.<init>(r0, r1)
            C2.h r0 = new C2.h
            r0.<init>(r4)
            Fh.a$j r1 = Fh.a.f4432e
            Hh.i r0 = r2.j(r0, r1)
            r4.entityChangesDisposable = r0
            return
    }

    public void onEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r5) {
            r4 = this;
            com.apple.android.medialibrary.results.l r0 = r4.queryResults
            if (r0 != 0) goto L5
            return
        L5:
            java.util.concurrent.ExecutorService r0 = r4.backgroundExecutorService
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$UpdateItemMetadataTask r1 = new com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$UpdateItemMetadataTask
            long r2 = r5.f3288b
            r1.<init>(r4, r2)
            r0.submit(r1)
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r11, int r12) {
            r10 = this;
            super.populatePlayActivityEventForIndex(r11, r12)
            com.apple.android.music.playback.model.PlayerMediaItem r12 = r10.getItemAtIndex(r12)
            if (r12 == 0) goto L39
            boolean r0 = r10.containerPlayCountReported
            if (r0 != 0) goto L14
            int r0 = r10.itemContentType
            long r1 = r10.itemPersistentId
            updateContainerPlayCountIfNeeded(r11, r0, r1)
        L14:
            int r0 = r11.eventType
            if (r0 != 0) goto L1f
            boolean r0 = r10.isCollaborative()
            r11.isCollaborative(r0)
        L1f:
            com.apple.android.music.playback.queue.LibraryContainerItemInfo r1 = new com.apple.android.music.playback.queue.LibraryContainerItemInfo
            java.lang.String r2 = r10.cloudAlbumId
            java.lang.String r3 = r10.cloudPlaylistId
            java.lang.String r4 = r10.cloudLibraryUniversalId
            java.lang.String r5 = r10.playlistGlobalId
            boolean r6 = r10.isSmartPlaylist
            java.lang.String r7 = r10.getContainerStoreId()
            int r8 = r10.itemContentType
            java.lang.String r9 = r10.playlistVersionHash
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            populatePlayActivityForContainer(r12, r11, r1)
        L39:
            r11 = 1
            r10.containerPlayCountReported = r11
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() throws java.lang.Exception {
            r2 = this;
            boolean r0 = r2.isSubscribedAndLoggedIn()
            if (r0 == 0) goto La
            r2.waitForMediaLibraryToBeAvailable()
            return
        La:
            java.io.IOException r2 = new java.io.IOException
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "The user is not subscribed or logged in"
            r0.<init>(r1)
            r2.<init>(r0)
            throw r2
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void readExternal(java.io.ObjectInput r3) throws java.io.IOException, java.lang.ClassNotFoundException {
            r2 = this;
            super.readExternal(r3)
            long r0 = r3.readLong()
            r2.itemPersistentId = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.itemStoreId = r0
            int r0 = r3.readInt()
            r2.itemContentType = r0
            boolean r0 = r3.readBoolean()
            r2.queryOnlyLibraryItems = r0
            boolean r0 = r3.readBoolean()
            r2.filterOfflineContent = r0
            int r0 = r3.readInt()
            r2.filterByContentType = r0
            long r0 = r3.readLong()
            r2.filterById = r0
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
            int r0 = r3.readInt()
            r2.preUpdatedIndex = r0
            int r0 = r3.readInt()
            r2.postUpdatedIndex = r0
            long r0 = r3.readLong()
            r2.currentPlaylistItemPersistentId = r0
            int r0 = r3.readInt()
            r2.insertionNotificationMode = r0
            java.lang.Object r0 = r3.readObject()
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            r2.item = r0
            boolean r0 = r3.readBoolean()
            r2.isCollaborative = r0
            java.lang.Object r3 = r3.readObject()
            java.lang.String r3 = (java.lang.String) r3
            r2.containerArtworkToken = r3
            return
    }

    @Override // com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean r3) {
            r2 = this;
            super.release(r3)
            Ah.b r3 = r2.entityChangesDisposable
            if (r3 == 0) goto La
            r3.dispose()
        La:
            com.apple.android.medialibrary.results.l r3 = r2.queryResults
            if (r3 == 0) goto L16
            com.apple.android.medialibrary.results.l r3 = r2.queryResults
            r3.release()
            r3 = 0
            r2.queryResults = r3
        L16:
            java.lang.Class<com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider> r3 = com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.class
            monitor-enter(r3)
            java.util.HashMap<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r0 = com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.parcelItemStore     // Catch: java.lang.Throwable -> L34
            int r1 = r2.f45792id     // Catch: java.lang.Throwable -> L34
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L34
            boolean r1 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L36
            r0.size()     // Catch: java.lang.Throwable -> L34
            int r1 = r2.f45792id     // Catch: java.lang.Throwable -> L34
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L34
            r0.remove(r1)     // Catch: java.lang.Throwable -> L34
            goto L36
        L34:
            r2 = move-exception
            goto L45
        L36:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L34
            lh.b r3 = p248lh.b.b()
            boolean r0 = r3.e(r2)
            if (r0 == 0) goto L44
            r3.l(r2)
        L44:
            return
        L45:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L34
            throw r2
    }

    public java.lang.String toString() {
            r4 = this;
            long r0 = r4.itemPersistentId
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = r4.itemStoreId
            int r2 = r4.itemContentType
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r4.startItemIndex
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r4 = r4.filterOfflineContent
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r2, r3, r4}
            java.lang.String r0 = "LibraryItemPlaybackQueueItemProvider{itemPersistentId = %d, itemStoreId = %s, itemContentType = %d, startItemIndex = %d, filterOffline = %b}"
            java.lang.String r4 = java.lang.String.format(r0, r4)
            return r4
    }

    @Override // com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider
    public void waitForQueryResults() {
            r2 = this;
            I3.W r0 = new I3.W
            r1 = 4
            r0.<init>(r2, r1)
            r2.performQuery(r0)
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r3) throws java.io.IOException {
            r2 = this;
            super.writeExternal(r3)
            long r0 = r2.itemPersistentId
            r3.writeLong(r0)
            java.lang.String r0 = r2.itemStoreId
            r3.writeObject(r0)
            int r0 = r2.itemContentType
            r3.writeInt(r0)
            boolean r0 = r2.queryOnlyLibraryItems
            r3.writeBoolean(r0)
            boolean r0 = r2.filterOfflineContent
            r3.writeBoolean(r0)
            int r0 = r2.filterByContentType
            r3.writeInt(r0)
            long r0 = r2.filterById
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
            int r0 = r2.preUpdatedIndex
            r3.writeInt(r0)
            int r0 = r2.postUpdatedIndex
            r3.writeInt(r0)
            long r0 = r2.currentPlaylistItemPersistentId
            r3.writeLong(r0)
            int r0 = r2.insertionNotificationMode
            r3.writeInt(r0)
            com.apple.android.music.model.CollectionItemView r0 = r2.item
            r3.writeObject(r0)
            boolean r0 = r2.isCollaborative
            r3.writeBoolean(r0)
            java.lang.String r2 = r2.containerArtworkToken
            r3.writeObject(r2)
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, android.os.Parcelable
    public void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            super.writeToParcel(r3, r4)
            long r0 = r2.itemPersistentId
            r3.writeLong(r0)
            java.lang.String r4 = r2.itemStoreId
            r3.writeString(r4)
            int r4 = r2.itemContentType
            r3.writeInt(r4)
            boolean r4 = r2.queryOnlyLibraryItems
            r3.writeByte(r4)
            boolean r4 = r2.filterOfflineContent
            r3.writeByte(r4)
            int r4 = r2.filterByContentType
            r3.writeInt(r4)
            long r0 = r2.filterById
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
            int r4 = r2.preUpdatedIndex
            r3.writeInt(r4)
            int r4 = r2.postUpdatedIndex
            r3.writeInt(r4)
            long r0 = r2.currentPlaylistItemPersistentId
            r3.writeLong(r0)
            int r4 = r2.insertionNotificationMode
            r3.writeInt(r4)
            boolean r4 = r2.isCollaborative
            r3.writeByte(r4)
            java.lang.String r4 = r2.containerArtworkToken
            r3.writeString(r4)
            java.lang.Class<com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider> r3 = com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.class
            monitor-enter(r3)
            java.util.HashMap<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r4 = com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.parcelItemStore     // Catch: java.lang.Throwable -> L75
            int r0 = r2.f45792id     // Catch: java.lang.Throwable -> L75
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L75
            com.apple.android.music.model.CollectionItemView r1 = r2.item     // Catch: java.lang.Throwable -> L75
            r4.put(r0, r1)     // Catch: java.lang.Throwable -> L75
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L75
            r2.getParcelItemStoreSize()
            r4.size()
            return
        L75:
            r2 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L75
            throw r2
    }
}
