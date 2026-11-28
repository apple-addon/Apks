.class public final Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0006\u0010\u0008\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;",
        "getResponse",
        "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
        "getDecodedObject",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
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


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getDecodedObject()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;->getDecodedObject()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResponse()Lcom/apple/mediaservices/amskit/network/HTTPResponse;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;->getResponse()Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getResponse(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method
