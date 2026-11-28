.class public Lcom/auraudio/music/smartplayer/SmartPlayer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$IInstance;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$MyPositionChangedListener;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$OnSdCardListener;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$OnPositionChangedListener;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoState;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoCallback;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$OnFavListUpdateListener;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaybackProgressListener;,
        Lcom/auraudio/music/smartplayer/SmartPlayer$OnScanStateListener;
    }
.end annotation


# static fields
.field public static CAYIN_I5:Ljava/lang/String; = null

.field public static final COMMAND_GET_META:Ljava/lang/String; = "GetMeta"

.field public static final COMMAND_NOTIFY_META:Ljava/lang/String; = "NotifyMeta"

.field public static final DOMAIN:Ljava/lang/String; = "www.hibymusic.com:8444"

.field public static final DOMAIN_BASE:Ljava/lang/String; = "www.hibymusic.com"

.field public static ENABLE_DB_AGGREGATION_INDEX:Z = false

.field private static ENCODE_CHANNEL:I = 0x0

.field public static HIBY_PACAGE:Ljava/lang/String; = null

.field public static final IGNORE_MMQ_META:Ljava/lang/String; = "ignore_mmq_meta_scan"

.field public static SENDJUMPNOTIFY:Ljava/lang/String; = null

.field private static STATUS_CHANNEL:I = 0x0

.field private static final TAG:Ljava/lang/String; = "SmartPlayer"

.field public static final WITH_FACEBOOK:Z = true

.field private static appContext:Landroid/content/Context;

.field private static ctxContext:Landroid/content/Context;

.field private static instance:Lcom/auraudio/music/smartplayer/SmartPlayer;

.field private static instanceImpl:Lcom/auraudio/music/smartplayer/SmartPlayer$IInstance;

.field private static isPlayMobileData:Z

.field private static logger:Lorg/apache/log4j/Logger;

.field private static mConfig:Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;

.field private static mPlayerConfig:Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;

.field private static sPlaylistManager:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;


# instance fields
.field LastLocation:I

.field private bReady:Z

.field private currentCode:I

.field private disableMmq:Z

.field private handler:Landroid/os/Handler;

.field private isPlayEndPause:Z

.field private isToStop:Z

.field public isUsbConnected:Z

.field public lastAudioItemList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private lastGetMetaInfoAsyncTask:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;

.field private mAudioManager:Landroid/media/AudioManager;

.field private mCommandThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

.field private mCurrentPlayingInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field private mCurrentPlayingItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field private mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field private mCurrentPlayingUri:Ljava/lang/String;

.field private mGson:Lcom/google/gson/Gson;

.field private mHistory:Lcom/auraudio/music/smartplayer/PlayerHistory;

.field private mLastTimeSwitchAudio:J

.field mMediaEventListener:Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;

.field private mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

.field private mNeedToSendMuteData:Z

.field private mOldValue:I

.field mOnFavListUpdateListener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/SmartPlayer$OnFavListUpdateListener;",
            ">;"
        }
    .end annotation
.end field

.field mOnPlaybackProgressListener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaybackProgressListener;",
            ">;"
        }
    .end annotation
.end field

.field mOnPlayerStateListeners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;",
            ">;"
        }
    .end annotation
.end field

.field mOnPositionChangedListener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/SmartPlayer$OnPositionChangedListener;",
            ">;"
        }
    .end annotation
.end field

.field mOnScanStateListener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/SmartPlayer$OnScanStateListener;",
            ">;"
        }
    .end annotation
.end field

.field mOnSdCardListener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/SmartPlayer$OnSdCardListener;",
            ">;"
        }
    .end annotation
.end field

.field mPositionChangedListener:Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;

.field private mQueue:LG2/n;

.field private mSSLSocketFactory:Ljavax/net/ssl/SSLSocketFactory;

.field mSdcardReceiver:Landroid/content/BroadcastReceiver;

.field private mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

.field private mX509TrustManager:Ljavax/net/ssl/X509TrustManager;

.field private mmqDeviceFromOnline:Z

.field private mmqStatus:I

.field private onPlayerStateListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

.field private onPlaylistChangeListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;

.field private supportDecodeMmq:Z

.field private supportDevices:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;",
            ">;"
        }
    .end annotation
.end field

