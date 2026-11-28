.class public Lcom/auraudio/music/tools/APPSettingTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/APPSettingTool$SettingsValueChangeContentObserver;,
        Lcom/auraudio/music/tools/APPSettingTool$ThemeChangeContentObserver;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "APPSettingTool"

.field private static audioBecomingNoisyIntentReceiver:Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver; = null

.field private static bluetoothConnectStateReceiver:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver; = null

.field private static exitReceiver:Lcom/auraudio/music/broadcast/ExitReceiver; = null

.field private static initHasFilePermission:Z = false

.field private static isClickOtherSong:Z = false

.field private static isInit:Z = false

.field private static mContentOb:Lcom/auraudio/music/tools/APPSettingTool$SettingsValueChangeContentObserver;

.field private static mContext:Landroid/content/Context;

.field private static mPlayModeChangeBroadcastReceiver:Lcom/auraudio/music/broadcast/PlayModeChangeBroadcastReceiver;

.field private static mThemeContentOb:Lcom/auraudio/music/tools/APPSettingTool$ThemeChangeContentObserver;

.field private static final metaGetCallback:Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

.field private static startTime:J

.field private static totalPlayTime:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/APPSettingTool$4;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/tools/APPSettingTool$4;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/tools/APPSettingTool;->metaGetCallback:Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/hiby/music/sdk/MediaInfo;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/APPSettingTool;->lambda$init$1(Lcom/hiby/music/sdk/MediaInfo;)Z

    move-result p0

    return p0
.end method

.method public static synthetic access$000()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/APPSettingTool;->isClickOtherSong:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$102(Z)Z
    .locals 0

    .line 1
    sput-boolean p0, Lcom/auraudio/music/tools/APPSettingTool;->isClickOtherSong:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$202(J)J
    .locals 0

    .line 1
    sput-wide p0, Lcom/auraudio/music/tools/APPSettingTool;->startTime:J

    .line 2
    .line 3
    return-wide p0
.end method

.method public static synthetic access$300()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->updatePlayTime()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->notifyPlayStateForR4Eva()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LF5/c;ZZ)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/tools/APPSettingTool;->lambda$initCoverAndLrcDataSources$9(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LF5/c;ZZ)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->lambda$initCoverAndLrcDataSources$10()V

    return-void
.end method

.method public static synthetic d()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->lambda$init$4()V

    return-void
.end method

