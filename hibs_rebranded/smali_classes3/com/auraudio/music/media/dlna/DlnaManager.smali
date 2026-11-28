.class public Lcom/auraudio/music/media/dlna/DlnaManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/media/dlna/DlnaManager$OnPlayStatusNotify;,
        Lcom/auraudio/music/media/dlna/DlnaManager$OnDeviceNotifyFunc;,
        Lcom/auraudio/music/media/dlna/DlnaManager$InstanceHolder;
    }
.end annotation


# instance fields
.field private _lock:Ljava/lang/Object;

.field private dmcCallback:Lcom/hiby/dlna/dlnaserver/IDMCCallback;

.field private dmcService:Lcom/hiby/dlna/dlnaserver/IDMCService;

.field private dmcServiceConnection:Landroid/content/ServiceConnection;

.field private final dmrDevices:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/hiby/dlna/dlnaserver/DlnaDevice;",
            ">;"
        }
    .end annotation
.end field

.field private dmrDevicesVersion:J

.field private final isDisposing:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private onDeviceNotifyFunc:Lcom/auraudio/music/media/dlna/DlnaManager$OnDeviceNotifyFunc;

.field private onPlayStatusNotify:Lcom/auraudio/music/media/dlna/DlnaManager$OnPlayStatusNotify;

