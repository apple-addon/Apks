.class public Lcom/apple/mediaservices/amskit/bindings/ExpectedIFairPlayDeviceIdentityProvider;
.super Lcom/apple/mediaservices/amskit/bindings/NativeExpected;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/mediaservices/amskit/bindings/NativeExpected<",
        "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;",
        ">;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::Expected<std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>, AMSCore::Error>"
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
.method public constructor <init>()V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;-><init>()V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedIFairPlayDeviceIdentityProvider;->allocate()V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;-><init>()V

    .line 5
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedIFairPlayDeviceIdentityProvider;->allocate(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;-><init>()V

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedIFairPlayDeviceIdentityProvider;->allocate(Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;)V

    return-void
.end method

.method private native allocate()V
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/Error;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Error;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "AMSCore::createSharedExpectedError<std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>, AMSCore::Error>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "AMSCore::IFairPlayDeviceIdentityProvider"
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "AMSCore::createSharedExpected<std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>, AMSCore::Error>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public static native takeValue(Lcom/apple/mediaservices/amskit/bindings/ExpectedIFairPlayDeviceIdentityProvider;)Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/ExpectedIFairPlayDeviceIdentityProvider;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "AMSCore::moveValue<std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>, AMSCore::Error>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        value = "AMSCore::IFairPlayDeviceIdentityProvider"
    .end annotation
.end method


# virtual methods
.method public native error()Lcom/apple/mediaservices/amskit/bindings/Error;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native hasValue()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "has_value"
        }
    .end annotation
.end method

.method public value()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedIFairPlayDeviceIdentityProvider;->takeValue(Lcom/apple/mediaservices/amskit/bindings/ExpectedIFairPlayDeviceIdentityProvider;)Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic value()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedIFairPlayDeviceIdentityProvider;->value()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;

    move-result-object p0

    return-object p0
.end method
