.class public final Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "NormalizationData"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\r\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0007\u0008\u0086\u0008\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010\u0013\u001a\u00020\u0014H\u0016J\u0008\u0010\u0015\u001a\u00020\u0016H\u0016J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u001c\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u000b\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;",
        "",
        "avgPerceivedPowerCoeff",
        "",
        "maxPerceivedPowerCoeff",
        "maxPerceivedPowerMsec",
        "peakAmplitude",
        "peakAmplitudeMsec",
        "<init>",
        "([I[I[I[I[I)V",
        "getAvgPerceivedPowerCoeff",
        "()[I",
        "getMaxPerceivedPowerCoeff",
        "getMaxPerceivedPowerMsec",
        "getPeakAmplitude",
        "getPeakAmplitudeMsec",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "copy",
        "ExoPlayerCore_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final avgPerceivedPowerCoeff:[I

.field private final maxPerceivedPowerCoeff:[I

.field private final maxPerceivedPowerMsec:[I

.field private final peakAmplitude:[I

.field private final peakAmplitudeMsec:[I


# direct methods
.method public constructor <init>([I[I[I[I[I)V
    .locals 1

    .line 1
    const-string v0, "avgPerceivedPowerCoeff"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "maxPerceivedPowerCoeff"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "maxPerceivedPowerMsec"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "peakAmplitude"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "peakAmplitudeMsec"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->avgPerceivedPowerCoeff:[I

    .line 30
    .line 31
    iput-object p2, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerCoeff:[I

    .line 32
    .line 33
    iput-object p3, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerMsec:[I

    .line 34
    .line 35
    iput-object p4, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitude:[I

    .line 36
    .line 37
    iput-object p5, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitudeMsec:[I

    .line 38
    .line 39
    return-void
.end method

.method public static synthetic copy$default(Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;[I[I[I[I[IILjava/lang/Object;)Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;
    .locals 0

    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->avgPerceivedPowerCoeff:[I

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 8
    .line 9
    if-eqz p7, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerCoeff:[I

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p7, p6, 0x4

    .line 14
    .line 15
    if-eqz p7, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerMsec:[I

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p7, p6, 0x8

    .line 20
    .line 21
    if-eqz p7, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitude:[I

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p6, p6, 0x10

    .line 26
    .line 27
    if-eqz p6, :cond_4

    .line 28
    .line 29
    iget-object p5, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitudeMsec:[I

    .line 30
    .line 31
    :cond_4
    move-object p6, p4

    .line 32
    move-object p7, p5

    .line 33
    move-object p4, p2

    .line 34
    move-object p5, p3

    .line 35
    move-object p2, p0

    .line 36
    move-object p3, p1

    .line 37
    invoke-virtual/range {p2 .. p7}, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->copy([I[I[I[I[I)Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method


# virtual methods
.method public final component1()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->avgPerceivedPowerCoeff:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerCoeff:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerMsec:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitude:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitudeMsec:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy([I[I[I[I[I)Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;
    .locals 6

    .line 1
    const-string p0, "avgPerceivedPowerCoeff"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "maxPerceivedPowerCoeff"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "maxPerceivedPowerMsec"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "peakAmplitude"

    .line 17
    .line 18
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "peakAmplitudeMsec"

    .line 22
    .line 23
    invoke-static {p5, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;

    .line 27
    .line 28
    move-object v1, p1

    .line 29
    move-object v2, p2

    .line 30
    move-object v3, p3

    .line 31
    move-object v4, p4

    .line 32
    move-object v5, p5

    .line 33
    invoke-direct/range {v0 .. v5}, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;-><init>([I[I[I[I[I)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 v1, 0x0

    .line 13
    :goto_0
    const-class v2, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    return v2

    .line 23
    :cond_2
    const-string v1, "null cannot be cast to non-null type com.google.android.exoplayer2.extractor.LoudnessInfoHolder.Companion.NormalizationData"

    .line 24
    .line 25
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast p1, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->avgPerceivedPowerCoeff:[I

    .line 31
    .line 32
    iget-object v3, p1, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->avgPerceivedPowerCoeff:[I

    .line 33
    .line 34
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([I[I)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_3

    .line 39
    .line 40
    return v2

    .line 41
    :cond_3
    iget-object v1, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerCoeff:[I

    .line 42
    .line 43
    iget-object v3, p1, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerCoeff:[I

    .line 44
    .line 45
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([I[I)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_4

    .line 50
    .line 51
    return v2

    .line 52
    :cond_4
    iget-object v1, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerMsec:[I

    .line 53
    .line 54
    iget-object v3, p1, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerMsec:[I

    .line 55
    .line 56
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([I[I)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_5

    .line 61
    .line 62
    return v2

    .line 63
    :cond_5
    iget-object v1, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitude:[I

    .line 64
    .line 65
    iget-object v3, p1, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitude:[I

    .line 66
    .line 67
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([I[I)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_6

    .line 72
    .line 73
    return v2

    .line 74
    :cond_6
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitudeMsec:[I

    .line 75
    .line 76
    iget-object p1, p1, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitudeMsec:[I

    .line 77
    .line 78
    invoke-static {p0, p1}, Ljava/util/Arrays;->equals([I[I)Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    if-nez p0, :cond_7

    .line 83
    .line 84
    return v2

    .line 85
    :cond_7
    return v0
.end method

.method public final getAvgPerceivedPowerCoeff()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->avgPerceivedPowerCoeff:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMaxPerceivedPowerCoeff()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerCoeff:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMaxPerceivedPowerMsec()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerMsec:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPeakAmplitude()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitude:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPeakAmplitudeMsec()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitudeMsec:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->avgPerceivedPowerCoeff:[I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerCoeff:[I

    .line 10
    .line 11
    invoke-static {v1}, Ljava/util/Arrays;->hashCode([I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 17
    .line 18
    iget-object v0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerMsec:[I

    .line 19
    .line 20
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([I)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object v1, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitude:[I

    .line 28
    .line 29
    invoke-static {v1}, Ljava/util/Arrays;->hashCode([I)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v1, v0

    .line 34
    mul-int/lit8 v1, v1, 0x1f

    .line 35
    .line 36
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitudeMsec:[I

    .line 37
    .line 38
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([I)I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    add-int/2addr p0, v1

    .line 43
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "NormalizationData[avgPerceivedPowerCoeff: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->avgPerceivedPowerCoeff:[I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aget v1, v1, v2

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v3, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->avgPerceivedPowerCoeff:[I

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    aget v3, v3, v4

    .line 25
    .line 26
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v3, ", maxPerceivedPowerCoeff: "

    .line 30
    .line 31
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-object v3, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerCoeff:[I

    .line 35
    .line 36
    aget v3, v3, v2

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    iget-object v3, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerCoeff:[I

    .line 45
    .line 46
    aget v3, v3, v4

    .line 47
    .line 48
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v3, ", maxPerceivedPowerMsec: "

    .line 52
    .line 53
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object v3, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerMsec:[I

    .line 57
    .line 58
    aget v3, v3, v2

    .line 59
    .line 60
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    iget-object v3, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->maxPerceivedPowerMsec:[I

    .line 67
    .line 68
    aget v3, v3, v4

    .line 69
    .line 70
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v3, ", peakAmplitude: "

    .line 74
    .line 75
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v3, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitude:[I

    .line 79
    .line 80
    aget v3, v3, v2

    .line 81
    .line 82
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object v3, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitude:[I

    .line 89
    .line 90
    aget v3, v3, v4

    .line 91
    .line 92
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v3, ", peakAmplitudeMsec: "

    .line 96
    .line 97
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    iget-object v3, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitudeMsec:[I

    .line 101
    .line 102
    aget v2, v3, v2

    .line 103
    .line 104
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    iget-object p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->peakAmplitudeMsec:[I

    .line 111
    .line 112
    aget p0, p0, v4

    .line 113
    .line 114
    const/16 v1, 0x5d

    .line 115
    .line 116
    invoke-static {v0, p0, v1}, LJ3/x;->d(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0
.end method
