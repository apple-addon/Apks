.class public final Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;,
        Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0018\u0000 -2\u00020\u0001:\u0002-.B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\nJ \u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001b2\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u0015J\u0010\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0016\u0010!\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u001bJ\u0010\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0013H\u0002J\u0010\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001bH\u0002J\u0018\u0010\'\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u000eJ\u0008\u0010*\u001a\u00020\u0013H\u0002J\u001a\u0010+\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0008\u0010\"\u001a\u0004\u0018\u00010\u001bH\u0002J\u0008\u0010,\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0008\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006/"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;",
        "playerContext",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "<init>",
        "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V",
        "listener",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;",
        "lruCache",
        "Landroid/util/LruCache;",
        "",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;",
        "cachedIds",
        "",
        "",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "setListener",
        "",
        "getMaxSize",
        "",
        "isCacheable",
        "",
        "touch",
        "key",
        "put",
        "uri",
        "assetFile",
        "Ljava/io/File;",
        "isScan",
        "addAssetIdToCache",
        "mediaAssetInfo",
        "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "removeAssetIdFromCache",
        "remove",
        "value",
        "createLRUCacheIfNeeded",
        "maxCacheSize",
        "parseMediaAssetInfoFromFile",
        "file",
        "isFullyCached",
        "hasAsset",
        "id",
        "getCacheSizeInKBFromContext",
        "getLruCacheDebugInfo",
        "onAssetCacheSizeChanged",
        "Companion",
        "CacheAsset",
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


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$Companion;

.field private static final TAG:Ljava/lang/String; = "MediaAssetCacheControl"

.field private static final bytesToKiloByte:I = 0x400


# instance fields
.field private cachedIds:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Ljava/util/concurrent/atomic/AtomicInteger;",
            ">;"
        }
    .end annotation
.end field

.field private listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

.field private lruCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;",
            ">;"
        }
    .end annotation
