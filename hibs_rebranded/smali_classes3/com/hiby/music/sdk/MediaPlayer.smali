.class public Lcom/hiby/music/sdk/MediaPlayer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;,
        Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;,
        Lcom/hiby/music/sdk/MediaPlayer$PlayerState;,
        Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;,
        Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;,
        Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;,
        Lcom/hiby/music/sdk/MediaPlayer$MediaRender;,
        Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;,
        Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;,
        Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;,
        Lcom/hiby/music/sdk/MediaPlayer$LazyHolder;,
        Lcom/hiby/music/sdk/MediaPlayer$ScreenBroadcastReceiver;,
        Lcom/hiby/music/sdk/MediaPlayer$EventListener;,
        Lcom/hiby/music/sdk/MediaPlayer$AudioTrackRender;,
        Lcom/hiby/music/sdk/MediaPlayer$UsbRender;,
        Lcom/hiby/music/sdk/MediaPlayer$HibyMagicRender;,
        Lcom/hiby/music/sdk/MediaPlayer$HibyHiResRender;,
        Lcom/hiby/music/sdk/MediaPlayer$BulkRender;,
        Lcom/hiby/music/sdk/MediaPlayer$BluetoothLHDCRender;,
        Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;,
        Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;,
        Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;,
        Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;,
        Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;,
        Lcom/hiby/music/sdk/MediaPlayer$RenderInitListener;,
        Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;,
        Lcom/hiby/music/sdk/MediaPlayer$IGetUri;,
        Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;,
        Lcom/hiby/music/sdk/MediaPlayer$PlayerOPEvent;,
        Lcom/hiby/music/sdk/MediaPlayer$SimpleMediaEventListener;
    }
.end annotation


# static fields
.field public static final KEY_PLAY_EXTRA_FROM_USER:Ljava/lang/String; = "playNextFromUser"

.field public static final KEY_PLAY_EXTRA_IS_MMQ_FORMAT:Ljava/lang/String; = "isMmqFormat"

.field public static final KEY_PLAY_SONY_AUDITION:Ljava/lang/String; = "sony_audition"

.field private static final SP_KEY:Ljava/lang/String; = "mediarendermanager"

.field private static final TAG:Ljava/lang/String; = "MediaPlayer"

.field public static final VOL_MODE_AUTO:I = 0x0

.field public static final VOL_MODE_DAC:I = 0x1

.field public static final VOL_MODE_EMU:I = 0x2

.field public static final XMOS_PID:I = 0x8

.field public static final XMOS_VID:I = 0x20b1

.field private static logger:Lorg/apache/log4j/Logger;


# instance fields
.field private final USB_DEFAULT_VOLUME:Ljava/lang/String;

.field private getUriImpl:Lcom/hiby/music/sdk/MediaPlayer$IGetUri;

.field private isChangeRender:Z

.field private lisenerArrayList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;",
            ">;"
        }
    .end annotation
.end field

.field private liveMode:Z

.field private mCurrentMediaRender:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

.field private mCurrentPlayingUri:Ljava/lang/String;

.field private mCurrentPlayingUriIndex:I

.field private mEventListener:Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;

.field private mIsUSbInsert:Z

.field private mMagicEnable:Z

.field private mMediaEventListenerList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;",
            ">;"
        }
    .end annotation
.end field

.field private mPlayThread:Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;

.field private mPlayer:Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

.field private mRenderInitListener:Lcom/hiby/music/sdk/MediaPlayer$RenderInitListener;

.field private mRenders:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/hiby/music/sdk/MediaPlayer$MediaRender;",
            ">;"
        }
    .end annotation
.end field

.field private mScreenReceiver:Lcom/hiby/music/sdk/MediaPlayer$ScreenBroadcastReceiver;

.field private mState:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

.field mUsbReceiver:Landroid/content/BroadcastReceiver;

.field private mWakeLock:Landroid/os/PowerManager$WakeLock;

.field private final mWorker:Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;

.field private onUsbListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;

.field private onUsbPreparedListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;

.field private playOpEventHandlerThread:Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

.field private playerPlayOpEvent:Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;

.field private playerSeekOPEvent:Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;

.field private sonyParser:Ljava/lang/String;

