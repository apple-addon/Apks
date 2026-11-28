.class public Lcom/auraudio/music/smartplayer/meta/PlaylistModel;
.super Lcom/activeandroid/Model;
.source "SourceFile"


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "NewPlaylist"
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "PlaylistModel"

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field public implClassName:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "ImplClassName"
    .end annotation
.end field

.field private mManager:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

.field public mPersistType:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "persist_type"
    .end annotation
.end field

.field public mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

.field public mType:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

.field public mVersion:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "version"
    .end annotation
.end field

.field public name:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Name"
        unique = true
    .end annotation
.end field

.field public saveFile:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "SaveFile"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mVersion:I

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mVersion:I

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    return-void
.end method

.method private getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mManager:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "PlaylistManager"

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mManager:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mManager:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 16
    .line 17
    return-object v0
.end method

.method private ver1ToVer2()Z
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getStorePolicyByVersion(I)Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 11
    .line 12
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;->restore(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v2, 0x0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    return v2

    .line 20
    :cond_0
    instance-of v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/CommonPlaylist;

    .line 21
    .line 22
    if-nez v3, :cond_1

    .line 23
    .line 24
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->logger:Lorg/apache/log4j/Logger;

    .line 25
    .line 26
    const-string v1, "not a valid playlist of ver1!"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return v2

    .line 32
    :cond_1
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->initIfNeeded()V

    .line 33
    .line 34
    .line 35
    :try_start_0
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 36
    .line 37
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->items()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-static {v3, v4, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->createByAudioItem(Ljava/lang/String;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    iput-object v3, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catch_0
    move-exception v3

    .line 49
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 53
    .line 54
    if-nez v3, :cond_2

    .line 55
    .line 56
    return v2

    .line 57
    :cond_2
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->saveFile:Ljava/lang/String;

    .line 67
    .line 68
    const/4 v2, 0x2

    .line 69
    iput v2, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mVersion:I

    .line 70
    .line 71
    const/16 v2, 0x3e9

    .line 72
    .line 73
    iput v2, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPersistType:I

    .line 74
    .line 75
    invoke-super {p0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    .line 76
    .line 77
    .line 78
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getStorePolicyByVersion(I)Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-interface {v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;->delete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 87
    .line 88
    .line 89
    return v1
.end method

.method private ver2ToVer3()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 6
    .line 7
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPersistType:I

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->restore(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 14
    .line 15
    :cond_0
    const/4 v0, 0x3

    .line 16
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mVersion:I

    .line 17
    .line 18
    invoke-super {p0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    return v0
.end method

.method private versionUpdateCheck()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mVersion:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x3

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    return v1

    .line 8
    :cond_0
    const/4 v3, -0x1

    .line 9
    if-ge v0, v2, :cond_3

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->ver1ToVer2()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->logger:Lorg/apache/log4j/Logger;

    .line 20
    .line 21
    const-string v1, "ver1ToVer2 failed."

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return v3

    .line 27
    :cond_1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mVersion:I

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    if-ne v0, v1, :cond_2

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->ver2ToVer3()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->logger:Lorg/apache/log4j/Logger;

    .line 39
    .line 40
    const-string v1, "ver2ToVer3 failed."

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return v3

    .line 46
    :cond_2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->logger:Lorg/apache/log4j/Logger;

    .line 47
    .line 48
    new-instance v1, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v2, "upgrade playlist "

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v2, " success."

    .line 64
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
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    const/4 v0, 0x1

    .line 76
    return v0

    .line 77
    :cond_3
    if-le v0, v2, :cond_4

    .line 78
    .line 79
    return v3

    .line 80
    :cond_4
    return v1
.end method


# virtual methods
.method public add(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->add(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public add(Ljava/util/List;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->add(Ljava/util/List;)Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public addAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->addAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method public addAudioInfoList(Ljava/util/List;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->addAudioInfoList(Ljava/util/List;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method public cacheModify()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->cacheModify()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public clear()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->clear()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public clearPlayedState()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->clearPlayedState()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public commitModify()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->commitModify()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public delete()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/activeandroid/Model;->delete()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->delete()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eq v1, v2, :cond_1

    .line 15
    .line 16
    return v3

    .line 17
    :cond_1
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 20
    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 24
    .line 25
    if-eqz p1, :cond_3

    .line 26
    .line 27
    return v3

    .line 28
    :cond_2
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_3

    .line 35
    .line 36
    return v3

    .line 37
    :cond_3
    return v0
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return-object p1
.end method

.method public getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return-object p1
.end method

.method public getAudioListByOriginalIndex(I)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getAudioListByOriginalIndex(I)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return-object p1
.end method

.method public getCurrentPositionOrigIndex()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getCurrentPositionOrigIndex()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, -0x1

    .line 11
    :goto_0
    return v0
.end method

.method public getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return-object p1
.end method

.method public getMetaInfo(ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->implClassName:Ljava/lang/String;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 17
    .line 18
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 19
    .line 20
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->execCook(ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-interface {p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;->onError(I)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public getPlayedAudioCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getPlayedAudioCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public getPlaylistType()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mType:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPosition()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getPosition()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, -0x1

    .line 11
    :goto_0
    return v0
.end method

.method public getPositionOrigIndex(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getPositionOrigIndex(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, -0x1

    .line 11
    :goto_0
    return p1
.end method

.method public getRealSize()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getRealSize()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :goto_0
    const/16 v1, 0x1f

    .line 12
    .line 13
    add-int/2addr v1, v0

    .line 14
    return v1
.end method

.method public index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, -0x1

    .line 11
    :goto_0
    return p1
.end method

.method public indexOf(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->indexOf(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, -0x1

    .line 11
    :goto_0
    return p1
.end method

.method public insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method public insertAll(Ljava/util/List;I)I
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->insertAll(Ljava/util/List;I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, -0x1

    .line 11
    :goto_0
    return p1
.end method

.method public insertOrMove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->insertOrMove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method public insertOrMoveAll(Ljava/util/List;I)I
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->insertOrMoveAll(Ljava/util/List;I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, -0x1

    .line 11
    :goto_0
    return p1
.end method

.method public insertOrUpdateCount(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->insertOrUpdateCount(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method public isAllAudioBeenPlayed()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->isAllAudioBeenPlayed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public items()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->items()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public move(II)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->move(II)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public originalIndex2RealIndex(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->originalIndex2RealIndex(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, -0x1

    .line 11
    :goto_0
    return p1
.end method

.method public pauseGetItems()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->pauseGetItems()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public playIndex(I)Z
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->playIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playIndex(II)Z
    .locals 1

    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->playIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 3

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    if-eqz v0, :cond_0

    .line 6
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 7
    :try_start_0
    const-string v1, "playNextFromUser"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    .line 8
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 9
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, p1, p2, v0, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->playIndex(IILjava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public playIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    if-eqz v0, :cond_0

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->playIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public playRealIndex(I)Z
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->playRealIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playRealIndex(II)Z
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->playRealIndex(II)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public playRealIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 1

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->playRealIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public playRealIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->playRealIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return-object p1
.end method

.method public remove([I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->remove([I)I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    if-eqz v0, :cond_0

    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    :cond_0
    return-void
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->remove(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public restore()Z
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->versionUpdateCheck()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    return v2

    .line 10
    :cond_0
    if-nez v0, :cond_2

    .line 11
    .line 12
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPersistType:I

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getDefaultStorePolicy()Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 25
    .line 26
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;->restore(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->restore(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 40
    .line 41
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 42
    .line 43
    if-nez v0, :cond_3

    .line 44
    .line 45
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->logger:Lorg/apache/log4j/Logger;

    .line 46
    .line 47
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v3, "restore playlist "

    .line 53
    .line 54
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v3, " failed."

    .line 63
    .line 64
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return v2

    .line 75
    :cond_3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->initIfNeeded()V

    .line 76
    .line 77
    .line 78
    const/4 v0, 0x1

    .line 79
    return v0
.end method

.method public resumeGetItems()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->resumeGetItems()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public save()Ljava/lang/Long;
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->save()Z

    .line 10
    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method public saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel$1;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel$1;-><init>(Lcom/auraudio/music/smartplayer/meta/PlaylistModel;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setPosition(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->setPosition(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setRealSize(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->setRealSize(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setSizeChangeCallBack(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->setSizeChangeCallBack(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->mPlaylistImpl:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, -0x1

    .line 11
    :goto_0
    return v0
.end method
