.class public final Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B\u0019\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001d\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\n\u001a\u00020\u0003H\u0087 J\t\u0010\u000b\u001a\u00020\u0005H\u0087 \u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "timePoint",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "anyMap",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V",
        "allocate",
        "",
        "first",
        "second",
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
        "pair<AMSCore::TimePoint, AMSCore::AnyMap>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "std"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/NoOffset;
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Metrics/MetricsLoggingEvent.hpp"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V
    .locals 1

    .line 1
    const-string v0, "timePoint"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "anyMap"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;->allocate(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method


# virtual methods
.method public final native first()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public final native second()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method
