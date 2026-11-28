.class public final Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Optional"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0008\u0001\u0018\u00002\u00020\u0001B\u0013\u0008\u0016\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0082 J\u0013\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\t\u0010\u0008\u001a\u00020\u0003H\u0083 J\t\u0010\t\u001a\u00020\nH\u0083 J\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "time",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V",
        "allocate",
        "",
        "value",
        "hasValue",
        "",
        "get",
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
        "std::optional<AMSCore::TimePoint>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;->allocate(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;->allocate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private final native allocate()V
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method private final native hasValue()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "has_value"
        }
    .end annotation
.end method

.method private final native value()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method


# virtual methods
.method public final get()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;->hasValue()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;->value()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
