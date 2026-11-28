.class public Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbe/e$d;
.implements Landroid/os/Handler$Callback;
.implements Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;


# static fields
.field private static final ANDROID_ID:Ljava/lang/String; = "ANDROID_ID"

.field private static final ASSISTANT_DEVICE_ID:Ljava/lang/String; = "ASSISTANT"

.field private static final BAG_KEY:Ljava/lang/String; = "bag"

.field private static final CONTINUOUS_PLAYBACK_KEY:Ljava/lang/String; = "continuousPlayback"

.field public static final COUNTRY_CODE_KEY:Ljava/lang/String; = "countrycode"

.field public static final DEVELOPER_KEY_KEY:Ljava/lang/String; = "developerKey"

.field private static final ERROR_INVALID_CAST_SESSION:I = 0x1

.field private static final ERROR_INVALID_RADIO_URL:I = 0x2

.field private static final FEATURE_NAME_KEY:Ljava/lang/String; = "feature-name"

.field private static final INVALID_ITEM:I = -0x1

.field private static final LOCAL_QUEUE_ITEM_ID:Ljava/lang/String; = "localQueueItemId"

.field private static final LOCAL_QUEUE_UUID:Ljava/lang/String; = "localQueueUUID"

.field private static final LYRICS_DISPLAYED_KEY:Ljava/lang/String; = "displayed"

.field private static final LYRICS_KEY:Ljava/lang/String; = "lyrics"

.field private static final LYRICS_LANG_KEY:Ljava/lang/String; = "lyricsLang"

.field private static final LYRICS_POSITION_KEY:Ljava/lang/String; = "position"

.field private static final MAX_DELTA_IN_MSEC:J = 0x7d0L

.field private static final MESSAGE_BAG_DEVICE_LANG_KEY:Ljava/lang/String; = "deviceLang"

.field private static final MESSAGE_CLEAR_REMOTE_QUEUE:I = 0x33

.field private static final MESSAGE_CONTINUOUS_PLAYBACK:I = 0x2c

.field private static final MESSAGE_LYRICS_DISPLAY:I = 0x2b

.field private static final MESSAGE_MOVE_ITEM_IN_REMOTE_QUEUE:I = 0x35

.field private static final MESSAGE_NAMESPACE:Ljava/lang/String; = "urn:x-cast:applemusic"

.field private static final MESSAGE_NAMESPACE_KEY:Ljava/lang/String; = "namespace_key"

.field private static final MESSAGE_PAUSE:I = 0x20

.field private static final MESSAGE_PLAY:I = 0x1f

.field private static final MESSAGE_RECEIVED_CUSTOM_MESSAGE:I = 0x2a

.field private static final MESSAGE_REMOVE_ITEM_FROM_REMOTE_QUEUE:I = 0x34

.field private static final MESSAGE_REPEAT_MODE:I = 0x27

.field private static final MESSAGE_SEEK:I = 0x26

.field private static final MESSAGE_SEND_BAG:I = 0x29

.field private static final MESSAGE_SKIP_TO_ITEM_AT_INDEX:I = 0x25

.field private static final MESSAGE_SKIP_TO_NEXT:I = 0x22

.field private static final MESSAGE_SKIP_TO_PREV:I = 0x23

.field private static final MESSAGE_STOP:I = 0x21

.field private static final MK_EXPIRED_TOKEN:Ljava/lang/String; = "MK_EXPIRED_TOKEN"

.field private static final MK_INSTANCE_ERROR:Ljava/lang/String; = "MK_INSTANCE_ERROR"

.field private static final MK_LICENSE_ISSUE:Ljava/lang/String; = "MK_LICENSE_ISSUE"

.field public static final MUSIC_USER_TOKEN_KEY:Ljava/lang/String; = "musicUserToken"

.field private static final PLAYBACK_USE_LISTENING_HISTORY:Ljava/lang/String; = "useListeningHistory"

.field private static final PLAYLIST_CLOUD_UNIVERSAL_ID_KEY:Ljava/lang/String; = "universal-library-id"

.field private static final PLAYLIST_GLOBAL_ID_KEY:Ljava/lang/String; = "playlist-global-id"

.field private static final PLAYLIST_VERSION_HASH_KEY:Ljava/lang/String; = "playlist-version-hash"

.field private static final PLAY_MODE_KEY:Ljava/lang/String; = "play-mode"

.field public static final QA_ENABLED_KEY:Ljava/lang/String; = "isQA"

.field private static final QUEUE_UUID_KEY:Ljava/lang/String; = "queue-uuid"

.field private static final RADIO_STATION_HASH_KEY:Ljava/lang/String; = "station-hash"

.field private static final RADIO_STATION_ID_KEY:Ljava/lang/String; = "radio-station-id"

.field private static final RECO_DATA_KEY:Ljava/lang/String; = "reco-data"

.field private static final SHUFFLE_MODE_OFF:Ljava/lang/String; = "shuffleOff"

.field private static final SHUFFLE_MODE_ON:Ljava/lang/String; = "shuffleOn"

.field public static final STOREFRONT_KEY:Ljava/lang/String; = "storefront"

.field private static final TAG:Ljava/lang/String; = "CastRemoteClient"

.field private static final TRACK_INFO_KEY:Ljava/lang/String; = "track-info"

.field private static final UPDATE_PROGRESS_IN_MILIS:I = 0x1f4

.field private static final VOLUME_RANGE:Landroid/util/Range;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Range<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private bagInfo:Lorg/json/JSONObject;

.field private canSeek:Z

.field private final castErrorHandler:Lcom/apple/android/music/player/mediarouter/cast/CastErrorHandler;

.field private castIsMuted:Z

.field private castItemProducer:Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;

.field private castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

.field private castSession:Lce/e;

.field private castVolume:F

.field private final castVolumeListener:Lbe/e$c;

.field private context:Landroid/content/Context;

.field private currentPlaybackPosition:J

.field private currentPlaybackState:I

.field private currentQueueIndex:I

.field private deviceSessionId:Ljava/lang/String;

.field private forceMetadataUpdate:Z

.field private isBuffering:Z

.field private isMessageChannelReady:Z

.field private final mainHandler:Landroid/os/Handler;

.field private mediaQueueLoadInProgress:Z

.field private final musicTokenProvider:Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

.field private playWhenReady:Z

.field private progressListener:Lde/h$d;

.field private queueEndIndex:I

.field private queueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

.field private queueOverwriteInProgress:Z

.field private queueSize:I

.field private queueStartIndex:I

.field private remoteAutoplayProviderAdded:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private remoteMediaClientCallback:Lde/h$a;

.field private remoteQueueUUID:Ljava/util/UUID;

.field private repeatMode:I

.field private seekInProgress:Z

.field private shuffleMode:I

.field private startPlaybackPosition:J

.field private wasInitialRemoteQueueLoaded:Z

