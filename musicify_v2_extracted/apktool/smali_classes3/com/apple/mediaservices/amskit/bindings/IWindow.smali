.class public Lcom/apple/mediaservices/amskit/bindings/IWindow;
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

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native getWindowScene()Lcom/apple/mediaservices/amskit/bindings/IWindowScene;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IWindowScene>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method
