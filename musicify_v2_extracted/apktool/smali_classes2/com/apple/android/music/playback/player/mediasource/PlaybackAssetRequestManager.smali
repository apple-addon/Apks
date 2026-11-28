.class public final Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/ThreadFactory;
.implements Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;


# static fields
.field private static final TAG:Ljava/lang/String; = "PlaybackAssetRequestManager"

.field private static final THREAD_KEEP_ALIVE_TIME:J = 0x15f90L


# instance fields
.field private final callbacksByMediaItem:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;",
            ">;>;"
        }
    .end annotation
.end field

.field private final flavorSelector:Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;

.field private final leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private final requestExecutor:Ljava/util/concurrent/ExecutorService;

.field private final tasksByMediaItem:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/concurrent/Future;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->flavorSelector:Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;

    .line 9
    .line 10
    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 11
    .line 12
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 13
    .line 14
    new-instance v6, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 15
    .line 16
    invoke-direct {v6}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    const/4 v2, 0x2

    .line 21
    const-wide/32 v3, 0x15f90

    .line 22
    .line 23
    .line 24
    move-object v7, p0

    .line 25
    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, v7, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->requestExecutor:Ljava/util/concurrent/ExecutorService;

    .line 29
    .line 30
    new-instance p0, LF/a;

    .line 31
    .line 32
    const/4 p1, 0x6

    .line 33
    invoke-direct {p0, p1}, LF/b0;-><init>(I)V

    .line 34
    .line 35
    .line 36
    iput-object p0, v7, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->tasksByMediaItem:Ljava/util/Map;

    .line 37
    .line 38
    new-instance p0, LF/a;

    .line 39
    .line 40
    invoke-direct {p0, p1}, LF/b0;-><init>(I)V

    .line 41
    .line 42
    .line 43
    iput-object p0, v7, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->callbacksByMediaItem:Ljava/util/Map;

    .line 44
    .line 45
    return-void
.end method

.method private createRequest(Lcom/apple/android/music/playback/model/PlayerMediaItem;Landroid/os/Looper;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;Z)Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;
    .locals 8

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 2
    .line 3
    .line 4
    move-result p5

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p5, :cond_4

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eq p5, v1, :cond_3

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    if-eq p5, v1, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x3

    .line 15
    if-eq p5, v1, :cond_0

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    iget-object p5, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 19
    .line 20
    invoke-interface {p5}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->shouldUseLeaseForSubscriptionPlayback()Z

    .line 21
    .line 22
    .line 23
    move-result p5

    .line 24
    if-eqz p5, :cond_1

    .line 25
    .line 26
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/LeaseAssetRequest;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 29
    .line 30
    iget-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->flavorSelector:Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;

    .line 31
    .line 32
    move-object v1, p1

    .line 33
    move-object v5, p2

    .line 34
    move-object v3, p3

    .line 35
    move-object v6, p4

    .line 36
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/playback/player/mediasource/LeaseAssetRequest;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;Landroid/os/Looper;Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;)V

    .line 37
    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_1
    move-object v2, p1

    .line 41
    move-object v6, p2

    .line 42
    move-object v4, p3

    .line 43
    move-object v7, p4

    .line 44
    new-instance v1, Lcom/apple/android/music/playback/player/mediasource/AccountLessAssetRequest;

    .line 45
    .line 46
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 47
    .line 48
    iget-object v5, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->flavorSelector:Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;

    .line 49
    .line 50
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/playback/player/mediasource/AccountLessAssetRequest;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;Landroid/os/Looper;Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;)V

    .line 51
    .line 52
    .line 53
    return-object v1

    .line 54
    :cond_2
    move-object v2, p1

    .line 55
    move-object v6, p2

    .line 56
    move-object v4, p3

    .line 57
    move-object v7, p4

    .line 58
    new-instance v1, Lcom/apple/android/music/playback/player/mediasource/MatchAssetRequest;

    .line 59
    .line 60
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 61
    .line 62
    iget-object v5, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->flavorSelector:Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;

    .line 63
    .line 64
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/playback/player/mediasource/MatchAssetRequest;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;Landroid/os/Looper;Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;)V

    .line 65
    .line 66
    .line 67
    return-object v1

    .line 68
    :cond_3
    move-object v2, p1

    .line 69
    move-object v6, p2

    .line 70
    move-object v4, p3

    .line 71
    move-object v7, p4

    .line 72
    new-instance v1, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetRequest;

    .line 73
    .line 74
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 75
    .line 76
    iget-object v5, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->flavorSelector:Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;

    .line 77
    .line 78
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/playback/player/mediasource/PurchaseAssetRequest;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;Landroid/os/Looper;Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;)V

    .line 79
    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_4
    move-object v2, p1

    .line 83
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 84
    .line 85
    .line 86
    return-object v0
.end method

