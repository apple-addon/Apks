.class public Lcom/apple/mediaservices/amskit/bindings/MarketingItem;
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

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static native make(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;)Lcom/apple/mediaservices/amskit/bindings/ExpectedMarketingItem;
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
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method


# virtual methods
.method public native getActions()Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdVector;
    .end annotation
.end method

.method public native getArtwork()Lcom/apple/mediaservices/amskit/bindings/marketing/MediaArtworkMap;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getBadge()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getCampaignID()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getIdentifier()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getMap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getPlacement()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getRelatedContent()Lcom/apple/mediaservices/amskit/bindings/AnyMapReferenceWrapper;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdVector;
    .end annotation
.end method

.method public native getServiceType()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getSubtitle()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getTemplateID()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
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

.method public native getType()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
