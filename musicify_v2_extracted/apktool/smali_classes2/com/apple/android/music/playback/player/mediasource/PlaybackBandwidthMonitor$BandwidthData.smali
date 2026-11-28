.class Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "BandwidthData"
.end annotation


# instance fields
.field bytesTransferred:J

.field endTime:J

.field final startTime:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;->startTime:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getBitrate()J
    .locals 8

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;->endTime:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    :cond_0
    iget-wide v4, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;->startTime:J

    .line 14
    .line 15
    sub-long/2addr v0, v4

    .line 16
    const-wide/16 v4, 0x3e8

    .line 17
    .line 18
    div-long/2addr v0, v4

    .line 19
    cmp-long v6, v0, v2

    .line 20
    .line 21
    if-nez v6, :cond_1

    .line 22
    .line 23
    return-wide v2

    .line 24
    :cond_1
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackBandwidthMonitor$BandwidthData;->bytesTransferred:J

    .line 25
    .line 26
    const-wide/16 v6, 0x8

    .line 27
    .line 28
    mul-long/2addr v2, v6

    .line 29
    div-long/2addr v2, v4

    .line 30
    div-long/2addr v2, v0

    .line 31
    return-wide v2
.end method
