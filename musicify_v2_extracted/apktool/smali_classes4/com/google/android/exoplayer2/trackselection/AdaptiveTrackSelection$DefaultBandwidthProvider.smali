.class final Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$DefaultBandwidthProvider;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$BandwidthProvider;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DefaultBandwidthProvider"
.end annotation


# instance fields
.field private allocationCheckpoints:[[J

.field private final bandwidthFraction:F

.field private final bandwidthMeter:Lcom/google/android/exoplayer2/upstream/BandwidthMeter;

.field private final reservedBandwidth:J


# direct methods
.method public constructor <init>(Lcom/google/android/exoplayer2/upstream/BandwidthMeter;FJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$DefaultBandwidthProvider;->bandwidthMeter:Lcom/google/android/exoplayer2/upstream/BandwidthMeter;

    .line 5
    .line 6
    iput p2, p0, Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$DefaultBandwidthProvider;->bandwidthFraction:F

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$DefaultBandwidthProvider;->reservedBandwidth:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public experimental_setBandwidthAllocationCheckpoints([[J)V
    .locals 2

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x2

    .line 3
    if-lt v0, v1, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, Lcom/google/android/exoplayer2/util/Assertions;->checkArgument(Z)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$DefaultBandwidthProvider;->allocationCheckpoints:[[J

    .line 12
    .line 13
    return-void
.end method

.method public getAllocatedBandwidth()J
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$DefaultBandwidthProvider;->bandwidthMeter:Lcom/google/android/exoplayer2/upstream/BandwidthMeter;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/exoplayer2/upstream/BandwidthMeter;->getBitrateEstimate()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    long-to-float v0, v0

    .line 8
    iget v1, p0, Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$DefaultBandwidthProvider;->bandwidthFraction:F

    .line 9
    .line 10
    mul-float/2addr v0, v1

    .line 11
    float-to-long v0, v0

    .line 12
    iget-wide v2, p0, Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$DefaultBandwidthProvider;->reservedBandwidth:J

    .line 13
    .line 14
    sub-long/2addr v0, v2

    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    iget-object v2, p0, Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$DefaultBandwidthProvider;->allocationCheckpoints:[[J

    .line 22
    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    return-wide v0

    .line 26
    :cond_0
    const/4 v2, 0x1

    .line 27
    move v3, v2

    .line 28
    :goto_0
    iget-object v4, p0, Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$DefaultBandwidthProvider;->allocationCheckpoints:[[J

    .line 29
    .line 30
    array-length v5, v4

    .line 31
    sub-int/2addr v5, v2

    .line 32
    const/4 v6, 0x0

    .line 33
    if-ge v3, v5, :cond_1

    .line 34
    .line 35
    aget-object v5, v4, v3

    .line 36
    .line 37
    aget-wide v7, v5, v6

    .line 38
    .line 39
    cmp-long v5, v7, v0

    .line 40
    .line 41
    if-gez v5, :cond_1

    .line 42
    .line 43
    add-int/lit8 v3, v3, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    add-int/lit8 p0, v3, -0x1

    .line 47
    .line 48
    aget-object p0, v4, p0

    .line 49
    .line 50
    aget-object v3, v4, v3

    .line 51
    .line 52
    aget-wide v4, p0, v6

    .line 53
    .line 54
    sub-long/2addr v0, v4

    .line 55
    long-to-float v0, v0

    .line 56
    aget-wide v6, v3, v6

    .line 57
    .line 58
    sub-long/2addr v6, v4

    .line 59
    long-to-float v1, v6

    .line 60
    div-float/2addr v0, v1

    .line 61
    aget-wide v4, p0, v2

    .line 62
    .line 63
    aget-wide v1, v3, v2

    .line 64
    .line 65
    sub-long/2addr v1, v4

    .line 66
    long-to-float p0, v1

    .line 67
    mul-float/2addr v0, p0

    .line 68
    float-to-long v0, v0

    .line 69
    add-long/2addr v4, v0

    .line 70
    return-wide v4
.end method
