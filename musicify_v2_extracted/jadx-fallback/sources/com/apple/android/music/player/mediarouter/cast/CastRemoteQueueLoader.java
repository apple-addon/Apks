package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003cdeB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0019J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0019J\u001f\u0010%\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b+\u0010*J\u0019\u0010-\u001a\u00020\b2\b\b\u0002\u0010,\u001a\u00020\"H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\u0019J\u000f\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u0010\u0019J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u000eJ\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0019J\u0019\u00105\u001a\u00020\b2\b\b\u0002\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b7\u0010*J\u0019\u00108\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b8\u0010*J\u000f\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\fH\u0002¢\u0006\u0004\b<\u0010\u000eJ\u000f\u0010=\u001a\u00020\"H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\u0019J\u000f\u0010@\u001a\u00020\bH\u0002¢\u0006\u0004\b@\u0010\u0019J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0019J\u000f\u0010B\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010\u0019J\u000f\u0010C\u001a\u00020\bH\u0002¢\u0006\u0004\bC\u0010\u0019J\u000f\u0010D\u001a\u00020\bH\u0002¢\u0006\u0004\bD\u0010\u0019J\u0017\u0010E\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\bE\u0010\u001eJ\u0017\u0010F\u001a\u00020\b2\u0006\u0010$\u001a\u00020\"H\u0002¢\u0006\u0004\bF\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082D¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010OR \u0010P\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010X\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010[\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010JR\u0016\u0010^\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010YR\u0016\u0010_\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010YR\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00060`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006f"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;", "Lde/d$a;", "Lde/d;", "mediaQueue", "<init>", "(Lde/d;)V", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;", "listener", "", "addListener", "(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;)V", "removeListener", "", "isLoadingInProgress", "()Z", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;", "loadState", "()Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;", "", "Lcom/apple/android/music/model/CollectionItemView;", "queueItems", "()[Lcom/apple/android/music/model/CollectionItemView;", "container", "()Lcom/apple/android/music/model/CollectionItemView;", "startLoading", "()V", "stopLoading", "reset", "enabled", "onContinuousPlaybackChanged", "(Z)V", "mediaQueueWillChange", "mediaQueueChanged", "itemsReloaded", "", "insertIndex", "insertCount", "itemsInsertedInRange", "(II)V", "", "indexes", "itemsUpdatedAtIndexes", "([I)V", "itemsRemovedAtIndexes", "initialIndex", "loadInitialPage", "(I)V", "handleCurrentPageLoadResult", "loadNextPageIfNeeded", "canLoadMorePages", "appendPageToItems", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;", "reason", "loadNextPage", "(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;)V", "loadResourcesFromIndexes", "removeResourcesAtIndexes", "LNj/r0;", "handlePageChanges", "()LNj/r0;", "isMediaQueueReady", "getRemoteQueueItemCount", "()I", "resetInternalState", "notifyMediaQueueLoadFailed", "notifyMediaQueueLoadCompleted", "notifyQueueItemsInserted", "notifyMediaQueueWasCleared", "notifyMediaQueueContainsAutoplay", "notifyContinuousPlaybackChanged", "adjustQueueToInsertedItems", "Lde/d;", "", "TAG", "Ljava/lang/String;", "state", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;", "mediaQueueIds", "[I", "Lcom/apple/android/music/model/CollectionItemView;", "items", "[Lcom/apple/android/music/model/CollectionItemView;", "LNj/G;", "scope", "LNj/G;", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;", "currentPage", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;", "PAGE_SIZE", "I", "Ljava/util/concurrent/atomic/AtomicBoolean;", "loadInProgress", "Ljava/util/concurrent/atomic/AtomicBoolean;", "deviceSessionId", "numOfItemsLoaded", "numOfItemsToBeLoaded", "", "listeners", "Ljava/util/Set;", "State", "Listener", "CastRemoteItemPage", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CastRemoteQueueLoader extends p082de.C4925d.a {
    public static final int $stable = 8;
    private final int PAGE_SIZE;
    private final java.lang.String TAG;
    private com.apple.android.music.model.CollectionItemView container;
    private com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage currentPage;
    private java.lang.String deviceSessionId;
    private com.apple.android.music.model.CollectionItemView[] items;
    private final java.util.Set<com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener> listeners;
    private java.util.concurrent.atomic.AtomicBoolean loadInProgress;
    private final p082de.C4925d mediaQueue;
    private int[] mediaQueueIds;
    private int numOfItemsLoaded;
    private int numOfItemsToBeLoaded;
    private Nj.G scope;
    private com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State state;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bJ\u0013\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n¢\u0006\u0002\u0010\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0003J\u0006\u0010\u0016\u001a\u00020\u0003J\u0006\u0010\u0017\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;", "", "startIndex", "", "size", "type", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;", "<init>", "(IILcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;)V", "page", "", "Lorg/json/JSONObject;", "[Lorg/json/JSONObject;", "addJSONAtIndex", "", "index", "jsonObject", "getPageData", "()[Lorg/json/JSONObject;", "isPageComplete", "", "getStartIndex", "getSize", "getType", "Reason", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CastRemoteItemPage {
        private org.json.JSONObject[] page;
        private final int size;
        private final int startIndex;
        private final com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason type;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "RemoteQueueLoad", "ItemsInserted", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final enum Reason extends java.lang.Enum<com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason> {
            private static final /* synthetic */ p169hi.a $ENTRIES = null;
            private static final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason[] $VALUES = null;
            public static final com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason ItemsInserted = null;
            public static final com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason RemoteQueueLoad = null;

            private static final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason[] $values() {
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason.RemoteQueueLoad
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason.ItemsInserted
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason[] r0 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason[]{r0, r1}
                    return r0
            }

            static {
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason r0 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason
                    java.lang.String r1 = "RemoteQueueLoad"
                    r2 = 0
                    r0.<init>(r1, r2)
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason.RemoteQueueLoad = r0
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason r0 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason
                    java.lang.String r1 = "ItemsInserted"
                    r2 = 1
                    r0.<init>(r1, r2)
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason.ItemsInserted = r0
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason[] r0 = $values()
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason.$VALUES = r0
                    hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason.$ENTRIES = r0
                    return
            }

            private Reason(java.lang.String r1, int r2) {
                    r0 = this;
                    r0.<init>(r1, r2)
                    return
            }

            public static p169hi.a<com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason> getEntries() {
                    hi.a r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason.$ENTRIES
                    return r0
            }

            public static com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason valueOf(java.lang.String r1) {
                    java.lang.Class<com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason> r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason r1 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason) r1
                    return r1
            }

            public static com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason[] values() {
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason[] r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason[] r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason[]) r0
                    return r0
            }
        }

        public CastRemoteItemPage(int r2, int r3, com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason r4) {
                r1 = this;
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.startIndex = r2
                r1.size = r3
                r1.type = r4
                org.json.JSONObject[] r2 = new org.json.JSONObject[r3]
                r1.page = r2
                return
        }

        public /* synthetic */ CastRemoteItemPage(int r1, int r2, com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason r3, int r4, kotlin.jvm.internal.C5263g r5) {
                r0 = this;
                r4 = r4 & 4
                if (r4 == 0) goto L6
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason r3 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason.RemoteQueueLoad
            L6:
                r0.<init>(r1, r2, r3)
                return
        }

        public final void addJSONAtIndex(int r2, org.json.JSONObject r3) {
                r1 = this;
                org.json.JSONObject[] r1 = r1.page
                int r0 = r1.length
                if (r2 >= r0) goto L7
                r1[r2] = r3
            L7:
                return
        }

        public final org.json.JSONObject[] getPageData() {
                r0 = this;
                org.json.JSONObject[] r0 = r0.page
                return r0
        }

        public final int getSize() {
                r0 = this;
                int r0 = r0.size
                return r0
        }

        public final int getStartIndex() {
                r0 = this;
                int r0 = r0.startIndex
                return r0
        }

        public final com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason getType() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason r0 = r0.type
                return r0
        }

        public final boolean isPageComplete() {
                r2 = this;
                org.json.JSONObject[] r0 = r2.page
                r1 = 0
                boolean r0 = p042bi.n.N(r0, r1)
                if (r0 != 0) goto L12
                org.json.JSONObject[] r0 = r2.page
                int r0 = r0.length
                int r2 = r2.size
                if (r0 != r2) goto L12
                r2 = 1
                return r2
            L12:
                r2 = 0
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J)\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007H&¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u00020\u00032\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007H&¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;", "", "onRemoteQueueLoadComplete", "", "container", "Lcom/apple/android/music/model/CollectionItemView;", "queueItems", "", "(Lcom/apple/android/music/model/CollectionItemView;[Lcom/apple/android/music/model/CollectionItemView;)V", "onRemoteQueueItemsInserted", "([Lcom/apple/android/music/model/CollectionItemView;)V", "onRemoteQueueWasCleared", "onRemoteQueueLoadFailed", "onRemoteQueueDeviceSessionId", "deviceSessionId", "", "onAutoplayItemsInserted", "onContinuousPlaybackChanged", "enabled", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Listener {
        void onAutoplayItemsInserted();

        void onContinuousPlaybackChanged(boolean r1);

        void onRemoteQueueDeviceSessionId(java.lang.String r1);

        void onRemoteQueueItemsInserted(com.apple.android.music.model.CollectionItemView[] r1);

        void onRemoteQueueLoadComplete(com.apple.android.music.model.CollectionItemView r1, com.apple.android.music.model.CollectionItemView[] r2);

        void onRemoteQueueLoadFailed();

        void onRemoteQueueWasCleared();
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "LOADING_INITIAL_PAGE", "LOADING_SUBSEQUENT_PAGES", "LOAD_COMPLETE", "ABORT_LOAD", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum State extends java.lang.Enum<com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State[] $VALUES = null;
        public static final com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State ABORT_LOAD = null;
        public static final com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State IDLE = null;
        public static final com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State LOADING_INITIAL_PAGE = null;
        public static final com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State LOADING_SUBSEQUENT_PAGES = null;
        public static final com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State LOAD_COMPLETE = null;

        private static final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State[] $values() {
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.IDLE
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOADING_INITIAL_PAGE
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r2 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOADING_SUBSEQUENT_PAGES
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r3 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOAD_COMPLETE
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r4 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.ABORT_LOAD
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State[] r0 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State
                java.lang.String r1 = "IDLE"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.IDLE = r0
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State
                java.lang.String r1 = "LOADING_INITIAL_PAGE"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOADING_INITIAL_PAGE = r0
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State
                java.lang.String r1 = "LOADING_SUBSEQUENT_PAGES"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOADING_SUBSEQUENT_PAGES = r0
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State
                java.lang.String r1 = "LOAD_COMPLETE"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOAD_COMPLETE = r0
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State
                java.lang.String r1 = "ABORT_LOAD"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.ABORT_LOAD = r0
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State[] r0 = $values()
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.$ENTRIES = r0
                return
        }

        private State(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State> getEntries() {
                hi.a r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.$ENTRIES
                return r0
        }

        public static com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State> r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r1 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State) r1
                return r1
        }

        public static com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State[] values() {
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State[] r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State[] r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State[] r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOADING_INITIAL_PAGE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOADING_SUBSEQUENT_PAGES     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1", f = "CastRemoteQueueLoader.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader this$0;

        /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1$1", f = "CastRemoteQueueLoader.kt", l = {}, m = "invokeSuspend")
        public static final class C05541 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            int label;
            final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader this$0;

            public C05541(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.AnonymousClass1.C05541> r2) {
                    r0 = this;
                    r0.this$0 = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1$1
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r0.this$0
                    r1.<init>(r0, r2)
                    return r1
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1$1 r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.AnonymousClass1.C05541) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p308oi.p
            public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Object r0 = r0.invoke2(r1, r2)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r0 = r1.label
                    if (r0 != 0) goto L11
                    p020ai.r.b(r2)
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1 = r1.this$0
                    com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$loadNextPageIfNeeded(r1)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
                L11:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r2)
                    throw r1
            }
        }

        public AnonymousClass1(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1 r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r3.label
                if (r0 != 0) goto L46
                p020ai.r.b(r4)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r4 = r3.this$0
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$getTAG$p(r4)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r4 = r3.this$0
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r4 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$getCurrentPage$p(r4)
                if (r4 == 0) goto L19
                r4.isPageComplete()
            L19:
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r4 = r3.this$0
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r4 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$getCurrentPage$p(r4)
                if (r4 == 0) goto L2d
                boolean r4 = r4.isPageComplete()
                r0 = 1
                if (r4 != r0) goto L2d
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r4 = r3.this$0
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$appendPageToItems(r4)
            L2d:
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r4 = r3.this$0
                Nj.G r4 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$getScope$p(r4)
                Xj.c r0 = Nj.Y.f13596a
                Oj.e r0 = Uj.q.f22955a
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1$1
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r3 = r3.this$0
                r2 = 0
                r1.<init>(r3, r2)
                r3 = 2
                Nj.C1699g.c(r4, r0, r2, r1, r3)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L46:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyContinuousPlaybackChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyContinuousPlaybackChanged$1", f = "CastRemoteQueueLoader.kt", l = {}, m = "invokeSuspend")
    public static final class C39491 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ boolean $enabled;
        int label;
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader this$0;

        public C39491(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.C39491> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$enabled = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyContinuousPlaybackChanged$1 r2 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyContinuousPlaybackChanged$1
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r1.this$0
                boolean r1 = r1.$enabled
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyContinuousPlaybackChanged$1 r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.C39491) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r2.label
                if (r0 != 0) goto L35
                p020ai.r.b(r3)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r3 = r2.this$0
                boolean r2 = r2.$enabled
                monitor-enter(r3)
                java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList     // Catch: java.lang.Throwable -> L2d
                java.util.Set r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$getListeners$p(r3)     // Catch: java.lang.Throwable -> L2d
                java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L2d
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L2d
                java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2d
            L1d:
                boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L2d
                if (r1 == 0) goto L2f
                java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L2d
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$Listener r1 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener) r1     // Catch: java.lang.Throwable -> L2d
                r1.onContinuousPlaybackChanged(r2)     // Catch: java.lang.Throwable -> L2d
                goto L1d
            L2d:
                r2 = move-exception
                goto L33
            L2f:
                monitor-exit(r3)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
            L33:
                monitor-exit(r3)
                throw r2
            L35:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                r2.<init>(r3)
                throw r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueContainsAutoplay$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueContainsAutoplay$1", f = "CastRemoteQueueLoader.kt", l = {}, m = "invokeSuspend")
    public static final class C39501 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader this$0;

        public C39501(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.C39501> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueContainsAutoplay$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueContainsAutoplay$1
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueContainsAutoplay$1 r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.C39501) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r1.label
                if (r0 != 0) goto L33
                p020ai.r.b(r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1 = r1.this$0
                monitor-enter(r1)
                java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList     // Catch: java.lang.Throwable -> L2b
                java.util.Set r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$getListeners$p(r1)     // Catch: java.lang.Throwable -> L2b
                java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L2b
                r2.<init>(r0)     // Catch: java.lang.Throwable -> L2b
                java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L2b
            L1b:
                boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L2b
                if (r0 == 0) goto L2d
                java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L2b
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$Listener r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener) r0     // Catch: java.lang.Throwable -> L2b
                r0.onAutoplayItemsInserted()     // Catch: java.lang.Throwable -> L2b
                goto L1b
            L2b:
                r2 = move-exception
                goto L31
            L2d:
                monitor-exit(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            L31:
                monitor-exit(r1)
                throw r2
            L33:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadCompleted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadCompleted$1", f = "CastRemoteQueueLoader.kt", l = {}, m = "invokeSuspend")
    public static final class C39511 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader this$0;

        public C39511(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.C39511> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadCompleted$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadCompleted$1
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadCompleted$1 r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.C39511) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r3.label
                if (r0 != 0) goto L45
                p020ai.r.b(r4)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r3 = r3.this$0
                monitor-enter(r3)
                java.util.concurrent.CopyOnWriteArrayList r4 = new java.util.concurrent.CopyOnWriteArrayList     // Catch: java.lang.Throwable -> L31
                java.util.Set r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$getListeners$p(r3)     // Catch: java.lang.Throwable -> L31
                java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L31
                r4.<init>(r0)     // Catch: java.lang.Throwable -> L31
                java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L31
            L1b:
                boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L31
                if (r0 == 0) goto L3f
                java.lang.Object r0 = r4.next()     // Catch: java.lang.Throwable -> L31
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$Listener r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener) r0     // Catch: java.lang.Throwable -> L31
                java.lang.String r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$getDeviceSessionId$p(r3)     // Catch: java.lang.Throwable -> L31
                if (r1 == 0) goto L33
                r0.onRemoteQueueDeviceSessionId(r1)     // Catch: java.lang.Throwable -> L31
                goto L33
            L31:
                r4 = move-exception
                goto L43
            L33:
                com.apple.android.music.model.CollectionItemView r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$getContainer$p(r3)     // Catch: java.lang.Throwable -> L31
                com.apple.android.music.model.CollectionItemView[] r2 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$getItems$p(r3)     // Catch: java.lang.Throwable -> L31
                r0.onRemoteQueueLoadComplete(r1, r2)     // Catch: java.lang.Throwable -> L31
                goto L1b
            L3f:
                monitor-exit(r3)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L43:
                monitor-exit(r3)
                throw r4
            L45:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadFailed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadFailed$1", f = "CastRemoteQueueLoader.kt", l = {}, m = "invokeSuspend")
    public static final class C39521 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader this$0;

        public C39521(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.C39521> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadFailed$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadFailed$1
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadFailed$1 r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.C39521) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r1.label
                if (r0 != 0) goto L33
                p020ai.r.b(r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1 = r1.this$0
                monitor-enter(r1)
                java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList     // Catch: java.lang.Throwable -> L2b
                java.util.Set r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$getListeners$p(r1)     // Catch: java.lang.Throwable -> L2b
                java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L2b
                r2.<init>(r0)     // Catch: java.lang.Throwable -> L2b
                java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L2b
            L1b:
                boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L2b
                if (r0 == 0) goto L2d
                java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L2b
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$Listener r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener) r0     // Catch: java.lang.Throwable -> L2b
                r0.onRemoteQueueLoadFailed()     // Catch: java.lang.Throwable -> L2b
                goto L1b
            L2b:
                r2 = move-exception
                goto L31
            L2d:
                monitor-exit(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            L31:
                monitor-exit(r1)
                throw r2
            L33:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueWasCleared$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueWasCleared$1", f = "CastRemoteQueueLoader.kt", l = {}, m = "invokeSuspend")
    public static final class C39531 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader this$0;

        public C39531(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.C39531> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueWasCleared$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueWasCleared$1
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueWasCleared$1 r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.C39531) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r1.label
                if (r0 != 0) goto L33
                p020ai.r.b(r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1 = r1.this$0
                monitor-enter(r1)
                java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList     // Catch: java.lang.Throwable -> L2b
                java.util.Set r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$getListeners$p(r1)     // Catch: java.lang.Throwable -> L2b
                java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L2b
                r2.<init>(r0)     // Catch: java.lang.Throwable -> L2b
                java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L2b
            L1b:
                boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L2b
                if (r0 == 0) goto L2d
                java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L2b
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$Listener r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener) r0     // Catch: java.lang.Throwable -> L2b
                r0.onRemoteQueueWasCleared()     // Catch: java.lang.Throwable -> L2b
                goto L1b
            L2b:
                r2 = move-exception
                goto L31
            L2d:
                monitor-exit(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            L31:
                monitor-exit(r1)
                throw r2
            L33:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyQueueItemsInserted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyQueueItemsInserted$1", f = "CastRemoteQueueLoader.kt", l = {}, m = "invokeSuspend")
    public static final class C39541 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.model.CollectionItemView[] $insertedItems;
        int label;
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader this$0;

        public C39541(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r1, com.apple.android.music.model.CollectionItemView[] r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.C39541> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$insertedItems = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyQueueItemsInserted$1 r2 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyQueueItemsInserted$1
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r1.this$0
                com.apple.android.music.model.CollectionItemView[] r1 = r1.$insertedItems
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyQueueItemsInserted$1 r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.C39541) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r2.label
                if (r0 != 0) goto L35
                p020ai.r.b(r3)
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r3 = r2.this$0
                com.apple.android.music.model.CollectionItemView[] r2 = r2.$insertedItems
                monitor-enter(r3)
                java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList     // Catch: java.lang.Throwable -> L2d
                java.util.Set r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.access$getListeners$p(r3)     // Catch: java.lang.Throwable -> L2d
                java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L2d
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L2d
                java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2d
            L1d:
                boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L2d
                if (r1 == 0) goto L2f
                java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L2d
                com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$Listener r1 = (com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener) r1     // Catch: java.lang.Throwable -> L2d
                r1.onRemoteQueueItemsInserted(r2)     // Catch: java.lang.Throwable -> L2d
                goto L1d
            L2d:
                r2 = move-exception
                goto L33
            L2f:
                monitor-exit(r3)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
            L33:
                monitor-exit(r3)
                throw r2
            L35:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                r2.<init>(r3)
                throw r2
        }
    }

    public CastRemoteQueueLoader(p082de.C4925d r3) {
            r2 = this;
            java.lang.String r0 = "mediaQueue"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.mediaQueue = r3
            java.lang.String r0 = "CastRemoteQueueLoader"
            r2.TAG = r0
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.IDLE
            r2.state = r1
            Nj.j0 r0 = Gj.r.h(r0)
            Uj.d r0 = Nj.H.a(r0)
            r2.scope = r0
            r0 = 15
            r2.PAGE_SIZE = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r2.loadInProgress = r0
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            java.util.Set r3 = r3.f56791n
            r3.add(r2)
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r2.listeners = r3
            return
    }

    public static final /* synthetic */ void access$appendPageToItems(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0) {
            r0.appendPageToItems()
            return
    }

    public static final /* synthetic */ com.apple.android.music.model.CollectionItemView access$getContainer$p(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0) {
            com.apple.android.music.model.CollectionItemView r0 = r0.container
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage access$getCurrentPage$p(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0) {
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r0 = r0.currentPage
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getDeviceSessionId$p(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0) {
            java.lang.String r0 = r0.deviceSessionId
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.model.CollectionItemView[] access$getItems$p(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0) {
            com.apple.android.music.model.CollectionItemView[] r0 = r0.items
            return r0
    }

    public static final /* synthetic */ java.util.Set access$getListeners$p(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0) {
            java.util.Set<com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$Listener> r0 = r0.listeners
            return r0
    }

    public static final /* synthetic */ Nj.G access$getScope$p(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0) {
            Nj.G r0 = r0.scope
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    public static final /* synthetic */ void access$loadNextPageIfNeeded(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0) {
            r0.loadNextPageIfNeeded()
            return
    }

    private final void adjustQueueToInsertedItems(int r3) {
            r2 = this;
            de.d r0 = r2.mediaQueue
            int[] r0 = r0.c()
            r2.mediaQueueIds = r0
            int r0 = r2.numOfItemsToBeLoaded
            int r0 = r0 + r3
            r2.numOfItemsToBeLoaded = r0
            com.apple.android.music.model.CollectionItemView[] r0 = r2.items
            if (r0 == 0) goto L13
            int r1 = r0.length
            goto L14
        L13:
            r1 = 0
        L14:
            int r1 = r1 + r3
            if (r0 == 0) goto L23
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            com.apple.android.music.model.CollectionItemView[] r3 = (com.apple.android.music.model.CollectionItemView[]) r3
            goto L24
        L23:
            r3 = 0
        L24:
            r2.items = r3
            return
    }

    private final void appendPageToItems() {
            r9 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r0 = r9.currentPage
            if (r0 == 0) goto L7
            r0.getStartIndex()
        L7:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r0 = r9.currentPage
            if (r0 == 0) goto Le
            r0.getSize()
        Le:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r0 = r9.currentPage
            if (r0 == 0) goto Lef
            org.json.JSONObject[] r0 = r0.getPageData()
            if (r0 == 0) goto Lef
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L1b:
            if (r2 >= r1) goto Lef
            r4 = r0[r2]
            int r5 = r3 + 1
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r6 = r9.currentPage
            r7 = 0
            if (r6 == 0) goto L2f
            int r6 = r6.getStartIndex()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L30
        L2f:
            r6 = r7
        L30:
            kotlin.jvm.internal.l.d(r6)
            int r6 = r6.intValue()
            int r6 = r6 + r3
            gk.r r3 = p474x9.a2.f83369a
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r3.getClass()
            com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource$Companion r8 = com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource.Companion
            bk.c r8 = r8.serializer()
            java.lang.Object r3 = r3.b(r8, r4)
            com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource r3 = (com.apple.android.music.player.mediarouter.cast.CastMediaQueueResource) r3
            java.util.Objects.toString(r3)
            int[] r4 = r9.mediaQueueIds
            if (r4 == 0) goto L56
            r4 = r4[r6]
        L56:
            if (r3 == 0) goto L61
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.getEntity()
            if (r4 == 0) goto L61
            r4.getId()
        L61:
            if (r3 == 0) goto L6c
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.getEntity()
            if (r4 == 0) goto L6c
            r4.getType()
        L6c:
            if (r3 == 0) goto L77
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.getEntity()
            if (r4 == 0) goto L77
            r4.getContinuousPlayback()
        L77:
            if (r3 == 0) goto L88
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.getEntity()
            if (r4 == 0) goto L88
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L88
            r4.getName()
        L88:
            com.apple.android.music.model.CollectionItemView r4 = r9.container
            r8 = 1
            if (r4 != 0) goto Lb1
            if (r3 == 0) goto L9a
            com.apple.android.music.player.mediarouter.cast.CastContainerResource r4 = r3.getContainerResource()
            if (r4 == 0) goto L9a
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.getEntity()
            goto L9b
        L9a:
            r4 = r7
        L9b:
            if (r4 == 0) goto Lb1
            com.apple.android.music.player.mediarouter.cast.CastContainerResource r4 = r3.getContainerResource()
            if (r4 == 0) goto Lae
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.getEntity()
            if (r4 == 0) goto Lae
            com.apple.android.music.model.CollectionItemView r4 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r4, r7, r8, r7)
            goto Laf
        Lae:
            r4 = r7
        Laf:
            r9.container = r4
        Lb1:
            java.lang.String r4 = r9.deviceSessionId
            if (r4 == 0) goto Lbb
            int r4 = r4.length()
            if (r4 != 0) goto Lc5
        Lbb:
            if (r3 == 0) goto Lc2
            java.lang.String r4 = r3.getDeviceId()
            goto Lc3
        Lc2:
            r4 = r7
        Lc3:
            r9.deviceSessionId = r4
        Lc5:
            if (r3 == 0) goto Lcc
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.getEntity()
            goto Lcd
        Lcc:
            r4 = r7
        Lcd:
            if (r4 == 0) goto Le0
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getEntity()
            if (r3 == 0) goto Lea
            com.apple.android.music.model.CollectionItemView[] r4 = r9.items
            if (r4 == 0) goto Lea
            com.apple.android.music.model.CollectionItemView r3 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r3, r7, r8, r7)
            r4[r6] = r3
            goto Lea
        Le0:
            int[] r3 = r9.mediaQueueIds
            if (r3 == 0) goto Le6
            r3 = r3[r6]
        Le6:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r3 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.ABORT_LOAD
            r9.state = r3
        Lea:
            int r2 = r2 + 1
            r3 = r5
            goto L1b
        Lef:
            return
    }

    private final boolean canLoadMorePages() {
            r7 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r0 = r7.currentPage
            r1 = 0
            if (r0 == 0) goto La
            boolean r0 = r0.isPageComplete()
            goto Lb
        La:
            r0 = r1
        Lb:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r2 = r7.currentPage
            if (r2 == 0) goto L14
            int r2 = r2.getStartIndex()
            goto L15
        L14:
            r2 = -1
        L15:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r3 = r7.currentPage
            if (r3 == 0) goto L1e
            int r3 = r3.getSize()
            goto L1f
        L1e:
            r3 = r1
        L1f:
            int r2 = r2 + r3
            int r3 = r7.numOfItemsToBeLoaded
            r4 = 1
            if (r2 >= r3) goto L27
            r2 = r4
            goto L28
        L27:
            r2 = r1
        L28:
            int r3 = r7.getRemoteQueueItemCount()
            int r5 = r7.numOfItemsToBeLoaded
            if (r5 >= r3) goto L32
            r6 = r4
            goto L33
        L32:
            r6 = r1
        L33:
            if (r6 == 0) goto L3c
            int r3 = r3 - r5
            if (r3 >= 0) goto L39
            r3 = r1
        L39:
            r7.adjustQueueToInsertedItems(r3)
        L3c:
            if (r0 == 0) goto L43
            if (r2 != 0) goto L42
            if (r6 == 0) goto L43
        L42:
            return r4
        L43:
            return r1
    }

    private final int getRemoteQueueItemCount() {
            r1 = this;
            de.d r0 = r1.mediaQueue
            r0.b()
            de.d r1 = r1.mediaQueue
            int r1 = r1.b()
            return r1
    }

    private final void handleCurrentPageLoadResult() {
            r2 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r0 = r2.currentPage
            if (r0 == 0) goto L7
            r0.isPageComplete()
        L7:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r0 = r2.currentPage
            if (r0 == 0) goto L18
            boolean r0 = r0.isPageComplete()
            r1 = 1
            if (r0 != r1) goto L18
            r2.appendPageToItems()
            r2.loadNextPageIfNeeded()
        L18:
            return
    }

    private final Nj.InterfaceC1721r0 handlePageChanges() {
            r3 = this;
            Nj.G r0 = r3.scope
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$handlePageChanges$1
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.J0 r3 = Nj.C1699g.c(r0, r2, r2, r1, r3)
            return r3
    }

    private final boolean isMediaQueueReady() {
            r0 = this;
            int r0 = r0.getRemoteQueueItemCount()
            if (r0 <= 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    private final void loadInitialPage(int r9) {
            r8 = this;
            int r0 = r8.getRemoteQueueItemCount()
            int r0 = r0 - r9
            int r1 = r8.PAGE_SIZE
            int r1 = r1 + r9
            int r1 = java.lang.Math.min(r0, r1)
            int r1 = r1 + r9
            if (r1 >= 0) goto L12
            r8.notifyMediaQueueLoadFailed()
        L12:
            int r4 = r1 - r9
            if (r4 >= 0) goto L19
            r8.notifyMediaQueueLoadFailed()
        L19:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r2 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage
            r7 = 0
            r5 = 0
            r6 = 4
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            r8.currentPage = r2
            de.d r9 = r8.mediaQueue
            int[] r9 = r9.c()
            r8.mediaQueueIds = r9
            r8.numOfItemsToBeLoaded = r0
            if (r0 >= 0) goto L33
            r8.notifyMediaQueueLoadFailed()
        L33:
            int r9 = r8.numOfItemsToBeLoaded
            com.apple.android.music.model.CollectionItemView[] r9 = new com.apple.android.music.model.CollectionItemView[r9]
            r8.items = r9
            r9 = 0
            r0 = r9
            r9 = r3
        L3c:
            if (r9 >= r1) goto L73
            de.d r2 = r8.mediaQueue
            be.n r2 = r2.a(r9)
            if (r2 != 0) goto L4c
            int[] r3 = r8.mediaQueueIds
            if (r3 == 0) goto L4c
            r3 = r3[r9]
        L4c:
            r3 = 0
            if (r2 == 0) goto L52
            com.google.android.gms.cast.MediaInfo r2 = r2.f36041a
            goto L53
        L52:
            r2 = r3
        L53:
            if (r2 != 0) goto L5b
            int[] r4 = r8.mediaQueueIds
            if (r4 == 0) goto L5b
            r4 = r4[r9]
        L5b:
            if (r2 == 0) goto L5f
            org.json.JSONObject r3 = r2.f52771T
        L5f:
            if (r3 == 0) goto L6b
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r2 = r8.currentPage
            if (r2 == 0) goto L68
            r2.addJSONAtIndex(r9, r3)
        L68:
            int r0 = r0 + 1
            goto L70
        L6b:
            de.d r2 = r8.mediaQueue
            r2.d(r9)
        L70:
            int r9 = r9 + 1
            goto L3c
        L73:
            int r9 = r8.numOfItemsLoaded
            int r9 = r9 + r0
            r8.numOfItemsLoaded = r9
            return
    }

    public static /* synthetic */ void loadInitialPage$default(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.loadInitialPage(r1)
            return
    }

    private final void loadNextPage(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason r5) {
            r4 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r0 = r4.currentPage
            if (r0 == 0) goto L73
            int r0 = r0.getStartIndex()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = r0.intValue()
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r1 = r4.currentPage
            if (r1 == 0) goto L1d
            int r1 = r1.getSize()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L1e
        L1d:
            r1 = 0
        L1e:
            kotlin.jvm.internal.l.d(r1)
            int r1 = r1.intValue()
            int r1 = r1 + r0
            int r0 = r4.numOfItemsToBeLoaded
            int r0 = r0 - r1
            int r2 = r4.PAGE_SIZE
            int r0 = java.lang.Math.min(r0, r2)
            int r0 = r0 + r1
            int r2 = r0 - r1
            de.d r3 = r4.mediaQueue
            r3.b()
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r3 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage
            r3.<init>(r1, r2, r5)
            r4.currentPage = r3
            r5 = 0
        L3f:
            if (r1 >= r0) goto L6e
            de.d r2 = r4.mediaQueue
            be.n r2 = r2.a(r1)
            if (r2 == 0) goto L6b
            com.google.android.gms.cast.MediaInfo r2 = r2.f36041a
            if (r2 == 0) goto L6b
            org.json.JSONObject r2 = r2.f52771T
            if (r2 == 0) goto L55
            r3 = 2
            r2.toString(r3)
        L55:
            if (r2 == 0) goto L66
            de.d r3 = r4.mediaQueue
            r3.d(r1)
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r3 = r4.currentPage
            if (r3 == 0) goto L63
            r3.addJSONAtIndex(r1, r2)
        L63:
            int r5 = r5 + 1
            goto L6b
        L66:
            de.d r2 = r4.mediaQueue
            r2.d(r1)
        L6b:
            int r1 = r1 + 1
            goto L3f
        L6e:
            int r0 = r4.numOfItemsLoaded
            int r0 = r0 + r5
            r4.numOfItemsLoaded = r0
        L73:
            return
    }

    public static /* synthetic */ void loadNextPage$default(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0, com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason.RemoteQueueLoad
        L6:
            r0.loadNextPage(r1)
            return
    }

    private final void loadNextPageIfNeeded() {
            r3 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = r3.state
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.ABORT_LOAD
            if (r0 != r1) goto L9
            r3.resetInternalState()
        L9:
            boolean r0 = r3.canLoadMorePages()
            r1 = 0
            if (r0 == 0) goto L19
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOADING_SUBSEQUENT_PAGES
            r3.state = r0
            r0 = 1
            loadNextPage$default(r3, r1, r0, r1)
            goto L43
        L19:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOAD_COMPLETE
            r3.state = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.loadInProgress
            r2 = 0
            r0.set(r2)
            int r0 = r3.numOfItemsLoaded
            int r2 = r3.numOfItemsToBeLoaded
            if (r0 != r2) goto L43
            int[] r2 = r3.mediaQueueIds
            if (r2 == 0) goto L43
            int r2 = r2.length
            if (r0 != r2) goto L43
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r0 = r3.currentPage
            if (r0 == 0) goto L38
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason r1 = r0.getType()
        L38:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason.RemoteQueueLoad
            if (r1 != r0) goto L40
            r3.notifyMediaQueueLoadCompleted()
            goto L43
        L40:
            r3.notifyQueueItemsInserted()
        L43:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r3 = r3.state
            java.util.Objects.toString(r3)
            return
    }

    private final void loadResourcesFromIndexes(int[] r9) {
            r8 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r0 = r8.currentPage
            if (r0 == 0) goto L6b
            int r0 = r0.getSize()
            r1 = 0
            if (r9 == 0) goto L66
            int r2 = r9.length
            r3 = r1
        Ld:
            if (r1 >= r2) goto L65
            r4 = r9[r1]
            de.d r5 = r8.mediaQueue
            be.n r5 = r5.a(r4)
            if (r5 == 0) goto L62
            com.google.android.gms.cast.MediaInfo r5 = r5.f36041a
            if (r5 == 0) goto L62
            org.json.JSONObject r5 = r5.f52771T
            if (r5 == 0) goto L25
            r6 = 2
            r5.toString(r6)
        L25:
            if (r5 == 0) goto L5d
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r6 = r8.currentPage
            if (r6 == 0) goto L34
            int r6 = r6.getStartIndex()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L35
        L34:
            r6 = 0
        L35:
            kotlin.jvm.internal.l.d(r6)
            int r6 = r6.intValue()
            int r6 = r4 - r6
            if (r6 < 0) goto L54
            if (r6 >= r0) goto L54
            de.d r7 = r8.mediaQueue
            int[] r7 = r7.c()
            r4 = r7[r4]
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r4 = r8.currentPage
            if (r4 == 0) goto L51
            r4.addJSONAtIndex(r6, r5)
        L51:
            int r3 = r3 + 1
            goto L62
        L54:
            de.d r5 = r8.mediaQueue
            int[] r5 = r5.c()
            r4 = r5[r4]
            goto L62
        L5d:
            de.d r5 = r8.mediaQueue
            r5.d(r4)
        L62:
            int r1 = r1 + 1
            goto Ld
        L65:
            r1 = r3
        L66:
            int r9 = r8.numOfItemsLoaded
            int r9 = r9 + r1
            r8.numOfItemsLoaded = r9
        L6b:
            return
    }

    private final void notifyContinuousPlaybackChanged(boolean r4) {
            r3 = this;
            Nj.G r0 = r3.scope
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyContinuousPlaybackChanged$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyContinuousPlaybackChanged$1
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    private final void notifyMediaQueueContainsAutoplay() {
            r3 = this;
            Nj.G r0 = r3.scope
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueContainsAutoplay$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueContainsAutoplay$1
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    private final void notifyMediaQueueLoadCompleted() {
            r3 = this;
            Nj.G r0 = r3.scope
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadCompleted$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadCompleted$1
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    private final void notifyMediaQueueLoadFailed() {
            r3 = this;
            r3.reset()
            Nj.G r0 = r3.scope
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadFailed$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueLoadFailed$1
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    private final void notifyMediaQueueWasCleared() {
            r3 = this;
            Nj.G r0 = r3.scope
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueWasCleared$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyMediaQueueWasCleared$1
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    private final void notifyQueueItemsInserted() {
            r7 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r0 = r7.currentPage
            r1 = -1
            if (r0 == 0) goto La
            int r0 = r0.getStartIndex()
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 >= 0) goto L11
            r7.notifyMediaQueueLoadFailed()
            return
        L11:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r2 = r7.currentPage
            if (r2 == 0) goto L19
            int r1 = r2.getSize()
        L19:
            int r1 = r1 + r0
            if (r1 >= r0) goto L20
            r7.notifyMediaQueueLoadFailed()
            return
        L20:
            com.apple.android.music.model.CollectionItemView[] r2 = r7.items
            r3 = 0
            if (r2 == 0) goto L2c
            java.lang.Object[] r0 = p242la.C5335f0.n(r2, r0, r1)
            com.apple.android.music.model.CollectionItemView[] r0 = (com.apple.android.music.model.CollectionItemView[]) r0
            goto L2d
        L2c:
            r0 = r3
        L2d:
            if (r0 == 0) goto L4c
            int r1 = r0.length
            r2 = 0
            r4 = r2
        L32:
            if (r4 >= r1) goto L47
            r5 = r0[r4]
            boolean r6 = r5 instanceof com.apple.android.music.model.PlaybackItem
            if (r6 == 0) goto L44
            com.apple.android.music.model.PlaybackItem r5 = (com.apple.android.music.model.PlaybackItem) r5
            boolean r5 = r5.isContinuousPlayback()
            if (r5 == 0) goto L44
            r2 = 1
            goto L47
        L44:
            int r4 = r4 + 1
            goto L32
        L47:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            goto L4d
        L4c:
            r1 = r3
        L4d:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L58
            r7.notifyMediaQueueContainsAutoplay()
        L58:
            Nj.G r1 = r7.scope
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyQueueItemsInserted$1 r2 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$notifyQueueItemsInserted$1
            r2.<init>(r7, r0, r3)
            r7 = 3
            Nj.C1699g.c(r1, r3, r3, r2, r7)
            return
    }

    private final void removeResourcesAtIndexes(int[] r8) {
            r7 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r0 = r7.currentPage
            if (r0 != 0) goto L5
            return
        L5:
            if (r8 != 0) goto L8
            return
        L8:
            int[] r0 = r7.mediaQueueIds
            if (r0 != 0) goto Ld
            return
        Ld:
            int r2 = r7.getRemoteQueueItemCount()
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage
            r5 = 4
            r6 = 0
            r3 = 0
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            r7.currentPage = r1
            int r0 = r8.length
            r1 = 0
            r2 = r1
        L1f:
            r3 = 0
            if (r1 >= r0) goto L3b
            r4 = r8[r1]
            int[] r5 = r7.mediaQueueIds
            if (r5 == 0) goto L2d
            int r3 = r5.length
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L2d:
            kotlin.jvm.internal.l.d(r3)
            int r3 = r3.intValue()
            if (r4 >= r3) goto L38
            int r2 = r2 + 1
        L38:
            int r1 = r1 + 1
            goto L1f
        L3b:
            int[] r8 = r7.mediaQueueIds
            if (r8 == 0) goto L44
            int r8 = r8.length
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
        L44:
            kotlin.jvm.internal.l.d(r3)
            de.d r8 = r7.mediaQueue
            int[] r8 = r8.c()
            r7.mediaQueueIds = r8
            int r8 = r7.numOfItemsToBeLoaded
            int r8 = r8 - r2
            r7.numOfItemsToBeLoaded = r8
            int r0 = r7.numOfItemsLoaded
            int r0 = r0 - r2
            r7.numOfItemsLoaded = r0
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = r7.state
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOADING_SUBSEQUENT_PAGES
            if (r0 != r1) goto L65
            r7.numOfItemsLoaded = r8
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r8 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOAD_COMPLETE
            r7.state = r8
        L65:
            return
    }

    private final void resetInternalState() {
            r2 = this;
            r0 = 0
            r2.container = r0
            r1 = 0
            r2.numOfItemsLoaded = r1
            r2.numOfItemsToBeLoaded = r1
            r2.currentPage = r0
            r2.mediaQueueIds = r0
            r2.items = r0
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.IDLE
            r2.state = r1
            r2.deviceSessionId = r0
            return
    }

    public final void addListener(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            monitor-enter(r1)
            java.util.Set<com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$Listener> r0 = r1.listeners     // Catch: java.lang.Throwable -> Ld
            r0.add(r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return
        Ld:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
    }

    public final com.apple.android.music.model.CollectionItemView container() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.container
            return r0
    }

    public final boolean isLoadingInProgress() {
            r0 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.loadInProgress
            boolean r0 = r0.get()
            return r0
    }

    @Override // p082de.C4925d.a
    public void itemsInsertedInRange(int r3, int r4) {
            r2 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = r2.state
            java.util.Objects.toString(r0)
            int r0 = r3 + r4
        L7:
            if (r3 >= r0) goto L11
            de.d r1 = r2.mediaQueue
            r1.d(r3)
            int r3 = r3 + 1
            goto L7
        L11:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r3 = r2.state
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOAD_COMPLETE
            if (r3 == r0) goto L1d
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.IDLE
            if (r3 != r0) goto L1c
            goto L1d
        L1c:
            return
        L1d:
            r2.adjustQueueToInsertedItems(r4)
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage$Reason r3 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.CastRemoteItemPage.Reason.ItemsInserted
            r2.loadNextPage(r3)
            r2.handleCurrentPageLoadResult()
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r3 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOADING_SUBSEQUENT_PAGES
            r2.state = r3
            return
    }

    @Override // p082de.C4925d.a
    public void itemsReloaded() {
            r3 = this;
            de.d r0 = r3.mediaQueue
            r0.b()
            de.d r0 = r3.mediaQueue
            r0.c()
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = r3.state
            java.util.Objects.toString(r0)
            de.d r0 = r3.mediaQueue
            int r0 = r0.b()
            if (r0 == 0) goto L35
            de.d r0 = r3.mediaQueue
            int[] r0 = r0.c()
            int r0 = r0.length
            if (r0 != 0) goto L21
            goto L35
        L21:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = r3.state
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.IDLE
            if (r0 != r1) goto L34
            r0 = 1
            r1 = 0
            r2 = 0
            loadInitialPage$default(r3, r2, r0, r1)
            r3.handleCurrentPageLoadResult()
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOADING_INITIAL_PAGE
            r3.state = r0
        L34:
            return
        L35:
            r3.resetInternalState()
            r3.notifyMediaQueueWasCleared()
            return
    }

    @Override // p082de.C4925d.a
    public void itemsRemovedAtIndexes(int[] r4) {
            r3 = this;
            java.lang.String r0 = "indexes"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = r3.state
            java.util.Objects.toString(r0)
            int r0 = r4.length
            r1 = 0
        Lc:
            if (r1 >= r0) goto L13
            r2 = r4[r1]
            int r1 = r1 + 1
            goto Lc
        L13:
            r3.removeResourcesAtIndexes(r4)
            return
    }

    @Override // p082de.C4925d.a
    public void itemsUpdatedAtIndexes(int[] r3) {
            r2 = this;
            java.lang.String r0 = "indexes"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = r2.state
            java.util.Objects.toString(r0)
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = r2.state
            int[] r1 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L27
            r1 = 2
            if (r0 == r1) goto L27
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r2 = r2.state
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "MQCBK itemsUpdatedAtIndexes() state is not loading. state: "
            r3.<init>(r0)
            r3.append(r2)
            return
        L27:
            r2.loadResourcesFromIndexes(r3)
            r2.handlePageChanges()
            return
    }

    public final com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State loadState() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = r0.state
            return r0
    }

    @Override // p082de.C4925d.a
    public void mediaQueueChanged() {
            r1 = this;
            de.d r0 = r1.mediaQueue
            r0.b()
            de.d r0 = r1.mediaQueue
            r0.c()
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r1 = r1.state
            java.util.Objects.toString(r1)
            return
    }

    @Override // p082de.C4925d.a
    public void mediaQueueWillChange() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = r0.state
            java.util.Objects.toString(r0)
            return
    }

    public final void onContinuousPlaybackChanged(boolean r1) {
            r0 = this;
            r0.notifyContinuousPlaybackChanged(r1)
            return
    }

    public final com.apple.android.music.model.CollectionItemView[] queueItems() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView[] r0 = r0.items
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.model.CollectionItemView[] r0 = (com.apple.android.music.model.CollectionItemView[]) r0
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final void removeListener(com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            monitor-enter(r1)
            java.util.Set<com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$Listener> r0 = r1.listeners     // Catch: java.lang.Throwable -> Ld
            r0.remove(r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return
        Ld:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
    }

    public final void reset() {
            r0 = this;
            r0.stopLoading()
            r0.resetInternalState()
            return
    }

    public final void startLoading() {
            r3 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.loadInProgress
            boolean r0 = r0.get()
            if (r0 != 0) goto L2e
            de.d r0 = r3.mediaQueue
            r0.b()
            de.d r0 = r3.mediaQueue
            int r0 = r0.b()
            int r1 = r3.PAGE_SIZE
            int r0 = r0 / r1
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.loadInProgress
            r1 = 1
            r0.set(r1)
            boolean r0 = r3.isMediaQueueReady()
            if (r0 == 0) goto L2e
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$State r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.State.LOADING_INITIAL_PAGE
            r3.state = r0
            r0 = 0
            r2 = 0
            loadInitialPage$default(r3, r0, r1, r2)
            r3.handleCurrentPageLoadResult()
        L2e:
            return
    }

    public final void stopLoading() {
            r1 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.loadInProgress
            boolean r0 = r0.get()
            if (r0 == 0) goto L13
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader$CastRemoteItemPage r0 = r1.currentPage
            java.util.Objects.toString(r0)
            Nj.G r1 = r1.scope
            r0 = 0
            Nj.H.d(r1, r0)
        L13:
            return
    }
}
