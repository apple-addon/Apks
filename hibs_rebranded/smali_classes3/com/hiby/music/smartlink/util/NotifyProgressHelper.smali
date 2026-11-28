.class public Lcom/hiby/music/smartlink/util/NotifyProgressHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/smartlink/util/NotifyProgressHelper$NotifyProgressRunnable;
    }
.end annotation


# static fields
.field public static mInstance:Lcom/hiby/music/smartlink/util/NotifyProgressHelper;


# instance fields
.field private final BLE_PERIOD:I

.field private final M_PERIOD:I

.field private keepLoop:Z

.field private mNotifyRunnable:Lcom/hiby/music/smartlink/util/NotifyProgressHelper$NotifyProgressRunnable;

.field private mNotifyThread:Ljava/lang/Thread;

.field private mPeriod:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->keepLoop:Z

    .line 6
    .line 7
    const/16 v0, 0x320

    .line 8
    .line 9
    iput v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->M_PERIOD:I

    .line 10
    .line 11
    const/16 v0, 0x3e8

    .line 12
    .line 13
    iput v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->BLE_PERIOD:I

    .line 14
    .line 15
    iput v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->mPeriod:I

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->init()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic access$000(Lcom/hiby/music/smartlink/util/NotifyProgressHelper;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->keepLoop:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/hiby/music/smartlink/util/NotifyProgressHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->updateProgress()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/hiby/music/smartlink/util/NotifyProgressHelper;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->mPeriod:I

    .line 2
    .line 3
    return p0
.end method

.method public static getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHelper;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->mInstance:Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->mInstance:Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->mInstance:Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 13
    .line 14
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

.method private init()V
    .locals 1

    .line 1
    new-instance v0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper$NotifyProgressRunnable;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper$NotifyProgressRunnable;-><init>(Lcom/hiby/music/smartlink/util/NotifyProgressHelper;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->mNotifyRunnable:Lcom/hiby/music/smartlink/util/NotifyProgressHelper$NotifyProgressRunnable;

    .line 7
    .line 8
    return-void
.end method

.method private updateProgress()V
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
.method public startNotifyLoop()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->keepLoop:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->getPeriod()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->mPeriod:I

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->keepLoop:Z

    .line 14
    .line 15
    new-instance v0, Ljava/lang/Thread;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->mNotifyRunnable:Lcom/hiby/music/smartlink/util/NotifyProgressHelper$NotifyProgressRunnable;

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->mNotifyThread:Ljava/lang/Thread;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public stopNotifyLoop()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->keepLoop:Z

    .line 3
    .line 4
    return-void
.end method
