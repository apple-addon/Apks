.class public final Lcom/apple/android/music/playback/player/PlaybackFormat$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/PlaybackFormat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/PlaybackFormat$Companion;",
        "",
        "<init>",
        "()V",
        "serialVersionUID",
        "",
        "TAG",
        "",
        "audioGroupIdBitratePattern",
        "Ljava/util/regex/Pattern;",
        "fromFormat",
        "Lcom/apple/android/music/playback/player/PlaybackFormat;",
        "format",
        "Lcom/google/android/exoplayer2/Format;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromFormat(Lcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 3

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object v0, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object v0, p0

    .line 8
    :goto_0
    if-eqz p1, :cond_2

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    new-instance p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;-><init>()V

    .line 16
    .line 17
    .line 18
    iget v1, p1, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 19
    .line 20
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->bitDepth(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    iget v1, p1, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->sampleRate(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const-string v1, "toLowerCase(...)"

    .line 37
    .line 38
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v1, "audio/"

    .line 42
    .line 43
    const-string v2, ""

    .line 44
    .line 45
    invoke-static {v0, v1, v2}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->codecMimeType(Ljava/lang/String;)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    iget-object v0, p1, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->codecs(Ljava/lang/String;)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    iget v0, p1, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 60
    .line 61
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->bitRate(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    iget v0, p1, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 66
    .line 67
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->channelCount(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-static {p1}, Lcom/apple/android/music/playback/util/MediaPlayerUtil;->getAudioGroupIdFromFormat(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->audioGroupId(Ljava/lang/String;)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->build()Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    :cond_2
    :goto_1
    return-object p0
.end method
