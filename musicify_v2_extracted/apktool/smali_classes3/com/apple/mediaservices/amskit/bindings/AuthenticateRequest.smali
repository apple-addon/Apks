.class public Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;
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
.field public static final interactive:B = 0x2t

.field public static final silent:B = 0x0t

.field public static final silentPreferred:B = 0x1t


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


# virtual methods
.method public native getAccount()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getActions()Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getAuthContext()Lcom/apple/mediaservices/amskit/bindings/AuthContextOptional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getBag()Lcom/apple/mediaservices/amskit/bindings/IBag;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getMessage()Ljava/lang/String;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getTitle()Ljava/lang/String;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getType()B
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::AuthenticateRequest::Type"
        }
    .end annotation
.end method