.end field

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V
    .locals 1

    .line 1
    const-string v0, "playerContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 10
    .line 11
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->cachedIds:Ljava/util/Map;

    .line 17
    .line 18
    invoke-interface {p1, p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->addListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->getCacheSizeInKBFromContext()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getAssetCacheSize()J

    .line 26
    .line 27
    .line 28
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->createLRUCacheIfNeeded(I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static final synthetic access$getListener$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;)Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$parseMediaAssetInfoFromFile(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;Ljava/io/File;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->parseMediaAssetInfoFromFile(Ljava/io/File;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$removeAssetIdFromCache(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;Lcom/apple/android/music/playback/model/MediaAssetInfo;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->removeAssetIdFromCache(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final declared-synchronized addAssetIdToCache(Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->cachedIds:Ljava/util/Map;

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    .line 5
    .line 6
    .line 7
    move-result-wide v1

    .line 8
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->cachedIds:Ljava/util/Map;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    .line 21
    .line 22
    .line 23
    move-result-wide v1

    .line 24
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 29
    .line 30
    invoke-direct {v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->cachedIds:Ljava/util/Map;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    .line 42
    .line 43
    .line 44
    move-result-wide v1

    .line 45
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 54
    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    :cond_1
    monitor-exit p0

    .line 61
    return-void

    .line 62
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    throw p1
.end method

.method private final createLRUCacheIfNeeded(I)V
    .locals 1

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$createLRUCacheIfNeeded$1;

    .line 4
    .line 5
    invoke-direct {v0, p1, p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$createLRUCacheIfNeeded$1;-><init>(ILcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private final getCacheSizeInKBFromContext()I
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getAssetCacheSize()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const/16 p0, 0x400

    .line 8
    .line 9
    int-to-long v2, p0

    .line 10
    div-long/2addr v0, v2

    .line 11
    long-to-int p0, v0

    .line 12
    if-gez p0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    :cond_0
    return p0
.end method

.method private final getLruCacheDebugInfo(Ljava/lang/String;Ljava/io/File;)Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/util/LruCache;->maxSize()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v1

    .line 16
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v2}, Landroid/util/LruCache;->size()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object v2, v1

    .line 30
    :goto_1
    iget-object v3, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 31
    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    invoke-virtual {v3}, Landroid/util/LruCache;->createCount()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move-object v3, v1

    .line 44
    :goto_2
    iget-object v4, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 45
    .line 46
    if-eqz v4, :cond_3

    .line 47
    .line 48
    invoke-virtual {v4}, Landroid/util/LruCache;->evictionCount()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    move-object v4, v1

    .line 58
    :goto_3
    iget-object v5, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 59
    .line 60
    if-eqz v5, :cond_4

    .line 61
    .line 62
    invoke-virtual {v5}, Landroid/util/LruCache;->putCount()I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    goto :goto_4

    .line 71
    :cond_4
    move-object v5, v1

    .line 72
    :goto_4
    iget-object v6, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 73
    .line 74
    if-eqz v6, :cond_5

    .line 75
    .line 76
    invoke-virtual {v6}, Landroid/util/LruCache;->hitCount()I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    goto :goto_5

    .line 85
    :cond_5
    move-object v6, v1

    .line 86
    :goto_5
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 87
    .line 88
    if-eqz p0, :cond_6

    .line 89
    .line 90
    invoke-virtual {p0}, Landroid/util/LruCache;->missCount()I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    :cond_6
    new-instance p0, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string v7, "maxSizeInKB = "

    .line 101
    .line 102
    invoke-direct {p0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v0, " currentSizeInKB = "

    .line 109
    .line 110
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v0, " key = "

    .line 117
    .line 118
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string p1, " file = "

    .line 125
    .line 126
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string p1, " createCount = "

    .line 133
    .line 134
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string p1, " evictionCount = "

    .line 141
    .line 142
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string p1, " putCount = "

    .line 149
    .line 150
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string p1, " hitCount = "

    .line 157
    .line 158
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    const-string p1, " missCount = "

    .line 165
    .line 166
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    return-object p0
.end method

.method private final isFullyCached(Lcom/apple/android/music/playback/model/MediaAssetInfo;Ljava/io/File;)Z
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;->isFullyCachedAsset(Lcom/apple/android/music/playback/model/MediaAssetInfo;Ljava/io/File;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method private final parseMediaAssetInfoFromFile(Ljava/io/File;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 9

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    new-instance p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>()V

    .line 13
    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "getPath(...)"

    .line 21
    .line 22
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget-object v1, Ljava/io/File;->separator:Ljava/lang/String;

    .line 26
    .line 27
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 28
    .line 29
    const-string v3, "ROOT"

    .line 30
    .line 31
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v3, "HLS"

    .line 35
    .line 36
    invoke-virtual {v3, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const-string v3, "toLowerCase(...)"

    .line 41
    .line 42
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    new-instance v3, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const/4 v2, 0x0

    .line 64
    invoke-static {v0, v1, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    sget-object p1, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->Companion:Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;

    .line 71
    .line 72
    new-instance v0, Ljava/io/File;

    .line 73
    .line 74
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;->deserializing(Ljava/io/File;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    new-instance v0, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->getPlaybackStoreId()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {p1}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-eqz p1, :cond_1

    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 94
    .line 95
    .line 96
    move-result-wide v1

    .line 97
    goto :goto_0

    .line 98
    :cond_1
    const-wide/16 v1, 0x0

    .line 99
    .line 100
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->getAdamIdLong()J

    .line 101
    .line 102
    .line 103
    move-result-wide v3

    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->getEndpointType()I

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    sget-object v8, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->UNKNOWN:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 109
    .line 110
    const-string v5, "HLS"

    .line 111
    .line 112
    const/4 v7, 0x1

    .line 113
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 114
    .line 115
    .line 116
    return-object v0

    .line 117
    :cond_2
    new-instance v0, Ljava/io/File;

    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    const-string v1, "getName(...)"

    .line 124
    .line 125
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    const-string v1, "."

    .line 129
    .line 130
    invoke-static {p1, v1}, LGj/A;->i0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    const-string v1, ".nfo"

    .line 135
    .line 136
    invoke-virtual {p1, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-direct {v0, p0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    new-instance p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 144
    .line 145
    invoke-direct {p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>()V

    .line 146
    .line 147
    .line 148
    :try_start_0
    new-instance p1, Ljava/io/FileInputStream;

    .line 149
    .line 150
    invoke-direct {p1, v0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->readFromInputStream(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 154
    .line 155
    .line 156
    :catch_0
    return-object p0
.end method

.method public static synthetic put$default(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;Ljava/lang/String;Ljava/io/File;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->put(Ljava/lang/String;Ljava/io/File;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final declared-synchronized removeAssetIdFromCache(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Z
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->cachedIds:Ljava/util/Map;

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    .line 5
    .line 6
    .line 7
    move-result-wide v1

    .line 8
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    monitor-exit p0

    .line 22
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_2

    .line 26
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->cachedIds:Ljava/util/Map;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v0, 0x0

    .line 54
    :goto_0
    if-nez v0, :cond_2

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_3

    .line 62
    .line 63
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->cachedIds:Ljava/util/Map;

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    .line 66
    .line 67
    .line 68
    move-result-wide v1

    .line 69
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    .line 75
    .line 76
    :cond_3
    :goto_1
    monitor-exit p0

    .line 77
    const/4 p0, 0x1

    .line 78
    return p0

    .line 79
    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    throw p1
.end method


# virtual methods
.method public final getMaxSize()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/util/LruCache;->maxSize()I

    .line 7
    .line 8
    .line 9
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    monitor-exit p0

    .line 15
    return v0

    .line 16
    :goto_1
    monitor-exit p0

    .line 17
    throw v0
.end method

.method public final hasAsset(J)Z
    .locals 0

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->cachedIds:Ljava/util/Map;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final isCacheable()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->getMaxSize()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-lez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public onAssetCacheSizeChanged()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->getCacheSizeInKBFromContext()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    if-lez v0, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->createLRUCacheIfNeeded(I)V

    .line 13
    .line 14
    .line 15
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    if-nez v0, :cond_3

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/util/LruCache;->evictAll()V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;->onCacheDisabled()V

    .line 32
    .line 33
    .line 34
    :cond_2
    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 36
    .line 37
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->getMaxSize()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eq v0, v1, :cond_4

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->getMaxSize()I

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 50
    .line 51
    if-eqz v1, :cond_5

    .line 52
    .line 53
    invoke-virtual {v1, v0}, Landroid/util/LruCache;->resize(I)V

    .line 54
    .line 55
    .line 56
    :cond_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    :cond_5
    :goto_0
    monitor-exit p0

    .line 59
    return-void

    .line 60
    :goto_1
    monitor-exit p0

    .line 61
    throw v0
.end method

.method public final put(Ljava/lang/String;Ljava/io/File;Z)V
    .locals 7

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "assetFile"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil$Companion;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil$Companion;->isInfoFile(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_5

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil$Companion;->isHlsManifestFile(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_5

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->isCacheable()Z

    .line 27
    .line 28
    .line 29
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    if-eqz v0, :cond_5

    .line 31
    .line 32
    const/16 v0, 0x400

    .line 33
    .line 34
    :try_start_1
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 35
    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    invoke-virtual {v1}, Landroid/util/LruCache;->size()I

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto/16 :goto_3

    .line 44
    .line 45
    :catch_0
    move-exception p3

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 48
    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    new-instance v2, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;

    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/io/File;->length()J

    .line 54
    .line 55
    .line 56
    move-result-wide v3

    .line 57
    int-to-long v5, v0

    .line 58
    div-long/2addr v3, v5

    .line 59
    invoke-direct {v2, v3, v4, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;-><init>(JLjava/io/File;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, p1, v2}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;

    .line 67
    .line 68
    :cond_1
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2}, Ljava/io/File;->length()J

    .line 72
    .line 73
    .line 74
    move-result-wide v1

    .line 75
    int-to-long v3, v0

    .line 76
    div-long/2addr v1, v3

    .line 77
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 78
    .line 79
    if-eqz v1, :cond_2

    .line 80
    .line 81
    invoke-virtual {v1}, Landroid/util/LruCache;->size()I

    .line 82
    .line 83
    .line 84
    :cond_2
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->parseMediaAssetInfoFromFile(Ljava/io/File;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-direct {p0, v1, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->isFullyCached(Lcom/apple/android/music/playback/model/MediaAssetInfo;Ljava/io/File;)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_5

    .line 93
    .line 94
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->addAssetIdToCache(Lcom/apple/android/music/playback/model/MediaAssetInfo;)V

    .line 95
    .line 96
    .line 97
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->getLruCacheDebugInfo(Ljava/lang/String;Ljava/io/File;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getEndpointType()I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-eqz v2, :cond_5

    .line 108
    .line 109
    iget-object v2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    .line 110
    .line 111
    if-eqz v2, :cond_3

    .line 112
    .line 113
    invoke-interface {v2, v1, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;->getCachedAssetAudioQuality(Lcom/apple/android/music/playback/model/MediaAssetInfo;Ljava/io/File;)Lcom/apple/android/music/playback/model/AudioQuality;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    if-nez v2, :cond_4

    .line 118
    .line 119
    :cond_3
    sget-object v2, Lcom/apple/android/music/playback/model/AudioQuality;->NONE:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 120
    .line 121
    :cond_4
    iget-object v3, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    .line 122
    .line 123
    if-eqz v3, :cond_5

    .line 124
    .line 125
    const/4 v4, 0x1

    .line 126
    invoke-interface {v3, v1, v2, v4, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;->onMediaAssetCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetInfo;Lcom/apple/android/music/playback/model/AudioQuality;ZZ)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 127
    .line 128
    .line 129
    goto :goto_2

    .line 130
    :goto_1
    :try_start_2
    invoke-virtual {p2}, Ljava/io/File;->length()J

    .line 131
    .line 132
    .line 133
    move-result-wide v1

    .line 134
    int-to-long v3, v0

    .line 135
    div-long/2addr v1, v3

    .line 136
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 137
    .line 138
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->getLruCacheDebugInfo(Ljava/lang/String;Ljava/io/File;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    new-instance p2, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    const-string v3, ".message; extra info: fileSizeInKB = "

    .line 151
    .line 152
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p2, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string v1, " "

    .line 159
    .line 160
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-direct {v0, p1, p3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 171
    .line 172
    .line 173
    throw v0

    .line 174
    :cond_5
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 175
    .line 176
    monitor-exit p0

    .line 177
    return-void

    .line 178
    :goto_3
    monitor-exit p0

    .line 179
    throw p1
.end method

.method public final remove(Ljava/lang/String;Ljava/io/File;)V
    .locals 4

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil$Companion;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil$Companion;->isInfoFile(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_2

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil$Companion;->isHlsManifestFile(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->isCacheable()Z

    .line 27
    .line 28
    .line 29
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    :try_start_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/util/LruCache;->size()I

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_3

    .line 42
    :catch_0
    move-exception p2

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-virtual {v0, p1}, Landroid/util/LruCache;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;

    .line 53
    .line 54
    :cond_1
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2}, Ljava/io/File;->length()J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    const/16 p2, 0x400

    .line 62
    .line 63
    int-to-long v2, p2

    .line 64
    div-long/2addr v0, v2

    .line 65
    iget-object p2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 66
    .line 67
    if-eqz p2, :cond_2

    .line 68
    .line 69
    invoke-virtual {p2}, Landroid/util/LruCache;->size()I
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :goto_1
    :try_start_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 74
    .line 75
    const/4 v1, 0x0

    .line 76
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->getLruCacheDebugInfo(Ljava/lang/String;Ljava/io/File;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    new-instance v1, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v2, ".message; extra info: "

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-direct {v0, p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    throw v0

    .line 104
    :cond_2
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 105
    .line 106
    monitor-exit p0

    .line 107
    return-void

    .line 108
    :goto_3
    monitor-exit p0

    .line 109
    throw p1
.end method

.method public final setListener(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->listener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    .line 7
    .line 8
    return-void
.end method

.method public final touch(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    sget-object v0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil$Companion;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil$Companion;->isInfoFile(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheUtil$Companion;->isHlsManifestFile(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->isCacheable()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->getLruCacheDebugInfo(Ljava/lang/String;Ljava/io/File;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    :try_start_1
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->lruCache:Landroid/util/LruCache;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v1, p1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_1

    .line 45
    :catch_0
    move-exception p1

    .line 46
    :try_start_2
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    new-instance v2, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v3, ".message; extra info: "

    .line 57
    .line 58
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-direct {v1, v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    throw v1

    .line 72
    :cond_0
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 73
    .line 74
    monitor-exit p0

    .line 75
    return-void

    .line 76
    :goto_1
    monitor-exit p0

    .line 77
    throw p1
.end method
