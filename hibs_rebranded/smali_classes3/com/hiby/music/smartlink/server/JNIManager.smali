.class public Lcom/hiby/music/smartlink/server/JNIManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/smartlink/server/JNIManager$OnScanListener;,
        Lcom/hiby/music/smartlink/server/JNIManager$PlayStateListener;
    }
.end annotation


# static fields
.field public static final HL_SERVER_CONNECT:Ljava/lang/String; = "JNIManager.hi.server.connect"

.field public static final HL_SERVER_DISCONNECT:Ljava/lang/String; = "JNIManager.hi.server.disconnect"

.field public static final HL_SERVER_NEW_SONG_LIST_FAIL:Ljava/lang/String; = "JNIManager.hi.new.song.list.fail"

.field public static final HL_SERVER_SONG_LIST_UPDATE:Ljava/lang/String; = "JNIManager.hi.song.list.update"

.field private static IS_SERVER_CONNNECTED:I = 0x0

.field private static final NAME_SPLIT:Ljava/lang/String; = "={8}"

.field private static final TAG:Ljava/lang/String; = "JNIManager"

.field public static final VOLUME_CHANGEW:Ljava/lang/String; = "JNIManager.Receive.Volume.Change"

.field private static bleServer:Lcom/hiby/music/smartlink/server/BleServer;

.field private static btServer:Lcom/hiby/music/smartlink/server/BtServer;

