.class public final Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/Chrono;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "TimePoint"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;,
        Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\n\u0008\u0007\u0018\u0000 (2\u00020\u0001:\u0002)(B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0006B\u0011\u0008\u0016\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\tB\u0011\u0008\u0016\u0012\u0006\u0010\u0008\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0002\u0010\u000bB\u0011\u0008\u0016\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0002\u0010\u000eB\u0011\u0008\u0016\u0012\u0006\u0010\u0008\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0002\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0082 \u00a2\u0006\u0004\u0008\u0012\u0010\u0003J\u001a\u0010\u0012\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0008\u001a\u00020\nH\u0082 \u00a2\u0006\u0004\u0008\u0012\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u0007H\u0082 \u00a2\u0006\u0004\u0008\u0012\u0010\tJ\u001c\u0010\u0015\u001a\u00020\u00142\n\u0008\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0083 \u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0083 \u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00142\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u001aH\u0096\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 \u00a2\u0006\u0004\u0008!\u0010\"J\r\u0010#\u001a\u00020 \u00a2\u0006\u0004\u0008#\u0010\"J\r\u0010$\u001a\u00020\u0004\u00a2\u0006\u0004\u0008$\u0010%J\r\u0010&\u001a\u00020\u000c\u00a2\u0006\u0004\u0008&\u0010\'\u00a8\u0006*"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "Ljava/time/Instant;",
        "instant",
        "(Ljava/time/Instant;)V",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;",
        "duration",
        "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;",
        "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V",
        "Ljava/util/Date;",
        "date",
        "(Ljava/util/Date;)V",
        "LHj/a;",
        "(JLkotlin/jvm/internal/g;)V",
        "",
        "allocate",
        "other",
        "",
        "isEqual",
        "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Z",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;",
        "timeSinceEpoch",
        "()Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "",
        "toMs",
        "()J",
        "toSeconds",
        "toInstant",
        "()Ljava/time/Instant;",
        "toDate",
        "()Ljava/util/Date;",
        "Companion",
        "Optional",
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
        "std::chrono::system_clock::time_point"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 3
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->allocate()V

    return-void
.end method

.method private constructor <init>(J)V
    .locals 1

    .line 10
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;

    invoke-static {p1, p2}, LHj/a;->n(J)J

    move-result-wide p1

    invoke-direct {v0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;-><init>(J)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;-><init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V

    return-void
.end method

.method public synthetic constructor <init>(JLkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;-><init>(J)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V
    .locals 1

    const-string v0, "duration"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 7
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->allocate(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V
    .locals 1

    const-string v0, "duration"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 9
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->allocate(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V

    return-void
.end method

.method public constructor <init>(Ljava/time/Instant;)V
    .locals 3

    const-string v0, "instant"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 5
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;

    invoke-virtual {p1}, Ljava/time/Instant;->getEpochSecond()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;-><init>(J)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->allocate(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Date;)V
    .locals 3

    const-string v0, "date"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;

    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;-><init>(J)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;-><init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V

    return-void
.end method

.method private final native allocate()V
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public static final fromDuration-LRDsOJo(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->fromDuration-LRDsOJo(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final fromInstant(Ljava/time/Instant;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->fromInstant(Ljava/time/Instant;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final fromMilliseconds(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->fromMilliseconds(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final fromSeconds(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->fromSeconds(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final native isEqual(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Z
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator=="
        }
    .end annotation
.end method

.method private final native timeSinceEpoch()Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "time_since_epoch"
        }
    .end annotation
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->isEqual(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->timeSinceEpoch()Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;->count()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public final toDate()Ljava/util/Date;
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->timeSinceEpoch()Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :try_start_0
    new-instance v0, Ljava/util/Date;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;->toMilliseconds()Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;->count()J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    invoke-direct {v0, v1, v2}, Ljava/util/Date;-><init>(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 24
    :catchall_1
    move-exception v1

    .line 25
    invoke-static {p0, v0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    throw v1
.end method

.method public final toInstant()Ljava/time/Instant;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->toMs()J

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

.method public final toMs()J
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->timeSinceEpoch()Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;->toMilliseconds()Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;->count()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final toSeconds()J
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->timeSinceEpoch()Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$NanoSeconds;->toSeconds()Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;->count()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method
