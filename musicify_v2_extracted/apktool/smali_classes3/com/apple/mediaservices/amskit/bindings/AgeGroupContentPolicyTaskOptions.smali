.class public Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::AgeGroupContentPolicyTask::Options"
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

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;->allocate(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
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

.method public native getBagService()Lcom/apple/mediaservices/amskit/bindings/BagService;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getMediaType()B
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::AgeGroupContentPolicyMediaType"
        }
    .end annotation
.end method

.method public native put(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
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
