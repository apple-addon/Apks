.class public Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$InstanceHolder;,
        Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache;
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
            "Le7/b;",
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

.field private webDavClient:Lc7/m;


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroid/util/LruCache;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mFileCache:Landroid/util/LruCache;

    .line 4
    new-instance v0, Landroid/util/LruCache;

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mAudioCache:Landroid/util/LruCache;

    .line 5
    new-instance v0, Landroid/util/LruCache;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mTrackCache:Landroid/util/LruCache;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;-><init>()V

    return-void
.end method

.method private addAuthParamsForRequestHeaderIfWebDavUrl(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->isWebDavUrl(Ljava/lang/String;Lc7/m;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    .line 11
    .line 12
    invoke-virtual {v0}, Lc7/m;->t()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    const-string v1, " "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v1, 0x1

    .line 29
    aget-object v0, v0, v1

    .line 30
    .line 31
    const-string v1, "?Authorization="

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string p1, "?Authorization=Basic%20"

    .line 48
    .line 49
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-static {v0}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    :cond_1
    return-object p1
.end method

.method public static checkIsLogin(Landroid/content/Context;)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache;->getLastServerTokenConfig()Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->getAccount()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->getPassword()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->getServerUrl()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-nez p0, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 p0, 0x0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 39
    :goto_1
    return p0
.end method

.method private clearAllMemory()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mFileCache:Landroid/util/LruCache;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mAudioCache:Landroid/util/LruCache;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mTrackCache:Landroid/util/LruCache;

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
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Le7/b;",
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
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Le7/b;

    .line 21
    .line 22
    invoke-virtual {v1}, Le7/b;->C()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v2, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v3, "[common]"

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->addAuthParamsForRequestHeaderIfWebDavUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    new-instance v2, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    const-string v3, "url:"

    .line 57
    .line 58
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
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
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    .line 60
    .line 61
    invoke-virtual {v2, p1, p2}, Lc7/m;->d(Ljava/lang/String;Ljava/util/Map;)Ljava/io/InputStream;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    new-instance p1, Ljava/io/BufferedInputStream;

    .line 66
    .line 67
    invoke-direct {p1, v1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 68
    .line 69
    .line 70
    const/16 p2, 0xc8

    .line 71
    .line 72
    invoke-static {p1, p2}, Lvd/b;->f(Ljava/io/InputStream;I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    if-nez p1, :cond_1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    move-object v0, p1

    .line 80
    :goto_1
    if-eqz v1, :cond_2

    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 83
    .line 84
    .line 85
    :cond_2
    return-object v0

    .line 86
    :goto_2
    :try_start_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    .line 88
    .line 89
    if-eqz v1, :cond_3

    .line 90
    .line 91
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 92
    .line 93
    .line 94
    :cond_3
    return-object v0

    .line 95
    :goto_3
    if-eqz v1, :cond_4

    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 98
    .line 99
    .line 100
    :cond_4
    throw p1
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$InstanceHolder;->access$100()Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;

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

.method private static synthetic lambda$init$0(Ljava/io/File;Ljava/io/InputStream;Le7/a;)V
    .locals 4

    .line 1
    const/high16 p2, 0x800000

    .line 2
    .line 3
    new-array v0, p2, [B

    .line 4
    .line 5
    :try_start_0
    new-instance v1, Ljava/io/FileOutputStream;

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    sget-object v3, Ljava/io/File;->separator:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-direct {v1, p0}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    const/4 p0, 0x0

    .line 43
    invoke-virtual {p1, v0, p0, p2}, Ljava/io/InputStream;->read([BII)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const/4 v3, -0x1

    .line 48
    if-eq v3, v2, :cond_0

    .line 49
    .line 50
    invoke-virtual {v1, v0, p0, v2}, Ljava/io/FileOutputStream;->write([BII)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception p0

    .line 55
    goto :goto_1

    .line 56
    :cond_0
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    .line 61
    .line 62
    goto :goto_2

    .line 63
    :goto_1
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    :goto_2
    return-void
.end method

.method public static logout()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache;->getLastServerTokenConfig()Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, ""

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setServerUrl(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setAccount(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setPassword(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache;->saveLastServerTokenConfig(Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private resolveFileList(Ljava/util/List;ILjava/lang/String;)Ljava/util/Map;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Le7/b;",
            ">;I",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Le7/b;",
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
    new-instance v5, Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    if-eqz v0, :cond_4

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    :goto_0
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    if-ge v7, v8, :cond_4

    .line 39
    .line 40
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    check-cast v8, Le7/b;

    .line 45
    .line 46
    invoke-virtual {v8}, Le7/b;->H()Z

    .line 47
    .line 48
    .line 49
    move-result v9

    .line 50
    if-eqz v9, :cond_0

    .line 51
    .line 52
    invoke-interface {v3, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_0
    sget-object v9, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 57
    .line 58
    array-length v10, v9

    .line 59
    const/4 v11, 0x0

    .line 60
    :goto_1
    if-ge v11, v10, :cond_3

    .line 61
    .line 62
    aget-object v12, v9, v11

    .line 63
    .line 64
    invoke-virtual {v8}, Le7/b;->C()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v13

    .line 68
    invoke-static {v13}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v13

    .line 72
    const-string v14, "cue"

    .line 73
    .line 74
    invoke-virtual {v13, v14}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result v14

    .line 78
    if-eqz v14, :cond_1

    .line 79
    .line 80
    invoke-virtual {v8}, Le7/b;->B()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v14

    .line 84
    invoke-virtual {v8}, Le7/b;->B()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v15

    .line 88
    const-string v0, "."

    .line 89
    .line 90
    invoke-virtual {v15, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-virtual {v14, v6, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-interface {v5, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    :cond_1
    invoke-virtual {v13, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_2

    .line 106
    .line 107
    invoke-interface {v2, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_2
    add-int/lit8 v11, v11, 0x1

    .line 112
    .line 113
    move-object/from16 v0, p1

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_3
    :goto_2
    add-int/lit8 v7, v7, 0x1

    .line 117
    .line 118
    move-object/from16 v0, p1

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_4
    move-object/from16 v0, p0

    .line 122
    .line 123
    invoke-direct {v0, v5, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->stripSameCue(Ljava/util/Map;Ljava/util/List;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    new-instance v5, Ljava/util/ArrayList;

    .line 128
    .line 129
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    if-eqz v7, :cond_5

    .line 141
    .line 142
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    check-cast v7, Le7/b;

    .line 147
    .line 148
    invoke-virtual {v7}, Le7/b;->B()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    invoke-interface {v5, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    invoke-virtual {v6, v5, v2}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    new-instance v5, Ljava/util/ArrayList;

    .line 165
    .line 166
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    :goto_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 174
    .line 175
    .line 176
    move-result v7

    .line 177
    if-eqz v7, :cond_6

    .line 178
    .line 179
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    check-cast v7, Le7/b;

    .line 184
    .line 185
    invoke-virtual {v7}, Le7/b;->B()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v7

    .line 189
    invoke-interface {v5, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    invoke-virtual {v6, v5, v3}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    invoke-interface {v4, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 202
    .line 203
    .line 204
    invoke-interface {v4, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 205
    .line 206
    .line 207
    const-string v5, "dir_list"

    .line 208
    .line 209
    invoke-interface {v1, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    const-string v3, "file_list"

    .line 213
    .line 214
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    const-string v2, "everything"

    .line 218
    .line 219
    invoke-interface {v1, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    goto :goto_5

    .line 223
    :cond_7
    move-object/from16 v0, p0

    .line 224
    .line 225
    :goto_5
    return-object v1
.end method

.method private stripSameCue(Ljava/util/Map;Ljava/util/List;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Le7/b;",
            ">;",
            "Ljava/util/List<",
            "Le7/b;",
            ">;)",
            "Ljava/util/List<",
            "Le7/b;",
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
    check-cast v0, Le7/b;

    .line 23
    .line 24
    invoke-virtual {v0}, Le7/b;->B()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0}, Le7/b;->B()Ljava/lang/String;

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
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    .line 27
    .line 28
    invoke-virtual {v4, v2}, Lc7/m;->f(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    goto :goto_1

    .line 33
    :catch_0
    move-exception v2

    .line 34
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :goto_1
    sub-int/2addr v1, v3

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    if-nez v1, :cond_2

    .line 40
    .line 41
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->clearAllMemory()V

    .line 42
    .line 43
    .line 44
    :cond_2
    if-nez v1, :cond_3

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_3
    const/4 v0, 0x0

    .line 48
    :goto_2
    return v0
.end method

.method public getLastServerTokenConfig()Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache;->getLastServerTokenConfig()Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getStreamPath(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .line 1
    const-string v0, "_B_"

    .line 2
    .line 3
    const-string v1, ":"

    .line 4
    .line 5
    const-string v2, "_A_"

    .line 6
    .line 7
    const-string v3, "/"

    .line 8
    .line 9
    const-string v4, "%20"

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    const-string p1, ""

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    const-string v6, "http://"

    .line 21
    .line 22
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v6

    .line 26
    if-nez v6, :cond_2

    .line 27
    .line 28
    const-string v6, "https://"

    .line 29
    .line 30
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    :try_start_0
    new-instance v5, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    .line 43
    .line 44
    invoke-virtual {v6}, Lc7/m;->w()Lc7/n;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    invoke-virtual {v6}, Lc7/n;->e()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v6, " "

    .line 56
    .line 57
    invoke-virtual {p1, v4, v6}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1, v3, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const-string v6, "UTF-8"

    .line 70
    .line 71
    invoke-static {p1, v6}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1, v2, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    const-string v0, "\\+"

    .line 84
    .line 85
    invoke-virtual {p1, v0, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 96
    goto :goto_0

    .line 97
    :catch_0
    move-exception p1

    .line 98
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    const/4 p1, 0x0

    .line 102
    :goto_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->addAuthParamsForRequestHeaderIfWebDavUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    :cond_2
    :goto_1
    return-object p1
.end method

.method public getWebDavClient()Lc7/m;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public init(Lc7/n;Lb7/b;)V
    .locals 1

    .line 1
    new-instance v0, Lc7/m;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lc7/m;-><init>(Lc7/n;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    .line 7
    .line 8
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$1;

    .line 9
    .line 10
    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;Lb7/b;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lc7/m;->setOnActionListener(Lb7/b;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public isWebDavUrl(Ljava/lang/String;Lc7/m;)Z
    .locals 0

    .line 1
    invoke-virtual {p2, p1}, Lc7/m;->y(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-result-object p1

    return-object p1
.end method

.method public loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 30
    .param p2    # Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;
        .annotation build Lf/Q;
        .end annotation
    .end param

    move-object/from16 v7, p0

    .line 2
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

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
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mAudioCache:Landroid/util/LruCache;

    invoke-virtual {v1, v8}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    if-eqz v1, :cond_1

    return-object v1

    .line 7
    :cond_1
    const-string v1, "file_list"

    const-string v12, "/"

    if-eqz v10, :cond_3

    .line 8
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mFileCache:Landroid/util/LruCache;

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
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 12
    const-string v2, "dir_list"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    move v13, v0

    goto/16 :goto_0

    .line 13
    :cond_3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v0

    .line 14
    iget-object v2, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v2, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map;

    if-nez v2, :cond_4

    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 16
    iget-object v2, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v2, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Ljava/util/Map;

    if-nez v2, :cond_4

    .line 17
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mFileCache:Landroid/util/LruCache;

    const-string v2, ""

    invoke-virtual {v0, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Ljava/util/Map;

    if-nez v2, :cond_4

    .line 18
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v9, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 19
    :cond_4
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    .line 20
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 21
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 22
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Le7/b;

    if-eqz p2, :cond_6

    .line 23
    invoke-interface/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    move-result v4

    if-eqz v4, :cond_6

    .line 24
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v9, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 25
    :cond_6
    invoke-virtual {v3}, Le7/b;->C()Ljava/lang/String;

    move-result-object v4

    .line 26
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    .line 27
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    invoke-interface {v1, v3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 29
    :cond_7
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-object v1, v2

    const/4 v13, 0x0

    .line 30
    :goto_0
    invoke-direct {v7, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->generateUriList(Ljava/util/List;)Ljava/util/List;

    move-result-object v14

    .line 31
    new-instance v15, Landroid/util/SparseArray;

    invoke-direct {v15}, Landroid/util/SparseArray;-><init>()V

    .line 32
    new-instance v6, Landroid/util/SparseArray;

    invoke-direct {v6}, Landroid/util/SparseArray;-><init>()V

    .line 33
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v16

    const/4 v0, -0x1

    const/4 v5, 0x0

    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_28

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v17, v1

    check-cast v17, Le7/b;

    if-eqz p2, :cond_8

    .line 34
    invoke-interface/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    move-result v1

    if-eqz v1, :cond_8

    .line 35
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v9, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    :cond_8
    const/4 v4, 0x1

    add-int/lit8 v3, v0, 0x1

    .line 36
    invoke-interface {v14, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 37
    invoke-virtual/range {v17 .. v17}, Le7/b;->B()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    .line 38
    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 39
    invoke-direct {v7, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->isM3u(Ljava/lang/String;)Z

    move-result v2

    const-string v9, "."

    const-string v11, "Authorization"

    const-string v4, "[common]"

    if-eqz v2, :cond_12

    .line 40
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_a

    .line 41
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move v2, v5

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v9, v2, 0x1

    .line 42
    invoke-virtual {v6, v2, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v2, v9

    goto :goto_2

    :cond_9
    add-int v1, v13, v3

    .line 43
    new-instance v4, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v4, v5, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v15, v1, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v5, v2

    move v0, v3

    :goto_3
    const/4 v9, 0x0

    goto :goto_1

    .line 44
    :cond_a
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 45
    :try_start_0
    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v7, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->addAuthParamsForRequestHeaderIfWebDavUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 46
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_6
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    move-object/from16 v18, v2

    .line 47
    :try_start_1
    iget-object v2, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    invoke-virtual {v2}, Lc7/m;->t()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v11, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    invoke-direct {v7, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getHttpEncoding(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1

    .line 49
    new-instance v2, Ljava/net/URL;

    invoke-direct {v2, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    check-cast v0, Ljava/net/HttpURLConnection;

    .line 50
    iget-object v2, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    invoke-virtual {v2}, Lc7/m;->t()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v11, v2}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    invoke-virtual {v0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    .line 52
    new-instance v11, Ljava/io/InputStreamReader;

    invoke-direct {v11, v0, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 53
    new-instance v2, Ljava/io/BufferedReader;

    invoke-direct {v2, v11}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_5
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    move/from16 v20, v5

    .line 54
    :goto_4
    :try_start_2
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_f

    move-object/from16 v21, v2

    .line 55
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    move/from16 v22, v3

    :try_start_3
    const-string v3, "#"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_e

    .line 56
    const-string v2, "\\\\"

    invoke-virtual {v1, v2, v12}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 57
    invoke-virtual {v1, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_b

    goto :goto_7

    .line 58
    :cond_b
    invoke-virtual {v1, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz v2, :cond_c

    .line 59
    :try_start_4
    const-string v2, "./"

    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v2

    add-int/lit8 v2, v2, 0x2

    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    .line 62
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/Util;->getParentPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_7

    :catchall_0
    move-exception v0

    :goto_5
    move v9, v5

    move-object/from16 v12, v18

    :goto_6
    const/4 v11, 0x0

    goto/16 :goto_10

    :catch_0
    move-exception v0

    move v9, v5

    move-object/from16 v21, v8

    move/from16 v26, v10

    move-object/from16 v24, v14

    move/from16 v5, v20

    const/4 v4, 0x0

    move-object v14, v6

    move-object/from16 v20, v12

    move-object/from16 v12, v18

    goto/16 :goto_d

    .line 63
    :cond_c
    :try_start_5
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/Util;->getParentPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 64
    :goto_7
    invoke-virtual {v1, v12}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    .line 65
    array-length v3, v2
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    const/16 v19, 0x1

    add-int/lit8 v3, v3, -0x1

    if-ltz v3, :cond_d

    :try_start_6
    array-length v3, v2
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    add-int/lit8 v3, v3, -0x1

    goto :goto_8

    :cond_d
    const/4 v3, 0x0

    :goto_8
    :try_start_7
    aget-object v23, v2, v3

    .line 66
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v24

    .line 67
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    sget-object v25, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    move/from16 v3, v20

    move-object/from16 v1, p0

    move-object/from16 v20, v12

    move-object/from16 v12, v18

    move-object/from16 v18, v21

    move-object/from16 v21, v8

    move v8, v3

    move-object/from16 v3, v24

    move/from16 v26, v10

    move-object v10, v4

    move-object/from16 v4, v23

    move-object/from16 v23, v9

    move v9, v5

    move-object/from16 v5, v24

    move-object/from16 v24, v14

    move-object v14, v6

    move-object/from16 v6, v25

    :try_start_8
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v1

    .line 68
    invoke-interface {v12, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 69
    invoke-virtual {v14, v8, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    add-int/lit8 v1, v8, 0x1

    move v5, v9

    move-object v4, v10

    move-object v6, v14

    move-object/from16 v2, v18

    move-object/from16 v8, v21

    move/from16 v3, v22

    move-object/from16 v9, v23

    move-object/from16 v14, v24

    move/from16 v10, v26

    move-object/from16 v18, v12

    move-object/from16 v12, v20

    move/from16 v20, v1

    goto/16 :goto_4

    :catchall_1
    move-exception v0

    goto/16 :goto_6

    :catch_1
    move-exception v0

    :goto_9
    move v5, v8

    :goto_a
    const/4 v4, 0x0

    goto/16 :goto_d

    :catch_2
    move-exception v0

    :goto_b
    move v9, v5

    move-object/from16 v21, v8

    move/from16 v26, v10

    move-object/from16 v24, v14

    move/from16 v8, v20

    move-object v14, v6

    move-object/from16 v20, v12

    move-object/from16 v12, v18

    goto :goto_9

    :cond_e
    move/from16 v26, v10

    move-object/from16 v29, v21

    move-object/from16 v21, v8

    move/from16 v8, v20

    move-object/from16 v20, v12

    move-object/from16 v12, v18

    move-object/from16 v18, v29

    move-object/from16 v2, v18

    move/from16 v3, v22

    move-object/from16 v18, v12

    move-object/from16 v12, v20

    move/from16 v20, v8

    move-object/from16 v8, v21

    goto/16 :goto_4

    :catchall_2
    move-exception v0

    move/from16 v22, v3

    goto/16 :goto_5

    :catch_3
    move-exception v0

    move/from16 v22, v3

    goto :goto_b

    :cond_f
    move/from16 v22, v3

    move v9, v5

    move-object/from16 v21, v8

    move/from16 v26, v10

    move-object/from16 v24, v14

    move/from16 v8, v20

    move-object v14, v6

    move-object/from16 v20, v12

    move-object/from16 v12, v18

    move-object/from16 v18, v2

    .line 70
    :try_start_9
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 71
    invoke-virtual {v11}, Ljava/io/InputStreamReader;->close()V

    .line 72
    invoke-virtual/range {v18 .. v18}, Ljava/io/BufferedReader;->close()V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_4
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    add-int v3, v13, v22

    .line 73
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v9, v12}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v15, v3, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 74
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v12}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move v1, v8

    goto :goto_e

    :catchall_3
    move-exception v0

    const/4 v11, 0x1

    goto :goto_10

    :catch_4
    move-exception v0

    move v5, v8

    const/4 v4, 0x1

    goto :goto_d

    :catch_5
    move-exception v0

    move/from16 v22, v3

    move v9, v5

    move-object/from16 v21, v8

    move/from16 v26, v10

    move-object/from16 v20, v12

    move-object/from16 v24, v14

    move-object/from16 v12, v18

    :goto_c
    move-object v14, v6

    goto :goto_a

    :catchall_4
    move-exception v0

    move-object v12, v2

    move/from16 v22, v3

    move v9, v5

    goto/16 :goto_6

    :catch_6
    move-exception v0

    move/from16 v22, v3

    move v9, v5

    move-object/from16 v21, v8

    move/from16 v26, v10

    move-object/from16 v20, v12

    move-object/from16 v24, v14

    move-object v12, v2

    goto :goto_c

    .line 75
    :goto_d
    :try_start_a
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    add-int v3, v13, v22

    .line 76
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v9, v12}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v15, v3, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    if-eqz v4, :cond_10

    .line 77
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v12}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_10
    move v1, v5

    :goto_e
    move v5, v1

    :goto_f
    move-object v10, v15

    goto/16 :goto_24

    :catchall_5
    move-exception v0

    move v11, v4

    :goto_10
    add-int v13, v13, v22

    .line 78
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v1, v9, v12}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v15, v13, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    if-eqz v11, :cond_11

    .line 79
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, v12}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    :cond_11
    throw v0

    :cond_12
    move/from16 v22, v3

    move-object/from16 v21, v8

    move-object/from16 v23, v9

    move/from16 v26, v10

    move-object/from16 v20, v12

    move-object/from16 v24, v14

    move-object v10, v4

    move v9, v5

    move-object v14, v6

    .line 81
    invoke-direct {v7, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->isIso(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_17

    .line 82
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_14

    .line 83
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v5, v9

    :goto_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_13

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v3, v5, 0x1

    .line 84
    invoke-virtual {v14, v5, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v5, v3

    goto :goto_11

    :cond_13
    add-int v3, v13, v22

    .line 85
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v9, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v15, v3, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :goto_12
    move-object v6, v14

    move-object/from16 v12, v20

    move-object/from16 v8, v21

    move/from16 v0, v22

    move-object/from16 v14, v24

    move/from16 v10, v26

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

    add-int v3, v13, v22

    .line 88
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v9, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v15, v3, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v5, v9

    goto :goto_12

    .line 89
    :cond_15
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v5, v9

    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_16

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/hiby/music/sdk/MediaInfo;

    .line 90
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v7, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v7, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->addAuthParamsForRequestHeaderIfWebDavUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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

    move-result-object v4

    invoke-direct {v3, v2, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 93
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 94
    invoke-virtual {v14, v5, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_13

    :cond_16
    add-int v3, v13, v22

    .line 95
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v9, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v15, v3, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 96
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_f

    .line 97
    :cond_17
    invoke-direct {v7, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->isCue(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_27

    .line 98
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_19

    .line 99
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v5, v9

    :goto_14
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_18

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v3, v5, 0x1

    .line 100
    invoke-virtual {v14, v5, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v5, v3

    goto :goto_14

    :cond_18
    add-int v3, v13, v22

    .line 101
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v9, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v15, v3, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto/16 :goto_12

    .line 102
    :cond_19
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 103
    :try_start_b
    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v7, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 104
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 105
    iget-object v4, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    invoke-virtual {v4}, Lc7/m;->t()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v11, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getCueSheetFromHttp(Ljava/lang/String;Ljava/util/Map;)Lvd/c;

    move-result-object v3

    if-eqz v3, :cond_26

    .line 107
    invoke-virtual {v3}, Lvd/c;->c()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v4
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_12
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    if-nez v4, :cond_26

    move-object/from16 v8, v24

    .line 108
    :try_start_c
    invoke-static {v3, v2, v8}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getCueAudioFileFromHttp(Lvd/c;Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;

    move-result-object v4
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_11
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 109
    const-string v5, "AudioFile no found for cue  "

    if-eqz v4, :cond_25

    .line 110
    :try_start_d
    iget-object v6, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    invoke-virtual {v6, v4}, Lc7/m;->exists(Ljava/lang/String;)Z

    move-result v6
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_11
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    if-nez v6, :cond_20

    .line 111
    :try_start_e
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "\u4e0ecue\u6587\u4ef6\u540c\u540d\u7684\u97f3\u9891\u6587\u4ef6\u4e0d\u5b58\u5728, cueAudioFile:"

    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v11, " ,\u5f00\u59cb\u901a\u8fc7cue\u6587\u4ef6\u540d(\u4e0d\u5e26.cue\u540e\u7f00)+\u4f17\u97f3\u9891\u683c\u5f0f\u540e\u7f00\u67e5\u627e"

    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    move-object/from16 v6, v23

    .line 112
    invoke-virtual {v4, v6}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v11

    const/4 v12, 0x0

    invoke-virtual {v4, v12, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v11

    .line 113
    sget-object v12, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_a
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    move-object/from16 v24, v8

    :try_start_f
    array-length v8, v12
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_9
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    move-object/from16 v23, v15

    const/4 v15, 0x0

    :goto_15
    if-ge v15, v8, :cond_1d

    move/from16 v18, v8

    :try_start_10
    aget-object v8, v12, v15

    move-object/from16 v25, v12

    .line 114
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    move-object/from16 v27, v6

    .line 115
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_8
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    move/from16 v28, v9

    :try_start_11
    const-string v9, "targetFilePath:"

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 116
    const-string v6, "cue"

    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1c

    const-string v6, "iso"

    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1c

    const-string v6, "m3u"

    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1c

    const-string v6, "m3u8"

    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1a

    goto :goto_18

    .line 117
    :cond_1a
    invoke-virtual {v4, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1b

    goto :goto_18

    .line 118
    :cond_1b
    iget-object v6, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    invoke-virtual {v6, v12}, Lc7/m;->exists(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_1c

    move-object v4, v12

    goto :goto_19

    :catchall_6
    move-exception v0

    goto/16 :goto_21

    :catch_7
    :goto_16
    move-object/from16 v10, v23

    :goto_17
    move/from16 v5, v28

    move v9, v5

    goto/16 :goto_22

    :cond_1c
    :goto_18
    add-int/lit8 v15, v15, 0x1

    move/from16 v8, v18

    move-object/from16 v12, v25

    move-object/from16 v6, v27

    move/from16 v9, v28

    goto :goto_15

    :catch_8
    move/from16 v28, v9

    goto :goto_16

    :cond_1d
    move/from16 v28, v9

    const/4 v12, 0x0

    :goto_19
    if-nez v12, :cond_1e

    .line 119
    const-string v6, "cue\u6587\u4ef6\u540d(\u4e0d\u5e26.cue\u540e\u7f00)+\u4f17\u97f3\u9891\u683c\u5f0f\u540e\u7f00\u67e5\u627e\u672a\u627e\u5230,\u68c0\u67e5cue\u6587\u4ef6\u540d\u662f\u5426\u4e3axxx.ape.cue\u5f62\u5f0f,\u53bb\u6389.cue\u518d\u68c0\u67e5\u4e00\u6b21"

    invoke-static {v6}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 120
    iget-object v6, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    invoke-virtual {v6, v11}, Lc7/m;->exists(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_1e

    move-object v4, v11

    goto :goto_1a

    :cond_1e
    move-object v11, v12

    :goto_1a
    if-eqz v11, :cond_1f

    goto :goto_1c

    .line 121
    :cond_1f
    new-instance v0, Ljava/io/IOException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_11
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_7
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    :catch_9
    :goto_1b
    move/from16 v28, v9

    move-object v10, v15

    goto :goto_17

    :catch_a
    move-object/from16 v24, v8

    goto :goto_1b

    :cond_20
    move-object/from16 v24, v8

    move/from16 v28, v9

    move-object/from16 v23, v15

    .line 122
    :goto_1c
    :try_start_12
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "cueAudioFile:"

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 123
    invoke-virtual {v7, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 124
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-direct {v7, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->addAuthParamsForRequestHeaderIfWebDavUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 125
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v5

    invoke-interface {v5, v2}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object v2

    if-eqz v2, :cond_24

    .line 126
    invoke-virtual {v3}, Lvd/c;->c()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5
    :try_end_12
    .catch Ljava/io/IOException; {:try_start_12 .. :try_end_12} :catch_f
    .catchall {:try_start_12 .. :try_end_12} :catchall_6

    move/from16 v8, v28

    const/4 v6, 0x1

    const/4 v9, 0x0

    const/4 v11, 0x0

    :goto_1d
    :try_start_13
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v12
    :try_end_13
    .catch Ljava/io/IOException; {:try_start_13 .. :try_end_13} :catch_e
    .catchall {:try_start_13 .. :try_end_13} :catchall_6

    if-eqz v12, :cond_22

    :try_start_14
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lvd/p;

    .line 127
    new-instance v12, Lcom/hiby/music/sdk/MediaInfo;

    invoke-direct {v12}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    .line 128
    invoke-virtual {v9}, Lvd/p;->m()Ljava/lang/String;

    move-result-object v15

    iput-object v15, v12, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 129
    invoke-virtual {v3}, Lvd/c;->n()Ljava/lang/String;

    move-result-object v15

    iput-object v15, v12, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 130
    invoke-virtual {v3}, Lvd/c;->l()Ljava/lang/String;

    move-result-object v15

    iput-object v15, v12, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 131
    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v18, v3

    invoke-direct {v7, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->addAuthParamsForRequestHeaderIfWebDavUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v12, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 132
    invoke-static {v9}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getStartLocationOfCueTrack(Lvd/p;)I

    move-result v3

    iput v3, v12, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    const/4 v9, 0x1

    .line 133
    iput v9, v12, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 134
    iput-object v0, v12, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    add-int/lit8 v15, v6, 0x1

    .line 135
    iput v6, v12, Lcom/hiby/music/sdk/MediaInfo;->index:I

    if-eqz v11, :cond_21

    .line 136
    invoke-virtual {v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v6

    sub-int/2addr v3, v6

    invoke-virtual {v11, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setDuration(I)V

    goto :goto_1e

    :catch_b
    move v5, v8

    move-object/from16 v10, v23

    move/from16 v9, v28

    goto/16 :goto_22

    .line 137
    :cond_21
    :goto_1e
    new-instance v11, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v3

    invoke-direct {v11, v12, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 138
    invoke-interface {v1, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 139
    invoke-virtual {v14, v8, v11}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v8, v8, 0x1

    move-object v9, v11

    move v6, v15

    move-object/from16 v3, v18

    goto :goto_1d

    :cond_22
    if-eqz v9, :cond_23

    .line 140
    iget v0, v2, Lcom/hiby/music/sdk/MediaInfo;->length:I

    invoke-virtual {v9}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v2

    sub-int/2addr v0, v2

    invoke-virtual {v9, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setDuration(I)V
    :try_end_14
    .catch Ljava/io/IOException; {:try_start_14 .. :try_end_14} :catch_b
    .catchall {:try_start_14 .. :try_end_14} :catchall_6

    :cond_23
    add-int v3, v13, v22

    .line 141
    :try_start_15
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;
    :try_end_15
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_15} :catch_e
    .catchall {:try_start_15 .. :try_end_15} :catchall_6

    move/from16 v9, v28

    :try_start_16
    invoke-direct {v0, v9, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V
    :try_end_16
    .catch Ljava/io/IOException; {:try_start_16 .. :try_end_16} :catch_d
    .catchall {:try_start_16 .. :try_end_16} :catchall_6

    move-object/from16 v10, v23

    :try_start_17
    invoke-virtual {v10, v3, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 142
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_17
    .catch Ljava/io/IOException; {:try_start_17 .. :try_end_17} :catch_c
    .catchall {:try_start_17 .. :try_end_17} :catchall_6

    goto/16 :goto_23

    :catch_c
    :goto_1f
    move v5, v8

    goto :goto_22

    :catch_d
    move-object/from16 v10, v23

    goto :goto_1f

    :catch_e
    move-object/from16 v10, v23

    move/from16 v9, v28

    goto :goto_1f

    :catch_f
    move-object/from16 v10, v23

    move/from16 v9, v28

    :catch_10
    :goto_20
    move v5, v9

    goto :goto_22

    :cond_24
    move-object/from16 v10, v23

    move/from16 v9, v28

    .line 143
    :try_start_18
    new-instance v0, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "AudioFile can\'t get meta for cue  "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_11
    move-object/from16 v24, v8

    :catch_12
    move-object v10, v15

    goto :goto_20

    :cond_25
    move-object/from16 v24, v8

    move-object v10, v15

    .line 144
    new-instance v0, Ljava/io/IOException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_26
    move-object v10, v15

    .line 145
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
    :try_end_18
    .catch Ljava/io/IOException; {:try_start_18 .. :try_end_18} :catch_10
    .catchall {:try_start_18 .. :try_end_18} :catchall_6

    .line 146
    :goto_21
    throw v0

    :goto_22
    add-int v3, v13, v22

    .line 147
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v9, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v10, v3, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v8, v5

    :goto_23
    move v5, v8

    goto :goto_24

    :cond_27
    move-object v10, v15

    .line 148
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 149
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    invoke-virtual/range {v17 .. v17}, Le7/b;->C()Ljava/lang/String;

    move-result-object v5

    sget-object v6, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    move-object/from16 v1, p0

    move-object v3, v0

    move-object/from16 v4, v18

    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v0

    .line 150
    invoke-interface {v8, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int v3, v13, v22

    .line 151
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v1, v9, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v10, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 152
    invoke-virtual {v14, v9, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v5, v9, 0x1

    :goto_24
    move-object v15, v10

    goto/16 :goto_12

    :cond_28
    move-object v14, v6

    move-object/from16 v21, v8

    move/from16 v26, v10

    move-object v10, v15

    .line 153
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v10, v14}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    if-eqz v26, :cond_29

    .line 154
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mAudioCache:Landroid/util/LruCache;

    move-object/from16 v2, v21

    invoke-virtual {v1, v2, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_29
    return-object v0
.end method

.method public loadFileList(Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavQuery;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavQuery;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Le7/b;",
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
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->webDavClient:Lc7/m;

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Lc7/m;->b(Ljava/lang/String;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const/4 v2, 0x0

    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    invoke-interface {v0, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-direct {p0, v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->resolveFileList(Ljava/util/List;ILjava/lang/String;)Ljava/util/Map;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->mFileCache:Landroid/util/LruCache;

    .line 47
    .line 48
    const-string v2, " "

    .line 49
    .line 50
    const-string v3, "%20"

    .line 51
    .line 52
    invoke-virtual {p1, v2, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {v1, p1, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    return-object v0
.end method

.method public saveLastServerTokenConfig(Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache;->saveLastServerTokenConfig(Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
