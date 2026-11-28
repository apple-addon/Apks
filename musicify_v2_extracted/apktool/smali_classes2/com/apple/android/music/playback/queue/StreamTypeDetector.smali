.class public final Lcom/apple/android/music/playback/queue/StreamTypeDetector;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/StreamTypeDetector$BaseDetector;,
        Lcom/apple/android/music/playback/queue/StreamTypeDetector$Companion;,
        Lcom/apple/android/music/playback/queue/StreamTypeDetector$DetectorInterface;,
        Lcom/apple/android/music/playback/queue/StreamTypeDetector$M3u8Detector;,
        Lcom/apple/android/music/playback/queue/StreamTypeDetector$M3uDetector;,
        Lcom/apple/android/music/playback/queue/StreamTypeDetector$PlsDetector;,
        Lcom/apple/android/music/playback/queue/StreamTypeDetector$ShoutcastDetector;,
        Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u000b\u0008\u0007\u0018\u0000 \u00052\u00020\u0001:\u0008\u0004\u0005\u0006\u0007\u0008\t\n\u000bB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/StreamTypeDetector;",
        "",
        "<init>",
        "()V",
        "StreamType",
        "Companion",
        "DetectorInterface",
        "BaseDetector",
        "M3u8Detector",
        "M3uDetector",
        "PlsDetector",
        "ShoutcastDetector",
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


# static fields
.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/playback/queue/StreamTypeDetector$Companion;

.field private static final TAG:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/StreamTypeDetector$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/StreamTypeDetector$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/queue/StreamTypeDetector;->Companion:Lcom/apple/android/music/playback/queue/StreamTypeDetector$Companion;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/apple/android/music/playback/queue/StreamTypeDetector;->TAG:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/queue/StreamTypeDetector;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
