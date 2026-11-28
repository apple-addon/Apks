.class public final Lcom/apple/android/music/playback/queue/StreamTypeDetector$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/StreamTypeDetector;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0016\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/StreamTypeDetector$Companion;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "streamTypeFromResponseBody",
        "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;",
        "body",
        "contentType",
        "app_fuseRelease"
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
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/StreamTypeDetector$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final streamTypeFromResponseBody(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;
    .locals 6

    .line 1
    const-string p0, "body"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "contentType"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/playback/queue/StreamTypeDetector$M3u8Detector;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/StreamTypeDetector$M3u8Detector;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lcom/apple/android/music/playback/queue/StreamTypeDetector$M3uDetector;

    .line 17
    .line 18
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/StreamTypeDetector$M3uDetector;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v1, Lcom/apple/android/music/playback/queue/StreamTypeDetector$PlsDetector;

    .line 22
    .line 23
    invoke-direct {v1}, Lcom/apple/android/music/playback/queue/StreamTypeDetector$PlsDetector;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v2, Lcom/apple/android/music/playback/queue/StreamTypeDetector$ShoutcastDetector;

    .line 27
    .line 28
    invoke-direct {v2}, Lcom/apple/android/music/playback/queue/StreamTypeDetector$ShoutcastDetector;-><init>()V

    .line 29
    .line 30
    .line 31
    const/4 v3, 0x4

    .line 32
    new-array v4, v3, [Lcom/apple/android/music/playback/queue/StreamTypeDetector$BaseDetector;

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    aput-object p0, v4, v5

    .line 36
    .line 37
    const/4 p0, 0x1

    .line 38
    aput-object v0, v4, p0

    .line 39
    .line 40
    const/4 v0, 0x2

    .line 41
    aput-object v1, v4, v0

    .line 42
    .line 43
    const/4 v0, 0x3

    .line 44
    aput-object v2, v4, v0

    .line 45
    .line 46
    sget-object v0, Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;->Unknown:Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;

    .line 47
    .line 48
    :goto_0
    if-ge v5, v3, :cond_2

    .line 49
    .line 50
    aget-object v1, v4, v5

    .line 51
    .line 52
    invoke-interface {v1, p1, p2}, Lcom/apple/android/music/playback/queue/StreamTypeDetector$DetectorInterface;->canUnderstandStream(Ljava/lang/String;Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-nez v2, :cond_0

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_0
    sget-object v2, Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;->Unknown:Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;

    .line 60
    .line 61
    if-ne v0, v2, :cond_1

    .line 62
    .line 63
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/StreamTypeDetector$DetectorInterface;->getType()Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    invoke-static {}, Lcom/apple/android/music/playback/queue/StreamTypeDetector;->access$getTAG$cp()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/StreamTypeDetector$DetectorInterface;->getType()Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    :goto_1
    add-int/2addr v5, p0

    .line 82
    goto :goto_0

    .line 83
    :cond_2
    return-object v0
.end method
