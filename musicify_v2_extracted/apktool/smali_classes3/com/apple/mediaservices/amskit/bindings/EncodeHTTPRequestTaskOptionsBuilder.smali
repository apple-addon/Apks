.class public Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::EncodeHTTPRequestTask::OptionsBuilder"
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

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IBag;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const AMSCore::IBundleInfo*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->allocate(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->allocate(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->allocate(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IBag;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const AMSCore::IBundleInfo*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public static native make(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/bindings/BagService;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilderTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/BagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method


# virtual methods
.method public native build()Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        value = true
    .end annotation
.end method

.method public native put(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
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

.method public native withAccount(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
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

.method public native withAlwaysAddCacheBuster(Z)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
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

.method public native withAlwaysSendDeviceGUID(Z)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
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

.method public native withAnisetteType(I)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::INativeAnisetteProvider::AnisetteType"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withAuthorizationBearer(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withAuthorizationBearer(Lorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withBag(Lcom/apple/mediaservices/amskit/bindings/IBag;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IBag;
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

.method public native withBody(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;B)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # B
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

.method public native withCachePolicyHeader(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withCompression(Z)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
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

.method public native withFairPlayProviderIdentity(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Optional;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Optional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withFairPlayProviderIdentity(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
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

.method public native withHeader(Lorg/bytedeco/javacpp/BytePointer;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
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

.method public native withHeaders(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withIgnoreFairPlay(Z)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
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

.method public native withMescalType(I)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IMescalProvider::MescalType"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withMethod(I)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IHTTPMethod"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withSkipTreatmentDecoration(Z)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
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

.method public native withURL(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withURLAdditionalEncodedCharacters(Lcom/apple/mediaservices/amskit/bindings/CharSet;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/CharSet;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withUseOnlyCacheData(Z)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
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

.method public native withUserAgentSuffix(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method
