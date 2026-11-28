.class public Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;
.super Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0011\u0018\u00002\u00020\u0001B\u0019\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001d\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0005H\u0085 J\u0013\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000c\u001a\u00020\u0000H\u0097 J\t\u0010\r\u001a\u00020\u000eH\u0087 J\t\u0010\u000f\u001a\u00020\u0005H\u0087 J\t\u0010\u0010\u001a\u00020\u0011H\u0087 J\t\u0010\u0012\u001a\u00020\u0013H\u0087 \u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;",
        "Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;",
        "jsObject",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;",
        "context",
        "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)V",
        "allocate",
        "",
        "runActionAndroid",
        "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;",
        "self",
        "getAcceptedResponseVersions",
        "Lcom/apple/mediaservices/amskit/bindings/LongVector;",
        "getContext",
        "getPresentingSceneBundleIdentifier",
        "",
        "getPresentingSceneIdentifier",
        "Lcom/apple/mediaservices/amskit/bindings/StringTask;",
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
        "AMSKit/Core/Web Containers/Actions/WebAction.hpp"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)V
    .locals 1

    .line 1
    const-string v0, "jsObject"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/webcontainers/IWebAction;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;->allocate(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final native allocate(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)V
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/WebClientContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::WebClientContext>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebActionRegistry_0003a_0003aAndroidWebAction>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public final native getAcceptedResponseVersions()Lcom/apple/mediaservices/amskit/bindings/LongVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation
.end method

.method public final native getContext()Lcom/apple/mediaservices/amskit/bindings/WebClientContext;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public final native getPresentingSceneBundleIdentifier()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public final native getPresentingSceneIdentifier()Lcom/apple/mediaservices/amskit/bindings/StringTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
    .end annotation
.end method

.method public native runActionAndroid(Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::AndroidWebActionRegistry::AndroidWebAction>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method
