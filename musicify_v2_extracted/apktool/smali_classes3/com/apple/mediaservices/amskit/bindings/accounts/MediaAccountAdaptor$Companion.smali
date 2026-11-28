.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u001d\u0010\u0008\u001a\u00020\t2\u0008\u0008\u0001\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000c\u001a\u00020\u0007H\u0087 J\u001d\u0010\r\u001a\u00020\u000e2\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0010\u001a\u00020\u0005H\u0083 J\u001d\u0010\r\u001a\u00020\u000e2\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0010\u001a\u00020\u0011H\u0083 J\u0013\u0010\u0012\u001a\u00020\u00132\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u0005H\u0083 \u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;",
        "",
        "<init>",
        "()V",
        "from",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;",
        "uptr",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;",
        "addToVector",
        "",
        "vec",
        "Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;",
        "ptr",
        "isEqual",
        "",
        "a",
        "b",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;",
        "toString",
        "",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;->isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic access$isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Z
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;->isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic access$toString(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;->toString(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Z
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator=="
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->access$isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Z

    move-result p0

    return p0
.end method

.method private final isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Z
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator=="
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation

    .line 2
    invoke-static {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->access$isEqual(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Z

    move-result p0

    return p0
.end method

.method private final toString(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Ljava/lang/String;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "toString"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->access$toString(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final addToVector(Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;)V
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/UniquePtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->addToVector(Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final from(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;)Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/UniquePtr;
            value = "AMSCore::IMediaAccount"
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "uniqueToShared<AMSCore::IMediaAccount>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        value = "AMSCore::IMediaAccount"
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->from(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;)Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
