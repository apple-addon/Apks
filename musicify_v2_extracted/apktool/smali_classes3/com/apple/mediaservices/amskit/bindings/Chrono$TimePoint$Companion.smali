.class public final Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u0008J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000bH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0008J\u0015\u0010\u0016\u001a\u00020\u0013*\u0004\u0018\u00010\u0006H\u0000\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;",
        "",
        "<init>",
        "()V",
        "",
        "ms",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "fromMilliseconds",
        "(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "s",
        "fromSeconds",
        "Ljava/time/Instant;",
        "instant",
        "fromInstant",
        "(Ljava/time/Instant;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "LHj/a;",
        "connectionStartTime",
        "fromDuration-LRDsOJo",
        "fromDuration",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;",
        "toOptional$AMSKit_fullRelease",
        "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;",
        "toOptional",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromDuration-LRDsOJo(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0

    .line 1
    invoke-static {p1, p2}, LHj/a;->n(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->fromMilliseconds(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final fromInstant(Ljava/time/Instant;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 2

    .line 1
    const-string p0, "instant"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/time/Instant;->toEpochMilli()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->fromMilliseconds(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final fromMilliseconds(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;-><init>(J)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;-><init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final fromSeconds(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;-><init>(J)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;-><init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;-><init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
