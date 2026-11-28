.class public Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/NoOffset;
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Loader;->load()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<const AMSCore::HTTPResponse>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "const AMSCore::HTTPResponse"
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;->allocate(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<const AMSCore::HTTPResponse>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "const AMSCore::HTTPResponse"
        .end annotation
    .end param
.end method


# virtual methods
.method public native getAccount()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getResponse()Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<const AMSCore::HTTPResponse>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        value = "const AMSCore::HTTPResponse"
    .end annotation
.end method
