.class public Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::CommerceAuthenticateTask::Options"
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

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;->allocate(Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation
.end method


# virtual methods
.method public native getAdditionalHTTPHeaders()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getBagService()Lcom/apple/mediaservices/amskit/bindings/BagService;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native getCanMakeAccountActive()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native getCredential()Lcom/apple/mediaservices/amskit/bindings/AccountCredential;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
    .end annotation
.end method

.method public native getDebugReason()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getIgnoreAccountConversion()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native getType()B
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::AuthenticateRequest::Type"
        }
    .end annotation
.end method

.method public native getUserAgent()Ljava/lang/String;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getUserAgentSuffix()Ljava/lang/String;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getUserName()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native put(Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/CommerceAuthenticateTaskOptions;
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
