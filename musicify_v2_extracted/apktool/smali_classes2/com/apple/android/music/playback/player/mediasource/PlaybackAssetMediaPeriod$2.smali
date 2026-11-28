.class Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$2;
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
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod$2;->this$0:Lcom/apple/android/music/playback/player/mediasource/PlaybackAssetMediaPeriod;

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
    instance-of v0, p4, Lcom/google/android/exoplayer2/upstream/HttpDataSource$InvalidResponseCodeException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/google/android/exoplayer2/upstream/HttpDataSource$InvalidResponseCodeException;

    .line 7
    .line 8
    iget v0, v0, Lcom/google/android/exoplayer2/upstream/HttpDataSource$InvalidResponseCodeException;->responseCode:I

    .line 9
    .line 10
    const/16 v1, 0x1a0

    .line 11
    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    const-wide p0, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    return-wide p0

    .line 20
    :cond_0
    move-object v0, p0

    .line 21
    move v1, p1

    .line 22
    move-wide v2, p2

    .line 23
    move-object v4, p4

    .line 24
    move v5, p5

    .line 25
    invoke-super/range {v0 .. v5}, Lcom/google/android/exoplayer2/upstream/DefaultLoadErrorHandlingPolicy;->getRetryDelayMsFor(IJLjava/io/IOException;I)J

    .line 26
    .line 27
    .line 28
    move-result-wide p0

    .line 29
    return-wide p0
.end method
