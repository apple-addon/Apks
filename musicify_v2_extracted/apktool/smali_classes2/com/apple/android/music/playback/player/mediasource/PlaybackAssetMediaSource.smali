.class final Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/source/MediaSource;
.implements Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;
.implements Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;


# static fields
.field private static final TAG:Ljava/lang/String; = "AssetMediaSource"


# instance fields
.field private final assetRequestManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

.field private final dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

.field private final drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

.field private final eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field private final featureName:Ljava/lang/String;

.field private final itemPositionProvider:Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;

.field private final mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

.field private mediaSourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

.field private mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

.field private prepareError:Ljava/io/IOException;

.field private final prepareListener:Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;

.field private sourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

.field private sourceUpstreamCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

.field private startPosition:J

.field private startPositionFetched:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;Lcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    invoke-static {p2}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    invoke-static {p3}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-static {p5}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    invoke-static {p8}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->assetRequestManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

    .line 24
    .line 25
    iput-object p4, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->itemPositionProvider:Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;

    .line 26
    .line 27
    iput-object p5, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->startPositionFetched:Z

    .line 31
    .line 32
    iput-object p6, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->featureName:Ljava/lang/String;

    .line 33
    .line 34
    iput-object p7, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->prepareListener:Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;

    .line 35
    .line 36
    const-wide/16 p1, 0x0

    .line 37
    .line 38
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->startPosition:J

    .line 39
    .line 40
    iput-object p8, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 41
    .line 42
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;Lcom/apple/android/music/playback/model/PlayerMediaItem;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->lambda$createPeriod$0(Lcom/apple/android/music/playback/model/PlayerMediaItem;J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$createPeriod$0(Lcom/apple/android/music/playback/model/PlayerMediaItem;J)V
    .locals 0

    .line 1
    iput-wide p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->startPosition:J

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public addEventListener(Landroid/os/Handler;Lcom/google/android/exoplayer2/source/MediaSourceEventListener;)V
    .locals 0

    .line 1
    return-void
.end method

.method public createPeriod(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-wide/from16 v0, p3

    .line 12
    .line 13
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->startPosition:J

    .line 14
    .line 15
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->startPositionFetched:Z

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 20
    .line 21
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->shouldBookmarkPlayPosition()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->itemPositionProvider:Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    iput-boolean v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->startPositionFetched:Z

    .line 33
    .line 34
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 35
    .line 36
    new-instance v2, Lcom/apple/android/music/playback/player/mediasource/c;

    .line 37
    .line 38
    invoke-direct {v2, p0}, Lcom/apple/android/music/playback/player/mediasource/c;-><init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;->provideStartPositionForItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider$Callback;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 47
    .line 48
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 49
    .line 50
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->assetRequestManager:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;

    .line 51
    .line 52
    iget-object v6, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 53
    .line 54
    iget-wide v9, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->startPosition:J

    .line 55
    .line 56
    iget-object v11, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 57
    .line 58
    iget-object v12, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->featureName:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v13, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 61
    .line 62
    move-object v5, p0

    .line 63
    move-object v4, p0

    .line 64
    move-object v7, p1

    .line 65
    move-object/from16 v8, p2

    .line 66
    .line 67
    invoke-direct/range {v0 .. v13}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;-><init>(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetRequestManager;Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;Lcom/google/android/exoplayer2/upstream/TransferListener;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V

    .line 68
    .line 69
    .line 70
    return-object v0
.end method

.method public disable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->sourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/source/MediaSource;->disable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public enable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->sourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/source/MediaSource;->enable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public maybeThrowSourceInfoRefreshError()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->prepareError:Ljava/io/IOException;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->sourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaSource;->maybeThrowSourceInfoRefreshError()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    throw v0
.end method

.method public onMediaSourceUpstreamCreated(Lcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->sourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->sourceUpstreamCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 4
    .line 5
    return-void
.end method

.method public onPeriodPrepared(Lcom/google/android/exoplayer2/source/MediaPeriod;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->getId()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->prepareListener:Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;

    .line 12
    .line 13
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;->onSourcePrepared(J)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onPrepareError(Ljava/io/IOException;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->prepareError:Ljava/io/IOException;

    .line 2
    .line 3
    return-void
.end method

.method public onSourceInfoRefreshed(Lcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/Timeline;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaSourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/apple/android/music/playback/util/MetadataUtil;->itemDurationUs(Lcom/apple/android/music/playback/model/PlayerMediaItem;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    new-instance p1, Lcom/google/android/exoplayer2/Timeline$Window;

    .line 22
    .line 23
    invoke-direct {p1}, Lcom/google/android/exoplayer2/Timeline$Window;-><init>()V

    .line 24
    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {p2, v2, p1}, Lcom/google/android/exoplayer2/Timeline;->getWindow(ILcom/google/android/exoplayer2/Timeline$Window;)Lcom/google/android/exoplayer2/Timeline$Window;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 32
    .line 33
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 37
    .line 38
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    cmp-long v0, v0, v2

    .line 47
    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    iget-wide v0, p1, Lcom/google/android/exoplayer2/Timeline$Window;->durationUs:J

    .line 51
    .line 52
    cmp-long p1, v0, v2

    .line 53
    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaSourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 57
    .line 58
    invoke-interface {p1, p0, p2}, Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;->onSourceInfoRefreshed(Lcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/Timeline;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void
.end method

.method public prepareSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;Lcom/google/android/exoplayer2/upstream/TransferListener;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaSourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 14
    .line 15
    iget-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 16
    .line 17
    invoke-static {p2}, Lcom/apple/android/music/playback/util/MetadataUtil;->itemDurationUs(Lcom/apple/android/music/playback/model/PlayerMediaItem;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    new-instance v0, Lcom/google/android/exoplayer2/source/SinglePeriodTimeline;

    .line 22
    .line 23
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    cmp-long p2, v1, v3

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v4, 0x1

    .line 32
    move v5, v3

    .line 33
    if-eqz p2, :cond_0

    .line 34
    .line 35
    move v3, v4

    .line 36
    :cond_0
    move v6, v4

    .line 37
    if-nez p2, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move v4, v5

    .line 41
    :goto_0
    if-nez p2, :cond_2

    .line 42
    .line 43
    move v5, v6

    .line 44
    :cond_2
    invoke-direct/range {v0 .. v5}, Lcom/google/android/exoplayer2/source/SinglePeriodTimeline;-><init>(JZZZ)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p1, p0, v0}, Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;->onSourceInfoRefreshed(Lcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/Timeline;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public releasePeriod(Lcom/google/android/exoplayer2/source/MediaPeriod;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    .line 8
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    instance-of p0, p1, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->release()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public releaseSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaItem:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {p1, v0}, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;->releaseSource(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->sourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->sourceUpstreamCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 28
    .line 29
    invoke-interface {p1, v1}, Lcom/google/android/exoplayer2/source/MediaSource;->releaseSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->sourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 33
    .line 34
    :cond_0
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaSource;->mediaSourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 35
    .line 36
    return-void
.end method

.method public removeEventListener(Lcom/google/android/exoplayer2/source/MediaSourceEventListener;)V
    .locals 0

    .line 1
    return-void
.end method