.field private usbHidList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/hiby/music/sdk/MediaPlayer;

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
    sput-object v0, Lcom/hiby/music/sdk/MediaPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 11

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 10
    .line 11
    new-instance v0, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mWorker:Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;

    .line 17
    .line 18
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->STOP:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 19
    .line 20
    iput-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mState:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 21
    .line 22
    new-instance v1, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mMediaEventListenerList:Ljava/util/List;

    .line 28
    .line 29
    new-instance v1, Lcom/hiby/music/sdk/MediaPlayer$EventListener;

    .line 30
    .line 31
    invoke-direct {v1, p0}, Lcom/hiby/music/sdk/MediaPlayer$EventListener;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mEventListener:Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    iput-boolean v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mMagicEnable:Z

    .line 38
    .line 39
    const-string v2, "sony_select"

    .line 40
    .line 41
    iput-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->sonyParser:Ljava/lang/String;

    .line 42
    .line 43
    iput-boolean v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mIsUSbInsert:Z

    .line 44
    .line 45
    new-instance v2, Lcom/hiby/music/sdk/MediaPlayer$ScreenBroadcastReceiver;

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    invoke-direct {v2, p0, v3}, Lcom/hiby/music/sdk/MediaPlayer$ScreenBroadcastReceiver;-><init>(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$1;)V

    .line 49
    .line 50
    .line 51
    iput-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->mScreenReceiver:Lcom/hiby/music/sdk/MediaPlayer$ScreenBroadcastReceiver;

    .line 52
    .line 53
    new-instance v2, Lcom/hiby/music/sdk/MediaPlayer$1;

    .line 54
    .line 55
    invoke-direct {v2, p0}, Lcom/hiby/music/sdk/MediaPlayer$1;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 56
    .line 57
    .line 58
    iput-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->mUsbReceiver:Landroid/content/BroadcastReceiver;

    .line 59
    .line 60
    new-instance v2, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;

    .line 61
    .line 62
    const/4 v9, 0x0

    .line 63
    const/4 v10, 0x0

    .line 64
    const/4 v5, 0x0

    .line 65
    const/4 v6, 0x0

    .line 66
    const/4 v7, 0x0

    .line 67
    const/4 v8, 0x0

    .line 68
    move-object v3, v2

    .line 69
    move-object v4, p0

    .line 70
    invoke-direct/range {v3 .. v10}, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;-><init>(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iput-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->playerPlayOpEvent:Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;

    .line 74
    .line 75
    new-instance v2, Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;

    .line 76
    .line 77
    invoke-direct {v2, p0, v1}, Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;-><init>(Lcom/hiby/music/sdk/MediaPlayer;I)V

    .line 78
    .line 79
    .line 80
    iput-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->playerSeekOPEvent:Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;

    .line 81
    .line 82
    iput-boolean v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->isChangeRender:Z

    .line 83
    .line 84
    const-string v1, "USB_DEFAULT_VOLUME"

    .line 85
    .line 86
    iput-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->USB_DEFAULT_VOLUME:Ljava/lang/String;

    .line 87
    .line 88
    new-instance v1, Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 91
    .line 92
    .line 93
    iput-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->usbHidList:Ljava/util/List;

    .line 94
    .line 95
    new-instance v1, Lcom/hiby/music/sdk/MediaPlayer$AudioTrackRender;

    .line 96
    .line 97
    invoke-direct {v1, p0}, Lcom/hiby/music/sdk/MediaPlayer$AudioTrackRender;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 98
    .line 99
    .line 100
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 101
    .line 102
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    invoke-virtual {v2, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iput-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentMediaRender:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 110
    .line 111
    new-instance v1, Lcom/hiby/music/sdk/MediaPlayer$UsbRender;

    .line 112
    .line 113
    invoke-direct {v1, p0}, Lcom/hiby/music/sdk/MediaPlayer$UsbRender;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 114
    .line 115
    .line 116
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 117
    .line 118
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    invoke-virtual {v2, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    new-instance v1, Lcom/hiby/music/sdk/MediaPlayer$HibyMagicRender;

    .line 126
    .line 127
    invoke-direct {v1, p0}, Lcom/hiby/music/sdk/MediaPlayer$HibyMagicRender;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 128
    .line 129
    .line 130
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 131
    .line 132
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    invoke-virtual {v2, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    new-instance v1, Lcom/hiby/music/sdk/MediaPlayer$HibyHiResRender;

    .line 140
    .line 141
    invoke-direct {v1, p0}, Lcom/hiby/music/sdk/MediaPlayer$HibyHiResRender;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 142
    .line 143
    .line 144
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 145
    .line 146
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    invoke-virtual {v2, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    new-instance v1, Lcom/hiby/music/sdk/MediaPlayer$BulkRender;

    .line 154
    .line 155
    invoke-direct {v1, p0}, Lcom/hiby/music/sdk/MediaPlayer$BulkRender;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 156
    .line 157
    .line 158
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 159
    .line 160
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    invoke-virtual {v2, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    new-instance v1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothLHDCRender;

    .line 168
    .line 169
    invoke-direct {v1, p0}, Lcom/hiby/music/sdk/MediaPlayer$BluetoothLHDCRender;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 170
    .line 171
    .line 172
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 173
    .line 174
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    invoke-virtual {v2, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    new-instance v1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;

    .line 182
    .line 183
    invoke-direct {v1, p0}, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 184
    .line 185
    .line 186
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 187
    .line 188
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    invoke-virtual {v2, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 196
    .line 197
    .line 198
    new-instance v1, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;

    .line 199
    .line 200
    invoke-direct {v1, p0}, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 201
    .line 202
    .line 203
    iput-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mPlayThread:Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;

    .line 204
    .line 205
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 206
    .line 207
    .line 208
    new-instance v1, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

    .line 209
    .line 210
    invoke-direct {v1, p0}, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 211
    .line 212
    .line 213
    iput-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->playOpEventHandlerThread:Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

    .line 214
    .line 215
    const-string v2, "playOpEventHandlerThread"

    .line 216
    .line 217
    invoke-virtual {v1, v2}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->playOpEventHandlerThread:Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

    .line 221
    .line 222
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 223
    .line 224
    .line 225
    new-instance v1, Landroid/content/IntentFilter;

    .line 226
    .line 227
    invoke-direct {v1}, Landroid/content/IntentFilter;-><init>()V

    .line 228
    .line 229
    .line 230
    const-string v2, "android.hardware.usb.action.USB_DEVICE_ATTACHED"

    .line 231
    .line 232
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    const-string v2, "android.hardware.usb.action.USB_DEVICE_DETACHED"

    .line 236
    .line 237
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    const-string v2, "com.hiby.music.sdk.SMART_USB_PREPARED"

    .line 241
    .line 242
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer;->mUsbReceiver:Landroid/content/BroadcastReceiver;

    .line 250
    .line 251
    invoke-static {v2, v3, v1}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 252
    .line 253
    .line 254
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer;->startScreenBroadcastReceiver()V

    .line 255
    .line 256
    .line 257
    monitor-enter v0

    .line 258
    :catch_0
    :goto_0
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mWorker:Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;

    .line 259
    .line 260
    iget-boolean v2, v1, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->mRunning:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 261
    .line 262
    if-nez v2, :cond_0

    .line 263
    .line 264
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 265
    .line 266
    .line 267
    goto :goto_0

    .line 268
    :catchall_0
    move-exception v1

    .line 269
    goto :goto_1

    .line 270
    :cond_0
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 271
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mEventListener:Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;

    .line 276
    .line 277
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->addMediaEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;)V

    .line 278
    .line 279
    .line 280
    const-class v0, Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

    .line 281
    .line 282
    new-instance v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;

    .line 283
    .line 284
    invoke-direct {v1, p0}, Lcom/hiby/music/sdk/MediaPlayer$PlayerHandler;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 285
    .line 286
    .line 287
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory;->createProxy(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

    .line 292
    .line 293
    iput-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mPlayer:Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

    .line 294
    .line 295
    new-instance v0, Landroid/os/Handler;

    .line 296
    .line 297
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 298
    .line 299
    .line 300
    new-instance v1, Lcom/hiby/music/sdk/MediaPlayer$2;

    .line 301
    .line 302
    invoke-direct {v1, p0}, Lcom/hiby/music/sdk/MediaPlayer$2;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 303
    .line 304
    .line 305
    const-wide/16 v2, 0x64

    .line 306
    .line 307
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 308
    .line 309
    .line 310
    return-void

    .line 311
    :goto_1
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 312
    throw v1
.end method

.method public static synthetic a(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer;->lambda$initRender$0()V

    return-void
.end method

.method public static synthetic access$100()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1000(Lcom/hiby/music/sdk/MediaPlayer;)Landroid/util/SparseArray;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1100(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer;->selectRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$1200(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->notifyChangeRenderSuccess(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1302(Lcom/hiby/music/sdk/MediaPlayer;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/sdk/MediaPlayer;->isChangeRender:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1400(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mPlayer:Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1500(Lcom/hiby/music/sdk/MediaPlayer;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->notifyError(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1600(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->notifyStreamStart(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1700(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer;->notifyStreamEnd()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/MediaPlayer;->playOpEventHandlerThread:Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/hiby/music/sdk/MediaPlayer;I)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->getDefHardVolume(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$2000(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/MediaPlayer;->playerPlayOpEvent:Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2700(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;I)I
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hiby/music/sdk/MediaPlayer;->getProperty(Ljava/lang/String;Ljava/lang/String;I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$2800(Lcom/hiby/music/sdk/MediaPlayer;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/MediaPlayer;->sonyParser:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2900(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer;->getStringProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$300(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentMediaRender:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$3002(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;)Lcom/hiby/music/sdk/MediaPlayer$PlayerState;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mState:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$302(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentMediaRender:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$3102(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$3202(Lcom/hiby/music/sdk/MediaPlayer;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentPlayingUriIndex:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$3300(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer;->notifyplayMusicwillChange()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$3400(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/MediaPlayer;->playerSeekOPEvent:Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$3600(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->getUri(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$3700(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mWorker:Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer;->saveVolControl(Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$602(Lcom/hiby/music/sdk/MediaPlayer;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mIsUSbInsert:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$700(Lcom/hiby/music/sdk/MediaPlayer;Landroid/hardware/usb/UsbDevice;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->usbDeviceAvail(Landroid/hardware/usb/UsbDevice;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/MediaPlayer;->onUsbListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer;->onUsbPrepared()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private change100To128Volume(I)I
    .locals 1

    if-gez p1, :cond_0

    const/4 p1, 0x0

    :cond_0
    const/16 v0, 0x64

    if-le p1, v0, :cond_1

    const/16 p1, 0x64

    :cond_1
    const v0, 0x3fa3d70a    # 1.28f

    int-to-float p1, p1

    mul-float p1, p1, v0

    float-to-int p1, p1

    return p1
.end method

.method private enableRender()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 2
    .line 3
    const/16 v1, 0xe3

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;

    .line 15
    .line 16
    iput-boolean v1, v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->mEnable:Z

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 19
    .line 20
    const/16 v2, 0xe6

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;

    .line 31
    .line 32
    iput-boolean v1, v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->mEnable:Z

    .line 33
    .line 34
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v2, "mediarendermanager"

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-virtual {v0, v2, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-string v2, "enable_uac_render"

    .line 50
    .line 51
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 52
    .line 53
    .line 54
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method private firstChangeRender(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mWorker:Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->firstRequestChangeRender(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private getDefHardVolume(I)I
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mediarendermanager"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "dac_vol_level_"

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Lcom/hiby/music/sdk/usb/SmartUsb;->getUsbVidPid()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->getUsbDefaultVolume(I)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    return p1
.end method

.method public static final getInstance()Lcom/hiby/music/sdk/MediaPlayer;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer$LazyHolder;->access$000()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private getLastUsbDevice()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "usbrendermanager"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "lastDevice"

    .line 13
    .line 14
    const-string v2, ""

    .line 15
    .line 16
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method private getProperty(Ljava/lang/String;Ljava/lang/String;I)I
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return p3

    .line 8
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result p3
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    :catch_0
    return p3
.end method

.method private getStringProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, ""

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v1

    .line 10
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    :catch_0
    return-object v1
.end method

.method private getUri(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->getUriImpl:Lcom/hiby/music/sdk/MediaPlayer$IGetUri;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer$IGetUri;->getUri(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return-object p1
.end method

.method private hasAudioInteface(Landroid/hardware/usb/UsbDevice;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getInterfaceCount()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-ge v1, v2, :cond_2

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/hardware/usb/UsbDevice;->getInterface(I)Landroid/hardware/usb/UsbInterface;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Landroid/hardware/usb/UsbInterface;->getInterfaceClass()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x1

    .line 21
    if-ne v2, v3, :cond_1

    .line 22
    .line 23
    return v3

    .line 24
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    return v0
.end method

.method private hasHidInteface(Landroid/hardware/usb/UsbDevice;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getInterfaceCount()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-ge v1, v2, :cond_2

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/hardware/usb/UsbDevice;->getInterface(I)Landroid/hardware/usb/UsbInterface;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Landroid/hardware/usb/UsbInterface;->getInterfaceClass()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x3

    .line 21
    if-ne v2, v3, :cond_1

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    return v0
.end method

.method private initUsbDac()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/usb/SmartUsb;->getAccessUsbDevice()Landroid/hardware/usb/UsbDevice;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer;->usbDeviceAvail(Landroid/hardware/usb/UsbDevice;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private isBulkAudioDevice(Landroid/hardware/usb/UsbDevice;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getInterfaceCount()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-ge v1, v2, :cond_2

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/hardware/usb/UsbDevice;->getInterface(I)Landroid/hardware/usb/UsbInterface;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Landroid/hardware/usb/UsbInterface;->getInterfaceClass()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const/16 v4, 0xff

    .line 21
    .line 22
    if-ne v3, v4, :cond_1

    .line 23
    .line 24
    invoke-virtual {v2}, Landroid/hardware/usb/UsbInterface;->getInterfaceSubclass()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v4, 0x2

    .line 29
    if-ne v3, v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {v2}, Landroid/hardware/usb/UsbInterface;->getInterfaceProtocol()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/4 v3, 0x1

    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    return v3

    .line 39
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return v0
.end method

.method public static isHibyAudioDevice()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->isNotSupportHiResDevice()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->isSupportHiResDevice()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    new-instance v0, Ljava/io/File;

    .line 16
    .line 17
    const-string v2, "/system/lib/libsmartaudioservice.so"

    .line 18
    .line 19
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    new-instance v0, Ljava/io/File;

    .line 29
    .line 30
    const-string v2, "/system/lib64/libsmartaudioservice.so"

    .line 31
    .line 32
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return v1

    .line 43
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 44
    return v0
.end method

.method private isValidUsbDeviceForYigerui(Landroid/hardware/usb/UsbDevice;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/16 v1, 0x20b1

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method private ishasPermission(Landroid/hardware/usb/UsbDevice;)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "usb"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/hardware/usb/UsbManager;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method private synthetic lambda$initRender$0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->updateRender()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private notifyChangeRenderSuccess(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mMediaEventListenerList:Ljava/util/List;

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
    check-cast v1, Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;->onRenderChange(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method private notifyDragchange()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->lisenerArrayList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 20
    .line 21
    invoke-interface {v1}, Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;->Dragchange()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method private notifyError(I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mMediaEventListenerList:Ljava/util/List;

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
    check-cast v1, Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;->onError(I)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method private notifyStatusChange(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->lisenerArrayList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 20
    .line 21
    invoke-interface {v1, p1}, Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;->playStateChange(Z)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method private notifyStreamEnd()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mMediaEventListenerList:Ljava/util/List;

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
    check-cast v1, Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;

    .line 23
    .line 24
    invoke-interface {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;->onStreamEnd()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method private notifyStreamStart(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mMediaEventListenerList:Ljava/util/List;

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
    check-cast v1, Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;->onStreamStart(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method private notifyplayMusicwillChange()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->lisenerArrayList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 20
    .line 21
    invoke-interface {v1}, Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;->playMusicwillChange()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method private onUsbPrepared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->onUsbPreparedListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;->onUsbPrepared()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private saveLastUsbDevice(Landroid/hardware/usb/UsbDevice;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "usbrendermanager"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, "_"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "lastDevice"

    .line 45
    .line 46
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method private saveVolControl(Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "mediarendermanager"

    .line 5
    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, v2, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v1, "emu_vol_level_"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/SmartUsb;->getUsbVidPid()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget p2, p2, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 46
    .line 47
    invoke-interface {p1, v0, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 48
    .line 49
    .line 50
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 55
    .line 56
    if-ne p1, v0, :cond_1

    .line 57
    .line 58
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1, v2, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance v0, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    const-string v1, "dac_vol_level_"

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/SmartUsb;->getUsbVidPid()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iget p2, p2, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 96
    .line 97
    invoke-interface {p1, v0, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 98
    .line 99
    .line 100
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 101
    .line 102
    .line 103
    :cond_1
    :goto_0
    return-void
.end method

.method private selectRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->isUATDevice()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 8
    .line 9
    const/16 v1, 0xe8

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->isLHDCDevice()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 25
    .line 26
    const/16 v1, 0xe7

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 33
    .line 34
    return-object v0

    .line 35
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/hiby/music/sdk/usb/SmartUsb;->getAccessUsbDevice()Landroid/hardware/usb/UsbDevice;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const/16 v1, 0xdf

    .line 44
    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer;->usbDeviceAvail(Landroid/hardware/usb/UsbDevice;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer;->isBulkAudioDevice(Landroid/hardware/usb/UsbDevice;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 57
    .line 58
    const/16 v3, 0xe6

    .line 59
    .line 60
    invoke-virtual {v2, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 65
    .line 66
    if-eqz v2, :cond_2

    .line 67
    .line 68
    invoke-virtual {v2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isEnable()Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_2

    .line 73
    .line 74
    return-object v2

    .line 75
    :cond_2
    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer;->hasAudioInteface(Landroid/hardware/usb/UsbDevice;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 82
    .line 83
    const/16 v2, 0xe3

    .line 84
    .line 85
    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 90
    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isEnable()Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-eqz v2, :cond_3

    .line 98
    .line 99
    return-object v0

    .line 100
    :cond_3
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 107
    .line 108
    return-object v0

    .line 109
    :cond_4
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 110
    .line 111
    const/16 v2, 0xe1

    .line 112
    .line 113
    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 118
    .line 119
    iget-boolean v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->mMagicEnable:Z

    .line 120
    .line 121
    if-eqz v2, :cond_5

    .line 122
    .line 123
    if-eqz v0, :cond_5

    .line 124
    .line 125
    return-object v0

    .line 126
    :cond_5
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->isHibyAudioDevice()Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_7

    .line 131
    .line 132
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->isBlueToothA2DPConnected()Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_6

    .line 137
    .line 138
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 145
    .line 146
    return-object v0

    .line 147
    :cond_6
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 148
    .line 149
    const/16 v1, 0xe4

    .line 150
    .line 151
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 156
    .line 157
    return-object v0

    .line 158
    :cond_7
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 165
    .line 166
    return-object v0
.end method

.method private startScreenBroadcastReceiver()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "android.intent.action.USER_PRESENT"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer;->mScreenReceiver:Lcom/hiby/music/sdk/MediaPlayer$ScreenBroadcastReceiver;

    .line 16
    .line 17
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private usbDeviceAvail(Landroid/hardware/usb/UsbDevice;)V
    .locals 5

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->isValidUsbDeviceForYigerui(Landroid/hardware/usb/UsbDevice;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/Util;->checkAppiSProductSdkYigerui()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v2, "usb attached : "

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v2, " - vid="

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, " - pid="

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p1, " failed, only support XMOS vid/pid = 20b1/0008."

    .line 57
    .line 58
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_0
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->isBulkAudioDevice(Landroid/hardware/usb/UsbDevice;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    const/16 v1, 0xdf

    .line 74
    .line 75
    const/16 v2, 0xe7

    .line 76
    .line 77
    const-string v3, ", vid "

    .line 78
    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 82
    .line 83
    const/16 v4, 0xe6

    .line 84
    .line 85
    invoke-virtual {v0, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 90
    .line 91
    if-eqz v0, :cond_5

    .line 92
    .line 93
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isEnable()Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_1

    .line 98
    .line 99
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 100
    .line 101
    new-instance v1, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string v2, "bulk device pid "

    .line 107
    .line 108
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->srConnected(Landroid/hardware/usb/UsbDevice;)V

    .line 148
    .line 149
    .line 150
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->saveLastUsbDevice(Landroid/hardware/usb/UsbDevice;)V

    .line 151
    .line 152
    .line 153
    goto/16 :goto_0

    .line 154
    .line 155
    :cond_1
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    if-eq p1, v2, :cond_5

    .line 164
    .line 165
    invoke-virtual {p0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 166
    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_2
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->hasAudioInteface(Landroid/hardware/usb/UsbDevice;)Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_5

    .line 174
    .line 175
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 176
    .line 177
    const/16 v4, 0xe3

    .line 178
    .line 179
    invoke-virtual {v0, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 184
    .line 185
    if-eqz v0, :cond_5

    .line 186
    .line 187
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isEnable()Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    if-eqz v0, :cond_4

    .line 192
    .line 193
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 194
    .line 195
    new-instance v1, Ljava/lang/StringBuilder;

    .line 196
    .line 197
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 198
    .line 199
    .line 200
    const-string v2, "uac device pid "

    .line 201
    .line 202
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 220
    .line 221
    .line 222
    move-result v2

    .line 223
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->uacConnected(Landroid/hardware/usb/UsbDevice;)V

    .line 242
    .line 243
    .line 244
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->hasHidInteface(Landroid/hardware/usb/UsbDevice;)Z

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    if-eqz v0, :cond_3

    .line 249
    .line 250
    invoke-virtual {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->notifyUsbHidDeviceConnected(Landroid/hardware/usb/UsbDevice;)V

    .line 251
    .line 252
    .line 253
    :cond_3
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->saveLastUsbDevice(Landroid/hardware/usb/UsbDevice;)V

    .line 254
    .line 255
    .line 256
    goto :goto_0

    .line 257
    :cond_4
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 262
    .line 263
    .line 264
    move-result p1

    .line 265
    if-eq p1, v2, :cond_5

    .line 266
    .line 267
    invoke-virtual {p0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 268
    .line 269
    .line 270
    :cond_5
    :goto_0
    return-void
.end method


# virtual methods
.method public addMediaEventListener(Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mMediaEventListenerList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public changeRender(I)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mWorker:Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;

    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->requestChangeRender(I)V

    return-void
.end method

.method public changeRender(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 1

    if-nez p1, :cond_0

    return-void

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mWorker:Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;

    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer$WorkerThread;->requestChangeRender(I)V

    return-void
.end method

.method public changeUsbDevice(Landroid/hardware/usb/UsbDevice;)V
    .locals 5

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->isBulkAudioDevice(Landroid/hardware/usb/UsbDevice;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xdf

    .line 6
    .line 7
    const/16 v2, 0xe7

    .line 8
    .line 9
    const-string v3, ", vid "

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 14
    .line 15
    const/16 v4, 0xe6

    .line 16
    .line 17
    invoke-virtual {v0, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 22
    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isEnable()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 32
    .line 33
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v2, "bulk device pid "

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->srConnected(Landroid/hardware/usb/UsbDevice;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-eq p1, v2, :cond_3

    .line 92
    .line 93
    invoke-virtual {p0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->hasAudioInteface(Landroid/hardware/usb/UsbDevice;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_3

    .line 102
    .line 103
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 104
    .line 105
    const/16 v4, 0xe3

    .line 106
    .line 107
    invoke-virtual {v0, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 112
    .line 113
    if-eqz v0, :cond_3

    .line 114
    .line 115
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isEnable()Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_2

    .line 120
    .line 121
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 122
    .line 123
    new-instance v1, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 126
    .line 127
    .line 128
    const-string v2, "uac device pid "

    .line 129
    .line 130
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->uacConnected(Landroid/hardware/usb/UsbDevice;)V

    .line 170
    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_2
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    if-eq p1, v2, :cond_3

    .line 182
    .line 183
    invoke-virtual {p0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 184
    .line 185
    .line 186
    :cond_3
    :goto_0
    return-void
.end method

.method public connectUsbUac(Landroid/hardware/usb/UsbDevice;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mIsUSbInsert:Z

    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->usbDeviceAvail(Landroid/hardware/usb/UsbDevice;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer;->onUsbListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-interface {p1, v0}, Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;->onState(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public destroy()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mUsbReceiver:Landroid/content/BroadcastReceiver;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->playOpEventHandlerThread:Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$PlayOpEventHandlerThread;->dispose()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public disableRender()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 2
    .line 3
    const/16 v1, 0xe3

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;

    .line 15
    .line 16
    iput-boolean v1, v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->mEnable:Z

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 19
    .line 20
    const/16 v2, 0xe6

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;

    .line 31
    .line 32
    iput-boolean v1, v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->mEnable:Z

    .line 33
    .line 34
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v2, "mediarendermanager"

    .line 39
    .line 40
    invoke-virtual {v0, v2, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v2, "enable_uac_render"

    .line 49
    .line 50
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 51
    .line 52
    .line 53
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public dsdMode()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->dsdMode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public enableFadeInFadeOut(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->enableFadeInFadeOut(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public enableMseb(Z)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/high16 p1, 0x3f800000    # 1.0f

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    const/4 v1, 0x0

    .line 11
    aput p1, v0, v1

    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v1, "peq_global_param"

    .line 18
    .line 19
    invoke-virtual {p1, v1, v0}, Lcom/hiby/music/sdk/SmartAv;->native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public enablePeq(Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "enable"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "en_preamp"

    .line 15
    .line 16
    invoke-virtual {v0, v1, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public enableSeamless(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->enableSeamless(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public enableUACRender(Z)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer;->enableRender()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_2

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->isBulkRender()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->isLHDCDevice()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer;->initUsbDac()V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->updateRender()V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    :goto_0
    return v0

    .line 35
    :cond_3
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->disableRender()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-nez p1, :cond_4

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->isBulkRender()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_6

    .line 49
    .line 50
    :cond_4
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->isHibyAudioDevice()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_5

    .line 55
    .line 56
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->getUsbDeviceCount()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_5

    .line 65
    .line 66
    const/16 p1, 0xe4

    .line 67
    .line 68
    invoke-virtual {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_5
    const/16 p1, 0xdf

    .line 73
    .line 74
    invoke-virtual {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 75
    .line 76
    .line 77
    :cond_6
    :goto_1
    return v0
.end method

.method public getCurrentDevice()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/usb/SmartUsb;->getCurrentDevice()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getCurrentDeviceSupportRateList()[I
    .locals 8

    .line 1
    const/4 v0, 0x6

    .line 2
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentMediaRender:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 3
    .line 4
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/16 v2, 0xdf

    .line 9
    .line 10
    if-ne v1, v2, :cond_3

    .line 11
    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    new-array v2, v0, [I

    .line 18
    .line 19
    fill-array-data v2, :array_0

    .line 20
    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    :goto_0
    if-ge v4, v0, :cond_1

    .line 25
    .line 26
    aget v5, v2, v4

    .line 27
    .line 28
    const/16 v6, 0xc

    .line 29
    .line 30
    const/4 v7, 0x2

    .line 31
    :try_start_0
    invoke-static {v5, v6, v7}, Landroid/media/AudioRecord;->getMinBufferSize(III)I

    .line 32
    .line 33
    .line 34
    move-result v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    if-lez v6, :cond_0

    .line 36
    .line 37
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :catch_0
    move-exception v5

    .line 46
    new-instance v6, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v7, "getMinBufferSize: "

    .line 52
    .line 53
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    const-string v6, "MediaPlayer"

    .line 68
    .line 69
    invoke-static {v6, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    :cond_0
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-lez v0, :cond_3

    .line 80
    .line 81
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    new-array v0, v0, [I

    .line 86
    .line 87
    :goto_2
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-ge v3, v2, :cond_2

    .line 92
    .line 93
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Ljava/lang/Integer;

    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    aput v2, v0, v3

    .line 104
    .line 105
    add-int/lit8 v3, v3, 0x1

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_2
    return-object v0

    .line 109
    :cond_3
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->getCurrentDeviceSupportRateList()[I

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    return-object v0

    .line 118
    nop

    .line 119
    :array_0
    .array-data 4
        0xac44
        0xbb80
        0x15888
        0x17700
        0x2b110
        0x2ee00
    .end array-data
.end method

.method public getCurrentPlayingUri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentMediaRender:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurrentRenderType()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentMediaRender:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, -0x1

    .line 11
    return v0
.end method

.method public getDefEmuVolume(I)I
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mediarendermanager"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "emu_vol_level_"

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Lcom/hiby/music/sdk/usb/SmartUsb;->getUsbVidPid()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->getUsbDefaultVolume(I)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    return p1
.end method

.method public getDeviceSupportRateList(I)[I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->getDeviceSupportRateList(I)[I

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public getDeviceVolCtrl(Ljava/lang/String;Z)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mediarendermanager"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p1, "_enable_vol_ctrl"

    .line 21
    .line 22
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->getUsbVidPid()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {v0, p1, p2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    return p1
.end method

.method public getDuration()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->native_getDuration()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getEqGains(Ljava/lang/String;)[F
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->getEqGains(Ljava/lang/String;)[F

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public getForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)I
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    check-cast p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->getForceUseVolCtl()Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    return v1

    .line 15
    :cond_0
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 16
    .line 17
    if-ne p1, v0, :cond_1

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_1
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 22
    .line 23
    if-ne p1, v0, :cond_2

    .line 24
    .line 25
    const/4 p1, 0x2

    .line 26
    return p1

    .line 27
    :cond_2
    return v1
.end method

.method public getOutputBits()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->getOutputBits()I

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
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->getOutputFormat()I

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
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->getOutputSampleRate()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getPlayingUriMediaInfo()Lcom/hiby/music/sdk/MediaInfo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-static {v0}, Lcom/hiby/music/sdk/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "iso"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaMetaProvider;->getIsoMetaInfo(Ljava/lang/String;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentPlayingUriIndex:I

    .line 26
    .line 27
    add-int/lit8 v1, v1, -0x1

    .line 28
    .line 29
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/hiby/music/sdk/MediaInfo;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    :goto_0
    return-object v0
.end method

.method public getPosition()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->native_position()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getRender(I)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 8
    .line 9
    return-object p1
.end method

.method public getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mState:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUsbDefaultVolume(I)I
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mediarendermanager"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "USB_DEFAULT_VOLUME"

    .line 13
    .line 14
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public getWakeLock()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mWakeLock:Landroid/os/PowerManager$WakeLock;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "power"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroid/os/PowerManager;

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v2, 0x1

    .line 32
    invoke-virtual {v0, v2, v1}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mWakeLock:Landroid/os/PowerManager$WakeLock;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-virtual {v0, v1}, Landroid/os/PowerManager$WakeLock;->setReferenceCounted(Z)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mWakeLock:Landroid/os/PowerManager$WakeLock;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->acquire()V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method public initRender(ZLcom/hiby/music/sdk/MediaPlayer$RenderInitListener;)V
    .locals 2

    .line 1
    iput-object p2, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenderInitListener:Lcom/hiby/music/sdk/MediaPlayer$RenderInitListener;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->isPlaying()Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-nez p2, :cond_1

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->updateRender()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p1, Landroid/os/Handler;

    .line 16
    .line 17
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance p2, Lcom/hiby/music/sdk/a;

    .line 21
    .line 22
    invoke-direct {p2, p0}, Lcom/hiby/music/sdk/a;-><init>(Lcom/hiby/music/sdk/MediaPlayer;)V

    .line 23
    .line 24
    .line 25
    const-wide/16 v0, 0x7d0

    .line 26
    .line 27
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    return-void
.end method

.method public isBlueToothA2DPConnected()Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const/4 v2, 0x2

    .line 7
    invoke-virtual {v1, v2}, Landroid/bluetooth/BluetoothAdapter;->getProfileConnectionState(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 16
    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v3, "tag-n debug 7-28 isBlueToothHeadsetConnected()  "

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :catch_0
    move-exception v1

    .line 39
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 40
    .line 41
    const-string v3, "tag-n debug 7-28 isBlueToothHeadsetConnected() false "

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 47
    .line 48
    .line 49
    :goto_1
    return v0
.end method

.method public isBulkRender()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentMediaRender:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0xe6

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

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
    return v0
.end method

.method public isDacChangeRender()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->isChangeRender:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPlaying()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mState:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public isPlayingOrpreparing()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mState:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PREPARING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method public isSupportHiByMmqDevice(Landroid/hardware/usb/UsbDevice;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    sget-object p1, Lcom/hiby/music/sdk/MediaPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 5
    .line 6
    const-string v1, "isSupportHiByMmqDevice 1"

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/16 v2, 0x32bb

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    if-ne v1, v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x4

    .line 26
    if-ne v1, v2, :cond_1

    .line 27
    .line 28
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 29
    .line 30
    new-instance v1, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v2, "isSupportHiByMmqDevice 2"

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return v3

    .line 55
    :cond_1
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductName()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductName()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const-string v2, "HiBy FC"

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_2

    .line 72
    .line 73
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 74
    .line 75
    new-instance v1, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v2, "isSupportHiByMmqDevice 3"

    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v2, "--"

    .line 93
    .line 94
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    return v3

    .line 112
    :cond_2
    return v0
.end method

.method public isUACRenderEnable()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenders:Landroid/util/SparseArray;

    .line 2
    .line 3
    const/16 v1, 0xe3

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_0
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isEnable()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public isUSbInsert()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mIsUSbInsert:Z

    .line 2
    .line 3
    return v0
.end method

.method public isUatRender()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentMediaRender:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0xe8

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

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
    return v0
.end method

.method public isUsbDac()Z
    .locals 2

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
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/16 v1, 0xe3

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public isUsbRender()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentMediaRender:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0xe3

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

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
    return v0
.end method

.method public magicRenderAvail()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mMagicEnable:Z

    .line 3
    .line 4
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer;->selectRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public magicRenderUnavail()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mMagicEnable:Z

    .line 3
    .line 4
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer;->selectRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public notifyRenderInitCompleted()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenderInitListener:Lcom/hiby/music/sdk/MediaPlayer$RenderInitListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/hiby/music/sdk/MediaPlayer$RenderInitListener;->onRenderInitCompleted()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mRenderInitListener:Lcom/hiby/music/sdk/MediaPlayer$RenderInitListener;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public notifyUsbHidDeviceConnected(Landroid/hardware/usb/UsbDevice;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "notifyUsbHidDeviceConnected: device\uff1a "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "MediaPlayer"

    .line 19
    .line 20
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->usbHidList:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;

    .line 40
    .line 41
    invoke-interface {v1, p1}, Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;->onUsbHidDeviceAttached(Landroid/hardware/usb/UsbDevice;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    return-void
.end method

.method public notifyUsbHidDeviceDisconnected()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->usbHidList:Ljava/util/List;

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
    check-cast v1, Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;->onUsbdDeviceDetached()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public pause()V
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "tag-n debug 6-2 MediaPlayer pause \u8001\u5316\u6d4b\u8bd5"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ljava/lang/Exception;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/Exception;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mPlayer:Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

    .line 21
    .line 22
    invoke-interface {v0}, Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;->pause()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->isPlaying()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer;->notifyStatusChange(Z)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Ljava/lang/Exception;

    .line 33
    .line 34
    const-string v1, "###Player pause, mediaPlayer pause"

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public play(Ljava/lang/String;)I
    .locals 8

    .line 2
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentPlayingUri:Ljava/lang/String;

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentPlayingUriIndex:I

    .line 4
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer;->mPlayer:Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, -0x1

    const/4 v5, 0x0

    move-object v2, p1

    invoke-interface/range {v1 .. v7}, Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;->play(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Lcom/hiby/music/sdk/SmartAv;->nativeErr2JavaErr(I)I

    move-result p1

    return p1
.end method

.method public play(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)I
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mPlayer:Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move-object v5, p5

    move-object v6, p6

    invoke-interface/range {v0 .. v6}, Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;->play(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Lcom/hiby/music/sdk/SmartAv;->nativeErr2JavaErr(I)I

    move-result p1

    return p1
.end method

.method public playAsync(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mPlayThread:Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move-object v6, p6

    .line 9
    invoke-virtual/range {v0 .. v6}, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;->requestPlay(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public regeristerUsbHiDDevicesConnectedLisenter(Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->usbHidList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->usbHidList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public releaseWakeLock()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mWakeLock:Landroid/os/PowerManager$WakeLock;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    const-string v1, "releaseWakeLock"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mWakeLock:Landroid/os/PowerManager$WakeLock;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mWakeLock:Landroid/os/PowerManager$WakeLock;

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public removeMediaEventListener(Lcom/hiby/music/sdk/MediaPlayer$MediaEventListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mMediaEventListenerList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeMusicChangeLisenner(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->lisenerArrayList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->lisenerArrayList:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->lisenerArrayList:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public replayGain(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 4
    .line 5
    const-string p2, "replayGain path can\'t null ! ##"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    if-nez p2, :cond_1

    .line 12
    .line 13
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 14
    .line 15
    const-string p2, "replayGain type can\'t null ! ##"

    .line 16
    .line 17
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1, p2, p3}, Lcom/hiby/music/sdk/SmartAv;->replayGain(Ljava/lang/String;Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public resume()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/Exception;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/Exception;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mPlayer:Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;->resume()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->isPlaying()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer;->notifyStatusChange(Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public seek(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer;->notifyDragchange()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mPlayer:Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;->seek(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public selectDevice(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->selectDevice(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setCurVolLevel(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentMediaRender:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->setCurVolLevel(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setDsdMode(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->setDsdMode(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setEqEnable(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->setEqEnable(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setEqGains(Ljava/lang/String;[F)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/sdk/SmartAv;->setEqGains(Ljava/lang/String;[F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setEqMode(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->setEqMode(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;I)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    check-cast p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;

    .line 6
    .line 7
    if-eqz p2, :cond_2

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p2, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p2, v0, :cond_0

    .line 14
    .line 15
    sget-object p1, Lcom/hiby/music/sdk/MediaPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "setForceUseVolCtl unknown mode "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 39
    .line 40
    invoke-virtual {p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 p2, 0x0

    .line 51
    invoke-virtual {p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;)V

    .line 52
    .line 53
    .line 54
    :cond_3
    :goto_0
    return-void
.end method

.method public setGetUriImpl(Lcom/hiby/music/sdk/MediaPlayer$IGetUri;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer;->getUriImpl:Lcom/hiby/music/sdk/MediaPlayer$IGetUri;

    .line 2
    .line 3
    return-void
.end method

.method public setLiveMode(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/sdk/MediaPlayer;->liveMode:Z

    .line 2
    .line 3
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->setLiveMode(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setMSebData(Ljava/lang/String;I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setOnUsbListener(Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer;->onUsbListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;

    .line 2
    .line 3
    return-void
.end method

.method public setOnUsbPreparedListener(Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer;->onUsbPreparedListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;

    .line 2
    .line 3
    return-void
.end method

.method public setPlayMusicChangeLisener(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->lisenerArrayList:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->lisenerArrayList:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->lisenerArrayList:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setRequestPathChanged()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "request_path_changed"

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setSpdifDevice(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->setSpdifDevice(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setSpdifOutputMode(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->setSpdifOutputMode(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setUacBusSpeed(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setUacBusSpeed(I)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setUacDsdCompensate(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setUacDsdCompensate(I)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setUacMaxDsdSampleRate(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setUacMaxDsdSampleRate(I)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setUacResetAlt(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setResetAlt(I)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setUacSampleBit(IZ)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setSampleBits(I)I

    .line 6
    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->setRequestPathChanged()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setUacWorkMode(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setUacWorkMode(I)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setUsbDefaultVolume(I)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->change100To128Volume(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "mediarendermanager"

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "USB_DEFAULT_VOLUME"

    .line 21
    .line 22
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 23
    .line 24
    .line 25
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public spdifOutputMode()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->spdifOutputMode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public stop()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/Exception;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/Exception;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mPlayer:Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;->stop()V

    .line 16
    .line 17
    .line 18
    new-instance v0, Ljava/lang/Exception;

    .line 19
    .line 20
    const-string v1, "###Player stop, mediaPlayer stop"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public stopNow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mPlayer:Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;->stopNow()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public unregesisterUsbHiDDevicesConnectedLisenter(Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->usbHidList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updateRender()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer;->selectRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public volDown()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentMediaRender:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->volDown()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public volUp()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer;->mCurrentMediaRender:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->volUp()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
