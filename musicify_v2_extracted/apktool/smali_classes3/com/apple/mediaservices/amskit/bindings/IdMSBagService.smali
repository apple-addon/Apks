.class public Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::IdMS::BagService"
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

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/Session;BLcom/apple/mediaservices/amskit/bindings/IdMSBagSource;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IdMS::Environment"
            }
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/IdMSBagSource;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;->allocate(Lcom/apple/mediaservices/amskit/bindings/Session;BLcom/apple/mediaservices/amskit/bindings/IdMSBagSource;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/Session;BLcom/apple/mediaservices/amskit/bindings/IdMSBagSource;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IdMS::Environment"
            }
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/IdMSBagSource;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
.end method


# virtual methods
.method public native getConfiguration()Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBagTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getEnvironment()B
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::IdMS::Environment"
        }
    .end annotation
.end method
