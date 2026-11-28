.class public final Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;
.super Lcom/apple/mediaservices/amskit/AMSException;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\t\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;",
        "Lcom/apple/mediaservices/amskit/AMSException;",
        "message",
        "",
        "commerceResponse",
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;",
        "errorCode",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode;",
        "userInfo",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "cause",
        "",
        "<init>",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;)V",
        "getCommerceResponse",
        "()Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;",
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
.field private final commerceResponse:Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;)V
    .locals 9

    const-string v0, "message"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorCode"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v3, p1

    move-object v2, p3

    move-object v6, p4

    move-object v5, p5

    .line 3
    invoke-direct/range {v1 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 4
    iput-object p2, v1, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;->commerceResponse:Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p7, p6, 0x2

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_1

    .line 1
    sget-object p3, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;->PurchaseFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;

    :cond_1
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_2

    move-object p4, v0

    :cond_2
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_3

    move-object p5, v0

    .line 2
    :cond_3
    invoke-direct/range {p0 .. p5}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;)V

    return-void
.end method


# virtual methods
.method public final getCommerceResponse()Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;->commerceResponse:Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    .line 2
    .line 3
    return-object p0
.end method