.method public static synthetic e([JZ)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/APPSettingTool;->lambda$initUsbAudioVolLockForMMQ$11([JZ)V

    return-void
.end method

.method public static synthetic f()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->lambda$init$0()V

    return-void
.end method

.method public static synthetic g()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->lambda$init$2()V

    return-void
.end method

.method public static synthetic h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LF5/c;ZZZ)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/auraudio/music/tools/APPSettingTool;->lambda$initCoverAndLrcDataSources$8(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LF5/c;ZZZ)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(LM5/g;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/APPSettingTool;->lambda$loadPluginDataSourceOfPrefabs$5(LM5/g;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static init(Landroid/media/browse/MediaBrowser;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/auraudio/music/tools/APPSettingTool;->isInit:Z

    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initSDK()V

    .line 13
    .line 14
    .line 15
    const-string v1, "APP"

    .line 16
    .line 17
    invoke-static {v1}, Lcom/hiby/music/sdk/uat/SmartUAT;->setProductName(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lcom/auraudio/music/tools/UsbDeviceService;->updateSupportSony()V

    .line 25
    .line 26
    .line 27
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 28
    .line 29
    invoke-static {v1}, LF5/b;->m(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    new-instance v1, Lcom/auraudio/music/tools/h;

    .line 33
    .line 34
    invoke-direct {v1}, Lcom/auraudio/music/tools/h;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-static {v1}, LF5/b;->s(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {v1}, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initSetting()V

    .line 46
    .line 47
    .line 48
    new-instance v1, Lcom/auraudio/music/tools/APPSettingTool$1;

    .line 49
    .line 50
    invoke-direct {v1}, Lcom/auraudio/music/tools/APPSettingTool$1;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-static {v1}, LLa/a;->k0(Lra/g;)V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initRoonServer()V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->startDownloadService()V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lcom/hiby/music/sdk/meta/MetaGetter;->getInstance()Lcom/hiby/music/sdk/meta/MetaGetter;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    new-instance v2, Lcom/auraudio/music/tools/i;

    .line 67
    .line 68
    invoke-direct {v2}, Lcom/auraudio/music/tools/i;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v2}, Lcom/hiby/music/sdk/meta/MetaGetter;->init(Lcom/hiby/music/sdk/meta/MetaGetter$IPersists;)V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lcom/hiby/music/sdk/meta/MetaGetter;->getInstance()Lcom/hiby/music/sdk/meta/MetaGetter;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    sget-object v2, Lcom/auraudio/music/tools/APPSettingTool;->metaGetCallback:Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Lcom/hiby/music/sdk/meta/MetaGetter;->addMetaGetCallback(Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;)V

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->isSambaEnabled()Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_0

    .line 88
    .line 89
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initFileServerForSmb()V

    .line 90
    .line 91
    .line 92
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_1

    .line 97
    .line 98
    invoke-static {}, LE5/o;->p()LE5/o;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v1}, LE5/o;->q()V

    .line 103
    .line 104
    .line 105
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initDownloader()V

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initPrivateCloud()V

    .line 109
    .line 110
    .line 111
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initCoverAndLrcDataSources()V

    .line 112
    .line 113
    .line 114
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initMusicWidgetProvider()V

    .line 115
    .line 116
    .line 117
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initMediaAndBluetoohReceiver()V

    .line 118
    .line 119
    .line 120
    const/4 v1, 0x0

    .line 121
    if-nez p0, :cond_2

    .line 122
    .line 123
    new-instance p0, Landroid/media/browse/MediaBrowser;

    .line 124
    .line 125
    new-instance v2, Landroid/content/ComponentName;

    .line 126
    .line 127
    const-class v3, Lcom/auraudio/music/service/HiByMusicService;

    .line 128
    .line 129
    invoke-direct {v2, v0, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 130
    .line 131
    .line 132
    new-instance v3, Landroid/media/browse/MediaBrowser$ConnectionCallback;

    .line 133
    .line 134
    invoke-direct {v3}, Landroid/media/browse/MediaBrowser$ConnectionCallback;-><init>()V

    .line 135
    .line 136
    .line 137
    invoke-direct {p0, v0, v2, v3, v1}, Landroid/media/browse/MediaBrowser;-><init>(Landroid/content/Context;Landroid/content/ComponentName;Landroid/media/browse/MediaBrowser$ConnectionCallback;Landroid/os/Bundle;)V

    .line 138
    .line 139
    .line 140
    :cond_2
    invoke-virtual {p0}, Landroid/media/browse/MediaBrowser;->isConnected()Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-nez v0, :cond_3

    .line 145
    .line 146
    invoke-virtual {p0}, Landroid/media/browse/MediaBrowser;->connect()V

    .line 147
    .line 148
    .line 149
    :cond_3
    sget-object p0, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 150
    .line 151
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    new-instance v0, Landroid/content/Intent;

    .line 156
    .line 157
    const-string v2, "com.auraudio.music.serviceinit"

    .line 158
    .line 159
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 163
    .line 164
    .line 165
    invoke-static {}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->hasFilePermission()Z

    .line 166
    .line 167
    .line 168
    move-result p0

    .line 169
    sput-boolean p0, Lcom/auraudio/music/tools/APPSettingTool;->initHasFilePermission:Z

    .line 170
    .line 171
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    invoke-virtual {p0}, Lcom/auraudio/music/qr/QrManager;->init()V

    .line 176
    .line 177
    .line 178
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->updateMusicWidget()V

    .line 179
    .line 180
    .line 181
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    invoke-static {p0}, LY4/b;->c(Landroid/content/Context;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 186
    .line 187
    .line 188
    goto :goto_0

    .line 189
    :catch_0
    move-exception p0

    .line 190
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 191
    .line 192
    .line 193
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    invoke-static {p0, v1}, Lio/objectbox/BoxStore;->p0(Ljava/lang/Object;Ljava/lang/String;)Z

    .line 198
    .line 199
    .line 200
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    invoke-static {p0}, LY4/b;->c(Landroid/content/Context;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 205
    .line 206
    .line 207
    goto :goto_0

    .line 208
    :catch_1
    move-exception p0

    .line 209
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 210
    .line 211
    .line 212
    :goto_0
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    new-instance v0, Lcom/auraudio/music/tools/APPSettingTool$2;

    .line 217
    .line 218
    invoke-direct {v0}, Lcom/auraudio/music/tools/APPSettingTool$2;-><init>()V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/DatabaseImpl;->setDataImpl(Lcom/hiby/music/sdk/DatabaseImpl$IData;)V

    .line 222
    .line 223
    .line 224
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 225
    .line 226
    .line 227
    new-instance p0, Lcom/auraudio/music/tools/j;

    .line 228
    .line 229
    invoke-direct {p0}, Lcom/auraudio/music/tools/j;-><init>()V

    .line 230
    .line 231
    .line 232
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->setOnScanListener(Lcom/hiby/music/smartlink/server/JNIManager$OnScanListener;)V

    .line 233
    .line 234
    .line 235
    invoke-static {}, LN6/K;->m()LN6/K;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    invoke-virtual {p0}, LN6/K;->o()V

    .line 240
    .line 241
    .line 242
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->isEnableDLNAFileService()Z

    .line 243
    .line 244
    .line 245
    move-result p0

    .line 246
    if-eqz p0, :cond_4

    .line 247
    .line 248
    new-instance p0, Ljava/lang/Thread;

    .line 249
    .line 250
    new-instance v0, Lcom/auraudio/music/tools/k;

    .line 251
    .line 252
    invoke-direct {v0}, Lcom/auraudio/music/tools/k;-><init>()V

    .line 253
    .line 254
    .line 255
    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 259
    .line 260
    .line 261
    :cond_4
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->isEnableBTService()Z

    .line 262
    .line 263
    .line 264
    move-result p0

    .line 265
    if-eqz p0, :cond_5

    .line 266
    .line 267
    new-instance p0, Ljava/lang/Thread;

    .line 268
    .line 269
    new-instance v0, Lcom/auraudio/music/tools/l;

    .line 270
    .line 271
    invoke-direct {v0}, Lcom/auraudio/music/tools/l;-><init>()V

    .line 272
    .line 273
    .line 274
    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 278
    .line 279
    .line 280
    :cond_5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 281
    .line 282
    .line 283
    move-result-object p0

    .line 284
    invoke-static {p0}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/tools/HiddenFoldersStorage;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    invoke-virtual {p0}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->initialDefaultData()V

    .line 289
    .line 290
    .line 291
    return-void
.end method

.method private static initCoverAndLrcDataSources()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/tools/m;

    .line 4
    .line 5
    invoke-direct {v1}, Lcom/auraudio/music/tools/m;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private static initD2PSampleRate()V
    .locals 6

    .line 1
    const-string v0, "DSD256"

    .line 2
    .line 3
    const-string v1, "DSD512"

    .line 4
    .line 5
    const-string v2, "DSD64"

    .line 6
    .line 7
    const-string v3, "DSD128"

    .line 8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    const/4 v2, 0x4

    .line 15
    if-ge v1, v2, :cond_0

    .line 16
    .line 17
    aget-object v2, v0, v1

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    sget-object v4, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 24
    .line 25
    const v5, 0x15888

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3, v2, v4, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    const-string v4, "DSD"

    .line 33
    .line 34
    const-string v5, ""

    .line 35
    .line 36
    invoke-virtual {v2, v4, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const v4, 0xac44

    .line 45
    .line 46
    .line 47
    mul-int v2, v2, v4

    .line 48
    .line 49
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v4, v2, v3}, Lcom/hiby/music/sdk/SmartAv;->native_setDsd2pcmSampleRate(II)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    return-void
.end method

.method private static initDownloader()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->getInstance()Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;->newBuilder()Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x1

    .line 12
    invoke-virtual {v2, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->setDatabaseEnabled(Z)Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const/16 v3, 0x7530

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->setReadTimeout(I)Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->setConnectTimeout(I)Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-wide/32 v3, 0x12c00000

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v3, v4}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->setFreeSpaceLimit(J)Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-virtual {v2, v3}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->setDebug(Z)Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig$Builder;->build()Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/dingfang/libdownload/Downloader;->initialize(Landroid/content/Context;Lcom/auraudio/music/dingfang/libdownload/Downloader$DownloaderConfig;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method private static initFileServerForSmb()V
    .locals 4

    .line 1
    sget v0, Lcom/hiby/music/sdk/net/http/server/ServerConfig;->PORT:I

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/tools/APPSettingTool$7;

    .line 4
    .line 5
    invoke-direct {v1}, Lcom/auraudio/music/tools/APPSettingTool$7;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {v0, v1, v3, v2}, Lcom/hiby/music/sdk/net/http/server/nano/FileServer;->start(ILjava/util/List;Ljava/lang/String;Ljava/util/Map;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static initHeadsetReceiver()V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->isHasBlueToothPermission(Landroid/content/Context;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-string v3, "isUsbConnected"

    .line 27
    .line 28
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 33
    .line 34
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v1, "android.media.AUDIO_BECOMING_NOISY"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v1, "broadcast_headset"

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const-string v1, "android.media.CARD_CHANGED_ACTION"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-string v1, "stop_play_music_from_windomanger"

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->audioBecomingNoisyIntentReceiver:Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;

    .line 58
    .line 59
    if-nez v1, :cond_1

    .line 60
    .line 61
    new-instance v1, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;

    .line 62
    .line 63
    invoke-direct {v1}, Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;-><init>()V

    .line 64
    .line 65
    .line 66
    sput-object v1, Lcom/auraudio/music/tools/APPSettingTool;->audioBecomingNoisyIntentReceiver:Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;

    .line 67
    .line 68
    :cond_1
    :try_start_0
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 69
    .line 70
    sget-object v2, Lcom/auraudio/music/tools/APPSettingTool;->audioBecomingNoisyIntentReceiver:Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;

    .line 71
    .line 72
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :catchall_0
    move-exception v0

    .line 77
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    :goto_0
    return-void
.end method

.method public static initListenerSetting()V
    .locals 4

    .line 1
    const-string v0, "APPSettingTool"

    .line 2
    .line 3
    const-string v1, "initListenerSetting: "

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isSupportVersionChange()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/tools/APPSettingTool$SettingsValueChangeContentObserver;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/auraudio/music/tools/APPSettingTool$SettingsValueChangeContentObserver;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mContentOb:Lcom/auraudio/music/tools/APPSettingTool$SettingsValueChangeContentObserver;

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v2, "device_provisioned"

    .line 31
    .line 32
    invoke-static {v2}, Landroid/provider/Settings$Global;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    sget-object v3, Lcom/auraudio/music/tools/APPSettingTool;->mContentOb:Lcom/auraudio/music/tools/APPSettingTool$SettingsValueChangeContentObserver;

    .line 37
    .line 38
    invoke-virtual {v0, v2, v1, v3}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->K()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    new-instance v0, Lcom/auraudio/music/tools/APPSettingTool$ThemeChangeContentObserver;

    .line 48
    .line 49
    invoke-direct {v0}, Lcom/auraudio/music/tools/APPSettingTool$ThemeChangeContentObserver;-><init>()V

    .line 50
    .line 51
    .line 52
    sput-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mThemeContentOb:Lcom/auraudio/music/tools/APPSettingTool$ThemeChangeContentObserver;

    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v2, "device_theme"

    .line 63
    .line 64
    invoke-static {v2}, Landroid/provider/Settings$Global;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    sget-object v3, Lcom/auraudio/music/tools/APPSettingTool;->mThemeContentOb:Lcom/auraudio/music/tools/APPSettingTool$ThemeChangeContentObserver;

    .line 69
    .line 70
    invoke-virtual {v0, v2, v1, v3}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isSupportVersionChange()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    new-instance v0, Landroid/content/IntentFilter;

    .line 80
    .line 81
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v1, "android.intent.action.LOCALE_CHANGED"

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string v1, "kill_self_for_to_disable_play"

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->exitReceiver:Lcom/auraudio/music/broadcast/ExitReceiver;

    .line 95
    .line 96
    if-nez v1, :cond_2

    .line 97
    .line 98
    new-instance v1, Lcom/auraudio/music/broadcast/ExitReceiver;

    .line 99
    .line 100
    invoke-direct {v1}, Lcom/auraudio/music/broadcast/ExitReceiver;-><init>()V

    .line 101
    .line 102
    .line 103
    sput-object v1, Lcom/auraudio/music/tools/APPSettingTool;->exitReceiver:Lcom/auraudio/music/broadcast/ExitReceiver;

    .line 104
    .line 105
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    sget-object v2, Lcom/auraudio/music/tools/APPSettingTool;->exitReceiver:Lcom/auraudio/music/broadcast/ExitReceiver;

    .line 110
    .line 111
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 112
    .line 113
    .line 114
    :cond_3
    return-void
.end method

.method private static initMediaAndBluetoohReceiver()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initHeadsetReceiver()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/IntentFilter;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->isHibyAudioDevice()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const-string v1, "android.bluetooth.adapter.action.STATE_CHANGED"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->bluetoothConnectStateReceiver:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;

    .line 31
    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    new-instance v1, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;

    .line 35
    .line 36
    invoke-direct {v1}, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;-><init>()V

    .line 37
    .line 38
    .line 39
    sput-object v1, Lcom/auraudio/music/tools/APPSettingTool;->bluetoothConnectStateReceiver:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;

    .line 40
    .line 41
    :cond_1
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 42
    .line 43
    sget-object v2, Lcom/auraudio/music/tools/APPSettingTool;->bluetoothConnectStateReceiver:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;

    .line 44
    .line 45
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 46
    .line 47
    .line 48
    sget-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mPlayModeChangeBroadcastReceiver:Lcom/auraudio/music/broadcast/PlayModeChangeBroadcastReceiver;

    .line 49
    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    new-instance v0, Lcom/auraudio/music/broadcast/PlayModeChangeBroadcastReceiver;

    .line 53
    .line 54
    invoke-direct {v0}, Lcom/auraudio/music/broadcast/PlayModeChangeBroadcastReceiver;-><init>()V

    .line 55
    .line 56
    .line 57
    sput-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mPlayModeChangeBroadcastReceiver:Lcom/auraudio/music/broadcast/PlayModeChangeBroadcastReceiver;

    .line 58
    .line 59
    :cond_2
    sget-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 60
    .line 61
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->mPlayModeChangeBroadcastReceiver:Lcom/auraudio/music/broadcast/PlayModeChangeBroadcastReceiver;

    .line 62
    .line 63
    new-instance v2, Landroid/content/IntentFilter;

    .line 64
    .line 65
    const-string v3, "change_app_play_mode_from_windomanger"

    .line 66
    .line 67
    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v0, v1, v2}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method private static initMusicWidgetProvider()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/auraudio/music/tools/APPSettingTool$8;

    .line 12
    .line 13
    invoke-direct {v1}, Lcom/auraudio/music/tools/APPSettingTool$8;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private static initPeq()V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "PEQ_ISOPEN"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 15
    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v4, "tag -n initPeq ....="

    .line 22
    .line 23
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedPEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const-string v2, "KEY_PEQ"

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v4, Lcom/auraudio/music/tools/APPSettingTool$6;

    .line 57
    .line 58
    invoke-direct {v4}, Lcom/auraudio/music/tools/APPSettingTool$6;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v2, v0, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 66
    .line 67
    if-nez v0, :cond_0

    .line 68
    .line 69
    return-void

    .line 70
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const-string v2, "enable"

    .line 75
    .line 76
    const/4 v4, 0x1

    .line 77
    invoke-virtual {v1, v2, v4}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 78
    .line 79
    .line 80
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    const-string v2, "preamp"

    .line 85
    .line 86
    iget-wide v5, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 87
    .line 88
    double-to-float v5, v5

    .line 89
    invoke-virtual {v1, v2, v5}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 90
    .line 91
    .line 92
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    const-string v2, "en_preamp"

    .line 97
    .line 98
    invoke-virtual {v1, v2, v4}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    iget-object v0, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 102
    .line 103
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    if-eqz v1, :cond_2

    .line 112
    .line 113
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    check-cast v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 118
    .line 119
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    const-string v4, "index"

    .line 124
    .line 125
    add-int/lit8 v5, v3, 0x1

    .line 126
    .line 127
    invoke-virtual {v2, v4, v3}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 128
    .line 129
    .line 130
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    const-string v3, "on"

    .line 135
    .line 136
    iget v4, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 137
    .line 138
    invoke-virtual {v2, v3, v4}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 139
    .line 140
    .line 141
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    const-string v3, "freq"

    .line 146
    .line 147
    iget-wide v6, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 148
    .line 149
    double-to-float v4, v6

    .line 150
    invoke-virtual {v2, v3, v4}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 151
    .line 152
    .line 153
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    const-string v3, "Q"

    .line 158
    .line 159
    iget-wide v6, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 160
    .line 161
    double-to-float v4, v6

    .line 162
    invoke-virtual {v2, v3, v4}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 163
    .line 164
    .line 165
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    const-string v3, "boost"

    .line 170
    .line 171
    iget-wide v6, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 172
    .line 173
    double-to-float v4, v6

    .line 174
    invoke-virtual {v2, v3, v4}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 175
    .line 176
    .line 177
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    const-string v3, "mode"

    .line 182
    .line 183
    iget v1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 184
    .line 185
    invoke-virtual {v2, v3, v1}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 186
    .line 187
    .line 188
    move v3, v5

    .line 189
    goto :goto_0

    .line 190
    :catch_0
    move-exception v0

    .line 191
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 192
    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {v0, v3}, Lcom/hiby/music/sdk/MediaPlayer;->enablePeq(Z)V

    .line 200
    .line 201
    .line 202
    :cond_2
    :goto_1
    new-instance v0, Lcom/auraudio/music/tools/b;

    .line 203
    .line 204
    invoke-direct {v0}, Lcom/auraudio/music/tools/b;-><init>()V

    .line 205
    .line 206
    .line 207
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-virtual {v1, v0}, Lcom/auraudio/music/tools/MmqStateTools;->setOnMmqStateListener(Lcom/auraudio/music/tools/MmqStateTools$OnMmqStateListener;)V

    .line 212
    .line 213
    .line 214
    return-void
.end method

.method private static initPrivateCloud()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache;->setContext(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasCloud189()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->setContext(Landroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->setContext(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private static initRoonServer()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportRoonDevice()Z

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
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/hiby/music/roon/RoonServer;->initRoonServer(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    const-wide/16 v0, 0x1f4

    .line 17
    .line 18
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 19
    .line 20
    invoke-static {v0, v1, v2}, Lja/B;->timer(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {}, LNa/b;->d()Lja/J;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lcom/auraudio/music/tools/APPSettingTool$5;

    .line 33
    .line 34
    invoke-direct {v1}, Lcom/auraudio/music/tools/APPSettingTool$5;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method private static initSDK()V
    .locals 9

    .line 1
    const-string v0, "Cayin"

    .line 2
    .line 3
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportMaxSamplerateDevice()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const v1, 0xbb800

    .line 16
    .line 17
    .line 18
    if-lt v0, v1, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    const/4 v7, 0x3

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, -0x1

    .line 24
    const/4 v7, -0x1

    .line 25
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstanceWithoutCheckNull()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    sget-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    new-instance v8, Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;

    .line 34
    .line 35
    const v5, 0x7f080492

    .line 36
    .line 37
    .line 38
    const/4 v6, 0x1

    .line 39
    const/4 v2, 0x0

    .line 40
    const v3, 0x7f080492

    .line 41
    .line 42
    .line 43
    const v4, 0x7f080492

    .line 44
    .line 45
    .line 46
    move-object v1, v8

    .line 47
    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;-><init>(ZIIIZI)V

    .line 48
    .line 49
    .line 50
    invoke-static {v0, v8}, Lcom/auraudio/music/smartplayer/InitUtil;->init(Landroid/content/Context;Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->setsavemode()V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->setDop()V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lcom/auraudio/music/tools/NextToPlayManager;->getInstance()Lcom/auraudio/music/tools/NextToPlayManager;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lcom/auraudio/music/tools/NextToPlayManager;->init()V

    .line 64
    .line 65
    .line 66
    :cond_1
    return-void
.end method

.method private static initSetting()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->init_equalizer()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->init_mixer()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->init_MaxSamepleRate()V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->init_MmqMaxRate()V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->init_DsdMaxRate()V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initPeq()V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initUsbAudioVolLockForMMQ()V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->initD2PSampleRate()V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-static {v0}, LE5/r;->s(Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private static initUsbAudioVolLockForMMQ()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [J

    .line 3
    .line 4
    const-wide/16 v1, 0x0

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    aput-wide v1, v0, v3

    .line 8
    .line 9
    new-instance v1, Lcom/auraudio/music/tools/d;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lcom/auraudio/music/tools/d;-><init>([J)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MmqStateTools;->setOnMmqStateListener(Lcom/auraudio/music/tools/MmqStateTools$OnMmqStateListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private static init_DsdMaxRate()V
    .locals 5

    .line 1
    const-string v0, ","

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->getUnSupportDSDValue()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_1

    .line 12
    .line 13
    :try_start_0
    invoke-virtual {v1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    array-length v1, v0

    .line 24
    const/4 v2, 0x0

    .line 25
    :goto_0
    if-ge v2, v1, :cond_1

    .line 26
    .line 27
    aget-object v3, v0, v2

    .line 28
    .line 29
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v4, v3}, Lcom/hiby/music/sdk/SmartAv;->native_setDsdSampleRateSupport(I)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 v2, v2, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception v0

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1, v0}, Lcom/hiby/music/sdk/SmartAv;->native_setDsdSampleRateSupport(I)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    :goto_2
    return-void
.end method

.method private static init_MaxSamepleRate()V
    .locals 2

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportMaxSamplerateDevice()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0x5dc00

    .line 13
    .line 14
    .line 15
    if-ne v1, v0, :cond_1

    .line 16
    .line 17
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const v1, 0x1588800

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->native_setDsdSampleRateSupport(I)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const v1, 0x2b11000

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->native_setDsdSampleRateSupport(I)V

    .line 35
    .line 36
    .line 37
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportMaxSamplerateDevice()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->native_setMaxSampleRate(I)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private static init_MmqMaxRate()V
    .locals 1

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
    invoke-static {}, Lcom/hiby/music/sdk/Util;->updateDevicesMmqRate()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private static init_equalizer()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "equalizer"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqEnable(Z)V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 29
    .line 30
    const-string v2, "preset"

    .line 31
    .line 32
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/Util;->getprogress(ILandroid/content/Context;)[F

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqEnable(Z)V

    .line 57
    .line 58
    .line 59
    :goto_0
    return-void
.end method

.method private static init_mixer()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "Mseb_is_open"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 15
    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v4, "tag -n init_mixer ....="

    .line 22
    .line 23
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/tools/PeakingMixerTools;->getInstance()Lcom/auraudio/music/tools/PeakingMixerTools;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/PeakingMixerTools;->setMsebDataFromLocal(Landroid/content/Context;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0, v3}, Lcom/hiby/music/sdk/MediaPlayer;->enableMseb(Z)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method

.method private static isEnableBTService()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, "controllerBtEnable"

    .line 11
    .line 12
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method private static isEnableDLNAFileService()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, "dmcEnable"

    .line 11
    .line 12
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method public static isInit()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/APPSettingTool;->isInit:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isInitHasFilePermission()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/tools/APPSettingTool;->initHasFilePermission:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isMMqInvalid(Z)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    :try_start_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isVolCtrlEnable()Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDevice()Landroid/hardware/usb/UsbDevice;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {p0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->isSupportHiByMmqDevice(Landroid/hardware/usb/UsbDevice;)Z

    .line 41
    .line 42
    .line 43
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    if-eqz p0, :cond_0

    .line 45
    .line 46
    const/4 v0, 0x1

    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    :goto_0
    return v0
.end method

.method private static isSambaEnabled()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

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
    return v0
.end method

.method public static synthetic j(IJ)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/APPSettingTool;->lambda$saveMusicPlayTime$13(IJ)V

    return-void
.end method

.method public static synthetic k(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/APPSettingTool;->lambda$saveMusicRecord$12(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    return-void
.end method

.method public static synthetic l(Z)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/APPSettingTool;->lambda$initPeq$7(Z)V

    return-void
.end method

.method private static synthetic lambda$init$0()V
    .locals 0

    return-void
.end method

.method private static synthetic lambda$init$1(Lcom/hiby/music/sdk/MediaInfo;)Z
    .locals 4

    .line 1
    invoke-static {}, La5/f;->e()La5/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaInfo;->uri:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1, p0}, La5/f;->f(Ljava/lang/String;Lcom/hiby/music/sdk/MediaInfo;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    cmp-long p0, v0, v2

    .line 14
    .line 15
    if-lez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    :goto_0
    return p0
.end method

.method private static synthetic lambda$init$2()V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {}, La5/g;->f()La5/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, La5/g;->b()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->clearData()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method private static synthetic lambda$init$3()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/MediaServer;->getInstance()Lcom/auraudio/music/media/api/MediaServer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "."

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/media/api/MediaServer;->start(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static synthetic lambda$init$4()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->isHasBlueToothPermission(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const-string v3, "controllerBtEnable"

    .line 21
    .line 22
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->getInstance()Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->init()V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->getInstance()Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v1, Lcom/auraudio/music/tools/APPSettingTool$3;

    .line 38
    .line 39
    invoke-direct {v1}, Lcom/auraudio/music/tools/APPSettingTool$3;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->start(Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method private static synthetic lambda$initCoverAndLrcDataSources$10()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->loadPluginDataSourceOfPrefabs()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->loadPluginDataSourceOfUser()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, LF5/d;->f()LF5/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/auraudio/music/tools/e;

    .line 12
    .line 13
    invoke-direct {v1}, Lcom/auraudio/music/tools/e;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, LF5/d;->g(LF5/d$d;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, LF5/e;->f()LF5/e;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lcom/auraudio/music/tools/f;

    .line 24
    .line 25
    invoke-direct {v1}, Lcom/auraudio/music/tools/f;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, LF5/e;->g(LF5/e$f;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private static synthetic lambda$initCoverAndLrcDataSources$8(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LF5/c;ZZZ)Ljava/util/List;
    .locals 10

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference;->loadCoverDataSources(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 3
    const-string v2, "GCM"

    const-string v3, "MG"

    const-string v4, "WY"

    const-string v5, "KG"

    const-string v6, "BD"

    const-string v7, "AM"

    const/4 v8, 0x4

    const/4 v9, 0x3

    if-eqz p4, :cond_8

    if-eqz p3, :cond_8

    if-eqz p2, :cond_8

    .line 4
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_32

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 5
    iget-boolean p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->disabled:Z

    if-eqz p4, :cond_1

    goto :goto_0

    .line 6
    :cond_1
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v7, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    const/4 v0, 0x5

    if-eqz p4, :cond_2

    invoke-virtual {p1}, LF5/c;->b()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p4

    if-nez p4, :cond_2

    .line 7
    new-instance p3, LK5/b;

    invoke-virtual {p1}, LF5/c;->a()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v8}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    new-instance p3, LK5/b;

    invoke-virtual {p1}, LF5/c;->a()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    new-instance p3, LK5/b;

    invoke-virtual {p1}, LF5/c;->a()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 10
    :cond_2
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v6, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_3

    .line 11
    new-instance p3, LK5/f;

    invoke-virtual {p1}, LF5/c;->b()Ljava/lang/String;

    move-result-object p4

    invoke-direct {p3, p0, p4, v8}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    new-instance p3, LK5/f;

    invoke-virtual {p1}, LF5/c;->b()Ljava/lang/String;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    new-instance p3, LK5/f;

    invoke-virtual {p1}, LF5/c;->b()Ljava/lang/String;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 14
    :cond_3
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v5, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_4

    .line 15
    new-instance p3, LK5/l;

    invoke-virtual {p1}, LF5/c;->e()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v8}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    new-instance p3, LK5/l;

    invoke-virtual {p1}, LF5/c;->e()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    new-instance p3, LK5/l;

    invoke-virtual {p1}, LF5/c;->e()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 18
    :cond_4
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v4, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_5

    .line 19
    new-instance p3, LK5/p;

    invoke-virtual {p1}, LF5/c;->g()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v8}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 20
    new-instance p3, LK5/p;

    invoke-virtual {p1}, LF5/c;->g()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    new-instance p3, LK5/p;

    invoke-virtual {p1}, LF5/c;->g()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 22
    :cond_5
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_6

    .line 23
    new-instance p3, LK5/j;

    invoke-virtual {p1}, LF5/c;->d()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4}, LK5/j;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 24
    :cond_6
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_7

    .line 25
    new-instance p3, LK5/m;

    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v8}, LK5/m;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    new-instance p3, LK5/m;

    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/m;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    new-instance p3, LK5/m;

    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/m;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 28
    :cond_7
    invoke-static {}, LM5/b;->d()LM5/b;

    move-result-object p4

    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {p4, p3}, LM5/b;->b(Ljava/lang/String;)LM5/g;

    move-result-object p3

    if-eqz p3, :cond_0

    .line 29
    new-instance p4, LM5/e;

    invoke-direct {p4, p3, p0}, LM5/e;-><init>(LM5/g;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    invoke-interface {v1, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_8
    if-eqz p4, :cond_10

    if-eqz p3, :cond_10

    .line 30
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_9
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_32

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 31
    iget-boolean p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->disabled:Z

    if-eqz p4, :cond_a

    goto :goto_1

    .line 32
    :cond_a
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v7, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_b

    .line 33
    new-instance p3, LK5/b;

    invoke-virtual {p1}, LF5/c;->a()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v8}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    new-instance p3, LK5/b;

    invoke-virtual {p1}, LF5/c;->a()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 35
    :cond_b
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v6, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_c

    .line 36
    new-instance p3, LK5/f;

    invoke-virtual {p1}, LF5/c;->b()Ljava/lang/String;

    move-result-object p4

    invoke-direct {p3, p0, p4, v8}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    new-instance p3, LK5/f;

    invoke-virtual {p1}, LF5/c;->b()Ljava/lang/String;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 38
    :cond_c
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v5, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_d

    .line 39
    new-instance p3, LK5/l;

    invoke-virtual {p1}, LF5/c;->e()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v8}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 40
    new-instance p3, LK5/l;

    invoke-virtual {p1}, LF5/c;->e()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 41
    :cond_d
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v4, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_e

    .line 42
    new-instance p3, LK5/p;

    invoke-virtual {p1}, LF5/c;->g()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v8}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    new-instance p3, LK5/p;

    invoke-virtual {p1}, LF5/c;->g()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    .line 44
    :cond_e
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_f

    .line 45
    new-instance p3, LK5/m;

    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v8}, LK5/m;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    new-instance p3, LK5/m;

    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/m;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    .line 47
    :cond_f
    invoke-static {}, LM5/b;->d()LM5/b;

    move-result-object p4

    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {p4, p3}, LM5/b;->b(Ljava/lang/String;)LM5/g;

    move-result-object p3

    if-eqz p3, :cond_9

    .line 48
    new-instance p4, LM5/e;

    invoke-direct {p4, p3, p0}, LM5/e;-><init>(LM5/g;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    invoke-interface {v1, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :cond_10
    if-eqz p4, :cond_18

    .line 49
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_11
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_32

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 50
    iget-boolean p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->disabled:Z

    if-eqz p4, :cond_12

    goto :goto_2

    .line 51
    :cond_12
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v7, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_13

    .line 52
    new-instance p3, LK5/b;

    invoke-virtual {p1}, LF5/c;->a()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 53
    :cond_13
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v6, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_14

    .line 54
    new-instance p3, LK5/f;

    invoke-virtual {p1}, LF5/c;->b()Ljava/lang/String;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 55
    :cond_14
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v5, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_15

    .line 56
    new-instance p3, LK5/l;

    invoke-virtual {p1}, LF5/c;->e()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 57
    :cond_15
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v4, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_16

    .line 58
    new-instance p3, LK5/p;

    invoke-virtual {p1}, LF5/c;->g()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 59
    :cond_16
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_17

    .line 60
    new-instance p3, LK5/m;

    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v9}, LK5/m;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 61
    :cond_17
    invoke-static {}, LM5/b;->d()LM5/b;

    move-result-object p4

    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {p4, p3}, LM5/b;->b(Ljava/lang/String;)LM5/g;

    move-result-object p3

    if-eqz p3, :cond_11

    .line 62
    new-instance p4, LM5/e;

    invoke-direct {p4, p3, p0}, LM5/e;-><init>(LM5/g;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    invoke-interface {v1, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_2

    :cond_18
    if-eqz p3, :cond_21

    if-eqz p2, :cond_21

    .line 63
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_19
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_32

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 64
    iget-boolean p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->disabled:Z

    if-eqz p4, :cond_1a

    goto :goto_3

    .line 65
    :cond_1a
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v7, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    const/4 v0, 0x6

    if-eqz p4, :cond_1b

    .line 66
    new-instance p3, LK5/b;

    invoke-virtual {p1}, LF5/c;->a()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 67
    :cond_1b
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v6, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_1c

    .line 68
    new-instance p3, LK5/f;

    invoke-virtual {p1}, LF5/c;->b()Ljava/lang/String;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 69
    :cond_1c
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v5, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_1d

    .line 70
    new-instance p3, LK5/l;

    invoke-virtual {p1}, LF5/c;->e()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 71
    :cond_1d
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v4, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_1e

    .line 72
    new-instance p3, LK5/p;

    invoke-virtual {p1}, LF5/c;->g()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 73
    :cond_1e
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_1f

    .line 74
    new-instance p3, LK5/j;

    invoke-virtual {p1}, LF5/c;->d()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4}, LK5/j;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 75
    :cond_1f
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_20

    .line 76
    new-instance p3, LK5/m;

    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/m;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_3

    .line 77
    :cond_20
    invoke-static {}, LM5/b;->d()LM5/b;

    move-result-object p4

    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {p4, p3}, LM5/b;->b(Ljava/lang/String;)LM5/g;

    move-result-object p3

    if-eqz p3, :cond_19

    .line 78
    new-instance p4, LM5/e;

    invoke-direct {p4, p3, p0}, LM5/e;-><init>(LM5/g;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    invoke-interface {v1, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_3

    :cond_21
    if-eqz p3, :cond_29

    .line 79
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_22
    :goto_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_32

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 80
    iget-boolean p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->disabled:Z

    if-eqz p4, :cond_23

    goto :goto_4

    .line 81
    :cond_23
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v7, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    const/4 v0, 0x2

    if-eqz p4, :cond_24

    .line 82
    new-instance p3, LK5/b;

    invoke-virtual {p1}, LF5/c;->a()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 83
    :cond_24
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v6, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_25

    .line 84
    new-instance p3, LK5/f;

    invoke-virtual {p1}, LF5/c;->b()Ljava/lang/String;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 85
    :cond_25
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v5, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_26

    .line 86
    new-instance p3, LK5/l;

    invoke-virtual {p1}, LF5/c;->e()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 87
    :cond_26
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v4, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_27

    .line 88
    new-instance p3, LK5/p;

    invoke-virtual {p1}, LF5/c;->g()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 89
    :cond_27
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_28

    .line 90
    new-instance p3, LK5/m;

    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/m;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 91
    :cond_28
    invoke-static {}, LM5/b;->d()LM5/b;

    move-result-object p4

    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {p4, p3}, LM5/b;->b(Ljava/lang/String;)LM5/g;

    move-result-object p3

    if-eqz p3, :cond_22

    .line 92
    new-instance p4, LM5/e;

    invoke-direct {p4, p3, p0}, LM5/e;-><init>(LM5/g;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    invoke-interface {v1, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :cond_29
    if-eqz p2, :cond_32

    .line 93
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_2a
    :goto_5
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_32

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 94
    iget-boolean p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->disabled:Z

    if-eqz p4, :cond_2b

    goto :goto_5

    .line 95
    :cond_2b
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v7, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    const/4 v0, 0x1

    if-eqz p4, :cond_2c

    .line 96
    new-instance p3, LK5/b;

    invoke-virtual {p1}, LF5/c;->a()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 97
    :cond_2c
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v6, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_2d

    .line 98
    new-instance p3, LK5/f;

    invoke-virtual {p1}, LF5/c;->b()Ljava/lang/String;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 99
    :cond_2d
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v5, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_2e

    .line 100
    new-instance p3, LK5/l;

    invoke-virtual {p1}, LF5/c;->e()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 101
    :cond_2e
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_2f

    .line 102
    new-instance p3, LK5/j;

    invoke-virtual {p1}, LF5/c;->d()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4}, LK5/j;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 103
    :cond_2f
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v4, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_30

    .line 104
    new-instance p3, LK5/p;

    invoke-virtual {p1}, LF5/c;->g()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 105
    :cond_30
    iget-object p4, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_31

    .line 106
    new-instance p3, LK5/m;

    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    move-result-object p4

    invoke-direct {p3, p0, p4, v0}, LK5/m;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    invoke-interface {v1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_5

    .line 107
    :cond_31
    invoke-static {}, LM5/b;->d()LM5/b;

    move-result-object p4

    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {p4, p3}, LM5/b;->b(Ljava/lang/String;)LM5/g;

    move-result-object p3

    if-eqz p3, :cond_2a

    .line 108
    new-instance p4, LM5/e;

    invoke-direct {p4, p3, p0}, LM5/e;-><init>(LM5/g;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    invoke-interface {v1, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_5

    :cond_32
    return-object v1
.end method

.method private static synthetic lambda$initCoverAndLrcDataSources$9(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LF5/c;ZZ)Ljava/util/List;
    .locals 10

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/tools/coverlrc/CoverAndLrcDatasourceManagePreference;->loadLrcDataSources(Landroid/content/Context;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "key_detail"

    .line 15
    .line 16
    const-string v3, "MG"

    .line 17
    .line 18
    const-string v4, "WY"

    .line 19
    .line 20
    const-string v5, "HiBy"

    .line 21
    .line 22
    const-string v6, "KG"

    .line 23
    .line 24
    const-string v7, "BD"

    .line 25
    .line 26
    const/4 v8, 0x1

    .line 27
    if-eqz p2, :cond_7

    .line 28
    .line 29
    if-eqz p3, :cond_7

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result p3

    .line 39
    if-eqz p3, :cond_f

    .line 40
    .line 41
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    check-cast p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;

    .line 46
    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v9, "Source check: "

    .line 53
    .line 54
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget-object v9, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v9, ", disabled: "

    .line 63
    .line 64
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    iget-boolean v9, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->disabled:Z

    .line 68
    .line 69
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    const-string v9, "WeightMusicLrcFetchHelper"

    .line 77
    .line 78
    invoke-static {v9, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-boolean v0, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->disabled:Z

    .line 82
    .line 83
    if-eqz v0, :cond_1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    const/4 v9, 0x6

    .line 93
    if-eqz v0, :cond_2

    .line 94
    .line 95
    new-instance p3, LL5/a;

    .line 96
    .line 97
    invoke-virtual {p1}, LF5/c;->c()Ljava/util/HashMap;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-direct {p3, p0, v0, v9}, LL5/a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    new-instance p3, LL5/a;

    .line 108
    .line 109
    invoke-virtual {p1}, LF5/c;->c()Ljava/util/HashMap;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-direct {p3, p0, v0, v8}, LL5/a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_2
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 121
    .line 122
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_3

    .line 127
    .line 128
    new-instance p3, LL5/d;

    .line 129
    .line 130
    invoke-virtual {p1}, LF5/c;->e()Ljava/util/HashMap;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-direct {p3, p0, v0, v9}, LL5/d;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_3
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 142
    .line 143
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_4

    .line 148
    .line 149
    new-instance p3, LL5/c;

    .line 150
    .line 151
    invoke-direct {p3, p0, v9}, LL5/c;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_4
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-eqz v0, :cond_5

    .line 165
    .line 166
    new-instance p3, LL5/f;

    .line 167
    .line 168
    invoke-virtual {p1}, LF5/c;->g()Ljava/util/HashMap;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-direct {p3, p0, v0, v8}, LL5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    goto/16 :goto_0

    .line 179
    .line 180
    :cond_5
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 181
    .line 182
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-eqz v0, :cond_6

    .line 187
    .line 188
    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    .line 189
    .line 190
    .line 191
    move-result-object p3

    .line 192
    invoke-virtual {p3}, Ljava/util/HashMap;->isEmpty()Z

    .line 193
    .line 194
    .line 195
    move-result p3

    .line 196
    if-nez p3, :cond_0

    .line 197
    .line 198
    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    .line 199
    .line 200
    .line 201
    move-result-object p3

    .line 202
    invoke-virtual {p3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p3

    .line 206
    check-cast p3, Ljava/lang/CharSequence;

    .line 207
    .line 208
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 209
    .line 210
    .line 211
    move-result p3

    .line 212
    if-nez p3, :cond_0

    .line 213
    .line 214
    new-instance p3, LL5/e;

    .line 215
    .line 216
    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-direct {p3, p0, v0, v8}, LL5/e;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    goto/16 :goto_0

    .line 227
    .line 228
    :cond_6
    invoke-static {}, LM5/b;->d()LM5/b;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 233
    .line 234
    invoke-virtual {v0, p3}, LM5/b;->e(Ljava/lang/String;)LM5/g;

    .line 235
    .line 236
    .line 237
    move-result-object p3

    .line 238
    if-eqz p3, :cond_0

    .line 239
    .line 240
    new-instance v0, LM5/f;

    .line 241
    .line 242
    invoke-direct {v0, p3, p0}, LM5/f;-><init>(LM5/g;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    goto/16 :goto_0

    .line 249
    .line 250
    :cond_7
    if-eqz p2, :cond_f

    .line 251
    .line 252
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 253
    .line 254
    .line 255
    move-result-object p2

    .line 256
    :cond_8
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 257
    .line 258
    .line 259
    move-result p3

    .line 260
    if-eqz p3, :cond_f

    .line 261
    .line 262
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object p3

    .line 266
    check-cast p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;

    .line 267
    .line 268
    iget-boolean v0, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->disabled:Z

    .line 269
    .line 270
    if-eqz v0, :cond_9

    .line 271
    .line 272
    goto :goto_1

    .line 273
    :cond_9
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 274
    .line 275
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    if-eqz v0, :cond_a

    .line 280
    .line 281
    new-instance p3, LL5/c;

    .line 282
    .line 283
    invoke-direct {p3, p0, v8}, LL5/c;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    goto :goto_1

    .line 290
    :cond_a
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 291
    .line 292
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    if-eqz v0, :cond_b

    .line 297
    .line 298
    new-instance p3, LL5/a;

    .line 299
    .line 300
    invoke-virtual {p1}, LF5/c;->c()Ljava/util/HashMap;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-direct {p3, p0, v0, v8}, LL5/a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    goto :goto_1

    .line 311
    :cond_b
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 312
    .line 313
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    if-eqz v0, :cond_c

    .line 318
    .line 319
    new-instance p3, LL5/d;

    .line 320
    .line 321
    invoke-virtual {p1}, LF5/c;->e()Ljava/util/HashMap;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-direct {p3, p0, v0, v8}, LL5/d;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    goto :goto_1

    .line 332
    :cond_c
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 333
    .line 334
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v0

    .line 338
    if-eqz v0, :cond_d

    .line 339
    .line 340
    new-instance p3, LL5/f;

    .line 341
    .line 342
    invoke-virtual {p1}, LF5/c;->g()Ljava/util/HashMap;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    invoke-direct {p3, p0, v0, v8}, LL5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    goto :goto_1

    .line 353
    :cond_d
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 354
    .line 355
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v0

    .line 359
    if-eqz v0, :cond_e

    .line 360
    .line 361
    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    .line 362
    .line 363
    .line 364
    move-result-object p3

    .line 365
    invoke-virtual {p3}, Ljava/util/HashMap;->isEmpty()Z

    .line 366
    .line 367
    .line 368
    move-result p3

    .line 369
    if-nez p3, :cond_8

    .line 370
    .line 371
    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    .line 372
    .line 373
    .line 374
    move-result-object p3

    .line 375
    invoke-virtual {p3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object p3

    .line 379
    check-cast p3, Ljava/lang/CharSequence;

    .line 380
    .line 381
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 382
    .line 383
    .line 384
    move-result p3

    .line 385
    if-nez p3, :cond_8

    .line 386
    .line 387
    new-instance p3, LL5/e;

    .line 388
    .line 389
    invoke-virtual {p1}, LF5/c;->f()Ljava/util/HashMap;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    invoke-direct {p3, p0, v0, v8}, LL5/e;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 397
    .line 398
    .line 399
    goto/16 :goto_1

    .line 400
    .line 401
    :cond_e
    invoke-static {}, LM5/b;->d()LM5/b;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceBean;->name:Ljava/lang/String;

    .line 406
    .line 407
    invoke-virtual {v0, p3}, LM5/b;->e(Ljava/lang/String;)LM5/g;

    .line 408
    .line 409
    .line 410
    move-result-object p3

    .line 411
    if-eqz p3, :cond_8

    .line 412
    .line 413
    new-instance v0, LM5/f;

    .line 414
    .line 415
    invoke-direct {v0, p3, p0}, LM5/f;-><init>(LM5/g;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    goto/16 :goto_1

    .line 422
    .line 423
    :cond_f
    return-object v1
.end method

.method private static synthetic lambda$initPeq$7(Z)V
    .locals 0

    return-void
.end method

.method private static synthetic lambda$initSDK$6()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/LanguageTool;->getInstance()Lcom/auraudio/music/tools/LanguageTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/LanguageTool;->getLanguageEncoding()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private static synthetic lambda$initUsbAudioVolLockForMMQ$11([JZ)V
    .locals 6

    .line 1
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/4 v2, 0x0

    .line 6
    aget-wide v3, p0, v2

    .line 7
    .line 8
    sub-long/2addr v0, v3

    .line 9
    const-wide/16 v3, 0x7530

    .line 10
    .line 11
    cmp-long v5, v0, v3

    .line 12
    .line 13
    if-lez v5, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/tools/APPSettingTool;->isMMqInvalid(Z)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    aput-wide v0, p0, v2

    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    sget-object p1, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    const v0, 0x7f1303d0

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    :goto_0
    return-void
.end method

.method private static synthetic lambda$loadPluginDataSourceOfPrefabs$5(LM5/g;)Z
    .locals 3

    .line 1
    iget-object v0, p0, LM5/g;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    const-string v0, "cover_db"

    .line 12
    .line 13
    iget-object v1, p0, LM5/g;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, LF5/c;->j()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    xor-int/2addr p0, v1

    .line 31
    return p0

    .line 32
    :cond_1
    const-string v0, "cover_kw"

    .line 33
    .line 34
    iget-object v2, p0, LM5/g;->a:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p0}, LF5/c;->n()Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    xor-int/2addr p0, v1

    .line 51
    return p0

    .line 52
    :cond_2
    const-string v0, "cover_qq"

    .line 53
    .line 54
    iget-object v2, p0, LM5/g;->a:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_3

    .line 61
    .line 62
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, LF5/c;->q()Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    xor-int/2addr p0, v1

    .line 71
    return p0

    .line 72
    :cond_3
    const-string v0, "cover_dg"

    .line 73
    .line 74
    iget-object v2, p0, LM5/g;->a:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_4

    .line 81
    .line 82
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p0}, LF5/c;->i()Z

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    xor-int/2addr p0, v1

    .line 91
    return p0

    .line 92
    :cond_4
    const-string v0, "cover_dz"

    .line 93
    .line 94
    iget-object v2, p0, LM5/g;->a:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_5

    .line 101
    .line 102
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-virtual {p0}, LF5/c;->h()Z

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    xor-int/2addr p0, v1

    .line 111
    return p0

    .line 112
    :cond_5
    const-string v0, "cover_mb"

    .line 113
    .line 114
    iget-object v2, p0, LM5/g;->a:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_6

    .line 121
    .line 122
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-virtual {p0}, LF5/c;->p()Z

    .line 127
    .line 128
    .line 129
    move-result p0

    .line 130
    xor-int/2addr p0, v1

    .line 131
    return p0

    .line 132
    :cond_6
    const-string v0, "cover_lf"

    .line 133
    .line 134
    iget-object v2, p0, LM5/g;->a:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_7

    .line 141
    .line 142
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-virtual {p0}, LF5/c;->o()Z

    .line 147
    .line 148
    .line 149
    move-result p0

    .line 150
    xor-int/2addr p0, v1

    .line 151
    return p0

    .line 152
    :cond_7
    const-string v0, "lrc_kugou"

    .line 153
    .line 154
    iget-object v2, p0, LM5/g;->a:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_8

    .line 161
    .line 162
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    invoke-virtual {p0}, LF5/c;->m()Z

    .line 167
    .line 168
    .line 169
    move-result p0

    .line 170
    xor-int/2addr p0, v1

    .line 171
    return p0

    .line 172
    :cond_8
    const-string v0, "lrc_kw"

    .line 173
    .line 174
    iget-object v2, p0, LM5/g;->a:Ljava/lang/String;

    .line 175
    .line 176
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-eqz v0, :cond_9

    .line 181
    .line 182
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    invoke-virtual {p0}, LF5/c;->n()Z

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    xor-int/2addr p0, v1

    .line 191
    return p0

    .line 192
    :cond_9
    const-string v0, "lrc_qq"

    .line 193
    .line 194
    iget-object v2, p0, LM5/g;->a:Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-eqz v0, :cond_a

    .line 201
    .line 202
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    invoke-virtual {p0}, LF5/c;->q()Z

    .line 207
    .line 208
    .line 209
    move-result p0

    .line 210
    xor-int/2addr p0, v1

    .line 211
    return p0

    .line 212
    :cond_a
    const-string v0, "lrc_gn"

    .line 213
    .line 214
    iget-object v2, p0, LM5/g;->a:Ljava/lang/String;

    .line 215
    .line 216
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_b

    .line 221
    .line 222
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    invoke-virtual {p0}, LF5/c;->l()Z

    .line 227
    .line 228
    .line 229
    move-result p0

    .line 230
    xor-int/2addr p0, v1

    .line 231
    return p0

    .line 232
    :cond_b
    const-string v0, "lrc_wylrc"

    .line 233
    .line 234
    iget-object v2, p0, LM5/g;->a:Ljava/lang/String;

    .line 235
    .line 236
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v0

    .line 240
    if-eqz v0, :cond_c

    .line 241
    .line 242
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    invoke-virtual {p0}, LF5/c;->r()Z

    .line 247
    .line 248
    .line 249
    move-result p0

    .line 250
    xor-int/2addr p0, v1

    .line 251
    return p0

    .line 252
    :cond_c
    const-string v0, "lrc_lf"

    .line 253
    .line 254
    iget-object p0, p0, LM5/g;->a:Ljava/lang/String;

    .line 255
    .line 256
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result p0

    .line 260
    if-eqz p0, :cond_d

    .line 261
    .line 262
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    invoke-virtual {p0}, LF5/c;->o()Z

    .line 267
    .line 268
    .line 269
    move-result p0

    .line 270
    xor-int/2addr p0, v1

    .line 271
    return p0

    .line 272
    :cond_d
    return v1
.end method

.method private static synthetic lambda$notifyPlayStateForR4Eva$14()V
    .locals 11

    .line 1
    const-string v0, "\n"

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    const-string v2, "com.auraudio.widget"

    .line 6
    .line 7
    const-string v3, "hiby.appwidget.action.music.APPWIDGET_UPDATE"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    const/4 v6, 0x1

    .line 15
    if-eqz v5, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_0
    const/4 v5, 0x0

    .line 33
    :goto_0
    new-instance v7, Ljava/io/FileOutputStream;

    .line 34
    .line 35
    sget-object v8, Lcom/auraudio/music/broadcast/PlayControlReceiver;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-direct {v7, v8}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    .line 40
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 45
    .line 46
    .line 47
    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 48
    :try_start_2
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    invoke-virtual {v8, v9}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    const v9, 0x7f13019f

    .line 61
    .line 62
    .line 63
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 67
    :try_start_3
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 68
    .line 69
    .line 70
    move-result-object v9

    .line 71
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    invoke-virtual {v9, v10}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 76
    .line 77
    .line 78
    move-result-object v9

    .line 79
    const v10, 0x7f13008a

    .line 80
    .line 81
    .line 82
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 86
    goto :goto_2

    .line 87
    :catchall_1
    move-exception v9

    .line 88
    goto :goto_1

    .line 89
    :catchall_2
    move-exception v9

    .line 90
    move-object v8, v1

    .line 91
    :goto_1
    :try_start_4
    invoke-static {v9}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    :goto_2
    if-eqz v4, :cond_1

    .line 95
    .line 96
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 97
    .line 98
    invoke-direct {v1, v4, v6}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 99
    .line 100
    .line 101
    iget-object v8, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 102
    .line 103
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :catchall_3
    move-exception v0

    .line 107
    move-object v4, v7

    .line 108
    goto :goto_5

    .line 109
    :cond_1
    :goto_3
    new-instance v4, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v7, v0}, Ljava/io/OutputStream;->write([B)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 138
    .line 139
    .line 140
    :try_start_5
    invoke-virtual {v7}, Ljava/io/OutputStream;->close()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 141
    .line 142
    .line 143
    goto :goto_4

    .line 144
    :catch_0
    move-exception v0

    .line 145
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 146
    .line 147
    .line 148
    :goto_4
    :try_start_6
    new-instance v0, Landroid/content/Intent;

    .line 149
    .line 150
    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 154
    .line 155
    .line 156
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {v1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 161
    .line 162
    .line 163
    goto :goto_7

    .line 164
    :catchall_4
    move-exception v0

    .line 165
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 166
    .line 167
    .line 168
    goto :goto_7

    .line 169
    :goto_5
    :try_start_7
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 170
    .line 171
    .line 172
    if-eqz v4, :cond_2

    .line 173
    .line 174
    :try_start_8
    invoke-virtual {v4}, Ljava/io/OutputStream;->close()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1

    .line 175
    .line 176
    .line 177
    goto :goto_6

    .line 178
    :catch_1
    move-exception v0

    .line 179
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 180
    .line 181
    .line 182
    :cond_2
    :goto_6
    :try_start_9
    new-instance v0, Landroid/content/Intent;

    .line 183
    .line 184
    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 188
    .line 189
    .line 190
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-virtual {v1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 195
    .line 196
    .line 197
    :goto_7
    return-void

    .line 198
    :catchall_5
    move-exception v0

    .line 199
    if-eqz v4, :cond_3

    .line 200
    .line 201
    :try_start_a
    invoke-virtual {v4}, Ljava/io/OutputStream;->close()V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_2

    .line 202
    .line 203
    .line 204
    goto :goto_8

    .line 205
    :catch_2
    move-exception v1

    .line 206
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 207
    .line 208
    .line 209
    :cond_3
    :goto_8
    :try_start_b
    new-instance v1, Landroid/content/Intent;

    .line 210
    .line 211
    invoke-direct {v1, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 215
    .line 216
    .line 217
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-virtual {v2, v1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 222
    .line 223
    .line 224
    goto :goto_9

    .line 225
    :catchall_6
    move-exception v1

    .line 226
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 227
    .line 228
    .line 229
    :goto_9
    throw v0
.end method

.method private static synthetic lambda$saveMusicPlayTime$13(IJ)V
    .locals 7

    .line 1
    new-instance v0, LH5/i;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, LH5/i;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    :try_start_0
    invoke-virtual {v0}, LH5/i;->e()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p0}, LH5/i;->d(I)J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    add-long v3, p1, v1

    .line 18
    .line 19
    invoke-virtual {v0, p0, v3, v4}, LH5/i;->f(IJ)V

    .line 20
    .line 21
    .line 22
    const-string p0, "APPSettingTool"

    .line 23
    .line 24
    new-instance v5, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v6, "saveMusicPlayTime playtime:"

    .line 30
    .line 31
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v5, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string p1, " ;playtimeForMonth:"

    .line 38
    .line 39
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v5, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string p1, " ;save time:"

    .line 46
    .line 47
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    :goto_0
    invoke-virtual {v0}, LH5/i;->a()V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catchall_0
    move-exception p0

    .line 65
    goto :goto_2

    .line 66
    :catch_0
    move-exception p0

    .line 67
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :goto_1
    return-void

    .line 72
    :goto_2
    invoke-virtual {v0}, LH5/i;->a()V

    .line 73
    .line 74
    .line 75
    throw p0
.end method

.method private static synthetic lambda$saveMusicRecord$12(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 4

    .line 1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "-"

    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    sget-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 17
    .line 18
    const-string v1, "play_count_table_name"

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-virtual {v0, v1, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "tableName"

    .line 26
    .line 27
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    .line 39
    .line 40
    sget-object v2, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 41
    .line 42
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;-><init>(Landroid/content/Context;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;->addPlayCount(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public static loadPluginDataSourceOfPrefabs()V
    .locals 10

    .line 1
    const-string v0, "plugin_datasource_copied_20260206"

    .line 2
    .line 3
    :try_start_0
    new-instance v1, Ljava/io/File;

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-virtual {v3}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    sget-object v3, Ljava/io/File;->separator:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v3, "plugins_ds"

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_0

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catch_0
    move-exception v0

    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :cond_0
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    const/4 v4, 0x0

    .line 64
    invoke-virtual {v2, v0, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-nez v2, :cond_2

    .line 69
    .line 70
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    const/4 v5, 0x1

    .line 79
    invoke-virtual {v2, v0, v5, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    .line 81
    .line 82
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const-string v2, "plugs"

    .line 91
    .line 92
    invoke-virtual {v0, v2}, Landroid/content/res/AssetManager;->list(Ljava/lang/String;)[Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    if-eqz v0, :cond_2

    .line 97
    .line 98
    array-length v2, v0

    .line 99
    const/4 v3, 0x0

    .line 100
    :goto_1
    if-ge v3, v2, :cond_2

    .line 101
    .line 102
    aget-object v5, v0, v3

    .line 103
    .line 104
    new-instance v6, Ljava/io/File;

    .line 105
    .line 106
    invoke-direct {v6, v1, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    invoke-virtual {v7}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    new-instance v8, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    .line 121
    .line 122
    const-string v9, "plugs/"

    .line 123
    .line 124
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    invoke-virtual {v7, v5}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    new-instance v7, Ljava/io/FileOutputStream;

    .line 139
    .line 140
    invoke-direct {v7, v6}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 141
    .line 142
    .line 143
    const/16 v6, 0x400

    .line 144
    .line 145
    new-array v6, v6, [B

    .line 146
    .line 147
    :goto_2
    invoke-virtual {v5, v6}, Ljava/io/InputStream;->read([B)I

    .line 148
    .line 149
    .line 150
    move-result v8

    .line 151
    const/4 v9, -0x1

    .line 152
    if-eq v8, v9, :cond_1

    .line 153
    .line 154
    invoke-virtual {v7, v6, v4, v8}, Ljava/io/OutputStream;->write([BII)V

    .line 155
    .line 156
    .line 157
    goto :goto_2

    .line 158
    :catch_1
    move-exception v0

    .line 159
    goto :goto_3

    .line 160
    :cond_1
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v7}, Ljava/io/OutputStream;->flush()V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v7}, Ljava/io/OutputStream;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 167
    .line 168
    .line 169
    add-int/lit8 v3, v3, 0x1

    .line 170
    .line 171
    goto :goto_1

    .line 172
    :goto_3
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 173
    .line 174
    .line 175
    :cond_2
    invoke-static {}, LM5/b;->d()LM5/b;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    new-instance v2, Lcom/auraudio/music/tools/g;

    .line 180
    .line 181
    invoke-direct {v2}, Lcom/auraudio/music/tools/g;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0, v1, v2}, LM5/b;->i(Ljava/io/File;LM5/b$a;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 185
    .line 186
    .line 187
    goto :goto_5

    .line 188
    :goto_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 189
    .line 190
    .line 191
    :goto_5
    return-void
.end method

.method public static loadPluginDataSourceOfUser()V
    .locals 0

    return-void
.end method

.method public static synthetic m()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->lambda$init$3()V

    return-void
.end method

.method private static notifyPlayStateForR4Eva()V
    .locals 0

    return-void
.end method

.method public static quit()V
    .locals 2

    .line 1
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LR4/i;->v()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/hiby/music/sdk/net/http/server/nano/FileServer;->stopSelf()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/sdk/meta/MetaGetter;->getInstance()Lcom/hiby/music/sdk/meta/MetaGetter;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->metaGetCallback:Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/meta/MetaGetter;->removeMetaGetCallback(Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstanceWithoutCheckNull()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstanceWithoutCheckNull()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public static removeListenerSetting()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mContentOb:Lcom/auraudio/music/tools/APPSettingTool$SettingsValueChangeContentObserver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lcom/auraudio/music/tools/APPSettingTool;->mContentOb:Lcom/auraudio/music/tools/APPSettingTool$SettingsValueChangeContentObserver;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private static saveMusicPlayTime(IJ)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/tools/a;-><init>(IJ)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/cloudpan189/util/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static saveMusicRecord(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/c;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/cloudpan189/util/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static setDop()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->DOP_OUTPUT:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v2, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 14
    .line 15
    const/16 v3, 0x8

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setDsdMode(I)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->DOP_OUTPUT:Ljava/lang/String;

    .line 34
    .line 35
    sget-object v2, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 36
    .line 37
    const/4 v3, 0x2

    .line 38
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setDsdMode(I)V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-void
.end method

.method private static setsavemode()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "MODE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, ""

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v2, "get_mode"

    .line 30
    .line 31
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const-class v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 36
    .line 37
    invoke-static {v1, v0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method private static startDownloadService()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->startDownloadClientService()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static unregisterBroadcastReceiver()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/APPSettingTool;->audioBecomingNoisyIntentReceiver:Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v2, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {v2, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 9
    .line 10
    .line 11
    sput-object v1, Lcom/auraudio/music/tools/APPSettingTool;->audioBecomingNoisyIntentReceiver:Lcom/auraudio/music/broadcast/AudioBecomingNoisyIntentReceiver;

    .line 12
    .line 13
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/APPSettingTool;->bluetoothConnectStateReceiver:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    sget-object v2, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 20
    .line 21
    .line 22
    sput-object v1, Lcom/auraudio/music/tools/APPSettingTool;->bluetoothConnectStateReceiver:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;

    .line 23
    .line 24
    :cond_1
    sget-object v0, Lcom/auraudio/music/tools/APPSettingTool;->exitReceiver:Lcom/auraudio/music/broadcast/ExitReceiver;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    sget-object v2, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {v2, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 31
    .line 32
    .line 33
    sput-object v1, Lcom/auraudio/music/tools/APPSettingTool;->exitReceiver:Lcom/auraudio/music/broadcast/ExitReceiver;

    .line 34
    .line 35
    :cond_2
    sget-object v0, Lcom/auraudio/music/tools/APPSettingTool;->mPlayModeChangeBroadcastReceiver:Lcom/auraudio/music/broadcast/PlayModeChangeBroadcastReceiver;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    sget-object v2, Lcom/auraudio/music/tools/APPSettingTool;->mContext:Landroid/content/Context;

    .line 40
    .line 41
    invoke-virtual {v2, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 42
    .line 43
    .line 44
    sput-object v1, Lcom/auraudio/music/tools/APPSettingTool;->mPlayModeChangeBroadcastReceiver:Lcom/auraudio/music/broadcast/PlayModeChangeBroadcastReceiver;

    .line 45
    .line 46
    :cond_3
    return-void
.end method

.method private static updateMusicWidget()V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0, v1}, Lcom/auraudio/music/widget/x;->p(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    :goto_0
    return-void
.end method

.method private static updatePlayTime()V
    .locals 10
    .annotation build Lf/X;
        api = 0x1a
    .end annotation

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sget-wide v2, Lcom/auraudio/music/tools/APPSettingTool;->startTime:J

    .line 6
    .line 7
    sub-long v2, v0, v2

    .line 8
    .line 9
    const-class v4, Lcom/auraudio/music/tools/APPSettingTool;

    .line 10
    .line 11
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    new-instance v6, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v7, "updatePlayTime endTime:"

    .line 21
    .line 22
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v6, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v7, " ;startTime:"

    .line 29
    .line 30
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    sget-wide v7, Lcom/auraudio/music/tools/APPSettingTool;->startTime:J

    .line 34
    .line 35
    invoke-virtual {v6, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v7, " ;playDuration:"

    .line 39
    .line 40
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v8, " totalPlayTime:"

    .line 47
    .line 48
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    sget-wide v8, Lcom/auraudio/music/tools/APPSettingTool;->totalPlayTime:J

    .line 52
    .line 53
    invoke-virtual {v6, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v8, " ;plus:"

    .line 57
    .line 58
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    sget-wide v8, Lcom/auraudio/music/tools/APPSettingTool;->totalPlayTime:J

    .line 62
    .line 63
    add-long/2addr v8, v2

    .line 64
    invoke-virtual {v6, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-static {v5, v6}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    sget-wide v5, Lcom/auraudio/music/tools/APPSettingTool;->totalPlayTime:J

    .line 75
    .line 76
    add-long/2addr v5, v2

    .line 77
    sput-wide v5, Lcom/auraudio/music/tools/APPSettingTool;->totalPlayTime:J

    .line 78
    .line 79
    invoke-static {}, LB4/n2;->a()Ljava/time/LocalDate;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    invoke-static {v5}, LB4/o2;->a(Ljava/time/LocalDate;)Ljava/time/Month;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 88
    .line 89
    new-instance v8, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    const-string v9, "\u5f53\u524d\u6708\u4efd\u662f: "

    .line 95
    .line 96
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-static {v5}, LB4/p2;->a(Ljava/time/Month;)I

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    invoke-virtual {v6, v8}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v5}, LB4/p2;->a(Ljava/time/Month;)I

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    sget-wide v8, Lcom/auraudio/music/tools/APPSettingTool;->totalPlayTime:J

    .line 118
    .line 119
    invoke-static {v5, v8, v9}, Lcom/auraudio/music/tools/APPSettingTool;->saveMusicPlayTime(IJ)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    new-instance v5, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 129
    .line 130
    .line 131
    const-string v6, " updatePlayTime Total play time: "

    .line 132
    .line 133
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    sget-wide v8, Lcom/auraudio/music/tools/APPSettingTool;->totalPlayTime:J

    .line 137
    .line 138
    invoke-virtual {v5, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string v6, " ms startTime:"

    .line 142
    .line 143
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    sget-wide v8, Lcom/auraudio/music/tools/APPSettingTool;->startTime:J

    .line 147
    .line 148
    invoke-virtual {v5, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    const-string v6, " ;endTime:"

    .line 152
    .line 153
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v5, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    const-string v0, " ;totalPlayTime:"

    .line 166
    .line 167
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    sget-wide v0, Lcom/auraudio/music/tools/APPSettingTool;->totalPlayTime:J

    .line 171
    .line 172
    invoke-virtual {v5, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-static {v4, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 180
    .line 181
    .line 182
    const-wide/16 v0, 0x0

    .line 183
    .line 184
    sput-wide v0, Lcom/auraudio/music/tools/APPSettingTool;->totalPlayTime:J

    .line 185
    .line 186
    return-void
.end method
