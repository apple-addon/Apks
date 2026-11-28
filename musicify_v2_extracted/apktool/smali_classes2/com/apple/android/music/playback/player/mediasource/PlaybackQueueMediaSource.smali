.class public final Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;
.super Lcom/google/android/exoplayer2/source/BaseMediaSource;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;
.implements Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaPlayerListenerImpl;,
        Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;,
        Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceUpstreamCallerListener;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "QueueMediaSource"


# instance fields
.field private final assetRequestManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

.field private final dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

.field private final drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

.field private final eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field private itemPositionProvider:Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;

.field private final mediaSourceByMediaPeriod:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/google/android/exoplayer2/source/MediaPeriod;",
            "Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;",
            ">;"
        }
    .end annotation
.end field

.field private mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

.field private playbackHandler:Landroid/os/Handler;

.field private final playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

.field private playbackState:I

.field private final playerListener:Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

.field private final playerListenerDelegate:Lcom/apple/android/music/playback/player/MediaPlayer$ListenerDelegate;

.field private prepareStartTimestampMs:J

.field private final sourceCallers:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;",
            ">;"
        }
    .end annotation
.end field

.field private final sourceHolders:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;",
            ">;"
        }
    .end annotation
.end field

.field private final sourcePrepareListener:Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;

.field private final timelines:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Lcom/google/android/exoplayer2/Timeline;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;ILcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/MediaPlayer$ListenerDelegate;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/android/exoplayer2/source/BaseMediaSource;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->prepareStartTimestampMs:J

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 11
    .line 12
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 13
    .line 14
    iput-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->assetRequestManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

    .line 15
    .line 16
    iput-object p4, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->itemPositionProvider:Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;

    .line 17
    .line 18
    iput p5, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackState:I

    .line 19
    .line 20
    iput-object p6, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 21
    .line 22
    iput-object p7, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playerListenerDelegate:Lcom/apple/android/music/playback/player/MediaPlayer$ListenerDelegate;

    .line 23
    .line 24
    iput-object p8, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourcePrepareListener:Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;

    .line 25
    .line 26
    new-instance p2, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaPlayerListenerImpl;

    .line 27
    .line 28
    invoke-direct {p2, p0, p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaPlayerListenerImpl;-><init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;)V

    .line 29
    .line 30
    .line 31
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playerListener:Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 32
    .line 33
    new-instance p2, Ljava/util/HashMap;

    .line 34
    .line 35
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 39
    .line 40
    new-instance p2, Ljava/util/HashMap;

    .line 41
    .line 42
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceCallers:Ljava/util/Map;

    .line 46
    .line 47
    new-instance p2, Ljava/util/HashMap;

    .line 48
    .line 49
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->mediaSourceByMediaPeriod:Ljava/util/Map;

    .line 53
    .line 54
    new-instance p2, Ljava/util/HashMap;

    .line 55
    .line 56
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->timelines:Ljava/util/Map;

    .line 60
    .line 61
    invoke-interface {p1, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->addListener(Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;)V

    .line 62
    .line 63
    .line 64
    iput-object p9, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 65
    .line 66
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->lambda$onPlaybackQueueTimelineInvalidated$0(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;)Lcom/apple/android/music/playback/queue/PlaybackQueueManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackState:I

    .line 2
    .line 3
    return p0
.end method

.method private createMediaSource(Lcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/lang/String;)Lcom/google/android/exoplayer2/source/MediaSource;
    .locals 9

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->assetRequestManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->itemPositionProvider:Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 14
    .line 15
    iget-object v6, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 16
    .line 17
    iget-object v8, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 18
    .line 19
    move-object v7, p0

    .line 20
    move-object v0, p1

    .line 21
    move-object v5, p2

    .line 22
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/playback/player/mediasource/PlayerMediaSourceFactory;->createMediaSource(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;Lcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/TransferListener;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)Lcom/google/android/exoplayer2/source/MediaSource;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method private createPlaybackHandler()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackHandler:Landroid/os/Handler;

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    new-instance v1, Landroid/os/Handler;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackHandler:Landroid/os/Handler;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackState:I

    .line 2
    .line 3
    return-void
.end method

.method private destroyPlaybackHandler()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackHandler:Landroid/os/Handler;

    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    throw v0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;JLcom/google/android/exoplayer2/Timeline;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->refreshTimeline(JLcom/google/android/exoplayer2/Timeline;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onPlaybackQueueTimelineInvalidated$0(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->timelines:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->timelines:Ljava/util/Map;

    .line 9
    .line 10
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/Map;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/source/BaseMediaSource;->refreshSourceInfo(Lcom/google/android/exoplayer2/Timeline;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private maybeReleaseSource(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;)V
    .locals 4

    .line 1
    iget-object v0, p1, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->activeMediaPeriods:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ljava/util/Map$Entry;

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-ne v2, p1, :cond_0

    .line 36
    .line 37
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/lang/Long;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const-wide/16 v0, 0x0

    .line 49
    .line 50
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceCallers:Ljava/util/Map;

    .line 51
    .line 52
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 61
    .line 62
    if-eqz v2, :cond_2

    .line 63
    .line 64
    iget-object p1, p1, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->mediaSource:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 65
    .line 66
    invoke-interface {p1, v2}, Lcom/google/android/exoplayer2/source/MediaSource;->releaseSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 70
    .line 71
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {p1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceCallers:Ljava/util/Map;

    .line 79
    .line 80
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-interface {p1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->timelines:Ljava/util/Map;

    .line 88
    .line 89
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    :cond_3
    return-void
.end method

.method private postOrRun(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackHandler:Landroid/os/Handler;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackHandler:Landroid/os/Handler;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    :goto_0
    monitor-exit p0

    .line 30
    return-void

    .line 31
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    throw p1
.end method

.method private prepareMediaSourceUpstream(Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 9
    .line 10
    invoke-interface {v2, v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 15
    .line 16
    invoke-interface {v3, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getFeatureNameAtIndex(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance v3, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;

    .line 25
    .line 26
    invoke-direct {p0, p1, v2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->createMediaSource(Lcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/lang/String;)Lcom/google/android/exoplayer2/source/MediaSource;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-direct {v3, p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;-><init>(Lcom/google/android/exoplayer2/source/MediaSource;)V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x0

    .line 34
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->itemPositionProvider:Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;

    .line 35
    .line 36
    new-instance p1, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceUpstreamCallerListener;

    .line 37
    .line 38
    invoke-direct {p1, p0, v0, v1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceUpstreamCallerListener;-><init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;J)V

    .line 39
    .line 40
    .line 41
    new-instance v2, Lcom/apple/android/music/playback/player/mediasource/SourceTimelineCaller;

    .line 42
    .line 43
    invoke-direct {v2, p1}, Lcom/apple/android/music/playback/player/mediasource/SourceTimelineCaller;-><init>(Lcom/apple/android/music/playback/player/mediasource/SourceTimelineCaller$MediaSourceCallerListener;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, v3, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->mediaSource:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 47
    .line 48
    iget-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 49
    .line 50
    invoke-interface {p1, v2, v4}, Lcom/google/android/exoplayer2/source/MediaSource;->prepareSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;Lcom/google/android/exoplayer2/upstream/TransferListener;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 54
    .line 55
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-interface {p1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceCallers:Ljava/util/Map;

    .line 63
    .line 64
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-interface {p0, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method private refreshTimeline(JLcom/google/android/exoplayer2/Timeline;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->timelines:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    new-instance p1, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;

    .line 11
    .line 12
    iget-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 13
    .line 14
    iget-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->timelines:Ljava/util/Map;

    .line 15
    .line 16
    invoke-direct {p1, p2, p3}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/Map;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/source/BaseMediaSource;->refreshSourceInfo(Lcom/google/android/exoplayer2/Timeline;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public createPeriod(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;
    .locals 10

    .line 1
    :try_start_0
    iget-object v0, p1, Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;->periodUid:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/Long;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 10
    .line 11
    invoke-interface {v1, v2, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    .line 12
    .line 13
    .line 14
    move-result v7

    .line 15
    if-ltz v7, :cond_5

    .line 16
    .line 17
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-lt v7, v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 27
    .line 28
    invoke-interface {v1, v7}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 33
    .line 34
    invoke-interface {v4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    check-cast v4, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;

    .line 39
    .line 40
    if-nez v4, :cond_1

    .line 41
    .line 42
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->prepareMediaSourceUpstream(Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 46
    .line 47
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    move-object v4, v0

    .line 52
    check-cast v4, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;

    .line 53
    .line 54
    if-nez v4, :cond_1

    .line 55
    .line 56
    new-instance p0, Lcom/apple/android/music/playback/player/mediasource/InvalidQueueItemMediaPeriod;

    .line 57
    .line 58
    invoke-direct {p0, v7}, Lcom/apple/android/music/playback/player/mediasource/InvalidQueueItemMediaPeriod;-><init>(I)V

    .line 59
    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_1
    iget-object v0, v4, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->mediaSource:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 63
    .line 64
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/google/android/exoplayer2/source/MediaSource;->createPeriod(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iget-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->mediaSourceByMediaPeriod:Ljava/util/Map;

    .line 69
    .line 70
    invoke-interface {p2, p1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    iget-object p2, v4, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->activeMediaPeriods:Ljava/util/List;

    .line 74
    .line 75
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    iget-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 79
    .line 80
    invoke-interface {p2, v7}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    if-eqz p2, :cond_4

    .line 85
    .line 86
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 87
    .line 88
    .line 89
    move-result-wide p3

    .line 90
    iget-wide v5, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->prepareStartTimestampMs:J

    .line 91
    .line 92
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    cmp-long v0, v5, v8

    .line 98
    .line 99
    if-eqz v0, :cond_2

    .line 100
    .line 101
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 102
    .line 103
    const/4 v4, 0x1

    .line 104
    invoke-virtual/range {v1 .. v6}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->startEvent(JIJ)V

    .line 105
    .line 106
    .line 107
    iput-wide v8, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->prepareStartTimestampMs:J

    .line 108
    .line 109
    :cond_2
    instance-of v0, p1, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 110
    .line 111
    if-eqz v0, :cond_3

    .line 112
    .line 113
    move-object p0, p1

    .line 114
    check-cast p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 115
    .line 116
    invoke-virtual {p0, p3, p4}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->setCreatedTime(J)V

    .line 117
    .line 118
    .line 119
    return-object p1

    .line 120
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 121
    .line 122
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 127
    .line 128
    invoke-interface {p0, v7}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getFeatureNameAtIndex(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    move-wide v5, p3

    .line 133
    invoke-virtual/range {v1 .. v7}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onPeriodCreated(JLcom/apple/android/music/playback/model/PlayerMediaItem;JLjava/lang/String;)V

    .line 134
    .line 135
    .line 136
    :cond_4
    return-object p1

    .line 137
    :cond_5
    :goto_0
    new-instance p0, Lcom/apple/android/music/playback/player/mediasource/InvalidQueueItemMediaPeriod;

    .line 138
    .line 139
    invoke-direct {p0, v7}, Lcom/apple/android/music/playback/player/mediasource/InvalidQueueItemMediaPeriod;-><init>(I)V

    .line 140
    .line 141
    .line 142
    return-object p0

    .line 143
    :catch_0
    move-exception v0

    .line 144
    move-object p0, v0

    .line 145
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    new-instance p0, Lcom/apple/android/music/playback/player/mediasource/InvalidQueueItemMediaPeriod;

    .line 149
    .line 150
    const/4 p1, -0x1

    .line 151
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/InvalidQueueItemMediaPeriod;-><init>(I)V

    .line 152
    .line 153
    .line 154
    return-object p0
.end method

.method public disableInternal()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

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
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/Long;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 24
    .line 25
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;

    .line 30
    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    iget-object v2, v2, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->mediaSource:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 34
    .line 35
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceCallers:Ljava/util/Map;

    .line 36
    .line 37
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 42
    .line 43
    invoke-interface {v2, v1}, Lcom/google/android/exoplayer2/source/MediaSource;->disable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-void
.end method

.method public enableInternal()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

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
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/Long;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 24
    .line 25
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;

    .line 30
    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    iget-object v2, v2, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->mediaSource:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 34
    .line 35
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceCallers:Ljava/util/Map;

    .line 36
    .line 37
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 42
    .line 43
    invoke-interface {v2, v1}, Lcom/google/android/exoplayer2/source/MediaSource;->enable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-void
.end method

.method public getMediaPeriodAssetInfo(J)Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    if-eqz p0, :cond_4

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->activeMediaPeriods:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-eqz p2, :cond_4

    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 33
    .line 34
    instance-of v0, p2, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    check-cast p2, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 39
    .line 40
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->getAssetInfo()Landroid/os/Bundle;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    instance-of v0, p2, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    check-cast p2, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;

    .line 50
    .line 51
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->getAssetInfo()Landroid/os/Bundle;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    instance-of v0, p2, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaPeriod;

    .line 57
    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    check-cast p2, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaPeriod;

    .line 61
    .line 62
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaPeriod;->getAssetInfo()Landroid/os/Bundle;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    :cond_3
    :goto_0
    if-eqz p1, :cond_0

    .line 67
    .line 68
    :cond_4
    return-object p1
.end method

.method public maybeThrowSourceInfoRefreshError()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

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
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/Long;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 24
    .line 25
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    iget-object v1, v1, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->mediaSource:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 34
    .line 35
    invoke-interface {v1}, Lcom/google/android/exoplayer2/source/MediaSource;->maybeThrowSourceInfoRefreshError()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return-void
.end method

.method public onPlaybackModeChange(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackQueueChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackQueueError(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackQueueItemMetadataChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackQueueItemProviderError(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackQueueTimelineInvalidated(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/playback/player/mediasource/d;-><init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->postOrRun(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onPlaybackQueueUpdated(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSourcePrepared(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourcePrepareListener:Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;->onSourcePrepared(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public prepareSourceInternal(Lcom/google/android/exoplayer2/upstream/TransferListener;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->createPlaybackHandler()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playerListenerDelegate:Lcom/apple/android/music/playback/player/MediaPlayer$ListenerDelegate;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playerListener:Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 9
    .line 10
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/player/MediaPlayer$ListenerDelegate;->addListener(Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 14
    .line 15
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 32
    .line 33
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const-wide/16 v0, 0x0

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    :goto_0
    if-eqz v2, :cond_1

    .line 48
    .line 49
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceCallers:Ljava/util/Map;

    .line 50
    .line 51
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-interface {v3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 60
    .line 61
    iget-object v1, v2, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->mediaSource:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 62
    .line 63
    invoke-interface {v1, v0}, Lcom/google/android/exoplayer2/source/MediaSource;->releaseSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->prepareMediaSourceUpstream(Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public releasePeriod(Lcom/google/android/exoplayer2/source/MediaPeriod;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->mediaSourceByMediaPeriod:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->mediaSource:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 19
    .line 20
    invoke-interface {v1, p1}, Lcom/google/android/exoplayer2/source/MediaSource;->releasePeriod(Lcom/google/android/exoplayer2/source/MediaPeriod;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->activeMediaPeriods:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->maybeReleaseSource(Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public releaseSourceInternal()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->destroyPlaybackHandler()V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Ljava/lang/Long;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 37
    .line 38
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;

    .line 43
    .line 44
    if-nez v3, :cond_0

    .line 45
    .line 46
    sget-object v2, Lcom/apple/android/music/playback/util/ThreadUtils;->Companion:Lcom/apple/android/music/playback/util/ThreadUtils$Companion;

    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/apple/android/music/playback/util/ThreadUtils$Companion;->dumpAllThreads()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v2}, Ldc/c;->b(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    iget-object v4, v3, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->activeMediaPeriods:Ljava/util/List;

    .line 57
    .line 58
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 59
    .line 60
    .line 61
    iget-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceCallers:Ljava/util/Map;

    .line 62
    .line 63
    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    check-cast v2, Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 68
    .line 69
    if-eqz v2, :cond_1

    .line 70
    .line 71
    iget-object v4, v3, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->mediaSource:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 72
    .line 73
    invoke-interface {v4, v2}, Lcom/google/android/exoplayer2/source/MediaSource;->releaseSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    invoke-virtual {v3}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource$MediaSourceHolder;->reset()V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_3

    .line 89
    .line 90
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 95
    .line 96
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->releasePeriod(Lcom/google/android/exoplayer2/source/MediaPeriod;)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceHolders:Ljava/util/Map;

    .line 104
    .line 105
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->sourceCallers:Ljava/util/Map;

    .line 109
    .line 110
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->mediaSourceByMediaPeriod:Ljava/util/Map;

    .line 114
    .line 115
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 116
    .line 117
    .line 118
    const/4 v0, 0x0

    .line 119
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 120
    .line 121
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 122
    .line 123
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->removeListener(Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;)V

    .line 124
    .line 125
    .line 126
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playerListenerDelegate:Lcom/apple/android/music/playback/player/MediaPlayer$ListenerDelegate;

    .line 127
    .line 128
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueMediaSource;->playerListener:Lcom/apple/android/music/playback/player/MediaPlayer$Listener;

    .line 129
    .line 130
    invoke-interface {v0, p0}, Lcom/apple/android/music/playback/player/MediaPlayer$ListenerDelegate;->removeListener(Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method public setDiscontinuityReason(I)V
    .locals 0

    .line 1
    return-void
.end method
