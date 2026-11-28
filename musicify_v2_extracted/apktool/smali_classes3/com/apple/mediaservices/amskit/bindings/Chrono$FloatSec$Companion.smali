.class public final Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0008\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;",
        "",
        "<init>",
        "()V",
        "fromInstant",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;",
        "instant",
        "Ljava/time/Instant;",
        "fromSeconds",
        "seconds",
        "",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromInstant(Ljava/time/Instant;)Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;
    .locals 3

    .line 1
    const-string p0, "instant"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/time/Instant;->toEpochMilli()J

    .line 11
    .line 12
    .line 13
    move-result-wide v1

    .line 14
    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;-><init>(J)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;-><init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public final fromSeconds(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;-><init>(J)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;-><init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method
