.class public Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;
.super Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
.source "SourceFile"


# instance fields
.field protected mList_AudioInfo:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;",
            ">;)V"
        }
    .end annotation

    .line 12
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 13
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 14
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->loadAudioInfoForPlaylist(Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;Lorg/json/JSONArray;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    .line 6
    const-string v0, "search_name"

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->loadAudioInfoForSearch(Lorg/json/JSONArray;)V

    return-void

    .line 8
    :cond_0
    const-string v0, "album_id"

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 9
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->loadAlbumInfo(Lorg/json/JSONArray;)V

    return-void

    .line 10
    :cond_1
    const-string v0, "custom_name"

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 11
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->loadAudioInfoForCustom(Lorg/json/JSONArray;)V

    :cond_2
    return-void
.end method

.method public static synthetic access$002(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$602(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkIndex(I)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ltz p1, :cond_1

    .line 6
    .line 7
    if-lt p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x1

    .line 11
    return p1

    .line 12
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method private loadAlbumInfo(J)V
    .locals 3

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 16
    const-string v0, "hiby://hibymusic/content/album/"

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    .line 17
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    move-result-object v1

    const-string v2, "www.dfim.com"

    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 18
    invoke-static {v0, p1, p2}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    move-result-object p1

    .line 19
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;

    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)V

    const/4 v0, 0x0

    invoke-interface {v1, p1, v0, v0, p2}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    :cond_0
    return-void
.end method

.method private loadAlbumInfo(Lorg/json/JSONArray;)V
    .locals 1

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->createFromJSONArray(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object p1

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    monitor-enter p1

    const/4 v0, 0x1

    .line 9
    :try_start_0
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 11
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    return-void

    :catchall_0
    move-exception v0

    .line 13
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method private loadAudioInfoForCustom(Lorg/json/JSONArray;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 3
    .line 4
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->createFromJSONArray(Lorg/json/JSONArray;)Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 19
    .line 20
    monitor-enter p1

    .line 21
    const/4 v0, 0x1

    .line 22
    :try_start_0
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 27
    .line 28
    .line 29
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    throw v0
.end method

.method private loadAudioInfoForPlaylist(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 3
    .line 4
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->createFromPlaylist(Ljava/util/List;)Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 19
    .line 20
    monitor-enter p1

    .line 21
    const/4 v0, 0x1

    .line 22
    :try_start_0
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 27
    .line 28
    .line 29
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    throw v0
.end method

.method private loadAudioInfoForSearch(Lorg/json/JSONArray;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 3
    .line 4
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->createFromJSONArray(Lorg/json/JSONArray;)Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 19
    .line 20
    monitor-enter p1

    .line 21
    const/4 v0, 0x1

    .line 22
    :try_start_0
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 27
    .line 28
    .line 29
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    throw v0
.end method


# virtual methods
.method public checkIfLoaded()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return v0
.end method

.method public get(I)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->checkIfLoaded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->checkIndex(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 23
    .line 24
    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;I)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->setProvider(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public loadAlbumInfo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;

    .line 2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;->getDingFangAlbumId()J

    move-result-wide v0

    .line 3
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->loadAlbumInfo(J)V

    return-void
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
