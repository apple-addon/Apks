.class public Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::optional<AMSCore::DialogAction::DeepLink>"
    }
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

.method public constructor <init>()V
    .locals 0

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;->allocate()V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;-><init>()V

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;->put(Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;)Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public native get()Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "value"
        }
    .end annotation
.end method

.method public native has_value()Z
.end method

.method public native put(Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;)Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator ="
        }
    .end annotation
.end method

.method public native put(Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;)Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ValueSetter;
    .end annotation
.end method

.method public native reset()V
.end method
