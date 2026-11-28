.class public Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;,
        Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$InstanceHolder;
    }
.end annotation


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
            "Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;",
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


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroid/util/LruCache;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mFileCache:Landroid/util/LruCache;

    .line 4
    new-instance v0, Landroid/util/LruCache;

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mAudioCache:Landroid/util/LruCache;

    .line 5
    new-instance v0, Landroid/util/LruCache;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mTrackCache:Landroid/util/LruCache;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;-><init>()V

    return-void
.end method

.method public static checkIsLogin()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->getLastAccessToken()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    xor-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    return v0
.end method

.method private clearAllMemory()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mFileCache:Landroid/util/LruCache;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mAudioCache:Landroid/util/LruCache;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mTrackCache:Landroid/util/LruCache;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private findFile(Ljava/util/List;Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;

    .line 20
    .line 21
    iget-object v2, v1, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v2, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_2
    return-object v0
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
            "Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;",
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
    check-cast v3, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;

    .line 28
    .line 29
    iget-object v3, v3, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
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

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$InstanceHolder;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;

    .line 2
    .line 3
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

.method public static logout()V
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager$TokenCache;->saveLastAccessToken(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/cloudpan189/util/Api;->getInstance()Lcom/auraudio/cloudpan189/util/Api;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/auraudio/cloudpan189/util/Api;->clearCookies()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private resolveFileList(Ljava/util/List;ILjava/lang/String;)Ljava/util/Map;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;",
            ">;I",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;",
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
    check-cast v5, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;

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
    iget-object v7, v5, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    iput-object v6, v5, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fullPath:Ljava/lang/String;

    .line 57
    .line 58
    iget-boolean v6, v5, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->isDir:Z

    .line 59
    .line 60
    if-eqz v6, :cond_0

    .line 61
    .line 62
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_0
    sget-object v6, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 67
    .line 68
    array-length v7, v6

    .line 69
    const/4 v8, 0x0

    .line 70
    :goto_1
    if-ge v8, v7, :cond_2

    .line 71
    .line 72
    aget-object v9, v6, v8

    .line 73
    .line 74
    iget-object v10, v5, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    .line 75
    .line 76
    invoke-static {v10}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v10

    .line 80
    invoke-virtual {v10, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    if-eqz v9, :cond_1

    .line 85
    .line 86
    invoke-interface {p2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_1
    add-int/lit8 v8, v8, 0x1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_3
    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 97
    .line 98
    .line 99
    invoke-interface {v2, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 100
    .line 101
    .line 102
    const-string p1, "dir_list"

    .line 103
    .line 104
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    const-string p1, "file_list"

    .line 108
    .line 109
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    const-string p1, "everything"

    .line 113
    .line 114
    invoke-interface {v0, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    :cond_4
    return-object v0
.end method


# virtual methods
.method public deleteFiles(Ljava/util/List;)Z
    .locals 6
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
    if-eqz v2, :cond_3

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
    invoke-static {}, Lcom/auraudio/cloudpan189/core/Cloud189Client;->getInstance()Lcom/auraudio/cloudpan189/core/Cloud189Client;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-static {}, Lcom/auraudio/cloudpan189/entity/request/DeleteFileParams;->get()Lcom/auraudio/cloudpan189/entity/request/DeleteFileParams;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {v5, v2}, Lcom/auraudio/cloudpan189/entity/request/DeleteFileParams;->setFileId(Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/request/DeleteFileParams;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v4, v2}, Lcom/auraudio/cloudpan189/core/Cloud189Client;->deleteFiles(Lcom/auraudio/cloudpan189/entity/request/DeleteFileParams;)Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    iget v2, v2, Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;->errorCode:I

    .line 45
    .line 46
    if-nez v2, :cond_2

    .line 47
    .line 48
    :cond_1
    const/4 v3, 0x1

    .line 49
    :cond_2
    sub-int/2addr v1, v3

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    if-nez v1, :cond_4

    .line 52
    .line 53
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->clearAllMemory()V

    .line 54
    .line 55
    .line 56
    :cond_4
    if-nez v1, :cond_5

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_5
    const/4 v0, 0x0

    .line 60
    :goto_1
    return v0
.end method

.method public getStreamPath(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/cloudpan189/core/Cloud189Client;->getInstance()Lcom/auraudio/cloudpan189/core/Cloud189Client;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;->get()Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p1}, Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;->setFileId(Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/cloudpan189/core/Cloud189Client;->getFileDownloadUrl(Lcom/auraudio/cloudpan189/entity/request/DownloadUrlParams;)Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    const-string p1, ""

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/cloudpan189/entity/response/DownloadUrlResponse;->getFileDownloadUrl()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Query;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 32

    move-object/from16 v7, p0

    .line 1
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Query;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v1

    const/4 v8, 0x0

    if-nez v1, :cond_0

    .line 3
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v8, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 4
    :cond_0
    const-string v2, "meta_path_full"

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Ljava/lang/String;

    .line 5
    const-string v2, "meta_fs_id"

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    move-object v10, v3

    check-cast v10, Ljava/lang/String;

    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    move-result v11

    if-eqz v11, :cond_1

    .line 7
    iget-object v3, v7, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mAudioCache:Landroid/util/LruCache;

    invoke-virtual {v3, v10}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    if-eqz v3, :cond_1

    return-object v3

    .line 8
    :cond_1
    const-string v3, "file_list"

    if-eqz v11, :cond_3

    .line 9
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v0, v10}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    if-nez v0, :cond_2

    .line 10
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v8, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 11
    :cond_2
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    .line 12
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    .line 13
    const-string v3, "dir_list"

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    .line 14
    invoke-direct {v7, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->generateUriList(Ljava/util/List;)Ljava/util/List;

    move-result-object v3

    move v13, v0

    move-object v14, v1

    move-object v15, v14

    move v6, v2

    move-object v5, v3

    goto :goto_0

    .line 15
    :cond_3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v0

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 16
    iget-object v2, v7, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v2, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    if-nez v0, :cond_4

    .line 17
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v8, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 18
    :cond_4
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    .line 19
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    .line 20
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 21
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 22
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;

    .line 23
    iget-object v6, v5, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    .line 24
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    .line 25
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    invoke-interface {v3, v5}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 27
    :cond_6
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v0

    .line 28
    invoke-direct {v7, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->generateUriList(Ljava/util/List;)Ljava/util/List;

    move-result-object v3

    move v6, v0

    move-object v15, v2

    move-object v5, v3

    move-object v14, v4

    const/4 v13, 0x0

    .line 29
    :goto_0
    new-instance v4, Landroid/util/SparseArray;

    invoke-direct {v4}, Landroid/util/SparseArray;-><init>()V

    .line 30
    new-instance v3, Landroid/util/SparseArray;

    invoke-direct {v3}, Landroid/util/SparseArray;-><init>()V

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v6, :cond_24

    .line 31
    invoke-interface {v14, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;

    .line 32
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 33
    iget-object v12, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    move-object/from16 v17, v5

    .line 34
    invoke-static {v12}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 35
    invoke-direct {v7, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->isM3u(Ljava/lang/String;)Z

    move-result v18

    move-object/from16 v19, v14

    const-string v14, "[common]"

    move-object/from16 v20, v10

    const-string v10, "."

    move/from16 v21, v11

    const-string v11, "/"

    move-object/from16 v22, v12

    if-eqz v18, :cond_11

    .line 36
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mTrackCache:Landroid/util/LruCache;

    iget-object v5, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    invoke-virtual {v0, v5}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_8

    .line 37
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    move v8, v1

    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_7

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v11, v8, 0x1

    .line 38
    invoke-virtual {v3, v8, v10}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v8, v11

    goto :goto_2

    :cond_7
    add-int v5, v13, v2

    .line 39
    new-instance v10, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v10, v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v4, v5, v10}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move/from16 v23, v2

    move-object v11, v3

    move/from16 v28, v6

    move v1, v8

    move/from16 v24, v13

    move-object v12, v15

    move-object v15, v4

    goto/16 :goto_25

    .line 40
    :cond_8
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 41
    :try_start_0
    iget-object v0, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    invoke-virtual {v7, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 42
    new-instance v12, Ljava/util/HashMap;

    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 43
    invoke-direct {v7, v0, v12}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->getHttpEncoding(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v12
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_7
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    move/from16 v23, v1

    .line 44
    :try_start_1
    new-instance v1, Ljava/net/URL;

    invoke-direct {v1, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    check-cast v0, Ljava/net/HttpURLConnection;

    .line 45
    invoke-virtual {v0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    .line 46
    new-instance v1, Ljava/io/InputStreamReader;

    invoke-direct {v1, v0, v12}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 47
    new-instance v12, Ljava/io/BufferedReader;

    invoke-direct {v12, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_6
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    move-object/from16 v22, v1

    move-object/from16 v24, v9

    move/from16 v9, v23

    .line 48
    :goto_3
    :try_start_2
    invoke-virtual {v12}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_5
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    if-eqz v1, :cond_e

    move/from16 v25, v2

    .line 49
    :try_start_3
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    move-object/from16 v26, v3

    :try_start_4
    const-string v3, "#"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_d

    .line 50
    const-string v2, "\\\\"

    invoke-virtual {v1, v2, v11}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 51
    invoke-virtual {v1, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_9

    goto :goto_5

    .line 52
    :cond_9
    invoke-virtual {v1, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-eqz v2, :cond_a

    .line 53
    :try_start_5
    const-string v2, "./"

    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v2

    add-int/lit8 v2, v2, 0x2

    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_5

    :catchall_0
    move-exception v0

    move-object v11, v4

    move-object v14, v5

    move/from16 v15, v23

    move/from16 v23, v25

    :goto_4
    const/4 v12, 0x0

    goto/16 :goto_e

    :catch_0
    move-exception v0

    move-object v11, v4

    move-object v14, v5

    move/from16 v28, v6

    move v1, v9

    move-object/from16 v10, v26

    const/4 v12, 0x0

    move-object/from16 v26, v15

    move/from16 v15, v23

    move/from16 v23, v25

    goto/16 :goto_c

    .line 56
    :cond_a
    :goto_5
    :try_start_6
    invoke-virtual {v1, v11}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    .line 57
    array-length v2, v1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    const/4 v3, 0x1

    sub-int/2addr v2, v3

    if-ltz v2, :cond_b

    :try_start_7
    array-length v2, v1
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    sub-int/2addr v2, v3

    goto :goto_6

    :cond_b
    const/4 v2, 0x0

    :goto_6
    :try_start_8
    aget-object v1, v1, v2

    .line 58
    invoke-direct {v7, v15, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->findFile(Ljava/util/List;Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;

    move-result-object v2

    .line 59
    const-string v3, ""
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    if-eqz v2, :cond_c

    .line 60
    :try_start_9
    iget-object v1, v2, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    .line 61
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v2, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    invoke-virtual {v7, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    move-object/from16 v27, v1

    move-object/from16 v28, v2

    goto :goto_7

    :cond_c
    move-object/from16 v27, v1

    move-object/from16 v28, v3

    .line 62
    :goto_7
    :try_start_a
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    sget-object v29, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_2
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    move/from16 v3, v23

    move-object/from16 v1, p0

    move/from16 v23, v25

    move-object/from16 v25, v10

    move-object/from16 v10, v26

    move-object/from16 v26, v15

    move v15, v3

    move-object/from16 v3, v28

    move-object/from16 v30, v11

    move-object v11, v4

    move-object/from16 v4, v27

    move-object/from16 v27, v14

    move-object v14, v5

    move-object/from16 v5, v28

    move/from16 v28, v6

    move-object/from16 v6, v29

    :try_start_b
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v1

    .line 63
    invoke-interface {v14, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 64
    invoke-virtual {v10, v9, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_1
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    add-int/lit8 v9, v9, 0x1

    move-object v3, v10

    move-object v4, v11

    move-object v5, v14

    move/from16 v2, v23

    move-object/from16 v10, v25

    move-object/from16 v14, v27

    move/from16 v6, v28

    move-object/from16 v11, v30

    :goto_8
    move/from16 v23, v15

    move-object/from16 v15, v26

    goto/16 :goto_3

    :catchall_1
    move-exception v0

    goto/16 :goto_4

    :catch_1
    move-exception v0

    :goto_9
    move v1, v9

    :goto_a
    const/4 v12, 0x0

    goto/16 :goto_c

    :catch_2
    move-exception v0

    move-object v11, v4

    move-object v14, v5

    move/from16 v28, v6

    move-object/from16 v10, v26

    :goto_b
    move-object/from16 v26, v15

    move/from16 v15, v23

    move/from16 v23, v25

    goto :goto_9

    :cond_d
    move/from16 v31, v25

    move-object/from16 v25, v10

    move-object/from16 v10, v26

    move-object/from16 v26, v15

    move/from16 v15, v23

    move/from16 v23, v31

    move-object v3, v10

    move/from16 v2, v23

    move-object/from16 v10, v25

    goto :goto_8

    :catch_3
    move-exception v0

    move-object v10, v3

    move-object v11, v4

    move-object v14, v5

    move/from16 v28, v6

    goto :goto_b

    :cond_e
    move-object v10, v3

    move-object v11, v4

    move-object v14, v5

    move/from16 v28, v6

    move-object/from16 v26, v15

    move/from16 v15, v23

    move/from16 v23, v2

    .line 65
    :try_start_c
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 66
    invoke-virtual/range {v22 .. v22}, Ljava/io/InputStreamReader;->close()V

    .line 67
    invoke-virtual {v12}, Ljava/io/BufferedReader;->close()V
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_4
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    add-int v2, v13, v23

    .line 68
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v15, v14}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v2, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 69
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mTrackCache:Landroid/util/LruCache;

    iget-object v1, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    invoke-virtual {v0, v1, v14}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move v1, v9

    goto/16 :goto_d

    :catchall_2
    move-exception v0

    const/4 v12, 0x1

    goto/16 :goto_e

    :catch_4
    move-exception v0

    move v1, v9

    const/4 v12, 0x1

    goto :goto_c

    :catchall_3
    move-exception v0

    move-object v11, v4

    move-object v14, v5

    move/from16 v15, v23

    move/from16 v23, v2

    goto/16 :goto_4

    :catch_5
    move-exception v0

    move-object v10, v3

    move-object v11, v4

    move-object v14, v5

    move/from16 v28, v6

    move-object/from16 v26, v15

    move/from16 v15, v23

    move/from16 v23, v2

    goto :goto_9

    :catch_6
    move-exception v0

    move-object v10, v3

    move-object v11, v4

    move-object v14, v5

    move/from16 v28, v6

    move-object/from16 v24, v9

    move-object/from16 v26, v15

    move/from16 v15, v23

    move/from16 v23, v2

    move v1, v15

    goto :goto_a

    :catchall_4
    move-exception v0

    move v15, v1

    move/from16 v23, v2

    move-object v11, v4

    move-object v14, v5

    goto/16 :goto_4

    :catch_7
    move-exception v0

    move/from16 v23, v2

    move-object v10, v3

    move-object v11, v4

    move-object v14, v5

    move/from16 v28, v6

    move-object/from16 v24, v9

    move-object/from16 v26, v15

    move v15, v1

    goto/16 :goto_a

    .line 70
    :goto_c
    :try_start_d
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    add-int v2, v13, v23

    .line 71
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v15, v14}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v2, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    if-eqz v12, :cond_f

    .line 72
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mTrackCache:Landroid/util/LruCache;

    iget-object v2, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    invoke-virtual {v0, v2, v14}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_f
    :goto_d
    move-object v15, v11

    move-object/from16 v9, v24

    move-object/from16 v12, v26

    move-object v11, v10

    move/from16 v24, v13

    goto/16 :goto_25

    :catchall_5
    move-exception v0

    :goto_e
    add-int v13, v13, v23

    .line 73
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v1, v15, v14}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v13, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    if-eqz v12, :cond_10

    .line 74
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mTrackCache:Landroid/util/LruCache;

    iget-object v2, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    invoke-virtual {v1, v2, v14}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    :cond_10
    throw v0

    :cond_11
    move/from16 v23, v2

    move/from16 v28, v6

    move-object/from16 v24, v9

    move-object/from16 v25, v10

    move-object/from16 v30, v11

    move-object/from16 v27, v14

    move-object/from16 v26, v15

    move v15, v1

    move-object v10, v3

    move-object v11, v4

    .line 76
    invoke-direct {v7, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->isIso(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_16

    .line 77
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mTrackCache:Landroid/util/LruCache;

    iget-object v2, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_13

    .line 78
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v2, v15

    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_12

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v4, v2, 0x1

    .line 79
    invoke-virtual {v10, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v2, v4

    goto :goto_f

    :cond_12
    add-int v0, v13, v23

    .line 80
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v3, v15, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v0, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v1, v2

    goto :goto_d

    .line 81
    :cond_13
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/ExtUtil;->addExtIsoParamToUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 82
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v1

    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    .line 83
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    if-nez v0, :cond_14

    add-int v2, v13, v23

    .line 84
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v15, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v2, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v1, v15

    move-object/from16 v9, v24

    move-object/from16 v12, v26

    move-object v15, v11

    move/from16 v24, v13

    :goto_10
    move-object v11, v10

    goto/16 :goto_25

    .line 85
    :cond_14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v2, v15

    :goto_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_15

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/hiby/music/sdk/MediaInfo;

    .line 86
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v6, v27

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    invoke-virtual {v7, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 87
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/utils/ExtUtil;->addExtIsoParamToUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 88
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v9, v24

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v12, v30

    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    iput-object v4, v3, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;

    .line 89
    new-instance v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v14, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v14

    invoke-direct {v4, v3, v5, v14}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 90
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 91
    invoke-virtual {v10, v2, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_11

    :cond_15
    move-object/from16 v9, v24

    add-int v0, v13, v23

    .line 92
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v3, v15, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v0, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 93
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mTrackCache:Landroid/util/LruCache;

    iget-object v3, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    invoke-virtual {v0, v3, v1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_12
    move v1, v2

    move-object v15, v11

    move/from16 v24, v13

    move-object/from16 v12, v26

    goto/16 :goto_10

    :cond_16
    move-object/from16 v9, v24

    move-object/from16 v6, v27

    move-object/from16 v12, v30

    .line 94
    invoke-direct {v7, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->isCue(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_23

    .line 95
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mTrackCache:Landroid/util/LruCache;

    iget-object v2, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_18

    .line 96
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v2, v15

    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_17

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    add-int/lit8 v4, v2, 0x1

    .line 97
    invoke-virtual {v10, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v2, v4

    goto :goto_13

    :cond_17
    add-int v0, v13, v23

    .line 98
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v3, v15, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v11, v0, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_12

    .line 99
    :cond_18
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 100
    :try_start_e
    iget-object v2, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    invoke-virtual {v7, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 101
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 102
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getCueSheetFromHttp(Ljava/lang/String;Ljava/util/Map;)Lvd/c;

    move-result-object v3

    if-eqz v3, :cond_22

    .line 103
    invoke-virtual {v3}, Lvd/c;->c()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_22

    .line 104
    invoke-virtual {v3}, Lvd/c;->h()Ljava/util/List;

    move-result-object v4

    const/4 v14, 0x0

    invoke-interface {v4, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lvd/j;

    .line 105
    invoke-virtual {v4}, Lvd/j;->b()Ljava/lang/String;

    move-result-object v4
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_13
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    move-object/from16 v5, v26

    .line 106
    :try_start_f
    invoke-direct {v7, v5, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->findFile(Ljava/util/List;Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;

    move-result-object v16
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_12
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    if-nez v16, :cond_1e

    move-object/from16 v14, v25

    move-object/from16 v25, v11

    .line 107
    :try_start_10
    invoke-virtual {v4, v14}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v11
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_b
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    move/from16 v26, v15

    const/4 v15, 0x0

    :try_start_11
    invoke-virtual {v4, v15, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    .line 108
    iget-object v11, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;
    :try_end_11
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_a
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    move/from16 v24, v13

    .line 109
    :try_start_12
    invoke-virtual {v11, v14}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v13

    invoke-virtual {v11, v15, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v11

    .line 110
    sget-object v13, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    array-length v15, v13
    :try_end_12
    .catch Ljava/io/IOException; {:try_start_12 .. :try_end_12} :catch_9
    .catchall {:try_start_12 .. :try_end_12} :catchall_6

    move-object/from16 v29, v10

    const/4 v10, 0x0

    :goto_14
    if-ge v10, v15, :cond_1c

    move/from16 v22, v15

    :try_start_13
    aget-object v15, v13, v10

    move-object/from16 v30, v13

    .line 111
    const-string v13, "cue"

    invoke-virtual {v15, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_19

    goto :goto_16

    .line 112
    :cond_19
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    .line 113
    invoke-direct {v7, v5, v13}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->findFile(Ljava/util/List;Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;

    move-result-object v13

    if-eqz v13, :cond_1a

    :goto_15
    move-object/from16 v16, v13

    goto :goto_18

    .line 114
    :cond_1a
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    .line 115
    invoke-direct {v7, v5, v13}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->findFile(Ljava/util/List;Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;

    move-result-object v13

    if-eqz v13, :cond_1b

    goto :goto_15

    :cond_1b
    move-object/from16 v16, v13

    :goto_16
    add-int/lit8 v10, v10, 0x1

    move/from16 v15, v22

    move-object/from16 v13, v30

    goto :goto_14

    :catchall_6
    move-exception v0

    goto/16 :goto_22

    :catch_8
    move-object/from16 v15, v25

    move/from16 v10, v26

    move v14, v10

    :goto_17
    move-object/from16 v11, v29

    goto/16 :goto_23

    :cond_1c
    :goto_18
    if-eqz v16, :cond_1d

    :goto_19
    move-object/from16 v2, v16

    goto :goto_1b

    .line 116
    :cond_1d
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
    :try_end_13
    .catch Ljava/io/IOException; {:try_start_13 .. :try_end_13} :catch_8
    .catchall {:try_start_13 .. :try_end_13} :catchall_6

    :catch_9
    :goto_1a
    move-object v11, v10

    move-object/from16 v15, v25

    move/from16 v10, v26

    move v14, v10

    goto/16 :goto_23

    :catch_a
    move/from16 v24, v13

    goto :goto_1a

    :catch_b
    move/from16 v24, v13

    move/from16 v26, v15

    goto :goto_1a

    :cond_1e
    move-object/from16 v29, v10

    move-object/from16 v25, v11

    move/from16 v24, v13

    move/from16 v26, v15

    goto :goto_19

    .line 117
    :goto_1b
    :try_start_14
    invoke-virtual {v3}, Lvd/c;->c()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4
    :try_end_14
    .catch Ljava/io/IOException; {:try_start_14 .. :try_end_14} :catch_10
    .catchall {:try_start_14 .. :try_end_14} :catchall_6

    move/from16 v10, v26

    const/4 v11, 0x1

    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_1c
    :try_start_15
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v15
    :try_end_15
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_15} :catch_c
    .catchall {:try_start_15 .. :try_end_15} :catchall_6

    if-eqz v15, :cond_20

    :try_start_16
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lvd/p;

    .line 118
    new-instance v15, Lcom/hiby/music/sdk/MediaInfo;

    invoke-direct {v15}, Lcom/hiby/music/sdk/MediaInfo;-><init>()V

    move-object/from16 v16, v4

    .line 119
    invoke-virtual {v13}, Lvd/p;->m()Ljava/lang/String;

    move-result-object v4

    iput-object v4, v15, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 120
    invoke-virtual {v3}, Lvd/c;->n()Ljava/lang/String;

    move-result-object v4

    iput-object v4, v15, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 121
    invoke-virtual {v3}, Lvd/c;->l()Ljava/lang/String;

    move-result-object v4

    iput-object v4, v15, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 122
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v22, v3

    iget-object v3, v2, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    invoke-virtual {v7, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->getStreamPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v15, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 123
    invoke-static {v13}, Lcom/auraudio/music/smartplayer/utils/CueTool;->getStartLocationOfCueTrack(Lvd/p;)I

    move-result v3

    iput v3, v15, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    const/4 v3, 0x1

    .line 124
    iput v3, v15, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 125
    iput-object v0, v15, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    add-int/lit8 v4, v11, 0x1

    .line 126
    iput v11, v15, Lcom/hiby/music/sdk/MediaInfo;->index:I

    .line 127
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v13, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    iput-object v11, v15, Lcom/hiby/music/sdk/MediaInfo;->comment:Ljava/lang/String;
    :try_end_16
    .catch Ljava/io/IOException; {:try_start_16 .. :try_end_16} :catch_e
    .catchall {:try_start_16 .. :try_end_16} :catchall_6

    if-eqz v14, :cond_1f

    .line 128
    :try_start_17
    iget v11, v15, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    invoke-virtual {v14}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v13

    sub-int/2addr v11, v13

    invoke-virtual {v14, v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setDuration(I)V
    :try_end_17
    .catch Ljava/io/IOException; {:try_start_17 .. :try_end_17} :catch_c
    .catchall {:try_start_17 .. :try_end_17} :catchall_6

    goto :goto_1d

    :catch_c
    move-object/from16 v15, v25

    move/from16 v14, v26

    goto/16 :goto_17

    .line 129
    :cond_1f
    :goto_1d
    :try_start_18
    new-instance v14, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v13, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v13

    invoke-direct {v14, v15, v11, v13}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 130
    invoke-interface {v1, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_18
    .catch Ljava/io/IOException; {:try_start_18 .. :try_end_18} :catch_e
    .catchall {:try_start_18 .. :try_end_18} :catchall_6

    move-object/from16 v11, v29

    .line 131
    :try_start_19
    invoke-virtual {v11, v10, v14}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v29, v11

    move-object v13, v14

    move-object/from16 v3, v22

    move v11, v4

    move-object/from16 v4, v16

    goto/16 :goto_1c

    :catch_d
    :goto_1e
    move-object/from16 v15, v25

    move/from16 v14, v26

    goto/16 :goto_23

    :catch_e
    move-object/from16 v11, v29

    goto :goto_1e

    :cond_20
    move-object/from16 v11, v29

    if-eqz v13, :cond_21

    .line 132
    iget-wide v2, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->size:J

    invoke-virtual {v13}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v0

    int-to-long v14, v0

    sub-long/2addr v2, v14

    long-to-int v0, v2

    invoke-virtual {v13, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setDuration(I)V

    :cond_21
    add-int v13, v24, v23

    .line 133
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;
    :try_end_19
    .catch Ljava/io/IOException; {:try_start_19 .. :try_end_19} :catch_d
    .catchall {:try_start_19 .. :try_end_19} :catchall_6

    move/from16 v14, v26

    :try_start_1a
    invoke-direct {v0, v14, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V
    :try_end_1a
    .catch Ljava/io/IOException; {:try_start_1a .. :try_end_1a} :catch_f
    .catchall {:try_start_1a .. :try_end_1a} :catchall_6

    move-object/from16 v15, v25

    :try_start_1b
    invoke-virtual {v15, v13, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 134
    iget-object v0, v7, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mTrackCache:Landroid/util/LruCache;

    iget-object v2, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->fsId:Ljava/lang/String;

    invoke-virtual {v0, v2, v1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1b
    .catch Ljava/io/IOException; {:try_start_1b .. :try_end_1b} :catch_14
    .catchall {:try_start_1b .. :try_end_1b} :catchall_6

    :goto_1f
    move v1, v10

    goto :goto_24

    :catch_f
    move-object/from16 v15, v25

    goto :goto_23

    :catch_10
    move-object/from16 v15, v25

    move/from16 v14, v26

    move-object/from16 v11, v29

    :catch_11
    :goto_20
    move v10, v14

    goto :goto_23

    :catch_12
    move/from16 v24, v13

    move v14, v15

    :goto_21
    move-object v15, v11

    move-object v11, v10

    goto :goto_20

    :catch_13
    move/from16 v24, v13

    move v14, v15

    move-object/from16 v5, v26

    goto :goto_21

    :cond_22
    move/from16 v24, v13

    move v14, v15

    move-object/from16 v5, v26

    move-object v15, v11

    move-object v11, v10

    .line 135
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
    .catch Ljava/io/IOException; {:try_start_1c .. :try_end_1c} :catch_11
    .catchall {:try_start_1c .. :try_end_1c} :catchall_6

    .line 136
    :goto_22
    throw v0

    :catch_14
    :goto_23
    add-int v13, v24, v23

    .line 137
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v0, v14, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v15, v13, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_1f

    :goto_24
    move-object v12, v5

    goto :goto_25

    :cond_23
    move/from16 v24, v13

    move v14, v15

    move-object/from16 v5, v26

    move-object v15, v11

    move-object v11, v10

    .line 138
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 139
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v8, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 140
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    sget-object v8, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    move-object/from16 v1, p0

    move-object v3, v0

    move-object/from16 v4, v22

    move-object v12, v5

    move-object v5, v6

    move-object v6, v8

    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    move-result-object v0

    .line 141
    invoke-interface {v10, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int v13, v24, v23

    .line 142
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;

    invoke-direct {v1, v14, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$FileToAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v15, v13, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 143
    invoke-virtual {v11, v14, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v1, v14, 0x1

    :goto_25
    add-int/lit8 v2, v23, 0x1

    move-object v3, v11

    move-object v4, v15

    move-object/from16 v5, v17

    move-object/from16 v14, v19

    move-object/from16 v10, v20

    move/from16 v11, v21

    move/from16 v13, v24

    move/from16 v6, v28

    const/4 v8, 0x0

    move-object v15, v12

    goto/16 :goto_1

    :cond_24
    move-object v15, v4

    move-object/from16 v20, v10

    move/from16 v21, v11

    move-object v11, v3

    .line 144
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-direct {v0, v15, v11}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    if-eqz v21, :cond_25

    .line 145
    iget-object v1, v7, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mAudioCache:Landroid/util/LruCache;

    move-object/from16 v3, v20

    invoke-virtual {v1, v3, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_25
    return-object v0
.end method

.method public loadFileList(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Query;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Query;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;",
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
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Query;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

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
    const-string v2, "meta_fs_id"

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/cloudpan189/core/Cloud189Client;->getInstance()Lcom/auraudio/cloudpan189/core/Cloud189Client;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-static {}, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->get()Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v3, p1}, Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;->setFolderId(Ljava/lang/String;)Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    const/4 v4, 0x0

    .line 47
    invoke-virtual {v2, v4, v3}, Lcom/auraudio/cloudpan189/core/Cloud189Client;->listFiles(Ljava/lang/String;Lcom/auraudio/cloudpan189/entity/request/ListFilesParams;)Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    iget-object v3, v2, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;->status:Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;

    .line 52
    .line 53
    iget v3, v3, Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;->errorCode:I

    .line 54
    .line 55
    if-nez v3, :cond_1

    .line 56
    .line 57
    iget-object v0, v2, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;->list:Ljava/util/List;

    .line 58
    .line 59
    invoke-direct {p0, v0, v3, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->resolveFileList(Ljava/util/List;ILjava/lang/String;)Ljava/util/Map;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->mFileCache:Landroid/util/LruCache;

    .line 64
    .line 65
    invoke-virtual {v1, p1, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    :cond_1
    return-object v0
.end method
