.class final Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/controller/MediaPlayerController;
.implements Lcom/apple/android/music/playback/player/MediaPlayer$Listener;
.implements Landroid/media/AudioManager$OnAudioFocusChangeListener;
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;
    }
.end annotation


# static fields
.field private static final AUDIO_FOCUS_STATE_DUCKED:I = 0x2

.field private static final AUDIO_FOCUS_STATE_GAINED:I = 0x1

.field private static final AUDIO_FOCUS_STATE_LOST:I = 0x0

.field private static final AUDIO_FOCUS_STATE_LOST_TRANSIENT:I = 0x3

.field private static final LOCK_NAME:Ljava/lang/String; = "AppleMusic:Playback"

.field private static final MESSAGE_ADD_QUEUE_ITEMS:I = 0xd

.field private static final MESSAGE_CLEAR_QUEUE_SECTION:I = 0x36

.field private static final MESSAGE_DELAYED_STOP:I = 0xb

.field private static final MESSAGE_DOWNLOAD_COMPLETE_EVENT_DATA_SENT:I = 0x26

.field private static final MESSAGE_FOCUS_CHANGE:I = 0xa

.field private static final MESSAGE_MOVE_QUEUE_ITEM:I = 0xf

.field private static final MESSAGE_NOTIFY_AUDIO_VARIANT_CHANGED:I = 0x2d

.field private static final MESSAGE_NOTIFY_AVAILABLE_TRACKS_CHANGED:I = 0x1e

.field private static final MESSAGE_NOTIFY_BUFFERING_STATE_CHANGED:I = 0x15

.field private static final MESSAGE_NOTIFY_CROSSFADE_MODE_CHANGED:I = 0x2a

.field private static final MESSAGE_NOTIFY_DEVICE_WITH_LOWER_SAMPLE_RATE:I = 0x2f

.field private static final MESSAGE_NOTIFY_ERROR:I = 0x1f

.field private static final MESSAGE_NOTIFY_ITEM_ENDED:I = 0x1c

.field private static final MESSAGE_NOTIFY_MEDIA_ASSET_CACHE_SCAN_COMPLETED:I = 0x33

.field private static final MESSAGE_NOTIFY_MEDIA_ASSET_CACHE_UPDATED:I = 0x32

.field private static final MESSAGE_NOTIFY_METADATA_CHANGED:I = 0x1b

.field private static final MESSAGE_NOTIFY_MODE_CHANGED:I = 0x2c

.field private static final MESSAGE_NOTIFY_PLAYBACK_ITEM_CHANGED:I = 0x16

.field private static final MESSAGE_NOTIFY_PLAYBACK_QUEUE_CHANGED:I = 0x17

.field private static final MESSAGE_NOTIFY_PLAYBACK_STATE_CHANGED:I = 0x13

.field private static final MESSAGE_NOTIFY_PLAYBACK_STATE_UPDATED:I = 0x14

.field private static final MESSAGE_NOTIFY_QUEUE_ITEMS_ADDED:I = 0x18

.field private static final MESSAGE_NOTIFY_READY_TO_ADD_CONTINUOUS_PROVIDER:I = 0x21

.field private static final MESSAGE_NOTIFY_REPEAT_MODE_CHANGED:I = 0x19

.field private static final MESSAGE_NOTIFY_SHUFFLE_MODE_CHANGED:I = 0x1a

.field private static final MESSAGE_NOTIFY_STATE_RESTORED:I = 0x20

.field private static final MESSAGE_NOTIFY_VIDEO_SIZE_CHANGED:I = 0x1d

.field private static final MESSAGE_PAUSE:I = 0x3

.field private static final MESSAGE_PLAY:I = 0x2

.field private static final MESSAGE_PLAYBACK_ERROR_EVENT_DATA_SENT:I = 0x31

.field private static final MESSAGE_PLAYBACK_SESSION_EVENT_DATA_SENT:I = 0x30

.field private static final MESSAGE_PLAYBACK_START_EVENT_DATA_SENT:I = 0x25

.field private static final MESSAGE_PREPARE:I = 0x1

.field private static final MESSAGE_RELEASE:I = 0x9

.field private static final MESSAGE_REMOVE_PROVIDER:I = 0x27

.field private static final MESSAGE_REMOVE_QUEUE_ITEM:I = 0xe

.field private static final MESSAGE_RESTORE_STATE:I = 0x12

.field private static final MESSAGE_SEEK:I = 0xc

.field private static final MESSAGE_SET_CONTINUOUS_PLAYBACK_STATE:I = 0x28

.field private static final MESSAGE_SET_CROSSFADE_DURATION:I = 0x2b

.field private static final MESSAGE_SET_CROSSFADE_STATE:I = 0x29

.field private static final MESSAGE_SET_ITEM_POSITION_PROVIDER:I = 0x24

.field private static final MESSAGE_SET_RADIO_LIKE_STATE:I = 0x11

.field private static final MESSAGE_SET_REPEAT_MODE:I = 0x6

.field private static final MESSAGE_SET_SHUFFLE_MODE:I = 0x7

.field private static final MESSAGE_SET_TIMED_TEXT_OUTPUT:I = 0x22

.field private static final MESSAGE_SET_TIMED_TEXT_TRACK_SELECTION:I = 0x23

.field private static final MESSAGE_SET_VIDEO_SURFACE:I = 0x10

.field private static final MESSAGE_SET_VOCAL_ATTENUATION_LEVEL:I = 0x35

.field private static final MESSAGE_SET_VOCAL_ATTENUATION_MODE:I = 0x34

.field private static final MESSAGE_SKIP:I = 0x4

.field private static final MESSAGE_SKIP_TO_QUEUE_ITEM:I = 0x5

.field private static final MESSAGE_STOP:I = 0x8

.field private static final STOP_DELAY:J = 0x7530L

.field private static final TAG:Ljava/lang/String; = "MediaPlayerController"

.field private static final VOLUME_DUCKED:F = 0.2f

.field private static final VOLUME_FULL:F = 1.0f


# instance fields
.field private audioFocusState:I

.field private final audioManager:Landroid/media/AudioManager;

.field private audioVariant:I

.field private final controllerHandler:Landroid/os/Handler;

.field private final controllerHandlerThread:Landroid/os/HandlerThread;

.field private final eventHandler:Landroid/os/Handler;

.field private final listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;",
            ">;"
        }
    .end annotation
.end field

.field private final loadCondition:Landroid/os/ConditionVariable;

.field private final noisyAudioReceiver:Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;

.field private final player:Lcom/apple/android/music/playback/player/MediaPlayer;

.field protected final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private resumePlaybackOnFocusGain:Z

.field private final wakeLock:Landroid/os/PowerManager$WakeLock;

