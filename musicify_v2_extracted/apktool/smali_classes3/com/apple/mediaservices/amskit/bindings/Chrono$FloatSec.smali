.class public final Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/Chrono;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "FloatSec"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0004\u0010\u0007J\u0013\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u0003H\u0086 J\u0013\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u0006H\u0086 J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\u000c\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "seconds",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;",
        "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V",
        "allocate",
        "",
        "toSeconds",
        "",
        "toMilli",
        "toInstant",
        "Ljava/time/Instant;",
        "toDuration",
        "Ljava/time/Duration;",
        "Companion",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::FloatSec"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V
    .locals 1

    const-string v0, "seconds"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;->allocate(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V
    .locals 1

    const-string v0, "seconds"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;->allocate(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V

    return-void
.end method

.method public static final fromInstant(Ljava/time/Instant;)Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;->fromInstant(Ljava/time/Instant;)Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final fromSeconds(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec$Companion;->fromSeconds(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final native allocate(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public final native allocate(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public final toDuration()Ljava/time/Duration;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;->toMilli()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/time/Duration;->ofMillis(J)Ljava/time/Duration;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "ofMillis(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public final toInstant()Ljava/time/Instant;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;->toMilli()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/time/Instant;->ofEpochMilli(J)Ljava/time/Instant;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "ofEpochMilli(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public final toMilli()J
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/Chrono;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono;->access$toMilliseconds(Lcom/apple/mediaservices/amskit/bindings/Chrono;Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;->count()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public final toSeconds()J
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/Chrono;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono;->access$toSeconds(Lcom/apple/mediaservices/amskit/bindings/Chrono;Lcom/apple/mediaservices/amskit/bindings/Chrono$FloatSec;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;->count()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method
