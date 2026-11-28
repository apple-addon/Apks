.class public final Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/ThreadFactory;
.implements Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;


# static fields
.field private static final TAG:Ljava/lang/String; = "MediaAssetDownloadManager"

.field private static final THREAD_KEEP_ALIVE_TIME:J = 0x15f90L


# instance fields
.field private final downloadExecutorService:Ljava/util/concurrent/ExecutorService;

.field private final downloads:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;",
            ">;"
        }
    .end annotation
.end field

.field private final eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field private final taskFutures:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/concurrent/Future<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 5
    .line 6
    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 7
    .line 8
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    new-instance v6, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 11
    .line 12
    invoke-direct {v6}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x1

    .line 17
    const-wide/32 v3, 0x15f90

    .line 18
    .line 19
    .line 20
    move-object v7, p0

    .line 21
    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, v7, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->downloadExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 25
    .line 26
    new-instance p0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 27
    .line 28
    invoke-direct {p0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object p0, v7, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->taskFutures:Ljava/util/Map;

    .line 32
    .line 33
    new-instance p0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 34
    .line 35
    invoke-direct {p0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p0, v7, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->downloads:Ljava/util/Map;

    .line 39
    .line 40
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;)Ljava/util/concurrent/Future;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->lambda$stopDownload$0(Ljava/lang/String;)Ljava/util/concurrent/Future;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static synthetic lambda$stopDownload$0(Ljava/lang/String;)Ljava/util/concurrent/Future;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method private stopDownload(Ljava/lang/String;)V
    .locals 2

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->taskFutures:Ljava/util/Map;

    new-instance v1, Lcom/apple/android/music/playback/player/cache/a;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/concurrent/Future;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    .line 6
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->taskFutures:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->downloads:Ljava/util/Map;

    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method


# virtual methods
.method public newThread(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/Thread;

    .line 2
    .line 3
    const-string v0, "MediaAssetDownloadManager:Executor"

    .line 4
    .line 5
    invoke-direct {p0, p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public onDownloadCancelled(Lcom/google/android/exoplayer2/upstream/DataSpec;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    iget-object v1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onDownloadCancelled(Landroid/net/Uri;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->taskFutures:Ljava/util/Map;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->downloads:Ljava/util/Map;

    .line 16
    .line 17
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onDownloadCompleted(Lcom/google/android/exoplayer2/upstream/DataSpec;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    iget-object v1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onDownloadCompleted(Landroid/net/Uri;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->taskFutures:Ljava/util/Map;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->downloads:Ljava/util/Map;

    .line 19
    .line 20
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    sget-object p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->Companion:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Companion;->setAssetFullyCached(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onDownloadError(Lcom/google/android/exoplayer2/upstream/DataSpec;Ljava/io/IOException;)V
    .locals 0

    .line 1
    iget-object p1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->taskFutures:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->downloads:Ljava/util/Map;

    .line 9
    .line 10
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onDownloadProgressSize(Lcom/google/android/exoplayer2/upstream/DataSpec;J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onDownloadProgressSize(Landroid/net/Uri;J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onDownloadStarted(Lcom/google/android/exoplayer2/upstream/DataSpec;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onDownloadStarted(Landroid/net/Uri;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onDownloadTotalSize(Lcom/google/android/exoplayer2/upstream/DataSpec;J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onDownloadTotalSize(Landroid/net/Uri;J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public release()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->stopAllDownloads()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->downloadExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public startDownload(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;)Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;
    .locals 4

    .line 1
    iget-object v0, p2, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->downloads:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    return-object v1

    .line 22
    :cond_0
    new-instance v1, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;

    .line 23
    .line 24
    invoke-direct {v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;-><init>()V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->downloadExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 28
    .line 29
    new-instance v3, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;

    .line 30
    .line 31
    invoke-direct {v3, v1, p1, p2, p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader;-><init>(Lcom/apple/android/music/playback/player/cache/MediaAssetDownload;Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Lcom/apple/android/music/playback/player/cache/MediaAssetDownloader$Listener;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v2, v3}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object p2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->taskFutures:Ljava/util/Map;

    .line 39
    .line 40
    invoke-interface {p2, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    iget-object p2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->taskFutures:Ljava/util/Map;

    .line 44
    .line 45
    invoke-interface {p2, v0, p1}, Ljava/util/Map;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->downloads:Ljava/util/Map;

    .line 49
    .line 50
    invoke-interface {p0, v0, v1}, Ljava/util/Map;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    return-object v1

    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 55
    .line 56
    const-string p1, "No cache key specified"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0
.end method

.method public stopAllDownloads()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->taskFutures:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/String;

    .line 22
    .line 23
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->stopDownload(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public stopDownload(Lcom/google/android/exoplayer2/upstream/DataSpec;)V
    .locals 1

    .line 1
    iget-object p1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->key:Ljava/lang/String;

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->stopDownload(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "No cache key specified"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
