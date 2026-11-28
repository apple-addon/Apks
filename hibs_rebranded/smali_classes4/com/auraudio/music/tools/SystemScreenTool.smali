.class public Lcom/auraudio/music/tools/SystemScreenTool;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static keyguardManager:Landroid/app/KeyguardManager;

.field private static mInstance:Lcom/auraudio/music/tools/SystemScreenTool;

.field private static mKeylock:Landroid/app/KeyguardManager$KeyguardLock;


# instance fields
.field private final COUNT_TRY_MAX:I

.field private final TIME_DELAY:I

.field private final TIME_UPDATE_PROGRESS_DELAY:I

.field private final UPDATE_DATAS:I

.field private final UPDATE_PROGRESS:I

.field private mBitmapForSend:Landroid/graphics/Bitmap;

.field private mDeviceHeight:I

.field private mDeviceWidth:I

.field private mHandle:Landroid/os/Handler;

.field private mLogger:Lorg/apache/log4j/Logger;

.field private mRemoteClientObjectTarget:Lcom/bumptech/glide/request/target/j;

.field private mRemoteControlClient:Landroid/media/RemoteControlClient;

.field private mRequestBuilder:LI2/b;

.field private mSystemScreenState:Z

.field private mTryCount:I


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/auraudio/music/tools/SystemScreenTool;

    .line 5
    .line 6
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mLogger:Lorg/apache/log4j/Logger;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mSystemScreenState:Z

    .line 14
    .line 15
    const/16 v1, 0x67

    .line 16
    .line 17
    iput v1, p0, Lcom/auraudio/music/tools/SystemScreenTool;->UPDATE_DATAS:I

    .line 18
    .line 19
    const/16 v1, 0x68

    .line 20
    .line 21
    iput v1, p0, Lcom/auraudio/music/tools/SystemScreenTool;->UPDATE_PROGRESS:I

    .line 22
    .line 23
    const/16 v1, 0x7d0

    .line 24
    .line 25
    iput v1, p0, Lcom/auraudio/music/tools/SystemScreenTool;->TIME_UPDATE_PROGRESS_DELAY:I

    .line 26
    .line 27
    const/16 v1, 0x12c

    .line 28
    .line 29
    iput v1, p0, Lcom/auraudio/music/tools/SystemScreenTool;->TIME_DELAY:I

    .line 30
    .line 31
    iput v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mTryCount:I

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    iput v1, p0, Lcom/auraudio/music/tools/SystemScreenTool;->COUNT_TRY_MAX:I

    .line 35
    .line 36
    new-instance v1, Landroid/os/Handler;

    .line 37
    .line 38
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    new-instance v3, Lcom/auraudio/music/tools/SystemScreenTool$3;

    .line 43
    .line 44
    invoke-direct {v3, p0}, Lcom/auraudio/music/tools/SystemScreenTool$3;-><init>(Lcom/auraudio/music/tools/SystemScreenTool;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {v1, v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 48
    .line 49
    .line 50
    iput-object v1, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mHandle:Landroid/os/Handler;

    .line 51
    .line 52
    iput v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mDeviceWidth:I

    .line 53
    .line 54
    iput v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mDeviceHeight:I

    .line 55
    .line 56
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/SystemScreenTool;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mBitmapForSend:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/tools/SystemScreenTool;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mBitmapForSend:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/SystemScreenTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/SystemScreenTool;->updateDatasImpl()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/tools/SystemScreenTool;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mHandle:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method private checkSystemScreenState(Landroid/content/Context;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "ShowSystemScreenSwitch"

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method private getDeviceHeight()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mDeviceHeight:I

    .line 2
    .line 3
    if-gtz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getDeviceHeight(Landroid/content/Context;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mDeviceHeight:I

    .line 14
    .line 15
    if-gtz v0, :cond_0

    .line 16
    .line 17
    const/16 v0, 0x3e8

    .line 18
    .line 19
    iput v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mDeviceHeight:I

    .line 20
    .line 21
    :cond_0
    iget v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mDeviceHeight:I

    .line 22
    .line 23
    return v0
.end method

.method private getDeviceWidth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mDeviceWidth:I

    .line 2
    .line 3
    if-gtz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getDeviceWidth(Landroid/content/Context;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mDeviceWidth:I

    .line 14
    .line 15
    if-gtz v0, :cond_0

    .line 16
    .line 17
    const/16 v0, 0x3e8

    .line 18
    .line 19
    iput v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mDeviceWidth:I

    .line 20
    .line 21
    :cond_0
    iget v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mDeviceWidth:I

    .line 22
    .line 23
    return v0
.end method

.method public static getInstance()Lcom/auraudio/music/tools/SystemScreenTool;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SystemScreenTool;->mInstance:Lcom/auraudio/music/tools/SystemScreenTool;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/SystemScreenTool;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/tools/SystemScreenTool;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/SystemScreenTool;->mInstance:Lcom/auraudio/music/tools/SystemScreenTool;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/SystemScreenTool;->mInstance:Lcom/auraudio/music/tools/SystemScreenTool;

    .line 13
    .line 14
    return-object v0
.end method

.method private getSongInfo()Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 17
    .line 18
    .line 19
    return-object v1
.end method

.method private initGlideRequestBuilder()V
    .locals 0

    return-void
.end method

.method private resetTryCount()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mTryCount:I

    .line 3
    .line 4
    return-void
.end method

.method private sendEmptyDatasToremoteClient()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mRemoteControlClient:Landroid/media/RemoteControlClient;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Landroid/media/RemoteControlClient;->editMetadata(Z)Landroid/media/RemoteControlClient$MetadataEditor;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/media/RemoteControlClient$MetadataEditor;->apply()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private updateDatasForDefaultCover()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f08048d

    .line 10
    .line 11
    .line 12
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, LI2/q;->t(Ljava/lang/Integer;)LI2/g;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mRemoteClientObjectTarget:Lcom/bumptech/glide/request/target/j;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private updateDatasImpl()V
    .locals 0

    return-void
.end method


# virtual methods
.method public closeRemoteControlClient()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mRemoteControlClient:Landroid/media/RemoteControlClient;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-virtual {v0, v1}, Landroid/media/RemoteControlClient;->setPlaybackState(I)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/tools/SystemScreenTool;->sendEmptyDatasToremoteClient()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public disableKeyGuard()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SystemScreenTool;->keyguardManager:Landroid/app/KeyguardManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "keyguard"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/app/KeyguardManager;

    .line 16
    .line 17
    sput-object v0, Lcom/auraudio/music/tools/SystemScreenTool;->keyguardManager:Landroid/app/KeyguardManager;

    .line 18
    .line 19
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/SystemScreenTool;->mKeylock:Landroid/app/KeyguardManager$KeyguardLock;

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    sget-object v0, Lcom/auraudio/music/tools/SystemScreenTool;->keyguardManager:Landroid/app/KeyguardManager;

    .line 24
    .line 25
    const-string v1, "HiByMusic"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/app/KeyguardManager;->newKeyguardLock(Ljava/lang/String;)Landroid/app/KeyguardManager$KeyguardLock;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lcom/auraudio/music/tools/SystemScreenTool;->mKeylock:Landroid/app/KeyguardManager$KeyguardLock;

    .line 32
    .line 33
    :cond_1
    :try_start_0
    sget-object v0, Lcom/auraudio/music/tools/SystemScreenTool;->mKeylock:Landroid/app/KeyguardManager$KeyguardLock;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/app/KeyguardManager$KeyguardLock;->disableKeyguard()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception v0

    .line 40
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void
.end method

.method public reenableKeyguard()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SystemScreenTool;->mKeylock:Landroid/app/KeyguardManager$KeyguardLock;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v0}, Landroid/app/KeyguardManager$KeyguardLock;->reenableKeyguard()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception v0

    .line 10
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    :goto_0
    return-void
.end method

.method public sendDatasToRemoteClient(Landroid/graphics/Bitmap;)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mSystemScreenState:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/tools/SystemScreenTool;->getSongInfo()Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x1

    .line 11
    const/4 v2, 0x2

    .line 12
    if-eqz p1, :cond_4

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mRemoteControlClient:Landroid/media/RemoteControlClient;

    .line 22
    .line 23
    if-nez v3, :cond_2

    .line 24
    .line 25
    return-void

    .line 26
    :cond_2
    invoke-virtual {v3, v1}, Landroid/media/RemoteControlClient;->editMetadata(Z)Landroid/media/RemoteControlClient$MetadataEditor;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 31
    .line 32
    const/4 v4, 0x7

    .line 33
    invoke-virtual {v1, v4, v3}, Landroid/media/RemoteControlClient$MetadataEditor;->putString(ILjava/lang/String;)Landroid/media/RemoteControlClient$MetadataEditor;

    .line 34
    .line 35
    .line 36
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v1, v2, v3}, Landroid/media/RemoteControlClient$MetadataEditor;->putString(ILjava/lang/String;)Landroid/media/RemoteControlClient$MetadataEditor;

    .line 39
    .line 40
    .line 41
    iget v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mLength:I

    .line 42
    .line 43
    int-to-long v3, v0

    .line 44
    const/16 v0, 0x9

    .line 45
    .line 46
    invoke-virtual {v1, v0, v3, v4}, Landroid/media/RemoteControlClient$MetadataEditor;->putLong(IJ)Landroid/media/RemoteControlClient$MetadataEditor;

    .line 47
    .line 48
    .line 49
    const/16 v0, 0x64

    .line 50
    .line 51
    invoke-virtual {v1, v0, p1}, Landroid/media/RemoteControlClient$MetadataEditor;->putBitmap(ILandroid/graphics/Bitmap;)Landroid/media/RemoteControlClient$MetadataEditor;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Landroid/media/RemoteControlClient$MetadataEditor;->apply()V

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_3

    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mRemoteControlClient:Landroid/media/RemoteControlClient;

    .line 68
    .line 69
    const/4 v0, 0x3

    .line 70
    invoke-virtual {p1, v0}, Landroid/media/RemoteControlClient;->setPlaybackState(I)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mRemoteControlClient:Landroid/media/RemoteControlClient;

    .line 75
    .line 76
    invoke-virtual {p1, v2}, Landroid/media/RemoteControlClient;->setPlaybackState(I)V

    .line 77
    .line 78
    .line 79
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/tools/SystemScreenTool;->updateProgress()Z

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    :goto_1
    iget p1, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mTryCount:I

    .line 84
    .line 85
    if-ge p1, v2, :cond_5

    .line 86
    .line 87
    add-int/2addr p1, v1

    .line 88
    iput p1, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mTryCount:I

    .line 89
    .line 90
    :try_start_0
    invoke-direct {p0}, Lcom/auraudio/music/tools/SystemScreenTool;->updateDatasForDefaultCover()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :catch_0
    const/4 p1, 0x0

    .line 95
    iput-boolean p1, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mSystemScreenState:Z

    .line 96
    .line 97
    :cond_5
    :goto_2
    return-void
.end method

.method public updateDatas()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/SystemScreenTool;->resetTryCount()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mHandle:Landroid/os/Handler;

    .line 5
    .line 6
    const/16 v1, 0x67

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mHandle:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mHandle:Landroid/os/Handler;

    .line 36
    .line 37
    const-wide/16 v2, 0x12c

    .line 38
    .line 39
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public updateProgress(J)V
    .locals 3

    .line 2
    iget-boolean v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mSystemScreenState:Z

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/SystemScreenTool;->mRemoteControlClient:Landroid/media/RemoteControlClient;

    if-eqz v0, :cond_1

    const/4 v1, 0x3

    const/high16 v2, 0x3f800000    # 1.0f

    .line 4
    invoke-virtual {v0, v1, p1, p2, v2}, Landroid/media/RemoteControlClient;->setPlaybackState(IJF)V

    :cond_1
    return-void
.end method

.method public updateProgress()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public updateSystemScreenState(Landroid/content/Context;)V
    .locals 0

    return-void
.end method
