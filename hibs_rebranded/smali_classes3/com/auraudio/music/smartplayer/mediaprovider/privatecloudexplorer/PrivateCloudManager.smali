.class public Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field protected mAudioCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field protected mFileCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;",
            ">;>;>;"
        }
    .end annotation
.end field

.field protected mLoadingPath:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field protected mTrackCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->mLoadingPath:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Landroid/util/LruCache;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->mFileCache:Landroid/util/LruCache;

    .line 18
    .line 19
    new-instance v0, Landroid/util/LruCache;

    .line 20
    .line 21
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->mAudioCache:Landroid/util/LruCache;

    .line 25
    .line 26
    new-instance v0, Landroid/util/LruCache;

    .line 27
    .line 28
    const/4 v1, 0x5

    .line 29
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->mTrackCache:Landroid/util/LruCache;

    .line 33
    .line 34
    return-void
.end method

.method private generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;
    .locals 24

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v16, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v2, p5

    .line 8
    .line 9
    move-object/from16 v22, p6

    .line 10
    .line 11
    new-instance v23, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 12
    .line 13
    move-object/from16 v0, v23

    .line 14
    .line 15
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v19

    .line 19
    const/16 v20, 0x0

    .line 20
    .line 21
    const/16 v21, 0x0

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    const-wide/16 v5, -0x1

    .line 25
    .line 26
    const/4 v7, 0x0

    .line 27
    const/4 v8, 0x0

    .line 28
    const/4 v9, 0x0

    .line 29
    const/4 v10, 0x0

    .line 30
    const/4 v11, 0x0

    .line 31
    const/4 v12, 0x0

    .line 32
    const/4 v13, 0x0

    .line 33
    const/4 v14, 0x0

    .line 34
    const/4 v15, 0x1

    .line 35
    const/16 v17, 0x0

    .line 36
    .line 37
    const/16 v18, 0x0

    .line 38
    .line 39
    invoke-direct/range {v0 .. v22}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-object v23
.end method

