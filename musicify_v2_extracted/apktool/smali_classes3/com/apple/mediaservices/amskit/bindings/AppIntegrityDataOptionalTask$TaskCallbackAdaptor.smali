.class Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$TaskCallbackAdaptor;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "TaskCallbackAdaptor"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "::AMSCore::TaskCallbackAdaptor<std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>, AMSCore::Error>"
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
    return-void
.end method

.method public static native make()Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$TaskCallbackAdaptor;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method


# virtual methods
.method public native get()Lcom/apple/mediaservices/amskit/bindings/ExpectedAppIntegrityDataOptional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native then(Lcom/apple/mediaservices/amskit/bindings/NativeCallback;Ljava/lang/Class;Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/NativeCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Class;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
            withEnv = true
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/NativeCallback;",
            "Ljava/lang/Class<",
            "Lcom/apple/mediaservices/amskit/bindings/NativeCallback;",
            ">;",
            "Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;",
            ")V"
        }
    .end annotation
.end method
