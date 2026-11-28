.class final Lcom/apple/android/music/playback/player/ExoMediaPlayer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/MediaPlayer;
.implements Lcom/google/android/exoplayer2/Player$EventListener;
.implements Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;
.implements Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;
.implements Lcom/google/android/exoplayer2/video/VideoRendererEventListener;
.implements Lcom/apple/android/music/playback/player/metadata/MetadataHandler$Listener;
.implements Lcom/apple/android/music/playback/player/text/TextHandler$Listener;
.implements Landroid/os/Handler$Callback;
.implements Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;
.implements Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;
.implements Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;
.implements Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;
.implements Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/ExoMediaPlayer$PlaybackEventListenerImpl;,
        Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;,
        Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;,
        Lcom/apple/android/music/playback/player/ExoMediaPlayer$ListenerDelegateImpl;
    }
.end annotation


# static fields
.field private static final MESSAGE_NOTIFY_AUDIO_VARIANT_CHANGED:I = 0x1b

.field private static final MESSAGE_NOTIFY_AVAILABLE_TRACKS_CHANGED:I = 0x10

.field private static final MESSAGE_NOTIFY_BUFFERING_STATE_CHANGED:I = 0x5

.field private static final MESSAGE_NOTIFY_CURRENT_METADATA_UPDATED:I = 0xc

.field private static final MESSAGE_NOTIFY_DEVICE_WITH_LOWER_SAMPLE_RATE:I = 0x1c

.field private static final MESSAGE_NOTIFY_ITEM_ENDED:I = 0xa

.field private static final MESSAGE_NOTIFY_MEDIA_ASSET_CACHE_SCAN_COMPLETED:I = 0x1f

.field private static final MESSAGE_NOTIFY_MEDIA_ASSET_CACHE_UPDATED:I = 0x1e

.field private static final MESSAGE_NOTIFY_MEDIA_ASSET_CACHE_UPDATED_READY:I = 0x1d

.field private static final MESSAGE_NOTIFY_MODE_CHANGED:I = 0x1a

.field private static final MESSAGE_NOTIFY_PLAYBACK_INDEX_CHANGED:I = 0x4

.field private static final MESSAGE_NOTIFY_PLAYBACK_METADATA_CHANGED:I = 0xb

.field private static final MESSAGE_NOTIFY_PLAYBACK_STATE_CHANGED:I = 0x1

.field private static final MESSAGE_NOTIFY_PLAYBACK_STATE_UPDATED:I = 0x2

.field private static final MESSAGE_NOTIFY_PLAYER_ERROR:I = 0x3

.field private static final MESSAGE_NOTIFY_QUEUE_CHANGED:I = 0x6

.field private static final MESSAGE_NOTIFY_QUEUE_ITEMS_ADDED:I = 0x7

.field private static final MESSAGE_NOTIFY_READY_TO_ADD_CONTINUOUS_PROVIDER:I = 0x12

.field private static final MESSAGE_NOTIFY_REPEAT_MODE_CHANGED:I = 0x8

.field private static final MESSAGE_NOTIFY_SEEK_BEGIN:I = 0xe

.field private static final MESSAGE_NOTIFY_SEEK_END:I = 0xf

.field private static final MESSAGE_NOTIFY_SHUFFLE_MODE_CHANGED:I = 0x9

.field private static final MESSAGE_NOTIFY_TIMED_TEXT_OUTPUT:I = 0x11

.field private static final MESSAGE_NOTIFY_VIDEO_SIZE_CHANGED:I = 0xd

.field private static final MESSAGE_NOTIFY_VOCAL_ATTENUATION_MODE_CHANGED:I = 0x20

.field private static final MESSAGE_REPORT_DOWNLOAD_EVENT:I = 0x17

.field private static final MESSAGE_REPORT_DRM_ERROR:I = 0x14

.field private static final MESSAGE_REPORT_PLAYBACK_EVENT:I = 0x16

.field private static final MESSAGE_REPORT_RENDERER_ERROR:I = 0x15

.field private static final MESSAGE_RESET_QUEUE:I = 0x13

.field private static final PLAYBACK_RATE_STOPPED:F = 0.0f

.field private static final TAG:Ljava/lang/String; = "MediaPlayer"


# instance fields
.field private final assetRequestManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

.field private final audioRendererCount:I

.field private audioVolume:F

.field private final availableTracks:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;"
        }
    .end annotation
.end field

.field private final bandwidthMonitor:Lcom/google/android/exoplayer2/upstream/BandwidthMeter;

.field private currentItemEndPosition:J

.field private currentItemHasPlayed:Z

.field private volatile currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

.field private currentTrackFormat:Lcom/google/android/exoplayer2/Format;

.field private volatile currentWindowDynamic:Z

.field private volatile currentWindowSeekable:Z

.field private final dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

.field private final downloadManager:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;

.field private final drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

.field private final eventHandler:Landroid/os/Handler;

.field private final fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

.field private final fadeInTransition:Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

.field private final fadeOutTransition:Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

.field private itemPositionProvider:Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;

.field private lastExceptionInfo:Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;

.field private final leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

.field private final listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/player/MediaPlayer$Listener;",
            ">;"
        }
    .end annotation
.end field

.field private mediaAssetCacheScanCompleted:Z

.field private mediaAssetCacheUpdateWhenReady:Z

.field private mediaSource:Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;

.field private final metadataHandler:Lcom/apple/android/music/playback/player/metadata/MetadataHandler;

.field private onPlayerErrorPosition:J

.field private pauseReason:I

.field private final pendingMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

.field private pendingSeekEndPosition:J

.field private pendingSeekPosition:J

.field private pendingSeekStartPosition:J

.field private playWhenQueuePrepared:Z

.field private volatile playWhenReady:Z

.field private final playbackEventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field private volatile playbackQueueId:J

.field private final playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

.field private playbackRetryCount:I

.field private volatile playbackState:I

.field private volatile playbackWindowCount:I

.field private volatile playbackWindowIndex:I

.field private final player:Lcom/google/android/exoplayer2/ExoPlayer;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private preCreateStationPosition:J

.field private queueIdToAssetInfo:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Long;",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation
.end field

.field private final renderers:[Lcom/google/android/exoplayer2/Renderer;

.field private savedPlaybackPosition:J

.field private final scanMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

.field private final skipInProgressListeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/player/MediaPlayer$SkipInProgressListener;",
            ">;"
        }
    .end annotation
.end field

.field private final textHandler:Lcom/apple/android/music/playback/player/text/TextHandler;

.field private timedTextOutput:Lcom/apple/android/music/playback/player/TimedTextOutput;

.field private timedTextOutputHandler:Landroid/os/Handler;

.field private final trackSelector:Lcom/apple/android/music/playback/player/PlayerTrackSelector;

.field private videoHeight:I

.field private videoOutputSurface:Landroid/view/Surface;

.field private videoPixelAspectRatio:F

.field private final videoRendererCount:I

.field private videoWidth:I

.field private vocalAttenuationMode:I

