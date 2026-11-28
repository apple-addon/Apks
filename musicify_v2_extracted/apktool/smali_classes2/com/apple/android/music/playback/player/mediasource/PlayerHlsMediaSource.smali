.class public final Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/source/MediaSource;
.implements Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;
.implements Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;


# static fields
.field private static final TAG:Ljava/lang/String; = "PlayerHlsMediaSource"


# instance fields
.field private final assetId:Ljava/lang/String;

.field private final drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

.field private final eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field private final flavor:Ljava/lang/String;

.field private listener:Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;

.field private mediaSourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

.field private final mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

.field private final url:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/google/android/exoplayer2/upstream/TransferListener;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    move-object/from16 v6, p1

    .line 7
    .line 8
    iput-object v6, v0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->assetId:Ljava/lang/String;

    .line 9
    .line 10
    move-object/from16 v1, p2

    .line 11
    .line 12
    iput-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->url:Ljava/lang/String;

    .line 13
    .line 14
    move-object/from16 v1, p7

    .line 15
    .line 16
    iput-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->flavor:Ljava/lang/String;

    .line 17
    .line 18
    move-object/from16 v14, p11

    .line 19
    .line 20
    iput-object v14, v0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 21
    .line 22
    new-instance v15, Lcom/google/android/exoplayer2/source/hls/HlsMediaSource$Factory;

    .line 23
    .line 24
    new-instance v1, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;

    .line 25
    .line 26
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->getUserAgent()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->getPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const/4 v12, 0x0

    .line 35
    const/4 v13, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    const-string v10, "standard"

    .line 39
    .line 40
    const/4 v11, 0x0

    .line 41
    move-object/from16 v8, p5

    .line 42
    .line 43
    move-object/from16 v9, p6

    .line 44
    .line 45
    move-object/from16 v4, p9

    .line 46
    .line 47
    invoke-direct/range {v1 .. v14}, Lcom/apple/android/music/playback/player/datasource/PlayerHlsDataSourceFactory;-><init>(Ljava/lang/String;Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/google/android/exoplayer2/upstream/TransferListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/google/android/exoplayer2/drm/appledrm/DrmManager;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {v15, v1}, Lcom/google/android/exoplayer2/source/hls/HlsMediaSource$Factory;-><init>(Lcom/google/android/exoplayer2/source/hls/HlsDataSourceFactory;)V

    .line 51
    .line 52
    .line 53
    new-instance v1, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParserFactory;

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-direct {v1, v2}, Lcom/apple/android/music/playback/player/mediasource/AppleHlsPlaylistParserFactory;-><init>(Z)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v15, v1}, Lcom/google/android/exoplayer2/source/hls/HlsMediaSource$Factory;->setPlaylistParserFactory(Lcom/google/android/exoplayer2/source/hls/playlist/HlsPlaylistParserFactory;)Lcom/google/android/exoplayer2/source/hls/HlsMediaSource$Factory;

    .line 60
    .line 61
    .line 62
    move-object/from16 v1, p3

    .line 63
    .line 64
    invoke-virtual {v15, v1}, Lcom/google/android/exoplayer2/source/hls/HlsMediaSource$Factory;->createMediaSource(Landroid/net/Uri;)Lcom/google/android/exoplayer2/source/hls/HlsMediaSource;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iput-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 69
    .line 70
    move-object/from16 v1, p8

    .line 71
    .line 72
    iput-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 73
    .line 74
    move-object/from16 v1, p10

    .line 75
    .line 76
    iput-object v1, v0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->listener:Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;

    .line 77
    .line 78
    return-void
.end method


# virtual methods
.method public addEventListener(Landroid/os/Handler;Lcom/google/android/exoplayer2/source/MediaSourceEventListener;)V
    .locals 0

    .line 1
    return-void
.end method

.method public createPeriod(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;
    .locals 8

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->assetId:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->url:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->flavor:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 10
    .line 11
    invoke-interface {v3, p1, p2, p3, p4}, Lcom/google/android/exoplayer2/source/MediaSource;->createPeriod(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    iget-object v6, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 16
    .line 17
    move-object v7, p0

    .line 18
    move-object v3, p1

    .line 19
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaPeriod;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public disable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/source/MediaSource;->disable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public enable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/source/MediaSource;->enable(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 4
    .line 5
    .line 6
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
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaSource;->maybeThrowSourceInfoRefreshError()V

    .line 4
    .line 5
    .line 6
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
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->listener:Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    instance-of v0, p1, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->getId()J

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
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->mediaSourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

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
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->mediaSourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 4
    .line 5
    invoke-interface {p1, p0, p2}, Lcom/google/android/exoplayer2/source/MediaSource;->prepareSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;Lcom/google/android/exoplayer2/upstream/TransferListener;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public releasePeriod(Lcom/google/android/exoplayer2/source/MediaPeriod;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->release()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public releaseSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->mediaSourceUpstream:Lcom/google/android/exoplayer2/source/MediaSource;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/source/MediaSource;->releaseSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->listener:Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->mediaSourceCaller:Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;

    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->drmManager:Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaSource;->assetId:Ljava/lang/String;

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/drm/appledrm/DrmManager;->releaseSource(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public removeEventListener(Lcom/google/android/exoplayer2/source/MediaSourceEventListener;)V
    .locals 0

    .line 1
    return-void
.end method
