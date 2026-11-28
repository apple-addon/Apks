package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002.-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ%\u0010!\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0019¢\u0006\u0004\b!\u0010\"J%\u0010%\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b¢\u0006\u0004\b%\u0010&J1\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\b¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,¨\u0006/"}, d2 = {"Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;", "", "", "androidID", "<init>", "(Ljava/lang/String;)V", "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "playbackQueueManager", "", "queueSize", "queueStartIndex", "", "Lbe/n;", "createItems", "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)Ljava/util/List;", "T", "Lorg/json/JSONObject;", "customData", "key", "value", "", "addCustomData", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "item", "", "isVideo", "(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z", "isLive", "", "startPlaybackPosition", "playWhenReady", "Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;", "createMediaQueueItems", "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;", "index", "count", "createMediaQueueItemsFromIndex", "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;", "Lcom/apple/android/music/playback/reporting/PlayActivityEvent;", "playActivityEvent", "Lcom/google/android/gms/cast/MediaInfo;", "getItemMediaInfo", "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/reporting/PlayActivityEvent;I)Lcom/google/android/gms/cast/MediaInfo;", "Ljava/lang/String;", "Companion", "MediaQueueItems", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaQueueItemsFactory {
    public static final int $stable = 0;
    private static final java.lang.String ANDROID_ID = "ANDROID_ID";
    private static final java.lang.String AUDIO_MP4 = "audio/mp4";
    private static final java.lang.String BASE_TYPE_AUDIO = "audio";
    private static final java.lang.String BASE_TYPE_VIDEO = "video";
    private static final java.lang.String CLOUD_ALBUM_ID_KEY = "cloud-album-id";
    private static final java.lang.String CONTAINER_FEATURE_NAME_KEY = "containerFeatureName";
    private static final java.lang.String CONTAINER_PLAYLIST_VERSION_HASH_KEY = "containerPlaylistVersionHash";
    public static final com.apple.android.music.playback.queue.MediaQueueItemsFactory.Companion Companion = null;
    private static final java.lang.String ITEM_DATA_CLOUD_ID_KEY = "cloud-id";
    private static final java.lang.String ITEM_DATA_CONTAINER_ID_KEY = "containerId";
    private static final java.lang.String ITEM_DATA_CONTAINER_TYPE_KEY = "containerType";
    private static final java.lang.String ITEM_DATA_ID_KEY = "itemId";
    private static final java.lang.String ITEM_DATA_IS_EXPLICIT_KEY = "isExplicit";
    private static final java.lang.String ITEM_DATA_IS_PLAYABLE = "isPlayable";
    private static final java.lang.String ITEM_DATA_STORE_ID_KEY = "purchased-adam-id";
    private static final java.lang.String ITEM_DATA_SUBSCRIPTION_ID_KEY = "subscription-adam-id";
    private static final java.lang.String ITEM_DATA_TYPE_KEY = "itemType";
    private static final java.lang.String LOCAL_QUEUE_ITEM_ID = "localQueueItemId";
    private static final java.lang.String LOCAL_QUEUE_ITEM_INDEX = "localQueueItemIndex";
    private static final java.lang.String LOCAL_QUEUE_UUID = "localQueueUUID";
    private static final int MAX_NUM_OF_ITEMS = 100;
    private static final int MAX_PREVIOUS_ITEMS = 10;
    private static final java.lang.String RADIO_STATION_HASH_KEY = "station-hash";
    private static final java.lang.String RADIO_STATION_ID_KEY = "radio-station-id";
    private static final java.lang.String RECOMMENDATION_ID_KEY = "reco-data";
    private static final java.lang.String TAG = "CastQueueItemsFactory";
    private static final java.lang.String VIDEO_MP4 = "video/mp4";
    private final java.lang.String androidID;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$Companion;", "", "<init>", "()V", "TAG", "", "ITEM_DATA_ID_KEY", "ITEM_DATA_STORE_ID_KEY", "ITEM_DATA_SUBSCRIPTION_ID_KEY", "CLOUD_ALBUM_ID_KEY", "ITEM_DATA_CLOUD_ID_KEY", "ITEM_DATA_TYPE_KEY", "ITEM_DATA_CONTAINER_ID_KEY", "ITEM_DATA_CONTAINER_TYPE_KEY", "ITEM_DATA_IS_EXPLICIT_KEY", "ITEM_DATA_IS_PLAYABLE", "CONTAINER_FEATURE_NAME_KEY", "CONTAINER_PLAYLIST_VERSION_HASH_KEY", "RECOMMENDATION_ID_KEY", "LOCAL_QUEUE_UUID", "LOCAL_QUEUE_ITEM_INDEX", "LOCAL_QUEUE_ITEM_ID", "RADIO_STATION_ID_KEY", "RADIO_STATION_HASH_KEY", "BASE_TYPE_AUDIO", "BASE_TYPE_VIDEO", "AUDIO_MP4", "VIDEO_MP4", "ANDROID_ID", "MAX_NUM_OF_ITEMS", "", "MAX_PREVIOUS_ITEMS", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÂ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJL\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\u0017J\u001a\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0015R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010'R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\u0019R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010\u001b¨\u0006."}, d2 = {"Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;", "", "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "playbackQueueManager", "", "Lbe/n;", "items", "", "startQueueIndex", "", "startPlaybackPosition", "", "playWhenReady", "<init>", "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZ)V", "component2", "()Ljava/util/List;", "", "getItems", "()[Lbe/n;", "component1", "()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "component3", "()I", "component4", "()J", "component5", "()Z", "copy", "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "getPlaybackQueueManager", "Ljava/util/List;", "I", "getStartQueueIndex", "J", "getStartPlaybackPosition", "Z", "getPlayWhenReady", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MediaQueueItems {
        public static final int $stable = 8;
        private final java.util.List<p038be.C3125n> items;
        private final boolean playWhenReady;
        private final com.apple.android.music.playback.queue.PlaybackQueueManager playbackQueueManager;
        private final long startPlaybackPosition;
        private final int startQueueIndex;

        public MediaQueueItems() {
                r9 = this;
                r7 = 31
                r8 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r6 = 0
                r0 = r9
                r0.<init>(r1, r2, r3, r4, r6, r7, r8)
                return
        }

        public MediaQueueItems(com.apple.android.music.playback.queue.PlaybackQueueManager r1, java.util.List<? extends p038be.C3125n> r2, int r3, long r4, boolean r6) {
                r0 = this;
                r0.<init>()
                r0.playbackQueueManager = r1
                r0.items = r2
                r0.startQueueIndex = r3
                r0.startPlaybackPosition = r4
                r0.playWhenReady = r6
                return
        }

        public /* synthetic */ MediaQueueItems(com.apple.android.music.playback.queue.PlaybackQueueManager r2, java.util.List r3, int r4, long r5, boolean r7, int r8, kotlin.jvm.internal.C5263g r9) {
                r1 = this;
                r9 = r8 & 1
                r0 = 0
                if (r9 == 0) goto L6
                r2 = r0
            L6:
                r9 = r8 & 2
                if (r9 == 0) goto Lb
                r3 = r0
            Lb:
                r9 = r8 & 4
                r0 = 0
                if (r9 == 0) goto L11
                r4 = r0
            L11:
                r9 = r8 & 8
                if (r9 == 0) goto L17
                r5 = 0
            L17:
                r8 = r8 & 16
                if (r8 == 0) goto L1c
                r7 = r0
            L1c:
                r1.<init>(r2, r3, r4, r5, r7)
                return
        }

        private final java.util.List<p038be.C3125n> component2() {
                r0 = this;
                java.util.List<be.n> r0 = r0.items
                return r0
        }

        public static /* synthetic */ com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems copy$default(com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems r0, com.apple.android.music.playback.queue.PlaybackQueueManager r1, java.util.List r2, int r3, long r4, boolean r6, int r7, java.lang.Object r8) {
                r8 = r7 & 1
                if (r8 == 0) goto L6
                com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r0.playbackQueueManager
            L6:
                r8 = r7 & 2
                if (r8 == 0) goto Lc
                java.util.List<be.n> r2 = r0.items
            Lc:
                r8 = r7 & 4
                if (r8 == 0) goto L12
                int r3 = r0.startQueueIndex
            L12:
                r8 = r7 & 8
                if (r8 == 0) goto L18
                long r4 = r0.startPlaybackPosition
            L18:
                r7 = r7 & 16
                if (r7 == 0) goto L1e
                boolean r6 = r0.playWhenReady
            L1e:
                r8 = r6
                r6 = r4
                r4 = r2
                r5 = r3
                r2 = r0
                r3 = r1
                com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r0 = r2.copy(r3, r4, r5, r6, r8)
                return r0
        }

        public final com.apple.android.music.playback.queue.PlaybackQueueManager component1() {
                r0 = this;
                com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
                return r0
        }

        public final int component3() {
                r0 = this;
                int r0 = r0.startQueueIndex
                return r0
        }

        public final long component4() {
                r2 = this;
                long r0 = r2.startPlaybackPosition
                return r0
        }

        public final boolean component5() {
                r0 = this;
                boolean r0 = r0.playWhenReady
                return r0
        }

        public final com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems copy(com.apple.android.music.playback.queue.PlaybackQueueManager r1, java.util.List<? extends p038be.C3125n> r2, int r3, long r4, boolean r6) {
                r0 = this;
                com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r0 = new com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems
                r0.<init>(r1, r2, r3, r4, r6)
                return r0
        }

        public boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r8 = (com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems) r8
                com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r7.playbackQueueManager
                com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r8.playbackQueueManager
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.util.List<be.n> r1 = r7.items
                java.util.List<be.n> r3 = r8.items
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                int r1 = r7.startQueueIndex
                int r3 = r8.startQueueIndex
                if (r1 == r3) goto L29
                return r2
            L29:
                long r3 = r7.startPlaybackPosition
                long r5 = r8.startPlaybackPosition
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L32
                return r2
            L32:
                boolean r7 = r7.playWhenReady
                boolean r8 = r8.playWhenReady
                if (r7 == r8) goto L39
                return r2
            L39:
                return r0
        }

        public final p038be.C3125n[] getItems() {
                r1 = this;
                java.util.List<be.n> r1 = r1.items
                if (r1 == 0) goto L10
                java.util.Collection r1 = (java.util.Collection) r1
                r0 = 0
                be.n[] r0 = new p038be.C3125n[r0]
                java.lang.Object[] r1 = r1.toArray(r0)
                be.n[] r1 = (p038be.C3125n[]) r1
                return r1
            L10:
                r1 = 0
                return r1
        }

        public final boolean getPlayWhenReady() {
                r0 = this;
                boolean r0 = r0.playWhenReady
                return r0
        }

        public final com.apple.android.music.playback.queue.PlaybackQueueManager getPlaybackQueueManager() {
                r0 = this;
                com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
                return r0
        }

        public final long getStartPlaybackPosition() {
                r2 = this;
                long r0 = r2.startPlaybackPosition
                return r0
        }

        public final int getStartQueueIndex() {
                r0 = this;
                int r0 = r0.startQueueIndex
                return r0
        }

        public int hashCode() {
                r5 = this;
                com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r5.playbackQueueManager
                r1 = 0
                if (r0 != 0) goto L7
                r0 = r1
                goto Lb
            L7:
                int r0 = r0.hashCode()
            Lb:
                r2 = 31
                int r0 = r0 * r2
                java.util.List<be.n> r3 = r5.items
                if (r3 != 0) goto L13
                goto L17
            L13:
                int r1 = r3.hashCode()
            L17:
                int r0 = r0 + r1
                int r0 = r0 * r2
                int r1 = r5.startQueueIndex
                int r0 = I.W.a(r1, r0, r2)
                long r3 = r5.startPlaybackPosition
                int r0 = F9.h.b(r0, r2, r3)
                boolean r5 = r5.playWhenReady
                int r5 = java.lang.Boolean.hashCode(r5)
                int r5 = r5 + r0
                return r5
        }

        public java.lang.String toString() {
                r7 = this;
                com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r7.playbackQueueManager
                java.util.List<be.n> r1 = r7.items
                int r2 = r7.startQueueIndex
                long r3 = r7.startPlaybackPosition
                boolean r7 = r7.playWhenReady
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "MediaQueueItems(playbackQueueManager="
                r5.<init>(r6)
                r5.append(r0)
                java.lang.String r0 = ", items="
                r5.append(r0)
                r5.append(r1)
                java.lang.String r0 = ", startQueueIndex="
                r5.append(r0)
                r5.append(r2)
                java.lang.String r0 = ", startPlaybackPosition="
                r5.append(r0)
                r5.append(r3)
                java.lang.String r0 = ", playWhenReady="
                r5.append(r0)
                r5.append(r7)
                java.lang.String r7 = ")"
                r5.append(r7)
                java.lang.String r7 = r5.toString()
                return r7
        }
    }

    static {
            com.apple.android.music.playback.queue.MediaQueueItemsFactory$Companion r0 = new com.apple.android.music.playback.queue.MediaQueueItemsFactory$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.queue.MediaQueueItemsFactory.Companion = r0
            return
    }

    public MediaQueueItemsFactory(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "androidID"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.androidID = r2
            return
    }

    private final <T> void addCustomData(org.json.JSONObject r1, java.lang.String r2, T r3) {
            r0 = this;
            r1.put(r2, r3)     // Catch: org.json.JSONException -> L4
            return
        L4:
            r0 = move-exception
            r0.getMessage()
            return
    }

    private final java.util.List<p038be.C3125n> createItems(com.apple.android.music.playback.queue.PlaybackQueueManager r10, int r11, int r12) {
            r9 = this;
            r0 = 0
            if (r11 > 0) goto L4
            return r0
        L4:
            int r1 = r10.getItemCount()
            if (r12 < r1) goto Le
            r10.getItemCount()
            return r0
        Le:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.UUID r1 = r10.getQueueUUID()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r2 = 0
        L1c:
            if (r2 >= r11) goto L95
            int r3 = r2 + r12
            com.apple.android.music.playback.model.PlayerQueueItem r4 = r10.getItemAtIndex(r3)
            if (r4 == 0) goto L92
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r5 = new com.apple.android.music.playback.reporting.PlayActivityEventBuilder
            r5.<init>()
            r6 = 1
            r5.eventType(r6)
            r10.populatePlayActivityEventForIndex(r5, r2)
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r4.getItem()
            com.apple.android.music.playback.reporting.PlayActivityEvent r5 = r5.build()
            java.lang.String r7 = "build(...)"
            kotlin.jvm.internal.l.f(r5, r7)
            com.google.android.gms.cast.MediaInfo r5 = r9.getItemMediaInfo(r10, r6, r5, r3)
            long r6 = r4.getPlaybackQueueId()
            r8 = 16
            Gj.C1149a.h(r8)
            java.lang.String r6 = java.lang.Long.toString(r6, r8)
            java.lang.String r7 = "toString(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            if (r5 == 0) goto L92
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r7 = "localQueueItemIndex"
            r9.addCustomData(r6, r7, r3)
            long r3 = r4.getPlaybackQueueId()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "localQueueItemId"
            r9.addCustomData(r6, r4, r3)
            java.lang.String r3 = "localQueueUUID"
            r9.addCustomData(r6, r3, r1)
            java.lang.String r3 = "ANDROID_ID"
            java.lang.String r4 = r9.androidID
            r9.addCustomData(r6, r3, r4)
            be.n$a r3 = new be.n$a
            r3.<init>(r5)
            be.n r4 = r3.f36051a
            be.n$b r4 = r4.f36050k
            be.n r4 = r4.f36052a
            r4.f36049j = r6
            be.n r3 = r3.a()
            r0.add(r3)
        L92:
            int r2 = r2 + 1
            goto L1c
        L95:
            return r0
    }

    private final boolean isLive(com.apple.android.music.playback.model.PlayerMediaItem r1) {
            r0 = this;
            boolean r0 = r1.isLiveRadio()
            return r0
    }

    private final boolean isVideo(com.apple.android.music.playback.model.PlayerMediaItem r1) {
            r0 = this;
            int r0 = r1.getType()
            r1 = 3
            if (r0 == r1) goto L16
            r1 = 2
            if (r0 == r1) goto L16
            r1 = 7
            if (r0 == r1) goto L16
            r1 = 4
            if (r0 == r1) goto L16
            r1 = 6
            if (r0 != r1) goto L14
            goto L16
        L14:
            r0 = 0
            return r0
        L16:
            r0 = 1
            return r0
    }

    public final com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems createMediaQueueItems(com.apple.android.music.playback.queue.PlaybackQueueManager r9, long r10, boolean r12) {
            r8 = this;
            java.lang.String r0 = "playbackQueueManager"
            kotlin.jvm.internal.l.g(r9, r0)
            int r0 = r9.getItemCount()
            int r1 = r9.getCurrentIndex()
            int r2 = r9.getItemCount()
            r3 = 100
            if (r2 <= r3) goto L2f
            int r1 = r1 + (-10)
            double r0 = (double) r1
            r4 = 0
            double r0 = java.lang.Math.max(r0, r4)
            int r0 = (int) r0
            java.util.List r1 = r9.getUpcomingItems()
            int r1 = r1.size()
            int r1 = r1 + 11
            if (r1 <= r3) goto L2c
            r1 = r3
        L2c:
            r4 = r0
            r0 = r1
            goto L31
        L2f:
            r1 = 0
            r4 = r1
        L31:
            com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r1 = new com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems
            java.util.List r3 = r8.createItems(r9, r0, r4)
            r2 = r9
            r5 = r10
            r7 = r12
            r1.<init>(r2, r3, r4, r5, r7)
            return r1
    }

    public final com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems createMediaQueueItemsFromIndex(com.apple.android.music.playback.queue.PlaybackQueueManager r9, int r10, int r11) {
            r8 = this;
            java.lang.String r0 = "playbackQueueManager"
            kotlin.jvm.internal.l.g(r9, r0)
            r9.getItemCount()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.UUID r0 = r9.getQueueUUID()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r11 = r11 + r10
            r1 = r10
        L17:
            if (r1 >= r11) goto L90
            com.apple.android.music.playback.model.PlayerQueueItem r2 = r9.getItemAtIndex(r1)
            if (r2 != 0) goto L20
            goto L8d
        L20:
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r4 = new com.apple.android.music.playback.reporting.PlayActivityEventBuilder
            r4.<init>()
            r5 = 1
            r4.eventType(r5)
            r9.populatePlayActivityEventForIndex(r4, r1)
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r2.getItem()
            com.apple.android.music.playback.reporting.PlayActivityEvent r4 = r4.build()
            java.lang.String r6 = "build(...)"
            kotlin.jvm.internal.l.f(r4, r6)
            com.google.android.gms.cast.MediaInfo r4 = r8.getItemMediaInfo(r9, r5, r4, r1)
            if (r4 != 0) goto L40
            goto L8d
        L40:
            long r5 = r2.getPlaybackQueueId()
            r7 = 16
            Gj.C1149a.h(r7)
            java.lang.String r5 = java.lang.Long.toString(r5, r7)
            java.lang.String r6 = "toString(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            java.lang.String r7 = "localQueueItemIndex"
            r8.addCustomData(r5, r7, r6)
            long r6 = r2.getPlaybackQueueId()
            java.lang.String r2 = java.lang.String.valueOf(r6)
            java.lang.String r6 = "localQueueItemId"
            r8.addCustomData(r5, r6, r2)
            java.lang.String r2 = "localQueueUUID"
            r8.addCustomData(r5, r2, r0)
            java.lang.String r2 = "ANDROID_ID"
            java.lang.String r6 = r8.androidID
            r8.addCustomData(r5, r2, r6)
            be.n$a r2 = new be.n$a
            r2.<init>(r4)
            be.n r4 = r2.f36051a
            be.n$b r4 = r4.f36050k
            be.n r4 = r4.f36052a
            r4.f36049j = r5
            be.n r2 = r2.a()
            r3.add(r2)
        L8d:
            int r1 = r1 + 1
            goto L17
        L90:
            com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r1 = new com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems
            r5 = -1
            r7 = 0
            r2 = r9
            r4 = r10
            r1.<init>(r2, r3, r4, r5, r7)
            return r1
    }

    public final com.google.android.gms.cast.MediaInfo getItemMediaInfo(com.apple.android.music.playback.queue.PlaybackQueueManager r23, com.apple.android.music.playback.model.PlayerMediaItem r24, com.apple.android.music.playback.reporting.PlayActivityEvent r25, int r26) {
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r26
            java.lang.String r4 = "playbackQueueManager"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "playActivityEvent"
            r5 = r25
            kotlin.jvm.internal.l.g(r5, r4)
            if (r2 != 0) goto L18
            goto L162
        L18:
            be.k r4 = new be.k
            r6 = 3
            r4.<init>(r6)
            java.lang.String r6 = r2.getCloudLibraryUniversalId()
            java.lang.String r7 = ""
            if (r6 == 0) goto L42
            int r6 = r6.length()
            if (r6 != 0) goto L2d
            goto L42
        L2d:
            java.lang.String r6 = r2.getCloudLibraryUniversalId()
            java.lang.String r8 = "0"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r8)
            if (r6 != 0) goto L42
            java.lang.String r6 = r2.getCloudLibraryUniversalId()
            if (r6 != 0) goto L40
            goto L48
        L40:
            r7 = r6
            goto L48
        L42:
            java.lang.String r6 = r2.getSubscriptionStoreId()
            if (r6 != 0) goto L40
        L48:
            java.lang.String r6 = "itemId"
            r4.a0(r6, r7)
            int r6 = r2.getType()
            java.lang.String r6 = com.apple.android.music.playback.util.PlaybackUtil.mediaItemTypeString(r6)
            java.lang.String r8 = "itemType"
            r4.a0(r8, r6)
            java.lang.String r6 = "containerId"
            java.lang.String r8 = r1.getContainerStoreIdAtIndex(r3)
            r4.a0(r6, r8)
            int r1 = r1.getContainerTypeAtIndex(r3)
            java.lang.String r1 = com.apple.android.music.playback.util.PlaybackUtil.mediaContainerTypeString(r1)
            java.lang.String r3 = "containerType"
            r4.a0(r3, r1)
            boolean r1 = r2.isExplicitContent()
            java.lang.String r3 = "isExplicit"
            r6 = 2
            p038be.C3122k.b0(r6, r3)
            android.os.Bundle r8 = r4.f36022b
            r8.putInt(r3, r1)
            boolean r1 = r0.isLive(r2)
            if (r1 == 0) goto L87
            r1 = r6
            goto L88
        L87:
            r1 = 1
        L88:
            r8 = 0
            if (r1 == r6) goto Le3
            long r10 = r5.getItemPurchaseId()
            int r3 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r3 == 0) goto L9d
            java.lang.String r3 = "purchased-adam-id"
            java.lang.String r10 = java.lang.String.valueOf(r10)
            r4.a0(r3, r10)
        L9d:
            long r10 = r5.getItemSubscriptionId()
            int r3 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r3 == 0) goto Lae
            java.lang.String r3 = "subscription-adam-id"
            java.lang.String r10 = java.lang.String.valueOf(r10)
            r4.a0(r3, r10)
        Lae:
            long r10 = r5.getItemCloudId()
            int r3 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r3 == 0) goto Lbf
            java.lang.String r3 = "cloud-id"
            java.lang.String r10 = java.lang.String.valueOf(r10)
            r4.a0(r3, r10)
        Lbf:
            java.lang.String r3 = r5.getContainerCloudAlbumId()
            if (r3 == 0) goto Ld1
            int r10 = r3.length()
            if (r10 != 0) goto Lcc
            goto Ld1
        Lcc:
            java.lang.String r10 = "cloud-album-id"
            r4.a0(r10, r3)
        Ld1:
            java.lang.String r3 = r5.getPlaylistVersionHash()
            if (r3 == 0) goto Le3
            int r10 = r3.length()
            if (r10 != 0) goto Lde
            goto Le3
        Lde:
            java.lang.String r10 = "containerPlaylistVersionHash"
            r4.a0(r10, r3)
        Le3:
            java.lang.String r3 = r5.getFeatureName()
            if (r3 == 0) goto Lf5
            int r10 = r3.length()
            if (r10 != 0) goto Lf0
            goto Lf5
        Lf0:
            java.lang.String r10 = "containerFeatureName"
            r4.a0(r10, r3)
        Lf5:
            java.lang.String r3 = r5.getStationId()
            if (r3 == 0) goto L107
            int r10 = r3.length()
            if (r10 != 0) goto L102
            goto L107
        L102:
            java.lang.String r10 = "radio-station-id"
            r4.a0(r10, r3)
        L107:
            java.lang.String r3 = r5.getStationHash()
            if (r3 == 0) goto L119
            int r10 = r3.length()
            if (r10 != 0) goto L114
            goto L119
        L114:
            java.lang.String r10 = "station-hash"
            r4.a0(r10, r3)
        L119:
            java.lang.String r3 = r5.getRecommendationId()
            if (r3 == 0) goto L12b
            int r5 = r3.length()
            if (r5 != 0) goto L126
            goto L12b
        L126:
            java.lang.String r5 = "reco-data"
            r4.a0(r5, r3)
        L12b:
            long r10 = r2.getDuration()
            int r3 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            r12 = -1
            if (r3 >= 0) goto L136
            r10 = r12
        L136:
            boolean r0 = r0.isVideo(r2)
            if (r0 == 0) goto L13f
            java.lang.String r0 = "video/mp4"
            goto L141
        L13f:
            java.lang.String r0 = "audio/mp4"
        L141:
            if (r1 != r6) goto L164
            java.lang.String r3 = r2.getUrl()
            r2.getUrl()
            if (r3 == 0) goto L162
            int r5 = r3.length()
            if (r5 != 0) goto L153
            goto L162
        L153:
            com.google.android.gms.cast.MediaInfo$a r5 = new com.google.android.gms.cast.MediaInfo$a
            r5.<init>(r3)
            java.lang.String r2 = r2.getUrl()
            kotlin.jvm.internal.l.d(r2)
            r5.f52789f = r2
            goto L169
        L162:
            r0 = 0
            return r0
        L164:
            com.google.android.gms.cast.MediaInfo$a r5 = new com.google.android.gms.cast.MediaInfo$a
            r5.<init>(r7)
        L169:
            r5.f52786c = r0
            r0 = -1
            if (r1 < r0) goto L1aa
            if (r1 > r6) goto L1aa
            r5.f52785b = r1
            int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r0 >= 0) goto L183
            int r0 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r0 != 0) goto L17b
            goto L183
        L17b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Invalid stream duration"
            r0.<init>(r1)
            throw r0
        L183:
            r5.f52788e = r10
            r5.f52787d = r4
            com.google.android.gms.cast.MediaInfo r2 = new com.google.android.gms.cast.MediaInfo
            int r4 = r5.f52785b
            java.lang.String r0 = r5.f52786c
            be.k r6 = r5.f52787d
            long r7 = r5.f52788e
            java.lang.String r14 = r5.f52789f
            java.lang.String r3 = r5.f52784a
            r20 = 0
            r21 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = -1
            r18 = 0
            r19 = 0
            r5 = r0
            r2.<init>(r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r18, r19, r20, r21)
            return r2
        L1aa:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "invalid stream type"
            r0.<init>(r1)
            throw r0
    }
}
