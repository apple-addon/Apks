.class public final Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/PlayerTrackSelector;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "FormatScore"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;",
        ">;"
    }
.end annotation


# static fields
.field private static final CODEC_AAC:I = 0x1

.field private static final CODEC_ALAC:I = 0x2

.field private static final CODEC_EAC3_JOC:I = 0x3

.field private static final CODEC_UNKNOWN:I


# instance fields
.field private final bitDepth:I

.field private final bitrate:I

.field private final channelCount:I

.field private final codecScore:I

.field private final sampleRate:I


# direct methods
.method public constructor <init>(Lcom/google/android/exoplayer2/Format;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->k(Lcom/google/android/exoplayer2/Format;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->codecScore:I

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->l(Lcom/google/android/exoplayer2/Format;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->codecScore:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-static {p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->m(Lcom/google/android/exoplayer2/Format;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    const/4 v0, 0x3

    .line 31
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->codecScore:I

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 v0, 0x0

    .line 35
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->codecScore:I

    .line 36
    .line 37
    :goto_0
    iget v0, p1, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 38
    .line 39
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->channelCount:I

    .line 40
    .line 41
    iget v0, p1, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 42
    .line 43
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->sampleRate:I

    .line 44
    .line 45
    iget v0, p1, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 46
    .line 47
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->bitrate:I

    .line 48
    .line 49
    iget p1, p1, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 50
    .line 51
    iput p1, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->bitDepth:I

    .line 52
    .line 53
    return-void
.end method

.method private static compareInts(II)I
    .locals 0

    .line 1
    if-le p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    if-le p1, p0, :cond_1

    .line 6
    .line 7
    const/4 p0, -0x1

    .line 8
    return p0

    .line 9
    :cond_1
    const/4 p0, 0x0

    .line 10
    return p0
.end method


# virtual methods
.method public compareTo(Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;)I
    .locals 2

    .line 2
    iget v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->codecScore:I

    iget v1, p1, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->codecScore:I

    if-eq v0, v1, :cond_0

    .line 3
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->compareInts(II)I

    move-result p0

    return p0

    .line 4
    :cond_0
    iget v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->channelCount:I

    iget v1, p1, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->channelCount:I

    if-eq v0, v1, :cond_1

    .line 5
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->compareInts(II)I

    move-result p0

    return p0

    .line 6
    :cond_1
    iget v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->sampleRate:I

    iget v1, p1, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->sampleRate:I

    if-eq v0, v1, :cond_2

    .line 7
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->compareInts(II)I

    move-result p0

    return p0

    .line 8
    :cond_2
    iget v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->bitrate:I

    iget v1, p1, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->bitrate:I

    if-eq v0, v1, :cond_3

    .line 9
    invoke-static {v0, v1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->compareInts(II)I

    move-result p0

    return p0

    .line 10
    :cond_3
    iget p0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->bitDepth:I

    iget p1, p1, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->bitDepth:I

    if-eq p0, p1, :cond_4

    .line 11
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->compareInts(II)I

    move-result p0

    return p0

    :cond_4
    const/4 p0, 0x0

    return p0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->compareTo(Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;)I

    move-result p0

    return p0
.end method
