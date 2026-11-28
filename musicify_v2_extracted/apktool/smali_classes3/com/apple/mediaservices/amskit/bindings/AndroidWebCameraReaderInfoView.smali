.class public Lcom/apple/mediaservices/amskit/bindings/AndroidWebCameraReaderInfoView;
.super Lcom/apple/mediaservices/amskit/bindings/IWebCameraReaderInfoView;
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
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/IWebCameraReaderInfoView;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidWebCameraReaderInfoView;->allocate()V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IWebCameraReaderInfoView;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate()V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebCameraReaderInfoView>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public static native asAndroidViewUtils(Lcom/apple/mediaservices/amskit/bindings/AndroidWebCameraReaderInfoView;)Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "static_cast<AMSCore::AndroidViewUtils*>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    .end annotation
.end method


# virtual methods
.method public asAndroidViewUtils()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidWebCameraReaderInfoView;->asAndroidViewUtils(Lcom/apple/mediaservices/amskit/bindings/AndroidWebCameraReaderInfoView;)Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;

    move-result-object p0

    return-object p0
.end method

.method public native getJVMView()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method
