.class final Lcom/apple/android/music/playback/player/cache/MediaAssetCache;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/cache/MediaAssetCache$InfoFilenameFilter;,
        Lcom/apple/android/music/playback/player/cache/MediaAssetCache$FileModifiedTimeComparator;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "MediaAssetCache"

.field private static final protectionTypes:[I


# instance fields
.field private final assetFiles:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field private volatile cancelScanAsset:Z

.field private final infoFiles:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field private listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

.field private final mediaPlayerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->protectionTypes:[I

    .line 8
    .line 9
    return-void

    .line 10
    nop

    .line 11
    :array_0
    .array-data 4
        0x1
        0x2
        0x3
        0x4
        0x5
        0x6
        0x7
    .end array-data
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->mediaPlayerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 5
    .line 6
    new-instance p1, LF/a;

    .line 7
    .line 8
    invoke-direct {p1}, LF/a;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->infoFiles:Ljava/util/Map;

    .line 16
    .line 17
    new-instance p1, LF/a;

    .line 18
    .line 19
    invoke-direct {p1}, LF/a;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->assetFiles:Ljava/util/Map;

    .line 27
    .line 28
    return-void
.end method

.method public static cacheKey(JILjava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, "_"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static cacheKey(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    move-result-wide v0

    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getProtectionType()I

    move-result v2

    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFlavor()Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, v1, v2, p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cacheKey(JILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private deleteFlavorCached(JILjava/lang/String;)Z
    .locals 6

    .line 1
    invoke-static {p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cacheKey(JILjava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->infoFiles:Ljava/util/Map;

    .line 6
    .line 7
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Ljava/io/File;

    .line 12
    .line 13
    const/4 p3, 0x0

    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    return p3

    .line 17
    :cond_0
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->readAssetInfo(Ljava/io/File;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    const/4 v0, 0x1

    .line 22
    const-wide/16 v1, 0x0

    .line 23
    .line 24
    if-eqz p4, :cond_3

    .line 25
    .line 26
    invoke-static {p4}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cacheKey(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p4

    .line 30
    iget-object v3, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->assetFiles:Ljava/util/Map;

    .line 31
    .line 32
    invoke-interface {v3, p4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Ljava/io/File;

    .line 37
    .line 38
    if-eqz v3, :cond_2

    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/io/File;->length()J

    .line 41
    .line 42
    .line 43
    move-result-wide v4

    .line 44
    cmp-long v4, v4, v1

    .line 45
    .line 46
    if-lez v4, :cond_2

    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_2

    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    iget-object p3, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    .line 58
    .line 59
    if-eqz p3, :cond_1

    .line 60
    .line 61
    invoke-interface {p3, p1, v3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;->remove(Ljava/lang/String;Ljava/io/File;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    move p3, v0

    .line 65
    :cond_2
    iget-object v3, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->assetFiles:Ljava/util/Map;

    .line 66
    .line 67
    invoke-interface {v3, p4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    :cond_3
    invoke-virtual {p2}, Ljava/io/File;->length()J

    .line 71
    .line 72
    .line 73
    move-result-wide v3

    .line 74
    cmp-long p4, v3, v1

    .line 75
    .line 76
    if-lez p4, :cond_4

    .line 77
    .line 78
    invoke-virtual {p2}, Ljava/io/File;->delete()Z

    .line 79
    .line 80
    .line 81
    move-result p4

    .line 82
    if-eqz p4, :cond_4

    .line 83
    .line 84
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_4
    move v0, p3

    .line 89
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->infoFiles:Ljava/util/Map;

    .line 90
    .line 91
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    return v0
.end method

.method private static indexOfFlavor([Ljava/lang/String;Ljava/lang/String;)I
    .locals 3

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_1

    .line 4
    .line 5
    aget-object v2, p0, v1

    .line 6
    .line 7
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    array-length p0, p0

    .line 18
    add-int/lit8 p0, p0, -0x1

    .line 19
    .line 20
    return p0
.end method

.method private isAnyFlavorCached(JI[Ljava/lang/String;)Z
    .locals 4

    .line 1
    array-length v0, p4

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v2, v0, :cond_1

    .line 5
    .line 6
    aget-object v3, p4, v2

    .line 7
    .line 8
    invoke-static {p1, p2, p3, v3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cacheKey(JILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {p0, v3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isFullyCached(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return v1
.end method

.method private isAssetFullyCached(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->assetFiles:Ljava/util/Map;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cacheKey(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/io/File;

    .line 16
    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/io/File;->length()J

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFileSize()J

    .line 24
    .line 25
    .line 26
    move-result-wide p0

    .line 27
    cmp-long p0, v1, p0

    .line 28
    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_1
    return v0
.end method

.method private isNotCacheable()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->mediaPlayerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isAssetCacheEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    .line 12
    .line 13
    if-eqz p0, :cond_2

    .line 14
    .line 15
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;->isCacheAvailable()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_2
    :goto_0
    return v1
.end method

.method private readAssetInfo(Ljava/io/File;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    new-instance v0, Ljava/io/FileInputStream;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->readFromInputStream(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :catch_0
    const/4 p0, 0x0

    .line 16
    return-object p0
.end method

.method private saveAssetInfo(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cacheKey(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getType()Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD_WITH_MINISINF:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 10
    .line 11
    if-eq v1, v2, :cond_4

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getType()Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->CACHE_WITH_MINISINF:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 18
    .line 19
    if-ne v1, v2, :cond_0

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->mediaPlayerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 23
    .line 24
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getAssetCacheDirectory()Ljava/io/File;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const/4 v1, 0x0

    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    return-object v1

    .line 32
    :cond_1
    new-instance v2, Ljava/io/File;

    .line 33
    .line 34
    const-string v3, ".nfo"

    .line 35
    .line 36
    invoke-static {v0, v3}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-direct {v2, p0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :try_start_0
    new-instance p0, Ljava/io/FileOutputStream;

    .line 44
    .line 45
    invoke-direct {p0, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 46
    .line 47
    .line 48
    :try_start_1
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->writeToOutputStream(Ljava/io/OutputStream;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    .line 50
    .line 51
    :try_start_2
    invoke-virtual {p0}, Ljava/io/FileOutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_4

    .line 52
    .line 53
    .line 54
    return-object v0

    .line 55
    :catchall_0
    move-exception p1

    .line 56
    move-object v1, p0

    .line 57
    goto :goto_0

    .line 58
    :catchall_1
    move-exception p1

    .line 59
    goto :goto_0

    .line 60
    :catch_0
    move-object p0, v1

    .line 61
    goto :goto_1

    .line 62
    :goto_0
    if-eqz v1, :cond_2

    .line 63
    .line 64
    :try_start_3
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 65
    .line 66
    .line 67
    :catch_1
    :cond_2
    throw p1

    .line 68
    :catch_2
    :goto_1
    if-eqz p0, :cond_3

    .line 69
    .line 70
    :try_start_4
    invoke-virtual {p0}, Ljava/io/FileOutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 71
    .line 72
    .line 73
    :catch_3
    :cond_3
    return-object v1

    .line 74
    :catch_4
    :cond_4
    :goto_2
    return-object v0
.end method


# virtual methods
.method public declared-synchronized addEntry(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;
    .locals 7

    .line 1
    const-string v0, ".nfo"

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isNotCacheable()Z

    .line 5
    .line 6
    .line 7
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-object v2

    .line 13
    :cond_0
    :try_start_1
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->mediaPlayerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 14
    .line 15
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getAssetCacheDirectory()Ljava/io/File;

    .line 16
    .line 17
    .line 18
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-object v2

    .line 23
    :cond_1
    :try_start_2
    iget-object v2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->infoFiles:Ljava/util/Map;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cacheKey(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Ljava/io/File;

    .line 34
    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->readAssetInfo(Ljava/io/File;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {v2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFileSize()J

    .line 44
    .line 45
    .line 46
    move-result-wide v3

    .line 47
    const-wide/16 v5, -0x1

    .line 48
    .line 49
    cmp-long v3, v3, v5

    .line 50
    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFileSize()J

    .line 54
    .line 55
    .line 56
    move-result-wide v3

    .line 57
    cmp-long v3, v3, v5

    .line 58
    .line 59
    if-nez v3, :cond_2

    .line 60
    .line 61
    invoke-virtual {v2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFileSize()J

    .line 62
    .line 63
    .line 64
    move-result-wide v2

    .line 65
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setFileSize(J)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :catchall_0
    move-exception p1

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    :goto_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->saveAssetInfo(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    if-eqz v2, :cond_3

    .line 76
    .line 77
    iget-object v3, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->infoFiles:Ljava/util/Map;

    .line 78
    .line 79
    new-instance v4, Ljava/io/File;

    .line 80
    .line 81
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-direct {v4, v1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v3, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->assetFiles:Ljava/util/Map;

    .line 92
    .line 93
    new-instance v3, Ljava/io/File;

    .line 94
    .line 95
    new-instance v4, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFileExtension()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-direct {v3, v1, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 118
    .line 119
    .line 120
    :cond_3
    monitor-exit p0

    .line 121
    return-object v2

    .line 122
    :goto_1
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 123
    throw p1
.end method

.method public declared-synchronized cancelScanAsset()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cancelScanAsset:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 9
    throw v0
.end method

.method public declared-synchronized clearAssetInfo()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->infoFiles:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->assetFiles:Ljava/util/Map;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/Map;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    throw v0
.end method

.method public declared-synchronized getAssetFile(Ljava/lang/String;)Ljava/io/File;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isNotCacheable()Z

    .line 3
    .line 4
    .line 5
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->infoFiles:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/io/File;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->assetFiles:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/io/File;

    .line 26
    .line 27
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0, v1, v2}, Ljava/io/File;->setLastModified(J)Z

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1, v1, v2}, Ljava/io/File;->setLastModified(J)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    .line 43
    .line 44
    :cond_2
    monitor-exit p0

    .line 45
    return-object p1

    .line 46
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 47
    throw p1
.end method

.method public declared-synchronized getAssetInfo(JILjava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 3

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isNotCacheable()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 2
    monitor-exit p0

    return-object v1

    .line 3
    :cond_0
    :try_start_1
    sget-object v0, Lcom/apple/android/music/playback/model/MediaAssetFlavorType;->AUDIO_FLAVORS_SORTED:[Ljava/lang/String;

    .line 4
    invoke-static {v0, p4}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->indexOfFlavor([Ljava/lang/String;Ljava/lang/String;)I

    move-result p4

    const/4 v0, 0x0

    :goto_0
    if-gt v0, p4, :cond_2

    .line 5
    sget-object v2, Lcom/apple/android/music/playback/model/MediaAssetFlavorType;->AUDIO_FLAVORS_SORTED:[Ljava/lang/String;

    aget-object v2, v2, v0

    invoke-static {p1, p2, p3, v2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cacheKey(JILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 6
    invoke-virtual {p0, v2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->getAssetInfo(Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v2, :cond_1

    .line 7
    monitor-exit p0

    return-object v2

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 8
    :cond_2
    monitor-exit p0

    return-object v1

    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public declared-synchronized getAssetInfo(Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 3

    monitor-enter p0

    .line 9
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isNotCacheable()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 10
    monitor-exit p0

    return-object v1

    .line 11
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->infoFiles:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/File;

    if-eqz v0, :cond_1

    .line 12
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->readAssetInfo(Ljava/io/File;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    move-result-object v0

    .line 13
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isAssetFullyCached(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->getAssetFile(Ljava/lang/String;)Ljava/io/File;

    move-result-object p1

    invoke-static {p1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 16
    :cond_1
    monitor-exit p0

    return-object v1

    :goto_0
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public declared-synchronized invalidateCache(Ljava/lang/String;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isNotCacheable()Z

    .line 3
    .line 4
    .line 5
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    sget-object v0, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->INSTANCE:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->getAssetSize(Ljava/lang/String;)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    iget-object v2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->assetFiles:Ljava/util/Map;

    .line 17
    .line 18
    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Ljava/io/File;

    .line 23
    .line 24
    const-wide/16 v2, 0x0

    .line 25
    .line 26
    cmp-long v0, v0, v2

    .line 27
    .line 28
    if-gtz v0, :cond_1

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :goto_0
    monitor-exit p0

    .line 51
    return-void

    .line 52
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 53
    throw p1
.end method

.method public declared-synchronized isFullyCached(JI)Z
    .locals 5

    monitor-enter p0

    .line 10
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isNotCacheable()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 11
    monitor-exit p0

    return v1

    .line 12
    :cond_0
    :try_start_1
    sget-object v0, Lcom/apple/android/music/playback/model/MediaAssetFlavorType;->AUDIO_FLAVORS_SORTED:[Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v2, 0x6

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eq p3, v4, :cond_5

    if-eq p3, v3, :cond_2

    const/4 v2, 0x3

    if-eq p3, v2, :cond_1

    .line 13
    monitor-exit p0

    return v1

    .line 14
    :cond_1
    :try_start_2
    invoke-direct {p0, p1, p2, v2, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isAnyFlavorCached(JI[Ljava/lang/String;)Z

    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 15
    :cond_2
    :try_start_3
    invoke-direct {p0, p1, p2, v4, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isAnyFlavorCached(JI[Ljava/lang/String;)Z

    move-result p3

    if-nez p3, :cond_3

    .line 16
    invoke-direct {p0, p1, p2, v3, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isAnyFlavorCached(JI[Ljava/lang/String;)Z

    move-result p3

    if-nez p3, :cond_3

    .line 17
    invoke-direct {p0, p1, p2, v2, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isAnyFlavorCached(JI[Ljava/lang/String;)Z

    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz p1, :cond_4

    :cond_3
    move v1, v4

    .line 18
    :cond_4
    monitor-exit p0

    return v1

    .line 19
    :cond_5
    :try_start_4
    invoke-direct {p0, p1, p2, v3, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isAnyFlavorCached(JI[Ljava/lang/String;)Z

    move-result p3

    if-nez p3, :cond_6

    .line 20
    invoke-direct {p0, p1, p2, v2, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isAnyFlavorCached(JI[Ljava/lang/String;)Z

    move-result p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-eqz p1, :cond_7

    :cond_6
    move v1, v4

    .line 21
    :cond_7
    monitor-exit p0

    return v1

    :goto_0
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1
.end method

.method public declared-synchronized isFullyCached(Ljava/lang/String;)Z
    .locals 7

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isNotCacheable()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 2
    monitor-exit p0

    return v1

    .line 3
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->infoFiles:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/File;

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->readAssetInfo(Ljava/io/File;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isAssetFullyCached(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Z

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v0, :cond_1

    .line 6
    monitor-exit p0

    return v2

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 7
    :cond_1
    :try_start_2
    sget-object v0, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->INSTANCE:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->getAssetSize(Ljava/lang/String;)J

    move-result-wide v3

    .line 8
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->assetFiles:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/io/File;

    const-wide/16 v5, 0x0

    cmp-long v0, v3, v5

    if-lez v0, :cond_2

    if-eqz p1, :cond_2

    .line 9
    invoke-virtual {p1}, Ljava/io/File;->length()J

    move-result-wide v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    cmp-long p1, v5, v3

    if-nez p1, :cond_2

    move v1, v2

    :cond_2
    monitor-exit p0

    return v1

    :goto_0
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw p1
.end method

.method public declared-synchronized removeAsset(Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->assetFiles:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Ljava/io/File;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public declared-synchronized removeFlavorCached(JLjava/lang/String;)Z
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isNotCacheable()Z

    .line 3
    .line 4
    .line 5
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return v1

    .line 11
    :cond_0
    :try_start_1
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->protectionTypes:[I

    .line 12
    .line 13
    array-length v2, v0

    .line 14
    move v3, v1

    .line 15
    :goto_0
    if-ge v1, v2, :cond_1

    .line 16
    .line 17
    aget v4, v0, v1

    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v4, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->deleteFlavorCached(JILjava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    or-int/2addr v3, v4

    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    monitor-exit p0

    .line 30
    return v3

    .line 31
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 32
    throw p1
.end method

.method public declared-synchronized removeInfo(Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->infoFiles:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Ljava/io/File;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public declared-synchronized scanAssets()V
    .locals 12

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cancelScanAsset:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->mediaPlayerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getAssetCacheDirectory()Ljava/io/File;

    .line 11
    .line 12
    .line 13
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :cond_1
    :try_start_2
    new-instance v1, Lcom/apple/android/music/playback/player/cache/MediaAssetCache$InfoFilenameFilter;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v1, v2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache$InfoFilenameFilter;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 25
    .line 26
    .line 27
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    monitor-exit p0

    .line 31
    return-void

    .line 32
    :cond_2
    :try_start_3
    new-instance v3, Lcom/apple/android/music/playback/player/cache/MediaAssetCache$FileModifiedTimeComparator;

    .line 33
    .line 34
    invoke-direct {v3, v2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache$FileModifiedTimeComparator;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-static {v1, v3}, Ljava/util/Arrays;->sort([Ljava/lang/Object;Ljava/util/Comparator;)V

    .line 38
    .line 39
    .line 40
    array-length v3, v1

    .line 41
    :goto_0
    if-ge v2, v3, :cond_8

    .line 42
    .line 43
    aget-object v4, v1, v2

    .line 44
    .line 45
    iget-boolean v5, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cancelScanAsset:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 46
    .line 47
    if-eqz v5, :cond_3

    .line 48
    .line 49
    monitor-exit p0

    .line 50
    return-void

    .line 51
    :cond_3
    :try_start_4
    invoke-direct {p0, v4}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->readAssetInfo(Ljava/io/File;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    if-nez v5, :cond_4

    .line 56
    .line 57
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :catchall_0
    move-exception v0

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    invoke-static {v5}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cacheKey(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    new-instance v7, Ljava/io/File;

    .line 68
    .line 69
    new-instance v8, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v5}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFileExtension()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    invoke-direct {v7, v0, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFileSize()J

    .line 92
    .line 93
    .line 94
    move-result-wide v8

    .line 95
    const-wide/16 v10, -0x1

    .line 96
    .line 97
    cmp-long v5, v8, v10

    .line 98
    .line 99
    if-eqz v5, :cond_5

    .line 100
    .line 101
    iget-object v5, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->infoFiles:Ljava/util/Map;

    .line 102
    .line 103
    invoke-interface {v5, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    iget-object v4, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->assetFiles:Ljava/util/Map;

    .line 107
    .line 108
    invoke-interface {v4, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    iget-object v4, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    .line 112
    .line 113
    if-eqz v4, :cond_7

    .line 114
    .line 115
    const/4 v5, 0x1

    .line 116
    invoke-interface {v4, v6, v7, v5}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;->put(Ljava/lang/String;Ljava/io/File;Z)V

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_5
    invoke-virtual {v4}, Ljava/io/File;->delete()Z

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-nez v5, :cond_6

    .line 125
    .line 126
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    :cond_6
    invoke-virtual {v7}, Ljava/io/File;->delete()Z

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    if-nez v4, :cond_7

    .line 134
    .line 135
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 136
    .line 137
    .line 138
    :cond_7
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_8
    monitor-exit p0

    .line 142
    return-void

    .line 143
    :goto_2
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 144
    throw v0
.end method

.method public declared-synchronized setFullyCached(Ljava/lang/String;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isNotCacheable()Z

    .line 3
    .line 4
    .line 5
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->infoFiles:Ljava/util/Map;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/io/File;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    monitor-exit p0

    .line 21
    return-void

    .line 22
    :cond_1
    :try_start_2
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->assetFiles:Ljava/util/Map;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/io/File;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 29
    .line 30
    if-nez v1, :cond_2

    .line 31
    .line 32
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :cond_2
    :try_start_3
    invoke-virtual {v1}, Ljava/io/File;->length()J

    .line 35
    .line 36
    .line 37
    move-result-wide v2

    .line 38
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->readAssetInfo(Ljava/io/File;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    invoke-virtual {v0, v2, v3}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setFileSize(J)V

    .line 45
    .line 46
    .line 47
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->saveAssetInfo(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    .line 51
    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    invoke-interface {v0, p1, v1, v4}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;->put(Ljava/lang/String;Ljava/io/File;Z)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :catchall_0
    move-exception p1

    .line 60
    goto :goto_1

    .line 61
    :cond_3
    :goto_0
    sget-object v0, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->INSTANCE:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    .line 62
    .line 63
    invoke-virtual {v0, p1, v2, v3}, Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;->addAssetSize(Ljava/lang/String;J)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 64
    .line 65
    .line 66
    monitor-exit p0

    .line 67
    return-void

    .line 68
    :goto_1
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 69
    throw p1
.end method

.method public declared-synchronized setListener(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method
