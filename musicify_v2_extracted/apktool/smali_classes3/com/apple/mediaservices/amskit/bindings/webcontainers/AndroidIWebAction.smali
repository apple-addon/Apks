.class public Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidIWebAction;
.super Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008\u0011\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0097 \u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidIWebAction;",
        "Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;",
        "<init>",
        "()V",
        "runAndroid",
        "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore::AndroidWebActionRegistry"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Web Containers/Actions/WebAction.hpp",
        "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebActionRegistry.hpp"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native runAndroid()Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method
