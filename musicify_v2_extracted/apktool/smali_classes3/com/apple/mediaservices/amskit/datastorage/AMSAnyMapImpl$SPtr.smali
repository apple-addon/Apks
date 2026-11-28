.class public final Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SPtr"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u0003H\u0083 J\u0006\u0010\u0008\u001a\u00020\u0003\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "map",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V",
        "allocate",
        "",
        "get",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V
    .locals 1

    .line 1
    const-string v0, "map"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;->allocate(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "::std::make_shared<AMSCore::AnyMap>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method


# virtual methods
.method public final get()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl$SPtr;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
