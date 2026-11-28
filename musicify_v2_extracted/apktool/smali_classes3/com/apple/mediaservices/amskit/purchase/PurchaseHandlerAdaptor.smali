.class public Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0011\u0018\u00002\u00020\u0001B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\u001d\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000bH\u0097 J\u001d\u0010\u000c\u001a\u00020\r2\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u000e2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000bH\u0097 J\u001d\u0010\u000f\u001a\u00020\u00102\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u00122\u0008\u0008\u0001\u0010\n\u001a\u00020\u000bH\u0097 \u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "allocate",
        "",
        "handleAuthentication",
        "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;",
        "request",
        "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;",
        "options",
        "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;",
        "handleDialog",
        "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;",
        "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;",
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
        "IHandler"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore::PurchaseTask"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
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
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final native allocate()V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aPurchaseTask_0003a_0003aIHandler>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native handleAuthentication(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<const AMSCore::PurchaseTask::Options>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "const AMSCore::PurchaseTask::Options"
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<AMSCore::AuthenticateResult>"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native handleDialog(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DialogRequest;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<const AMSCore::PurchaseTask::Options>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "const AMSCore::PurchaseTask::Options"
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<AMSCore::DialogResult>"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native handleOpenUrl(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<const AMSCore::PurchaseTask::Options>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "const AMSCore::PurchaseTask::Options"
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<>"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method