.field private wasInitialRemoteStatusUpdated:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/util/Range;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const/high16 v2, 0x3f800000    # 1.0f

    .line 9
    .line 10
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v0, v1, v2}, Landroid/util/Range;-><init>(Ljava/lang/Comparable;Ljava/lang/Comparable;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->VOLUME_RANGE:Landroid/util/Range;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lorg/json/JSONObject;Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;Lcom/apple/android/music/player/mediarouter/cast/CastErrorHandler;Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castVolume:F

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castIsMuted:Z

    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->remoteMediaClientCallback:Lde/h$a;

    .line 16
    .line 17
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/d;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/mediarouter/cast/d;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->progressListener:Lde/h$d;

    .line 23
    .line 24
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$2;

    .line 25
    .line 26
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$2;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castVolumeListener:Lbe/e$c;

    .line 30
    .line 31
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->context:Landroid/content/Context;

    .line 32
    .line 33
    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->bagInfo:Lorg/json/JSONObject;

    .line 34
    .line 35
    iput-object p3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 36
    .line 37
    new-instance p1, Landroid/os/Handler;

    .line 38
    .line 39
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-direct {p1, p2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 47
    .line 48
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackState:I

    .line 49
    .line 50
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->repeatMode:I

    .line 51
    .line 52
    const/4 p1, -0x1

    .line 53
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->shuffleMode:I

    .line 54
    .line 55
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isBuffering:Z

    .line 56
    .line 57
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueStartIndex:I

    .line 58
    .line 59
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    .line 60
    .line 61
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 62
    .line 63
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->forceMetadataUpdate:Z

    .line 64
    .line 65
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueSize:I

    .line 66
    .line 67
    const/4 p1, 0x1

    .line 68
    iput-boolean p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->canSeek:Z

    .line 69
    .line 70
    const-wide/16 p1, 0x0

    .line 71
    .line 72
    iput-wide p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackPosition:J

    .line 73
    .line 74
    iput-wide p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->startPlaybackPosition:J

    .line 75
    .line 76
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->playWhenReady:Z

    .line 77
    .line 78
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isMessageChannelReady:Z

    .line 79
    .line 80
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->wasInitialRemoteStatusUpdated:Z

    .line 81
    .line 82
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->wasInitialRemoteQueueLoaded:Z

    .line 83
    .line 84
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mediaQueueLoadInProgress:Z

    .line 85
    .line 86
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueOverwriteInProgress:Z

    .line 87
    .line 88
    new-instance p1, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getAndroidID()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-direct {p1, p2}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castItemProducer:Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;

    .line 98
    .line 99
    const-string p1, ""

    .line 100
    .line 101
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->deviceSessionId:Ljava/lang/String;

    .line 102
    .line 103
    const/4 p1, 0x0

    .line 104
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->remoteQueueUUID:Ljava/util/UUID;

    .line 105
    .line 106
    iput-object p4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castErrorHandler:Lcom/apple/android/music/player/mediarouter/cast/CastErrorHandler;

    .line 107
    .line 108
    iput-object p5, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->musicTokenProvider:Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

    .line 109
    .line 110
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 111
    .line 112
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 113
    .line 114
    .line 115
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->remoteAutoplayProviderAdded:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 116
    .line 117
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->createCastSession()Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-eqz p1, :cond_0

    .line 122
    .line 123
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->sendBag()V

    .line 124
    .line 125
    .line 126
    :cond_0
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->lambda$updatePlaybackState$7()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private addMediaQueueItems(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    new-instance v1, LA3/i;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2, p1}, LA3/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private addMediaQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;[Lbe/n;I)V
    .locals 5

    if-eqz p2, :cond_3

    .line 2
    array-length v0, p2

    if-lez v0, :cond_3

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 4
    invoke-virtual {v0}, Lde/h;->f()Lde/d;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 5
    invoke-direct {p0, p1, p3}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->composeMediaQueueData(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)Lorg/json/JSONObject;

    move-result-object p0

    .line 6
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    invoke-virtual {v1, p3}, Lde/d;->d(I)I

    move-result p1

    .line 8
    invoke-virtual {v1}, Lde/d;->b()I

    const/4 p3, -0x1

    .line 9
    const-string v1, "Must be called from the main thread."

    if-eq p1, p3, :cond_1

    .line 10
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    invoke-virtual {v0}, Lde/h;->B()Z

    move-result p3

    if-nez p3, :cond_0

    .line 11
    invoke-static {}, Lde/h;->A()Lde/z;

    return-void

    .line 12
    :cond_0
    new-instance p3, Lde/X;

    invoke-direct {p3, v0, p2, p1, p0}, Lde/X;-><init>(Lde/h;[Lbe/n;ILorg/json/JSONObject;)V

    invoke-static {p3}, Lde/h;->D(Lde/D;)V

    return-void

    .line 13
    :cond_1
    array-length p1, p2

    const/4 p3, 0x0

    move v2, p3

    :goto_0
    if-ge v2, p1, :cond_3

    aget-object v3, p2, v2

    .line 14
    filled-new-array {v3}, [Lbe/n;

    move-result-object v3

    .line 15
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    invoke-virtual {v0}, Lde/h;->B()Z

    move-result v4

    if-nez v4, :cond_2

    .line 16
    invoke-static {}, Lde/h;->A()Lde/z;

    goto :goto_1

    .line 17
    :cond_2
    new-instance v4, Lde/X;

    invoke-direct {v4, v0, v3, p3, p0}, Lde/X;-><init>(Lde/h;[Lbe/n;ILorg/json/JSONObject;)V

    invoke-static {v4}, Lde/h;->D(Lde/D;)V

    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method private appendContinuousProviderFromRemoteQueue()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->remoteAutoplayProviderAdded:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 11
    .line 12
    invoke-interface {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 17
    .line 18
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isFromContinuousPlayback()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    new-instance v0, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;

    .line 36
    .line 37
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;-><init>()V

    .line 38
    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    new-instance v1, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;

    .line 46
    .line 47
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 48
    .line 49
    invoke-direct {v1, v2}, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->radioQueueSource(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 61
    .line 62
    invoke-interface {v1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->restoreFromRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 63
    .line 64
    .line 65
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->remoteAutoplayProviderAdded:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 66
    .line 67
    const/4 v0, 0x1

    .line 68
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method private appendLocalQueueData(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/reporting/PlayActivityEvent;Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getQueueUUID()Ljava/util/UUID;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, "queue-uuid"

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string p0, ""

    .line 15
    .line 16
    :goto_0
    invoke-virtual {p3, p1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getFeatureName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    const-string p1, "feature-name"

    .line 26
    .line 27
    invoke-virtual {p3, p1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 28
    .line 29
    .line 30
    :cond_1
    invoke-virtual {p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getPlayMode()Ljava/util/Map;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    const-string v0, "play-mode"

    .line 37
    .line 38
    invoke-virtual {p3, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 39
    .line 40
    .line 41
    :cond_2
    invoke-virtual {p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getPlaylistCloudLibraryUniversalId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-eqz p1, :cond_3

    .line 46
    .line 47
    const-string v0, "universal-library-id"

    .line 48
    .line 49
    invoke-virtual {p3, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 50
    .line 51
    .line 52
    :cond_3
    invoke-virtual {p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getPlaylistGlobalId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_4

    .line 57
    .line 58
    const-string v0, "playlist-global-id"

    .line 59
    .line 60
    invoke-virtual {p3, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 61
    .line 62
    .line 63
    :cond_4
    invoke-virtual {p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getPlaylistVersionHash()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_5

    .line 72
    .line 73
    const-string v0, "playlist-version-hash"

    .line 74
    .line 75
    invoke-virtual {p3, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 76
    .line 77
    .line 78
    :cond_5
    invoke-virtual {p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getRecommendationId()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-nez v0, :cond_6

    .line 87
    .line 88
    if-eqz p0, :cond_6

    .line 89
    .line 90
    const-string v0, "home"

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    if-eqz p0, :cond_6

    .line 97
    .line 98
    const-string p0, "reco-data"

    .line 99
    .line 100
    invoke-virtual {p3, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 101
    .line 102
    .line 103
    :cond_6
    invoke-virtual {p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getTrackInfo()Ljava/util/Map;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    if-eqz p0, :cond_7

    .line 108
    .line 109
    const-string p1, "track-info"

    .line 110
    .line 111
    invoke-virtual {p3, p1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 112
    .line 113
    .line 114
    :catch_0
    :cond_7
    return-void
.end method

.method private appendRadioQueueData(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getStationId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const-string v0, "radio-station-id"

    .line 8
    .line 9
    invoke-virtual {p2, v0, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getStationHash()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    const-string p1, "station-hash"

    .line 19
    .line 20
    invoke-virtual {p2, p1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    :catch_0
    :cond_1
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;JLde/h$c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->lambda$seekToPositionInternal$6(JLde/h$c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;JZLcom/apple/android/music/playback/queue/PlaybackQueueManager;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->lambda$replaceRemoteQueue$5(JZLcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private composeMediaQueueData(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)Lorg/json/JSONObject;
    .locals 3

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, v1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    const/4 v2, 0x3

    .line 31
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->setPlayModeForContinuousPlayback(I)V

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->build()Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-direct {p0, p1, v1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->appendLocalQueueData(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/reporting/PlayActivityEvent;Lorg/json/JSONObject;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isRadioQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    invoke-direct {p0, v1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->appendRadioQueueData(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;Lorg/json/JSONObject;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-object v0
.end method

.method private convertToCastRepeatMode(I)I
    .locals 1

    .line 1
    const/4 p0, 0x2

    .line 2
    const/4 v0, 0x1

    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    if-eq p1, p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    return v0

    .line 10
    :cond_1
    return p0
.end method

.method private static convertToPlaybackState(I)I
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    const/4 v1, 0x3

    .line 5
    if-eq p0, v1, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    return v0

    .line 10
    :cond_1
    const/4 p0, 0x1

    .line 11
    return p0
.end method

.method private createCastSession()Z
    .locals 5

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    :try_start_0
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 5
    .line 6
    if-nez v2, :cond_4

    .line 7
    .line 8
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-static {v2}, Lce/b;->e(Landroid/content/Context;)Lce/b;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v3}, Lce/b;->c()Lce/j;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, Lce/j;->c()Lce/e;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    iput-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 27
    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    invoke-static {v2}, Lce/b;->e(Landroid/content/Context;)Lce/b;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Lce/b;->c()Lce/j;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0, v1}, Lce/j;->b(Z)V

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 42
    .line 43
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const v2, 0x7f140783

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {p0, v1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyError(ILjava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const/4 p0, 0x0

    .line 58
    return p0

    .line 59
    :cond_0
    const-string v2, "urn:x-cast:applemusic"

    .line 60
    .line 61
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object v3, v3, Lce/e;->i:Lbe/Q;

    .line 65
    .line 66
    if-eqz v3, :cond_1

    .line 67
    .line 68
    invoke-virtual {v3}, Lbe/Q;->j()Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_1

    .line 73
    .line 74
    invoke-virtual {v3, v2, p0}, Lbe/Q;->m(Ljava/lang/String;Lbe/e$d;)LVe/F;

    .line 75
    .line 76
    .line 77
    :cond_1
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 78
    .line 79
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castVolumeListener:Lbe/e$c;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    if-eqz v3, :cond_2

    .line 88
    .line 89
    iget-object v0, v2, Lce/e;->d:Ljava/util/HashSet;

    .line 90
    .line 91
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->updateCastVolumeFromSession()V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 98
    .line 99
    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->remoteMediaClientCallback:Lde/h$a;

    .line 104
    .line 105
    invoke-virtual {v0, v2}, Lde/h;->t(Lde/h$a;)V

    .line 106
    .line 107
    .line 108
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->progressListener:Lde/h$d;

    .line 109
    .line 110
    invoke-virtual {v0, v2}, Lde/h;->a(Lde/h$d;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0}, Lde/h;->f()Lde/d;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    if-eqz v2, :cond_3

    .line 118
    .line 119
    new-instance v2, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 120
    .line 121
    invoke-virtual {v0}, Lde/h;->f()Lde/d;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-direct {v2, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;-><init>(Lde/d;)V

    .line 126
    .line 127
    .line 128
    iput-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 129
    .line 130
    invoke-virtual {v2, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->addListener(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;)V

    .line 131
    .line 132
    .line 133
    return v1

    .line 134
    :cond_3
    new-instance p0, Ljava/lang/AssertionError;

    .line 135
    .line 136
    const-string v0, "Invalid MediaQueue"

    .line 137
    .line 138
    invoke-direct {p0, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    throw p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 142
    :catch_0
    :cond_4
    return v1
.end method

.method private createMediaLoadRequest([Lbe/n;IIJZLorg/json/JSONObject;)Lbe/j;
    .locals 17

    .line 1
    new-instance v0, Lbe/m;

    .line 2
    .line 3
    invoke-direct {v0}, Loe/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lbe/m;->b0()V

    .line 7
    .line 8
    .line 9
    invoke-static/range {p1 .. p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 20
    .line 21
    .line 22
    move-object v1, v2

    .line 23
    :goto_0
    iput-object v1, v0, Lbe/m;->g:Ljava/util/ArrayList;

    .line 24
    .line 25
    move/from16 v1, p2

    .line 26
    .line 27
    iput v1, v0, Lbe/m;->h:I

    .line 28
    .line 29
    move-wide/from16 v5, p4

    .line 30
    .line 31
    iput-wide v5, v0, Lbe/m;->j:J

    .line 32
    .line 33
    move/from16 v1, p3

    .line 34
    .line 35
    iput v1, v0, Lbe/m;->f:I

    .line 36
    .line 37
    new-instance v3, Lbe/m;

    .line 38
    .line 39
    invoke-direct {v3}, Loe/a;-><init>()V

    .line 40
    .line 41
    .line 42
    iget-object v1, v0, Lbe/m;->a:Ljava/lang/String;

    .line 43
    .line 44
    iput-object v1, v3, Lbe/m;->a:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v1, v0, Lbe/m;->b:Ljava/lang/String;

    .line 47
    .line 48
    iput-object v1, v3, Lbe/m;->b:Ljava/lang/String;

    .line 49
    .line 50
    iget v1, v0, Lbe/m;->c:I

    .line 51
    .line 52
    iput v1, v3, Lbe/m;->c:I

    .line 53
    .line 54
    iget-object v1, v0, Lbe/m;->d:Ljava/lang/String;

    .line 55
    .line 56
    iput-object v1, v3, Lbe/m;->d:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v1, v0, Lbe/m;->e:Lbe/l;

    .line 59
    .line 60
    iput-object v1, v3, Lbe/m;->e:Lbe/l;

    .line 61
    .line 62
    iget v1, v0, Lbe/m;->f:I

    .line 63
    .line 64
    iput v1, v3, Lbe/m;->f:I

    .line 65
    .line 66
    iget-object v1, v0, Lbe/m;->g:Ljava/util/ArrayList;

    .line 67
    .line 68
    iput-object v1, v3, Lbe/m;->g:Ljava/util/ArrayList;

    .line 69
    .line 70
    iget v1, v0, Lbe/m;->h:I

    .line 71
    .line 72
    iput v1, v3, Lbe/m;->h:I

    .line 73
    .line 74
    iget-wide v1, v0, Lbe/m;->j:J

    .line 75
    .line 76
    iput-wide v1, v3, Lbe/m;->j:J

    .line 77
    .line 78
    iget-boolean v0, v0, Lbe/m;->k:Z

    .line 79
    .line 80
    iput-boolean v0, v3, Lbe/m;->k:Z

    .line 81
    .line 82
    invoke-static/range {p6 .. p6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    new-instance v1, Lbe/j;

    .line 87
    .line 88
    const/4 v12, 0x0

    .line 89
    const/4 v13, 0x0

    .line 90
    const/4 v2, 0x0

    .line 91
    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    .line 92
    .line 93
    const/4 v9, 0x0

    .line 94
    const/4 v11, 0x0

    .line 95
    const/4 v14, 0x0

    .line 96
    const-wide/16 v15, 0x0

    .line 97
    .line 98
    move-object/from16 v10, p7

    .line 99
    .line 100
    invoke-direct/range {v1 .. v16}, Lbe/j;-><init>(Lcom/google/android/gms/cast/MediaInfo;Lbe/m;Ljava/lang/Boolean;JD[JLorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 101
    .line 102
    .line 103
    return-object v1
.end method

.method public static synthetic d(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->lambda$new$0(JJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->lambda$addMediaQueueItems$4(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->lambda$renewCastToken$1(Lorg/json/JSONObject;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private filterItemsByContinuousPlayback([Lcom/apple/android/music/model/CollectionItemView;Z)[Lcom/apple/android/music/model/CollectionItemView;
    .locals 5

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    array-length v0, p1

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_2

    .line 10
    .line 11
    aget-object v3, p1, v2

    .line 12
    .line 13
    instance-of v4, v3, Lcom/apple/android/music/model/PlaybackItem;

    .line 14
    .line 15
    if-nez v4, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    move-object v4, v3

    .line 19
    check-cast v4, Lcom/apple/android/music/model/PlaybackItem;

    .line 20
    .line 21
    invoke-interface {v4}, Lcom/apple/android/music/model/PlaybackItem;->isContinuousPlayback()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-ne v4, p2, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    new-array p1, v1, [Lcom/apple/android/music/model/CollectionItemView;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, [Lcom/apple/android/music/model/CollectionItemView;

    .line 40
    .line 41
    return-object p0
.end method

.method public static synthetic g(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;Lde/h$c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->lambda$loadMediaQueueItems$3(Lde/h$c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getAutoplayItems([Lcom/apple/android/music/model/CollectionItemView;)[Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->filterItemsByContinuousPlayback([Lcom/apple/android/music/model/CollectionItemView;Z)[Lcom/apple/android/music/model/CollectionItemView;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method private getNonAutoplayItems([Lcom/apple/android/music/model/CollectionItemView;)[Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->filterItemsByContinuousPlayback([Lcom/apple/android/music/model/CollectionItemView;Z)[Lcom/apple/android/music/model/CollectionItemView;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method private getRemoteAndroidID(Lde/h;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lde/h;->c()Lbe/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lbe/n;->j:Lorg/json/JSONObject;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const-string v0, "ANDROID_ID"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    :try_start_0
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    goto :goto_0

    .line 25
    :catch_0
    move-exception p0

    .line 26
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catch_1
    move-exception p0

    .line 31
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 32
    .line 33
    .line 34
    :cond_0
    :goto_0
    return-object p1
.end method

.method private getRemoteQueueUUID(Lde/h;)Ljava/util/UUID;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lde/h;->c()Lbe/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lbe/n;->j:Lorg/json/JSONObject;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const-string v0, "localQueueUUID"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    :try_start_0
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    invoke-static {p0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 31
    .line 32
    .line 33
    move-result-object p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    goto :goto_2

    .line 35
    :catch_0
    move-exception p0

    .line 36
    goto :goto_0

    .line 37
    :catch_1
    move-exception p0

    .line 38
    goto :goto_1

    .line 39
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 44
    .line 45
    .line 46
    :cond_0
    :goto_2
    return-object p1
.end method

.method private static getShuffleModeValue(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_0

    .line 3
    .line 4
    const-string p0, "shuffleOff"

    .line 5
    .line 6
    return-object p0

    .line 7
    :cond_0
    const-string p0, "shuffleOn"

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic h(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->lambda$loadMediaQueueItems$2(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private handleAutoplayDisabled()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 11
    .line 12
    invoke-interface {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 21
    .line 22
    return-void
.end method

.method private handleCastPlaybackState(I)V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setBuffering(Z)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 9
    .line 10
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyBuffering()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const/4 v0, 0x5

    .line 15
    const/4 v1, 0x0

    .line 16
    if-ne p1, v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isBuffering()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-direct {p0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setBuffering(Z)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 28
    .line 29
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyBuffering()V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void

    .line 33
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isBuffering()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    invoke-direct {p0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setBuffering(Z)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 43
    .line 44
    invoke-interface {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyBuffering()V

    .line 45
    .line 46
    .line 47
    :cond_3
    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->convertToPlaybackState(I)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setPlaybackState(I)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castItemProducer:Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;

    .line 2
    .line 3
    return-object p0
.end method

.method private isCastReady()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastValid()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isMessageChannelReady:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->wasInitialRemoteStatusUpdated:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getAndroidID()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    :cond_1
    return v0
.end method

.method private isCastValid()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lce/i;->c()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    if-nez v0, :cond_1

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lce/i;->c()Z

    .line 21
    .line 22
    .line 23
    :cond_1
    return v0
.end method

.method private isHlsLiveRadio()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->isLiveStreaming()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private isLocalDeviceQueue()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->deviceSessionId:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getAndroidID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->deviceSessionId:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method private isRadioQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)Z
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-lez p0, :cond_1

    .line 6
    .line 7
    invoke-interface {p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerTypeAtIndex(I)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/4 p1, 0x3

    .line 12
    if-eq p0, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x6

    .line 15
    if-ne p0, p1, :cond_1

    .line 16
    .line 17
    :cond_0
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Lce/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 2
    .line 3
    return p0
.end method

.method private synthetic lambda$addMediaQueueItems$4(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->getItems()[Lbe/n;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->getStartQueueIndex()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-direct {p0, v0, v1, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->addMediaQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;[Lbe/n;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private synthetic lambda$loadMediaQueueItems$2(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V
    .locals 9

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->getItems()[Lbe/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->getItems()[Lbe/n;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->getStartQueueIndex()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->getStartPlaybackPosition()J

    .line 30
    .line 31
    .line 32
    move-result-wide v6

    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;->getPlayWhenReady()Z

    .line 34
    .line 35
    .line 36
    move-result v8

    .line 37
    move-object v1, p0

    .line 38
    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->loadMediaQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;[Lbe/n;IIJZ)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method private synthetic lambda$loadMediaQueueItems$3(Lde/h$c;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->seekInProgress:Z

    .line 3
    .line 4
    invoke-interface {p1}, Lke/k;->d()Lcom/google/android/gms/common/api/Status;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/common/api/Status;->a0()Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic lambda$new$0(JJ)V
    .locals 2

    .line 1
    iget-boolean p3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->seekInProgress:Z

    .line 2
    .line 3
    if-nez p3, :cond_1

    .line 4
    .line 5
    iget-wide p3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackPosition:J

    .line 6
    .line 7
    cmp-long v0, p1, p3

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    sub-long p3, p1, p3

    .line 12
    .line 13
    invoke-static {p3, p4}, Ljava/lang/Math;->abs(J)J

    .line 14
    .line 15
    .line 16
    move-result-wide p3

    .line 17
    const-wide/16 v0, 0x7d0

    .line 18
    .line 19
    cmp-long p3, p3, v0

    .line 20
    .line 21
    if-lez p3, :cond_0

    .line 22
    .line 23
    iget-object p3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 24
    .line 25
    invoke-interface {p3}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyPlaybackStatusUpdated()V

    .line 26
    .line 27
    .line 28
    :cond_0
    iput-wide p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackPosition:J

    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method private synthetic lambda$renewCastToken$1(Lorg/json/JSONObject;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->bagInfo:Lorg/json/JSONObject;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->sendBag()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->stop()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private synthetic lambda$replaceRemoteQueue$5(JZLcom/apple/android/music/playback/queue/PlaybackQueueManager;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueOverwriteInProgress:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getAndroidID()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    iput-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->deviceSessionId:Ljava/lang/String;

    .line 9
    .line 10
    invoke-interface {p4}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getQueueUUID()Ljava/util/UUID;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-boolean v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->wasInitialRemoteQueueLoaded:Z

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->remoteQueueUUID:Ljava/util/UUID;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    const-wide/16 v2, 0x0

    .line 27
    .line 28
    iput-wide v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackPosition:J

    .line 29
    .line 30
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 31
    .line 32
    const/4 v0, -0x1

    .line 33
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    .line 34
    .line 35
    iput-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->remoteQueueUUID:Ljava/util/UUID;

    .line 36
    .line 37
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastReady()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isHlsLiveRadio()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->loadHlsRadioStation()V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castItemProducer:Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;

    .line 54
    .line 55
    invoke-virtual {v0, p4, p1, p2, p3}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->createMediaQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->loadMediaQueueItems(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    return-void
.end method

.method private synthetic lambda$seekToPositionInternal$6(JLde/h$c;)V
    .locals 0

    .line 1
    invoke-interface {p3}, Lke/k;->d()Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/google/android/gms/common/api/Status;->a0()Z

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->seekInProgress:Z

    .line 10
    .line 11
    return-void
.end method

.method private synthetic lambda$updatePlaybackState$7()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lde/h;->h()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->handleCastPlaybackState(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private loadHlsRadioStation()V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-interface {v1, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    new-instance v4, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 15
    .line 16
    invoke-direct {v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const/4 v5, 0x1

    .line 20
    invoke-virtual {v4, v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 21
    .line 22
    .line 23
    invoke-interface {v1, v4, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    invoke-interface {v5}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_0

    .line 35
    .line 36
    const/4 v5, 0x3

    .line 37
    invoke-virtual {v4, v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->setPlayModeForContinuousPlayback(I)V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object v5, v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castItemProducer:Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;

    .line 41
    .line 42
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->build()Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {v5, v1, v3, v4, v2}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->getItemMediaInfo(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/reporting/PlayActivityEvent;I)Lcom/google/android/gms/cast/MediaInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    if-eqz v7, :cond_1

    .line 55
    .line 56
    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 57
    .line 58
    iget-object v0, v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 59
    .line 60
    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    new-instance v6, Lbe/j;

    .line 65
    .line 66
    const/16 v17, 0x0

    .line 67
    .line 68
    const/16 v18, 0x0

    .line 69
    .line 70
    const/4 v8, 0x0

    .line 71
    const-wide/16 v10, -0x1

    .line 72
    .line 73
    const-wide/high16 v12, 0x3ff0000000000000L    # 1.0

    .line 74
    .line 75
    const/4 v14, 0x0

    .line 76
    const/4 v15, 0x0

    .line 77
    const/16 v16, 0x0

    .line 78
    .line 79
    const/16 v19, 0x0

    .line 80
    .line 81
    const-wide/16 v20, 0x0

    .line 82
    .line 83
    invoke-direct/range {v6 .. v21}, Lbe/j;-><init>(Lcom/google/android/gms/cast/MediaInfo;Lbe/m;Ljava/lang/Boolean;JD[JLorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v6}, Lde/h;->q(Lbe/j;)Lcom/google/android/gms/common/api/internal/BasePendingResult;

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_1
    iget-object v0, v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 91
    .line 92
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 93
    .line 94
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    const v2, 0x7f1402f4

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    const/4 v2, 0x2

    .line 110
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyError(ILjava/lang/String;)V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method private loadMediaQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;[Lbe/n;IIJZ)V
    .locals 13

    move/from16 v0, p3

    move/from16 v1, p4

    move-wide/from16 v4, p5

    .line 2
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getQueueUUID()Ljava/util/UUID;

    move-result-object v2

    .line 3
    array-length v6, p2

    iput v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueSize:I

    .line 4
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueStartIndex:I

    .line 5
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    move-result v6

    iput v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 6
    iget-boolean v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->seekInProgress:Z

    if-nez v6, :cond_0

    .line 7
    iput-wide v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->startPlaybackPosition:J

    .line 8
    :cond_0
    iget v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    const/4 v7, -0x1

    if-ne v6, v7, :cond_1

    .line 9
    iget-object v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    invoke-virtual {v6}, Lce/e;->k()Lde/h;

    move-result-object v6

    iget-object v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    invoke-interface {v8}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    move-result-object v8

    invoke-virtual {p0, v6, v8}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getQueueEndIndexFromRemote(Lde/h;Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)I

    move-result v6

    iput v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    :cond_1
    const/4 v6, 0x1

    if-gt v0, v1, :cond_2

    .line 10
    iget v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    if-gt v1, v8, :cond_2

    move v8, v6

    goto :goto_0

    :cond_2
    const/4 v8, 0x0

    .line 11
    :goto_0
    const-string v9, ""

    if-eqz v2, :cond_3

    move-object v10, v2

    goto :goto_1

    :cond_3
    move-object v10, v9

    :goto_1
    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    iget-object v10, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    invoke-virtual {v10}, Lce/e;->k()Lde/h;

    move-result-object v10

    if-eqz v10, :cond_8

    .line 13
    invoke-virtual {v10}, Lde/h;->h()I

    move-result v11

    .line 14
    invoke-direct {p0, v10}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getRemoteQueueUUID(Lde/h;)Ljava/util/UUID;

    move-result-object v12

    .line 15
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    if-eqz v8, :cond_5

    .line 16
    invoke-virtual {v2, v12}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_4

    goto :goto_2

    .line 17
    :cond_4
    invoke-virtual {v10}, Lde/h;->c()Lbe/n;

    move-result-object p1

    .line 18
    iget-object p1, p1, Lbe/n;->j:Lorg/json/JSONObject;

    .line 19
    const-string v0, "localQueueItemId"

    const-string v1, "-1"

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v0

    .line 20
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    invoke-interface {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    move-result-object p1

    invoke-interface {p1, v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 21
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    invoke-interface {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    move-result-object p1

    invoke-virtual {p0, v10, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getQueueEndIndexFromRemote(Lde/h;Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    .line 22
    iget p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 23
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    invoke-interface {v0, v7, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyCurrentItemChanged(II)V

    .line 24
    invoke-direct {p0, v11}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->handleCastPlaybackState(I)V

    return-void

    :cond_5
    :goto_2
    if-eqz v12, :cond_6

    move-object v9, v12

    .line 25
    :cond_6
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    iput-boolean v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->forceMetadataUpdate:Z

    .line 27
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->composeMediaQueueData(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)Lorg/json/JSONObject;

    move-result-object v7

    .line 28
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    const-wide/16 v8, 0x0

    cmp-long p1, v4, v8

    if-lez p1, :cond_7

    .line 29
    iput-boolean v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->seekInProgress:Z

    .line 30
    :cond_7
    iput-boolean v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mediaQueueLoadInProgress:Z

    sub-int v2, v1, v0

    .line 31
    iget p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->repeatMode:I

    .line 32
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->convertToCastRepeatMode(I)I

    move-result p1

    move-object v0, p0

    move v3, p1

    move-object v1, p2

    move/from16 v6, p7

    .line 33
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->createMediaLoadRequest([Lbe/n;IIJZLorg/json/JSONObject;)Lbe/j;

    move-result-object p1

    invoke-virtual {v10, p1}, Lde/h;->q(Lbe/j;)Lcom/google/android/gms/common/api/internal/BasePendingResult;

    move-result-object p1

    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/f;

    invoke-direct {v1, p0}, Lcom/apple/android/music/player/mediarouter/cast/f;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V

    .line 34
    invoke-virtual {p1, v1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->h(Lke/l;)V

    :cond_8
    return-void
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->forceMetadataUpdate:Z

    .line 2
    .line 3
    return p0
.end method

.method private makeBaseItemProviderFromRemoteQueue(Lcom/apple/android/music/model/CollectionItemView;[Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/model/RadioStation;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    new-instance p2, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 7
    .line 8
    invoke-direct {p2}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance p2, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 22
    .line 23
    invoke-direct {p2, p0}, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->radioQueueSource(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_0
    new-instance p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 36
    .line 37
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance p1, Lcom/apple/android/music/player/mediarouter/cast/CastItemsDataSource;

    .line 41
    .line 42
    invoke-direct {p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastItemsDataSource;-><init>([Lcom/apple/android/music/model/CollectionItemView;)V

    .line 43
    .line 44
    .line 45
    const/4 p2, 0x0

    .line 46
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->dataSource(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0
.end method

.method private moveItemInRemoteQueueInternal(II)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 2
    .line 3
    invoke-virtual {p0}, Lce/e;->k()Lde/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Lde/h;->f()Lde/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lde/d;->d(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 v0, -0x1

    .line 20
    if-eq p1, v0, :cond_1

    .line 21
    .line 22
    const-string v0, "Must be called from the main thread."

    .line 23
    .line 24
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lde/h;->B()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    new-instance v0, Lde/o;

    .line 38
    .line 39
    invoke-direct {v0, p0, p1, p2}, Lde/o;-><init>(Lde/h;II)V

    .line 40
    .line 41
    .line 42
    invoke-static {v0}, Lde/h;->D(Lde/D;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public static bridge synthetic n(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mediaQueueLoadInProgress:Z

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic o(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->playWhenReady:Z

    .line 2
    .line 3
    return p0
.end method

.method private onMessageReceivedInternal(Ljava/lang/String;)V
    .locals 11

    .line 1
    const-string v0, "Chromecast error received: "

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz p1, :cond_1b

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    :try_start_0
    sget-object v3, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 8
    .line 9
    invoke-virtual {v3, p1}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-static {v3}, Lgk/m;->k(Lgk/l;)Lgk/y;

    .line 14
    .line 15
    .line 16
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-object v3, v2

    .line 19
    :goto_0
    if-eqz v3, :cond_1b

    .line 20
    .line 21
    :try_start_1
    const-string v4, "localQueueItemIndex"

    .line 22
    .line 23
    invoke-virtual {v3, v4}, Lgk/y;->d(Ljava/lang/String;)Lgk/l;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    const-string v5, "localQueueItemId"

    .line 28
    .line 29
    invoke-virtual {v3, v5}, Lgk/y;->d(Ljava/lang/String;)Lgk/l;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    const-string v6, "queueSize"

    .line 34
    .line 35
    invoke-virtual {v3, v6}, Lgk/y;->d(Ljava/lang/String;)Lgk/l;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    const-string v7, "currentIndex"

    .line 40
    .line 41
    invoke-virtual {v3, v7}, Lgk/y;->d(Ljava/lang/String;)Lgk/l;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    const-string v8, "status"

    .line 46
    .line 47
    invoke-virtual {v3, v8}, Lgk/y;->d(Ljava/lang/String;)Lgk/l;

    .line 48
    .line 49
    .line 50
    iget-boolean v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->wasInitialRemoteStatusUpdated:Z

    .line 51
    .line 52
    if-nez v8, :cond_7

    .line 53
    .line 54
    const-string v8, "ANDROID_ID"

    .line 55
    .line 56
    invoke-virtual {v3, v8}, Lgk/y;->d(Ljava/lang/String;)Lgk/l;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getAndroidID()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    if-eqz v8, :cond_6

    .line 65
    .line 66
    instance-of v10, v8, Lgk/B;

    .line 67
    .line 68
    if-eqz v10, :cond_0

    .line 69
    .line 70
    check-cast v8, Lgk/B;

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_0
    move-object v8, v2

    .line 74
    :goto_1
    if-eqz v8, :cond_1

    .line 75
    .line 76
    invoke-static {v8}, Lgk/m;->g(Lgk/B;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    goto :goto_2

    .line 81
    :cond_1
    move-object v8, v2

    .line 82
    :goto_2
    const-string v10, "ASSISTANT"

    .line 83
    .line 84
    invoke-virtual {v8, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result v10

    .line 88
    if-eqz v10, :cond_4

    .line 89
    .line 90
    iput-boolean v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueOverwriteInProgress:Z

    .line 91
    .line 92
    iput-object v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->deviceSessionId:Ljava/lang/String;

    .line 93
    .line 94
    const/4 v8, 0x0

    .line 95
    iput v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueStartIndex:I

    .line 96
    .line 97
    if-eqz v6, :cond_2

    .line 98
    .line 99
    invoke-static {v6}, Lcom/apple/android/music/utils/B0;->j(Lgk/l;)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    sub-int/2addr v8, v1

    .line 108
    iput v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    .line 109
    .line 110
    :cond_2
    if-eqz v7, :cond_3

    .line 111
    .line 112
    invoke-static {v7}, Lcom/apple/android/music/utils/B0;->j(Lgk/l;)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    iput v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 121
    .line 122
    :cond_3
    iget-object v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 123
    .line 124
    invoke-virtual {v8}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->reset()V

    .line 125
    .line 126
    .line 127
    iget-object v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 128
    .line 129
    invoke-virtual {v8}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->startLoading()V

    .line 130
    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_4
    invoke-virtual {v8, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 134
    .line 135
    .line 136
    move-result v10

    .line 137
    if-nez v10, :cond_5

    .line 138
    .line 139
    iput-boolean v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueOverwriteInProgress:Z

    .line 140
    .line 141
    iput-object v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->deviceSessionId:Ljava/lang/String;

    .line 142
    .line 143
    iget-object v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 144
    .line 145
    invoke-interface {v8}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyRequiresQueueOverwrite()V

    .line 146
    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_5
    iput-object v9, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->deviceSessionId:Ljava/lang/String;

    .line 150
    .line 151
    iget-object v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 152
    .line 153
    invoke-interface {v8}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyInitComplete()V

    .line 154
    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_6
    iput-object v9, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->deviceSessionId:Ljava/lang/String;

    .line 158
    .line 159
    iget-object v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 160
    .line 161
    invoke-interface {v8}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyInitComplete()V

    .line 162
    .line 163
    .line 164
    :goto_3
    iput-boolean v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->wasInitialRemoteStatusUpdated:Z

    .line 165
    .line 166
    :cond_7
    iget-boolean v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->wasInitialRemoteQueueLoaded:Z

    .line 167
    .line 168
    if-nez v8, :cond_11

    .line 169
    .line 170
    const-string v8, "localQueueUUID"

    .line 171
    .line 172
    invoke-virtual {v3, v8}, Lgk/y;->d(Ljava/lang/String;)Lgk/l;

    .line 173
    .line 174
    .line 175
    move-result-object v8

    .line 176
    if-eqz v8, :cond_11

    .line 177
    .line 178
    instance-of v9, v8, Lgk/B;

    .line 179
    .line 180
    if-eqz v9, :cond_8

    .line 181
    .line 182
    check-cast v8, Lgk/B;

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_8
    move-object v8, v2

    .line 186
    :goto_4
    if-eqz v8, :cond_9

    .line 187
    .line 188
    invoke-static {v8}, Lgk/m;->g(Lgk/B;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v8

    .line 192
    goto :goto_5

    .line 193
    :cond_9
    move-object v8, v2

    .line 194
    :goto_5
    invoke-static {v8}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 195
    .line 196
    .line 197
    move-result-object v8

    .line 198
    iput-object v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->remoteQueueUUID:Ljava/util/UUID;

    .line 199
    .line 200
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    const-string v8, "currentPosition"

    .line 204
    .line 205
    invoke-virtual {v3, v8}, Lgk/y;->d(Ljava/lang/String;)Lgk/l;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    if-eqz v8, :cond_c

    .line 210
    .line 211
    instance-of v9, v8, Lgk/B;

    .line 212
    .line 213
    if-eqz v9, :cond_a

    .line 214
    .line 215
    check-cast v8, Lgk/B;

    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_a
    move-object v8, v2

    .line 219
    :goto_6
    if-eqz v8, :cond_b

    .line 220
    .line 221
    invoke-static {v8}, Lgk/m;->n(Lgk/B;)Ljava/lang/Long;

    .line 222
    .line 223
    .line 224
    move-result-object v8

    .line 225
    goto :goto_7

    .line 226
    :cond_b
    move-object v8, v2

    .line 227
    :goto_7
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 228
    .line 229
    .line 230
    move-result-wide v8

    .line 231
    iput-wide v8, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackPosition:J

    .line 232
    .line 233
    :cond_c
    if-eqz v4, :cond_10

    .line 234
    .line 235
    if-eqz v5, :cond_10

    .line 236
    .line 237
    if-eqz v6, :cond_10

    .line 238
    .line 239
    if-eqz v7, :cond_10

    .line 240
    .line 241
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 242
    .line 243
    invoke-interface {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 244
    .line 245
    .line 246
    move-result-object v4

    .line 247
    instance-of v8, v5, Lgk/B;

    .line 248
    .line 249
    if-eqz v8, :cond_d

    .line 250
    .line 251
    move-object v8, v5

    .line 252
    check-cast v8, Lgk/B;

    .line 253
    .line 254
    goto :goto_8

    .line 255
    :cond_d
    move-object v8, v2

    .line 256
    :goto_8
    if-eqz v8, :cond_e

    .line 257
    .line 258
    invoke-static {v8}, Lgk/m;->n(Lgk/B;)Ljava/lang/Long;

    .line 259
    .line 260
    .line 261
    move-result-object v8

    .line 262
    goto :goto_9

    .line 263
    :cond_e
    move-object v8, v2

    .line 264
    :goto_9
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 265
    .line 266
    .line 267
    move-result-wide v8

    .line 268
    invoke-interface {v4, v8, v9}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    iput v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 273
    .line 274
    invoke-static {v6}, Lcom/apple/android/music/utils/B0;->j(Lgk/l;)Ljava/lang/Integer;

    .line 275
    .line 276
    .line 277
    move-result-object v6

    .line 278
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 279
    .line 280
    .line 281
    move-result v6

    .line 282
    invoke-static {v7}, Lcom/apple/android/music/utils/B0;->j(Lgk/l;)Ljava/lang/Integer;

    .line 283
    .line 284
    .line 285
    move-result-object v7

    .line 286
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 287
    .line 288
    .line 289
    move-result v7

    .line 290
    sub-int/2addr v6, v7

    .line 291
    add-int/2addr v6, v4

    .line 292
    sub-int/2addr v6, v1

    .line 293
    iput v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    .line 294
    .line 295
    instance-of v4, v5, Lgk/B;

    .line 296
    .line 297
    if-eqz v4, :cond_f

    .line 298
    .line 299
    check-cast v5, Lgk/B;

    .line 300
    .line 301
    goto :goto_a

    .line 302
    :cond_f
    move-object v5, v2

    .line 303
    :goto_a
    if-eqz v5, :cond_10

    .line 304
    .line 305
    invoke-static {v5}, Lgk/m;->n(Lgk/B;)Ljava/lang/Long;

    .line 306
    .line 307
    .line 308
    :cond_10
    iput-boolean v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->wasInitialRemoteQueueLoaded:Z

    .line 309
    .line 310
    :cond_11
    iget v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    .line 311
    .line 312
    const/4 v5, -0x1

    .line 313
    if-ne v4, v5, :cond_12

    .line 314
    .line 315
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 316
    .line 317
    invoke-virtual {v4}, Lce/e;->k()Lde/h;

    .line 318
    .line 319
    .line 320
    move-result-object v4

    .line 321
    iget-object v6, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 322
    .line 323
    invoke-interface {v6}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 324
    .line 325
    .line 326
    move-result-object v6

    .line 327
    invoke-virtual {p0, v4, v6}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getQueueEndIndexFromRemote(Lde/h;Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)I

    .line 328
    .line 329
    .line 330
    move-result v4

    .line 331
    iput v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    .line 332
    .line 333
    :cond_12
    const-string v4, "error"

    .line 334
    .line 335
    invoke-virtual {v3, v4}, Lgk/y;->d(Ljava/lang/String;)Lgk/l;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    if-eqz v3, :cond_1b

    .line 340
    .line 341
    instance-of v4, v3, Lgk/y;

    .line 342
    .line 343
    if-eqz v4, :cond_13

    .line 344
    .line 345
    check-cast v3, Lgk/y;

    .line 346
    .line 347
    goto :goto_b

    .line 348
    :cond_13
    move-object v3, v2

    .line 349
    :goto_b
    if-eqz v3, :cond_1a

    .line 350
    .line 351
    const-string v4, "errorCode"

    .line 352
    .line 353
    invoke-virtual {v3, v4}, Lgk/y;->d(Ljava/lang/String;)Lgk/l;

    .line 354
    .line 355
    .line 356
    move-result-object v4

    .line 357
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    instance-of v6, v4, Lgk/B;

    .line 361
    .line 362
    if-eqz v6, :cond_14

    .line 363
    .line 364
    check-cast v4, Lgk/B;

    .line 365
    .line 366
    goto :goto_c

    .line 367
    :cond_14
    move-object v4, v2

    .line 368
    :goto_c
    if-eqz v4, :cond_15

    .line 369
    .line 370
    invoke-static {v4}, Lgk/m;->g(Lgk/B;)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v4

    .line 374
    goto :goto_d

    .line 375
    :cond_15
    move-object v4, v2

    .line 376
    :goto_d
    const-string v6, "MK_LICENSE_ISSUE"

    .line 377
    .line 378
    invoke-virtual {v6, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 379
    .line 380
    .line 381
    move-result v6

    .line 382
    if-eqz v6, :cond_16

    .line 383
    .line 384
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->stop()V

    .line 385
    .line 386
    .line 387
    goto :goto_e

    .line 388
    :cond_16
    const-string v6, "MK_EXPIRED_TOKEN"

    .line 389
    .line 390
    invoke-virtual {v6, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 391
    .line 392
    .line 393
    move-result v6

    .line 394
    if-nez v6, :cond_17

    .line 395
    .line 396
    const-string v6, "MK_INSTANCE_ERROR"

    .line 397
    .line 398
    invoke-virtual {v6, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 399
    .line 400
    .line 401
    move-result v4

    .line 402
    if-eqz v4, :cond_18

    .line 403
    .line 404
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->stop()V

    .line 405
    .line 406
    .line 407
    iput-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->bagInfo:Lorg/json/JSONObject;

    .line 408
    .line 409
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->renewCastToken()V

    .line 410
    .line 411
    .line 412
    :cond_18
    :goto_e
    const-string v4, "customData"

    .line 413
    .line 414
    invoke-virtual {v3, v4}, Lgk/y;->d(Ljava/lang/String;)Lgk/l;

    .line 415
    .line 416
    .line 417
    move-result-object v3

    .line 418
    instance-of v4, v3, Lgk/y;

    .line 419
    .line 420
    if-eqz v4, :cond_19

    .line 421
    .line 422
    move-object v2, v3

    .line 423
    check-cast v2, Lgk/y;

    .line 424
    .line 425
    :cond_19
    if-eqz v2, :cond_1a

    .line 426
    .line 427
    const-string v3, "dialog"

    .line 428
    .line 429
    invoke-virtual {v2, v3}, Lgk/y;->d(Ljava/lang/String;)Lgk/l;

    .line 430
    .line 431
    .line 432
    move-result-object v3

    .line 433
    if-eqz v3, :cond_1a

    .line 434
    .line 435
    iget-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castErrorHandler:Lcom/apple/android/music/player/mediarouter/cast/CastErrorHandler;

    .line 436
    .line 437
    invoke-virtual {v2}, Lgk/y;->toString()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    invoke-virtual {v3, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastErrorHandler;->handleError(Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    :cond_1a
    new-instance v2, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;

    .line 445
    .line 446
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object p1

    .line 450
    invoke-direct {v2, p1, v5}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;-><init>(Ljava/lang/String;I)V

    .line 451
    .line 452
    .line 453
    invoke-static {v2}, Ldc/c;->c(Ljava/lang/Throwable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 454
    .line 455
    .line 456
    :catch_1
    :cond_1b
    iget-boolean p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isMessageChannelReady:Z

    .line 457
    .line 458
    if-nez p1, :cond_1c

    .line 459
    .line 460
    iput-boolean v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isMessageChannelReady:Z

    .line 461
    .line 462
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastReady()Z

    .line 463
    .line 464
    .line 465
    move-result p1

    .line 466
    if-eqz p1, :cond_1c

    .line 467
    .line 468
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castItemProducer:Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;

    .line 469
    .line 470
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 471
    .line 472
    invoke-interface {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    iget-wide v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->startPlaybackPosition:J

    .line 477
    .line 478
    iget-boolean v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->playWhenReady:Z

    .line 479
    .line 480
    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->createMediaQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 481
    .line 482
    .line 483
    move-result-object p1

    .line 484
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->loadMediaQueueItems(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V

    .line 485
    .line 486
    .line 487
    :cond_1c
    return-void
.end method

.method public static bridge synthetic p(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    .line 2
    .line 3
    return p0
.end method

.method private pauseInternal()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 9
    .line 10
    invoke-virtual {p0}, Lce/e;->k()Lde/h;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_2

    .line 15
    .line 16
    invoke-virtual {p0}, Lde/h;->h()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x2

    .line 21
    if-ne v0, v1, :cond_2

    .line 22
    .line 23
    const-string v0, "Must be called from the main thread."

    .line 24
    .line 25
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lde/h;->B()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    new-instance v0, Lde/s;

    .line 39
    .line 40
    invoke-direct {v0, p0}, Lde/s;-><init>(Lde/h;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, Lde/h;->D(Lde/D;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    :goto_0
    return-void
.end method

.method private playInternal()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastValid()Z

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastReady()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x1

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iput-boolean v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->playWhenReady:Z

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 15
    .line 16
    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_9

    .line 21
    .line 22
    invoke-virtual {v0}, Lde/h;->h()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_8

    .line 27
    .line 28
    if-eq v2, v1, :cond_5

    .line 29
    .line 30
    const/4 v3, 0x2

    .line 31
    if-eq v2, v3, :cond_4

    .line 32
    .line 33
    const/4 v3, 0x3

    .line 34
    if-eq v2, v3, :cond_2

    .line 35
    .line 36
    const/4 v0, 0x4

    .line 37
    if-eq v2, v0, :cond_8

    .line 38
    .line 39
    const/4 v0, 0x5

    .line 40
    if-ne v2, v0, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    .line 44
    .line 45
    const-string v0, "playInternal() unknown state: "

    .line 46
    .line 47
    invoke-static {v2, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {p0, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-virtual {v0}, Lde/h;->f()Lde/d;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-eqz p0, :cond_9

    .line 60
    .line 61
    invoke-virtual {p0}, Lde/d;->b()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-lez v1, :cond_9

    .line 66
    .line 67
    invoke-virtual {p0}, Lde/d;->b()I

    .line 68
    .line 69
    .line 70
    const-string p0, "Must be called from the main thread."

    .line 71
    .line 72
    invoke-static {p0}, Lne/m;->d(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0}, Lde/h;->B()Z

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    if-nez p0, :cond_3

    .line 80
    .line 81
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_3
    new-instance p0, Lde/u;

    .line 86
    .line 87
    invoke-direct {p0, v0}, Lde/u;-><init>(Lde/h;)V

    .line 88
    .line 89
    .line 90
    invoke-static {p0}, Lde/h;->D(Lde/D;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_4
    const/4 v0, 0x0

    .line 95
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->playWhenReady:Z

    .line 96
    .line 97
    return-void

    .line 98
    :cond_5
    invoke-virtual {v0}, Lde/h;->f()Lde/d;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    iput-boolean v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->playWhenReady:Z

    .line 103
    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    invoke-virtual {v0}, Lde/d;->b()I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-nez v0, :cond_9

    .line 111
    .line 112
    :cond_6
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isHlsLiveRadio()Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_7

    .line 117
    .line 118
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->loadHlsRadioStation()V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castItemProducer:Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;

    .line 123
    .line 124
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 125
    .line 126
    invoke-interface {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getCurrentPosition()J

    .line 131
    .line 132
    .line 133
    move-result-wide v2

    .line 134
    iget-boolean v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->playWhenReady:Z

    .line 135
    .line 136
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->createMediaQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->loadMediaQueueItems(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :cond_8
    :goto_0
    iput-boolean v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->playWhenReady:Z

    .line 145
    .line 146
    :cond_9
    return-void
.end method

.method public static bridge synthetic q(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->startPlaybackPosition:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static bridge synthetic r(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackPosition:J

    .line 4
    .line 5
    return-void
.end method

.method private removeItemFromRemoteQueueInternal(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 5
    .line 6
    invoke-virtual {p0}, Lce/e;->k()Lde/h;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lde/h;->f()Lde/d;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lde/d;->d(I)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    const/4 p2, -0x1

    .line 23
    if-eq p1, p2, :cond_1

    .line 24
    .line 25
    const-string p2, "Must be called from the main thread."

    .line 26
    .line 27
    invoke-static {p2}, Lne/m;->d(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lde/h;->B()Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-nez p2, :cond_0

    .line 35
    .line 36
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    new-instance p2, Lde/m;

    .line 41
    .line 42
    invoke-direct {p2, p0, p1}, Lde/m;-><init>(Lde/h;I)V

    .line 43
    .line 44
    .line 45
    invoke-static {p2}, Lde/h;->D(Lde/D;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method private renewCastToken()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->musicTokenProvider:Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->fetchCastBag(Z)Lzh/m;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, LI3/B;

    .line 9
    .line 10
    invoke-direct {v1, p0}, LI3/B;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    sget-object v2, LFh/a;->e:LFh/a$j;

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception v0

    .line 20
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->stop()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static bridge synthetic s(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 2
    .line 3
    return-void
.end method

.method private seekToPositionInternal(J)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iput-wide p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->startPlaybackPosition:J

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 11
    .line 12
    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_4

    .line 17
    .line 18
    invoke-virtual {v0}, Lde/h;->h()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {v0}, Lde/h;->o()Z

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lde/h;->n()Z

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    if-eq v1, v2, :cond_3

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    if-eq v1, v3, :cond_2

    .line 35
    .line 36
    const/4 v3, 0x3

    .line 37
    if-eq v1, v3, :cond_2

    .line 38
    .line 39
    const/4 v0, 0x4

    .line 40
    if-eq v1, v0, :cond_3

    .line 41
    .line 42
    const/4 v0, 0x5

    .line 43
    if-ne v1, v0, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    .line 47
    .line 48
    const-string p1, "seekToPositionInternal() unknown state: "

    .line 49
    .line 50
    invoke-static {v1, p1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_2
    iput-wide p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackPosition:J

    .line 59
    .line 60
    new-instance v1, Lbe/o;

    .line 61
    .line 62
    invoke-direct {v1, p1, p2}, Lbe/o;-><init>(J)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Lde/h;->u(Lbe/o;)Lcom/google/android/gms/common/api/internal/BasePendingResult;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/e;

    .line 70
    .line 71
    invoke-direct {v1, p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/e;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;J)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->h(Lke/l;)V

    .line 75
    .line 76
    .line 77
    iput-boolean v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->seekInProgress:Z

    .line 78
    .line 79
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 80
    .line 81
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyBuffering()V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_3
    :goto_0
    iput-boolean v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->seekInProgress:Z

    .line 86
    .line 87
    iput-wide p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->startPlaybackPosition:J

    .line 88
    .line 89
    :cond_4
    return-void
.end method

.method private sendBagInternal()V
    .locals 6

    .line 1
    :try_start_0
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 8
    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->bagInfo:Lorg/json/JSONObject;

    .line 12
    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    new-instance v1, Lorg/json/JSONObject;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->bagInfo:Lorg/json/JSONObject;

    .line 18
    .line 19
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v2, "deviceLang"

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 43
    .line 44
    .line 45
    const-string v0, "namespace_key"

    .line 46
    .line 47
    const-string v2, "urn:x-cast:applemusic"

    .line 48
    .line 49
    invoke-virtual {v1, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 50
    .line 51
    .line 52
    const-string v0, "useListeningHistory"

    .line 53
    .line 54
    invoke-static {}, Lja/u0;->d()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    invoke-virtual {v1, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 59
    .line 60
    .line 61
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 70
    .line 71
    .line 72
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    const/4 v2, 0x1

    .line 74
    const-string v3, "autoPlay"

    .line 75
    .line 76
    const/4 v4, 0x0

    .line 77
    if-eqz v0, :cond_0

    .line 78
    .line 79
    :try_start_1
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->flags()Lcom/apple/android/music/storeapi/model/AccountFlags;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    invoke-virtual {v5, v3}, Lcom/apple/android/music/storeapi/model/AccountFlags;->hasFlag(Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_0

    .line 88
    .line 89
    move v5, v2

    .line 90
    goto :goto_0

    .line 91
    :cond_0
    move v5, v4

    .line 92
    :goto_0
    if-eqz v5, :cond_2

    .line 93
    .line 94
    if-eqz v5, :cond_1

    .line 95
    .line 96
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->flags()Lcom/apple/android/music/storeapi/model/AccountFlags;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/storeapi/model/AccountFlags;->getFlag(Ljava/lang/String;Z)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_1
    move v2, v4

    .line 108
    :goto_1
    const-string v0, "continuousPlayback"

    .line 109
    .line 110
    invoke-virtual {v1, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 111
    .line 112
    .line 113
    :cond_2
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    const-string v0, "bag"

    .line 117
    .line 118
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->sendMessageToCast(Ljava/lang/String;Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :cond_3
    new-instance p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;

    .line 123
    .line 124
    const-string v0, "sendBagInternal ERROR invalid bagInfo"

    .line 125
    .line 126
    const/4 v1, -0x1

    .line 127
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;-><init>(Ljava/lang/String;I)V

    .line 128
    .line 129
    .line 130
    invoke-static {p0}, Ldc/c;->c(Ljava/lang/Throwable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 131
    .line 132
    .line 133
    :catch_0
    return-void
.end method

.method private sendMessageToCast(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    :catch_0
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 13
    .line 14
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const-string p2, "Must be called from the main thread."

    .line 22
    .line 23
    invoke-static {p2}, Lne/m;->d(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lce/e;->i:Lbe/Q;

    .line 27
    .line 28
    const/4 p2, 0x0

    .line 29
    if-nez p0, :cond_0

    .line 30
    .line 31
    new-instance p0, Lcom/google/android/gms/common/api/Status;

    .line 32
    .line 33
    const/16 p1, 0x11

    .line 34
    .line 35
    invoke-direct {p0, p1, p2, p2, p2}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 36
    .line 37
    .line 38
    new-instance p1, Lle/o;

    .line 39
    .line 40
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-direct {p1, p2}, Lcom/google/android/gms/common/api/internal/BasePendingResult;-><init>(Landroid/os/Looper;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, p0}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->g(Lke/k;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const-string v0, "urn:x-cast:applemusic"

    .line 52
    .line 53
    invoke-virtual {p0, v0, p1}, Lbe/Q;->l(Ljava/lang/String;Ljava/lang/String;)LVe/F;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    new-instance p1, Lcom/google/android/gms/internal/cast/e0;

    .line 58
    .line 59
    invoke-direct {p1, p2}, Lcom/google/android/gms/common/api/internal/BasePendingResult;-><init>(Lle/D;)V

    .line 60
    .line 61
    .line 62
    new-instance p2, Lcom/google/android/gms/internal/cast/g0;

    .line 63
    .line 64
    invoke-direct {p2, p1}, Lcom/google/android/gms/internal/cast/g0;-><init>(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, p2}, LVe/F;->f(LVe/g;)LVe/F;

    .line 68
    .line 69
    .line 70
    new-instance p2, Lcom/google/android/gms/internal/cast/f0;

    .line 71
    .line 72
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object p1, p2, Lcom/google/android/gms/internal/cast/f0;->a:Ljava/lang/Object;

    .line 76
    .line 77
    invoke-virtual {p0, p2}, LVe/F;->d(LVe/f;)LVe/F;

    .line 78
    .line 79
    .line 80
    :goto_0
    return-void
.end method

.method private setBuffering(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isBuffering:Z

    .line 2
    .line 3
    return-void
.end method

.method private setRepeatModeInternal(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 9
    .line 10
    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->convertToCastRepeatMode(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    const-string p1, "Must be called from the main thread."

    .line 21
    .line 22
    invoke-static {p1}, Lne/m;->d(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lde/h;->B()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    new-instance p1, Lde/l;

    .line 36
    .line 37
    invoke-direct {p1, v0, p0}, Lde/l;-><init>(Lde/h;I)V

    .line 38
    .line 39
    .line 40
    invoke-static {p1}, Lde/h;->D(Lde/D;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    :goto_0
    return-void
.end method

.method private skipToItemAtIndexInternal(I)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueStartIndex:I

    .line 2
    .line 3
    sub-int/2addr p1, v0

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastValid()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 12
    .line 13
    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    invoke-virtual {v0}, Lde/h;->f()Lde/d;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_3

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Lde/d;->d(I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/4 v2, -0x1

    .line 30
    if-eq p1, v2, :cond_2

    .line 31
    .line 32
    const-string v1, "Must be called from the main thread."

    .line 33
    .line 34
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Lde/h;->B()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    new-instance v1, Lde/n;

    .line 48
    .line 49
    invoke-direct {v1, v0, p1}, Lde/n;-><init>(Lde/h;I)V

    .line 50
    .line 51
    .line 52
    invoke-static {v1}, Lde/h;->D(Lde/D;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    const-wide/16 v0, 0x0

    .line 56
    .line 57
    iput-wide v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->startPlaybackPosition:J

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    invoke-virtual {v1}, Lde/d;->b()I

    .line 61
    .line 62
    .line 63
    :cond_3
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 64
    .line 65
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyBuffering()V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method private skipToNextItemInternal()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastValid()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 9
    .line 10
    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lde/h;->r()V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 20
    .line 21
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyBuffering()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private skipToPreviousItemInternal()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastValid()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 9
    .line 10
    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lde/h;->s()V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 20
    .line 21
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyBuffering()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private stopInternal()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastValid()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 9
    .line 10
    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    const-string v1, "Must be called from the main thread."

    .line 17
    .line 18
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lde/h;->B()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-static {}, Lde/h;->A()Lde/z;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    new-instance v1, Lde/t;

    .line 32
    .line 33
    invoke-direct {v1, v0}, Lde/t;-><init>(Lde/h;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v1}, Lde/h;->D(Lde/D;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    const-wide/16 v0, 0x0

    .line 40
    .line 41
    iput-wide v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->startPlaybackPosition:J

    .line 42
    .line 43
    :cond_2
    :goto_1
    return-void
.end method

.method public static bridge synthetic t(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->forceMetadataUpdate:Z

    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic u(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->playWhenReady:Z

    .line 3
    .line 4
    return-void
.end method

.method private updateCastVolumeFromSession()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastValid()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 8
    .line 9
    invoke-virtual {v0}, Lce/e;->l()D

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    double-to-float v0, v0

    .line 14
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castVolume:F

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const-string v1, "Must be called from the main thread."

    .line 22
    .line 23
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, v0, Lce/e;->i:Lbe/Q;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Lbe/Q;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0}, Lbe/Q;->i()V

    .line 37
    .line 38
    .line 39
    iget-boolean v0, v0, Lbe/Q;->x:Z

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v0, 0x0

    .line 46
    :goto_0
    iput-boolean v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castIsMuted:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    :catch_0
    :cond_1
    return-void
.end method

.method private updateContinuousPlaybackInternal(Z)V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "continuousPlayback"

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->sendMessageToCast(Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;

    .line 16
    .line 17
    const-string v1, "updateContinuousPlaybackInternal() ERROR invalid continuousPlayback"

    .line 18
    .line 19
    const/4 v2, -0x1

    .line 20
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;-><init>(Ljava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    :catch_0
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->onContinuousPlaybackChanged(Z)V

    .line 29
    .line 30
    .line 31
    if-nez p1, :cond_1

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->handleAutoplayDisabled()V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method private updateLyricsDisplayInternal(Z)V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "lyricsLang"

    .line 11
    .line 12
    const-string v2, "default"

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 15
    .line 16
    .line 17
    const-string v1, "position"

    .line 18
    .line 19
    iget-wide v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackPosition:J

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 22
    .line 23
    .line 24
    const-string v1, "displayed"

    .line 25
    .line 26
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    const-string p1, "lyrics"

    .line 33
    .line 34
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->sendMessageToCast(Ljava/lang/String;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    new-instance p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;

    .line 39
    .line 40
    const-string p1, "updateLyricsDisplayInternal ERROR invalid lyricsBag"

    .line 41
    .line 42
    const/4 v0, -0x1

    .line 43
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;-><init>(Ljava/lang/String;I)V

    .line 44
    .line 45
    .line 46
    invoke-static {p0}, Ldc/c;->c(Ljava/lang/Throwable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    :catch_0
    return-void
.end method

.method private updatePlaybackState()V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, LJ4/Z0;

    .line 11
    .line 12
    const/4 v2, 0x4

    .line 13
    invoke-direct {v1, p0, v2}, LJ4/Z0;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static bridge synthetic v(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->startPlaybackPosition:J

    .line 4
    .line 5
    return-void
.end method

.method public static bridge synthetic w(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->handleCastPlaybackState(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic x(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastValid()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static bridge synthetic y(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->updateCastVolumeFromSession()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addItemsToRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castItemProducer:Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->createMediaQueueItemsFromIndex(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->addMediaQueueItems(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public canSeek()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isHlsLiveRadio()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    iget-boolean p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->canSeek:Z

    .line 10
    .line 11
    return p0
.end method

.method public clearRemoteQueue()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x33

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

.method public clearRemoteQueueInternal()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastValid()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 9
    .line 10
    invoke-virtual {v0}, Lce/e;->k()Lde/h;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lde/h;->f()Lde/d;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lde/d;->b()I

    .line 19
    .line 20
    .line 21
    const/4 v0, -0x1

    .line 22
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueStartIndex:I

    .line 23
    .line 24
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 28
    .line 29
    const-wide/16 v0, 0x0

    .line 30
    .line 31
    iput-wide v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->startPlaybackPosition:J

    .line 32
    .line 33
    return-void
.end method

.method public getAndroidID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "android_id"

    .line 8
    .line 9
    invoke-static {p0, v0}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public getCurrentPlaybackState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackState:I

    .line 2
    .line 3
    return p0
.end method

.method public getCurrentPosition()J
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isHlsLiveRadio()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-wide/16 v0, -0x1

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-wide v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackPosition:J

    .line 11
    .line 12
    return-wide v0
.end method

.method public getCurrentQueueIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public getQueueEndIndexFromRemote(Lde/h;Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)I
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Lde/h;->f()Lde/d;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lde/d;->b()I

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lde/d;->c()[I

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lde/d;->b()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-lez p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lde/d;->b()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    add-int/lit8 p1, p1, -0x1

    .line 25
    .line 26
    const-string v0, "Must be called from the main thread."

    .line 27
    .line 28
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lde/d;->a(I)Lbe/n;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_1

    .line 36
    .line 37
    iget-object p0, p0, Lbe/n;->j:Lorg/json/JSONObject;

    .line 38
    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    const-string p1, "localQueueItemId"

    .line 42
    .line 43
    const-wide/16 v0, -0x1

    .line 44
    .line 45
    invoke-virtual {p0, p1, v0, v1}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 46
    .line 47
    .line 48
    move-result-wide p0

    .line 49
    invoke-interface {p2, p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    return p0

    .line 54
    :cond_1
    :goto_0
    const/4 p0, -0x1

    .line 55
    return p0
.end method

.method public getRepeatMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->repeatMode:I

    .line 2
    .line 3
    return p0
.end method

.method public getShuffleMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->shuffleMode:I

    .line 2
    .line 3
    return p0
.end method

.method public getVolume()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castVolume:F

    .line 2
    .line 3
    return p0
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 3

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    :pswitch_0
    goto :goto_0

    .line 9
    :pswitch_1
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 10
    .line 11
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 12
    .line 13
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->moveItemInRemoteQueueInternal(II)V

    .line 14
    .line 15
    .line 16
    return v2

    .line 17
    :pswitch_2
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 20
    .line 21
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 22
    .line 23
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->removeItemFromRemoteQueueInternal(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V

    .line 24
    .line 25
    .line 26
    return v2

    .line 27
    :pswitch_3
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->clearRemoteQueueInternal()V

    .line 28
    .line 29
    .line 30
    return v2

    .line 31
    :pswitch_4
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 32
    .line 33
    if-lez p1, :cond_0

    .line 34
    .line 35
    move v1, v2

    .line 36
    :cond_0
    invoke-direct {p0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->updateContinuousPlaybackInternal(Z)V

    .line 37
    .line 38
    .line 39
    return v2

    .line 40
    :pswitch_5
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 41
    .line 42
    if-lez p1, :cond_1

    .line 43
    .line 44
    move v1, v2

    .line 45
    :cond_1
    invoke-direct {p0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->updateLyricsDisplayInternal(Z)V

    .line 46
    .line 47
    .line 48
    return v2

    .line 49
    :pswitch_6
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, Ljava/lang/String;

    .line 52
    .line 53
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->onMessageReceivedInternal(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return v2

    .line 57
    :pswitch_7
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->sendBagInternal()V

    .line 58
    .line 59
    .line 60
    return v2

    .line 61
    :pswitch_8
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 62
    .line 63
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->setRepeatModeInternal(I)V

    .line 64
    .line 65
    .line 66
    return v2

    .line 67
    :pswitch_9
    invoke-static {p1}, Lcom/apple/android/music/playback/util/HandlerUtil;->unpackLongFromMessageArgs(Landroid/os/Message;)J

    .line 68
    .line 69
    .line 70
    move-result-wide v0

    .line 71
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->seekToPositionInternal(J)V

    .line 72
    .line 73
    .line 74
    return v2

    .line 75
    :pswitch_a
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 76
    .line 77
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->skipToItemAtIndexInternal(I)V

    .line 78
    .line 79
    .line 80
    :goto_0
    return v1

    .line 81
    :pswitch_b
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->skipToPreviousItemInternal()V

    .line 82
    .line 83
    .line 84
    return v2

    .line 85
    :pswitch_c
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->skipToNextItemInternal()V

    .line 86
    .line 87
    .line 88
    return v2

    .line 89
    :pswitch_d
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->stopInternal()V

    .line 90
    .line 91
    .line 92
    return v2

    .line 93
    :pswitch_e
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->pauseInternal()V

    .line 94
    .line 95
    .line 96
    return v2

    .line 97
    :pswitch_f
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->playInternal()V

    .line 98
    .line 99
    .line 100
    return v2

    .line 101
    :pswitch_data_0
    .packed-switch 0x1f
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public isAssistantQueue()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->deviceSessionId:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "ASSISTANT"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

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

.method public isBuffering()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isBuffering:Z

    .line 2
    .line 3
    return p0
.end method

.method public isMute()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castIsMuted:Z

    .line 2
    .line 3
    return p0
.end method

.method public loadMediaQueueItems(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    new-instance v1, LJ4/P1;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2, p1}, LJ4/P1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public moveItemInRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x35

    .line 4
    .line 5
    invoke-virtual {p0, v0, p2, p3, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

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

.method public onAutoplayItemsInserted()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->appendContinuousProviderFromRemoteQueue()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onContinuousPlaybackChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public onContinuousPlaybackModeChanged(I)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p1, v0, :cond_0

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->remoteAutoplayProviderAdded:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public onMessageReceived(Lcom/google/android/gms/cast/CastDevice;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 5
    .line 6
    const/16 p1, 0x2a

    .line 7
    .line 8
    invoke-virtual {p0, p1, p3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onRemoteQueueDeviceSessionId(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->deviceSessionId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->deviceSessionId:Ljava/lang/String;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onRemoteQueueItemsInserted([Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onRemoteQueueLoadComplete(Lcom/apple/android/music/model/CollectionItemView;[Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 3

    .line 1
    if-eqz p2, :cond_6

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->getNonAutoplayItems([Lcom/apple/android/music/model/CollectionItemView;)[Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    array-length v1, v0

    .line 13
    array-length v2, p2

    .line 14
    if-eq v1, v2, :cond_1

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 v1, 0x0

    .line 19
    :goto_0
    array-length v2, v0

    .line 20
    if-lez v2, :cond_4

    .line 21
    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    :cond_2
    if-eqz v1, :cond_3

    .line 26
    .line 27
    move-object p2, v0

    .line 28
    :cond_3
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->makeBaseItemProviderFromRemoteQueue(Lcom/apple/android/music/model/CollectionItemView;[Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    iget-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 36
    .line 37
    invoke-interface {p2, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->restoreFromRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 38
    .line 39
    .line 40
    :cond_4
    if-eqz v1, :cond_5

    .line 41
    .line 42
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->appendContinuousProviderFromRemoteQueue()V

    .line 43
    .line 44
    .line 45
    :cond_5
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->updatePlaybackState()V

    .line 46
    .line 47
    .line 48
    :cond_6
    return-void
.end method

.method public onRemoteQueueLoadFailed()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const v1, 0x7f140783

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-interface {p0, v1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyError(ILjava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onRemoteQueueWasCleared()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->remoteAutoplayProviderAdded:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSessionSuspended()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackState:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyPlaybackStateChanged(II)V

    .line 7
    .line 8
    .line 9
    iput v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackState:I

    .line 10
    .line 11
    return-void
.end method

.method public pause()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x20

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public play()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-interface {v0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->checkIsCurrentContentSupported(Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 12
    .line 13
    const/16 v0, 0x1f

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castVolumeListener:Lbe/e$c;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lce/e;->m(Lbe/e$c;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public removeItemFromRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x34

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v0, p2, v1, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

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

.method public replaceRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->startPlaybackPosition:J

    iget-boolean v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->playWhenReady:Z

    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->replaceRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)V

    return-void
.end method

.method public replaceRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)V
    .locals 7

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/g;

    move-object v2, p0

    move-object v6, p1

    move-wide v3, p2

    move v5, p4

    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/player/mediarouter/cast/g;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;JZLcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public seekToPosition(J)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x26

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/playback/util/HandlerUtil;->packLongIntoMessageArgs(Landroid/os/Message;J)Landroid/os/Message;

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

.method public sendBag()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x29

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setContinuousPlayback(Z)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/16 v1, 0x2c

    .line 5
    .line 6
    invoke-virtual {p0, v1, p1, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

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

.method public setLyricsDisplayed(Z)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/16 v1, 0x2b

    .line 5
    .line 6
    invoke-virtual {p0, v1, p1, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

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

.method public setMute(Z)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastValid()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const-string v1, "Must be called from the main thread."

    .line 13
    .line 14
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, v0, Lce/e;->i:Lbe/Q;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lbe/Q;->j()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-instance v2, Lbe/I;

    .line 32
    .line 33
    invoke-direct {v2, v0, p1}, Lbe/I;-><init>(Lbe/Q;Z)V

    .line 34
    .line 35
    .line 36
    iput-object v2, v1, Lle/p$a;->a:Lle/n;

    .line 37
    .line 38
    const/16 v2, 0x20dc

    .line 39
    .line 40
    iput v2, v1, Lle/p$a;->d:I

    .line 41
    .line 42
    invoke-virtual {v1}, Lle/p$a;->a()Lle/P;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const/4 v2, 0x1

    .line 47
    invoke-virtual {v0, v2, v1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 48
    .line 49
    .line 50
    :cond_0
    iput-boolean p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castIsMuted:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    :catch_0
    :cond_1
    return-void
.end method

.method public setPlayWhenReady(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->playWhenReady:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPlaybackState(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackState:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentPlaybackState:I

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 8
    .line 9
    invoke-interface {p0, v0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->notifyPlaybackStateChanged(II)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setRepeatMode(I)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->repeatMode:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->repeatMode:I

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 9
    .line 10
    const/16 v0, 0x27

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p0, v0, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public setShuffleMode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->shuffleMode:I

    .line 2
    .line 3
    return-void
.end method

.method public setVolume(F)V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->VOLUME_RANGE:Landroid/util/Range;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Landroid/util/Range;->clamp(Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/Float;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isCastValid()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castSession:Lce/e;

    .line 24
    .line 25
    float-to-double v1, p1

    .line 26
    invoke-virtual {v0, v1, v2}, Lce/e;->n(D)V

    .line 27
    .line 28
    .line 29
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castVolume:F
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    :catch_0
    :cond_0
    return-void
.end method

.method public skipToItemAtIndex(I)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueStartIndex:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-gt v0, p1, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    .line 8
    .line 9
    if-gt p1, v0, :cond_0

    .line 10
    .line 11
    move v0, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isAssistantQueue()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-nez v3, :cond_2

    .line 19
    .line 20
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isLocalDeviceQueue()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castItemProducer:Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;

    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 32
    .line 33
    invoke-interface {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-wide/16 v3, 0x0

    .line 38
    .line 39
    invoke-virtual {p1, v0, v3, v4, v2}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->createMediaQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->loadMediaQueueItems(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 48
    .line 49
    const/16 v0, 0x25

    .line 50
    .line 51
    invoke-virtual {p0, v0, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public skipToNextItem()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->nextItemIndexForIndex(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, -0x1

    .line 14
    if-eq v1, v2, :cond_3

    .line 15
    .line 16
    iget v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueStartIndex:I

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    if-gt v2, v1, :cond_0

    .line 20
    .line 21
    iget v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    .line 22
    .line 23
    if-gt v1, v2, :cond_0

    .line 24
    .line 25
    move v2, v3

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x0

    .line 28
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isAssistantQueue()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-nez v4, :cond_2

    .line 33
    .line 34
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isLocalDeviceQueue()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setCurrentIndex(I)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castItemProducer:Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 49
    .line 50
    invoke-interface {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const-wide/16 v4, 0x0

    .line 55
    .line 56
    invoke-virtual {v0, v1, v4, v5, v3}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->createMediaQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->loadMediaQueueItems(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 65
    .line 66
    const/16 v0, 0x22

    .line 67
    .line 68
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 69
    .line 70
    .line 71
    :cond_3
    return-void
.end method

.method public skipToPreviousItem()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->currentQueueIndex:I

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->previousItemIndexForIndex(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, -0x1

    .line 14
    if-eq v1, v2, :cond_3

    .line 15
    .line 16
    iget v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueStartIndex:I

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    if-gt v2, v1, :cond_0

    .line 20
    .line 21
    iget v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->queueEndIndex:I

    .line 22
    .line 23
    if-gt v1, v2, :cond_0

    .line 24
    .line 25
    move v2, v3

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x0

    .line 28
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isAssistantQueue()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-nez v4, :cond_2

    .line 33
    .line 34
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->isLocalDeviceQueue()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setCurrentIndex(I)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castItemProducer:Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->castLocalClient:Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;

    .line 49
    .line 50
    invoke-interface {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const-wide/16 v4, 0x0

    .line 55
    .line 56
    invoke-virtual {v0, v1, v4, v5, v3}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->createMediaQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->loadMediaQueueItems(Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 65
    .line 66
    const/16 v0, 0x23

    .line 67
    .line 68
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 69
    .line 70
    .line 71
    :cond_3
    return-void
.end method

.method public stop()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->mainHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x21

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method
