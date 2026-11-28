.class public Lcom/auraudio/music/smartplayer/player/JiShiHouBo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/player/JiShiHouBo$OnPlaylistChangedListener;
    }
.end annotation


# static fields
.field private static InsertOrMoveModifyCount:I = 0x0

.field public static final MY_NAME:Ljava/lang/String; = "|.JiShiHouBo.|"

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static onPlaylistChangedListener:Lcom/auraudio/music/smartplayer/player/JiShiHouBo$OnPlaylistChangedListener;

.field private static sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    sput v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->InsertOrMoveModifyCount:I

    .line 11
    .line 12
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

.method public static acquire(Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->addAudioInfoList(Ljava/util/List;)I

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->onPlaylistChangedListener:Lcom/auraudio/music/smartplayer/player/JiShiHouBo$OnPlaylistChangedListener;

    .line 26
    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 30
    .line 31
    invoke-interface {p0, v0}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo$OnPlaylistChangedListener;->onChanged(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    sget-object p0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string v0, "JiShiHouBo list can\'t be null"

    .line 40
    .line 41
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0
.end method

.method public static add(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 4
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->addAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "JiShiHouBo list can\'t be null"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static add(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->addAudioInfoList(Ljava/util/List;)I

    return-void

    .line 3
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "JiShiHouBo list can\'t be null"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static beginAcquire()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    const-string v1, "JiShiHouBo list can\'t be null"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw v0
.end method

.method public static endAcquire()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->onPlaylistChangedListener:Lcom/auraudio/music/smartplayer/player/JiShiHouBo$OnPlaylistChangedListener;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    sget-object v1, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 15
    .line 16
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo$OnPlaylistChangedListener;->onChanged(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public static get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "JiShiHouBo list can\'t be null"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public static getModifyCount()I
    .locals 1

    .line 1
    sget v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->InsertOrMoveModifyCount:I

    .line 2
    .line 3
    return v0
.end method

.method public static init()V
    .locals 2

    .line 1
    const-string v0, "|.JiShiHouBo.|"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sput-object v1, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Z)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 17
    .line 18
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v1, "create or restore JiShiHouBo FAILED!"

    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw v0
.end method

.method public static insertAndPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eqz v0, :cond_3

    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    .line 7
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 8
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 9
    :cond_1
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    .line 10
    :goto_0
    sget-object v1, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v1, p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->insertOrMove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    move-result p0

    if-eqz p0, :cond_2

    .line 11
    sget-object p0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(I)Z

    :cond_2
    return-void

    .line 12
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "JiShiHouBo list can\'t be null"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static insertAndPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)V
    .locals 2

    .line 18
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-eqz v0, :cond_3

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    .line 20
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 21
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 22
    :cond_1
    sget-object v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    .line 23
    :goto_0
    sget-object v1, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v1, p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->insertOrMove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    move-result p0

    if-eqz p0, :cond_2

    .line 24
    sget-object p0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(II)Z

    :cond_2
    return-void

    .line 25
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "JiShiHouBo list can\'t be null"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static insertAndPlay(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object p0

    if-nez p0, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v1

    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 3
    sget-object p0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->insertOrMove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    move-result p0

    if-eqz p0, :cond_1

    .line 4
    sget-object p0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(I)Z

    :cond_1
    return-void
.end method

.method public static insertAndPlay(Ljava/lang/String;II)V
    .locals 2

    if-eqz p2, :cond_0

    .line 13
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    const-string v1, ".iso"

    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 14
    invoke-static {p0, p2}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->insertAndPlayIso(Ljava/lang/String;I)V

    return-void

    .line 15
    :cond_0
    invoke-static {p0}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object p0

    if-nez p0, :cond_1

    return-void

    .line 16
    :cond_1
    new-instance p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    invoke-direct {p2, p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 17
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->insertAndPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)V

    return-void
.end method

.method public static insertAndPlayIso(Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-static {p0}, Lcom/hiby/music/sdk/MediaMetaProvider;->getIsoMetaInfo(Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    if-nez p0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 2
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    .line 3
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/hiby/music/sdk/MediaInfo;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v4

    sget-object v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v4

    invoke-direct {v2, v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 4
    sget-object v3, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {v3, v2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->insertOrMove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 5
    :cond_1
    sget-object p0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(I)Z

    return-void
.end method

.method public static insertAndPlayIso(Ljava/lang/String;I)V
    .locals 2

    .line 6
    invoke-static {p0}, Lcom/hiby/music/sdk/MediaMetaProvider;->getIsoMetaInfo(Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    if-nez p0, :cond_0

    return-void

    :cond_0
    if-ltz p1, :cond_2

    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    if-lt p1, v0, :cond_1

    goto :goto_0

    .line 8
    :cond_1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/hiby/music/sdk/MediaInfo;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object p1

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object p1

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 9
    sget-object p0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    const/4 p1, 0x0

    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->insertOrMove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 10
    sget-object p0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->sPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(I)Z

    :cond_2
    :goto_0
    return-void
.end method

.method public static insertOrMoveAll(Ljava/util/List;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation

    .line 1
    sget v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->InsertOrMoveModifyCount:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    sput v0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->InsertOrMoveModifyCount:I

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->insertOrMoveAll(Ljava/util/List;I)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public static setOnPlaylistChangedListener(Lcom/auraudio/music/smartplayer/player/JiShiHouBo$OnPlaylistChangedListener;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->onPlaylistChangedListener:Lcom/auraudio/music/smartplayer/player/JiShiHouBo$OnPlaylistChangedListener;

    .line 2
    .line 3
    return-void
.end method