.field private targetDmrDevice:Lcom/hiby/dlna/dlnaserver/DlnaDevice;


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->_lock:Ljava/lang/Object;

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->isDisposing:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    new-instance v0, Lcom/auraudio/music/media/dlna/DlnaManager$1;

    invoke-direct {v0, p0}, Lcom/auraudio/music/media/dlna/DlnaManager$1;-><init>(Lcom/auraudio/music/media/dlna/DlnaManager;)V

    iput-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcCallback:Lcom/hiby/dlna/dlnaserver/IDMCCallback;

    .line 6
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevices:Ljava/util/Map;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/media/dlna/DlnaManager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/dlna/DlnaManager;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/media/dlna/DlnaManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/dlna/DlnaManager;->lambda$setTargetDmrDevice$1()V

    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/media/dlna/DlnaManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcPlay()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/media/dlna/DlnaManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcPlayPause()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/media/dlna/DlnaManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcSetAvTransportUriAsCurrent()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/media/dlna/DlnaManager;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcPlaySeek(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/media/dlna/DlnaManager;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevices:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$308(Lcom/auraudio/music/media/dlna/DlnaManager;)J
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevicesVersion:J

    .line 2
    .line 3
    const-wide/16 v2, 0x1

    .line 4
    .line 5
    add-long/2addr v2, v0

    .line 6
    iput-wide v2, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevicesVersion:J

    .line 7
    .line 8
    return-wide v0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/auraudio/music/media/dlna/DlnaManager$OnDeviceNotifyFunc;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->onDeviceNotifyFunc:Lcom/auraudio/music/media/dlna/DlnaManager$OnDeviceNotifyFunc;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/hiby/dlna/dlnaserver/DlnaDevice;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->targetDmrDevice:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/auraudio/music/media/dlna/DlnaManager$OnPlayStatusNotify;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->onPlayStatusNotify:Lcom/auraudio/music/media/dlna/DlnaManager$OnPlayStatusNotify;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/hiby/dlna/dlnaserver/IDMCService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcService:Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$702(Lcom/auraudio/music/media/dlna/DlnaManager;Lcom/hiby/dlna/dlnaserver/IDMCService;)Lcom/hiby/dlna/dlnaserver/IDMCService;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcService:Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$800(Lcom/auraudio/music/media/dlna/DlnaManager;)Lcom/hiby/dlna/dlnaserver/IDMCCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcCallback:Lcom/hiby/dlna/dlnaserver/IDMCCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/media/dlna/DlnaManager;)Landroid/content/ServiceConnection;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcServiceConnection:Landroid/content/ServiceConnection;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$902(Lcom/auraudio/music/media/dlna/DlnaManager;Landroid/content/ServiceConnection;)Landroid/content/ServiceConnection;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcServiceConnection:Landroid/content/ServiceConnection;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic b(Lcom/auraudio/music/media/dlna/DlnaManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/dlna/DlnaManager;->lambda$dmcSearchDmr$0()V

    return-void
.end method

.method private dmcPlay()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcPlayControl(I)V

    .line 3
    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    check-cast v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 18
    .line 19
    const-string v1, "PLAYING"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setDmcPlayingState(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method private dmcPlayControl(I)V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcService:Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->targetDmrDevice:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 4
    .line 5
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    invoke-interface {v0, v1, p1, v2}, Lcom/hiby/dlna/dlnaserver/IDMCService;->playControl(Ljava/lang/String;ILjava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catch_0
    move-exception p1

    .line 14
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method

.method private dmcPlayPause()V
    .locals 2

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcPlayControl(I)V

    .line 3
    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    check-cast v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 18
    .line 19
    const-string v1, "PAUSED_PLAYBACK"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setDmcPlayingState(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method private dmcPlaySeek(J)V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcService:Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->targetDmrDevice:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 4
    .line 5
    iget-object v1, v1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, "00:"

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-static {p1, p2}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const/4 p2, 0x4

    .line 29
    invoke-interface {v0, v1, p2, p1}, Lcom/hiby/dlna/dlnaserver/IDMCService;->playControl(Ljava/lang/String;ILjava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception p1

    .line 34
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method

.method private dmcPlayStop()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcPlayControl(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private dmcSetAvTransportURI(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "$$"

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "###dmcSetAvTransportURI uri: "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, p7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance p2, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 74
    .line 75
    .line 76
    const-string p3, "###param:"

    .line 77
    .line 78
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    iget-object p2, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcService:Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 92
    .line 93
    iget-object p3, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->targetDmrDevice:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 94
    .line 95
    iget-object p3, p3, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 96
    .line 97
    const/4 p4, 0x0

    .line 98
    invoke-interface {p2, p3, p4, p1}, Lcom/hiby/dlna/dlnaserver/IDMCService;->playControl(Ljava/lang/String;ILjava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :catch_0
    move-exception p1

    .line 103
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 104
    .line 105
    .line 106
    :goto_0
    return-void
.end method

.method private dmcSetAvTransportUriAsCurrent()V
    .locals 13

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playOrPause(Z)Z

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Ljava/lang/String;

    .line 24
    .line 25
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 26
    .line 27
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Ljava/lang/Integer;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    new-instance v3, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0}, Lcom/auraudio/music/media/dlna/DlnaManager;->getApiHostUrlPrefix()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v4, "/file/get?path="

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-static {v2}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    const-string v4, "[common]"

    .line 66
    .line 67
    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_0

    .line 72
    .line 73
    const/16 v3, 0x8

    .line 74
    .line 75
    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    move-object v3, v2

    .line 80
    :cond_0
    const-string v4, "http://"

    .line 81
    .line 82
    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-nez v4, :cond_2

    .line 87
    .line 88
    const-string v4, "https://"

    .line 89
    .line 90
    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    move-object v6, v3

    .line 98
    goto :goto_1

    .line 99
    :cond_2
    :goto_0
    move-object v6, v2

    .line 100
    :goto_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    sget-object v3, Lcom/auraudio/music/smartplayer/utils/RecorderL;->sign:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {v2, v3}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    const/4 v4, -0x1

    .line 143
    if-eq v3, v4, :cond_3

    .line 144
    .line 145
    invoke-virtual {v2, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    move-object v9, v1

    .line 150
    goto :goto_2

    .line 151
    :cond_3
    move-object v9, v2

    .line 152
    :goto_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-direct {p0}, Lcom/auraudio/music/media/dlna/DlnaManager;->getApiHostUrlPrefix()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    const-string v2, "/player/cover"

    .line 165
    .line 166
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string v2, "?r="

    .line 170
    .line 171
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 175
    .line 176
    .line 177
    move-result-wide v2

    .line 178
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v10

    .line 185
    new-instance v1, Ljava/lang/StringBuilder;

    .line 186
    .line 187
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    const-string v0, ""

    .line 194
    .line 195
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v11

    .line 202
    new-instance v0, Ljava/lang/StringBuilder;

    .line 203
    .line 204
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 205
    .line 206
    .line 207
    const-string v1, "00:"

    .line 208
    .line 209
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentAudioDuration()I

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    int-to-long v1, v1

    .line 221
    invoke-static {v1, v2}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v12

    .line 232
    move-object v5, p0

    .line 233
    invoke-direct/range {v5 .. v12}, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcSetAvTransportURI(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    return-void
.end method

.method private getApiHostUrlPrefix()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->getHostIp()Ljava/lang/String;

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
    const-string v2, "http://"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v0, ":"

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    sget v0, Lcom/auraudio/music/media/api/MediaServer;->HTTP_SERVER_PORT:I

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/media/dlna/DlnaManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/dlna/DlnaManager$InstanceHolder;->access$100()Lcom/auraudio/music/media/dlna/DlnaManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private synthetic lambda$dmcSearchDmr$0()V
    .locals 8

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevices:Ljava/util/Map;

    .line 2
    .line 3
    monitor-enter v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :try_start_1
    iget-wide v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevicesVersion:J

    .line 5
    .line 6
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 7
    :try_start_2
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v3, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcService:Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 13
    .line 14
    const/4 v4, 0x1

    .line 15
    invoke-interface {v3, v0, v4}, Lcom/hiby/dlna/dlnaserver/IDMCService;->getOnLineDevices(Ljava/util/List;I)V

    .line 16
    .line 17
    .line 18
    iget-object v3, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevices:Ljava/util/Map;

    .line 19
    .line 20
    monitor-enter v3
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 21
    :try_start_3
    iget-wide v5, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevicesVersion:J

    .line 22
    .line 23
    cmp-long v7, v1, v5

    .line 24
    .line 25
    if-nez v7, :cond_2

    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevices:Ljava/util/Map;

    .line 28
    .line 29
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 30
    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 47
    .line 48
    iget v2, v1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->stateNow:I

    .line 49
    .line 50
    if-eqz v2, :cond_0

    .line 51
    .line 52
    iget-object v2, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevices:Ljava/util/Map;

    .line 53
    .line 54
    iget-object v5, v1, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 55
    .line 56
    invoke-interface {v2, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    iget-wide v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevicesVersion:J

    .line 63
    .line 64
    const-wide/16 v5, 0x1

    .line 65
    .line 66
    add-long/2addr v0, v5

    .line 67
    iput-wide v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevicesVersion:J

    .line 68
    .line 69
    :cond_2
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 70
    :try_start_4
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcService:Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 71
    .line 72
    invoke-interface {v0, v4}, Lcom/hiby/dlna/dlnaserver/IDMCService;->searchDevice(I)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 73
    .line 74
    .line 75
    goto :goto_3

    .line 76
    :catch_0
    move-exception v0

    .line 77
    goto :goto_2

    .line 78
    :goto_1
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 79
    :try_start_6
    throw v0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 80
    :catchall_1
    move-exception v1

    .line 81
    :try_start_7
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 82
    :try_start_8
    throw v1
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    .line 83
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 84
    .line 85
    .line 86
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->onDeviceNotifyFunc:Lcom/auraudio/music/media/dlna/DlnaManager$OnDeviceNotifyFunc;

    .line 87
    .line 88
    if-eqz v0, :cond_3

    .line 89
    .line 90
    const/4 v1, 0x0

    .line 91
    invoke-interface {v0, v1}, Lcom/auraudio/music/media/dlna/DlnaManager$OnDeviceNotifyFunc;->onNotify(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V

    .line 92
    .line 93
    .line 94
    :cond_3
    return-void
.end method

.method private synthetic lambda$setTargetDmrDevice$1()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcSetAvTransportUriAsCurrent()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcPlay()V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->isDisposing:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->_lock:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v0

    .line 15
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcService:Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcPlayStop()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    :try_start_1
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcService:Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 23
    .line 24
    invoke-interface {v1, v2}, Lcom/hiby/dlna/dlnaserver/IDMCService;->start_stop_DMC(Z)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    goto :goto_1

    .line 30
    :catch_0
    move-exception v1

    .line 31
    :try_start_2
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget-object v3, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->targetDmrDevice:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    instance-of v3, v1, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 48
    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    move-object v3, v1

    .line 52
    check-cast v3, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 53
    .line 54
    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setDMCing(Z)V

    .line 55
    .line 56
    .line 57
    check-cast v1, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 58
    .line 59
    invoke-virtual {v1, v4}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setDmcPlayingState(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    iput-object v4, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->targetDmrDevice:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 63
    .line 64
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcServiceConnection:Landroid/content/ServiceConnection;

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iget-object v3, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcServiceConnection:Landroid/content/ServiceConnection;

    .line 73
    .line 74
    invoke-virtual {v1, v3}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 75
    .line 76
    .line 77
    iput-object v4, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcServiceConnection:Landroid/content/ServiceConnection;

    .line 78
    .line 79
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevices:Ljava/util/Map;

    .line 80
    .line 81
    monitor-enter v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 82
    :try_start_3
    iget-object v3, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevices:Ljava/util/Map;

    .line 83
    .line 84
    invoke-interface {v3}, Ljava/util/Map;->clear()V

    .line 85
    .line 86
    .line 87
    iget-wide v5, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevicesVersion:J

    .line 88
    .line 89
    const-wide/16 v7, 0x1

    .line 90
    .line 91
    add-long/2addr v5, v7

    .line 92
    iput-wide v5, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevicesVersion:J

    .line 93
    .line 94
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 95
    :try_start_4
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->isDisposing:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 96
    .line 97
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 98
    .line 99
    .line 100
    iput-object v4, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcService:Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 101
    .line 102
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 103
    return-void

    .line 104
    :catchall_1
    move-exception v2

    .line 105
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 106
    :try_start_6
    throw v2

    .line 107
    :goto_1
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 108
    throw v1
.end method

.method public dmcSearchDmr()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/auraudio/music/media/dlna/a;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/media/dlna/a;-><init>(Lcom/auraudio/music/media/dlna/DlnaManager;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public getDmrDevices()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/hiby/dlna/dlnaserver/DlnaDevice;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevices:Ljava/util/Map;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmrDevices:Ljava/util/Map;

    .line 7
    .line 8
    invoke-direct {v1, v2}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    .line 9
    .line 10
    .line 11
    monitor-exit v0

    .line 12
    return-object v1

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw v1
.end method

.method public getTargetDmrDevice()Lcom/hiby/dlna/dlnaserver/DlnaDevice;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->targetDmrDevice:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 2
    .line 3
    return-object v0
.end method

.method public hasTargetDmrDevice()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->targetDmrDevice:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public isDisposing()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->isDisposing:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public setOnDeviceNotifyFunc(Lcom/auraudio/music/media/dlna/DlnaManager$OnDeviceNotifyFunc;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->onDeviceNotifyFunc:Lcom/auraudio/music/media/dlna/DlnaManager$OnDeviceNotifyFunc;

    .line 2
    .line 3
    return-void
.end method

.method public setOnPlayStatusNotify(Lcom/auraudio/music/media/dlna/DlnaManager$OnPlayStatusNotify;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->onPlayStatusNotify:Lcom/auraudio/music/media/dlna/DlnaManager$OnPlayStatusNotify;

    .line 2
    .line 3
    return-void
.end method

.method public setTargetDmrDevice(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->targetDmrDevice:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/media/dlna/DlnaManager;->hasTargetDmrDevice()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance v0, Lcom/auraudio/music/media/dlna/b;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/media/dlna/b;-><init>(Lcom/auraudio/music/media/dlna/DlnaManager;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public startDmc(Landroid/content/Context;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->_lock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcService:Lcom/hiby/dlna/dlnaserver/IDMCService;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->isDisposing:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    const-string v0, "###startDmc###"

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lcom/auraudio/music/media/dlna/DlnaManager$2;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/auraudio/music/media/dlna/DlnaManager$2;-><init>(Lcom/auraudio/music/media/dlna/DlnaManager;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcServiceConnection:Landroid/content/ServiceConnection;

    .line 34
    .line 35
    new-instance v0, Landroid/content/Intent;

    .line 36
    .line 37
    const-class v1, Lcom/hiby/dlna/dlnaserver/service/DMCService;

    .line 38
    .line 39
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcServiceConnection:Landroid/content/ServiceConnection;

    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    invoke-virtual {p1, v0, v1, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    check-cast p1, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 61
    .line 62
    new-instance v0, Lcom/auraudio/music/media/dlna/DlnaManager$3;

    .line 63
    .line 64
    invoke-direct {v0, p0}, Lcom/auraudio/music/media/dlna/DlnaManager$3;-><init>(Lcom/auraudio/music/media/dlna/DlnaManager;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setDmcController(Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    return-void

    .line 71
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    throw p1
.end method

.method public stopDmc()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/dlna/DlnaManager;->dmcPlayStop()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/media/dlna/DlnaManager;->targetDmrDevice:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    check-cast v1, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setDMCing(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setDmcPlayingState(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method
