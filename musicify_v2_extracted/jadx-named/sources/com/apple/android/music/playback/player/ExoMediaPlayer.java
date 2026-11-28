package com.apple.android.music.playback.player;

import android.content.Context;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import android.webkit.URLUtil;
import com.apple.android.music.playback.drm.PlayerDrmManager;
import com.apple.android.music.playback.drm.exceptions.DrmCertificateException;
import com.apple.android.music.playback.drm.exceptions.DrmInitializationException;
import com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;
import com.apple.android.music.playback.foothill.FootHillContextProviderImpl;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.model.AudioRendererException;
import com.apple.android.music.playback.model.DownloadedDRMException;
import com.apple.android.music.playback.model.DownloadedRendererException;
import com.apple.android.music.playback.model.DrmException;
import com.apple.android.music.playback.model.ErrorConditionException;
import com.apple.android.music.playback.model.MediaAssetCacheInfo;
import com.apple.android.music.playback.model.MediaAssetCacheInfoList;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.model.MediaAssetNotFoundException;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.playback.model.NetworkConnectionDeniedException;
import com.apple.android.music.playback.model.PlaybackInitiationMode;
import com.apple.android.music.playback.model.PlaybackLeaseException;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.model.PlayerTimedTextItem;
import com.apple.android.music.playback.model.UnhandledDialogException;
import com.apple.android.music.playback.player.cache.MediaAssetCacheManager;
import com.apple.android.music.playback.player.cache.MediaAssetDownloadManager;
import com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackCache;
import com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl;
import com.apple.android.music.playback.player.mediasource.AssetFlavorSelector;
import com.apple.android.music.playback.player.mediasource.AssetRequestCallback;
import com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener;
import com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager;
import com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager;
import com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource;
import com.apple.android.music.playback.player.metadata.MetadataHandler;
import com.apple.android.music.playback.player.metadata.MetadataItem;
import com.apple.android.music.playback.player.text.TextHandler;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.playback.processors.VocalsAudioProcessor;
import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.playback.queue.PlaybackModeContainer;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemsAdded;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.apple.android.music.playback.queue.PlaybackQueueUpdate;
import com.apple.android.music.playback.renderer.SVAudioRendererV2;
import com.apple.android.music.playback.renderer.SVMediaCodecAudioRenderer;
import com.apple.android.music.playback.reporting.PlayActivityEventBuilder;
import com.apple.android.music.playback.util.HandlerUtil;
import com.apple.android.music.playback.util.MediaPlayerUtil;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.android.music.ttml.C15349f;
import com.google.android.exoplayer2.AudioFadeControl;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.IllegalSeekPositionException;
import com.google.android.exoplayer2.LoadControl;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.appleextersion.CorruptedFileException;
import com.google.android.exoplayer2.audio.AudioCapabilities;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.audio.MediaCodecAudioRenderer;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.appledrm.DrmManager;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.metadata.MetadataRenderer;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.SubtitleDecoderFactory;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.text.TextRenderer;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.video.MediaCodecVideoRenderer;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p000A.C0002c;
import p032Ba.C0290M;
import p149Gj.C1708A;
import p196J4.C2802w1;
import p306Oc.C4446c;
import p603dc.C18088c;
import p882ta.C23306b;
import ua.C23435a;
import ua.C23437c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class ExoMediaPlayer implements MediaPlayer, Player.EventListener, PlaybackQueueManager.Listener, AudioRendererEventListener, VideoRendererEventListener, MetadataHandler.Listener, TextHandler.Listener, Handler.Callback, PlaybackLeaseManager.Listener, MediaSourcePrepareListener, MediaAssetCacheManager.UpdatedListener, MediaPlayerContext.Listener, AssetRequestCallback {
    private static final int MESSAGE_NOTIFY_AUDIO_VARIANT_CHANGED = 27;
    private static final int MESSAGE_NOTIFY_AVAILABLE_TRACKS_CHANGED = 16;
    private static final int MESSAGE_NOTIFY_BUFFERING_STATE_CHANGED = 5;
    private static final int MESSAGE_NOTIFY_CURRENT_METADATA_UPDATED = 12;
    private static final int MESSAGE_NOTIFY_DEVICE_WITH_LOWER_SAMPLE_RATE = 28;
    private static final int MESSAGE_NOTIFY_ITEM_ENDED = 10;
    private static final int MESSAGE_NOTIFY_MEDIA_ASSET_CACHE_SCAN_COMPLETED = 31;
    private static final int MESSAGE_NOTIFY_MEDIA_ASSET_CACHE_UPDATED = 30;
    private static final int MESSAGE_NOTIFY_MEDIA_ASSET_CACHE_UPDATED_READY = 29;
    private static final int MESSAGE_NOTIFY_MODE_CHANGED = 26;
    private static final int MESSAGE_NOTIFY_PLAYBACK_INDEX_CHANGED = 4;
    private static final int MESSAGE_NOTIFY_PLAYBACK_METADATA_CHANGED = 11;
    private static final int MESSAGE_NOTIFY_PLAYBACK_STATE_CHANGED = 1;
    private static final int MESSAGE_NOTIFY_PLAYBACK_STATE_UPDATED = 2;
    private static final int MESSAGE_NOTIFY_PLAYER_ERROR = 3;
    private static final int MESSAGE_NOTIFY_QUEUE_CHANGED = 6;
    private static final int MESSAGE_NOTIFY_QUEUE_ITEMS_ADDED = 7;
    private static final int MESSAGE_NOTIFY_READY_TO_ADD_CONTINUOUS_PROVIDER = 18;
    private static final int MESSAGE_NOTIFY_REPEAT_MODE_CHANGED = 8;
    private static final int MESSAGE_NOTIFY_SEEK_BEGIN = 14;
    private static final int MESSAGE_NOTIFY_SEEK_END = 15;
    private static final int MESSAGE_NOTIFY_SHUFFLE_MODE_CHANGED = 9;
    private static final int MESSAGE_NOTIFY_TIMED_TEXT_OUTPUT = 17;
    private static final int MESSAGE_NOTIFY_VIDEO_SIZE_CHANGED = 13;
    private static final int MESSAGE_NOTIFY_VOCAL_ATTENUATION_MODE_CHANGED = 32;
    private static final int MESSAGE_REPORT_DOWNLOAD_EVENT = 23;
    private static final int MESSAGE_REPORT_DRM_ERROR = 20;
    private static final int MESSAGE_REPORT_PLAYBACK_EVENT = 22;
    private static final int MESSAGE_REPORT_RENDERER_ERROR = 21;
    private static final int MESSAGE_RESET_QUEUE = 19;
    private static final float PLAYBACK_RATE_STOPPED = 0.0f;
    private static final String TAG = "MediaPlayer";
    private final PlaybackAssetRequestManager assetRequestManager;
    private final int audioRendererCount;
    private float audioVolume;
    private final Set<MediaPlayerTrackInfo> availableTracks;
    private final BandwidthMeter bandwidthMonitor;
    private long currentItemEndPosition;
    private boolean currentItemHasPlayed;
    private volatile PlayerQueueItem currentQueueItem;
    private volatile boolean currentWindowDynamic;
    private volatile boolean currentWindowSeekable;
    private final PlayerDataSourceFactory dataSourceFactory;
    private final MediaAssetDownloadManager downloadManager;
    private final DrmManager drmManager;
    private final Handler eventHandler;
    private final AudioFadeControl fadeControl;
    private final AudioFadeControl.AudioFadeTransition fadeInTransition;
    private final AudioFadeControl.AudioFadeTransition fadeOutTransition;
    private PlayerMediaItemPositionProvider itemPositionProvider;
    private LastExceptionInfo lastExceptionInfo;
    private final PlaybackLeaseManager leaseManager;
    private final Set<MediaPlayer.Listener> listeners;
    private boolean mediaAssetCacheScanCompleted;
    private boolean mediaAssetCacheUpdateWhenReady;
    private PlaybackQueueMediaSource mediaSource;
    private final MetadataHandler metadataHandler;
    private long onPlayerErrorPosition;
    private int pauseReason;
    private final MediaAssetCacheInfoList pendingMediaAssetCacheInfoList;
    private long pendingSeekEndPosition;
    private long pendingSeekPosition;
    private long pendingSeekStartPosition;
    private boolean playWhenQueuePrepared;
    private volatile boolean playWhenReady;
    private final PlaybackEventControl playbackEventControl;
    private volatile long playbackQueueId;
    private final PlaybackQueueManager playbackQueueManager;
    private int playbackRetryCount;
    private volatile int playbackState;
    private volatile int playbackWindowCount;
    private volatile int playbackWindowIndex;
    private final ExoPlayer player;
    private final MediaPlayerContext playerContext;
    private HashMap<Long, Bundle> queueIdToAssetInfo;
    private final Renderer[] renderers;
    private long savedPlaybackPosition;
    private final MediaAssetCacheInfoList scanMediaAssetCacheInfoList;
    private final Set<MediaPlayer.SkipInProgressListener> skipInProgressListeners;
    private final TextHandler textHandler;
    private TimedTextOutput timedTextOutput;
    private Handler timedTextOutputHandler;
    private final PlayerTrackSelector trackSelector;
    private int videoHeight;
    private Surface videoOutputSurface;
    private float videoPixelAspectRatio;
    private final int videoRendererCount;
    private int videoWidth;
    private int vocalAttenuationMode;
    private VocalAttenuationStateProvider vocalAttenuationStateProvider;
    private long preCreateStationPosition = -1;
    private Format currentTrackFormat = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class LastExceptionInfo {
        private static final long DUPLICATE_ERROR_DEBOUNCE_MS = 500;
        final Exception exception;
        final long timestampMs;

        public LastExceptionInfo(Exception exc, long j10) {
            this.exception = exc;
            this.timestampMs = j10;
        }

        public boolean isDuplicate(Exception exc, long j10) {
            if (j10 - this.timestampMs >= DUPLICATE_ERROR_DEBOUNCE_MS) {
                return false;
            }
            Exception exc2 = this.exception;
            if ((exc2 instanceof MediaAssetNotFoundException) && (exc instanceof MediaAssetNotFoundException)) {
                return true;
            }
            return Objects.equals(exc2.getMessage(), exc.getMessage());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class ListenerDelegateImpl implements MediaPlayer.ListenerDelegate {
        WeakReference<ExoMediaPlayer> mediaPlayerRef;

        public ListenerDelegateImpl(ExoMediaPlayer exoMediaPlayer) {
            this.mediaPlayerRef = new WeakReference<>(exoMediaPlayer);
        }

        @Override // com.apple.android.music.playback.player.MediaPlayer.ListenerDelegate
        public void addListener(MediaPlayer.Listener listener) {
            ExoMediaPlayer exoMediaPlayer = this.mediaPlayerRef.get();
            if (exoMediaPlayer == null) {
                return;
            }
            exoMediaPlayer.addListener(listener);
        }

        @Override // com.apple.android.music.playback.player.MediaPlayer.ListenerDelegate
        public void removeListener(MediaPlayer.Listener listener) {
            ExoMediaPlayer exoMediaPlayer = this.mediaPlayerRef.get();
            if (exoMediaPlayer == null) {
                return;
            }
            exoMediaPlayer.removeListener(listener);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class PlaybackEventListenerImpl implements PlaybackEventControl.Listener {
        WeakReference<Handler> eventHandlerRef;

        public PlaybackEventListenerImpl(Handler handler) {
            this.eventHandlerRef = new WeakReference<>(handler);
        }

        @Override // com.apple.android.music.playback.player.PlaybackEventControl.Listener
        public void onDownloadEventData(Object obj) {
            Handler handler = this.eventHandlerRef.get();
            if (handler == null) {
                return;
            }
            handler.obtainMessage(23, obj).sendToTarget();
        }

        @Override // com.apple.android.music.playback.player.PlaybackEventControl.Listener
        public void onPlaybackEventData(Object obj) {
            Handler handler = this.eventHandlerRef.get();
            if (handler == null) {
                return;
            }
            handler.obtainMessage(22, obj).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class VariantChangedMsgPayload {
        public Format newFormat;
        public Format oldFormat;
        public long periodId;
        public int trackVariant;

        public VariantChangedMsgPayload() {
        }
    }

    public ExoMediaPlayer(MediaPlayerContext mediaPlayerContext, Handler handler) {
        ExoMediaPlayer exoMediaPlayer;
        Renderer[] rendererArrCreateRenderers;
        this.playerContext = mediaPlayerContext;
        mediaPlayerContext.addListener(this);
        this.listeners = new CopyOnWriteArraySet();
        this.skipInProgressListeners = new CopyOnWriteArraySet();
        MetadataHandler metadataHandler = new MetadataHandler();
        this.metadataHandler = metadataHandler;
        TextHandler textHandler = new TextHandler();
        this.textHandler = textHandler;
        textHandler.addListener(this);
        PlaybackLeaseManagerImpl playbackLeaseManagerImpl = new PlaybackLeaseManagerImpl(mediaPlayerContext);
        this.leaseManager = playbackLeaseManagerImpl;
        playbackLeaseManagerImpl.addListener(this);
        metadataHandler.addListener(this);
        Handler handler2 = new Handler(handler.getLooper(), this);
        this.eventHandler = handler2;
        PlaybackEventControl playbackEventControl = new PlaybackEventControl(new PlaybackEventListenerImpl(handler2), handler2);
        this.playbackEventControl = playbackEventControl;
        AudioFadeControl.AudioFadeTransition audioFadeTransition = new AudioFadeControl.AudioFadeTransition(AudioFadeControl.FadeEffectType.LOGARITHMIC);
        this.fadeInTransition = audioFadeTransition;
        AudioFadeControl.AudioFadeTransition audioFadeTransition2 = new AudioFadeControl.AudioFadeTransition(AudioFadeControl.FadeEffectType.EXPONENTIAL);
        this.fadeOutTransition = audioFadeTransition2;
        FastPlaybackCache.INSTANCE.initialize(mediaPlayerContext);
        MediaAssetCacheManager.INSTANCE.initialize(mediaPlayerContext, this);
        PlayerDrmManager playerDrmManager = new PlayerDrmManager(mediaPlayerContext, playbackLeaseManagerImpl);
        this.drmManager = playerDrmManager;
        C23437c.f78255d.m29725b();
        AudioCapabilities capabilities = AudioCapabilities.getCapabilities(mediaPlayerContext.getApplicationContext());
        if (requiresDelayOnAudioTrackReconfiguration(mediaPlayerContext.getApplicationContext())) {
            rendererArrCreateRenderers = createSimplifiedListOfRenderers(mediaPlayerContext.getApplicationContext(), handler2, this, metadataHandler, textHandler, playerDrmManager, capabilities);
            exoMediaPlayer = this;
        } else {
            exoMediaPlayer = this;
            rendererArrCreateRenderers = createRenderers(mediaPlayerContext.getApplicationContext(), handler2, exoMediaPlayer, this, metadataHandler, textHandler, playerDrmManager, capabilities);
            metadataHandler = metadataHandler;
            capabilities = capabilities;
        }
        exoMediaPlayer.renderers = rendererArrCreateRenderers;
        exoMediaPlayer.audioRendererCount = audioRendererCount(rendererArrCreateRenderers);
        exoMediaPlayer.videoRendererCount = videoRendererCount(rendererArrCreateRenderers);
        AudioFadeControl audioFadeControlCreateFadeControl = AudioFadeControlFactory.createFadeControl(exoMediaPlayer, mediaPlayerContext, rendererArrCreateRenderers, audioFadeTransition2, audioFadeTransition);
        exoMediaPlayer.fadeControl = audioFadeControlCreateFadeControl;
        PlayerTrackSelector playerTrackSelector = new PlayerTrackSelector(mediaPlayerContext, audioFadeControlCreateFadeControl, rendererArrCreateRenderers, capabilities);
        exoMediaPlayer.trackSelector = playerTrackSelector;
        BandwidthMeter singletonInstance = MediaPlaybackPreferences.getInstance().useDefaultBandwidthMeter() ? DefaultBandwidthMeter.getSingletonInstance(mediaPlayerContext.getApplicationContext()) : MovingAverageBandwidthMeter.INSTANCE.getSingletonInstance();
        Renderer[] rendererArr = rendererArrCreateRenderers;
        ExoPlayer exoPlayerCreatePlayer = createPlayer(rendererArr, handler2.getLooper(), playerTrackSelector, new PlayerLoadControl(exoMediaPlayer, mediaPlayerContext), audioFadeControlCreateFadeControl, singletonInstance);
        exoMediaPlayer.player = exoPlayerCreatePlayer;
        exoMediaPlayer.playWhenReady = exoPlayerCreatePlayer.getPlayWhenReady();
        exoMediaPlayer.playbackState = exoPlayerCreatePlayer.getPlaybackState();
        exoMediaPlayer.audioVolume = 1.0f;
        exoMediaPlayer.pendingSeekPosition = -1L;
        exoMediaPlayer.pendingSeekStartPosition = -1L;
        exoMediaPlayer.pendingSeekEndPosition = -1L;
        exoMediaPlayer.savedPlaybackPosition = -1L;
        exoMediaPlayer.videoOutputSurface = null;
        exoMediaPlayer.videoWidth = 0;
        exoMediaPlayer.videoHeight = 0;
        exoMediaPlayer.videoPixelAspectRatio = PLAYBACK_RATE_STOPPED;
        exoMediaPlayer.availableTracks = Collections.synchronizedSet(new LinkedHashSet());
        exoMediaPlayer.playbackWindowIndex = -1;
        exoMediaPlayer.playbackWindowCount = 0;
        exoMediaPlayer.playbackRetryCount = 0;
        exoMediaPlayer.playbackQueueId = -1L;
        exoMediaPlayer.currentQueueItem = null;
        exoMediaPlayer.currentWindowSeekable = false;
        exoMediaPlayer.currentWindowDynamic = false;
        exoMediaPlayer.currentItemEndPosition = -1L;
        exoMediaPlayer.bandwidthMonitor = singletonInstance;
        exoMediaPlayer.pendingMediaAssetCacheInfoList = new MediaAssetCacheInfoList();
        exoMediaPlayer.scanMediaAssetCacheInfoList = new MediaAssetCacheInfoList();
        exoMediaPlayer.assetRequestManager = new PlaybackAssetRequestManager(mediaPlayerContext, new AssetFlavorSelector(mediaPlayerContext, singletonInstance), playbackLeaseManagerImpl);
        MediaAssetDownloadManager mediaAssetDownloadManager = new MediaAssetDownloadManager(playbackEventControl);
        exoMediaPlayer.downloadManager = mediaAssetDownloadManager;
        exoMediaPlayer.dataSourceFactory = new PlayerDataSourceFactory(mediaPlayerContext, mediaAssetDownloadManager, singletonInstance.getTransferListener());
        LocalPlaybackQueueManager localPlaybackQueueManager = new LocalPlaybackQueueManager(mediaPlayerContext, new Handler(exoPlayerCreatePlayer.getPlaybackLooper(), exoMediaPlayer), handler);
        exoMediaPlayer.playbackQueueManager = localPlaybackQueueManager;
        localPlaybackQueueManager.addListener(exoMediaPlayer);
        metadataHandler.addListener(localPlaybackQueueManager);
        exoPlayerCreatePlayer.addListener(exoMediaPlayer);
        exoMediaPlayer.mediaSource = null;
        playerTrackSelector.setMediaPlayer(exoMediaPlayer);
        playerTrackSelector.setQueueManager(localPlaybackQueueManager);
        exoMediaPlayer.queueIdToAssetInfo = new HashMap<>();
        AdaptiveTrackSelection.useExperimental(MediaPlaybackPreferences.getInstance().isExperimentalAdaptiveTrackSelectorEnabled());
        C15349f.f51994e = new C0290M(exoPlayerCreatePlayer, 5);
        exoMediaPlayer.vocalAttenuationMode = 0;
        VocalAttenuationStateProvider vocalAttenuationStateProvider = new VocalAttenuationStateProvider();
        exoMediaPlayer.vocalAttenuationStateProvider = vocalAttenuationStateProvider;
        vocalAttenuationStateProvider.setPlaybackQueueManager(localPlaybackQueueManager);
        exoMediaPlayer.vocalAttenuationStateProvider.connectToAudioProviders(rendererArr);
        exoMediaPlayer.onVolumeNormalizationChanged();
        exoMediaPlayer.onPlayerErrorPosition = -1L;
    }

    private static int audioRendererCount(Renderer[] rendererArr) {
        int i10 = 0;
        for (Renderer renderer : rendererArr) {
            if (renderer.getTrackType() == 1) {
                i10++;
            }
        }
        return i10;
    }

    private boolean changePlaybackIndex(int i10, int i11, boolean z10) {
        int iClampItemIndex = this.playbackQueueManager.clampItemIndex(i11 + i10);
        if (!this.playbackQueueManager.isItemAtIndexPlayable(iClampItemIndex)) {
            iClampItemIndex = i10 > 0 ? this.playbackQueueManager.nextItemIndexForIndex(iClampItemIndex) : this.playbackQueueManager.previousItemIndexForIndex(iClampItemIndex);
        }
        if (iClampItemIndex == -1) {
            return false;
        }
        if (iClampItemIndex == i11 && getRepeatMode() == 0) {
            return false;
        }
        Iterator<MediaPlayer.SkipInProgressListener> it = this.skipInProgressListeners.iterator();
        while (it.hasNext()) {
            it.next().onSkipInProgress(i10);
        }
        this.currentItemHasPlayed = false;
        if (z10) {
            this.currentItemEndPosition = getCurrentPosition();
            this.player.seekToDefaultPosition(iClampItemIndex);
        } else {
            this.playbackQueueManager.setCurrentIndex(iClampItemIndex);
            this.playbackQueueId = this.playbackQueueManager.getIdAtIndex(iClampItemIndex);
            this.currentQueueItem = this.playbackQueueManager.getItemAtIndex(iClampItemIndex);
            this.eventHandler.obtainMessage(4, i11, iClampItemIndex).sendToTarget();
            this.eventHandler.obtainMessage(6, this.playbackQueueManager.getUpcomingItems()).sendToTarget();
            if (this.savedPlaybackPosition != -1) {
                this.savedPlaybackPosition = -1L;
            }
        }
        this.pendingSeekPosition = -1L;
        this.playbackRetryCount = 0;
        return true;
    }

    private static int convertPlayerState(int i10, boolean z10) {
        if (i10 == 2 || i10 == 3 || i10 == 4) {
            return z10 ? 1 : 2;
        }
        return 0;
    }

    private static int convertRepeatMode(int i10) {
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                return 0;
            }
        }
        return i11;
    }

    private static ExoPlayer createPlayer(Renderer[] rendererArr, Looper looper, TrackSelector trackSelector, LoadControl loadControl, AudioFadeControl audioFadeControl, BandwidthMeter bandwidthMeter) {
        return new ExoPlayer.Builder(rendererArr, trackSelector, loadControl, audioFadeControl, bandwidthMeter, looper, null, true, Clock.DEFAULT).build();
    }

    private static Renderer[] createRenderers(Context context, Handler handler, AudioRendererEventListener audioRendererEventListener, VideoRendererEventListener videoRendererEventListener, MetadataOutput metadataOutput, TextOutput textOutput, DrmManager drmManager, AudioCapabilities audioCapabilities) {
        ArrayList<C23435a> arrayList;
        SVAudioRendererV2 sVAudioRendererV2;
        MediaCodecSelector mediaCodecSelector = MediaCodecSelector.DEFAULT;
        SVMediaCodecAudioRenderer sVMediaCodecAudioRenderer = new SVMediaCodecAudioRenderer(context, mediaCodecSelector, handler, audioRendererEventListener, new C23306b(0), drmManager, audioCapabilities, false, new AudioProcessor[0]);
        SVMediaCodecAudioRenderer sVMediaCodecAudioRenderer2 = new SVMediaCodecAudioRenderer(context, mediaCodecSelector, handler, audioRendererEventListener, new C23306b(0), drmManager, audioCapabilities, false, new AudioProcessor[0]);
        MediaCodecVideoRenderer mediaCodecVideoRenderer = new MediaCodecVideoRenderer(context, mediaCodecSelector, handler, videoRendererEventListener, drmManager, new C23306b(1)) { // from class: com.apple.android.music.playback.player.ExoMediaPlayer.1
            @Override // com.google.android.exoplayer2.video.MediaCodecVideoRenderer, com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
            public int canKeepCodec(MediaCodec mediaCodec, MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
                Objects.toString(format);
                Objects.toString(format2);
                if (format2.width == format.width && format2.height == format.height) {
                    return super.canKeepCodec(mediaCodec, mediaCodecInfo, format, format2);
                }
                return 0;
            }
        };
        C23437c c23437c = C23437c.f78255d;
        synchronized (c23437c) {
            c23437c.m29725b();
            c23437c.f78257b.size();
            arrayList = c23437c.f78257b;
        }
        SVAudioRendererV2[] sVAudioRendererV2Arr = new SVAudioRendererV2[arrayList.size()];
        int i10 = 0;
        for (C23435a c23435a : arrayList) {
            synchronized (c23435a) {
                try {
                    SVAudioRendererV2 sVAudioRendererV3 = c23435a.f78252a;
                    if (sVAudioRendererV3 != null) {
                        sVAudioRendererV3.destroy();
                    }
                    if (c23435a.f78253b == 0) {
                        c23435a.f78253b = C23435a.f78251d.addAndGet(1);
                    }
                    SVAudioRendererV2 sVAudioRendererV4 = new SVAudioRendererV2(context, c23435a.f78253b, c23435a.f78254c, AudioCapabilities.getCapabilities(context), handler, audioRendererEventListener, new FootHillContextProviderImpl(), drmManager);
                    c23435a.f78252a = sVAudioRendererV4;
                    c23435a.f78254c.register(sVAudioRendererV4);
                    sVAudioRendererV2 = c23435a.f78252a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            sVAudioRendererV2Arr[i10] = sVAudioRendererV2;
            i10++;
        }
        return new Renderer[]{sVAudioRendererV2Arr[0], sVAudioRendererV2Arr[1], sVMediaCodecAudioRenderer, sVMediaCodecAudioRenderer2, mediaCodecVideoRenderer, new MetadataRenderer(metadataOutput, handler.getLooper()), new MetadataRenderer(metadataOutput, handler.getLooper()), new TextRenderer(textOutput, handler.getLooper(), SubtitleDecoderFactory.DEFAULT, drmManager, new C23306b(2))};
    }

    private static Renderer[] createSimplifiedListOfRenderers(Context context, Handler handler, AudioRendererEventListener audioRendererEventListener, MetadataOutput metadataOutput, TextOutput textOutput, DrmManager drmManager, AudioCapabilities audioCapabilities) {
        return new Renderer[]{new SVMediaCodecAudioRenderer(context, MediaCodecSelector.DEFAULT, handler, audioRendererEventListener, new C23306b(0), drmManager, audioCapabilities, true, new AudioProcessor[0]), new MetadataRenderer(metadataOutput, handler.getLooper()), new TextRenderer(textOutput, handler.getLooper(), SubtitleDecoderFactory.DEFAULT, drmManager, new C23306b(2))};
    }

    private static MediaPlayerTrackInfo createTrackInfo(int i10, Format format) {
        Objects.toString(format);
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 == 3) {
                    String str = format.sampleMimeType;
                    if (!MimeTypes.APPLICATION_CEA608.equals(str) && !MimeTypes.APPLICATION_CEA708.equals(str) && !MimeTypes.APPLICATION_MP4CEA608.equals(str)) {
                        i11 = 4;
                    }
                } else {
                    i11 = -1;
                }
            }
        }
        if (i11 == -1) {
            return null;
        }
        try {
            return new MediaPlayerTrackInfo(i11, Integer.parseInt(format.f53897id), format.language, format.roleFlags);
        } catch (Exception unused) {
            return null;
        }
    }

    private static String formatPlayerState(int i10) {
        if (i10 == 1) {
            return "IDLE";
        }
        if (i10 == 2) {
            return "BUFFERING";
        }
        if (i10 != 3) {
            return i10 != 4 ? "" : "ENDED";
        }
        return "READY";
    }

    private Renderer getActiveAudioRenderer() {
        int i10 = 0;
        while (true) {
            Renderer[] rendererArr = this.renderers;
            if (i10 >= rendererArr.length) {
                return null;
            }
            rendererArr[i10].getClass();
            this.renderers[i10].getTrackType();
            this.renderers[i10].getState();
            int state = this.renderers[i10].getState();
            boolean z10 = state == 1 || state == 2;
            if (this.renderers[i10].getTrackType() == 1 && z10) {
                return this.renderers[i10];
            }
            i10++;
        }
    }

    private String getAudioMimeType() {
        Format inputFormat;
        Renderer activeAudioRenderer = getActiveAudioRenderer();
        if (activeAudioRenderer != null) {
            if (activeAudioRenderer instanceof MediaCodecAudioRenderer) {
                Format inputFormat2 = ((MediaCodecAudioRenderer) activeAudioRenderer).getInputFormat();
                if (inputFormat2 == null) {
                    return null;
                }
                return inputFormat2.sampleMimeType;
            }
            if (!(activeAudioRenderer instanceof SVAudioRendererV2) || (inputFormat = ((SVAudioRendererV2) activeAudioRenderer).getInputFormat()) == null) {
                return null;
            }
            return inputFormat.sampleMimeType;
        }
        return null;
    }

    private int getSelectedTrackGroupIndex(TrackGroupArray trackGroupArray, int i10) {
        for (int i11 = 0; i11 < trackGroupArray.length; i11++) {
            TrackGroup trackGroup = trackGroupArray.get(i11);
            for (int i12 = 0; i12 < trackGroup.length; i12++) {
                String str = trackGroup.getFormat(i12).f53897id;
                if (str != null) {
                    try {
                        if (i10 == Integer.parseInt(str)) {
                            return i11;
                        }
                    } catch (NumberFormatException unused) {
                        continue;
                    }
                }
            }
        }
        return -1;
    }

    private static int getTrackVariant(Format format) {
        String audioGroupIdFromFormat = MediaPlayerUtil.getAudioGroupIdFromFormat(format);
        Format.toLogString(format);
        String str = format.sampleMimeType;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            return 4;
        }
        if (MimeTypes.AUDIO_AC3.equals(str) || MimeTypes.AUDIO_E_AC3.equals(str)) {
            return 5;
        }
        if (MimeTypes.AUDIO_ALAC.equals(str)) {
            return format.sampleRate > 48000 ? 3 : 2;
        }
        return (audioGroupIdFromFormat == null || !audioGroupIdFromFormat.contains(AudioConstants.HQ_STEREO_AUDIO_GROUP_ID)) ? 0 : 1;
    }

    private void handlePlaybackWindowIndexChange(Timeline timeline, int i10) {
        updateWindowIndex((timeline == null || !timeline.isEmpty()) ? this.player.getCurrentWindowIndex() : -1, i10);
    }

    private boolean isAccountStatusError(MediaPlayerException mediaPlayerException) {
        if (mediaPlayerException.getType() == 10 || mediaPlayerException.getType() == 6) {
            return true;
        }
        if (!(mediaPlayerException.getCause() instanceof ErrorConditionException)) {
            return false;
        }
        int errorCode = ((ErrorConditionException) mediaPlayerException.getCause()).getErrorCode();
        return errorCode == 2034 || errorCode == 3063;
    }

    private static boolean isBehindLiveWindowException(Throwable th2) {
        while (th2 != null) {
            if (th2 instanceof BehindLiveWindowException) {
                return true;
            }
            th2 = th2.getCause();
        }
        return false;
    }

    private boolean isCurrentPositionBehindDefaultPosition() {
        Timeline currentTimeline = this.player.getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return false;
        }
        Timeline.Window window = new Timeline.Window();
        currentTimeline.getWindow(this.player.getCurrentWindowIndex(), window);
        return this.player.getCurrentPosition() < window.getDefaultPositionMs();
    }

    private void maybeSkipToNextAsset() {
        if (changePlaybackIndex(1, this.playbackQueueManager.getCurrentIndex(), true)) {
            this.player.retry();
        }
    }

    private void notifyItemEnded(PlayerQueueItem playerQueueItem) {
        if (playerQueueItem != null) {
            Message messageObtainMessage = this.eventHandler.obtainMessage(10, playerQueueItem);
            HandlerUtil.packLongIntoMessageArgs(messageObtainMessage, this.currentItemEndPosition);
            messageObtainMessage.sendToTarget();
        }
    }

    private void onCacheScanCompleted(Throwable th2) {
        if (th2 != null) {
            this.scanMediaAssetCacheInfoList.clear();
            return;
        }
        this.mediaAssetCacheScanCompleted = true;
        if (this.mediaAssetCacheUpdateWhenReady) {
            MediaAssetCacheInfoList mediaAssetCacheInfoList = new MediaAssetCacheInfoList();
            mediaAssetCacheInfoList.addAll(this.scanMediaAssetCacheInfoList);
            Iterator<MediaPlayer.Listener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onMediaAssetCacheScanCompleted(mediaAssetCacheInfoList);
            }
            this.scanMediaAssetCacheInfoList.clear();
        }
    }

    private void onCacheUpdated(MediaAssetCacheInfo mediaAssetCacheInfo, boolean z10) {
        MediaAssetCacheInfoList mediaAssetCacheInfoList;
        Objects.toString(mediaAssetCacheInfo);
        if (mediaAssetCacheInfo == null) {
            return;
        }
        if (z10 && (mediaAssetCacheInfoList = this.scanMediaAssetCacheInfoList) != null) {
            mediaAssetCacheInfoList.add(mediaAssetCacheInfo);
            return;
        }
        if (!this.mediaAssetCacheUpdateWhenReady) {
            MediaAssetCacheInfoList mediaAssetCacheInfoList2 = this.pendingMediaAssetCacheInfoList;
            if (mediaAssetCacheInfoList2 != null) {
                mediaAssetCacheInfoList2.add(mediaAssetCacheInfo);
                return;
            }
            return;
        }
        MediaAssetCacheInfoList mediaAssetCacheInfoList3 = new MediaAssetCacheInfoList();
        mediaAssetCacheInfoList3.add(mediaAssetCacheInfo);
        Iterator<MediaPlayer.Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onMediaAssetCacheUpdated(mediaAssetCacheInfoList3);
        }
    }

    private void preparePlayer() {
        ExoMediaPlayer exoMediaPlayer;
        int currentIndex = this.playbackQueueManager.getCurrentIndex();
        onVideoSizeChanged(0, 0, 0, 1.0f);
        if (currentIndex == -1) {
            this.currentQueueItem = null;
            if (this.playbackState != 1) {
                this.player.stop();
                handlePlaybackWindowIndexChange(Timeline.EMPTY, -1);
            }
            exoMediaPlayer = this;
        } else {
            this.queueIdToAssetInfo.clear();
            this.playbackWindowCount = 0;
            this.currentWindowSeekable = false;
            this.currentWindowDynamic = false;
            exoMediaPlayer = this;
            PlaybackQueueMediaSource playbackQueueMediaSource = new PlaybackQueueMediaSource(this.playbackQueueManager, this.dataSourceFactory, this.assetRequestManager, this.itemPositionProvider, convertPlayerState(this.playbackState, this.playWhenReady), this.playbackEventControl, new ListenerDelegateImpl(this), exoMediaPlayer, this.drmManager);
            exoMediaPlayer.mediaSource = playbackQueueMediaSource;
            exoMediaPlayer.player.prepare(playbackQueueMediaSource);
            if (exoMediaPlayer.pendingSeekPosition != -1) {
                long currentPosition = exoMediaPlayer.player.getCurrentPosition();
                exoMediaPlayer.pendingSeekStartPosition = currentPosition;
                exoMediaPlayer.pendingSeekEndPosition = exoMediaPlayer.pendingSeekPosition;
                exoMediaPlayer.eventHandler.obtainMessage(14, Pair.create(Long.valueOf(currentPosition), Long.valueOf(exoMediaPlayer.pendingSeekEndPosition))).sendToTarget();
                exoMediaPlayer.player.seekTo(currentIndex, exoMediaPlayer.pendingSeekPosition);
            } else {
                long j10 = exoMediaPlayer.savedPlaybackPosition;
                if (j10 != -1) {
                    exoMediaPlayer.player.seekTo(currentIndex, j10);
                } else if (currentIndex > 0) {
                    exoMediaPlayer.player.seekToDefaultPosition(currentIndex);
                }
            }
            exoMediaPlayer.player.setPlayWhenReady(exoMediaPlayer.playWhenQueuePrepared);
        }
        exoMediaPlayer.pendingSeekPosition = -1L;
    }

    private void removeCache(PlayerMediaItem playerMediaItem) {
        if (playerMediaItem != null) {
            try {
                MediaAssetCacheManager.INSTANCE.removeAsset(Long.parseLong(playerMediaItem.getPlaybackStoreId()));
                playerMediaItem.getTitle();
            } catch (NumberFormatException e10) {
                e10.toString();
            }
        }
    }

    private void reportError(Pair<String, Boolean> pair, int i10) {
        String str;
        String fairPlaySubscriptionInformation = this.playerContext.getFairPlaySubscriptionInformation();
        String currentLeaseInformation = this.leaseManager.getCurrentLeaseInformation();
        String str2 = (String) pair.first;
        boolean zBooleanValue = ((Boolean) pair.second).booleanValue();
        String strM10d = C0002c.m10d(C0001b.m5e("Report Exception: ", C2802w1.m4655d(" FairPlay Subscription ", fairPlaySubscriptionInformation, ", Current Lease Information: ", currentLeaseInformation)), " Exceptiontype: ");
        Throwable downloadedRendererException = null;
        if (i10 == 20) {
            str = C0002c.m10d(strM10d, " DRM ") + " Error Message: " + str2 + " isDownloaded " + zBooleanValue;
            if (zBooleanValue) {
                downloadedRendererException = new DownloadedDRMException(str);
            }
        } else {
            if (i10 != 21) {
                return;
            }
            str = C0002c.m10d(strM10d, "  Renderer ") + " Error Message: " + str2 + " isDownloaded " + zBooleanValue;
            if (zBooleanValue) {
                downloadedRendererException = new DownloadedRendererException(str);
            }
        }
        if (zBooleanValue) {
            C18088c.m24076c(downloadedRendererException);
        } else {
            C18088c.m24075b(str);
        }
    }

    private static boolean requiresDelayOnAudioTrackReconfiguration(Context context) throws IOException {
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        String strM26778c = C4446c.m6770h().m26778c();
        Locale locale = Locale.ROOT;
        String lowerCase = strM26778c.toLowerCase(locale);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        String lowerCase2 = "Mercedes".toLowerCase(locale);
        C19981l.m26524f(lowerCase2, "toLowerCase(...)");
        return mediaPlaybackPreferences.isDebugRequiresDelayOnAudioTrackReconfigurationEnabled(C1708A.m2849F(lowerCase, lowerCase2, false));
    }

    private void resetQueue() {
        int startIndex = this.playbackQueueManager.getStartIndex();
        if (startIndex == -1) {
            handlePlaybackWindowIndexChange(Timeline.EMPTY, -1);
            return;
        }
        this.playbackQueueManager.setCurrentIndex(startIndex);
        this.playWhenQueuePrepared = false;
        this.player.setPlayWhenReady(false);
        preparePlayer();
    }

    private void sendAudioFormatChangeEvent(Object obj, Format format) {
        if (format == null) {
            return;
        }
        Format.toLogString(this.currentTrackFormat);
        Format.toLogString(format);
        int trackVariant = getTrackVariant(format);
        VariantChangedMsgPayload variantChangedMsgPayload = new VariantChangedMsgPayload();
        variantChangedMsgPayload.trackVariant = trackVariant;
        variantChangedMsgPayload.periodId = obj instanceof Long ? ((Long) obj).longValue() : 0L;
        variantChangedMsgPayload.oldFormat = this.currentTrackFormat;
        variantChangedMsgPayload.newFormat = format;
        this.eventHandler.obtainMessage(27, variantChangedMsgPayload).sendToTarget();
        this.currentTrackFormat = format;
    }

    private void sendNotifyPlayerError(int i10, Exception exc, Bundle bundle) {
        MediaPlayerException mediaPlayerException = new MediaPlayerException(i10, exc);
        mediaPlayerException.setParams("source", bundle != null ? bundle.getString("source") : "null");
        mediaPlayerException.setParams("url", bundle != null ? bundle.getString("url") : "null");
        mediaPlayerException.setParams("id", bundle != null ? bundle.getString("id") : "null");
        this.eventHandler.obtainMessage(3, mediaPlayerException).sendToTarget();
    }

    private static boolean shouldSkipToNextItem(Exception exc, int i10, MediaPlayerContext mediaPlayerContext) {
        boolean z10 = exc instanceof SocketTimeoutException;
        boolean z11 = exc instanceof NetworkConnectionDeniedException;
        if (i10 == 14 || z10 || z11 || i10 == 8 || (exc instanceof DrmLicenseKeyException) || (exc instanceof DrmCertificateException) || (exc instanceof DrmInitializationException)) {
            return false;
        }
        return !(exc instanceof MediaAssetNotFoundException) || mediaPlayerContext.isSubscriptionEnabled();
    }

    private void updateAvailableTracks() {
        synchronized (this.availableTracks) {
            try {
                this.availableTracks.clear();
                MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = this.trackSelector.getCurrentMappedTrackInfo();
                if (currentMappedTrackInfo != null) {
                    for (int i10 = 0; i10 < currentMappedTrackInfo.getRendererCount(); i10++) {
                        int rendererType = this.player.getRendererType(i10);
                        TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(i10);
                        for (int i11 = 0; i11 < trackGroups.length; i11++) {
                            TrackGroup trackGroup = trackGroups.get(i11);
                            for (int i12 = 0; i12 < trackGroup.length; i12++) {
                                MediaPlayerTrackInfo mediaPlayerTrackInfoCreateTrackInfo = createTrackInfo(rendererType, trackGroup.getFormat(i12));
                                if (mediaPlayerTrackInfoCreateTrackInfo != null) {
                                    this.availableTracks.add(mediaPlayerTrackInfoCreateTrackInfo);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.eventHandler.obtainMessage(16, this.availableTracks).sendToTarget();
    }

    private void updateVocalAttenuationStateProvider() {
        String audioMimeType = getAudioMimeType();
        this.vocalAttenuationStateProvider.setMode(this.vocalAttenuationMode);
        this.vocalAttenuationStateProvider.setMimeType(audioMimeType);
    }

    private void updateWindowIndex(int i10, int i11) {
        boolean z10 = false;
        boolean z11 = i11 == 0;
        boolean z12 = i11 == 1;
        boolean z13 = this.playbackWindowIndex != i10;
        long playbackQueueId = this.currentQueueItem != null ? this.currentQueueItem.getPlaybackQueueId() : -1L;
        PlayerQueueItem itemAtIndex = this.playbackQueueManager.getItemAtIndex(i10);
        boolean z14 = playbackQueueId != (itemAtIndex != null ? itemAtIndex.getPlaybackQueueId() : -1L);
        if (z13 || z11 || z12) {
            this.mediaSource.setDiscontinuityReason(i11);
        }
        PlayerQueueItem playerQueueItem = this.currentQueueItem;
        int i12 = this.playbackWindowIndex;
        this.playbackWindowIndex = i10;
        if (z13 || z14 || z11) {
            if (z11 && this.savedPlaybackPosition != -1) {
                this.savedPlaybackPosition = -1L;
            }
            this.currentItemHasPlayed = false;
            if (this.playbackWindowIndex != -1) {
                this.player.getCurrentPosition();
                if (z11) {
                    this.currentItemEndPosition = playerQueueItem.getItem().getDuration();
                }
                notifyItemEnded(playerQueueItem);
            }
            this.playbackQueueManager.setCurrentIndex(this.playbackWindowIndex);
            this.playbackQueueId = this.playbackQueueManager.getIdAtIndex(this.playbackWindowIndex);
            this.currentQueueItem = this.playbackQueueManager.getItemAtIndex(this.playbackWindowIndex);
            boolean z15 = getRepeatMode() != 0;
            if (z14 || (z11 && z15)) {
                z10 = true;
            }
            if (z10) {
                if (i11 != -1 && this.currentQueueItem != null) {
                    this.playbackEventControl.onRenderPositionDiscontinuity(Long.valueOf(this.playbackQueueManager.getIdAtIndex(i12)), Long.valueOf(this.playbackQueueId), i11);
                }
                this.eventHandler.obtainMessage(4, i12, this.playbackWindowIndex).sendToTarget();
                this.eventHandler.obtainMessage(6, this.playbackQueueManager.getUpcomingItems()).sendToTarget();
                this.currentItemEndPosition = -1L;
            }
        }
    }

    private static int videoRendererCount(Renderer[] rendererArr) {
        int i10 = 0;
        for (Renderer renderer : rendererArr) {
            if (renderer.getTrackType() == 2) {
                i10++;
            }
        }
        return i10;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void addListener(MediaPlayer.Listener listener) {
        this.listeners.add(listener);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void addQueueItems(PlaybackQueueItemProvider playbackQueueItemProvider, int i10) {
        this.playbackQueueManager.addItems(playbackQueueItemProvider, i10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void addSkipInProgressListener(MediaPlayer.SkipInProgressListener skipInProgressListener) {
        this.skipInProgressListeners.add(skipInProgressListener);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canAddItemsToPlaybackQueue(int i10) {
        return this.playbackQueueManager.canAddItems(i10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canEditPlaybackQueue() {
        return this.playbackQueueManager.canEdit();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSeek() {
        return this.currentWindowSeekable && !this.currentWindowDynamic;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSetContinuousPlaybackMode() {
        return this.playbackQueueManager.canSetContinuousPlaybackMode();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSetCrossFadeMode() {
        return true;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSetPlaybackIndexForQueueId() {
        return true;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSetRadioLikeState() {
        return this.playbackQueueManager.canSetRadioLikeStateForIndex(this.playbackWindowIndex != -1 ? this.playbackWindowIndex : this.playbackQueueManager.getCurrentIndex());
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSetRepeatMode() {
        return this.playbackQueueManager.canSetRepeatMode();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSetShuffleMode() {
        return this.playbackQueueManager.canSetShuffleMode();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void changePlaybackIndexBy(int i10) {
        boolean z10;
        if (i10 == 0) {
            return;
        }
        this.leaseManager.setPlaybackInitiationMode(PlaybackInitiationMode.USER_TAP_SKIP);
        if (this.playbackWindowIndex != -1) {
            z10 = this.playbackState != 1;
        }
        changePlaybackIndex(i10, z10 ? this.playbackWindowIndex : this.playbackQueueManager.getCurrentIndex(), z10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void clearQueueSection() {
        this.playbackQueueManager.clearQueueSection();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public List<PlayerQueueItem> getAllQueueItems() {
        return this.playbackQueueManager.getAllItems();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public Set<MediaPlayerTrackInfo> getAvailableTracks() {
        return this.availableTracks;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getBufferedPosition() {
        if (this.playbackWindowCount == 0 || this.currentWindowDynamic) {
            return -1L;
        }
        try {
            long bufferedPosition = this.player.getBufferedPosition();
            if (bufferedPosition != C16311C.TIME_UNSET) {
                return bufferedPosition;
            }
            return -1L;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public String getContainerArtworkToken() {
        return this.playbackQueueManager.getContainerArtworkToken();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getContinuousPlaybackState() {
        return this.playbackQueueManager.getContinuousPlaybackMode();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getCrossFadeDuration() {
        return this.fadeControl.getCrossFadeDuration();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getCrossFadeMode() {
        return this.fadeControl.isCrossFadeEnabled() ? 1 : 0;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getCrossFadeState() {
        return this.fadeControl.getCrossFadeState();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public String getCurrentContainerHashId() {
        return this.playbackQueueManager.getContainerHashIdAtIndex(this.playbackWindowIndex);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getCurrentContainerIndex() {
        return this.playbackQueueManager.getContainerIndexAtIndex(this.playbackWindowIndex);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getCurrentContainerPersistentId() {
        return this.playbackQueueManager.getContainerPersistentIdAtIndex(this.playbackWindowIndex);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public String getCurrentContainerStoreId() {
        return this.playbackQueueManager.getContainerStoreIdAtIndex(this.playbackWindowIndex);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getCurrentContainerType() {
        return this.playbackQueueManager.getContainerTypeAtIndex(this.playbackWindowIndex);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public PlayerQueueItem getCurrentItem() {
        return this.currentQueueItem;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public Bundle getCurrentMediaAssetInfo() {
        if (this.currentQueueItem != null) {
            return this.queueIdToAssetInfo.get(Long.valueOf(this.currentQueueItem.getPlaybackQueueId()));
        }
        return null;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public PlaybackFormat getCurrentPlaybackFormat() {
        int fadeOutRendererIndex = this.fadeControl.getFadeOutRendererIndex();
        int i10 = 0;
        PlaybackFormat playbackFormatBuild = null;
        while (true) {
            Renderer[] rendererArr = this.renderers;
            if (i10 >= rendererArr.length) {
                if (playbackFormatBuild != null) {
                    playbackFormatBuild.toString();
                }
                return playbackFormatBuild;
            }
            rendererArr[i10].getClass();
            this.renderers[i10].getTrackType();
            this.renderers[i10].getState();
            if (this.renderers[i10].getTrackType() == 1 && this.renderers[i10].getState() != 0) {
                Renderer renderer = this.renderers[i10];
                if (renderer instanceof MediaCodecAudioRenderer) {
                    Format inputFormat = ((MediaCodecAudioRenderer) renderer).getInputFormat();
                    if (inputFormat != null && inputFormat.sampleMimeType != null) {
                        playbackFormatBuild = PlaybackFormat.fromFormat(inputFormat);
                        Objects.toString(playbackFormatBuild);
                        Format.toLogString(inputFormat);
                    }
                } else if (renderer instanceof SVAudioRendererV2) {
                    SVAudioRendererV2 sVAudioRendererV2 = (SVAudioRendererV2) renderer;
                    Format inputFormat2 = sVAudioRendererV2.getInputFormat();
                    playbackFormatBuild = new PlaybackFormat.Builder().bitDepth(sVAudioRendererV2.getBitDepth()).sampleRate(sVAudioRendererV2.getSampleRate()).codecMimeType(sVAudioRendererV2.getCodecMimeType().toLowerCase().replace("audio/", "")).codecs(sVAudioRendererV2.getCodec()).bitRate(sVAudioRendererV2.getBitRate()).channelCount(2).audioGroupId(inputFormat2 != null ? MediaPlayerUtil.getAudioGroupIdFromFormat(inputFormat2) : null).build();
                    Objects.toString(playbackFormatBuild);
                }
                if (i10 == fadeOutRendererIndex && playbackFormatBuild != null) {
                    return playbackFormatBuild;
                }
            }
            i10++;
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getCurrentPosition() {
        if (this.playbackWindowCount == 0 || this.currentWindowDynamic) {
            return -1L;
        }
        try {
            long currentPosition = this.player.getCurrentPosition();
            if (currentPosition != C16311C.TIME_UNSET) {
                return currentPosition;
            }
            return -1L;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getDuration() {
        if (this.playbackWindowIndex < 0 || this.currentWindowDynamic) {
            return -1L;
        }
        try {
            long duration = this.playbackWindowCount > 0 ? this.player.getDuration() : -9223372036854775807L;
            if (duration != C16311C.TIME_UNSET) {
                return duration;
            }
            PlayerQueueItem currentItem = getCurrentItem();
            if (currentItem != null) {
                return currentItem.getItem().getDuration();
            }
            return -1L;
        } catch (IndexOutOfBoundsException unused) {
            PlayerQueueItem currentItem2 = getCurrentItem();
            if (currentItem2 != null) {
                return currentItem2.getItem().getDuration();
            }
            return -1L;
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getNextItemIndex() {
        if (this.playbackWindowIndex != -1) {
            return this.playbackQueueManager.nextItemIndexForIndex(this.playbackWindowIndex);
        }
        PlaybackQueueManager playbackQueueManager = this.playbackQueueManager;
        return playbackQueueManager.nextItemIndexForIndex(playbackQueueManager.getCurrentIndex());
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getOnPlayerErrorPosition() {
        return this.onPlayerErrorPosition;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getPauseReason() {
        return this.pauseReason;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getPlaybackItemCount() {
        return this.playbackWindowCount;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getPlaybackQueueIndex() {
        return this.playbackWindowIndex;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public PlaybackQueueManager getPlaybackQueueManager() {
        return this.playbackQueueManager;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public float getPlaybackRate() {
        if (this.playbackWindowCount == 0) {
            return PLAYBACK_RATE_STOPPED;
        }
        return ((this.playbackState == 3 || this.playbackState == 2) && this.playWhenReady) ? this.player.getPlaybackParameters().speed : PLAYBACK_RATE_STOPPED;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getPlaybackState() {
        return convertPlayerState(this.playbackState, this.playWhenReady);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getPreviousItemIndex() {
        if (this.playbackWindowIndex != -1) {
            return this.playbackQueueManager.previousItemIndexForIndex(this.playbackWindowIndex);
        }
        PlaybackQueueManager playbackQueueManager = this.playbackQueueManager;
        return playbackQueueManager.previousItemIndexForIndex(playbackQueueManager.getCurrentIndex());
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean getQueueHasMultipleContainers() {
        return this.playbackQueueManager.getQueueHasMultipleContainers();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public PlayerQueueItem getQueueItemAtIndex(int i10) {
        return this.playbackQueueManager.getItemAtIndex(i10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getQueueItemIdAtIndex(int i10) {
        return this.playbackQueueManager.getIdAtIndex(i10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getQueueItemIndex(long j10) {
        return this.playbackQueueManager.indexOfId(j10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public List<PlayerQueueItem> getQueueItems() {
        return this.playbackQueueManager.getUpcomingItems();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getRepeatMode() {
        return this.playbackQueueManager.getRepeatMode();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getRepeatablePlaybackItemCount() {
        return this.playbackQueueManager.getRepeatableItemCount();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getSavedPlaybackPosition() {
        return this.savedPlaybackPosition;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getShuffleMode() {
        return this.playbackQueueManager.getShuffleMode();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public String getSourceContainerTitle() {
        return this.playbackQueueManager.getSourceContainerTitle();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public PlaybackFormat getTargetedPlaybackFormat(long j10) {
        Format targetTrackFormat = this.trackSelector.getTargetTrackFormat(j10);
        if (targetTrackFormat == null) {
            return null;
        }
        return PlaybackFormat.fromFormat(targetTrackFormat);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getVideoHeight() {
        return this.videoHeight;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public float getVideoPixelAspectRatio() {
        return this.videoPixelAspectRatio;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getVideoWidth() {
        return this.videoWidth;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public float getVocalAttenuationLevel() {
        VocalsAudioProcessor vocalsAudioProcessor;
        boolean zIsDeviceSupported = VocalAttenuationStateProvider.INSTANCE.isDeviceSupported();
        boolean z10 = getVocalAttenuationMode() == 1;
        boolean z11 = this.vocalAttenuationStateProvider.getState() == 0;
        if (zIsDeviceSupported && z10 && z11) {
            Renderer activeAudioRenderer = getActiveAudioRenderer();
            if ((activeAudioRenderer instanceof SVAudioRendererV2) && (vocalsAudioProcessor = ((SVAudioRendererV2) activeAudioRenderer).getVocalsAudioProcessor()) != null) {
                return vocalsAudioProcessor.getLevel();
            }
        }
        return PLAYBACK_RATE_STOPPED;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getVocalAttenuationMode() {
        return this.vocalAttenuationMode;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getVocalAttenuationState() {
        updateVocalAttenuationStateProvider();
        return this.vocalAttenuationStateProvider.getState();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public float getVolume() {
        return this.audioVolume;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                Iterator<MediaPlayer.Listener> it = this.listeners.iterator();
                while (it.hasNext()) {
                    it.next().onPlaybackStateChanged(this, message.arg1, message.arg2);
                }
                return true;
            case 2:
                Iterator<MediaPlayer.Listener> it2 = this.listeners.iterator();
                while (it2.hasNext()) {
                    it2.next().onPlaybackStateUpdated(this);
                }
                return true;
            case 3:
                MediaPlayerException mediaPlayerException = (MediaPlayerException) message.obj;
                Iterator<MediaPlayer.Listener> it3 = this.listeners.iterator();
                while (it3.hasNext()) {
                    it3.next().onPlayerError(this, mediaPlayerException);
                }
                if ((mediaPlayerException.getCause() instanceof PlaybackLeaseException) || isAccountStatusError(mediaPlayerException)) {
                    stop();
                }
                return true;
            case 4:
                Iterator<MediaPlayer.Listener> it4 = this.listeners.iterator();
                while (it4.hasNext()) {
                    it4.next().onPlaybackIndexChanged(this, message.arg1, message.arg2);
                }
                return true;
            case 5:
                Iterator<MediaPlayer.Listener> it5 = this.listeners.iterator();
                while (it5.hasNext()) {
                    it5.next().onBufferingStateChanged(this, message.arg1 == 1);
                }
                return true;
            case 6:
                List<PlayerQueueItem> list = (List) message.obj;
                Iterator<MediaPlayer.Listener> it6 = this.listeners.iterator();
                while (it6.hasNext()) {
                    it6.next().onPlaybackQueueChanged(this, list);
                }
                return true;
            case 7:
                Iterator<MediaPlayer.Listener> it7 = this.listeners.iterator();
                while (it7.hasNext()) {
                    it7.next().onPlaybackQueueItemsAdded(this, (PlaybackQueueItemsAdded) message.obj);
                }
                return true;
            case 8:
                Iterator<MediaPlayer.Listener> it8 = this.listeners.iterator();
                while (it8.hasNext()) {
                    it8.next().onPlaybackRepeatModeChanged(this, message.arg1);
                }
                return true;
            case 9:
                Iterator<MediaPlayer.Listener> it9 = this.listeners.iterator();
                while (it9.hasNext()) {
                    it9.next().onPlaybackShuffleModeChanged(this, message.arg1);
                }
                return true;
            case 10:
                Iterator<MediaPlayer.Listener> it10 = this.listeners.iterator();
                while (it10.hasNext()) {
                    it10.next().onItemEnded(this, (PlayerQueueItem) message.obj, HandlerUtil.unpackLongFromMessageArgs(message));
                }
                return true;
            case 11:
                Iterator<MediaPlayer.Listener> it11 = this.listeners.iterator();
                while (it11.hasNext()) {
                    it11.next().onPlaybackMetadataChanged(this, (List) message.obj);
                }
                return true;
            case 12:
                Iterator<MediaPlayer.Listener> it12 = this.listeners.iterator();
                while (it12.hasNext()) {
                    it12.next().onMetadataUpdated(this, (PlayerQueueItem) message.obj);
                }
                return true;
            case 13:
                Iterator<MediaPlayer.Listener> it13 = this.listeners.iterator();
                while (it13.hasNext()) {
                    it13.next().onVideoSizeChanged(this, message.arg1, message.arg2, ((Float) message.obj).floatValue());
                }
                return true;
            case 14:
                Pair pair = (Pair) message.obj;
                Iterator<MediaPlayer.Listener> it14 = this.listeners.iterator();
                while (it14.hasNext()) {
                    it14.next().onSeekBegin(this, ((Long) pair.first).longValue(), ((Long) pair.second).longValue());
                }
                return true;
            case 15:
                Pair pair2 = (Pair) message.obj;
                Iterator<MediaPlayer.Listener> it15 = this.listeners.iterator();
                while (it15.hasNext()) {
                    it15.next().onSeekEnd(this, ((Long) pair2.first).longValue(), ((Long) pair2.second).longValue());
                }
                return true;
            case 16:
                Set<MediaPlayerTrackInfo> set = (Set) message.obj;
                Iterator<MediaPlayer.Listener> it16 = this.listeners.iterator();
                while (it16.hasNext()) {
                    it16.next().onAvailableTracksChanged(this, set);
                }
                return true;
            case 17:
                TimedTextOutput timedTextOutput = this.timedTextOutput;
                if (timedTextOutput != null) {
                    timedTextOutput.onTimedText((List) message.obj);
                }
                return true;
            case 18:
                Iterator<MediaPlayer.Listener> it17 = this.listeners.iterator();
                while (it17.hasNext()) {
                    it17.next().onReadyToAddContinuousProvider(this, (PlaybackQueueItemProvider.CancellationContext) message.obj);
                }
                return true;
            case 19:
                resetQueue();
                return true;
            case 20:
                reportError((Pair) message.obj, 20);
                return true;
            case 21:
                reportError((Pair) message.obj, 21);
                return true;
            case 22:
                Object obj = message.obj;
                obj.toString();
                Iterator<MediaPlayer.Listener> it18 = this.listeners.iterator();
                while (it18.hasNext()) {
                    it18.next().onPlaybackEventData(obj);
                }
                return true;
            case 23:
                Object obj2 = message.obj;
                obj2.toString();
                Iterator<MediaPlayer.Listener> it19 = this.listeners.iterator();
                while (it19.hasNext()) {
                    it19.next().onDownloadEventData(obj2);
                }
                return true;
            case 24:
            case 25:
            default:
                return false;
            case 26:
                Iterator<MediaPlayer.Listener> it20 = this.listeners.iterator();
                while (it20.hasNext()) {
                    it20.next().onPlaybackModeChanged(this, (PlaybackModeContainer) message.obj);
                }
                return true;
            case 27:
                for (MediaPlayer.Listener listener : this.listeners) {
                    VariantChangedMsgPayload variantChangedMsgPayload = (VariantChangedMsgPayload) message.obj;
                    listener.onPlaybackAudioVariantChanged(this, variantChangedMsgPayload.trackVariant, variantChangedMsgPayload.periodId, variantChangedMsgPayload.oldFormat, variantChangedMsgPayload.newFormat);
                }
                return true;
            case 28:
                Iterator<MediaPlayer.Listener> it21 = this.listeners.iterator();
                while (it21.hasNext()) {
                    it21.next().onDeviceWithLowerSampleRate(message.arg1, message.arg2);
                }
                return true;
            case 29:
                this.mediaAssetCacheUpdateWhenReady = true;
                if (!this.pendingMediaAssetCacheInfoList.isEmpty()) {
                    MediaAssetCacheInfoList mediaAssetCacheInfoList = new MediaAssetCacheInfoList();
                    mediaAssetCacheInfoList.addAll(this.pendingMediaAssetCacheInfoList);
                    Iterator<MediaPlayer.Listener> it22 = this.listeners.iterator();
                    while (it22.hasNext()) {
                        it22.next().onMediaAssetCacheUpdated(mediaAssetCacheInfoList);
                    }
                    this.pendingMediaAssetCacheInfoList.clear();
                }
                if (this.mediaAssetCacheScanCompleted) {
                    MediaAssetCacheInfoList mediaAssetCacheInfoList2 = new MediaAssetCacheInfoList();
                    mediaAssetCacheInfoList2.addAll(this.scanMediaAssetCacheInfoList);
                    Iterator<MediaPlayer.Listener> it23 = this.listeners.iterator();
                    while (it23.hasNext()) {
                        it23.next().onMediaAssetCacheUpdated(mediaAssetCacheInfoList2);
                    }
                    this.scanMediaAssetCacheInfoList.clear();
                }
                return true;
            case 30:
                onCacheUpdated((MediaAssetCacheInfo) message.obj, message.arg1 == 1);
                return true;
            case 31:
                onCacheScanCompleted((Throwable) message.obj);
                return true;
            case 32:
                Iterator<MediaPlayer.Listener> it24 = this.listeners.iterator();
                while (it24.hasNext()) {
                    it24.next().onVocalAttenuationModeChanged(this, ((Integer) message.obj).intValue());
                }
                return true;
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean isBuffering() {
        return this.playbackState == 2;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean isLiveStream() {
        return this.currentWindowDynamic;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void moveQueueItemWithId(long j10, long j11, int i10) {
        this.playbackQueueManager.moveItemWithId(j10, j11, i10);
    }

    @Override // com.apple.android.music.playback.player.mediasource.AssetRequestCallback
    public void onAssetRequestError(PlayerMediaItem playerMediaItem, IOException iOException) {
        if (iOException instanceof ErrorConditionException) {
            ErrorConditionException errorConditionException = (ErrorConditionException) iOException;
            if (errorConditionException.getErrorCode() != 3770) {
                this.eventHandler.obtainMessage(3, new MediaPlayerException(0, errorConditionException)).sendToTarget();
            } else {
                MediaPlayerException mediaPlayerException = new MediaPlayerException(6, errorConditionException);
                mediaPlayerException.setParams(PlayerConstants.KEY_ITEMID, errorConditionException.getMessage());
                this.eventHandler.obtainMessage(3, mediaPlayerException).sendToTarget();
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioDecoderInitialized(String str, long j10, long j11) {
        this.playbackEventControl.onRendererStreamChanged(str, j10, j11);
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioInputFormatChanged(Object obj, Format format) {
        sendAudioFormatChangeEvent(obj, format);
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onDeviceWithLowerSampleRate(int i10, int i11) {
        this.eventHandler.obtainMessage(28, i10, i11).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onFilledFirstDecodedBuffer() {
        this.playbackEventControl.onFilledFirstDecodedBuffer();
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener
    public void onLeaseErrorCondition(@PlaybackLeaseManager.ErrorCode int i10, String str) {
        String.format("onLeaseErrorCondition() errorCode: %d, errorMessage: %s", Integer.valueOf(i10), str);
        if (i10 == 2 || i10 == 3) {
            return;
        }
        if (i10 == 4) {
            getPlaybackState();
            if (getPlaybackState() == 1) {
                this.eventHandler.obtainMessage(3, new MediaPlayerException(4, new PlaybackLeaseException("Lease acquisition failed"))).sendToTarget();
                return;
            }
            return;
        }
        if (i10 == 5) {
            this.eventHandler.obtainMessage(3, new MediaPlayerException(10, new ErrorConditionException(C0001b.m5e("ERROR MSG: ", str), i10))).sendToTarget();
        } else if (i10 == 7) {
            this.eventHandler.obtainMessage(3, new MediaPlayerException(6, new ErrorConditionException(C0001b.m5e("ERROR MSG: ", str), i10))).sendToTarget();
        } else if (i10 != 8) {
            this.eventHandler.obtainMessage(3, new MediaPlayerException(0, new ErrorConditionException(C0001b.m5e("ERROR MSG: ", str), i10))).sendToTarget();
        } else {
            this.eventHandler.obtainMessage(3, new MediaPlayerException(11, new ErrorConditionException(C0001b.m5e("ERROR MSG: ", str), 2034))).sendToTarget();
        }
    }

    @Override // com.apple.android.music.playback.player.cache.MediaAssetCacheManager.UpdatedListener
    public void onMediaAssetCacheScanCompleted(Throwable th2) {
        this.eventHandler.obtainMessage(31, th2).sendToTarget();
    }

    @Override // com.apple.android.music.playback.player.cache.MediaAssetCacheManager.UpdatedListener
    public void onMediaAssetCacheUpdated(MediaAssetInfo mediaAssetInfo, AudioQuality audioQuality, boolean z10, boolean z11) {
        this.eventHandler.obtainMessage(30, z11 ? 1 : 0, 0, new MediaAssetCacheInfo(mediaAssetInfo, audioQuality, z10)).sendToTarget();
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataHandler.Listener
    public void onPlaybackMetadataUpdated(List<MetadataItem> list) {
        this.eventHandler.obtainMessage(11, list).sendToTarget();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackModeChange(PlaybackQueueManager playbackQueueManager, PlaybackModeContainer playbackModeContainer) {
        this.eventHandler.obtainMessage(26, playbackModeContainer).sendToTarget();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueChanged(PlaybackQueueManager playbackQueueManager, int i10) {
        if (i10 == 7) {
            long j10 = this.preCreateStationPosition;
            if (j10 != -1) {
                this.currentItemEndPosition = j10;
                this.preCreateStationPosition = -1L;
            } else {
                this.currentItemEndPosition = getCurrentPosition();
            }
        } else {
            this.currentItemEndPosition = getCurrentPosition();
        }
        notifyItemEnded(this.currentQueueItem);
        preparePlayer();
        this.eventHandler.obtainMessage(6, playbackQueueManager.getUpcomingItems()).sendToTarget();
        this.lastExceptionInfo = null;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueError(PlaybackQueueManager playbackQueueManager, Exception exc) {
        this.eventHandler.obtainMessage(3, new MediaPlayerException(3, exc)).sendToTarget();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueItemMetadataChanged(PlaybackQueueManager playbackQueueManager, PlayerQueueItem playerQueueItem) {
        if (playerQueueItem.getPlaybackQueueId() == this.playbackQueueId) {
            this.currentQueueItem = playbackQueueManager.getItemAtIndex(playbackQueueManager.getCurrentIndex());
            this.eventHandler.obtainMessage(12, playerQueueItem).sendToTarget();
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueItemProviderError(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemProvider playbackQueueItemProvider, Exception exc) {
        this.eventHandler.obtainMessage(3, new MediaPlayerException(3, exc)).sendToTarget();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueItemsAdded(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemsAdded playbackQueueItemsAdded) {
        this.eventHandler.obtainMessage(7, playbackQueueItemsAdded).sendToTarget();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueUpdated(PlaybackQueueManager playbackQueueManager, PlaybackQueueUpdate playbackQueueUpdate) {
        boolean z10;
        boolean z11;
        int insertionType = playbackQueueUpdate.getInsertionType();
        PlaybackQueueUpdate.UpdateType updateType = playbackQueueUpdate.updateType();
        int currentIndex = playbackQueueManager.getCurrentIndex();
        long idAtIndex = playbackQueueManager.getIdAtIndex(currentIndex);
        if (currentIndex == -1) {
            this.currentQueueItem = null;
            this.player.stop();
            handlePlaybackWindowIndexChange(Timeline.EMPTY, -1);
        } else if (insertionType == 7) {
            long j10 = this.preCreateStationPosition;
            if (j10 != -1) {
                this.currentItemEndPosition = j10;
                this.preCreateStationPosition = -1L;
            }
            this.playbackQueueId = idAtIndex;
            this.player.setPlayWhenReady(this.playWhenQueuePrepared);
        } else if (insertionType == 8) {
            this.playbackQueueId = idAtIndex;
            if (this.player.isPlaying() && (z11 = this.playWhenQueuePrepared)) {
                this.player.setPlayWhenReady(z11);
            } else if (!this.player.isPlaying() && !(z10 = this.playWhenQueuePrepared)) {
                this.player.setPlayWhenReady(z10);
            }
            try {
                ExoPlayer exoPlayer = this.player;
                exoPlayer.seekTo(exoPlayer.getCurrentPosition());
            } catch (Exception e10) {
                e10.toString();
            }
        } else if (insertionType != 9 && idAtIndex != this.playbackQueueId && currentIndex >= 0 && currentIndex < this.playbackWindowCount) {
            try {
                this.player.seekTo(currentIndex, this.pendingSeekPosition);
            } catch (IllegalSeekPositionException unused) {
            }
        } else if (insertionType == 9) {
            this.player.invalidateNonPlayingMediaPeriodQueue();
        } else if (updateType == PlaybackQueueUpdate.UpdateType.ITEM_AUDIO_QUALITY_CHANGED) {
            this.player.invalidateMediaPeriodQueue();
        }
        this.eventHandler.obtainMessage(6, playbackQueueManager.getUpcomingItems()).sendToTarget();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackRepeatModeChanged(PlaybackQueueManager playbackQueueManager, int i10) {
        this.eventHandler.obtainMessage(8, i10, 0).sendToTarget();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackShuffleModeChanged(PlaybackQueueManager playbackQueueManager, int i10) {
        this.eventHandler.obtainMessage(9, i10, 0).sendToTarget();
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0154  */
    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        Exception sourceException;
        int i10;
        int i11;
        boolean zIsFileUrl;
        String assetUrl;
        int i12 = exoPlaybackException.type;
        this.player.getCurrentPosition();
        this.onPlayerErrorPosition = this.player.getCurrentPosition();
        PlayerQueueItem currentItem = getCurrentItem();
        PlayerMediaItem item = currentItem != null ? currentItem.getItem() : null;
        Bundle currentMediaAssetInfo = getCurrentMediaAssetInfo();
        if (currentMediaAssetInfo != null) {
            currentMediaAssetInfo.getString("source");
            currentMediaAssetInfo.getString("url");
        }
        if (this.currentItemHasPlayed && this.savedPlaybackPosition == -1) {
            this.savedPlaybackPosition = getCurrentPosition();
        }
        int i13 = exoPlaybackException.type;
        if (i13 == 0) {
            sourceException = exoPlaybackException.getSourceException();
            Throwable cause = sourceException != null ? sourceException.getCause() : null;
            Throwable cause2 = cause != null ? cause.getCause() : null;
            if (isBehindLiveWindowException(sourceException) && this.playWhenReady) {
                this.playWhenQueuePrepared = true;
                preparePlayer();
                return;
            }
            if (sourceException instanceof CorruptedFileException) {
                removeCache(item);
            }
            if ((sourceException instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) sourceException).responseCode == 416) {
                removeCache(item);
            }
            if (sourceException instanceof MediaPlayerException) {
                i10 = ((MediaPlayerException) sourceException).getType() != 8 ? 1 : 8;
            }
            if (sourceException instanceof UnhandledDialogException) {
                i10 = 13;
            }
            if ((sourceException instanceof NetworkConnectionDeniedException) || (sourceException instanceof MediaAssetNotFoundException) || (sourceException instanceof SocketTimeoutException) || (cause instanceof HttpDataSource.HttpDataSourceException) || (sourceException instanceof HttpDataSource.HttpDataSourceException)) {
                if (cause2 != null) {
                    sourceException = (Exception) cause2;
                } else if (cause != null) {
                    sourceException = (Exception) cause;
                }
                i10 = 14;
            }
            Objects.toString(sourceException);
            Objects.toString(cause);
            Objects.toString(cause2);
            i11 = ((sourceException instanceof MediaPlayerException) && (cause instanceof HttpDataSource.HttpDataSourceException)) ? 14 : i10;
            boolean zShouldSkipToNextItem = shouldSkipToNextItem(sourceException, i11, this.playerContext);
            String.format("shouldSkipToNext: %b, cause: %s, type: %d", Boolean.valueOf(zShouldSkipToNextItem), sourceException, Integer.valueOf(i11));
            if (zShouldSkipToNextItem && this.playerContext.getPlaybackStoreConfiguration().isThirdPartyAccountValid()) {
                maybeSkipToNextAsset();
            }
        } else if (i13 != 1) {
            sourceException = i13 != 2 ? null : exoPlaybackException.getUnexpectedException();
            i11 = 0;
        } else {
            sourceException = exoPlaybackException.getRendererException();
            String message = sourceException.getMessage();
            if (item != null) {
                if (item.getAssetUrl() != null) {
                    assetUrl = item.getAssetUrl();
                    zIsFileUrl = URLUtil.isFileUrl(assetUrl);
                } else {
                    assetUrl = null;
                    zIsFileUrl = false;
                }
                if (zIsFileUrl) {
                    item.getAssetUrl();
                }
                message = message + " assetUrl " + assetUrl + " playbackId " + item.getPlaybackStoreId() + " is playable " + item.isPlayableContent();
            } else {
                zIsFileUrl = false;
            }
            boolean z10 = sourceException instanceof DrmException;
            if (z10 || (sourceException instanceof DrmSession.DrmSessionException)) {
                if (z10 && item != null) {
                    ((DrmException) sourceException).setItemPersistentId(item.getPersistentId());
                }
                this.eventHandler.obtainMessage(20, Pair.create(message, Boolean.valueOf(zIsFileUrl))).sendToTarget();
                i11 = 2;
            } else {
                if (sourceException instanceof AudioRendererException) {
                    this.eventHandler.obtainMessage(21, Pair.create(message + " error code " + ((AudioRendererException) sourceException).getErrorCode(), Boolean.valueOf(zIsFileUrl))).sendToTarget();
                }
                i11 = 0;
            }
            removeCache(item);
            if (i11 != 2) {
                maybeSkipToNextAsset();
            }
        }
        if (sourceException != null) {
            if ((sourceException instanceof MediaPlayerException) && !((MediaPlayerException) sourceException).getCanSuppressSequential()) {
                this.lastExceptionInfo = null;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            LastExceptionInfo lastExceptionInfo = this.lastExceptionInfo;
            boolean z11 = lastExceptionInfo == null || !lastExceptionInfo.isDuplicate(sourceException, jElapsedRealtime);
            LastExceptionInfo lastExceptionInfo2 = this.lastExceptionInfo;
            Objects.toString(lastExceptionInfo2 != null ? lastExceptionInfo2.exception : null);
            if (z11) {
                sendNotifyPlayerError(i11, sourceException, currentMediaAssetInfo);
            }
            this.lastExceptionInfo = new LastExceptionInfo(sourceException, SystemClock.elapsedRealtime());
        }
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerStateChanged(boolean z10, int i10) {
        String playerState = formatPlayerState(i10);
        StringBuilder sb2 = new StringBuilder("onPlayerStateChanged: playWhenReady = ");
        sb2.append(z10);
        sb2.append(", state = ");
        sb2.append(playerState);
        if (z10 && i10 == 3) {
            this.lastExceptionInfo = null;
            this.savedPlaybackPosition = -1L;
            this.currentItemHasPlayed = true;
        }
        if (this.playWhenReady == z10 && this.playbackState == i10) {
            return;
        }
        if (i10 != 4) {
            int iConvertPlayerState = convertPlayerState(this.playbackState, this.playWhenReady);
            int iConvertPlayerState2 = convertPlayerState(i10, z10);
            if (iConvertPlayerState != iConvertPlayerState2) {
                this.eventHandler.obtainMessage(1, iConvertPlayerState, iConvertPlayerState2).sendToTarget();
            }
            if ((this.playbackState == 2 || i10 == 2) && this.playbackState != i10) {
                this.eventHandler.obtainMessage(5, i10 == 2 ? 1 : 0, 0).sendToTarget();
            }
            if (i10 == 1) {
                this.playbackWindowCount = 0;
                this.currentWindowSeekable = false;
                this.currentWindowDynamic = false;
                if (this.playbackState == 4) {
                    this.eventHandler.sendEmptyMessage(19);
                }
            }
        } else if (this.playbackState != i10) {
            this.currentItemEndPosition = getCurrentPosition();
            notifyItemEnded(this.currentQueueItem);
            this.currentItemEndPosition = -1L;
            this.player.stop();
        }
        if (this.playbackState != 3 && i10 == 3) {
            this.playbackEventControl.maybeEndEvent(this.playbackQueueId);
            this.playbackRetryCount = 0;
        }
        this.playWhenReady = z10;
        this.playbackState = i10;
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPositionDiscontinuity(int i10) {
        String.format("onPositionDiscontinuity: %d", Integer.valueOf(i10));
        handlePlaybackWindowIndexChange(this.player.getCurrentTimeline(), i10);
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onReadyToAddContinuousProvider(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemProvider.CancellationContext cancellationContext) {
        this.eventHandler.obtainMessage(18, cancellationContext).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onRenderedAudioFirstFrame() {
        this.playbackEventControl.onRenderedAudioFirstFrame();
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onSeekProcessed() {
        if (this.pendingSeekEndPosition != -1) {
            this.eventHandler.obtainMessage(15, Pair.create(Long.valueOf(this.pendingSeekStartPosition), Long.valueOf(this.pendingSeekEndPosition))).sendToTarget();
        }
        this.pendingSeekPosition = -1L;
        this.pendingSeekStartPosition = -1L;
        this.pendingSeekEndPosition = -1L;
    }

    @Override // com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener
    public void onSourcePrepared(long j10) {
        Bundle mediaPeriodAssetInfo = this.mediaSource.getMediaPeriodAssetInfo(j10);
        if (mediaPeriodAssetInfo != null) {
            mediaPeriodAssetInfo.getString("source");
            mediaPeriodAssetInfo.getString("url");
            this.queueIdToAssetInfo.put(Long.valueOf(j10), mediaPeriodAssetInfo);
        }
    }

    @Override // com.apple.android.music.playback.player.text.TextHandler.Listener
    public void onTextOutput(List<PlayerTimedTextItem> list) {
        if (this.timedTextOutput != null) {
            this.timedTextOutputHandler.obtainMessage(17, list).sendToTarget();
        }
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onTimelineChanged(Timeline timeline, int i10) {
        String.format("onTimelineChanged: reason = %d, windowCount = %d, periodCount = %d", Integer.valueOf(i10), Integer.valueOf(timeline.getWindowCount()), Integer.valueOf(timeline.getPeriodCount()));
        handlePlaybackWindowIndexChange(timeline, -1);
        this.playbackWindowCount = timeline.getWindowCount();
        boolean z10 = false;
        this.currentWindowSeekable = !timeline.isEmpty() && this.player.isCurrentWindowSeekable();
        if (!timeline.isEmpty() && this.player.isCurrentWindowDynamic()) {
            z10 = true;
        }
        this.currentWindowDynamic = z10;
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        long currentPosition = getCurrentPosition();
        if (currentPosition > this.currentItemEndPosition) {
            this.currentItemEndPosition = currentPosition;
        }
        updateAvailableTracks();
        MediaPlayerUtil.INSTANCE.dumpTrackSelections(this.trackSelector, trackSelectionArray);
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoDisabled(DecoderCounters decoderCounters) {
        onVideoSizeChanged(0, 0, 0, 1.0f);
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoSizeChanged(int i10, int i11, int i12, float f10) {
        if (i10 == this.videoWidth && i11 == this.videoHeight) {
            return;
        }
        this.videoWidth = i10;
        this.videoHeight = i11;
        this.videoPixelAspectRatio = f10;
        this.eventHandler.obtainMessage(13, i10, i11, Float.valueOf(f10)).sendToTarget();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext.Listener
    public void onVolumeNormalizationChanged() {
        boolean zIsVolumeNormalizationEnabled = this.playerContext.isVolumeNormalizationEnabled();
        for (Renderer renderer : this.renderers) {
            if (renderer instanceof SVAudioRendererV2) {
                this.player.createMessage(renderer).setType(10001).setPayload(Boolean.valueOf(zIsVolumeNormalizationEnabled)).send();
                this.player.createMessage(renderer).setType(2).setPayload(Float.valueOf(1.0f)).send();
            }
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void pause() {
        if (!this.playWhenReady || this.playbackWindowCount <= 0) {
            return;
        }
        this.fadeControl.isCrossFadeInProgress();
        this.playWhenQueuePrepared = false;
        this.player.setPlayWhenReady(false);
        if (canSeek()) {
            PlayerPersistenceHelper.saveState(this.playerContext, this.playbackQueueId, this.player.getCurrentPosition());
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void play() {
        PlayerQueueItem currentItem = getCurrentItem();
        this.leaseManager.setPlaybackInitiationMode(PlaybackInitiationMode.USER_TAP_PLAY, currentItem != null ? currentItem.getItem() : null);
        int itemCount = this.playbackQueueManager.getItemCount();
        if (this.playbackWindowCount <= 0) {
            if (itemCount > 0) {
                this.playWhenQueuePrepared = true;
                preparePlayer();
                return;
            }
            return;
        }
        if (!this.playWhenReady) {
            this.player.setPlayWhenReady(true);
        }
        if (isLiveStream() && isCurrentPositionBehindDefaultPosition()) {
            this.player.seekToDefaultPosition();
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void populatePlayActivityEventForIndex(PlayActivityEventBuilder playActivityEventBuilder, int i10) {
        this.playbackQueueManager.populatePlayActivityEventForIndex(playActivityEventBuilder, i10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void populatePlayActivityEventForQueueId(PlayActivityEventBuilder playActivityEventBuilder, long j10) {
        PlaybackQueueManager playbackQueueManager = this.playbackQueueManager;
        playbackQueueManager.populatePlayActivityEventForIndex(playActivityEventBuilder, playbackQueueManager.indexOfId(j10));
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void prepare(PlaybackQueueItemProvider playbackQueueItemProvider) {
        prepare(playbackQueueItemProvider, false);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void release() throws Throwable {
        ArrayList<C23435a> arrayList;
        this.currentItemEndPosition = getCurrentPosition();
        if (this.playbackQueueId != -1 && canSeek()) {
            PlayerPersistenceHelper.saveState(this.playerContext, this.playbackQueueId, this.currentItemEndPosition);
        }
        notifyItemEnded(this.currentQueueItem);
        this.queueIdToAssetInfo.clear();
        this.player.stop();
        this.player.release();
        this.downloadManager.release();
        this.playbackQueueManager.release();
        this.leaseManager.release();
        this.eventHandler.removeCallbacksAndMessages(null);
        C23437c c23437c = C23437c.f78255d;
        synchronized (c23437c) {
            try {
                int i10 = c23437c.f78258c;
                if (i10 > 0) {
                    c23437c.f78258c = i10 - 1;
                }
                if (c23437c.f78258c == 0 && (arrayList = c23437c.f78257b) != null) {
                    arrayList.size();
                    for (int i11 = 0; i11 < c23437c.f78257b.size(); i11++) {
                        C23435a c23435a = c23437c.f78257b.get(i11);
                        if (c23435a != null) {
                            c23435a.m29723a();
                            synchronized (c23435a) {
                                try {
                                    c23435a.m29723a();
                                    SVAudioRendererV2 sVAudioRendererV2 = c23435a.f78252a;
                                    if (sVAudioRendererV2 != null) {
                                        sVAudioRendererV2.destroy();
                                        c23435a.f78252a = null;
                                    }
                                    c23435a.f78253b = 0;
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }
                    c23437c.f78257b = null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        MediaAssetCacheManager.INSTANCE.release();
        this.drmManager.release();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void removeListener(MediaPlayer.Listener listener) {
        this.listeners.remove(listener);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void removeProvider(PlaybackQueueItemProvider playbackQueueItemProvider) {
        this.playbackQueueManager.removeProvider(playbackQueueItemProvider);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void removeQueueItemWithId(long j10) {
        this.playbackQueueManager.removeItemWithId(j10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void restoreState(boolean z10) {
        this.leaseManager.setPlaybackInitiationMode(PlaybackInitiationMode.PLAYER_RESTORATION);
        this.playbackQueueManager.restoreState();
        this.savedPlaybackPosition = PlayerPersistenceHelper.loadState(this.playerContext, this.playbackQueueManager.getIdAtIndex(this.playbackQueueManager.getCurrentIndex()));
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean retry() {
        this.playbackQueueManager.getCurrentIndex();
        int i10 = this.playbackRetryCount;
        if (i10 >= 2) {
            return false;
        }
        this.lastExceptionInfo = null;
        this.playbackRetryCount = i10 + 1;
        this.player.retry();
        return true;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void seekToPosition(long j10) {
        String.format("seekToPosition: %d", Long.valueOf(j10));
        try {
            if (!canSeek()) {
                if (this.playbackWindowCount == 0) {
                    this.pendingSeekPosition = j10;
                }
            } else {
                long jMax = Math.max(0L, Math.min(j10, this.player.getDuration()));
                long currentPosition = this.player.getCurrentPosition();
                this.pendingSeekStartPosition = currentPosition;
                this.pendingSeekEndPosition = jMax;
                this.eventHandler.obtainMessage(14, Pair.create(Long.valueOf(currentPosition), Long.valueOf(this.pendingSeekEndPosition))).sendToTarget();
                this.player.seekTo(jMax);
            }
        } catch (IllegalSeekPositionException e10) {
            e10.toString();
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setContinuousPlaybackState(boolean z10) {
        if (!z10) {
            this.eventHandler.removeMessages(18);
        }
        this.playbackQueueManager.setContinuousPlaybackState(z10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setCrossFadeDuration(int i10) {
        this.fadeControl.setCrossFadeDuration(i10);
        long j10 = i10 * 1000000;
        AudioFadeControl.AudioFadeTransition audioFadeTransition = new AudioFadeControl.AudioFadeTransition(this.fadeInTransition.getEffectType(), j10, this.fadeInTransition.getCoefficient());
        AudioFadeControl.AudioFadeTransition audioFadeTransition2 = new AudioFadeControl.AudioFadeTransition(this.fadeOutTransition.getEffectType(), j10, this.fadeOutTransition.getCoefficient());
        this.fadeControl.setFadeAudioEffect(AudioFadeControl.FadeType.FADE_IN, audioFadeTransition);
        this.fadeControl.setFadeAudioEffect(AudioFadeControl.FadeType.FADE_OUT, audioFadeTransition2);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setCrossFadeState(int i10) {
        this.fadeControl.setCrossFadeState(i10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setHttpConnectTimeout(int i10) {
        this.dataSourceFactory.setConnectTimeout(i10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setHttpReadTimeout(int i10) {
        this.dataSourceFactory.setReadTimeout(i10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setItemPositionProvider(PlayerMediaItemPositionProvider playerMediaItemPositionProvider) {
        this.itemPositionProvider = playerMediaItemPositionProvider;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setMediaAssetCacheUpdateWhenReady() {
        this.eventHandler.obtainMessage(29).sendToTarget();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setPauseReason(int i10) {
        this.pauseReason = i10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setPlaybackIndex(int i10) {
        boolean z10;
        String.format("setPlaybackIndex: %d", Integer.valueOf(i10));
        if (this.playbackWindowIndex != -1) {
            z10 = this.playbackState != 1;
        }
        int currentIndex = z10 ? this.playbackWindowIndex : this.playbackQueueManager.getCurrentIndex();
        int iClampItemIndex = this.playbackQueueManager.clampItemIndex(i10);
        if (!this.playbackQueueManager.isItemAtIndexPlayable(iClampItemIndex)) {
            int i11 = i10 + currentIndex;
            if (i11 > 0) {
                iClampItemIndex = this.playbackQueueManager.nextItemIndexForIndex(iClampItemIndex);
            } else if (i11 < 0) {
                iClampItemIndex = this.playbackQueueManager.previousItemIndexForIndex(iClampItemIndex);
            }
        }
        if (iClampItemIndex == currentIndex || iClampItemIndex == -1) {
            return;
        }
        if (z10) {
            this.currentItemEndPosition = getCurrentPosition();
            this.player.seekToDefaultPosition(iClampItemIndex);
        } else {
            this.playbackQueueManager.setCurrentIndex(iClampItemIndex);
            this.playbackQueueId = this.playbackQueueManager.getIdAtIndex(iClampItemIndex);
            this.currentQueueItem = this.playbackQueueManager.getItemAtIndex(iClampItemIndex);
            this.eventHandler.obtainMessage(4, currentIndex, iClampItemIndex).sendToTarget();
            this.eventHandler.obtainMessage(6, this.playbackQueueManager.getUpcomingItems()).sendToTarget();
            if (this.savedPlaybackPosition != -1) {
                this.savedPlaybackPosition = -1L;
            }
        }
        this.pendingSeekPosition = -1L;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean setPlaybackIndexFromQueueId(long j10) {
        int iIndexOfId = this.playbackQueueManager.indexOfId(j10);
        if (iIndexOfId == -1) {
            return false;
        }
        setPlaybackIndex(iIndexOfId);
        return true;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setQueueUpcomingItemsMaxCount(int i10) {
        this.playbackQueueManager.setUpcomingItemsMaxCount(i10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setRadioLikeState(int i10) {
        this.playbackQueueManager.setRadioLikeStateForIndex(this.playbackWindowIndex != -1 ? this.playbackWindowIndex : this.playbackQueueManager.getCurrentIndex(), i10);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setRepeatMode(int i10) {
        boolean zIsCrossFadeInProgress = this.fadeControl.isCrossFadeInProgress();
        if (!canSetRepeatMode() || zIsCrossFadeInProgress) {
            return;
        }
        this.playbackQueueManager.setRepeatMode(i10);
        this.player.setRepeatMode(convertRepeatMode(i10));
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setShuffleMode(int i10) {
        boolean zIsCrossFadeInProgress = this.fadeControl.isCrossFadeInProgress();
        if (!canSetShuffleMode() || zIsCrossFadeInProgress) {
            return;
        }
        this.playbackQueueManager.setShuffleMode(i10);
        this.player.setShuffleModeEnabled(i10 == 1);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setTimedTextOutputHandler(TimedTextOutput timedTextOutput, Handler handler) {
        Handler handler2 = this.timedTextOutputHandler;
        if (handler2 != null) {
            handler2.removeMessages(17);
        }
        this.timedTextOutput = timedTextOutput;
        if (timedTextOutput == null) {
            this.timedTextOutputHandler = null;
        } else if (handler == null) {
            this.timedTextOutputHandler = Looper.myLooper() == null ? new Handler(this.eventHandler.getLooper(), this) : new Handler(Looper.myLooper(), this);
        } else {
            this.timedTextOutputHandler = new Handler(handler.getLooper(), this);
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setTimedTextTrackSelection(MediaPlayerTrackInfo mediaPlayerTrackInfo) {
        TrackGroupArray trackGroups;
        int selectedTrackGroupIndex;
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = this.trackSelector.getCurrentMappedTrackInfo();
        if (currentMappedTrackInfo == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= this.player.getRendererCount()) {
                i10 = -1;
                break;
            } else if (3 == this.player.getRendererType(i10)) {
                break;
            } else {
                i10++;
            }
        }
        if (mediaPlayerTrackInfo == null) {
            DefaultTrackSelector.ParametersBuilder parametersBuilderBuildUpon = this.trackSelector.getParameters().buildUpon();
            parametersBuilderBuildUpon.clearSelectionOverrides(i10).setRendererDisabled(i10, true);
            this.trackSelector.setParameters(parametersBuilderBuildUpon);
            return;
        }
        mediaPlayerTrackInfo.getType();
        int id2 = mediaPlayerTrackInfo.getId();
        if (i10 != -1 && (selectedTrackGroupIndex = getSelectedTrackGroupIndex((trackGroups = currentMappedTrackInfo.getTrackGroups(i10)), id2)) >= 0) {
            DefaultTrackSelector.ParametersBuilder parametersBuilderBuildUpon2 = this.trackSelector.getParameters().buildUpon();
            parametersBuilderBuildUpon2.clearSelectionOverrides(i10).setRendererDisabled(i10, false).setSelectionOverride(i10, trackGroups, new DefaultTrackSelector.SelectionOverride(selectedTrackGroupIndex, 0));
            this.trackSelector.setParameters(parametersBuilderBuildUpon2);
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setVideoOutputSurface(Surface surface) {
        ArrayList arrayList = new ArrayList();
        for (Renderer renderer : this.renderers) {
            if (renderer.getTrackType() == 2) {
                arrayList.add(this.player.createMessage(renderer).setType(1).setPayload(surface).send());
            }
        }
        Surface surface2 = this.videoOutputSurface;
        if (surface2 != null && surface2 != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((PlayerMessage) it.next()).blockUntilDelivered();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        this.videoOutputSurface = surface;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setVocalAttenuationLevel(float f10) {
        String audioMimeType;
        VocalAttenuationStateProvider.Companion companion = VocalAttenuationStateProvider.INSTANCE;
        if (!companion.isDeviceSupported() || (audioMimeType = getAudioMimeType()) == null || audioMimeType.isEmpty() || !companion.isCodecInputSupported(audioMimeType)) {
            return;
        }
        int i10 = 0;
        while (true) {
            Renderer[] rendererArr = this.renderers;
            if (i10 >= rendererArr.length) {
                return;
            }
            Renderer renderer = rendererArr[i10];
            if (renderer instanceof SVAudioRendererV2) {
                renderer.getClass();
                this.renderers[i10].getTrackType();
                this.renderers[i10].getState();
                ((SVAudioRendererV2) this.renderers[i10]).getVocalsAudioProcessor().setLevel(f10);
            }
            i10++;
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setVocalAttenuationMode(int i10) {
        String audioMimeType;
        VocalAttenuationStateProvider.Companion companion = VocalAttenuationStateProvider.INSTANCE;
        if (companion.isDeviceSupported() && (audioMimeType = getAudioMimeType()) != null && !audioMimeType.isEmpty() && companion.isCodecInputSupported(audioMimeType)) {
            int i11 = 0;
            while (true) {
                Renderer[] rendererArr = this.renderers;
                if (i11 >= rendererArr.length) {
                    break;
                }
                Renderer renderer = rendererArr[i11];
                if (renderer instanceof SVAudioRendererV2) {
                    renderer.getClass();
                    this.renderers[i11].getTrackType();
                    this.renderers[i11].getState();
                    ((SVAudioRendererV2) this.renderers[i11]).getVocalsAudioProcessor().setMode(i10);
                }
                i11++;
            }
            if (this.vocalAttenuationMode != i10) {
                this.eventHandler.obtainMessage(32, Integer.valueOf(i10)).sendToTarget();
            }
            this.vocalAttenuationMode = i10;
            updateVocalAttenuationStateProvider();
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setVolume(float f10) {
        if (this.fadeControl.isCrossFadeInProgress()) {
            return;
        }
        this.audioVolume = f10;
        Float fValueOf = Float.valueOf(f10);
        for (Renderer renderer : this.renderers) {
            if (renderer.getTrackType() == 1) {
                this.player.createMessage(renderer).setType(2).setPayload(fValueOf).send();
            }
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void stop() {
        this.queueIdToAssetInfo.clear();
        this.pendingSeekPosition = -1L;
        this.playWhenQueuePrepared = false;
        this.player.setPlayWhenReady(false);
        this.currentItemEndPosition = getCurrentPosition();
        boolean zCanSeek = canSeek();
        notifyItemEnded(this.currentQueueItem);
        this.player.stop();
        if (zCanSeek) {
            PlayerPersistenceHelper.saveState(this.playerContext, this.playbackQueueId, this.currentItemEndPosition);
            this.savedPlaybackPosition = this.currentItemEndPosition;
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void prepare(PlaybackQueueItemProvider playbackQueueItemProvider, boolean z10) {
        prepare(playbackQueueItemProvider, 1, z10, -1);
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void prepare(PlaybackQueueItemProvider playbackQueueItemProvider, int i10, boolean z10, int i11) {
        String.format("prepare: queueProvider = %s, playWhenReady = %b", playbackQueueItemProvider, Boolean.valueOf(z10));
        this.pendingSeekPosition = i11 == -1 ? -1L : i11;
        this.savedPlaybackPosition = -1L;
        this.playWhenQueuePrepared = z10;
        this.leaseManager.setPlaybackInitiationMode(PlaybackInitiationMode.USER_TAP_ITEM);
        if (i10 == 7) {
            this.preCreateStationPosition = getCurrentPosition();
        }
        this.playbackQueueManager.addItems(playbackQueueItemProvider, i10);
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener
    public void onLeaseAcquired() {
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioDisabled(DecoderCounters decoderCounters) {
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioEnabled(DecoderCounters decoderCounters) {
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioSessionId(int i10) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onIsPlayingChanged(boolean z10) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onLoadingChanged(boolean z10) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueTimelineInvalidated(PlaybackQueueManager playbackQueueManager) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlaybackSuppressionReasonChanged(int i10) {
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onRenderedFirstFrame(Surface surface) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onRepeatModeChanged(int i10) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onShuffleModeEnabledChanged(boolean z10) {
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoEnabled(DecoderCounters decoderCounters) {
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoInputFormatChanged(Format format) {
    }

    @Override // com.apple.android.music.playback.player.mediasource.AssetRequestCallback
    public void onAssetRequestComplete(PlayerMediaItem playerMediaItem, MediaAssetInfo mediaAssetInfo) {
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onDroppedFrames(int i10, long j10) {
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioSinkUnderrun(int i10, long j10, long j11) {
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoDecoderInitialized(String str, long j10, long j11) {
    }
}
