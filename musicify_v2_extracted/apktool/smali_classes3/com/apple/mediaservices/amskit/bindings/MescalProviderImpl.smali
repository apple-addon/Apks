.class public Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0011\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\'\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000c\u001a\u00020\rH\u0097 J\'\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u000e\u001a\u00020\u000f2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000c\u001a\u00020\rH\u0087 J\'\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u000e\u001a\u00020\u00102\u0008\u0008\u0001\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000c\u001a\u00020\rH\u0097 \u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "allocate",
        "",
        "sign",
        "Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;",
        "reason",
        "",
        "bag",
        "Lcom/apple/mediaservices/amskit/bindings/IBag;",
        "bundleInfoWrapper",
        "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;",
        "data",
        "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;",
        "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "IMescalProvider"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/FairPlay/MescalProvider.hpp"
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private final native allocate()V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIMescalProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method


# virtual methods
.method public native sign(ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IMescalProvider::PrimeReason"
            }
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IBag;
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
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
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

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<AMSCore::DataBuffer>"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public final native sign(Lcom/apple/mediaservices/amskit/bindings/DataBuffer;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IBag;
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
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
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

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<AMSCore::DataBuffer>"
    .end annotation
.end method

.method public native sign(Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DataBufferView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IBag;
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
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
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

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<AMSCore::DataBuffer>"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method
