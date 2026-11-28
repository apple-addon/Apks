.class public final Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000c\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0016\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0007J\u0016\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0018J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J&\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007J.\u0010!\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0014J\u0018\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0005J\u0010\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0007J\u0010\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010\'\u001a\u00020(J$\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+2\u0008\u0010,\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010-\u001a\u0004\u0018\u00010(2\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J\u0012\u0010.\u001a\u0004\u0018\u00010$2\u0006\u0010/\u001a\u00020\u0005H\u0007J\u000e\u00100\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u0005J\u0018\u00101\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u00102\u001a\u00020+H\u0007J\u000e\u00101\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u0005J\u000e\u00103\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u0005J \u00104\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u00105\u001a\u00020+2\u0008\u00106\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00067"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "FULLY_DOWNLOADED",
        "",
        "FILE_MP4_EXTENSION",
        "FILE_INFO_EXTENSION",
        "instance",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;",
        "initialize",
        "",
        "context",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "listener",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;",
        "release",
        "removeAsset",
        "",
        "playbackStoreId",
        "flavor",
        "getHlsAssetData",
        "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;",
        "setHlsAssetData",
        "assetData",
        "isAssetCached",
        "hasFullHlsAsset",
        "isHlsChunkCached",
        "fileName",
        "byteStart",
        "byteEnd",
        "setHlsChunkCached",
        "reset",
        "getHlsAssetFile",
        "Ljava/io/File;",
        "getHlsAssetName",
        "addAssetInfo",
        "assetInfo",
        "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "getAssetInfo",
        "protectionType",
        "",
        "minimumFlavorType",
        "getHlsAssetInfo",
        "getAssetFile",
        "key",
        "setAssetFullyCached",
        "hasFullAsset",
        "endpointType",
        "invalidateCache",
        "getCacheKey",
        "assetProtectionType",
        "assetFlavor",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final addAssetInfo(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "assetInfo"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->addEntry(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getAssetFile(Ljava/lang/String;)Ljava/io/File;
    .locals 0

    .line 1
    const-string p0, "key"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->getAssetFile(Ljava/lang/String;)Ljava/io/File;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getAssetInfo(JILjava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->getAssetInfo(JILjava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public final getCacheKey(JILjava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cacheKey(JILjava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, "cacheKey(...)"

    .line 6
    .line 7
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final getHlsAssetData(J)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;
    .locals 10

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaHlsAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->getAssetData(J)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p0

    .line 21
    :cond_1
    :goto_0
    new-instance v0, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 22
    .line 23
    const/16 v8, 0x7f

    .line 24
    .line 25
    const/4 v9, 0x0

    .line 26
    const/4 v1, 0x0

    .line 27
    const/4 v2, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v7, 0x0

    .line 33
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public final getHlsAssetFile(JLjava/lang/String;)Ljava/io/File;
    .locals 0

    .line 1
    const-string p0, "fileName"

    .line 2
    .line 3
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaHlsAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->getAssetFile(JLjava/lang/String;)Ljava/io/File;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getHlsAssetInfo(J)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 12

    .line 1
    const/4 v1, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->getHlsAssetData(J)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->isValid()Z

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->isValid()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    new-instance v3, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->getAdamIdLong()J

    .line 21
    .line 22
    .line 23
    move-result-wide v6

    .line 24
    const-string v8, "HLS"

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->getEndpointType()I

    .line 27
    .line 28
    .line 29
    move-result v9

    .line 30
    sget-object v11, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->HLS_FAST_PATH:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 31
    .line 32
    const/4 v10, 0x7

    .line 33
    move-wide v4, p1

    .line 34
    invoke-direct/range {v3 .. v11}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->getKeyCertUrl()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v3, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyCertUrl(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->getKeyServerUrl()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {v3, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyServerUrl(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->getKeyServerProtocolType()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v3, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyServerProtocolType(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->getManifest()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {v3, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v4, v5}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->getHlsAssetName(J)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {v3, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setAssetDownloadName(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getAssetDownloadName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    if-nez p0, :cond_0

    .line 77
    .line 78
    return-object v1

    .line 79
    :cond_0
    return-object v3

    .line 80
    :catch_0
    move-exception v0

    .line 81
    move-object p0, v0

    .line 82
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    :cond_1
    return-object v1
.end method

.method public final getHlsAssetName(J)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaHlsAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->getAssetName(J)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public final hasFullAsset(JI)Z
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isFullyCached(JI)Z

    move-result p0

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public final hasFullAsset(Ljava/lang/String;)Z
    .locals 0

    const-string p0, "key"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isFullyCached(Ljava/lang/String;)Z

    move-result p0

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public final hasFullHlsAsset(J)Z
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaHlsAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->hasFullyCachedAsset(J)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final initialize(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "listener"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    monitor-enter p0

    .line 19
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    new-instance v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 26
    .line 27
    invoke-direct {v0, p1, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$setInstance$cp(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    monitor-exit p0

    .line 39
    return-void

    .line 40
    :goto_1
    monitor-exit p0

    .line 41
    throw p1
.end method

.method public final invalidateCache(Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p0, "key"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->invalidateCache(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final isAssetCached(J)Z
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getCacheControl$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->hasAsset(J)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final isHlsChunkCached(JLjava/lang/String;JJ)Z
    .locals 8

    .line 1
    const-string p0, "fileName"

    .line 2
    .line 3
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaHlsAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    move-wide v1, p1

    .line 19
    move-object v3, p3

    .line 20
    move-wide v4, p4

    .line 21
    move-wide v6, p6

    .line 22
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->isChunkCached(JLjava/lang/String;JJ)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public final release()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaHlsAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->cancelScanAsset()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cancelScanAsset()V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const/4 v0, 0x0

    .line 36
    if-eqz p0, :cond_2

    .line 37
    .line 38
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getScanJob$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)LNj/r0;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    invoke-interface {p0, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    new-instance p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion$release$1;

    .line 48
    .line 49
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion$release$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 50
    .line 51
    .line 52
    invoke-static {p0}, LNj/g;->e(Loi/p;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-eqz p0, :cond_3

    .line 60
    .line 61
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$setScanJob$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;LNj/r0;)V

    .line 62
    .line 63
    .line 64
    :cond_3
    return-void
.end method

.method public final removeAsset(J)Z
    .locals 4

    .line 4
    sget-object v0, Lcom/apple/android/music/playback/model/MediaAssetFlavorType;->AUDIO_FLAVORS_SORTED:[Ljava/lang/String;

    invoke-static {v0}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    move-result-object v0

    const/4 v1, 0x1

    :goto_0
    move v2, v1

    :goto_1
    invoke-virtual {v0}, Lkotlin/jvm/internal/b;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v0}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-eqz v2, :cond_0

    .line 5
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-virtual {p0, p1, p2, v3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->removeAsset(JLjava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    return v2
.end method

.method public final removeAsset(JLjava/lang/String;)Z
    .locals 1

    const-string p0, "flavor"

    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    const-string p0, "HLS"

    invoke-virtual {p3, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    const/4 v0, 0x0

    if-eqz p0, :cond_1

    .line 2
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaHlsAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->evict(J)Z

    move-result p0

    return p0

    :cond_0
    return v0

    .line 3
    :cond_1
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    move-result-object p0

    if-eqz p0, :cond_2

    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    move-result-object p0

    if-eqz p0, :cond_2

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->removeFlavorCached(JLjava/lang/String;)Z

    move-result p0

    return p0

    :cond_2
    return v0
.end method

.method public final setAssetFullyCached(Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p0, "key"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->setFullyCached(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final setHlsAssetData(JLcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;)V
    .locals 0

    .line 1
    const-string p0, "assetData"

    .line 2
    .line 3
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaHlsAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->setAssetData(JLcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final setHlsChunkCached(JLjava/lang/String;JJZ)V
    .locals 9

    .line 1
    const-string p0, "fileName"

    .line 2
    .line 3
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getInstance$cp()Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaHlsAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    move-wide v1, p1

    .line 19
    move-object v3, p3

    .line 20
    move-wide v4, p4

    .line 21
    move-wide v6, p6

    .line 22
    move/from16 v8, p8

    .line 23
    .line 24
    invoke-virtual/range {v0 .. v8}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->setChunkCached(JLjava/lang/String;JJZ)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method
