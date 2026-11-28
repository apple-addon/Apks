.class public final Lcom/apple/android/music/playback/player/PlaybackFormat;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;,
        Lcom/apple/android/music/playback/player/PlaybackFormat$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0005\u0008\u0086\u0008\u0018\u0000 &2\u00020\u0001:\u0002%&BE\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0006\u0010\u0015\u001a\u00020\u0003J\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0007J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c2\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003JS\u0010\u001e\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00072\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00032\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\u0008\u0010!\u001a\u0004\u0018\u00010\"H\u00d6\u0003J\t\u0010#\u001a\u00020\u0003H\u00d6\u0001J\t\u0010$\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011R\u0013\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0011\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/PlaybackFormat;",
        "Ljava/io/Serializable;",
        "bitDepth",
        "",
        "bitRate",
        "sampleRate",
        "codecMimeType",
        "",
        "codecs",
        "channelCount",
        "audioGroupId",
        "<init>",
        "(IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V",
        "getBitDepth",
        "()I",
        "getSampleRate",
        "getCodecMimeType",
        "()Ljava/lang/String;",
        "getCodecs",
        "getChannelCount",
        "getAudioGroupId",
        "getBitRate",
        "getChannelConfig",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "copy",
        "equals",
        "",
        "other",
        "",
        "hashCode",
        "toString",
        "Builder",
        "Companion",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/player/PlaybackFormat$Companion;

.field private static final TAG:Ljava/lang/String;

.field private static final audioGroupIdBitratePattern:Ljava/util/regex/Pattern;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private final audioGroupId:Ljava/lang/String;

.field private final bitDepth:I

.field private final bitRate:I

.field private final channelCount:I

.field private final codecMimeType:Ljava/lang/String;

.field private final codecs:Ljava/lang/String;

.field private final sampleRate:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/PlaybackFormat$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/PlaybackFormat$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/PlaybackFormat;->Companion:Lcom/apple/android/music/playback/player/PlaybackFormat$Companion;

    .line 8
    .line 9
    const-string v0, "PlaybackFormat"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/player/PlaybackFormat;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "([0-9]+)$"

    .line 14
    .line 15
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "compile(...)"

    .line 20
    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lcom/apple/android/music/playback/player/PlaybackFormat;->audioGroupIdBitratePattern:Ljava/util/regex/Pattern;

    .line 25
    .line 26
    return-void
.end method

