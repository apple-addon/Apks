.class public Lcom/auraudio/music/smartplayer/medialist/MediaListManager;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "MediaListManager"

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static sInstance:Lcom/auraudio/music/smartplayer/medialist/MediaListManager;


# instance fields
.field private mAllAlbum:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mAllAlbumArtist:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mAllArtist:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mAllMusic:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mAllPersist:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation
.end field

.field private mAllStyle:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mName2Items:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;>;"
        }
    .end annotation
.end field

.field private mName3Items:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName2Items:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName3Items:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/a;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/medialist/a;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaListManager;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/medialist/MediaListManager;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->lambda$new$0(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->sInstance:Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->sInstance:Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->sInstance:Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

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
    sget-object v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->sInstance:Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 27
    .line 28
    return-object v0
.end method

.method private synthetic lambda$new$0(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    const/4 p1, 0x0

    .line 22
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllMusic:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    :cond_2
    :goto_0
    return-void
.end method


# virtual methods
.method public getAlbum(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public getAlbumArtists(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    sget-object p1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const-string p2, "!!! no media provider !!!"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :cond_0
    const-class p2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 21
    .line 22
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 31
    .line 32
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 33
    .line 34
    .line 35
    return-object p2
.end method

.method public getAlbums(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    sget-object p1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const-string p2, "!!! no media provider !!!"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :cond_0
    const-class p2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 21
    .line 22
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 31
    .line 32
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 33
    .line 34
    .line 35
    return-object p2
.end method

.method public getAllAlbum()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllAlbum:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllAlbum:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    sget-object v1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 23
    .line 24
    const-string v2, "!!! no media provider !!!"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    monitor-exit v0

    .line 30
    const/4 v0, 0x0

    .line 31
    return-object v0

    .line 32
    :catchall_0
    move-exception v1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 35
    .line 36
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    new-instance v2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 45
    .line 46
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 47
    .line 48
    .line 49
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllAlbum:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 50
    .line 51
    :cond_1
    monitor-exit v0

    .line 52
    goto :goto_1

    .line 53
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    throw v1

    .line 55
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllAlbum:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 56
    .line 57
    return-object v0
.end method

.method public getAllAlbumArtist()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllAlbumArtist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllAlbumArtist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    sget-object v1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 23
    .line 24
    const-string v2, "!!! no media provider !!!"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    monitor-exit v0

    .line 30
    const/4 v0, 0x0

    .line 31
    return-object v0

    .line 32
    :catchall_0
    move-exception v1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 35
    .line 36
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    new-instance v2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 45
    .line 46
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 47
    .line 48
    .line 49
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllAlbumArtist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 50
    .line 51
    :cond_1
    monitor-exit v0

    .line 52
    goto :goto_1

    .line 53
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    throw v1

    .line 55
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllAlbumArtist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 56
    .line 57
    return-object v0
.end method

.method public getAllArtist()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllArtist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllArtist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    sget-object v1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 23
    .line 24
    const-string v2, "!!! no media provider !!!"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    monitor-exit v0

    .line 30
    const/4 v0, 0x0

    .line 31
    return-object v0

    .line 32
    :catchall_0
    move-exception v1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 35
    .line 36
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    new-instance v2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 45
    .line 46
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 47
    .line 48
    .line 49
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllArtist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 50
    .line 51
    :cond_1
    monitor-exit v0

    .line 52
    goto :goto_1

    .line 53
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    throw v1

    .line 55
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllArtist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 56
    .line 57
    return-object v0
.end method

.method public getAllMusic()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllMusic:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllMusic:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 37
    .line 38
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllMusic:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 39
    .line 40
    if-nez v0, :cond_3

    .line 41
    .line 42
    const-class v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 43
    .line 44
    monitor-enter v0

    .line 45
    :try_start_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllMusic:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 46
    .line 47
    if-nez v2, :cond_2

    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    if-nez v2, :cond_1

    .line 58
    .line 59
    sget-object v2, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 60
    .line 61
    const-string v3, "!!! no media provider !!!"

    .line 62
    .line 63
    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    monitor-exit v0

    .line 67
    return-object v1

    .line 68
    :catchall_0
    move-exception v1

    .line 69
    goto :goto_0

    .line 70
    :cond_1
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 71
    .line 72
    invoke-interface {v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    new-instance v2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 81
    .line 82
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 83
    .line 84
    .line 85
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllMusic:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 86
    .line 87
    :cond_2
    monitor-exit v0

    .line 88
    goto :goto_1

    .line 89
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    throw v1

    .line 91
    :cond_3
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllMusic:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 92
    .line 93
    return-object v0
.end method

.method public getAllMusicWithPaging(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllMusic:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_6

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllMusic:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    if-nez v1, :cond_5

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    sget-object p1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 23
    .line 24
    const-string p2, "!!! no media provider !!!"

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    monitor-exit v0

    .line 30
    const/4 p1, 0x0

    .line 31
    return-object p1

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 35
    .line 36
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 41
    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    move-object v3, v2

    .line 45
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 46
    .line 47
    invoke-virtual {v3, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->setLimit(I)V

    .line 48
    .line 49
    .line 50
    move-object v3, v2

    .line 51
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 52
    .line 53
    add-int/lit8 v4, p1, -0x1

    .line 54
    .line 55
    mul-int v4, v4, p2

    .line 56
    .line 57
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->setOffset(I)V

    .line 58
    .line 59
    .line 60
    :cond_1
    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 61
    .line 62
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-eqz p2, :cond_2

    .line 71
    .line 72
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    goto :goto_0

    .line 77
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/Config;->isSlidingWindowEnabled()Z

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-eqz p2, :cond_3

    .line 82
    .line 83
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    .line 84
    .line 85
    invoke-direct {p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->loadAsync()V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_3
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    instance-of v1, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 97
    .line 98
    if-eqz v1, :cond_4

    .line 99
    .line 100
    move-object v1, p2

    .line 101
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 102
    .line 103
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadPage(I)V

    .line 104
    .line 105
    .line 106
    :cond_4
    move-object p1, p2

    .line 107
    :goto_0
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 108
    .line 109
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 110
    .line 111
    .line 112
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllMusic:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 113
    .line 114
    :cond_5
    monitor-exit v0

    .line 115
    goto :goto_2

    .line 116
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 117
    throw p1

    .line 118
    :cond_6
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllMusic:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 119
    .line 120
    return-object p1
.end method

.method public getAllMusicWithoutCache()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const-string v1, "!!! no media provider !!!"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    return-object v0

    .line 20
    :cond_0
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 21
    .line 22
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 31
    .line 32
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 33
    .line 34
    .line 35
    return-object v1
.end method

.method public getAllPlaylistPersist()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllPersist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllPersist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    sget-object v1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 23
    .line 24
    const-string v2, "!!! no media provider !!!"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    monitor-exit v0

    .line 30
    const/4 v0, 0x0

    .line 31
    return-object v0

    .line 32
    :catchall_0
    move-exception v1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 35
    .line 36
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    new-instance v2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 45
    .line 46
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 47
    .line 48
    .line 49
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllPersist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 50
    .line 51
    :cond_1
    monitor-exit v0

    .line 52
    goto :goto_1

    .line 53
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    throw v1

    .line 55
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllPersist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 56
    .line 57
    return-object v0
.end method

.method public getAllStyle()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllStyle:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllStyle:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    sget-object v1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 23
    .line 24
    const-string v2, "!!! no media provider !!!"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    monitor-exit v0

    .line 30
    const/4 v0, 0x0

    .line 31
    return-object v0

    .line 32
    :catchall_0
    move-exception v1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 35
    .line 36
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    new-instance v2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 45
    .line 46
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 47
    .line 48
    .line 49
    iput-object v2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllStyle:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 50
    .line 51
    :cond_1
    monitor-exit v0

    .line 52
    goto :goto_1

    .line 53
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    throw v1

    .line 55
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllStyle:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 56
    .line 57
    return-object v0
.end method

.method public getArtist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public getArtists(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    sget-object p1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const-string p2, "!!! no media provider !!!"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :cond_0
    const-class p2, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 21
    .line 22
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 31
    .line 32
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 33
    .line 34
    .line 35
    return-object p2
.end method

.method public getAudios(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object p1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const-string p2, "!!! no media provider !!!"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :cond_0
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 21
    .line 22
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    move-object v1, v0

    .line 31
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 32
    .line 33
    invoke-virtual {v1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->setLimit(I)V

    .line 34
    .line 35
    .line 36
    add-int/lit8 v2, p1, -0x1

    .line 37
    .line 38
    mul-int v2, v2, p2

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->setOffset(I)V

    .line 41
    .line 42
    .line 43
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    instance-of v0, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    move-object v0, p2

    .line 52
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadPage(I)V

    .line 55
    .line 56
    .line 57
    :cond_2
    new-instance p1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 58
    .line 59
    invoke-direct {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 60
    .line 61
    .line 62
    return-object p1
.end method

.method public getCurrentPlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    const-string v0, "|.JiShiHouBo.|"

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getPlaylistItem(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 29
    .line 30
    if-ne v1, v2, :cond_1

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlaylistName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    new-instance v2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 49
    .line 50
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 51
    .line 52
    invoke-interface {v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const-string v3, "CurrentList"

    .line 61
    .line 62
    invoke-virtual {v0, v3, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 71
    .line 72
    .line 73
    move-object v0, v2

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    const/4 v0, 0x0

    .line 76
    :goto_0
    return-object v0
.end method

.method public getCurrentQueue(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p1, "|.JiShiHouBo.|"

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getPlaylistItem2(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getFavPlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    move-result-object v0

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFavPlaylistName()Ljava/lang/String;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName3Items:Ljava/util/HashMap;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    goto :goto_0

    .line 4
    :cond_0
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName3Items:Ljava/util/HashMap;

    move-object v1, v2

    :goto_0
    if-nez v1, :cond_4

    .line 5
    const-class v3, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    monitor-enter v3

    .line 6
    :try_start_0
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName3Items:Ljava/util/HashMap;

    if-eqz v4, :cond_1

    .line 7
    invoke-virtual {v4, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    :goto_1
    if-nez v1, :cond_3

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v1

    if-nez v1, :cond_2

    .line 9
    sget-object v0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    const-string v1, "!!! no media provider !!!"

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 10
    monitor-exit v3

    return-object v2

    .line 11
    :cond_2
    new-instance v2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    const-class v4, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    invoke-interface {v1, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v1

    const-string v4, "Songlist"

    invoke-virtual {v1, v4, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object v1

    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName3Items:Ljava/util/HashMap;

    invoke-virtual {v1, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v1, v2

    .line 14
    :cond_3
    monitor-exit v3

    goto :goto_3

    :goto_2
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_4
    :goto_3
    return-object v1
.end method

.method public getFavPlaylist(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object p1

    if-nez p1, :cond_0

    .line 16
    sget-object p1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    const-string p2, "!!! no media provider !!!"

    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return-object p1

    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    move-result-object p2

    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFavPlaylistName()Ljava/lang/String;

    move-result-object p2

    .line 18
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    const-string v1, "Songlist"

    invoke-virtual {p1, v1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object v0
.end method

.method public getOrderPlaylistItem(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName2Items:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    const-class v1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 12
    .line 13
    monitor-enter v1

    .line 14
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName2Items:Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    sget-object p1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 35
    .line 36
    const-string v0, "!!! no media provider !!!"

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    monitor-exit v1

    .line 42
    const/4 p1, 0x0

    .line 43
    return-object p1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance v2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 49
    .line 50
    invoke-interface {v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v3, "Songlist"

    .line 59
    .line 60
    invoke-virtual {v0, v3, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const-string v3, "play_count"

    .line 65
    .line 66
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->orderBy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName2Items:Ljava/util/HashMap;

    .line 78
    .line 79
    invoke-virtual {v0, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-object v0, v2

    .line 83
    :cond_1
    monitor-exit v1

    .line 84
    goto :goto_1

    .line 85
    :goto_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    throw p1

    .line 87
    :cond_2
    :goto_1
    return-object v0
.end method

.method public getPlaylistItem(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName2Items:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    const-class v1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 12
    .line 13
    monitor-enter v1

    .line 14
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName2Items:Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    sget-object p1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 35
    .line 36
    const-string v0, "!!! no media provider !!!"

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    monitor-exit v1

    .line 42
    const/4 p1, 0x0

    .line 43
    return-object p1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance v2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 49
    .line 50
    invoke-interface {v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v3, "Songlist"

    .line 59
    .line 60
    invoke-virtual {v0, v3, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName2Items:Ljava/util/HashMap;

    .line 72
    .line 73
    invoke-virtual {v0, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-object v0, v2

    .line 77
    :cond_1
    monitor-exit v1

    .line 78
    goto :goto_1

    .line 79
    :goto_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    throw p1

    .line 81
    :cond_2
    :goto_1
    return-object v0
.end method

.method public getPlaylistItem2(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object p1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const-string v0, "!!! no media provider !!!"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 21
    .line 22
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 23
    .line 24
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v2, "Songlist"

    .line 33
    .line 34
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 43
    .line 44
    .line 45
    return-object v1
.end method

.method public getRecentPlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    if-ne v1, v2, :cond_0

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/RecentlyPlaylist;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/RecentlyPlaylist;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/RecentlyPlaylist;->audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object v0

    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    if-ne v0, v1, :cond_1

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    move-result-object v0

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getRecentPlaylistName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getPlaylistItem(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getRecentPlaylist(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object p1

    .line 7
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object p2

    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    if-ne p2, v0, :cond_0

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/RecentlyPlaylist;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/RecentlyPlaylist;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/RecentlyPlaylist;->audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object p1

    goto :goto_0

    .line 9
    :cond_0
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object p1

    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    if-ne p1, p2, :cond_1

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    move-result-object p1

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getRecentPlaylistName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getPlaylistItem(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public getRecentlyAddFilePlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "RecentAddFile"

    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getPlaylistItem(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object v0

    return-object v0
.end method

.method public getRecentlyAddFilePlaylist(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 2
    const-string p1, "RecentAddFile"

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getPlaylistItem2(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object p1

    return-object p1
.end method

.method public getStatisticsList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    if-ne v1, v2, :cond_0

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsPlayList;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsPlayList;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsPlayList;->audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object v0

    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    if-ne v0, v1, :cond_1

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    move-result-object v0

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getStatisticsPlayListName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getOrderPlaylistItem(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getStatisticsList(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object p1

    .line 7
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object p2

    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    if-ne p2, v0, :cond_0

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsPlayList;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsPlayList;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsPlayList;->audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object p1

    goto :goto_0

    .line 9
    :cond_0
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object p1

    sget-object p2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    if-ne p1, p2, :cond_1

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    move-result-object p1

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getStatisticsPlayListName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getOrderPlaylistItem(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public getStyle(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public getStyles(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    sget-object p1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const-string p2, "!!! no media provider !!!"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :cond_0
    const-class p2, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 21
    .line 22
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 31
    .line 32
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 33
    .line 34
    .line 35
    return-object p2
.end method

.method public rawQuery(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v2, "Name"

    .line 24
    .line 25
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->contains(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 34
    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method

.method public resetData()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllMusic:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllAlbum:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllArtist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllStyle:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllPersist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllAlbumArtist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName2Items:Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName3Items:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public resetDataByClass(Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    if-ne p1, v0, :cond_1

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mAllPersist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName2Items:Ljava/util/HashMap;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName3Items:Ljava/util/HashMap;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public resetFavData()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->mName3Items:Ljava/util/HashMap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public searchAlbum(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 14
    .line 15
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v2, "Name"

    .line 24
    .line 25
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 34
    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method

.method public searchAlbumForContains(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 14
    .line 15
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v2, "Name"

    .line 24
    .line 25
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->contains(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 34
    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method

.method public searchArtist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 14
    .line 15
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v2, "Name"

    .line 24
    .line 25
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->contains(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 34
    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method

.method public searchStyle(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 14
    .line 15
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v2, "Name"

    .line 24
    .line 25
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->contains(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 34
    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method

.method public test()V
    .locals 0

    return-void
.end method

.method public testAlbum()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAllAlbum()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager$1;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager$1;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaListManager;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->remove(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public testAudio()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAllMusic()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaListManager$2;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager$2;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaListManager;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public testFileExplorer()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "media_explorer"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->hasFeature(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->func()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 28
    .line 29
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 30
    .line 31
    const-string v2, "/mnt/sdcard/Music"

    .line 32
    .line 33
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->fileList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method
