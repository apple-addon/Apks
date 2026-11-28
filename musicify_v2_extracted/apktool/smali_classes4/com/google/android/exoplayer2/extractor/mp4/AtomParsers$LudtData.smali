.class final Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "LudtData"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;
    }
.end annotation


# instance fields
.field albumLoudnessInfo:[Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;

.field trackLoudnessInfo:[Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    new-array v1, v0, [Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;

    .line 6
    .line 7
    iput-object v1, p0, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData;->trackLoudnessInfo:[Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;

    .line 8
    .line 9
    new-array v0, v0, [Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData;->albumLoudnessInfo:[Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public getTrackLoudness()F
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData;->trackLoudnessInfo:[Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    array-length v0, p0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    aget-object p0, p0, v0

    .line 11
    .line 12
    invoke-static {p0}, Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;->access$400(Lcom/google/android/exoplayer2/extractor/mp4/AtomParsers$LudtData$LoudnessInfo;)F

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0

    .line 17
    :cond_1
    :goto_0
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 18
    .line 19
    return p0
.end method
