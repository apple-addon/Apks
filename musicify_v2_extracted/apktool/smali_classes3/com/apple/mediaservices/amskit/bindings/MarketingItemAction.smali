.class public Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;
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


# static fields
.field public static final Buy:B = 0x0t

.field public static final ChannelLink:B = 0x1t

.field public static final Link:B = 0x2t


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

.method public static native make(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;)Lcom/apple/mediaservices/amskit/bindings/ExpectedMarketingItemAction;
    .param p0    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const AMSCore::AnyMap*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const AMSCore::AnyMap*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method


# virtual methods
.method public native getBuyParams()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getCallToActionLabel()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getDisclaimerText()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getIsActiveSubscription()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native getIsDefault()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native getIsFamily()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native getIsRecommended()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native getLinkParams()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getMap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getMetricsOverlay()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getOfferName()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getPriceDifferenceForDisplay()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getPriceForDisplay()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getProductCode()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getServiceTitle()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getServiceTypes()Lcom/apple/mediaservices/amskit/bindings/StringReferenceWrapper;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdVector;
    .end annotation
.end method

.method public native getSubtitle()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getSuccessAction()Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getTemplateParameters()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getTitle()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getType()B
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::MarketingItemAction::Type"
        }
    .end annotation
.end method

.method public native getURL()Lcom/apple/mediaservices/amskit/bindings/AMSURL;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getValuePropositionDetails()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getValuePropositionInformation()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
