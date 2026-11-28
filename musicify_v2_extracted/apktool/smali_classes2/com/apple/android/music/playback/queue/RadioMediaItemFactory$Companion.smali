.class public final Lcom/apple/android/music/playback/queue/RadioMediaItemFactory$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/RadioMediaItemFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/RadioMediaItemFactory$Companion$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/RadioMediaItemFactory$Companion;",
        "",
        "<init>",
        "()V",
        "create",
        "Lcom/apple/android/music/playback/model/RadioMediaItem;",
        "streamType",
        "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;",
        "radioStation",
        "Lcom/apple/android/music/model/RadioStation;",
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
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/RadioMediaItemFactory$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final create(Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;Lcom/apple/android/music/model/RadioStation;)Lcom/apple/android/music/playback/model/RadioMediaItem;
    .locals 0

    .line 1
    const-string p0, "streamType"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "radioStation"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p2}, Lcom/apple/android/music/playback/queue/UtilsKt;->convertToPlaybackRadioStation(Lcom/apple/android/music/model/RadioStation;)Lcom/apple/android/music/playback/model/PlayerRadioStation;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p2, Lcom/apple/android/music/playback/queue/RadioMediaItemFactory$Companion$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    aget p1, p2, p1

    .line 22
    .line 23
    const/4 p2, 0x1

    .line 24
    if-eq p1, p2, :cond_4

    .line 25
    .line 26
    const/4 p2, 0x2

    .line 27
    if-eq p1, p2, :cond_3

    .line 28
    .line 29
    const/4 p2, 0x3

    .line 30
    if-eq p1, p2, :cond_2

    .line 31
    .line 32
    const/4 p2, 0x4

    .line 33
    if-eq p1, p2, :cond_1

    .line 34
    .line 35
    const/4 p2, 0x5

    .line 36
    if-ne p1, p2, :cond_0

    .line 37
    .line 38
    new-instance p1, Lcom/apple/android/music/playback/model/ShoutcastRadioMediaItem;

    .line 39
    .line 40
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/model/ShoutcastRadioMediaItem;-><init>(Lcom/apple/android/music/playback/model/PlayerRadioStation;)V

    .line 41
    .line 42
    .line 43
    return-object p1

    .line 44
    :cond_0
    new-instance p0, Lai/n;

    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_1
    new-instance p1, Lcom/apple/android/music/playback/model/ShoutcastRadioMediaItem;

    .line 51
    .line 52
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/model/ShoutcastRadioMediaItem;-><init>(Lcom/apple/android/music/playback/model/PlayerRadioStation;)V

    .line 53
    .line 54
    .line 55
    return-object p1

    .line 56
    :cond_2
    new-instance p1, Lcom/apple/android/music/playback/model/PlsRadioMediaItem;

    .line 57
    .line 58
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/model/PlsRadioMediaItem;-><init>(Lcom/apple/android/music/playback/model/PlayerRadioStation;)V

    .line 59
    .line 60
    .line 61
    return-object p1

    .line 62
    :cond_3
    new-instance p1, Lcom/apple/android/music/playback/model/M3uRadioMediaItem;

    .line 63
    .line 64
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/model/M3uRadioMediaItem;-><init>(Lcom/apple/android/music/playback/model/PlayerRadioStation;)V

    .line 65
    .line 66
    .line 67
    return-object p1

    .line 68
    :cond_4
    new-instance p1, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;

    .line 69
    .line 70
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;-><init>(Lcom/apple/android/music/playback/model/PlayerRadioStation;)V

    .line 71
    .line 72
    .line 73
    return-object p1
.end method