.method private static keyForMediaItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "_"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method private shouldAssetRequestCompletionContinue(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/io/IOException;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->shouldAssetRequestCompletionContinue(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/io/IOException;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public cancelAssetRequest(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->keyForMediaItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->tasksByMediaItem:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->tasksByMediaItem:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/util/concurrent/Future;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-interface {v1, v2}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_2

    .line 28
    :cond_0
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->tasksByMediaItem:Ljava/util/Map;

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->requestExecutor:Ljava/util/concurrent/ExecutorService;

    .line 34
    .line 35
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->callbacksByMediaItem:Ljava/util/Map;

    .line 39
    .line 40
    invoke-interface {v1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Ljava/util/List;

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;

    .line 63
    .line 64
    invoke-interface {v1, p1}, Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;->onAssetRequestCancelled(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    monitor-exit p0

    .line 69
    return-void

    .line 70
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    throw p1
.end method

.method public getFlavorSelector()Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->flavorSelector:Lcom/apple/android/music/playback/player/mediasource/AssetFlavorSelector;

    .line 2
    .line 3
    return-object p0
.end method

.method public newThread(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    new-instance p0, Ljava/lang/Thread;

    .line 5
    .line 6
    const-string v0, "PlaybackAssetRequestManager:Executor"

    .line 7
    .line 8
    invoke-direct {p0, p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public onAssetRequestComplete(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->keyForMediaItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->tasksByMediaItem:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->callbacksByMediaItem:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/util/List;

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->shouldAssetRequestCompletionContinue(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/io/IOException;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;

    .line 40
    .line 41
    if-nez v2, :cond_0

    .line 42
    .line 43
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getDownloadUrl()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getAssetDownloadName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    invoke-interface {v3, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;->onAssetRequestComplete(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_1

    .line 55
    :cond_0
    invoke-interface {v3, p1, v2}, Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;->onAssetRequestError(Lcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/io/IOException;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->tasksByMediaItem:Ljava/util/Map;

    .line 60
    .line 61
    invoke-interface {p1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->tasksByMediaItem:Ljava/util/Map;

    .line 65
    .line 66
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 67
    .line 68
    .line 69
    monitor-exit p0

    .line 70
    return-void

    .line 71
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    throw p1
.end method

.method public onAssetRequestError(Lcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/io/IOException;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->keyForMediaItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->tasksByMediaItem:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->callbacksByMediaItem:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/util/List;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;

    .line 36
    .line 37
    invoke-interface {v2, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;->onAssetRequestError(Lcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/io/IOException;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->tasksByMediaItem:Ljava/util/Map;

    .line 44
    .line 45
    invoke-interface {p1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->tasksByMediaItem:Ljava/util/Map;

    .line 49
    .line 50
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 51
    .line 52
    .line 53
    monitor-exit p0

    .line 54
    return-void

    .line 55
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    throw p1
.end method

.method public requestAsset(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;JZ)V
    .locals 7

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    if-eqz v3, :cond_2

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->keyForMediaItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    iget-object p4, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->tasksByMediaItem:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {p4, p3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 18
    if-eqz p4, :cond_0

    .line 19
    .line 20
    :try_start_1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->callbacksByMediaItem:Ljava/util/Map;

    .line 21
    .line 22
    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    .line 31
    move-object v1, p0

    .line 32
    goto :goto_1

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    move-object p1, v0

    .line 35
    move-object v1, p0

    .line 36
    goto :goto_2

    .line 37
    :cond_0
    :try_start_2
    iget-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->leaseManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 38
    .line 39
    move-object v5, p0

    .line 40
    move-object v1, p0

    .line 41
    move-object v2, p1

    .line 42
    move v6, p5

    .line 43
    :try_start_3
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->createRequest(Lcom/apple/android/music/playback/model/PlayerMediaItem;Landroid/os/Looper;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;Z)Lcom/apple/android/music/playback/player/mediasource/BaseAssetRequest;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-nez p0, :cond_1

    .line 48
    .line 49
    new-instance p0, Ljava/io/IOException;

    .line 50
    .line 51
    const-string p1, "Unsupported asset endpoint type"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p2, v2, p0}, Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;->onAssetRequestError(Lcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/io/IOException;)V

    .line 57
    .line 58
    .line 59
    monitor-exit v1

    .line 60
    return-void

    .line 61
    :catchall_1
    move-exception v0

    .line 62
    :goto_0
    move-object p1, v0

    .line 63
    goto :goto_2

    .line 64
    :cond_1
    iget-object p1, v1, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->requestExecutor:Ljava/util/concurrent/ExecutorService;

    .line 65
    .line 66
    invoke-interface {p1, p0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    new-instance p1, Ljava/util/ArrayList;

    .line 71
    .line 72
    const/4 p4, 0x2

    .line 73
    invoke-direct {p1, p4}, Ljava/util/ArrayList;-><init>(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    iget-object p2, v1, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->tasksByMediaItem:Ljava/util/Map;

    .line 80
    .line 81
    invoke-interface {p2, p3, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    iget-object p0, v1, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->callbacksByMediaItem:Ljava/util/Map;

    .line 85
    .line 86
    invoke-interface {p0, p3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    const-string p0, "requestAsset() scheduled request for itemTitle: %s, key: %s numOfTasks: %d, requestExecutor: %s"

    .line 90
    .line 91
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iget-object p2, v1, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->tasksByMediaItem:Ljava/util/Map;

    .line 96
    .line 97
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    iget-object p4, v1, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;->requestExecutor:Ljava/util/concurrent/ExecutorService;

    .line 106
    .line 107
    filled-new-array {p1, p3, p2, p4}, [Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    :goto_1
    monitor-exit v1

    .line 115
    return-void

    .line 116
    :catchall_2
    move-exception v0

    .line 117
    move-object v1, p0

    .line 118
    goto :goto_0

    .line 119
    :goto_2
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 120
    throw p1

    .line 121
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 122
    .line 123
    const-string p1, "requestAsset must be called from a thread with an associated looper"

    .line 124
    .line 125
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p0
.end method
