.class public Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;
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
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;->allocate()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;->allocateArray(J)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate()V
.end method

.method private native allocateArray(J)V
.end method


# virtual methods
.method public native eraseProvisioning(J)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t"
            }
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

.method public native eraseProvisioningNormally(J)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "eraseProvisioning"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<>"
    .end annotation
.end method

.method public getPointer(J)Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;
    .locals 1

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;

    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-virtual {v0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->offsetAddress(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;

    return-object p0
.end method

.method public bridge synthetic getPointer(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;->getPointer(J)Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;

    move-result-object p0

    return-object p0
.end method

.method public position(J)Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;

    return-object p0
.end method

.method public bridge synthetic position(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;->position(J)Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;

    move-result-object p0

    return-object p0
.end method

.method public native provision(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/DataBuffer;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IMediaAccount>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "AMSCore::IMediaAccount"
        .end annotation
    .end param
    .param p4    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::INativeAnisetteProvider::AnisetteType"
            }
        .end annotation
    .end param
    .param p5    # Lcom/apple/mediaservices/amskit/bindings/IBag;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IBag>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "AMSCore::IBag"
        .end annotation
    .end param
    .param p6    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<const AMSCore::IBundleInfo>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "const AMSCore::IBundleInfo"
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

.method public native provisionNormally(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/DataBuffer;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IMediaAccount>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "AMSCore::IMediaAccount"
        .end annotation
    .end param
    .param p4    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::INativeAnisetteProvider::AnisetteType"
            }
        .end annotation
    .end param
    .param p5    # Lcom/apple/mediaservices/amskit/bindings/IBag;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IBag>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "AMSCore::IBag"
        .end annotation
    .end param
    .param p6    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<const AMSCore::IBundleInfo>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "const AMSCore::IBundleInfo"
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "provision"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<>"
    .end annotation
.end method

.method public native request(J)Lcom/apple/mediaservices/amskit/bindings/OTPResponseTask;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<AMSCore::INativeAnisetteProvider::OTPResponse>"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native requestNormally(J)Lcom/apple/mediaservices/amskit/bindings/OTPResponseTask;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "request"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<AMSCore::INativeAnisetteProvider::OTPResponse>"
    .end annotation
.end method

.method public native synchronize(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/DataBuffer;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::INativeAnisetteProvider::AnisetteType"
            }
        .end annotation
    .end param
    .param p5    # Lcom/apple/mediaservices/amskit/bindings/IBag;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IBag>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "AMSCore::IBag"
        .end annotation
    .end param
    .param p6    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<const AMSCore::IBundleInfo>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "const AMSCore::IBundleInfo"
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

.method public native synchronizeNormally(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/DataBuffer;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::INativeAnisetteProvider::AnisetteType"
            }
        .end annotation
    .end param
    .param p5    # Lcom/apple/mediaservices/amskit/bindings/IBag;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IBag>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "AMSCore::IBag"
        .end annotation
    .end param
    .param p6    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<const AMSCore::IBundleInfo>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "const AMSCore::IBundleInfo"
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "synchronize"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<>"
    .end annotation
.end method
