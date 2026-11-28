.class public Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::CredentialsAuthenticateTask::OptionsBuilder"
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

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/BagService;Ljava/lang/String;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/BagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->allocate(Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/BagService;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/BagService;Lorg/bytedeco/javacpp/BytePointer;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/BagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;->allocate(Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/BagService;Lorg/bytedeco/javacpp/BytePointer;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/BagService;Ljava/lang/String;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/BagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/BagService;Lorg/bytedeco/javacpp/BytePointer;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/BagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method


# virtual methods
.method public native build()Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native withAOverride(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withAOverride(Lorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withAdditionalHTTPHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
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

.method public native withAdditionalHTTPHeaders(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withCanMakeAccountActive(Z)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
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

.method public native withCredential(Lcom/apple/mediaservices/amskit/bindings/AccountCredential;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AccountCredential;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withHandler(Lcom/apple/mediaservices/amskit/authentication/IInterruptHandlerAdaptor;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
    .param p1    # Lcom/apple/mediaservices/amskit/authentication/IInterruptHandlerAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withIgnoreAccountConversion(Z)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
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

.method public native withType(B)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::AuthenticateRequest::Type"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withUserAgent(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withUserAgentSuffix(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withUserName(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native withUserName(Lorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptionsBuilder;
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method
