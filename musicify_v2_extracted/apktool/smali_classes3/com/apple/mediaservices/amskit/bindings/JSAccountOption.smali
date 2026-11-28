.class public Lcom/apple/mediaservices/amskit/bindings/JSAccountOption;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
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

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static native make(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/ExpectedJSAccountOption;
    .param p0    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method


# virtual methods
.method public native isNull()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native resolveAccount(Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/WebClientContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native resolveAccountWithContextFallback(Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/WebClientContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native resolveAccountWithCreateFallback(Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/WebClientContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
