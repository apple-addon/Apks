.class public Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$SyncResponse;,
        Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$StartProvisionResponse;,
        Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# static fields
.field public static final AnisetteV15DefaultMachineAccount:J

.field public static final AnisetteV30DefaultMachineAccount:J

.field public static final AnisetteV30DefaultMachineAccountQA1:J

.field public static final AnisetteV30DefaultMachineAccountQA2:J

.field public static final disabled:B = 0x3t

.field public static final none:B = 0x0t

.field public static final v1:B = 0x1t

.field public static final v1_5:B = 0x2t

.field public static final v3_0_prod:B = 0x4t

.field public static final v3_0_qa1:B = 0x5t

.field public static final v3_0_qa2:B = 0x6t


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Loader;->load()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;->AnisetteV15DefaultMachineAccount()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    sput-wide v0, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;->AnisetteV15DefaultMachineAccount:J

    .line 9
    .line 10
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;->AnisetteV30DefaultMachineAccount()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    sput-wide v0, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;->AnisetteV30DefaultMachineAccount:J

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;->AnisetteV30DefaultMachineAccountQA1()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    sput-wide v0, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;->AnisetteV30DefaultMachineAccountQA1:J

    .line 21
    .line 22
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;->AnisetteV30DefaultMachineAccountQA2()J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    sput-wide v0, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;->AnisetteV30DefaultMachineAccountQA2:J

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;->allocate()V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public static native AnisetteV15DefaultMachineAccount()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const std::uint64_t"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public static native AnisetteV30DefaultMachineAccount()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const std::uint64_t"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public static native AnisetteV30DefaultMachineAccountQA1()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const std::uint64_t"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public static native AnisetteV30DefaultMachineAccountQA2()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const std::uint64_t"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method private native allocate()V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aINativeAnisetteProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method


# virtual methods
.method public native dispose(J)V
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IAnisetteProvider::ADISessionId"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native disposeNormally(J)V
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IAnisetteProvider::ADISessionId"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "dispose"
        }
    .end annotation
.end method

.method public native eraseProvisioning(J)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native eraseProvisioningNormally(J)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;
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
.end method

.method public native finishProvisioning(JLcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/DataBufferView;)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IAnisetteProvider::ADISessionId"
            }
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/DataBufferView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Lcom/apple/mediaservices/amskit/bindings/DataBufferView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native finishProvisioningNormally(JLcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/DataBufferView;)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IAnisetteProvider::ADISessionId"
            }
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/DataBufferView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Lcom/apple/mediaservices/amskit/bindings/DataBufferView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "finishProvisioning"
        }
    .end annotation
.end method

.method public native request(J)Lcom/apple/mediaservices/amskit/bindings/ExpectedOTPResponse;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native requestNormally(J)Lcom/apple/mediaservices/amskit/bindings/ExpectedOTPResponse;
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
.end method

.method public native startProvisioning(JLcom/apple/mediaservices/amskit/bindings/DataBufferView;)Lcom/apple/mediaservices/amskit/bindings/ExpectedStartProvisionResponse;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t"
            }
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/DataBufferView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native startProvisioningNormally(JLcom/apple/mediaservices/amskit/bindings/DataBufferView;)Lcom/apple/mediaservices/amskit/bindings/ExpectedStartProvisionResponse;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t"
            }
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/DataBufferView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "startProvisioning"
        }
    .end annotation
.end method

.method public native synchronize(JLcom/apple/mediaservices/amskit/bindings/DataBufferView;)Lcom/apple/mediaservices/amskit/bindings/ExpectedSyncResponse;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t"
            }
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/DataBufferView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native synchronizeNormally(JLcom/apple/mediaservices/amskit/bindings/DataBufferView;)Lcom/apple/mediaservices/amskit/bindings/ExpectedSyncResponse;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::uint64_t"
            }
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/DataBufferView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "synchronize"
        }
    .end annotation
.end method
