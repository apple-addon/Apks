package com.apple.android.music.playback.queue;

import be.C10004n;
import be.C9998k;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.reporting.PlayActivityEvent;
import com.apple.android.music.playback.reporting.PlayActivityEventBuilder;
import com.apple.android.music.playback.util.PlaybackUtil;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.json.JSONException;
import org.json.JSONObject;
import p118F9.C1362h;
import p149Gj.C1710a;
import p170I.C2084W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002.-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ%\u0010!\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0019¢\u0006\u0004\b!\u0010\"J%\u0010%\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b¢\u0006\u0004\b%\u0010&J1\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\b¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,¨\u0006/"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;", "", "", "androidID", "<init>", "(Ljava/lang/String;)V", "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "playbackQueueManager", "", "queueSize", "queueStartIndex", "", "Lbe/n;", "createItems", "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)Ljava/util/List;", "T", "Lorg/json/JSONObject;", "customData", "key", "value", "", "addCustomData", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", LookupType.ITEM, "", "isVideo", "(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z", "isLive", "", "startPlaybackPosition", "playWhenReady", "Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;", "createMediaQueueItems", "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;", "index", "count", "createMediaQueueItemsFromIndex", "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;", "Lcom/apple/android/music/playback/reporting/PlayActivityEvent;", "playActivityEvent", "Lcom/google/android/gms/cast/MediaInfo;", "getItemMediaInfo", "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/reporting/PlayActivityEvent;I)Lcom/google/android/gms/cast/MediaInfo;", "Ljava/lang/String;", "Companion", "MediaQueueItems", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaQueueItemsFactory {
    public static final int $stable = 0;
    private static final String ANDROID_ID = "ANDROID_ID";
    private static final String AUDIO_MP4 = "audio/mp4";
    private static final String BASE_TYPE_AUDIO = "audio";
    private static final String BASE_TYPE_VIDEO = "video";
    private static final String CLOUD_ALBUM_ID_KEY = "cloud-album-id";
    private static final String CONTAINER_FEATURE_NAME_KEY = "containerFeatureName";
    private static final String CONTAINER_PLAYLIST_VERSION_HASH_KEY = "containerPlaylistVersionHash";
    private static final String ITEM_DATA_CLOUD_ID_KEY = "cloud-id";
    private static final String ITEM_DATA_CONTAINER_ID_KEY = "containerId";
    private static final String ITEM_DATA_CONTAINER_TYPE_KEY = "containerType";
    private static final String ITEM_DATA_ID_KEY = "itemId";
    private static final String ITEM_DATA_IS_EXPLICIT_KEY = "isExplicit";
    private static final String ITEM_DATA_IS_PLAYABLE = "isPlayable";
    private static final String ITEM_DATA_STORE_ID_KEY = "purchased-adam-id";
    private static final String ITEM_DATA_SUBSCRIPTION_ID_KEY = "subscription-adam-id";
    private static final String ITEM_DATA_TYPE_KEY = "itemType";
    private static final String LOCAL_QUEUE_ITEM_ID = "localQueueItemId";
    private static final String LOCAL_QUEUE_ITEM_INDEX = "localQueueItemIndex";
    private static final String LOCAL_QUEUE_UUID = "localQueueUUID";
    private static final int MAX_NUM_OF_ITEMS = 100;
    private static final int MAX_PREVIOUS_ITEMS = 10;
    private static final String RADIO_STATION_HASH_KEY = "station-hash";
    private static final String RADIO_STATION_ID_KEY = "radio-station-id";
    private static final String RECOMMENDATION_ID_KEY = "reco-data";
    private static final String TAG = "CastQueueItemsFactory";
    private static final String VIDEO_MP4 = "video/mp4";
    private final String androidID;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÂ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJL\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\u0017J\u001a\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0015R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010'R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\u0019R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010\u001b¨\u0006."}, m26487d2 = {"Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;", "", "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "playbackQueueManager", "", "Lbe/n;", "items", "", "startQueueIndex", "", "startPlaybackPosition", "", "playWhenReady", "<init>", "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZ)V", "component2", "()Ljava/util/List;", "", "getItems", "()[Lbe/n;", "component1", "()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "component3", "()I", "component4", "()J", "component5", "()Z", "copy", "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "getPlaybackQueueManager", "Ljava/util/List;", "I", "getStartQueueIndex", "J", "getStartPlaybackPosition", "Z", "getPlayWhenReady", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class MediaQueueItems {
        public static final int $stable = 8;
        private final List<C10004n> items;
        private final boolean playWhenReady;
        private final PlaybackQueueManager playbackQueueManager;
        private final long startPlaybackPosition;
        private final int startQueueIndex;

        public MediaQueueItems() {
            this(null, null, 0, 0L, false, 31, null);
        }

        private final List<C10004n> component2() {
            return this.items;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MediaQueueItems copy$default(MediaQueueItems mediaQueueItems, PlaybackQueueManager playbackQueueManager, List list, int i10, long j10, boolean z10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                playbackQueueManager = mediaQueueItems.playbackQueueManager;
            }
            if ((i11 & 2) != 0) {
                list = mediaQueueItems.items;
            }
            if ((i11 & 4) != 0) {
                i10 = mediaQueueItems.startQueueIndex;
            }
            if ((i11 & 8) != 0) {
                j10 = mediaQueueItems.startPlaybackPosition;
            }
            if ((i11 & 16) != 0) {
                z10 = mediaQueueItems.playWhenReady;
            }
            boolean z11 = z10;
            int i12 = i10;
            return mediaQueueItems.copy(playbackQueueManager, list, i12, j10, z11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PlaybackQueueManager getPlaybackQueueManager() {
            return this.playbackQueueManager;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStartQueueIndex() {
            return this.startQueueIndex;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getStartPlaybackPosition() {
            return this.startPlaybackPosition;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getPlayWhenReady() {
            return this.playWhenReady;
        }

        public final MediaQueueItems copy(PlaybackQueueManager playbackQueueManager, List<? extends C10004n> items, int startQueueIndex, long startPlaybackPosition, boolean playWhenReady) {
            return new MediaQueueItems(playbackQueueManager, items, startQueueIndex, startPlaybackPosition, playWhenReady);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediaQueueItems)) {
                return false;
            }
            MediaQueueItems mediaQueueItems = (MediaQueueItems) other;
            return C19981l.m26521c(this.playbackQueueManager, mediaQueueItems.playbackQueueManager) && C19981l.m26521c(this.items, mediaQueueItems.items) && this.startQueueIndex == mediaQueueItems.startQueueIndex && this.startPlaybackPosition == mediaQueueItems.startPlaybackPosition && this.playWhenReady == mediaQueueItems.playWhenReady;
        }

        public final C10004n[] getItems() {
            List<C10004n> list = this.items;
            if (list != null) {
                return (C10004n[]) list.toArray(new C10004n[0]);
            }
            return null;
        }

        public final boolean getPlayWhenReady() {
            return this.playWhenReady;
        }

        public final PlaybackQueueManager getPlaybackQueueManager() {
            return this.playbackQueueManager;
        }

        public final long getStartPlaybackPosition() {
            return this.startPlaybackPosition;
        }

        public final int getStartQueueIndex() {
            return this.startQueueIndex;
        }

        public int hashCode() {
            PlaybackQueueManager playbackQueueManager = this.playbackQueueManager;
            int iHashCode = (playbackQueueManager == null ? 0 : playbackQueueManager.hashCode()) * 31;
            List<C10004n> list = this.items;
            return Boolean.hashCode(this.playWhenReady) + C1362h.m2292b(C2084W.m3470a(this.startQueueIndex, (iHashCode + (list != null ? list.hashCode() : 0)) * 31, 31), 31, this.startPlaybackPosition);
        }

        public String toString() {
            return "MediaQueueItems(playbackQueueManager=" + this.playbackQueueManager + ", items=" + this.items + ", startQueueIndex=" + this.startQueueIndex + ", startPlaybackPosition=" + this.startPlaybackPosition + ", playWhenReady=" + this.playWhenReady + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public MediaQueueItems(PlaybackQueueManager playbackQueueManager, List<? extends C10004n> list, int i10, long j10, boolean z10) {
            this.playbackQueueManager = playbackQueueManager;
            this.items = list;
            this.startQueueIndex = i10;
            this.startPlaybackPosition = j10;
            this.playWhenReady = z10;
        }

        public /* synthetic */ MediaQueueItems(PlaybackQueueManager playbackQueueManager, List list, int i10, long j10, boolean z10, int i11, C19976g c19976g) {
            this((i11 & 1) != 0 ? null : playbackQueueManager, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? 0L : j10, (i11 & 16) != 0 ? false : z10);
        }
    }

    public MediaQueueItemsFactory(String androidID) {
        C19981l.m26525g(androidID, "androidID");
        this.androidID = androidID;
    }

    private final <T> void addCustomData(JSONObject customData, String key, T value) {
        try {
            customData.put(key, value);
        } catch (JSONException e10) {
            e10.getMessage();
        }
    }

    private final List<C10004n> createItems(PlaybackQueueManager playbackQueueManager, int queueSize, int queueStartIndex) {
        if (queueSize <= 0) {
            return null;
        }
        if (queueStartIndex >= playbackQueueManager.getItemCount()) {
            playbackQueueManager.getItemCount();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(playbackQueueManager.getQueueUUID());
        for (int i10 = 0; i10 < queueSize; i10++) {
            int i11 = i10 + queueStartIndex;
            PlayerQueueItem itemAtIndex = playbackQueueManager.getItemAtIndex(i11);
            if (itemAtIndex != null) {
                PlayActivityEventBuilder playActivityEventBuilder = new PlayActivityEventBuilder();
                playActivityEventBuilder.eventType(1);
                playbackQueueManager.populatePlayActivityEventForIndex(playActivityEventBuilder, i10);
                PlayerMediaItem item = itemAtIndex.getItem();
                PlayActivityEvent playActivityEventBuild = playActivityEventBuilder.build();
                C19981l.m26524f(playActivityEventBuild, "build(...)");
                MediaInfo itemMediaInfo = getItemMediaInfo(playbackQueueManager, item, playActivityEventBuild, i11);
                long playbackQueueId = itemAtIndex.getPlaybackQueueId();
                C1710a.m2894h(16);
                C19981l.m26524f(Long.toString(playbackQueueId, 16), "toString(...)");
                if (itemMediaInfo != null) {
                    JSONObject jSONObject = new JSONObject();
                    addCustomData(jSONObject, LOCAL_QUEUE_ITEM_INDEX, Integer.valueOf(i11));
                    addCustomData(jSONObject, LOCAL_QUEUE_ITEM_ID, String.valueOf(itemAtIndex.getPlaybackQueueId()));
                    addCustomData(jSONObject, LOCAL_QUEUE_UUID, strValueOf);
                    addCustomData(jSONObject, ANDROID_ID, this.androidID);
                    C10004n.a aVar = new C10004n.a(itemMediaInfo);
                    aVar.f36610a.f36609k.f36611a.f36608j = jSONObject;
                    arrayList.add(aVar.m14250a());
                }
            }
        }
        return arrayList;
    }

    private final boolean isLive(PlayerMediaItem item) {
        return item.isLiveRadio();
    }

    private final boolean isVideo(PlayerMediaItem item) {
        int type = item.getType();
        return type == 3 || type == 2 || type == 7 || type == 4 || type == 6;
    }

    public final MediaQueueItems createMediaQueueItems(PlaybackQueueManager playbackQueueManager, long startPlaybackPosition, boolean playWhenReady) {
        int i10;
        C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
        int itemCount = playbackQueueManager.getItemCount();
        int currentIndex = playbackQueueManager.getCurrentIndex();
        if (playbackQueueManager.getItemCount() > 100) {
            int iMax = (int) Math.max(currentIndex - 10, 0.0d);
            int size = playbackQueueManager.getUpcomingItems().size() + 11;
            if (size > 100) {
                size = 100;
            }
            i10 = iMax;
            itemCount = size;
        } else {
            i10 = 0;
        }
        return new MediaQueueItems(playbackQueueManager, createItems(playbackQueueManager, itemCount, i10), i10, startPlaybackPosition, playWhenReady);
    }

    public final MediaQueueItems createMediaQueueItemsFromIndex(PlaybackQueueManager playbackQueueManager, int index, int count) {
        C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
        playbackQueueManager.getItemCount();
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(playbackQueueManager.getQueueUUID());
        int i10 = count + index;
        for (int i11 = index; i11 < i10; i11++) {
            PlayerQueueItem itemAtIndex = playbackQueueManager.getItemAtIndex(i11);
            if (itemAtIndex != null) {
                PlayActivityEventBuilder playActivityEventBuilder = new PlayActivityEventBuilder();
                playActivityEventBuilder.eventType(1);
                playbackQueueManager.populatePlayActivityEventForIndex(playActivityEventBuilder, i11);
                PlayerMediaItem item = itemAtIndex.getItem();
                PlayActivityEvent playActivityEventBuild = playActivityEventBuilder.build();
                C19981l.m26524f(playActivityEventBuild, "build(...)");
                MediaInfo itemMediaInfo = getItemMediaInfo(playbackQueueManager, item, playActivityEventBuild, i11);
                if (itemMediaInfo != null) {
                    long playbackQueueId = itemAtIndex.getPlaybackQueueId();
                    C1710a.m2894h(16);
                    C19981l.m26524f(Long.toString(playbackQueueId, 16), "toString(...)");
                    JSONObject jSONObject = new JSONObject();
                    addCustomData(jSONObject, LOCAL_QUEUE_ITEM_INDEX, Integer.valueOf(i11));
                    addCustomData(jSONObject, LOCAL_QUEUE_ITEM_ID, String.valueOf(itemAtIndex.getPlaybackQueueId()));
                    addCustomData(jSONObject, LOCAL_QUEUE_UUID, strValueOf);
                    addCustomData(jSONObject, ANDROID_ID, this.androidID);
                    C10004n.a aVar = new C10004n.a(itemMediaInfo);
                    aVar.f36610a.f36609k.f36611a.f36608j = jSONObject;
                    arrayList.add(aVar.m14250a());
                }
            }
        }
        return new MediaQueueItems(playbackQueueManager, arrayList, index, -1L, false);
    }

    public final MediaInfo getItemMediaInfo(PlaybackQueueManager playbackQueueManager, PlayerMediaItem item, PlayActivityEvent playActivityEvent, int index) {
        String subscriptionStoreId;
        MediaInfo.C16479a c16479a;
        C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
        C19981l.m26525g(playActivityEvent, "playActivityEvent");
        if (item == null) {
            return null;
        }
        C9998k c9998k = new C9998k(3);
        String cloudLibraryUniversalId = item.getCloudLibraryUniversalId();
        String str = "";
        if (cloudLibraryUniversalId == null || cloudLibraryUniversalId.length() == 0 || C19981l.m26521c(item.getCloudLibraryUniversalId(), "0") ? (subscriptionStoreId = item.getSubscriptionStoreId()) != null : (subscriptionStoreId = item.getCloudLibraryUniversalId()) != null) {
            str = subscriptionStoreId;
        }
        c9998k.m14237a0("itemId", str);
        c9998k.m14237a0(ITEM_DATA_TYPE_KEY, PlaybackUtil.mediaItemTypeString(item.getType()));
        c9998k.m14237a0(ITEM_DATA_CONTAINER_ID_KEY, playbackQueueManager.getContainerStoreIdAtIndex(index));
        c9998k.m14237a0(ITEM_DATA_CONTAINER_TYPE_KEY, PlaybackUtil.mediaContainerTypeString(playbackQueueManager.getContainerTypeAtIndex(index)));
        boolean zIsExplicitContent = item.isExplicitContent();
        C9998k.m14235b0(2, ITEM_DATA_IS_EXPLICIT_KEY);
        c9998k.f36581b.putInt(ITEM_DATA_IS_EXPLICIT_KEY, zIsExplicitContent ? 1 : 0);
        int i10 = isLive(item) ? 2 : 1;
        if (i10 != 2) {
            long itemPurchaseId = playActivityEvent.getItemPurchaseId();
            if (itemPurchaseId != 0) {
                c9998k.m14237a0(ITEM_DATA_STORE_ID_KEY, String.valueOf(itemPurchaseId));
            }
            long itemSubscriptionId = playActivityEvent.getItemSubscriptionId();
            if (itemSubscriptionId != 0) {
                c9998k.m14237a0(ITEM_DATA_SUBSCRIPTION_ID_KEY, String.valueOf(itemSubscriptionId));
            }
            long itemCloudId = playActivityEvent.getItemCloudId();
            if (itemCloudId != 0) {
                c9998k.m14237a0(ITEM_DATA_CLOUD_ID_KEY, String.valueOf(itemCloudId));
            }
            String containerCloudAlbumId = playActivityEvent.getContainerCloudAlbumId();
            if (containerCloudAlbumId != null && containerCloudAlbumId.length() != 0) {
                c9998k.m14237a0(CLOUD_ALBUM_ID_KEY, containerCloudAlbumId);
            }
            String playlistVersionHash = playActivityEvent.getPlaylistVersionHash();
            if (playlistVersionHash != null && playlistVersionHash.length() != 0) {
                c9998k.m14237a0(CONTAINER_PLAYLIST_VERSION_HASH_KEY, playlistVersionHash);
            }
        }
        String featureName = playActivityEvent.getFeatureName();
        if (featureName != null && featureName.length() != 0) {
            c9998k.m14237a0(CONTAINER_FEATURE_NAME_KEY, featureName);
        }
        String stationId = playActivityEvent.getStationId();
        if (stationId != null && stationId.length() != 0) {
            c9998k.m14237a0("radio-station-id", stationId);
        }
        String stationHash = playActivityEvent.getStationHash();
        if (stationHash != null && stationHash.length() != 0) {
            c9998k.m14237a0("station-hash", stationHash);
        }
        String recommendationId = playActivityEvent.getRecommendationId();
        if (recommendationId != null && recommendationId.length() != 0) {
            c9998k.m14237a0(RECOMMENDATION_ID_KEY, recommendationId);
        }
        long duration = item.getDuration();
        if (duration < 0) {
            duration = -1;
        }
        String str2 = isVideo(item) ? "video/mp4" : "audio/mp4";
        if (i10 == 2) {
            String url = item.getUrl();
            item.getUrl();
            if (url == null || url.length() == 0) {
                return null;
            }
            c16479a = new MediaInfo.C16479a(url);
            String url2 = item.getUrl();
            C19981l.m26522d(url2);
            c16479a.f54223f = url2;
        } else {
            c16479a = new MediaInfo.C16479a(str);
        }
        c16479a.f54220c = str2;
        if (i10 < -1 || i10 > 2) {
            throw new IllegalArgumentException("invalid stream type");
        }
        c16479a.f54219b = i10;
        if (duration < 0 && duration != -1) {
            throw new IllegalArgumentException("Invalid stream duration");
        }
        c16479a.f54222e = duration;
        c16479a.f54221d = c9998k;
        return new MediaInfo(c16479a.f54218a, c16479a.f54219b, c16479a.f54220c, c16479a.f54221d, c16479a.f54222e, null, null, null, null, null, c16479a.f54223f, null, -1L, null, null, null, null);
    }
}