.method private generateUriList(Ljava/util/List;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_0

    .line 12
    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v3, "[common]"

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;

    .line 28
    .line 29
    invoke-interface {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->fileUrl()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-object v0
.end method

.method private getHttpEncoding(Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {}, Lvd/b;->c()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/net/URL;

    .line 6
    .line 7
    invoke-direct {v1, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/net/HttpURLConnection;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v1, Ljava/io/BufferedInputStream;

    .line 21
    .line 22
    invoke-direct {v1, p1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 23
    .line 24
    .line 25
    const/16 p1, 0xc8

    .line 26
    .line 27
    invoke-static {v1, p1}, Lvd/b;->f(Ljava/io/InputStream;I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object v0, p1

    .line 35
    :goto_0
    return-object v0
.end method


# virtual methods
.method public loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/BaseQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;
    .locals 36

    move-object/from16 v8, p0

    .line 1
    const-string v0, "tag-n cue parse error : "

    .line 2
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/BaseQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v1

    .line 3
    const-string v2, "meta_path"

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Ljava/lang/String;

    const/4 v10, 0x0

    if-nez v9, :cond_0

    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;

    invoke-direct {v0, v10, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 5
    :cond_0
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    move-result v11

    if-eqz v11, :cond_1

    .line 6
    iget-object v2, v8, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->mAudioCache:Landroid/util/LruCache;

    invoke-virtual {v2, v9}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;

    if-eqz v2, :cond_1

    return-object v2

    .line 7
    :cond_1
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 8
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 9
    const-string v2, "lyric_list"

    const-string v3, "tag-n loadAudioInfo filelist size "

    const-string v4, "file_list"

    const-string v5, "no file list found for path : "

    if-eqz v11, :cond_3

    .line 10
    iget-object v1, v8, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v1, v9}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    if-nez v1, :cond_2

    .line 11
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;

    invoke-direct {v0, v10, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 13
    :cond_2
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    .line 14
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v5

    .line 15
    sget-object v6, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v3

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v6, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 16
    const-string v3, "dir_list"

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    .line 17
    invoke-interface {v12, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 18
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    .line 19
    invoke-interface {v13, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    move v15, v3

    move-object v7, v4

    move v6, v5

    goto/16 :goto_0

    .line 20
    :cond_3
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v1

    .line 21
    iget-object v6, v8, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v6, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map;

    if-nez v6, :cond_4

    .line 22
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 23
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;

    invoke-direct {v0, v10, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 24
    :cond_4
    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    .line 25
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 26
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 27
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;

    .line 28
    invoke-interface {v7}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->path()Ljava/lang/String;

    move-result-object v15

    .line 29
    invoke-virtual {v15, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_5

    .line 30
    invoke-interface {v5, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    invoke-interface {v4, v7}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 32
    :cond_6
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v1

    .line 33
    sget-object v7, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v3

    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v7, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 34
    invoke-interface {v12, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 35
    invoke-interface {v6, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    .line 36
    invoke-interface {v13, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    move v6, v1

    move-object v7, v5

    const/4 v15, 0x0

    .line 37
    :goto_0
    new-instance v5, Landroid/util/SparseArray;

    invoke-direct {v5}, Landroid/util/SparseArray;-><init>()V

    .line 38
    new-instance v4, Landroid/util/SparseArray;

    invoke-direct {v4}, Landroid/util/SparseArray;-><init>()V

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v6, :cond_1e

    .line 39
    invoke-interface {v7, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;

    .line 40
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "[common]"

    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v16, v6

    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->fileUrl()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 41
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->nameWithoutExtension()Ljava/lang/String;

    move-result-object v10

    move-object/from16 v17, v7

    .line 42
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->getExtension()Ljava/lang/String;

    move-result-object v7

    move-object/from16 v18, v9

    .line 43
    sget-object v9, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->logger:Lorg/apache/log4j/Logger;

    move/from16 v19, v11

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v20, v13

    const-string v13, "tag-n path:"

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v13, ", ext="

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v9, v11}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 44
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v11

    if-nez v11, :cond_7

    const-string v11, "m3u"

    invoke-virtual {v7, v11}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v11

    if-nez v11, :cond_b

    const-string v11, "m3u8"

    invoke-virtual {v7, v11}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_7

    goto/16 :goto_5

    .line 45
    :cond_7
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v11

    const-string v13, "\nsize : "

    if-nez v11, :cond_f

    const-string v11, "iso"

    invoke-virtual {v7, v11}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_f

    .line 46
    iget-object v6, v8, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->mTrackCache:Landroid/util/LruCache;

    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->path()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    if-eqz v6, :cond_9

    .line 47
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "tag-n track cache match -> iso : "

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->path()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v1

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 49
    invoke-virtual {v9, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 50
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move v7, v2

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_8

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    add-int/lit8 v10, v7, 0x1

    .line 51
    invoke-virtual {v4, v7, v9}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v7, v10

    goto :goto_2

    :cond_8
    add-int v1, v15, v3

    .line 52
    new-instance v9, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v9, v2, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v5, v1, v9}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move-object/from16 v22, v0

    move/from16 v23, v3

    move-object v11, v4

    move-object v10, v5

    move v2, v7

    :goto_3
    move-object/from16 v5, v20

    goto/16 :goto_13

    .line 53
    :cond_9
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->fileUrl()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v6, v7}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    move-result-object v6

    .line 54
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "tag-n iso infoList size "

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v6, :cond_a

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v10

    goto :goto_4

    :cond_a
    const/4 v10, 0x0

    :goto_4
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v9, v7}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 55
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    if-nez v6, :cond_c

    add-int v1, v15, v3

    .line 56
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v6, v2, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v5, v1, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_b
    :goto_5
    move-object/from16 v22, v0

    move/from16 v23, v3

    move-object v11, v4

    move-object v10, v5

    goto :goto_3

    .line 57
    :cond_c
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    move v9, v2

    :goto_6
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_e

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/hiby/music/sdk/MediaInfo;

    .line 58
    iget-object v11, v10, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    invoke-virtual {v11, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v11

    if-nez v11, :cond_d

    .line 59
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v13, v10, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    iput-object v11, v10, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 60
    :cond_d
    new-instance v11, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v23

    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->getId()Ljava/lang/String;

    move-result-object v24

    new-instance v13, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaPath;

    invoke-direct {v13, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaPath;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;)V

    invoke-virtual {v13}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v26

    const/16 v25, 0x0

    move-object/from16 v21, v11

    move-object/from16 v22, v10

    invoke-direct/range {v21 .. v26}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    invoke-interface {v7, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    invoke-virtual {v4, v9, v11}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v9, v9, 0x1

    goto :goto_6

    :cond_e
    add-int v6, v15, v3

    .line 63
    new-instance v10, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v10, v2, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v5, v6, v10}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 64
    iget-object v2, v8, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->mTrackCache:Landroid/util/LruCache;

    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->path()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1, v7}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v22, v0

    move/from16 v23, v3

    move-object v11, v4

    move-object v10, v5

    move v2, v9

    goto/16 :goto_3

    .line 65
    :cond_f
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v11

    move-object/from16 v21, v10

    const-string v10, "cue"

    if-nez v11, :cond_10

    invoke-virtual {v7, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v11

    if-nez v11, :cond_11

    :cond_10
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->getEmbeddedCueString()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v11

    if-nez v11, :cond_1b

    .line 66
    :cond_11
    iget-object v11, v8, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->mTrackCache:Landroid/util/LruCache;

    move-object/from16 v22, v0

    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->path()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v11, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_13

    .line 67
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "tag-n track cache match -> cue : "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->path()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 69
    invoke-virtual {v9, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 70
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move v6, v2

    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_12

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    add-int/lit8 v9, v6, 0x1

    .line 71
    invoke-virtual {v4, v6, v7}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v6, v9

    goto :goto_7

    :cond_12
    add-int v1, v15, v3

    .line 72
    new-instance v7, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v7, v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v5, v1, v7}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move/from16 v23, v3

    move-object v11, v4

    move-object v10, v5

    move v2, v6

    goto/16 :goto_3

    .line 73
    :cond_13
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/16 v9, 0x8

    .line 74
    :try_start_0
    invoke-virtual {v6, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v9
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_d
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_c
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    :try_start_1
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v11

    if-nez v11, :cond_14

    invoke-virtual {v7, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_14

    .line 76
    invoke-static {v9}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getCueSheetFromHttp(Ljava/lang/String;)Lvd/c;

    move-result-object v7

    goto :goto_a

    :catchall_0
    move-exception v0

    goto/16 :goto_c

    :catch_0
    move/from16 v28, v2

    goto/16 :goto_d

    :catch_1
    move/from16 v28, v2

    :catch_2
    :goto_8
    move-object/from16 v9, v22

    goto/16 :goto_f

    :catch_3
    move/from16 v28, v2

    :catch_4
    :goto_9
    move-object/from16 v9, v22

    goto/16 :goto_10

    .line 77
    :cond_14
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->getEmbeddedCueString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lvd/b;->p(Ljava/lang/String;)Lvd/c;

    move-result-object v7

    :goto_a
    if-eqz v7, :cond_1a

    .line 78
    invoke-virtual {v7}, Lvd/c;->c()Ljava/util/List;

    move-result-object v9

    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_1a

    .line 79
    invoke-static {v7, v1, v12}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getCueAudioFileFromItemList(Lvd/c;Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;Ljava/util/List;)Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;

    move-result-object v9

    if-eqz v9, :cond_19

    .line 80
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v10

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v9}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->fileUrl()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-interface {v10, v11}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object v10

    if-eqz v10, :cond_18

    .line 81
    sget-object v11, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "tag-n debug 12-17 sheet.getAllTrackData size: "

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Lvd/c;->c()Ljava/util/List;

    move-result-object v14

    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v14

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v11, v13}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 82
    invoke-virtual {v7}, Lvd/c;->c()Ljava/util/List;

    move-result-object v11

    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v11
    :try_end_1
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/net/UnknownHostException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move/from16 v28, v2

    const/4 v14, 0x0

    const/16 v27, 0x1

    const/16 v29, 0x0

    :goto_b
    :try_start_2
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v21

    if-eqz v21, :cond_16

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lvd/p;

    .line 83
    new-instance v13, Lcom/hiby/music/sdk/MediaInfo;

    invoke-direct {v13}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    move-object/from16 v23, v11

    .line 84
    invoke-virtual {v14}, Lvd/p;->m()Ljava/lang/String;

    move-result-object v11

    iput-object v11, v13, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 85
    invoke-virtual {v7}, Lvd/c;->n()Ljava/lang/String;

    move-result-object v11

    iput-object v11, v13, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 86
    invoke-virtual {v7}, Lvd/c;->l()Ljava/lang/String;

    move-result-object v11

    iput-object v11, v13, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 87
    invoke-interface {v9}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->fileUrl()Ljava/lang/String;

    move-result-object v11

    iput-object v11, v13, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 88
    invoke-static {v14}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getStartLocationOfCueTrack(Lvd/p;)I

    move-result v11

    iput v11, v13, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    const/4 v14, 0x1

    .line 89
    iput v14, v13, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 90
    iput-object v6, v13, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    move/from16 v14, v27

    add-int/lit8 v27, v14, 0x1

    .line 91
    iput v14, v13, Lcom/hiby/music/sdk/MediaInfo;->index:I
    :try_end_2
    .catch Ljava/net/MalformedURLException; {:try_start_2 .. :try_end_2} :catch_a
    .catch Ljava/net/UnknownHostException; {:try_start_2 .. :try_end_2} :catch_9
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_8
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object/from16 v14, v29

    if-eqz v14, :cond_15

    .line 92
    :try_start_3
    invoke-virtual {v14}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->getStartLocation()I

    move-result v24

    sub-int v11, v11, v24

    invoke-virtual {v14, v11}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->setDuration(I)V
    :try_end_3
    .catch Ljava/net/MalformedURLException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/net/UnknownHostException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_b
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 93
    :cond_15
    :try_start_4
    invoke-interface {v9}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->getId()Ljava/lang/String;

    move-result-object v33

    .line 94
    new-instance v11, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v32

    new-instance v14, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaPath;

    invoke-direct {v14, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaPath;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;)V

    invoke-virtual {v14}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v34

    new-instance v14, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaPath;

    invoke-direct {v14, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaPath;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;)V

    invoke-virtual {v14}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v35

    move-object/from16 v30, v11

    move-object/from16 v31, v13

    invoke-direct/range {v30 .. v35}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    invoke-interface {v0, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catch Ljava/net/MalformedURLException; {:try_start_4 .. :try_end_4} :catch_a
    .catch Ljava/net/UnknownHostException; {:try_start_4 .. :try_end_4} :catch_9
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_8
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    move/from16 v13, v28

    .line 96
    :try_start_5
    invoke-virtual {v4, v13, v11}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v28, v13, 0x1

    move-object v14, v11

    move-object/from16 v29, v14

    move-object/from16 v11, v23

    goto :goto_b

    :catch_5
    move/from16 v28, v13

    goto/16 :goto_d

    :catch_6
    move/from16 v28, v13

    goto/16 :goto_8

    :catch_7
    move/from16 v28, v13

    goto/16 :goto_9

    :catch_8
    move/from16 v13, v28

    goto/16 :goto_d

    :catch_9
    move/from16 v13, v28

    goto/16 :goto_8

    :catch_a
    move/from16 v13, v28

    goto/16 :goto_9

    :cond_16
    move/from16 v13, v28

    .line 97
    sget-object v7, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "tag-n cue infoList size "

    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v11

    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v7, v9}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    if-eqz v14, :cond_17

    .line 98
    iget v7, v10, Lcom/hiby/music/sdk/MediaInfo;->length:I

    invoke-virtual {v14}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->getStartLocation()I

    move-result v9

    sub-int/2addr v7, v9

    invoke-virtual {v14, v7}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->setDuration(I)V

    :cond_17
    add-int v7, v15, v3

    .line 99
    new-instance v9, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v9, v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v5, v7, v9}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 100
    iget-object v7, v8, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->mTrackCache:Landroid/util/LruCache;

    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->path()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v7, v1, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catch Ljava/net/MalformedURLException; {:try_start_5 .. :try_end_5} :catch_7
    .catch Ljava/net/UnknownHostException; {:try_start_5 .. :try_end_5} :catch_6
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    move v2, v13

    move-object/from16 v9, v22

    goto/16 :goto_11

    .line 101
    :cond_18
    :try_start_6
    new-instance v1, Ljava/io/IOException;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "AudioFile can\'t get meta for cue  "

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v1, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 102
    :cond_19
    new-instance v1, Ljava/io/IOException;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "AudioFile no found for cue  "

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v1, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 103
    :cond_1a
    new-instance v1, Ljava/io/IOException;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "Parse cue "

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, " failed."

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v1, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_6
    .catch Ljava/net/MalformedURLException; {:try_start_6 .. :try_end_6} :catch_3
    .catch Ljava/net/UnknownHostException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 104
    :goto_c
    throw v0

    :catch_b
    :goto_d
    add-int v1, v15, v3

    .line 105
    new-instance v7, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v7, v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v5, v1, v7}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 106
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v9, v22

    :goto_e
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    move/from16 v2, v28

    goto :goto_11

    :catch_c
    move-object/from16 v9, v22

    move/from16 v28, v2

    :goto_f
    add-int v1, v15, v3

    .line 107
    new-instance v7, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v7, v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v5, v1, v7}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 108
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    goto :goto_e

    :catch_d
    move-object/from16 v9, v22

    move/from16 v28, v2

    :goto_10
    add-int v1, v15, v3

    .line 109
    new-instance v7, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v7, v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v5, v1, v7}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 110
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    goto :goto_e

    :goto_11
    move/from16 v23, v3

    move-object v11, v4

    move-object v10, v5

    move-object/from16 v22, v9

    goto/16 :goto_3

    :cond_1b
    move-object v9, v0

    .line 111
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 112
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v7

    sget-object v10, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 113
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->getId()Ljava/lang/String;

    move-result-object v11

    new-instance v13, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaPath;

    invoke-direct {v13, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaPath;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;)V

    invoke-virtual {v13}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v13

    move-object v14, v1

    move-object/from16 v1, p0

    move-object/from16 v22, v9

    move v9, v2

    move-object v2, v7

    move/from16 v23, v3

    move-object v3, v6

    move-object v7, v4

    move-object/from16 v4, v21

    move-object v6, v5

    move-object v5, v10

    move-object v10, v6

    move-object v6, v11

    move-object v11, v7

    move-object v7, v13

    .line 114
    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    move-result-object v1

    .line 115
    invoke-interface {v14}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->nameWithoutExtension()Ljava/lang/String;

    move-result-object v2

    .line 116
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;

    .line 117
    invoke-interface {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->nameWithoutExtension()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1c

    .line 118
    invoke-interface {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/IPrivateCloudItem;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->setLyricPath(Ljava/lang/String;)V

    move-object/from16 v5, v20

    .line 119
    invoke-interface {v5, v4}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_1d
    move-object/from16 v5, v20

    .line 120
    :goto_12
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int v3, v15, v23

    .line 121
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v2, v9, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v10, v3, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 122
    invoke-virtual {v11, v9, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v2, v9, 0x1

    :goto_13
    add-int/lit8 v3, v23, 0x1

    move-object v13, v5

    move-object v5, v10

    move-object v4, v11

    move/from16 v6, v16

    move-object/from16 v7, v17

    move-object/from16 v9, v18

    move/from16 v11, v19

    move-object/from16 v0, v22

    const/4 v10, 0x0

    goto/16 :goto_1

    :cond_1e
    move-object v10, v5

    move-object/from16 v18, v9

    move/from16 v19, v11

    move-object v11, v4

    .line 123
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;

    invoke-direct {v0, v10, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileOnlineSourceAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    if-eqz v19, :cond_1f

    .line 124
    iget-object v1, v8, Lcom/auraudio/music/smartplayer/mediaprovider/privatecloudexplorer/PrivateCloudManager;->mAudioCache:Landroid/util/LruCache;

    move-object/from16 v2, v18

    invoke-virtual {v1, v2, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1f
    return-object v0
.end method
