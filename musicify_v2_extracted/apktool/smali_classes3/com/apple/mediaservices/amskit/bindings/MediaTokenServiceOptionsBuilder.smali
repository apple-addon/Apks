.class public Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::MediaTokenProviderOptions::OptionsBuilder"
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

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;->allocate()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;->allocateArray(J)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;->allocate(Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate()V
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
.end method

.method private native allocateArray(J)V
.end method


# virtual methods
.method public native build()Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptions;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        value = true
    .end annotation
.end method

.method public getPointer(J)Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;
    .locals 1

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;

    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-virtual {v0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->offsetAddress(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;

    return-object p0
.end method

.method public bridge synthetic getPointer(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;->getPointer(J)Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;

    move-result-object p0

    return-object p0
.end method

.method public position(J)Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;

    return-object p0
.end method

.method public bridge synthetic position(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;->position(J)Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;

    move-result-object p0

    return-object p0
.end method

.method public native put(Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;)Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;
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

.method public native withAdditionalQueryParams(Lcom/apple/mediaservices/amskit/bindings/QueryParams;)Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/QueryParams;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withClientId(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withForceRefresh(Z)Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method