.field private vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Landroid/os/Handler;)V
    .locals 22

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    const-wide/16 v9, -0x1

    .line 9
    .line 10
    iput-wide v9, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->preCreateStationPosition:J

    .line 11
    .line 12
    const/4 v11, 0x0

    .line 13
    iput-object v11, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentTrackFormat:Lcom/google/android/exoplayer2/Format;

    .line 14
    .line 15
    iput-object v8, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 16
    .line 17
    invoke-interface {v8, v2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->addListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 26
    .line 27
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->skipInProgressListeners:Ljava/util/Set;

    .line 33
    .line 34
    new-instance v3, Lcom/apple/android/music/playback/player/metadata/MetadataHandler;

    .line 35
    .line 36
    invoke-direct {v3}, Lcom/apple/android/music/playback/player/metadata/MetadataHandler;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v3, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->metadataHandler:Lcom/apple/android/music/playback/player/metadata/MetadataHandler;

    .line 40
    .line 41
    new-instance v4, Lcom/apple/android/music/playback/player/text/TextHandler;

    .line 42
    .line 43
    invoke-direct {v4}, Lcom/apple/android/music/playback/player/text/TextHandler;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v4, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->textHandler:Lcom/apple/android/music/playback/player/text/TextHandler;

    .line 47
    .line 48
    invoke-virtual {v4, v2}, Lcom/apple/android/music/playback/player/text/TextHandler;->addListener(Lcom/apple/android/music/playback/player/text/TextHandler$Listener;)V

    .line 49
    .line 50
    .line 51
    new-instance v12, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;

    .line 52
    .line 53
    invoke-direct {v12, v8}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    .line 54
    .line 55
    .line 56
    iput-object v12, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 57
    .line 58
    invoke-interface {v12, v2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->addListener(Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3, v2}, Lcom/apple/android/music/playback/player/metadata/MetadataHandler;->addListener(Lcom/apple/android/music/playback/player/metadata/MetadataHandler$Listener;)V

    .line 62
    .line 63
    .line 64
    new-instance v1, Landroid/os/Handler;

    .line 65
    .line 66
    invoke-virtual/range {p2 .. p2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-direct {v1, v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 71
    .line 72
    .line 73
    iput-object v1, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 74
    .line 75
    new-instance v13, Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 76
    .line 77
    new-instance v0, Lcom/apple/android/music/playback/player/ExoMediaPlayer$PlaybackEventListenerImpl;

    .line 78
    .line 79
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer$PlaybackEventListenerImpl;-><init>(Landroid/os/Handler;)V

    .line 80
    .line 81
    .line 82
    invoke-direct {v13, v0, v1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl$Listener;Landroid/os/Handler;)V

    .line 83
    .line 84
    .line 85
    iput-object v13, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackEventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 86
    .line 87
    new-instance v14, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 88
    .line 89
    sget-object v0, Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;->LOGARITHMIC:Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    .line 90
    .line 91
    invoke-direct {v14, v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;-><init>(Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;)V

    .line 92
    .line 93
    .line 94
    iput-object v14, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeInTransition:Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 95
    .line 96
    new-instance v15, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 97
    .line 98
    sget-object v0, Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;->EXPONENTIAL:Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    .line 99
    .line 100
    invoke-direct {v15, v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;-><init>(Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;)V

    .line 101
    .line 102
    .line 103
    iput-object v15, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeOutTransition:Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 104
    .line 105
    sget-object v0, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->INSTANCE:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    .line 106
    .line 107
    invoke-virtual {v0, v8}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->initialize(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    .line 108
    .line 109
    .line 110
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 111
    .line 112
    invoke-virtual {v0, v8, v2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->initialize(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;)V

    .line 113
    .line 114
    .line 115
    new-instance v5, Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 116
    .line 117
    invoke-direct {v5, v8, v12}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;)V

    .line 118
    .line 119
    .line 120
    iput-object v5, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 121
    .line 122
    sget-object v0, Lua/c;->d:Lua/c;

    .line 123
    .line 124
    invoke-virtual {v0}, Lua/c;->b()V

    .line 125
    .line 126
    .line 127
    invoke-interface {v8}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-static {v0}, Lcom/google/android/exoplayer2/audio/AudioCapabilities;->getCapabilities(Landroid/content/Context;)Lcom/google/android/exoplayer2/audio/AudioCapabilities;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    invoke-interface {v8}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-static {v0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->requiresDelayOnAudioTrackReconfiguration(Landroid/content/Context;)Z

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_0

    .line 144
    .line 145
    invoke-interface {v8}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->createSimplifiedListOfRenderers(Landroid/content/Context;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/metadata/MetadataOutput;Lcom/google/android/exoplayer2/text/TextOutput;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/audio/AudioCapabilities;)[Lcom/google/android/exoplayer2/Renderer;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    move-object/from16 v2, p0

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_0
    invoke-interface {v8}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    move-object v7, v6

    .line 161
    move-object v6, v5

    .line 162
    move-object v5, v4

    .line 163
    move-object v4, v3

    .line 164
    move-object/from16 v3, p0

    .line 165
    .line 166
    move-object/from16 v2, p0

    .line 167
    .line 168
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->createRenderers(Landroid/content/Context;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/video/VideoRendererEventListener;Lcom/google/android/exoplayer2/metadata/MetadataOutput;Lcom/google/android/exoplayer2/text/TextOutput;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/audio/AudioCapabilities;)[Lcom/google/android/exoplayer2/Renderer;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    move-object v3, v4

    .line 173
    move-object v6, v7

    .line 174
    :goto_0
    iput-object v0, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 175
    .line 176
    invoke-static {v0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->audioRendererCount([Lcom/google/android/exoplayer2/Renderer;)I

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    iput v4, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->audioRendererCount:I

    .line 181
    .line 182
    invoke-static {v0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoRendererCount([Lcom/google/android/exoplayer2/Renderer;)I

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    iput v4, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoRendererCount:I

    .line 187
    .line 188
    invoke-static {v2, v8, v0, v15, v14}, Lcom/apple/android/music/playback/player/AudioFadeControlFactory;->createFadeControl(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayerContext;[Lcom/google/android/exoplayer2/Renderer;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    iput-object v4, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 193
    .line 194
    new-instance v5, Lcom/apple/android/music/playback/player/PlayerTrackSelector;

    .line 195
    .line 196
    invoke-direct {v5, v8, v4, v0, v6}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/google/android/exoplayer2/AudioFadeControl;[Lcom/google/android/exoplayer2/Renderer;Lcom/google/android/exoplayer2/audio/AudioCapabilities;)V

    .line 197
    .line 198
    .line 199
    iput-object v5, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->trackSelector:Lcom/apple/android/music/playback/player/PlayerTrackSelector;

    .line 200
    .line 201
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    invoke-virtual {v6}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->useDefaultBandwidthMeter()Z

    .line 206
    .line 207
    .line 208
    move-result v6

    .line 209
    if-eqz v6, :cond_1

    .line 210
    .line 211
    invoke-interface {v8}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    invoke-static {v6}, Lcom/google/android/exoplayer2/upstream/DefaultBandwidthMeter;->getSingletonInstance(Landroid/content/Context;)Lcom/google/android/exoplayer2/upstream/DefaultBandwidthMeter;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    :goto_1
    move-object/from16 v21, v6

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_1
    sget-object v6, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->Companion:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Companion;

    .line 223
    .line 224
    invoke-virtual {v6}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Companion;->getSingletonInstance()Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;

    .line 225
    .line 226
    .line 227
    move-result-object v6

    .line 228
    goto :goto_1

    .line 229
    :goto_2
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 230
    .line 231
    .line 232
    move-result-object v17

    .line 233
    new-instance v1, Lcom/apple/android/music/playback/player/PlayerLoadControl;

    .line 234
    .line 235
    invoke-direct {v1, v2, v8}, Lcom/apple/android/music/playback/player/PlayerLoadControl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    .line 236
    .line 237
    .line 238
    move-object/from16 v16, v0

    .line 239
    .line 240
    move-object/from16 v19, v1

    .line 241
    .line 242
    move-object/from16 v20, v4

    .line 243
    .line 244
    move-object/from16 v18, v5

    .line 245
    .line 246
    invoke-static/range {v16 .. v21}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->createPlayer([Lcom/google/android/exoplayer2/Renderer;Landroid/os/Looper;Lcom/google/android/exoplayer2/trackselection/TrackSelector;Lcom/google/android/exoplayer2/LoadControl;Lcom/google/android/exoplayer2/AudioFadeControl;Lcom/google/android/exoplayer2/upstream/BandwidthMeter;)Lcom/google/android/exoplayer2/ExoPlayer;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    move-object/from16 v1, v16

    .line 251
    .line 252
    move-object/from16 v4, v18

    .line 253
    .line 254
    move-object/from16 v6, v21

    .line 255
    .line 256
    iput-object v0, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 257
    .line 258
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Player;->getPlayWhenReady()Z

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    iput-boolean v5, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenReady:Z

    .line 263
    .line 264
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Player;->getPlaybackState()I

    .line 265
    .line 266
    .line 267
    move-result v5

    .line 268
    iput v5, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 269
    .line 270
    const/high16 v5, 0x3f800000    # 1.0f

    .line 271
    .line 272
    iput v5, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->audioVolume:F

    .line 273
    .line 274
    iput-wide v9, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekPosition:J

    .line 275
    .line 276
    iput-wide v9, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekStartPosition:J

    .line 277
    .line 278
    iput-wide v9, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekEndPosition:J

    .line 279
    .line 280
    iput-wide v9, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 281
    .line 282
    iput-object v11, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoOutputSurface:Landroid/view/Surface;

    .line 283
    .line 284
    const/4 v5, 0x0

    .line 285
    iput v5, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoWidth:I

    .line 286
    .line 287
    iput v5, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoHeight:I

    .line 288
    .line 289
    const/4 v7, 0x0

    .line 290
    iput v7, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoPixelAspectRatio:F

    .line 291
    .line 292
    new-instance v7, Ljava/util/LinkedHashSet;

    .line 293
    .line 294
    invoke-direct {v7}, Ljava/util/LinkedHashSet;-><init>()V

    .line 295
    .line 296
    .line 297
    invoke-static {v7}, Ljava/util/Collections;->synchronizedSet(Ljava/util/Set;)Ljava/util/Set;

    .line 298
    .line 299
    .line 300
    move-result-object v7

    .line 301
    iput-object v7, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->availableTracks:Ljava/util/Set;

    .line 302
    .line 303
    const/4 v7, -0x1

    .line 304
    iput v7, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 305
    .line 306
    iput v5, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowCount:I

    .line 307
    .line 308
    iput v5, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackRetryCount:I

    .line 309
    .line 310
    iput-wide v9, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 311
    .line 312
    iput-object v11, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 313
    .line 314
    iput-boolean v5, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowSeekable:Z

    .line 315
    .line 316
    iput-boolean v5, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowDynamic:Z

    .line 317
    .line 318
    iput-wide v9, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 319
    .line 320
    iput-object v6, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->bandwidthMonitor:Lcom/google/android/exoplayer2/upstream/BandwidthMeter;

    .line 321
    .line 322
    new-instance v7, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 323
    .line 324
    invoke-direct {v7}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;-><init>()V

    .line 325
    .line 326
    .line 327
    iput-object v7, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 328
    .line 329
    new-instance v7, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 330
    .line 331
    invoke-direct {v7}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;-><init>()V

    .line 332
    .line 333
    .line 334
    iput-object v7, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->scanMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 335
    .line 336
    new-instance v7, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

    .line 337
    .line 338
    new-instance v14, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;

    .line 339
    .line 340
    invoke-direct {v14, v8, v6}, Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/google/android/exoplayer2/upstream/BandwidthMeter;)V

    .line 341
    .line 342
    .line 343
    invoke-direct {v7, v8, v14, v12}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;)V

    .line 344
    .line 345
    .line 346
    iput-object v7, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->assetRequestManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

    .line 347
    .line 348
    new-instance v7, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;

    .line 349
    .line 350
    invoke-direct {v7, v13}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;-><init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;)V

    .line 351
    .line 352
    .line 353
    iput-object v7, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->downloadManager:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;

    .line 354
    .line 355
    new-instance v12, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 356
    .line 357
    invoke-interface {v6}, Lcom/google/android/exoplayer2/upstream/BandwidthMeter;->getTransferListener()Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 358
    .line 359
    .line 360
    move-result-object v6

    .line 361
    invoke-direct {v12, v8, v7, v6}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;Lcom/google/android/exoplayer2/upstream/TransferListener;)V

    .line 362
    .line 363
    .line 364
    iput-object v12, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 365
    .line 366
    new-instance v6, Landroid/os/Handler;

    .line 367
    .line 368
    invoke-interface {v0}, Lcom/google/android/exoplayer2/ExoPlayer;->getPlaybackLooper()Landroid/os/Looper;

    .line 369
    .line 370
    .line 371
    move-result-object v7

    .line 372
    invoke-direct {v6, v7, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 373
    .line 374
    .line 375
    new-instance v7, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 376
    .line 377
    move-object/from16 v12, p2

    .line 378
    .line 379
    invoke-direct {v7, v8, v6, v12}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Landroid/os/Handler;Landroid/os/Handler;)V

    .line 380
    .line 381
    .line 382
    iput-object v7, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 383
    .line 384
    invoke-interface {v7, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->addListener(Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v3, v7}, Lcom/apple/android/music/playback/player/metadata/MetadataHandler;->addListener(Lcom/apple/android/music/playback/player/metadata/MetadataHandler$Listener;)V

    .line 388
    .line 389
    .line 390
    invoke-interface {v0, v2}, Lcom/google/android/exoplayer2/Player;->addListener(Lcom/google/android/exoplayer2/Player$EventListener;)V

    .line 391
    .line 392
    .line 393
    iput-object v11, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->mediaSource:Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;

    .line 394
    .line 395
    invoke-virtual {v4, v2}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->setMediaPlayer(Lcom/apple/android/music/playback/player/MediaPlayer;)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v4, v7}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->setQueueManager(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 399
    .line 400
    .line 401
    new-instance v3, Ljava/util/HashMap;

    .line 402
    .line 403
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 404
    .line 405
    .line 406
    iput-object v3, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->queueIdToAssetInfo:Ljava/util/HashMap;

    .line 407
    .line 408
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 409
    .line 410
    .line 411
    move-result-object v3

    .line 412
    invoke-virtual {v3}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isExperimentalAdaptiveTrackSelectorEnabled()Z

    .line 413
    .line 414
    .line 415
    move-result v3

    .line 416
    invoke-static {v3}, Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection;->useExperimental(Z)V

    .line 417
    .line 418
    .line 419
    new-instance v3, LBa/M;

    .line 420
    .line 421
    const/4 v4, 0x5

    .line 422
    invoke-direct {v3, v0, v4}, LBa/M;-><init>(Ljava/lang/Object;I)V

    .line 423
    .line 424
    .line 425
    sput-object v3, Lcom/apple/android/music/ttml/f;->e:LBa/M;

    .line 426
    .line 427
    iput v5, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->vocalAttenuationMode:I

    .line 428
    .line 429
    new-instance v0, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 430
    .line 431
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;-><init>()V

    .line 432
    .line 433
    .line 434
    iput-object v0, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 435
    .line 436
    invoke-virtual {v0, v7}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;->setPlaybackQueueManager(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 437
    .line 438
    .line 439
    iget-object v0, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 440
    .line 441
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;->connectToAudioProviders([Lcom/google/android/exoplayer2/Renderer;)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->onVolumeNormalizationChanged()V

    .line 445
    .line 446
    .line 447
    iput-wide v9, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->onPlayerErrorPosition:J

    .line 448
    .line 449
    return-void
.end method

.method private static audioRendererCount([Lcom/google/android/exoplayer2/Renderer;)I
    .locals 5

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v1, v0, :cond_1

    .line 5
    .line 6
    aget-object v3, p0, v1

    .line 7
    .line 8
    invoke-interface {v3}, Lcom/google/android/exoplayer2/Renderer;->getTrackType()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    const/4 v4, 0x1

    .line 13
    if-ne v3, v4, :cond_0

    .line 14
    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 16
    .line 17
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    return v2
.end method

.method private changePlaybackIndex(IIZ)Z
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    add-int v1, p2, p1

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->clampItemIndex(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 10
    .line 11
    invoke-interface {v1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->isItemAtIndexPlayable(I)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    if-lez p1, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 20
    .line 21
    invoke-interface {v1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->nextItemIndexForIndex(I)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 27
    .line 28
    invoke-interface {v1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->previousItemIndexForIndex(I)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    :cond_1
    :goto_0
    const/4 v1, -0x1

    .line 33
    const/4 v2, 0x0

    .line 34
    if-ne v0, v1, :cond_2

    .line 35
    .line 36
    return v2

    .line 37
    :cond_2
    if-ne v0, p2, :cond_3

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getRepeatMode()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_3

    .line 44
    .line 45
    return v2

    .line 46
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->skipInProgressListeners:Ljava/util/Set;

    .line 47
    .line 48
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_4

    .line 57
    .line 58
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, Lcom/apple/android/music/playback/player/MediaPlayer$SkipInProgressListener;

    .line 63
    .line 64
    invoke-interface {v3, p1}, Lcom/apple/android/music/playback/player/MediaPlayer$SkipInProgressListener;->onSkipInProgress(I)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    iput-boolean v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemHasPlayed:Z

    .line 69
    .line 70
    const-wide/16 v3, -0x1

    .line 71
    .line 72
    if-eqz p3, :cond_5

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentPosition()J

    .line 75
    .line 76
    .line 77
    move-result-wide p1

    .line 78
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 79
    .line 80
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 81
    .line 82
    invoke-interface {p1, v0}, Lcom/google/android/exoplayer2/Player;->seekToDefaultPosition(I)V

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 87
    .line 88
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setCurrentIndex(I)V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 92
    .line 93
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getIdAtIndex(I)J

    .line 94
    .line 95
    .line 96
    move-result-wide v5

    .line 97
    iput-wide v5, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 98
    .line 99
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 100
    .line 101
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 106
    .line 107
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 108
    .line 109
    const/4 p3, 0x4

    .line 110
    invoke-virtual {p1, p3, p2, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 118
    .line 119
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 120
    .line 121
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    const/4 p3, 0x6

    .line 126
    invoke-virtual {p1, p3, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 131
    .line 132
    .line 133
    iget-wide p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 134
    .line 135
    cmp-long p1, p1, v3

    .line 136
    .line 137
    if-eqz p1, :cond_6

    .line 138
    .line 139
    iput-wide v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 140
    .line 141
    :cond_6
    :goto_2
    iput-wide v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekPosition:J

    .line 142
    .line 143
    iput v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackRetryCount:I

    .line 144
    .line 145
    const/4 p0, 0x1

    .line 146
    return p0
.end method

.method private static convertPlayerState(IZ)I
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p0, v0, :cond_0

    .line 3
    .line 4
    const/4 v1, 0x3

    .line 5
    if-eq p0, v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x4

    .line 8
    if-eq p0, v1, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_0
    if-eqz p1, :cond_1

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_1
    return v0
.end method

.method private static convertRepeatMode(I)I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_0

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    return v0
.end method

.method private static createPlayer([Lcom/google/android/exoplayer2/Renderer;Landroid/os/Looper;Lcom/google/android/exoplayer2/trackselection/TrackSelector;Lcom/google/android/exoplayer2/LoadControl;Lcom/google/android/exoplayer2/AudioFadeControl;Lcom/google/android/exoplayer2/upstream/BandwidthMeter;)Lcom/google/android/exoplayer2/ExoPlayer;
    .locals 10

    .line 1
    new-instance v0, Lcom/google/android/exoplayer2/ExoPlayer$Builder;

    .line 2
    .line 3
    const/4 v8, 0x1

    .line 4
    sget-object v9, Lcom/google/android/exoplayer2/util/Clock;->DEFAULT:Lcom/google/android/exoplayer2/util/Clock;

    .line 5
    .line 6
    const/4 v7, 0x0

    .line 7
    move-object v1, p0

    .line 8
    move-object v6, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move-object v5, p5

    .line 13
    invoke-direct/range {v0 .. v9}, Lcom/google/android/exoplayer2/ExoPlayer$Builder;-><init>([Lcom/google/android/exoplayer2/Renderer;Lcom/google/android/exoplayer2/trackselection/TrackSelector;Lcom/google/android/exoplayer2/LoadControl;Lcom/google/android/exoplayer2/AudioFadeControl;Lcom/google/android/exoplayer2/upstream/BandwidthMeter;Landroid/os/Looper;Lcom/google/android/exoplayer2/analytics/AnalyticsCollector;ZLcom/google/android/exoplayer2/util/Clock;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/ExoPlayer$Builder;->build()Lcom/google/android/exoplayer2/ExoPlayer;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private static createRenderers(Landroid/content/Context;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/video/VideoRendererEventListener;Lcom/google/android/exoplayer2/metadata/MetadataOutput;Lcom/google/android/exoplayer2/text/TextOutput;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/audio/AudioCapabilities;)[Lcom/google/android/exoplayer2/Renderer;
    .locals 23

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    sget-object v4, Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;->DEFAULT:Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;

    .line 5
    .line 6
    new-instance v2, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;

    .line 7
    .line 8
    new-instance v7, Lta/b;

    .line 9
    .line 10
    const/4 v12, 0x0

    .line 11
    invoke-direct {v7, v12}, Lta/b;-><init>(I)V

    .line 12
    .line 13
    .line 14
    const/4 v10, 0x0

    .line 15
    new-array v11, v12, [Lcom/google/android/exoplayer2/audio/AudioProcessor;

    .line 16
    .line 17
    move-object/from16 v3, p0

    .line 18
    .line 19
    move-object/from16 v5, p1

    .line 20
    .line 21
    move-object/from16 v6, p2

    .line 22
    .line 23
    move-object/from16 v8, p6

    .line 24
    .line 25
    move-object/from16 v9, p7

    .line 26
    .line 27
    invoke-direct/range {v2 .. v11}, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;-><init>(Landroid/content/Context;Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/audio/AudioCapabilities;Z[Lcom/google/android/exoplayer2/audio/AudioProcessor;)V

    .line 28
    .line 29
    .line 30
    move-object/from16 v22, v2

    .line 31
    .line 32
    new-instance v2, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;

    .line 33
    .line 34
    new-instance v7, Lta/b;

    .line 35
    .line 36
    invoke-direct {v7, v12}, Lta/b;-><init>(I)V

    .line 37
    .line 38
    .line 39
    new-array v11, v12, [Lcom/google/android/exoplayer2/audio/AudioProcessor;

    .line 40
    .line 41
    invoke-direct/range {v2 .. v11}, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;-><init>(Landroid/content/Context;Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/audio/AudioCapabilities;Z[Lcom/google/android/exoplayer2/audio/AudioProcessor;)V

    .line 42
    .line 43
    .line 44
    move-object v9, v2

    .line 45
    new-instance v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer$1;

    .line 46
    .line 47
    new-instance v8, Lta/b;

    .line 48
    .line 49
    const/4 v10, 0x1

    .line 50
    invoke-direct {v8, v10}, Lta/b;-><init>(I)V

    .line 51
    .line 52
    .line 53
    move-object/from16 v6, p3

    .line 54
    .line 55
    move-object/from16 v7, p6

    .line 56
    .line 57
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/playback/player/ExoMediaPlayer$1;-><init>(Landroid/content/Context;Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;Landroid/os/Handler;Lcom/google/android/exoplayer2/video/VideoRendererEventListener;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;)V

    .line 58
    .line 59
    .line 60
    move-object v8, v2

    .line 61
    sget-object v2, Lua/c;->d:Lua/c;

    .line 62
    .line 63
    monitor-enter v2

    .line 64
    :try_start_0
    invoke-virtual {v2}, Lua/c;->b()V

    .line 65
    .line 66
    .line 67
    iget-object v3, v2, Lua/c;->b:Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 70
    .line 71
    .line 72
    iget-object v3, v2, Lua/c;->b:Ljava/util/ArrayList;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 73
    .line 74
    monitor-exit v2

    .line 75
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    new-array v11, v2, [Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    move v3, v12

    .line 86
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_2

    .line 91
    .line 92
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    check-cast v4, Lua/a;

    .line 97
    .line 98
    monitor-enter v4

    .line 99
    :try_start_1
    iget-object v5, v4, Lua/a;->a:Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 100
    .line 101
    if-eqz v5, :cond_0

    .line 102
    .line 103
    invoke-virtual {v5}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->destroy()V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :catchall_0
    move-exception v0

    .line 108
    goto :goto_2

    .line 109
    :cond_0
    :goto_1
    iget v5, v4, Lua/a;->b:I

    .line 110
    .line 111
    if-nez v5, :cond_1

    .line 112
    .line 113
    sget-object v5, Lua/a;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 114
    .line 115
    invoke-virtual {v5, v10}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    iput v5, v4, Lua/a;->b:I

    .line 120
    .line 121
    :cond_1
    new-instance v13, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 122
    .line 123
    iget v15, v4, Lua/a;->b:I

    .line 124
    .line 125
    iget-object v5, v4, Lua/a;->c:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;

    .line 126
    .line 127
    invoke-static/range {p0 .. p0}, Lcom/google/android/exoplayer2/audio/AudioCapabilities;->getCapabilities(Landroid/content/Context;)Lcom/google/android/exoplayer2/audio/AudioCapabilities;

    .line 128
    .line 129
    .line 130
    move-result-object v17

    .line 131
    new-instance v20, Lcom/apple/android/music/playback/foothill/FootHillContextProviderImpl;

    .line 132
    .line 133
    invoke-direct/range {v20 .. v20}, Lcom/apple/android/music/playback/foothill/FootHillContextProviderImpl;-><init>()V

    .line 134
    .line 135
    .line 136
    move-object/from16 v14, p0

    .line 137
    .line 138
    move-object/from16 v18, p1

    .line 139
    .line 140
    move-object/from16 v19, p2

    .line 141
    .line 142
    move-object/from16 v21, p6

    .line 143
    .line 144
    move-object/from16 v16, v5

    .line 145
    .line 146
    invoke-direct/range {v13 .. v21}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;-><init>(Landroid/content/Context;ILcom/apple/android/music/playback/renderer/SVAudioRendererObserver;Lcom/google/android/exoplayer2/audio/AudioCapabilities;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/apple/android/music/playback/foothill/FootHillContextProvider;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V

    .line 147
    .line 148
    .line 149
    iput-object v13, v4, Lua/a;->a:Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 150
    .line 151
    iget-object v5, v4, Lua/a;->c:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;

    .line 152
    .line 153
    invoke-virtual {v5, v13}, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;->register(Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;)V

    .line 154
    .line 155
    .line 156
    iget-object v5, v4, Lua/a;->a:Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 157
    .line 158
    monitor-exit v4

    .line 159
    aput-object v5, v11, v3

    .line 160
    .line 161
    add-int/2addr v3, v10

    .line 162
    goto :goto_0

    .line 163
    :goto_2
    :try_start_2
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 164
    throw v0

    .line 165
    :cond_2
    new-instance v13, Lcom/google/android/exoplayer2/metadata/MetadataRenderer;

    .line 166
    .line 167
    invoke-virtual/range {p1 .. p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-direct {v13, v0, v2}, Lcom/google/android/exoplayer2/metadata/MetadataRenderer;-><init>(Lcom/google/android/exoplayer2/metadata/MetadataOutput;Landroid/os/Looper;)V

    .line 172
    .line 173
    .line 174
    new-instance v14, Lcom/google/android/exoplayer2/metadata/MetadataRenderer;

    .line 175
    .line 176
    invoke-virtual/range {p1 .. p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-direct {v14, v0, v2}, Lcom/google/android/exoplayer2/metadata/MetadataRenderer;-><init>(Lcom/google/android/exoplayer2/metadata/MetadataOutput;Landroid/os/Looper;)V

    .line 181
    .line 182
    .line 183
    new-instance v2, Lcom/google/android/exoplayer2/text/TextRenderer;

    .line 184
    .line 185
    invoke-virtual/range {p1 .. p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    sget-object v5, Lcom/google/android/exoplayer2/text/SubtitleDecoderFactory;->DEFAULT:Lcom/google/android/exoplayer2/text/SubtitleDecoderFactory;

    .line 190
    .line 191
    new-instance v7, Lta/b;

    .line 192
    .line 193
    invoke-direct {v7, v1}, Lta/b;-><init>(I)V

    .line 194
    .line 195
    .line 196
    move-object/from16 v3, p5

    .line 197
    .line 198
    move-object/from16 v6, p6

    .line 199
    .line 200
    invoke-direct/range {v2 .. v7}, Lcom/google/android/exoplayer2/text/TextRenderer;-><init>(Lcom/google/android/exoplayer2/text/TextOutput;Landroid/os/Looper;Lcom/google/android/exoplayer2/text/SubtitleDecoderFactory;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;)V

    .line 201
    .line 202
    .line 203
    aget-object v0, v11, v12

    .line 204
    .line 205
    aget-object v3, v11, v10

    .line 206
    .line 207
    const/16 v4, 0x8

    .line 208
    .line 209
    new-array v4, v4, [Lcom/google/android/exoplayer2/Renderer;

    .line 210
    .line 211
    aput-object v0, v4, v12

    .line 212
    .line 213
    aput-object v3, v4, v10

    .line 214
    .line 215
    aput-object v22, v4, v1

    .line 216
    .line 217
    const/4 v0, 0x3

    .line 218
    aput-object v9, v4, v0

    .line 219
    .line 220
    const/4 v0, 0x4

    .line 221
    aput-object v8, v4, v0

    .line 222
    .line 223
    const/4 v0, 0x5

    .line 224
    aput-object v13, v4, v0

    .line 225
    .line 226
    const/4 v0, 0x6

    .line 227
    aput-object v14, v4, v0

    .line 228
    .line 229
    const/4 v0, 0x7

    .line 230
    aput-object v2, v4, v0

    .line 231
    .line 232
    return-object v4

    .line 233
    :catchall_1
    move-exception v0

    .line 234
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 235
    throw v0
.end method

.method private static createSimplifiedListOfRenderers(Landroid/content/Context;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/metadata/MetadataOutput;Lcom/google/android/exoplayer2/text/TextOutput;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/audio/AudioCapabilities;)[Lcom/google/android/exoplayer2/Renderer;
    .locals 11

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;

    .line 2
    .line 3
    sget-object v2, Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;->DEFAULT:Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;

    .line 4
    .line 5
    new-instance v5, Lta/b;

    .line 6
    .line 7
    const/4 v10, 0x0

    .line 8
    invoke-direct {v5, v10}, Lta/b;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/4 v8, 0x1

    .line 12
    new-array v9, v10, [Lcom/google/android/exoplayer2/audio/AudioProcessor;

    .line 13
    .line 14
    move-object v1, p0

    .line 15
    move-object v3, p1

    .line 16
    move-object v4, p2

    .line 17
    move-object/from16 v6, p5

    .line 18
    .line 19
    move-object/from16 v7, p6

    .line 20
    .line 21
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/playback/renderer/SVMediaCodecAudioRenderer;-><init>(Landroid/content/Context;Lcom/google/android/exoplayer2/mediacodec/MediaCodecSelector;Landroid/os/Handler;Lcom/google/android/exoplayer2/audio/AudioRendererEventListener;Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/audio/AudioCapabilities;Z[Lcom/google/android/exoplayer2/audio/AudioProcessor;)V

    .line 22
    .line 23
    .line 24
    move-object p0, v0

    .line 25
    new-instance p2, Lcom/google/android/exoplayer2/metadata/MetadataRenderer;

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-direct {p2, p3, v0}, Lcom/google/android/exoplayer2/metadata/MetadataRenderer;-><init>(Lcom/google/android/exoplayer2/metadata/MetadataOutput;Landroid/os/Looper;)V

    .line 32
    .line 33
    .line 34
    new-instance v0, Lcom/google/android/exoplayer2/text/TextRenderer;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    sget-object v3, Lcom/google/android/exoplayer2/text/SubtitleDecoderFactory;->DEFAULT:Lcom/google/android/exoplayer2/text/SubtitleDecoderFactory;

    .line 41
    .line 42
    new-instance v5, Lta/b;

    .line 43
    .line 44
    const/4 p1, 0x2

    .line 45
    invoke-direct {v5, p1}, Lta/b;-><init>(I)V

    .line 46
    .line 47
    .line 48
    move-object v1, p4

    .line 49
    move-object/from16 v4, p5

    .line 50
    .line 51
    invoke-direct/range {v0 .. v5}, Lcom/google/android/exoplayer2/text/TextRenderer;-><init>(Lcom/google/android/exoplayer2/text/TextOutput;Landroid/os/Looper;Lcom/google/android/exoplayer2/text/SubtitleDecoderFactory;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;Lcom/google/android/exoplayer2/appleextersion/DecryptoProxyWrapper;)V

    .line 52
    .line 53
    .line 54
    const/4 p3, 0x3

    .line 55
    new-array p3, p3, [Lcom/google/android/exoplayer2/Renderer;

    .line 56
    .line 57
    aput-object p0, p3, v10

    .line 58
    .line 59
    const/4 p0, 0x1

    .line 60
    aput-object p2, p3, p0

    .line 61
    .line 62
    aput-object v0, p3, p1

    .line 63
    .line 64
    return-object p3
.end method

.method private static createTrackInfo(ILcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;
    .locals 4

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne p0, v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x2

    .line 10
    if-ne p0, v1, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    const/4 v1, 0x3

    .line 14
    if-ne p0, v1, :cond_3

    .line 15
    .line 16
    iget-object p0, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 17
    .line 18
    const-string v2, "application/cea-608"

    .line 19
    .line 20
    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_4

    .line 25
    .line 26
    const-string v2, "application/cea-708"

    .line 27
    .line 28
    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_4

    .line 33
    .line 34
    const-string v2, "application/x-mp4-cea-608"

    .line 35
    .line 36
    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-eqz p0, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const/4 v1, 0x4

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    move v1, v0

    .line 46
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 47
    if-ne v1, v0, :cond_5

    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_5
    :try_start_0
    iget-object v0, p1, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    new-instance v2, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 57
    .line 58
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->language:Ljava/lang/String;

    .line 59
    .line 60
    iget p1, p1, Lcom/google/android/exoplayer2/Format;->roleFlags:I

    .line 61
    .line 62
    invoke-direct {v2, v1, v0, v3, p1}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;-><init>(IILjava/lang/String;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    return-object v2

    .line 66
    :catch_0
    return-object p0
.end method

.method private static formatPlayerState(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_3

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p0, v0, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p0, v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    .line 13
    const-string p0, ""

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const-string p0, "ENDED"

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    const-string p0, "READY"

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_2
    const-string p0, "BUFFERING"

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_3
    const-string p0, "IDLE"

    .line 26
    .line 27
    return-object p0
.end method

.method private getActiveAudioRenderer()Lcom/google/android/exoplayer2/Renderer;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 4
    .line 5
    array-length v3, v2

    .line 6
    if-ge v1, v3, :cond_3

    .line 7
    .line 8
    aget-object v2, v2, v1

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 14
    .line 15
    aget-object v2, v2, v1

    .line 16
    .line 17
    invoke-interface {v2}, Lcom/google/android/exoplayer2/Renderer;->getTrackType()I

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 21
    .line 22
    aget-object v2, v2, v1

    .line 23
    .line 24
    invoke-interface {v2}, Lcom/google/android/exoplayer2/Renderer;->getState()I

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 28
    .line 29
    aget-object v2, v2, v1

    .line 30
    .line 31
    invoke-interface {v2}, Lcom/google/android/exoplayer2/Renderer;->getState()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/4 v3, 0x1

    .line 36
    if-eq v2, v3, :cond_1

    .line 37
    .line 38
    const/4 v4, 0x2

    .line 39
    if-ne v2, v4, :cond_0

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    move v2, v0

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    :goto_1
    move v2, v3

    .line 45
    :goto_2
    iget-object v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 46
    .line 47
    aget-object v4, v4, v1

    .line 48
    .line 49
    invoke-interface {v4}, Lcom/google/android/exoplayer2/Renderer;->getTrackType()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-ne v4, v3, :cond_2

    .line 54
    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 58
    .line 59
    aget-object p0, p0, v1

    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    const/4 p0, 0x0

    .line 66
    return-object p0
.end method

.method private getAudioMimeType()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getActiveAudioRenderer()Lcom/google/android/exoplayer2/Renderer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_3

    .line 7
    .line 8
    instance-of v1, p0, Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    check-cast p0, Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;->getInputFormat()Lcom/google/android/exoplayer2/Format;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    iget-object p0, p0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_1
    instance-of v1, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 25
    .line 26
    if-eqz v1, :cond_3

    .line 27
    .line 28
    check-cast p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getInputFormat()Lcom/google/android/exoplayer2/Format;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-nez p0, :cond_2

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_2
    iget-object p0, p0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_3
    return-object v0
.end method

.method private getSelectedTrackGroupIndex(Lcom/google/android/exoplayer2/source/TrackGroupArray;I)I
    .locals 4

    .line 1
    const/4 p0, 0x0

    .line 2
    move v0, p0

    .line 3
    :goto_0
    iget v1, p1, Lcom/google/android/exoplayer2/source/TrackGroupArray;->length:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/google/android/exoplayer2/source/TrackGroupArray;->get(I)Lcom/google/android/exoplayer2/source/TrackGroup;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    move v2, p0

    .line 12
    :goto_1
    iget v3, v1, Lcom/google/android/exoplayer2/source/TrackGroup;->length:I

    .line 13
    .line 14
    if-ge v2, v3, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Lcom/google/android/exoplayer2/source/TrackGroup;->getFormat(I)Lcom/google/android/exoplayer2/Format;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iget-object v3, v3, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    :try_start_0
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v3
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    if-ne p2, v3, :cond_0

    .line 29
    .line 30
    return v0

    .line 31
    :catch_0
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    const/4 p0, -0x1

    .line 38
    return p0
.end method

.method private static getTrackVariant(Lcom/google/android/exoplayer2/Format;)I
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/util/MediaPlayerUtil;->getAudioGroupIdFromFormat(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0}, Lcom/google/android/exoplayer2/Format;->toLogString(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 9
    .line 10
    const-string v2, "audio/eac3-joc"

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x4

    .line 19
    return p0

    .line 20
    :cond_0
    const-string v2, "audio/ac3"

    .line 21
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_5

    .line 27
    .line 28
    const-string v2, "audio/eac3"

    .line 29
    .line 30
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const-string v2, "audio/alac"

    .line 38
    .line 39
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_3

    .line 44
    .line 45
    iget p0, p0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 46
    .line 47
    const v0, 0xbb80

    .line 48
    .line 49
    .line 50
    if-le p0, v0, :cond_2

    .line 51
    .line 52
    const/4 p0, 0x3

    .line 53
    return p0

    .line 54
    :cond_2
    const/4 p0, 0x2

    .line 55
    return p0

    .line 56
    :cond_3
    if-eqz v0, :cond_4

    .line 57
    .line 58
    const-string p0, "audio-stereo-256"

    .line 59
    .line 60
    invoke-virtual {v0, p0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    if-eqz p0, :cond_4

    .line 65
    .line 66
    const/4 p0, 0x1

    .line 67
    return p0

    .line 68
    :cond_4
    const/4 p0, 0x0

    .line 69
    return p0

    .line 70
    :cond_5
    :goto_0
    const/4 p0, 0x5

    .line 71
    return p0
.end method

.method private handlePlaybackWindowIndexChange(Lcom/google/android/exoplayer2/Timeline;I)V
    .locals 0

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/Timeline;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, -0x1

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 13
    .line 14
    invoke-interface {p1}, Lcom/google/android/exoplayer2/Player;->getCurrentWindowIndex()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    :goto_1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->updateWindowIndex(II)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private isAccountStatusError(Lcom/apple/android/music/playback/model/MediaPlayerException;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/16 v0, 0xa

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq p0, v0, :cond_4

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    const/4 v0, 0x6

    .line 15
    if-ne p0, v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    instance-of p0, p0, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    if-eqz p0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/ErrorConditionException;->getErrorCode()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    const/16 p1, 0x7f2

    .line 38
    .line 39
    if-eq p0, p1, :cond_2

    .line 40
    .line 41
    const/16 p1, 0xbf7

    .line 42
    .line 43
    if-ne p0, p1, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return v0

    .line 47
    :cond_2
    :goto_0
    return v1

    .line 48
    :cond_3
    return v0

    .line 49
    :cond_4
    :goto_1
    return v1
.end method

.method private static isBehindLiveWindowException(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    :goto_0
    if-eqz p0, :cond_1

    .line 2
    .line 3
    instance-of v0, p0, Lcom/google/android/exoplayer2/source/BehindLiveWindowException;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method private isCurrentPositionBehindDefaultPosition()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Player;->getCurrentTimeline()Lcom/google/android/exoplayer2/Timeline;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/Timeline;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    new-instance v1, Lcom/google/android/exoplayer2/Timeline$Window;

    .line 16
    .line 17
    invoke-direct {v1}, Lcom/google/android/exoplayer2/Timeline$Window;-><init>()V

    .line 18
    .line 19
    .line 20
    iget-object v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 21
    .line 22
    invoke-interface {v3}, Lcom/google/android/exoplayer2/Player;->getCurrentWindowIndex()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-virtual {v0, v3, v1}, Lcom/google/android/exoplayer2/Timeline;->getWindow(ILcom/google/android/exoplayer2/Timeline$Window;)Lcom/google/android/exoplayer2/Timeline$Window;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/Timeline$Window;->getDefaultPositionMs()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 34
    .line 35
    invoke-interface {p0}, Lcom/google/android/exoplayer2/Player;->getCurrentPosition()J

    .line 36
    .line 37
    .line 38
    move-result-wide v3

    .line 39
    cmp-long p0, v3, v0

    .line 40
    .line 41
    if-gez p0, :cond_1

    .line 42
    .line 43
    const/4 p0, 0x1

    .line 44
    return p0

    .line 45
    :cond_1
    return v2
.end method

.method private maybeSkipToNextAsset()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {p0, v1, v0, v1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->changePlaybackIndex(IIZ)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 15
    .line 16
    invoke-interface {p0}, Lcom/google/android/exoplayer2/ExoPlayer;->retry()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private notifyItemEnded(Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 4
    .line 5
    const/16 v1, 0xa

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 12
    .line 13
    invoke-static {p1, v0, v1}, Lcom/apple/android/music/playback/util/HandlerUtil;->packLongIntoMessageArgs(Landroid/os/Message;J)Landroid/os/Message;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private onCacheScanCompleted(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->scanMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->clear()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->mediaAssetCacheScanCompleted:Z

    .line 11
    .line 12
    iget-boolean p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->mediaAssetCacheUpdateWhenReady:Z

    .line 13
    .line 14
    if-eqz p1, :cond_2

    .line 15
    .line 16
    new-instance p1, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 17
    .line 18
    invoke-direct {p1}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->scanMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->addAll(Ljava/util/Collection;)Z

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 43
    .line 44
    invoke-interface {v1, p1}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onMediaAssetCacheScanCompleted(Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->scanMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->clear()V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void
.end method

.method private onCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    if-eqz p2, :cond_1

    .line 8
    .line 9
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->scanMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 10
    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->add(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;)Z

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    iget-boolean p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->mediaAssetCacheUpdateWhenReady:Z

    .line 18
    .line 19
    if-eqz p2, :cond_2

    .line 20
    .line 21
    new-instance p2, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 22
    .line 23
    invoke-direct {p2}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2, p1}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->add(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;)Z

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 30
    .line 31
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_3

    .line 40
    .line 41
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 46
    .line 47
    invoke-interface {p1, p2}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onMediaAssetCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 52
    .line 53
    if-eqz p0, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->add(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;)Z

    .line 56
    .line 57
    .line 58
    :cond_3
    :goto_1
    return-void
.end method

.method private preparePlayer()V
    .locals 15

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/high16 v1, 0x3f800000    # 1.0f

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {p0, v2, v2, v2, v1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->onVideoSizeChanged(IIIF)V

    .line 11
    .line 12
    .line 13
    const-wide/16 v3, -0x1

    .line 14
    .line 15
    const/4 v1, -0x1

    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 20
    .line 21
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    if-eq v0, v2, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 27
    .line 28
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Player;->stop()V

    .line 29
    .line 30
    .line 31
    sget-object v0, Lcom/google/android/exoplayer2/Timeline;->EMPTY:Lcom/google/android/exoplayer2/Timeline;

    .line 32
    .line 33
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->handlePlaybackWindowIndexChange(Lcom/google/android/exoplayer2/Timeline;I)V

    .line 34
    .line 35
    .line 36
    :cond_0
    move-object v13, p0

    .line 37
    goto/16 :goto_1

    .line 38
    .line 39
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->queueIdToAssetInfo:Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    .line 42
    .line 43
    .line 44
    iput v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowCount:I

    .line 45
    .line 46
    iput-boolean v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowSeekable:Z

    .line 47
    .line 48
    iput-boolean v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowDynamic:Z

    .line 49
    .line 50
    new-instance v12, Lcom/apple/android/music/playback/player/ExoMediaPlayer$ListenerDelegateImpl;

    .line 51
    .line 52
    invoke-direct {v12, p0, p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer$ListenerDelegateImpl;-><init>(Lcom/apple/android/music/playback/player/ExoMediaPlayer;Lcom/apple/android/music/playback/player/ExoMediaPlayer;)V

    .line 53
    .line 54
    .line 55
    new-instance v5, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;

    .line 56
    .line 57
    iget-object v6, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 58
    .line 59
    iget-object v7, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 60
    .line 61
    iget-object v8, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->assetRequestManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

    .line 62
    .line 63
    iget-object v9, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->itemPositionProvider:Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;

    .line 64
    .line 65
    iget v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 66
    .line 67
    iget-boolean v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenReady:Z

    .line 68
    .line 69
    invoke-static {v1, v2}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->convertPlayerState(IZ)I

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    iget-object v11, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackEventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 74
    .line 75
    iget-object v14, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 76
    .line 77
    move-object v13, p0

    .line 78
    invoke-direct/range {v5 .. v14}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;ILcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/MediaPlayer$ListenerDelegate;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V

    .line 79
    .line 80
    .line 81
    iput-object v5, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->mediaSource:Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;

    .line 82
    .line 83
    iget-object p0, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 84
    .line 85
    invoke-interface {p0, v5}, Lcom/google/android/exoplayer2/ExoPlayer;->prepare(Lcom/google/android/exoplayer2/source/MediaSource;)V

    .line 86
    .line 87
    .line 88
    iget-wide v1, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekPosition:J

    .line 89
    .line 90
    cmp-long p0, v1, v3

    .line 91
    .line 92
    if-eqz p0, :cond_2

    .line 93
    .line 94
    iget-object p0, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 95
    .line 96
    invoke-interface {p0}, Lcom/google/android/exoplayer2/Player;->getCurrentPosition()J

    .line 97
    .line 98
    .line 99
    move-result-wide v1

    .line 100
    iput-wide v1, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekStartPosition:J

    .line 101
    .line 102
    iget-wide v5, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekPosition:J

    .line 103
    .line 104
    iput-wide v5, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekEndPosition:J

    .line 105
    .line 106
    iget-object p0, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 107
    .line 108
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    iget-wide v5, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekEndPosition:J

    .line 113
    .line 114
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-static {v1, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    const/16 v2, 0xe

    .line 123
    .line 124
    invoke-virtual {p0, v2, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 129
    .line 130
    .line 131
    iget-object p0, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 132
    .line 133
    iget-wide v1, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekPosition:J

    .line 134
    .line 135
    invoke-interface {p0, v0, v1, v2}, Lcom/google/android/exoplayer2/Player;->seekTo(IJ)V

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_2
    iget-wide v1, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 140
    .line 141
    cmp-long p0, v1, v3

    .line 142
    .line 143
    if-eqz p0, :cond_3

    .line 144
    .line 145
    iget-object p0, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 146
    .line 147
    invoke-interface {p0, v0, v1, v2}, Lcom/google/android/exoplayer2/Player;->seekTo(IJ)V

    .line 148
    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_3
    if-lez v0, :cond_4

    .line 152
    .line 153
    iget-object p0, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 154
    .line 155
    invoke-interface {p0, v0}, Lcom/google/android/exoplayer2/Player;->seekToDefaultPosition(I)V

    .line 156
    .line 157
    .line 158
    :cond_4
    :goto_0
    iget-object p0, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 159
    .line 160
    iget-boolean v0, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenQueuePrepared:Z

    .line 161
    .line 162
    invoke-interface {p0, v0}, Lcom/google/android/exoplayer2/Player;->setPlayWhenReady(Z)V

    .line 163
    .line 164
    .line 165
    :goto_1
    iput-wide v3, v13, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekPosition:J

    .line 166
    .line 167
    return-void
.end method

.method private removeCache(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sget-object p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 12
    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->removeAsset(J)Z

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catch_0
    move-exception p0

    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method private reportError(Landroid/util/Pair;I)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getFairPlaySubscriptionInformation()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 8
    .line 9
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->getCurrentLeaseInformation()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Ljava/lang/String;

    .line 16
    .line 17
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p1, Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const-string v2, " FairPlay Subscription "

    .line 26
    .line 27
    const-string v3, ", Current Lease Information: "

    .line 28
    .line 29
    invoke-static {v2, v0, v3, p0}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string v0, "Report Exception: "

    .line 34
    .line 35
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const-string v0, " Exceptiontype: "

    .line 40
    .line 41
    invoke-static {p0, v0}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const/16 v0, 0x14

    .line 46
    .line 47
    const-string v2, " isDownloaded "

    .line 48
    .line 49
    const-string v3, " Error Message: "

    .line 50
    .line 51
    const/4 v4, 0x0

    .line 52
    if-ne p2, v0, :cond_0

    .line 53
    .line 54
    const-string p2, " DRM "

    .line 55
    .line 56
    invoke-static {p0, p2}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    new-instance p2, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    if-eqz p1, :cond_1

    .line 85
    .line 86
    new-instance v4, Lcom/apple/android/music/playback/model/DownloadedDRMException;

    .line 87
    .line 88
    invoke-direct {v4, p0}, Lcom/apple/android/music/playback/model/DownloadedDRMException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    const/16 v0, 0x15

    .line 93
    .line 94
    if-ne p2, v0, :cond_3

    .line 95
    .line 96
    const-string p2, "  Renderer "

    .line 97
    .line 98
    invoke-static {p0, p2}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    new-instance p2, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    if-eqz p1, :cond_1

    .line 127
    .line 128
    new-instance v4, Lcom/apple/android/music/playback/model/DownloadedRendererException;

    .line 129
    .line 130
    invoke-direct {v4, p0}, Lcom/apple/android/music/playback/model/DownloadedRendererException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    .line 134
    .line 135
    invoke-static {v4}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :cond_2
    invoke-static {p0}, Ldc/c;->b(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    :cond_3
    return-void
.end method

.method private static requiresDelayOnAudioTrackReconfiguration(Landroid/content/Context;)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Llb/a;->c()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v2, "toLowerCase(...)"

    .line 20
    .line 21
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v3, "Mercedes"

    .line 25
    .line 26
    invoke-virtual {v3, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-static {v0, v1, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isDebugRequiresDelayOnAudioTrackReconfigurationEnabled(Z)Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    return p0
.end method

.method private resetQueue()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getStartIndex()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setCurrentIndex(I)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenQueuePrepared:Z

    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 19
    .line 20
    invoke-interface {v1, v0}, Lcom/google/android/exoplayer2/Player;->setPlayWhenReady(Z)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->preparePlayer()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    sget-object v0, Lcom/google/android/exoplayer2/Timeline;->EMPTY:Lcom/google/android/exoplayer2/Timeline;

    .line 28
    .line 29
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->handlePlaybackWindowIndexChange(Lcom/google/android/exoplayer2/Timeline;I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private sendAudioFormatChangeEvent(Ljava/lang/Object;Lcom/google/android/exoplayer2/Format;)V
    .locals 4

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentTrackFormat:Lcom/google/android/exoplayer2/Format;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/google/android/exoplayer2/Format;->toLogString(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-static {p2}, Lcom/google/android/exoplayer2/Format;->toLogString(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-static {p2}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getTrackVariant(Lcom/google/android/exoplayer2/Format;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    new-instance v1, Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;-><init>(Lcom/apple/android/music/playback/player/ExoMediaPlayer;)V

    .line 19
    .line 20
    .line 21
    iput v0, v1, Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;->trackVariant:I

    .line 22
    .line 23
    instance-of v0, p1, Ljava/lang/Long;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    check-cast p1, Ljava/lang/Long;

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 30
    .line 31
    .line 32
    move-result-wide v2

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const-wide/16 v2, 0x0

    .line 35
    .line 36
    :goto_0
    iput-wide v2, v1, Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;->periodId:J

    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentTrackFormat:Lcom/google/android/exoplayer2/Format;

    .line 39
    .line 40
    iput-object p1, v1, Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;->oldFormat:Lcom/google/android/exoplayer2/Format;

    .line 41
    .line 42
    iput-object p2, v1, Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;->newFormat:Lcom/google/android/exoplayer2/Format;

    .line 43
    .line 44
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 45
    .line 46
    const/16 v0, 0x1b

    .line 47
    .line 48
    invoke-virtual {p1, v0, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 53
    .line 54
    .line 55
    iput-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentTrackFormat:Lcom/google/android/exoplayer2/Format;

    .line 56
    .line 57
    return-void
.end method

.method private sendNotifyPlayerError(ILjava/lang/Exception;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "null"

    .line 7
    .line 8
    const-string p2, "source"

    .line 9
    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    invoke-virtual {p3, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v1, p1

    .line 18
    :goto_0
    invoke-virtual {v0, p2, v1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->setParams(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p2, "url"

    .line 22
    .line 23
    if-eqz p3, :cond_1

    .line 24
    .line 25
    invoke-virtual {p3, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v1, p1

    .line 31
    :goto_1
    invoke-virtual {v0, p2, v1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->setParams(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string p2, "id"

    .line 35
    .line 36
    if-eqz p3, :cond_2

    .line 37
    .line 38
    invoke-virtual {p3, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :cond_2
    invoke-virtual {v0, p2, p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->setParams(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 46
    .line 47
    const/4 p1, 0x3

    .line 48
    invoke-virtual {p0, p1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method private static shouldSkipToNextItem(Ljava/lang/Exception;ILcom/apple/android/music/playback/player/MediaPlayerContext;)Z
    .locals 4

    .line 1
    instance-of v0, p0, Ljava/net/SocketTimeoutException;

    .line 2
    .line 3
    instance-of v1, p0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 4
    .line 5
    const/16 v2, 0xe

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eq p1, v2, :cond_4

    .line 9
    .line 10
    if-nez v0, :cond_4

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/16 v0, 0x8

    .line 16
    .line 17
    if-ne p1, v0, :cond_1

    .line 18
    .line 19
    return v3

    .line 20
    :cond_1
    instance-of p1, p0, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 21
    .line 22
    if-nez p1, :cond_4

    .line 23
    .line 24
    instance-of p1, p0, Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;

    .line 25
    .line 26
    if-nez p1, :cond_4

    .line 27
    .line 28
    instance-of p1, p0, Lcom/apple/android/music/playback/drm/exceptions/DrmInitializationException;

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    instance-of p0, p0, Lcom/apple/android/music/playback/model/MediaAssetNotFoundException;

    .line 34
    .line 35
    if-eqz p0, :cond_3

    .line 36
    .line 37
    invoke-interface {p2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isSubscriptionEnabled()Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-nez p0, :cond_3

    .line 42
    .line 43
    return v3

    .line 44
    :cond_3
    const/4 p0, 0x1

    .line 45
    return p0

    .line 46
    :cond_4
    :goto_0
    return v3
.end method

.method private updateAvailableTracks()V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->availableTracks:Ljava/util/Set;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->availableTracks:Ljava/util/Set;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/Set;->clear()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->trackSelector:Lcom/apple/android/music/playback/player/PlayerTrackSelector;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/trackselection/MappingTrackSelector;->getCurrentMappedTrackInfo()Lcom/google/android/exoplayer2/trackselection/MappingTrackSelector$MappedTrackInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_3

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move v3, v2

    .line 19
    :goto_0
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/trackselection/MappingTrackSelector$MappedTrackInfo;->getRendererCount()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-ge v3, v4, :cond_3

    .line 24
    .line 25
    iget-object v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 26
    .line 27
    invoke-interface {v4, v3}, Lcom/google/android/exoplayer2/Player;->getRendererType(I)I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    invoke-virtual {v1, v3}, Lcom/google/android/exoplayer2/trackselection/MappingTrackSelector$MappedTrackInfo;->getTrackGroups(I)Lcom/google/android/exoplayer2/source/TrackGroupArray;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    move v6, v2

    .line 36
    :goto_1
    iget v7, v5, Lcom/google/android/exoplayer2/source/TrackGroupArray;->length:I

    .line 37
    .line 38
    if-ge v6, v7, :cond_2

    .line 39
    .line 40
    invoke-virtual {v5, v6}, Lcom/google/android/exoplayer2/source/TrackGroupArray;->get(I)Lcom/google/android/exoplayer2/source/TrackGroup;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    move v8, v2

    .line 45
    :goto_2
    iget v9, v7, Lcom/google/android/exoplayer2/source/TrackGroup;->length:I

    .line 46
    .line 47
    if-ge v8, v9, :cond_1

    .line 48
    .line 49
    invoke-virtual {v7, v8}, Lcom/google/android/exoplayer2/source/TrackGroup;->getFormat(I)Lcom/google/android/exoplayer2/Format;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    invoke-static {v4, v9}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->createTrackInfo(ILcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    if-eqz v9, :cond_0

    .line 58
    .line 59
    iget-object v10, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->availableTracks:Ljava/util/Set;

    .line 60
    .line 61
    invoke-interface {v10, v9}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_3

    .line 65
    :catchall_0
    move-exception p0

    .line 66
    goto :goto_4

    .line 67
    :cond_0
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 78
    .line 79
    const/16 v1, 0x10

    .line 80
    .line 81
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->availableTracks:Ljava/util/Set;

    .line 82
    .line 83
    invoke-virtual {v0, v1, p0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :goto_4
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 92
    throw p0
.end method

.method private updateVocalAttenuationStateProvider()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getAudioMimeType()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->vocalAttenuationMode:I

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 8
    .line 9
    invoke-virtual {v2, v1}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;->setMode(I)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;->setMimeType(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private updateWindowIndex(II)V
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    if-ne p2, v1, :cond_1

    .line 9
    .line 10
    move v3, v1

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    move v3, v0

    .line 13
    :goto_1
    iget v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 14
    .line 15
    if-eq v4, p1, :cond_2

    .line 16
    .line 17
    move v4, v1

    .line 18
    goto :goto_2

    .line 19
    :cond_2
    move v4, v0

    .line 20
    :goto_2
    iget-object v5, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 21
    .line 22
    const-wide/16 v6, -0x1

    .line 23
    .line 24
    if-eqz v5, :cond_3

    .line 25
    .line 26
    iget-object v5, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 27
    .line 28
    invoke-interface {v5}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 29
    .line 30
    .line 31
    move-result-wide v8

    .line 32
    goto :goto_3

    .line 33
    :cond_3
    move-wide v8, v6

    .line 34
    :goto_3
    iget-object v5, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 35
    .line 36
    invoke-interface {v5, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    if-eqz v5, :cond_4

    .line 41
    .line 42
    invoke-interface {v5}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 43
    .line 44
    .line 45
    move-result-wide v10

    .line 46
    goto :goto_4

    .line 47
    :cond_4
    move-wide v10, v6

    .line 48
    :goto_4
    cmp-long v5, v8, v10

    .line 49
    .line 50
    if-eqz v5, :cond_5

    .line 51
    .line 52
    move v5, v1

    .line 53
    goto :goto_5

    .line 54
    :cond_5
    move v5, v0

    .line 55
    :goto_5
    if-nez v4, :cond_6

    .line 56
    .line 57
    if-nez v2, :cond_6

    .line 58
    .line 59
    if-eqz v3, :cond_7

    .line 60
    .line 61
    :cond_6
    iget-object v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->mediaSource:Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;

    .line 62
    .line 63
    invoke-virtual {v3, p2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->setDiscontinuityReason(I)V

    .line 64
    .line 65
    .line 66
    :cond_7
    iget-object v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 67
    .line 68
    iget v8, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 69
    .line 70
    iput p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 71
    .line 72
    if-nez v4, :cond_8

    .line 73
    .line 74
    if-nez v5, :cond_8

    .line 75
    .line 76
    if-eqz v2, :cond_10

    .line 77
    .line 78
    :cond_8
    if-eqz v2, :cond_9

    .line 79
    .line 80
    iget-wide v9, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 81
    .line 82
    cmp-long p1, v9, v6

    .line 83
    .line 84
    if-eqz p1, :cond_9

    .line 85
    .line 86
    iput-wide v6, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 87
    .line 88
    :cond_9
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemHasPlayed:Z

    .line 89
    .line 90
    iget p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 91
    .line 92
    const/4 v4, -0x1

    .line 93
    if-eq p1, v4, :cond_b

    .line 94
    .line 95
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 96
    .line 97
    invoke-interface {p1}, Lcom/google/android/exoplayer2/Player;->getCurrentPosition()J

    .line 98
    .line 99
    .line 100
    if-eqz v2, :cond_a

    .line 101
    .line 102
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 107
    .line 108
    .line 109
    move-result-wide v9

    .line 110
    iput-wide v9, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 111
    .line 112
    :cond_a
    invoke-direct {p0, v3}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->notifyItemEnded(Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 113
    .line 114
    .line 115
    :cond_b
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 116
    .line 117
    iget v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 118
    .line 119
    invoke-interface {p1, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setCurrentIndex(I)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 123
    .line 124
    iget v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 125
    .line 126
    invoke-interface {p1, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getIdAtIndex(I)J

    .line 127
    .line 128
    .line 129
    move-result-wide v9

    .line 130
    iput-wide v9, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 131
    .line 132
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 133
    .line 134
    iget v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 135
    .line 136
    invoke-interface {p1, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getRepeatMode()I

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    if-eqz p1, :cond_c

    .line 147
    .line 148
    move p1, v1

    .line 149
    goto :goto_6

    .line 150
    :cond_c
    move p1, v0

    .line 151
    :goto_6
    if-nez v5, :cond_d

    .line 152
    .line 153
    if-eqz v2, :cond_e

    .line 154
    .line 155
    if-eqz p1, :cond_e

    .line 156
    .line 157
    :cond_d
    move v0, v1

    .line 158
    :cond_e
    if-eqz v0, :cond_10

    .line 159
    .line 160
    if-eq p2, v4, :cond_f

    .line 161
    .line 162
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 163
    .line 164
    if-eqz p1, :cond_f

    .line 165
    .line 166
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackEventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 167
    .line 168
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 169
    .line 170
    invoke-interface {v0, v8}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getIdAtIndex(I)J

    .line 171
    .line 172
    .line 173
    move-result-wide v0

    .line 174
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 179
    .line 180
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-virtual {p1, v0, v1, p2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onRenderPositionDiscontinuity(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 185
    .line 186
    .line 187
    :cond_f
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 188
    .line 189
    const/4 p2, 0x4

    .line 190
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 191
    .line 192
    invoke-virtual {p1, p2, v8, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 197
    .line 198
    .line 199
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 200
    .line 201
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 202
    .line 203
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    const/4 v0, 0x6

    .line 208
    invoke-virtual {p1, v0, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 213
    .line 214
    .line 215
    iput-wide v6, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 216
    .line 217
    :cond_10
    return-void
.end method

.method private static videoRendererCount([Lcom/google/android/exoplayer2/Renderer;)I
    .locals 5

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v1, v0, :cond_1

    .line 5
    .line 6
    aget-object v3, p0, v1

    .line 7
    .line 8
    invoke-interface {v3}, Lcom/google/android/exoplayer2/Renderer;->getTrackType()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    const/4 v4, 0x2

    .line 13
    if-ne v3, v4, :cond_0

    .line 14
    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 16
    .line 17
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    return v2
.end method


# virtual methods
.method public addListener(Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->addItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addSkipInProgressListener(Lcom/apple/android/music/playback/player/MediaPlayer$SkipInProgressListener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->skipInProgressListeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public canAddItemsToPlaybackQueue(I)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canAddItems(I)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canEditPlaybackQueue()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canEdit()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canSeek()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowSeekable:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowDynamic:Z

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public canSetContinuousPlaybackMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canSetContinuousPlaybackMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canSetCrossFadeMode()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public canSetPlaybackIndexForQueueId()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public canSetRadioLikeState()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 16
    .line 17
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canSetRadioLikeStateForIndex(I)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public canSetRepeatMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canSetRepeatMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canSetShuffleMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canSetShuffleMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public changePlaybackIndexBy(I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->USER_TAP_SKIP:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 7
    .line 8
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->setPlaybackInitiationMode(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 12
    .line 13
    const/4 v1, -0x1

    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v1, 0x0

    .line 23
    :goto_0
    if-eqz v1, :cond_2

    .line 24
    .line 25
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 29
    .line 30
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    :goto_1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->changePlaybackIndex(IIZ)Z

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public clearQueueSection()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->clearQueueSection()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getAllQueueItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getAllItems()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getAvailableTracks()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->availableTracks:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public getBufferedPosition()J
    .locals 7

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowCount:I

    .line 2
    .line 3
    const-wide/16 v1, -0x1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-wide v1

    .line 8
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowDynamic:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    return-wide v1

    .line 13
    :cond_1
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 14
    .line 15
    invoke-interface {p0}, Lcom/google/android/exoplayer2/Player;->getBufferedPosition()J

    .line 16
    .line 17
    .line 18
    move-result-wide v3
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    cmp-long p0, v3, v5

    .line 25
    .line 26
    if-eqz p0, :cond_2

    .line 27
    .line 28
    return-wide v3

    .line 29
    :catch_0
    :cond_2
    return-wide v1
.end method

.method public getContainerArtworkToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerArtworkToken()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getContinuousPlaybackState()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContinuousPlaybackMode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCrossFadeDuration()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/AudioFadeControl;->getCrossFadeDuration()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCrossFadeMode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/AudioFadeControl;->isCrossFadeEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public getCrossFadeState()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/AudioFadeControl;->getCrossFadeState()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCurrentContainerHashId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerHashIdAtIndex(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getCurrentContainerIndex()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerIndexAtIndex(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public getCurrentContainerPersistentId()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerPersistentIdAtIndex(I)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public getCurrentContainerStoreId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerStoreIdAtIndex(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getCurrentContainerType()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerTypeAtIndex(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCurrentMediaAssetInfo()Landroid/os/Bundle;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->queueIdToAssetInfo:Ljava/util/HashMap;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 8
    .line 9
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Landroid/os/Bundle;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method

.method public getCurrentPlaybackFormat()Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/exoplayer2/AudioFadeControl;->getFadeOutRendererIndex()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    move-object v3, v1

    .line 10
    :goto_0
    iget-object v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 11
    .line 12
    array-length v5, v4

    .line 13
    if-ge v2, v5, :cond_7

    .line 14
    .line 15
    aget-object v4, v4, v2

    .line 16
    .line 17
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 21
    .line 22
    aget-object v4, v4, v2

    .line 23
    .line 24
    invoke-interface {v4}, Lcom/google/android/exoplayer2/Renderer;->getTrackType()I

    .line 25
    .line 26
    .line 27
    iget-object v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 28
    .line 29
    aget-object v4, v4, v2

    .line 30
    .line 31
    invoke-interface {v4}, Lcom/google/android/exoplayer2/Renderer;->getState()I

    .line 32
    .line 33
    .line 34
    iget-object v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 35
    .line 36
    aget-object v4, v4, v2

    .line 37
    .line 38
    invoke-interface {v4}, Lcom/google/android/exoplayer2/Renderer;->getTrackType()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    const/4 v5, 0x1

    .line 43
    if-ne v4, v5, :cond_6

    .line 44
    .line 45
    iget-object v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 46
    .line 47
    aget-object v4, v4, v2

    .line 48
    .line 49
    invoke-interface {v4}, Lcom/google/android/exoplayer2/Renderer;->getState()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-nez v4, :cond_0

    .line 54
    .line 55
    goto/16 :goto_3

    .line 56
    .line 57
    :cond_0
    iget-object v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 58
    .line 59
    aget-object v4, v4, v2

    .line 60
    .line 61
    instance-of v5, v4, Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;

    .line 62
    .line 63
    if-eqz v5, :cond_3

    .line 64
    .line 65
    check-cast v4, Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;

    .line 66
    .line 67
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/audio/MediaCodecAudioRenderer;->getInputFormat()Lcom/google/android/exoplayer2/Format;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    if-nez v4, :cond_1

    .line 72
    .line 73
    goto/16 :goto_3

    .line 74
    .line 75
    :cond_1
    iget-object v5, v4, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 76
    .line 77
    if-nez v5, :cond_2

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_2
    invoke-static {v4}, Lcom/apple/android/music/playback/player/PlaybackFormat;->fromFormat(Lcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    invoke-static {v4}, Lcom/google/android/exoplayer2/Format;->toLogString(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_3
    instance-of v5, v4, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 92
    .line 93
    if-eqz v5, :cond_5

    .line 94
    .line 95
    check-cast v4, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 96
    .line 97
    invoke-virtual {v4}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getInputFormat()Lcom/google/android/exoplayer2/Format;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    if-eqz v3, :cond_4

    .line 102
    .line 103
    invoke-static {v3}, Lcom/apple/android/music/playback/util/MediaPlayerUtil;->getAudioGroupIdFromFormat(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    goto :goto_1

    .line 108
    :cond_4
    move-object v3, v1

    .line 109
    :goto_1
    new-instance v5, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 110
    .line 111
    invoke-direct {v5}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;-><init>()V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v4}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getBitDepth()I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    invoke-virtual {v5, v6}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->bitDepth(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    invoke-virtual {v4}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getSampleRate()I

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    invoke-virtual {v5, v6}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->sampleRate(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-virtual {v4}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getCodecMimeType()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-virtual {v6}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    const-string v7, "audio/"

    .line 139
    .line 140
    const-string v8, ""

    .line 141
    .line 142
    invoke-virtual {v6, v7, v8}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    invoke-virtual {v5, v6}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->codecMimeType(Ljava/lang/String;)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-virtual {v4}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getCodec()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    invoke-virtual {v5, v6}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->codecs(Ljava/lang/String;)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    invoke-virtual {v4}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getBitRate()I

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    invoke-virtual {v5, v4}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->bitRate(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    const/4 v5, 0x2

    .line 167
    invoke-virtual {v4, v5}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->channelCount(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    invoke-virtual {v4, v3}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->audioGroupId(Ljava/lang/String;)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    invoke-virtual {v3}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->build()Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    :cond_5
    :goto_2
    if-ne v2, v0, :cond_6

    .line 183
    .line 184
    if-eqz v3, :cond_6

    .line 185
    .line 186
    return-object v3

    .line 187
    :cond_6
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 188
    .line 189
    goto/16 :goto_0

    .line 190
    .line 191
    :cond_7
    if-nez v3, :cond_8

    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_8
    invoke-virtual {v3}, Lcom/apple/android/music/playback/player/PlaybackFormat;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    :goto_4
    return-object v3
.end method

.method public getCurrentPosition()J
    .locals 7

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowCount:I

    .line 2
    .line 3
    const-wide/16 v1, -0x1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-wide v1

    .line 8
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowDynamic:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    return-wide v1

    .line 13
    :cond_1
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 14
    .line 15
    invoke-interface {p0}, Lcom/google/android/exoplayer2/Player;->getCurrentPosition()J

    .line 16
    .line 17
    .line 18
    move-result-wide v3
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    cmp-long p0, v3, v5

    .line 25
    .line 26
    if-eqz p0, :cond_2

    .line 27
    .line 28
    return-wide v3

    .line 29
    :catch_0
    :cond_2
    return-wide v1
.end method

.method public getDuration()J
    .locals 7

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 2
    .line 3
    const-wide/16 v1, -0x1

    .line 4
    .line 5
    if-gez v0, :cond_0

    .line 6
    .line 7
    return-wide v1

    .line 8
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowDynamic:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    return-wide v1

    .line 13
    :cond_1
    :try_start_0
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowCount:I

    .line 14
    .line 15
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    if-lez v0, :cond_2

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 23
    .line 24
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Player;->getDuration()J

    .line 25
    .line 26
    .line 27
    move-result-wide v5

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    move-wide v5, v3

    .line 30
    :goto_0
    cmp-long v0, v5, v3

    .line 31
    .line 32
    if-nez v0, :cond_4

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 45
    .line 46
    .line 47
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    return-wide v0

    .line 49
    :cond_3
    return-wide v1

    .line 50
    :cond_4
    return-wide v5

    .line 51
    :catch_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-eqz p0, :cond_5

    .line 56
    .line 57
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    return-wide v0

    .line 66
    :cond_5
    return-wide v1
.end method

.method public getNextItemIndex()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 7
    .line 8
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 9
    .line 10
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->nextItemIndexForIndex(I)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0

    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 16
    .line 17
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->nextItemIndexForIndex(I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method public getOnPlayerErrorPosition()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->onPlayerErrorPosition:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPauseReason()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pauseReason:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackQueueIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackRate()F
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowCount:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    if-eq v0, v2, :cond_1

    .line 11
    .line 12
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    if-ne v0, v2, :cond_2

    .line 16
    .line 17
    :cond_1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenReady:Z

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 22
    .line 23
    invoke-interface {p0}, Lcom/google/android/exoplayer2/Player;->getPlaybackParameters()Lcom/google/android/exoplayer2/PlaybackParameters;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    iget p0, p0, Lcom/google/android/exoplayer2/PlaybackParameters;->speed:F

    .line 28
    .line 29
    return p0

    .line 30
    :cond_2
    return v1
.end method

.method public getPlaybackState()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 2
    .line 3
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenReady:Z

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->convertPlayerState(IZ)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public getPreviousItemIndex()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 7
    .line 8
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 9
    .line 10
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->previousItemIndexForIndex(I)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0

    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 16
    .line 17
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->previousItemIndexForIndex(I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method public getQueueHasMultipleContainers()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getQueueHasMultipleContainers()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getQueueItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getQueueItemIdAtIndex(I)J
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getIdAtIndex(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public getQueueItemIndex(J)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getQueueItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getRepeatMode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getRepeatMode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getRepeatablePlaybackItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getRepeatableItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getSavedPlaybackPosition()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getShuffleMode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getShuffleMode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getSourceContainerTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getSourceContainerTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getTargetedPlaybackFormat(J)Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->trackSelector:Lcom/apple/android/music/playback/player/PlayerTrackSelector;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->getTargetTrackFormat(J)Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-static {p0}, Lcom/apple/android/music/playback/player/PlaybackFormat;->fromFormat(Lcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public getVideoHeight()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoHeight:I

    .line 2
    .line 3
    return p0
.end method

.method public getVideoPixelAspectRatio()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoPixelAspectRatio:F

    .line 2
    .line 3
    return p0
.end method

.method public getVideoWidth()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoWidth:I

    .line 2
    .line 3
    return p0
.end method

.method public getVocalAttenuationLevel()F
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;->Companion:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;->isDeviceSupported()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getVocalAttenuationMode()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    move v1, v3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v1, v2

    .line 18
    :goto_0
    iget-object v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 19
    .line 20
    invoke-virtual {v4}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;->getState()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-nez v4, :cond_1

    .line 25
    .line 26
    move v2, v3

    .line 27
    :cond_1
    if-eqz v0, :cond_2

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getActiveAudioRenderer()Lcom/google/android/exoplayer2/Renderer;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    instance-of v0, p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    check-cast p0, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getVocalsAudioProcessor()Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-eqz p0, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->getLevel()F

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    const/4 p0, 0x0

    .line 55
    :goto_1
    return p0
.end method

.method public getVocalAttenuationMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->vocalAttenuationMode:I

    .line 2
    .line 3
    return p0
.end method

.method public getVocalAttenuationState()I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->updateVocalAttenuationStateProvider()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->vocalAttenuationStateProvider:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;->getState()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public getVolume()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->audioVolume:F

    .line 2
    .line 3
    return p0
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 10

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v8, 0x1

    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    :pswitch_0
    return v2

    .line 9
    :pswitch_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 26
    .line 27
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v3, Ljava/lang/Integer;

    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-interface {v2, p0, v3}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onVocalAttenuationModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return v8

    .line 40
    :pswitch_2
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Ljava/lang/Throwable;

    .line 43
    .line 44
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->onCacheScanCompleted(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    return v8

    .line 48
    :pswitch_3
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 49
    .line 50
    if-ne v0, v8, :cond_1

    .line 51
    .line 52
    move v2, v8

    .line 53
    :cond_1
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    .line 56
    .line 57
    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->onCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;Z)V

    .line 58
    .line 59
    .line 60
    return v8

    .line 61
    :pswitch_4
    iput-boolean v8, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->mediaAssetCacheUpdateWhenReady:Z

    .line 62
    .line 63
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->isEmpty()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_3

    .line 70
    .line 71
    new-instance v0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 72
    .line 73
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;-><init>()V

    .line 74
    .line 75
    .line 76
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 77
    .line 78
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->addAll(Ljava/util/Collection;)Z

    .line 79
    .line 80
    .line 81
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 82
    .line 83
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-eqz v3, :cond_2

    .line 92
    .line 93
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    check-cast v3, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 98
    .line 99
    invoke-interface {v3, v0}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onMediaAssetCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 104
    .line 105
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->clear()V

    .line 106
    .line 107
    .line 108
    :cond_3
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->mediaAssetCacheScanCompleted:Z

    .line 109
    .line 110
    if-eqz v0, :cond_5

    .line 111
    .line 112
    new-instance v0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 113
    .line 114
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;-><init>()V

    .line 115
    .line 116
    .line 117
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->scanMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 118
    .line 119
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->addAll(Ljava/util/Collection;)Z

    .line 120
    .line 121
    .line 122
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 123
    .line 124
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    if-eqz v3, :cond_4

    .line 133
    .line 134
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    check-cast v3, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 139
    .line 140
    invoke-interface {v3, v0}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onMediaAssetCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;)V

    .line 141
    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->scanMediaAssetCacheInfoList:Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 145
    .line 146
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;->clear()V

    .line 147
    .line 148
    .line 149
    :cond_5
    return v8

    .line 150
    :pswitch_5
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 151
    .line 152
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-eqz v1, :cond_6

    .line 161
    .line 162
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    check-cast v1, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 167
    .line 168
    iget v2, p1, Landroid/os/Message;->arg1:I

    .line 169
    .line 170
    iget v3, p1, Landroid/os/Message;->arg2:I

    .line 171
    .line 172
    invoke-interface {v1, v2, v3}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onDeviceWithLowerSampleRate(II)V

    .line 173
    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_6
    return v8

    .line 177
    :pswitch_6
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 178
    .line 179
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 180
    .line 181
    .line 182
    move-result-object v9

    .line 183
    :goto_4
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-eqz v0, :cond_7

    .line 188
    .line 189
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    check-cast v0, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 194
    .line 195
    iget-object v2, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;

    .line 198
    .line 199
    iget v3, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;->trackVariant:I

    .line 200
    .line 201
    move v5, v3

    .line 202
    iget-wide v3, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;->periodId:J

    .line 203
    .line 204
    move v6, v5

    .line 205
    iget-object v5, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;->oldFormat:Lcom/google/android/exoplayer2/Format;

    .line 206
    .line 207
    iget-object v2, v2, Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;->newFormat:Lcom/google/android/exoplayer2/Format;

    .line 208
    .line 209
    move v1, v6

    .line 210
    move-object v6, v2

    .line 211
    move v2, v1

    .line 212
    move-object v1, p0

    .line 213
    invoke-interface/range {v0 .. v6}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlaybackAudioVariantChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IJLcom/google/android/exoplayer2/Format;Lcom/google/android/exoplayer2/Format;)V

    .line 214
    .line 215
    .line 216
    goto :goto_4

    .line 217
    :cond_7
    return v8

    .line 218
    :pswitch_7
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 219
    .line 220
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    if-eqz v2, :cond_8

    .line 229
    .line 230
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 235
    .line 236
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 237
    .line 238
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;

    .line 239
    .line 240
    invoke-interface {v2, p0, v3}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlaybackModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V

    .line 241
    .line 242
    .line 243
    goto :goto_5

    .line 244
    :cond_8
    return v8

    .line 245
    :pswitch_8
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 246
    .line 247
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 251
    .line 252
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    if-eqz v2, :cond_9

    .line 261
    .line 262
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 267
    .line 268
    invoke-interface {v2, v0}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onDownloadEventData(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    goto :goto_6

    .line 272
    :cond_9
    return v8

    .line 273
    :pswitch_9
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 274
    .line 275
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 279
    .line 280
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 285
    .line 286
    .line 287
    move-result v2

    .line 288
    if-eqz v2, :cond_a

    .line 289
    .line 290
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 295
    .line 296
    invoke-interface {v2, v0}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlaybackEventData(Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    goto :goto_7

    .line 300
    :cond_a
    return v8

    .line 301
    :pswitch_a
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 302
    .line 303
    check-cast v0, Landroid/util/Pair;

    .line 304
    .line 305
    const/16 v2, 0x15

    .line 306
    .line 307
    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->reportError(Landroid/util/Pair;I)V

    .line 308
    .line 309
    .line 310
    return v8

    .line 311
    :pswitch_b
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 312
    .line 313
    check-cast v0, Landroid/util/Pair;

    .line 314
    .line 315
    const/16 v2, 0x14

    .line 316
    .line 317
    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->reportError(Landroid/util/Pair;I)V

    .line 318
    .line 319
    .line 320
    return v8

    .line 321
    :pswitch_c
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->resetQueue()V

    .line 322
    .line 323
    .line 324
    return v8

    .line 325
    :pswitch_d
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 326
    .line 327
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    if-eqz v2, :cond_b

    .line 336
    .line 337
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 342
    .line 343
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 344
    .line 345
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 346
    .line 347
    invoke-interface {v2, p0, v3}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V

    .line 348
    .line 349
    .line 350
    goto :goto_8

    .line 351
    :cond_b
    return v8

    .line 352
    :pswitch_e
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->timedTextOutput:Lcom/apple/android/music/playback/player/TimedTextOutput;

    .line 353
    .line 354
    if-eqz v0, :cond_c

    .line 355
    .line 356
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 357
    .line 358
    check-cast v1, Ljava/util/List;

    .line 359
    .line 360
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/player/TimedTextOutput;->onTimedText(Ljava/util/List;)V

    .line 361
    .line 362
    .line 363
    :cond_c
    return v8

    .line 364
    :pswitch_f
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 365
    .line 366
    check-cast v0, Ljava/util/Set;

    .line 367
    .line 368
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 369
    .line 370
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 371
    .line 372
    .line 373
    move-result-object v2

    .line 374
    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 375
    .line 376
    .line 377
    move-result v3

    .line 378
    if-eqz v3, :cond_d

    .line 379
    .line 380
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v3

    .line 384
    check-cast v3, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 385
    .line 386
    invoke-interface {v3, p0, v0}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onAvailableTracksChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/Set;)V

    .line 387
    .line 388
    .line 389
    goto :goto_9

    .line 390
    :cond_d
    return v8

    .line 391
    :pswitch_10
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 392
    .line 393
    move-object v6, v0

    .line 394
    check-cast v6, Landroid/util/Pair;

    .line 395
    .line 396
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 397
    .line 398
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 399
    .line 400
    .line 401
    move-result-object v7

    .line 402
    :goto_a
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 403
    .line 404
    .line 405
    move-result v0

    .line 406
    if-eqz v0, :cond_e

    .line 407
    .line 408
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    check-cast v0, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 413
    .line 414
    iget-object v2, v6, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 415
    .line 416
    check-cast v2, Ljava/lang/Long;

    .line 417
    .line 418
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 419
    .line 420
    .line 421
    move-result-wide v2

    .line 422
    iget-object v4, v6, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 423
    .line 424
    check-cast v4, Ljava/lang/Long;

    .line 425
    .line 426
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 427
    .line 428
    .line 429
    move-result-wide v4

    .line 430
    move-object v1, p0

    .line 431
    invoke-interface/range {v0 .. v5}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onSeekEnd(Lcom/apple/android/music/playback/player/MediaPlayer;JJ)V

    .line 432
    .line 433
    .line 434
    goto :goto_a

    .line 435
    :cond_e
    return v8

    .line 436
    :pswitch_11
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 437
    .line 438
    move-object v6, v0

    .line 439
    check-cast v6, Landroid/util/Pair;

    .line 440
    .line 441
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 442
    .line 443
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 444
    .line 445
    .line 446
    move-result-object v7

    .line 447
    :goto_b
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 448
    .line 449
    .line 450
    move-result v0

    .line 451
    if-eqz v0, :cond_f

    .line 452
    .line 453
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v0

    .line 457
    check-cast v0, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 458
    .line 459
    iget-object v2, v6, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 460
    .line 461
    check-cast v2, Ljava/lang/Long;

    .line 462
    .line 463
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 464
    .line 465
    .line 466
    move-result-wide v2

    .line 467
    iget-object v4, v6, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 468
    .line 469
    check-cast v4, Ljava/lang/Long;

    .line 470
    .line 471
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 472
    .line 473
    .line 474
    move-result-wide v4

    .line 475
    move-object v1, p0

    .line 476
    invoke-interface/range {v0 .. v5}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onSeekBegin(Lcom/apple/android/music/playback/player/MediaPlayer;JJ)V

    .line 477
    .line 478
    .line 479
    goto :goto_b

    .line 480
    :cond_f
    return v8

    .line 481
    :pswitch_12
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 482
    .line 483
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 484
    .line 485
    .line 486
    move-result-object v0

    .line 487
    :goto_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 488
    .line 489
    .line 490
    move-result v2

    .line 491
    if-eqz v2, :cond_10

    .line 492
    .line 493
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v2

    .line 497
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 498
    .line 499
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 500
    .line 501
    iget v4, p1, Landroid/os/Message;->arg2:I

    .line 502
    .line 503
    iget-object v5, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 504
    .line 505
    check-cast v5, Ljava/lang/Float;

    .line 506
    .line 507
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 508
    .line 509
    .line 510
    move-result v5

    .line 511
    invoke-interface {v2, p0, v3, v4, v5}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onVideoSizeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IIF)V

    .line 512
    .line 513
    .line 514
    goto :goto_c

    .line 515
    :cond_10
    return v8

    .line 516
    :pswitch_13
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 517
    .line 518
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    :goto_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 523
    .line 524
    .line 525
    move-result v2

    .line 526
    if-eqz v2, :cond_11

    .line 527
    .line 528
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object v2

    .line 532
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 533
    .line 534
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 535
    .line 536
    check-cast v3, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 537
    .line 538
    invoke-interface {v2, p0, v3}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onMetadataUpdated(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 539
    .line 540
    .line 541
    goto :goto_d

    .line 542
    :cond_11
    return v8

    .line 543
    :pswitch_14
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 544
    .line 545
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    :goto_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 550
    .line 551
    .line 552
    move-result v2

    .line 553
    if-eqz v2, :cond_12

    .line 554
    .line 555
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v2

    .line 559
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 560
    .line 561
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 562
    .line 563
    check-cast v3, Ljava/util/List;

    .line 564
    .line 565
    invoke-interface {v2, p0, v3}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlaybackMetadataChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/List;)V

    .line 566
    .line 567
    .line 568
    goto :goto_e

    .line 569
    :cond_12
    return v8

    .line 570
    :pswitch_15
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 571
    .line 572
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 573
    .line 574
    .line 575
    move-result-object v0

    .line 576
    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 577
    .line 578
    .line 579
    move-result v2

    .line 580
    if-eqz v2, :cond_13

    .line 581
    .line 582
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 583
    .line 584
    .line 585
    move-result-object v2

    .line 586
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 587
    .line 588
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 589
    .line 590
    check-cast v3, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 591
    .line 592
    invoke-static {p1}, Lcom/apple/android/music/playback/util/HandlerUtil;->unpackLongFromMessageArgs(Landroid/os/Message;)J

    .line 593
    .line 594
    .line 595
    move-result-wide v4

    .line 596
    invoke-interface {v2, p0, v3, v4, v5}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onItemEnded(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V

    .line 597
    .line 598
    .line 599
    goto :goto_f

    .line 600
    :cond_13
    return v8

    .line 601
    :pswitch_16
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 602
    .line 603
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 604
    .line 605
    .line 606
    move-result-object v0

    .line 607
    :goto_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 608
    .line 609
    .line 610
    move-result v2

    .line 611
    if-eqz v2, :cond_14

    .line 612
    .line 613
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 614
    .line 615
    .line 616
    move-result-object v2

    .line 617
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 618
    .line 619
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 620
    .line 621
    invoke-interface {v2, p0, v3}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V

    .line 622
    .line 623
    .line 624
    goto :goto_10

    .line 625
    :cond_14
    return v8

    .line 626
    :pswitch_17
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 627
    .line 628
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 629
    .line 630
    .line 631
    move-result-object v0

    .line 632
    :goto_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 633
    .line 634
    .line 635
    move-result v2

    .line 636
    if-eqz v2, :cond_15

    .line 637
    .line 638
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 639
    .line 640
    .line 641
    move-result-object v2

    .line 642
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 643
    .line 644
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 645
    .line 646
    invoke-interface {v2, p0, v3}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V

    .line 647
    .line 648
    .line 649
    goto :goto_11

    .line 650
    :cond_15
    return v8

    .line 651
    :pswitch_18
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 652
    .line 653
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 654
    .line 655
    .line 656
    move-result-object v0

    .line 657
    :goto_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 658
    .line 659
    .line 660
    move-result v2

    .line 661
    if-eqz v2, :cond_16

    .line 662
    .line 663
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    move-result-object v2

    .line 667
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 668
    .line 669
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 670
    .line 671
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;

    .line 672
    .line 673
    invoke-interface {v2, p0, v3}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V

    .line 674
    .line 675
    .line 676
    goto :goto_12

    .line 677
    :cond_16
    return v8

    .line 678
    :pswitch_19
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 679
    .line 680
    check-cast v0, Ljava/util/List;

    .line 681
    .line 682
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 683
    .line 684
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 685
    .line 686
    .line 687
    move-result-object v2

    .line 688
    :goto_13
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 689
    .line 690
    .line 691
    move-result v3

    .line 692
    if-eqz v3, :cond_17

    .line 693
    .line 694
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 695
    .line 696
    .line 697
    move-result-object v3

    .line 698
    check-cast v3, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 699
    .line 700
    invoke-interface {v3, p0, v0}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlaybackQueueChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/List;)V

    .line 701
    .line 702
    .line 703
    goto :goto_13

    .line 704
    :cond_17
    return v8

    .line 705
    :pswitch_1a
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 706
    .line 707
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 708
    .line 709
    .line 710
    move-result-object v0

    .line 711
    :goto_14
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 712
    .line 713
    .line 714
    move-result v3

    .line 715
    if-eqz v3, :cond_19

    .line 716
    .line 717
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 718
    .line 719
    .line 720
    move-result-object v3

    .line 721
    check-cast v3, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 722
    .line 723
    iget v4, p1, Landroid/os/Message;->arg1:I

    .line 724
    .line 725
    if-ne v4, v8, :cond_18

    .line 726
    .line 727
    move v4, v8

    .line 728
    goto :goto_15

    .line 729
    :cond_18
    move v4, v2

    .line 730
    :goto_15
    invoke-interface {v3, p0, v4}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onBufferingStateChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Z)V

    .line 731
    .line 732
    .line 733
    goto :goto_14

    .line 734
    :cond_19
    return v8

    .line 735
    :pswitch_1b
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 736
    .line 737
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 738
    .line 739
    .line 740
    move-result-object v0

    .line 741
    :goto_16
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 742
    .line 743
    .line 744
    move-result v2

    .line 745
    if-eqz v2, :cond_1a

    .line 746
    .line 747
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 748
    .line 749
    .line 750
    move-result-object v2

    .line 751
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 752
    .line 753
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 754
    .line 755
    iget v4, p1, Landroid/os/Message;->arg2:I

    .line 756
    .line 757
    invoke-interface {v2, p0, v3, v4}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlaybackIndexChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V

    .line 758
    .line 759
    .line 760
    goto :goto_16

    .line 761
    :cond_1a
    return v8

    .line 762
    :pswitch_1c
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 763
    .line 764
    check-cast v0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 765
    .line 766
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 767
    .line 768
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 769
    .line 770
    .line 771
    move-result-object v2

    .line 772
    :goto_17
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 773
    .line 774
    .line 775
    move-result v3

    .line 776
    if-eqz v3, :cond_1b

    .line 777
    .line 778
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 779
    .line 780
    .line 781
    move-result-object v3

    .line 782
    check-cast v3, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 783
    .line 784
    invoke-interface {v3, p0, v0}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlayerError(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/MediaPlayerException;)V

    .line 785
    .line 786
    .line 787
    goto :goto_17

    .line 788
    :cond_1b
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 789
    .line 790
    .line 791
    move-result-object v2

    .line 792
    instance-of v2, v2, Lcom/apple/android/music/playback/model/PlaybackLeaseException;

    .line 793
    .line 794
    if-nez v2, :cond_1c

    .line 795
    .line 796
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->isAccountStatusError(Lcom/apple/android/music/playback/model/MediaPlayerException;)Z

    .line 797
    .line 798
    .line 799
    move-result v0

    .line 800
    if-eqz v0, :cond_1d

    .line 801
    .line 802
    :cond_1c
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->stop()V

    .line 803
    .line 804
    .line 805
    :cond_1d
    return v8

    .line 806
    :pswitch_1d
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 807
    .line 808
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 809
    .line 810
    .line 811
    move-result-object v0

    .line 812
    :goto_18
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 813
    .line 814
    .line 815
    move-result v2

    .line 816
    if-eqz v2, :cond_1e

    .line 817
    .line 818
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 819
    .line 820
    .line 821
    move-result-object v2

    .line 822
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 823
    .line 824
    invoke-interface {v2, p0}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlaybackStateUpdated(Lcom/apple/android/music/playback/player/MediaPlayer;)V

    .line 825
    .line 826
    .line 827
    goto :goto_18

    .line 828
    :cond_1e
    return v8

    .line 829
    :pswitch_1e
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 830
    .line 831
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 832
    .line 833
    .line 834
    move-result-object v0

    .line 835
    :goto_19
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 836
    .line 837
    .line 838
    move-result v2

    .line 839
    if-eqz v2, :cond_1f

    .line 840
    .line 841
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 842
    .line 843
    .line 844
    move-result-object v2

    .line 845
    check-cast v2, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 846
    .line 847
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 848
    .line 849
    iget v4, p1, Landroid/os/Message;->arg2:I

    .line 850
    .line 851
    invoke-interface {v2, p0, v3, v4}, Lcom/apple/android/music/playback/player/MediaPlayer$Listener;->onPlaybackStateChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V

    .line 852
    .line 853
    .line 854
    goto :goto_19

    .line 855
    :cond_1f
    return v8

    .line 856
    nop

    .line 857
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_0
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public isBuffering()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public isLiveStream()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowDynamic:Z

    .line 2
    .line 3
    return p0
.end method

.method public moveQueueItemWithId(JJI)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface/range {p0 .. p5}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->moveItemWithId(JJI)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAssetRequestComplete(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onAssetRequestError(Lcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/io/IOException;)V
    .locals 2

    .line 1
    instance-of p1, p2, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    check-cast p2, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/ErrorConditionException;->getErrorCode()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/16 v0, 0xeba

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    if-eq p1, v0, :cond_0

    .line 15
    .line 16
    new-instance p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-direct {p1, v0, p2}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 23
    .line 24
    invoke-virtual {p0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    new-instance p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 33
    .line 34
    const/4 v0, 0x6

    .line 35
    invoke-direct {p1, v0, p2}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    const-string v0, "itemId"

    .line 39
    .line 40
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p1, v0, p2}, Lcom/apple/android/music/playback/model/MediaPlayerException;->setParams(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 48
    .line 49
    invoke-virtual {p0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 54
    .line 55
    .line 56
    :cond_1
    return-void
.end method

.method public onAudioDecoderInitialized(Ljava/lang/String;JJ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackEventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p5}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onRendererStreamChanged(Ljava/lang/String;JJ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAudioDisabled(Lcom/google/android/exoplayer2/decoder/DecoderCounters;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onAudioEnabled(Lcom/google/android/exoplayer2/decoder/DecoderCounters;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onAudioInputFormatChanged(Ljava/lang/Object;Lcom/google/android/exoplayer2/Format;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->sendAudioFormatChangeEvent(Ljava/lang/Object;Lcom/google/android/exoplayer2/Format;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onAudioSessionId(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onAudioSinkUnderrun(IJJ)V
    .locals 0

    .line 1
    return-void
.end method

.method public onDeviceWithLowerSampleRate(II)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x1c

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1, p2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onDroppedFrames(IJ)V
    .locals 0

    .line 1
    return-void
.end method

.method public onFilledFirstDecodedBuffer()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackEventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onFilledFirstDecodedBuffer()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onIsPlayingChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public onLeaseAcquired()V
    .locals 0

    .line 1
    return-void
.end method

.method public onLeaseErrorCondition(ILjava/lang/String;)V
    .locals 4
    .param p1    # I
        .annotation build Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$ErrorCode;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    filled-new-array {v0, p2}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "onLeaseErrorCondition() errorCode: %d, errorMessage: %s"

    .line 10
    .line 11
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    if-eq p1, v0, :cond_4

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    if-eq p1, v0, :cond_4

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    if-eq p1, v1, :cond_3

    .line 22
    .line 23
    const/4 v1, 0x5

    .line 24
    const-string v2, "ERROR MSG: "

    .line 25
    .line 26
    if-eq p1, v1, :cond_2

    .line 27
    .line 28
    const/4 v1, 0x7

    .line 29
    if-eq p1, v1, :cond_1

    .line 30
    .line 31
    const/16 v1, 0x8

    .line 32
    .line 33
    if-eq p1, v1, :cond_0

    .line 34
    .line 35
    new-instance v1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 36
    .line 37
    new-instance v3, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 38
    .line 39
    invoke-static {v2, p2}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-direct {v3, p2, p1}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;I)V

    .line 44
    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    invoke-direct {v1, p1, v3}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 51
    .line 52
    invoke-virtual {p0, v0, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_0
    new-instance p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 61
    .line 62
    new-instance v1, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 63
    .line 64
    invoke-static {v2, p2}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    const/16 v2, 0x7f2

    .line 69
    .line 70
    invoke-direct {v1, p2, v2}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;I)V

    .line 71
    .line 72
    .line 73
    const/16 p2, 0xb

    .line 74
    .line 75
    invoke-direct {p1, p2, v1}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 79
    .line 80
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_1
    new-instance v1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 89
    .line 90
    new-instance v3, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 91
    .line 92
    invoke-static {v2, p2}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-direct {v3, p2, p1}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;I)V

    .line 97
    .line 98
    .line 99
    const/4 p1, 0x6

    .line 100
    invoke-direct {v1, p1, v3}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 104
    .line 105
    invoke-virtual {p0, v0, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_2
    new-instance v1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 114
    .line 115
    new-instance v3, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 116
    .line 117
    invoke-static {v2, p2}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-direct {v3, p2, p1}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;I)V

    .line 122
    .line 123
    .line 124
    const/16 p1, 0xa

    .line 125
    .line 126
    invoke-direct {v1, p1, v3}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 127
    .line 128
    .line 129
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 130
    .line 131
    invoke-virtual {p0, v0, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getPlaybackState()I

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getPlaybackState()I

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    const/4 p2, 0x1

    .line 147
    if-ne p1, p2, :cond_4

    .line 148
    .line 149
    new-instance p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 150
    .line 151
    new-instance p2, Lcom/apple/android/music/playback/model/PlaybackLeaseException;

    .line 152
    .line 153
    const-string v2, "Lease acquisition failed"

    .line 154
    .line 155
    invoke-direct {p2, v2}, Lcom/apple/android/music/playback/model/PlaybackLeaseException;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-direct {p1, v1, p2}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 159
    .line 160
    .line 161
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 162
    .line 163
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 168
    .line 169
    .line 170
    :cond_4
    return-void
.end method

.method public onLoadingChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public onMediaAssetCacheScanCompleted(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x1f

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onMediaAssetCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetInfo;Lcom/apple/android/music/playback/model/AudioQuality;ZZ)V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3}, Lcom/apple/android/music/playback/model/MediaAssetCacheInfo;-><init>(Lcom/apple/android/music/playback/model/MediaAssetInfo;Lcom/apple/android/music/playback/model/AudioQuality;Z)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    const/16 p2, 0x1e

    .line 10
    .line 11
    invoke-virtual {p0, p2, p4, p1, v0}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onPlaybackMetadataUpdated(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/metadata/MetadataItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0xb

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onPlaybackModeChange(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x1a

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onPlaybackParametersChanged(Lcom/google/android/exoplayer2/PlaybackParameters;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackQueueChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 4

    .line 1
    const/4 v0, 0x7

    .line 2
    if-ne p2, v0, :cond_0

    .line 3
    .line 4
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->preCreateStationPosition:J

    .line 5
    .line 6
    const-wide/16 v2, -0x1

    .line 7
    .line 8
    cmp-long p2, v0, v2

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 13
    .line 14
    iput-wide v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->preCreateStationPosition:J

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentPosition()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 22
    .line 23
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 24
    .line 25
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->notifyItemEnded(Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->preparePlayer()V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 32
    .line 33
    const/4 v0, 0x6

    .line 34
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p2, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->lastExceptionInfo:Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;

    .line 47
    .line 48
    return-void
.end method

.method public onPlaybackQueueError(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    invoke-direct {p1, v0, p2}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onPlaybackQueueItemMetadataChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 4

    .line 1
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 6
    .line 7
    cmp-long v0, v0, v2

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 22
    .line 23
    const/16 p1, 0xc

    .line 24
    .line 25
    invoke-virtual {p0, p1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public onPlaybackQueueItemProviderError(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 4
    .line 5
    const/4 p2, 0x3

    .line 6
    invoke-direct {p1, p2, p3}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p2, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 p1, 0x7

    .line 4
    invoke-virtual {p0, p1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onPlaybackQueueTimelineInvalidated(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackQueueUpdated(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V
    .locals 7

    .line 1
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;->getInsertionType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;->updateType()Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-interface {p1, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getIdAtIndex(I)J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    const/4 v4, -0x1

    .line 18
    if-ne v1, v4, :cond_0

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    iput-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 22
    .line 23
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 24
    .line 25
    invoke-interface {p2}, Lcom/google/android/exoplayer2/Player;->stop()V

    .line 26
    .line 27
    .line 28
    sget-object p2, Lcom/google/android/exoplayer2/Timeline;->EMPTY:Lcom/google/android/exoplayer2/Timeline;

    .line 29
    .line 30
    invoke-direct {p0, p2, v4}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->handlePlaybackWindowIndexChange(Lcom/google/android/exoplayer2/Timeline;I)V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_1

    .line 34
    .line 35
    :cond_0
    const/4 v4, 0x7

    .line 36
    if-ne v0, v4, :cond_2

    .line 37
    .line 38
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->preCreateStationPosition:J

    .line 39
    .line 40
    const-wide/16 v4, -0x1

    .line 41
    .line 42
    cmp-long p2, v0, v4

    .line 43
    .line 44
    if-eqz p2, :cond_1

    .line 45
    .line 46
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 47
    .line 48
    iput-wide v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->preCreateStationPosition:J

    .line 49
    .line 50
    :cond_1
    iput-wide v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 51
    .line 52
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 53
    .line 54
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenQueuePrepared:Z

    .line 55
    .line 56
    invoke-interface {p2, v0}, Lcom/google/android/exoplayer2/Player;->setPlayWhenReady(Z)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    const/16 v4, 0x8

    .line 61
    .line 62
    if-ne v0, v4, :cond_5

    .line 63
    .line 64
    iput-wide v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 65
    .line 66
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 67
    .line 68
    invoke-interface {p2}, Lcom/google/android/exoplayer2/Player;->isPlaying()Z

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    if-eqz p2, :cond_3

    .line 73
    .line 74
    iget-boolean p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenQueuePrepared:Z

    .line 75
    .line 76
    if-eqz p2, :cond_3

    .line 77
    .line 78
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 79
    .line 80
    invoke-interface {v0, p2}, Lcom/google/android/exoplayer2/Player;->setPlayWhenReady(Z)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 85
    .line 86
    invoke-interface {p2}, Lcom/google/android/exoplayer2/Player;->isPlaying()Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-nez p2, :cond_4

    .line 91
    .line 92
    iget-boolean p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenQueuePrepared:Z

    .line 93
    .line 94
    if-nez p2, :cond_4

    .line 95
    .line 96
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 97
    .line 98
    invoke-interface {v0, p2}, Lcom/google/android/exoplayer2/Player;->setPlayWhenReady(Z)V

    .line 99
    .line 100
    .line 101
    :cond_4
    :goto_0
    :try_start_0
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 102
    .line 103
    invoke-interface {p2}, Lcom/google/android/exoplayer2/Player;->getCurrentPosition()J

    .line 104
    .line 105
    .line 106
    move-result-wide v0

    .line 107
    invoke-interface {p2, v0, v1}, Lcom/google/android/exoplayer2/Player;->seekTo(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :catch_0
    move-exception p2

    .line 112
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_5
    const/16 v4, 0x9

    .line 117
    .line 118
    if-eq v0, v4, :cond_6

    .line 119
    .line 120
    iget-wide v5, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 121
    .line 122
    cmp-long v2, v2, v5

    .line 123
    .line 124
    if-eqz v2, :cond_6

    .line 125
    .line 126
    if-ltz v1, :cond_6

    .line 127
    .line 128
    iget v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowCount:I

    .line 129
    .line 130
    if-ge v1, v2, :cond_6

    .line 131
    .line 132
    :try_start_1
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 133
    .line 134
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekPosition:J

    .line 135
    .line 136
    invoke-interface {p2, v1, v2, v3}, Lcom/google/android/exoplayer2/Player;->seekTo(IJ)V
    :try_end_1
    .catch Lcom/google/android/exoplayer2/IllegalSeekPositionException; {:try_start_1 .. :try_end_1} :catch_1

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_6
    if-ne v0, v4, :cond_7

    .line 141
    .line 142
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 143
    .line 144
    invoke-interface {p2}, Lcom/google/android/exoplayer2/Player;->invalidateNonPlayingMediaPeriodQueue()V

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_7
    sget-object v0, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;->ITEM_AUDIO_QUALITY_CHANGED:Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;

    .line 149
    .line 150
    if-ne p2, v0, :cond_8

    .line 151
    .line 152
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 153
    .line 154
    invoke-interface {p2}, Lcom/google/android/exoplayer2/Player;->invalidateMediaPeriodQueue()V

    .line 155
    .line 156
    .line 157
    :catch_1
    :cond_8
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 158
    .line 159
    const/4 p2, 0x6

    .line 160
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {p0, p2, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 169
    .line 170
    .line 171
    return-void
.end method

.method public onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x8

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, p1, p2, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x9

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, p1, p2, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onPlaybackSuppressionReasonChanged(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlayerError(Lcom/google/android/exoplayer2/ExoPlaybackException;)V
    .locals 11

    .line 1
    iget v0, p1, Lcom/google/android/exoplayer2/ExoPlaybackException;->type:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Player;->getCurrentPosition()J

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Player;->getCurrentPosition()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->onPlayerErrorPosition:J

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v0, v1

    .line 29
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentMediaAssetInfo()Landroid/os/Bundle;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    const-string v3, "source"

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    const-string v3, "url"

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    :cond_1
    iget-boolean v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemHasPlayed:Z

    .line 46
    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 50
    .line 51
    const-wide/16 v5, -0x1

    .line 52
    .line 53
    cmp-long v3, v3, v5

    .line 54
    .line 55
    if-nez v3, :cond_2

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentPosition()J

    .line 58
    .line 59
    .line 60
    move-result-wide v3

    .line 61
    iput-wide v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 62
    .line 63
    :cond_2
    iget v3, p1, Lcom/google/android/exoplayer2/ExoPlaybackException;->type:I

    .line 64
    .line 65
    const/4 v4, 0x0

    .line 66
    const/4 v5, 0x1

    .line 67
    if-eqz v3, :cond_c

    .line 68
    .line 69
    const/4 v6, 0x2

    .line 70
    if-eq v3, v5, :cond_4

    .line 71
    .line 72
    if-eq v3, v6, :cond_3

    .line 73
    .line 74
    move-object p1, v1

    .line 75
    :goto_1
    move v3, v4

    .line 76
    goto/16 :goto_c

    .line 77
    .line 78
    :cond_3
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/ExoPlaybackException;->getUnexpectedException()Ljava/lang/RuntimeException;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    goto :goto_1

    .line 83
    :cond_4
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/ExoPlaybackException;->getRendererException()Ljava/lang/Exception;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    if-eqz v0, :cond_7

    .line 92
    .line 93
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrl()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    if-eqz v7, :cond_5

    .line 98
    .line 99
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrl()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    invoke-static {v7}, Landroid/webkit/URLUtil;->isFileUrl(Ljava/lang/String;)Z

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    goto :goto_2

    .line 108
    :cond_5
    move-object v7, v1

    .line 109
    move v8, v4

    .line 110
    :goto_2
    if-eqz v8, :cond_6

    .line 111
    .line 112
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrl()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    :cond_6
    new-instance v9, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v3, " assetUrl "

    .line 124
    .line 125
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v3, " playbackId "

    .line 132
    .line 133
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v3, " is playable "

    .line 144
    .line 145
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isPlayableContent()Z

    .line 149
    .line 150
    .line 151
    move-result v3

    .line 152
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    goto :goto_3

    .line 160
    :cond_7
    move v8, v4

    .line 161
    :goto_3
    instance-of v7, p1, Lcom/apple/android/music/playback/model/DrmException;

    .line 162
    .line 163
    if-nez v7, :cond_a

    .line 164
    .line 165
    instance-of v9, p1, Lcom/google/android/exoplayer2/drm/DrmSession$DrmSessionException;

    .line 166
    .line 167
    if-eqz v9, :cond_8

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_8
    instance-of v7, p1, Lcom/apple/android/music/playback/model/AudioRendererException;

    .line 171
    .line 172
    if-eqz v7, :cond_9

    .line 173
    .line 174
    move-object v7, p1

    .line 175
    check-cast v7, Lcom/apple/android/music/playback/model/AudioRendererException;

    .line 176
    .line 177
    invoke-virtual {v7}, Lcom/apple/android/music/playback/model/AudioRendererException;->getErrorCode()I

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    new-instance v9, Ljava/lang/StringBuilder;

    .line 182
    .line 183
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    const-string v3, " error code "

    .line 190
    .line 191
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    iget-object v7, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 202
    .line 203
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 204
    .line 205
    .line 206
    move-result-object v8

    .line 207
    invoke-static {v3, v8}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    const/16 v8, 0x15

    .line 212
    .line 213
    invoke-virtual {v7, v8, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-virtual {v3}, Landroid/os/Message;->sendToTarget()V

    .line 218
    .line 219
    .line 220
    :cond_9
    move v3, v4

    .line 221
    goto :goto_5

    .line 222
    :cond_a
    :goto_4
    if-eqz v7, :cond_b

    .line 223
    .line 224
    if-eqz v0, :cond_b

    .line 225
    .line 226
    move-object v7, p1

    .line 227
    check-cast v7, Lcom/apple/android/music/playback/model/DrmException;

    .line 228
    .line 229
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 230
    .line 231
    .line 232
    move-result-wide v9

    .line 233
    invoke-virtual {v7, v9, v10}, Lcom/apple/android/music/playback/model/DrmException;->setItemPersistentId(J)V

    .line 234
    .line 235
    .line 236
    :cond_b
    iget-object v7, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 237
    .line 238
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 239
    .line 240
    .line 241
    move-result-object v8

    .line 242
    invoke-static {v3, v8}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    const/16 v8, 0x14

    .line 247
    .line 248
    invoke-virtual {v7, v8, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    invoke-virtual {v3}, Landroid/os/Message;->sendToTarget()V

    .line 253
    .line 254
    .line 255
    move v3, v6

    .line 256
    :goto_5
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->removeCache(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V

    .line 257
    .line 258
    .line 259
    if-eq v3, v6, :cond_19

    .line 260
    .line 261
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->maybeSkipToNextAsset()V

    .line 262
    .line 263
    .line 264
    goto/16 :goto_c

    .line 265
    .line 266
    :cond_c
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/ExoPlaybackException;->getSourceException()Ljava/io/IOException;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    if-eqz p1, :cond_d

    .line 271
    .line 272
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    goto :goto_6

    .line 277
    :cond_d
    move-object v3, v1

    .line 278
    :goto_6
    if-eqz v3, :cond_e

    .line 279
    .line 280
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 281
    .line 282
    .line 283
    move-result-object v6

    .line 284
    goto :goto_7

    .line 285
    :cond_e
    move-object v6, v1

    .line 286
    :goto_7
    invoke-static {p1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->isBehindLiveWindowException(Ljava/lang/Throwable;)Z

    .line 287
    .line 288
    .line 289
    move-result v7

    .line 290
    if-eqz v7, :cond_f

    .line 291
    .line 292
    iget-boolean v7, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenReady:Z

    .line 293
    .line 294
    if-eqz v7, :cond_f

    .line 295
    .line 296
    iput-boolean v5, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenQueuePrepared:Z

    .line 297
    .line 298
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->preparePlayer()V

    .line 299
    .line 300
    .line 301
    return-void

    .line 302
    :cond_f
    instance-of v7, p1, Lcom/google/android/exoplayer2/appleextersion/CorruptedFileException;

    .line 303
    .line 304
    if-eqz v7, :cond_10

    .line 305
    .line 306
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->removeCache(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V

    .line 307
    .line 308
    .line 309
    :cond_10
    instance-of v7, p1, Lcom/google/android/exoplayer2/upstream/HttpDataSource$InvalidResponseCodeException;

    .line 310
    .line 311
    if-eqz v7, :cond_11

    .line 312
    .line 313
    move-object v7, p1

    .line 314
    check-cast v7, Lcom/google/android/exoplayer2/upstream/HttpDataSource$InvalidResponseCodeException;

    .line 315
    .line 316
    iget v7, v7, Lcom/google/android/exoplayer2/upstream/HttpDataSource$InvalidResponseCodeException;->responseCode:I

    .line 317
    .line 318
    const/16 v8, 0x1a0

    .line 319
    .line 320
    if-ne v7, v8, :cond_11

    .line 321
    .line 322
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->removeCache(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V

    .line 323
    .line 324
    .line 325
    :cond_11
    instance-of v0, p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 326
    .line 327
    if-eqz v0, :cond_12

    .line 328
    .line 329
    move-object v0, p1

    .line 330
    check-cast v0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 331
    .line 332
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    const/16 v7, 0x8

    .line 337
    .line 338
    if-ne v0, v7, :cond_12

    .line 339
    .line 340
    goto :goto_8

    .line 341
    :cond_12
    move v7, v5

    .line 342
    :goto_8
    instance-of v0, p1, Lcom/apple/android/music/playback/model/UnhandledDialogException;

    .line 343
    .line 344
    if-eqz v0, :cond_13

    .line 345
    .line 346
    const/16 v7, 0xd

    .line 347
    .line 348
    :cond_13
    instance-of v0, p1, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 349
    .line 350
    const/16 v8, 0xe

    .line 351
    .line 352
    if-nez v0, :cond_14

    .line 353
    .line 354
    instance-of v0, p1, Lcom/apple/android/music/playback/model/MediaAssetNotFoundException;

    .line 355
    .line 356
    if-nez v0, :cond_14

    .line 357
    .line 358
    instance-of v0, p1, Ljava/net/SocketTimeoutException;

    .line 359
    .line 360
    if-nez v0, :cond_14

    .line 361
    .line 362
    instance-of v0, v3, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    .line 363
    .line 364
    if-nez v0, :cond_14

    .line 365
    .line 366
    instance-of v0, p1, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    .line 367
    .line 368
    if-eqz v0, :cond_17

    .line 369
    .line 370
    :cond_14
    if-eqz v6, :cond_16

    .line 371
    .line 372
    move-object p1, v6

    .line 373
    check-cast p1, Ljava/lang/Exception;

    .line 374
    .line 375
    :cond_15
    :goto_9
    move v7, v8

    .line 376
    goto :goto_a

    .line 377
    :cond_16
    if-eqz v3, :cond_15

    .line 378
    .line 379
    move-object p1, v3

    .line 380
    check-cast p1, Ljava/lang/Exception;

    .line 381
    .line 382
    goto :goto_9

    .line 383
    :cond_17
    :goto_a
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    instance-of v0, p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 393
    .line 394
    if-eqz v0, :cond_18

    .line 395
    .line 396
    instance-of v0, v3, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    .line 397
    .line 398
    if-eqz v0, :cond_18

    .line 399
    .line 400
    move v3, v8

    .line 401
    goto :goto_b

    .line 402
    :cond_18
    move v3, v7

    .line 403
    :goto_b
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 404
    .line 405
    invoke-static {p1, v3, v0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->shouldSkipToNextItem(Ljava/lang/Exception;ILcom/apple/android/music/playback/player/MediaPlayerContext;)Z

    .line 406
    .line 407
    .line 408
    move-result v0

    .line 409
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 410
    .line 411
    .line 412
    move-result-object v6

    .line 413
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 414
    .line 415
    .line 416
    move-result-object v7

    .line 417
    filled-new-array {v6, p1, v7}, [Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v6

    .line 421
    const-string v7, "shouldSkipToNext: %b, cause: %s, type: %d"

    .line 422
    .line 423
    invoke-static {v7, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    if-eqz v0, :cond_19

    .line 427
    .line 428
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 429
    .line 430
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    invoke-interface {v0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isThirdPartyAccountValid()Z

    .line 435
    .line 436
    .line 437
    move-result v0

    .line 438
    if-eqz v0, :cond_19

    .line 439
    .line 440
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->maybeSkipToNextAsset()V

    .line 441
    .line 442
    .line 443
    :cond_19
    :goto_c
    if-eqz p1, :cond_1e

    .line 444
    .line 445
    instance-of v0, p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 446
    .line 447
    if-eqz v0, :cond_1a

    .line 448
    .line 449
    move-object v0, p1

    .line 450
    check-cast v0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 451
    .line 452
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getCanSuppressSequential()Z

    .line 453
    .line 454
    .line 455
    move-result v0

    .line 456
    if-nez v0, :cond_1a

    .line 457
    .line 458
    iput-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->lastExceptionInfo:Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;

    .line 459
    .line 460
    :cond_1a
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 461
    .line 462
    .line 463
    move-result-wide v6

    .line 464
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->lastExceptionInfo:Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;

    .line 465
    .line 466
    if-eqz v0, :cond_1b

    .line 467
    .line 468
    invoke-virtual {v0, p1, v6, v7}, Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;->isDuplicate(Ljava/lang/Exception;J)Z

    .line 469
    .line 470
    .line 471
    move-result v0

    .line 472
    if-eqz v0, :cond_1b

    .line 473
    .line 474
    goto :goto_d

    .line 475
    :cond_1b
    move v4, v5

    .line 476
    :goto_d
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->lastExceptionInfo:Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;

    .line 477
    .line 478
    if-eqz v0, :cond_1c

    .line 479
    .line 480
    iget-object v1, v0, Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;->exception:Ljava/lang/Exception;

    .line 481
    .line 482
    :cond_1c
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    if-eqz v4, :cond_1d

    .line 486
    .line 487
    invoke-direct {p0, v3, p1, v2}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->sendNotifyPlayerError(ILjava/lang/Exception;Landroid/os/Bundle;)V

    .line 488
    .line 489
    .line 490
    :cond_1d
    new-instance v0, Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;

    .line 491
    .line 492
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 493
    .line 494
    .line 495
    move-result-wide v1

    .line 496
    invoke-direct {v0, p1, v1, v2}, Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;-><init>(Ljava/lang/Exception;J)V

    .line 497
    .line 498
    .line 499
    iput-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->lastExceptionInfo:Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;

    .line 500
    .line 501
    :cond_1e
    return-void
.end method

.method public onPlayerStateChanged(ZI)V
    .locals 7

    .line 1
    invoke-static {p2}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->formatPlayerState(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "onPlayerStateChanged: playWhenReady = "

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, ", state = "

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-wide/16 v0, -0x1

    .line 24
    .line 25
    const/4 v2, 0x3

    .line 26
    const/4 v3, 0x1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    if-ne p2, v2, :cond_0

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    iput-object v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->lastExceptionInfo:Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;

    .line 33
    .line 34
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 35
    .line 36
    iput-boolean v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemHasPlayed:Z

    .line 37
    .line 38
    :cond_0
    iget-boolean v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenReady:Z

    .line 39
    .line 40
    if-ne v4, p1, :cond_1

    .line 41
    .line 42
    iget v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 43
    .line 44
    if-eq v4, p2, :cond_9

    .line 45
    .line 46
    :cond_1
    const/4 v4, 0x4

    .line 47
    const/4 v5, 0x0

    .line 48
    if-ne p2, v4, :cond_2

    .line 49
    .line 50
    iget v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 51
    .line 52
    if-eq v3, p2, :cond_7

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentPosition()J

    .line 55
    .line 56
    .line 57
    move-result-wide v3

    .line 58
    iput-wide v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 59
    .line 60
    iget-object v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 61
    .line 62
    invoke-direct {p0, v3}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->notifyItemEnded(Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 63
    .line 64
    .line 65
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 66
    .line 67
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 68
    .line 69
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Player;->stop()V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 74
    .line 75
    iget-boolean v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenReady:Z

    .line 76
    .line 77
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->convertPlayerState(IZ)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    invoke-static {p2, p1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->convertPlayerState(IZ)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eq v0, v1, :cond_3

    .line 86
    .line 87
    iget-object v6, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 88
    .line 89
    invoke-virtual {v6, v3, v0, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 94
    .line 95
    .line 96
    :cond_3
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 97
    .line 98
    const/4 v1, 0x2

    .line 99
    if-eq v0, v1, :cond_4

    .line 100
    .line 101
    if-ne p2, v1, :cond_6

    .line 102
    .line 103
    :cond_4
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 104
    .line 105
    if-eq v0, p2, :cond_6

    .line 106
    .line 107
    if-ne p2, v1, :cond_5

    .line 108
    .line 109
    move v0, v3

    .line 110
    goto :goto_0

    .line 111
    :cond_5
    move v0, v5

    .line 112
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 113
    .line 114
    const/4 v6, 0x5

    .line 115
    invoke-virtual {v1, v6, v0, v5}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 120
    .line 121
    .line 122
    :cond_6
    if-ne p2, v3, :cond_7

    .line 123
    .line 124
    iput v5, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowCount:I

    .line 125
    .line 126
    iput-boolean v5, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowSeekable:Z

    .line 127
    .line 128
    iput-boolean v5, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowDynamic:Z

    .line 129
    .line 130
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 131
    .line 132
    if-ne v0, v4, :cond_7

    .line 133
    .line 134
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 135
    .line 136
    const/16 v1, 0x13

    .line 137
    .line 138
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 139
    .line 140
    .line 141
    :cond_7
    :goto_1
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 142
    .line 143
    if-eq v0, v2, :cond_8

    .line 144
    .line 145
    if-ne p2, v2, :cond_8

    .line 146
    .line 147
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackEventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 148
    .line 149
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 150
    .line 151
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->maybeEndEvent(J)V

    .line 152
    .line 153
    .line 154
    iput v5, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackRetryCount:I

    .line 155
    .line 156
    :cond_8
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenReady:Z

    .line 157
    .line 158
    iput p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 159
    .line 160
    :cond_9
    return-void
.end method

.method public onPositionDiscontinuity(I)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "onPositionDiscontinuity: %d"

    .line 10
    .line 11
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 15
    .line 16
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Player;->getCurrentTimeline()Lcom/google/android/exoplayer2/Timeline;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->handlePlaybackWindowIndexChange(Lcom/google/android/exoplayer2/Timeline;I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x12

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onRenderedAudioFirstFrame()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackEventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onRenderedAudioFirstFrame()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onRenderedFirstFrame(Landroid/view/Surface;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onRepeatModeChanged(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSeekProcessed()V
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekEndPosition:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 10
    .line 11
    iget-wide v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekStartPosition:J

    .line 12
    .line 13
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-wide v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekEndPosition:J

    .line 18
    .line 19
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-static {v1, v4}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/16 v4, 0xf

    .line 28
    .line 29
    invoke-virtual {v0, v4, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 34
    .line 35
    .line 36
    :cond_0
    iput-wide v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekPosition:J

    .line 37
    .line 38
    iput-wide v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekStartPosition:J

    .line 39
    .line 40
    iput-wide v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekEndPosition:J

    .line 41
    .line 42
    return-void
.end method

.method public onShuffleModeEnabledChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSourcePrepared(J)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->mediaSource:Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->getMediaPeriodAssetInfo(J)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-string v1, "source"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    const-string v1, "url"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->queueIdToAssetInfo:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public onTextOutput(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerTimedTextItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->timedTextOutput:Lcom/apple/android/music/playback/player/TimedTextOutput;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->timedTextOutputHandler:Landroid/os/Handler;

    .line 6
    .line 7
    const/16 v0, 0x11

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onTimelineChanged(Lcom/google/android/exoplayer2/Timeline;I)V
    .locals 2

    .line 1
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/Timeline;->getWindowCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/Timeline;->getPeriodCount()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    filled-new-array {p2, v0, v1}, [Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const-string v0, "onTimelineChanged: reason = %d, windowCount = %d, periodCount = %d"

    .line 26
    .line 27
    invoke-static {v0, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    const/4 p2, -0x1

    .line 31
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->handlePlaybackWindowIndexChange(Lcom/google/android/exoplayer2/Timeline;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/Timeline;->getWindowCount()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    iput p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowCount:I

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/Timeline;->isEmpty()Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    const/4 v0, 0x0

    .line 45
    const/4 v1, 0x1

    .line 46
    if-nez p2, :cond_0

    .line 47
    .line 48
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 49
    .line 50
    invoke-interface {p2}, Lcom/google/android/exoplayer2/Player;->isCurrentWindowSeekable()Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-eqz p2, :cond_0

    .line 55
    .line 56
    move p2, v1

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    move p2, v0

    .line 59
    :goto_0
    iput-boolean p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowSeekable:Z

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/Timeline;->isEmpty()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_1

    .line 66
    .line 67
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 68
    .line 69
    invoke-interface {p1}, Lcom/google/android/exoplayer2/Player;->isCurrentWindowDynamic()Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_1

    .line 74
    .line 75
    move v0, v1

    .line 76
    :cond_1
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentWindowDynamic:Z

    .line 77
    .line 78
    return-void
.end method

.method public onTracksChanged(Lcom/google/android/exoplayer2/source/TrackGroupArray;Lcom/google/android/exoplayer2/trackselection/TrackSelectionArray;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentPosition()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 6
    .line 7
    cmp-long p1, v0, v2

    .line 8
    .line 9
    if-lez p1, :cond_0

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 12
    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->updateAvailableTracks()V

    .line 14
    .line 15
    .line 16
    sget-object p1, Lcom/apple/android/music/playback/util/MediaPlayerUtil;->INSTANCE:Lcom/apple/android/music/playback/util/MediaPlayerUtil;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->trackSelector:Lcom/apple/android/music/playback/player/PlayerTrackSelector;

    .line 19
    .line 20
    invoke-virtual {p1, p0, p2}, Lcom/apple/android/music/playback/util/MediaPlayerUtil;->dumpTrackSelections(Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;Lcom/google/android/exoplayer2/trackselection/TrackSelectionArray;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onVideoDecoderInitialized(Ljava/lang/String;JJ)V
    .locals 0

    .line 1
    return-void
.end method

.method public onVideoDisabled(Lcom/google/android/exoplayer2/decoder/DecoderCounters;)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    .line 4
    invoke-virtual {p0, p1, p1, p1, v0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->onVideoSizeChanged(IIIF)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onVideoEnabled(Lcom/google/android/exoplayer2/decoder/DecoderCounters;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onVideoInputFormatChanged(Lcom/google/android/exoplayer2/Format;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onVideoSizeChanged(IIIF)V
    .locals 0

    .line 1
    iget p3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoWidth:I

    .line 2
    .line 3
    if-ne p1, p3, :cond_1

    .line 4
    .line 5
    iget p3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoHeight:I

    .line 6
    .line 7
    if-eq p2, p3, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-void

    .line 11
    :cond_1
    :goto_0
    iput p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoWidth:I

    .line 12
    .line 13
    iput p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoHeight:I

    .line 14
    .line 15
    iput p4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoPixelAspectRatio:F

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 18
    .line 19
    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    const/16 p4, 0xd

    .line 24
    .line 25
    invoke-virtual {p0, p4, p1, p2, p3}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onVolumeNormalizationChanged()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isVolumeNormalizationEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 8
    .line 9
    array-length v2, v1

    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    if-ge v3, v2, :cond_1

    .line 12
    .line 13
    aget-object v4, v1, v3

    .line 14
    .line 15
    instance-of v5, v4, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 16
    .line 17
    if-eqz v5, :cond_0

    .line 18
    .line 19
    iget-object v5, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 20
    .line 21
    invoke-interface {v5, v4}, Lcom/google/android/exoplayer2/ExoPlayer;->createMessage(Lcom/google/android/exoplayer2/PlayerMessage$Target;)Lcom/google/android/exoplayer2/PlayerMessage;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    const/16 v6, 0x2711

    .line 26
    .line 27
    invoke-virtual {v5, v6}, Lcom/google/android/exoplayer2/PlayerMessage;->setType(I)Lcom/google/android/exoplayer2/PlayerMessage;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    invoke-virtual {v5, v6}, Lcom/google/android/exoplayer2/PlayerMessage;->setPayload(Ljava/lang/Object;)Lcom/google/android/exoplayer2/PlayerMessage;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v5}, Lcom/google/android/exoplayer2/PlayerMessage;->send()Lcom/google/android/exoplayer2/PlayerMessage;

    .line 40
    .line 41
    .line 42
    iget-object v5, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 43
    .line 44
    invoke-interface {v5, v4}, Lcom/google/android/exoplayer2/ExoPlayer;->createMessage(Lcom/google/android/exoplayer2/PlayerMessage$Target;)Lcom/google/android/exoplayer2/PlayerMessage;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    const/4 v5, 0x2

    .line 49
    invoke-virtual {v4, v5}, Lcom/google/android/exoplayer2/PlayerMessage;->setType(I)Lcom/google/android/exoplayer2/PlayerMessage;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    const/high16 v5, 0x3f800000    # 1.0f

    .line 54
    .line 55
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-virtual {v4, v5}, Lcom/google/android/exoplayer2/PlayerMessage;->setPayload(Ljava/lang/Object;)Lcom/google/android/exoplayer2/PlayerMessage;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/PlayerMessage;->send()Lcom/google/android/exoplayer2/PlayerMessage;

    .line 64
    .line 65
    .line 66
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    return-void
.end method

.method public pause()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenReady:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowCount:I

    .line 6
    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/google/android/exoplayer2/AudioFadeControl;->isCrossFadeInProgress()Z

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenQueuePrepared:Z

    .line 16
    .line 17
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 18
    .line 19
    invoke-interface {v1, v0}, Lcom/google/android/exoplayer2/Player;->setPlayWhenReady(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->canSeek()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 29
    .line 30
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 33
    .line 34
    invoke-interface {p0}, Lcom/google/android/exoplayer2/Player;->getCurrentPosition()J

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    invoke-static {v0, v1, v2, v3, v4}, Lcom/apple/android/music/playback/player/PlayerPersistenceHelper;->saveState(Lcom/apple/android/music/playback/player/MediaPlayerContext;JJ)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public play()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 6
    .line 7
    sget-object v2, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->USER_TAP_PLAY:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-interface {v1, v2, v0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->setPlaybackInitiationMode(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;Lcom/apple/android/music/playback/model/PlayerMediaItem;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 21
    .line 22
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iget v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowCount:I

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    if-lez v1, :cond_2

    .line 30
    .line 31
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenReady:Z

    .line 32
    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 36
    .line 37
    invoke-interface {v0, v2}, Lcom/google/android/exoplayer2/Player;->setPlayWhenReady(Z)V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->isLiveStream()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->isCurrentPositionBehindDefaultPosition()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 53
    .line 54
    invoke-interface {p0}, Lcom/google/android/exoplayer2/Player;->seekToDefaultPosition()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    if-lez v0, :cond_3

    .line 59
    .line 60
    iput-boolean v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenQueuePrepared:Z

    .line 61
    .line 62
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->preparePlayer()V

    .line 63
    .line 64
    .line 65
    :cond_3
    return-void
.end method

.method public populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public populatePlayActivityEventForQueueId(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p2, p3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V
    .locals 5

    .line 3
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    filled-new-array {p1, v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "prepare: queueProvider = %s, playWhenReady = %b"

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    const/4 v0, -0x1

    const-wide/16 v1, -0x1

    if-ne p4, v0, :cond_0

    move-wide v3, v1

    goto :goto_0

    :cond_0
    int-to-long v3, p4

    .line 4
    :goto_0
    iput-wide v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekPosition:J

    .line 5
    iput-wide v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 6
    iput-boolean p3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenQueuePrepared:Z

    .line 7
    iget-object p3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    sget-object p4, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->USER_TAP_ITEM:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    invoke-interface {p3, p4}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->setPlaybackInitiationMode(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;)V

    const/4 p3, 0x7

    if-ne p2, p3, :cond_1

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentPosition()J

    move-result-wide p3

    iput-wide p3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->preCreateStationPosition:J

    .line 9
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->addItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V
    .locals 2

    const/4 v0, 0x1

    const/4 v1, -0x1

    .line 2
    invoke-virtual {p0, p1, v0, p2, v1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V

    return-void
.end method

.method public release()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentPosition()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 6
    .line 7
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 8
    .line 9
    const-wide/16 v2, -0x1

    .line 10
    .line 11
    cmp-long v0, v0, v2

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->canSeek()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 22
    .line 23
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 24
    .line 25
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 26
    .line 27
    invoke-static {v0, v1, v2, v3, v4}, Lcom/apple/android/music/playback/player/PlayerPersistenceHelper;->saveState(Lcom/apple/android/music/playback/player/MediaPlayerContext;JJ)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 31
    .line 32
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->notifyItemEnded(Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->queueIdToAssetInfo:Ljava/util/HashMap;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 41
    .line 42
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Player;->stop()V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 46
    .line 47
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Player;->release()V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->downloadManager:Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->release()V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 56
    .line 57
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->release()V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 61
    .line 62
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->release()V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    sget-object v0, Lua/c;->d:Lua/c;

    .line 72
    .line 73
    monitor-enter v0

    .line 74
    :try_start_0
    iget v2, v0, Lua/c;->c:I

    .line 75
    .line 76
    if-lez v2, :cond_1

    .line 77
    .line 78
    add-int/lit8 v2, v2, -0x1

    .line 79
    .line 80
    iput v2, v0, Lua/c;->c:I

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :catchall_0
    move-exception p0

    .line 84
    goto :goto_5

    .line 85
    :cond_1
    :goto_0
    iget v2, v0, Lua/c;->c:I

    .line 86
    .line 87
    if-nez v2, :cond_5

    .line 88
    .line 89
    iget-object v2, v0, Lua/c;->b:Ljava/util/ArrayList;

    .line 90
    .line 91
    if-eqz v2, :cond_5

    .line 92
    .line 93
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 94
    .line 95
    .line 96
    const/4 v2, 0x0

    .line 97
    move v3, v2

    .line 98
    :goto_1
    iget-object v4, v0, Lua/c;->b:Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    if-ge v3, v4, :cond_4

    .line 105
    .line 106
    iget-object v4, v0, Lua/c;->b:Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    check-cast v4, Lua/a;

    .line 113
    .line 114
    if-eqz v4, :cond_3

    .line 115
    .line 116
    invoke-virtual {v4}, Lua/a;->a()I

    .line 117
    .line 118
    .line 119
    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 120
    :try_start_1
    invoke-virtual {v4}, Lua/a;->a()I

    .line 121
    .line 122
    .line 123
    iget-object v5, v4, Lua/a;->a:Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 124
    .line 125
    if-eqz v5, :cond_2

    .line 126
    .line 127
    invoke-virtual {v5}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->destroy()V

    .line 128
    .line 129
    .line 130
    iput-object v1, v4, Lua/a;->a:Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :catchall_1
    move-exception p0

    .line 134
    goto :goto_3

    .line 135
    :cond_2
    :goto_2
    iput v2, v4, Lua/a;->b:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 136
    .line 137
    :try_start_2
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 138
    goto :goto_4

    .line 139
    :goto_3
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 140
    :try_start_4
    throw p0

    .line 141
    :cond_3
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_4
    iput-object v1, v0, Lua/c;->b:Ljava/util/ArrayList;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 145
    .line 146
    :cond_5
    monitor-exit v0

    .line 147
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 148
    .line 149
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->release()V

    .line 150
    .line 151
    .line 152
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 153
    .line 154
    invoke-interface {p0}, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;->release()V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :goto_5
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 159
    throw p0
.end method

.method public removeListener(Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->removeProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeQueueItemWithId(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->removeItemWithId(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public restoreState(Z)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->PLAYER_RESTORATION:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 4
    .line 5
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;->setPlaybackInitiationMode(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->restoreState()V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 14
    .line 15
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getIdAtIndex(I)J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 26
    .line 27
    invoke-static {p1, v0, v1}, Lcom/apple/android/music/playback/player/PlayerPersistenceHelper;->loadState(Lcom/apple/android/music/playback/player/MediaPlayerContext;J)J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 32
    .line 33
    return-void
.end method

.method public retry()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackRetryCount:I

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->lastExceptionInfo:Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    add-int/2addr v0, v1

    .line 16
    iput v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackRetryCount:I

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 19
    .line 20
    invoke-interface {p0}, Lcom/google/android/exoplayer2/ExoPlayer;->retry()V

    .line 21
    .line 22
    .line 23
    return v1

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
.end method

.method public seekToPosition(J)V
    .locals 5

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "seekToPosition: %d"

    .line 10
    .line 11
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->canSeek()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 21
    .line 22
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Player;->getDuration()J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 27
    .line 28
    .line 29
    move-result-wide p1

    .line 30
    const-wide/16 v0, 0x0

    .line 31
    .line 32
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 33
    .line 34
    .line 35
    move-result-wide p1

    .line 36
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 37
    .line 38
    invoke-interface {v0}, Lcom/google/android/exoplayer2/Player;->getCurrentPosition()J

    .line 39
    .line 40
    .line 41
    move-result-wide v0

    .line 42
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekStartPosition:J

    .line 43
    .line 44
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekEndPosition:J

    .line 45
    .line 46
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 47
    .line 48
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekEndPosition:J

    .line 53
    .line 54
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v0, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const/16 v1, 0xe

    .line 63
    .line 64
    invoke-virtual {v2, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 69
    .line 70
    .line 71
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 72
    .line 73
    invoke-interface {p0, p1, p2}, Lcom/google/android/exoplayer2/Player;->seekTo(J)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_0
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowCount:I

    .line 78
    .line 79
    if-nez v0, :cond_1

    .line 80
    .line 81
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekPosition:J
    :try_end_0
    .catch Lcom/google/android/exoplayer2/IllegalSeekPositionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    return-void

    .line 84
    :catch_0
    move-exception p0

    .line 85
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    :cond_1
    return-void
.end method

.method public setContinuousPlaybackState(Z)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 4
    .line 5
    const/16 v1, 0x12

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 11
    .line 12
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setContinuousPlaybackState(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public setCrossFadeDuration(I)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/google/android/exoplayer2/AudioFadeControl;->setCrossFadeDuration(I)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeInTransition:Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getEffectType()Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const v0, 0xf4240

    .line 15
    .line 16
    .line 17
    mul-int/2addr p1, v0

    .line 18
    int-to-long v3, p1

    .line 19
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeInTransition:Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getCoefficient()D

    .line 22
    .line 23
    .line 24
    move-result-wide v5

    .line 25
    invoke-direct/range {v1 .. v6}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;-><init>(Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;JD)V

    .line 26
    .line 27
    .line 28
    new-instance p1, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeOutTransition:Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getEffectType()Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeOutTransition:Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;->getCoefficient()D

    .line 39
    .line 40
    .line 41
    move-result-wide v7

    .line 42
    move-wide v5, v3

    .line 43
    move-object v3, p1

    .line 44
    move-object v4, v0

    .line 45
    invoke-direct/range {v3 .. v8}, Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;-><init>(Lcom/google/android/exoplayer2/AudioFadeControl$FadeEffectType;JD)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 49
    .line 50
    sget-object v0, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_IN:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    .line 51
    .line 52
    invoke-interface {p1, v0, v1}, Lcom/google/android/exoplayer2/AudioFadeControl;->setFadeAudioEffect(Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 56
    .line 57
    sget-object p1, Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;->FADE_OUT:Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;

    .line 58
    .line 59
    invoke-interface {p0, p1, v3}, Lcom/google/android/exoplayer2/AudioFadeControl;->setFadeAudioEffect(Lcom/google/android/exoplayer2/AudioFadeControl$FadeType;Lcom/google/android/exoplayer2/AudioFadeControl$AudioFadeTransition;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public setCrossFadeState(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/google/android/exoplayer2/AudioFadeControl;->setCrossFadeState(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setHttpConnectTimeout(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->setConnectTimeout(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setHttpReadTimeout(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->setReadTimeout(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemPositionProvider(Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->itemPositionProvider:Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;

    .line 2
    .line 3
    return-void
.end method

.method public setMediaAssetCacheUpdateWhenReady()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x1d

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setPauseReason(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pauseReason:I

    .line 2
    .line 3
    return-void
.end method

.method public setPlaybackIndex(I)V
    .locals 6

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "setPlaybackIndex: %d"

    .line 10
    .line 11
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 15
    .line 16
    const/4 v1, -0x1

    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackState:I

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    if-eq v0, v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v2, 0x0

    .line 26
    :goto_0
    if-eqz v2, :cond_1

    .line 27
    .line 28
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 32
    .line 33
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    :goto_1
    iget-object v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 38
    .line 39
    invoke-interface {v3, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->clampItemIndex(I)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    iget-object v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 44
    .line 45
    invoke-interface {v4, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->isItemAtIndexPlayable(I)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_3

    .line 50
    .line 51
    add-int/2addr p1, v0

    .line 52
    if-lez p1, :cond_2

    .line 53
    .line 54
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 55
    .line 56
    invoke-interface {p1, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->nextItemIndexForIndex(I)I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    if-gez p1, :cond_3

    .line 62
    .line 63
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 64
    .line 65
    invoke-interface {p1, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->previousItemIndexForIndex(I)I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    :cond_3
    :goto_2
    if-eq v3, v0, :cond_7

    .line 70
    .line 71
    if-ne v3, v1, :cond_4

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_4
    const-wide/16 v4, -0x1

    .line 75
    .line 76
    if-eqz v2, :cond_5

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentPosition()J

    .line 79
    .line 80
    .line 81
    move-result-wide v0

    .line 82
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 83
    .line 84
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 85
    .line 86
    invoke-interface {p1, v3}, Lcom/google/android/exoplayer2/Player;->seekToDefaultPosition(I)V

    .line 87
    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 91
    .line 92
    invoke-interface {p1, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setCurrentIndex(I)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 96
    .line 97
    invoke-interface {p1, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getIdAtIndex(I)J

    .line 98
    .line 99
    .line 100
    move-result-wide v1

    .line 101
    iput-wide v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 102
    .line 103
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 104
    .line 105
    invoke-interface {p1, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 110
    .line 111
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 112
    .line 113
    const/4 v1, 0x4

    .line 114
    invoke-virtual {p1, v1, v0, v3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 119
    .line 120
    .line 121
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 122
    .line 123
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 124
    .line 125
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const/4 v1, 0x6

    .line 130
    invoke-virtual {p1, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 135
    .line 136
    .line 137
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 138
    .line 139
    cmp-long p1, v0, v4

    .line 140
    .line 141
    if-eqz p1, :cond_6

    .line 142
    .line 143
    iput-wide v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 144
    .line 145
    :cond_6
    :goto_3
    iput-wide v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekPosition:J

    .line 146
    .line 147
    :cond_7
    :goto_4
    return-void
.end method

.method public setPlaybackIndexFromQueueId(J)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 p2, -0x1

    .line 8
    if-eq p1, p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->setPlaybackIndex(I)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public setQueueUpcomingItemsMaxCount(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setUpcomingItemsMaxCount(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setRadioLikeState(I)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackWindowIndex:I

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 16
    .line 17
    invoke-interface {p0, v0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setRadioLikeStateForIndex(II)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public setRepeatMode(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/exoplayer2/AudioFadeControl;->isCrossFadeInProgress()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->canSetRepeatMode()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setRepeatMode(I)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->convertRepeatMode(I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-interface {p0, p1}, Lcom/google/android/exoplayer2/Player;->setRepeatMode(I)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public setShuffleMode(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/exoplayer2/AudioFadeControl;->isCrossFadeInProgress()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->canSetShuffleMode()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setShuffleMode(I)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    if-ne p1, v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    invoke-interface {p0, v0}, Lcom/google/android/exoplayer2/Player;->setShuffleModeEnabled(Z)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public setTimedTextOutputHandler(Lcom/apple/android/music/playback/player/TimedTextOutput;Landroid/os/Handler;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->timedTextOutputHandler:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x11

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->timedTextOutput:Lcom/apple/android/music/playback/player/TimedTextOutput;

    .line 11
    .line 12
    if-nez p1, :cond_1

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->timedTextOutputHandler:Landroid/os/Handler;

    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    if-nez p2, :cond_3

    .line 19
    .line 20
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-nez p1, :cond_2

    .line 25
    .line 26
    new-instance p1, Landroid/os/Handler;

    .line 27
    .line 28
    iget-object p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 29
    .line 30
    invoke-virtual {p2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-direct {p1, p2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    new-instance p1, Landroid/os/Handler;

    .line 39
    .line 40
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-direct {p1, p2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->timedTextOutputHandler:Landroid/os/Handler;

    .line 48
    .line 49
    return-void

    .line 50
    :cond_3
    new-instance p1, Landroid/os/Handler;

    .line 51
    .line 52
    invoke-virtual {p2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-direct {p1, p2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->timedTextOutputHandler:Landroid/os/Handler;

    .line 60
    .line 61
    return-void
.end method

.method public setTimedTextTrackSelection(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->trackSelector:Lcom/apple/android/music/playback/player/PlayerTrackSelector;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/trackselection/MappingTrackSelector;->getCurrentMappedTrackInfo()Lcom/google/android/exoplayer2/trackselection/MappingTrackSelector$MappedTrackInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    move v2, v1

    .line 12
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 13
    .line 14
    invoke-interface {v3}, Lcom/google/android/exoplayer2/Player;->getRendererCount()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, -0x1

    .line 19
    if-ge v2, v3, :cond_2

    .line 20
    .line 21
    iget-object v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 22
    .line 23
    invoke-interface {v3, v2}, Lcom/google/android/exoplayer2/Player;->getRendererType(I)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const/4 v5, 0x3

    .line 28
    if-ne v5, v3, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    move v2, v4

    .line 35
    :goto_1
    if-nez p1, :cond_3

    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->trackSelector:Lcom/apple/android/music/playback/player/PlayerTrackSelector;

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;->getParameters()Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;->buildUpon()Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1, v2}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;->clearSelectionOverrides(I)Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v1, 0x1

    .line 52
    invoke-virtual {v0, v2, v1}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;->setRendererDisabled(IZ)Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->trackSelector:Lcom/apple/android/music/playback/player/PlayerTrackSelector;

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;->setParameters(Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getType()I

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getId()I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-ne v2, v4, :cond_4

    .line 69
    .line 70
    return-void

    .line 71
    :cond_4
    invoke-virtual {v0, v2}, Lcom/google/android/exoplayer2/trackselection/MappingTrackSelector$MappedTrackInfo;->getTrackGroups(I)Lcom/google/android/exoplayer2/source/TrackGroupArray;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getSelectedTrackGroupIndex(Lcom/google/android/exoplayer2/source/TrackGroupArray;I)I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-ltz p1, :cond_5

    .line 80
    .line 81
    iget-object v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->trackSelector:Lcom/apple/android/music/playback/player/PlayerTrackSelector;

    .line 82
    .line 83
    invoke-virtual {v3}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;->getParameters()Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v3}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;->buildUpon()Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {v3, v2}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;->clearSelectionOverrides(I)Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-virtual {v4, v2, v1}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;->setRendererDisabled(IZ)Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    new-instance v5, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$SelectionOverride;

    .line 100
    .line 101
    filled-new-array {v1}, [I

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-direct {v5, p1, v1}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$SelectionOverride;-><init>(I[I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v4, v2, v0, v5}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;->setSelectionOverride(ILcom/google/android/exoplayer2/source/TrackGroupArray;Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$SelectionOverride;)Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;

    .line 109
    .line 110
    .line 111
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->trackSelector:Lcom/apple/android/music/playback/player/PlayerTrackSelector;

    .line 112
    .line 113
    invoke-virtual {p0, v3}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;->setParameters(Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$ParametersBuilder;)V

    .line 114
    .line 115
    .line 116
    :cond_5
    return-void
.end method

.method public setVideoOutputSurface(Landroid/view/Surface;)V
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 7
    .line 8
    array-length v2, v1

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v2, :cond_1

    .line 11
    .line 12
    aget-object v4, v1, v3

    .line 13
    .line 14
    invoke-interface {v4}, Lcom/google/android/exoplayer2/Renderer;->getTrackType()I

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    const/4 v6, 0x2

    .line 19
    if-ne v5, v6, :cond_0

    .line 20
    .line 21
    iget-object v5, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 22
    .line 23
    invoke-interface {v5, v4}, Lcom/google/android/exoplayer2/ExoPlayer;->createMessage(Lcom/google/android/exoplayer2/PlayerMessage$Target;)Lcom/google/android/exoplayer2/PlayerMessage;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    const/4 v5, 0x1

    .line 28
    invoke-virtual {v4, v5}, Lcom/google/android/exoplayer2/PlayerMessage;->setType(I)Lcom/google/android/exoplayer2/PlayerMessage;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-virtual {v4, p1}, Lcom/google/android/exoplayer2/PlayerMessage;->setPayload(Ljava/lang/Object;)Lcom/google/android/exoplayer2/PlayerMessage;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/PlayerMessage;->send()Lcom/google/android/exoplayer2/PlayerMessage;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoOutputSurface:Landroid/view/Surface;

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    if-eq v1, p1, :cond_2

    .line 51
    .line 52
    :try_start_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Lcom/google/android/exoplayer2/PlayerMessage;

    .line 67
    .line 68
    invoke-virtual {v1}, Lcom/google/android/exoplayer2/PlayerMessage;->blockUntilDelivered()Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 77
    .line 78
    .line 79
    :cond_2
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->videoOutputSurface:Landroid/view/Surface;

    .line 80
    .line 81
    return-void
.end method

.method public setVocalAttenuationLevel(F)V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;->Companion:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;->isDeviceSupported()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getAudioMimeType()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_4

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;->isCodecInputSupported(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    return-void

    .line 30
    :cond_2
    const/4 v0, 0x0

    .line 31
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 32
    .line 33
    array-length v2, v1

    .line 34
    if-ge v0, v2, :cond_4

    .line 35
    .line 36
    aget-object v1, v1, v0

    .line 37
    .line 38
    instance-of v2, v1, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 39
    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 46
    .line 47
    aget-object v1, v1, v0

    .line 48
    .line 49
    invoke-interface {v1}, Lcom/google/android/exoplayer2/Renderer;->getTrackType()I

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 53
    .line 54
    aget-object v1, v1, v0

    .line 55
    .line 56
    invoke-interface {v1}, Lcom/google/android/exoplayer2/Renderer;->getState()I

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 60
    .line 61
    aget-object v1, v1, v0

    .line 62
    .line 63
    check-cast v1, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 64
    .line 65
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getVocalsAudioProcessor()Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->setLevel(F)V

    .line 70
    .line 71
    .line 72
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_4
    :goto_1
    return-void
.end method

.method public setVocalAttenuationMode(I)V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider;->Companion:Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;->isDeviceSupported()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getAudioMimeType()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_6

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/player/VocalAttenuationStateProvider$Companion;->isCodecInputSupported(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    return-void

    .line 30
    :cond_2
    const/4 v0, 0x0

    .line 31
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 32
    .line 33
    array-length v2, v1

    .line 34
    if-ge v0, v2, :cond_4

    .line 35
    .line 36
    aget-object v1, v1, v0

    .line 37
    .line 38
    instance-of v2, v1, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 39
    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 46
    .line 47
    aget-object v1, v1, v0

    .line 48
    .line 49
    invoke-interface {v1}, Lcom/google/android/exoplayer2/Renderer;->getTrackType()I

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 53
    .line 54
    aget-object v1, v1, v0

    .line 55
    .line 56
    invoke-interface {v1}, Lcom/google/android/exoplayer2/Renderer;->getState()I

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 60
    .line 61
    aget-object v1, v1, v0

    .line 62
    .line 63
    check-cast v1, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 64
    .line 65
    invoke-virtual {v1}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getVocalsAudioProcessor()Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1, p1}, Lcom/apple/android/music/playback/processors/VocalsAudioProcessor;->setMode(I)V

    .line 70
    .line 71
    .line 72
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_4
    iget v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->vocalAttenuationMode:I

    .line 76
    .line 77
    if-eq v0, p1, :cond_5

    .line 78
    .line 79
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->eventHandler:Landroid/os/Handler;

    .line 80
    .line 81
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const/16 v2, 0x20

    .line 86
    .line 87
    invoke-virtual {v0, v2, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 92
    .line 93
    .line 94
    :cond_5
    iput p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->vocalAttenuationMode:I

    .line 95
    .line 96
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->updateVocalAttenuationStateProvider()V

    .line 97
    .line 98
    .line 99
    :cond_6
    :goto_1
    return-void
.end method

.method public setVolume(F)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/exoplayer2/AudioFadeControl;->isCrossFadeInProgress()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iput p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->audioVolume:F

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 17
    .line 18
    array-length v1, v0

    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    if-ge v2, v1, :cond_2

    .line 21
    .line 22
    aget-object v3, v0, v2

    .line 23
    .line 24
    invoke-interface {v3}, Lcom/google/android/exoplayer2/Renderer;->getTrackType()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    const/4 v5, 0x1

    .line 29
    if-ne v4, v5, :cond_1

    .line 30
    .line 31
    iget-object v4, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 32
    .line 33
    invoke-interface {v4, v3}, Lcom/google/android/exoplayer2/ExoPlayer;->createMessage(Lcom/google/android/exoplayer2/PlayerMessage$Target;)Lcom/google/android/exoplayer2/PlayerMessage;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    const/4 v4, 0x2

    .line 38
    invoke-virtual {v3, v4}, Lcom/google/android/exoplayer2/PlayerMessage;->setType(I)Lcom/google/android/exoplayer2/PlayerMessage;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v3, p1}, Lcom/google/android/exoplayer2/PlayerMessage;->setPayload(Ljava/lang/Object;)Lcom/google/android/exoplayer2/PlayerMessage;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3}, Lcom/google/android/exoplayer2/PlayerMessage;->send()Lcom/google/android/exoplayer2/PlayerMessage;

    .line 47
    .line 48
    .line 49
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    :goto_1
    return-void
.end method

.method public stop()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->queueIdToAssetInfo:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, -0x1

    .line 7
    .line 8
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->pendingSeekPosition:J

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playWhenQueuePrepared:Z

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 14
    .line 15
    invoke-interface {v1, v0}, Lcom/google/android/exoplayer2/Player;->setPlayWhenReady(Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->getCurrentPosition()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->canSeek()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentQueueItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 29
    .line 30
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->notifyItemEnded(Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->player:Lcom/google/android/exoplayer2/ExoPlayer;

    .line 34
    .line 35
    invoke-interface {v1}, Lcom/google/android/exoplayer2/Player;->stop()V

    .line 36
    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 41
    .line 42
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->playbackQueueId:J

    .line 43
    .line 44
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 45
    .line 46
    invoke-static {v0, v1, v2, v3, v4}, Lcom/apple/android/music/playback/player/PlayerPersistenceHelper;->saveState(Lcom/apple/android/music/playback/player/MediaPlayerContext;JJ)V

    .line 47
    .line 48
    .line 49
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->currentItemEndPosition:J

    .line 50
    .line 51
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer;->savedPlaybackPosition:J

    .line 52
    .line 53
    :cond_0
    return-void
.end method
