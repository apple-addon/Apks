.class public Lcom/apple/mediaservices/amskit/bindings/Session;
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

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/Session;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Session;->allocate(Lcom/apple/mediaservices/amskit/bindings/Session;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/Session;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method


# virtual methods
.method public native _close()V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "close"
        }
    .end annotation
.end method

.method public native getAccountProvider()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "get<AMSCore::IAccountProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getAnisetteProvider()Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "get<AMSCore::IAnisetteProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getExternalAppIntegrityProvider()Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "get<AMSCore::IExternalAppIntegrityProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getFairPlayCoreProvider()Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "get<AMSCore::IFairPlayCoreProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getFairPlayDeviceIdentityProvider()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "get<AMSCore::IFairPlayDeviceIdentityProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getITFEProvider()Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "get<AMSCore::ITFEProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getMescalProvider()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "get<AMSCore::IMescalProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getMetricsIdentifierProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "get<AMSCore::IMetricsIdentifierProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "get<AMSCore::IMetricsProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getMetricsSamplingProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "get<AMSCore::IMetricsSamplingProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native put(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/Session;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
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

.method public native setAnisetteProvider(Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "set<AMSCore::IAnisetteProvider>"
        }
    .end annotation
.end method

.method public native setExternalAppIntegrityProvider(Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "set<AMSCore::IExternalAppIntegrityProvider>"
        }
    .end annotation
.end method

.method public native setFairPlayDeviceIdentityProvider(Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "set<AMSCore::IFairPlayDeviceIdentityProvider>"
        }
    .end annotation
.end method
