package com.apple.android.music.playback.reporting.performance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\tJ \u0010'\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u0014H\u0016J\u0010\u0010+\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010,\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\"H\u0016J \u0010.\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u0014H\u0016J\u0018\u00101\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u00102\u001a\u00020$H\u0016J\u001e\u00103\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\f\u00104\u001a\b\u0012\u0004\u0012\u00020605H\u0016J\u001e\u00107\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\f\u00108\u001a\b\u0012\u0004\u0012\u00020$09H\u0016J\u0018\u0010:\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010;\u001a\u00020<H\u0016J \u0010=\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020\u001aH\u0016J\u0018\u0010@\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010A\u001a\u00020BH\u0016J\u001a\u0010C\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u0018\u0010F\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u0014H\u0016J\u0018\u0010H\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u0014H\u0016J\u001e\u0010J\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010K\u001a\b\u0012\u0004\u0012\u00020L09H\u0016J \u0010M\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020\u001aH\u0016J \u0010P\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020\u001aH\u0016J(\u0010Q\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\u00142\u0006\u0010T\u001a\u00020UH\u0016J\u0010\u0010V\u001a\u00020(2\u0006\u0010W\u001a\u00020\u0014H\u0016J\b\u0010X\u001a\u00020(H\u0002J\b\u0010Y\u001a\u00020(H\u0002J\b\u0010Z\u001a\u00020(H\u0002J\u0010\u0010[\u001a\u00020(2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010\\\u001a\u00020\u00142\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010]\u001a\u00020\u00142\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010^\u001a\u00020\u00142\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010_\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010`\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010a\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020BH\u0002J\u0014\u0010b\u001a\u0004\u0018\u00010\u000f2\b\u0010c\u001a\u0004\u0018\u00010dH\u0002J\u0014\u0010e\u001a\u0004\u0018\u00010\u000f2\b\u0010c\u001a\u0004\u0018\u00010dH\u0002J\u0014\u0010f\u001a\u0004\u0018\u00010\u000f2\b\u0010c\u001a\u0004\u0018\u00010dH\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u0018\u0010\u0016\u001a\n \u0010*\u0004\u0018\u00010\u00170\u0017X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006g"}, d2 = {"Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;", "Lcom/apple/android/music/playback/player/MediaPlayer$Listener;", "Lcom/apple/android/music/playback/player/MediaPlayer$SkipInProgressListener;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "player", "Lcom/apple/android/music/playback/player/MediaPlayer;", "listener", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V", "getPlayerContext", "()Lcom/apple/android/music/playback/player/MediaPlayerContext;", "getPlayer", "()Lcom/apple/android/music/playback/player/MediaPlayer;", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "MIN_SESSION_DURATION_MS", "", "MIN_SESSION_STALLING_PERIOD_MS", "sessionUUID", "Ljava/util/UUID;", "Ljava/util/UUID;", "startTimeMs", "", "stallStartTimeMs", "totalStallDurationMs", "stallCount", "errorCount", "startInterface", "tracksCount", "hasPlaybackStarted", "", "currentQueueItem", "Lcom/apple/android/music/playback/model/PlayerQueueItem;", "currentAssetInfo", "Landroid/os/Bundle;", "onPlaybackStateChanged", "", "previousState", "currentState", "onPlaybackStateUpdated", "onBufferingStateChanged", "buffering", "onPlaybackIndexChanged", "previousIndex", "currentIndex", "onMetadataUpdated", "currentItem", "onAvailableTracksChanged", "tracks", "", "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "onPlaybackQueueChanged", "queueItems", "", "onPlaybackQueueItemsAdded", "playbackQueueItemsAdded", "Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;", "onItemEnded", "queueItem", "endPosition", "onPlayerError", "error", "Lcom/apple/android/music/playback/model/MediaPlayerException;", "onPlaybackModeChanged", "playbackModeContainer", "Lcom/apple/android/music/playback/queue/PlaybackModeContainer;", "onPlaybackRepeatModeChanged", "currentRepeatMode", "onPlaybackShuffleModeChanged", "currentShuffleMode", "onPlaybackMetadataChanged", "metadataItems", "Lcom/apple/android/music/playback/player/metadata/MetadataItem;", "onSeekBegin", "seekStartPosition", "seekEndPosition", "onSeekEnd", "onVideoSizeChanged", "videoWidth", "videoHeight", "videoPixelAspectRatio", "", "onSkipInProgress", "delta", "resetStats", "maybeCreateReport", "createEventReportPayload", "createErrorReportPayload", "getErrorType", "getErrorCode", "getComponentErrorCode", "getSourceTypeFromError", "getSourceUrlFromError", "getSourceIdFromError", "getSourceTypeFromCause", "cause", "", "getSourceUrlFromCause", "getSourceIdFromCause", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackSessionEventHandler implements com.apple.android.music.playback.player.MediaPlayer.Listener, com.apple.android.music.playback.player.MediaPlayer.SkipInProgressListener {
    private final int MIN_SESSION_DURATION_MS;
    private final int MIN_SESSION_STALLING_PERIOD_MS;
    private final java.lang.String TAG;
    private android.os.Bundle currentAssetInfo;
    private com.apple.android.music.playback.model.PlayerQueueItem currentQueueItem;
    private int errorCount;
    private boolean hasPlaybackStarted;
    private final java.lang.ref.WeakReference<com.apple.android.music.playback.player.MediaPlayer.Listener> listener;
    private final com.apple.android.music.playback.player.MediaPlayer player;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private java.util.UUID sessionUUID;
    private int stallCount;
    private long stallStartTimeMs;
    private java.lang.String startInterface;
    private long startTimeMs;
    private long totalStallDurationMs;
    private int tracksCount;

    public PlaybackSessionEventHandler(com.apple.android.music.playback.player.MediaPlayerContext r2, com.apple.android.music.playback.player.MediaPlayer r3, com.apple.android.music.playback.player.MediaPlayer.Listener r4) {
            r1 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.playerContext = r2
            r1.player = r3
            java.lang.String r3 = "PlaybackSessionEventHandler"
            r1.TAG = r3
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r4)
            r1.listener = r3
            r3 = 250(0xfa, float:3.5E-43)
            r1.MIN_SESSION_DURATION_MS = r3
            r3 = 50
            r1.MIN_SESSION_STALLING_PERIOD_MS = r3
            java.util.UUID r3 = java.util.UUID.randomUUID()
            r1.sessionUUID = r3
            long r3 = java.lang.System.currentTimeMillis()
            r1.startTimeMs = r3
            long r3 = java.lang.System.currentTimeMillis()
            r1.stallStartTimeMs = r3
            com.apple.android.music.playback.connectivity.ConnectivityChecker r2 = r2.getConnectivityChecker()
            java.lang.String r2 = r2.getNetworkType()
            r1.startInterface = r2
            return
    }

    private final void createErrorReportPayload(com.apple.android.music.playback.model.MediaPlayerException r14) {
            r13 = this;
            int r0 = r14.getType()
            java.lang.Throwable r1 = r14.getCause()
            int r2 = r13.getErrorCode(r14)
            int r3 = r13.getComponentErrorCode(r14)
            java.lang.String r4 = r13.getSourceTypeFromError(r14)
            java.lang.String r5 = r13.getSourceUrlFromError(r14)
            java.lang.String r14 = r13.getSourceIdFromError(r14)
            com.apple.android.music.playback.player.MediaPlayer r6 = r13.player
            long r6 = r6.getOnPlayerErrorPosition()
            r8 = 0
            if (r1 == 0) goto L2a
            java.lang.Throwable r9 = r1.getCause()
            goto L2b
        L2a:
            r9 = r8
        L2b:
            if (r9 == 0) goto L31
            java.lang.Throwable r8 = r9.getCause()
        L31:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r9 = java.lang.String.valueOf(r9)
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.util.UUID r10 = r13.sessionUUID
            java.util.Objects.toString(r10)
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            java.lang.String r11 = "session-id"
            java.util.UUID r12 = r13.sessionUUID     // Catch: java.lang.Exception -> La6
            kotlin.jvm.internal.l.d(r12)     // Catch: java.lang.Exception -> La6
            r10.put(r11, r12)     // Catch: java.lang.Exception -> La6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> La6
            java.lang.String r11 = "type"
            r10.put(r11, r0)     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = "cause"
            r10.put(r0, r1)     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = "inner-cause"
            r10.put(r0, r9)     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = "innermost-cause"
            r10.put(r0, r8)     // Catch: java.lang.Exception -> La6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> La6
            java.lang.String r1 = "error-code"
            r10.put(r1, r0)     // Catch: java.lang.Exception -> La6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> La6
            java.lang.String r1 = "component-error-code"
            r10.put(r1, r0)     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = "source-type"
            r10.put(r0, r4)     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = "url"
            r10.put(r0, r5)     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = "id"
            r10.put(r0, r14)     // Catch: java.lang.Exception -> La6
            java.lang.Long r14 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = "on-player-error-position"
            r10.put(r0, r14)     // Catch: java.lang.Exception -> La6
            java.lang.String r14 = "networkType"
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r13.playerContext     // Catch: java.lang.Exception -> La6
            com.apple.android.music.playback.connectivity.ConnectivityChecker r0 = r0.getConnectivityChecker()     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = r0.getNetworkType()     // Catch: java.lang.Exception -> La6
            r10.put(r14, r0)     // Catch: java.lang.Exception -> La6
            r10.toString()     // Catch: java.lang.Exception -> La6
            goto Laa
        La6:
            r14 = move-exception
            r14.toString()
        Laa:
            java.lang.ref.WeakReference<com.apple.android.music.playback.player.MediaPlayer$Listener> r13 = r13.listener
            java.lang.Object r13 = r13.get()
            com.apple.android.music.playback.player.MediaPlayer$Listener r13 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r13
            if (r13 == 0) goto Lb7
            r13.onPlaybackErrorEventData(r10)
        Lb7:
            return
    }

    private final void createEventReportPayload() {
            r8 = this;
            android.os.Bundle r0 = r8.currentAssetInfo
            if (r0 != 0) goto L8
            r8.resetStats()
            return
        L8:
            int r1 = r8.stallCount
            if (r1 != 0) goto Ld
            goto L11
        Ld:
            long r2 = r8.totalStallDurationMs
            long r4 = (long) r1
            long r2 = r2 / r4
        L11:
            java.lang.String r1 = "id"
            java.lang.String r2 = ""
            if (r0 == 0) goto L1d
            java.lang.String r0 = r0.getString(r1)
            if (r0 != 0) goto L1e
        L1d:
            r0 = r2
        L1e:
            android.os.Bundle r3 = r8.currentAssetInfo
            java.lang.String r4 = "url"
            if (r3 == 0) goto L2a
            java.lang.String r3 = r3.getString(r4)
            if (r3 != 0) goto L2b
        L2a:
            r3 = r2
        L2b:
            android.os.Bundle r5 = r8.currentAssetInfo
            if (r5 == 0) goto L39
            java.lang.String r6 = "source"
            java.lang.String r5 = r5.getString(r6)
            if (r5 != 0) goto L38
            goto L39
        L38:
            r2 = r5
        L39:
            java.util.UUID r5 = r8.sessionUUID
            java.lang.System.currentTimeMillis()
            com.apple.android.music.playback.player.MediaPlayerContext r6 = r8.playerContext
            com.apple.android.music.playback.connectivity.ConnectivityChecker r6 = r6.getConnectivityChecker()
            r6.getNetworkType()
            java.util.Objects.toString(r5)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.lang.String r6 = "session-id"
            java.util.UUID r7 = r8.sessionUUID     // Catch: java.lang.Exception -> Lcf
            kotlin.jvm.internal.l.d(r7)     // Catch: java.lang.Exception -> Lcf
            r5.put(r6, r7)     // Catch: java.lang.Exception -> Lcf
            r5.put(r1, r0)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "source-type"
            r5.put(r0, r2)     // Catch: java.lang.Exception -> Lcf
            r5.put(r4, r3)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "duration"
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lcf
            long r3 = r8.startTimeMs     // Catch: java.lang.Exception -> Lcf
            long r1 = r1 - r3
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> Lcf
            r5.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "stall-duration"
            long r1 = r8.totalStallDurationMs     // Catch: java.lang.Exception -> Lcf
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> Lcf
            r5.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "stall-count"
            int r1 = r8.stallCount     // Catch: java.lang.Exception -> Lcf
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> Lcf
            r5.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "avg-stall-duration"
            int r1 = r8.stallCount     // Catch: java.lang.Exception -> Lcf
            if (r1 != 0) goto L93
            r1 = 0
            goto L98
        L93:
            long r2 = r8.totalStallDurationMs     // Catch: java.lang.Exception -> Lcf
            long r6 = (long) r1     // Catch: java.lang.Exception -> Lcf
            long r1 = r2 / r6
        L98:
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> Lcf
            r5.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "error-count"
            int r1 = r8.errorCount     // Catch: java.lang.Exception -> Lcf
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> Lcf
            r5.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "stream-count"
            int r1 = r8.tracksCount     // Catch: java.lang.Exception -> Lcf
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> Lcf
            r5.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "interface-start"
            java.lang.String r1 = r8.startInterface     // Catch: java.lang.Exception -> Lcf
            r5.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            java.lang.String r0 = "interface-end"
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r8.playerContext     // Catch: java.lang.Exception -> Lcf
            com.apple.android.music.playback.connectivity.ConnectivityChecker r1 = r1.getConnectivityChecker()     // Catch: java.lang.Exception -> Lcf
            java.lang.String r1 = r1.getNetworkType()     // Catch: java.lang.Exception -> Lcf
            r5.put(r0, r1)     // Catch: java.lang.Exception -> Lcf
            r5.toString()     // Catch: java.lang.Exception -> Lcf
            goto Ld3
        Lcf:
            r0 = move-exception
            r0.toString()
        Ld3:
            r8.resetStats()
            java.lang.ref.WeakReference<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r8.listener
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto Lec
            java.lang.ref.WeakReference<com.apple.android.music.playback.player.MediaPlayer$Listener> r8 = r8.listener
            java.lang.Object r8 = r8.get()
            kotlin.jvm.internal.l.d(r8)
            com.apple.android.music.playback.player.MediaPlayer$Listener r8 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r8
            r8.onPlaybackSessionEventData(r5)
        Lec:
            return
    }

    private final int getComponentErrorCode(com.apple.android.music.playback.model.MediaPlayerException r1) {
            r0 = this;
            java.lang.Throwable r0 = r1.getCause()
            boolean r0 = r0 instanceof com.apple.android.music.playback.model.DrmException
            if (r0 == 0) goto L18
            java.lang.Throwable r0 = r1.getCause()
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.playback.model.DrmException"
            kotlin.jvm.internal.l.e(r0, r1)
            com.apple.android.music.playback.model.DrmException r0 = (com.apple.android.music.playback.model.DrmException) r0
            int r0 = r0.getComponentErrorCode()
            return r0
        L18:
            r0 = 0
            return r0
    }

    private final int getErrorCode(com.apple.android.music.playback.model.MediaPlayerException r2) {
            r1 = this;
            java.lang.Throwable r1 = r2.getCause()
            boolean r0 = r1 instanceof com.apple.android.music.playback.model.DrmException
            if (r0 == 0) goto L18
            java.lang.Throwable r1 = r2.getCause()
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.android.music.playback.model.DrmException"
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.playback.model.DrmException r1 = (com.apple.android.music.playback.model.DrmException) r1
            int r1 = r1.getErrorCode()
            return r1
        L18:
            boolean r0 = r1 instanceof com.apple.android.music.playback.model.AudioRendererDecoderException
            if (r0 == 0) goto L1e
            r1 = -1
            return r1
        L1e:
            boolean r1 = r1 instanceof com.apple.android.music.playback.model.AudioRendererException
            if (r1 == 0) goto L32
            java.lang.Throwable r1 = r2.getCause()
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.android.music.playback.model.AudioRendererException"
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.playback.model.AudioRendererException r1 = (com.apple.android.music.playback.model.AudioRendererException) r1
            int r1 = r1.getErrorCode()
            return r1
        L32:
            r1 = 0
            return r1
    }

    private final int getErrorType(com.apple.android.music.playback.model.MediaPlayerException r1) {
            r0 = this;
            java.lang.Throwable r0 = r1.getCause()
            boolean r1 = r0 instanceof java.io.IOException
            if (r1 == 0) goto La
            r0 = 0
            return r0
        La:
            boolean r1 = r0 instanceof java.lang.RuntimeException
            if (r1 == 0) goto L10
            r0 = 2
            return r0
        L10:
            boolean r1 = r0 instanceof java.lang.OutOfMemoryError
            if (r1 == 0) goto L16
            r0 = 4
            return r0
        L16:
            boolean r0 = r0 instanceof java.lang.Exception
            if (r0 == 0) goto L1c
            r0 = 1
            return r0
        L1c:
            r0 = -1
            return r0
    }

    private final java.lang.String getSourceIdFromCause(java.lang.Throwable r2) {
            r1 = this;
            boolean r1 = r2 instanceof com.apple.android.music.playback.model.NetworkConnectionDeniedException
            r0 = 0
            if (r1 == 0) goto L14
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r2 = (com.apple.android.music.playback.model.NetworkConnectionDeniedException) r2
            android.os.Bundle r1 = r2.getBundle()
            if (r1 == 0) goto L14
            java.lang.String r2 = "id"
            java.lang.String r1 = r1.getString(r2)
            return r1
        L14:
            return r0
    }

    private final java.lang.String getSourceIdFromError(com.apple.android.music.playback.model.MediaPlayerException r3) {
            r2 = this;
            java.util.Map r0 = r3.getExtraParams()
            if (r0 == 0) goto L12
            java.lang.String r1 = "id"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L11
            goto L12
        L11:
            return r0
        L12:
            java.lang.Throwable r3 = r3.getCause()
            java.lang.String r2 = r2.getSourceIdFromCause(r3)
            if (r2 != 0) goto L1e
            java.lang.String r2 = ""
        L1e:
            return r2
    }

    private final java.lang.String getSourceTypeFromCause(java.lang.Throwable r2) {
            r1 = this;
            boolean r1 = r2 instanceof com.apple.android.music.playback.model.NetworkConnectionDeniedException
            r0 = 0
            if (r1 == 0) goto L14
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r2 = (com.apple.android.music.playback.model.NetworkConnectionDeniedException) r2
            android.os.Bundle r1 = r2.getBundle()
            if (r1 == 0) goto L14
            java.lang.String r2 = "source"
            java.lang.String r1 = r1.getString(r2)
            return r1
        L14:
            return r0
    }

    private final java.lang.String getSourceTypeFromError(com.apple.android.music.playback.model.MediaPlayerException r3) {
            r2 = this;
            java.util.Map r0 = r3.getExtraParams()
            if (r0 == 0) goto L12
            java.lang.String r1 = "source"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L11
            goto L12
        L11:
            return r0
        L12:
            java.lang.Throwable r3 = r3.getCause()
            java.lang.String r2 = r2.getSourceTypeFromCause(r3)
            if (r2 != 0) goto L1e
            java.lang.String r2 = "unknown"
        L1e:
            return r2
    }

    private final java.lang.String getSourceUrlFromCause(java.lang.Throwable r2) {
            r1 = this;
            boolean r1 = r2 instanceof com.apple.android.music.playback.model.NetworkConnectionDeniedException
            r0 = 0
            if (r1 == 0) goto L14
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r2 = (com.apple.android.music.playback.model.NetworkConnectionDeniedException) r2
            android.os.Bundle r1 = r2.getBundle()
            if (r1 == 0) goto L14
            java.lang.String r2 = "url"
            java.lang.String r1 = r1.getString(r2)
            return r1
        L14:
            return r0
    }

    private final java.lang.String getSourceUrlFromError(com.apple.android.music.playback.model.MediaPlayerException r3) {
            r2 = this;
            java.util.Map r0 = r3.getExtraParams()
            if (r0 == 0) goto L12
            java.lang.String r1 = "url"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L11
            goto L12
        L11:
            return r0
        L12:
            java.lang.Throwable r3 = r3.getCause()
            java.lang.String r2 = r2.getSourceUrlFromCause(r3)
            if (r2 != 0) goto L1e
            java.lang.String r2 = ""
        L1e:
            return r2
    }

    private final void maybeCreateReport() {
            r4 = this;
            java.util.UUID r0 = r4.sessionUUID
            if (r0 == 0) goto L16
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r4.startTimeMs
            long r0 = r0 - r2
            int r2 = r4.MIN_SESSION_DURATION_MS
            long r2 = (long) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L16
            r4.createEventReportPayload()
            return
        L16:
            java.util.UUID r4 = r4.sessionUUID
            java.lang.System.currentTimeMillis()
            java.util.Objects.toString(r4)
            return
    }

    private final void resetStats() {
            r2 = this;
            java.util.UUID r0 = java.util.UUID.randomUUID()
            r2.sessionUUID = r0
            java.util.Objects.toString(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.startTimeMs = r0
            long r0 = java.lang.System.currentTimeMillis()
            r2.stallStartTimeMs = r0
            r0 = 0
            r2.totalStallDurationMs = r0
            r0 = 0
            r2.stallCount = r0
            r2.errorCount = r0
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r2.playerContext
            com.apple.android.music.playback.connectivity.ConnectivityChecker r1 = r1.getConnectivityChecker()
            java.lang.String r1 = r1.getNetworkType()
            r2.startInterface = r1
            r2.tracksCount = r0
            r2.hasPlaybackStarted = r0
            r0 = 0
            r2.currentAssetInfo = r0
            r2.currentQueueItem = r0
            return
    }

    public final com.apple.android.music.playback.player.MediaPlayer getPlayer() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            return r0
    }

    public final com.apple.android.music.playback.player.MediaPlayerContext getPlayerContext() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r0.playerContext
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onAvailableTracksChanged(com.apple.android.music.playback.player.MediaPlayer r6, java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r7) {
            r5 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "tracks"
            kotlin.jvm.internal.l.g(r7, r0)
            int r0 = r7.size()
            r5.tracksCount = r0
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r6.getCurrentItem()
            r7.size()
            if (r0 == 0) goto L1c
            r0.getPlaybackQueueId()
        L1c:
            int r7 = r5.tracksCount
            if (r7 <= 0) goto L3d
            if (r0 == 0) goto L3d
            com.apple.android.music.playback.model.PlayerQueueItem r7 = r5.currentQueueItem
            if (r7 == 0) goto L35
            if (r7 == 0) goto L35
            long r1 = r7.getPlaybackQueueId()
            long r3 = r0.getPlaybackQueueId()
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 != 0) goto L35
            return
        L35:
            r5.currentQueueItem = r0
            android.os.Bundle r6 = r6.getCurrentMediaAssetInfo()
            r5.currentAssetInfo = r6
        L3d:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onBufferingStateChanged(com.apple.android.music.playback.player.MediaPlayer r3, boolean r4) {
            r2 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r3 = r2.hasPlaybackStarted
            if (r3 == 0) goto L3a
            if (r4 == 0) goto L18
            int r3 = r2.stallCount
            int r3 = r3 + 1
            r2.stallCount = r3
            long r3 = java.lang.System.currentTimeMillis()
            r2.stallStartTimeMs = r3
            return
        L18:
            int r3 = r2.stallCount
            if (r3 == 0) goto L3a
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r2.stallStartTimeMs
            long r3 = r3 - r0
            int r0 = r2.MIN_SESSION_STALLING_PERIOD_MS
            long r0 = (long) r0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L34
            long r0 = r2.totalStallDurationMs
            long r0 = r0 + r3
            r2.totalStallDurationMs = r0
            int r2 = r2.stallCount
            long r2 = (long) r2
            long r0 = r0 / r2
            return
        L34:
            int r3 = r2.stallCount
            int r3 = r3 + (-1)
            r2.stallCount = r3
        L3a:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onItemEnded(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.model.PlayerQueueItem r2, long r3) {
            r0 = this;
            java.lang.String r3 = "player"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r1 = "queueItem"
            kotlin.jvm.internal.l.g(r2, r1)
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r2.getItem()
            r1.getTitle()
            r2.getPlaybackQueueId()
            r0.maybeCreateReport()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onMetadataUpdated(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.model.PlayerQueueItem r2) {
            r0 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "currentItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r2.getItem()
            r0.getTitle()
            r2.getPlaybackQueueId()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackIndexChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, int r3) {
            r0 = this;
            java.lang.String r2 = "player"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.maybeCreateReport()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackMetadataChanged(com.apple.android.music.playback.player.MediaPlayer r1, java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r2) {
            r0 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "metadataItems"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.size()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.queue.PlaybackModeContainer r2) {
            r0 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r1, r0)
            if (r2 == 0) goto La
            r2.getContinuousPlaybackMode()
        La:
            if (r2 == 0) goto Lf
            r2.getRepeatMode()
        Lf:
            if (r2 == 0) goto L14
            r2.getShuffleMode()
        L14:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackQueueChanged(com.apple.android.music.playback.player.MediaPlayer r1, java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r2) {
            r0 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "queueItems"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.size()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackQueueItemsAdded(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r2) {
            r0 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "playbackQueueItemsAdded"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.getInsertionType()
            r2.getContainerType()
            r2.getItemType()
            r2.getInsertionNotificationMode()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackRepeatModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2) {
            r0 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackShuffleModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2) {
            r0 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackStateChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, int r3) {
            r0 = this;
            java.lang.String r2 = "player"
            kotlin.jvm.internal.l.g(r1, r2)
            boolean r1 = r0.hasPlaybackStarted
            if (r1 != 0) goto Le
            r1 = 1
            if (r3 != r1) goto Le
            r0.hasPlaybackStarted = r1
        Le:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackStateUpdated(com.apple.android.music.playback.player.MediaPlayer r1) {
            r0 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.getPlaybackState()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlayerError(com.apple.android.music.playback.player.MediaPlayer r2, com.apple.android.music.playback.model.MediaPlayerException r3) {
            r1 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "error"
            kotlin.jvm.internal.l.g(r3, r2)
            r3.getMessage()
            java.lang.Throwable r2 = r3.getCause()
            boolean r2 = r2 instanceof com.apple.android.music.playback.model.PlaybackQueueReplaceException
            if (r2 == 0) goto L16
            return
        L16:
            int r2 = r1.errorCount
            int r2 = r2 + 1
            r1.errorCount = r2
            r1.createErrorReportPayload(r3)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onSeekBegin(com.apple.android.music.playback.player.MediaPlayer r1, long r2, long r4) {
            r0 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onSeekEnd(com.apple.android.music.playback.player.MediaPlayer r1, long r2, long r4) {
            r0 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.SkipInProgressListener
    public void onSkipInProgress(int r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onVideoSizeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, int r3, float r4) {
            r0 = this;
            java.lang.String r0 = "player"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }
}
