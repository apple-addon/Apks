.class public Lcom/hiby/music/smartlink/util/NotifyProgressHandler;
.super Landroid/os/Handler;
.source "SourceFile"


# static fields
.field private static notifyProgressHandler:Lcom/hiby/music/smartlink/util/NotifyProgressHandler;


# instance fields
.field private final BLE_PERIOD:I

.field private final MESSAGE_UPDATE_PROGRESS:I

.field private final M_PERIOD:I

.field private keepLoop:Z

.field private mPeriod:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>(Landroid/os/Looper;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->keepLoop:Z

    .line 6
    .line 7
    const/16 p1, 0x66

    .line 8
    .line 9
    iput p1, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->MESSAGE_UPDATE_PROGRESS:I

    .line 10
    .line 11
    const/16 p1, 0x320

    .line 12
    .line 13
    iput p1, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->M_PERIOD:I

    .line 14
    .line 15
    const/16 p1, 0x3e8

    .line 16
    .line 17
    iput p1, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->BLE_PERIOD:I

    .line 18
    .line 19
    iput p1, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->mPeriod:I

    .line 20
    .line 21
    return-void
.end method

.method public static getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->notifyProgressHandler:Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 6
    .line 7
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;-><init>(Landroid/os/Looper;)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->notifyProgressHandler:Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 15
    .line 16
    :cond_0
    sget-object v0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->notifyProgressHandler:Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 17
    .line 18
    return-object v0
.end method

.method private getPeriod()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->isBleConnnect()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/16 v0, 0x3e8

    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    const/16 v0, 0x320

    .line 14
    .line 15
    return v0
.end method

.method private static updateProgress()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getPlayState()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPosition()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-gez v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    :cond_1
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_progress(I)I

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 3

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/16 v0, 0x66

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    iget-boolean p1, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->keepLoop:Z

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->updateProgress()V

    .line 12
    .line 13
    .line 14
    iget p1, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->mPeriod:I

    .line 15
    .line 16
    int-to-long v1, p1

    .line 17
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public startLoop()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->keepLoop:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->keepLoop:Z

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getPeriod()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->mPeriod:I

    .line 14
    .line 15
    const/16 v1, 0x66

    .line 16
    .line 17
    int-to-long v2, v0

    .line 18
    invoke-virtual {p0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public stopLoop()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->keepLoop:Z

    .line 3
    .line 4
    const/16 v0, 0x66

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
