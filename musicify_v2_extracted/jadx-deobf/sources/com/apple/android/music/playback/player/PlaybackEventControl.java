package com.apple.android.music.playback.player;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.google.android.exoplayer2.C16311C;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlaybackEventControl {
    public static final int CACHED = 2;
    public static final int CACHE_FAST = 6;
    public static final int CATALOG = 3;
    public static final int DOWNLOADED = 1;
    public static final int HLS_FAST_PATH = 7;
    public static final int HLS_SUBPLAYBACK_DISPATCH = 8;
    public static final int LIVE_RADIO = 4;
    public static final int NATURAL_TRANSITION = 2;
    public static final int PROGRESSIVE_DOWNLOAD = 3;
    public static final int PROGRESSIVE_DOWNLOAD_FAST = 5;
    public static final int PURCHASED = 1;
    public static final int SKIP = 3;
    public static final int STREAMING = 4;
    private static final String TAG = "PlaybackEventControl";
    public static final int UPLOADED = 2;
    public static final int USER_INITIATED = 1;
    public static final int VALUE_UNKNOWN = -1;
    private long assetCurrentDownloadedSize;
    private String assetQuality;
    private long assetRequestCompletedMs;
    private long assetRequestedMs;
    private String assetUri;
    private long audioFirstDecodedBufferMs;
    private long audioFirstFrameRenderedMs;
    private long byteToPrepareCompleted;
    private long currentPeriodUid;
    private final Handler eventHandler;
    private long eventStartTimestampMs;
    String featureName;
    private boolean initialized;
    private final Listener listener;
    private PlayerMediaItem mediaItem;
    private long prepareEndTimestampMs;
    private long streamChangedTimestampMs;
    private int streamSource;
    private int triggerType;
    private Map<String, DownloadEventData> uriToDownloadEventMap = new HashMap();

    /* JADX INFO: compiled from: MusicApp */
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AssetType {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class DownloadEventData {
        String assetQuality;
        long assetSize;
        int assetType;
        long downloadCompletedMs;
        long downloadStartedMs;
        long enqueueMs;
        long prepareCompletedMs;
        long preparedStartedMs;
        long startMs;

        public /* synthetic */ DownloadEventData(int i10) {
            this();
        }

        private DownloadEventData() {
            this.assetSize = -1L;
            this.startMs = C16311C.TIME_UNSET;
            this.enqueueMs = C16311C.TIME_UNSET;
            this.preparedStartedMs = C16311C.TIME_UNSET;
            this.prepareCompletedMs = C16311C.TIME_UNSET;
            this.downloadStartedMs = C16311C.TIME_UNSET;
            this.downloadCompletedMs = C16311C.TIME_UNSET;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onDownloadEventData(Object obj);

        void onPlaybackEventData(Object obj);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TriggerType {
    }

    public PlaybackEventControl(Listener listener, Handler handler) {
        this.listener = listener;
        this.eventHandler = new Handler(handler.getLooper());
        resetEvent();
    }

    private Map<String, Object> createDownloadEventPayload(DownloadEventData downloadEventData) {
        HashMap map = new HashMap();
        try {
            map.put("download-trigger", "playback");
            int i10 = downloadEventData.assetType;
            if (i10 != 0) {
                if (i10 == 1) {
                    map.put("asset-type", "purchased");
                } else if (i10 == 2) {
                    map.put("asset-type", "uploaded");
                } else if (i10 == 3) {
                    map.put("asset-type", Relationship.CATALOG_RELATIONSHIP_KEY);
                }
            }
            String str = downloadEventData.assetQuality;
            if (str != null) {
                map.put("asset-quality", str);
            }
            long j10 = downloadEventData.assetSize;
            if (j10 != -1) {
                map.put("asset-size", Long.valueOf(j10));
            }
            map.put("enqueue-ms", Long.valueOf(downloadEventData.enqueueMs - downloadEventData.startMs));
            map.put("prepare-started-ms", Long.valueOf(downloadEventData.preparedStartedMs - downloadEventData.startMs));
            map.put("prepare-completed-ms", Long.valueOf(downloadEventData.prepareCompletedMs - downloadEventData.startMs));
            map.put("download-started-ms", Long.valueOf(downloadEventData.downloadStartedMs - downloadEventData.startMs));
            map.put("download-complete-ms", Long.valueOf(downloadEventData.downloadCompletedMs - downloadEventData.startMs));
            return map;
        } catch (Exception e10) {
            e10.toString();
            return map;
        }
    }

    private Map<String, Object> createPlaybackEventPayload() {
        HashMap map = new HashMap();
        try {
            long j10 = this.assetRequestedMs;
            if (j10 != C16311C.TIME_UNSET) {
                map.put("asset-request-ms", Long.valueOf(j10 - this.eventStartTimestampMs));
            } else {
                map.put("asset-request-ms", 0);
            }
            long j11 = this.assetRequestCompletedMs;
            if (j11 != C16311C.TIME_UNSET) {
                map.put("asset-request-complete-ms", Long.valueOf(j11 - this.eventStartTimestampMs));
            } else {
                map.put("asset-request-complete-ms", 0);
            }
            long j12 = this.prepareEndTimestampMs;
            long j13 = 0;
            if (j12 != C16311C.TIME_UNSET) {
                long j14 = j12 - this.eventStartTimestampMs;
                if (j14 < 0) {
                    j14 = 0;
                }
                map.put("prepare-completed-ms", Long.valueOf(j14));
            }
            long j15 = this.streamChangedTimestampMs;
            if (j15 != C16311C.TIME_UNSET) {
                if (this.triggerType == 2) {
                    map.put("playback-start-offset-ms", Long.valueOf(j15 - this.eventStartTimestampMs));
                } else {
                    map.put("playback-start-offset-ms", 0);
                }
                map.put("playback-started-ms", Long.valueOf(this.streamChangedTimestampMs - this.eventStartTimestampMs));
            }
            long j16 = this.audioFirstFrameRenderedMs;
            if (j16 != C16311C.TIME_UNSET) {
                map.put("first-audio-frame-ms", Long.valueOf(j16 - this.eventStartTimestampMs));
            }
            long j17 = this.audioFirstDecodedBufferMs;
            if (j17 != C16311C.TIME_UNSET) {
                map.put("first-decoded-buffer-ms", Long.valueOf(j17 - this.eventStartTimestampMs));
            }
            String str = this.featureName;
            if (str != null && !str.isEmpty()) {
                map.put("feature-name", this.featureName);
            }
            int i10 = this.streamSource;
            if (i10 == 3 || i10 == 5) {
                long j18 = this.byteToPrepareCompleted;
                if (j18 != -1) {
                    j13 = j18;
                }
                map.put("bytes-to-prepare-completed", Long.valueOf(j13));
            } else {
                map.put("bytes-to-prepare-completed", 0);
            }
            writePlaybackTriggerType(map);
            writePlaybackAssetType(map);
            writePlaybackAssetQuality(map);
            writePlaybackStreamSource(map);
            map.toString();
            return map;
        } catch (Exception e10) {
            e10.toString();
            return map;
        }
    }

    private boolean isDataReady() {
        if (!this.initialized) {
            return false;
        }
        long j10 = this.eventStartTimestampMs;
        return (j10 == C16311C.TIME_UNSET || this.mediaItem == null || this.assetQuality == null || j10 == C16311C.TIME_UNSET || this.streamChangedTimestampMs == C16311C.TIME_UNSET || this.prepareEndTimestampMs == C16311C.TIME_UNSET || this.audioFirstDecodedBufferMs == C16311C.TIME_UNSET) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAssetProperties$10(long j10, String str, String str2, int i10) {
        PlayerMediaItem playerMediaItem;
        int type;
        if (this.currentPeriodUid != j10) {
            return;
        }
        this.assetQuality = str;
        this.assetUri = str2;
        if ((i10 != 3 && i10 != 5) || (playerMediaItem = this.mediaItem) == null || (type = playerMediaItem.getType()) == 1 || type == 5) {
            this.streamSource = i10;
        } else {
            this.streamSource = 4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAssetRequestCompleted$9(long j10, long j11) {
        if (this.currentPeriodUid != j10) {
            return;
        }
        this.assetRequestCompletedMs = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAssetRequested$8(long j10, long j11) {
        if (this.currentPeriodUid != j10) {
            return;
        }
        this.assetRequestedMs = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDownloadAssetProperties$11(int i10, String str, long j10, long j11, long j12, long j13, String str2) {
        DownloadEventData downloadEventData = new DownloadEventData(0);
        downloadEventData.assetType = i10;
        downloadEventData.assetQuality = str;
        downloadEventData.assetSize = j10;
        downloadEventData.startMs = j11;
        downloadEventData.enqueueMs = j11;
        downloadEventData.preparedStartedMs = j12;
        downloadEventData.prepareCompletedMs = j13;
        this.uriToDownloadEventMap.put(str2, downloadEventData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDownloadCancelled$16(String str) {
        if (this.uriToDownloadEventMap.get(str) != null) {
            this.uriToDownloadEventMap.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDownloadCompleted$15(String str, long j10) {
        DownloadEventData downloadEventData = this.uriToDownloadEventMap.get(str);
        if (downloadEventData == null) {
            return;
        }
        downloadEventData.downloadCompletedMs = j10;
        this.listener.onDownloadEventData(createDownloadEventPayload(downloadEventData));
        this.uriToDownloadEventMap.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDownloadProgressSize$13(String str, long j10) {
        String str2 = this.assetUri;
        if (str2 == null || !str2.equals(str)) {
            return;
        }
        this.assetCurrentDownloadedSize = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDownloadStarted$14(String str, long j10) {
        DownloadEventData downloadEventData = this.uriToDownloadEventMap.get(str);
        if (downloadEventData == null) {
            return;
        }
        downloadEventData.downloadStartedMs = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDownloadTotalSize$12(long j10, String str) {
        if (j10 == 0 && this.streamSource == 5) {
            this.streamSource = 6;
        }
        DownloadEventData downloadEventData = this.uriToDownloadEventMap.get(str);
        if (downloadEventData == null) {
            return;
        }
        if (j10 == 0) {
            this.uriToDownloadEventMap.remove(str);
        } else if (downloadEventData.assetSize <= 0) {
            downloadEventData.assetSize = j10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFilledFirstDecodedBuffer$6(long j10) {
        this.audioFirstDecodedBufferMs = j10;
        lambda$maybeEndEvent$1(this.currentPeriodUid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNaturalTransition$3(long j10) {
        this.currentPeriodUid = j10;
        this.triggerType = 2;
        this.initialized = true;
        lambda$maybeEndEvent$1(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPeriodCreated$2(long j10, PlayerMediaItem playerMediaItem, String str, long j11) {
        if (this.currentPeriodUid != j10) {
            resetEvent();
        }
        this.currentPeriodUid = j10;
        this.mediaItem = playerMediaItem;
        this.featureName = str;
        if (this.eventStartTimestampMs == C16311C.TIME_UNSET) {
            this.eventStartTimestampMs = j11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPrepareComplete$4(long j10, long j11) {
        if (this.currentPeriodUid != j10) {
            return;
        }
        this.prepareEndTimestampMs = j11;
        this.byteToPrepareCompleted = this.assetCurrentDownloadedSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRenderedAudioFirstFrame$5(long j10) {
        this.audioFirstFrameRenderedMs = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRendererStreamChanged$7(long j10) {
        this.streamChangedTimestampMs = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startEvent$0(long j10, long j11, int i10) {
        resetEvent();
        this.currentPeriodUid = j10;
        this.eventStartTimestampMs = j11;
        this.triggerType = i10;
        this.initialized = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: maybeEndEventInternal, reason: merged with bridge method [inline-methods] */
    public void lambda$maybeEndEvent$1(long j10) {
        if (j10 == this.currentPeriodUid && isDataReady()) {
            this.listener.onPlaybackEventData(createPlaybackEventPayload());
            resetEvent();
        }
    }

    private void postOrRun(Runnable runnable) {
        if (this.eventHandler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.eventHandler.post(runnable);
        }
    }

    private void resetEvent() {
        this.currentPeriodUid = -1L;
        this.mediaItem = null;
        this.eventStartTimestampMs = C16311C.TIME_UNSET;
        this.prepareEndTimestampMs = C16311C.TIME_UNSET;
        this.audioFirstFrameRenderedMs = C16311C.TIME_UNSET;
        this.audioFirstDecodedBufferMs = C16311C.TIME_UNSET;
        this.streamChangedTimestampMs = C16311C.TIME_UNSET;
        this.assetCurrentDownloadedSize = -1L;
        this.byteToPrepareCompleted = -1L;
        this.assetRequestedMs = C16311C.TIME_UNSET;
        this.assetRequestCompletedMs = C16311C.TIME_UNSET;
        this.triggerType = -1;
        this.streamSource = -1;
        this.assetQuality = null;
        this.assetUri = null;
        this.initialized = false;
    }

    private void writePlaybackAssetQuality(Map<String, Object> map) {
        try {
            String str = this.assetQuality;
            if (str != null) {
                map.put("asset-quality", str);
            }
        } catch (Exception e10) {
            e10.toString();
        }
    }

    private void writePlaybackAssetType(Map<String, Object> map) {
        PlayerMediaItem playerMediaItem = this.mediaItem;
        if (playerMediaItem == null) {
            return;
        }
        try {
            if (playerMediaItem.isLiveRadio()) {
                map.put("asset-type", "live-radio");
                return;
            }
            int playbackEndpointType = this.mediaItem.getPlaybackEndpointType();
            if (playbackEndpointType == 1) {
                map.put("asset-type", "purchased");
                return;
            }
            if (playbackEndpointType == 2) {
                map.put("asset-type", "uploaded");
            } else if (playbackEndpointType != 3) {
                map.put("asset-type", "Unknown");
            } else {
                map.put("asset-type", Relationship.CATALOG_RELATIONSHIP_KEY);
            }
        } catch (Exception e10) {
            e10.toString();
        }
    }

    private void writePlaybackStreamSource(Map<String, Object> map) {
        PlayerMediaItem playerMediaItem = this.mediaItem;
        if (playerMediaItem == null) {
            return;
        }
        try {
            if (playerMediaItem.isLiveRadio()) {
                map.put("stream-source", "streaming");
                return;
            }
            switch (this.streamSource) {
                case 1:
                    map.put("stream-source", PlaybackSource.DOWNLOADED);
                    break;
                case 2:
                    map.put("stream-source", PlaybackSource.CACHED);
                    break;
                case 3:
                    map.put("stream-source", PlaybackSource.PROGRESSIVE_DOWNLOAD);
                    break;
                case 4:
                    map.put("stream-source", "streaming");
                    break;
                case 5:
                    map.put("stream-source", "progressive-download-fast");
                    break;
                case 6:
                    map.put("stream-source", "cache-fast");
                    break;
                case 7:
                    map.put("stream-source", "hls-fast-path");
                    break;
                case 8:
                    map.put("stream-source", "hls-subplayback-dispatch");
                    break;
                default:
                    map.put("stream-source", "Unknown");
                    break;
            }
        } catch (Exception e10) {
            e10.toString();
        }
    }

    private void writePlaybackTriggerType(Map<String, Object> map) {
        try {
            int i10 = this.triggerType;
            if (i10 == 1) {
                map.put("playback-trigger", "user-initiated");
            } else if (i10 == 2) {
                map.put("playback-trigger", "natural-transition");
            } else {
                if (i10 != 3) {
                    return;
                }
                map.put("playback-trigger", "skip");
            }
        } catch (Exception e10) {
            e10.toString();
        }
    }

    public void maybeEndEvent(final long j10) {
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f47030a.lambda$maybeEndEvent$1(j10);
            }
        });
    }

    public void onAssetProperties(final long j10, final int i10, final String str, final String str2) {
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f46973a.lambda$onAssetProperties$10(j10, str, str2, i10);
            }
        });
    }

    public void onAssetRequestCompleted(final long j10) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f47042a.lambda$onAssetRequestCompleted$9(j10, jElapsedRealtime);
            }
        });
    }

    public void onAssetRequested(final long j10) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f47002a.lambda$onAssetRequested$8(j10, jElapsedRealtime);
            }
        });
    }

    public void onDownloadAssetProperties(Uri uri, final int i10, final String str, final long j10, final long j11, final long j12, final long j13) {
        Objects.toString(uri);
        if (uri == null || uri.toString() == null) {
            return;
        }
        final String string = uri.toString();
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f47032a.lambda$onDownloadAssetProperties$11(i10, str, j10, j11, j12, j13, string);
            }
        });
    }

    public void onDownloadCancelled(Uri uri) {
        if (uri == null || uri.toString() == null) {
            return;
        }
        postOrRun(new RunnableC13502i(this, 0, uri.toString()));
    }

    public void onDownloadCompleted(Uri uri) {
        Objects.toString(uri);
        if (uri == null || uri.toString() == null) {
            return;
        }
        final String string = uri.toString();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.o
            @Override // java.lang.Runnable
            public final void run() {
                this.lambda$onDownloadCompleted$15(string, jElapsedRealtime);
            }
        });
    }

    public void onDownloadProgressSize(Uri uri, final long j10) {
        Objects.toString(uri);
        if (uri == null || uri.toString() == null) {
            return;
        }
        final String string = uri.toString();
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.j
            @Override // java.lang.Runnable
            public final void run() {
                this.lambda$onDownloadProgressSize$13(string, j10);
            }
        });
    }

    public void onDownloadStarted(Uri uri) {
        Objects.toString(uri);
        if (uri == null || uri.toString() == null) {
            return;
        }
        final String string = uri.toString();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.g
            @Override // java.lang.Runnable
            public final void run() {
                this.lambda$onDownloadStarted$14(string, jElapsedRealtime);
            }
        });
    }

    public void onDownloadTotalSize(Uri uri, final long j10) {
        Objects.toString(uri);
        if (uri == null || uri.toString() == null) {
            return;
        }
        final String string = uri.toString();
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.p
            @Override // java.lang.Runnable
            public final void run() {
                this.lambda$onDownloadTotalSize$12(j10, string);
            }
        });
    }

    public void onFilledFirstDecodedBuffer() {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f47040a.lambda$onFilledFirstDecodedBuffer$6(jElapsedRealtime);
            }
        });
    }

    public void onNaturalTransition(long j10, final long j11) {
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f47022a.lambda$onNaturalTransition$3(j11);
            }
        });
    }

    public void onPeriodCreated(final long j10, final PlayerMediaItem playerMediaItem, final long j11, final String str) {
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f46981a.lambda$onPeriodCreated$2(j10, playerMediaItem, str, j11);
            }
        });
    }

    public void onPrepareComplete(final long j10) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f47005a.lambda$onPrepareComplete$4(j10, jElapsedRealtime);
            }
        });
    }

    public void onRenderPositionDiscontinuity(Object obj, Object obj2, int i10) {
        if (i10 == 0 || i10 == 1) {
            if (i10 == 1) {
                onSkipTransition(((Long) obj).longValue(), ((Long) obj2).longValue());
            } else {
                onNaturalTransition(((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }
    }

    public void onRenderedAudioFirstFrame() {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f46979a.lambda$onRenderedAudioFirstFrame$5(jElapsedRealtime);
            }
        });
    }

    public void onRendererStreamChanged(String str, long j10, long j11) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f46989a.lambda$onRendererStreamChanged$7(jElapsedRealtime);
            }
        });
    }

    public void onSkipTransition(long j10, long j11) {
        startEvent(j11, 3, SystemClock.elapsedRealtime());
    }

    public void startEvent(final long j10, final int i10, final long j11) {
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f46997a.lambda$startEvent$0(j10, j11, i10);
            }
        });
    }
}
