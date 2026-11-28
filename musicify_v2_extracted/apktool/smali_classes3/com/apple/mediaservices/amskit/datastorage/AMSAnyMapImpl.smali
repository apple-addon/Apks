.class public final Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Companion;,
        Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Optional;,
        Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0008\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0003\u0018\u0019\u001aB\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0005B\u0011\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0002\u0010\u0007J\u0006\u0010\u0008\u001a\u00020\tJ\t\u0010\n\u001a\u00020\u000bH\u0082 J\u0013\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0000H\u0082 J\u0013\u0010\n\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0006H\u0082 J\u0013\u0010\u000c\u001a\u00020\r2\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0000H\u0087 J\u001d\u0010\u000e\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u00102\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u0012H\u0086 J\u001d\u0010\u0013\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u00102\u0008\u0008\u0001\u0010\u0011\u001a\u00020\u0012H\u0087 J\u001b\u0010\u000e\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0014H\u0086 J\t\u0010\u0015\u001a\u00020\rH\u0087 J\u0013\u0010\u0016\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0000H\u0082 J\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\tJ\u0008\u0010\u0017\u001a\u00020\u0006H\u0007\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "other",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;)V",
        "wrap",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "allocate",
        "",
        "isEqualTo",
        "",
        "emplace",
        "key",
        "",
        "value",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;",
        "emplaceByMove",
        "",
        "isEmpty",
        "merge",
        "copyToSharedPtr",
        "Optional",
        "SPtr",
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
        "AMSCore::AnyMap"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Android/library/src/main/cpp/AnyMapAdapter.hpp",
        "AMSKit/Core/Data Storage/PlistEncode.hpp"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->allocate()V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;)V
    .locals 1

    const-string v0, "other"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 6
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->allocate(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V
    .locals 1

    const-string v0, "other"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->allocate(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V

    return-void
.end method

.method private final native allocate()V
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;)V
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
.end method

.method public static final native decode(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;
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
            "decodeMap"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method public static final native decodePlistMap(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;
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
            "decodePlistMap"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method public static final native encodePlist(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/ExpectedString;
    .param p0    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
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
.end method

.method public static final native hash(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)I
    .param p0    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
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
.end method

.method private final native merge(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method


# virtual methods
.method public final copyToSharedPtr()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final native emplace(Ljava/lang/String;I)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public final native emplace(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public final native emplaceByMove(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "emplace"
        }
    .end annotation
.end method

.method public final native isEmpty()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "empty"
        }
    .end annotation
.end method

.method public final native isEqualTo(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Z
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator=="
        }
    .end annotation
.end method

.method public final merge(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V
    .locals 1

    const-string v0, "other"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->merge(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V

    return-void
.end method

.method public final wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
