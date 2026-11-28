.class public Lcom/auraudio/music/smartplayer/player/PlayerManager;
.super Lcom/auraudio/music/smartplayer/player/BasePlayer;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;
.implements Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;
.implements Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/player/PlayerManager$PlayerManagerEventListener;
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;

.field private static sInstance:Lcom/auraudio/music/smartplayer/player/PlayerManager;


# instance fields
.field private currnetMmqSampleRate:I

.field private currnetPlayingMusicLightValue:I

.field private mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

.field private mDefaultPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

.field private mListener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/player/PlayerManager$PlayerManagerEventListener;",
            ">;"
        }
    .end annotation
.end field

.field private mPlayerList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/player/IPlayer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currnetPlayingMusicLightValue:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currnetMmqSampleRate:I

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mPlayerList:Ljava/util/List;

    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mListener:Ljava/util/List;

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/auraudio/music/smartplayer/player/PlayerManager$1;

    .line 28
    .line 29
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager$1;-><init>(Lcom/auraudio/music/smartplayer/player/PlayerManager;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private checkCurrentActivePlayer()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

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

.method public static getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->sInstance:Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->sInstance:Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->sInstance:Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->sInstance:Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public addToPlaylist(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;)Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v0, "no active player found."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->addToPlaylist(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public allPlayer()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/player/IPlayer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mPlayerList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public changeToDefaultPlayer()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->defaultPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->changeToPlayer(Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public changeToPlayer(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mPlayerList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 10
    .line 11
    if-eq v0, p1, :cond_1

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->onMoveToBackground()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 19
    .line 20
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->onMoveToForeground()V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 24
    .line 25
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->notifyListener(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public clear()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 16
    .line 17
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->clear()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public currentAudioDuration()I
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public currentPlayMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method public currentPlayState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method public currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 2
    .line 3
    return-object v0
.end method

.method public currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public currentPlaylistName()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlaylistName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public currentPosition()I
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, -0x1

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPosition()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public defaultPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mDefaultPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurVolLevel()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getCurVolLevel()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public getCurrentCover()Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getCurrentCover()Landroid/graphics/Bitmap;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public getCurrentLyric()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getCurrentLyric()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public getCurrnetMmqSampleRate()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currnetMmqSampleRate:I

    .line 2
    .line 3
    return v0
.end method

.method public getCurrnetPlayingMusicLightValue()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currnetPlayingMusicLightValue:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaxVolLevel()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getMaxVolLevel()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public getOutputInfo(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;)Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v0, "no active player found."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getOutputInfo(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public getPlayer(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/player/IPlayer;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mPlayerList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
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
    check-cast v1, Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    return-object p1
.end method

.method public hasVolCtrl()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->hasVolCtrl()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public isHibyLink()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    return v0
.end method

.method public isPlaying()Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "MMMM"

    .line 15
    .line 16
    const-string v1, "isPlaying() no active player found."

    .line 17
    .line 18
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    return v0

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 24
    .line 25
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method public myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public nextPlayMode()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 16
    .line 17
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->nextPlayMode()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public notifyListener(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mListener:Ljava/util/List;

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
    check-cast v1, Lcom/auraudio/music/smartplayer/player/PlayerManager$PlayerManagerEventListener;

    .line 18
    .line 19
    invoke-interface {v1, p1, p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager$PlayerManagerEventListener;->onPlayerChanged(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public onAudioComplete(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAuidoComplete(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioStarted(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onConnectionStateChange(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/player/IPlayer$ConnectionState;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyConnectionStateChange(Lcom/auraudio/music/smartplayer/player/IPlayer$ConnectionState;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCoverAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyCoverAvailable(Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onError(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyErr(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onLyricAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyLyricAvailable(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyMetaAvailable(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onPause(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioPause()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onPlayModeChanged(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyPlayModeChanged(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onPositionChanged(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyPositionChanged(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onPreparing(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyPreparing(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onRenderChange(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyRenderChanged(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyAudioStop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onVolumeChange(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->notifyVolumeChange(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public play()Z
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result v0

    return v0
.end method

.method public play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    sget-object p1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    const-string v0, "no active player found."

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return p1

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v0, "no active player found."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public playIndex(I)Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    sget-object p1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    const-string v0, "no active player found."

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return p1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playIndex(I)Z

    move-result p1

    return p1
.end method

.method public playIndex(II)Z
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    move-result v0

    if-nez v0, :cond_0

    .line 5
    sget-object p1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    const-string p2, "no active player found."

    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return p1

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playIndex(II)Z

    move-result p1

    return p1
.end method

.method public playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z
    .locals 1

    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    move-result v0

    if-nez v0, :cond_0

    .line 8
    sget-object p1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    const-string p2, "no active player found."

    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return p1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z

    move-result p1

    return p1
.end method

.method public playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;II)Z
    .locals 1

    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    move-result v0

    if-nez v0, :cond_0

    .line 11
    sget-object p1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    const-string p2, "no active player found."

    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return p1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;II)Z

    move-result p1

    return p1
.end method

.method public playNext()Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public playOrPause(Z)Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v0, "no active player found."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playOrPause(Z)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public playPrevious()Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playPrevious()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public registerBaseStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->registerBaseStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public registerMediaPlayerEventListener(Lcom/auraudio/music/smartplayer/player/PlayerManager$PlayerManagerEventListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public registerMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->registerMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public registerPlayer(Lcom/auraudio/music/smartplayer/player/BasePlayer;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mPlayerList:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mPlayerList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->registerBaseStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->registerPositionChangedListener(Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/BasePlayer;->mMyMmqEventListener:Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->registerMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mDefaultPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->changeToPlayer(Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public registerPositionChangedListener(Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->registerPositionChangedListener(Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public removeMediaPlayerEventListener(Lcom/auraudio/music/smartplayer/player/PlayerManager$PlayerManagerEventListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public seek(J)Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string p2, "no active player found."

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 17
    .line 18
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->seek(J)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public setCurVolLevel(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->setCurVolLevel(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setCurrentPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v0, "no active player found."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->setCurrentPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public setCurrnetMmqSampleRate(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currnetMmqSampleRate:I

    .line 2
    .line 3
    return-void
.end method

.method public setCurrnetPlayingMusicLightValue(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currnetPlayingMusicLightValue:I

    .line 2
    .line 3
    return-void
.end method

.method public setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v0, "no active player found."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public stop()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v1, "no active player found."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 16
    .line 17
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->stop()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public unregisterBaseStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->unregisterBaseStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public unregisterMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->unregisterMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public unregisterPlayer(Lcom/auraudio/music/smartplayer/player/BasePlayer;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mDefaultPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/auraudio/music/smartplayer/player/PlayerManager;->logger:Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    const-string v0, "default player can\'t be remove."

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mPlayerList:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->unregisterBaseStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->unregisterPositionChangedListener(Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/BasePlayer;->mMyMmqEventListener:Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->unregisterMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 33
    .line 34
    if-ne v0, p1, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->changeToDefaultPlayer()V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public unregisterPositionChangedListener(Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->unregisterPositionChangedListener(Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/player/BasePlayer;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public volDown()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->volDown()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public volUp()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->checkCurrentActivePlayer()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/player/PlayerManager;->mCurrentPlayer:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->volUp()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