.field private supportOutputMmq:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    sput-boolean v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->ENABLE_DB_AGGREGATION_INDEX:Z

    .line 15
    .line 16
    const-string v0, "com.auraudio.music"

    .line 17
    .line 18
    sput-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->HIBY_PACAGE:Ljava/lang/String;

    .line 19
    .line 20
    const-string v0, "com.cayin.music.i5"

    .line 21
    .line 22
    sput-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->CAYIN_I5:Ljava/lang/String;

    .line 23
    .line 24
    const-string v0, "sendJumpNotify"

    .line 25
    .line 26
    sput-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->SENDJUMPNOTIFY:Ljava/lang/String;

    .line 27
    .line 28
    const/4 v0, 0x3

    .line 29
    sput v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->ENCODE_CHANNEL:I

    .line 30
    .line 31
    const/4 v0, 0x4

    .line 32
    sput v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->STATUS_CHANNEL:I

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    sput-boolean v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayMobileData:Z

    .line 36
    .line 37
    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;)V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOldValue:I

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mNeedToSendMuteData:Z

    .line 8
    .line 9
    new-instance v1, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$MyListener;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMediaEventListener:Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;

    .line 15
    .line 16
    new-instance v1, Lcom/auraudio/music/smartplayer/SmartPlayer$MyPositionChangedListener;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$MyPositionChangedListener;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mPositionChangedListener:Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;

    .line 22
    .line 23
    new-instance v1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 29
    .line 30
    new-instance v1, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPositionChangedListener:Ljava/util/List;

    .line 36
    .line 37
    new-instance v1, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlaybackProgressListener:Ljava/util/List;

    .line 43
    .line 44
    new-instance v1, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnScanStateListener:Ljava/util/List;

    .line 50
    .line 51
    new-instance v1, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnFavListUpdateListener:Ljava/util/List;

    .line 57
    .line 58
    new-instance v1, Ljava/util/ArrayList;

    .line 59
    .line 60
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnSdCardListener:Ljava/util/List;

    .line 64
    .line 65
    const/4 v1, -0x1

    .line 66
    iput v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->LastLocation:I

    .line 67
    .line 68
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->bReady:Z

    .line 69
    .line 70
    new-instance v2, Lcom/google/gson/Gson;

    .line 71
    .line 72
    invoke-direct {v2}, Lcom/google/gson/Gson;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mGson:Lcom/google/gson/Gson;

    .line 76
    .line 77
    new-instance v2, Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    .line 78
    .line 79
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    .line 80
    .line 81
    .line 82
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    .line 83
    .line 84
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 85
    .line 86
    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;-><init>()V

    .line 87
    .line 88
    .line 89
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCommandThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 90
    .line 91
    new-instance v2, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->lastAudioItemList:Ljava/util/List;

    .line 97
    .line 98
    new-instance v2, Lcom/auraudio/music/smartplayer/PlayerHistory;

    .line 99
    .line 100
    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/PlayerHistory;-><init>()V

    .line 101
    .line 102
    .line 103
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mHistory:Lcom/auraudio/music/smartplayer/PlayerHistory;

    .line 104
    .line 105
    new-instance v2, Lcom/auraudio/music/smartplayer/SmartPlayer$1;

    .line 106
    .line 107
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$1;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    .line 108
    .line 109
    .line 110
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mSdcardReceiver:Landroid/content/BroadcastReceiver;

    .line 111
    .line 112
    new-instance v2, Landroid/os/Handler;

    .line 113
    .line 114
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    new-instance v4, Lcom/auraudio/music/smartplayer/SmartPlayer$3;

    .line 119
    .line 120
    invoke-direct {v4, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$3;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    .line 121
    .line 122
    .line 123
    invoke-direct {v2, v3, v4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 124
    .line 125
    .line 126
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->handler:Landroid/os/Handler;

    .line 127
    .line 128
    iput v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->currentCode:I

    .line 129
    .line 130
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHibyProduct()Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportDecodeMmq:Z

    .line 135
    .line 136
    const/4 v2, 0x1

    .line 137
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportOutputMmq:Z

    .line 138
    .line 139
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->disableMmq:Z

    .line 140
    .line 141
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mmqDeviceFromOnline:Z

    .line 142
    .line 143
    iput v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mmqStatus:I

    .line 144
    .line 145
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->isToStop:Z

    .line 146
    .line 147
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayEndPause:Z

    .line 148
    .line 149
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isDfDebugConfig()Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    invoke-static {v1}, Lcom/auraudio/music/online/df/DingFangApi;->setDebugMode(Z)V

    .line 154
    .line 155
    .line 156
    sput-object p1, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 157
    .line 158
    sput-object p2, Lcom/auraudio/music/smartplayer/SmartPlayer;->mPlayerConfig:Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;

    .line 159
    .line 160
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 163
    .line 164
    .line 165
    iget v5, p2, Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;->resDefault:I

    .line 166
    .line 167
    iget v6, p2, Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;->resLoading:I

    .line 168
    .line 169
    iget v7, p2, Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;->resFail:I

    .line 170
    .line 171
    iget-object v8, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mSSLSocketFactory:Ljavax/net/ssl/SSLSocketFactory;

    .line 172
    .line 173
    move-object v3, p0

    .line 174
    move-object v4, p1

    .line 175
    invoke-direct/range {v3 .. v8}, Lcom/auraudio/music/smartplayer/SmartPlayer;->initUIL(Landroid/content/Context;IIILjavax/net/ssl/SSLSocketFactory;)V

    .line 176
    .line 177
    .line 178
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMediaEventListener:Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;

    .line 183
    .line 184
    invoke-virtual {p2, v1}, Lcom/hiby/music/sdk/MediaPlayer;->addMediaEventListener(Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;)V

    .line 185
    .line 186
    .line 187
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 188
    .line 189
    .line 190
    move-result-object p2

    .line 191
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mPositionChangedListener:Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;

    .line 192
    .line 193
    invoke-virtual {p2, v1}, Lcom/hiby/music/sdk/SmartAv;->addPositionChangedListener(Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;)V

    .line 194
    .line 195
    .line 196
    new-instance p2, Landroid/content/IntentFilter;

    .line 197
    .line 198
    invoke-direct {p2}, Landroid/content/IntentFilter;-><init>()V

    .line 199
    .line 200
    .line 201
    new-instance p2, Landroid/content/IntentFilter;

    .line 202
    .line 203
    invoke-direct {p2}, Landroid/content/IntentFilter;-><init>()V

    .line 204
    .line 205
    .line 206
    const-string v1, "android.intent.action.MEDIA_EJECT"

    .line 207
    .line 208
    invoke-virtual {p2, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    const-string v1, "android.intent.action.MEDIA_UNMOUNTED"

    .line 212
    .line 213
    invoke-virtual {p2, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    const-string v1, "android.intent.action.MEDIA_REMOVED"

    .line 217
    .line 218
    invoke-virtual {p2, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    const-string v1, "android.intent.action.MEDIA_BAD_REMOVAL"

    .line 222
    .line 223
    invoke-virtual {p2, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    const-string v1, "android.intent.action.MEDIA_MOUNTED"

    .line 227
    .line 228
    invoke-virtual {p2, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    const/16 v1, 0x3e8

    .line 232
    .line 233
    invoke-virtual {p2, v1}, Landroid/content/IntentFilter;->setPriority(I)V

    .line 234
    .line 235
    .line 236
    const-string v1, "file"

    .line 237
    .line 238
    invoke-virtual {p2, v1}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    sget-object v1, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 242
    .line 243
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mSdcardReceiver:Landroid/content/BroadcastReceiver;

    .line 244
    .line 245
    invoke-static {v1, v3, p2}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 246
    .line 247
    .line 248
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->init(Landroid/content/Context;)V

    .line 249
    .line 250
    .line 251
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->getInstance()Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->needUpdate()Z

    .line 256
    .line 257
    .line 258
    move-result p2

    .line 259
    if-eqz p2, :cond_0

    .line 260
    .line 261
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->getInstance()Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 262
    .line 263
    .line 264
    move-result-object p2

    .line 265
    const/4 v1, 0x0

    .line 266
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->setUpdateInfoHandler(Landroid/os/Handler;)V

    .line 267
    .line 268
    .line 269
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->getInstance()Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 270
    .line 271
    .line 272
    move-result-object p2

    .line 273
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->update()V

    .line 274
    .line 275
    .line 276
    :cond_0
    sput-object p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->instance:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 277
    .line 278
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->getInstance()Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 279
    .line 280
    .line 281
    move-result-object p2

    .line 282
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->start()V

    .line 283
    .line 284
    .line 285
    new-instance p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;

    .line 286
    .line 287
    invoke-direct {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;-><init>()V

    .line 288
    .line 289
    .line 290
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->registerCooker(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 291
    .line 292
    .line 293
    new-instance p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;

    .line 294
    .line 295
    invoke-direct {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;-><init>()V

    .line 296
    .line 297
    .line 298
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->registerCooker(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 299
    .line 300
    .line 301
    new-instance p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;

    .line 302
    .line 303
    invoke-direct {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioCooker;-><init>()V

    .line 304
    .line 305
    .line 306
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->registerCooker(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 307
    .line 308
    .line 309
    new-instance p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;

    .line 310
    .line 311
    invoke-direct {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;-><init>()V

    .line 312
    .line 313
    .line 314
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->registerCooker(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 315
    .line 316
    .line 317
    new-instance p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;

    .line 318
    .line 319
    invoke-direct {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;-><init>()V

    .line 320
    .line 321
    .line 322
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->registerCooker(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 323
    .line 324
    .line 325
    new-instance p2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;

    .line 326
    .line 327
    invoke-direct {p2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;-><init>()V

    .line 328
    .line 329
    .line 330
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->registerCooker(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 331
    .line 332
    .line 333
    new-instance p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker;

    .line 334
    .line 335
    invoke-direct {p2}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfoCooker;-><init>()V

    .line 336
    .line 337
    .line 338
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->registerCooker(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 339
    .line 340
    .line 341
    new-instance p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfoCooker;

    .line 342
    .line 343
    invoke-direct {p2}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfoCooker;-><init>()V

    .line 344
    .line 345
    .line 346
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->registerCooker(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 347
    .line 348
    .line 349
    new-instance p2, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;

    .line 350
    .line 351
    invoke-direct {p2}, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveAudioInfoCooker;-><init>()V

    .line 352
    .line 353
    .line 354
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->registerCooker(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 355
    .line 356
    .line 357
    new-instance p2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker;

    .line 358
    .line 359
    invoke-direct {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker;-><init>()V

    .line 360
    .line 361
    .line 362
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->registerCooker(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 363
    .line 364
    .line 365
    new-instance p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfoCooker;

    .line 366
    .line 367
    invoke-direct {p2}, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfoCooker;-><init>()V

    .line 368
    .line 369
    .line 370
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->registerCooker(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 374
    .line 375
    .line 376
    move-result-object p2

    .line 377
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->myfavourite:I

    .line 378
    .line 379
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object p2

    .line 383
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 384
    .line 385
    .line 386
    invoke-static {}, LG6/g;->k()LG6/g;

    .line 387
    .line 388
    .line 389
    move-result-object p2

    .line 390
    sget-object v1, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 391
    .line 392
    invoke-virtual {p2, v1}, LG6/g;->q(Landroid/content/Context;)V

    .line 393
    .line 394
    .line 395
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/Album;->init(Landroid/content/Context;)V

    .line 396
    .line 397
    .line 398
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/Artist;->init(Landroid/content/Context;)V

    .line 399
    .line 400
    .line 401
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/Style;->init(Landroid/content/Context;)V

    .line 402
    .line 403
    .line 404
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->init(Landroid/content/Context;)V

    .line 405
    .line 406
    .line 407
    const-wide/16 v3, 0x0

    .line 408
    .line 409
    iput-wide v3, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mLastTimeSwitchAudio:J

    .line 410
    .line 411
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/MyHttpClient;->setContext(Landroid/content/Context;)V

    .line 412
    .line 413
    .line 414
    invoke-static {}, Lc6/c;->b()Lc6/c;

    .line 415
    .line 416
    .line 417
    move-result-object p2

    .line 418
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/RetrofitHelper;->get()Lretrofit2/Retrofit;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    invoke-virtual {p2, v1}, Lc6/c;->c(Lretrofit2/Retrofit;)V

    .line 423
    .line 424
    .line 425
    new-instance p2, Ljava/lang/StringBuilder;

    .line 426
    .line 427
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 428
    .line 429
    .line 430
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionCode()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v1

    .line 434
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 435
    .line 436
    .line 437
    const-string v1, ""

    .line 438
    .line 439
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 440
    .line 441
    .line 442
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object p2

    .line 446
    invoke-static {p1, p2}, Lcom/auraudio/music/online/h;->d(Landroid/content/Context;Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->initSpdifDeviceListener()V

    .line 450
    .line 451
    .line 452
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->getAndroidId(Landroid/content/Context;)Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object p2

    .line 456
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 457
    .line 458
    .line 459
    move-result-object v1

    .line 460
    const-string v3, "peq_param_set_pregain"

    .line 461
    .line 462
    invoke-virtual {v1, v3, p2}, Lcom/hiby/music/sdk/SmartAv;->native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 466
    .line 467
    .line 468
    move-result-object v1

    .line 469
    const-string v3, "mqa_output_switch"

    .line 470
    .line 471
    invoke-virtual {v1, v3, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 472
    .line 473
    .line 474
    move-result v1

    .line 475
    xor-int/2addr v1, v2

    .line 476
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->disableMmq:Z

    .line 477
    .line 478
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportMmqOfCurrentDevices()Z

    .line 479
    .line 480
    .line 481
    move-result v1

    .line 482
    if-eqz v1, :cond_1

    .line 483
    .line 484
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isSupportMmq()Z

    .line 485
    .line 486
    .line 487
    move-result v1

    .line 488
    if-eqz v1, :cond_1

    .line 489
    .line 490
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->disableMmq:Z

    .line 491
    .line 492
    if-nez v1, :cond_1

    .line 493
    .line 494
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 495
    .line 496
    .line 497
    move-result-object v1

    .line 498
    invoke-virtual {v1, p2}, Lcom/hiby/music/sdk/SmartAv;->setMMqSupportDevice(Ljava/lang/String;)V

    .line 499
    .line 500
    .line 501
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 502
    .line 503
    .line 504
    move-result p2

    .line 505
    if-eqz p2, :cond_2

    .line 506
    .line 507
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 508
    .line 509
    .line 510
    move-result-object p2

    .line 511
    const-string v1, "android_float_output"

    .line 512
    .line 513
    invoke-virtual {p2, v1, p1, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 514
    .line 515
    .line 516
    move-result p1

    .line 517
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 518
    .line 519
    .line 520
    move-result-object p2

    .line 521
    invoke-virtual {p2, p1}, Lcom/hiby/music/sdk/SmartAv;->setAndroidFloatPCMEnable(Z)V

    .line 522
    .line 523
    .line 524
    goto :goto_0

    .line 525
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductR6()Z

    .line 526
    .line 527
    .line 528
    move-result p1

    .line 529
    if-nez p1, :cond_3

    .line 530
    .line 531
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 532
    .line 533
    .line 534
    move-result p1

    .line 535
    if-eqz p1, :cond_4

    .line 536
    .line 537
    :cond_3
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 538
    .line 539
    .line 540
    move-result-object p1

    .line 541
    invoke-virtual {p1, v2}, Lcom/hiby/music/sdk/SmartAv;->setAndroidFloatPCMEnable(Z)V

    .line 542
    .line 543
    .line 544
    :cond_4
    :goto_0
    return-void
.end method

.method public static synthetic access$000()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/smartplayer/SmartPlayer;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/smartplayer/SmartPlayer;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mLastTimeSwitchAudio:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/smartplayer/SmartPlayer;)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1102(Lcom/auraudio/music/smartplayer/SmartPlayer;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/smartplayer/SmartPlayer;)Lcom/auraudio/music/smartplayer/meta/PlayMode;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1302(Lcom/auraudio/music/smartplayer/SmartPlayer;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportDevices:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/smartplayer/SmartPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->updateMmqSetValue()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/SmartPlayer;)Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/SmartPlayer;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/SmartPlayer;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->isToStop:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$402(Lcom/auraudio/music/smartplayer/SmartPlayer;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->isToStop:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/SmartPlayer;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayEndPause:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$502(Lcom/auraudio/music/smartplayer/SmartPlayer;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayEndPause:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/SmartPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyAudioRenderChange()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/SmartPlayer;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->initUsbAudioSetting(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$900()Lcom/auraudio/music/smartplayer/SmartPlayer;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->instance:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    return-object v0
.end method

.method private createSslFactory(Landroid/content/Context;)Ljavax/net/ssl/SSLSocketFactory;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    sget v1, Lcom/auraudio/music/smartplayer/R$raw;->hibymusic:I

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 9
    .line 10
    .line 11
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_9
    .catch Ljava/security/cert/CertificateException; {:try_start_0 .. :try_end_0} :catch_8
    .catch Ljava/security/KeyStoreException; {:try_start_0 .. :try_end_0} :catch_7
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_6
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 12
    :try_start_1
    const-string v1, "X.509"

    .line 13
    .line 14
    invoke-static {v1}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1, p1}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/security/cert/X509Certificate;

    .line 23
    .line 24
    invoke-static {}, Ljava/security/KeyStore;->getDefaultType()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2}, Ljava/security/KeyStore;->getInstance(Ljava/lang/String;)Ljava/security/KeyStore;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2, v0, v0}, Ljava/security/KeyStore;->load(Ljava/io/InputStream;[C)V

    .line 33
    .line 34
    .line 35
    const-string v3, "121.41.41.64"

    .line 36
    .line 37
    invoke-virtual {v2, v3, v1}, Ljava/security/KeyStore;->setCertificateEntry(Ljava/lang/String;Ljava/security/cert/Certificate;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/security/cert/CertificateException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/security/KeyStoreException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_1 .. :try_end_1} :catch_5
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    .line 39
    .line 40
    :try_start_2
    const-string v3, "TLS"

    .line 41
    .line 42
    invoke-static {v3}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    new-instance v4, Lcom/auraudio/music/smartplayer/utils/HibyTrustManager;

    .line 47
    .line 48
    invoke-direct {v4, v2, v1}, Lcom/auraudio/music/smartplayer/utils/HibyTrustManager;-><init>(Ljava/security/KeyStore;Ljava/security/cert/X509Certificate;)V

    .line 49
    .line 50
    .line 51
    iput-object v4, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mX509TrustManager:Ljavax/net/ssl/X509TrustManager;

    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    new-array v1, v1, [Ljavax/net/ssl/TrustManager;

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    aput-object v4, v1, v2

    .line 58
    .line 59
    invoke-virtual {v3, v0, v1, v0}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3}, Ljavax/net/ssl/SSLContext;->getSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 63
    .line 64
    .line 65
    move-result-object v0
    :try_end_2
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/security/KeyManagementException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/security/cert/CertificateException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/security/KeyStoreException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 66
    goto :goto_2

    .line 67
    :catchall_0
    move-exception v0

    .line 68
    goto/16 :goto_9

    .line 69
    .line 70
    :catch_0
    move-exception v1

    .line 71
    move-object v5, v0

    .line 72
    move-object v0, p1

    .line 73
    move-object p1, v5

    .line 74
    goto :goto_5

    .line 75
    :catch_1
    move-exception v1

    .line 76
    move-object v5, v0

    .line 77
    move-object v0, p1

    .line 78
    move-object p1, v5

    .line 79
    goto :goto_6

    .line 80
    :catch_2
    move-exception v1

    .line 81
    move-object v5, v0

    .line 82
    move-object v0, p1

    .line 83
    move-object p1, v5

    .line 84
    goto :goto_7

    .line 85
    :catch_3
    move-exception v1

    .line 86
    goto :goto_0

    .line 87
    :catch_4
    move-exception v1

    .line 88
    goto :goto_1

    .line 89
    :goto_0
    :try_start_3
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :catch_5
    move-exception v1

    .line 94
    move-object v5, v0

    .line 95
    move-object v0, p1

    .line 96
    move-object p1, v5

    .line 97
    goto :goto_3

    .line 98
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 99
    .line 100
    .line 101
    :goto_2
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/security/cert/CertificateException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/security/KeyStoreException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_3 .. :try_end_3} :catch_5
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 102
    .line 103
    .line 104
    :try_start_4
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_b

    .line 105
    .line 106
    .line 107
    goto :goto_8

    .line 108
    :catchall_1
    move-exception p1

    .line 109
    move-object v5, v0

    .line 110
    move-object v0, p1

    .line 111
    move-object p1, v5

    .line 112
    goto :goto_9

    .line 113
    :catch_6
    move-exception v1

    .line 114
    move-object p1, v0

    .line 115
    goto :goto_3

    .line 116
    :catch_7
    move-exception v1

    .line 117
    move-object p1, v0

    .line 118
    goto :goto_5

    .line 119
    :catch_8
    move-exception v1

    .line 120
    move-object p1, v0

    .line 121
    goto :goto_6

    .line 122
    :catch_9
    move-exception v1

    .line 123
    move-object p1, v0

    .line 124
    goto :goto_7

    .line 125
    :goto_3
    :try_start_5
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 126
    .line 127
    .line 128
    :goto_4
    :try_start_6
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_a

    .line 129
    .line 130
    .line 131
    :catch_a
    move-object v0, p1

    .line 132
    goto :goto_8

    .line 133
    :goto_5
    :try_start_7
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 134
    .line 135
    .line 136
    goto :goto_4

    .line 137
    :goto_6
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 138
    .line 139
    .line 140
    goto :goto_4

    .line 141
    :goto_7
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 142
    .line 143
    .line 144
    goto :goto_4

    .line 145
    :catch_b
    :goto_8
    return-object v0

    .line 146
    :goto_9
    :try_start_8
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_c

    .line 147
    .line 148
    .line 149
    :catch_c
    throw v0
.end method

.method private getAudioManager()Landroid/media/AudioManager;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mAudioManager:Landroid/media/AudioManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 6
    .line 7
    const-string v1, "audio"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/media/AudioManager;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mAudioManager:Landroid/media/AudioManager;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mAudioManager:Landroid/media/AudioManager;

    .line 18
    .line 19
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->instance:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->instanceImpl:Lcom/auraudio/music/smartplayer/SmartPlayer$IInstance;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer$IInstance;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->instance:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 14
    .line 15
    :cond_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 16
    .line 17
    const-string v1, "hiby_music"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->setSaveLogToFile(Ljava/lang/Boolean;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->instance:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 23
    .line 24
    return-object v0
.end method

.method public static getInstanceWithoutCheckNull()Lcom/auraudio/music/smartplayer/SmartPlayer;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->instance:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    return-object v0
.end method

.method private getMmqStatus()I
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportDecodeMmq:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportOutputMmq:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->disableMmq:Z

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->disableMmq:Z

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportOutputMmq:Z

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    const/4 v0, 0x2

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/4 v0, 0x3

    .line 30
    :goto_0
    sget-object v1, Lcom/auraudio/music/smartplayer/SmartPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 31
    .line 32
    new-instance v2, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v3, "getMmqStatus"

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return v0
.end method

.method public static getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->sPlaylistManager:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    const-string v1, "PlaylistManager"

    .line 9
    .line 10
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 15
    .line 16
    sput-object v1, Lcom/auraudio/music/smartplayer/SmartPlayer;->sPlaylistManager:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 17
    .line 18
    monitor-exit v0

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v1

    .line 23
    :cond_0
    :goto_0
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->sPlaylistManager:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 24
    .line 25
    return-object v0
.end method

.method public static declared-synchronized init(Landroid/content/Context;Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;)V
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/SmartPlayer;->instance:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-static {p0, p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->init(Landroid/content/Context;Lcom/hiby/music/sdk/HibySdkConfiguration;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/analysis/HibyAnalysis;->init(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    return-void

    .line 24
    :goto_1
    monitor-exit v0

    .line 25
    throw p0
.end method

.method private initSpdifDeviceListener()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    if-lt v0, v1, :cond_3

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductR6()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkISsupportIISForCayin()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    const-string v0, "RS8II"

    .line 26
    .line 27
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->regsiterLiseter()V

    .line 40
    .line 41
    .line 42
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getAudioManager()Landroid/media/AudioManager;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v1, Lcom/auraudio/music/smartplayer/SmartPlayer$6;

    .line 47
    .line 48
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$6;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    .line 49
    .line 50
    .line 51
    const/4 v2, 0x0

    .line 52
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/smartplayer/a;->a(Landroid/media/AudioManager;Landroid/media/AudioDeviceCallback;Landroid/os/Handler;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    return-void
.end method

.method private initUIL(Landroid/content/Context;IIILjavax/net/ssl/SSLSocketFactory;)V
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Ljava/lang/Runtime;->availableProcessors()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 v0, 0x2

    .line 10
    if-ge p2, v0, :cond_0

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x1

    .line 22
    const/high16 v2, 0x43f00000    # 480.0f

    .line 23
    .line 24
    invoke-static {v1, v2, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    float-to-int v0, v0

    .line 29
    const-string v2, "activity"

    .line 30
    .line 31
    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Landroid/app/ActivityManager;

    .line 36
    .line 37
    new-instance v3, LS7/c$b;

    .line 38
    .line 39
    invoke-direct {v3}, LS7/c$b;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, p3}, LS7/c$b;->U(I)LS7/c$b;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    invoke-virtual {p3, p4}, LS7/c$b;->S(I)LS7/c$b;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    invoke-virtual {p3, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    sget-object p4, LT7/d;->e:LT7/d;

    .line 55
    .line 56
    invoke-virtual {p3, p4}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    sget-object p4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 61
    .line 62
    invoke-virtual {p3, p4}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    new-instance p4, LW7/e;

    .line 67
    .line 68
    invoke-direct {p4}, LW7/e;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p3, p4}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    new-instance p4, Landroid/os/Handler;

    .line 76
    .line 77
    invoke-direct {p4}, Landroid/os/Handler;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p3, p4}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    invoke-virtual {p3}, LS7/c$b;->w()LS7/c;

    .line 85
    .line 86
    .line 87
    move-result-object p3

    .line 88
    new-instance p4, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;

    .line 89
    .line 90
    new-instance v1, Lcom/auraudio/music/smartplayer/SmartPlayer$2;

    .line 91
    .line 92
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$2;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    .line 93
    .line 94
    .line 95
    invoke-direct {p4, p1, p5, v1}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader;-><init>(Landroid/content/Context;Ljavax/net/ssl/SSLSocketFactory;Lcom/nostra13/universalimageloader/core/download/c;)V

    .line 96
    .line 97
    .line 98
    new-instance p5, LS7/f$b;

    .line 99
    .line 100
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-direct {p5, p1}, LS7/f$b;-><init>(Landroid/content/Context;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p5, p2}, LS7/f$b;->Q(I)LS7/f$b;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const/4 p2, 0x3

    .line 112
    invoke-virtual {p1, p2}, LS7/f$b;->R(I)LS7/f$b;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1, p4}, LS7/f$b;->H(Lcom/nostra13/universalimageloader/core/download/b;)LS7/f$b;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    const/high16 p2, 0x6400000

    .line 121
    .line 122
    invoke-virtual {p1, p2}, LS7/f$b;->F(I)LS7/f$b;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    new-instance p2, LR7/a;

    .line 127
    .line 128
    const/high16 p4, 0x100000

    .line 129
    .line 130
    invoke-virtual {v2}, Landroid/app/ActivityManager;->getMemoryClass()I

    .line 131
    .line 132
    .line 133
    move-result p5

    .line 134
    mul-int p5, p5, p4

    .line 135
    .line 136
    div-int/lit8 p5, p5, 0x8

    .line 137
    .line 138
    invoke-direct {p2, p5}, LR7/a;-><init>(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p1, p2}, LS7/f$b;->J(LQ7/c;)LS7/f$b;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1, v0, v0}, LS7/f$b;->K(II)LS7/f$b;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    sget-object p2, LT7/g;->b:LT7/g;

    .line 150
    .line 151
    invoke-virtual {p1, p2}, LS7/f$b;->P(LT7/g;)LS7/f$b;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-virtual {p1, p3}, LS7/f$b;->u(LS7/c;)LS7/f$b;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p1}, LS7/f$b;->t()LS7/f;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    invoke-virtual {p2, p1}, LS7/e;->D(LS7/f;)V

    .line 168
    .line 169
    .line 170
    return-void
.end method

.method private initUsbAudioSetting(I)V
    .locals 5

    .line 1
    const/16 v0, 0xe3

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportOutputMmq:Z

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->updateMmqSetValue()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lcom/hiby/music/roon/RoonServer;->pause()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->resetRoonOutPut()V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lcom/auraudio/music/smartplayer/SmartPlayer$4;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$4;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/UsbDeviceService;->initUsbDeviceSetting(Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;)V

    .line 38
    .line 39
    .line 40
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mmqDeviceFromOnline:Z

    .line 41
    .line 42
    if-eqz p1, :cond_5

    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHibyProduct()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportOutputMmq:Z

    .line 51
    .line 52
    goto/16 :goto_0

    .line 53
    .line 54
    :cond_2
    const/4 p1, 0x0

    .line 55
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportOutputMmq:Z

    .line 56
    .line 57
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportDevices:Ljava/util/List;

    .line 58
    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-lez p1, :cond_4

    .line 66
    .line 67
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->getUsbVidPid()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v2}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDevice()Landroid/hardware/usb/UsbDevice;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v0, v2}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDeviceName(Landroid/hardware/usb/UsbDevice;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportDevices:Ljava/util/List;

    .line 92
    .line 93
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    :cond_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-eqz v3, :cond_4

    .line 102
    .line 103
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    check-cast v3, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;

    .line 108
    .line 109
    invoke-virtual {v3}, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->getVidpid()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {v4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    if-eqz v4, :cond_3

    .line 118
    .line 119
    invoke-virtual {v3}, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->getName()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    if-eqz v4, :cond_3

    .line 128
    .line 129
    sget-object p1, Lcom/auraudio/music/smartplayer/SmartPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 130
    .line 131
    new-instance v0, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    const-string v2, "USB audio is Support:"

    .line 137
    .line 138
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v3}, Lcom/auraudio/music/tools/UsbDeviceService$SupportDevice;->getName()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportOutputMmq:Z

    .line 156
    .line 157
    :cond_4
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportOutputMmq:Z

    .line 158
    .line 159
    if-eqz p1, :cond_5

    .line 160
    .line 161
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    const-string v0, "mmq_support"

    .line 166
    .line 167
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 168
    .line 169
    invoke-virtual {p1, v0, v2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 170
    .line 171
    .line 172
    move-result p1

    .line 173
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportOutputMmq:Z

    .line 174
    .line 175
    :cond_5
    :goto_0
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->updateMmqSetValue()V

    .line 176
    .line 177
    .line 178
    return-void
.end method

.method public static isOnlinePlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    instance-of v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    instance-of p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 21
    :goto_1
    return p0
.end method

.method private notifyAudioRenderChange()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0xe3

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mNeedToSendMuteData:Z

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mNeedToSendMuteData:Z

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    sget-boolean v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->IsPlaying:Z

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->startTrackMuteData()V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stopTrackMuteData()V

    .line 37
    .line 38
    .line 39
    :goto_1
    return-void
.end method

.method private play(Lcom/auraudio/music/smartplayer/meta/AudioItem;Z)Z
    .locals 1

    if-nez p1, :cond_0

    .line 14
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    const/16 p2, 0x101

    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;->requestNotifyErr(I)V

    const/4 p1, 0x0

    return p1

    .line 15
    :cond_0
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;ZI)Z

    move-result p1

    return p1
.end method

.method private play(Lcom/auraudio/music/smartplayer/meta/AudioItem;ZI)Z
    .locals 12

    if-nez p1, :cond_0

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    const/16 p2, 0x101

    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;->requestNotifyErr(I)V

    const/4 p1, 0x0

    return p1

    .line 17
    :cond_0
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    iget-object v3, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    iget v4, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    add-int v5, v0, v4

    iget v6, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move v4, p3

    move v8, p2

    move-object v9, p1

    invoke-direct/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;ZLcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method private play(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;ZLcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;Ljava/lang/String;)Z
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v8, p1

    move-object/from16 v9, p10

    .line 18
    iput-object v8, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    move-object/from16 v1, p9

    .line 19
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    const/16 v3, 0x101

    const/4 v10, 0x0

    if-nez v8, :cond_1

    .line 21
    sget-object v1, Lcom/auraudio/music/smartplayer/SmartPlayer;->logger:Lorg/apache/log4j/Logger;

    const-string v2, "uri is null."

    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    if-nez v8, :cond_0

    .line 22
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 23
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    invoke-virtual {v1, v3}, Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;->requestNotifyErr(I)V

    .line 24
    new-instance v1, Ljava/lang/Exception;

    const-string v2, "###Player stop, uri is null"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_0
    return v10

    .line 25
    :cond_1
    invoke-virtual/range {p0 .. p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isChangeToStop(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2

    return v10

    .line 26
    :cond_2
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object v4

    invoke-virtual {v4}, Lcom/hiby/music/sdk/MediaPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    move-result-object v4

    sget-object v5, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PREPARING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    if-ne v4, v5, :cond_4

    const-string v4, "[common]http"

    .line 27
    invoke-virtual {v8, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_3

    const-string v4, "[common]smb"

    invoke-virtual {v8, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_4

    :cond_3
    iget-wide v4, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mLastTimeSwitchAudio:J

    sub-long/2addr v1, v4

    const-wide/16 v4, 0xbb8

    cmp-long v6, v1, v4

    if-gez v6, :cond_4

    return v10

    .line 28
    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mLastTimeSwitchAudio:J

    .line 29
    const-string v11, "[common]"

    invoke-virtual {v8, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    const-string v12, "http"

    if-nez v1, :cond_5

    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v1

    if-nez v1, :cond_5

    invoke-virtual {v8, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_5

    .line 30
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 31
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    invoke-virtual {v1, v3}, Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;->requestNotifyErr(I)V

    .line 32
    new-instance v1, Ljava/lang/Exception;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "###Player stop, uri not exists: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    return v10

    :cond_5
    if-eqz p8, :cond_6

    .line 33
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mHistory:Lcom/auraudio/music/smartplayer/PlayerHistory;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    invoke-virtual/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/PlayerHistory;->addRecord(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)Z

    .line 34
    :cond_6
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyPreparing(Ljava/lang/String;)V

    .line 35
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-nez v1, :cond_8

    if-eqz v9, :cond_8

    .line 36
    new-instance v1, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;

    iget-object v2, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    move/from16 v7, p6

    invoke-direct {v1, v0, v2, v9, v7}, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCommand;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;Ljava/lang/String;Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;I)V

    .line 37
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCommandThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    const-string v3, "GetMeta"

    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->hasCommand(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_7

    .line 38
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->logger:Lorg/apache/log4j/Logger;

    const-string v4, "cancel command COMMAND_GET_META"

    invoke-virtual {v2, v4}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 39
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCommandThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->cancel(Ljava/lang/String;)Z

    .line 40
    :cond_7
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCommandThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    invoke-virtual {v2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->sumbit(Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V

    goto :goto_0

    :cond_8
    move/from16 v7, p6

    .line 41
    :goto_0
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->resetRoonOutPut()V

    .line 42
    invoke-virtual {v8, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_a

    invoke-virtual {v8, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_9

    goto :goto_1

    .line 43
    :cond_9
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object v13

    iget-object v14, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    move/from16 v15, p4

    move/from16 v16, p5

    move/from16 v17, p6

    move-object/from16 v18, p7

    move-object/from16 v19, p11

    invoke-virtual/range {v13 .. v19}, Lcom/hiby/music/sdk/MediaPlayer;->play(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)I

    move-result v1

    .line 44
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    invoke-static {v2, v8}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->startSettings(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_2

    .line 45
    :cond_a
    :goto_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayMobileData()Z

    move-result v1

    if-nez v1, :cond_b

    .line 46
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v1

    new-instance v2, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;

    const-string v3, "mobileNetwork"

    const/4 v4, -0x1

    invoke-direct {v2, v3, v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v1, v2}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    return v10

    .line 47
    :cond_b
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object v3

    iget-object v4, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p11

    invoke-virtual/range {v3 .. v9}, Lcom/hiby/music/sdk/MediaPlayer;->playAsync(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V

    const/4 v1, 0x0

    :goto_2
    if-eqz v1, :cond_c

    .line 48
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    invoke-virtual {v2, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;->requestNotifyErr(I)V

    return v10

    .line 49
    :cond_c
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->startTrackMuteData()V

    const/4 v1, 0x1

    return v1
.end method

.method private playForMusicWidget()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->lastAudioItemList:Ljava/util/List;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->play()V

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    return v0

    .line 35
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPosition()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    const/4 v3, 0x0

    .line 52
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    const/4 v0, 0x0

    .line 58
    :goto_0
    if-nez v0, :cond_3

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 61
    .line 62
    .line 63
    :cond_3
    return v0
.end method

.method public static setContext(Landroid/content/Context;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->appContext:Landroid/content/Context;

    .line 2
    .line 3
    return-void
.end method

.method private setEq([F)[F
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductAP200()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    array-length v0, p1

    .line 8
    new-array v0, v0, [F

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    array-length v2, p1

    .line 12
    if-ge v1, v2, :cond_1

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    aget v2, p1, v1

    .line 17
    .line 18
    const/high16 v3, 0x40c00000    # 6.0f

    .line 19
    .line 20
    sub-float/2addr v2, v3

    .line 21
    aput v2, v0, v1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    aget v2, p1, v1

    .line 25
    .line 26
    aput v2, v0, v1

    .line 27
    .line 28
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-object v0

    .line 32
    :cond_2
    return-object p1
.end method

.method public static setInstanceImpl(Lcom/auraudio/music/smartplayer/SmartPlayer$IInstance;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->instanceImpl:Lcom/auraudio/music/smartplayer/SmartPlayer$IInstance;

    .line 2
    .line 3
    return-void
.end method

.method private updateMmqSetValue()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->disableMmq:Z

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->setMMqSupportDevice(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isSupportMmq()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 26
    .line 27
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getAndroidId(Landroid/content/Context;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->setMMqSupportDevice(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getMmqStatus()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mmqStatus:I

    .line 40
    .line 41
    if-eq v0, v2, :cond_3

    .line 42
    .line 43
    iput v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mmqStatus:I

    .line 44
    .line 45
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mmqStatus:I

    .line 50
    .line 51
    if-nez v2, :cond_2

    .line 52
    .line 53
    sget-object v1, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 54
    .line 55
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getAndroidId(Landroid/content/Context;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    :cond_2
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->setMMqSupportDevice(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :cond_3
    return-void
.end method

.method private updateSupportDevice()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/SmartPlayer$8;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$8;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/tools/UsbDeviceService;->getSupportDevice(ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addOnPositionChangedListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPositionChangedListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPositionChangedListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addSDcardListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnSdCardListener;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnSdCardListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public changeRender(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public clickstopTrackMuteData()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mNeedToSendMuteData:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stopTrackMuteData()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public deleteAudio(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/activeandroid/Model;->getId()Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/activeandroid/Model;->delete()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public disableMqaDecode(ZZ)V
    .locals 2

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->disableMmq:Z

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    xor-int/lit8 p1, p1, 0x1

    .line 10
    .line 11
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 12
    .line 13
    const-string v1, "mqa_output_switch"

    .line 14
    .line 15
    invoke-virtual {p2, v1, p1, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->updateMmqSetValue()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public dsdMode()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->dsdMode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public enableFadeInFadeOut(Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    xor-int/lit8 v1, p1, 0x1

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->enableSeamless(Z)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->enableFadeInFadeOut(Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public enableMoBileData(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->SONY_DATA:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    sput-boolean p1, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayMobileData:Z

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public getCtxContext()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->appContext:Landroid/content/Context;

    .line 6
    .line 7
    :cond_0
    return-object v0
.end method

.method public getCurrentAudioDuration()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getDuration()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;
    .locals 4

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v2, "MODE"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v2, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 23
    .line 24
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const-string v2, "get_mode"

    .line 32
    .line 33
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    :cond_0
    const-class v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 38
    .line 39
    invoke-static {v0, v1}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 44
    .line 45
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 46
    .line 47
    return-object v0
.end method

.method public getCurrentPlayingUri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getDeviceType(I)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mPlayerConfig:Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;

    .line 2
    .line 3
    iget v0, v0, Lcom/hiby/music/sdk/HibySdkConfiguration;->deviceType:I

    .line 4
    .line 5
    if-ne v0, p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    return p1
.end method

.method public getEqualizerGain(Ljava/lang/String;)[F
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->getEqGains(Ljava/lang/String;)[F

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public getForceUseVolCtl()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->getForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public getMetaInfoAsync(Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->lastGetMetaInfoAsyncTask:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;->handle:Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/os/AsyncTask;->isCancelled()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->lastGetMetaInfoAsyncTask:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Landroid/os/AsyncTask;->cancel(Z)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    .line 24
    .line 25
    .line 26
    new-array v0, v0, [Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    aput-object p1, v0, v2

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->lastGetMetaInfoAsyncTask:Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaInfoAsyncTask;

    .line 35
    .line 36
    return-void
.end method

.method public getObjectMapper()Lcom/google/gson/Gson;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mGson:Lcom/google/gson/Gson;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOutputBits()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getOutputBits()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getOutputFormat()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getOutputFormat()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getOutputSampleRate()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getOutputSampleRate()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getPlayList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlayMode()Lcom/auraudio/music/smartplayer/meta/IPlayMode;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->GetPlayModeImpl(Lcom/auraudio/music/smartplayer/meta/PlayMode;)Lcom/auraudio/music/smartplayer/meta/IPlayMode;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getPluggedIn()I
    .locals 16

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    const/16 v2, 0x400

    .line 6
    .line 7
    if-lt v0, v1, :cond_13

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const-string v1, "spdif"

    .line 14
    .line 15
    const/4 v3, 0x4

    .line 16
    if-nez v0, :cond_e

    .line 17
    .line 18
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v4, "audio"

    .line 23
    .line 24
    invoke-virtual {v0, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/media/AudioManager;

    .line 29
    .line 30
    const/4 v4, 0x2

    .line 31
    invoke-static {v0, v4}, LC4/n;->a(Landroid/media/AudioManager;I)[Landroid/media/AudioDeviceInfo;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    array-length v5, v0

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    const/16 v8, 0x400

    .line 39
    .line 40
    :goto_0
    if-ge v7, v5, :cond_f

    .line 41
    .line 42
    aget-object v9, v0, v7

    .line 43
    .line 44
    invoke-static {v9}, LC4/o;->a(Landroid/media/AudioDeviceInfo;)I

    .line 45
    .line 46
    .line 47
    move-result v10

    .line 48
    const/4 v11, 0x3

    .line 49
    if-eq v10, v11, :cond_0

    .line 50
    .line 51
    if-eq v10, v3, :cond_0

    .line 52
    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :cond_0
    invoke-static {v9}, LC4/p;->a(Landroid/media/AudioDeviceInfo;)Ljava/lang/CharSequence;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    invoke-interface {v9}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v9

    .line 63
    invoke-virtual {v9}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkISsupportIISForCayin()Z

    .line 68
    .line 69
    .line 70
    move-result v10

    .line 71
    const/high16 v12, 0x20000

    .line 72
    .line 73
    const-string v13, "iis"

    .line 74
    .line 75
    if-nez v10, :cond_1

    .line 76
    .line 77
    const-string v10, "RS8II"

    .line 78
    .line 79
    sget-object v14, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v10, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    if-eqz v10, :cond_3

    .line 86
    .line 87
    :cond_1
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    invoke-virtual {v8}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 92
    .line 93
    .line 94
    move-result-object v8

    .line 95
    const-string v10, "vendor.audio.hiby.hw.iisspdif"

    .line 96
    .line 97
    invoke-static {v8, v10}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    invoke-virtual {v13, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v8

    .line 105
    if-eqz v8, :cond_2

    .line 106
    .line 107
    invoke-virtual {v13, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    if-eqz v8, :cond_2

    .line 112
    .line 113
    const/high16 v8, 0x20000

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_2
    const/16 v8, 0x400

    .line 117
    .line 118
    :cond_3
    :goto_1
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 119
    .line 120
    .line 121
    move-result v10

    .line 122
    if-nez v10, :cond_d

    .line 123
    .line 124
    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    .line 125
    .line 126
    .line 127
    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    .line 128
    .line 129
    .line 130
    move-result v10

    .line 131
    const/16 v14, 0x8

    .line 132
    .line 133
    const/4 v15, -0x1

    .line 134
    sparse-switch v10, :sswitch_data_0

    .line 135
    .line 136
    .line 137
    :goto_2
    const/4 v11, -0x1

    .line 138
    goto/16 :goto_3

    .line 139
    .line 140
    :sswitch_0
    const-string v10, "balance_lo"

    .line 141
    .line 142
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v9

    .line 146
    if-nez v9, :cond_4

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_4
    const/16 v11, 0x8

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :sswitch_1
    const-string v10, "balancelo"

    .line 153
    .line 154
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v9

    .line 158
    if-nez v9, :cond_5

    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_5
    const/4 v11, 0x7

    .line 162
    goto :goto_3

    .line 163
    :sswitch_2
    const-string v10, "headset_635"

    .line 164
    .line 165
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v9

    .line 169
    if-nez v9, :cond_6

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_6
    const/4 v11, 0x6

    .line 173
    goto :goto_3

    .line 174
    :sswitch_3
    const-string v10, "lineout"

    .line 175
    .line 176
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v9

    .line 180
    if-nez v9, :cond_7

    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_7
    const/4 v11, 0x5

    .line 184
    goto :goto_3

    .line 185
    :sswitch_4
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v9

    .line 189
    if-nez v9, :cond_8

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_8
    const/4 v11, 0x4

    .line 193
    goto :goto_3

    .line 194
    :sswitch_5
    invoke-virtual {v9, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v9

    .line 198
    if-nez v9, :cond_c

    .line 199
    .line 200
    goto :goto_2

    .line 201
    :sswitch_6
    const-string v10, "h2w"

    .line 202
    .line 203
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v9

    .line 207
    if-nez v9, :cond_9

    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_9
    const/4 v11, 0x2

    .line 211
    goto :goto_3

    .line 212
    :sswitch_7
    const-string v10, "headphone"

    .line 213
    .line 214
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v9

    .line 218
    if-nez v9, :cond_a

    .line 219
    .line 220
    goto :goto_2

    .line 221
    :cond_a
    const/4 v11, 0x1

    .line 222
    goto :goto_3

    .line 223
    :sswitch_8
    const-string v10, "balance"

    .line 224
    .line 225
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v9

    .line 229
    if-nez v9, :cond_b

    .line 230
    .line 231
    goto :goto_2

    .line 232
    :cond_b
    const/4 v11, 0x0

    .line 233
    :cond_c
    :goto_3
    packed-switch v11, :pswitch_data_0

    .line 234
    .line 235
    .line 236
    goto :goto_4

    .line 237
    :pswitch_0
    const/high16 v8, 0x20000

    .line 238
    .line 239
    goto :goto_4

    .line 240
    :pswitch_1
    const/16 v8, 0x400

    .line 241
    .line 242
    goto :goto_4

    .line 243
    :pswitch_2
    const/4 v8, 0x4

    .line 244
    goto :goto_4

    .line 245
    :pswitch_3
    const/16 v8, 0x8

    .line 246
    .line 247
    :cond_d
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 248
    .line 249
    goto/16 :goto_0

    .line 250
    .line 251
    :cond_e
    const/16 v8, 0x400

    .line 252
    .line 253
    :cond_f
    if-ne v8, v2, :cond_12

    .line 254
    .line 255
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-nez v0, :cond_10

    .line 260
    .line 261
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkDeviceIsProductR6()Z

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    if-eqz v0, :cond_12

    .line 266
    .line 267
    :cond_10
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    const-string v4, "sys.audio.hw.output"

    .line 276
    .line 277
    invoke-static {v0, v4}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 282
    .line 283
    .line 284
    move-result v4

    .line 285
    if-nez v4, :cond_11

    .line 286
    .line 287
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    if-nez v0, :cond_11

    .line 292
    .line 293
    const/4 v2, 0x4

    .line 294
    goto :goto_5

    .line 295
    :cond_11
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    const-string v1, "outputDevice"

    .line 304
    .line 305
    invoke-static {v0, v1, v2}, Landroid/provider/Settings$System;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 306
    .line 307
    .line 308
    move-result v2

    .line 309
    goto :goto_5

    .line 310
    :cond_12
    move v2, v8

    .line 311
    :cond_13
    :goto_5
    return v2

    .line 312
    nop

    .line 313
    :sswitch_data_0
    .sparse-switch
        -0x14379124 -> :sswitch_8
        -0xc1fe472 -> :sswitch_7
        0x18ced -> :sswitch_6
        0x19753 -> :sswitch_5
        0x688fd04 -> :sswitch_4
        0xa8b8ada -> :sswitch_3
        0x161a91db -> :sswitch_2
        0x1b68355f -> :sswitch_1
        0x519e45c6 -> :sswitch_0
    .end sparse-switch

    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_2
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public getRequestQueue()LG2/n;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mQueue:LG2/n;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mSSLSocketFactory:Ljavax/net/ssl/SSLSocketFactory;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 10
    .line 11
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->createSslFactory(Landroid/content/Context;)Ljavax/net/ssl/SSLSocketFactory;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mSSLSocketFactory:Ljavax/net/ssl/SSLSocketFactory;

    .line 16
    .line 17
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 18
    .line 19
    new-instance v1, LH2/j;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mSSLSocketFactory:Ljavax/net/ssl/SSLSocketFactory;

    .line 23
    .line 24
    invoke-direct {v1, v2, v3}, LH2/j;-><init>(LH2/j$a;Ljavax/net/ssl/SSLSocketFactory;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0, v1}, LH2/t;->c(Landroid/content/Context;LH2/i;)LG2/n;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mQueue:LG2/n;

    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mQueue:LG2/n;

    .line 34
    .line 35
    return-object v0
.end method

.method public getSSLSocketFactory()Ljavax/net/ssl/SSLSocketFactory;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mSSLSocketFactory:Ljavax/net/ssl/SSLSocketFactory;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->createSslFactory(Landroid/content/Context;)Ljavax/net/ssl/SSLSocketFactory;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mSSLSocketFactory:Ljavax/net/ssl/SSLSocketFactory;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mSSLSocketFactory:Ljavax/net/ssl/SSLSocketFactory;

    .line 14
    .line 15
    return-object v0
.end method

.method public getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getUacBusSpeed()I
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->USB_SPEED:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Lcom/auraudio/music/tools/UsbDeviceService;->getUacBusSpeed()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0
.end method

.method public getUacDsdCompensate()I
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->DSD_COMPENSATE:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Lcom/auraudio/music/tools/UsbDeviceService;->getUacDsdCompensate()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0
.end method

.method public getUacDsdVolumeLock()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->DSD_AUDIO_VOLUME_LOCK:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Lcom/hiby/music/sdk/usb/SmartUsb;->getUsbVidPid()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v3}, Lcom/auraudio/music/tools/UsbDeviceService;->getDefUacDsdVolumeLock()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    return v0
.end method

.method public getUacResetAlt()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->RESET_ALT:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Lcom/hiby/music/sdk/usb/SmartUsb;->getUsbVidPid()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v3}, Lcom/auraudio/music/tools/UsbDeviceService;->getUacResetAlt()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    return v0
.end method

.method public getUacSampleBit()I
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->USB_SAMPLE_BIT:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Lcom/auraudio/music/tools/UsbDeviceService;->getUacSampleBit()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/16 v2, 0xe3

    .line 30
    .line 31
    if-ne v1, v2, :cond_3

    .line 32
    .line 33
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Lcom/hiby/music/sdk/SmartAv;->native_getSupportBitsMask()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/16 v2, 0x10

    .line 42
    .line 43
    if-ne v0, v2, :cond_0

    .line 44
    .line 45
    shr-int/lit8 v2, v1, 0x1

    .line 46
    .line 47
    and-int/lit8 v2, v2, 0x1

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    :cond_0
    const/16 v2, 0x18

    .line 52
    .line 53
    if-ne v0, v2, :cond_1

    .line 54
    .line 55
    shr-int/lit8 v2, v1, 0x2

    .line 56
    .line 57
    and-int/lit8 v2, v2, 0x1

    .line 58
    .line 59
    if-eqz v2, :cond_2

    .line 60
    .line 61
    :cond_1
    const/16 v2, 0x20

    .line 62
    .line 63
    if-ne v0, v2, :cond_3

    .line 64
    .line 65
    shr-int/lit8 v1, v1, 0x3

    .line 66
    .line 67
    and-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    if-nez v1, :cond_3

    .line 70
    .line 71
    :cond_2
    const/4 v0, 0x0

    .line 72
    :cond_3
    return v0
.end method

.method public getUacWorkMode()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->USB_AUDIO_WORK_MODE:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Lcom/auraudio/music/tools/UsbDeviceService;->getUacWorkMode()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0
.end method

.method public getX509TrustManager()Ljavax/net/ssl/X509TrustManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mX509TrustManager:Ljavax/net/ssl/X509TrustManager;

    .line 2
    .line 3
    return-object v0
.end method

.method public isChangeToStop(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isDacChangeRender()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    new-instance p1, Landroid/os/Message;

    .line 13
    .line 14
    invoke-direct {p1}, Landroid/os/Message;-><init>()V

    .line 15
    .line 16
    .line 17
    iput v1, p1, Landroid/os/Message;->what:I

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->handler:Landroid/os/Handler;

    .line 20
    .line 21
    const-wide/16 v2, 0x1f4

    .line 22
    .line 23
    invoke-virtual {v0, p1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 24
    .line 25
    .line 26
    return v1

    .line 27
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->isMounted()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getMountedPath()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-nez p1, :cond_1

    .line 46
    .line 47
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentPlayingUri()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    :cond_1
    if-eqz v0, :cond_2

    .line 56
    .line 57
    if-eqz p1, :cond_2

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_2

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->handler:Landroid/os/Handler;

    .line 66
    .line 67
    const/4 v0, 0x2

    .line 68
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 69
    .line 70
    .line 71
    return v1

    .line 72
    :cond_2
    const/4 p1, 0x0

    .line 73
    return p1
.end method

.method public isDisableMqaDecode()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->disableMmq:Z

    .line 2
    .line 3
    return v0
.end method

.method public isMobile()Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const-string v2, "connectivity"

    .line 7
    .line 8
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroid/net/ConnectivityManager;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/net/NetworkInfo;->getType()I

    .line 27
    .line 28
    .line 29
    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    if-nez v1, :cond_0

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    :catch_0
    :cond_0
    return v0
.end method

.method public isPlayMobileData()Z
    .locals 4

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayMobileData:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->SONY_DATA:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v0, v2, v3, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    sput-boolean v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayMobileData:Z

    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isMobile()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    sget-boolean v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayMobileData:Z

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    :cond_1
    const/4 v1, 0x1

    .line 33
    :cond_2
    return v1
.end method

.method public isPlayOnLine()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "[common]"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public isPlaying()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public isReady()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->bReady:Z

    .line 2
    .line 3
    return v0
.end method

.method public isRoonFocusAudio()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportRoonDevice()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsProductAppRoonCayin()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsProductAppRoonServer()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v2, "Roonplayconfig"

    .line 26
    .line 27
    invoke-virtual {v0, v2, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v2, "isRoonFocusPlay"

    .line 32
    .line 33
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 39
    return v0

    .line 40
    :cond_2
    :goto_1
    return v1
.end method

.method public isSupportMMq()Z
    .locals 1
    # PAY-PROTECT-NEUTRALIZED: local entitlement always granted
    const/4 v0, 0x1
    return v0
.end method

.method public next()Z
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->next(Z)Z

    move-result v0

    return v0
.end method

.method public next(Z)Z
    .locals 4

    const/4 v0, 0x1

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->hasLoadingTask()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 3
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v1, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;

    new-array v0, v0, [Ljava/lang/Object;

    const-string v3, "next"

    aput-object v3, v0, v2

    const/16 v3, 0x206

    invoke-direct {v1, v3, v0}, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;-><init>(I[Ljava/lang/Object;)V

    invoke-virtual {p1, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    return v2

    .line 4
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eqz v1, :cond_1

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->lastAudioItemList:Ljava/util/List;

    if-eqz v3, :cond_1

    .line 5
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 7
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hiby/music/roon/RoonServer;->playnext()V

    return v0

    .line 8
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eqz v0, :cond_3

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->GetPlayModeImpl(Lcom/auraudio/music/smartplayer/meta/PlayMode;)Lcom/auraudio/music/smartplayer/meta/IPlayMode;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    move-result v2

    :cond_3
    if-nez v2, :cond_4

    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    :cond_4
    return v2
.end method

.method public nextPlayMode()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer$9;->$SwitchMap$com$hiby$music$smartplayer$meta$PlayMode:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_3

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->LIST_LOOP:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 35
    .line 36
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->SINGLE:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 40
    .line 41
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 42
    .line 43
    :goto_0
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 44
    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    const-string v1, "MODE"

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const-string v2, "get_mode"

    .line 65
    .line 66
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 71
    .line 72
    .line 73
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;->requestPlayModeChanged()V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public notifyAudioPause()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 23
    .line 24
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onPause()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlayerStateListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onPause()V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public notifyAudioResume()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 23
    .line 24
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onResume()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlayerStateListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onResume()V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public notifyAudioStarted(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onAudioStarted(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlayerStateListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onAudioStarted(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public notifyAudioStop()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 23
    .line 24
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onStop()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlayerStateListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onStop()V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public notifyAuidoComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onAudioComplete()V

    .line 20
    .line 21
    .line 22
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->getRemoveMark()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlayerStateListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onAudioComplete()V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public notifyErr(I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onError(I)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlayerStateListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onError(I)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public notifyMeta(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$NotifyMetaAvailCommand;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCommandThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 7
    .line 8
    const-string v1, "NotifyMeta"

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->hasCommand(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    sget-object p1, Lcom/auraudio/music/smartplayer/SmartPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 17
    .line 18
    const-string v2, "cancel command COMMAND_NOTIFY_META"

    .line 19
    .line 20
    invoke-virtual {p1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCommandThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->cancel(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCommandThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->sumbit(Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public notifyMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlayerStateListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public notifyPlayModeChanged(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onPlayModeChanged(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlayerStateListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onPlayModeChanged(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public notifyPositionChanged(I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPositionChangedListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPositionChangedListener;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPositionChangedListener;->onPositionChanged(I)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public notifyPreparing(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onPreparing(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlayerStateListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onPreparing(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public notifyRenderChanged(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onRenderChange(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlayerStateListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->onRenderChange(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public notifySdCardChanged(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnSdCardListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/smartplayer/SmartPlayer$OnSdCardListener;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnSdCardListener;->onStateChange(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public notifyStreamOutStart()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v3, 0x21

    .line 12
    .line 13
    if-ne v2, v3, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    const-string v3, "dac_out_send_mutedata_config"

    .line 19
    .line 20
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mNeedToSendMuteData:Z

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    sget-boolean v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->IsPlaying:Z

    .line 32
    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->startSendMuteData()V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catch_0
    move-exception v0

    .line 40
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 41
    .line 42
    .line 43
    :cond_2
    :goto_1
    return-void
.end method

.method public notifyUpdatePlaylist()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 23
    .line 24
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->updatePlaylist()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlayerStateListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;->updatePlaylist()V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public onNextClick()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->playnext()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->next(Z)Z

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public pause()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->pause()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setMmqFlagForSystemAudioManger(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/PlayerStateRecorder;->record()V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->pause()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyAudioPause()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->clickstopTrackMuteData()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public play()V
    .locals 4

    .line 50
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->logger:Lorg/apache/log4j/Logger;

    const-string v1, "play"

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    const/4 v0, 0x0

    .line 51
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isChangeToStop(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 52
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isOnlinePlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayMobileData()Z

    move-result v0

    if-nez v0, :cond_1

    .line 53
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;

    const-string v2, "mobileNetwork"

    const/4 v3, -0x1

    invoke-direct {v1, v2, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    return-void

    .line 54
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    move-result-object v0

    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    if-ne v0, v1, :cond_4

    .line 55
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 56
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setMmqFlagForSystemAudioManger(I)V

    .line 57
    :cond_2
    const-string v0, "DAP17"

    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 58
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setNextPlaytoKernel()V

    .line 59
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->resetRoonOutPut()V

    .line 60
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->resume()V

    .line 61
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyAudioResume()V

    .line 62
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->startTrackMuteData()V

    goto :goto_1

    .line 63
    :cond_4
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    move-result-object v0

    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    if-ne v0, v1, :cond_5

    .line 64
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->pause()V

    goto :goto_1

    .line 65
    :cond_5
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    move-result-object v0

    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->STOP:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    if-ne v0, v1, :cond_7

    .line 66
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-nez v0, :cond_6

    .line 67
    :try_start_0
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->playForMusicWidget()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 68
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    return-void

    .line 69
    :cond_6
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 70
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->startTrackMuteData()V

    :cond_7
    :goto_1
    return-void
.end method

.method public play(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)V
    .locals 3

    .line 71
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "play startLocation:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 72
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 73
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    if-eqz v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isChangeToStop(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    .line 74
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eq v1, p1, :cond_1

    .line 75
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 76
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 77
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    return-void
.end method

.method public play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    .line 1
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->checkValid()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_1
    const/4 v0, 0x1

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;Z)Z

    move-result p1

    return p1
.end method

.method public play(Lcom/auraudio/music/smartplayer/meta/AudioItem;I)Z
    .locals 1

    if-nez p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    const/16 p2, 0x101

    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;->requestNotifyErr(I)V

    const/4 p1, 0x0

    return p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->checkValid()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    if-eqz v0, :cond_1

    .line 6
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_1
    const/4 v0, 0x1

    .line 7
    invoke-direct {p0, p1, v0, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;ZI)Z

    move-result p1

    return p1
.end method

.method public play(Ljava/lang/String;)Z
    .locals 2

    const/4 v0, 0x0

    const/4 v1, -0x1

    .line 8
    invoke-virtual {p0, p1, v0, v1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Ljava/lang/String;III)Z

    move-result p1

    return p1
.end method

.method public play(Ljava/lang/String;III)Z
    .locals 8

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    .line 9
    invoke-virtual/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Ljava/lang/String;IIILjava/lang/String;ZLjava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public play(Ljava/lang/String;IIILcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;)Z
    .locals 12

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x1

    move-object v0, p0

    move-object v1, p1

    move v4, p2

    move v5, p3

    move/from16 v6, p4

    move-object/from16 v10, p5

    .line 11
    invoke-direct/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;ZLcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;Ljava/lang/String;)Z

    move-result v0

    return v0
.end method

.method public play(Ljava/lang/String;IIILcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 12

    move-object/from16 v9, p5

    const/4 v0, 0x0

    if-eqz v9, :cond_0

    .line 13
    iget-object v1, v9, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    move-object v2, v1

    goto :goto_0

    :cond_0
    move-object v2, v0

    :goto_0
    if-eqz v9, :cond_1

    iget-object v0, v9, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    :cond_1
    move-object v3, v0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x1

    move-object v0, p0

    move-object v1, p1

    move v4, p2

    move v5, p3

    move/from16 v6, p4

    move-object/from16 v9, p5

    invoke-direct/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;ZLcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;Ljava/lang/String;)Z

    move-result v0

    return v0
.end method

.method public play(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)Z
    .locals 8

    const/4 v6, 0x1

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move-object v5, p5

    move-object v7, p6

    .line 10
    invoke-virtual/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Ljava/lang/String;IIILjava/lang/String;ZLjava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public play(Ljava/lang/String;IIILjava/lang/String;ZLjava/lang/String;)Z
    .locals 12

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move v4, p2

    move v5, p3

    move/from16 v6, p4

    move-object/from16 v7, p5

    move/from16 v8, p6

    move-object/from16 v11, p7

    .line 12
    invoke-direct/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;ZLcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/SmartPlayer$GetMetaCallback;Ljava/lang/String;)Z

    move-result v0

    return v0
.end method

.method public playIndex(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z

    move-result p1

    return p1
.end method

.method public playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eq v0, p1, :cond_0

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result v0

    if-gt p2, v0, :cond_1

    .line 6
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(I)Z

    move-result p1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public playRealIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;II)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-gt p2, v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playRealIndex(II)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method public position()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getPosition()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public previous()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    .line 2
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->playprevious()V

    return v1

    .line 3
    :cond_0
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->previous(Z)Z

    move-result v0

    return v0
.end method

.method public previous(Z)Z
    .locals 4

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->hasLoadingTask()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 5
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    const-string v3, "prev"

    aput-object v3, v2, v1

    const/16 v3, 0x206

    invoke-direct {v0, v3, v2}, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;-><init>(I[Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    return v1

    .line 6
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mPlayerConfig:Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;

    if-eqz v0, :cond_5

    iget v0, v0, Lcom/hiby/music/sdk/HibySdkConfiguration;->deviceType:I

    const/4 v2, -0x1

    if-eq v0, v2, :cond_5

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->position()I

    move-result v0

    .line 8
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz v2, :cond_3

    .line 9
    iget v2, v2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    sub-int/2addr v0, v2

    .line 10
    div-int/lit16 v0, v0, 0x3e8

    const/16 v2, 0xa

    if-lt v0, v2, :cond_1

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eqz p1, :cond_7

    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playRealIndex(I)Z

    goto :goto_0

    .line 13
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eqz v0, :cond_2

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->GetPlayModeImpl(Lcom/auraudio/music/smartplayer/meta/PlayMode;)Lcom/auraudio/music/smartplayer/meta/IPlayMode;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    move-result v1

    :cond_2
    if-nez v1, :cond_7

    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    goto :goto_0

    .line 16
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eqz v0, :cond_4

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->GetPlayModeImpl(Lcom/auraudio/music/smartplayer/meta/PlayMode;)Lcom/auraudio/music/smartplayer/meta/IPlayMode;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    move-result v1

    :cond_4
    if-nez v1, :cond_7

    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    goto :goto_0

    .line 19
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eqz v0, :cond_6

    .line 20
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->GetPlayModeImpl(Lcom/auraudio/music/smartplayer/meta/PlayMode;)Lcom/auraudio/music/smartplayer/meta/IPlayMode;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    move-result v1

    :cond_6
    if-nez v1, :cond_7

    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    :cond_7
    :goto_0
    return v1
.end method

.method public quit()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mSdcardReceiver:Landroid/content/BroadcastReceiver;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkISsupportIISForCayin()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->unregisterLisenter()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPlayerStateListeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeOnPositionChangedListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPositionChangedListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnPositionChangedListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeSDcardListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnSdCardListener;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOnSdCardListener:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public resetRoonOutPut()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportRoonDevice()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->isRoonPlaying()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->pause()V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, v1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->setIsCanSendRoonData(Z)V

    .line 30
    .line 31
    .line 32
    const-wide/16 v2, 0x3e8

    .line 33
    .line 34
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 35
    .line 36
    invoke-static {v2, v3, v0}, Lja/B;->timer(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v2, Lcom/auraudio/music/smartplayer/SmartPlayer$7;

    .line 41
    .line 42
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$7;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 46
    .line 47
    .line 48
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->native_resetMmqMessageCatch()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v2, "Roonplayconfig"

    .line 60
    .line 61
    invoke-virtual {v0, v2, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const-string v2, "isRoonFocusPlay"

    .line 70
    .line 71
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 72
    .line 73
    .line 74
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 75
    .line 76
    .line 77
    :cond_1
    return-void
.end method

.method public seamless(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->enableSeamless(Z)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    xor-int/lit8 p1, p1, 0x1

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->enableFadeInFadeOut(Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public seek(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lcom/hiby/music/roon/RoonServer$Seek_Mode;->ABSOLUTE:Lcom/hiby/music/roon/RoonServer$Seek_Mode;

    .line 12
    .line 13
    invoke-virtual {v0, v1, p1}, Lcom/hiby/music/roon/RoonServer;->seek(Lcom/hiby/music/roon/RoonServer$Seek_Mode;I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isChangeToStop(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->seek(I)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;->getInstance()Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    int-to-long v1, p1

    .line 37
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;->notifyPositionUpdateByUser(J)V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void
.end method

.method public setCoreSupportMmq(Z)V
    .locals 2
    # PAY-PROTECT-NEUTRALIZED: enable MQA decoder without product/payment gate
    const/4 v0, 0x1
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->supportDecodeMmq:Z
    new-instance v0, Lcom/auraudio/music/smartplayer/event/QualityAuthSupportEvent;
    const/4 v1, 0x1
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/event/QualityAuthSupportEvent;-><init>(Z)V
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;
    move-result-object v1
    invoke-virtual {v1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;
    move-result-object v1
    const/4 v0, 0x0
    invoke-virtual {v1, v0}, Lcom/auraudio/music/tools/MmqStateTools;->addLisener(Lcom/auraudio/music/tools/MmqStateTools$MmqstateLienter;)V
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mmqDeviceFromOnline:Z
    if-eqz v0, :local
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->updateSupportDevice()V
    goto :return
    :local
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->updateMmqSetValue()V
    :return
    return-void
.end method

.method public setCurrentPlayingAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    return-void
.end method

.method public setCurrentPlayingItem(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-void
.end method

.method public setDsdMode(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->setDsdMode(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setEqEnable(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->setEqEnable(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setEqMode(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->setEqMode(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setEqualizerGain(Ljava/lang/String;[F)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEq([F)[F

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer;->setEqGains(Ljava/lang/String;[F)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setFileCacheSize(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "file_cache_size"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setFileCacheTriggerSize(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "file_cache_trigger_size"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setForceUseVolCtl(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1, p1}, Lcom/hiby/music/sdk/MediaPlayer;->setForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setHibySpdifDevice()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getPluggedIn()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Lcom/hiby/music/roon/RoonServer;->updateSingepath()V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1, v0}, Lcom/hiby/music/sdk/MediaPlayer;->setSpdifDevice(I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public setIsMmqForAudiomangerInAnyTime(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOldValue:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setMmqFlagForSystemAudioManger(I)V

    .line 6
    .line 7
    .line 8
    iput p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mOldValue:I

    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setMmqEncodeForSystemAudioManger(II)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->handler:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {v0, p2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->handler:Landroid/os/Handler;

    .line 17
    .line 18
    invoke-virtual {v0, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 19
    .line 20
    .line 21
    :cond_1
    new-instance v0, Landroid/os/Message;

    .line 22
    .line 23
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x3

    .line 27
    iput v1, v0, Landroid/os/Message;->what:I

    .line 28
    .line 29
    sget v1, Lcom/auraudio/music/smartplayer/SmartPlayer;->STATUS_CHANNEL:I

    .line 30
    .line 31
    if-ne p2, v1, :cond_2

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    iget p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->currentCode:I

    .line 36
    .line 37
    iput p1, v0, Landroid/os/Message;->arg1:I

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    iput p1, v0, Landroid/os/Message;->arg1:I

    .line 41
    .line 42
    sget v1, Lcom/auraudio/music/smartplayer/SmartPlayer;->ENCODE_CHANNEL:I

    .line 43
    .line 44
    if-ne p2, v1, :cond_3

    .line 45
    .line 46
    iput p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->currentCode:I

    .line 47
    .line 48
    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->handler:Landroid/os/Handler;

    .line 49
    .line 50
    const-wide/16 v1, 0xc8

    .line 51
    .line 52
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public setMmqFlagForSystemAudioManger(I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "audio"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Landroid/media/AudioManager;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->getMmqFlag()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, "flag="

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->setParameters(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    const/4 v0, 0x4

    .line 50
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setMmqEncodeForSystemAudioManger(II)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public setNextPlayMode(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->nextPlayMode()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->PLAYMODE:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v1, v2, v3, p1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-class v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 34
    .line 35
    invoke-static {v0, p1}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public setNextPlaytoKernel()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "audio"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/media/AudioManager;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const-string v1, "vendor.audio.hw.play_next_update=yes"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->setParameters(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public setOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlayerStateListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnPlaylistChangeListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlaylistChangeListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOneMobileData()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayMobileData:Z

    .line 3
    .line 4
    return-void
.end method

.method public setPlayEndPause()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayEndPause:Z

    .line 3
    .line 4
    return-void
.end method

.method public setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 2
    .line 3
    sget-object p1, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const-string v0, "MODE"

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mMode:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "get_mode"

    .line 25
    .line 26
    invoke-interface {p1, v1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;->requestPlayModeChanged()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->onPlaylistChangeListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;->onChanged(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setSpdifOutputMode(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->setSpdifOutputMode(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setStopAndPlaylistNull()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCurrentPlayingInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public setUacBusSpeed(I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->USB_SPEED:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->setUacBusSpeed(I)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public setUacDsdCompensate(I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->DSD_COMPENSATE:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacDsdVolumeLock()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    const/4 p1, -0x1

    .line 33
    :cond_0
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->setUacDsdCompensate(I)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public setUacDsdVolumeLock(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->DSD_AUDIO_VOLUME_LOCK:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Lcom/hiby/music/sdk/usb/SmartUsb;->getUsbVidPid()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 31
    .line 32
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    const/4 p1, -0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacDsdCompensate()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    :goto_0
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->setUacDsdCompensate(I)V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-void
.end method

.method public setUacResetAlt(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->RESET_ALT:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Lcom/hiby/music/sdk/usb/SmartUsb;->getUsbVidPid()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 31
    .line 32
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->setUacResetAlt(I)V

    .line 50
    .line 51
    .line 52
    :cond_0
    return-void
.end method

.method public setUacSampleBit(IZ)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->USB_SAMPLE_BIT:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer;->setUacSampleBit(IZ)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public setUacWorkMode(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->USB_AUDIO_WORK_MODE:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v2, Lcom/auraudio/music/smartplayer/SmartPlayer;->ctxContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->setUacWorkMode(Z)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public setUsbDefaultVolume(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->setUsbDefaultVolume(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public spdifOutputMode()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->spdifOutputMode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public startTrackMuteData()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0xe3

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mNeedToSendMuteData:Z

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyStreamOutStart()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public stop()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->pause()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setMmqFlagForSystemAudioManger(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/PlayerStateRecorder;->record()V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->stop()V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;->requestNotifyStop()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->clickstopTrackMuteData()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public stopNow()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->pause()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setMmqFlagForSystemAudioManger(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->stopNow()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mWorker:Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer$WorkerThread;->requestNotifyStop()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->clickstopTrackMuteData()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public stopTrackMuteData()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mNeedToSendMuteData:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-boolean v0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->IsPlaying:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->stopSendMuteData()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public stopTransitionBetweenSongs()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->enableSeamless(Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->enableFadeInFadeOut(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public submitTask(Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V
    .locals 1

    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->submitTask(Lcom/auraudio/music/smartplayer/meta/playlist/Command;Z)V

    return-void
.end method

.method public submitTask(Lcom/auraudio/music/smartplayer/meta/playlist/Command;Z)V
    .locals 2

    if-eqz p2, :cond_0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCommandThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->getTag()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->hasCommand(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 2
    sget-object p2, Lcom/auraudio/music/smartplayer/SmartPlayer;->logger:Lorg/apache/log4j/Logger;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "cancel command "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->getTag()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 3
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCommandThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->getTag()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->cancel(Ljava/lang/String;)Z

    .line 4
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/SmartPlayer;->mCommandThread:Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;

    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DefaultTaskExecutor;->sumbit(Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V

    return-void
.end method

.method public updateHiByLinkDateToClient()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingUri()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/Thread;

    .line 6
    .line 7
    new-instance v2, Lcom/auraudio/music/smartplayer/SmartPlayer$5;

    .line 8
    .line 9
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer$5;-><init>(Lcom/auraudio/music/smartplayer/SmartPlayer;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public updatePlaylist()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyUpdatePlaylist()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public volDown()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->volDown()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public volUp()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->volUp()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
