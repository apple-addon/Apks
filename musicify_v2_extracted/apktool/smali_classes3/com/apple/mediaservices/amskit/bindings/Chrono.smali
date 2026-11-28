.class public final Lcom/apple/mediaservices/amskit/bindings/Chrono;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;,
        Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;,
        Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;,
        Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;,
        Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;,
        Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u00c7\u0002\u0018\u00002\u00020\u0001:\u0006\u000c\r\u000e\u000f\u0010\u0011B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 J\u0013\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0008H\u0083 J\u0013\u0010\t\u001a\u00020\n2\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 J\u0013\u0010\t\u001a\u00020\n2\u0008\u0008\u0001\u0010\u000b\u001a\u00020\u0008H\u0083 \u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/Chrono;",
        "",
        "<init>",
        "()V",
        "toMilliseconds",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;",
        "nano",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;",
        "toSeconds",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;",
        "time",
        "Minutes",
        "Milliseconds",
        "NanoSeconds",
        "Seconds",
        "TimePoint",
        "FloatSec",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "<chrono>",
        "AMSKit/Core/Time/Clock.hpp"
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/bindings/Chrono;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/Chrono;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/Chrono;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/Chrono;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$toMilliseconds(Lcom/apple/mediaservices/amskit/bindings/Chrono;Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono;->toMilliseconds(Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$toMilliseconds(Lcom/apple/mediaservices/amskit/bindings/Chrono;Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono;->toMilliseconds(Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$toSeconds(Lcom/apple/mediaservices/amskit/bindings/Chrono;Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono;->toSeconds(Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$toSeconds(Lcom/apple/mediaservices/amskit/bindings/Chrono;Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono;->toSeconds(Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;

    move-result-object p0

    return-object p0
.end method

.method private final native toMilliseconds(Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::chrono::duration_cast<std::chrono::milliseconds>"
        }
    .end annotation
.end method

.method private final native toMilliseconds(Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::chrono::duration_cast<std::chrono::milliseconds>"
        }
    .end annotation
.end method

.method private final native toSeconds(Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::chrono::duration_cast<std::chrono::seconds>"
        }
    .end annotation
.end method

.method private final native toSeconds(Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::chrono::duration_cast<std::chrono::seconds>"
        }
    .end annotation
.end method
