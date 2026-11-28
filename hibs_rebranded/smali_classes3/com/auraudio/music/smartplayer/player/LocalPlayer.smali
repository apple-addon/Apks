.class public Lcom/auraudio/music/smartplayer/player/LocalPlayer;
.super Lcom/auraudio/music/smartplayer/player/BasePlayer;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;,
        Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;,
        Lcom/auraudio/music/smartplayer/player/LocalPlayer$LocalOnPositionChangedListener;,
        Lcom/auraudio/music/smartplayer/player/LocalPlayer$MyId;
    }
.end annotation


# static fields
.field public static final MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

.field private static final MY_NAME:Ljava/lang/String; = "LocalPlayer"

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private autoCountInterval:J

.field private dmcController:Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;

.field private dmcCountInterval:J

.field private dmcPlayingState:Ljava/lang/String;

.field private dmcPosition:I

.field private isDMCing:Z

.field private mBitmap:Landroid/graphics/Bitmap;

.field private mFirstBoot:Z

.field private mLoadImageDisposable:Loa/c;

.field private mLocalPositionChangedListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPositionChangedListener;

.field private mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

.field private mSmartPlayerListener:Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;

.field private startUpdatePositionLoopForDmcDisposable:Loa/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$MyId;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer$MyId;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;-><init>(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mSmartPlayerListener:Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer$LocalOnPositionChangedListener;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer$LocalOnPositionChangedListener;-><init>(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mLocalPositionChangedListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPositionChangedListener;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mFirstBoot:Z

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcPosition:I

    .line 23
    .line 24
    const-wide/16 v0, 0x0

    .line 25
    .line 26
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->autoCountInterval:J

    .line 27
    .line 28
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcCountInterval:J

    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstanceWithoutCheckNull()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->init(Landroid/content/Context;Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->init()V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-lez p2, :cond_1

    .line 59
    .line 60
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 61
    .line 62
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->autoCountInterval:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/smartplayer/player/LocalPlayer;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->autoCountInterval:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->startUpdatePositionLoop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcPosition:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/smartplayer/player/LocalPlayer;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcPosition:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$212(Lcom/auraudio/music/smartplayer/player/LocalPlayer;I)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcPosition:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    iput v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcPosition:I

    .line 5
    .line 6
    return v0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/smartplayer/player/LocalPlayer;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mFirstBoot:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDMCing:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcController:Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;

    .line 2
    .line 3
    return-object p0
.end method

.method private disposeDmcDisposable()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->startUpdatePositionLoopForDmcDisposable:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private startUpdatePositionLoop()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->disposeDmcDisposable()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x3e8

    .line 5
    .line 6
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    invoke-static {v0, v1, v2}, Lja/B;->interval(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer$1;-><init>(Lcom/auraudio/music/smartplayer/player/LocalPlayer;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->startUpdatePositionLoopForDmcDisposable:Loa/c;

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public addToPlaylist(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-interface {p1, v0, v2}, Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;->callback(ZLcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-interface {p1, v1, v0}, Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;->callback(ZLcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    return v1
.end method

.method public clear()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setStopAndPlaylistNull()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public currentAudioDuration()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "currentAudioDuration failed because currentPlayingAudio is null."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const v0, 0x7fffffff

    .line 15
    .line 16
    .line 17
    return v0

    .line 18
    :cond_0
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->getDuration(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    .line 39
    .line 40
    :cond_1
    return v1
.end method

.method public currentPlayMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public currentPlayState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDMCing:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDmcPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method public currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public currentPlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const-string v0, ""

    .line 15
    .line 16
    return-object v0
.end method

.method public currentPosition()I
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDMCing:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcPosition:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mFirstBoot:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/PlayerStateRecorder;->getRecorder()Lcom/auraudio/music/smartplayer/IPlayerStateRecorder;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->isPlayLastSong:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 25
    .line 26
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    const/4 v4, 0x1

    .line 31
    invoke-virtual {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/IPlayerStateRecorder;->position()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    int-to-long v1, v0

    .line 42
    invoke-virtual {p0, v1, v2}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setRealProgress(J)I

    .line 43
    .line 44
    .line 45
    return v0

    .line 46
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    return v0

    .line 54
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 55
    .line 56
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->position()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    sget-object v3, Lcom/auraudio/music/smartplayer/player/LocalPlayer$2;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$IPlaylist$PlaylistItemInfo$FromWhere:[I

    .line 65
    .line 66
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    aget v2, v3, v2

    .line 71
    .line 72
    const/4 v3, 0x3

    .line 73
    if-eq v2, v3, :cond_3

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 77
    .line 78
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Ljava/lang/Integer;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-le v1, v0, :cond_4

    .line 89
    .line 90
    sub-int/2addr v1, v0

    .line 91
    :cond_4
    :goto_0
    return v1
.end method

.method public getCurVolLevel()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->hasVolCtrl()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->getCurVolLevel()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, -0x1

    .line 23
    return v0
.end method

.method public getCurrentCover()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mBitmap:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurrentLyric()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "no implement getcurrentLyric method in LocalPlayer"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public getMaxVolLevel()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->hasVolCtrl()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->getMaxVolLevel()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, -0x1

    .line 23
    return v0
.end method

.method public getOutputInfo(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-interface {p1, v0, v2}, Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;->callback(ZLcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-interface {p1, v1, v0}, Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;->callback(ZLcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    return v1
.end method

.method public hasVolCtrl()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->hasVolCtrl()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public isDmcPlaying()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDMCing:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "PLAYING"

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcPlayingState:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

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
    return v0
.end method

.method public isPlaying()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDMCing:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDmcPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method public myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 2
    .line 3
    return-object v0
.end method

.method public nextPlayMode()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->nextPlayMode()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onMoveToBackground()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mSmartPlayerListener:Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mLocalPositionChangedListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPositionChangedListener;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPositionChangedListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPositionChangedListener;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/player/BasePlayer;->mMyMmqEventListener:Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->removeMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onMoveToForeground()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mSmartPlayerListener:Lcom/auraudio/music/smartplayer/player/LocalPlayer$SmartPlayerStateListener;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mLocalPositionChangedListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPositionChangedListener;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPositionChangedListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPositionChangedListener;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/player/BasePlayer;->mMyMmqEventListener:Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->addMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public play()Z
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result v0

    return v0
.end method

.method public play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 6

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 3
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    if-nez v0, :cond_1

    .line 4
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;

    const/16 v2, 0x201

    new-array v3, v1, [Ljava/lang/Object;

    invoke-direct {v0, v2, v3}, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;-><init>(I[Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    return v1

    .line 5
    :cond_1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDMCing:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_4

    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDmcPlaying()Z

    move-result p1

    if-eqz p1, :cond_2

    .line 7
    const-string p1, "###dmc pause"

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcController:Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;

    if-eqz p1, :cond_3

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;->pause()V

    goto :goto_0

    .line 9
    :cond_2
    const-string p1, "###dmc play or resume"

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcController:Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;

    if-eqz p1, :cond_3

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;->play()V

    :cond_3
    :goto_0
    return v1

    .line 11
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    move-result-object v0

    .line 12
    sget-object v2, Lcom/auraudio/music/smartplayer/player/LocalPlayer$2;->$SwitchMap$com$hiby$music$sdk$MediaPlayer$PlayerState:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v2, v2, v3

    if-eq v2, v1, :cond_9

    const/4 v3, 0x2

    if-eq v2, v3, :cond_8

    const/4 v3, 0x3

    if-eq v2, v3, :cond_5

    const/4 v3, 0x4

    if-eq v2, v3, :cond_5

    .line 13
    sget-object p1, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->logger:Lorg/apache/log4j/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "tag-f wtf?! state = "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    goto :goto_1

    .line 14
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    if-eqz v0, :cond_a

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result v2

    if-eqz v2, :cond_a

    .line 16
    iget-boolean v2, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mFirstBoot:Z

    if-eqz v2, :cond_7

    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/PlayerStateRecorder;->getRecorder()Lcom/auraudio/music/smartplayer/IPlayerStateRecorder;

    move-result-object v2

    if-eqz v2, :cond_6

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    move-result v3

    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/IPlayerStateRecorder;->position()I

    move-result v2

    int-to-long v4, v2

    invoke-virtual {p0, v4, v5}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setRealProgress(J)I

    move-result v2

    invoke-virtual {v0, v3, v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playRealIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    goto :goto_1

    .line 19
    :cond_6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    move-result v2

    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playRealIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    goto :goto_1

    .line 20
    :cond_7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    move-result v2

    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playRealIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    goto :goto_1

    .line 21
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play()V

    goto :goto_1

    .line 22
    :cond_9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->pause()V

    :cond_a
    :goto_1
    return v1
.end method

.method public playAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public playIndex(I)Z
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->playIndex(II)Z

    move-result p1

    return p1
.end method

.method public playIndex(II)Z
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    invoke-virtual {p0, v0, p1, p2}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;II)Z

    move-result p1

    return p1
.end method

.method public playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;II)Z
    .locals 1

    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 0

    if-nez p1, :cond_0

    .line 6
    sget-object p1, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->logger:Lorg/apache/log4j/Logger;

    const-string p2, "playIndex arg \'pl\' is null"

    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return p1

    .line 7
    :cond_0
    invoke-virtual {p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 0

    .line 4
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playNext()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;

    .line 25
    .line 26
    const/16 v2, 0x201

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    new-array v4, v3, [Ljava/lang/Object;

    .line 30
    .line 31
    invoke-direct {v1, v2, v4}, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;-><init>(I[Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return v3

    .line 38
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->onNextClick()V

    .line 41
    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    return v0
.end method

.method public playOrPause(Z)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->pause()V

    .line 12
    .line 13
    .line 14
    :goto_0
    const/4 p1, 0x1

    .line 15
    return p1
.end method

.method public playPrevious()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;

    .line 25
    .line 26
    const/16 v2, 0x201

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    new-array v4, v3, [Ljava/lang/Object;

    .line 30
    .line 31
    invoke-direct {v1, v2, v4}, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;-><init>(I[Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return v3

    .line 38
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->previous()Z

    .line 41
    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    return v0
.end method

.method public seek(J)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDMCing:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcController:Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setRealProgress(J)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    int-to-long p1, p1

    .line 15
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;->seek(J)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return v1

    .line 19
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->setRealProgress(J)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->seek(I)V

    .line 26
    .line 27
    .line 28
    return v1
.end method

.method public setCurVolLevel(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->hasVolCtrl()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->setCurVolLevel(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public setCurrentPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setDMCing(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDMCing:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDmcController(Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcController:Lcom/auraudio/music/smartplayer/player/LocalPlayer$DmcController;

    .line 2
    .line 3
    return-void
.end method

.method public setDmcPlayingState(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->disposeDmcDisposable()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcPlayingState:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcPlayingState:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDmcPlaying()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioStarted(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioResume()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioPause()V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDmcPlaying()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->startUpdatePositionLoop()V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioPause()V

    .line 47
    .line 48
    .line 49
    :cond_3
    :goto_1
    return-void
.end method

.method public setDmcPosition(I)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcPosition:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iget-wide v2, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcCountInterval:J

    .line 11
    .line 12
    cmp-long v4, v0, v2

    .line 13
    .line 14
    if-lez v4, :cond_1

    .line 15
    .line 16
    sub-long/2addr v0, v2

    .line 17
    const-wide/16 v2, 0x3e8

    .line 18
    .line 19
    cmp-long v4, v0, v2

    .line 20
    .line 21
    if-gez v4, :cond_1

    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcCountInterval:J

    .line 29
    .line 30
    iput p1, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->dmcPosition:I

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->startUpdatePositionLoop()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyPositionChanged(I)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setRealProgress(J)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    long-to-int p2, p1

    .line 8
    return p2

    .line 9
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    sget-object v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->logger:Lorg/apache/log4j/Logger;

    .line 16
    .line 17
    const-string v1, "where is null"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    long-to-int p2, p1

    .line 23
    return p2

    .line 24
    :cond_1
    sget-object v2, Lcom/auraudio/music/smartplayer/player/LocalPlayer$2;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$IPlaylist$PlaylistItemInfo$FromWhere:[I

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    aget v1, v2, v1

    .line 31
    .line 32
    const/4 v2, 0x3

    .line 33
    if-eq v1, v2, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Ljava/lang/Integer;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    int-to-long v0, v0

    .line 49
    cmp-long v2, p1, v0

    .line 50
    .line 51
    if-gez v2, :cond_3

    .line 52
    .line 53
    add-long/2addr p1, v0

    .line 54
    :cond_3
    :goto_0
    long-to-int p2, p1

    .line 55
    return p2
.end method

.method public stop()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public volDown()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->volDown()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public volUp()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->mPlayer:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->volUp()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
