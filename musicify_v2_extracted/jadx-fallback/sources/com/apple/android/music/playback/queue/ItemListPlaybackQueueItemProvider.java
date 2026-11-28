package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ItemListPlaybackQueueItemProvider extends com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider {
    public static final android.os.Parcelable.Creator<com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider> CREATOR = null;
    private static final int MAX_NUM_OF_ITEMS = 100;
    private static final java.lang.String TAG = "ItemListPlaybackQueue";
    private static final long serialVersionUID = 1;
    private java.lang.String containerCloudLibraryUniversalId;
    private long containerPersistentId;
    private java.lang.String containerStoreId;
    private int containerType;
    private p080dc.a coroutineScopeHolder;
    java.util.Map<java.lang.String, java.lang.Object> editorialVideos;
    private volatile android.database.Cursor itemCursor;
    private java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> items;
    private final com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.PartialItemsControl partialItemsControl;
    int staticId;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        java.lang.String cloudId;
        private long containerPersistentId;
        private java.lang.String containerStoreId;
        private java.lang.String containerTitle;
        private int containerType;
        java.util.Map<java.lang.String, java.lang.Object> editorialVideos;
        int globalShuffleMode;
        private int insertionNotificationMode;
        boolean isMirroringRemoteQueue;
        private boolean isPartial;
        private java.util.List<com.apple.android.music.model.PlaybackItem> items;
        java.lang.String playActivityFeatureName;
        java.lang.String playlistVersionHash;
        java.lang.String recommendationId;
        int shuffleMode;
        int startItemIndex;
        int staticId;

        public Builder() {
                r2 = this;
                r2.<init>()
                r0 = 2
                r2.insertionNotificationMode = r0
                r0 = -1
                r2.startItemIndex = r0
                r1 = 0
                r2.shuffleMode = r1
                r2.globalShuffleMode = r0
                r2.isMirroringRemoteQueue = r1
                r2.staticId = r1
                return
        }

        public static /* bridge */ /* synthetic */ long a(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder r2) {
                long r0 = r2.containerPersistentId
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.String b(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder r0) {
                java.lang.String r0 = r0.containerStoreId
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.String c(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder r0) {
                java.lang.String r0 = r0.containerTitle
                return r0
        }

        public static /* bridge */ /* synthetic */ int d(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder r0) {
                int r0 = r0.containerType
                return r0
        }

        public static /* bridge */ /* synthetic */ int e(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder r0) {
                int r0 = r0.insertionNotificationMode
                return r0
        }

        public static /* bridge */ /* synthetic */ boolean f(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder r0) {
                boolean r0 = r0.isPartial
                return r0
        }

        public static /* bridge */ /* synthetic */ java.util.List g(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder r0) {
                java.util.List<com.apple.android.music.model.PlaybackItem> r0 = r0.items
                return r0
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder album(com.apple.android.music.model.Album r4) {
                r3 = this;
                r0 = 1
                r3.containerType = r0
                java.lang.String r0 = r4.getId()
                r3.containerStoreId = r0
                long r0 = r4.getPersistentId()
                r3.containerPersistentId = r0
                java.lang.String r0 = r4.getTitle()
                r3.containerTitle = r0
                java.lang.String r0 = r4.getRecommendationId()
                r3.recommendationId = r0
                r0 = 0
                r3.playlistVersionHash = r0
                java.util.Map r0 = r4.getEditorialVideos()
                r3.editorialVideos = r0
                java.lang.String r0 = r4.getCloudId()
                r3.cloudId = r0
                java.util.List r0 = r4.getChildrenIds()
                java.util.Map r4 = r4.getChildren()
                java.util.ArrayList r1 = new java.util.ArrayList
                int r2 = r0.size()
                r1.<init>(r2)
                r3.items = r1
                r3.filterNonPlayableItems(r0, r4)
                return r3
        }

        public com.apple.android.music.playback.queue.PlaybackQueueItemProvider build() {
                r2 = this;
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r0 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider
                r1 = 0
                r0.<init>(r2, r1)
                return r0
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder dataSource(Z6.f r8, com.apple.android.music.model.CollectionItemView r9) {
                r7 = this;
                r0 = 0
                r7.containerType = r0
                r1 = 0
                r7.containerStoreId = r1
                r2 = 0
                r7.containerPersistentId = r2
                r7.containerTitle = r1
                r7.recommendationId = r1
                r7.playlistVersionHash = r1
                boolean r4 = r8 instanceof p318p7.a
                if (r4 == 0) goto L8d
                r4 = r8
                p7.a r4 = (p318p7.a) r4
                android.os.Bundle r5 = r4.f68116b
                if (r5 == 0) goto L21
                java.lang.String r6 = "medialibrary_pid"
                long r2 = r5.getLong(r6, r2)
            L21:
                r7.containerPersistentId = r2
                android.os.Bundle r2 = r4.f68116b
                if (r2 == 0) goto L34
                java.lang.String r3 = new java.lang.String
                r3.<init>()
                java.lang.String r4 = "adamId"
                java.lang.String r3 = r2.getString(r4, r3)
                if (r3 != 0) goto L39
            L34:
                java.lang.String r3 = new java.lang.String
                r3.<init>()
            L39:
                r7.containerStoreId = r3
                if (r2 == 0) goto L44
                java.lang.String r3 = "intent_key_content_type"
                int r3 = r2.getInt(r3)
                goto L45
            L44:
                r3 = r0
            L45:
                int r3 = com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider.convertContainerTypeToMediaContainerType(r3)
                r7.containerType = r3
                if (r2 == 0) goto L5a
                java.lang.String r3 = new java.lang.String
                r3.<init>()
                java.lang.String r4 = "titleOfPage"
                java.lang.String r3 = r2.getString(r4, r3)
                if (r3 != 0) goto L5f
            L5a:
                java.lang.String r3 = new java.lang.String
                r3.<init>()
            L5f:
                r7.containerTitle = r3
                if (r2 == 0) goto L70
                java.lang.String r3 = new java.lang.String
                r3.<init>()
                java.lang.String r4 = "intent_key_recommendation_id"
                java.lang.String r3 = r2.getString(r4, r3)
                if (r3 != 0) goto L75
            L70:
                java.lang.String r3 = new java.lang.String
                r3.<init>()
            L75:
                r7.recommendationId = r3
                if (r2 == 0) goto L86
                java.lang.String r3 = new java.lang.String
                r3.<init>()
                java.lang.String r4 = "cloudVersionHash"
                java.lang.String r2 = r2.getString(r4, r3)
                if (r2 != 0) goto L8b
            L86:
                java.lang.String r2 = new java.lang.String
                r2.<init>()
            L8b:
                r7.playlistVersionHash = r2
            L8d:
                boolean r2 = r8 instanceof Y9.a
                if (r2 == 0) goto L94
                r2 = 1
                r7.isMirroringRemoteQueue = r2
            L94:
                int r2 = r8.getItemCount()
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                r7.items = r3
                boolean r3 = r8.isGroupedCollectionItemDataSource()
                if (r3 == 0) goto Ld6
                r1 = r0
            La6:
                if (r0 >= r2) goto Ld5
                java.util.List r3 = r8.getGroupedCollectionItemAtIndex(r0)
                if (r3 != 0) goto Laf
                goto Ld2
            Laf:
                java.util.Iterator r3 = r3.iterator()
            Lb3:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto Ld2
                java.lang.Object r4 = r3.next()
                com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
                boolean r5 = r4 instanceof com.apple.android.music.model.PlaybackItem
                if (r5 == 0) goto Lb3
                java.util.List<com.apple.android.music.model.PlaybackItem> r5 = r7.items
                r6 = r4
                com.apple.android.music.model.PlaybackItem r6 = (com.apple.android.music.model.PlaybackItem) r6
                r5.add(r6)
                if (r4 != r9) goto Lcf
                r7.startItemIndex = r1
            Lcf:
                int r1 = r1 + 1
                goto Lb3
            Ld2:
                int r0 = r0 + 1
                goto La6
            Ld5:
                return r7
            Ld6:
                r3 = -1
                if (r9 == 0) goto Lf3
                r4 = r0
            Lda:
                if (r4 >= r2) goto Lf3
                com.apple.android.music.model.CollectionItemView r5 = r8.getItemAtIndex(r4)
                boolean r6 = r5 instanceof com.apple.android.music.model.PlaybackItem
                if (r6 == 0) goto Le7
                if (r5 != r9) goto Lf0
                goto Lf4
            Le7:
                boolean r6 = r5 instanceof Z6.h
                if (r6 == 0) goto Lf0
                Z6.h r5 = (Z6.h) r5
                r5.getClass()
            Lf0:
                int r4 = r4 + 1
                goto Lda
            Lf3:
                r4 = r3
            Lf4:
                if (r4 != r3) goto Lfc
                if (r9 == 0) goto Lfc
                r9.toString()
                r4 = r0
            Lfc:
                r7.startItemIndex = r4
                int r4 = r4 + (-50)
                int r9 = java.lang.Math.max(r4, r0)
                int r0 = r9 + 100
                int r0 = java.lang.Math.min(r0, r2)
                r2 = r9
            L10b:
                if (r2 >= r0) goto L12e
                com.apple.android.music.model.CollectionItemView r3 = r8.getItemAtIndex(r2)
                boolean r4 = r3 instanceof com.apple.android.music.model.PlaybackItem
                if (r4 == 0) goto L11d
                java.util.List<com.apple.android.music.model.PlaybackItem> r4 = r7.items
                com.apple.android.music.model.PlaybackItem r3 = (com.apple.android.music.model.PlaybackItem) r3
                r4.add(r3)
                goto L12b
            L11d:
                boolean r4 = r3 instanceof Z6.h
                if (r4 == 0) goto L12b
                Z6.h r3 = (Z6.h) r3
                r3.getClass()
                java.util.List<com.apple.android.music.model.PlaybackItem> r3 = r7.items
                r3.add(r1)
            L12b:
                int r2 = r2 + 1
                goto L10b
            L12e:
                int r8 = r7.startItemIndex
                int r8 = r8 - r9
                r7.startItemIndex = r8
                return r7
        }

        public void filterNonPlayableItems(java.util.List<java.lang.String> r6, java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r7) {
                r5 = this;
                lb.a r0 = Oc.c.h()
                boolean r0 = r0.m()
                ja.E0 r1 = p202ja.L0.a()
                java.lang.Boolean r2 = java.lang.Boolean.TRUE
                O2.e$a<java.lang.Boolean> r3 = p202ja.L0.f60509c
                java.lang.Object r1 = r1.d(r3, r2)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                java.util.Iterator r2 = r6.iterator()
            L1e:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L51
                java.lang.Object r3 = r2.next()
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r3 = r7.get(r3)
                com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
                boolean r4 = r3 instanceof com.apple.android.music.model.PlaybackItem
                if (r4 == 0) goto L1e
                boolean r4 = r3 instanceof com.apple.android.music.model.Work
                if (r4 != 0) goto L1e
                if (r0 == 0) goto L49
                boolean r4 = r3.isAvailable()
                if (r4 == 0) goto L1e
                if (r1 != 0) goto L49
                boolean r4 = r3.isExplicit()
                if (r4 == 0) goto L49
                goto L1e
            L49:
                java.util.List<com.apple.android.music.model.PlaybackItem> r4 = r5.items
                com.apple.android.music.model.PlaybackItem r3 = (com.apple.android.music.model.PlaybackItem) r3
                r4.add(r3)
                goto L1e
            L51:
                r6.size()
                java.util.List<com.apple.android.music.model.PlaybackItem> r5 = r5.items
                r5.size()
                return
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder globalShuffleMode(int r1) {
                r0 = this;
                r0.globalShuffleMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder isMirroringRemoteQueue(boolean r1) {
                r0 = this;
                r0.isMirroringRemoteQueue = r1
                return r0
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder item(com.apple.android.music.model.PlaybackItem r4) {
                r3 = this;
                int r0 = r4.getContentType()
                r1 = 27
                if (r0 != r1) goto Lc
                r0 = 5
                r3.containerType = r0
                goto Lf
            Lc:
                r0 = 0
                r3.containerType = r0
            Lf:
                r0 = 0
                r3.containerStoreId = r0
                r1 = 0
                r3.containerPersistentId = r1
                r3.containerTitle = r0
                java.lang.String r1 = r4.getRecommendationId()
                r3.recommendationId = r1
                r3.playlistVersionHash = r0
                java.util.List r4 = java.util.Collections.singletonList(r4)
                r3.items = r4
                return r3
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder playActivityFeatureName(java.lang.String r1) {
                r0 = this;
                r0.playActivityFeatureName = r1
                return r0
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder playlist(com.apple.android.music.model.Playlist r4) {
                r3 = this;
                r0 = 2
                r3.containerType = r0
                java.lang.String r0 = r4.getId()
                r3.containerStoreId = r0
                long r0 = r4.getPersistentId()
                r3.containerPersistentId = r0
                java.lang.String r0 = r4.getTitle()
                r3.containerTitle = r0
                java.lang.String r0 = r4.getRecommendationId()
                r3.recommendationId = r0
                java.lang.String r0 = r4.getVersionHash()
                r3.playlistVersionHash = r0
                java.util.Map r0 = r4.getEditorialVideos()
                r3.editorialVideos = r0
                java.lang.String r0 = r4.getCloudId()
                r3.cloudId = r0
                java.util.List r0 = r4.getChildrenIds()
                java.util.Map r4 = r4.getChildren()
                java.util.ArrayList r1 = new java.util.ArrayList
                int r2 = r0.size()
                r1.<init>(r2)
                r3.items = r1
                r3.filterNonPlayableItems(r0, r4)
                return r3
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder recommendationId(java.lang.String r1) {
                r0 = this;
                r0.recommendationId = r1
                return r0
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder setContainerType(int r1) {
                r0 = this;
                r0.containerType = r1
                return r0
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder setInsertionNotificationMode(int r1) {
                r0 = this;
                r0.insertionNotificationMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder setIsPartial(boolean r1) {
                r0 = this;
                r0.isPartial = r1
                return r0
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder setStaticId(int r1) {
                r0 = this;
                r0.staticId = r1
                return r0
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder shuffleMode(int r1) {
                r0 = this;
                r0.shuffleMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder startItemIndex(int r1) {
                r0 = this;
                r0.startItemIndex = r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class PartialItemsControl {
        private Ah.b currentRequest;
        private final java.util.concurrent.atomic.AtomicBoolean isPartial;
        final /* synthetic */ com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider this$0;

        public PartialItemsControl(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r2, r0)
                return
        }

        public PartialItemsControl(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r1, boolean r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
                r1.<init>(r2)
                r0.isPartial = r1
                return
        }

        public static /* synthetic */ void a(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.PartialItemsControl r0, java.util.Map r1) {
                r0.lambda$retrieveAll$0(r1)
                return
        }

        public static /* synthetic */ void b(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.PartialItemsControl r0, java.lang.Throwable r1) {
                r0.lambda$retrieveAll$1(r1)
                return
        }

        private /* synthetic */ void lambda$retrieveAll$0(java.util.Map r2) throws java.lang.Throwable {
                r1 = this;
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r0 = r1.this$0
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.b(r0)
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r0 = r1.this$0
                java.lang.String r0 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.b(r0)
                java.lang.Object r2 = r2.get(r0)
                com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
                boolean r0 = r2 instanceof com.apple.android.music.model.Playlist
                if (r0 == 0) goto L29
                com.apple.android.music.model.Playlist r2 = (com.apple.android.music.model.Playlist) r2
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r0 = r1.this$0
                r0.setItems(r2)
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r2 = r1.this$0
                r2.updateDatabase()
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r2 = r1.this$0
                android.os.Handler r2 = r2.eventHandler
                r0 = 3
                r2.sendEmptyMessage(r0)
            L29:
                java.util.concurrent.atomic.AtomicBoolean r1 = r1.isPartial
                r2 = 0
                r1.set(r2)
                return
        }

        private /* synthetic */ void lambda$retrieveAll$1(java.lang.Throwable r1) throws java.lang.Throwable {
                r0 = this;
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.isPartial
                r1 = 0
                r0.set(r1)
                return
        }

        public boolean isPartial() {
                r0 = this;
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.isPartial
                boolean r0 = r0.get()
                return r0
        }

        public void release() {
                r2 = this;
                Ah.b r0 = r2.currentRequest
                if (r0 == 0) goto Lf
                boolean r0 = r0.e()
                if (r0 != 0) goto Lf
                Ah.b r0 = r2.currentRequest
                r0.dispose()
            Lf:
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r0 = r2.this$0
                dc.a r0 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.c(r0)
                if (r0 == 0) goto L25
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r2 = r2.this$0
                dc.a r2 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.c(r2)
                Uj.d r2 = r2.f56728a
                java.lang.String r0 = "Provider released"
                r1 = 0
                Nj.H.c(r2, r0, r1)
            L25:
                return
        }

        public void retrieveAll() {
                r3 = this;
                java.util.concurrent.atomic.AtomicBoolean r0 = r3.isPartial
                boolean r0 = r0.get()
                if (r0 == 0) goto L2e
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r0 = r3.this$0
                java.lang.String r0 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.b(r0)
                java.util.List r0 = java.util.Collections.singletonList(r0)
                java.lang.String r1 = "playlist-product"
                java.lang.String r2 = "itemIds"
                kotlin.jvm.internal.l.g(r0, r2)
                r2 = 4
                Mh.a r0 = p224kb.l.c(r0, r1, r2)
                com.apple.android.music.playback.queue.a r1 = new com.apple.android.music.playback.queue.a
                r1.<init>(r3)
                com.apple.android.music.playback.queue.b r2 = new com.apple.android.music.playback.queue.b
                r2.<init>(r3)
                Hh.f r0 = r0.j(r1, r2)
                r3.currentRequest = r0
            L2e:
                return
        }

        public void setIsPartial(boolean r1) {
                r0 = this;
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.isPartial
                r0.set(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class UpdateDatabaseTask implements java.lang.Runnable {
        final /* synthetic */ com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider this$0;

        private UpdateDatabaseTask(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public /* synthetic */ UpdateDatabaseTask(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r0 = this;
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r0 = r0.this$0
                r0.updateDatabase()
                return
        }
    }

    static {
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$1 r0 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$1
            r0.<init>()
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.CREATOR = r0
            return
    }

    public ItemListPlaybackQueueItemProvider() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$PartialItemsControl r0 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$PartialItemsControl
            r0.<init>(r1)
            r1.partialItemsControl = r0
            return
    }

    private ItemListPlaybackQueueItemProvider(android.os.Parcel r4) {
            r3 = this;
            r3.<init>(r4)
            int r0 = r4.readInt()
            r3.containerType = r0
            java.lang.String r0 = r4.readString()
            r3.containerStoreId = r0
            long r0 = r4.readLong()
            r3.containerPersistentId = r0
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$PartialItemsControl r0 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$PartialItemsControl
            int r1 = r4.readInt()
            r2 = 1
            if (r1 != r2) goto L1f
            goto L20
        L1f:
            r2 = 0
        L20:
            r0.<init>(r3, r2)
            r3.partialItemsControl = r0
            int r0 = r4.readInt()
            r3.insertionNotificationMode = r0
            java.util.Vector r0 = new java.util.Vector
            r0.<init>()
            r3.items = r0
            android.os.Parcelable$Creator<com.apple.android.music.playback.model.StoreMediaItem> r1 = com.apple.android.music.playback.model.StoreMediaItem.CREATOR
            r4.readTypedList(r0, r1)
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r0 = r3.items
            r0.size()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.editorialVideos = r0
            java.lang.Class<com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider> r1 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            r4.readMap(r0, r1)
            java.lang.String r4 = r4.readString()
            r3.containerCloudLibraryUniversalId = r4
            return
    }

    public /* synthetic */ ItemListPlaybackQueueItemProvider(android.os.Parcel r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private ItemListPlaybackQueueItemProvider(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder r6) {
            r5 = this;
            r5.<init>()
            int r0 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder.d(r6)
            r5.containerType = r0
            java.lang.String r0 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder.b(r6)
            r5.containerStoreId = r0
            long r0 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder.a(r6)
            r5.containerPersistentId = r0
            java.lang.String r0 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder.c(r6)
            r5.containerTitle = r0
            int r0 = r6.startItemIndex
            r5.startItemIndex = r0
            int r0 = r6.shuffleMode
            r5.shuffleMode = r0
            int r0 = r6.globalShuffleMode
            r5.globalShuffleMode = r0
            java.lang.String r0 = r6.playActivityFeatureName
            r5.playActivityFeatureName = r0
            java.lang.String r0 = r6.recommendationId
            r5.recommendationId = r0
            java.lang.String r0 = r6.playlistVersionHash
            r5.playlistVersionHash = r0
            java.util.Map<java.lang.String, java.lang.Object> r0 = r6.editorialVideos
            r5.editorialVideos = r0
            java.lang.String r0 = r6.cloudId
            if (r0 == 0) goto L45
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L45
            java.lang.String r0 = r6.cloudId
            r5.containerCloudLibraryUniversalId = r0
        L45:
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$PartialItemsControl r0 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$PartialItemsControl
            boolean r1 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder.f(r6)
            r0.<init>(r5, r1)
            r5.partialItemsControl = r0
            java.util.Vector r0 = new java.util.Vector
            r0.<init>()
            r5.items = r0
            java.util.List r0 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder.g(r6)
            int r0 = r0.size()
            r1 = 0
        L60:
            if (r1 >= r0) goto L92
            java.util.List r2 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder.g(r6)
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.model.PlaybackItem r2 = (com.apple.android.music.model.PlaybackItem) r2
            com.apple.android.music.playback.model.StoreMediaItem r2 = com.apple.android.music.playback.model.StoreMediaItemConverter.fromPlaybackItem(r2)
            int r3 = r5.containerType
            r4 = 1
            if (r3 != r4) goto L8a
            java.util.Map r3 = r2.getEditorialVideos()
            if (r3 == 0) goto L85
            java.util.Map r3 = r2.getEditorialVideos()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L8a
        L85:
            java.util.Map<java.lang.String, java.lang.Object> r3 = r6.editorialVideos
            com.apple.android.music.playback.model.StoreMediaItemConverter.applyEditorialVideo(r2, r3)
        L8a:
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r3 = r5.items
            r3.add(r2)
            int r1 = r1 + 1
            goto L60
        L92:
            int r0 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder.e(r6)
            r5.insertionNotificationMode = r0
            boolean r0 = r6.isMirroringRemoteQueue
            r5.isMirroringRemoteQueue = r0
            int r6 = r6.staticId
            r5.staticId = r6
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r5 = r5.items
            r5.size()
            return
    }

    public /* synthetic */ ItemListPlaybackQueueItemProvider(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.Builder r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r0, com.apple.android.music.common.v0 r1) {
            kotlin.Unit r0 = r0.lambda$listenForEntityChangeNotifications$0(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.String b(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r0) {
            java.lang.String r0 = r0.containerStoreId
            return r0
    }

    public static /* bridge */ /* synthetic */ p080dc.a c(com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r0) {
            dc.a r0 = r0.coroutineScopeHolder
            return r0
    }

    private kotlin.Unit lambda$listenForEntityChangeNotifications$0(com.apple.android.music.common.v0 r5) {
            r4 = this;
            int r0 = r5.f41791b
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r4.playbackQueueManager
            int r1 = r0.getCurrentIndex()
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getItemAtIndex(r1)
            r1 = 0
            if (r0 == 0) goto L81
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r0.getItem()
            if (r2 != 0) goto L16
            goto L81
        L16:
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r0.getItem()
            java.lang.String r2 = r2.getPlaybackStoreId()
            java.lang.String r5 = r5.f41790a
            if (r2 == 0) goto L44
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r0.getItem()
            java.lang.String r2 = r2.getPlaybackStoreId()
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L44
            long r2 = r0.getPlaybackQueueId()
            int r5 = com.apple.android.music.playback.queue.LocalPlaybackQueueManager.providerIndex(r2)
            android.os.Handler r4 = r4.eventHandler
            r0 = 4
            r2 = 0
            android.os.Message r4 = r4.obtainMessage(r0, r5, r2)
            r4.sendToTarget()
            return r1
        L44:
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r0.getItem()
            java.lang.String r4 = r4.getPlaybackStoreId()
            if (r4 != 0) goto L81
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r0.getItem()
            java.lang.Class r4 = r4.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "ItemListPlaybackQueue listenForEntityChangeNotifications(): no ID for currentItem during favorite event of "
            r0.<init>(r2)
            r0.append(r4)
            java.lang.String r4 = " item "
            r0.append(r4)
            r0.append(r5)
            java.lang.String r4 = r0.toString()
            java.lang.Exception r5 = new java.lang.Exception
            r5.<init>(r4)
            r5.toString()
            com.google.firebase.crashlytics.FirebaseCrashlytics r4 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r4 == 0) goto L81
            com.google.firebase.crashlytics.FirebaseCrashlytics r4 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r4.recordException(r5)
        L81:
            return r1
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public java.lang.String getContainerCloudLibraryUniversalId() {
            r0 = this;
            java.lang.String r0 = r0.containerCloudLibraryUniversalId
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
            int r0 = r0.containerType
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getInsertionNotificationMode() {
            r0 = this;
            int r0 = r0.insertionNotificationMode
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public com.apple.android.music.playback.model.PlayerMediaItem getItemAtIndex(int r2) {
            r1 = this;
            monitor-enter(r1)
            android.database.Cursor r0 = r1.itemCursor     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            if (r0 == 0) goto L20
            if (r2 < 0) goto L20
            android.database.Cursor r0 = r1.itemCursor     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            int r0 = r0.getCount()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            if (r2 >= r0) goto L20
            android.database.Cursor r0 = r1.itemCursor     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r0.moveToPosition(r2)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            android.database.Cursor r2 = r1.itemCursor     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            com.apple.android.music.playback.model.StoreMediaItem r2 = com.apple.android.music.playback.model.StoreMediaItemMapper.fromCursor(r2)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
            return r2
        L1c:
            r2 = move-exception
            goto L59
        L1e:
            r2 = move-exception
            goto L53
        L20:
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r0 = r1.items     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            if (r0 == 0) goto L36
            if (r2 < 0) goto L36
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            if (r2 >= r0) goto L36
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r0 = r1.items     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            com.apple.android.music.playback.model.PlayerMediaItem r2 = (com.apple.android.music.playback.model.PlayerMediaItem) r2     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
            return r2
        L36:
            android.database.Cursor r2 = r1.itemCursor     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            android.database.Cursor r2 = r1.itemCursor     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            if (r2 != 0) goto L40
            goto L45
        L40:
            android.database.Cursor r2 = r1.itemCursor     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r2.getCount()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
        L45:
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r2 = r1.items     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r2 = r1.items     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            if (r2 != 0) goto L4f
            goto L56
        L4f:
            r2.size()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            goto L56
        L53:
            r2.getMessage()     // Catch: java.lang.Throwable -> L1c
        L56:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
            r1 = 0
            return r1
        L59:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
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
            goto L21
        Lf:
            r0 = move-exception
            goto L1b
        L11:
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r0 = r1.items     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            if (r0 == 0) goto L1e
            int r0 = r0.size()     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            return r0
        L1b:
            r0.getMessage()     // Catch: java.lang.Throwable -> Ld
        L1e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            r1 = 0
            return r1
        L21:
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

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isPartial() {
            r0 = this;
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$PartialItemsControl r0 = r0.partialItemsControl
            boolean r0 = r0.isPartial()
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void listenForEntityChangeNotifications() {
            r3 = this;
            dc.a r0 = r3.coroutineScopeHolder
            if (r0 != 0) goto L5
            return
        L5:
            b9.m r1 = new b9.m
            r2 = 2
            r1.<init>(r3, r2)
            Uj.d r3 = r0.f56728a
            com.apple.android.music.common.activity.H.a.a(r3, r1)
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r5, int r6) {
            r4 = this;
            super.populatePlayActivityEventForIndex(r5, r6)
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r4.getItemAtIndex(r6)
            if (r6 == 0) goto L55
            java.lang.String r0 = r4.getContainerStoreId()
            r1 = 2
            if (r0 == 0) goto L24
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L24
            int r2 = r4.getContainerType()
            if (r2 == r1) goto L24
            long r0 = java.lang.Long.parseLong(r0)
            r5.containerAdamId(r0)
            goto L42
        L24:
            int r2 = r4.getContainerType()
            r3 = 5
            if (r2 != r3) goto L39
            java.lang.String r4 = r6.getAlbumSubscriptionStoreId()
            if (r4 == 0) goto L42
            long r0 = java.lang.Long.parseLong(r4)
            r5.containerAdamId(r0)
            goto L42
        L39:
            int r4 = r4.getContainerType()
            if (r4 != r1) goto L42
            r5.playlistGlobalId(r0)
        L42:
            java.lang.String r4 = r6.getSubscriptionStoreId()
            if (r4 == 0) goto L55
            boolean r6 = r4.isEmpty()
            if (r6 != 0) goto L55
            long r0 = java.lang.Long.parseLong(r4)
            r5.itemSubscriptionId(r0)
        L55:
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() throws java.lang.Exception {
            r4 = this;
            com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao r0 = new com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r4.playbackQueueManager
            r0.<init>(r1)
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r1 = r4.items
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L16
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L14
            goto L16
        L14:
            r1 = r2
            goto L17
        L16:
            r1 = r3
        L17:
            monitor-enter(r4)
            android.database.Cursor r0 = r0.queryItems(r4)     // Catch: java.lang.Throwable -> L2d
            r4.itemCursor = r0     // Catch: java.lang.Throwable -> L2d
            android.database.Cursor r0 = r4.itemCursor     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L2f
            android.database.Cursor r0 = r4.itemCursor     // Catch: java.lang.Throwable -> L2d
            int r0 = r0.getCount()     // Catch: java.lang.Throwable -> L2d
            if (r0 != 0) goto L2b
            goto L2f
        L2b:
            r0 = r2
            goto L30
        L2d:
            r0 = move-exception
            goto L69
        L2f:
            r0 = r3
        L30:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L3c
            if (r0 == 0) goto L3c
            android.os.Handler r4 = r4.eventHandler
            r0 = 2
            r4.sendEmptyMessage(r0)
            return
        L3c:
            if (r0 == 0) goto L54
            android.database.Cursor r0 = r4.itemCursor
            if (r0 == 0) goto L4a
            android.database.Cursor r0 = r4.itemCursor
            r0.close()
            r0 = 0
            r4.itemCursor = r0
        L4a:
            java.util.concurrent.ExecutorService r0 = r4.backgroundExecutorService
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$UpdateDatabaseTask r1 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$UpdateDatabaseTask
            r1.<init>(r4, r2)
            r0.submit(r1)
        L54:
            android.os.Handler r0 = r4.eventHandler
            r0.sendEmptyMessage(r3)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$PartialItemsControl r0 = r4.partialItemsControl
            r0.retrieveAll()
            dc.a r0 = new dc.a
            r0.<init>()
            r4.coroutineScopeHolder = r0
            r4.listenForEntityChangeNotifications()
            return
        L69:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2d
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void readExternal(java.io.ObjectInput r3) throws java.io.IOException, java.lang.ClassNotFoundException {
            r2 = this;
            super.readExternal(r3)
            int r0 = r3.readInt()
            r2.containerType = r0
            java.lang.Object r0 = r3.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r2.containerStoreId = r0
            long r0 = r3.readLong()
            r2.containerPersistentId = r0
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$PartialItemsControl r0 = r2.partialItemsControl
            boolean r1 = r3.readBoolean()
            r0.setIsPartial(r1)
            int r0 = r3.readInt()
            r2.insertionNotificationMode = r0
            java.lang.Object r0 = r3.readObject()
            java.util.Map r0 = (java.util.Map) r0
            r2.editorialVideos = r0
            java.lang.Object r3 = r3.readObject()
            java.lang.String r3 = (java.lang.String) r3
            r2.containerCloudLibraryUniversalId = r3
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean r2) {
            r1 = this;
            super.release(r2)
            monitor-enter(r1)
            android.database.Cursor r0 = r1.itemCursor     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L13
            android.database.Cursor r0 = r1.itemCursor     // Catch: java.lang.Throwable -> L11
            r0.close()     // Catch: java.lang.Throwable -> L11
            r0 = 0
            r1.itemCursor = r0     // Catch: java.lang.Throwable -> L11
            goto L13
        L11:
            r2 = move-exception
            goto L28
        L13:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
            if (r2 == 0) goto L22
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r1.playbackQueueManager
            if (r2 == 0) goto L22
            com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao r0 = new com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao
            r0.<init>(r2)
            r0.deleteItems(r1)
        L22:
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$PartialItemsControl r1 = r1.partialItemsControl
            r1.release()
            return
        L28:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
            throw r2
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void setId(int r2) {
            r1 = this;
            int r0 = r1.staticId
            if (r0 != 0) goto L8
            super.setId(r2)
            return
        L8:
            super.setId(r0)
            return
    }

    public void setItems(com.apple.android.music.model.Playlist r6) {
            r5 = this;
            monitor-enter(r5)
            java.util.List r0 = r6.getChildrenIds()     // Catch: java.lang.Throwable -> L3c
            java.util.Map r6 = r6.getChildren()     // Catch: java.lang.Throwable -> L3c
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L3c
            java.util.Vector r2 = new java.util.Vector     // Catch: java.lang.Throwable -> L3c
            r2.<init>()     // Catch: java.lang.Throwable -> L3c
            r5.items = r2     // Catch: java.lang.Throwable -> L3c
            r2 = 0
        L15:
            if (r2 >= r1) goto L41
            java.lang.Object r3 = r0.get(r2)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r3 = r6.get(r3)     // Catch: java.lang.Throwable -> L3c
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3     // Catch: java.lang.Throwable -> L3c
            boolean r4 = r3 instanceof com.apple.android.music.model.PlaybackItem     // Catch: java.lang.Throwable -> L3c
            if (r4 == 0) goto L3e
            boolean r4 = r3 instanceof com.apple.android.music.model.Work     // Catch: java.lang.Throwable -> L3c
            if (r4 != 0) goto L3e
            com.apple.android.music.model.PlaybackItem r3 = (com.apple.android.music.model.PlaybackItem) r3     // Catch: java.lang.Throwable -> L3c
            com.apple.android.music.playback.model.StoreMediaItem r3 = com.apple.android.music.playback.model.StoreMediaItemConverter.fromPlaybackItem(r3)     // Catch: java.lang.Throwable -> L3c
            java.util.Map<java.lang.String, java.lang.Object> r4 = r5.editorialVideos     // Catch: java.lang.Throwable -> L3c
            com.apple.android.music.playback.model.StoreMediaItemConverter.applyEditorialVideo(r3, r4)     // Catch: java.lang.Throwable -> L3c
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r4 = r5.items     // Catch: java.lang.Throwable -> L3c
            r4.add(r3)     // Catch: java.lang.Throwable -> L3c
            goto L3e
        L3c:
            r6 = move-exception
            goto L43
        L3e:
            int r2 = r2 + 1
            goto L15
        L41:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            return
        L43:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ItemListPlaybackQueueItemProvider{containerPersistentId = "
            r0.<init>(r1)
            long r1 = r3.containerPersistentId
            r0.append(r1)
            java.lang.String r1 = ", containerStoreId = "
            r0.append(r1)
            java.lang.String r1 = r3.containerStoreId
            r0.append(r1)
            java.lang.String r1 = ", containerType = "
            r0.append(r1)
            int r3 = r3.containerType
            java.lang.String r1 = "}"
            java.lang.String r3 = G8.m.b(r3, r1, r0)
            return r3
    }

    public void updateDatabase() {
            r2 = this;
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r0 = r2.items
            if (r0 == 0) goto L44
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L44
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r0 = r2.items
            r0.size()
            com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao r0 = new com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r2.playbackQueueManager
            r0.<init>(r1)
            r0.deleteItems(r2)
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r1 = r2.items
            int r1 = r0.insertItems(r2, r1)
            if (r1 <= 0) goto L36
            monitor-enter(r2)
            android.database.Cursor r0 = r0.queryItems(r2)     // Catch: java.lang.Throwable -> L30
            r2.itemCursor = r0     // Catch: java.lang.Throwable -> L30
            android.database.Cursor r0 = r2.itemCursor     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L32
            r0 = 0
            r2.items = r0     // Catch: java.lang.Throwable -> L30
            goto L32
        L30:
            r0 = move-exception
            goto L34
        L32:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L30
            return
        L34:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L30
            throw r0
        L36:
            r0 = -1
            if (r1 != r0) goto L44
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r0 = r2.items
            r0.size()
            android.os.Handler r2 = r2.eventHandler
            r0 = 2
            r2.sendEmptyMessage(r0)
        L44:
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r3) throws java.io.IOException {
            r2 = this;
            super.writeExternal(r3)
            int r0 = r2.containerType
            r3.writeInt(r0)
            java.lang.String r0 = r2.containerStoreId
            r3.writeObject(r0)
            long r0 = r2.containerPersistentId
            r3.writeLong(r0)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$PartialItemsControl r0 = r2.partialItemsControl
            boolean r0 = r0.isPartial()
            r3.writeBoolean(r0)
            int r0 = r2.insertionNotificationMode
            r3.writeInt(r0)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r2.editorialVideos
            r3.writeObject(r0)
            java.lang.String r2 = r2.containerCloudLibraryUniversalId
            r3.writeObject(r2)
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, android.os.Parcelable
    public void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            super.writeToParcel(r3, r4)
            int r4 = r2.containerType
            r3.writeInt(r4)
            java.lang.String r4 = r2.containerStoreId
            r3.writeString(r4)
            long r0 = r2.containerPersistentId
            r3.writeLong(r0)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$PartialItemsControl r4 = r2.partialItemsControl
            boolean r4 = r4.isPartial()
            r3.writeInt(r4)
            int r4 = r2.insertionNotificationMode
            r3.writeInt(r4)
            java.util.Vector<com.apple.android.music.playback.model.StoreMediaItem> r4 = r2.items
            r3.writeTypedList(r4)
            java.util.Map<java.lang.String, java.lang.Object> r4 = r2.editorialVideos
            r3.writeMap(r4)
            java.lang.String r2 = r2.containerCloudLibraryUniversalId
            r3.writeString(r2)
            return
    }
}
