.class public Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/source/MediaSource;
.implements Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;
.implements Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;


# instance fields
.field private final dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

.field private final eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field private final flavor:Ljava/lang/String;

.field private final listener:Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;

.field private final manifestUri:Landroid/net/Uri;

.field private mediaSourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

.field private mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

.field protected final url:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/net/Uri;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->url:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->manifestUri:Landroid/net/Uri;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->flavor:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->listener:Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public addEventListener(Landroid/os/Handler;Lcom/google/android/exoplayer2/source/MediaSourceEventListener;)V
    .locals 0

    .line 1
    return-void
.end method

.method public createPeriod(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaPeriod;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->url:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->flavor:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->createPeriodUpstream(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    iget-object v5, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 12
    .line 13
    move-object v6, p0

    .line 14
    move-object v2, p1

    .line 15
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaPeriod;-><init>(Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaPeriod;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public createPeriodUpstream(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    invoke-interface {p0, p1, p2, p3, p4}, Lcom/google/android/exoplayer2/source/MediaSource;->createPeriod(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public createUpstreamSourceInternal(Landroid/net/Uri;Lcom/google/android/exoplayer2/upstream/TransferListener;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;->setTsExtractorMode(I)Lcom/google/android/exoplayer2/extractor/DefaultExtractorsFactory;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 14
    .line 15
    invoke-direct {v1, v2, v0}, Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;-><init>(Lcom/google/android/exoplayer2/upstream/DataSource$Factory;Lcom/google/android/exoplayer2/extractor/ExtractorsFactory;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, Lcom/google/android/exoplayer2/upstream/DefaultLoadErrorHandlingPolicy;

    .line 19
    .line 20
    const/4 v2, 0x3

    .line 21
    invoke-direct {v0, v2}, Lcom/google/android/exoplayer2/upstream/DefaultLoadErrorHandlingPolicy;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v0}, Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;->setLoadErrorHandlingPolicy(Lcom/google/android/exoplayer2/upstream/LoadErrorHandlingPolicy;)Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/high16 v1, 0x100000

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;->setContinueLoadingCheckIntervalBytes(I)Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0, p1}, Lcom/google/android/exoplayer2/source/ProgressiveMediaSource$Factory;->createMediaSource(Landroid/net/Uri;)Lcom/google/android/exoplayer2/source/ProgressiveMediaSource;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 39
    .line 40
    invoke-interface {p1, p0, p2}, Lcom/google/android/exoplayer2/source/MediaSource;->prepareSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;Lcom/google/android/exoplayer2/upstream/TransferListener;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public disable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/source/MediaSource;->disable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public enable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/source/MediaSource;->enable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public maybeThrowSourceInfoRefreshError()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaSource;->maybeThrowSourceInfoRefreshError()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onMediaSourceUpstreamCreated(Lcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPeriodPrepared(Lcom/google/android/exoplayer2/source/MediaPeriod;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->listener:Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    instance-of v0, p1, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaPeriod;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaPeriod;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaPeriod;->getId()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;->onSourcePrepared(J)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onPrepareError(Ljava/io/IOException;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSourceInfoRefreshed(Lcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/Timeline;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->mediaSourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, p0, p2}, Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;->onSourceInfoRefreshed(Lcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/Timeline;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public prepareSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;Lcom/google/android/exoplayer2/upstream/TransferListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->mediaSourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->manifestUri:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->createUpstreamSourceInternal(Landroid/net/Uri;Lcom/google/android/exoplayer2/upstream/TransferListener;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public releasePeriod(Lcom/google/android/exoplayer2/source/MediaPeriod;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaPeriod;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaPeriod;->release()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public releaseSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/source/MediaSource;->releaseSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->mediaSourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 12
    .line 13
    return-void
.end method

.method public removeEventListener(Lcom/google/android/exoplayer2/source/MediaSourceEventListener;)V
    .locals 0

    .line 1
    return-void
.end method