.field private final wifiLock:Landroid/net/wifi/WifiManager$WifiLock;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "org.bytedeco.javacpp.maxphysicalbytes"

    .line 2
    .line 3
    const-string v1, "0"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/System;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    const-string v0, "org.bytedeco.javacpp.maxbytes"

    .line 9
    .line 10
    invoke-static {v0, v1}, Ljava/lang/System;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/os/Handler;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/HandlerThread;

    .line 5
    .line 6
    const-string v1, "MediaPlayerController:Handler"

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-direct {v0, v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandlerThread:Landroid/os/HandlerThread;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 15
    .line 16
    .line 17
    new-instance v1, Landroid/os/Handler;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {v1, v0, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 27
    .line 28
    new-instance v0, Landroid/os/Handler;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {v0, p1, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 38
    .line 39
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 40
    .line 41
    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 45
    .line 46
    new-instance p1, Landroid/os/ConditionVariable;

    .line 47
    .line 48
    invoke-direct {p1}, Landroid/os/ConditionVariable;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->loadCondition:Landroid/os/ConditionVariable;

    .line 52
    .line 53
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Llb/a;->a()LCk/b0;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object p1, p1, LCk/b0;->a:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p1, Landroid/content/Context;

    .line 64
    .line 65
    const-string v0, "audio"

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/media/AudioManager;

    .line 72
    .line 73
    iput-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioManager:Landroid/media/AudioManager;

    .line 74
    .line 75
    const/4 v0, 0x0

    .line 76
    iput v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioFocusState:I

    .line 77
    .line 78
    iput-boolean v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->resumePlaybackOnFocusGain:Z

    .line 79
    .line 80
    new-instance v2, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;

    .line 81
    .line 82
    invoke-direct {v2, p1, v1, p0}, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;-><init>(Landroid/content/Context;Landroid/os/Handler;Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 83
    .line 84
    .line 85
    iput-object v2, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->noisyAudioReceiver:Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;

    .line 86
    .line 87
    const-string v2, "power"

    .line 88
    .line 89
    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Landroid/os/PowerManager;

    .line 94
    .line 95
    const-string v3, "AppleMusic:Playback"

    .line 96
    .line 97
    const/4 v4, 0x0

    .line 98
    if-nez v2, :cond_0

    .line 99
    .line 100
    iput-object v4, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->wakeLock:Landroid/os/PowerManager$WakeLock;

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_0
    const v5, 0x20000001

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2, v5, v3}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    iput-object v2, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->wakeLock:Landroid/os/PowerManager$WakeLock;

    .line 111
    .line 112
    invoke-virtual {v2, v0}, Landroid/os/PowerManager$WakeLock;->setReferenceCounted(Z)V

    .line 113
    .line 114
    .line 115
    :goto_0
    const-string v2, "wifi"

    .line 116
    .line 117
    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    check-cast p1, Landroid/net/wifi/WifiManager;

    .line 122
    .line 123
    if-nez p1, :cond_1

    .line 124
    .line 125
    iput-object v4, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->wifiLock:Landroid/net/wifi/WifiManager$WifiLock;

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_1
    const/4 v2, 0x3

    .line 129
    invoke-virtual {p1, v2, v3}, Landroid/net/wifi/WifiManager;->createWifiLock(ILjava/lang/String;)Landroid/net/wifi/WifiManager$WifiLock;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iput-object p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->wifiLock:Landroid/net/wifi/WifiManager$WifiLock;

    .line 134
    .line 135
    invoke-virtual {p1, v0}, Landroid/net/wifi/WifiManager$WifiLock;->setReferenceCounted(Z)V

    .line 136
    .line 137
    .line 138
    :goto_1
    invoke-static {}, Lcom/apple/android/music/playback/player/MediaPlayerContextFactory;->createPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    iput-object p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 143
    .line 144
    invoke-static {p1, v1}, Lcom/apple/android/music/playback/player/MediaPlayerFactory;->create(Lcom/apple/android/music/playback/player/MediaPlayerContext;Landroid/os/Handler;)Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    iput-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 149
    .line 150
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->addListener(Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V

    .line 151
    .line 152
    .line 153
    new-instance v1, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;

    .line 154
    .line 155
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-direct {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 160
    .line 161
    .line 162
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/player/MediaPlayer;->addListener(Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V

    .line 163
    .line 164
    .line 165
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/player/MediaPlayer;->addSkipInProgressListener(Lcom/apple/android/music/playback/player/MediaPlayer$SkipInProgressListener;)V

    .line 166
    .line 167
    .line 168
    new-instance v1, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;

    .line 169
    .line 170
    invoke-direct {v1, p1, v0, p0}, Lcom/apple/android/music/playback/reporting/performance/PlaybackSessionEventHandler;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V

    .line 171
    .line 172
    .line 173
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/player/MediaPlayer;->addListener(Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V

    .line 174
    .line 175
    .line 176
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/player/MediaPlayer;->addSkipInProgressListener(Lcom/apple/android/music/playback/player/MediaPlayer$SkipInProgressListener;)V

    .line 177
    .line 178
    .line 179
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getCrossFadeState()I

    .line 180
    .line 181
    .line 182
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getCrossFadeState()I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setCrossFadeState(I)V

    .line 187
    .line 188
    .line 189
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getCrossFadeDuration()I

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setCrossFadeDuration(I)V

    .line 194
    .line 195
    .line 196
    const/4 p1, -0x1

    .line 197
    iput p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioVariant:I

    .line 198
    .line 199
    return-void
.end method

.method private abandonAudioFocus()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioFocusState:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioManager:Landroid/media/AudioManager;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Landroid/media/AudioManager;->abandonAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioFocusState:I

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method private acquireLocks()V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WakelockTimeout"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->wifiLock:Landroid/net/wifi/WifiManager$WifiLock;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$WifiLock;->isHeld()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->wifiLock:Landroid/net/wifi/WifiManager$WifiLock;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$WifiLock;->acquire()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->wakeLock:Landroid/os/PowerManager$WakeLock;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->wakeLock:Landroid/os/PowerManager$WakeLock;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/os/PowerManager$WakeLock;->acquire()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method private addQueueItemsInternal(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/player/MediaPlayer;->addQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static formatPlaybackState(I)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    const-string p0, ""

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string p0, "PAUSED"

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    const-string p0, "PLAYING"

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_2
    const-string p0, "STOPPED"

    .line 19
    .line 20
    return-object p0
.end method

.method private handleAudioFocusChange(I)V
    .locals 3

    .line 1
    const/4 v0, -0x3

    .line 2
    if-eq p1, v0, :cond_5

    .line 3
    .line 4
    const/4 v0, -0x2

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq p1, v0, :cond_3

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    if-eq p1, v2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iput v2, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioFocusState:I

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 18
    .line 19
    const/high16 v0, 0x3f800000    # 1.0f

    .line 20
    .line 21
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/player/MediaPlayer;->setVolume(F)V

    .line 22
    .line 23
    .line 24
    iget-boolean p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->resumePlaybackOnFocusGain:Z

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    iput-boolean v1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->resumePlaybackOnFocusGain:Z

    .line 29
    .line 30
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->playInternal()V

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    return-void

    .line 34
    :cond_2
    iput v1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioFocusState:I

    .line 35
    .line 36
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->pauseInternal()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_3
    const/4 p1, 0x3

    .line 41
    iput p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioFocusState:I

    .line 42
    .line 43
    iget-object p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 44
    .line 45
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackState()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-ne p1, v2, :cond_4

    .line 50
    .line 51
    move v1, v2

    .line 52
    :cond_4
    iput-boolean v1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->resumePlaybackOnFocusGain:Z

    .line 53
    .line 54
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->pauseInternal()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_5
    const/4 p1, 0x2

    .line 59
    iput p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioFocusState:I

    .line 60
    .line 61
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 62
    .line 63
    const p1, 0x3e4ccccd    # 0.2f

    .line 64
    .line 65
    .line 66
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setVolume(F)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method private moveQueueItemInternal(JJI)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface/range {p0 .. p5}, Lcom/apple/android/music/playback/player/MediaPlayer;->moveQueueItemWithId(JJI)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private onPlaybackStopped()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->abandonAudioFocus()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->noisyAudioReceiver:Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->unregister()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->releaseLocks()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private pauseInternal()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->noisyAudioReceiver:Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->unregister()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->releaseLocks()V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 10
    .line 11
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->pause()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private playInternal()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->requestAudioFocus()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->noisyAudioReceiver:Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->register()V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->acquireLocks()V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 16
    .line 17
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->play()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private prepareInternal(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->requestAudioFocus()Z

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    iget-object p3, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->noisyAudioReceiver:Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;

    .line 10
    .line 11
    invoke-virtual {p3}, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->register()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->acquireLocks()V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 18
    .line 19
    const/4 p3, 0x1

    .line 20
    invoke-interface {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/MediaPlayer;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 25
    .line 26
    const/4 p3, 0x0

    .line 27
    invoke-interface {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/MediaPlayer;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private releaseInternal()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->onPlaybackStopped()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 5
    .line 6
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayer;->release()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandlerThread:Landroid/os/HandlerThread;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Set;->clear()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private releaseLocks()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->wifiLock:Landroid/net/wifi/WifiManager$WifiLock;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$WifiLock;->isHeld()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->wifiLock:Landroid/net/wifi/WifiManager$WifiLock;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$WifiLock;->release()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->wakeLock:Landroid/os/PowerManager$WakeLock;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->wakeLock:Landroid/os/PowerManager$WakeLock;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method private removeProviderInternal(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->removeProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private removeQueueItemInternal(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/player/MediaPlayer;->removeQueueItemWithId(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private requestAudioFocus()Z
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioFocusState:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v2, :cond_1

    .line 6
    .line 7
    new-instance v0, Landroid/media/AudioAttributes$Builder;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v2}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v3, 0x2

    .line 17
    invoke-virtual {v0, v3}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v3, 0x3

    .line 22
    invoke-virtual {v0, v3}, Landroid/media/AudioAttributes$Builder;->setLegacyStreamType(I)Landroid/media/AudioAttributes$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v3, Landroid/media/AudioFocusRequest$Builder;

    .line 31
    .line 32
    invoke-direct {v3, v2}, Landroid/media/AudioFocusRequest$Builder;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3, v0}, Landroid/media/AudioFocusRequest$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioFocusRequest$Builder;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v3, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 40
    .line 41
    invoke-virtual {v0, p0, v3}, Landroid/media/AudioFocusRequest$Builder;->setOnAudioFocusChangeListener(Landroid/media/AudioManager$OnAudioFocusChangeListener;Landroid/os/Handler;)Landroid/media/AudioFocusRequest$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Landroid/media/AudioFocusRequest$Builder;->build()Landroid/media/AudioFocusRequest;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object v3, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioManager:Landroid/media/AudioManager;

    .line 50
    .line 51
    invoke-virtual {v3, v0}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioFocusRequest;)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-ne v0, v2, :cond_0

    .line 56
    .line 57
    move v0, v2

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    move v0, v1

    .line 60
    :goto_0
    iput v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioFocusState:I

    .line 61
    .line 62
    :cond_1
    iget p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioFocusState:I

    .line 63
    .line 64
    if-ne p0, v2, :cond_2

    .line 65
    .line 66
    return v2

    .line 67
    :cond_2
    return v1
.end method

.method private restoreStateInternal(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->restoreState(Z)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 7
    .line 8
    const/16 v0, 0x20

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->loadCondition:Landroid/os/ConditionVariable;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/os/ConditionVariable;->open()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private retryInternal()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->requestAudioFocus()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->noisyAudioReceiver:Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/NoisyAudioReceiver;->register()V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->acquireLocks()V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 16
    .line 17
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->retry()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method private seekInternal(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/player/MediaPlayer;->seekToPosition(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private setContinuousPlaybackStateInternal(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setContinuousPlaybackState(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private setCrossFadeDurationInternal(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setCrossFadeDuration(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private setCrossFadeModeInternal(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setCrossFadeState(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private setRadioLikeStateInternal(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setRadioLikeState(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private setRepeatModeInternal(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setRepeatMode(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private setShuffleModeInternal(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setShuffleMode(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private setTimedTextOutputHandlerInternal(Lcom/apple/android/music/playback/player/TimedTextOutput;Landroid/os/Handler;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/player/MediaPlayer;->setTimedTextOutputHandler(Lcom/apple/android/music/playback/player/TimedTextOutput;Landroid/os/Handler;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private setTimedTextTrackSelectionInternal(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setTimedTextTrackSelection(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private setVideoOutputSurfaceInternal(Landroid/view/Surface;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setVideoOutputSurface(Landroid/view/Surface;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private skipInternal(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->changePlaybackIndexBy(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private skipToQueueItemInternal(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/playback/player/MediaPlayer;->setPlaybackIndexFromQueueId(J)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->play()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private stopInternal()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->onPlaybackStopped()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->stop()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public addListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 5
    .line 6
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public addQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 5
    .line 6
    const/16 v0, 0xd

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, v0, p2, v1, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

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

.method public canAddToQueueSection()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    const/16 v0, 0xa

    .line 4
    .line 5
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/player/MediaPlayer;->canAddItemsToPlaybackQueue(I)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public canAppendToPlaybackQueue()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/player/MediaPlayer;->canAddItemsToPlaybackQueue(I)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public canEditPlaybackQueue()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->canEditPlaybackQueue()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canPrependToPlaybackQueue()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/player/MediaPlayer;->canAddItemsToPlaybackQueue(I)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public canSeek()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->canSeek()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canSetContinuousPlaybackMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->canSetContinuousPlaybackMode()Z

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
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->canSetCrossFadeMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canSetRadioLikeState()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->canSetRadioLikeState()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canSetRepeatMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->canSetRepeatMode()Z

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
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->canSetShuffleMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public canSkipToNextItem()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getNextItemIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, -0x1

    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public canSkipToPreviousItem()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPreviousItemIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, -0x1

    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public canSkipToQueueItem()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->canSetPlaybackIndexForQueueId()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public clearQueueSection()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x36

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
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getAllQueueItems()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getAudioVariant()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioVariant:I

    .line 2
    .line 3
    return p0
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
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getAvailableTracks()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getBufferedPosition()J
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getBufferedPosition()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, -0x1

    .line 8
    .line 9
    cmp-long p0, v0, v2

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    return-wide v2

    .line 14
    :cond_0
    return-wide v0
.end method

.method public getContainerArtworkToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getContainerArtworkToken()Ljava/lang/String;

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
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getContinuousPlaybackState()I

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
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCrossFadeDuration()I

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
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCrossFadeMode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCrossFadeState()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCrossFadeState()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCurrentContainerHashId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentContainerHashId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getCurrentContainerIndex()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentContainerIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCurrentContainerPersistentId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentContainerPersistentId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getCurrentContainerStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentContainerStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getCurrentContainerType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentContainerType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getCurrentPlaybackFormat()Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPlaybackFormat()Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getCurrentPosition()J
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPosition()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, -0x1

    .line 8
    .line 9
    cmp-long p0, v0, v2

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    return-wide v2

    .line 14
    :cond_0
    return-wide v0
.end method

.method public getDuration()J
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getDuration()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, -0x1

    .line 8
    .line 9
    cmp-long p0, v0, v2

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    return-wide v2

    .line 14
    :cond_0
    return-wide v0
.end method

.method public getPlaybackQueueIndex()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackQueueIndex()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPlaybackQueueItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPlaybackQueueRepeatableItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getRepeatablePlaybackItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPlaybackRate()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackRate()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPlaybackState()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackState()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackStoreConfigurationProxy()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getQueueHasMultipleContainers()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getQueueHasMultipleContainers()Z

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
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getQueueItems()Ljava/util/List;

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
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getRepeatMode()I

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
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getSavedPlaybackPosition()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getShuffleMode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getShuffleMode()I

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
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getSourceContainerTitle()Ljava/lang/String;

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
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/player/MediaPlayer;->getTargetedPlaybackFormat(J)Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getVideoHeight()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getVideoHeight()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getVideoPixelAspectRatio()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getVideoPixelAspectRatio()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getVideoWidth()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getVideoWidth()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getVocalAttenuationLevel()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getVocalAttenuationLevel()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getVocalAttenuationMode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getVocalAttenuationMode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getVocalAttenuationState()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getVocalAttenuationState()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 10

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
    return v1

    .line 9
    :pswitch_1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 10
    .line 11
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->clearQueueSection()V

    .line 12
    .line 13
    .line 14
    return v2

    .line 15
    :pswitch_2
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 16
    .line 17
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 18
    .line 19
    int-to-float p1, p1

    .line 20
    const/high16 v0, 0x3f800000    # 1.0f

    .line 21
    .line 22
    mul-float/2addr p1, v0

    .line 23
    const/high16 v0, 0x42c80000    # 100.0f

    .line 24
    .line 25
    div-float/2addr p1, v0

    .line 26
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setVocalAttenuationLevel(F)V

    .line 27
    .line 28
    .line 29
    return v2

    .line 30
    :pswitch_3
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 31
    .line 32
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 33
    .line 34
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setVocalAttenuationMode(I)V

    .line 35
    .line 36
    .line 37
    return v2

    .line 38
    :pswitch_4
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 39
    .line 40
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 55
    .line 56
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v1, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 59
    .line 60
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onMediaAssetCacheScanCompleted(Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    return v2

    .line 65
    :pswitch_5
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 66
    .line 67
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_1

    .line 76
    .line 77
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 82
    .line 83
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v1, Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;

    .line 86
    .line 87
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onMediaAssetCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_1
    return v2

    .line 92
    :pswitch_6
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 93
    .line 94
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_2

    .line 103
    .line 104
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 109
    .line 110
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 111
    .line 112
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPerformancePlaybackErrorEvent(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_2
    return v2

    .line 117
    :pswitch_7
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 118
    .line 119
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_3

    .line 128
    .line 129
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 134
    .line 135
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 136
    .line 137
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPerformancePlaybackSessionEvent(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_3
    return v2

    .line 142
    :pswitch_8
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 143
    .line 144
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    :goto_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_4

    .line 153
    .line 154
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 159
    .line 160
    iget v1, p1, Landroid/os/Message;->arg1:I

    .line 161
    .line 162
    iget v3, p1, Landroid/os/Message;->arg2:I

    .line 163
    .line 164
    invoke-interface {v0, v1, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onDeviceWithLowerSampleRate(II)V

    .line 165
    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_4
    return v2

    .line 169
    :pswitch_9
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 170
    .line 171
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-eqz v1, :cond_5

    .line 180
    .line 181
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    move-object v3, v1

    .line 186
    check-cast v3, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 187
    .line 188
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast v1, Lcom/apple/android/music/playback/player/MediaPlayer$VariantChangedMsgPayload;

    .line 191
    .line 192
    iget-object v4, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 193
    .line 194
    iget v5, v1, Lcom/apple/android/music/playback/player/MediaPlayer$VariantChangedMsgPayload;->trackVariant:I

    .line 195
    .line 196
    iget-wide v6, v1, Lcom/apple/android/music/playback/player/MediaPlayer$VariantChangedMsgPayload;->periodId:J

    .line 197
    .line 198
    iget-object v8, v1, Lcom/apple/android/music/playback/player/MediaPlayer$VariantChangedMsgPayload;->oldFormat:Lcom/google/android/exoplayer2/Format;

    .line 199
    .line 200
    invoke-static {v8}, Lcom/apple/android/music/playback/player/PlaybackFormat;->fromFormat(Lcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 201
    .line 202
    .line 203
    move-result-object v8

    .line 204
    iget-object v1, v1, Lcom/apple/android/music/playback/player/MediaPlayer$VariantChangedMsgPayload;->newFormat:Lcom/google/android/exoplayer2/Format;

    .line 205
    .line 206
    invoke-static {v1}, Lcom/apple/android/music/playback/player/PlaybackFormat;->fromFormat(Lcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 207
    .line 208
    .line 209
    move-result-object v9

    .line 210
    invoke-interface/range {v3 .. v9}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackAudioVariantChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IJLcom/apple/android/music/playback/player/PlaybackFormat;Lcom/apple/android/music/playback/player/PlaybackFormat;)V

    .line 211
    .line 212
    .line 213
    goto :goto_5

    .line 214
    :cond_5
    return v2

    .line 215
    :pswitch_a
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 216
    .line 217
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_6

    .line 226
    .line 227
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 232
    .line 233
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;

    .line 236
    .line 237
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V

    .line 238
    .line 239
    .line 240
    goto :goto_6

    .line 241
    :cond_6
    return v2

    .line 242
    :pswitch_b
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 243
    .line 244
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->setCrossFadeDurationInternal(I)V

    .line 245
    .line 246
    .line 247
    return v2

    .line 248
    :pswitch_c
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 249
    .line 250
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-eqz v1, :cond_7

    .line 259
    .line 260
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 265
    .line 266
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 267
    .line 268
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackCrossFadeModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V

    .line 269
    .line 270
    .line 271
    goto :goto_7

    .line 272
    :cond_7
    return v2

    .line 273
    :pswitch_d
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 274
    .line 275
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->setCrossFadeModeInternal(I)V

    .line 276
    .line 277
    .line 278
    return v2

    .line 279
    :pswitch_e
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 280
    .line 281
    if-nez p1, :cond_8

    .line 282
    .line 283
    goto :goto_8

    .line 284
    :cond_8
    move v1, v2

    .line 285
    :goto_8
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->setContinuousPlaybackStateInternal(Z)V

    .line 286
    .line 287
    .line 288
    return v2

    .line 289
    :pswitch_f
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 290
    .line 291
    check-cast v0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 292
    .line 293
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->removeProviderInternal(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 294
    .line 295
    .line 296
    :pswitch_10
    move-object v3, p0

    .line 297
    goto/16 :goto_1c

    .line 298
    .line 299
    :pswitch_11
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 300
    .line 301
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    :goto_9
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 306
    .line 307
    .line 308
    move-result v0

    .line 309
    if-eqz v0, :cond_9

    .line 310
    .line 311
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 316
    .line 317
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 318
    .line 319
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPerformanceDownloadCompleteEvent(Ljava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    goto :goto_9

    .line 323
    :cond_9
    return v2

    .line 324
    :pswitch_12
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 325
    .line 326
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 327
    .line 328
    .line 329
    move-result-object p0

    .line 330
    :goto_a
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 331
    .line 332
    .line 333
    move-result v0

    .line 334
    if-eqz v0, :cond_a

    .line 335
    .line 336
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 341
    .line 342
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 343
    .line 344
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPerformancePlayBackStartEvent(Ljava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    goto :goto_a

    .line 348
    :cond_a
    return v2

    .line 349
    :pswitch_13
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 350
    .line 351
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 352
    .line 353
    check-cast p1, Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;

    .line 354
    .line 355
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setItemPositionProvider(Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;)V

    .line 356
    .line 357
    .line 358
    return v2

    .line 359
    :pswitch_14
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 360
    .line 361
    check-cast p1, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 362
    .line 363
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->setTimedTextTrackSelectionInternal(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 364
    .line 365
    .line 366
    return v2

    .line 367
    :pswitch_15
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 368
    .line 369
    check-cast p1, Landroid/util/Pair;

    .line 370
    .line 371
    if-eqz p1, :cond_b

    .line 372
    .line 373
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 374
    .line 375
    check-cast v0, Lcom/apple/android/music/playback/player/TimedTextOutput;

    .line 376
    .line 377
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 378
    .line 379
    check-cast p1, Landroid/os/Handler;

    .line 380
    .line 381
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->setTimedTextOutputHandlerInternal(Lcom/apple/android/music/playback/player/TimedTextOutput;Landroid/os/Handler;)V

    .line 382
    .line 383
    .line 384
    :cond_b
    return v2

    .line 385
    :pswitch_16
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 386
    .line 387
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 392
    .line 393
    .line 394
    move-result v1

    .line 395
    if-eqz v1, :cond_c

    .line 396
    .line 397
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 402
    .line 403
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 404
    .line 405
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 406
    .line 407
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V

    .line 408
    .line 409
    .line 410
    goto :goto_b

    .line 411
    :cond_c
    return v2

    .line 412
    :pswitch_17
    iget-object p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 413
    .line 414
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 415
    .line 416
    .line 417
    move-result-object p1

    .line 418
    :goto_c
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 419
    .line 420
    .line 421
    move-result v0

    .line 422
    if-eqz v0, :cond_d

    .line 423
    .line 424
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 429
    .line 430
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlayerStateRestored(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 431
    .line 432
    .line 433
    goto :goto_c

    .line 434
    :cond_d
    return v2

    .line 435
    :pswitch_18
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 436
    .line 437
    check-cast p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 438
    .line 439
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 440
    .line 441
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    :goto_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 446
    .line 447
    .line 448
    move-result v1

    .line 449
    if-eqz v1, :cond_e

    .line 450
    .line 451
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    move-result-object v1

    .line 455
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 456
    .line 457
    invoke-interface {v1, p0, p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackError(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V

    .line 458
    .line 459
    .line 460
    goto :goto_d

    .line 461
    :cond_e
    return v2

    .line 462
    :pswitch_19
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 463
    .line 464
    check-cast p1, Ljava/util/Set;

    .line 465
    .line 466
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 467
    .line 468
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 469
    .line 470
    .line 471
    move-result-object v0

    .line 472
    :goto_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 473
    .line 474
    .line 475
    move-result v1

    .line 476
    if-eqz v1, :cond_f

    .line 477
    .line 478
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    move-result-object v1

    .line 482
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 483
    .line 484
    invoke-interface {v1, p0, p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onAvailableTracksChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/Set;)V

    .line 485
    .line 486
    .line 487
    goto :goto_e

    .line 488
    :cond_f
    return v2

    .line 489
    :pswitch_1a
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 490
    .line 491
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 496
    .line 497
    .line 498
    move-result v1

    .line 499
    if-eqz v1, :cond_10

    .line 500
    .line 501
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v1

    .line 505
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 506
    .line 507
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 508
    .line 509
    iget v4, p1, Landroid/os/Message;->arg2:I

    .line 510
    .line 511
    iget-object v5, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 512
    .line 513
    check-cast v5, Ljava/lang/Float;

    .line 514
    .line 515
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 516
    .line 517
    .line 518
    move-result v5

    .line 519
    invoke-interface {v1, p0, v3, v4, v5}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onVideoSizeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;IIF)V

    .line 520
    .line 521
    .line 522
    goto :goto_f

    .line 523
    :cond_10
    return v2

    .line 524
    :pswitch_1b
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 525
    .line 526
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    :goto_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 531
    .line 532
    .line 533
    move-result v1

    .line 534
    if-eqz v1, :cond_11

    .line 535
    .line 536
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    move-result-object v1

    .line 540
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 541
    .line 542
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 543
    .line 544
    check-cast v3, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 545
    .line 546
    invoke-static {p1}, Lcom/apple/android/music/playback/util/HandlerUtil;->unpackLongFromMessageArgs(Landroid/os/Message;)J

    .line 547
    .line 548
    .line 549
    move-result-wide v4

    .line 550
    invoke-interface {v1, p0, v3, v4, v5}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onItemEnded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V

    .line 551
    .line 552
    .line 553
    goto :goto_10

    .line 554
    :cond_11
    return v2

    .line 555
    :pswitch_1c
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 556
    .line 557
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    :goto_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 562
    .line 563
    .line 564
    move-result v1

    .line 565
    if-eqz v1, :cond_12

    .line 566
    .line 567
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    move-result-object v1

    .line 571
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 572
    .line 573
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 574
    .line 575
    check-cast v3, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 576
    .line 577
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onMetadataUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 578
    .line 579
    .line 580
    goto :goto_11

    .line 581
    :cond_12
    return v2

    .line 582
    :pswitch_1d
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 583
    .line 584
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    :goto_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 589
    .line 590
    .line 591
    move-result v1

    .line 592
    if-eqz v1, :cond_13

    .line 593
    .line 594
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 595
    .line 596
    .line 597
    move-result-object v1

    .line 598
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 599
    .line 600
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 601
    .line 602
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V

    .line 603
    .line 604
    .line 605
    goto :goto_12

    .line 606
    :cond_13
    return v2

    .line 607
    :pswitch_1e
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 608
    .line 609
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 610
    .line 611
    .line 612
    move-result-object v0

    .line 613
    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 614
    .line 615
    .line 616
    move-result v1

    .line 617
    if-eqz v1, :cond_14

    .line 618
    .line 619
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    move-result-object v1

    .line 623
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 624
    .line 625
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 626
    .line 627
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V

    .line 628
    .line 629
    .line 630
    goto :goto_13

    .line 631
    :cond_14
    return v2

    .line 632
    :pswitch_1f
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 633
    .line 634
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 635
    .line 636
    .line 637
    move-result-object v0

    .line 638
    :goto_14
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 639
    .line 640
    .line 641
    move-result v1

    .line 642
    if-eqz v1, :cond_15

    .line 643
    .line 644
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 645
    .line 646
    .line 647
    move-result-object v1

    .line 648
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 649
    .line 650
    iget-object v3, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 651
    .line 652
    check-cast v3, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;

    .line 653
    .line 654
    invoke-interface {v1, p0, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V

    .line 655
    .line 656
    .line 657
    goto :goto_14

    .line 658
    :cond_15
    return v2

    .line 659
    :pswitch_20
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 660
    .line 661
    check-cast p1, Ljava/util/List;

    .line 662
    .line 663
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 664
    .line 665
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 666
    .line 667
    .line 668
    move-result-object v0

    .line 669
    :goto_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 670
    .line 671
    .line 672
    move-result v1

    .line 673
    if-eqz v1, :cond_16

    .line 674
    .line 675
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 676
    .line 677
    .line 678
    move-result-object v1

    .line 679
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 680
    .line 681
    invoke-interface {v1, p0, p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackQueueChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V

    .line 682
    .line 683
    .line 684
    goto :goto_15

    .line 685
    :cond_16
    return v2

    .line 686
    :pswitch_21
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 687
    .line 688
    check-cast p1, Landroid/util/Pair;

    .line 689
    .line 690
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 691
    .line 692
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 693
    .line 694
    .line 695
    move-result-object v0

    .line 696
    :goto_16
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 697
    .line 698
    .line 699
    move-result v1

    .line 700
    if-eqz v1, :cond_17

    .line 701
    .line 702
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 703
    .line 704
    .line 705
    move-result-object v1

    .line 706
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 707
    .line 708
    iget-object v3, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 709
    .line 710
    check-cast v3, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 711
    .line 712
    iget-object v4, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 713
    .line 714
    check-cast v4, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 715
    .line 716
    invoke-interface {v1, p0, v3, v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onCurrentItemChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 717
    .line 718
    .line 719
    goto :goto_16

    .line 720
    :cond_17
    return v2

    .line 721
    :pswitch_22
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 722
    .line 723
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 724
    .line 725
    .line 726
    move-result-object v0

    .line 727
    :goto_17
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 728
    .line 729
    .line 730
    move-result v3

    .line 731
    if-eqz v3, :cond_19

    .line 732
    .line 733
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 734
    .line 735
    .line 736
    move-result-object v3

    .line 737
    check-cast v3, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 738
    .line 739
    iget v4, p1, Landroid/os/Message;->arg1:I

    .line 740
    .line 741
    if-ne v4, v2, :cond_18

    .line 742
    .line 743
    move v4, v2

    .line 744
    goto :goto_18

    .line 745
    :cond_18
    move v4, v1

    .line 746
    :goto_18
    invoke-interface {v3, p0, v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onBufferingStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Z)V

    .line 747
    .line 748
    .line 749
    goto :goto_17

    .line 750
    :cond_19
    return v2

    .line 751
    :pswitch_23
    iget-object p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 752
    .line 753
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 754
    .line 755
    .line 756
    move-result-object p1

    .line 757
    :goto_19
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 758
    .line 759
    .line 760
    move-result v0

    .line 761
    if-eqz v0, :cond_1a

    .line 762
    .line 763
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 764
    .line 765
    .line 766
    move-result-object v0

    .line 767
    check-cast v0, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 768
    .line 769
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackStateUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 770
    .line 771
    .line 772
    goto :goto_19

    .line 773
    :cond_1a
    return v2

    .line 774
    :pswitch_24
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 775
    .line 776
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 777
    .line 778
    .line 779
    move-result-object v0

    .line 780
    :goto_1a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 781
    .line 782
    .line 783
    move-result v1

    .line 784
    if-eqz v1, :cond_1b

    .line 785
    .line 786
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 787
    .line 788
    .line 789
    move-result-object v1

    .line 790
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 791
    .line 792
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 793
    .line 794
    iget v4, p1, Landroid/os/Message;->arg2:I

    .line 795
    .line 796
    invoke-interface {v1, p0, v3, v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;II)V

    .line 797
    .line 798
    .line 799
    goto :goto_1a

    .line 800
    :cond_1b
    return v2

    .line 801
    :pswitch_25
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 802
    .line 803
    if-nez p1, :cond_1c

    .line 804
    .line 805
    goto :goto_1b

    .line 806
    :cond_1c
    move v1, v2

    .line 807
    :goto_1b
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->restoreStateInternal(Z)V

    .line 808
    .line 809
    .line 810
    return v2

    .line 811
    :pswitch_26
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 812
    .line 813
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->setRadioLikeStateInternal(I)V

    .line 814
    .line 815
    .line 816
    return v2

    .line 817
    :pswitch_27
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 818
    .line 819
    check-cast p1, Landroid/view/Surface;

    .line 820
    .line 821
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->setVideoOutputSurfaceInternal(Landroid/view/Surface;)V

    .line 822
    .line 823
    .line 824
    return v2

    .line 825
    :pswitch_28
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 826
    .line 827
    check-cast v0, Landroid/util/Pair;

    .line 828
    .line 829
    invoke-static {p1}, Lcom/apple/android/music/playback/util/HandlerUtil;->unpackLongFromMessageArgs(Landroid/os/Message;)J

    .line 830
    .line 831
    .line 832
    move-result-wide v4

    .line 833
    iget-object p1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 834
    .line 835
    check-cast p1, Ljava/lang/Long;

    .line 836
    .line 837
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 838
    .line 839
    .line 840
    move-result-wide v6

    .line 841
    iget-object p1, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 842
    .line 843
    check-cast p1, Ljava/lang/Integer;

    .line 844
    .line 845
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 846
    .line 847
    .line 848
    move-result v8

    .line 849
    move-object v3, p0

    .line 850
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->moveQueueItemInternal(JJI)V

    .line 851
    .line 852
    .line 853
    return v2

    .line 854
    :goto_1c
    invoke-static {p1}, Lcom/apple/android/music/playback/util/HandlerUtil;->unpackLongFromMessageArgs(Landroid/os/Message;)J

    .line 855
    .line 856
    .line 857
    move-result-wide p0

    .line 858
    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->removeQueueItemInternal(J)V

    .line 859
    .line 860
    .line 861
    return v2

    .line 862
    :pswitch_29
    move-object v3, p0

    .line 863
    iget-object p0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 864
    .line 865
    check-cast p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 866
    .line 867
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 868
    .line 869
    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->addQueueItemsInternal(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 870
    .line 871
    .line 872
    return v2

    .line 873
    :pswitch_2a
    move-object v3, p0

    .line 874
    invoke-static {p1}, Lcom/apple/android/music/playback/util/HandlerUtil;->unpackLongFromMessageArgs(Landroid/os/Message;)J

    .line 875
    .line 876
    .line 877
    move-result-wide p0

    .line 878
    iget-object v0, v3, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 879
    .line 880
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 881
    .line 882
    .line 883
    move-result-object v0

    .line 884
    :goto_1d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 885
    .line 886
    .line 887
    move-result v1

    .line 888
    if-eqz v1, :cond_1d

    .line 889
    .line 890
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 891
    .line 892
    .line 893
    move-result-object v1

    .line 894
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 895
    .line 896
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 897
    .line 898
    .line 899
    move-result-object v4

    .line 900
    invoke-interface {v1, v3, v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onSeekToPosition(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/lang/Long;)V

    .line 901
    .line 902
    .line 903
    goto :goto_1d

    .line 904
    :cond_1d
    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->seekInternal(J)V

    .line 905
    .line 906
    .line 907
    return v2

    .line 908
    :pswitch_2b
    move-object v3, p0

    .line 909
    iget-object p0, v3, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 910
    .line 911
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackState()I

    .line 912
    .line 913
    .line 914
    move-result p0

    .line 915
    if-eq p0, v2, :cond_1e

    .line 916
    .line 917
    invoke-direct {v3}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->stopInternal()V

    .line 918
    .line 919
    .line 920
    :cond_1e
    return v2

    .line 921
    :pswitch_2c
    move-object v3, p0

    .line 922
    iget p0, p1, Landroid/os/Message;->arg1:I

    .line 923
    .line 924
    invoke-direct {v3, p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->handleAudioFocusChange(I)V

    .line 925
    .line 926
    .line 927
    return v2

    .line 928
    :pswitch_2d
    move-object v3, p0

    .line 929
    invoke-direct {v3}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->releaseInternal()V

    .line 930
    .line 931
    .line 932
    return v2

    .line 933
    :pswitch_2e
    move-object v3, p0

    .line 934
    invoke-direct {v3}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->stopInternal()V

    .line 935
    .line 936
    .line 937
    return v2

    .line 938
    :pswitch_2f
    move-object v3, p0

    .line 939
    iget p0, p1, Landroid/os/Message;->arg1:I

    .line 940
    .line 941
    invoke-direct {v3, p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->setShuffleModeInternal(I)V

    .line 942
    .line 943
    .line 944
    return v2

    .line 945
    :pswitch_30
    move-object v3, p0

    .line 946
    iget p0, p1, Landroid/os/Message;->arg1:I

    .line 947
    .line 948
    invoke-direct {v3, p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->setRepeatModeInternal(I)V

    .line 949
    .line 950
    .line 951
    return v2

    .line 952
    :pswitch_31
    move-object v3, p0

    .line 953
    invoke-static {p1}, Lcom/apple/android/music/playback/util/HandlerUtil;->unpackLongFromMessageArgs(Landroid/os/Message;)J

    .line 954
    .line 955
    .line 956
    move-result-wide p0

    .line 957
    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->skipToQueueItemInternal(J)V

    .line 958
    .line 959
    .line 960
    return v2

    .line 961
    :pswitch_32
    move-object v3, p0

    .line 962
    iget p0, p1, Landroid/os/Message;->arg1:I

    .line 963
    .line 964
    invoke-direct {v3, p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->skipInternal(I)V

    .line 965
    .line 966
    .line 967
    return v2

    .line 968
    :pswitch_33
    move-object v3, p0

    .line 969
    iget-boolean p0, v3, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->resumePlaybackOnFocusGain:Z

    .line 970
    .line 971
    if-eqz p0, :cond_1f

    .line 972
    .line 973
    iput-boolean v1, v3, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->resumePlaybackOnFocusGain:Z

    .line 974
    .line 975
    :cond_1f
    invoke-direct {v3}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->pauseInternal()V

    .line 976
    .line 977
    .line 978
    return v2

    .line 979
    :pswitch_34
    move-object v3, p0

    .line 980
    invoke-direct {v3}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->playInternal()V

    .line 981
    .line 982
    .line 983
    return v2

    .line 984
    :pswitch_35
    move-object v3, p0

    .line 985
    iget-object p0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 986
    .line 987
    check-cast p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;

    .line 988
    .line 989
    iget-object p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;->queueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 990
    .line 991
    iget v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;->playbackQueueInsertionType:I

    .line 992
    .line 993
    iget-boolean v1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;->playWhenReady:Z

    .line 994
    .line 995
    iget p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;->startPlaybackPosition:I

    .line 996
    .line 997
    invoke-direct {v3, p1, v0, v1, p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->prepareInternal(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V

    .line 998
    .line 999
    .line 1000
    return v2

    .line 1001
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_10
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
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
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_0
        :pswitch_8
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
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->isBuffering()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isLiveStream()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->isLiveStream()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public moveQueueItemWithId(JJI)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0xf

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
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-static {p1, p2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onAudioFocusChange(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0xa

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v0, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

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

.method public onAvailableTracksChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x1e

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

.method public onBufferingStateChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Z)V
    .locals 3

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "onBufferingStateChanged: "

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    const/16 v0, 0x96

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v0, p1

    .line 18
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 19
    .line 20
    const/16 v2, 0x15

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 26
    .line 27
    invoke-virtual {v1, v2, p2, p1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 32
    .line 33
    int-to-long v0, v0

    .line 34
    invoke-virtual {p0, p1, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public onDeviceWithLowerSampleRate(II)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x2f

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

.method public onDownloadEventData(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x26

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

.method public onItemEnded(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x1c

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0, p3, p4}, Lcom/apple/android/music/playback/util/HandlerUtil;->packLongIntoMessageArgs(Landroid/os/Message;J)Landroid/os/Message;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onMediaAssetCacheScanCompleted(Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x33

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

.method public onMediaAssetCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x32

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

.method public onMetadataUpdated(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x1b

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

.method public onPlaybackAudioVariantChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IJLcom/google/android/exoplayer2/Format;Lcom/google/android/exoplayer2/Format;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->audioVariant:I

    .line 2
    .line 3
    new-instance p1, Lcom/apple/android/music/playback/player/MediaPlayer$VariantChangedMsgPayload;

    .line 4
    .line 5
    invoke-direct {p1}, Lcom/apple/android/music/playback/player/MediaPlayer$VariantChangedMsgPayload;-><init>()V

    .line 6
    .line 7
    .line 8
    iput p2, p1, Lcom/apple/android/music/playback/player/MediaPlayer$VariantChangedMsgPayload;->trackVariant:I

    .line 9
    .line 10
    iput-wide p3, p1, Lcom/apple/android/music/playback/player/MediaPlayer$VariantChangedMsgPayload;->periodId:J

    .line 11
    .line 12
    iput-object p5, p1, Lcom/apple/android/music/playback/player/MediaPlayer$VariantChangedMsgPayload;->oldFormat:Lcom/google/android/exoplayer2/Format;

    .line 13
    .line 14
    iput-object p6, p1, Lcom/apple/android/music/playback/player/MediaPlayer$VariantChangedMsgPayload;->newFormat:Lcom/google/android/exoplayer2/Format;

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 17
    .line 18
    const/16 p2, 0x2d

    .line 19
    .line 20
    invoke-virtual {p0, p2, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public onPlaybackErrorEventData(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x31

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

.method public onPlaybackEventData(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x25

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

.method public onPlaybackIndexChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V
    .locals 2

    .line 1
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "onPlaybackIndexChanged: %d \u2192 %d"

    .line 14
    .line 15
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, p2}, Lcom/apple/android/music/playback/player/MediaPlayer;->getQueueItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-interface {p1, p3}, Lcom/apple/android/music/playback/player/MediaPlayer;->getQueueItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p2, p1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 31
    .line 32
    const/16 p2, 0x16

    .line 33
    .line 34
    invoke-virtual {p0, p2, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public onPlaybackMetadataChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/metadata/MetadataItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public onPlaybackModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x2c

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

.method public onPlaybackQueueChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x17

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

.method public onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x18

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

.method public onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x19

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

.method public onPlaybackSessionEventData(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x30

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

.method public onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x1a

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

.method public onPlaybackStateChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V
    .locals 3

    .line 1
    invoke-static {p2}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->formatPlaybackState(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p3}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->formatPlaybackState(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v2, "onPlaybackStateChanged: "

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string p1, " \u2192 "

    .line 20
    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    if-nez p3, :cond_0

    .line 28
    .line 29
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->onPlaybackStopped()V

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 33
    .line 34
    const/16 p1, 0x13

    .line 35
    .line 36
    invoke-virtual {p0, p1, p2, p3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public onPlaybackStateUpdated(Lcom/apple/android/music/playback/player/MediaPlayer;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x14

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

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

.method public onPlayerError(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/MediaPlayerException;)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x2

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->retryInternal()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 16
    .line 17
    const/16 p1, 0x1f

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 p1, 0x21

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

.method public onSeekBegin(Lcom/apple/android/music/playback/player/MediaPlayer;JJ)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSeekEnd(Lcom/apple/android/music/playback/player/MediaPlayer;JJ)V
    .locals 0

    .line 1
    return-void
.end method

.method public onVideoSizeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IIF)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->eventHandler:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 p4, 0x1d

    .line 8
    .line 9
    invoke-virtual {p0, p4, p2, p3, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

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

.method public pause()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public play()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZ)V
    .locals 1

    const/4 v0, -0x1

    .line 3
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V

    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V
    .locals 2

    if-nez p1, :cond_0

    return-void

    .line 4
    :cond_0
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    filled-new-array {p1, v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "prepare: provider = %s, playWhenReady = %b"

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    new-instance v0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;-><init>(Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;I)V

    .line 6
    iput-boolean p3, v0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;->playWhenReady:Z

    .line 7
    iput p2, v0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;->playbackQueueInsertionType:I

    .line 8
    iput-object p1, v0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;->queueProvider:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 9
    iput p4, v0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController$MsgPrepareArgs;->startPlaybackPosition:I

    .line 10
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    const/4 p1, 0x1

    invoke-virtual {p0, p1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p0

    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V
    .locals 1

    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0, p2}, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZ)V

    return-void
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x9

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public removeListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->listeners:Ljava/util/Set;

    .line 5
    .line 6
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public removeProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x27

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

.method public removeQueueItemWithId(J)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0xe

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

.method public restoreState(ZZ)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x12

    .line 5
    .line 6
    invoke-virtual {v0, v2, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 11
    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->loadCondition:Landroid/os/ConditionVariable;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/os/ConditionVariable;->close()V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->loadCondition:Landroid/os/ConditionVariable;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/os/ConditionVariable;->block()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public seekToPosition(J)V
    .locals 2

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
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 15
    .line 16
    const/16 v0, 0xc

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/playback/util/HandlerUtil;->packLongIntoMessageArgs(Landroid/os/Message;J)Landroid/os/Message;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public setContinuousPlaybackState(Z)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/16 v1, 0x28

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

.method public setCrossFadeDuration(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x2b

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v0, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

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

.method public setCrossFadeState(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x29

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v0, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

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

.method public setItemPositionProvider(Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x24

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

.method public setMediaAssetCacheUpdateWhenReady()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayer;->setMediaAssetCacheUpdateWhenReady()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPauseReason(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setPauseReason(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setQueueUpcomingItemsMaxCount(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->setQueueUpcomingItemsMaxCount(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setRadioLikeState(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x11

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v0, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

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

.method public setRepeatMode(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x6

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-virtual {p0, v0, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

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

.method public setShuffleMode(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x7

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-virtual {p0, v0, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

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

.method public setTimedTextOutputHandler(Lcom/apple/android/music/playback/player/TimedTextOutput;Landroid/os/Handler;)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 6
    .line 7
    const/16 p2, 0x22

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

.method public setTimedTextTrackSelection(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x23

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

.method public setVideoOutputSurface(Landroid/view/Surface;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x10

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

.method public setVocalAttenuationLevel(F)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/high16 v0, 0x42c80000    # 100.0f

    .line 4
    .line 5
    mul-float/2addr p1, v0

    .line 6
    float-to-int p1, p1

    .line 7
    const/4 v0, 0x0

    .line 8
    const/16 v1, 0x35

    .line 9
    .line 10
    invoke-virtual {p0, v1, p1, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setVocalAttenuationMode(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x34

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v0, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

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

.method public setVolume(Ljava/lang/Float;)V
    .locals 0

    .line 1
    return-void
.end method

.method public skipToNextItem()V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x4

    .line 6
    invoke-virtual {p0, v2, v0, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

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

.method public skipToPreviousItem()V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x4

    .line 6
    invoke-virtual {p0, v2, v0, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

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

.method public skipToQueueItemWithId(J)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v0, 0x5

    .line 4
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/playback/util/HandlerUtil;->packLongIntoMessageArgs(Landroid/os/Message;J)Landroid/os/Message;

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

.method public stop()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/controller/LocalMediaPlayerController;->controllerHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x8

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method
