.class public final Lcom/apple/android/music/ttml/SongInfoTimeProcessor;
.super Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u00d1\u0001\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\"\u0010\u000c\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0008j\u0002`\u000b2\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0008j\u0002`\u000e2\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0008j\u0002`\u00102\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0008j\u0002`\u00122\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0008j\u0002`\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/android/music/ttml/SongInfoTimeProcessor;",
        "Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
        "songInfo",
        "",
        "songPositionInMs",
        "Lkotlin/Function3;",
        "Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;",
        "",
        "Lcom/apple/android/music/ttml/OnLineCallback;",
        "lineCallback",
        "Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;",
        "Lcom/apple/android/music/ttml/OnWordCallback;",
        "wordCallback",
        "Lcom/apple/android/music/ttml/OnBgWordCallback;",
        "bgWordCallback",
        "Lcom/apple/android/music/ttml/OnPrWordCallback;",
        "prWordCallback",
        "Lcom/apple/android/music/ttml/OnPrBgWordCallback;",
        "prBgWordCallback",
        "processEvents",
        "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;JLoi/q;Loi/q;Loi/q;Loi/q;Loi/q;)J",
        "",
        "apply",
        "applyLyricsOffset",
        "(Z)V",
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
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final applyLyricsOffset(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;->applyLyricsOffset_(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final processEvents(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;JLoi/q;Loi/q;Loi/q;Loi/q;Loi/q;)J
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
            "J",
            "Loi/q<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;)J"
        }
    .end annotation

    .line 1
    const-string v0, "songInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "lineCallback"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "wordCallback"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "bgWordCallback"

    .line 17
    .line 18
    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "prWordCallback"

    .line 22
    .line 23
    invoke-static {p7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "prBgWordCallback"

    .line 27
    .line 28
    invoke-static {p8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    move-object v0, p4

    .line 32
    new-instance p4, Lcom/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$lineEventCallback$1;

    .line 33
    .line 34
    invoke-direct {p4, v0}, Lcom/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$lineEventCallback$1;-><init>(Loi/q;)V

    .line 35
    .line 36
    .line 37
    move-object v0, p5

    .line 38
    new-instance p5, Lcom/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$wordEventCallback$1;

    .line 39
    .line 40
    invoke-direct {p5, v0}, Lcom/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$wordEventCallback$1;-><init>(Loi/q;)V

    .line 41
    .line 42
    .line 43
    move-object v0, p6

    .line 44
    new-instance p6, Lcom/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$bgWordEventCallback$1;

    .line 45
    .line 46
    invoke-direct {p6, v0}, Lcom/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$bgWordEventCallback$1;-><init>(Loi/q;)V

    .line 47
    .line 48
    .line 49
    move-object v0, p7

    .line 50
    new-instance p7, Lcom/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$prWordEventCallback$1;

    .line 51
    .line 52
    invoke-direct {p7, v0}, Lcom/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$prWordEventCallback$1;-><init>(Loi/q;)V

    .line 53
    .line 54
    .line 55
    move-object v0, p8

    .line 56
    new-instance p8, Lcom/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$prBgWordEventCallback$1;

    .line 57
    .line 58
    invoke-direct {p8, v0}, Lcom/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$prBgWordEventCallback$1;-><init>(Loi/q;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual/range {p0 .. p8}, Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;->processEvents_(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;JLcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative$OnLineEventCallback;Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative$OnWordEventCallback;Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative$OnBgWordEventCallback;Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative$OnPrWordEventCallback;Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative$OnPrBgWordEventCallback;)J

    .line 62
    .line 63
    .line 64
    move-result-wide p0

    .line 65
    invoke-virtual {p7}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p6}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p5}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p8}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 78
    .line 79
    .line 80
    return-wide p0
.end method
