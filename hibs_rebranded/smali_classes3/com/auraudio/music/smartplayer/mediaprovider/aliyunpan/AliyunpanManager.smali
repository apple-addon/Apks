.class public Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager$InstanceHolder;
    }
.end annotation


# static fields
.field public static final CHECK_EMBEDDED_CUE_ENABLED:Z = false


# instance fields
.field private mAudioCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mFileCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Le4/a;",
            ">;>;>;"
        }
    .end annotation
.end field

.field private mTrackCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;>;"
        }
    .end annotation
.end field

.field private url2FileIdMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroid/util/LruCache;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mFileCache:Landroid/util/LruCache;

    .line 4
    new-instance v0, Landroid/util/LruCache;

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mAudioCache:Landroid/util/LruCache;

    .line 5
    new-instance v0, Landroid/util/LruCache;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mTrackCache:Landroid/util/LruCache;

    .line 6
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->url2FileIdMap:Ljava/util/Map;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->lambda$init$0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private clearAllMemory()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mFileCache:Landroid/util/LruCache;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mAudioCache:Landroid/util/LruCache;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mTrackCache:Landroid/util/LruCache;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private fix(Lcom/hiby/music/sdk/MediaInfo;Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 10
    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    const-string v0, "unknown"

    .line 16
    .line 17
    iput-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->getName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 25
    .line 26
    :cond_2
    :goto_0
    invoke-virtual {p2}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$SmbSessionFileV2;->getLength()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    iput-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 31
    .line 32
    :cond_3
    return-object p1
.end method

.method private generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;
    .locals 15

    .line 1
    new-instance v14, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 2
    .line 3
    const/4 v12, 0x0

    .line 4
    const/4 v13, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v8, 0x1

    .line 10
    const/4 v11, 0x0

    .line 11
    move-object v0, v14

    .line 12
    move-object/from16 v1, p1

    .line 13
    .line 14
    move-object/from16 v2, p2

    .line 15
    .line 16
    move-object/from16 v6, p3

    .line 17
    .line 18
    move-object/from16 v9, p5

    .line 19
    .line 20
    move-object/from16 v10, p4

    .line 21
    .line 22
    invoke-direct/range {v0 .. v13}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;IILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-object v14
.end method

.method private generateUriList(Ljava/util/List;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Le4/a;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->url2FileIdMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Le4/a;

    .line 26
    .line 27
    invoke-virtual {v1}, Le4/a;->f()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    new-instance v2, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v3, "[common]"

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Le4/a;->j()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    new-instance v3, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    const-string v4, "url:"

    .line 57
    .line 58
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->url2FileIdMap:Ljava/util/Map;

    .line 75
    .line 76
    invoke-virtual {v1}, Le4/a;->b()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-interface {v3, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    return-object v0
.end method

.method private static getCueAudioFileFromHttp(Lvd/c;Le4/a;Ljava/util/List;)Le4/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvd/c;",
            "Le4/a;",
            "Ljava/util/List<",
            "Le4/a;",
            ">;)",
            "Le4/a;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lvd/c;->h()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0}, Lvd/c;->h()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lvd/c;->h()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lvd/j;

    .line 29
    .line 30
    invoke-virtual {p0}, Lvd/j;->c()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lvd/j;->b()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    if-eqz p2, :cond_2

    .line 46
    .line 47
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    check-cast p2, Le4/a;

    .line 52
    .line 53
    invoke-virtual {p2}, Le4/a;->d()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_1

    .line 62
    .line 63
    return-object p2

    .line 64
    :cond_2
    :goto_0
    return-object v0
.end method

.method private getHttpEncoding(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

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
    const/4 v1, 0x0

    .line 6
    :try_start_0
    new-instance v2, Ljava/net/URL;

    .line 7
    .line 8
    invoke-direct {v2, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Ljava/net/HttpURLConnection;

    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, Ljava/util/Map$Entry;

    .line 38
    .line 39
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    check-cast v5, Ljava/lang/String;

    .line 44
    .line 45
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    check-cast v4, Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v2, v5, v4}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception p1

    .line 56
    goto :goto_3

    .line 57
    :catch_0
    move-exception p1

    .line 58
    goto :goto_2

    .line 59
    :cond_0
    invoke-static {}, Ld4/g;->p()Ld4/g;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v2, p1, p2}, Ld4/g;->i(Ljava/lang/String;Ljava/util/Map;)Ljava/io/InputStream;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    new-instance p1, Ljava/io/BufferedInputStream;

    .line 68
    .line 69
    invoke-direct {p1, v1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 70
    .line 71
    .line 72
    const/16 p2, 0xc8

    .line 73
    .line 74
    invoke-static {p1, p2}, Lvd/b;->f(Ljava/io/InputStream;I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    if-nez p1, :cond_1

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_1
    move-object v0, p1

    .line 82
    :goto_1
    if-eqz v1, :cond_2

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 85
    .line 86
    .line 87
    :cond_2
    return-object v0

    .line 88
    :goto_2
    :try_start_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 89
    .line 90
    .line 91
    if-eqz v1, :cond_3

    .line 92
    .line 93
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 94
    .line 95
    .line 96
    :cond_3
    return-object v0

    .line 97
    :goto_3
    if-eqz v1, :cond_4

    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 100
    .line 101
    .line 102
    :cond_4
    throw p1
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager$InstanceHolder;->access$100()Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private isCue(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "cue"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    return p1
.end method

.method private isIso(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "iso"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    return p1
.end method

.method private isM3u(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    const-string v0, "m3u"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const-string v0, "m3u8"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    :cond_0
    const/4 p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    :goto_0
    return p1
.end method

.method private synthetic lambda$init$0(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "alicloudccp.com"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getFileId(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-static {}, Ld4/g;->p()Ld4/g;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, p1}, Ld4/g;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    return-object p1

    .line 24
    :catch_0
    move-exception p1

    .line 25
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    return-object p1
.end method

.method private resolveFileList(Ljava/util/List;ILjava/lang/String;)Ljava/util/Map;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Le4/a;",
            ">;I",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Le4/a;",
            ">;>;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    new-instance v1, Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 6
    .line 7
    .line 8
    if-nez p2, :cond_7

    .line 9
    .line 10
    new-instance v2, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v3, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v4, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v5, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v6, Ljava/util/HashMap;

    .line 31
    .line 32
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 33
    .line 34
    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    const/4 v8, 0x0

    .line 38
    :goto_0
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    if-ge v8, v9, :cond_4

    .line 43
    .line 44
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    check-cast v9, Le4/a;

    .line 49
    .line 50
    invoke-virtual {v9}, Le4/a;->k()Z

    .line 51
    .line 52
    .line 53
    move-result v10

    .line 54
    if-eqz v10, :cond_1

    .line 55
    .line 56
    invoke-interface {v3, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    :cond_0
    const/4 v7, 0x0

    .line 60
    goto :goto_3

    .line 61
    :cond_1
    invoke-interface {v5, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    sget-object v10, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 65
    .line 66
    array-length v11, v10

    .line 67
    const/4 v12, 0x0

    .line 68
    :goto_1
    if-ge v12, v11, :cond_0

    .line 69
    .line 70
    aget-object v13, v10, v12

    .line 71
    .line 72
    invoke-virtual {v9}, Le4/a;->d()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v14

    .line 76
    invoke-static {v14}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v14

    .line 80
    const-string v15, "cue"

    .line 81
    .line 82
    invoke-virtual {v14, v15}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result v15

    .line 86
    if-eqz v15, :cond_2

    .line 87
    .line 88
    invoke-virtual {v9}, Le4/a;->d()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v15

    .line 92
    invoke-virtual {v9}, Le4/a;->d()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    const-string v0, "."

    .line 97
    .line 98
    invoke-virtual {v7, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    const/4 v7, 0x0

    .line 103
    invoke-virtual {v15, v7, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-interface {v6, v0, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_2
    const/4 v7, 0x0

    .line 112
    :goto_2
    invoke-virtual {v14, v13}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_3

    .line 117
    .line 118
    invoke-interface {v2, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_3
    add-int/lit8 v12, v12, 0x1

    .line 123
    .line 124
    move-object/from16 v0, p1

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 128
    .line 129
    move-object/from16 v0, p1

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_4
    move-object/from16 v0, p0

    .line 133
    .line 134
    invoke-direct {v0, v6, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->stripSameCue(Ljava/util/Map;Ljava/util/List;)Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    new-instance v6, Ljava/util/ArrayList;

    .line 139
    .line 140
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 148
    .line 149
    .line 150
    move-result v8

    .line 151
    if-eqz v8, :cond_5

    .line 152
    .line 153
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    check-cast v8, Le4/a;

    .line 158
    .line 159
    invoke-virtual {v8}, Le4/a;->d()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 168
    .line 169
    .line 170
    move-result-object v7

    .line 171
    invoke-virtual {v7, v6, v2}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    new-instance v6, Ljava/util/ArrayList;

    .line 176
    .line 177
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    :goto_5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 185
    .line 186
    .line 187
    move-result v8

    .line 188
    if-eqz v8, :cond_6

    .line 189
    .line 190
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v8

    .line 194
    check-cast v8, Le4/a;

    .line 195
    .line 196
    invoke-virtual {v8}, Le4/a;->d()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v8

    .line 200
    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    goto :goto_5

    .line 204
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 205
    .line 206
    .line 207
    move-result-object v7

    .line 208
    invoke-virtual {v7, v6, v3}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    invoke-interface {v4, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 213
    .line 214
    .line 215
    invoke-interface {v4, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 216
    .line 217
    .line 218
    const-string v6, "dir_list"

    .line 219
    .line 220
    invoke-interface {v1, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    const-string v3, "file_list"

    .line 224
    .line 225
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    const-string v2, "allfiles"

    .line 229
    .line 230
    invoke-interface {v1, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    const-string v2, "everything"

    .line 234
    .line 235
    invoke-interface {v1, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    goto :goto_6

    .line 239
    :cond_7
    move-object/from16 v0, p0

    .line 240
    .line 241
    :goto_6
    return-object v1
.end method

.method private stripSameCue(Ljava/util/Map;Ljava/util/List;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Le4/a;",
            ">;",
            "Ljava/util/List<",
            "Le4/a;",
            ">;)",
            "Ljava/util/List<",
            "Le4/a;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p2

    .line 8
    :cond_0
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Le4/a;

    .line 23
    .line 24
    invoke-virtual {v0}, Le4/a;->d()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0}, Le4/a;->d()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const-string v3, "."

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-virtual {v1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_1

    .line 48
    .line 49
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    new-instance p2, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-direct {p2, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 60
    .line 61
    .line 62
    return-object p2
.end method


# virtual methods
.method public deleteFiles(Ljava/util/List;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x0

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ljava/lang/String;

    .line 25
    .line 26
    :try_start_0
    invoke-static {}, Ld4/g;->p()Ld4/g;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4, v2}, Ld4/g;->h(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    goto :goto_1

    .line 35
    :catch_0
    move-exception v2

    .line 36
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :goto_1
    sub-int/2addr v1, v3

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    if-nez v1, :cond_2

    .line 42
    .line 43
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->clearAllMemory()V

    .line 44
    .line 45
    .line 46
    :cond_2
    if-nez v1, :cond_3

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    const/4 v0, 0x0

    .line 50
    :goto_2
    return v0
.end method

.method public getDownloadUrl(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, ""

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v1

    .line 10
    :cond_0
    :try_start_0
    invoke-static {}, Ld4/g;->p()Ld4/g;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Ld4/g;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    return-object p1

    .line 19
    :catch_0
    move-exception p1

    .line 20
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-object v1
.end method

.method public getFileId(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->url2FileIdMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    return-object p1
.end method

.method public getServerUrl()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public getStreamPath(Le4/a;)Ljava/lang/String;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, ""

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    invoke-virtual {p1}, Le4/a;->j()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public init(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-static {}, Ld4/g;->p()Ld4/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Ld4/g;->q(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/a;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/a;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lcom/hiby/music/sdk/MediaPlayer;->setGetUriImpl(Lcom/hiby/music/sdk/MediaPlayer$IGetUri;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public isAliyunpanUrl(Ljava/lang/String;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-result-object p1

    return-object p1
.end method

.method public loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 29
    .param p2    # Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;
        .annotation build Lf/Q;
        .end annotation
    .end param

    move-object/from16 v7, p0

    .line 2
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x0

    if-nez v8, :cond_0

    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v9, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 5
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    move-result v10

    if-eqz v10, :cond_1

    .line 6
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mAudioCache:Landroid/util/LruCache;

    invoke-virtual {v1, v8}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    if-eqz v1, :cond_1

    return-object v1

    .line 7
    :cond_1
    const-string v1, "allfiles"

    const-string v2, "file_list"

    const-string v12, "/"

    if-eqz v10, :cond_3

    .line 8
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v0, v8}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    if-nez v0, :cond_2

    .line 9
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v9, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 10
    :cond_2
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    .line 11
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    .line 12
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 13
    const-string v3, "dir_list"

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    move v13, v0

    move-object v14, v1

    goto/16 :goto_0

    .line 14
    :cond_3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v0

    .line 15
    iget-object v3, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v3, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map;

    if-nez v3, :cond_4

    .line 16
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 17
    iget-object v3, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v3, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Ljava/util/Map;

    if-nez v3, :cond_4

    .line 18
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mFileCache:Landroid/util/LruCache;

    const-string v3, ""

    invoke-virtual {v0, v3}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Ljava/util/Map;

    if-nez v3, :cond_4

    .line 19
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v9, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 20
    :cond_4
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    .line 21
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 22
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 23
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    .line 24
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Le4/a;

    if-eqz p2, :cond_6

    .line 25
    invoke-interface/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    move-result v5

    if-eqz v5, :cond_6

    .line 26
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v9, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 27
    :cond_6
    invoke-virtual {v3}, Le4/a;->f()Ljava/lang/String;

    move-result-object v5

    .line 28
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    .line 29
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    invoke-interface {v2, v3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 31
    :cond_7
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-object v14, v1

    move-object v2, v4

    const/4 v13, 0x0

    .line 32
    :goto_0
    invoke-direct {v7, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->generateUriList(Ljava/util/List;)Ljava/util/List;

    move-result-object v15

    .line 33
    new-instance v6, Landroid/util/SparseArray;

    invoke-direct {v6}, Landroid/util/SparseArray;-><init>()V

    .line 34
    new-instance v5, Landroid/util/SparseArray;

    invoke-direct {v5}, Landroid/util/SparseArray;-><init>()V

    .line 35
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v16

    const/4 v0, -0x1

    const/4 v4, 0x0

    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_26

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Le4/a;

    if-eqz p2, :cond_8

    .line 36
    invoke-interface/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    move-result v1

    if-eqz v1, :cond_8

    .line 37
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v9, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    :cond_8
    const/4 v2, 0x1

    add-int/lit8 v1, v0, 0x1

    .line 38
    invoke-interface {v15, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 39
    invoke-virtual {v3}, Le4/a;->d()Ljava/lang/String;

    move-result-object v17

    invoke-static/range {v17 .. v17}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    .line 40
    invoke-virtual {v3}, Le4/a;->d()Ljava/lang/String;

    move-result-object v18

    invoke-static/range {v18 .. v18}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .line 41
    invoke-direct {v7, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->isM3u(Ljava/lang/String;)Z

    move-result v18

    const-string v9, "."

    const-string v2, "[common]"

    if-eqz v18, :cond_12

    .line 42
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual {v3}, Le4/a;->f()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v0, v11}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_a

    .line 43
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move v3, v4

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_9

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v11, v3, 0x1

    .line 44
    invoke-virtual {v5, v3, v9}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v3, v11

    goto :goto_2

    :cond_9
    add-int v2, v13, v1

    .line 45
    new-instance v9, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v9, v4, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v6, v2, v9}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v0, v1

    move v4, v3

    :goto_3
    const/4 v9, 0x0

    goto :goto_1

    .line 46
    :cond_a
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 47
    :try_start_0
    invoke-virtual {v7, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getStreamPath(Le4/a;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_8
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    move/from16 v18, v1

    .line 48
    :try_start_1
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 49
    invoke-direct {v7, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getHttpEncoding(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_7
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    move/from16 v21, v4

    .line 50
    :try_start_2
    new-instance v4, Ljava/net/URL;

    invoke-direct {v4, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    check-cast v0, Ljava/net/HttpURLConnection;

    .line 51
    invoke-virtual {v0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    .line 52
    new-instance v4, Ljava/io/InputStreamReader;

    invoke-direct {v4, v0, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 53
    new-instance v1, Ljava/io/BufferedReader;

    invoke-direct {v1, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_6
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object/from16 v17, v4

    move-object/from16 v22, v15

    move/from16 v15, v21

    .line 54
    :goto_4
    :try_start_3
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_f

    move-object/from16 v23, v1

    .line 55
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    move-object/from16 v24, v5

    :try_start_4
    const-string v5, "#"

    invoke-virtual {v1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_e

    .line 56
    const-string v1, "\\\\"

    invoke-virtual {v4, v1, v12}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 57
    invoke-virtual {v1, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_b

    goto :goto_6

    .line 58
    :cond_b
    invoke-virtual {v1, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-eqz v4, :cond_c

    .line 59
    :try_start_5
    const-string v4, "./"

    .line 60
    invoke-virtual {v1, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v4

    add-int/lit8 v4, v4, 0x2

    .line 61
    invoke-virtual {v1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    .line 62
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3}, Le4/a;->f()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/auraudio/music/smartplayer/utils/Util;->getParentPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_6

    :catchall_0
    move-exception v0

    move-object/from16 v25, v3

    move-object v9, v6

    move/from16 v8, v21

    :goto_5
    const/16 v19, 0x0

    goto/16 :goto_11

    :catch_0
    move-exception v0

    move-object/from16 v25, v3

    move-object v9, v6

    move-object/from16 v27, v8

    move-object/from16 v20, v12

    move v4, v15

    move/from16 v8, v21

    const/4 v2, 0x0

    move/from16 v21, v10

    move-object/from16 v10, v24

    goto/16 :goto_e

    .line 63
    :cond_c
    :try_start_6
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3}, Le4/a;->f()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/auraudio/music/smartplayer/utils/Util;->getParentPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 64
    :goto_6
    invoke-virtual {v1, v12}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    .line 65
    array-length v4, v1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    const/4 v5, 0x1

    sub-int/2addr v4, v5

    if-ltz v4, :cond_d

    :try_start_7
    array-length v4, v1
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    sub-int/2addr v4, v5

    goto :goto_7

    :cond_d
    const/4 v4, 0x0

    :goto_7
    :try_start_8
    aget-object v4, v1, v4

    .line 66
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    move-object/from16 v20, v12

    const/4 v12, 0x0

    :try_start_9
    invoke-virtual {v7, v12}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getStreamPath(Le4/a;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 67
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v25

    sget-object v26, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    move-object/from16 v1, p0

    move-object v12, v2

    move-object/from16 v2, v25

    move-object/from16 v25, v3

    move-object v3, v5

    move-object/from16 v27, v8

    move/from16 v8, v21

    move/from16 v21, v10

    move-object/from16 v10, v24

    move-object/from16 v24, v9

    move-object v9, v6

    move-object/from16 v6, v26

    :try_start_a
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v1

    .line 68
    invoke-interface {v11, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 69
    invoke-virtual {v10, v15, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    add-int/lit8 v15, v15, 0x1

    move-object v6, v9

    move-object v5, v10

    move-object v2, v12

    move-object/from16 v12, v20

    move/from16 v10, v21

    move-object/from16 v1, v23

    move-object/from16 v9, v24

    move-object/from16 v3, v25

    :goto_8
    move/from16 v21, v8

    move-object/from16 v8, v27

    goto/16 :goto_4

    :catchall_1
    move-exception v0

    goto/16 :goto_5

    :catch_1
    move-exception v0

    :goto_9
    move v4, v15

    :goto_a
    const/4 v2, 0x0

    goto/16 :goto_e

    :catch_2
    move-exception v0

    move-object/from16 v25, v3

    move-object v9, v6

    move-object/from16 v27, v8

    :goto_b
    move/from16 v8, v21

    move/from16 v21, v10

    move-object/from16 v10, v24

    goto :goto_9

    :catch_3
    move-exception v0

    move-object/from16 v25, v3

    move-object v9, v6

    move-object/from16 v27, v8

    move-object/from16 v20, v12

    goto :goto_b

    :cond_e
    move-object/from16 v27, v8

    move-object/from16 v20, v12

    move/from16 v8, v21

    move/from16 v21, v10

    move-object/from16 v10, v24

    move-object v5, v10

    move/from16 v10, v21

    move-object/from16 v1, v23

    goto :goto_8

    :catch_4
    move-exception v0

    move-object/from16 v25, v3

    move-object v9, v6

    move-object/from16 v27, v8

    move-object/from16 v20, v12

    move/from16 v8, v21

    move/from16 v21, v10

    move-object v10, v5

    goto :goto_9

    :cond_f
    move-object/from16 v23, v1

    move-object/from16 v25, v3

    move-object v9, v6

    move-object/from16 v27, v8

    move-object/from16 v20, v12

    move/from16 v8, v21

    move/from16 v21, v10

    move-object v10, v5

    .line 70
    :try_start_b
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 71
    invoke-virtual/range {v17 .. v17}, Ljava/io/InputStreamReader;->close()V

    .line 72
    invoke-virtual/range {v23 .. v23}, Ljava/io/BufferedReader;->close()V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_5
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    add-int v1, v13, v18

    .line 73
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v8, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v9, v1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 74
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v25 .. v25}, Le4/a;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v11}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_f

    :catchall_2
    move-exception v0

    const/16 v19, 0x1

    goto/16 :goto_11

    :catch_5
    move-exception v0

    move v4, v15

    const/4 v2, 0x1

    goto :goto_e

    :catch_6
    move-exception v0

    move-object/from16 v25, v3

    move-object v9, v6

    move-object/from16 v27, v8

    move-object/from16 v20, v12

    move-object/from16 v22, v15

    move/from16 v8, v21

    move/from16 v21, v10

    move-object v10, v5

    move v4, v8

    goto :goto_a

    :catchall_3
    move-exception v0

    :goto_c
    move-object/from16 v25, v3

    move v8, v4

    move-object v9, v6

    goto/16 :goto_5

    :catch_7
    move-exception v0

    :goto_d
    move-object/from16 v25, v3

    move-object v9, v6

    move-object/from16 v27, v8

    move/from16 v21, v10

    move-object/from16 v20, v12

    move-object/from16 v22, v15

    move v8, v4

    move-object v10, v5

    goto/16 :goto_a

    :catchall_4
    move-exception v0

    move/from16 v18, v1

    goto :goto_c

    :catch_8
    move-exception v0

    move/from16 v18, v1

    goto :goto_d

    .line 75
    :goto_e
    :try_start_c
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    add-int v1, v13, v18

    .line 76
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v8, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v9, v1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    if-eqz v2, :cond_10

    .line 77
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v25 .. v25}, Le4/a;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v11}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_10
    move v15, v4

    :goto_f
    move-object/from16 v23, v14

    move v4, v15

    :goto_10
    const/4 v12, 0x0

    goto/16 :goto_24

    :catchall_5
    move-exception v0

    move/from16 v19, v2

    :goto_11
    add-int v13, v13, v18

    .line 78
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v1, v8, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v9, v13, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    if-eqz v19, :cond_11

    .line 79
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v25 .. v25}, Le4/a;->f()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, v11}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    :cond_11
    throw v0

    :cond_12
    move/from16 v18, v1

    move-object/from16 v25, v3

    move-object/from16 v27, v8

    move-object/from16 v24, v9

    move/from16 v21, v10

    move-object/from16 v20, v12

    move-object/from16 v22, v15

    move-object v12, v2

    move v8, v4

    move-object v10, v5

    move-object v9, v6

    .line 81
    invoke-direct {v7, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->isIso(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_17

    .line 82
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v25 .. v25}, Le4/a;->f()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_14

    .line 83
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v4, v8

    :goto_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_13

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v3, v4, 0x1

    .line 84
    invoke-virtual {v10, v4, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v4, v3

    goto :goto_12

    :cond_13
    add-int v0, v13, v18

    .line 85
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v8, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v9, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :goto_13
    move-object v6, v9

    move-object v5, v10

    move/from16 v0, v18

    move-object/from16 v12, v20

    move/from16 v10, v21

    move-object/from16 v15, v22

    :goto_14
    move-object/from16 v8, v27

    goto/16 :goto_3

    .line 86
    :cond_14
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v1

    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    .line 87
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    if-nez v0, :cond_15

    add-int v0, v13, v18

    .line 88
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v8, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v9, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v4, v8

    goto :goto_13

    .line 89
    :cond_15
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v4, v8

    :goto_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_16

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/hiby/music/sdk/MediaInfo;

    .line 90
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v5, v25

    invoke-virtual {v7, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getStreamPath(Le4/a;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v2, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 91
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/ExtUtil;->addExtIsoParamToUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v2, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 92
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v6

    invoke-direct {v3, v2, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 93
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 94
    invoke-virtual {v10, v4, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_15

    :cond_16
    move-object/from16 v5, v25

    add-int v0, v13, v18

    .line 95
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v8, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v9, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 96
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual {v5}, Le4/a;->f()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v23, v14

    goto/16 :goto_10

    :cond_17
    move-object/from16 v5, v25

    .line 97
    invoke-direct {v7, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->isCue(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_25

    .line 98
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual {v5}, Le4/a;->f()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_19

    .line 99
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v4, v8

    :goto_16
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_18

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v3, v4, 0x1

    .line 100
    invoke-virtual {v10, v4, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v4, v3

    goto :goto_16

    :cond_18
    add-int v0, v13, v18

    .line 101
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v8, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v9, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto/16 :goto_13

    .line 102
    :cond_19
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 103
    :try_start_d
    invoke-virtual {v7, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getStreamPath(Le4/a;)Ljava/lang/String;

    move-result-object v2

    .line 104
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 105
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getCueSheetFromHttp(Ljava/lang/String;Ljava/util/Map;)Lvd/c;

    move-result-object v3

    if-eqz v3, :cond_24

    .line 106
    invoke-virtual {v3}, Lvd/c;->c()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_24

    .line 107
    invoke-static {v3, v5, v14}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getCueAudioFileFromHttp(Lvd/c;Le4/a;Ljava/util/List;)Le4/a;

    move-result-object v4
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_10
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_f
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    if-nez v4, :cond_1f

    .line 108
    :try_start_e
    const-string v6, "cue\u6587\u672c\u6587\u4ef6\u4e2dFILE \u5b57\u6bb5\u6307\u5b9a\u7684\u97f3\u9891\u6587\u4ef6\u540d\u4e0d\u5b58\u5728 ,\u5f00\u59cb\u901a\u8fc7cue\u6587\u4ef6\u540d(\u4e0d\u5e26.cue\u540e\u7f00)+\u4f17\u97f3\u9891\u683c\u5f0f\u540e\u7f00\u67e5\u627e"

    invoke-static {v6}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 109
    invoke-virtual {v5}, Le4/a;->d()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5}, Le4/a;->d()Ljava/lang/String;

    move-result-object v11

    move-object/from16 v15, v24

    invoke-virtual {v11, v15}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v11

    move-object/from16 v17, v4

    const/4 v4, 0x0

    invoke-virtual {v6, v4, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v6

    .line 110
    sget-object v11, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    array-length v4, v11

    move-object/from16 v25, v5

    const/4 v5, 0x0

    :goto_17
    if-ge v5, v4, :cond_1c

    move/from16 v23, v4

    aget-object v4, v11, v5

    move-object/from16 v24, v11

    .line 111
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    move-object/from16 v26, v6

    .line 112
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v28, v15

    const-string v15, "targetFilePath:"

    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 113
    const-string v6, "cue"

    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1b

    const-string v6, "iso"

    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1b

    const-string v6, "m3u"

    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1b

    const-string v6, "m3u8"

    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1a

    goto :goto_18

    .line 114
    :cond_1a
    invoke-static {}, Ld4/g;->p()Ld4/g;

    move-result-object v4

    invoke-virtual {v4, v11, v14}, Ld4/g;->k(Ljava/lang/String;Ljava/util/List;)Le4/a;

    move-result-object v4

    if-eqz v4, :cond_1b

    goto :goto_19

    :catchall_6
    move-exception v0

    goto/16 :goto_1f

    :catch_9
    move-exception v0

    move v4, v8

    move-object/from16 v23, v14

    goto/16 :goto_20

    :catch_a
    move v4, v8

    move-object/from16 v23, v14

    goto/16 :goto_22

    :cond_1b
    :goto_18
    add-int/lit8 v5, v5, 0x1

    move/from16 v4, v23

    move-object/from16 v11, v24

    move-object/from16 v6, v26

    move-object/from16 v15, v28

    goto :goto_17

    :cond_1c
    move-object/from16 v4, v17

    const/4 v11, 0x0

    :goto_19
    if-nez v11, :cond_1d

    .line 115
    const-string v5, "cue\u6587\u4ef6\u540d(\u4e0d\u5e26.cue\u540e\u7f00)+\u4f17\u97f3\u9891\u683c\u5f0f\u540e\u7f00\u67e5\u627e\u672a\u627e\u5230,\u68c0\u67e5cue\u6587\u4ef6\u540d\u662f\u5426\u4e3axxx.ape.cue\u5f62\u5f0f,\u53bb\u6389.cue\u518d\u68c0\u67e5\u4e00\u6b21"

    invoke-static {v5}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    :cond_1d
    if-eqz v11, :cond_1e

    goto :goto_1a

    .line 116
    :cond_1e
    new-instance v0, Ljava/io/IOException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "AudioFile no found for cue  "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_a
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_9
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    :cond_1f
    move-object/from16 v17, v4

    move-object/from16 v25, v5

    .line 117
    :goto_1a
    :try_start_f
    invoke-virtual {v4}, Le4/a;->j()Ljava/lang/String;

    move-result-object v2

    .line 118
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 119
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v6

    invoke-interface {v6, v5}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object v5

    if-eqz v5, :cond_23

    .line 120
    invoke-virtual {v3}, Lvd/c;->c()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_10
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_f
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    move v11, v8

    move-object/from16 v23, v14

    const/4 v6, 0x1

    const/4 v14, 0x0

    const/4 v15, 0x0

    :goto_1b
    :try_start_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v17
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_d
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_e
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    if-eqz v17, :cond_21

    :try_start_11
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lvd/p;

    move-object/from16 v17, v2

    .line 121
    new-instance v2, Lcom/hiby/music/sdk/MediaInfo;

    invoke-direct {v2}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    .line 122
    invoke-virtual {v15}, Lvd/p;->m()Ljava/lang/String;

    move-result-object v7

    iput-object v7, v2, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 123
    invoke-virtual {v3}, Lvd/c;->n()Ljava/lang/String;

    move-result-object v7

    iput-object v7, v2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 124
    invoke-virtual {v3}, Lvd/c;->l()Ljava/lang/String;

    move-result-object v7

    iput-object v7, v2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 125
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v24, v3

    invoke-virtual {v4}, Le4/a;->j()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v2, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 126
    invoke-static {v15}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getStartLocationOfCueTrack(Lvd/p;)I

    move-result v3

    iput v3, v2, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    const/4 v7, 0x1

    .line 127
    iput v7, v2, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 128
    iput-object v0, v2, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    add-int/lit8 v15, v6, 0x1

    .line 129
    iput v6, v2, Lcom/hiby/music/sdk/MediaInfo;->index:I

    if-eqz v14, :cond_20

    .line 130
    invoke-virtual {v14}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v6

    sub-int/2addr v3, v6

    invoke-virtual {v14, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setDuration(I)V

    goto :goto_1d

    :catchall_7
    move-exception v0

    move-object/from16 v7, p0

    goto/16 :goto_1f

    :catch_b
    move-exception v0

    move-object/from16 v7, p0

    :goto_1c
    move v4, v11

    goto/16 :goto_20

    :catch_c
    move-object/from16 v7, p0

    :catch_d
    move v4, v11

    goto/16 :goto_22

    .line 131
    :cond_20
    :goto_1d
    new-instance v14, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v3

    invoke-direct {v14, v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 132
    invoke-interface {v1, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 133
    invoke-virtual {v10, v11, v14}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v11, v11, 0x1

    move-object/from16 v7, p0

    move v6, v15

    move-object/from16 v2, v17

    move-object/from16 v3, v24

    move-object v15, v14

    goto :goto_1b

    :cond_21
    if-eqz v15, :cond_22

    .line 134
    iget v0, v5, Lcom/hiby/music/sdk/MediaInfo;->length:I

    invoke-virtual {v15}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v2

    sub-int/2addr v0, v2

    invoke-virtual {v15, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setDuration(I)V

    :cond_22
    add-int v0, v13, v18

    .line 135
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v8, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v9, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_11
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_c
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_b
    .catchall {:try_start_11 .. :try_end_11} :catchall_7

    move-object/from16 v7, p0

    .line 136
    :try_start_12
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v25 .. v25}, Le4/a;->f()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_12
    .catch Ljava/io/IOException; {:try_start_12 .. :try_end_12} :catch_d
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_e
    .catchall {:try_start_12 .. :try_end_12} :catchall_6

    goto :goto_23

    :catch_e
    move-exception v0

    goto :goto_1c

    :catch_f
    move-exception v0

    move-object/from16 v23, v14

    :goto_1e
    move v4, v8

    goto :goto_20

    :catch_10
    move-object/from16 v23, v14

    :catch_11
    move v4, v8

    goto :goto_22

    :cond_23
    move-object/from16 v23, v14

    .line 137
    :try_start_13
    new-instance v0, Ljava/io/IOException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "AudioFile can\'t get meta for cue  "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_12
    move-exception v0

    goto :goto_1e

    :cond_24
    move-object/from16 v23, v14

    .line 138
    new-instance v0, Ljava/io/IOException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Parse cue "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " failed."

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_13
    .catch Ljava/io/IOException; {:try_start_13 .. :try_end_13} :catch_11
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_12
    .catchall {:try_start_13 .. :try_end_13} :catchall_6

    .line 139
    :goto_1f
    throw v0

    .line 140
    :goto_20
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    add-int v0, v13, v18

    .line 141
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v8, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    :goto_21
    invoke-virtual {v9, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v11, v4

    goto :goto_23

    :goto_22
    add-int v0, v13, v18

    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v8, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    goto :goto_21

    :goto_23
    move v4, v11

    goto/16 :goto_10

    :cond_25
    move-object/from16 v25, v5

    move-object/from16 v23, v14

    .line 142
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 143
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-virtual/range {v25 .. v25}, Le4/a;->f()Ljava/lang/String;

    move-result-object v5

    sget-object v6, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    move-object/from16 v1, p0

    move-object v3, v0

    const/4 v12, 0x0

    move-object/from16 v4, v17

    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v0

    .line 144
    invoke-interface {v11, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int v1, v13, v18

    .line 145
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v2, v8, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v9, v1, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 146
    invoke-virtual {v10, v8, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v4, v8, 0x1

    :goto_24
    move-object v6, v9

    move-object v5, v10

    move/from16 v0, v18

    move-object/from16 v12, v20

    move/from16 v10, v21

    move-object/from16 v15, v22

    move-object/from16 v14, v23

    goto/16 :goto_14

    :cond_26
    move-object v9, v6

    move-object/from16 v27, v8

    move/from16 v21, v10

    move-object v10, v5

    .line 147
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v9, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    if-eqz v21, :cond_27

    .line 148
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mAudioCache:Landroid/util/LruCache;

    move-object/from16 v2, v27

    invoke-virtual {v1, v2, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_27
    return-object v0
.end method

.method public loadFileList(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanQuery;)Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanQuery;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Le4/a;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v1, "meta_path"

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljava/lang/String;

    .line 17
    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    const-string p1, "tag-n loadFileList failed because path is null;"

    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_0
    invoke-static {}, Ld4/g;->p()Ld4/g;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Ld4/g;->m()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    :try_start_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    const-string p1, "/root"

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception p1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    :goto_0
    invoke-static {}, Ld4/g;->p()Ld4/g;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2, p1}, Ld4/g;->x(Ljava/lang/String;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-direct {p0, v0, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->resolveFileList(Ljava/util/List;ILjava/lang/String;)Ljava/util/Map;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->mFileCache:Landroid/util/LruCache;

    .line 59
    .line 60
    invoke-virtual {v1, p1, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    return-object v0

    .line 64
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    return-object v0
.end method
