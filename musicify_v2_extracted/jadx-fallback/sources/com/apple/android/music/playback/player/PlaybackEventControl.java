package com.apple.android.music.playback.player;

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
    private static final java.lang.String TAG = "PlaybackEventControl";
    public static final int UPLOADED = 2;
    public static final int USER_INITIATED = 1;
    public static final int VALUE_UNKNOWN = -1;
    private long assetCurrentDownloadedSize;
    private java.lang.String assetQuality;
    private long assetRequestCompletedMs;
    private long assetRequestedMs;
    private java.lang.String assetUri;
    private long audioFirstDecodedBufferMs;
    private long audioFirstFrameRenderedMs;
    private long byteToPrepareCompleted;
    private long currentPeriodUid;
    private final android.os.Handler eventHandler;
    private long eventStartTimestampMs;
    java.lang.String featureName;
    private boolean initialized;
    private final com.apple.android.music.playback.player.PlaybackEventControl.Listener listener;
    private com.apple.android.music.playback.model.PlayerMediaItem mediaItem;
    private long prepareEndTimestampMs;
    private long streamChangedTimestampMs;
    private int streamSource;
    private int triggerType;
    private java.util.Map<java.lang.String, com.apple.android.music.playback.player.PlaybackEventControl.DownloadEventData> uriToDownloadEventMap;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface AssetType {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class DownloadEventData {
        java.lang.String assetQuality;
        long assetSize;
        int assetType;
        long downloadCompletedMs;
        long downloadStartedMs;
        long enqueueMs;
        long prepareCompletedMs;
        long preparedStartedMs;
        long startMs;

        private DownloadEventData() {
                r2 = this;
                r2.<init>()
                r0 = -1
                r2.assetSize = r0
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r2.startMs = r0
                r2.enqueueMs = r0
                r2.preparedStartedMs = r0
                r2.prepareCompletedMs = r0
                r2.downloadStartedMs = r0
                r2.downloadCompletedMs = r0
                return
        }

        public /* synthetic */ DownloadEventData(int r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onDownloadEventData(java.lang.Object r1);

        void onPlaybackEventData(java.lang.Object r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface TriggerType {
    }

    public PlaybackEventControl(com.apple.android.music.playback.player.PlaybackEventControl.Listener r1, android.os.Handler r2) {
            r0 = this;
            r0.<init>()
            r0.listener = r1
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r2 = r2.getLooper()
            r1.<init>(r2)
            r0.eventHandler = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.uriToDownloadEventMap = r1
            r0.resetEvent()
            return
    }

    public static /* synthetic */ void a(long r0, com.apple.android.music.playback.player.PlaybackEventControl r2, java.lang.String r3) {
            r2.lambda$onDownloadStarted$14(r3, r0)
            return
    }

    public static /* synthetic */ void b(long r0, com.apple.android.music.playback.player.PlaybackEventControl r2, java.lang.String r3) {
            r2.lambda$onDownloadCompleted$15(r3, r0)
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.playback.player.PlaybackEventControl r0, long r1, long r3, int r5) {
            r0.lambda$startEvent$0(r1, r3, r5)
            return
    }

    private java.util.Map<java.lang.String, java.lang.Object> createDownloadEventPayload(com.apple.android.music.playback.player.PlaybackEventControl.DownloadEventData r6) {
            r5 = this;
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.lang.String r0 = "download-trigger"
            java.lang.String r1 = "playback"
            r5.put(r0, r1)     // Catch: java.lang.Exception -> L22
            int r0 = r6.assetType     // Catch: java.lang.Exception -> L22
            if (r0 == 0) goto L2f
            r1 = 1
            java.lang.String r2 = "asset-type"
            if (r0 == r1) goto L2a
            r1 = 2
            if (r0 == r1) goto L24
            r1 = 3
            if (r0 == r1) goto L1c
            goto L2f
        L1c:
            java.lang.String r0 = "catalog"
            r5.put(r2, r0)     // Catch: java.lang.Exception -> L22
            goto L2f
        L22:
            r6 = move-exception
            goto L90
        L24:
            java.lang.String r0 = "uploaded"
            r5.put(r2, r0)     // Catch: java.lang.Exception -> L22
            goto L2f
        L2a:
            java.lang.String r0 = "purchased"
            r5.put(r2, r0)     // Catch: java.lang.Exception -> L22
        L2f:
            java.lang.String r0 = r6.assetQuality     // Catch: java.lang.Exception -> L22
            if (r0 == 0) goto L38
            java.lang.String r1 = "asset-quality"
            r5.put(r1, r0)     // Catch: java.lang.Exception -> L22
        L38:
            long r0 = r6.assetSize     // Catch: java.lang.Exception -> L22
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L49
            java.lang.String r2 = "asset-size"
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L22
            r5.put(r2, r0)     // Catch: java.lang.Exception -> L22
        L49:
            java.lang.String r0 = "enqueue-ms"
            long r1 = r6.enqueueMs     // Catch: java.lang.Exception -> L22
            long r3 = r6.startMs     // Catch: java.lang.Exception -> L22
            long r1 = r1 - r3
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L22
            r5.put(r0, r1)     // Catch: java.lang.Exception -> L22
            java.lang.String r0 = "prepare-started-ms"
            long r1 = r6.preparedStartedMs     // Catch: java.lang.Exception -> L22
            long r3 = r6.startMs     // Catch: java.lang.Exception -> L22
            long r1 = r1 - r3
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L22
            r5.put(r0, r1)     // Catch: java.lang.Exception -> L22
            java.lang.String r0 = "prepare-completed-ms"
            long r1 = r6.prepareCompletedMs     // Catch: java.lang.Exception -> L22
            long r3 = r6.startMs     // Catch: java.lang.Exception -> L22
            long r1 = r1 - r3
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L22
            r5.put(r0, r1)     // Catch: java.lang.Exception -> L22
            java.lang.String r0 = "download-started-ms"
            long r1 = r6.downloadStartedMs     // Catch: java.lang.Exception -> L22
            long r3 = r6.startMs     // Catch: java.lang.Exception -> L22
            long r1 = r1 - r3
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L22
            r5.put(r0, r1)     // Catch: java.lang.Exception -> L22
            java.lang.String r0 = "download-complete-ms"
            long r1 = r6.downloadCompletedMs     // Catch: java.lang.Exception -> L22
            long r3 = r6.startMs     // Catch: java.lang.Exception -> L22
            long r1 = r1 - r3
            java.lang.Long r6 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L22
            r5.put(r0, r6)     // Catch: java.lang.Exception -> L22
            return r5
        L90:
            r6.toString()
            return r5
    }

    private java.util.Map<java.lang.String, java.lang.Object> createPlaybackEventPayload() {
            r12 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            long r1 = r12.assetRequestedMs     // Catch: java.lang.Exception -> L1e
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            java.lang.String r6 = "asset-request-ms"
            r7 = 0
            if (r5 == 0) goto L21
            long r8 = r12.eventStartTimestampMs     // Catch: java.lang.Exception -> L1e
            long r1 = r1 - r8
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L1e
            r0.put(r6, r1)     // Catch: java.lang.Exception -> L1e
            goto L28
        L1e:
            r12 = move-exception
            goto Lf1
        L21:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> L1e
            r0.put(r6, r1)     // Catch: java.lang.Exception -> L1e
        L28:
            long r1 = r12.assetRequestCompletedMs     // Catch: java.lang.Exception -> L1e
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            java.lang.String r6 = "asset-request-complete-ms"
            if (r5 == 0) goto L3b
            long r8 = r12.eventStartTimestampMs     // Catch: java.lang.Exception -> L1e
            long r1 = r1 - r8
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L1e
            r0.put(r6, r1)     // Catch: java.lang.Exception -> L1e
            goto L42
        L3b:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> L1e
            r0.put(r6, r1)     // Catch: java.lang.Exception -> L1e
        L42:
            long r1 = r12.prepareEndTimestampMs     // Catch: java.lang.Exception -> L1e
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r8 = 0
            if (r5 == 0) goto L5b
            long r5 = r12.eventStartTimestampMs     // Catch: java.lang.Exception -> L1e
            long r1 = r1 - r5
            java.lang.String r5 = "prepare-completed-ms"
            int r6 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r6 >= 0) goto L54
            r1 = r8
        L54:
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L1e
            r0.put(r5, r1)     // Catch: java.lang.Exception -> L1e
        L5b:
            long r1 = r12.streamChangedTimestampMs     // Catch: java.lang.Exception -> L1e
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L88
            int r5 = r12.triggerType     // Catch: java.lang.Exception -> L1e
            r6 = 2
            java.lang.String r10 = "playback-start-offset-ms"
            if (r5 != r6) goto L73
            long r5 = r12.eventStartTimestampMs     // Catch: java.lang.Exception -> L1e
            long r1 = r1 - r5
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L1e
            r0.put(r10, r1)     // Catch: java.lang.Exception -> L1e
            goto L7a
        L73:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> L1e
            r0.put(r10, r1)     // Catch: java.lang.Exception -> L1e
        L7a:
            java.lang.String r1 = "playback-started-ms"
            long r5 = r12.streamChangedTimestampMs     // Catch: java.lang.Exception -> L1e
            long r10 = r12.eventStartTimestampMs     // Catch: java.lang.Exception -> L1e
            long r5 = r5 - r10
            java.lang.Long r2 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Exception -> L1e
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L1e
        L88:
            long r1 = r12.audioFirstFrameRenderedMs     // Catch: java.lang.Exception -> L1e
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L9a
            java.lang.String r5 = "first-audio-frame-ms"
            long r10 = r12.eventStartTimestampMs     // Catch: java.lang.Exception -> L1e
            long r1 = r1 - r10
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L1e
            r0.put(r5, r1)     // Catch: java.lang.Exception -> L1e
        L9a:
            long r1 = r12.audioFirstDecodedBufferMs     // Catch: java.lang.Exception -> L1e
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto Lac
            java.lang.String r3 = "first-decoded-buffer-ms"
            long r4 = r12.eventStartTimestampMs     // Catch: java.lang.Exception -> L1e
            long r1 = r1 - r4
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L1e
            r0.put(r3, r1)     // Catch: java.lang.Exception -> L1e
        Lac:
            java.lang.String r1 = r12.featureName     // Catch: java.lang.Exception -> L1e
            if (r1 == 0) goto Lbd
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Exception -> L1e
            if (r1 != 0) goto Lbd
            java.lang.String r1 = "feature-name"
            java.lang.String r2 = r12.featureName     // Catch: java.lang.Exception -> L1e
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L1e
        Lbd:
            int r1 = r12.streamSource     // Catch: java.lang.Exception -> L1e
            r2 = 3
            java.lang.String r3 = "bytes-to-prepare-completed"
            if (r1 == r2) goto Ld0
            r2 = 5
            if (r1 != r2) goto Lc8
            goto Ld0
        Lc8:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> L1e
            r0.put(r3, r1)     // Catch: java.lang.Exception -> L1e
            goto Le1
        Ld0:
            long r1 = r12.byteToPrepareCompleted     // Catch: java.lang.Exception -> L1e
            r4 = -1
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 != 0) goto Ld9
            goto Lda
        Ld9:
            r8 = r1
        Lda:
            java.lang.Long r1 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Exception -> L1e
            r0.put(r3, r1)     // Catch: java.lang.Exception -> L1e
        Le1:
            r12.writePlaybackTriggerType(r0)     // Catch: java.lang.Exception -> L1e
            r12.writePlaybackAssetType(r0)     // Catch: java.lang.Exception -> L1e
            r12.writePlaybackAssetQuality(r0)     // Catch: java.lang.Exception -> L1e
            r12.writePlaybackStreamSource(r0)     // Catch: java.lang.Exception -> L1e
            r0.toString()     // Catch: java.lang.Exception -> L1e
            return r0
        Lf1:
            r12.toString()
            return r0
    }

    public static /* synthetic */ void d(com.apple.android.music.playback.player.PlaybackEventControl r0, long r1) {
            r0.lambda$onRendererStreamChanged$7(r1)
            return
    }

    public static /* synthetic */ void e(com.apple.android.music.playback.player.PlaybackEventControl r0, long r1) {
            r0.lambda$onRenderedAudioFirstFrame$5(r1)
            return
    }

    public static /* synthetic */ void f(com.apple.android.music.playback.player.PlaybackEventControl r0, long r1) {
            r0.lambda$onFilledFirstDecodedBuffer$6(r1)
            return
    }

    public static /* synthetic */ void g(com.apple.android.music.playback.player.PlaybackEventControl r0, long r1, long r3) {
            r0.lambda$onAssetRequested$8(r1, r3)
            return
    }

    public static /* synthetic */ void h(long r0, com.apple.android.music.playback.player.PlaybackEventControl r2, java.lang.String r3) {
            r2.lambda$onDownloadProgressSize$13(r3, r0)
            return
    }

    public static /* synthetic */ void i(com.apple.android.music.playback.player.PlaybackEventControl r0, int r1, java.lang.String r2, long r3, long r5, long r7, long r9, java.lang.String r11) {
            r0.lambda$onDownloadAssetProperties$11(r1, r2, r3, r5, r7, r9, r11)
            return
    }

    private boolean isDataReady() {
            r6 = this;
            boolean r0 = r6.initialized
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            long r2 = r6.eventStartTimestampMs
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L12
            return r1
        L12:
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r6.mediaItem
            if (r0 != 0) goto L17
            return r1
        L17:
            java.lang.String r0 = r6.assetQuality
            if (r0 != 0) goto L1c
            return r1
        L1c:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L21
            return r1
        L21:
            long r2 = r6.streamChangedTimestampMs
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L28
            return r1
        L28:
            long r2 = r6.prepareEndTimestampMs
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.audioFirstDecodedBufferMs
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L36
            return r1
        L36:
            r6 = 1
            return r6
    }

    public static /* synthetic */ void j(long r0, com.apple.android.music.playback.player.PlaybackEventControl r2, java.lang.String r3) {
            r2.lambda$onDownloadTotalSize$12(r0, r3)
            return
    }

    public static /* synthetic */ void k(com.apple.android.music.playback.player.PlaybackEventControl r0, long r1, com.apple.android.music.playback.model.PlayerMediaItem r3, java.lang.String r4, long r5) {
            r0.lambda$onPeriodCreated$2(r1, r3, r4, r5)
            return
    }

    public static /* synthetic */ void l(com.apple.android.music.playback.player.PlaybackEventControl r0, java.lang.String r1) {
            r0.lambda$onDownloadCancelled$16(r1)
            return
    }

    private /* synthetic */ void lambda$maybeEndEvent$1(long r1) {
            r0 = this;
            r0.maybeEndEventInternal(r1)
            return
    }

    private /* synthetic */ void lambda$onAssetProperties$10(long r3, java.lang.String r5, java.lang.String r6, int r7) {
            r2 = this;
            long r0 = r2.currentPeriodUid
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L7
            return
        L7:
            r2.assetQuality = r5
            r2.assetUri = r6
            r3 = 3
            r4 = 5
            if (r7 == r3) goto L11
            if (r7 != r4) goto L22
        L11:
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r2.mediaItem
            if (r3 == 0) goto L22
            int r3 = r3.getType()
            r5 = 1
            if (r3 == r5) goto L22
            if (r3 == r4) goto L22
            r3 = 4
            r2.streamSource = r3
            return
        L22:
            r2.streamSource = r7
            return
    }

    private /* synthetic */ void lambda$onAssetRequestCompleted$9(long r3, long r5) {
            r2 = this;
            long r0 = r2.currentPeriodUid
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L7
            return
        L7:
            r2.assetRequestCompletedMs = r5
            return
    }

    private /* synthetic */ void lambda$onAssetRequested$8(long r3, long r5) {
            r2 = this;
            long r0 = r2.currentPeriodUid
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L7
            return
        L7:
            r2.assetRequestedMs = r5
            return
    }

    private /* synthetic */ void lambda$onDownloadAssetProperties$11(int r3, java.lang.String r4, long r5, long r7, long r9, long r11, java.lang.String r13) {
            r2 = this;
            com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData r0 = new com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData
            r1 = 0
            r0.<init>(r1)
            r0.assetType = r3
            r0.assetQuality = r4
            r0.assetSize = r5
            r0.startMs = r7
            r0.enqueueMs = r7
            r0.preparedStartedMs = r9
            r0.prepareCompletedMs = r11
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData> r2 = r2.uriToDownloadEventMap
            r2.put(r13, r0)
            return
    }

    private /* synthetic */ void lambda$onDownloadCancelled$16(java.lang.String r2) {
            r1 = this;
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData> r0 = r1.uriToDownloadEventMap
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData r0 = (com.apple.android.music.playback.player.PlaybackEventControl.DownloadEventData) r0
            if (r0 == 0) goto Lf
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData> r1 = r1.uriToDownloadEventMap
            r1.remove(r2)
        Lf:
            return
    }

    private /* synthetic */ void lambda$onDownloadCompleted$15(java.lang.String r2, long r3) {
            r1 = this;
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData> r0 = r1.uriToDownloadEventMap
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData r0 = (com.apple.android.music.playback.player.PlaybackEventControl.DownloadEventData) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            r0.downloadCompletedMs = r3
            com.apple.android.music.playback.player.PlaybackEventControl$Listener r3 = r1.listener
            java.util.Map r4 = r1.createDownloadEventPayload(r0)
            r3.onDownloadEventData(r4)
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData> r1 = r1.uriToDownloadEventMap
            r1.remove(r2)
            return
    }

    private /* synthetic */ void lambda$onDownloadProgressSize$13(java.lang.String r2, long r3) {
            r1 = this;
            java.lang.String r0 = r1.assetUri
            if (r0 == 0) goto Lc
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto Lc
            r1.assetCurrentDownloadedSize = r3
        Lc:
            return
    }

    private /* synthetic */ void lambda$onDownloadStarted$14(java.lang.String r1, long r2) {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData> r0 = r0.uriToDownloadEventMap
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData r0 = (com.apple.android.music.playback.player.PlaybackEventControl.DownloadEventData) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            r0.downloadStartedMs = r2
            return
    }

    private /* synthetic */ void lambda$onDownloadTotalSize$12(long r7, java.lang.String r9) {
            r6 = this;
            r0 = 0
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r2 != 0) goto Le
            int r3 = r6.streamSource
            r4 = 5
            if (r3 != r4) goto Le
            r3 = 6
            r6.streamSource = r3
        Le:
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData> r3 = r6.uriToDownloadEventMap
            java.lang.Object r3 = r3.get(r9)
            com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData r3 = (com.apple.android.music.playback.player.PlaybackEventControl.DownloadEventData) r3
            if (r3 != 0) goto L19
            goto L29
        L19:
            if (r2 != 0) goto L21
            java.util.Map<java.lang.String, com.apple.android.music.playback.player.PlaybackEventControl$DownloadEventData> r6 = r6.uriToDownloadEventMap
            r6.remove(r9)
            return
        L21:
            long r4 = r3.assetSize
            int r6 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r6 > 0) goto L29
            r3.assetSize = r7
        L29:
            return
    }

    private /* synthetic */ void lambda$onFilledFirstDecodedBuffer$6(long r1) {
            r0 = this;
            r0.audioFirstDecodedBufferMs = r1
            long r1 = r0.currentPeriodUid
            r0.maybeEndEventInternal(r1)
            return
    }

    private /* synthetic */ void lambda$onNaturalTransition$3(long r2) {
            r1 = this;
            r1.currentPeriodUid = r2
            r0 = 2
            r1.triggerType = r0
            r0 = 1
            r1.initialized = r0
            r1.maybeEndEventInternal(r2)
            return
    }

    private /* synthetic */ void lambda$onPeriodCreated$2(long r3, com.apple.android.music.playback.model.PlayerMediaItem r5, java.lang.String r6, long r7) {
            r2 = this;
            long r0 = r2.currentPeriodUid
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 == 0) goto L9
            r2.resetEvent()
        L9:
            r2.currentPeriodUid = r3
            r2.mediaItem = r5
            r2.featureName = r6
            long r3 = r2.eventStartTimestampMs
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L1c
            r2.eventStartTimestampMs = r7
        L1c:
            return
    }

    private /* synthetic */ void lambda$onPrepareComplete$4(long r3, long r5) {
            r2 = this;
            long r0 = r2.currentPeriodUid
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L7
            return
        L7:
            r2.prepareEndTimestampMs = r5
            long r3 = r2.assetCurrentDownloadedSize
            r2.byteToPrepareCompleted = r3
            return
    }

    private /* synthetic */ void lambda$onRenderedAudioFirstFrame$5(long r1) {
            r0 = this;
            r0.audioFirstFrameRenderedMs = r1
            return
    }

    private /* synthetic */ void lambda$onRendererStreamChanged$7(long r1) {
            r0 = this;
            r0.streamChangedTimestampMs = r1
            return
    }

    private /* synthetic */ void lambda$startEvent$0(long r1, long r3, int r5) {
            r0 = this;
            r0.resetEvent()
            r0.currentPeriodUid = r1
            r0.eventStartTimestampMs = r3
            r0.triggerType = r5
            r1 = 1
            r0.initialized = r1
            return
    }

    public static /* synthetic */ void m(com.apple.android.music.playback.player.PlaybackEventControl r0, long r1) {
            r0.lambda$maybeEndEvent$1(r1)
            return
    }

    private void maybeEndEventInternal(long r3) {
            r2 = this;
            long r0 = r2.currentPeriodUid
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto L7
            goto L19
        L7:
            boolean r3 = r2.isDataReady()
            if (r3 == 0) goto L19
            com.apple.android.music.playback.player.PlaybackEventControl$Listener r3 = r2.listener
            java.util.Map r4 = r2.createPlaybackEventPayload()
            r3.onPlaybackEventData(r4)
            r2.resetEvent()
        L19:
            return
    }

    public static /* synthetic */ void n(com.apple.android.music.playback.player.PlaybackEventControl r0, long r1, long r3) {
            r0.lambda$onAssetRequestCompleted$9(r1, r3)
            return
    }

    public static /* synthetic */ void o(com.apple.android.music.playback.player.PlaybackEventControl r0, long r1, long r3) {
            r0.lambda$onPrepareComplete$4(r1, r3)
            return
    }

    public static /* synthetic */ void p(com.apple.android.music.playback.player.PlaybackEventControl r0, long r1) {
            r0.lambda$onNaturalTransition$3(r1)
            return
    }

    private void postOrRun(java.lang.Runnable r3) {
            r2 = this;
            android.os.Handler r0 = r2.eventHandler
            android.os.Looper r0 = r0.getLooper()
            android.os.Looper r1 = android.os.Looper.myLooper()
            if (r0 != r1) goto L10
            r3.run()
            return
        L10:
            android.os.Handler r2 = r2.eventHandler
            r2.post(r3)
            return
    }

    public static /* synthetic */ void q(com.apple.android.music.playback.player.PlaybackEventControl r0, long r1, java.lang.String r3, java.lang.String r4, int r5) {
            r0.lambda$onAssetProperties$10(r1, r3, r4, r5)
            return
    }

    private void resetEvent() {
            r5 = this;
            r0 = -1
            r5.currentPeriodUid = r0
            r2 = 0
            r5.mediaItem = r2
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.eventStartTimestampMs = r3
            r5.prepareEndTimestampMs = r3
            r5.audioFirstFrameRenderedMs = r3
            r5.audioFirstDecodedBufferMs = r3
            r5.streamChangedTimestampMs = r3
            r5.assetCurrentDownloadedSize = r0
            r5.byteToPrepareCompleted = r0
            r5.assetRequestedMs = r3
            r5.assetRequestCompletedMs = r3
            r0 = -1
            r5.triggerType = r0
            r5.streamSource = r0
            r5.assetQuality = r2
            r5.assetUri = r2
            r0 = 0
            r5.initialized = r0
            return
    }

    private void writePlaybackAssetQuality(java.util.Map<java.lang.String, java.lang.Object> r2) {
            r1 = this;
            java.lang.String r1 = r1.assetQuality     // Catch: java.lang.Exception -> La
            if (r1 == 0) goto Le
            java.lang.String r0 = "asset-quality"
            r2.put(r0, r1)     // Catch: java.lang.Exception -> La
            return
        La:
            r1 = move-exception
            r1.toString()
        Le:
            return
    }

    private void writePlaybackAssetType(java.util.Map<java.lang.String, java.lang.Object> r3) {
            r2 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r2.mediaItem
            if (r0 != 0) goto L5
            goto L3e
        L5:
            boolean r0 = r0.isLiveRadio()     // Catch: java.lang.Exception -> L3a
            java.lang.String r1 = "asset-type"
            if (r0 == 0) goto L13
            java.lang.String r2 = "live-radio"
            r3.put(r1, r2)     // Catch: java.lang.Exception -> L3a
            return
        L13:
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r2.mediaItem     // Catch: java.lang.Exception -> L3a
            int r2 = r2.getPlaybackEndpointType()     // Catch: java.lang.Exception -> L3a
            r0 = 1
            if (r2 == r0) goto L34
            r0 = 2
            if (r2 == r0) goto L2e
            r0 = 3
            if (r2 == r0) goto L28
            java.lang.String r2 = "Unknown"
            r3.put(r1, r2)     // Catch: java.lang.Exception -> L3a
            return
        L28:
            java.lang.String r2 = "catalog"
            r3.put(r1, r2)     // Catch: java.lang.Exception -> L3a
            return
        L2e:
            java.lang.String r2 = "uploaded"
            r3.put(r1, r2)     // Catch: java.lang.Exception -> L3a
            return
        L34:
            java.lang.String r2 = "purchased"
            r3.put(r1, r2)     // Catch: java.lang.Exception -> L3a
            return
        L3a:
            r2 = move-exception
            r2.toString()
        L3e:
            return
    }

    private void writePlaybackStreamSource(java.util.Map<java.lang.String, java.lang.Object> r4) {
            r3 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r3.mediaItem
            if (r0 != 0) goto L5
            goto L50
        L5:
            boolean r0 = r0.isLiveRadio()     // Catch: java.lang.Exception -> L4c
            java.lang.String r1 = "streaming"
            java.lang.String r2 = "stream-source"
            if (r0 == 0) goto L13
            r4.put(r2, r1)     // Catch: java.lang.Exception -> L4c
            return
        L13:
            int r3 = r3.streamSource     // Catch: java.lang.Exception -> L4c
            switch(r3) {
                case 1: goto L46;
                case 2: goto L40;
                case 3: goto L3a;
                case 4: goto L36;
                case 5: goto L30;
                case 6: goto L2a;
                case 7: goto L24;
                case 8: goto L1e;
                default: goto L18;
            }     // Catch: java.lang.Exception -> L4c
        L18:
            java.lang.String r3 = "Unknown"
            r4.put(r2, r3)     // Catch: java.lang.Exception -> L4c
            return
        L1e:
            java.lang.String r3 = "hls-subplayback-dispatch"
            r4.put(r2, r3)     // Catch: java.lang.Exception -> L4c
            return
        L24:
            java.lang.String r3 = "hls-fast-path"
            r4.put(r2, r3)     // Catch: java.lang.Exception -> L4c
            return
        L2a:
            java.lang.String r3 = "cache-fast"
            r4.put(r2, r3)     // Catch: java.lang.Exception -> L4c
            return
        L30:
            java.lang.String r3 = "progressive-download-fast"
            r4.put(r2, r3)     // Catch: java.lang.Exception -> L4c
            return
        L36:
            r4.put(r2, r1)     // Catch: java.lang.Exception -> L4c
            return
        L3a:
            java.lang.String r3 = "progressive-download"
            r4.put(r2, r3)     // Catch: java.lang.Exception -> L4c
            return
        L40:
            java.lang.String r3 = "cached"
            r4.put(r2, r3)     // Catch: java.lang.Exception -> L4c
            return
        L46:
            java.lang.String r3 = "downloaded"
            r4.put(r2, r3)     // Catch: java.lang.Exception -> L4c
            return
        L4c:
            r3 = move-exception
            r3.toString()
        L50:
            return
    }

    private void writePlaybackTriggerType(java.util.Map<java.lang.String, java.lang.Object> r3) {
            r2 = this;
            int r2 = r2.triggerType     // Catch: java.lang.Exception -> L20
            r0 = 1
            java.lang.String r1 = "playback-trigger"
            if (r2 == r0) goto L1a
            r0 = 2
            if (r2 == r0) goto L14
            r0 = 3
            if (r2 == r0) goto Le
            goto L24
        Le:
            java.lang.String r2 = "skip"
            r3.put(r1, r2)     // Catch: java.lang.Exception -> L20
            return
        L14:
            java.lang.String r2 = "natural-transition"
            r3.put(r1, r2)     // Catch: java.lang.Exception -> L20
            return
        L1a:
            java.lang.String r2 = "user-initiated"
            r3.put(r1, r2)     // Catch: java.lang.Exception -> L20
            return
        L20:
            r2 = move-exception
            r2.toString()
        L24:
            return
    }

    public void maybeEndEvent(long r2) {
            r1 = this;
            com.apple.android.music.playback.player.q r0 = new com.apple.android.music.playback.player.q
            r0.<init>(r1, r2)
            r1.postOrRun(r0)
            return
    }

    public void onAssetProperties(long r8, int r10, java.lang.String r11, java.lang.String r12) {
            r7 = this;
            com.apple.android.music.playback.player.d r0 = new com.apple.android.music.playback.player.d
            r1 = r7
            r2 = r8
            r6 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r4, r5, r6)
            r1.postOrRun(r0)
            return
    }

    public void onAssetRequestCompleted(long r7) {
            r6 = this;
            long r4 = android.os.SystemClock.elapsedRealtime()
            com.apple.android.music.playback.player.t r0 = new com.apple.android.music.playback.player.t
            r1 = r6
            r2 = r7
            r0.<init>(r1, r2, r4)
            r1.postOrRun(r0)
            return
    }

    public void onAssetRequested(long r7) {
            r6 = this;
            long r4 = android.os.SystemClock.elapsedRealtime()
            com.apple.android.music.playback.player.l r0 = new com.apple.android.music.playback.player.l
            r1 = r6
            r2 = r7
            r0.<init>(r1, r2, r4)
            r1.postOrRun(r0)
            return
    }

    public void onDownloadAssetProperties(android.net.Uri r15, int r16, java.lang.String r17, long r18, long r20, long r22, long r24) {
            r14 = this;
            java.util.Objects.toString(r15)
            if (r15 == 0) goto L25
            java.lang.String r0 = r15.toString()
            if (r0 != 0) goto Lc
            goto L25
        Lc:
            java.lang.String r13 = r15.toString()
            com.apple.android.music.playback.player.r r1 = new com.apple.android.music.playback.player.r
            r2 = r14
            r3 = r16
            r4 = r17
            r5 = r18
            r7 = r20
            r9 = r22
            r11 = r24
            r1.<init>(r2, r3, r4, r5, r7, r9, r11, r13)
            r14.postOrRun(r1)
        L25:
            return
    }

    public void onDownloadCancelled(android.net.Uri r3) {
            r2 = this;
            if (r3 == 0) goto L16
            java.lang.String r0 = r3.toString()
            if (r0 != 0) goto L9
            goto L16
        L9:
            java.lang.String r3 = r3.toString()
            com.apple.android.music.playback.player.i r0 = new com.apple.android.music.playback.player.i
            r1 = 0
            r0.<init>(r2, r1, r3)
            r2.postOrRun(r0)
        L16:
            return
    }

    public void onDownloadCompleted(android.net.Uri r4) {
            r3 = this;
            java.util.Objects.toString(r4)
            if (r4 == 0) goto L1c
            java.lang.String r0 = r4.toString()
            if (r0 != 0) goto Lc
            goto L1c
        Lc:
            java.lang.String r4 = r4.toString()
            long r0 = android.os.SystemClock.elapsedRealtime()
            com.apple.android.music.playback.player.o r2 = new com.apple.android.music.playback.player.o
            r2.<init>(r0, r3, r4)
            r3.postOrRun(r2)
        L1c:
            return
    }

    public void onDownloadProgressSize(android.net.Uri r2, long r3) {
            r1 = this;
            java.util.Objects.toString(r2)
            if (r2 == 0) goto L18
            java.lang.String r0 = r2.toString()
            if (r0 != 0) goto Lc
            goto L18
        Lc:
            java.lang.String r2 = r2.toString()
            com.apple.android.music.playback.player.j r0 = new com.apple.android.music.playback.player.j
            r0.<init>(r3, r1, r2)
            r1.postOrRun(r0)
        L18:
            return
    }

    public void onDownloadStarted(android.net.Uri r4) {
            r3 = this;
            java.util.Objects.toString(r4)
            if (r4 == 0) goto L1c
            java.lang.String r0 = r4.toString()
            if (r0 != 0) goto Lc
            goto L1c
        Lc:
            java.lang.String r4 = r4.toString()
            long r0 = android.os.SystemClock.elapsedRealtime()
            com.apple.android.music.playback.player.g r2 = new com.apple.android.music.playback.player.g
            r2.<init>(r0, r3, r4)
            r3.postOrRun(r2)
        L1c:
            return
    }

    public void onDownloadTotalSize(android.net.Uri r2, long r3) {
            r1 = this;
            java.util.Objects.toString(r2)
            if (r2 == 0) goto L18
            java.lang.String r0 = r2.toString()
            if (r0 != 0) goto Lc
            goto L18
        Lc:
            java.lang.String r2 = r2.toString()
            com.apple.android.music.playback.player.p r0 = new com.apple.android.music.playback.player.p
            r0.<init>(r3, r1, r2)
            r1.postOrRun(r0)
        L18:
            return
    }

    public void onFilledFirstDecodedBuffer() {
            r3 = this;
            long r0 = android.os.SystemClock.elapsedRealtime()
            com.apple.android.music.playback.player.s r2 = new com.apple.android.music.playback.player.s
            r2.<init>(r3, r0)
            r3.postOrRun(r2)
            return
    }

    public void onNaturalTransition(long r1, long r3) {
            r0 = this;
            com.apple.android.music.playback.player.n r1 = new com.apple.android.music.playback.player.n
            r1.<init>(r0, r3)
            r0.postOrRun(r1)
            return
    }

    public void onPeriodCreated(long r9, com.apple.android.music.playback.model.PlayerMediaItem r11, long r12, java.lang.String r14) {
            r8 = this;
            com.apple.android.music.playback.player.f r0 = new com.apple.android.music.playback.player.f
            r1 = r8
            r2 = r9
            r4 = r11
            r6 = r12
            r5 = r14
            r0.<init>(r1, r2, r4, r5, r6)
            r1.postOrRun(r0)
            return
    }

    public void onPrepareComplete(long r7) {
            r6 = this;
            long r4 = android.os.SystemClock.elapsedRealtime()
            com.apple.android.music.playback.player.m r0 = new com.apple.android.music.playback.player.m
            r1 = r6
            r2 = r7
            r0.<init>(r1, r2, r4)
            r1.postOrRun(r0)
            return
    }

    public void onRenderPositionDiscontinuity(java.lang.Object r3, java.lang.Object r4, int r5) {
            r2 = this;
            r0 = 1
            if (r5 == 0) goto L6
            if (r5 == r0) goto L6
            return
        L6:
            if (r5 != r0) goto L18
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            java.lang.Long r4 = (java.lang.Long) r4
            long r3 = r4.longValue()
            r2.onSkipTransition(r0, r3)
            return
        L18:
            java.lang.Long r3 = (java.lang.Long) r3
            long r0 = r3.longValue()
            java.lang.Long r4 = (java.lang.Long) r4
            long r3 = r4.longValue()
            r2.onNaturalTransition(r0, r3)
            return
    }

    public void onRenderedAudioFirstFrame() {
            r3 = this;
            long r0 = android.os.SystemClock.elapsedRealtime()
            com.apple.android.music.playback.player.e r2 = new com.apple.android.music.playback.player.e
            r2.<init>(r3, r0)
            r3.postOrRun(r2)
            return
    }

    public void onRendererStreamChanged(java.lang.String r1, long r2, long r4) {
            r0 = this;
            long r1 = android.os.SystemClock.elapsedRealtime()
            com.apple.android.music.playback.player.h r3 = new com.apple.android.music.playback.player.h
            r3.<init>(r0, r1)
            r0.postOrRun(r3)
            return
    }

    public void onSkipTransition(long r7, long r9) {
            r6 = this;
            long r4 = android.os.SystemClock.elapsedRealtime()
            r3 = 3
            r0 = r6
            r1 = r9
            r0.startEvent(r1, r3, r4)
            return
    }

    public void startEvent(long r8, int r10, long r11) {
            r7 = this;
            com.apple.android.music.playback.player.k r0 = new com.apple.android.music.playback.player.k
            r1 = r7
            r2 = r8
            r6 = r10
            r4 = r11
            r0.<init>(r1, r2, r4, r6)
            r1.postOrRun(r0)
            return
    }
}