.method private constructor <init>(IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitDepth:I

    .line 4
    iput p2, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitRate:I

    .line 5
    iput p3, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->sampleRate:I

    .line 6
    iput-object p4, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecMimeType:Ljava/lang/String;

    .line 7
    iput-object p5, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecs:Ljava/lang/String;

    .line 8
    iput p6, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->channelCount:I

    .line 9
    iput-object p7, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->audioGroupId:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/playback/player/PlaybackFormat;-><init>(IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    return-void
.end method

.method private final component2()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitRate:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/player/PlaybackFormat;IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/Object;)Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 0

    .line 1
    and-int/lit8 p9, p8, 0x1

    .line 2
    .line 3
    if-eqz p9, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitDepth:I

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p9, p8, 0x2

    .line 8
    .line 9
    if-eqz p9, :cond_1

    .line 10
    .line 11
    iget p2, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitRate:I

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p9, p8, 0x4

    .line 14
    .line 15
    if-eqz p9, :cond_2

    .line 16
    .line 17
    iget p3, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->sampleRate:I

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p9, p8, 0x8

    .line 20
    .line 21
    if-eqz p9, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecMimeType:Ljava/lang/String;

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p9, p8, 0x10

    .line 26
    .line 27
    if-eqz p9, :cond_4

    .line 28
    .line 29
    iget-object p5, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecs:Ljava/lang/String;

    .line 30
    .line 31
    :cond_4
    and-int/lit8 p9, p8, 0x20

    .line 32
    .line 33
    if-eqz p9, :cond_5

    .line 34
    .line 35
    iget p6, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->channelCount:I

    .line 36
    .line 37
    :cond_5
    and-int/lit8 p8, p8, 0x40

    .line 38
    .line 39
    if-eqz p8, :cond_6

    .line 40
    .line 41
    iget-object p7, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->audioGroupId:Ljava/lang/String;

    .line 42
    .line 43
    :cond_6
    move p8, p6

    .line 44
    move-object p9, p7

    .line 45
    move-object p6, p4

    .line 46
    move-object p7, p5

    .line 47
    move p4, p2

    .line 48
    move p5, p3

    .line 49
    move-object p2, p0

    .line 50
    move p3, p1

    .line 51
    invoke-virtual/range {p2 .. p9}, Lcom/apple/android/music/playback/player/PlaybackFormat;->copy(IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public static final fromFormat(Lcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/PlaybackFormat;->Companion:Lcom/apple/android/music/playback/player/PlaybackFormat$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Companion;->fromFormat(Lcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final component1()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitDepth:I

    .line 2
    .line 3
    return p0
.end method

.method public final component3()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->sampleRate:I

    .line 2
    .line 3
    return p0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecMimeType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecs:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->channelCount:I

    .line 2
    .line 3
    return p0
.end method

.method public final component7()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->audioGroupId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 8

    .line 1
    const-string p0, "codecMimeType"

    .line 2
    .line 3
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 7
    .line 8
    move v1, p1

    .line 9
    move v2, p2

    .line 10
    move v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move-object v5, p5

    .line 13
    move v6, p6

    .line 14
    move-object v7, p7

    .line 15
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/playback/player/PlaybackFormat;-><init>(IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 16
    .line 17
    .line 18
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
    instance-of v1, p1, Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 12
    .line 13
    iget v1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitDepth:I

    .line 14
    .line 15
    iget v3, p1, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitDepth:I

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget v1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitRate:I

    .line 21
    .line 22
    iget v3, p1, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitRate:I

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget v1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->sampleRate:I

    .line 28
    .line 29
    iget v3, p1, Lcom/apple/android/music/playback/player/PlaybackFormat;->sampleRate:I

    .line 30
    .line 31
    if-eq v1, v3, :cond_4

    .line 32
    .line 33
    return v2

    .line 34
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecMimeType:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v3, p1, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecMimeType:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_5

    .line 43
    .line 44
    return v2

    .line 45
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecs:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v3, p1, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecs:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_6

    .line 54
    .line 55
    return v2

    .line 56
    :cond_6
    iget v1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->channelCount:I

    .line 57
    .line 58
    iget v3, p1, Lcom/apple/android/music/playback/player/PlaybackFormat;->channelCount:I

    .line 59
    .line 60
    if-eq v1, v3, :cond_7

    .line 61
    .line 62
    return v2

    .line 63
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->audioGroupId:Ljava/lang/String;

    .line 64
    .line 65
    iget-object p1, p1, Lcom/apple/android/music/playback/player/PlaybackFormat;->audioGroupId:Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-nez p0, :cond_8

    .line 72
    .line 73
    return v2

    .line 74
    :cond_8
    return v0
.end method

.method public final getAudioGroupId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->audioGroupId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBitDepth()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitDepth:I

    .line 2
    .line 3
    return p0
.end method

.method public final getBitRate()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecMimeType:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "alac"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v0, v1, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_4

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->audioGroupId:Ljava/lang/String;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v1, Lcom/apple/android/music/playback/player/PlaybackFormat;->audioGroupIdBitratePattern:Ljava/util/regex/Pattern;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    iget p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitRate:I

    .line 30
    .line 31
    return p0

    .line 32
    :cond_1
    invoke-virtual {v0, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    iget p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitRate:I

    .line 39
    .line 40
    return p0

    .line 41
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecMimeType:Ljava/lang/String;

    .line 42
    .line 43
    const-string v3, "eac3"

    .line 44
    .line 45
    invoke-static {v1, v3, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_3

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-lez v1, :cond_3

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v1, "substring(...)"

    .line 63
    .line 64
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    :try_start_0
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    mul-int/lit16 p0, p0, 0x3e8

    .line 72
    .line 73
    return p0

    .line 74
    :catch_0
    iget p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitRate:I

    .line 75
    .line 76
    return p0

    .line 77
    :cond_4
    :goto_0
    iget p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitRate:I

    .line 78
    .line 79
    return p0
.end method

.method public final getChannelConfig()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecMimeType:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const v1, -0x4d1853c3

    .line 8
    .line 9
    .line 10
    if-eq v0, v1, :cond_4

    .line 11
    .line 12
    const v1, 0x17851

    .line 13
    .line 14
    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const v1, 0x2f61cc

    .line 18
    .line 19
    .line 20
    if-eq v0, v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-string v0, "eac3"

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const-string p0, "7.1"

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_2
    const-string v0, "ac3"

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-nez p0, :cond_3

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    const-string p0, "5.1"

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_4
    const-string v0, "eac3-joc"

    .line 48
    .line 49
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-nez p0, :cond_5

    .line 54
    .line 55
    :goto_0
    const-string p0, "stereo"

    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_5
    const-string p0, "ATMOS"

    .line 59
    .line 60
    return-object p0
.end method

.method public final getChannelCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->channelCount:I

    .line 2
    .line 3
    return p0
.end method

.method public final getCodecMimeType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecMimeType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCodecs()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecs:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSampleRate()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->sampleRate:I

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitDepth:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitRate:I

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v2, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->sampleRate:I

    .line 17
    .line 18
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecMimeType:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecs:Ljava/lang/String;

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    move v2, v3

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    :goto_0
    add-int/2addr v0, v2

    .line 40
    mul-int/2addr v0, v1

    .line 41
    iget v2, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->channelCount:I

    .line 42
    .line 43
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->audioGroupId:Ljava/lang/String;

    .line 48
    .line 49
    if-nez p0, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    :goto_1
    add-int/2addr v0, v3

    .line 57
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitDepth:I

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->bitRate:I

    .line 4
    .line 5
    iget v2, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->sampleRate:I

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecMimeType:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->codecs:Ljava/lang/String;

    .line 10
    .line 11
    iget v5, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->channelCount:I

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat;->audioGroupId:Ljava/lang/String;

    .line 14
    .line 15
    const-string v6, "PlaybackFormat(bitDepth="

    .line 16
    .line 17
    const-string v7, ", bitRate="

    .line 18
    .line 19
    const-string v8, ", sampleRate="

    .line 20
    .line 21
    invoke-static {v6, v0, v7, v1, v8}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, ", codecMimeType="

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", codecs="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v1, ", channelCount="

    .line 42
    .line 43
    const-string v2, ", audioGroupId="

    .line 44
    .line 45
    invoke-static {v0, v4, v1, v5, v2}, LJ3/B;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v1, ")"

    .line 49
    .line 50
    invoke-static {v0, p0, v1}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method
