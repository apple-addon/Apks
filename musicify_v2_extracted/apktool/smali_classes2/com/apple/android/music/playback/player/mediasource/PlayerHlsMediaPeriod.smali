.class final Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/source/MediaPeriod;
.implements Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;


# static fields
.field private static final TAG:Ljava/lang/String; = "PlayerHlsMediaPeriod"

.field private static final assetPeriodId:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;


# instance fields
.field private final assetId:Ljava/lang/String;

.field private final eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field private final flavor:Ljava/lang/String;

.field private final id:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

.field private final listener:Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;

.field private mediaPeriodCallback:Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;

.field private final mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

.field private final url:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-direct {v0, v1}, Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->assetPeriodId:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaPeriod;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->assetId:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->url:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p5, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 9
    .line 10
    iput-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->id:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 11
    .line 12
    iput-object p4, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->flavor:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->listener:Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;

    .line 17
    .line 18
    sget-object p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->assetPeriodId:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;->periodUid:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Ljava/lang/Integer;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public continueLoading(J)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/google/android/exoplayer2/source/MediaPeriod;->continueLoading(J)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public discardBuffer(JZ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, Lcom/google/android/exoplayer2/source/MediaPeriod;->discardBuffer(JZ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getAdjustedSeekPositionUs(JLcom/google/android/exoplayer2/SeekParameters;)J
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, Lcom/google/android/exoplayer2/source/MediaPeriod;->getAdjustedSeekPositionUs(JLcom/google/android/exoplayer2/SeekParameters;)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public getAssetInfo()Landroid/os/Bundle;
    .locals 4

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    const-string v1, "hls-streaming"

    .line 4
    .line 5
    invoke-static {v0, v1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->url:Ljava/lang/String;

    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v1, v2

    .line 17
    :goto_0
    const-string v3, "url"

    .line 18
    .line 19
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->assetId:Ljava/lang/String;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    move-object v2, p0

    .line 27
    :cond_1
    const-string p0, "id"

    .line 28
    .line 29
    invoke-virtual {v0, p0, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public getBufferedPositionUs()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaPeriod;->getBufferedPositionUs()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->id:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/playback/player/mediasource/MediaPeriodUtil;->getPeriodUid(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getNextLoadPositionUs()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaPeriod;->getNextLoadPositionUs()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getTrackGroups()Lcom/google/android/exoplayer2/source/TrackGroupArray;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaPeriod;->getTrackGroups()Lcom/google/android/exoplayer2/source/TrackGroupArray;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public isLoading()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaPeriod;->isLoading()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isReadingFromNetwork()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public maybeThrowPrepareError()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaPeriod;->maybeThrowPrepareError()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onContinueLoadingRequested(Lcom/google/android/exoplayer2/source/MediaPeriod;)V
    .locals 0

    .line 2
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodCallback:Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/source/SequenceableLoader$Callback;->onContinueLoadingRequested(Lcom/google/android/exoplayer2/source/SequenceableLoader;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onContinueLoadingRequested(Lcom/google/android/exoplayer2/source/SequenceableLoader;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/exoplayer2/source/MediaPeriod;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->onContinueLoadingRequested(Lcom/google/android/exoplayer2/source/MediaPeriod;)V

    return-void
.end method

.method public onPrepared(Lcom/google/android/exoplayer2/source/MediaPeriod;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->id:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/playback/player/mediasource/MediaPeriodUtil;->getPeriodUid(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 8
    .line 9
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onAssetRequestCompleted(J)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 13
    .line 14
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onPrepareComplete(J)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodCallback:Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1, p0}, Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;->onPrepared(Lcom/google/android/exoplayer2/source/MediaPeriod;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->listener:Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-interface {p1, p0}, Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;->onPeriodPrepared(Lcom/google/android/exoplayer2/source/MediaPeriod;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public prepare(Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;J)V
    .locals 6

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodCallback:Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;

    .line 2
    .line 3
    :try_start_0
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->id:Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;->periodUid:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Ljava/lang/Long;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->flavor:Ljava/lang/String;

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    const-string p1, "Unknown"

    .line 20
    .line 21
    :cond_0
    move-object v4, p1

    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    move-object p1, v0

    .line 25
    goto :goto_1

    .line 26
    :goto_0
    const/4 v5, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onAssetProperties(JILjava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 32
    .line 33
    invoke-virtual {p1, v1, v2}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->onAssetRequested(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 41
    .line 42
    invoke-interface {p1, p0, p2, p3}, Lcom/google/android/exoplayer2/source/MediaPeriod;->prepare(Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;J)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public readDiscontinuity()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/source/MediaPeriod;->readDiscontinuity()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public reevaluateBuffer(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/google/android/exoplayer2/source/MediaPeriod;->reevaluateBuffer(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public release()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodCallback:Lcom/google/android/exoplayer2/source/MediaPeriod$Callback;

    .line 3
    .line 4
    return-void
.end method

.method public seekToUs(J)J
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/google/android/exoplayer2/source/MediaPeriod;->seekToUs(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public selectTracks([Lcom/google/android/exoplayer2/trackselection/TrackSelection;[Z[Lcom/google/android/exoplayer2/source/SampleStream;[ZJ)J
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerHlsMediaPeriod;->mediaPeriodUpstream:Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 2
    .line 3
    invoke-interface/range {p0 .. p6}, Lcom/google/android/exoplayer2/source/MediaPeriod;->selectTracks([Lcom/google/android/exoplayer2/trackselection/TrackSelection;[Z[Lcom/google/android/exoplayer2/source/SampleStream;[ZJ)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method
