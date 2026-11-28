.class public Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$InstanceHolder;,
        Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;
    }
.end annotation


# instance fields
.field private cachedListFilesResponseMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LV6/a;",
            ">;"
        }
    .end annotation
.end field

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
            "LV6/a$a;",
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

.field private oneDrive2Client:LX6/a;


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroid/util/LruCache;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mFileCache:Landroid/util/LruCache;

    .line 4
    new-instance v0, Landroid/util/LruCache;

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mAudioCache:Landroid/util/LruCache;

    .line 5
    new-instance v0, Landroid/util/LruCache;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mTrackCache:Landroid/util/LruCache;

    .line 6
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->cachedListFilesResponseMap:Ljava/util/Map;

    .line 7
    new-instance v0, LX6/a;

    invoke-direct {v0}, LX6/a;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->oneDrive2Client:LX6/a;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;-><init>()V

    return-void
.end method

.method public static synthetic a(LX6/a$d;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->lambda$init$0(LX6/a$d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static checkIsLogin(Landroid/content/Context;)Z
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->getLastTokenConfig()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;->getAccessToken()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    xor-int/lit8 p0, p0, 0x1

    .line 14
    .line 15
    return p0
.end method

.method private clearAllMemory()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mFileCache:Landroid/util/LruCache;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mAudioCache:Landroid/util/LruCache;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mTrackCache:Landroid/util/LruCache;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->cachedListFilesResponseMap:Ljava/util/Map;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private findFile(Ljava/util/List;Ljava/lang/String;)LV6/a$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LV6/a$a;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "LV6/a$a;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LV6/a$a;

    .line 16
    .line 17
    invoke-virtual {v0}, LV6/a$a;->l()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    return-object p1
.end method

.method private generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;
    .locals 15

    .line 1
    new-instance v14, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "[onedrive]"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    move-object/from16 v1, p4

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v10

    .line 22
    const/4 v12, 0x0

    .line 23
    const/4 v13, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v8, 0x1

    .line 29
    const/4 v11, 0x0

    .line 30
    move-object v0, v14

    .line 31
    move-object/from16 v1, p1

    .line 32
    .line 33
    move-object/from16 v2, p2

    .line 34
    .line 35
    move-object/from16 v6, p3

    .line 36
    .line 37
    move-object/from16 v9, p5

    .line 38
    .line 39
    invoke-direct/range {v0 .. v13}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;IILjava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-object v14
.end method

.method private generateUriList(Ljava/util/List;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LV6/a$a;",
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
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LV6/a$a;

    .line 21
    .line 22
    invoke-virtual {v1}, LV6/a$a;->r()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    new-instance v3, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v4, "[common]"

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v1}, LV6/a$a;->l()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const-string v3, ".iso"

    .line 56
    .line 57
    invoke-virtual {v1, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_0

    .line 62
    .line 63
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/ExtUtil;->addExtIsoParamToUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    :cond_0
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    return-object v0
.end method

.method private getHttpEncoding(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;
    .locals 3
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
    :try_start_0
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
    if-eqz p2, :cond_0

    .line 17
    .line 18
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Ljava/util/Map$Entry;

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Ljava/lang/String;

    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p1, v2, v1}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    goto :goto_2

    .line 56
    :catch_0
    move-exception p1

    .line 57
    goto :goto_3

    .line 58
    :cond_0
    new-instance p1, Ljava/io/BufferedInputStream;

    .line 59
    .line 60
    const/4 p2, 0x0

    .line 61
    invoke-direct {p1, p2}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 62
    .line 63
    .line 64
    const/16 p2, 0xc8

    .line 65
    .line 66
    invoke-static {p1, p2}, Lvd/b;->f(Ljava/io/InputStream;I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    if-nez p1, :cond_1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move-object v0, p1

    .line 74
    :goto_1
    return-object v0

    .line 75
    :goto_2
    throw p1

    .line 76
    :goto_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$InstanceHolder;->access$100()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;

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

.method private static synthetic lambda$init$0(LX6/a$d;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, LX6/a$d;->a()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public static logout()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->getLastTokenConfig()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, ""

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;->setAccessToken(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->saveLastServerTokenConfig(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->clearAllMemory()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private resolveFileList(Ljava/util/List;ILjava/lang/String;)Ljava/util/Map;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LV6/a$a;",
            ">;I",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "LV6/a$a;",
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
    if-nez p2, :cond_4

    .line 7
    .line 8
    new-instance p2, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    if-eqz p1, :cond_3

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-ge v4, v5, :cond_3

    .line 32
    .line 33
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    check-cast v5, LV6/a$a;

    .line 38
    .line 39
    new-instance v6, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v6, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5}, LV6/a$a;->l()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    invoke-virtual {v5, v6}, LV6/a$a;->z(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v5}, LV6/a$a;->g()LV6/a$a$d;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    if-eqz v6, :cond_0

    .line 66
    .line 67
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_0
    sget-object v6, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 72
    .line 73
    array-length v7, v6

    .line 74
    const/4 v8, 0x0

    .line 75
    :goto_1
    if-ge v8, v7, :cond_2

    .line 76
    .line 77
    aget-object v9, v6, v8

    .line 78
    .line 79
    invoke-virtual {v5}, LV6/a$a;->l()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v10

    .line 83
    invoke-static {v10}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v10

    .line 87
    invoke-virtual {v10, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result v9

    .line 91
    if-eqz v9, :cond_1

    .line 92
    .line 93
    invoke-interface {p2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_1
    add-int/lit8 v8, v8, 0x1

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_3
    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 104
    .line 105
    .line 106
    invoke-interface {v2, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 107
    .line 108
    .line 109
    const-string p1, "dir_list"

    .line 110
    .line 111
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    const-string p1, "file_list"

    .line 115
    .line 116
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    const-string p1, "everything"

    .line 120
    .line 121
    invoke-interface {v0, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    :cond_4
    return-object v0
.end method


# virtual methods
.method public deleteFiles(Ljava/util/List;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/String;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->oneDrive2Client:LX6/a;

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v3, "Bearer "

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->getLastTokenConfig()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v1, v2, v0}, LX6/a;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 p1, 0x1

    .line 49
    return p1
.end method

.method public getLastTokenConfig()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->getLastTokenConfig()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getListFilesResponse(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Query;)LV6/a;
    .locals 1
    .annotation build Lf/Q;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Query;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "meta_path"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/String;

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return-object p1

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->cachedListFilesResponseMap:Ljava/util/Map;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, LV6/a;

    .line 24
    .line 25
    return-object p1
.end method

.method public getStreamPath(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "http://"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_2

    .line 17
    .line 18
    const-string v2, "https://"

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-object v0

    .line 28
    :cond_2
    :goto_0
    return-object p1
.end method

.method public init(LX6/a$d;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->oneDrive2Client:LX6/a;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/a;-><init>(LX6/a$d;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LX6/a;->setOnAuthInvalidListener(LX6/a$d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Query;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Query;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-result-object p1

    return-object p1
.end method

.method public loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Query;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 30

    move-object/from16 v7, p0

    .line 2
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Query;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v1

    const/4 v8, 0x0

    if-nez v1, :cond_0

    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v8, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 5
    :cond_0
    const-string v2, "meta_path_full"

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Ljava/lang/String;

    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    move-result v10

    if-eqz v10, :cond_1

    .line 7
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mAudioCache:Landroid/util/LruCache;

    invoke-virtual {v0, v9}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    if-eqz v0, :cond_1

    return-object v0

    .line 8
    :cond_1
    const-string v0, "file_list"

    const-string v11, "/"

    if-eqz v10, :cond_3

    .line 9
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v1, v9}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    if-nez v1, :cond_2

    .line 10
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mFileCache:Landroid/util/LruCache;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    if-nez v1, :cond_2

    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v8, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 12
    :cond_2
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    .line 13
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 14
    const-string v2, "dir_list"

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    move-object v13, v0

    move v14, v1

    goto/16 :goto_0

    .line 15
    :cond_3
    new-instance v2, Ljava/io/File;

    invoke-direct {v2, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/io/File;->getParent()Ljava/lang/String;

    move-result-object v2

    .line 16
    iget-object v3, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v3, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map;

    if-nez v3, :cond_4

    .line 17
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 18
    iget-object v3, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v3, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljava/util/Map;

    if-nez v3, :cond_4

    .line 19
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v8, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 20
    :cond_4
    invoke-interface {v3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    .line 21
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 22
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 23
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LV6/a$a;

    if-eqz p2, :cond_6

    .line 24
    invoke-interface/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    move-result v6

    if-eqz v6, :cond_6

    .line 25
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v8, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 26
    :cond_6
    invoke-virtual {v5}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v6

    .line 27
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    .line 28
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 29
    invoke-interface {v2, v5}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 30
    :cond_7
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-object v13, v0

    move-object v0, v3

    const/4 v14, 0x0

    .line 31
    :goto_0
    invoke-direct {v7, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->generateUriList(Ljava/util/List;)Ljava/util/List;

    move-result-object v15

    .line 32
    new-instance v6, Landroid/util/SparseArray;

    invoke-direct {v6}, Landroid/util/SparseArray;-><init>()V

    .line 33
    new-instance v5, Landroid/util/SparseArray;

    invoke-direct {v5}, Landroid/util/SparseArray;-><init>()V

    .line 34
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v16

    const/4 v0, -0x1

    const/4 v4, 0x0

    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_26

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v17, v1

    check-cast v17, LV6/a$a;

    if-eqz p2, :cond_8

    .line 35
    invoke-interface/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    move-result v1

    if-eqz v1, :cond_8

    .line 36
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v8, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    :cond_8
    const/4 v3, 0x1

    add-int/lit8 v2, v0, 0x1

    .line 37
    invoke-interface {v15, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 38
    invoke-virtual/range {v17 .. v17}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v18

    .line 39
    invoke-virtual/range {v17 .. v17}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 40
    invoke-direct {v7, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->isM3u(Ljava/lang/String;)Z

    move-result v19

    const-string v8, "[common]"

    const-string v12, "."

    if-eqz v19, :cond_13

    .line 41
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mTrackCache:Landroid/util/LruCache;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v17 .. v17}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_a

    .line 42
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move v3, v4

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v12, v3, 0x1

    .line 43
    invoke-virtual {v5, v3, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v3, v12

    goto :goto_2

    :cond_9
    add-int v1, v14, v2

    .line 44
    new-instance v8, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v8, v4, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v6, v1, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v0, v2

    move v4, v3

    :goto_3
    const/4 v8, 0x0

    goto :goto_1

    .line 45
    :cond_a
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 46
    :try_start_0
    invoke-virtual/range {v17 .. v17}, LV6/a$a;->r()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 47
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 48
    invoke-direct {v7, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->getHttpEncoding(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_6
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    move/from16 v21, v2

    .line 49
    :try_start_1
    new-instance v2, Ljava/net/URL;

    invoke-direct {v2, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    check-cast v0, Ljava/net/HttpURLConnection;

    .line 50
    invoke-virtual {v0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    .line 51
    new-instance v2, Ljava/io/InputStreamReader;

    invoke-direct {v2, v0, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 52
    new-instance v1, Ljava/io/BufferedReader;

    invoke-direct {v1, v2}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_5
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    move-object/from16 v18, v2

    move-object/from16 v22, v15

    move v15, v4

    .line 53
    :goto_4
    :try_start_2
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_10

    move-object/from16 v23, v1

    .line 54
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    move-object/from16 v24, v3

    :try_start_3
    const-string v3, "#"

    invoke-virtual {v1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_f

    .line 55
    const-string v1, "\\\\"

    invoke-virtual {v2, v1, v11}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 56
    invoke-virtual {v1, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_b

    goto :goto_6

    .line 57
    :cond_b
    invoke-virtual {v1, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz v2, :cond_c

    .line 58
    :try_start_4
    const-string v2, "./"

    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v2

    add-int/lit8 v2, v2, 0x2

    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_6

    :catchall_0
    move-exception v0

    move v11, v4

    move-object v13, v6

    move-object/from16 v10, v24

    :goto_5
    const/4 v12, 0x0

    goto/16 :goto_11

    :catch_0
    move-exception v0

    move-object v12, v5

    move/from16 v28, v10

    move-object/from16 v25, v13

    move-object/from16 v10, v24

    const/4 v3, 0x0

    move-object v13, v6

    move-object/from16 v24, v11

    move v11, v4

    move v4, v15

    goto/16 :goto_e

    .line 61
    :cond_c
    :goto_6
    :try_start_5
    invoke-virtual {v1, v11}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    .line 62
    array-length v2, v1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    const/4 v3, 0x1

    sub-int/2addr v2, v3

    if-ltz v2, :cond_d

    :try_start_6
    array-length v2, v1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    sub-int/2addr v2, v3

    goto :goto_7

    :cond_d
    const/4 v2, 0x0

    :goto_7
    :try_start_7
    aget-object v2, v1, v2

    .line 63
    invoke-direct {v7, v13, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->findFile(Ljava/util/List;Ljava/lang/String;)LV6/a$a;

    move-result-object v1

    .line 64
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    if-eqz v1, :cond_e

    :try_start_8
    invoke-virtual {v1}, LV6/a$a;->r()Ljava/lang/String;

    move-result-object v1
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    goto :goto_8

    :cond_e
    :try_start_9
    const-string v1, ""

    :goto_8
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v25

    .line 65
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v3

    sget-object v26, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    move-object/from16 v1, p0

    move-object/from16 v27, v2

    move-object v2, v3

    move/from16 v28, v10

    move-object/from16 v10, v24

    move-object/from16 v3, v25

    move-object/from16 v24, v11

    move v11, v4

    move-object/from16 v4, v27

    move-object/from16 v27, v12

    move-object v12, v5

    move-object/from16 v5, v25

    move-object/from16 v25, v13

    move-object v13, v6

    move-object/from16 v6, v26

    :try_start_a
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v1

    .line 66
    invoke-interface {v10, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    invoke-virtual {v12, v15, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    add-int/lit8 v15, v15, 0x1

    move-object v3, v10

    move v4, v11

    move-object v5, v12

    move-object v6, v13

    move-object/from16 v1, v23

    move-object/from16 v11, v24

    move-object/from16 v13, v25

    move-object/from16 v12, v27

    :goto_9
    move/from16 v10, v28

    goto/16 :goto_4

    :catchall_1
    move-exception v0

    goto :goto_5

    :catch_1
    move-exception v0

    :goto_a
    move v4, v15

    :goto_b
    const/4 v3, 0x0

    goto/16 :goto_e

    :catch_2
    move-exception v0

    move-object v12, v5

    move/from16 v28, v10

    move-object/from16 v25, v13

    move-object/from16 v10, v24

    move-object v13, v6

    move-object/from16 v24, v11

    move v11, v4

    goto :goto_a

    :cond_f
    move/from16 v28, v10

    move-object/from16 v10, v24

    move-object v3, v10

    move-object/from16 v1, v23

    goto :goto_9

    :catchall_2
    move-exception v0

    :goto_c
    move-object v10, v3

    move v11, v4

    move-object v13, v6

    goto/16 :goto_5

    :catch_3
    move-exception v0

    move-object v12, v5

    move/from16 v28, v10

    move-object/from16 v24, v11

    move-object/from16 v25, v13

    move-object v10, v3

    move v11, v4

    move-object v13, v6

    goto :goto_a

    :cond_10
    move-object/from16 v23, v1

    move-object v12, v5

    move/from16 v28, v10

    move-object/from16 v24, v11

    move-object/from16 v25, v13

    move-object v10, v3

    move v11, v4

    move-object v13, v6

    .line 68
    :try_start_b
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 69
    invoke-virtual/range {v18 .. v18}, Ljava/io/InputStreamReader;->close()V

    .line 70
    invoke-virtual/range {v23 .. v23}, Ljava/io/BufferedReader;->close()V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_4
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    add-int v2, v14, v21

    .line 71
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v11, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v2, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 72
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mTrackCache:Landroid/util/LruCache;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v17 .. v17}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v10}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_f

    :catchall_3
    move-exception v0

    const/4 v12, 0x1

    goto :goto_11

    :catch_4
    move-exception v0

    move v4, v15

    const/4 v3, 0x1

    goto :goto_e

    :catch_5
    move-exception v0

    :goto_d
    move-object v12, v5

    move/from16 v28, v10

    move-object/from16 v24, v11

    move-object/from16 v25, v13

    move-object/from16 v22, v15

    move-object v10, v3

    move v11, v4

    move-object v13, v6

    goto :goto_b

    :catchall_4
    move-exception v0

    move/from16 v21, v2

    goto :goto_c

    :catch_6
    move-exception v0

    move/from16 v21, v2

    goto :goto_d

    .line 73
    :goto_e
    :try_start_c
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    add-int v2, v14, v21

    .line 74
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v11, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v2, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    if-eqz v3, :cond_11

    .line 75
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mTrackCache:Landroid/util/LruCache;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v17 .. v17}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v10}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_11
    move v15, v4

    :goto_f
    move/from16 v26, v14

    move v4, v15

    :goto_10
    move-object/from16 v8, v24

    move-object/from16 v15, v25

    goto/16 :goto_2a

    :catchall_5
    move-exception v0

    move v12, v3

    :goto_11
    add-int v14, v14, v21

    .line 76
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v1, v11, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v14, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    if-eqz v12, :cond_12

    .line 77
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mTrackCache:Landroid/util/LruCache;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v17 .. v17}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, v10}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    :cond_12
    throw v0

    :cond_13
    move/from16 v21, v2

    move/from16 v28, v10

    move-object/from16 v24, v11

    move-object/from16 v27, v12

    move-object/from16 v25, v13

    move-object/from16 v22, v15

    move v11, v4

    move-object v12, v5

    move-object v13, v6

    .line 79
    invoke-direct {v7, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->isIso(Ljava/lang/String;)Z

    move-result v2

    const-string v3, "[onedrive]"

    if-eqz v2, :cond_18

    .line 80
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mTrackCache:Landroid/util/LruCache;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v17 .. v17}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_15

    .line 81
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v4, v11

    :goto_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_14

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v3, v4, 0x1

    .line 82
    invoke-virtual {v12, v4, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v4, v3

    goto :goto_12

    :cond_14
    add-int v2, v14, v21

    .line 83
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v11, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v2, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :goto_13
    move-object v5, v12

    move-object v6, v13

    move/from16 v0, v21

    move-object/from16 v15, v22

    move-object/from16 v11, v24

    move-object/from16 v13, v25

    :goto_14
    move/from16 v10, v28

    goto/16 :goto_3

    .line 84
    :cond_15
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v1

    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    .line 85
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    if-nez v0, :cond_16

    add-int v2, v14, v21

    .line 86
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v11, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v2, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v4, v11

    goto :goto_13

    .line 87
    :cond_16
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v4, v11

    :goto_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_17

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/hiby/music/sdk/MediaInfo;

    .line 88
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v17 .. v17}, LV6/a$a;->r()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v7, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v2, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 89
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/utils/ExtUtil;->addExtIsoParamToUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v2, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 90
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "iso track path:"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v2, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 91
    new-instance v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    sget-object v6, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v15

    invoke-direct {v5, v2, v6, v10, v15}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 92
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 93
    invoke-virtual {v12, v4, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_15

    :cond_17
    add-int v2, v14, v21

    .line 94
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v11, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v2, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 95
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mTrackCache:Landroid/util/LruCache;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v17 .. v17}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move/from16 v26, v14

    goto/16 :goto_10

    .line 96
    :cond_18
    invoke-direct {v7, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->isCue(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_25

    .line 97
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mTrackCache:Landroid/util/LruCache;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v17 .. v17}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_1a

    .line 98
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v4, v11

    :goto_16
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_19

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v3, v4, 0x1

    .line 99
    invoke-virtual {v12, v4, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v4, v3

    goto :goto_16

    :cond_19
    add-int v2, v14, v21

    .line 100
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v11, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v2, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto/16 :goto_13

    .line 101
    :cond_1a
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 102
    :try_start_d
    invoke-virtual/range {v17 .. v17}, LV6/a$a;->r()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v7, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 103
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 104
    invoke-static {v2, v4}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getCueSheetFromHttp(Ljava/lang/String;Ljava/util/Map;)Lvd/c;

    move-result-object v4

    if-eqz v4, :cond_24

    .line 105
    invoke-virtual {v4}, Lvd/c;->c()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_24

    .line 106
    invoke-virtual {v4}, Lvd/c;->h()Ljava/util/List;

    move-result-object v5

    const/4 v10, 0x0

    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lvd/j;

    .line 107
    invoke-virtual {v5}, Lvd/j;->b()Ljava/lang/String;

    move-result-object v5
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_15
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    move-object/from16 v15, v25

    .line 108
    :try_start_e
    invoke-direct {v7, v15, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->findFile(Ljava/util/List;Ljava/lang/String;)LV6/a$a;

    move-result-object v6
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_14
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    if-nez v6, :cond_20

    move-object/from16 v18, v6

    move-object/from16 v10, v27

    .line 109
    :try_start_f
    invoke-virtual {v5, v10}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v6
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_a
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    move-object/from16 v23, v13

    const/4 v13, 0x0

    :try_start_10
    invoke-virtual {v5, v13, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v5

    .line 110
    invoke-virtual/range {v17 .. v17}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v6
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_9
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    move/from16 v20, v11

    .line 111
    :try_start_11
    invoke-virtual {v6, v10}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v11

    invoke-virtual {v6, v13, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v6

    .line 112
    sget-object v11, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    array-length v13, v11
    :try_end_11
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_8
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    move/from16 v26, v14

    const/4 v14, 0x0

    :goto_17
    if-ge v14, v13, :cond_1e

    move/from16 v27, v13

    :try_start_12
    aget-object v13, v11, v14

    move-object/from16 v29, v11

    .line 113
    const-string v11, "cue"

    invoke-virtual {v13, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1b

    goto :goto_19

    .line 114
    :cond_1b
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .line 115
    invoke-direct {v7, v15, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->findFile(Ljava/util/List;Ljava/lang/String;)LV6/a$a;

    move-result-object v11

    if-eqz v11, :cond_1c

    :goto_18
    move-object v6, v11

    goto :goto_1d

    .line 116
    :cond_1c
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .line 117
    invoke-direct {v7, v15, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->findFile(Ljava/util/List;Ljava/lang/String;)LV6/a$a;

    move-result-object v11

    if-eqz v11, :cond_1d

    goto :goto_18

    :cond_1d
    move-object/from16 v18, v11

    :goto_19
    add-int/lit8 v14, v14, 0x1

    move/from16 v13, v27

    move-object/from16 v11, v29

    goto :goto_17

    :catchall_6
    move-exception v0

    goto/16 :goto_27

    :catch_7
    :goto_1a
    move/from16 v4, v20

    move v11, v4

    :goto_1b
    move-object/from16 v13, v23

    :goto_1c
    move-object/from16 v8, v24

    goto/16 :goto_28

    :cond_1e
    move-object/from16 v6, v18

    :goto_1d
    if-eqz v6, :cond_1f

    goto :goto_1f

    .line 118
    :cond_1f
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
    :try_end_12
    .catch Ljava/io/IOException; {:try_start_12 .. :try_end_12} :catch_7
    .catchall {:try_start_12 .. :try_end_12} :catchall_6

    :catch_8
    :goto_1e
    move/from16 v26, v14

    goto :goto_1a

    :catch_9
    move/from16 v20, v11

    goto :goto_1e

    :catch_a
    move/from16 v20, v11

    move/from16 v26, v14

    move/from16 v4, v20

    move v11, v4

    goto :goto_1c

    :cond_20
    move-object/from16 v18, v6

    move/from16 v20, v11

    move-object/from16 v23, v13

    move/from16 v26, v14

    .line 119
    :goto_1f
    :try_start_13
    invoke-virtual {v4}, Lvd/c;->c()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2
    :try_end_13
    .catch Ljava/io/IOException; {:try_start_13 .. :try_end_13} :catch_12
    .catchall {:try_start_13 .. :try_end_13} :catchall_6

    move/from16 v10, v20

    const/4 v5, 0x1

    const/4 v11, 0x0

    const/4 v13, 0x0

    :goto_20
    :try_start_14
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v14
    :try_end_14
    .catch Ljava/io/IOException; {:try_start_14 .. :try_end_14} :catch_11
    .catchall {:try_start_14 .. :try_end_14} :catchall_6

    if-eqz v14, :cond_22

    :try_start_15
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lvd/p;

    .line 120
    new-instance v14, Lcom/hiby/music/sdk/MediaInfo;

    invoke-direct {v14}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    move-object/from16 v18, v2

    .line 121
    invoke-virtual {v11}, Lvd/p;->m()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v14, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 122
    invoke-virtual {v4}, Lvd/c;->n()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v14, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 123
    invoke-virtual {v4}, Lvd/c;->l()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v14, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 124
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v27, v4

    invoke-virtual {v6}, LV6/a$a;->r()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v14, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 125
    invoke-static {v11}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getStartLocationOfCueTrack(Lvd/p;)I

    move-result v2

    iput v2, v14, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    const/4 v4, 0x1

    .line 126
    iput v4, v14, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 127
    iput-object v0, v14, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    add-int/lit8 v11, v5, 0x1

    .line 128
    iput v5, v14, Lcom/hiby/music/sdk/MediaInfo;->index:I
    :try_end_15
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_15} :catch_d
    .catchall {:try_start_15 .. :try_end_15} :catchall_6

    if-eqz v13, :cond_21

    .line 129
    :try_start_16
    invoke-virtual {v13}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v5

    sub-int/2addr v2, v5

    invoke-virtual {v13, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setDuration(I)V
    :try_end_16
    .catch Ljava/io/IOException; {:try_start_16 .. :try_end_16} :catch_b
    .catchall {:try_start_16 .. :try_end_16} :catchall_6

    goto :goto_21

    :catch_b
    move v4, v10

    move/from16 v11, v20

    goto/16 :goto_1b

    .line 130
    :cond_21
    :goto_21
    :try_start_17
    new-instance v13, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_17
    .catch Ljava/io/IOException; {:try_start_17 .. :try_end_17} :catch_d
    .catchall {:try_start_17 .. :try_end_17} :catchall_6

    move-object/from16 v19, v8

    move-object/from16 v8, v24

    :try_start_18
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v17 .. v17}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v5

    invoke-direct {v13, v14, v2, v4, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 131
    invoke-interface {v1, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 132
    invoke-virtual {v12, v10, v13}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v24, v8

    move v5, v11

    move-object v11, v13

    move-object/from16 v2, v18

    move-object/from16 v8, v19

    move-object/from16 v4, v27

    goto/16 :goto_20

    :catch_c
    :goto_22
    move v4, v10

    move/from16 v11, v20

    move-object/from16 v13, v23

    goto/16 :goto_28

    :catch_d
    move-object/from16 v8, v24

    goto :goto_22

    :cond_22
    move-object/from16 v8, v24

    if-eqz v11, :cond_23

    .line 133
    invoke-virtual {v6}, LV6/a$a;->o()Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v0

    int-to-long v4, v0

    sub-long/2addr v2, v4

    long-to-int v0, v2

    invoke-virtual {v11, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setDuration(I)V
    :try_end_18
    .catch Ljava/io/IOException; {:try_start_18 .. :try_end_18} :catch_c
    .catchall {:try_start_18 .. :try_end_18} :catchall_6

    :cond_23
    add-int v14, v26, v21

    .line 134
    :try_start_19
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;
    :try_end_19
    .catch Ljava/io/IOException; {:try_start_19 .. :try_end_19} :catch_10
    .catchall {:try_start_19 .. :try_end_19} :catchall_6

    move/from16 v11, v20

    :try_start_1a
    invoke-direct {v0, v11, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V
    :try_end_1a
    .catch Ljava/io/IOException; {:try_start_1a .. :try_end_1a} :catch_f
    .catchall {:try_start_1a .. :try_end_1a} :catchall_6

    move-object/from16 v13, v23

    :try_start_1b
    invoke-virtual {v13, v14, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 135
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mTrackCache:Landroid/util/LruCache;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v17 .. v17}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1b
    .catch Ljava/io/IOException; {:try_start_1b .. :try_end_1b} :catch_e
    .catchall {:try_start_1b .. :try_end_1b} :catchall_6

    goto :goto_29

    :catch_e
    :goto_23
    move v4, v10

    goto :goto_28

    :catch_f
    :goto_24
    move-object/from16 v13, v23

    goto :goto_23

    :catch_10
    move/from16 v11, v20

    goto :goto_24

    :catch_11
    move/from16 v11, v20

    move-object/from16 v13, v23

    move-object/from16 v8, v24

    goto :goto_23

    :catch_12
    move/from16 v11, v20

    move-object/from16 v13, v23

    :goto_25
    move-object/from16 v8, v24

    :catch_13
    :goto_26
    move v4, v11

    goto :goto_28

    :catch_14
    move/from16 v26, v14

    goto :goto_25

    :catch_15
    move/from16 v26, v14

    move-object/from16 v8, v24

    move-object/from16 v15, v25

    goto :goto_26

    :cond_24
    move/from16 v26, v14

    move-object/from16 v8, v24

    move-object/from16 v15, v25

    .line 136
    :try_start_1c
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
    :try_end_1c
    .catch Ljava/io/IOException; {:try_start_1c .. :try_end_1c} :catch_13
    .catchall {:try_start_1c .. :try_end_1c} :catchall_6

    .line 137
    :goto_27
    throw v0

    :goto_28
    add-int v14, v26, v21

    .line 138
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v11, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v14, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v10, v4

    :goto_29
    move v4, v10

    goto :goto_2a

    :cond_25
    move/from16 v26, v14

    move-object/from16 v8, v24

    move-object/from16 v15, v25

    .line 139
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 140
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v17 .. v17}, LV6/a$a;->l()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    sget-object v6, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    move-object/from16 v1, p0

    move-object v3, v0

    move-object/from16 v4, v18

    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v0

    .line 141
    invoke-interface {v10, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int v14, v26, v21

    .line 142
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v1, v11, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v14, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 143
    invoke-virtual {v12, v11, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v4, v11, 0x1

    :goto_2a
    move-object v11, v8

    move-object v5, v12

    move-object v6, v13

    move-object v13, v15

    move/from16 v0, v21

    move-object/from16 v15, v22

    move/from16 v14, v26

    goto/16 :goto_14

    :cond_26
    move-object v12, v5

    move-object v13, v6

    move/from16 v28, v10

    .line 144
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v13, v12}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    if-eqz v28, :cond_27

    .line 145
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mAudioCache:Landroid/util/LruCache;

    invoke-virtual {v1, v9, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_27
    return-object v0
.end method

.method public loadFileList(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Query;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Query;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "LV6/a$a;",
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
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Query;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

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
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/String;

    .line 17
    .line 18
    if-nez v1, :cond_0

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
    const-string v2, "meta_path_full"

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/lang/String;

    .line 33
    .line 34
    const-string v2, "meta_item_id"

    .line 35
    .line 36
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Ljava/lang/String;

    .line 41
    .line 42
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->oneDrive2Client:LX6/a;

    .line 43
    .line 44
    new-instance v3, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v4, "Bearer "

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->getLastTokenConfig()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v2, v3, p1}, LX6/a;->g(Ljava/lang/String;Ljava/lang/String;)LV6/a;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_1

    .line 74
    .line 75
    invoke-virtual {p1}, LV6/a;->a()Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const/4 v2, 0x0

    .line 80
    invoke-direct {p0, v0, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->resolveFileList(Ljava/util/List;ILjava/lang/String;)Ljava/util/Map;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->mFileCache:Landroid/util/LruCache;

    .line 85
    .line 86
    invoke-virtual {v2, v1, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->cachedListFilesResponseMap:Ljava/util/Map;

    .line 90
    .line 91
    invoke-interface {v2, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    :cond_1
    return-object v0
.end method

.method public saveLastTokenConfig(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache;->saveLastServerTokenConfig(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager$TokenCache$TokenConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
