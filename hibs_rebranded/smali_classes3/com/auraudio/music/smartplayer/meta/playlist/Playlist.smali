.class public final Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
.super Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistMediaInfoBase;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;
    }
.end annotation


# static fields
.field private static final MAX_RECYCLED:I = 0x64

.field public static final PL_EVENT_SAVE:I = 0x2

.field public static final PL_EVENT_SORT:I = 0x1

.field private static final gRecyclerLock:Ljava/lang/Object;

.field private static gRecyclerTop:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field private static gRecyclerUsed:I

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static mSmartLinkPlaylists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation
.end field

.field private static sName2Playlist:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation
.end field

.field public static sign:Ljava/lang/String;

.field public static signSplit:Ljava/lang/String;


# instance fields
.field private mMyItemList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation
.end field

.field private mNext:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field protected mRecycled:Z

.field private name:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v0, "~!@#$%"

    .line 10
    .line 11
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "~!@#[$]%"

    .line 14
    .line 15
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->signSplit:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v0, Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    .line 23
    .line 24
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mSmartLinkPlaylists:Ljava/util/List;

    .line 30
    .line 31
    new-instance v0, Ljava/lang/Object;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->gRecyclerLock:Ljava/lang/Object;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    sput v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->gRecyclerUsed:I

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->gRecyclerTop:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 43
    .line 44
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistMediaInfoBase;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistMediaInfoBase;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    return-void
.end method

