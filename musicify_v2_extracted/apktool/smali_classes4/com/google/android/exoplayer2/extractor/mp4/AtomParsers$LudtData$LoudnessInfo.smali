.class final Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "LoudnessInfo"
.end annotation


# instance fields
.field private loudness:F

.field private loudnessType:I

.field private samplePeak:F

.field private truePeak:F


# direct methods
.method public constructor <init>(IFFF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;->loudnessType:I

    .line 5
    .line 6
    iput p2, p0, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;->loudness:F

    .line 7
    .line 8
    iput p3, p0, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;->truePeak:F

    .line 9
    .line 10
    iput p4, p0, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;->samplePeak:F

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic access$300(Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;->loudnessType:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$400(Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;->loudness:F

    .line 2
    .line 3
    return p0
.end method
