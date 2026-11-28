.class Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$1;
.super Lcom/google/android/exoplayer2/upstream/DefaultLoadErrorHandlingPolicy;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->createPeriodUpstream(Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$1;->this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/google/android/exoplayer2/upstream/DefaultLoadErrorHandlingPolicy;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getRetryDelayMsFor(IJLjava/io/IOException;I)J
    .locals 6

    .line 1
    instance-of v0, p4, Lcom/google/android/exoplayer2/appleextersion/CorruptedFileException;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of v0, p4, Lcom/apple/android/music/playback/drm/exceptions/DrmLicenseKeyException;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    instance-of v0, p4, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    instance-of v0, p4, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    :goto_1
    const/4 v1, 0x3

    .line 22
    if-lt p5, v1, :cond_3

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    const/4 p2, 0x4

    .line 27
    if-ne p1, p2, :cond_2

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$1;->this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

    .line 30
    .line 31
    invoke-static {p0, p4}, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;->k(Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;Ljava/io/IOException;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    const-wide p0, -0x7fffffffffffffffL    # -4.9E-324

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    return-wide p0

    .line 40
    :cond_3
    move-object v0, p0

    .line 41
    move v1, p1

    .line 42
    move-wide v2, p2

    .line 43
    move-object v4, p4

    .line 44
    move v5, p5

    .line 45
    invoke-super/range {v0 .. v5}, Lcom/google/android/exoplayer2/upstream/DefaultLoadErrorHandlingPolicy;->getRetryDelayMsFor(IJLjava/io/IOException;I)J

    .line 46
    .line 47
    .line 48
    move-result-wide p0

    .line 49
    return-wide p0
.end method
