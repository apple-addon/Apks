.class public final Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/Chrono;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "NanoSeconds"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u0008\u001a\u00020\tJ\t\u0010\n\u001a\u00020\u000bH\u0086 \u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "toMilliseconds",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;",
        "toSeconds",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;",
        "toInstant",
        "Ljava/time/Instant;",
        "count",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::chrono::nanoseconds"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final native count()J
.end method

.method public final toInstant()Ljava/time/Instant;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;->toSeconds()Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;->count()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Ljava/time/Instant;->ofEpochSecond(J)Ljava/time/Instant;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v0, "ofEpochSecond(...)"

    .line 14
    .line 15
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public final toMilliseconds()Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/Chrono;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono;->access$toMilliseconds(Lcom/apple/mediaservices/amskit/bindings/Chrono;Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final toSeconds()Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/Chrono;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono;->access$toSeconds(Lcom/apple/mediaservices/amskit/bindings/Chrono;Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;)Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
