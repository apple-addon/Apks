.class public abstract Lcom/apple/mediaservices/amskit/bindings/EventUPtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;,
        Lcom/apple/mediaservices/amskit/bindings/EventUPtr$GenericEventUPtr;,
        Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;,
        Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;",
        ">",
        "Lorg/bytedeco/javacpp/Pointer;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00081\u0018\u0000*\u0008\u0008\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0004\u0008\t\n\u000bB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00028\u0000H\u0096 \u00a2\u0006\u0002\u0010\u0007\u0082\u0001\u0004\u000c\r\u000e\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;",
        "T",
        "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "get",
        "()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;",
        "FinanceMetricsEventValueType",
        "GenericEventUPtr",
        "LoadUrlMetricsEventUPtr",
        "MetricsLoggingEventUPtr",
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;",
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$GenericEventUPtr;",
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;",
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;",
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
        "std::unique_ptr<AMSCore::IMetricsProvider::Event>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Metrics/MetricsLoggingEvent.hpp",
        "AMSKit/Core/Metrics/MetricsProvider.hpp",
        "AMSKit/Android/library/src/main/cpp/UniquePtrUtils.hpp"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr;-><init>()V

    return-void
.end method


# virtual methods
.method public native get()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method
