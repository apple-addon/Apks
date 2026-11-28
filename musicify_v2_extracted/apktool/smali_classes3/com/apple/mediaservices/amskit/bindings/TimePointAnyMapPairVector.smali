.class public final Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lorg/bytedeco/javacpp/Pointer;",
        "Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector<",
        "Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00030\u0002B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0082 J\t\u0010\u0008\u001a\u00020\tH\u0096 J\u0011\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tH\u0096 J\u0013\u0010\u000c\u001a\u00020\u00072\u0008\u0008\u0001\u0010\r\u001a\u00020\u0003H\u0097 J\u0011\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\tH\u0097 \u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;",
        "Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;",
        "<init>",
        "()V",
        "allocate",
        "",
        "size",
        "",
        "reserve",
        "i",
        "pushBack",
        "entry",
        "at",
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
        "std::vector<std::pair<AMSCore::TimePoint, AMSCore::AnyMap> >"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Metrics/MetricsLoggingEvent.hpp"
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private final native allocate()V
.end method


# virtual methods
.method public native at(J)Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public bridge synthetic at(J)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;->at(J)Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;

    move-result-object p0

    return-object p0
.end method

.method public native pushBack(Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "push_back"
        }
    .end annotation
.end method

.method public bridge synthetic pushBack(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;->pushBack(Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPair;)V

    return-void
.end method

.method public native reserve(J)V
.end method

.method public native size()J
.end method
