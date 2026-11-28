.class public Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;
.super Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\tH\u0097 J\u0013\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000c\u001a\u00020\rH\u0097 J\u0013\u0010\u000e\u001a\u00020\u000f2\u0008\u0008\u0001\u0010\u000c\u001a\u00020\u0010H\u0097 J\u0013\u0010\u0011\u001a\u00020\u00122\u0008\u0008\u0001\u0010\u000c\u001a\u00020\u0013H\u0097 J\u0013\u0010\u0014\u001a\u00020\u00152\u0008\u0008\u0001\u0010\u0016\u001a\u00020\u0017H\u0097 \u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;",
        "Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;)V",
        "allocate",
        "",
        "session",
        "Lcom/apple/mediaservices/amskit/bindings/Session;",
        "handleDialog",
        "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;",
        "request",
        "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;",
        "handleAuthentication",
        "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;",
        "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;",
        "handlePageRequest",
        "Lcom/apple/mediaservices/amskit/bindings/PageRequestResultTask;",
        "Lcom/apple/mediaservices/amskit/bindings/PageRequest;",
        "handleOpenUrl",
        "Lcom/apple/mediaservices/amskit/bindings/UnitTask;",
        "url",
        "Lcom/apple/mediaservices/amskit/bindings/AMSURL;",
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
        "FinanceRequestHandler"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Finance/FinanceRequestHandler.hpp",
        "AMSKit/Android/library/src/main/cpp/VirtualizeClassUtils.hpp"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;)V
    .locals 1

    .line 1
    const-string v0, "amsKit"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public native allocate(Lcom/apple/mediaservices/amskit/bindings/Session;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aFinanceRequestHandler>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native handleAuthentication(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<AMSCore::AuthenticateResult>"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        subclasses = false
    .end annotation
.end method

.method public native handleDialog(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DialogRequest;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<AMSCore::DialogResult>"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        subclasses = false
    .end annotation
.end method

.method public native handleOpenUrl(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<>"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
    .end annotation
.end method

.method public native handlePageRequest(Lcom/apple/mediaservices/amskit/bindings/PageRequest;)Lcom/apple/mediaservices/amskit/bindings/PageRequestResultTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/PageRequest;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<AMSCore::PageRequestResult>"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        subclasses = false
    .end annotation
.end method