.method public static clearAllPlaylist()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAllPersist()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_3

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 42
    .line 43
    iget-object v4, v4, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    if-eqz v3, :cond_2

    .line 61
    .line 62
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->deletePlaylist(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mSmartLinkPlaylists:Ljava/util/List;

    .line 74
    .line 75
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public static clearAllSmartLink()V
    .locals 5

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mSmartLinkPlaylists:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :goto_0
    :try_start_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_3

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 21
    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v4, "[SmartLink]"

    .line 31
    .line 32
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_2

    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v4, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    if-eqz v4, :cond_1

    .line 63
    .line 64
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v4, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->deletePlaylist(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :catchall_0
    move-exception v0

    .line 73
    goto :goto_2

    .line 74
    :cond_1
    :goto_1
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    .line 75
    .line 76
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    :cond_2
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mSmartLinkPlaylists:Ljava/util/List;

    .line 80
    .line 81
    invoke-interface {v3, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    monitor-exit v1

    .line 86
    return-void

    .line 87
    :goto_2
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    throw v0
.end method

.method public static copy(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->copy(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 22
    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->obtain()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 30
    .line 31
    :cond_0
    return-object p0

    .line 32
    :cond_1
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method

.method private static create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;",
            "Ljava/lang/String;",
            "Lorg/json/JSONArray;",
            "Lcom/auraudio/music/smartplayer/utils/CursorInfo;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "ZZZZ)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;"
        }
    .end annotation

    move-object v13, p1

    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    move-object v1, p0

    move-object v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    move/from16 v11, p10

    move/from16 v12, p11

    invoke-virtual/range {v0 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->obtain()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    .line 9
    iput-object v13, v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 10
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    const-string v1, "|.RecentlyPlaylist.|"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :cond_1
    :goto_0
    return-object v0
.end method

.method public static create(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->COMMON_PLAYLIST:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x1

    const/4 v9, 0x0

    move-object v1, p0

    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public static create(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12

    .line 4
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->DIR_PLAYLIST:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v1, p0

    move-object v7, p1

    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public static create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;"
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->DIR_PLAYLIST:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v1, p0

    move-object v5, p2

    move-object v7, p1

    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public static create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;Z)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;"
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->DIR_PLAYLIST:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    move-object v1, p0

    move-object v5, p2

    move-object v7, p1

    move v10, p3

    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public static create(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;"
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->COMMON_PLAYLIST:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x1

    const/4 v9, 0x0

    move-object v1, p0

    move-object v4, p1

    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public static create(Ljava/lang/String;Z)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12

    .line 2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->COMMON_PLAYLIST:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    move-object v1, p0

    move v8, p1

    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public static createAblumJump(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/CursorInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->ABLUMJUMP_PLAYLIST:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    .line 2
    .line 3
    const/4 v10, 0x1

    .line 4
    const/4 v11, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x0

    .line 10
    const/4 v8, 0x0

    .line 11
    const/4 v9, 0x0

    .line 12
    move-object v1, p0

    .line 13
    move-object v3, p1

    .line 14
    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static createDingFingPlaylistInAlbum(Ljava/lang/String;Lorg/json/JSONArray;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->DF_ALBUM_DETAIL:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    .line 2
    .line 3
    const/4 v10, 0x1

    .line 4
    const/4 v11, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x0

    .line 10
    const/4 v8, 0x0

    .line 11
    const/4 v9, 0x0

    .line 12
    move-object v1, p0

    .line 13
    move-object v2, p1

    .line 14
    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static createDingFingPlaylistInSearchResult(Ljava/lang/String;Lorg/json/JSONArray;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->DF_SEARCH_AUDIO:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    .line 2
    .line 3
    const/4 v10, 0x1

    .line 4
    const/4 v11, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x0

    .line 10
    const/4 v8, 0x0

    .line 11
    const/4 v9, 0x0

    .line 12
    move-object v1, p0

    .line 13
    move-object v2, p1

    .line 14
    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static createNetPlaylist(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->createNetPlaylist(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->obtain()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    .line 3
    iput-object p0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 4
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    invoke-virtual {v0, p0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public static createNetPlaylist(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;"
        }
    .end annotation

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    invoke-virtual {v0, p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->createNetPlaylist(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->obtain()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    .line 7
    iput-object p0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 8
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    invoke-virtual {p2, p0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public static createNetPlaylist(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;"
        }
    .end annotation

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->createNetPlaylist(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->obtain()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    .line 11
    iput-object p0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 12
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    invoke-virtual {p2, p0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public static createOftenPlayListPath(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/CursorInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->CURSOR_OFENPLAYLIST:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    .line 2
    .line 3
    const/4 v10, 0x1

    .line 4
    const/4 v11, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x0

    .line 10
    const/4 v8, 0x0

    .line 11
    const/4 v9, 0x0

    .line 12
    move-object v1, p0

    .line 13
    move-object v3, p1

    .line 14
    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static createPath(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/CursorInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12

    .line 2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->CURSOR_PLAYLIST:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v1, p0

    move-object v3, p1

    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public static createPath(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->PATH_PLAYLIST:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v1, p0

    move-object v6, p1

    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public static createSearchPlaylist(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->COMMON_PLAYLIST:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    .line 2
    .line 3
    const/4 v10, 0x1

    .line 4
    const/4 v11, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x0

    .line 10
    const/4 v8, 0x0

    .line 11
    const/4 v9, 0x0

    .line 12
    move-object v1, p0

    .line 13
    move-object v4, p1

    .line 14
    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static createSmartLink(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 12

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;->CURSOR_PLAYLIST:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "[SmartLink]"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v10, 0x1

    .line 21
    const/4 v11, 0x1

    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v6, 0x0

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v8, 0x0

    .line 29
    const/4 v9, 0x1

    .line 30
    invoke-static/range {v0 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;Ljava/lang/String;Lorg/json/JSONArray;Lcom/auraudio/music/smartplayer/utils/CursorInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZ)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mSmartLinkPlaylists:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    :cond_0
    return-object p0
.end method

.method public static deleteSmartLink(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "[SmartLink]"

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
    move-result-object p0

    .line 18
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->deletePlaylist(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 50
    .line 51
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mSmartLinkPlaylists:Ljava/util/List;

    .line 52
    .line 53
    invoke-interface {v0, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    :cond_1
    return-void
.end method

.method public static get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    if-nez v0, :cond_0

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->obtain()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    .line 4
    iput-object p0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 5
    :cond_0
    const-string v1, "|.RecentlyPlaylist.|"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object p0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object p0

    iput-object p0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    :cond_1
    return-object v0

    :cond_2
    const/4 p0, 0x0

    return-object p0
.end method

.method public static getAllPersist()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getAllPersist()Ljava/util/List;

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
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->obtain()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    iput-object v2, v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 41
    .line 42
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-object v1
.end method

.method public static getAllPlaylist()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getAll()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 32
    .line 33
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 54
    .line 55
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_0

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->obtain()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    iput-object v3, v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 77
    .line 78
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    .line 79
    .line 80
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v3, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    .line 89
    .line 90
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 97
    .line 98
    .line 99
    return-object v0
.end method

.method public static getAllSmartLink()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mSmartLinkPlaylists:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static getDefaultStorePolicy()Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getDefaultStorePolicy()Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static getDefaultTaskExecutor()Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getDefaultTaskExecutor()Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static getFavPlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getFavPlaylistName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private static getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;
    .locals 1

    .line 1
    const-string v0, "PlaylistManager"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 8
    .line 9
    return-object v0
.end method

.method public static isFavorite()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->isFavorite(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result v0

    return v0
.end method

.method public static isFavorite(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 1

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->isFavorite(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result p0

    return p0
.end method

.method private static obtain()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->gRecyclerLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->gRecyclerTop:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;-><init>()V

    .line 11
    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-object v1

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mNext:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 18
    .line 19
    sput-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->gRecyclerTop:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 20
    .line 21
    sget v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->gRecyclerUsed:I

    .line 22
    .line 23
    add-int/lit8 v2, v2, -0x1

    .line 24
    .line 25
    sput v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->gRecyclerUsed:I

    .line 26
    .line 27
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    const/4 v0, 0x0

    .line 29
    iput-object v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mNext:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->prepareForReuse()V

    .line 32
    .line 33
    .line 34
    return-object v1

    .line 35
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    throw v1
.end method

.method public static restoreTmpPlaylist(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->memoryPlayRestore()Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->obtain()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iput-object p0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 22
    .line 23
    return-object v0
.end method

.method public static saveTmpPlaylist(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)Z
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->memoryPlaySave(Lcom/auraudio/music/smartplayer/meta/PlaylistModel;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method


# virtual methods
.method public add(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->add(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public add(Ljava/util/List;)Z
    .locals 2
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

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->add(Ljava/util/List;)Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public addAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->addAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    return p1
.end method

.method public addAudioInfoList(Ljava/util/List;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->addAudioInfoList(Ljava/util/List;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    return p1
.end method

.method public audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->logger:Lorg/apache/log4j/Logger;

    .line 10
    .line 11
    const-string v0, "no provider found."

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 19
    .line 20
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 21
    .line 22
    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string v1, "Songlist"

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->queryTag(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mMyItemList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 56
    .line 57
    return-object v0
.end method

.method public audioOrderList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->logger:Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    const-string v0, "no provider found."

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return-object p1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mMyItemList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 19
    .line 20
    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v1, "Songlist"

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v1, "play_count"

    .line 39
    .line 40
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->orderBy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->queryTag(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mMyItemList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 60
    .line 61
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mMyItemList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 62
    .line 63
    return-object p1
.end method

.method public cacheModify()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->cacheModify()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public clear()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->clear()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public clearPlayedState()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->clearPlayedState()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public commitModify()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->commitModify()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->indexOf(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    return p1
.end method

.method public delete()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->deletePlaylist(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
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
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const-class v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 11
    .line 12
    if-eq v3, v1, :cond_1

    .line 13
    .line 14
    return v2

    .line 15
    :cond_1
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 18
    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz p1, :cond_3

    .line 24
    .line 25
    return v2

    .line 26
    :cond_2
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    return v0
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 2

    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    return-object p1
.end method

.method public getAudioListByOriginalIndex(I)Ljava/util/List;
    .locals 2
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
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getAudioListByOriginalIndex(I)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    return-object p1
.end method

.method public getCurrentPositionOrigIndex()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getCurrentPositionOrigIndex()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    return v0
.end method

.method public getGenenicPlaylistMetaInfo(ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getMetaInfo(ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    return-object p1
.end method

.method public getPlayedAudioCount()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getPlayedAudioCount()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public getPlaylistType()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getPlaylistType()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistType;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return-object v0
.end method

.method public getPosition()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getPosition()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, -0x1

    .line 19
    :goto_0
    return v0
.end method

.method public getPositionOrigIndex(I)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getPositionOrigIndex(I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, -0x1

    .line 19
    :goto_0
    return p1
.end method

.method public getRealSize()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->getRealSize()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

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
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, -0x1

    .line 19
    :goto_0
    return p1
.end method

.method public indexOf(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->indexOf(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, -0x1

    .line 19
    :goto_0
    return p1
.end method

.method public insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    return p1
.end method

.method public insertAll(Ljava/util/List;I)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->insertAll(Ljava/util/List;I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, -0x1

    .line 19
    :goto_0
    return p1
.end method

.method public insertOrMove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->insertOrMove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    return p1
.end method

.method public insertOrMoveAll(Ljava/util/List;I)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->insertOrMoveAll(Ljava/util/List;I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, -0x1

    .line 19
    :goto_0
    return p1
.end method

.method public insertOrUpdateCount(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->insertOrUpdateCount(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    return p1
.end method

.method public isAllAudioBeenPlayed()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->isAllAudioBeenPlayed()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public items()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->items()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    return-object v0
.end method

.method public move(II)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->move(II)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public name()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->name()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    return-object v0
.end method

.method public originalIndex2RealIndex(I)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->originalIndex2RealIndex(I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, -0x1

    .line 19
    :goto_0
    return p1
.end method

.method public pauseGetItems()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->pauseGetItems()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public playIndex(I)Z
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playIndex(II)Z
    .locals 1

    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 2

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v1

    invoke-interface {v1, p0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->setCurrentPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->playIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public playIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 2

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v1

    invoke-interface {v1, p0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->setCurrentPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 4
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->playIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v1, p0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->setCurrentPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->isAllAudioBeenPlayed()Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_1

    .line 44
    .line 45
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    new-instance v0, Lcom/auraudio/music/smartplayer/event/PlaylistPlayCompleteEvent;

    .line 50
    .line 51
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/event/PlaylistPlayCompleteEvent;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    new-instance v0, Lcom/auraudio/music/smartplayer/event/PlaylistNextEvent;

    .line 62
    .line 63
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/event/PlaylistNextEvent;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    return p1

    .line 70
    :cond_2
    const/4 p1, 0x0

    .line 71
    return p1
.end method

.method public playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v1, p0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->setCurrentPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    return p1

    .line 38
    :cond_1
    const/4 p1, 0x0

    .line 39
    return p1
.end method

.method public playRealIndex(I)Z
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playRealIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playRealIndex(II)Z
    .locals 2

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->playRealIndex(II)Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public playRealIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 2

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->playRealIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public playRealIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 2

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->playRealIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public prepareForReuse()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mRecycled:Z

    .line 3
    .line 4
    return-void
.end method

.method public query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    return-object p1
.end method

.method public final recycle()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mRecycled:Z

    .line 3
    .line 4
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->gRecyclerLock:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter v1

    .line 7
    :try_start_0
    sget v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->gRecyclerUsed:I

    .line 8
    .line 9
    const/16 v3, 0x64

    .line 10
    .line 11
    if-ge v2, v3, :cond_0

    .line 12
    .line 13
    add-int/2addr v2, v0

    .line 14
    sput v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->gRecyclerUsed:I

    .line 15
    .line 16
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->gRecyclerTop:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->mNext:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 19
    .line 20
    sput-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->gRecyclerTop:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    monitor-exit v1

    .line 26
    return-void

    .line 27
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v0
.end method

.method public remove([I)I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->remove([I)I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 2

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    if-nez p1, :cond_0

    return-void

    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    return-void
.end method

.method public remove(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    if-eqz p1, :cond_3

    .line 3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    .line 4
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    new-array v0, v0, [I

    .line 5
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v1, 0x0

    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->indexOf(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    move-result v2

    if-ltz v2, :cond_1

    add-int/lit8 v3, v1, 0x1

    .line 7
    aput v2, v0, v1

    move v1, v3

    goto :goto_0

    :cond_2
    if-lez v1, :cond_3

    .line 8
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->remove([I)I

    :cond_3
    :goto_1
    return-void
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->remove(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public rename(Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->renamePlaylist(Ljava/lang/String;Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iput-object p1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 26
    .line 27
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sName2Playlist:Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-virtual {v2, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    :cond_0
    return v0
.end method

.method public resumeGetItems()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->resumeGetItems()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public save()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->save()Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$1;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$1;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public setPosition(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->setPosition(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public setRealSize(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->setRealSize(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setSizeChangeCallBack(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->setSizeChangeCallBack(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public size()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlaylistModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/PlaylistModel;->size()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    return v0
.end method
