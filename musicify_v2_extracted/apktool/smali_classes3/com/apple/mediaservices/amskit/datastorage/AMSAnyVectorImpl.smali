.class public final Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0006\u0010\u0006\u001a\u00020\u0007J\u0013\u0010\u0008\u001a\u00020\u00052\u0008\u0008\u0001\u0010\t\u001a\u00020\nH\u0087 J\u0013\u0010\u000b\u001a\u00020\u00052\u0008\u0008\u0001\u0010\t\u001a\u00020\nH\u0087 J\u0013\u0010\u000c\u001a\u00020\r2\u0008\u0008\u0001\u0010\u000e\u001a\u00020\u0000H\u0087 \u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "allocate",
        "",
        "wrap",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;",
        "pushBack",
        "value",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;",
        "pushBackWithMove",
        "isEqualTo",
        "",
        "other",
        "Companion",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::AnyVector"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Android/library/src/main/cpp/AnyMapAdapter.hpp"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private final native allocate()V
.end method

.method public static final native decode(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyVectorImpl;
    .param p0    # Ljava/lang/String;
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
            "decodeVector"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method public static final native hash(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)I
    .param p0    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "hash<AMSCore::AnyVector>{}"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::std"
    .end annotation
.end method


# virtual methods
.method public final native isEqualTo(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)Z
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator=="
        }
    .end annotation
.end method

.method public final native pushBack(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "push_back"
        }
    .end annotation
.end method

.method public final native pushBackWithMove(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "push_back"
        }
    .end annotation
.end method

.method public final wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
