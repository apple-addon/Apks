.class public Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::PurchaseTask::OptionsBuilder"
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

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;->allocate(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/BagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;->allocate(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;)V
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/BagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
.end method


# virtual methods
.method public native build()Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        value = true
    .end annotation
.end method

.method public native withAccount(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withAdditionalHTTPHeaders(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withAdditionalMetricFields(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withBuyParam(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withBuyParam(Lorg/bytedeco/javacpp/BytePointer;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withBuyParams(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withEncoding(B)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IData::Encoding"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withStorefrontOverride(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withType(B)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::PurchaseTask::Type"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method
