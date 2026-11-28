.class public final Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0013\u0010\u0008\u001a\u00020\u00052\u0008\u0008\u0001\u0010\t\u001a\u00020\u0007H\u0087 J\u0013\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000c\u001a\u00020\rH\u0087 J\u0013\u0010\u000e\u001a\u00020\u000f2\u0008\u0008\u0001\u0010\u000c\u001a\u00020\rH\u0087 \u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Companion;",
        "",
        "<init>",
        "()V",
        "decode",
        "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;",
        "json",
        "",
        "decodePlistMap",
        "plist",
        "encodePlist",
        "Lcom/apple/mediaservices/amskit/bindings/ExpectedString;",
        "any",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;",
        "hash",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final decode(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::DataBuffer"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "decodeMap"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->decode(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final decodePlistMap(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::DataBuffer"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "decodePlistMap"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->decodePlistMap(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final encodePlist(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/ExpectedString;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "encode"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore::PListData"
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->encodePlist(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/ExpectedString;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final hash(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)I
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "hash<AMSCore::AnyMap>{}"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::std"
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->hash(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
