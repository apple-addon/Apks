.class public Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# static fields
.field public static final cip:B = 0x0t

.field public static final organic:B = 0x2t

.field public static final purchaseOrFreeTrial:B = 0x1t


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

    .line 1
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->allocate()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->allocateArray(J)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate()V
.end method

.method private native allocateArray(J)V
.end method

.method public static native getAuthContextId(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lorg/bytedeco/javacpp/BytePointer;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/AuthContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native getOriginCIP(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAuthContextCIP;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/AuthContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native getOriginOrganic(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAuthContextOrganic;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/AuthContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native getOriginPurchaseOrFreeTrial(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAuthContextPurchaseOrFreeTrial;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/AuthContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native getOriginType(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)B
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/AuthContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::AndroidAuthContext::OriginType"
        }
    .end annotation
.end method

.method public static native makeCIP(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AuthContext;
    .param p0    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native makeOrganic()Lcom/apple/mediaservices/amskit/bindings/AuthContext;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native makePurchaseOrFreeTrial(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AuthContext;
    .param p0    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method


# virtual methods
.method public getPointer(J)Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;
    .locals 1

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;

    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-virtual {v0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->offsetAddress(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;

    return-object p0
.end method

.method public bridge synthetic getPointer(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->getPointer(J)Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;

    move-result-object p0

    return-object p0
.end method

.method public position(J)Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;

    return-object p0
.end method

.method public bridge synthetic position(J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;->position(J)Lcom/apple/mediaservices/amskit/bindings/AndroidAuthContext;

    move-result-object p0

    return-object p0
.end method