.field static byte_datas:[B

.field private static deleteActivityName:Ljava/lang/String;

.field private static deleteFragmentName:Ljava/lang/String;

.field private static errorCode:I

.field private static hasBlueToothPermission:Z

.field private static instance:Lcom/hiby/music/smartlink/server/JNIManager;

.field private static java_client_ip:Ljava/lang/String;

.field private static mContext:Landroid/content/Context;

.field private static mCover:[B

.field private static mHandler:Landroid/os/Handler;

.field private static mOnSmartEventListener:Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;

.field private static mPrepareLisenter:Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;

.field private static mTransferCacheFile:Ljava/io/File;

.field private static mTransferCacheFileLength:I

.field private static mTransferCacheFilePath:Ljava/lang/String;

.field private static onScanListener:Lcom/hiby/music/smartlink/server/JNIManager$OnScanListener;

.field private static scanPath:Ljava/lang/String;

.field private static serverCurPlaylistName:Ljava/lang/String;

.field private static stateListener:Lcom/hiby/music/smartlink/server/JNIManager$PlayStateListener;

.field private static volReceiver:Lcom/hiby/music/smartlink/receiver/VolumeReceiver;

.field private static wifiReceiver:Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;


# instance fields
.field private WIFI_STATE:I

.field private java_server_ip:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "hibylinkServer"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    sput v0, Lcom/hiby/music/smartlink/server/JNIManager;->IS_SERVER_CONNNECTED:I

    .line 8
    .line 9
    const-string v1, "N"

    .line 10
    .line 11
    sput-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->deleteFragmentName:Ljava/lang/String;

    .line 12
    .line 13
    sput v0, Lcom/hiby/music/smartlink/server/JNIManager;->errorCode:I

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    sput-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->instance:Lcom/hiby/music/smartlink/server/JNIManager;

    .line 17
    .line 18
    sput-boolean v0, Lcom/hiby/music/smartlink/server/JNIManager;->hasBlueToothPermission:Z

    .line 19
    .line 20
    new-array v0, v0, [B

    .line 21
    .line 22
    sput-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->byte_datas:[B

    .line 23
    .line 24
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/hiby/music/smartlink/server/JNIManager;->WIFI_STATE:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic access$000()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100()Lcom/hiby/music/smartlink/source/BriefMetaInfo;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getMeta()Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$1002(I)I
    .locals 0

    .line 1
    sput p0, Lcom/hiby/music/smartlink/server/JNIManager;->errorCode:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1100(I)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_error_code(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1202([B)[B
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->mCover:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/hiby/music/smartlink/source/BriefMetaInfo;)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_meta(Lcom/hiby/music/smartlink/source/BriefMetaInfo;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$300(Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_play_uuid(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$400()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->nativeUpdataCoverShow()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(I)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_play_state(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$600()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getCurPlaylistName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic access$700(Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_play_list_name(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$800()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getPlayMode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static synthetic access$900(I)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_play_mode(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static addToPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p3, v0, :cond_0

    .line 3
    .line 4
    filled-new-array {p2}, [Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string p3, "={8}"

    .line 10
    .line 11
    invoke-virtual {p2, p3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 20
    .line 21
    invoke-virtual {p3, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0, p1, p2}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->addToPlaylist(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-lez p0, :cond_1

    .line 29
    .line 30
    sget-object p1, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    new-instance p1, Landroid/content/Intent;

    .line 35
    .line 36
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string p2, "JNIManager.hi.song.list.update"

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 42
    .line 43
    .line 44
    sget-object p2, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 45
    .line 46
    invoke-static {p2}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p2, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 51
    .line 52
    .line 53
    :cond_1
    return p0
.end method

.method private static appendDatas([B[BI)[B
    .locals 3

    .line 1
    array-length v0, p0

    .line 2
    add-int/2addr v0, p2

    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    array-length v1, p0

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {p0, v2, v0, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 8
    .line 9
    .line 10
    array-length p0, p0

    .line 11
    invoke-static {p1, v2, v0, p0, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method private static bleCloseCallBack(I)I
    .locals 0
    .annotation build Lf/X;
        api = 0x15
    .end annotation

    .line 1
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->bleServer:Lcom/hiby/music/smartlink/server/BleServer;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/server/BleServer;->close()V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method private static bleListenCallBack(I)I
    .locals 0

    .line 1
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->bleServer:Lcom/hiby/music/smartlink/server/BleServer;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, -0x1

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/server/BleServer;->listen()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static bleOpenCallBack(Ljava/lang/String;I)I
    .locals 0

    .line 1
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->bleServer:Lcom/hiby/music/smartlink/server/BleServer;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    new-instance p0, Lcom/hiby/music/smartlink/server/BleServer;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/hiby/music/smartlink/server/BleServer;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->bleServer:Lcom/hiby/music/smartlink/server/BleServer;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/server/BleServer;->isEnableBluetooth()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-nez p0, :cond_1

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-nez p0, :cond_1

    .line 23
    .line 24
    invoke-static {}, Landroid/bluetooth/BluetoothAdapter;->getDefaultAdapter()Landroid/bluetooth/BluetoothAdapter;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Landroid/bluetooth/BluetoothAdapter;->enable()Z

    .line 29
    .line 30
    .line 31
    :cond_1
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->bleServer:Lcom/hiby/music/smartlink/server/BleServer;

    .line 32
    .line 33
    sget-object p1, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Lcom/hiby/music/smartlink/server/BleServer;->init(Landroid/content/Context;)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    return p0
.end method

.method private static bleReadCallBack(I[BI)I
    .locals 0

    .line 1
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->bleServer:Lcom/hiby/music/smartlink/server/BleServer;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/smartlink/server/BleServer;->read([BI)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static bleWriteCallBack(I[BI)I
    .locals 0

    .line 1
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->bleServer:Lcom/hiby/music/smartlink/server/BleServer;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/smartlink/server/BleServer;->write([BI)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static connect(I)I
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "HiByLink server connect. errorCode:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "JNIManager"

    .line 19
    .line 20
    invoke-static {v0, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 28
    .line 29
    const-string v1, "HL_SERVER_START"

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-virtual {p0, v1, v0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-nez p0, :cond_0

    .line 37
    .line 38
    const/4 p0, -0x1

    .line 39
    return p0

    .line 40
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/NameString;->isPlayLastSong:Ljava/lang/String;

    .line 45
    .line 46
    sget-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 47
    .line 48
    const/4 v3, 0x1

    .line 49
    invoke-virtual {p0, v0, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-eqz p0, :cond_1

    .line 54
    .line 55
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getPlayState()I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    const/4 v0, 0x3

    .line 60
    if-ne p0, v0, :cond_1

    .line 61
    .line 62
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    if-eqz p0, :cond_1

    .line 71
    .line 72
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setStopAndPlaylistNull()V

    .line 77
    .line 78
    .line 79
    :cond_1
    sput v3, Lcom/hiby/music/smartlink/server/JNIManager;->IS_SERVER_CONNNECTED:I

    .line 80
    .line 81
    invoke-static {v3}, Lcom/hiby/music/smartlink/server/BleServer;->setServerConnected(Z)V

    .line 82
    .line 83
    .line 84
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 85
    .line 86
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->registerWifiReceiver(Landroid/content/Context;)V

    .line 87
    .line 88
    .line 89
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 90
    .line 91
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->registerVolumeReceiver(Landroid/content/Context;)V

    .line 92
    .line 93
    .line 94
    new-instance p0, Lcom/hiby/music/smartlink/server/JNIManager$PlayStateListener;

    .line 95
    .line 96
    invoke-direct {p0}, Lcom/hiby/music/smartlink/server/JNIManager$PlayStateListener;-><init>()V

    .line 97
    .line 98
    .line 99
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->stateListener:Lcom/hiby/music/smartlink/server/JNIManager$PlayStateListener;

    .line 100
    .line 101
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->stateListener:Lcom/hiby/music/smartlink/server/JNIManager$PlayStateListener;

    .line 106
    .line 107
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 108
    .line 109
    .line 110
    new-instance p0, Landroid/content/Intent;

    .line 111
    .line 112
    invoke-direct {p0}, Landroid/content/Intent;-><init>()V

    .line 113
    .line 114
    .line 115
    const-string v0, "JNIManager.hi.server.connect"

    .line 116
    .line 117
    invoke-virtual {p0, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 118
    .line 119
    .line 120
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 121
    .line 122
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {v0, p0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 127
    .line 128
    .line 129
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsEnableHeartbeatCheck()Z

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    if-eqz p0, :cond_2

    .line 134
    .line 135
    invoke-static {}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->getInstance()Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->openHeartbeatListener()V

    .line 140
    .line 141
    .line 142
    :cond_2
    return v2
.end method

.method public static createPlaylist(Ljava/lang/String;)I
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->createPlaylist(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 8
    .line 9
    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    sget-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const-string v1, "JNIManager.hi.song.list.update"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const-string v1, "JNIManager.hi.new.song.list.fail"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    :goto_0
    const/16 v1, 0x64

    .line 37
    .line 38
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/server/JNIManager;->delayUpdataUi(Landroid/content/Intent;I)V

    .line 39
    .line 40
    .line 41
    return p0
.end method

.method private static delayUpdataUi(Landroid/content/Intent;I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/hiby/music/smartlink/server/JNIManager$1;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/server/JNIManager$1;-><init>(Landroid/content/Intent;)V

    .line 8
    .line 9
    .line 10
    int-to-long p0, p1

    .line 11
    invoke-virtual {v0, v1, p0, p1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static deletePlaylists(Ljava/lang/String;I)I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    filled-new-array {p0}, [Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string p1, "={8}"

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->deletePlaylists([Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_1

    .line 29
    .line 30
    new-instance p1, Landroid/content/Intent;

    .line 31
    .line 32
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v0, "JNIManager.hi.song.list.update"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 38
    .line 39
    .line 40
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 49
    .line 50
    .line 51
    :cond_1
    return p0
.end method

.method public static disconnect(I)I
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "HiByLink server disconnect. errorCode:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "JNIManager"

    .line 19
    .line 20
    invoke-static {v0, p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->getInstance()Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->closeHeartbeatConnection()V

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    sput p0, Lcom/hiby/music/smartlink/server/JNIManager;->IS_SERVER_CONNNECTED:I

    .line 32
    .line 33
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/BleServer;->setServerConnected(Z)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->stopNotifyLoop()V

    .line 41
    .line 42
    .line 43
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->wifiReceiver:Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    :try_start_0
    sget-object v2, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 49
    .line 50
    invoke-virtual {v2, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception v0

    .line 55
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :goto_0
    :try_start_1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 59
    .line 60
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sget-object v2, Lcom/hiby/music/smartlink/server/JNIManager;->wifiReceiver:Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;

    .line 65
    .line 66
    invoke-virtual {v0, v2}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :catch_1
    move-exception v0

    .line 71
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    :goto_1
    sput-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->wifiReceiver:Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;

    .line 75
    .line 76
    :cond_0
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->volReceiver:Lcom/hiby/music/smartlink/receiver/VolumeReceiver;

    .line 77
    .line 78
    if-eqz v0, :cond_1

    .line 79
    .line 80
    :try_start_2
    sget-object v2, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 81
    .line 82
    invoke-virtual {v2, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :catch_2
    move-exception v0

    .line 87
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :goto_2
    :try_start_3
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 91
    .line 92
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    sget-object v2, Lcom/hiby/music/smartlink/server/JNIManager;->volReceiver:Lcom/hiby/music/smartlink/receiver/VolumeReceiver;

    .line 97
    .line 98
    invoke-virtual {v0, v2}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 99
    .line 100
    .line 101
    goto :goto_3

    .line 102
    :catch_3
    move-exception v0

    .line 103
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 104
    .line 105
    .line 106
    :goto_3
    sput-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->volReceiver:Lcom/hiby/music/smartlink/receiver/VolumeReceiver;

    .line 107
    .line 108
    :cond_1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->stateListener:Lcom/hiby/music/smartlink/server/JNIManager$PlayStateListener;

    .line 109
    .line 110
    if-eqz v0, :cond_2

    .line 111
    .line 112
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    sget-object v2, Lcom/hiby/music/smartlink/server/JNIManager;->stateListener:Lcom/hiby/music/smartlink/server/JNIManager$PlayStateListener;

    .line 117
    .line 118
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 119
    .line 120
    .line 121
    sput-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->stateListener:Lcom/hiby/music/smartlink/server/JNIManager$PlayStateListener;

    .line 122
    .line 123
    :cond_2
    new-instance v0, Landroid/content/Intent;

    .line 124
    .line 125
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 126
    .line 127
    .line 128
    const-string v1, "JNIManager.hi.server.disconnect"

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 131
    .line 132
    .line 133
    sget-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 134
    .line 135
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 140
    .line 141
    .line 142
    invoke-static {}, Lcom/hiby/music/smartlink/service/BaseService;->clearCache()V

    .line 143
    .line 144
    .line 145
    return p0
.end method

.method public static getClientIP()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->java_client_ip:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private static getConfigs(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/DeviceCfgService;->getConfigs(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static getContext()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method private static getCover(Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;)V
    .locals 1

    .line 2
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mHandler:Landroid/os/Handler;

    invoke-static {p0, v0}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getCover(Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;Landroid/os/Handler;)V

    return-void
.end method

.method private static getCover()[B
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mCover:[B

    return-object v0
.end method

.method private static getCurPlayUuid()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getCurPlayUuid()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static getCurPlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->serverCurPlaylistName:Ljava/lang/String;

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
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getCurPlaylistName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->serverCurPlaylistName:Ljava/lang/String;

    .line 15
    .line 16
    return-object v0
.end method

.method private static getCurVolume()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getCurVolume()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static getDeleteActivityName()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->deleteActivityName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getDeleteFragmentName()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->deleteFragmentName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private static getFirmwareVer()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private static getHardwareVer()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getInstance()Lcom/hiby/music/smartlink/server/JNIManager;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->instance:Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/hiby/music/smartlink/server/JNIManager;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/hiby/music/smartlink/server/JNIManager;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->instance:Lcom/hiby/music/smartlink/server/JNIManager;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->instance:Lcom/hiby/music/smartlink/server/JNIManager;

    .line 13
    .line 14
    return-object v0
.end method

.method private static getManufacturer()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private static getMaxVolume()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/hiby/music/smartlink/tools/AudioTools;->getMaxMusicVolume(Landroid/content/Context;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method private static getMeta()Lcom/hiby/music/smartlink/source/BriefMetaInfo;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getCurMetaInfo()Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static getMetaInfo(Ljava/lang/String;Ljava/lang/String;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/hiby/music/smartlink/service/MediaListService;->getMetaInfo(Ljava/lang/String;Ljava/lang/String;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static getModelNumber()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->getCurrentBluetoothName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 12
    .line 13
    :cond_0
    return-object v0
.end method

.method private static getPlayErrorCode()I
    .locals 1

    .line 1
    sget v0, Lcom/hiby/music/smartlink/server/JNIManager;->errorCode:I

    .line 2
    .line 3
    return v0
.end method

.method private static getPlayLists(Ljava/lang/String;II)[Lcom/hiby/music/smartlink/source/BriefListInfo;
    .locals 3

    .line 1
    invoke-static {p0, p1, p2}, Lcom/hiby/music/smartlink/service/MediaListService;->getPlayLists(Ljava/lang/String;II)[Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    array-length p1, p0

    .line 6
    const/4 p2, 0x0

    .line 7
    :goto_0
    if-ge p2, p1, :cond_2

    .line 8
    .line 9
    aget-object v0, p0, p2

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const-string v2, "unknown"

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Lcom/hiby/music/smartlink/source/BriefListInfo;->setName(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getUuid()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Lcom/hiby/music/smartlink/source/BriefListInfo;->setUuid(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v2, "getPlayLists name = "

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const-string v1, "MMMM"

    .line 61
    .line 62
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    add-int/lit8 p2, p2, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    return-object p0
.end method

.method private static getPlayMode()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getPlayMode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static getPlayState()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getPlayState()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static getPlayingCoverPath(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "."

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p0, ".png"

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method private static getPlaylistItems(Ljava/lang/String;II)[Lcom/hiby/music/smartlink/source/BriefSongInfo;
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "2#1@[05]"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const-string p0, "2#1@[05]sDefaultsAlbumsName"

    .line 29
    .line 30
    :cond_0
    const-string v0, "4#1@[03]"

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const-string v1, "sDefaultsAlbumsName"

    .line 37
    .line 38
    const-string v2, "@[05]"

    .line 39
    .line 40
    const-string v3, "@["

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v4, "@[03]"

    .line 50
    .line 51
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_1

    .line 73
    .line 74
    new-instance v0, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v5, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string v4, "sDefaultsArtistsName@["

    .line 105
    .line 106
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {p0, v0, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_2

    .line 141
    .line 142
    new-instance v0, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    new-instance v4, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-virtual {p0, v0, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    :cond_2
    const-string v0, "4#1@[04]"

    .line 181
    .line 182
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-eqz v0, :cond_4

    .line 187
    .line 188
    new-instance v0, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 191
    .line 192
    .line 193
    const-string v4, "@[04]"

    .line 194
    .line 195
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-eqz v0, :cond_3

    .line 217
    .line 218
    new-instance v0, Ljava/lang/StringBuilder;

    .line 219
    .line 220
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v5

    .line 230
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    new-instance v3, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    const-string v4, "sDefaultsStylesName@["

    .line 249
    .line 250
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    invoke-virtual {p0, v0, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object p0

    .line 261
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 262
    .line 263
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    if-eqz v0, :cond_4

    .line 285
    .line 286
    new-instance v0, Ljava/lang/StringBuilder;

    .line 287
    .line 288
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    new-instance v3, Ljava/lang/StringBuilder;

    .line 306
    .line 307
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    :cond_4
    invoke-static {p0, p1, p2}, Lcom/hiby/music/smartlink/service/MediaListService;->getPlaylistItems(Ljava/lang/String;II)[Lcom/hiby/music/smartlink/source/BriefSongInfo;

    .line 325
    .line 326
    .line 327
    move-result-object p0

    .line 328
    array-length p1, p0

    .line 329
    const/4 p2, 0x0

    .line 330
    const/4 v0, 0x0

    .line 331
    :goto_0
    if-ge v0, p1, :cond_9

    .line 332
    .line 333
    aget-object v1, p0, v0

    .line 334
    .line 335
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getSongName()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v2

    .line 339
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 340
    .line 341
    .line 342
    move-result v2

    .line 343
    const-string v3, "unknown"

    .line 344
    .line 345
    if-eqz v2, :cond_5

    .line 346
    .line 347
    invoke-virtual {v1, v3}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->setSongName(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    :cond_5
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getArtist()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 355
    .line 356
    .line 357
    move-result v2

    .line 358
    if-eqz v2, :cond_6

    .line 359
    .line 360
    invoke-virtual {v1, v3}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->setArtist(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    :cond_6
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getUuid()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 368
    .line 369
    .line 370
    move-result v2

    .line 371
    if-eqz v2, :cond_7

    .line 372
    .line 373
    invoke-virtual {v1, v3}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->setUuid(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    :cond_7
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getSongName()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    invoke-virtual {v2}, Ljava/lang/String;->getBytes()[B

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    array-length v3, v2

    .line 385
    add-int/lit8 v3, v3, -0x1

    .line 386
    .line 387
    aget-byte v3, v2, v3

    .line 388
    .line 389
    if-nez v3, :cond_8

    .line 390
    .line 391
    array-length v3, v2

    .line 392
    add-int/lit8 v3, v3, -0x1

    .line 393
    .line 394
    new-array v3, v3, [B

    .line 395
    .line 396
    array-length v4, v2

    .line 397
    add-int/lit8 v4, v4, -0x1

    .line 398
    .line 399
    invoke-static {v2, p2, v3, p2, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 400
    .line 401
    .line 402
    new-instance v2, Ljava/lang/String;

    .line 403
    .line 404
    invoke-direct {v2, v3}, Ljava/lang/String;-><init>([B)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v1, v2}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->setSongName(Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    :cond_8
    new-instance v2, Ljava/lang/StringBuilder;

    .line 411
    .line 412
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 413
    .line 414
    .line 415
    const-string v3, "getPlaylistItems return = "

    .line 416
    .line 417
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 418
    .line 419
    .line 420
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->getSongName()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v1

    .line 424
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 425
    .line 426
    .line 427
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v1

    .line 431
    const-string v2, "MMMM"

    .line 432
    .line 433
    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 434
    .line 435
    .line 436
    add-int/lit8 v0, v0, 0x1

    .line 437
    .line 438
    goto :goto_0

    .line 439
    :cond_9
    return-object p0
.end method

.method private static getPlaylistSize(Ljava/lang/String;)I
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "2#1@[05]"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const-string p0, "2#1@[05]sDefaultsAlbumsName"

    .line 29
    .line 30
    :cond_0
    const-string v0, "4#1@[03]"

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const-string v1, "sDefaultsAlbumsName"

    .line 37
    .line 38
    const-string v2, "@[05]"

    .line 39
    .line 40
    const-string v3, "@["

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v4, "@[03]"

    .line 50
    .line 51
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_1

    .line 73
    .line 74
    new-instance v0, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v5, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string v4, "sDefaultsArtistsName@["

    .line 105
    .line 106
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {p0, v0, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_2

    .line 141
    .line 142
    new-instance v0, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    new-instance v4, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    invoke-virtual {p0, v0, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    :cond_2
    const-string v0, "4#1@[04]"

    .line 181
    .line 182
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-eqz v0, :cond_4

    .line 187
    .line 188
    new-instance v0, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 191
    .line 192
    .line 193
    const-string v4, "@[04]"

    .line 194
    .line 195
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-eqz v0, :cond_3

    .line 217
    .line 218
    new-instance v0, Ljava/lang/StringBuilder;

    .line 219
    .line 220
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v5

    .line 230
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    new-instance v3, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    const-string v4, "sDefaultsStylesName@["

    .line 249
    .line 250
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    invoke-virtual {p0, v0, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object p0

    .line 261
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 262
    .line 263
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    if-eqz v0, :cond_4

    .line 285
    .line 286
    new-instance v0, Ljava/lang/StringBuilder;

    .line 287
    .line 288
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getUnkownStr()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    new-instance v3, Ljava/lang/StringBuilder;

    .line 306
    .line 307
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 325
    .line 326
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 327
    .line 328
    .line 329
    const-string v1, "getPlaylistSize name = "

    .line 330
    .line 331
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    const-string v1, "JNIManager"

    .line 342
    .line 343
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 344
    .line 345
    .line 346
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/MediaListService;->getPlaylistSize(Ljava/lang/String;)I

    .line 347
    .line 348
    .line 349
    move-result p0

    .line 350
    new-instance v0, Ljava/lang/StringBuilder;

    .line 351
    .line 352
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 353
    .line 354
    .line 355
    const-string v2, "getPlaylistSize return = "

    .line 356
    .line 357
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 368
    .line 369
    .line 370
    return p0
.end method

.method private static getProgress()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getProgress()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->startNotifyLoop()V

    .line 12
    .line 13
    .line 14
    :cond_0
    if-gez v0, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    :cond_1
    return v0
.end method

.method public static getScanState()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/service/ScanCtrlService;->getScanState()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static getSerialNumber()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Landroid/os/Build;->SERIAL:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private static getSofrwareVer()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ""

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method private static getSystemId()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private static getTrackInfoList(Ljava/lang/String;Ljava/lang/String;)[Lcom/hiby/music/smartlink/source/BriefTrackInfo;
    .locals 4

    .line 1
    invoke-static {p0, p1}, Lcom/hiby/music/smartlink/service/MediaListService;->getTrackInfoList(Ljava/lang/String;Ljava/lang/String;)[Lcom/hiby/music/smartlink/source/BriefTrackInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    array-length p1, p0

    .line 6
    const/4 v0, 0x0

    .line 7
    :goto_0
    if-ge v0, p1, :cond_2

    .line 8
    .line 9
    aget-object v1, p0, v0

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->getTrackName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "unknown"

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1, v3}, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->setTrackName(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->getUuid()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1, v3}, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->setUuid(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return-object p0
.end method

.method public static getTransferPathInUUID(Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "getTransferPathInUUID:uuid\uff1a  "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "JNIManager"

    .line 19
    .line 20
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    const-string v0, "<url>"

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const-string v2, "</>"

    .line 30
    .line 31
    invoke-virtual {p0, v2}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-ltz v0, :cond_1

    .line 36
    .line 37
    if-gez v3, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    add-int/lit8 v0, v0, 0x5

    .line 41
    .line 42
    invoke-virtual {p0, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    new-instance v4, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v5, "getTransferPathInUUID: substring"

    .line 52
    .line 53
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-static {v1, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v2}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v2, "get transfer path in uuid error, uuid: "

    .line 81
    .line 82
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    return-object p0
.end method

.method private static getUnkownStr()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget v1, Lcom/auraudio/music/libsmartlinkforserver/R$string;->unknow:I

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method private initHeartbeat()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->getInstance()Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->init(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->getInstance()Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lcom/hiby/music/smartlink/server/JNIManager$3;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/server/JNIManager$3;-><init>(Lcom/hiby/music/smartlink/server/JNIManager;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->setHeartbeatListener(Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HeartbeatListener;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static isBleConnnect()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/hiby/music/smartlink/server/BleServer;->mConnected:Z

    .line 2
    .line 3
    return v0
.end method

.method private static isServerConnect()I
    .locals 1

    .line 1
    sget v0, Lcom/hiby/music/smartlink/server/JNIManager;->IS_SERVER_CONNNECTED:I

    .line 2
    .line 3
    return v0
.end method

.method private static isServerOpen()I
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "HL_SERVER_START"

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
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :cond_0
    return v3
.end method

.method private static nativeUpdataCoverShow()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->isBleConnnect()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_cover([BI)I

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mPrepareLisenter:Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    new-instance v0, Lcom/hiby/music/smartlink/server/JNIManager$2;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/hiby/music/smartlink/server/JNIManager$2;-><init>()V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mPrepareLisenter:Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;

    .line 23
    .line 24
    :cond_1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mPrepareLisenter:Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->getCover(Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public static native native_close()V
.end method

.method public static native native_get_new_ip()V
.end method

.method public static native native_hl_notify_media_max_volume(I)I
.end method

.method public static native native_hl_notify_media_scan_state(ZILjava/lang/String;)I
.end method

.method private static native native_init(I)I
.end method

.method public static native native_notify_media_cover([BI)I
.end method

.method private static native native_notify_media_error_code(I)I
.end method

.method private static native native_notify_media_meta(Lcom/hiby/music/smartlink/source/BriefMetaInfo;)I
.end method

.method private static native native_notify_media_play_mode(I)I
.end method

.method private static native native_notify_media_play_state(I)I
.end method

.method public static native native_notify_media_progress(I)I
.end method

.method public static native native_notify_media_reset_data(Ljava/lang/String;)I
.end method

.method public static native native_notify_media_vol(I)I
.end method

.method private static native native_notify_play_list_name(Ljava/lang/String;)I
.end method

.method private static native native_notify_play_uuid(Ljava/lang/String;)I
.end method

.method public static native native_notify_set_file_data([BI)I
.end method

.method public static native native_notify_set_file_init(Ljava/lang/String;I)I
.end method

.method private static notifyOnSendFileDatas(II)V
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mOnSmartEventListener:Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0, p1}, Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;->onSendFileDatas(II)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private static notifyOnSendFileInit(ILjava/lang/String;I)V
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mOnSmartEventListener:Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0, p1, p2}, Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;->onSendFileInit(ILjava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private static onCloseCallBack(I)I
    .locals 0

    .line 1
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->btServer:Lcom/hiby/music/smartlink/server/BtServer;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/server/BtServer;->stopAdvertise()V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method private static onListenCallBack(I)I
    .locals 0

    .line 1
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->btServer:Lcom/hiby/music/smartlink/server/BtServer;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/server/BtServer;->acceptClient()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static onOpenCallBack(Ljava/lang/String;I)I
    .locals 0

    .line 1
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->btServer:Lcom/hiby/music/smartlink/server/BtServer;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    new-instance p0, Lcom/hiby/music/smartlink/server/BtServer;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/hiby/music/smartlink/server/BtServer;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->btServer:Lcom/hiby/music/smartlink/server/BtServer;

    .line 11
    .line 12
    :cond_0
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->btServer:Lcom/hiby/music/smartlink/server/BtServer;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/server/BtServer;->initClassicBluetooth()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method private static onReadCallBack(I[BI)I
    .locals 0

    .line 1
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->btServer:Lcom/hiby/music/smartlink/server/BtServer;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/smartlink/server/BtServer;->receive([BI)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static onWriteCallBack(I[BI)I
    .locals 0

    .line 1
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->btServer:Lcom/hiby/music/smartlink/server/BtServer;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/smartlink/server/BtServer;->send([BI)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static playNext()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->playNext()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static playPrev()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->playPrevious()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static playTrackUuid(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->serverCurPlaylistName:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->playTrackUuid(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static playUuid(Ljava/lang/String;Ljava/lang/String;)I
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->serverCurPlaylistName:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->playUuid(Ljava/lang/String;Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static registerVolumeReceiver(Landroid/content/Context;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "JNIManager.Receive.Volume.Change"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/hiby/music/smartlink/receiver/VolumeReceiver;

    .line 12
    .line 13
    invoke-direct {v1}, Lcom/hiby/music/smartlink/receiver/VolumeReceiver;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->volReceiver:Lcom/hiby/music/smartlink/receiver/VolumeReceiver;

    .line 17
    .line 18
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 19
    .line 20
    const/16 v2, 0x1a

    .line 21
    .line 22
    if-lt v1, v2, :cond_0

    .line 23
    .line 24
    sget-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->volReceiver:Lcom/hiby/music/smartlink/receiver/VolumeReceiver;

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    invoke-static {p0, v1, v0, v2}, Lcom/android/billingclient/api/F1;->a(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    sget-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->volReceiver:Lcom/hiby/music/smartlink/receiver/VolumeReceiver;

    .line 32
    .line 33
    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method

.method private static registerWifiReceiver(Landroid/content/Context;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "android.net.wifi.STATE_CHANGE"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "android.net.wifi.WIFI_STATE_CHANGED"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;

    .line 17
    .line 18
    invoke-static {}, Lcom/hiby/music/smartlink/server/WifiServer;->getInstance()Lcom/hiby/music/smartlink/server/WifiServer;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-direct {v1, v2}, Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;-><init>(Lcom/hiby/music/smartlink/server/WifiServer;)V

    .line 23
    .line 24
    .line 25
    sput-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->wifiReceiver:Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;

    .line 26
    .line 27
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 28
    .line 29
    const/16 v2, 0x1a

    .line 30
    .line 31
    if-lt v1, v2, :cond_0

    .line 32
    .line 33
    sget-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->wifiReceiver:Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;

    .line 34
    .line 35
    const/4 v2, 0x2

    .line 36
    invoke-static {p0, v1, v0, v2}, Lcom/android/billingclient/api/F1;->a(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    sget-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->wifiReceiver:Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;

    .line 41
    .line 42
    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void
.end method

.method public static removeFromPlaylist(Ljava/lang/String;Ljava/lang/String;ZI)I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p3, v0, :cond_0

    .line 3
    .line 4
    filled-new-array {p1}, [Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string p3, "={8}"

    .line 10
    .line 11
    invoke-virtual {p1, p3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 20
    .line 21
    invoke-virtual {p3, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0, p1, p2}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->removeFromPlaylist(Ljava/lang/String;[Ljava/lang/String;Z)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-lez p0, :cond_1

    .line 29
    .line 30
    new-instance p1, Landroid/content/Intent;

    .line 31
    .line 32
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string p2, "JNIManager.hi.song.list.update"

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 38
    .line 39
    .line 40
    sget-object p2, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {p2}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p2, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 47
    .line 48
    .line 49
    :cond_1
    return p0
.end method

.method public static renamePlaylist(Ljava/lang/String;Ljava/lang/String;)I
    .locals 1

    .line 1
    invoke-static {p0, p1}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->renamePlaylist(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 18
    .line 19
    .line 20
    new-instance p1, Landroid/content/Intent;

    .line 21
    .line 22
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v0, "JNIManager.hi.song.list.update"

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 31
    .line 32
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 37
    .line 38
    .line 39
    :cond_0
    return p0
.end method

.method public static setBlueToothPermission(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/hiby/music/smartlink/server/JNIManager;->hasBlueToothPermission:Z

    .line 2
    .line 3
    return-void
.end method

.method private static setClientIP(I)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/util/IPutil;->intToIp_reverse(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->java_client_ip:Ljava/lang/String;

    .line 6
    .line 7
    return-void
.end method

.method private static setConfigs(Ljava/lang/String;Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/hiby/music/smartlink/service/DeviceCfgService;->setConfigs(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static setCoverSize(II)I
    .locals 0

    const/4 p0, 0x0

    return p0
.end method

.method public static setDeleteActivityName(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "setDeleteActivityName = "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "JNIManager"

    .line 19
    .line 20
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->deleteActivityName:Ljava/lang/String;

    .line 24
    .line 25
    return-void
.end method

.method public static setDeleteFragmentName(Ljava/lang/String;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->deleteFragmentName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public static setFileDataCallback([BI)I
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    sget-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->byte_datas:[B

    .line 7
    .line 8
    invoke-static {v1, p0, p1}, Lcom/hiby/music/smartlink/server/JNIManager;->appendDatas([B[BI)[B

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->byte_datas:[B

    .line 13
    .line 14
    const-string p0, "JNIManager"

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v2, "setFileDataCallback byte_datas:"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    sget-object v2, Lcom/hiby/music/smartlink/server/JNIManager;->byte_datas:[B

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v2, " - file length:"

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    sget v2, Lcom/hiby/music/smartlink/server/JNIManager;->mTransferCacheFileLength:I

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {p0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    sget-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->byte_datas:[B

    .line 49
    .line 50
    array-length v1, p0

    .line 51
    sget v2, Lcom/hiby/music/smartlink/server/JNIManager;->mTransferCacheFileLength:I

    .line 52
    .line 53
    if-lt v1, v2, :cond_0

    .line 54
    .line 55
    array-length p0, p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    if-lez p0, :cond_0

    .line 57
    .line 58
    :try_start_1
    new-instance p0, Ljava/io/FileOutputStream;

    .line 59
    .line 60
    sget-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->mTransferCacheFile:Ljava/io/File;

    .line 61
    .line 62
    const/4 v2, 0x1

    .line 63
    invoke-direct {p0, v1, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V

    .line 64
    .line 65
    .line 66
    sget-object v1, Lcom/hiby/music/smartlink/server/JNIManager;->byte_datas:[B

    .line 67
    .line 68
    invoke-virtual {p0, v1}, Ljava/io/FileOutputStream;->write([B)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/io/OutputStream;->flush()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Ljava/io/FileOutputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :catchall_0
    move-exception p0

    .line 79
    goto :goto_1

    .line 80
    :catch_0
    move-exception p0

    .line 81
    :try_start_2
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 85
    const/4 p0, 0x0

    .line 86
    invoke-static {p0, p1}, Lcom/hiby/music/smartlink/server/JNIManager;->notifyOnSendFileDatas(II)V

    .line 87
    .line 88
    .line 89
    return p0

    .line 90
    :goto_1
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 91
    throw p0
.end method

.method public static setFileInitCallback(Ljava/lang/String;I)I
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "setFileInitCallback name:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, " - len:"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "JNIManager"

    .line 27
    .line 28
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const/4 v1, 0x0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    invoke-static {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->getTransferPathInUUID(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sput-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mTransferCacheFilePath:Ljava/lang/String;

    .line 43
    .line 44
    sput p1, Lcom/hiby/music/smartlink/server/JNIManager;->mTransferCacheFileLength:I

    .line 45
    .line 46
    new-array v0, v1, [B

    .line 47
    .line 48
    sput-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->byte_datas:[B

    .line 49
    .line 50
    new-instance v0, Ljava/io/File;

    .line 51
    .line 52
    sget-object v2, Lcom/hiby/music/smartlink/server/JNIManager;->mTransferCacheFilePath:Ljava/lang/String;

    .line 53
    .line 54
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    sput-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mTransferCacheFile:Ljava/io/File;

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_0

    .line 64
    .line 65
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mTransferCacheFile:Ljava/io/File;

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 68
    .line 69
    .line 70
    :cond_0
    :try_start_0
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mTransferCacheFile:Ljava/io/File;

    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/io/File;->createNewFile()Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :catch_0
    move-exception v0

    .line 77
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    :goto_0
    invoke-static {v1, p0, p1}, Lcom/hiby/music/smartlink/server/JNIManager;->notifyOnSendFileInit(ILjava/lang/String;I)V

    .line 81
    .line 82
    .line 83
    return v1
.end method

.method public static setOnScanListener(Lcom/hiby/music/smartlink/server/JNIManager$OnScanListener;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->onScanListener:Lcom/hiby/music/smartlink/server/JNIManager$OnScanListener;

    .line 2
    .line 3
    return-void
.end method

.method public static setPlayMode(I)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->setPlayMode(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static setPlayState(I)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->setPlayState(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static setPlayVol(I)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->setVolume(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static setPlaylistName(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->ownerName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_6

    .line 14
    .line 15
    const-string p0, "FavouriteList"

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->ownerName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    new-instance p0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v0, "1#1@[08]"

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->ownerName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->serverCurPlaylistName:Ljava/lang/String;

    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :cond_0
    const-string p0, "|.RecentlyPlaylist.|"

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->ownerName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-eqz p0, :cond_1

    .line 63
    .line 64
    new-instance p0, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string v0, "1#1@[09]"

    .line 70
    .line 71
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->ownerName()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->serverCurPlaylistName:Ljava/lang/String;

    .line 86
    .line 87
    goto/16 :goto_0

    .line 88
    .line 89
    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    const-string v0, "2#1@[02]"

    .line 95
    .line 96
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->ownerName()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->serverCurPlaylistName:Ljava/lang/String;

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_2
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 114
    .line 115
    if-eqz v0, :cond_6

    .line 116
    .line 117
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 118
    .line 119
    const-string v0, "2#1@[05]"

    .line 120
    .line 121
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_3

    .line 126
    .line 127
    new-instance v0, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->serverCurPlaylistName:Ljava/lang/String;

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_3
    const-string v0, "2#1@[03]"

    .line 150
    .line 151
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_4

    .line 156
    .line 157
    new-instance v0, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->serverCurPlaylistName:Ljava/lang/String;

    .line 177
    .line 178
    goto :goto_0

    .line 179
    :cond_4
    const-string v0, "2#1@[04]"

    .line 180
    .line 181
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    if-eqz v0, :cond_5

    .line 186
    .line 187
    new-instance v0, Ljava/lang/StringBuilder;

    .line 188
    .line 189
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->style()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->serverCurPlaylistName:Ljava/lang/String;

    .line 207
    .line 208
    goto :goto_0

    .line 209
    :cond_5
    sput-object p0, Lcom/hiby/music/smartlink/server/JNIManager;->serverCurPlaylistName:Ljava/lang/String;

    .line 210
    .line 211
    :cond_6
    :goto_0
    return-void
.end method

.method public static setProgress(J)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->setProgress(J)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static setScanMusic(Z)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/ScanCtrlService;->setScanMusic(Z)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static startScanMusic(Ljava/lang/String;)I
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->onScanListener:Lcom/hiby/music/smartlink/server/JNIManager$OnScanListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/hiby/music/smartlink/server/JNIManager$OnScanListener;->onScanStart()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/ScanCtrlService;->startScanMusic(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public static stopScanMusic(Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/ScanCtrlService;->stopScanMusic(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static waiteClientDisconnect()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->deinit()V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x3

    .line 19
    invoke-static {v0}, Lcom/hiby/music/smartlink/util/EventScheduler;->waiteClientDisconnect(I)V

    .line 20
    .line 21
    .line 22
    const-string v0, "JNIManager"

    .line 23
    .line 24
    const-string v1, "app exit waiteClientDisconnect"

    .line 25
    .line 26
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method


# virtual methods
.method public deinit()V
    .locals 1

    .line 1
    sget-boolean v0, Lcom/hiby/music/smartlink/server/JNIManager;->hasBlueToothPermission:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/BleServer;->setServerState(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->native_close()V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public getServerIP()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/JNIManager;->java_server_ip:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWifiState()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/server/JNIManager;->WIFI_STATE:I

    .line 2
    .line 3
    return v0
.end method

.method public haveClien()Z
    .locals 2

    .line 1
    sget v0, Lcom/hiby/music/smartlink/server/JNIManager;->IS_SERVER_CONNNECTED:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    return v1
.end method

.method public init(Landroid/content/Context;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    sput-object p1, Lcom/hiby/music/smartlink/server/JNIManager;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    sget-object p1, Lcom/hiby/music/smartlink/server/JNIManager;->mHandler:Landroid/os/Handler;

    .line 8
    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    new-instance p1, Landroid/os/Handler;

    .line 12
    .line 13
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object p1, Lcom/hiby/music/smartlink/server/JNIManager;->mHandler:Landroid/os/Handler;

    .line 17
    .line 18
    :cond_1
    sget-boolean p1, Lcom/hiby/music/smartlink/server/JNIManager;->hasBlueToothPermission:Z

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    invoke-static {v1}, Lcom/hiby/music/smartlink/server/BleServer;->setServerState(Z)V

    .line 24
    .line 25
    .line 26
    :cond_2
    invoke-static {}, Lcom/hiby/music/smartlink/server/WifiServer;->getAllWifiIp()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lcom/hiby/music/smartlink/server/JNIManager;->java_server_ip:Ljava/lang/String;

    .line 31
    .line 32
    new-instance p1, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v2, "JNIManager java_server_ip : "

    .line 38
    .line 39
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lcom/hiby/music/smartlink/server/JNIManager;->java_server_ip:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const-string v2, "JNIManager"

    .line 52
    .line 53
    invoke-static {v2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/hiby/music/smartlink/server/JNIManager;->java_server_ip:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_3

    .line 63
    .line 64
    iput v0, p0, Lcom/hiby/music/smartlink/server/JNIManager;->WIFI_STATE:I

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    const/4 p1, 0x3

    .line 68
    iput p1, p0, Lcom/hiby/music/smartlink/server/JNIManager;->WIFI_STATE:I

    .line 69
    .line 70
    :goto_0
    invoke-direct {p0}, Lcom/hiby/music/smartlink/server/JNIManager;->initHeartbeat()V

    .line 71
    .line 72
    .line 73
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_init(I)I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-nez p1, :cond_4

    .line 78
    .line 79
    const/4 v0, 0x1

    .line 80
    :cond_4
    return v0
.end method

.method public removeSmartLinkEventListener()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-object v0, Lcom/hiby/music/smartlink/server/JNIManager;->mOnSmartEventListener:Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;

    .line 3
    .line 4
    return-void
.end method

.method public setServerIP(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/server/JNIManager;->java_server_ip:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public setSmartLinkEventListener(Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;)V
    .locals 0

    .line 1
    sput-object p1, Lcom/hiby/music/smartlink/server/JNIManager;->mOnSmartEventListener:Lcom/hiby/music/smartlink/service/BaseService$OnSmartLinkEventListener;

    .line 2
    .line 3
    return-void
.end method

.method public setWifiState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/server/JNIManager;->WIFI_STATE:I

    .line 2
    .line 3
    return-void
.end method
