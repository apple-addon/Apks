package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class ExoMediaPlayer implements com.apple.android.music.playback.player.MediaPlayer, com.google.android.exoplayer2.Player.EventListener, com.apple.android.music.playback.queue.PlaybackQueueManager.Listener, com.google.android.exoplayer2.audio.AudioRendererEventListener, com.google.android.exoplayer2.video.VideoRendererEventListener, com.apple.android.music.playback.player.metadata.MetadataHandler.Listener, com.apple.android.music.playback.player.text.TextHandler.Listener, android.os.Handler.Callback, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener, com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener, com.apple.android.music.playback.player.cache.MediaAssetCacheManager.UpdatedListener, com.apple.android.music.playback.player.MediaPlayerContext.Listener, com.apple.android.music.playback.player.mediasource.AssetRequestCallback {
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
    private static final java.lang.String TAG = "MediaPlayer";
    private final com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager assetRequestManager;
    private final int audioRendererCount;
    private float audioVolume;
    private final java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> availableTracks;
    private final com.google.android.exoplayer2.upstream.BandwidthMeter bandwidthMonitor;
    private long currentItemEndPosition;
    private boolean currentItemHasPlayed;
    private volatile com.apple.android.music.playback.model.PlayerQueueItem currentQueueItem;
    private com.google.android.exoplayer2.Format currentTrackFormat;
    private volatile boolean currentWindowDynamic;
    private volatile boolean currentWindowSeekable;
    private final com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory dataSourceFactory;
    private final com.apple.android.music.playback.player.cache.MediaAssetDownloadManager downloadManager;
    private final com.google.android.exoplayer2.drm.appledrm.DrmManager drmManager;
    private final android.os.Handler eventHandler;
    private final com.google.android.exoplayer2.AudioFadeControl fadeControl;
    private final com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition fadeInTransition;
    private final com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition fadeOutTransition;
    private com.apple.android.music.playback.player.PlayerMediaItemPositionProvider itemPositionProvider;
    private com.apple.android.music.playback.player.ExoMediaPlayer.LastExceptionInfo lastExceptionInfo;
    private final com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager leaseManager;
    private final java.util.Set<com.apple.android.music.playback.player.MediaPlayer.Listener> listeners;
    private boolean mediaAssetCacheScanCompleted;
    private boolean mediaAssetCacheUpdateWhenReady;
    private com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource mediaSource;
    private final com.apple.android.music.playback.player.metadata.MetadataHandler metadataHandler;
    private long onPlayerErrorPosition;
    private int pauseReason;
    private final com.apple.android.music.playback.model.MediaAssetCacheInfoList pendingMediaAssetCacheInfoList;
    private long pendingSeekEndPosition;
    private long pendingSeekPosition;
    private long pendingSeekStartPosition;
    private boolean playWhenQueuePrepared;
    private volatile boolean playWhenReady;
    private final com.apple.android.music.playback.player.PlaybackEventControl playbackEventControl;
    private volatile long playbackQueueId;
    private final com.apple.android.music.playback.queue.PlaybackQueueManager playbackQueueManager;
    private int playbackRetryCount;
    private volatile int playbackState;
    private volatile int playbackWindowCount;
    private volatile int playbackWindowIndex;
    private final com.google.android.exoplayer2.ExoPlayer player;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private long preCreateStationPosition;
    private java.util.HashMap<java.lang.Long, android.os.Bundle> queueIdToAssetInfo;
    private final com.google.android.exoplayer2.Renderer[] renderers;
    private long savedPlaybackPosition;
    private final com.apple.android.music.playback.model.MediaAssetCacheInfoList scanMediaAssetCacheInfoList;
    private final java.util.Set<com.apple.android.music.playback.player.MediaPlayer.SkipInProgressListener> skipInProgressListeners;
    private final com.apple.android.music.playback.player.text.TextHandler textHandler;
    private com.apple.android.music.playback.player.TimedTextOutput timedTextOutput;
    private android.os.Handler timedTextOutputHandler;
    private final com.apple.android.music.playback.player.PlayerTrackSelector trackSelector;
    private int videoHeight;
    private android.view.Surface videoOutputSurface;
    private float videoPixelAspectRatio;
    private final int videoRendererCount;
    private int videoWidth;
    private int vocalAttenuationMode;
    private com.apple.android.music.playback.player.VocalAttenuationStateProvider vocalAttenuationStateProvider;


    /* JADX INFO: compiled from: MusicApp */
    public static final class LastExceptionInfo {
        private static final long DUPLICATE_ERROR_DEBOUNCE_MS = 500;
        final java.lang.Exception exception;
        final long timestampMs;

        public LastExceptionInfo(java.lang.Exception r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.exception = r1
                r0.timestampMs = r2
                return
        }

        public boolean isDuplicate(java.lang.Exception r3, long r4) {
                r2 = this;
                long r0 = r2.timestampMs
                long r4 = r4 - r0
                r0 = 500(0x1f4, double:2.47E-321)
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 < 0) goto Lb
                r2 = 0
                return r2
            Lb:
                java.lang.Exception r2 = r2.exception
                boolean r4 = r2 instanceof com.apple.android.music.playback.model.MediaAssetNotFoundException
                if (r4 == 0) goto L17
                boolean r4 = r3 instanceof com.apple.android.music.playback.model.MediaAssetNotFoundException
                if (r4 == 0) goto L17
                r2 = 1
                return r2
            L17:
                java.lang.String r2 = r2.getMessage()
                java.lang.String r3 = r3.getMessage()
                boolean r2 = java.util.Objects.equals(r2, r3)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class ListenerDelegateImpl implements com.apple.android.music.playback.player.MediaPlayer.ListenerDelegate {
        java.lang.ref.WeakReference<com.apple.android.music.playback.player.ExoMediaPlayer> mediaPlayerRef;
        final /* synthetic */ com.apple.android.music.playback.player.ExoMediaPlayer this$0;

        public ListenerDelegateImpl(com.apple.android.music.playback.player.ExoMediaPlayer r1, com.apple.android.music.playback.player.ExoMediaPlayer r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
                r1.<init>(r2)
                r0.mediaPlayerRef = r1
                return
        }

        @Override // com.apple.android.music.playback.player.MediaPlayer.ListenerDelegate
        public void addListener(com.apple.android.music.playback.player.MediaPlayer.Listener r1) {
                r0 = this;
                java.lang.ref.WeakReference<com.apple.android.music.playback.player.ExoMediaPlayer> r0 = r0.mediaPlayerRef
                java.lang.Object r0 = r0.get()
                com.apple.android.music.playback.player.ExoMediaPlayer r0 = (com.apple.android.music.playback.player.ExoMediaPlayer) r0
                if (r0 != 0) goto Lb
                return
            Lb:
                r0.addListener(r1)
                return
        }

        @Override // com.apple.android.music.playback.player.MediaPlayer.ListenerDelegate
        public void removeListener(com.apple.android.music.playback.player.MediaPlayer.Listener r1) {
                r0 = this;
                java.lang.ref.WeakReference<com.apple.android.music.playback.player.ExoMediaPlayer> r0 = r0.mediaPlayerRef
                java.lang.Object r0 = r0.get()
                com.apple.android.music.playback.player.ExoMediaPlayer r0 = (com.apple.android.music.playback.player.ExoMediaPlayer) r0
                if (r0 != 0) goto Lb
                return
            Lb:
                r0.removeListener(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class PlaybackEventListenerImpl implements com.apple.android.music.playback.player.PlaybackEventControl.Listener {
        java.lang.ref.WeakReference<android.os.Handler> eventHandlerRef;

        public PlaybackEventListenerImpl(android.os.Handler r2) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.eventHandlerRef = r0
                return
        }

        @Override // com.apple.android.music.playback.player.PlaybackEventControl.Listener
        public void onDownloadEventData(java.lang.Object r2) {
                r1 = this;
                java.lang.ref.WeakReference<android.os.Handler> r1 = r1.eventHandlerRef
                java.lang.Object r1 = r1.get()
                android.os.Handler r1 = (android.os.Handler) r1
                if (r1 != 0) goto Lb
                return
            Lb:
                r0 = 23
                android.os.Message r1 = r1.obtainMessage(r0, r2)
                r1.sendToTarget()
                return
        }

        @Override // com.apple.android.music.playback.player.PlaybackEventControl.Listener
        public void onPlaybackEventData(java.lang.Object r2) {
                r1 = this;
                java.lang.ref.WeakReference<android.os.Handler> r1 = r1.eventHandlerRef
                java.lang.Object r1 = r1.get()
                android.os.Handler r1 = (android.os.Handler) r1
                if (r1 != 0) goto Lb
                return
            Lb:
                r0 = 22
                android.os.Message r1 = r1.obtainMessage(r0, r2)
                r1.sendToTarget()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class VariantChangedMsgPayload {
        public com.google.android.exoplayer2.Format newFormat;
        public com.google.android.exoplayer2.Format oldFormat;
        public long periodId;
        final /* synthetic */ com.apple.android.music.playback.player.ExoMediaPlayer this$0;
        public int trackVariant;

        public VariantChangedMsgPayload(com.apple.android.music.playback.player.ExoMediaPlayer r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }
    }

    public ExoMediaPlayer(com.apple.android.music.playback.player.MediaPlayerContext r23, android.os.Handler r24) {
            r22 = this;
            r2 = r22
            r8 = r23
            r2.<init>()
            r9 = -1
            r2.preCreateStationPosition = r9
            r11 = 0
            r2.currentTrackFormat = r11
            r2.playerContext = r8
            r8.addListener(r2)
            java.util.concurrent.CopyOnWriteArraySet r0 = new java.util.concurrent.CopyOnWriteArraySet
            r0.<init>()
            r2.listeners = r0
            java.util.concurrent.CopyOnWriteArraySet r0 = new java.util.concurrent.CopyOnWriteArraySet
            r0.<init>()
            r2.skipInProgressListeners = r0
            com.apple.android.music.playback.player.metadata.MetadataHandler r3 = new com.apple.android.music.playback.player.metadata.MetadataHandler
            r3.<init>()
            r2.metadataHandler = r3
            com.apple.android.music.playback.player.text.TextHandler r4 = new com.apple.android.music.playback.player.text.TextHandler
            r4.<init>()
            r2.textHandler = r4
            r4.addListener(r2)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl r12 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl
            r12.<init>(r8)
            r2.leaseManager = r12
            r12.addListener(r2)
            r3.addListener(r2)
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r0 = r24.getLooper()
            r1.<init>(r0, r2)
            r2.eventHandler = r1
            com.apple.android.music.playback.player.PlaybackEventControl r13 = new com.apple.android.music.playback.player.PlaybackEventControl
            com.apple.android.music.playback.player.ExoMediaPlayer$PlaybackEventListenerImpl r0 = new com.apple.android.music.playback.player.ExoMediaPlayer$PlaybackEventListenerImpl
            r0.<init>(r1)
            r13.<init>(r0, r1)
            r2.playbackEventControl = r13
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r14 = new com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition
            com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r0 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.LOGARITHMIC
            r14.<init>(r0)
            r2.fadeInTransition = r14
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r15 = new com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition
            com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r0 = com.google.android.exoplayer2.AudioFadeControl.FadeEffectType.EXPONENTIAL
            r15.<init>(r0)
            r2.fadeOutTransition = r15
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE
            r0.initialize(r8)
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            r0.initialize(r8, r2)
            com.apple.android.music.playback.drm.PlayerDrmManager r5 = new com.apple.android.music.playback.drm.PlayerDrmManager
            r5.<init>(r8, r12)
            r2.drmManager = r5
            ua.c r0 = p419ua.c.f76507d
            r0.b()
            android.content.Context r0 = r8.getApplicationContext()
            com.google.android.exoplayer2.audio.AudioCapabilities r6 = com.google.android.exoplayer2.audio.AudioCapabilities.getCapabilities(r0)
            android.content.Context r0 = r8.getApplicationContext()
            boolean r0 = requiresDelayOnAudioTrackReconfiguration(r0)
            if (r0 == 0) goto L9b
            android.content.Context r0 = r8.getApplicationContext()
            com.google.android.exoplayer2.Renderer[] r0 = createSimplifiedListOfRenderers(r0, r1, r2, r3, r4, r5, r6)
            r2 = r22
            goto Lad
        L9b:
            android.content.Context r0 = r8.getApplicationContext()
            r7 = r6
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r22
            r2 = r22
            com.google.android.exoplayer2.Renderer[] r0 = createRenderers(r0, r1, r2, r3, r4, r5, r6, r7)
            r3 = r4
            r6 = r7
        Lad:
            r2.renderers = r0
            int r4 = audioRendererCount(r0)
            r2.audioRendererCount = r4
            int r4 = videoRendererCount(r0)
            r2.videoRendererCount = r4
            com.google.android.exoplayer2.AudioFadeControl r4 = com.apple.android.music.playback.player.AudioFadeControlFactory.createFadeControl(r2, r8, r0, r15, r14)
            r2.fadeControl = r4
            com.apple.android.music.playback.player.PlayerTrackSelector r5 = new com.apple.android.music.playback.player.PlayerTrackSelector
            r5.<init>(r8, r4, r0, r6)
            r2.trackSelector = r5
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r6 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r6 = r6.useDefaultBandwidthMeter()
            if (r6 == 0) goto Ldd
            android.content.Context r6 = r8.getApplicationContext()
            com.google.android.exoplayer2.upstream.DefaultBandwidthMeter r6 = com.google.android.exoplayer2.upstream.DefaultBandwidthMeter.getSingletonInstance(r6)
        Lda:
            r21 = r6
            goto Le4
        Ldd:
            com.apple.android.music.playback.player.MovingAverageBandwidthMeter$Companion r6 = com.apple.android.music.playback.player.MovingAverageBandwidthMeter.Companion
            com.apple.android.music.playback.player.MovingAverageBandwidthMeter r6 = r6.getSingletonInstance()
            goto Lda
        Le4:
            android.os.Looper r17 = r1.getLooper()
            com.apple.android.music.playback.player.PlayerLoadControl r1 = new com.apple.android.music.playback.player.PlayerLoadControl
            r1.<init>(r2, r8)
            r16 = r0
            r19 = r1
            r20 = r4
            r18 = r5
            com.google.android.exoplayer2.ExoPlayer r0 = createPlayer(r16, r17, r18, r19, r20, r21)
            r1 = r16
            r4 = r18
            r6 = r21
            r2.player = r0
            boolean r5 = r0.getPlayWhenReady()
            r2.playWhenReady = r5
            int r5 = r0.getPlaybackState()
            r2.playbackState = r5
            r5 = 1065353216(0x3f800000, float:1.0)
            r2.audioVolume = r5
            r2.pendingSeekPosition = r9
            r2.pendingSeekStartPosition = r9
            r2.pendingSeekEndPosition = r9
            r2.savedPlaybackPosition = r9
            r2.videoOutputSurface = r11
            r5 = 0
            r2.videoWidth = r5
            r2.videoHeight = r5
            r7 = 0
            r2.videoPixelAspectRatio = r7
            java.util.LinkedHashSet r7 = new java.util.LinkedHashSet
            r7.<init>()
            java.util.Set r7 = java.util.Collections.synchronizedSet(r7)
            r2.availableTracks = r7
            r7 = -1
            r2.playbackWindowIndex = r7
            r2.playbackWindowCount = r5
            r2.playbackRetryCount = r5
            r2.playbackQueueId = r9
            r2.currentQueueItem = r11
            r2.currentWindowSeekable = r5
            r2.currentWindowDynamic = r5
            r2.currentItemEndPosition = r9
            r2.bandwidthMonitor = r6
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r7 = new com.apple.android.music.playback.model.MediaAssetCacheInfoList
            r7.<init>()
            r2.pendingMediaAssetCacheInfoList = r7
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r7 = new com.apple.android.music.playback.model.MediaAssetCacheInfoList
            r7.<init>()
            r2.scanMediaAssetCacheInfoList = r7
            com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager r7 = new com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager
            com.apple.android.music.playback.player.mediasource.AssetFlavorSelector r14 = new com.apple.android.music.playback.player.mediasource.AssetFlavorSelector
            r14.<init>(r8, r6)
            r7.<init>(r8, r14, r12)
            r2.assetRequestManager = r7
            com.apple.android.music.playback.player.cache.MediaAssetDownloadManager r7 = new com.apple.android.music.playback.player.cache.MediaAssetDownloadManager
            r7.<init>(r13)
            r2.downloadManager = r7
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r12 = new com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory
            com.google.android.exoplayer2.upstream.TransferListener r6 = r6.getTransferListener()
            r12.<init>(r8, r7, r6)
            r2.dataSourceFactory = r12
            android.os.Handler r6 = new android.os.Handler
            android.os.Looper r7 = r0.getPlaybackLooper()
            r6.<init>(r7, r2)
            com.apple.android.music.playback.queue.LocalPlaybackQueueManager r7 = new com.apple.android.music.playback.queue.LocalPlaybackQueueManager
            r12 = r24
            r7.<init>(r8, r6, r12)
            r2.playbackQueueManager = r7
            r7.addListener(r2)
            r3.addListener(r7)
            r0.addListener(r2)
            r2.mediaSource = r11
            r4.setMediaPlayer(r2)
            r4.setQueueManager(r7)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.queueIdToAssetInfo = r3
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r3 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r3 = r3.isExperimentalAdaptiveTrackSelectorEnabled()
            com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection.useExperimental(r3)
            Ba.M r3 = new Ba.M
            r4 = 5
            r3.<init>(r0, r4)
            com.apple.android.music.ttml.f.f50622e = r3
            r2.vocalAttenuationMode = r5
            com.apple.android.music.playback.player.VocalAttenuationStateProvider r0 = new com.apple.android.music.playback.player.VocalAttenuationStateProvider
            r0.<init>()
            r2.vocalAttenuationStateProvider = r0
            r0.setPlaybackQueueManager(r7)
            com.apple.android.music.playback.player.VocalAttenuationStateProvider r0 = r2.vocalAttenuationStateProvider
            r0.connectToAudioProviders(r1)
            r2.onVolumeNormalizationChanged()
            r2.onPlayerErrorPosition = r9
            return
    }

    private static int audioRendererCount(com.google.android.exoplayer2.Renderer[] r5) {
            int r0 = r5.length
            r1 = 0
            r2 = r1
        L3:
            if (r1 >= r0) goto L13
            r3 = r5[r1]
            int r3 = r3.getTrackType()
            r4 = 1
            if (r3 != r4) goto L10
            int r2 = r2 + 1
        L10:
            int r1 = r1 + 1
            goto L3
        L13:
            return r2
    }

    private boolean changePlaybackIndex(int r8, int r9, boolean r10) {
            r7 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r7.playbackQueueManager
            int r1 = r9 + r8
            int r0 = r0.clampItemIndex(r1)
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r7.playbackQueueManager
            boolean r1 = r1.isItemAtIndexPlayable(r0)
            if (r1 != 0) goto L1f
            if (r8 <= 0) goto L19
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r7.playbackQueueManager
            int r0 = r1.nextItemIndexForIndex(r0)
            goto L1f
        L19:
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r7.playbackQueueManager
            int r0 = r1.previousItemIndexForIndex(r0)
        L1f:
            r1 = -1
            r2 = 0
            if (r0 != r1) goto L24
            return r2
        L24:
            if (r0 != r9) goto L2d
            int r1 = r7.getRepeatMode()
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$SkipInProgressListener> r1 = r7.skipInProgressListeners
            java.util.Iterator r1 = r1.iterator()
        L33:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L43
            java.lang.Object r3 = r1.next()
            com.apple.android.music.playback.player.MediaPlayer$SkipInProgressListener r3 = (com.apple.android.music.playback.player.MediaPlayer.SkipInProgressListener) r3
            r3.onSkipInProgress(r8)
            goto L33
        L43:
            r7.currentItemHasPlayed = r2
            r3 = -1
            if (r10 == 0) goto L55
            long r8 = r7.getCurrentPosition()
            r7.currentItemEndPosition = r8
            com.google.android.exoplayer2.ExoPlayer r8 = r7.player
            r8.seekToDefaultPosition(r0)
            goto L8c
        L55:
            com.apple.android.music.playback.queue.PlaybackQueueManager r8 = r7.playbackQueueManager
            r8.setCurrentIndex(r0)
            com.apple.android.music.playback.queue.PlaybackQueueManager r8 = r7.playbackQueueManager
            long r5 = r8.getIdAtIndex(r0)
            r7.playbackQueueId = r5
            com.apple.android.music.playback.queue.PlaybackQueueManager r8 = r7.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r8 = r8.getItemAtIndex(r0)
            r7.currentQueueItem = r8
            android.os.Handler r8 = r7.eventHandler
            r10 = 4
            android.os.Message r8 = r8.obtainMessage(r10, r9, r0)
            r8.sendToTarget()
            android.os.Handler r8 = r7.eventHandler
            com.apple.android.music.playback.queue.PlaybackQueueManager r9 = r7.playbackQueueManager
            java.util.List r9 = r9.getUpcomingItems()
            r10 = 6
            android.os.Message r8 = r8.obtainMessage(r10, r9)
            r8.sendToTarget()
            long r8 = r7.savedPlaybackPosition
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 == 0) goto L8c
            r7.savedPlaybackPosition = r3
        L8c:
            r7.pendingSeekPosition = r3
            r7.playbackRetryCount = r2
            r7 = 1
            return r7
    }

    private static int convertPlayerState(int r2, boolean r3) {
            r0 = 2
            if (r2 == r0) goto Lb
            r1 = 3
            if (r2 == r1) goto Lb
            r1 = 4
            if (r2 == r1) goto Lb
            r2 = 0
            return r2
        Lb:
            if (r3 == 0) goto Lf
            r2 = 1
            return r2
        Lf:
            return r0
    }

    private static int convertRepeatMode(int r1) {
            r0 = 1
            if (r1 == r0) goto L8
            r0 = 2
            if (r1 == r0) goto L8
            r1 = 0
            return r1
        L8:
            return r0
    }

    private static com.google.android.exoplayer2.ExoPlayer createPlayer(com.google.android.exoplayer2.Renderer[] r10, android.os.Looper r11, com.google.android.exoplayer2.trackselection.TrackSelector r12, com.google.android.exoplayer2.LoadControl r13, com.google.android.exoplayer2.AudioFadeControl r14, com.google.android.exoplayer2.upstream.BandwidthMeter r15) {
            com.google.android.exoplayer2.ExoPlayer$Builder r0 = new com.google.android.exoplayer2.ExoPlayer$Builder
            r8 = 1
            com.google.android.exoplayer2.util.Clock r9 = com.google.android.exoplayer2.util.Clock.DEFAULT
            r7 = 0
            r1 = r10
            r6 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            com.google.android.exoplayer2.ExoPlayer r10 = r0.build()
            return r10
    }

    private static com.google.android.exoplayer2.Renderer[] createRenderers(android.content.Context r23, android.os.Handler r24, com.google.android.exoplayer2.audio.AudioRendererEventListener r25, com.google.android.exoplayer2.video.VideoRendererEventListener r26, com.google.android.exoplayer2.metadata.MetadataOutput r27, com.google.android.exoplayer2.text.TextOutput r28, com.google.android.exoplayer2.drm.appledrm.DrmManager r29, com.google.android.exoplayer2.audio.AudioCapabilities r30) {
            r0 = r27
            r1 = 2
            com.google.android.exoplayer2.mediacodec.MediaCodecSelector r4 = com.google.android.exoplayer2.mediacodec.MediaCodecSelector.DEFAULT
            com.apple.android.music.playback.renderer.SVMediaCodecAudioRenderer r2 = new com.apple.android.music.playback.renderer.SVMediaCodecAudioRenderer
            ta.b r7 = new ta.b
            r12 = 0
            r7.<init>(r12)
            r10 = 0
            com.google.android.exoplayer2.audio.AudioProcessor[] r11 = new com.google.android.exoplayer2.audio.AudioProcessor[r12]
            r3 = r23
            r5 = r24
            r6 = r25
            r8 = r29
            r9 = r30
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r22 = r2
            com.apple.android.music.playback.renderer.SVMediaCodecAudioRenderer r2 = new com.apple.android.music.playback.renderer.SVMediaCodecAudioRenderer
            ta.b r7 = new ta.b
            r7.<init>(r12)
            com.google.android.exoplayer2.audio.AudioProcessor[] r11 = new com.google.android.exoplayer2.audio.AudioProcessor[r12]
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r9 = r2
            com.apple.android.music.playback.player.ExoMediaPlayer$1 r2 = new com.apple.android.music.playback.player.ExoMediaPlayer$1
            ta.b r8 = new ta.b
            r10 = 1
            r8.<init>(r10)
            r6 = r26
            r7 = r29
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r8 = r2
            ua.c r2 = p419ua.c.f76507d
            monitor-enter(r2)
            r2.b()     // Catch: java.lang.Throwable -> Le8
            java.util.ArrayList<ua.a> r3 = r2.f76509b     // Catch: java.lang.Throwable -> Le8
            r3.size()     // Catch: java.lang.Throwable -> Le8
            java.util.ArrayList<ua.a> r3 = r2.f76509b     // Catch: java.lang.Throwable -> Le8
            monitor-exit(r2)
            int r2 = r3.size()
            com.apple.android.music.playback.renderer.SVAudioRendererV2[] r11 = new com.apple.android.music.playback.renderer.SVAudioRendererV2[r2]
            java.util.Iterator r2 = r3.iterator()
            r3 = r12
        L55:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto La4
            java.lang.Object r4 = r2.next()
            ua.a r4 = (p419ua.a) r4
            monitor-enter(r4)
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r5 = r4.f76504a     // Catch: java.lang.Throwable -> L6a
            if (r5 == 0) goto L6c
            r5.destroy()     // Catch: java.lang.Throwable -> L6a
            goto L6c
        L6a:
            r0 = move-exception
            goto La2
        L6c:
            int r5 = r4.f76505b     // Catch: java.lang.Throwable -> L6a
            if (r5 != 0) goto L78
            java.util.concurrent.atomic.AtomicInteger r5 = p419ua.a.f76503d     // Catch: java.lang.Throwable -> L6a
            int r5 = r5.addAndGet(r10)     // Catch: java.lang.Throwable -> L6a
            r4.f76505b = r5     // Catch: java.lang.Throwable -> L6a
        L78:
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r13 = new com.apple.android.music.playback.renderer.SVAudioRendererV2     // Catch: java.lang.Throwable -> L6a
            int r15 = r4.f76505b     // Catch: java.lang.Throwable -> L6a
            com.apple.android.music.playback.renderer.SVAudioRendererObserver r5 = r4.f76506c     // Catch: java.lang.Throwable -> L6a
            com.google.android.exoplayer2.audio.AudioCapabilities r17 = com.google.android.exoplayer2.audio.AudioCapabilities.getCapabilities(r23)     // Catch: java.lang.Throwable -> L6a
            com.apple.android.music.playback.foothill.FootHillContextProviderImpl r20 = new com.apple.android.music.playback.foothill.FootHillContextProviderImpl     // Catch: java.lang.Throwable -> L6a
            r20.<init>()     // Catch: java.lang.Throwable -> L6a
            r14 = r23
            r18 = r24
            r19 = r25
            r21 = r29
            r16 = r5
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21)     // Catch: java.lang.Throwable -> L6a
            r4.f76504a = r13     // Catch: java.lang.Throwable -> L6a
            com.apple.android.music.playback.renderer.SVAudioRendererObserver r5 = r4.f76506c     // Catch: java.lang.Throwable -> L6a
            r5.register(r13)     // Catch: java.lang.Throwable -> L6a
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r5 = r4.f76504a     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r4)
            r11[r3] = r5
            int r3 = r3 + r10
            goto L55
        La2:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            throw r0
        La4:
            com.google.android.exoplayer2.metadata.MetadataRenderer r13 = new com.google.android.exoplayer2.metadata.MetadataRenderer
            android.os.Looper r2 = r24.getLooper()
            r13.<init>(r0, r2)
            com.google.android.exoplayer2.metadata.MetadataRenderer r14 = new com.google.android.exoplayer2.metadata.MetadataRenderer
            android.os.Looper r2 = r24.getLooper()
            r14.<init>(r0, r2)
            com.google.android.exoplayer2.text.TextRenderer r2 = new com.google.android.exoplayer2.text.TextRenderer
            android.os.Looper r4 = r24.getLooper()
            com.google.android.exoplayer2.text.SubtitleDecoderFactory r5 = com.google.android.exoplayer2.text.SubtitleDecoderFactory.DEFAULT
            ta.b r7 = new ta.b
            r7.<init>(r1)
            r3 = r28
            r6 = r29
            r2.<init>(r3, r4, r5, r6, r7)
            r0 = r11[r12]
            r3 = r11[r10]
            r4 = 8
            com.google.android.exoplayer2.Renderer[] r4 = new com.google.android.exoplayer2.Renderer[r4]
            r4[r12] = r0
            r4[r10] = r3
            r4[r1] = r22
            r0 = 3
            r4[r0] = r9
            r0 = 4
            r4[r0] = r8
            r0 = 5
            r4[r0] = r13
            r0 = 6
            r4[r0] = r14
            r0 = 7
            r4[r0] = r2
            return r4
        Le8:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le8
            throw r0
    }

    private static com.google.android.exoplayer2.Renderer[] createSimplifiedListOfRenderers(android.content.Context r11, android.os.Handler r12, com.google.android.exoplayer2.audio.AudioRendererEventListener r13, com.google.android.exoplayer2.metadata.MetadataOutput r14, com.google.android.exoplayer2.text.TextOutput r15, com.google.android.exoplayer2.drm.appledrm.DrmManager r16, com.google.android.exoplayer2.audio.AudioCapabilities r17) {
            com.apple.android.music.playback.renderer.SVMediaCodecAudioRenderer r0 = new com.apple.android.music.playback.renderer.SVMediaCodecAudioRenderer
            com.google.android.exoplayer2.mediacodec.MediaCodecSelector r2 = com.google.android.exoplayer2.mediacodec.MediaCodecSelector.DEFAULT
            ta.b r5 = new ta.b
            r10 = 0
            r5.<init>(r10)
            r8 = 1
            com.google.android.exoplayer2.audio.AudioProcessor[] r9 = new com.google.android.exoplayer2.audio.AudioProcessor[r10]
            r1 = r11
            r3 = r12
            r4 = r13
            r6 = r16
            r7 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r11 = r0
            com.google.android.exoplayer2.metadata.MetadataRenderer r13 = new com.google.android.exoplayer2.metadata.MetadataRenderer
            android.os.Looper r0 = r12.getLooper()
            r13.<init>(r14, r0)
            com.google.android.exoplayer2.text.TextRenderer r0 = new com.google.android.exoplayer2.text.TextRenderer
            android.os.Looper r2 = r12.getLooper()
            com.google.android.exoplayer2.text.SubtitleDecoderFactory r3 = com.google.android.exoplayer2.text.SubtitleDecoderFactory.DEFAULT
            ta.b r5 = new ta.b
            r12 = 2
            r5.<init>(r12)
            r1 = r15
            r4 = r16
            r0.<init>(r1, r2, r3, r4, r5)
            r14 = 3
            com.google.android.exoplayer2.Renderer[] r14 = new com.google.android.exoplayer2.Renderer[r14]
            r14[r10] = r11
            r11 = 1
            r14[r11] = r13
            r14[r12] = r0
            return r14
    }

    private static com.apple.android.music.playback.model.MediaPlayerTrackInfo createTrackInfo(int r4, com.google.android.exoplayer2.Format r5) {
            java.util.Objects.toString(r5)
            r0 = -1
            r1 = 1
            if (r4 != r1) goto L8
            goto L2d
        L8:
            r1 = 2
            if (r4 != r1) goto Lc
            goto L2d
        Lc:
            r1 = 3
            if (r4 != r1) goto L2c
            java.lang.String r4 = r5.sampleMimeType
            java.lang.String r2 = "application/cea-608"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L2d
            java.lang.String r2 = "application/cea-708"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L2d
            java.lang.String r2 = "application/x-mp4-cea-608"
            boolean r4 = r2.equals(r4)
            if (r4 == 0) goto L2a
            goto L2d
        L2a:
            r1 = 4
            goto L2d
        L2c:
            r1 = r0
        L2d:
            r4 = 0
            if (r1 != r0) goto L31
            return r4
        L31:
            java.lang.String r0 = r5.f52480id     // Catch: java.lang.Exception -> L41
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L41
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r2 = new com.apple.android.music.playback.model.MediaPlayerTrackInfo     // Catch: java.lang.Exception -> L41
            java.lang.String r3 = r5.language     // Catch: java.lang.Exception -> L41
            int r5 = r5.roleFlags     // Catch: java.lang.Exception -> L41
            r2.<init>(r1, r0, r3, r5)     // Catch: java.lang.Exception -> L41
            return r2
        L41:
            return r4
    }

    private static java.lang.String formatPlayerState(int r1) {
            r0 = 1
            if (r1 == r0) goto L18
            r0 = 2
            if (r1 == r0) goto L15
            r0 = 3
            if (r1 == r0) goto L12
            r0 = 4
            if (r1 == r0) goto Lf
            java.lang.String r1 = ""
            return r1
        Lf:
            java.lang.String r1 = "ENDED"
            return r1
        L12:
            java.lang.String r1 = "READY"
            return r1
        L15:
            java.lang.String r1 = "BUFFERING"
            return r1
        L18:
            java.lang.String r1 = "IDLE"
            return r1
    }

    private com.google.android.exoplayer2.Renderer getActiveAudioRenderer() {
            r5 = this;
            r0 = 0
            r1 = r0
        L2:
            com.google.android.exoplayer2.Renderer[] r2 = r5.renderers
            int r3 = r2.length
            if (r1 >= r3) goto L40
            r2 = r2[r1]
            r2.getClass()
            com.google.android.exoplayer2.Renderer[] r2 = r5.renderers
            r2 = r2[r1]
            r2.getTrackType()
            com.google.android.exoplayer2.Renderer[] r2 = r5.renderers
            r2 = r2[r1]
            r2.getState()
            com.google.android.exoplayer2.Renderer[] r2 = r5.renderers
            r2 = r2[r1]
            int r2 = r2.getState()
            r3 = 1
            if (r2 == r3) goto L2b
            r4 = 2
            if (r2 != r4) goto L29
            goto L2b
        L29:
            r2 = r0
            goto L2c
        L2b:
            r2 = r3
        L2c:
            com.google.android.exoplayer2.Renderer[] r4 = r5.renderers
            r4 = r4[r1]
            int r4 = r4.getTrackType()
            if (r4 != r3) goto L3d
            if (r2 == 0) goto L3d
            com.google.android.exoplayer2.Renderer[] r5 = r5.renderers
            r5 = r5[r1]
            return r5
        L3d:
            int r1 = r1 + 1
            goto L2
        L40:
            r5 = 0
            return r5
    }

    private java.lang.String getAudioMimeType() {
            r2 = this;
            com.google.android.exoplayer2.Renderer r2 = r2.getActiveAudioRenderer()
            r0 = 0
            if (r2 == 0) goto L27
            boolean r1 = r2 instanceof com.google.android.exoplayer2.audio.MediaCodecAudioRenderer
            if (r1 == 0) goto L17
            com.google.android.exoplayer2.audio.MediaCodecAudioRenderer r2 = (com.google.android.exoplayer2.audio.MediaCodecAudioRenderer) r2
            com.google.android.exoplayer2.Format r2 = r2.getInputFormat()
            if (r2 != 0) goto L14
            return r0
        L14:
            java.lang.String r2 = r2.sampleMimeType
            return r2
        L17:
            boolean r1 = r2 instanceof com.apple.android.music.playback.renderer.SVAudioRendererV2
            if (r1 == 0) goto L27
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r2 = (com.apple.android.music.playback.renderer.SVAudioRendererV2) r2
            com.google.android.exoplayer2.Format r2 = r2.getInputFormat()
            if (r2 != 0) goto L24
            return r0
        L24:
            java.lang.String r2 = r2.sampleMimeType
            return r2
        L27:
            return r0
    }

    private int getSelectedTrackGroupIndex(com.google.android.exoplayer2.source.TrackGroupArray r5, int r6) {
            r4 = this;
            r4 = 0
            r0 = r4
        L2:
            int r1 = r5.length
            if (r0 >= r1) goto L24
            com.google.android.exoplayer2.source.TrackGroup r1 = r5.get(r0)
            r2 = r4
        Lb:
            int r3 = r1.length
            if (r2 >= r3) goto L21
            com.google.android.exoplayer2.Format r3 = r1.getFormat(r2)
            java.lang.String r3 = r3.f52480id
            if (r3 == 0) goto L1e
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L1e
            if (r6 != r3) goto L1e
            return r0
        L1e:
            int r2 = r2 + 1
            goto Lb
        L21:
            int r0 = r0 + 1
            goto L2
        L24:
            r4 = -1
            return r4
    }

    private static int getTrackVariant(com.google.android.exoplayer2.Format r3) {
            java.lang.String r0 = com.apple.android.music.playback.util.MediaPlayerUtil.getAudioGroupIdFromFormat(r3)
            com.google.android.exoplayer2.Format.toLogString(r3)
            java.lang.String r1 = r3.sampleMimeType
            java.lang.String r2 = "audio/eac3-joc"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L13
            r3 = 4
            return r3
        L13:
            java.lang.String r2 = "audio/ac3"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L45
            java.lang.String r2 = "audio/eac3"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L24
            goto L45
        L24:
            java.lang.String r2 = "audio/alac"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L37
            int r3 = r3.sampleRate
            r0 = 48000(0xbb80, float:6.7262E-41)
            if (r3 <= r0) goto L35
            r3 = 3
            return r3
        L35:
            r3 = 2
            return r3
        L37:
            if (r0 == 0) goto L43
            java.lang.String r3 = "audio-stereo-256"
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L43
            r3 = 1
            return r3
        L43:
            r3 = 0
            return r3
        L45:
            r3 = 5
            return r3
    }

    private void handlePlaybackWindowIndexChange(com.google.android.exoplayer2.Timeline r1, int r2) {
            r0 = this;
            if (r1 == 0) goto Lb
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L9
            goto Lb
        L9:
            r1 = -1
            goto L11
        Lb:
            com.google.android.exoplayer2.ExoPlayer r1 = r0.player
            int r1 = r1.getCurrentWindowIndex()
        L11:
            r0.updateWindowIndex(r1, r2)
            return
    }

    private boolean isAccountStatusError(com.apple.android.music.playback.model.MediaPlayerException r3) {
            r2 = this;
            int r2 = r3.getType()
            r0 = 10
            r1 = 1
            if (r2 == r0) goto L30
            int r2 = r3.getType()
            r0 = 6
            if (r2 != r0) goto L11
            goto L30
        L11:
            java.lang.Throwable r2 = r3.getCause()
            boolean r2 = r2 instanceof com.apple.android.music.playback.model.ErrorConditionException
            r0 = 0
            if (r2 == 0) goto L2f
            java.lang.Throwable r2 = r3.getCause()
            com.apple.android.music.playback.model.ErrorConditionException r2 = (com.apple.android.music.playback.model.ErrorConditionException) r2
            int r2 = r2.getErrorCode()
            r3 = 2034(0x7f2, float:2.85E-42)
            if (r2 == r3) goto L2e
            r3 = 3063(0xbf7, float:4.292E-42)
            if (r2 != r3) goto L2d
            goto L2e
        L2d:
            return r0
        L2e:
            return r1
        L2f:
            return r0
        L30:
            return r1
    }

    private static boolean isBehindLiveWindowException(java.lang.Throwable r1) {
        L0:
            if (r1 == 0) goto Ld
            boolean r0 = r1 instanceof com.google.android.exoplayer2.source.BehindLiveWindowException
            if (r0 == 0) goto L8
            r1 = 1
            return r1
        L8:
            java.lang.Throwable r1 = r1.getCause()
            goto L0
        Ld:
            r1 = 0
            return r1
    }

    private boolean isCurrentPositionBehindDefaultPosition() {
            r5 = this;
            com.google.android.exoplayer2.ExoPlayer r0 = r5.player
            com.google.android.exoplayer2.Timeline r0 = r0.getCurrentTimeline()
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto Le
            return r2
        Le:
            com.google.android.exoplayer2.Timeline$Window r1 = new com.google.android.exoplayer2.Timeline$Window
            r1.<init>()
            com.google.android.exoplayer2.ExoPlayer r3 = r5.player
            int r3 = r3.getCurrentWindowIndex()
            r0.getWindow(r3, r1)
            long r0 = r1.getDefaultPositionMs()
            com.google.android.exoplayer2.ExoPlayer r5 = r5.player
            long r3 = r5.getCurrentPosition()
            int r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r5 >= 0) goto L2c
            r5 = 1
            return r5
        L2c:
            return r2
    }

    private void maybeSkipToNextAsset() {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            int r0 = r0.getCurrentIndex()
            r1 = 1
            boolean r0 = r2.changePlaybackIndex(r1, r0, r1)
            if (r0 == 0) goto L12
            com.google.android.exoplayer2.ExoPlayer r2 = r2.player
            r2.retry()
        L12:
            return
    }

    private void notifyItemEnded(com.apple.android.music.playback.model.PlayerQueueItem r3) {
            r2 = this;
            if (r3 == 0) goto L12
            android.os.Handler r0 = r2.eventHandler
            r1 = 10
            android.os.Message r3 = r0.obtainMessage(r1, r3)
            long r0 = r2.currentItemEndPosition
            com.apple.android.music.playback.util.HandlerUtil.packLongIntoMessageArgs(r3, r0)
            r3.sendToTarget()
        L12:
            return
    }

    private void onCacheScanCompleted(java.lang.Throwable r3) {
            r2 = this;
            if (r3 == 0) goto L8
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r2 = r2.scanMediaAssetCacheInfoList
            r2.clear()
            return
        L8:
            r3 = 1
            r2.mediaAssetCacheScanCompleted = r3
            boolean r3 = r2.mediaAssetCacheUpdateWhenReady
            if (r3 == 0) goto L34
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r3 = new com.apple.android.music.playback.model.MediaAssetCacheInfoList
            r3.<init>()
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r0 = r2.scanMediaAssetCacheInfoList
            r3.addAll(r0)
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r2.listeners
            java.util.Iterator r0 = r0.iterator()
        L1f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r1 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r1
            r1.onMediaAssetCacheScanCompleted(r3)
            goto L1f
        L2f:
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r2 = r2.scanMediaAssetCacheInfoList
            r2.clear()
        L34:
            return
    }

    private void onCacheUpdated(com.apple.android.music.playback.model.MediaAssetCacheInfo r1, boolean r2) {
            r0 = this;
            java.util.Objects.toString(r1)
            if (r1 != 0) goto L6
            goto L39
        L6:
            if (r2 == 0) goto L10
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r2 = r0.scanMediaAssetCacheInfoList
            if (r2 == 0) goto L10
            r2.add(r1)
            return
        L10:
            boolean r2 = r0.mediaAssetCacheUpdateWhenReady
            if (r2 == 0) goto L32
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r2 = new com.apple.android.music.playback.model.MediaAssetCacheInfoList
            r2.<init>()
            r2.add(r1)
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r0.listeners
            java.util.Iterator r0 = r0.iterator()
        L22:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L39
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r1 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r1
            r1.onMediaAssetCacheUpdated(r2)
            goto L22
        L32:
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r0 = r0.pendingMediaAssetCacheInfoList
            if (r0 == 0) goto L39
            r0.add(r1)
        L39:
            return
    }

    private void preparePlayer() {
            r15 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r15.playbackQueueManager
            int r0 = r0.getCurrentIndex()
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            r15.onVideoSizeChanged(r2, r2, r2, r1)
            r3 = -1
            r1 = -1
            if (r0 != r1) goto L26
            r0 = 0
            r15.currentQueueItem = r0
            int r0 = r15.playbackState
            r2 = 1
            if (r0 == r2) goto L23
            com.google.android.exoplayer2.ExoPlayer r0 = r15.player
            r0.stop()
            com.google.android.exoplayer2.Timeline r0 = com.google.android.exoplayer2.Timeline.EMPTY
            r15.handlePlaybackWindowIndexChange(r0, r1)
        L23:
            r13 = r15
            goto La4
        L26:
            java.util.HashMap<java.lang.Long, android.os.Bundle> r1 = r15.queueIdToAssetInfo
            r1.clear()
            r15.playbackWindowCount = r2
            r15.currentWindowSeekable = r2
            r15.currentWindowDynamic = r2
            com.apple.android.music.playback.player.ExoMediaPlayer$ListenerDelegateImpl r12 = new com.apple.android.music.playback.player.ExoMediaPlayer$ListenerDelegateImpl
            r12.<init>(r15, r15)
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r5 = new com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource
            com.apple.android.music.playback.queue.PlaybackQueueManager r6 = r15.playbackQueueManager
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r7 = r15.dataSourceFactory
            com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager r8 = r15.assetRequestManager
            com.apple.android.music.playback.player.PlayerMediaItemPositionProvider r9 = r15.itemPositionProvider
            int r1 = r15.playbackState
            boolean r2 = r15.playWhenReady
            int r10 = convertPlayerState(r1, r2)
            com.apple.android.music.playback.player.PlaybackEventControl r11 = r15.playbackEventControl
            com.google.android.exoplayer2.drm.appledrm.DrmManager r14 = r15.drmManager
            r13 = r15
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r13.mediaSource = r5
            com.google.android.exoplayer2.ExoPlayer r15 = r13.player
            r15.prepare(r5)
            long r1 = r13.pendingSeekPosition
            int r15 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r15 == 0) goto L8a
            com.google.android.exoplayer2.ExoPlayer r15 = r13.player
            long r1 = r15.getCurrentPosition()
            r13.pendingSeekStartPosition = r1
            long r5 = r13.pendingSeekPosition
            r13.pendingSeekEndPosition = r5
            android.os.Handler r15 = r13.eventHandler
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            long r5 = r13.pendingSeekEndPosition
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            android.util.Pair r1 = android.util.Pair.create(r1, r2)
            r2 = 14
            android.os.Message r15 = r15.obtainMessage(r2, r1)
            r15.sendToTarget()
            com.google.android.exoplayer2.ExoPlayer r15 = r13.player
            long r1 = r13.pendingSeekPosition
            r15.seekTo(r0, r1)
            goto L9d
        L8a:
            long r1 = r13.savedPlaybackPosition
            int r15 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r15 == 0) goto L96
            com.google.android.exoplayer2.ExoPlayer r15 = r13.player
            r15.seekTo(r0, r1)
            goto L9d
        L96:
            if (r0 <= 0) goto L9d
            com.google.android.exoplayer2.ExoPlayer r15 = r13.player
            r15.seekToDefaultPosition(r0)
        L9d:
            com.google.android.exoplayer2.ExoPlayer r15 = r13.player
            boolean r0 = r13.playWhenQueuePrepared
            r15.setPlayWhenReady(r0)
        La4:
            r13.pendingSeekPosition = r3
            return
    }

    private void removeCache(com.apple.android.music.playback.model.PlayerMediaItem r3) {
            r2 = this;
            if (r3 == 0) goto L17
            java.lang.String r2 = r3.getPlaybackStoreId()     // Catch: java.lang.NumberFormatException -> L13
            long r0 = java.lang.Long.parseLong(r2)     // Catch: java.lang.NumberFormatException -> L13
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r2 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion     // Catch: java.lang.NumberFormatException -> L13
            r2.removeAsset(r0)     // Catch: java.lang.NumberFormatException -> L13
            r3.getTitle()     // Catch: java.lang.NumberFormatException -> L13
            return
        L13:
            r2 = move-exception
            r2.toString()
        L17:
            return
    }

    private void reportError(android.util.Pair<java.lang.String, java.lang.Boolean> r6, int r7) {
            r5 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r5.playerContext
            java.lang.String r0 = r0.getFairPlaySubscriptionInformation()
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r5 = r5.leaseManager
            java.lang.String r5 = r5.getCurrentLeaseInformation()
            java.lang.Object r1 = r6.first
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r6 = r6.second
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            java.lang.String r2 = " FairPlay Subscription "
            java.lang.String r3 = ", Current Lease Information: "
            java.lang.String r5 = J4.C1480w1.d(r2, r0, r3, r5)
            java.lang.String r0 = "Report Exception: "
            java.lang.String r5 = A.b.e(r0, r5)
            java.lang.String r0 = " Exceptiontype: "
            java.lang.String r5 = A.c.d(r5, r0)
            r0 = 20
            java.lang.String r2 = " isDownloaded "
            java.lang.String r3 = " Error Message: "
            r4 = 0
            if (r7 != r0) goto L5b
            java.lang.String r7 = " DRM "
            java.lang.String r5 = A.c.d(r5, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r5)
            r7.append(r3)
            r7.append(r1)
            r7.append(r2)
            r7.append(r6)
            java.lang.String r5 = r7.toString()
            if (r6 == 0) goto L84
            com.apple.android.music.playback.model.DownloadedDRMException r4 = new com.apple.android.music.playback.model.DownloadedDRMException
            r4.<init>(r5)
            goto L84
        L5b:
            r0 = 21
            if (r7 != r0) goto L8d
            java.lang.String r7 = "  Renderer "
            java.lang.String r5 = A.c.d(r5, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r5)
            r7.append(r3)
            r7.append(r1)
            r7.append(r2)
            r7.append(r6)
            java.lang.String r5 = r7.toString()
            if (r6 == 0) goto L84
            com.apple.android.music.playback.model.DownloadedRendererException r4 = new com.apple.android.music.playback.model.DownloadedRendererException
            r4.<init>(r5)
        L84:
            if (r6 == 0) goto L8a
            p080dc.c.c(r4)
            return
        L8a:
            p080dc.c.b(r5)
        L8d:
            return
    }

    private static boolean requiresDelayOnAudioTrackReconfiguration(android.content.Context r4) {
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r4 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            lb.a r0 = Oc.c.h()
            java.lang.String r0 = r0.c()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = "Mercedes"
            java.lang.String r1 = r3.toLowerCase(r1)
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 0
            boolean r0 = Gj.A.F(r0, r1, r2)
            boolean r4 = r4.isDebugRequiresDelayOnAudioTrackReconfigurationEnabled(r0)
            return r4
    }

    private void resetQueue() {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            int r0 = r0.getStartIndex()
            r1 = -1
            if (r0 == r1) goto L1a
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r2.playbackQueueManager
            r1.setCurrentIndex(r0)
            r0 = 0
            r2.playWhenQueuePrepared = r0
            com.google.android.exoplayer2.ExoPlayer r1 = r2.player
            r1.setPlayWhenReady(r0)
            r2.preparePlayer()
            return
        L1a:
            com.google.android.exoplayer2.Timeline r0 = com.google.android.exoplayer2.Timeline.EMPTY
            r2.handlePlaybackWindowIndexChange(r0, r1)
            return
    }

    private void sendAudioFormatChangeEvent(java.lang.Object r5, com.google.android.exoplayer2.Format r6) {
            r4 = this;
            if (r6 != 0) goto L3
            return
        L3:
            com.google.android.exoplayer2.Format r0 = r4.currentTrackFormat
            com.google.android.exoplayer2.Format.toLogString(r0)
            com.google.android.exoplayer2.Format.toLogString(r6)
            int r0 = getTrackVariant(r6)
            com.apple.android.music.playback.player.ExoMediaPlayer$VariantChangedMsgPayload r1 = new com.apple.android.music.playback.player.ExoMediaPlayer$VariantChangedMsgPayload
            r1.<init>(r4)
            r1.trackVariant = r0
            boolean r0 = r5 instanceof java.lang.Long
            if (r0 == 0) goto L21
            java.lang.Long r5 = (java.lang.Long) r5
            long r2 = r5.longValue()
            goto L23
        L21:
            r2 = 0
        L23:
            r1.periodId = r2
            com.google.android.exoplayer2.Format r5 = r4.currentTrackFormat
            r1.oldFormat = r5
            r1.newFormat = r6
            android.os.Handler r5 = r4.eventHandler
            r0 = 27
            android.os.Message r5 = r5.obtainMessage(r0, r1)
            r5.sendToTarget()
            r4.currentTrackFormat = r6
            return
    }

    private void sendNotifyPlayerError(int r3, java.lang.Exception r4, android.os.Bundle r5) {
            r2 = this;
            com.apple.android.music.playback.model.MediaPlayerException r0 = new com.apple.android.music.playback.model.MediaPlayerException
            r0.<init>(r3, r4)
            java.lang.String r3 = "null"
            java.lang.String r4 = "source"
            if (r5 == 0) goto L10
            java.lang.String r1 = r5.getString(r4)
            goto L11
        L10:
            r1 = r3
        L11:
            r0.setParams(r4, r1)
            java.lang.String r4 = "url"
            if (r5 == 0) goto L1d
            java.lang.String r1 = r5.getString(r4)
            goto L1e
        L1d:
            r1 = r3
        L1e:
            r0.setParams(r4, r1)
            java.lang.String r4 = "id"
            if (r5 == 0) goto L29
            java.lang.String r3 = r5.getString(r4)
        L29:
            r0.setParams(r4, r3)
            android.os.Handler r2 = r2.eventHandler
            r3 = 3
            android.os.Message r2 = r2.obtainMessage(r3, r0)
            r2.sendToTarget()
            return
    }

    private static boolean shouldSkipToNextItem(java.lang.Exception r4, int r5, com.apple.android.music.playback.player.MediaPlayerContext r6) {
            boolean r0 = r4 instanceof java.net.SocketTimeoutException
            boolean r1 = r4 instanceof com.apple.android.music.playback.model.NetworkConnectionDeniedException
            r2 = 14
            r3 = 0
            if (r5 == r2) goto L2d
            if (r0 != 0) goto L2d
            if (r1 == 0) goto Le
            goto L2d
        Le:
            r0 = 8
            if (r5 != r0) goto L13
            return r3
        L13:
            boolean r5 = r4 instanceof com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            if (r5 != 0) goto L2d
            boolean r5 = r4 instanceof com.apple.android.music.playback.drm.exceptions.DrmCertificateException
            if (r5 != 0) goto L2d
            boolean r5 = r4 instanceof com.apple.android.music.playback.drm.exceptions.DrmInitializationException
            if (r5 == 0) goto L20
            goto L2d
        L20:
            boolean r4 = r4 instanceof com.apple.android.music.playback.model.MediaAssetNotFoundException
            if (r4 == 0) goto L2b
            boolean r4 = r6.isSubscriptionEnabled()
            if (r4 != 0) goto L2b
            return r3
        L2b:
            r4 = 1
            return r4
        L2d:
            return r3
    }

    private void updateAvailableTracks() {
            r11 = this;
            java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r0 = r11.availableTracks
            monitor-enter(r0)
            java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r1 = r11.availableTracks     // Catch: java.lang.Throwable -> L40
            r1.clear()     // Catch: java.lang.Throwable -> L40
            com.apple.android.music.playback.player.PlayerTrackSelector r1 = r11.trackSelector     // Catch: java.lang.Throwable -> L40
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo r1 = r1.getCurrentMappedTrackInfo()     // Catch: java.lang.Throwable -> L40
            if (r1 == 0) goto L4b
            r2 = 0
            r3 = r2
        L12:
            int r4 = r1.getRendererCount()     // Catch: java.lang.Throwable -> L40
            if (r3 >= r4) goto L4b
            com.google.android.exoplayer2.ExoPlayer r4 = r11.player     // Catch: java.lang.Throwable -> L40
            int r4 = r4.getRendererType(r3)     // Catch: java.lang.Throwable -> L40
            com.google.android.exoplayer2.source.TrackGroupArray r5 = r1.getTrackGroups(r3)     // Catch: java.lang.Throwable -> L40
            r6 = r2
        L23:
            int r7 = r5.length     // Catch: java.lang.Throwable -> L40
            if (r6 >= r7) goto L48
            com.google.android.exoplayer2.source.TrackGroup r7 = r5.get(r6)     // Catch: java.lang.Throwable -> L40
            r8 = r2
        L2c:
            int r9 = r7.length     // Catch: java.lang.Throwable -> L40
            if (r8 >= r9) goto L45
            com.google.android.exoplayer2.Format r9 = r7.getFormat(r8)     // Catch: java.lang.Throwable -> L40
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r9 = createTrackInfo(r4, r9)     // Catch: java.lang.Throwable -> L40
            if (r9 == 0) goto L42
            java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r10 = r11.availableTracks     // Catch: java.lang.Throwable -> L40
            r10.add(r9)     // Catch: java.lang.Throwable -> L40
            goto L42
        L40:
            r11 = move-exception
            goto L5a
        L42:
            int r8 = r8 + 1
            goto L2c
        L45:
            int r6 = r6 + 1
            goto L23
        L48:
            int r3 = r3 + 1
            goto L12
        L4b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L40
            android.os.Handler r0 = r11.eventHandler
            r1 = 16
            java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r11 = r11.availableTracks
            android.os.Message r11 = r0.obtainMessage(r1, r11)
            r11.sendToTarget()
            return
        L5a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L40
            throw r11
    }

    private void updateVocalAttenuationStateProvider() {
            r3 = this;
            java.lang.String r0 = r3.getAudioMimeType()
            int r1 = r3.vocalAttenuationMode
            com.apple.android.music.playback.player.VocalAttenuationStateProvider r2 = r3.vocalAttenuationStateProvider
            r2.setMode(r1)
            com.apple.android.music.playback.player.VocalAttenuationStateProvider r3 = r3.vocalAttenuationStateProvider
            r3.setMimeType(r0)
            return
    }

    private void updateWindowIndex(int r13, int r14) {
            r12 = this;
            r0 = 0
            r1 = 1
            if (r14 != 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            if (r14 != r1) goto Lb
            r3 = r1
            goto Lc
        Lb:
            r3 = r0
        Lc:
            int r4 = r12.playbackWindowIndex
            if (r4 == r13) goto L12
            r4 = r1
            goto L13
        L12:
            r4 = r0
        L13:
            com.apple.android.music.playback.model.PlayerQueueItem r5 = r12.currentQueueItem
            r6 = -1
            if (r5 == 0) goto L20
            com.apple.android.music.playback.model.PlayerQueueItem r5 = r12.currentQueueItem
            long r8 = r5.getPlaybackQueueId()
            goto L21
        L20:
            r8 = r6
        L21:
            com.apple.android.music.playback.queue.PlaybackQueueManager r5 = r12.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r5 = r5.getItemAtIndex(r13)
            if (r5 == 0) goto L2e
            long r10 = r5.getPlaybackQueueId()
            goto L2f
        L2e:
            r10 = r6
        L2f:
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 == 0) goto L35
            r5 = r1
            goto L36
        L35:
            r5 = r0
        L36:
            if (r4 != 0) goto L3c
            if (r2 != 0) goto L3c
            if (r3 == 0) goto L41
        L3c:
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r3 = r12.mediaSource
            r3.setDiscontinuityReason(r14)
        L41:
            com.apple.android.music.playback.model.PlayerQueueItem r3 = r12.currentQueueItem
            int r8 = r12.playbackWindowIndex
            r12.playbackWindowIndex = r13
            if (r4 != 0) goto L4d
            if (r5 != 0) goto L4d
            if (r2 == 0) goto Ld8
        L4d:
            if (r2 == 0) goto L57
            long r9 = r12.savedPlaybackPosition
            int r13 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r13 == 0) goto L57
            r12.savedPlaybackPosition = r6
        L57:
            r12.currentItemHasPlayed = r0
            int r13 = r12.playbackWindowIndex
            r4 = -1
            if (r13 == r4) goto L72
            com.google.android.exoplayer2.ExoPlayer r13 = r12.player
            r13.getCurrentPosition()
            if (r2 == 0) goto L6f
            com.apple.android.music.playback.model.PlayerMediaItem r13 = r3.getItem()
            long r9 = r13.getDuration()
            r12.currentItemEndPosition = r9
        L6f:
            r12.notifyItemEnded(r3)
        L72:
            com.apple.android.music.playback.queue.PlaybackQueueManager r13 = r12.playbackQueueManager
            int r3 = r12.playbackWindowIndex
            r13.setCurrentIndex(r3)
            com.apple.android.music.playback.queue.PlaybackQueueManager r13 = r12.playbackQueueManager
            int r3 = r12.playbackWindowIndex
            long r9 = r13.getIdAtIndex(r3)
            r12.playbackQueueId = r9
            com.apple.android.music.playback.queue.PlaybackQueueManager r13 = r12.playbackQueueManager
            int r3 = r12.playbackWindowIndex
            com.apple.android.music.playback.model.PlayerQueueItem r13 = r13.getItemAtIndex(r3)
            r12.currentQueueItem = r13
            int r13 = r12.getRepeatMode()
            if (r13 == 0) goto L95
            r13 = r1
            goto L96
        L95:
            r13 = r0
        L96:
            if (r5 != 0) goto L9c
            if (r2 == 0) goto L9d
            if (r13 == 0) goto L9d
        L9c:
            r0 = r1
        L9d:
            if (r0 == 0) goto Ld8
            if (r14 == r4) goto Lba
            com.apple.android.music.playback.model.PlayerQueueItem r13 = r12.currentQueueItem
            if (r13 == 0) goto Lba
            com.apple.android.music.playback.player.PlaybackEventControl r13 = r12.playbackEventControl
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r12.playbackQueueManager
            long r0 = r0.getIdAtIndex(r8)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r1 = r12.playbackQueueId
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r13.onRenderPositionDiscontinuity(r0, r1, r14)
        Lba:
            android.os.Handler r13 = r12.eventHandler
            r14 = 4
            int r0 = r12.playbackWindowIndex
            android.os.Message r13 = r13.obtainMessage(r14, r8, r0)
            r13.sendToTarget()
            android.os.Handler r13 = r12.eventHandler
            com.apple.android.music.playback.queue.PlaybackQueueManager r14 = r12.playbackQueueManager
            java.util.List r14 = r14.getUpcomingItems()
            r0 = 6
            android.os.Message r13 = r13.obtainMessage(r0, r14)
            r13.sendToTarget()
            r12.currentItemEndPosition = r6
        Ld8:
            return
    }

    private static int videoRendererCount(com.google.android.exoplayer2.Renderer[] r5) {
            int r0 = r5.length
            r1 = 0
            r2 = r1
        L3:
            if (r1 >= r0) goto L13
            r3 = r5[r1]
            int r3 = r3.getTrackType()
            r4 = 2
            if (r3 != r4) goto L10
            int r2 = r2 + 1
        L10:
            int r1 = r1 + 1
            goto L3
        L13:
            return r2
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void addListener(com.apple.android.music.playback.player.MediaPlayer.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r0.listeners
            r0.add(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void addQueueItems(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.addItems(r1, r2)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void addSkipInProgressListener(com.apple.android.music.playback.player.MediaPlayer.SkipInProgressListener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$SkipInProgressListener> r0 = r0.skipInProgressListeners
            r0.add(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canAddItemsToPlaybackQueue(int r1) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            boolean r0 = r0.canAddItems(r1)
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canEditPlaybackQueue() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            boolean r0 = r0.canEdit()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSeek() {
            r1 = this;
            boolean r0 = r1.currentWindowSeekable
            if (r0 == 0) goto La
            boolean r1 = r1.currentWindowDynamic
            if (r1 != 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSetContinuousPlaybackMode() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            boolean r0 = r0.canSetContinuousPlaybackMode()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSetCrossFadeMode() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSetPlaybackIndexForQueueId() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSetRadioLikeState() {
            r2 = this;
            int r0 = r2.playbackWindowIndex
            r1 = -1
            if (r0 == r1) goto L8
            int r0 = r2.playbackWindowIndex
            goto Le
        L8:
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            int r0 = r0.getCurrentIndex()
        Le:
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r2.playbackQueueManager
            boolean r2 = r2.canSetRadioLikeStateForIndex(r0)
            return r2
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSetRepeatMode() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            boolean r0 = r0.canSetRepeatMode()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean canSetShuffleMode() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            boolean r0 = r0.canSetShuffleMode()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void changePlaybackIndexBy(int r3) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r0 = r2.leaseManager
            com.apple.android.music.playback.model.PlaybackInitiationMode r1 = com.apple.android.music.playback.model.PlaybackInitiationMode.USER_TAP_SKIP
            r0.setPlaybackInitiationMode(r1)
            int r0 = r2.playbackWindowIndex
            r1 = -1
            if (r0 == r1) goto L15
            int r0 = r2.playbackState
            r1 = 1
            if (r0 == r1) goto L15
            goto L16
        L15:
            r1 = 0
        L16:
            if (r1 == 0) goto L1b
            int r0 = r2.playbackWindowIndex
            goto L21
        L1b:
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            int r0 = r0.getCurrentIndex()
        L21:
            r2.changePlaybackIndex(r3, r0, r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void clearQueueSection() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.clearQueueSection()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getAllQueueItems() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            java.util.List r0 = r0.getAllItems()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> getAvailableTracks() {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r0 = r0.availableTracks
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getBufferedPosition() {
            r7 = this;
            int r0 = r7.playbackWindowCount
            r1 = -1
            if (r0 != 0) goto L7
            return r1
        L7:
            boolean r0 = r7.currentWindowDynamic
            if (r0 == 0) goto Lc
            return r1
        Lc:
            com.google.android.exoplayer2.ExoPlayer r7 = r7.player     // Catch: java.lang.IndexOutOfBoundsException -> L1c
            long r3 = r7.getBufferedPosition()     // Catch: java.lang.IndexOutOfBoundsException -> L1c
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 == 0) goto L1c
            return r3
        L1c:
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public java.lang.String getContainerArtworkToken() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            java.lang.String r0 = r0.getContainerArtworkToken()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getContinuousPlaybackState() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r0 = r0.getContinuousPlaybackMode()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getCrossFadeDuration() {
            r0 = this;
            com.google.android.exoplayer2.AudioFadeControl r0 = r0.fadeControl
            int r0 = r0.getCrossFadeDuration()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getCrossFadeMode() {
            r0 = this;
            com.google.android.exoplayer2.AudioFadeControl r0 = r0.fadeControl
            boolean r0 = r0.isCrossFadeEnabled()
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getCrossFadeState() {
            r0 = this;
            com.google.android.exoplayer2.AudioFadeControl r0 = r0.fadeControl
            int r0 = r0.getCrossFadeState()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public java.lang.String getCurrentContainerHashId() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            int r1 = r1.playbackWindowIndex
            java.lang.String r1 = r0.getContainerHashIdAtIndex(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getCurrentContainerIndex() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            int r1 = r1.playbackWindowIndex
            int r1 = r0.getContainerIndexAtIndex(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getCurrentContainerPersistentId() {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            int r2 = r2.playbackWindowIndex
            long r0 = r0.getContainerPersistentIdAtIndex(r2)
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public java.lang.String getCurrentContainerStoreId() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            int r1 = r1.playbackWindowIndex
            java.lang.String r1 = r0.getContainerStoreIdAtIndex(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getCurrentContainerType() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            int r1 = r1.playbackWindowIndex
            int r1 = r0.getContainerTypeAtIndex(r1)
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public com.apple.android.music.playback.model.PlayerQueueItem getCurrentItem() {
            r0 = this;
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.currentQueueItem
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public android.os.Bundle getCurrentMediaAssetInfo() {
            r3 = this;
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r3.currentQueueItem
            if (r0 == 0) goto L17
            java.util.HashMap<java.lang.Long, android.os.Bundle> r0 = r3.queueIdToAssetInfo
            com.apple.android.music.playback.model.PlayerQueueItem r3 = r3.currentQueueItem
            long r1 = r3.getPlaybackQueueId()
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            java.lang.Object r3 = r0.get(r3)
            android.os.Bundle r3 = (android.os.Bundle) r3
            return r3
        L17:
            r3 = 0
            return r3
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public com.apple.android.music.playback.player.PlaybackFormat getCurrentPlaybackFormat() {
            r9 = this;
            com.google.android.exoplayer2.AudioFadeControl r0 = r9.fadeControl
            int r0 = r0.getFadeOutRendererIndex()
            r1 = 0
            r2 = 0
            r3 = r1
        L9:
            com.google.android.exoplayer2.Renderer[] r4 = r9.renderers
            int r5 = r4.length
            if (r2 >= r5) goto Lbe
            r4 = r4[r2]
            r4.getClass()
            com.google.android.exoplayer2.Renderer[] r4 = r9.renderers
            r4 = r4[r2]
            r4.getTrackType()
            com.google.android.exoplayer2.Renderer[] r4 = r9.renderers
            r4 = r4[r2]
            r4.getState()
            com.google.android.exoplayer2.Renderer[] r4 = r9.renderers
            r4 = r4[r2]
            int r4 = r4.getTrackType()
            r5 = 1
            if (r4 != r5) goto Lba
            com.google.android.exoplayer2.Renderer[] r4 = r9.renderers
            r4 = r4[r2]
            int r4 = r4.getState()
            if (r4 != 0) goto L38
            goto Lba
        L38:
            com.google.android.exoplayer2.Renderer[] r4 = r9.renderers
            r4 = r4[r2]
            boolean r5 = r4 instanceof com.google.android.exoplayer2.audio.MediaCodecAudioRenderer
            if (r5 == 0) goto L5a
            com.google.android.exoplayer2.audio.MediaCodecAudioRenderer r4 = (com.google.android.exoplayer2.audio.MediaCodecAudioRenderer) r4
            com.google.android.exoplayer2.Format r4 = r4.getInputFormat()
            if (r4 != 0) goto L4a
            goto Lba
        L4a:
            java.lang.String r5 = r4.sampleMimeType
            if (r5 != 0) goto L4f
            goto Lba
        L4f:
            com.apple.android.music.playback.player.PlaybackFormat r3 = com.apple.android.music.playback.player.PlaybackFormat.fromFormat(r4)
            java.util.Objects.toString(r3)
            com.google.android.exoplayer2.Format.toLogString(r4)
            goto Lb5
        L5a:
            boolean r5 = r4 instanceof com.apple.android.music.playback.renderer.SVAudioRendererV2
            if (r5 == 0) goto Lb5
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r4 = (com.apple.android.music.playback.renderer.SVAudioRendererV2) r4
            com.google.android.exoplayer2.Format r3 = r4.getInputFormat()
            if (r3 == 0) goto L6b
            java.lang.String r3 = com.apple.android.music.playback.util.MediaPlayerUtil.getAudioGroupIdFromFormat(r3)
            goto L6c
        L6b:
            r3 = r1
        L6c:
            com.apple.android.music.playback.player.PlaybackFormat$Builder r5 = new com.apple.android.music.playback.player.PlaybackFormat$Builder
            r5.<init>()
            int r6 = r4.getBitDepth()
            com.apple.android.music.playback.player.PlaybackFormat$Builder r5 = r5.bitDepth(r6)
            int r6 = r4.getSampleRate()
            com.apple.android.music.playback.player.PlaybackFormat$Builder r5 = r5.sampleRate(r6)
            java.lang.String r6 = r4.getCodecMimeType()
            java.lang.String r6 = r6.toLowerCase()
            java.lang.String r7 = "audio/"
            java.lang.String r8 = ""
            java.lang.String r6 = r6.replace(r7, r8)
            com.apple.android.music.playback.player.PlaybackFormat$Builder r5 = r5.codecMimeType(r6)
            java.lang.String r6 = r4.getCodec()
            com.apple.android.music.playback.player.PlaybackFormat$Builder r5 = r5.codecs(r6)
            int r4 = r4.getBitRate()
            com.apple.android.music.playback.player.PlaybackFormat$Builder r4 = r5.bitRate(r4)
            r5 = 2
            com.apple.android.music.playback.player.PlaybackFormat$Builder r4 = r4.channelCount(r5)
            com.apple.android.music.playback.player.PlaybackFormat$Builder r3 = r4.audioGroupId(r3)
            com.apple.android.music.playback.player.PlaybackFormat r3 = r3.build()
            java.util.Objects.toString(r3)
        Lb5:
            if (r2 != r0) goto Lba
            if (r3 == 0) goto Lba
            return r3
        Lba:
            int r2 = r2 + 1
            goto L9
        Lbe:
            if (r3 != 0) goto Lc1
            goto Lc4
        Lc1:
            r3.toString()
        Lc4:
            return r3
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getCurrentPosition() {
            r7 = this;
            int r0 = r7.playbackWindowCount
            r1 = -1
            if (r0 != 0) goto L7
            return r1
        L7:
            boolean r0 = r7.currentWindowDynamic
            if (r0 == 0) goto Lc
            return r1
        Lc:
            com.google.android.exoplayer2.ExoPlayer r7 = r7.player     // Catch: java.lang.IndexOutOfBoundsException -> L1c
            long r3 = r7.getCurrentPosition()     // Catch: java.lang.IndexOutOfBoundsException -> L1c
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 == 0) goto L1c
            return r3
        L1c:
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getDuration() {
            r7 = this;
            int r0 = r7.playbackWindowIndex
            r1 = -1
            if (r0 >= 0) goto L7
            return r1
        L7:
            boolean r0 = r7.currentWindowDynamic
            if (r0 == 0) goto Lc
            return r1
        Lc:
            int r0 = r7.playbackWindowCount     // Catch: java.lang.IndexOutOfBoundsException -> L32
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 <= 0) goto L1c
            com.google.android.exoplayer2.ExoPlayer r0 = r7.player     // Catch: java.lang.IndexOutOfBoundsException -> L32
            long r5 = r0.getDuration()     // Catch: java.lang.IndexOutOfBoundsException -> L32
            goto L1d
        L1c:
            r5 = r3
        L1d:
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L31
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r7.getCurrentItem()     // Catch: java.lang.IndexOutOfBoundsException -> L32
            if (r0 == 0) goto L30
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.getItem()     // Catch: java.lang.IndexOutOfBoundsException -> L32
            long r0 = r0.getDuration()     // Catch: java.lang.IndexOutOfBoundsException -> L32
            return r0
        L30:
            return r1
        L31:
            return r5
        L32:
            com.apple.android.music.playback.model.PlayerQueueItem r7 = r7.getCurrentItem()
            if (r7 == 0) goto L41
            com.apple.android.music.playback.model.PlayerMediaItem r7 = r7.getItem()
            long r0 = r7.getDuration()
            return r0
        L41:
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getNextItemIndex() {
            r2 = this;
            int r0 = r2.playbackWindowIndex
            r1 = -1
            if (r0 == r1) goto Le
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            int r2 = r2.playbackWindowIndex
            int r2 = r0.nextItemIndexForIndex(r2)
            return r2
        Le:
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r2.playbackQueueManager
            int r0 = r2.getCurrentIndex()
            int r2 = r2.nextItemIndexForIndex(r0)
            return r2
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getOnPlayerErrorPosition() {
            r2 = this;
            long r0 = r2.onPlayerErrorPosition
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getPauseReason() {
            r0 = this;
            int r0 = r0.pauseReason
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getPlaybackItemCount() {
            r0 = this;
            int r0 = r0.playbackWindowCount
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getPlaybackQueueIndex() {
            r0 = this;
            int r0 = r0.playbackWindowIndex
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public com.apple.android.music.playback.queue.PlaybackQueueManager getPlaybackQueueManager() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public float getPlaybackRate() {
            r3 = this;
            int r0 = r3.playbackWindowCount
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r3.playbackState
            r2 = 3
            if (r0 == r2) goto L10
            int r0 = r3.playbackState
            r2 = 2
            if (r0 != r2) goto L1d
        L10:
            boolean r0 = r3.playWhenReady
            if (r0 == 0) goto L1d
            com.google.android.exoplayer2.ExoPlayer r3 = r3.player
            com.google.android.exoplayer2.PlaybackParameters r3 = r3.getPlaybackParameters()
            float r3 = r3.speed
            return r3
        L1d:
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getPlaybackState() {
            r1 = this;
            int r0 = r1.playbackState
            boolean r1 = r1.playWhenReady
            int r1 = convertPlayerState(r0, r1)
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getPreviousItemIndex() {
            r2 = this;
            int r0 = r2.playbackWindowIndex
            r1 = -1
            if (r0 == r1) goto Le
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            int r2 = r2.playbackWindowIndex
            int r2 = r0.previousItemIndexForIndex(r2)
            return r2
        Le:
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r2.playbackQueueManager
            int r0 = r2.getCurrentIndex()
            int r2 = r2.previousItemIndexForIndex(r0)
            return r2
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean getQueueHasMultipleContainers() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            boolean r0 = r0.getQueueHasMultipleContainers()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public com.apple.android.music.playback.model.PlayerQueueItem getQueueItemAtIndex(int r1) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getItemAtIndex(r1)
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getQueueItemIdAtIndex(int r1) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            long r0 = r0.getIdAtIndex(r1)
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getQueueItemIndex(long r1) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r0 = r0.indexOfId(r1)
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getQueueItems() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            java.util.List r0 = r0.getUpcomingItems()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getRepeatMode() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r0 = r0.getRepeatMode()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getRepeatablePlaybackItemCount() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r0 = r0.getRepeatableItemCount()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public long getSavedPlaybackPosition() {
            r2 = this;
            long r0 = r2.savedPlaybackPosition
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getShuffleMode() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r0 = r0.getShuffleMode()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public java.lang.String getSourceContainerTitle() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            java.lang.String r0 = r0.getSourceContainerTitle()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public com.apple.android.music.playback.player.PlaybackFormat getTargetedPlaybackFormat(long r1) {
            r0 = this;
            com.apple.android.music.playback.player.PlayerTrackSelector r0 = r0.trackSelector
            com.google.android.exoplayer2.Format r0 = r0.getTargetTrackFormat(r1)
            if (r0 != 0) goto La
            r0 = 0
            return r0
        La:
            com.apple.android.music.playback.player.PlaybackFormat r0 = com.apple.android.music.playback.player.PlaybackFormat.fromFormat(r0)
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getVideoHeight() {
            r0 = this;
            int r0 = r0.videoHeight
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public float getVideoPixelAspectRatio() {
            r0 = this;
            float r0 = r0.videoPixelAspectRatio
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getVideoWidth() {
            r0 = this;
            int r0 = r0.videoWidth
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public float getVocalAttenuationLevel() {
            r5 = this;
            com.apple.android.music.playback.player.VocalAttenuationStateProvider$Companion r0 = com.apple.android.music.playback.player.VocalAttenuationStateProvider.Companion
            boolean r0 = r0.isDeviceSupported()
            int r1 = r5.getVocalAttenuationMode()
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L10
            r1 = r3
            goto L11
        L10:
            r1 = r2
        L11:
            com.apple.android.music.playback.player.VocalAttenuationStateProvider r4 = r5.vocalAttenuationStateProvider
            int r4 = r4.getState()
            if (r4 != 0) goto L1a
            r2 = r3
        L1a:
            if (r0 == 0) goto L35
            if (r1 == 0) goto L35
            if (r2 == 0) goto L35
            com.google.android.exoplayer2.Renderer r5 = r5.getActiveAudioRenderer()
            boolean r0 = r5 instanceof com.apple.android.music.playback.renderer.SVAudioRendererV2
            if (r0 == 0) goto L35
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r5 = (com.apple.android.music.playback.renderer.SVAudioRendererV2) r5
            com.apple.android.music.playback.processors.VocalsAudioProcessor r5 = r5.getVocalsAudioProcessor()
            if (r5 == 0) goto L35
            float r5 = r5.getLevel()
            goto L36
        L35:
            r5 = 0
        L36:
            return r5
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getVocalAttenuationMode() {
            r0 = this;
            int r0 = r0.vocalAttenuationMode
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public int getVocalAttenuationState() {
            r0 = this;
            r0.updateVocalAttenuationStateProvider()
            com.apple.android.music.playback.player.VocalAttenuationStateProvider r0 = r0.vocalAttenuationStateProvider
            int r0 = r0.getState()
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public float getVolume() {
            r0 = this;
            float r0 = r0.audioVolume
            return r0
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message r11) {
            r10 = this;
            int r0 = r11.what
            r2 = 0
            r8 = 1
            switch(r0) {
                case 1: goto L33c;
                case 2: goto L325;
                case 3: goto L2f9;
                case 4: goto L2de;
                case 5: goto L2c0;
                case 6: goto L2a5;
                case 7: goto L28a;
                case 8: goto L271;
                case 9: goto L258;
                case 10: goto L239;
                case 11: goto L21e;
                case 12: goto L203;
                case 13: goto L1e0;
                case 14: goto L1b3;
                case 15: goto L186;
                case 16: goto L16b;
                case 17: goto L15f;
                case 18: goto L144;
                case 19: goto L140;
                case 20: goto L136;
                case 21: goto L12c;
                case 22: goto L110;
                case 23: goto Lf4;
                case 24: goto L7;
                case 25: goto L7;
                case 26: goto Ld9;
                case 27: goto Lb0;
                case 28: goto L95;
                case 29: goto L3c;
                case 30: goto L2f;
                case 31: goto L27;
                case 32: goto L8;
                default: goto L7;
            }
        L7:
            return r2
        L8:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L26
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            java.lang.Object r3 = r11.obj
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r2.onVocalAttenuationModeChanged(r10, r3)
            goto Le
        L26:
            return r8
        L27:
            java.lang.Object r0 = r11.obj
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            r10.onCacheScanCompleted(r0)
            return r8
        L2f:
            int r0 = r11.arg1
            if (r0 != r8) goto L34
            r2 = r8
        L34:
            java.lang.Object r0 = r11.obj
            com.apple.android.music.playback.model.MediaAssetCacheInfo r0 = (com.apple.android.music.playback.model.MediaAssetCacheInfo) r0
            r10.onCacheUpdated(r0, r2)
            return r8
        L3c:
            r10.mediaAssetCacheUpdateWhenReady = r8
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r0 = r10.pendingMediaAssetCacheInfoList
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6b
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r0 = new com.apple.android.music.playback.model.MediaAssetCacheInfoList
            r0.<init>()
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r2 = r10.pendingMediaAssetCacheInfoList
            r0.addAll(r2)
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r2 = r10.listeners
            java.util.Iterator r2 = r2.iterator()
        L56:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L66
            java.lang.Object r3 = r2.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r3 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r3
            r3.onMediaAssetCacheUpdated(r0)
            goto L56
        L66:
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r0 = r10.pendingMediaAssetCacheInfoList
            r0.clear()
        L6b:
            boolean r0 = r10.mediaAssetCacheScanCompleted
            if (r0 == 0) goto L94
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r0 = new com.apple.android.music.playback.model.MediaAssetCacheInfoList
            r0.<init>()
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r2 = r10.scanMediaAssetCacheInfoList
            r0.addAll(r2)
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r2 = r10.listeners
            java.util.Iterator r2 = r2.iterator()
        L7f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L8f
            java.lang.Object r3 = r2.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r3 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r3
            r3.onMediaAssetCacheUpdated(r0)
            goto L7f
        L8f:
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r0 = r10.scanMediaAssetCacheInfoList
            r0.clear()
        L94:
            return r8
        L95:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L9b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Laf
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r1 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r1
            int r2 = r11.arg1
            int r3 = r11.arg2
            r1.onDeviceWithLowerSampleRate(r2, r3)
            goto L9b
        Laf:
            return r8
        Lb0:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r9 = r0.iterator()
        Lb6:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Ld8
            java.lang.Object r0 = r9.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r0 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r0
            java.lang.Object r2 = r11.obj
            com.apple.android.music.playback.player.ExoMediaPlayer$VariantChangedMsgPayload r2 = (com.apple.android.music.playback.player.ExoMediaPlayer.VariantChangedMsgPayload) r2
            int r3 = r2.trackVariant
            r5 = r3
            long r3 = r2.periodId
            r6 = r5
            com.google.android.exoplayer2.Format r5 = r2.oldFormat
            com.google.android.exoplayer2.Format r2 = r2.newFormat
            r1 = r6
            r6 = r2
            r2 = r1
            r1 = r10
            r0.onPlaybackAudioVariantChanged(r1, r2, r3, r5, r6)
            goto Lb6
        Ld8:
            return r8
        Ld9:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        Ldf:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lf3
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            java.lang.Object r3 = r11.obj
            com.apple.android.music.playback.queue.PlaybackModeContainer r3 = (com.apple.android.music.playback.queue.PlaybackModeContainer) r3
            r2.onPlaybackModeChanged(r10, r3)
            goto Ldf
        Lf3:
            return r8
        Lf4:
            java.lang.Object r0 = r11.obj
            r0.toString()
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r1 = r10.listeners
            java.util.Iterator r1 = r1.iterator()
        Lff:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L10f
            java.lang.Object r2 = r1.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            r2.onDownloadEventData(r0)
            goto Lff
        L10f:
            return r8
        L110:
            java.lang.Object r0 = r11.obj
            r0.toString()
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r1 = r10.listeners
            java.util.Iterator r1 = r1.iterator()
        L11b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L12b
            java.lang.Object r2 = r1.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            r2.onPlaybackEventData(r0)
            goto L11b
        L12b:
            return r8
        L12c:
            java.lang.Object r0 = r11.obj
            android.util.Pair r0 = (android.util.Pair) r0
            r2 = 21
            r10.reportError(r0, r2)
            return r8
        L136:
            java.lang.Object r0 = r11.obj
            android.util.Pair r0 = (android.util.Pair) r0
            r2 = 20
            r10.reportError(r0, r2)
            return r8
        L140:
            r10.resetQueue()
            return r8
        L144:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L14a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L15e
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            java.lang.Object r3 = r11.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext) r3
            r2.onReadyToAddContinuousProvider(r10, r3)
            goto L14a
        L15e:
            return r8
        L15f:
            com.apple.android.music.playback.player.TimedTextOutput r0 = r10.timedTextOutput
            if (r0 == 0) goto L16a
            java.lang.Object r1 = r11.obj
            java.util.List r1 = (java.util.List) r1
            r0.onTimedText(r1)
        L16a:
            return r8
        L16b:
            java.lang.Object r0 = r11.obj
            java.util.Set r0 = (java.util.Set) r0
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r2 = r10.listeners
            java.util.Iterator r2 = r2.iterator()
        L175:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L185
            java.lang.Object r3 = r2.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r3 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r3
            r3.onAvailableTracksChanged(r10, r0)
            goto L175
        L185:
            return r8
        L186:
            java.lang.Object r0 = r11.obj
            r6 = r0
            android.util.Pair r6 = (android.util.Pair) r6
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r7 = r0.iterator()
        L191:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L1b2
            java.lang.Object r0 = r7.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r0 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r0
            java.lang.Object r2 = r6.first
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            java.lang.Object r4 = r6.second
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            r1 = r10
            r0.onSeekEnd(r1, r2, r4)
            goto L191
        L1b2:
            return r8
        L1b3:
            java.lang.Object r0 = r11.obj
            r6 = r0
            android.util.Pair r6 = (android.util.Pair) r6
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r7 = r0.iterator()
        L1be:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L1df
            java.lang.Object r0 = r7.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r0 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r0
            java.lang.Object r2 = r6.first
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            java.lang.Object r4 = r6.second
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            r1 = r10
            r0.onSeekBegin(r1, r2, r4)
            goto L1be
        L1df:
            return r8
        L1e0:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L1e6:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L202
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            int r3 = r11.arg1
            int r4 = r11.arg2
            java.lang.Object r5 = r11.obj
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            r2.onVideoSizeChanged(r10, r3, r4, r5)
            goto L1e6
        L202:
            return r8
        L203:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L209:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L21d
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            java.lang.Object r3 = r11.obj
            com.apple.android.music.playback.model.PlayerQueueItem r3 = (com.apple.android.music.playback.model.PlayerQueueItem) r3
            r2.onMetadataUpdated(r10, r3)
            goto L209
        L21d:
            return r8
        L21e:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L224:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L238
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            java.lang.Object r3 = r11.obj
            java.util.List r3 = (java.util.List) r3
            r2.onPlaybackMetadataChanged(r10, r3)
            goto L224
        L238:
            return r8
        L239:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L23f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L257
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            java.lang.Object r3 = r11.obj
            com.apple.android.music.playback.model.PlayerQueueItem r3 = (com.apple.android.music.playback.model.PlayerQueueItem) r3
            long r4 = com.apple.android.music.playback.util.HandlerUtil.unpackLongFromMessageArgs(r11)
            r2.onItemEnded(r10, r3, r4)
            goto L23f
        L257:
            return r8
        L258:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L25e:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L270
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            int r3 = r11.arg1
            r2.onPlaybackShuffleModeChanged(r10, r3)
            goto L25e
        L270:
            return r8
        L271:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L277:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L289
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            int r3 = r11.arg1
            r2.onPlaybackRepeatModeChanged(r10, r3)
            goto L277
        L289:
            return r8
        L28a:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L290:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2a4
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            java.lang.Object r3 = r11.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemsAdded) r3
            r2.onPlaybackQueueItemsAdded(r10, r3)
            goto L290
        L2a4:
            return r8
        L2a5:
            java.lang.Object r0 = r11.obj
            java.util.List r0 = (java.util.List) r0
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r2 = r10.listeners
            java.util.Iterator r2 = r2.iterator()
        L2af:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2bf
            java.lang.Object r3 = r2.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r3 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r3
            r3.onPlaybackQueueChanged(r10, r0)
            goto L2af
        L2bf:
            return r8
        L2c0:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L2c6:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L2dd
            java.lang.Object r3 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r3 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r3
            int r4 = r11.arg1
            if (r4 != r8) goto L2d8
            r4 = r8
            goto L2d9
        L2d8:
            r4 = r2
        L2d9:
            r3.onBufferingStateChanged(r10, r4)
            goto L2c6
        L2dd:
            return r8
        L2de:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L2e4:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2f8
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            int r3 = r11.arg1
            int r4 = r11.arg2
            r2.onPlaybackIndexChanged(r10, r3, r4)
            goto L2e4
        L2f8:
            return r8
        L2f9:
            java.lang.Object r0 = r11.obj
            com.apple.android.music.playback.model.MediaPlayerException r0 = (com.apple.android.music.playback.model.MediaPlayerException) r0
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r2 = r10.listeners
            java.util.Iterator r2 = r2.iterator()
        L303:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L313
            java.lang.Object r3 = r2.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r3 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r3
            r3.onPlayerError(r10, r0)
            goto L303
        L313:
            java.lang.Throwable r2 = r0.getCause()
            boolean r2 = r2 instanceof com.apple.android.music.playback.model.PlaybackLeaseException
            if (r2 != 0) goto L321
            boolean r0 = r10.isAccountStatusError(r0)
            if (r0 == 0) goto L324
        L321:
            r10.stop()
        L324:
            return r8
        L325:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L32b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L33b
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            r2.onPlaybackStateUpdated(r10)
            goto L32b
        L33b:
            return r8
        L33c:
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L342:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L356
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.player.MediaPlayer$Listener r2 = (com.apple.android.music.playback.player.MediaPlayer.Listener) r2
            int r3 = r11.arg1
            int r4 = r11.arg2
            r2.onPlaybackStateChanged(r10, r3, r4)
            goto L342
        L356:
            return r8
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean isBuffering() {
            r1 = this;
            int r1 = r1.playbackState
            r0 = 2
            if (r1 != r0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean isLiveStream() {
            r0 = this;
            boolean r0 = r0.currentWindowDynamic
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void moveQueueItemWithId(long r1, long r3, int r5) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.moveItemWithId(r1, r3, r5)
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.AssetRequestCallback
    public void onAssetRequestComplete(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.model.MediaAssetInfo r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.AssetRequestCallback
    public void onAssetRequestError(com.apple.android.music.playback.model.PlayerMediaItem r3, java.io.IOException r4) {
            r2 = this;
            boolean r3 = r4 instanceof com.apple.android.music.playback.model.ErrorConditionException
            if (r3 == 0) goto L37
            com.apple.android.music.playback.model.ErrorConditionException r4 = (com.apple.android.music.playback.model.ErrorConditionException) r4
            int r3 = r4.getErrorCode()
            r0 = 3770(0xeba, float:5.283E-42)
            r1 = 3
            if (r3 == r0) goto L1f
            com.apple.android.music.playback.model.MediaPlayerException r3 = new com.apple.android.music.playback.model.MediaPlayerException
            r0 = 0
            r3.<init>(r0, r4)
            android.os.Handler r2 = r2.eventHandler
            android.os.Message r2 = r2.obtainMessage(r1, r3)
            r2.sendToTarget()
            return
        L1f:
            com.apple.android.music.playback.model.MediaPlayerException r3 = new com.apple.android.music.playback.model.MediaPlayerException
            r0 = 6
            r3.<init>(r0, r4)
            java.lang.String r0 = "itemId"
            java.lang.String r4 = r4.getMessage()
            r3.setParams(r0, r4)
            android.os.Handler r2 = r2.eventHandler
            android.os.Message r2 = r2.obtainMessage(r1, r3)
            r2.sendToTarget()
        L37:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioDecoderInitialized(java.lang.String r1, long r2, long r4) {
            r0 = this;
            com.apple.android.music.playback.player.PlaybackEventControl r0 = r0.playbackEventControl
            r0.onRendererStreamChanged(r1, r2, r4)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioDisabled(com.google.android.exoplayer2.decoder.DecoderCounters r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioEnabled(com.google.android.exoplayer2.decoder.DecoderCounters r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioInputFormatChanged(java.lang.Object r1, com.google.android.exoplayer2.Format r2) {
            r0 = this;
            r0.sendAudioFormatChangeEvent(r1, r2)
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioSessionId(int r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioSinkUnderrun(int r1, long r2, long r4) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onDeviceWithLowerSampleRate(int r2, int r3) {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            r0 = 28
            android.os.Message r1 = r1.obtainMessage(r0, r2, r3)
            r1.sendToTarget()
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onDroppedFrames(int r1, long r2) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onFilledFirstDecodedBuffer() {
            r0 = this;
            com.apple.android.music.playback.player.PlaybackEventControl r0 = r0.playbackEventControl
            r0.onFilledFirstDecodedBuffer()
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onIsPlayingChanged(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener
    public void onLeaseAcquired() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.Listener
    public void onLeaseErrorCondition(@com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager.ErrorCode int r5, java.lang.String r6) {
            r4 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r6}
            java.lang.String r1 = "onLeaseErrorCondition() errorCode: %d, errorMessage: %s"
            java.lang.String.format(r1, r0)
            r0 = 2
            if (r5 == r0) goto La9
            r0 = 3
            if (r5 == r0) goto La9
            r1 = 4
            if (r5 == r1) goto L8a
            r1 = 5
            java.lang.String r2 = "ERROR MSG: "
            if (r5 == r1) goto L70
            r1 = 7
            if (r5 == r1) goto L57
            r1 = 8
            if (r5 == r1) goto L3b
            com.apple.android.music.playback.model.MediaPlayerException r1 = new com.apple.android.music.playback.model.MediaPlayerException
            com.apple.android.music.playback.model.ErrorConditionException r3 = new com.apple.android.music.playback.model.ErrorConditionException
            java.lang.String r6 = A.b.e(r2, r6)
            r3.<init>(r6, r5)
            r5 = 0
            r1.<init>(r5, r3)
            android.os.Handler r4 = r4.eventHandler
            android.os.Message r4 = r4.obtainMessage(r0, r1)
            r4.sendToTarget()
            return
        L3b:
            com.apple.android.music.playback.model.MediaPlayerException r5 = new com.apple.android.music.playback.model.MediaPlayerException
            com.apple.android.music.playback.model.ErrorConditionException r1 = new com.apple.android.music.playback.model.ErrorConditionException
            java.lang.String r6 = A.b.e(r2, r6)
            r2 = 2034(0x7f2, float:2.85E-42)
            r1.<init>(r6, r2)
            r6 = 11
            r5.<init>(r6, r1)
            android.os.Handler r4 = r4.eventHandler
            android.os.Message r4 = r4.obtainMessage(r0, r5)
            r4.sendToTarget()
            return
        L57:
            com.apple.android.music.playback.model.MediaPlayerException r1 = new com.apple.android.music.playback.model.MediaPlayerException
            com.apple.android.music.playback.model.ErrorConditionException r3 = new com.apple.android.music.playback.model.ErrorConditionException
            java.lang.String r6 = A.b.e(r2, r6)
            r3.<init>(r6, r5)
            r5 = 6
            r1.<init>(r5, r3)
            android.os.Handler r4 = r4.eventHandler
            android.os.Message r4 = r4.obtainMessage(r0, r1)
            r4.sendToTarget()
            return
        L70:
            com.apple.android.music.playback.model.MediaPlayerException r1 = new com.apple.android.music.playback.model.MediaPlayerException
            com.apple.android.music.playback.model.ErrorConditionException r3 = new com.apple.android.music.playback.model.ErrorConditionException
            java.lang.String r6 = A.b.e(r2, r6)
            r3.<init>(r6, r5)
            r5 = 10
            r1.<init>(r5, r3)
            android.os.Handler r4 = r4.eventHandler
            android.os.Message r4 = r4.obtainMessage(r0, r1)
            r4.sendToTarget()
            return
        L8a:
            r4.getPlaybackState()
            int r5 = r4.getPlaybackState()
            r6 = 1
            if (r5 != r6) goto La9
            com.apple.android.music.playback.model.MediaPlayerException r5 = new com.apple.android.music.playback.model.MediaPlayerException
            com.apple.android.music.playback.model.PlaybackLeaseException r6 = new com.apple.android.music.playback.model.PlaybackLeaseException
            java.lang.String r2 = "Lease acquisition failed"
            r6.<init>(r2)
            r5.<init>(r1, r6)
            android.os.Handler r4 = r4.eventHandler
            android.os.Message r4 = r4.obtainMessage(r0, r5)
            r4.sendToTarget()
        La9:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onLoadingChanged(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.cache.MediaAssetCacheManager.UpdatedListener
    public void onMediaAssetCacheScanCompleted(java.lang.Throwable r2) {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            r0 = 31
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.cache.MediaAssetCacheManager.UpdatedListener
    public void onMediaAssetCacheUpdated(com.apple.android.music.playback.model.MediaAssetInfo r2, com.apple.android.music.playback.model.AudioQuality r3, boolean r4, boolean r5) {
            r1 = this;
            com.apple.android.music.playback.model.MediaAssetCacheInfo r0 = new com.apple.android.music.playback.model.MediaAssetCacheInfo
            r0.<init>(r2, r3, r4)
            android.os.Handler r1 = r1.eventHandler
            r2 = 0
            r3 = 30
            android.os.Message r1 = r1.obtainMessage(r3, r5, r2, r0)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataHandler.Listener
    public void onPlaybackMetadataUpdated(java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r2) {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            r0 = 11
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackModeChange(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackModeContainer r2) {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            r1 = 26
            android.os.Message r0 = r0.obtainMessage(r1, r2)
            r0.sendToTarget()
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlaybackParametersChanged(com.google.android.exoplayer2.PlaybackParameters r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r5, int r6) {
            r4 = this;
            r0 = 7
            if (r6 != r0) goto L10
            long r0 = r4.preCreateStationPosition
            r2 = -1
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L10
            r4.currentItemEndPosition = r0
            r4.preCreateStationPosition = r2
            goto L16
        L10:
            long r0 = r4.getCurrentPosition()
            r4.currentItemEndPosition = r0
        L16:
            com.apple.android.music.playback.model.PlayerQueueItem r6 = r4.currentQueueItem
            r4.notifyItemEnded(r6)
            r4.preparePlayer()
            android.os.Handler r6 = r4.eventHandler
            r0 = 6
            java.util.List r5 = r5.getUpcomingItems()
            android.os.Message r5 = r6.obtainMessage(r0, r5)
            r5.sendToTarget()
            r5 = 0
            r4.lastExceptionInfo = r5
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueError(com.apple.android.music.playback.queue.PlaybackQueueManager r2, java.lang.Exception r3) {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            com.apple.android.music.playback.model.MediaPlayerException r2 = new com.apple.android.music.playback.model.MediaPlayerException
            r0 = 3
            r2.<init>(r0, r3)
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueItemMetadataChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r5, com.apple.android.music.playback.model.PlayerQueueItem r6) {
            r4 = this;
            long r0 = r6.getPlaybackQueueId()
            long r2 = r4.playbackQueueId
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L1f
            int r0 = r5.getCurrentIndex()
            com.apple.android.music.playback.model.PlayerQueueItem r5 = r5.getItemAtIndex(r0)
            r4.currentQueueItem = r5
            android.os.Handler r4 = r4.eventHandler
            r5 = 12
            android.os.Message r4 = r4.obtainMessage(r5, r6)
            r4.sendToTarget()
        L1f:
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueItemProviderError(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, java.lang.Exception r3) {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            com.apple.android.music.playback.model.MediaPlayerException r1 = new com.apple.android.music.playback.model.MediaPlayerException
            r2 = 3
            r1.<init>(r2, r3)
            android.os.Message r0 = r0.obtainMessage(r2, r1)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueItemsAdded(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r2) {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            r1 = 7
            android.os.Message r0 = r0.obtainMessage(r1, r2)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueTimelineInvalidated(com.apple.android.music.playback.queue.PlaybackQueueManager r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueUpdated(com.apple.android.music.playback.queue.PlaybackQueueManager r8, com.apple.android.music.playback.queue.PlaybackQueueUpdate r9) {
            r7 = this;
            int r0 = r9.getInsertionType()
            com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r9 = r9.updateType()
            int r1 = r8.getCurrentIndex()
            long r2 = r8.getIdAtIndex(r1)
            r4 = -1
            if (r1 != r4) goto L22
            r9 = 0
            r7.currentQueueItem = r9
            com.google.android.exoplayer2.ExoPlayer r9 = r7.player
            r9.stop()
            com.google.android.exoplayer2.Timeline r9 = com.google.android.exoplayer2.Timeline.EMPTY
            r7.handlePlaybackWindowIndexChange(r9, r4)
            goto L9c
        L22:
            r4 = 7
            if (r0 != r4) goto L3b
            long r0 = r7.preCreateStationPosition
            r4 = -1
            int r9 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r9 == 0) goto L31
            r7.currentItemEndPosition = r0
            r7.preCreateStationPosition = r4
        L31:
            r7.playbackQueueId = r2
            com.google.android.exoplayer2.ExoPlayer r9 = r7.player
            boolean r0 = r7.playWhenQueuePrepared
            r9.setPlayWhenReady(r0)
            goto L9c
        L3b:
            r4 = 8
            if (r0 != r4) goto L73
            r7.playbackQueueId = r2
            com.google.android.exoplayer2.ExoPlayer r9 = r7.player
            boolean r9 = r9.isPlaying()
            if (r9 == 0) goto L53
            boolean r9 = r7.playWhenQueuePrepared
            if (r9 == 0) goto L53
            com.google.android.exoplayer2.ExoPlayer r0 = r7.player
            r0.setPlayWhenReady(r9)
            goto L64
        L53:
            com.google.android.exoplayer2.ExoPlayer r9 = r7.player
            boolean r9 = r9.isPlaying()
            if (r9 != 0) goto L64
            boolean r9 = r7.playWhenQueuePrepared
            if (r9 != 0) goto L64
            com.google.android.exoplayer2.ExoPlayer r0 = r7.player
            r0.setPlayWhenReady(r9)
        L64:
            com.google.android.exoplayer2.ExoPlayer r9 = r7.player     // Catch: java.lang.Exception -> L6e
            long r0 = r9.getCurrentPosition()     // Catch: java.lang.Exception -> L6e
            r9.seekTo(r0)     // Catch: java.lang.Exception -> L6e
            goto L9c
        L6e:
            r9 = move-exception
            r9.toString()
            goto L9c
        L73:
            r4 = 9
            if (r0 == r4) goto L8b
            long r5 = r7.playbackQueueId
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 == 0) goto L8b
            if (r1 < 0) goto L8b
            int r2 = r7.playbackWindowCount
            if (r1 >= r2) goto L8b
            com.google.android.exoplayer2.ExoPlayer r9 = r7.player     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L9c
            long r2 = r7.pendingSeekPosition     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L9c
            r9.seekTo(r1, r2)     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L9c
            goto L9c
        L8b:
            if (r0 != r4) goto L93
            com.google.android.exoplayer2.ExoPlayer r9 = r7.player
            r9.invalidateNonPlayingMediaPeriodQueue()
            goto L9c
        L93:
            com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_AUDIO_QUALITY_CHANGED
            if (r9 != r0) goto L9c
            com.google.android.exoplayer2.ExoPlayer r9 = r7.player
            r9.invalidateMediaPeriodQueue()
        L9c:
            android.os.Handler r7 = r7.eventHandler
            r9 = 6
            java.util.List r8 = r8.getUpcomingItems()
            android.os.Message r7 = r7.obtainMessage(r9, r8)
            r7.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackRepeatModeChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r2, int r3) {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            r2 = 8
            r0 = 0
            android.os.Message r1 = r1.obtainMessage(r2, r3, r0)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackShuffleModeChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r2, int r3) {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            r2 = 9
            r0 = 0
            android.os.Message r1 = r1.obtainMessage(r2, r3, r0)
            r1.sendToTarget()
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlaybackSuppressionReasonChanged(int r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerError(com.google.android.exoplayer2.ExoPlaybackException r12) {
            r11 = this;
            int r0 = r12.type
            com.google.android.exoplayer2.ExoPlayer r0 = r11.player
            r0.getCurrentPosition()
            com.google.android.exoplayer2.ExoPlayer r0 = r11.player
            long r0 = r0.getCurrentPosition()
            r11.onPlayerErrorPosition = r0
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r11.getCurrentItem()
            r1 = 0
            if (r0 == 0) goto L1b
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.getItem()
            goto L1c
        L1b:
            r0 = r1
        L1c:
            android.os.Bundle r2 = r11.getCurrentMediaAssetInfo()
            if (r2 == 0) goto L2c
            java.lang.String r3 = "source"
            r2.getString(r3)
            java.lang.String r3 = "url"
            r2.getString(r3)
        L2c:
            boolean r3 = r11.currentItemHasPlayed
            if (r3 == 0) goto L3e
            long r3 = r11.savedPlaybackPosition
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L3e
            long r3 = r11.getCurrentPosition()
            r11.savedPlaybackPosition = r3
        L3e:
            int r3 = r12.type
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L109
            r6 = 2
            if (r3 == r5) goto L52
            if (r3 == r6) goto L4d
            r12 = r1
        L4a:
            r3 = r4
            goto L1ba
        L4d:
            java.lang.RuntimeException r12 = r12.getUnexpectedException()
            goto L4a
        L52:
            java.lang.Exception r12 = r12.getRendererException()
            java.lang.String r3 = r12.getMessage()
            if (r0 == 0) goto L9f
            java.lang.String r7 = r0.getAssetUrl()
            if (r7 == 0) goto L6b
            java.lang.String r7 = r0.getAssetUrl()
            boolean r8 = android.webkit.URLUtil.isFileUrl(r7)
            goto L6d
        L6b:
            r7 = r1
            r8 = r4
        L6d:
            if (r8 == 0) goto L72
            r0.getAssetUrl()
        L72:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r3)
            java.lang.String r3 = " assetUrl "
            r9.append(r3)
            r9.append(r7)
            java.lang.String r3 = " playbackId "
            r9.append(r3)
            java.lang.String r3 = r0.getPlaybackStoreId()
            r9.append(r3)
            java.lang.String r3 = " is playable "
            r9.append(r3)
            boolean r3 = r0.isPlayableContent()
            r9.append(r3)
            java.lang.String r3 = r9.toString()
            goto La0
        L9f:
            r8 = r4
        La0:
            boolean r7 = r12 instanceof com.apple.android.music.playback.model.DrmException
            if (r7 != 0) goto Ldd
            boolean r9 = r12 instanceof com.google.android.exoplayer2.drm.DrmSession.DrmSessionException
            if (r9 == 0) goto La9
            goto Ldd
        La9:
            boolean r7 = r12 instanceof com.apple.android.music.playback.model.AudioRendererException
            if (r7 == 0) goto Ldb
            r7 = r12
            com.apple.android.music.playback.model.AudioRendererException r7 = (com.apple.android.music.playback.model.AudioRendererException) r7
            int r7 = r7.getErrorCode()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r3)
            java.lang.String r3 = " error code "
            r9.append(r3)
            r9.append(r7)
            java.lang.String r3 = r9.toString()
            android.os.Handler r7 = r11.eventHandler
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            android.util.Pair r3 = android.util.Pair.create(r3, r8)
            r8 = 21
            android.os.Message r3 = r7.obtainMessage(r8, r3)
            r3.sendToTarget()
        Ldb:
            r3 = r4
            goto Lff
        Ldd:
            if (r7 == 0) goto Leb
            if (r0 == 0) goto Leb
            r7 = r12
            com.apple.android.music.playback.model.DrmException r7 = (com.apple.android.music.playback.model.DrmException) r7
            long r9 = r0.getPersistentId()
            r7.setItemPersistentId(r9)
        Leb:
            android.os.Handler r7 = r11.eventHandler
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            android.util.Pair r3 = android.util.Pair.create(r3, r8)
            r8 = 20
            android.os.Message r3 = r7.obtainMessage(r8, r3)
            r3.sendToTarget()
            r3 = r6
        Lff:
            r11.removeCache(r0)
            if (r3 == r6) goto L1ba
            r11.maybeSkipToNextAsset()
            goto L1ba
        L109:
            java.io.IOException r12 = r12.getSourceException()
            if (r12 == 0) goto L114
            java.lang.Throwable r3 = r12.getCause()
            goto L115
        L114:
            r3 = r1
        L115:
            if (r3 == 0) goto L11c
            java.lang.Throwable r6 = r3.getCause()
            goto L11d
        L11c:
            r6 = r1
        L11d:
            boolean r7 = isBehindLiveWindowException(r12)
            if (r7 == 0) goto L12d
            boolean r7 = r11.playWhenReady
            if (r7 == 0) goto L12d
            r11.playWhenQueuePrepared = r5
            r11.preparePlayer()
            return
        L12d:
            boolean r7 = r12 instanceof com.google.android.exoplayer2.appleextersion.CorruptedFileException
            if (r7 == 0) goto L134
            r11.removeCache(r0)
        L134:
            boolean r7 = r12 instanceof com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException
            if (r7 == 0) goto L144
            r7 = r12
            com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException r7 = (com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException) r7
            int r7 = r7.responseCode
            r8 = 416(0x1a0, float:5.83E-43)
            if (r7 != r8) goto L144
            r11.removeCache(r0)
        L144:
            boolean r0 = r12 instanceof com.apple.android.music.playback.model.MediaPlayerException
            if (r0 == 0) goto L154
            r0 = r12
            com.apple.android.music.playback.model.MediaPlayerException r0 = (com.apple.android.music.playback.model.MediaPlayerException) r0
            int r0 = r0.getType()
            r7 = 8
            if (r0 != r7) goto L154
            goto L155
        L154:
            r7 = r5
        L155:
            boolean r0 = r12 instanceof com.apple.android.music.playback.model.UnhandledDialogException
            if (r0 == 0) goto L15b
            r7 = 13
        L15b:
            boolean r0 = r12 instanceof com.apple.android.music.playback.model.NetworkConnectionDeniedException
            r8 = 14
            if (r0 != 0) goto L171
            boolean r0 = r12 instanceof com.apple.android.music.playback.model.MediaAssetNotFoundException
            if (r0 != 0) goto L171
            boolean r0 = r12 instanceof java.net.SocketTimeoutException
            if (r0 != 0) goto L171
            boolean r0 = r3 instanceof com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException
            if (r0 != 0) goto L171
            boolean r0 = r12 instanceof com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException
            if (r0 == 0) goto L17e
        L171:
            if (r6 == 0) goto L178
            r12 = r6
            java.lang.Exception r12 = (java.lang.Exception) r12
        L176:
            r7 = r8
            goto L17e
        L178:
            if (r3 == 0) goto L176
            r12 = r3
            java.lang.Exception r12 = (java.lang.Exception) r12
            goto L176
        L17e:
            java.util.Objects.toString(r12)
            java.util.Objects.toString(r3)
            java.util.Objects.toString(r6)
            boolean r0 = r12 instanceof com.apple.android.music.playback.model.MediaPlayerException
            if (r0 == 0) goto L191
            boolean r0 = r3 instanceof com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException
            if (r0 == 0) goto L191
            r3 = r8
            goto L192
        L191:
            r3 = r7
        L192:
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r11.playerContext
            boolean r0 = shouldSkipToNextItem(r12, r3, r0)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r12, r7}
            java.lang.String r7 = "shouldSkipToNext: %b, cause: %s, type: %d"
            java.lang.String.format(r7, r6)
            if (r0 == 0) goto L1ba
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r11.playerContext
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = r0.getPlaybackStoreConfiguration()
            boolean r0 = r0.isThirdPartyAccountValid()
            if (r0 == 0) goto L1ba
            r11.maybeSkipToNextAsset()
        L1ba:
            if (r12 == 0) goto L1f4
            boolean r0 = r12 instanceof com.apple.android.music.playback.model.MediaPlayerException
            if (r0 == 0) goto L1cb
            r0 = r12
            com.apple.android.music.playback.model.MediaPlayerException r0 = (com.apple.android.music.playback.model.MediaPlayerException) r0
            boolean r0 = r0.getCanSuppressSequential()
            if (r0 != 0) goto L1cb
            r11.lastExceptionInfo = r1
        L1cb:
            long r6 = android.os.SystemClock.elapsedRealtime()
            com.apple.android.music.playback.player.ExoMediaPlayer$LastExceptionInfo r0 = r11.lastExceptionInfo
            if (r0 == 0) goto L1da
            boolean r0 = r0.isDuplicate(r12, r6)
            if (r0 == 0) goto L1da
            goto L1db
        L1da:
            r4 = r5
        L1db:
            com.apple.android.music.playback.player.ExoMediaPlayer$LastExceptionInfo r0 = r11.lastExceptionInfo
            if (r0 == 0) goto L1e1
            java.lang.Exception r1 = r0.exception
        L1e1:
            java.util.Objects.toString(r1)
            if (r4 == 0) goto L1e9
            r11.sendNotifyPlayerError(r3, r12, r2)
        L1e9:
            com.apple.android.music.playback.player.ExoMediaPlayer$LastExceptionInfo r0 = new com.apple.android.music.playback.player.ExoMediaPlayer$LastExceptionInfo
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.<init>(r12, r1)
            r11.lastExceptionInfo = r0
        L1f4:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerStateChanged(boolean r8, int r9) {
            r7 = this;
            java.lang.String r0 = formatPlayerState(r9)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "onPlayerStateChanged: playWhenReady = "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r2 = ", state = "
            r1.append(r2)
            r1.append(r0)
            r0 = -1
            r2 = 3
            r3 = 1
            if (r8 == 0) goto L25
            if (r9 != r2) goto L25
            r4 = 0
            r7.lastExceptionInfo = r4
            r7.savedPlaybackPosition = r0
            r7.currentItemHasPlayed = r3
        L25:
            boolean r4 = r7.playWhenReady
            if (r4 != r8) goto L2d
            int r4 = r7.playbackState
            if (r4 == r9) goto L9f
        L2d:
            r4 = 4
            r5 = 0
            if (r9 != r4) goto L48
            int r3 = r7.playbackState
            if (r3 == r9) goto L8c
            long r3 = r7.getCurrentPosition()
            r7.currentItemEndPosition = r3
            com.apple.android.music.playback.model.PlayerQueueItem r3 = r7.currentQueueItem
            r7.notifyItemEnded(r3)
            r7.currentItemEndPosition = r0
            com.google.android.exoplayer2.ExoPlayer r0 = r7.player
            r0.stop()
            goto L8c
        L48:
            int r0 = r7.playbackState
            boolean r1 = r7.playWhenReady
            int r0 = convertPlayerState(r0, r1)
            int r1 = convertPlayerState(r9, r8)
            if (r0 == r1) goto L5f
            android.os.Handler r6 = r7.eventHandler
            android.os.Message r0 = r6.obtainMessage(r3, r0, r1)
            r0.sendToTarget()
        L5f:
            int r0 = r7.playbackState
            r1 = 2
            if (r0 == r1) goto L66
            if (r9 != r1) goto L79
        L66:
            int r0 = r7.playbackState
            if (r0 == r9) goto L79
            if (r9 != r1) goto L6e
            r0 = r3
            goto L6f
        L6e:
            r0 = r5
        L6f:
            android.os.Handler r1 = r7.eventHandler
            r6 = 5
            android.os.Message r0 = r1.obtainMessage(r6, r0, r5)
            r0.sendToTarget()
        L79:
            if (r9 != r3) goto L8c
            r7.playbackWindowCount = r5
            r7.currentWindowSeekable = r5
            r7.currentWindowDynamic = r5
            int r0 = r7.playbackState
            if (r0 != r4) goto L8c
            android.os.Handler r0 = r7.eventHandler
            r1 = 19
            r0.sendEmptyMessage(r1)
        L8c:
            int r0 = r7.playbackState
            if (r0 == r2) goto L9b
            if (r9 != r2) goto L9b
            com.apple.android.music.playback.player.PlaybackEventControl r0 = r7.playbackEventControl
            long r1 = r7.playbackQueueId
            r0.maybeEndEvent(r1)
            r7.playbackRetryCount = r5
        L9b:
            r7.playWhenReady = r8
            r7.playbackState = r9
        L9f:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPositionDiscontinuity(int r3) {
            r2 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "onPositionDiscontinuity: %d"
            java.lang.String.format(r1, r0)
            com.google.android.exoplayer2.ExoPlayer r0 = r2.player
            com.google.android.exoplayer2.Timeline r0 = r0.getCurrentTimeline()
            r2.handlePlaybackWindowIndexChange(r0, r3)
            return
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onReadyToAddContinuousProvider(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r2) {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            r1 = 18
            android.os.Message r0 = r0.obtainMessage(r1, r2)
            r0.sendToTarget()
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onRenderedAudioFirstFrame() {
            r0 = this;
            com.apple.android.music.playback.player.PlaybackEventControl r0 = r0.playbackEventControl
            r0.onRenderedAudioFirstFrame()
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onRenderedFirstFrame(android.view.Surface r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onRepeatModeChanged(int r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onSeekProcessed() {
            r6 = this;
            long r0 = r6.pendingSeekEndPosition
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L23
            android.os.Handler r0 = r6.eventHandler
            long r4 = r6.pendingSeekStartPosition
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            long r4 = r6.pendingSeekEndPosition
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            android.util.Pair r1 = android.util.Pair.create(r1, r4)
            r4 = 15
            android.os.Message r0 = r0.obtainMessage(r4, r1)
            r0.sendToTarget()
        L23:
            r6.pendingSeekPosition = r2
            r6.pendingSeekStartPosition = r2
            r6.pendingSeekEndPosition = r2
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onShuffleModeEnabledChanged(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener
    public void onSourcePrepared(long r3) {
            r2 = this;
            com.apple.android.music.playback.player.mediasource.PlaybackQueueMediaSource r0 = r2.mediaSource
            android.os.Bundle r0 = r0.getMediaPeriodAssetInfo(r3)
            if (r0 == 0) goto L1b
            java.lang.String r1 = "source"
            r0.getString(r1)
            java.lang.String r1 = "url"
            r0.getString(r1)
            java.util.HashMap<java.lang.Long, android.os.Bundle> r2 = r2.queueIdToAssetInfo
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r2.put(r3, r0)
        L1b:
            return
    }

    @Override // com.apple.android.music.playback.player.text.TextHandler.Listener
    public void onTextOutput(java.util.List<com.apple.android.music.playback.model.PlayerTimedTextItem> r2) {
            r1 = this;
            com.apple.android.music.playback.player.TimedTextOutput r0 = r1.timedTextOutput
            if (r0 == 0) goto Lf
            android.os.Handler r1 = r1.timedTextOutputHandler
            r0 = 17
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
        Lf:
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onTimelineChanged(com.google.android.exoplayer2.Timeline r3, int r4) {
            r2 = this;
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r0 = r3.getWindowCount()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r3.getPeriodCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r0, r1}
            java.lang.String r0 = "onTimelineChanged: reason = %d, windowCount = %d, periodCount = %d"
            java.lang.String.format(r0, r4)
            r4 = -1
            r2.handlePlaybackWindowIndexChange(r3, r4)
            int r4 = r3.getWindowCount()
            r2.playbackWindowCount = r4
            boolean r4 = r3.isEmpty()
            r0 = 0
            r1 = 1
            if (r4 != 0) goto L39
            com.google.android.exoplayer2.ExoPlayer r4 = r2.player
            boolean r4 = r4.isCurrentWindowSeekable()
            if (r4 == 0) goto L39
            r4 = r1
            goto L3a
        L39:
            r4 = r0
        L3a:
            r2.currentWindowSeekable = r4
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L4b
            com.google.android.exoplayer2.ExoPlayer r3 = r2.player
            boolean r3 = r3.isCurrentWindowDynamic()
            if (r3 == 0) goto L4b
            r0 = r1
        L4b:
            r2.currentWindowDynamic = r0
            return
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onTracksChanged(com.google.android.exoplayer2.source.TrackGroupArray r5, com.google.android.exoplayer2.trackselection.TrackSelectionArray r6) {
            r4 = this;
            long r0 = r4.getCurrentPosition()
            long r2 = r4.currentItemEndPosition
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 <= 0) goto Lc
            r4.currentItemEndPosition = r0
        Lc:
            r4.updateAvailableTracks()
            com.apple.android.music.playback.util.MediaPlayerUtil r5 = com.apple.android.music.playback.util.MediaPlayerUtil.INSTANCE
            com.apple.android.music.playback.player.PlayerTrackSelector r4 = r4.trackSelector
            r5.dumpTrackSelections(r4, r6)
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoDecoderInitialized(java.lang.String r1, long r2, long r4) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoDisabled(com.google.android.exoplayer2.decoder.DecoderCounters r2) {
            r1 = this;
            r2 = 0
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.onVideoSizeChanged(r2, r2, r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoEnabled(com.google.android.exoplayer2.decoder.DecoderCounters r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoInputFormatChanged(com.google.android.exoplayer2.Format r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoSizeChanged(int r1, int r2, int r3, float r4) {
            r0 = this;
            int r3 = r0.videoWidth
            if (r1 != r3) goto La
            int r3 = r0.videoHeight
            if (r2 == r3) goto L9
            goto La
        L9:
            return
        La:
            r0.videoWidth = r1
            r0.videoHeight = r2
            r0.videoPixelAspectRatio = r4
            android.os.Handler r0 = r0.eventHandler
            java.lang.Float r3 = java.lang.Float.valueOf(r4)
            r4 = 13
            android.os.Message r0 = r0.obtainMessage(r4, r1, r2, r3)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext.Listener
    public void onVolumeNormalizationChanged() {
            r7 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r7.playerContext
            boolean r0 = r0.isVolumeNormalizationEnabled()
            com.google.android.exoplayer2.Renderer[] r1 = r7.renderers
            int r2 = r1.length
            r3 = 0
        La:
            if (r3 >= r2) goto L44
            r4 = r1[r3]
            boolean r5 = r4 instanceof com.apple.android.music.playback.renderer.SVAudioRendererV2
            if (r5 == 0) goto L41
            com.google.android.exoplayer2.ExoPlayer r5 = r7.player
            com.google.android.exoplayer2.PlayerMessage r5 = r5.createMessage(r4)
            r6 = 10001(0x2711, float:1.4014E-41)
            com.google.android.exoplayer2.PlayerMessage r5 = r5.setType(r6)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
            com.google.android.exoplayer2.PlayerMessage r5 = r5.setPayload(r6)
            r5.send()
            com.google.android.exoplayer2.ExoPlayer r5 = r7.player
            com.google.android.exoplayer2.PlayerMessage r4 = r5.createMessage(r4)
            r5 = 2
            com.google.android.exoplayer2.PlayerMessage r4 = r4.setType(r5)
            r5 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            com.google.android.exoplayer2.PlayerMessage r4 = r4.setPayload(r5)
            r4.send()
        L41:
            int r3 = r3 + 1
            goto La
        L44:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void pause() {
            r5 = this;
            boolean r0 = r5.playWhenReady
            if (r0 == 0) goto L28
            int r0 = r5.playbackWindowCount
            if (r0 <= 0) goto L28
            com.google.android.exoplayer2.AudioFadeControl r0 = r5.fadeControl
            r0.isCrossFadeInProgress()
            r0 = 0
            r5.playWhenQueuePrepared = r0
            com.google.android.exoplayer2.ExoPlayer r1 = r5.player
            r1.setPlayWhenReady(r0)
            boolean r0 = r5.canSeek()
            if (r0 == 0) goto L28
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r5.playerContext
            long r1 = r5.playbackQueueId
            com.google.android.exoplayer2.ExoPlayer r5 = r5.player
            long r3 = r5.getCurrentPosition()
            com.apple.android.music.playback.player.PlayerPersistenceHelper.saveState(r0, r1, r3)
        L28:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void play() {
            r3 = this;
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r3.getCurrentItem()
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r1 = r3.leaseManager
            com.apple.android.music.playback.model.PlaybackInitiationMode r2 = com.apple.android.music.playback.model.PlaybackInitiationMode.USER_TAP_PLAY
            if (r0 == 0) goto Lf
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.getItem()
            goto L10
        Lf:
            r0 = 0
        L10:
            r1.setPlaybackInitiationMode(r2, r0)
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r3.playbackQueueManager
            int r0 = r0.getItemCount()
            int r1 = r3.playbackWindowCount
            r2 = 1
            if (r1 <= 0) goto L39
            boolean r0 = r3.playWhenReady
            if (r0 != 0) goto L27
            com.google.android.exoplayer2.ExoPlayer r0 = r3.player
            r0.setPlayWhenReady(r2)
        L27:
            boolean r0 = r3.isLiveStream()
            if (r0 == 0) goto L40
            boolean r0 = r3.isCurrentPositionBehindDefaultPosition()
            if (r0 == 0) goto L40
            com.google.android.exoplayer2.ExoPlayer r3 = r3.player
            r3.seekToDefaultPosition()
            return
        L39:
            if (r0 <= 0) goto L40
            r3.playWhenQueuePrepared = r2
            r3.preparePlayer()
        L40:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void populatePlayActivityEventForIndex(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r1, int r2) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.populatePlayActivityEventForIndex(r1, r2)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void populatePlayActivityEventForQueueId(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r1, long r2) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            int r2 = r0.indexOfId(r2)
            r0.populatePlayActivityEventForIndex(r1, r2)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2) {
            r1 = this;
            r0 = 0
            r1.prepare(r2, r0)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r6, int r7, boolean r8, int r9) {
            r5 = this;
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
            java.lang.Object[] r0 = new java.lang.Object[]{r6, r0}
            java.lang.String r1 = "prepare: queueProvider = %s, playWhenReady = %b"
            java.lang.String.format(r1, r0)
            r0 = -1
            r1 = -1
            if (r9 != r0) goto L14
            r3 = r1
            goto L15
        L14:
            long r3 = (long) r9
        L15:
            r5.pendingSeekPosition = r3
            r5.savedPlaybackPosition = r1
            r5.playWhenQueuePrepared = r8
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r8 = r5.leaseManager
            com.apple.android.music.playback.model.PlaybackInitiationMode r9 = com.apple.android.music.playback.model.PlaybackInitiationMode.USER_TAP_ITEM
            r8.setPlaybackInitiationMode(r9)
            r8 = 7
            if (r7 != r8) goto L2b
            long r8 = r5.getCurrentPosition()
            r5.preCreateStationPosition = r8
        L2b:
            com.apple.android.music.playback.queue.PlaybackQueueManager r5 = r5.playbackQueueManager
            r5.addItems(r6, r7)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3, boolean r4) {
            r2 = this;
            r0 = 1
            r1 = -1
            r2.prepare(r3, r0, r4, r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void release() {
            r6 = this;
            long r0 = r6.getCurrentPosition()
            r6.currentItemEndPosition = r0
            long r0 = r6.playbackQueueId
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1d
            boolean r0 = r6.canSeek()
            if (r0 == 0) goto L1d
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r6.playerContext
            long r1 = r6.playbackQueueId
            long r3 = r6.currentItemEndPosition
            com.apple.android.music.playback.player.PlayerPersistenceHelper.saveState(r0, r1, r3)
        L1d:
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r6.currentQueueItem
            r6.notifyItemEnded(r0)
            java.util.HashMap<java.lang.Long, android.os.Bundle> r0 = r6.queueIdToAssetInfo
            r0.clear()
            com.google.android.exoplayer2.ExoPlayer r0 = r6.player
            r0.stop()
            com.google.android.exoplayer2.ExoPlayer r0 = r6.player
            r0.release()
            com.apple.android.music.playback.player.cache.MediaAssetDownloadManager r0 = r6.downloadManager
            r0.release()
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r6.playbackQueueManager
            r0.release()
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r0 = r6.leaseManager
            r0.release()
            android.os.Handler r0 = r6.eventHandler
            r1 = 0
            r0.removeCallbacksAndMessages(r1)
            ua.c r0 = p419ua.c.f76507d
            monitor-enter(r0)
            int r2 = r0.f76510c     // Catch: java.lang.Throwable -> L52
            if (r2 <= 0) goto L54
            int r2 = r2 + (-1)
            r0.f76510c = r2     // Catch: java.lang.Throwable -> L52
            goto L54
        L52:
            r6 = move-exception
            goto L9d
        L54:
            int r2 = r0.f76510c     // Catch: java.lang.Throwable -> L52
            if (r2 != 0) goto L91
            java.util.ArrayList<ua.a> r2 = r0.f76509b     // Catch: java.lang.Throwable -> L52
            if (r2 == 0) goto L91
            r2.size()     // Catch: java.lang.Throwable -> L52
            r2 = 0
            r3 = r2
        L61:
            java.util.ArrayList<ua.a> r4 = r0.f76509b     // Catch: java.lang.Throwable -> L52
            int r4 = r4.size()     // Catch: java.lang.Throwable -> L52
            if (r3 >= r4) goto L8f
            java.util.ArrayList<ua.a> r4 = r0.f76509b     // Catch: java.lang.Throwable -> L52
            java.lang.Object r4 = r4.get(r3)     // Catch: java.lang.Throwable -> L52
            ua.a r4 = (p419ua.a) r4     // Catch: java.lang.Throwable -> L52
            if (r4 == 0) goto L8c
            r4.a()     // Catch: java.lang.Throwable -> L52
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L52
            r4.a()     // Catch: java.lang.Throwable -> L84
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r5 = r4.f76504a     // Catch: java.lang.Throwable -> L84
            if (r5 == 0) goto L86
            r5.destroy()     // Catch: java.lang.Throwable -> L84
            r4.f76504a = r1     // Catch: java.lang.Throwable -> L84
            goto L86
        L84:
            r6 = move-exception
            goto L8a
        L86:
            r4.f76505b = r2     // Catch: java.lang.Throwable -> L84
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L52
            goto L8c
        L8a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L84
            throw r6     // Catch: java.lang.Throwable -> L52
        L8c:
            int r3 = r3 + 1
            goto L61
        L8f:
            r0.f76509b = r1     // Catch: java.lang.Throwable -> L52
        L91:
            monitor-exit(r0)
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            r0.release()
            com.google.android.exoplayer2.drm.appledrm.DrmManager r6 = r6.drmManager
            r6.release()
            return
        L9d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L52
            throw r6
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void removeListener(com.apple.android.music.playback.player.MediaPlayer.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.player.MediaPlayer$Listener> r0 = r0.listeners
            r0.remove(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void removeProvider(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.removeProvider(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void removeQueueItemWithId(long r1) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.removeItemWithId(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void restoreState(boolean r3) {
            r2 = this;
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r3 = r2.leaseManager
            com.apple.android.music.playback.model.PlaybackInitiationMode r0 = com.apple.android.music.playback.model.PlaybackInitiationMode.PLAYER_RESTORATION
            r3.setPlaybackInitiationMode(r0)
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r2.playbackQueueManager
            r3.restoreState()
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r2.playbackQueueManager
            int r3 = r3.getCurrentIndex()
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            long r0 = r0.getIdAtIndex(r3)
            com.apple.android.music.playback.player.MediaPlayerContext r3 = r2.playerContext
            long r0 = com.apple.android.music.playback.player.PlayerPersistenceHelper.loadState(r3, r0)
            r2.savedPlaybackPosition = r0
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean retry() {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            r0.getCurrentIndex()
            int r0 = r2.playbackRetryCount
            r1 = 2
            if (r0 >= r1) goto L17
            r1 = 0
            r2.lastExceptionInfo = r1
            r1 = 1
            int r0 = r0 + r1
            r2.playbackRetryCount = r0
            com.google.android.exoplayer2.ExoPlayer r2 = r2.player
            r2.retry()
            return r1
        L17:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void seekToPosition(long r6) {
            r5 = this;
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "seekToPosition: %d"
            java.lang.String.format(r1, r0)
            boolean r0 = r5.canSeek()     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            if (r0 == 0) goto L4c
            com.google.android.exoplayer2.ExoPlayer r0 = r5.player     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            long r0 = r0.getDuration()     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            long r6 = java.lang.Math.min(r6, r0)     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            r0 = 0
            long r6 = java.lang.Math.max(r0, r6)     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            com.google.android.exoplayer2.ExoPlayer r0 = r5.player     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            long r0 = r0.getCurrentPosition()     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            r5.pendingSeekStartPosition = r0     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            r5.pendingSeekEndPosition = r6     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            android.os.Handler r2 = r5.eventHandler     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            long r3 = r5.pendingSeekEndPosition     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            java.lang.Long r1 = java.lang.Long.valueOf(r3)     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            android.util.Pair r0 = android.util.Pair.create(r0, r1)     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            r1 = 14
            android.os.Message r0 = r2.obtainMessage(r1, r0)     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            r0.sendToTarget()     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            com.google.android.exoplayer2.ExoPlayer r5 = r5.player     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            r5.seekTo(r6)     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            return
        L4c:
            int r0 = r5.playbackWindowCount     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            if (r0 != 0) goto L57
            r5.pendingSeekPosition = r6     // Catch: com.google.android.exoplayer2.IllegalSeekPositionException -> L53
            return
        L53:
            r5 = move-exception
            r5.toString()
        L57:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setContinuousPlaybackState(boolean r3) {
            r2 = this;
            if (r3 != 0) goto L9
            android.os.Handler r0 = r2.eventHandler
            r1 = 18
            r0.removeMessages(r1)
        L9:
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r2.playbackQueueManager
            r2.setContinuousPlaybackState(r3)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setCrossFadeDuration(int r10) {
            r9 = this;
            com.google.android.exoplayer2.AudioFadeControl r0 = r9.fadeControl
            r0.setCrossFadeDuration(r10)
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r1 = new com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r0 = r9.fadeInTransition
            com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r2 = r0.getEffectType()
            r0 = 1000000(0xf4240, float:1.401298E-39)
            int r10 = r10 * r0
            long r3 = (long) r10
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r10 = r9.fadeInTransition
            double r5 = r10.getCoefficient()
            r1.<init>(r2, r3, r5)
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r10 = new com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r0 = r9.fadeOutTransition
            com.google.android.exoplayer2.AudioFadeControl$FadeEffectType r0 = r0.getEffectType()
            com.google.android.exoplayer2.AudioFadeControl$AudioFadeTransition r2 = r9.fadeOutTransition
            double r7 = r2.getCoefficient()
            r5 = r3
            r3 = r10
            r4 = r0
            r3.<init>(r4, r5, r7)
            com.google.android.exoplayer2.AudioFadeControl r10 = r9.fadeControl
            com.google.android.exoplayer2.AudioFadeControl$FadeType r0 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_IN
            r10.setFadeAudioEffect(r0, r1)
            com.google.android.exoplayer2.AudioFadeControl r9 = r9.fadeControl
            com.google.android.exoplayer2.AudioFadeControl$FadeType r10 = com.google.android.exoplayer2.AudioFadeControl.FadeType.FADE_OUT
            r9.setFadeAudioEffect(r10, r3)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setCrossFadeState(int r1) {
            r0 = this;
            com.google.android.exoplayer2.AudioFadeControl r0 = r0.fadeControl
            r0.setCrossFadeState(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setHttpConnectTimeout(int r1) {
            r0 = this;
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r0 = r0.dataSourceFactory
            r0.setConnectTimeout(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setHttpReadTimeout(int r1) {
            r0 = this;
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r0 = r0.dataSourceFactory
            r0.setReadTimeout(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setItemPositionProvider(com.apple.android.music.playback.player.PlayerMediaItemPositionProvider r1) {
            r0 = this;
            r0.itemPositionProvider = r1
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setMediaAssetCacheUpdateWhenReady() {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            r0 = 29
            android.os.Message r1 = r1.obtainMessage(r0)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setPauseReason(int r1) {
            r0 = this;
            r0.pauseReason = r1
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setPlaybackIndex(int r7) {
            r6 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "setPlaybackIndex: %d"
            java.lang.String.format(r1, r0)
            int r0 = r6.playbackWindowIndex
            r1 = -1
            if (r0 == r1) goto L18
            int r0 = r6.playbackState
            r2 = 1
            if (r0 == r2) goto L18
            goto L19
        L18:
            r2 = 0
        L19:
            if (r2 == 0) goto L1e
            int r0 = r6.playbackWindowIndex
            goto L24
        L1e:
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r6.playbackQueueManager
            int r0 = r0.getCurrentIndex()
        L24:
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r6.playbackQueueManager
            int r3 = r3.clampItemIndex(r7)
            com.apple.android.music.playback.queue.PlaybackQueueManager r4 = r6.playbackQueueManager
            boolean r4 = r4.isItemAtIndexPlayable(r3)
            if (r4 != 0) goto L44
            int r7 = r7 + r0
            if (r7 <= 0) goto L3c
            com.apple.android.music.playback.queue.PlaybackQueueManager r7 = r6.playbackQueueManager
            int r3 = r7.nextItemIndexForIndex(r3)
            goto L44
        L3c:
            if (r7 >= 0) goto L44
            com.apple.android.music.playback.queue.PlaybackQueueManager r7 = r6.playbackQueueManager
            int r3 = r7.previousItemIndexForIndex(r3)
        L44:
            if (r3 == r0) goto L92
            if (r3 != r1) goto L49
            goto L92
        L49:
            r4 = -1
            if (r2 == 0) goto L59
            long r0 = r6.getCurrentPosition()
            r6.currentItemEndPosition = r0
            com.google.android.exoplayer2.ExoPlayer r7 = r6.player
            r7.seekToDefaultPosition(r3)
            goto L90
        L59:
            com.apple.android.music.playback.queue.PlaybackQueueManager r7 = r6.playbackQueueManager
            r7.setCurrentIndex(r3)
            com.apple.android.music.playback.queue.PlaybackQueueManager r7 = r6.playbackQueueManager
            long r1 = r7.getIdAtIndex(r3)
            r6.playbackQueueId = r1
            com.apple.android.music.playback.queue.PlaybackQueueManager r7 = r6.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r7 = r7.getItemAtIndex(r3)
            r6.currentQueueItem = r7
            android.os.Handler r7 = r6.eventHandler
            r1 = 4
            android.os.Message r7 = r7.obtainMessage(r1, r0, r3)
            r7.sendToTarget()
            android.os.Handler r7 = r6.eventHandler
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r6.playbackQueueManager
            java.util.List r0 = r0.getUpcomingItems()
            r1 = 6
            android.os.Message r7 = r7.obtainMessage(r1, r0)
            r7.sendToTarget()
            long r0 = r6.savedPlaybackPosition
            int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r7 == 0) goto L90
            r6.savedPlaybackPosition = r4
        L90:
            r6.pendingSeekPosition = r4
        L92:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public boolean setPlaybackIndexFromQueueId(long r2) {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r1.playbackQueueManager
            int r2 = r0.indexOfId(r2)
            r3 = -1
            if (r2 == r3) goto Le
            r1.setPlaybackIndex(r2)
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setQueueUpcomingItemsMaxCount(int r1) {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager
            r0.setUpcomingItemsMaxCount(r1)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setRadioLikeState(int r3) {
            r2 = this;
            int r0 = r2.playbackWindowIndex
            r1 = -1
            if (r0 == r1) goto L8
            int r0 = r2.playbackWindowIndex
            goto Le
        L8:
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            int r0 = r0.getCurrentIndex()
        Le:
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r2.playbackQueueManager
            r2.setRadioLikeStateForIndex(r0, r3)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setRepeatMode(int r3) {
            r2 = this;
            com.google.android.exoplayer2.AudioFadeControl r0 = r2.fadeControl
            boolean r0 = r0.isCrossFadeInProgress()
            boolean r1 = r2.canSetRepeatMode()
            if (r1 == 0) goto L1c
            if (r0 != 0) goto L1c
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            r0.setRepeatMode(r3)
            com.google.android.exoplayer2.ExoPlayer r2 = r2.player
            int r3 = convertRepeatMode(r3)
            r2.setRepeatMode(r3)
        L1c:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setShuffleMode(int r3) {
            r2 = this;
            com.google.android.exoplayer2.AudioFadeControl r0 = r2.fadeControl
            boolean r0 = r0.isCrossFadeInProgress()
            boolean r1 = r2.canSetShuffleMode()
            if (r1 == 0) goto L1d
            if (r0 != 0) goto L1d
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r2.playbackQueueManager
            r0.setShuffleMode(r3)
            com.google.android.exoplayer2.ExoPlayer r2 = r2.player
            r0 = 1
            if (r3 != r0) goto L19
            goto L1a
        L19:
            r0 = 0
        L1a:
            r2.setShuffleModeEnabled(r0)
        L1d:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setTimedTextOutputHandler(com.apple.android.music.playback.player.TimedTextOutput r3, android.os.Handler r4) {
            r2 = this;
            android.os.Handler r0 = r2.timedTextOutputHandler
            if (r0 == 0) goto L9
            r1 = 17
            r0.removeMessages(r1)
        L9:
            r2.timedTextOutput = r3
            if (r3 != 0) goto L11
            r3 = 0
            r2.timedTextOutputHandler = r3
            return
        L11:
            if (r4 != 0) goto L31
            android.os.Looper r3 = android.os.Looper.myLooper()
            if (r3 != 0) goto L25
            android.os.Handler r3 = new android.os.Handler
            android.os.Handler r4 = r2.eventHandler
            android.os.Looper r4 = r4.getLooper()
            r3.<init>(r4, r2)
            goto L2e
        L25:
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r4 = android.os.Looper.myLooper()
            r3.<init>(r4, r2)
        L2e:
            r2.timedTextOutputHandler = r3
            return
        L31:
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r4 = r4.getLooper()
            r3.<init>(r4, r2)
            r2.timedTextOutputHandler = r3
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setTimedTextTrackSelection(com.apple.android.music.playback.model.MediaPlayerTrackInfo r7) {
            r6 = this;
            com.apple.android.music.playback.player.PlayerTrackSelector r0 = r6.trackSelector
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo r0 = r0.getCurrentMappedTrackInfo()
            if (r0 != 0) goto L9
            return
        L9:
            r1 = 0
            r2 = r1
        Lb:
            com.google.android.exoplayer2.ExoPlayer r3 = r6.player
            int r3 = r3.getRendererCount()
            r4 = -1
            if (r2 >= r3) goto L21
            com.google.android.exoplayer2.ExoPlayer r3 = r6.player
            int r3 = r3.getRendererType(r2)
            r5 = 3
            if (r5 != r3) goto L1e
            goto L22
        L1e:
            int r2 = r2 + 1
            goto Lb
        L21:
            r2 = r4
        L22:
            if (r7 != 0) goto L3c
            com.apple.android.music.playback.player.PlayerTrackSelector r7 = r6.trackSelector
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r7 = r7.getParameters()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r7 = r7.buildUpon()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r7.clearSelectionOverrides(r2)
            r1 = 1
            r0.setRendererDisabled(r2, r1)
            com.apple.android.music.playback.player.PlayerTrackSelector r6 = r6.trackSelector
            r6.setParameters(r7)
            return
        L3c:
            r7.getType()
            int r7 = r7.getId()
            if (r2 != r4) goto L46
            return
        L46:
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.getTrackGroups(r2)
            int r7 = r6.getSelectedTrackGroupIndex(r0, r7)
            if (r7 < 0) goto L73
            com.apple.android.music.playback.player.PlayerTrackSelector r3 = r6.trackSelector
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r3 = r3.getParameters()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r3 = r3.buildUpon()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r4 = r3.clearSelectionOverrides(r2)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r4 = r4.setRendererDisabled(r2, r1)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride r5 = new com.google.android.exoplayer2.trackselection.DefaultTrackSelector$SelectionOverride
            int[] r1 = new int[]{r1}
            r5.<init>(r7, r1)
            r4.setSelectionOverride(r2, r0, r5)
            com.apple.android.music.playback.player.PlayerTrackSelector r6 = r6.trackSelector
            r6.setParameters(r3)
        L73:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setVideoOutputSurface(android.view.Surface r8) {
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.exoplayer2.Renderer[] r1 = r7.renderers
            int r2 = r1.length
            r3 = 0
        L9:
            if (r3 >= r2) goto L2d
            r4 = r1[r3]
            int r5 = r4.getTrackType()
            r6 = 2
            if (r5 != r6) goto L2a
            com.google.android.exoplayer2.ExoPlayer r5 = r7.player
            com.google.android.exoplayer2.PlayerMessage r4 = r5.createMessage(r4)
            r5 = 1
            com.google.android.exoplayer2.PlayerMessage r4 = r4.setType(r5)
            com.google.android.exoplayer2.PlayerMessage r4 = r4.setPayload(r8)
            com.google.android.exoplayer2.PlayerMessage r4 = r4.send()
            r0.add(r4)
        L2a:
            int r3 = r3 + 1
            goto L9
        L2d:
            android.view.Surface r1 = r7.videoOutputSurface
            if (r1 == 0) goto L4e
            if (r1 == r8) goto L4e
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.InterruptedException -> L47
        L37:
            boolean r1 = r0.hasNext()     // Catch: java.lang.InterruptedException -> L47
            if (r1 == 0) goto L4e
            java.lang.Object r1 = r0.next()     // Catch: java.lang.InterruptedException -> L47
            com.google.android.exoplayer2.PlayerMessage r1 = (com.google.android.exoplayer2.PlayerMessage) r1     // Catch: java.lang.InterruptedException -> L47
            r1.blockUntilDelivered()     // Catch: java.lang.InterruptedException -> L47
            goto L37
        L47:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L4e:
            r7.videoOutputSurface = r8
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setVocalAttenuationLevel(float r4) {
            r3 = this;
            com.apple.android.music.playback.player.VocalAttenuationStateProvider$Companion r0 = com.apple.android.music.playback.player.VocalAttenuationStateProvider.Companion
            boolean r1 = r0.isDeviceSupported()
            if (r1 != 0) goto L9
            return
        L9:
            java.lang.String r1 = r3.getAudioMimeType()
            if (r1 == 0) goto L4a
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L16
            goto L4a
        L16:
            boolean r0 = r0.isCodecInputSupported(r1)
            if (r0 != 0) goto L1d
            return
        L1d:
            r0 = 0
        L1e:
            com.google.android.exoplayer2.Renderer[] r1 = r3.renderers
            int r2 = r1.length
            if (r0 >= r2) goto L4a
            r1 = r1[r0]
            boolean r2 = r1 instanceof com.apple.android.music.playback.renderer.SVAudioRendererV2
            if (r2 == 0) goto L47
            r1.getClass()
            com.google.android.exoplayer2.Renderer[] r1 = r3.renderers
            r1 = r1[r0]
            r1.getTrackType()
            com.google.android.exoplayer2.Renderer[] r1 = r3.renderers
            r1 = r1[r0]
            r1.getState()
            com.google.android.exoplayer2.Renderer[] r1 = r3.renderers
            r1 = r1[r0]
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r1 = (com.apple.android.music.playback.renderer.SVAudioRendererV2) r1
            com.apple.android.music.playback.processors.VocalsAudioProcessor r1 = r1.getVocalsAudioProcessor()
            r1.setLevel(r4)
        L47:
            int r0 = r0 + 1
            goto L1e
        L4a:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setVocalAttenuationMode(int r4) {
            r3 = this;
            com.apple.android.music.playback.player.VocalAttenuationStateProvider$Companion r0 = com.apple.android.music.playback.player.VocalAttenuationStateProvider.Companion
            boolean r1 = r0.isDeviceSupported()
            if (r1 != 0) goto L9
            return
        L9:
            java.lang.String r1 = r3.getAudioMimeType()
            if (r1 == 0) goto L62
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L16
            goto L62
        L16:
            boolean r0 = r0.isCodecInputSupported(r1)
            if (r0 != 0) goto L1d
            return
        L1d:
            r0 = 0
        L1e:
            com.google.android.exoplayer2.Renderer[] r1 = r3.renderers
            int r2 = r1.length
            if (r0 >= r2) goto L4a
            r1 = r1[r0]
            boolean r2 = r1 instanceof com.apple.android.music.playback.renderer.SVAudioRendererV2
            if (r2 == 0) goto L47
            r1.getClass()
            com.google.android.exoplayer2.Renderer[] r1 = r3.renderers
            r1 = r1[r0]
            r1.getTrackType()
            com.google.android.exoplayer2.Renderer[] r1 = r3.renderers
            r1 = r1[r0]
            r1.getState()
            com.google.android.exoplayer2.Renderer[] r1 = r3.renderers
            r1 = r1[r0]
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r1 = (com.apple.android.music.playback.renderer.SVAudioRendererV2) r1
            com.apple.android.music.playback.processors.VocalsAudioProcessor r1 = r1.getVocalsAudioProcessor()
            r1.setMode(r4)
        L47:
            int r0 = r0 + 1
            goto L1e
        L4a:
            int r0 = r3.vocalAttenuationMode
            if (r0 == r4) goto L5d
            android.os.Handler r0 = r3.eventHandler
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r2 = 32
            android.os.Message r0 = r0.obtainMessage(r2, r1)
            r0.sendToTarget()
        L5d:
            r3.vocalAttenuationMode = r4
            r3.updateVocalAttenuationStateProvider()
        L62:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void setVolume(float r7) {
            r6 = this;
            com.google.android.exoplayer2.AudioFadeControl r0 = r6.fadeControl
            boolean r0 = r0.isCrossFadeInProgress()
            if (r0 == 0) goto L9
            goto L33
        L9:
            r6.audioVolume = r7
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            com.google.android.exoplayer2.Renderer[] r0 = r6.renderers
            int r1 = r0.length
            r2 = 0
        L13:
            if (r2 >= r1) goto L33
            r3 = r0[r2]
            int r4 = r3.getTrackType()
            r5 = 1
            if (r4 != r5) goto L30
            com.google.android.exoplayer2.ExoPlayer r4 = r6.player
            com.google.android.exoplayer2.PlayerMessage r3 = r4.createMessage(r3)
            r4 = 2
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setType(r4)
            com.google.android.exoplayer2.PlayerMessage r3 = r3.setPayload(r7)
            r3.send()
        L30:
            int r2 = r2 + 1
            goto L13
        L33:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer
    public void stop() {
            r5 = this;
            java.util.HashMap<java.lang.Long, android.os.Bundle> r0 = r5.queueIdToAssetInfo
            r0.clear()
            r0 = -1
            r5.pendingSeekPosition = r0
            r0 = 0
            r5.playWhenQueuePrepared = r0
            com.google.android.exoplayer2.ExoPlayer r1 = r5.player
            r1.setPlayWhenReady(r0)
            long r0 = r5.getCurrentPosition()
            r5.currentItemEndPosition = r0
            boolean r0 = r5.canSeek()
            com.apple.android.music.playback.model.PlayerQueueItem r1 = r5.currentQueueItem
            r5.notifyItemEnded(r1)
            com.google.android.exoplayer2.ExoPlayer r1 = r5.player
            r1.stop()
            if (r0 == 0) goto L34
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r5.playerContext
            long r1 = r5.playbackQueueId
            long r3 = r5.currentItemEndPosition
            com.apple.android.music.playback.player.PlayerPersistenceHelper.saveState(r0, r1, r3)
            long r0 = r5.currentItemEndPosition
            r5.savedPlaybackPosition = r0
        L34:
            return
    }
}
