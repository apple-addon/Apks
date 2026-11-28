package com.apple.android.music.playback.reporting.performance;

import android.os.Bundle;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.AudioRendererDecoderException;
import com.apple.android.music.playback.model.AudioRendererException;
import com.apple.android.music.playback.model.DrmException;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.playback.model.NetworkConnectionDeniedException;
import com.apple.android.music.playback.model.PlaybackQueueReplaceException;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.player.MediaPlayer;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.metadata.MetadataItem;
import com.apple.android.music.playback.queue.PlaybackModeContainer;
import com.apple.android.music.playback.queue.PlaybackQueueItemsAdded;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\tJ \u0010'\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u0014H\u0016J\u0010\u0010+\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010,\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\"H\u0016J \u0010.\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u0014H\u0016J\u0018\u00101\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u00102\u001a\u00020$H\u0016J\u001e\u00103\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\f\u00104\u001a\b\u0012\u0004\u0012\u00020605H\u0016J\u001e\u00107\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\f\u00108\u001a\b\u0012\u0004\u0012\u00020$09H\u0016J\u0018\u0010:\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010;\u001a\u00020<H\u0016J \u0010=\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020\u001aH\u0016J\u0018\u0010@\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010A\u001a\u00020BH\u0016J\u001a\u0010C\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u0018\u0010F\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u0014H\u0016J\u0018\u0010H\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u0014H\u0016J\u001e\u0010J\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010K\u001a\b\u0012\u0004\u0012\u00020L09H\u0016J \u0010M\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020\u001aH\u0016J \u0010P\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020\u001aH\u0016J(\u0010Q\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\u00142\u0006\u0010T\u001a\u00020UH\u0016J\u0010\u0010V\u001a\u00020(2\u0006\u0010W\u001a\u00020\u0014H\u0016J\b\u0010X\u001a\u00020(H\u0002J\b\u0010Y\u001a\u00020(H\u0002J\b\u0010Z\u001a\u00020(H\u0002J\u0010\u0010[\u001a\u00020(2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010\\\u001a\u00020\u00142\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010]\u001a\u00020\u00142\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010^\u001a\u00020\u00142\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010_\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010`\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010a\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020BH\u0002J\u0014\u0010b\u001a\u0004\u0018\u00010\u000f2\b\u0010c\u001a\u0004\u0018\u00010dH\u0002J\u0014\u0010e\u001a\u0004\u0018\u00010\u000f2\b\u0010c\u001a\u0004\u0018\u00010dH\u0002J\u0014\u0010f\u001a\u0004\u0018\u00010\u000f2\b\u0010c\u001a\u0004\u0018\u00010dH\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u0018\u0010\u0016\u001a\n \u0010*\u0004\u0018\u00010\u00170\u0017X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006g"}, m26487d2 = {"Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;", "Lcom/apple/android/music/playback/player/MediaPlayer$Listener;", "Lcom/apple/android/music/playback/player/MediaPlayer$SkipInProgressListener;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "player", "Lcom/apple/android/music/playback/player/MediaPlayer;", "listener", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V", "getPlayerContext", "()Lcom/apple/android/music/playback/player/MediaPlayerContext;", "getPlayer", "()Lcom/apple/android/music/playback/player/MediaPlayer;", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "MIN_SESSION_DURATION_MS", "", "MIN_SESSION_STALLING_PERIOD_MS", "sessionUUID", "Ljava/util/UUID;", "Ljava/util/UUID;", "startTimeMs", "", "stallStartTimeMs", "totalStallDurationMs", "stallCount", "errorCount", "startInterface", "tracksCount", "hasPlaybackStarted", "", "currentQueueItem", "Lcom/apple/android/music/playback/model/PlayerQueueItem;", "currentAssetInfo", "Landroid/os/Bundle;", "onPlaybackStateChanged", "", "previousState", "currentState", "onPlaybackStateUpdated", "onBufferingStateChanged", "buffering", "onPlaybackIndexChanged", "previousIndex", "currentIndex", "onMetadataUpdated", "currentItem", "onAvailableTracksChanged", "tracks", "", "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "onPlaybackQueueChanged", "queueItems", "", "onPlaybackQueueItemsAdded", "playbackQueueItemsAdded", "Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;", "onItemEnded", "queueItem", "endPosition", "onPlayerError", "error", "Lcom/apple/android/music/playback/model/MediaPlayerException;", "onPlaybackModeChanged", "playbackModeContainer", "Lcom/apple/android/music/playback/queue/PlaybackModeContainer;", "onPlaybackRepeatModeChanged", "currentRepeatMode", "onPlaybackShuffleModeChanged", "currentShuffleMode", "onPlaybackMetadataChanged", "metadataItems", "Lcom/apple/android/music/playback/player/metadata/MetadataItem;", "onSeekBegin", "seekStartPosition", "seekEndPosition", "onSeekEnd", "onVideoSizeChanged", "videoWidth", "videoHeight", "videoPixelAspectRatio", "", "onSkipInProgress", "delta", "resetStats", "maybeCreateReport", "createEventReportPayload", "createErrorReportPayload", "getErrorType", "getErrorCode", "getComponentErrorCode", "getSourceTypeFromError", "getSourceUrlFromError", "getSourceIdFromError", "getSourceTypeFromCause", "cause", "", "getSourceUrlFromCause", "getSourceIdFromCause", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaybackSessionEventHandler implements MediaPlayer.Listener, MediaPlayer.SkipInProgressListener {
    private final int MIN_SESSION_DURATION_MS;
    private final int MIN_SESSION_STALLING_PERIOD_MS;
    private final String TAG;
    private Bundle currentAssetInfo;
    private PlayerQueueItem currentQueueItem;
    private int errorCount;
    private boolean hasPlaybackStarted;
    private final WeakReference<MediaPlayer.Listener> listener;
    private final MediaPlayer player;
    private final MediaPlayerContext playerContext;
    private UUID sessionUUID;
    private int stallCount;
    private long stallStartTimeMs;
    private String startInterface;
    private long startTimeMs;
    private long totalStallDurationMs;
    private int tracksCount;

    public PlaybackSessionEventHandler(MediaPlayerContext playerContext, MediaPlayer player, MediaPlayer.Listener listener) {
        C19981l.m26525g(playerContext, "playerContext");
        C19981l.m26525g(player, "player");
        C19981l.m26525g(listener, "listener");
        this.playerContext = playerContext;
        this.player = player;
        this.TAG = "PlaybackSessionEventHandler";
        this.listener = new WeakReference<>(listener);
        this.MIN_SESSION_DURATION_MS = C13449BR.isSeeAllInvisible;
        this.MIN_SESSION_STALLING_PERIOD_MS = 50;
        this.sessionUUID = UUID.randomUUID();
        this.startTimeMs = System.currentTimeMillis();
        this.stallStartTimeMs = System.currentTimeMillis();
        this.startInterface = playerContext.getConnectivityChecker().getNetworkType();
    }

    private final void createErrorReportPayload(MediaPlayerException error) {
        int type = error.getType();
        Throwable cause = error.getCause();
        int errorCode = getErrorCode(error);
        int componentErrorCode = getComponentErrorCode(error);
        String sourceTypeFromError = getSourceTypeFromError(error);
        String sourceUrlFromError = getSourceUrlFromError(error);
        String sourceIdFromError = getSourceIdFromError(error);
        long onPlayerErrorPosition = this.player.getOnPlayerErrorPosition();
        Throwable cause2 = cause != null ? cause.getCause() : null;
        Throwable cause3 = cause2 != null ? cause2.getCause() : null;
        String strValueOf = String.valueOf(cause);
        String strValueOf2 = String.valueOf(cause2);
        String strValueOf3 = String.valueOf(cause3);
        Objects.toString(this.sessionUUID);
        HashMap map = new HashMap();
        try {
            UUID uuid = this.sessionUUID;
            C19981l.m26522d(uuid);
            map.put("session-id", uuid);
            map.put("type", Integer.valueOf(type));
            map.put("cause", strValueOf);
            map.put("inner-cause", strValueOf2);
            map.put("innermost-cause", strValueOf3);
            map.put("error-code", Integer.valueOf(errorCode));
            map.put("component-error-code", Integer.valueOf(componentErrorCode));
            map.put("source-type", sourceTypeFromError);
            map.put("url", sourceUrlFromError);
            map.put("id", sourceIdFromError);
            map.put("on-player-error-position", Long.valueOf(onPlayerErrorPosition));
            map.put("networkType", this.playerContext.getConnectivityChecker().getNetworkType());
            map.toString();
        } catch (Exception e10) {
            e10.toString();
        }
        MediaPlayer.Listener listener = this.listener.get();
        if (listener != null) {
            listener.onPlaybackErrorEventData(map);
        }
    }

    private final void createEventReportPayload() {
        String string;
        String string2;
        String string3;
        Bundle bundle = this.currentAssetInfo;
        if (bundle == null) {
            resetStats();
            return;
        }
        int i10 = this.stallCount;
        if (i10 != 0) {
            long j10 = this.totalStallDurationMs / ((long) i10);
        }
        String str = "";
        if (bundle == null || (string = bundle.getString("id")) == null) {
            string = "";
        }
        Bundle bundle2 = this.currentAssetInfo;
        if (bundle2 == null || (string2 = bundle2.getString("url")) == null) {
            string2 = "";
        }
        Bundle bundle3 = this.currentAssetInfo;
        if (bundle3 != null && (string3 = bundle3.getString("source")) != null) {
            str = string3;
        }
        UUID uuid = this.sessionUUID;
        System.currentTimeMillis();
        this.playerContext.getConnectivityChecker().getNetworkType();
        Objects.toString(uuid);
        HashMap map = new HashMap();
        try {
            UUID uuid2 = this.sessionUUID;
            C19981l.m26522d(uuid2);
            map.put("session-id", uuid2);
            map.put("id", string);
            map.put("source-type", str);
            map.put("url", string2);
            map.put("duration", Long.valueOf(System.currentTimeMillis() - this.startTimeMs));
            map.put("stall-duration", Long.valueOf(this.totalStallDurationMs));
            map.put("stall-count", Integer.valueOf(this.stallCount));
            int i11 = this.stallCount;
            map.put("avg-stall-duration", Long.valueOf(i11 == 0 ? 0L : this.totalStallDurationMs / ((long) i11)));
            map.put("error-count", Integer.valueOf(this.errorCount));
            map.put("stream-count", Integer.valueOf(this.tracksCount));
            map.put("interface-start", this.startInterface);
            map.put("interface-end", this.playerContext.getConnectivityChecker().getNetworkType());
            map.toString();
        } catch (Exception e10) {
            e10.toString();
        }
        resetStats();
        if (this.listener.get() != null) {
            MediaPlayer.Listener listener = this.listener.get();
            C19981l.m26522d(listener);
            listener.onPlaybackSessionEventData(map);
        }
    }

    private final int getComponentErrorCode(MediaPlayerException error) {
        if (!(error.getCause() instanceof DrmException)) {
            return 0;
        }
        Throwable cause = error.getCause();
        C19981l.m26523e(cause, "null cannot be cast to non-null type com.apple.android.music.playback.model.DrmException");
        return ((DrmException) cause).getComponentErrorCode();
    }

    private final int getErrorCode(MediaPlayerException error) {
        Throwable cause = error.getCause();
        if (cause instanceof DrmException) {
            Throwable cause2 = error.getCause();
            C19981l.m26523e(cause2, "null cannot be cast to non-null type com.apple.android.music.playback.model.DrmException");
            return ((DrmException) cause2).getErrorCode();
        }
        if (cause instanceof AudioRendererDecoderException) {
            return -1;
        }
        if (!(cause instanceof AudioRendererException)) {
            return 0;
        }
        Throwable cause3 = error.getCause();
        C19981l.m26523e(cause3, "null cannot be cast to non-null type com.apple.android.music.playback.model.AudioRendererException");
        return ((AudioRendererException) cause3).getErrorCode();
    }

    private final int getErrorType(MediaPlayerException error) {
        Throwable cause = error.getCause();
        if (cause instanceof IOException) {
            return 0;
        }
        if (cause instanceof RuntimeException) {
            return 2;
        }
        if (cause instanceof OutOfMemoryError) {
            return 4;
        }
        return cause instanceof Exception ? 1 : -1;
    }

    private final String getSourceIdFromCause(Throwable cause) {
        Bundle bundle;
        if (!(cause instanceof NetworkConnectionDeniedException) || (bundle = ((NetworkConnectionDeniedException) cause).getBundle()) == null) {
            return null;
        }
        return bundle.getString("id");
    }

    private final String getSourceIdFromError(MediaPlayerException error) {
        String str;
        Map<String, String> extraParams = error.getExtraParams();
        if (extraParams != null && (str = extraParams.get("id")) != null) {
            return str;
        }
        String sourceIdFromCause = getSourceIdFromCause(error.getCause());
        return sourceIdFromCause == null ? "" : sourceIdFromCause;
    }

    private final String getSourceTypeFromCause(Throwable cause) {
        Bundle bundle;
        if (!(cause instanceof NetworkConnectionDeniedException) || (bundle = ((NetworkConnectionDeniedException) cause).getBundle()) == null) {
            return null;
        }
        return bundle.getString("source");
    }

    private final String getSourceTypeFromError(MediaPlayerException error) {
        String str;
        Map<String, String> extraParams = error.getExtraParams();
        if (extraParams != null && (str = extraParams.get("source")) != null) {
            return str;
        }
        String sourceTypeFromCause = getSourceTypeFromCause(error.getCause());
        return sourceTypeFromCause == null ? PlaybackSource.UNKNOWN : sourceTypeFromCause;
    }

    private final String getSourceUrlFromCause(Throwable cause) {
        Bundle bundle;
        if (!(cause instanceof NetworkConnectionDeniedException) || (bundle = ((NetworkConnectionDeniedException) cause).getBundle()) == null) {
            return null;
        }
        return bundle.getString("url");
    }

    private final String getSourceUrlFromError(MediaPlayerException error) {
        String str;
        Map<String, String> extraParams = error.getExtraParams();
        if (extraParams != null && (str = extraParams.get("url")) != null) {
            return str;
        }
        String sourceUrlFromCause = getSourceUrlFromCause(error.getCause());
        return sourceUrlFromCause == null ? "" : sourceUrlFromCause;
    }

    private final void maybeCreateReport() {
        if (this.sessionUUID != null && System.currentTimeMillis() - this.startTimeMs > this.MIN_SESSION_DURATION_MS) {
            createEventReportPayload();
            return;
        }
        UUID uuid = this.sessionUUID;
        System.currentTimeMillis();
        Objects.toString(uuid);
    }

    private final void resetStats() {
        UUID uuidRandomUUID = UUID.randomUUID();
        this.sessionUUID = uuidRandomUUID;
        Objects.toString(uuidRandomUUID);
        this.startTimeMs = System.currentTimeMillis();
        this.stallStartTimeMs = System.currentTimeMillis();
        this.totalStallDurationMs = 0L;
        this.stallCount = 0;
        this.errorCount = 0;
        this.startInterface = this.playerContext.getConnectivityChecker().getNetworkType();
        this.tracksCount = 0;
        this.hasPlaybackStarted = false;
        this.currentAssetInfo = null;
        this.currentQueueItem = null;
    }

    public final MediaPlayer getPlayer() {
        return this.player;
    }

    public final MediaPlayerContext getPlayerContext() {
        return this.playerContext;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onAvailableTracksChanged(MediaPlayer player, Set<MediaPlayerTrackInfo> tracks) {
        C19981l.m26525g(player, "player");
        C19981l.m26525g(tracks, "tracks");
        this.tracksCount = tracks.size();
        PlayerQueueItem currentItem = player.getCurrentItem();
        tracks.size();
        if (currentItem != null) {
            currentItem.getPlaybackQueueId();
        }
        if (this.tracksCount <= 0 || currentItem == null) {
            return;
        }
        PlayerQueueItem playerQueueItem = this.currentQueueItem;
        if (playerQueueItem == null || playerQueueItem == null || playerQueueItem.getPlaybackQueueId() != currentItem.getPlaybackQueueId()) {
            this.currentQueueItem = currentItem;
            this.currentAssetInfo = player.getCurrentMediaAssetInfo();
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onBufferingStateChanged(MediaPlayer player, boolean buffering) {
        C19981l.m26525g(player, "player");
        if (this.hasPlaybackStarted) {
            if (buffering) {
                this.stallCount++;
                this.stallStartTimeMs = System.currentTimeMillis();
            } else if (this.stallCount != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.stallStartTimeMs;
                if (jCurrentTimeMillis < this.MIN_SESSION_STALLING_PERIOD_MS) {
                    this.stallCount--;
                    return;
                }
                long j10 = this.totalStallDurationMs + jCurrentTimeMillis;
                this.totalStallDurationMs = j10;
                long j11 = j10 / ((long) this.stallCount);
            }
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onItemEnded(MediaPlayer player, PlayerQueueItem queueItem, long endPosition) {
        C19981l.m26525g(player, "player");
        C19981l.m26525g(queueItem, "queueItem");
        queueItem.getItem().getTitle();
        queueItem.getPlaybackQueueId();
        maybeCreateReport();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onMetadataUpdated(MediaPlayer player, PlayerQueueItem currentItem) {
        C19981l.m26525g(player, "player");
        C19981l.m26525g(currentItem, "currentItem");
        currentItem.getItem().getTitle();
        currentItem.getPlaybackQueueId();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackIndexChanged(MediaPlayer player, int previousIndex, int currentIndex) {
        C19981l.m26525g(player, "player");
        maybeCreateReport();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackMetadataChanged(MediaPlayer player, List<MetadataItem> metadataItems) {
        C19981l.m26525g(player, "player");
        C19981l.m26525g(metadataItems, "metadataItems");
        metadataItems.size();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackModeChanged(MediaPlayer player, PlaybackModeContainer playbackModeContainer) {
        C19981l.m26525g(player, "player");
        if (playbackModeContainer != null) {
            playbackModeContainer.getContinuousPlaybackMode();
        }
        if (playbackModeContainer != null) {
            playbackModeContainer.getRepeatMode();
        }
        if (playbackModeContainer != null) {
            playbackModeContainer.getShuffleMode();
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackQueueChanged(MediaPlayer player, List<PlayerQueueItem> queueItems) {
        C19981l.m26525g(player, "player");
        C19981l.m26525g(queueItems, "queueItems");
        queueItems.size();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackQueueItemsAdded(MediaPlayer player, PlaybackQueueItemsAdded playbackQueueItemsAdded) {
        C19981l.m26525g(player, "player");
        C19981l.m26525g(playbackQueueItemsAdded, "playbackQueueItemsAdded");
        playbackQueueItemsAdded.getInsertionType();
        playbackQueueItemsAdded.getContainerType();
        playbackQueueItemsAdded.getItemType();
        playbackQueueItemsAdded.getInsertionNotificationMode();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackRepeatModeChanged(MediaPlayer player, int currentRepeatMode) {
        C19981l.m26525g(player, "player");
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackShuffleModeChanged(MediaPlayer player, int currentShuffleMode) {
        C19981l.m26525g(player, "player");
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackStateChanged(MediaPlayer player, int previousState, int currentState) {
        C19981l.m26525g(player, "player");
        if (this.hasPlaybackStarted || currentState != 1) {
            return;
        }
        this.hasPlaybackStarted = true;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackStateUpdated(MediaPlayer player) {
        C19981l.m26525g(player, "player");
        player.getPlaybackState();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlayerError(MediaPlayer player, MediaPlayerException error) {
        C19981l.m26525g(player, "player");
        C19981l.m26525g(error, "error");
        error.getMessage();
        if (error.getCause() instanceof PlaybackQueueReplaceException) {
            return;
        }
        this.errorCount++;
        createErrorReportPayload(error);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onSeekBegin(MediaPlayer player, long seekStartPosition, long seekEndPosition) {
        C19981l.m26525g(player, "player");
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onSeekEnd(MediaPlayer player, long seekStartPosition, long seekEndPosition) {
        C19981l.m26525g(player, "player");
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onVideoSizeChanged(MediaPlayer player, int videoWidth, int videoHeight, float videoPixelAspectRatio) {
        C19981l.m26525g(player, "player");
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.SkipInProgressListener
    public void onSkipInProgress(int delta) {
    }
}
