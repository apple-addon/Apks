.class public final Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Options"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\t\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0015R\u0013\u0010\u0008\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019R\u0013\u0010\u000c\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;",
        "",
        "bagService",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "account",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "handler",
        "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;",
        "buyParams",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "externalStoreDetail",
        "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;",
        "activity",
        "Landroid/app/Activity;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Landroid/app/Activity;)V",
        "getBagService",
        "()Lcom/apple/mediaservices/amskit/bag/BagService;",
        "getAccount",
        "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "getHandler",
        "()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;",
        "getBuyParams",
        "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "getExternalStoreDetail",
        "()Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;",
        "getActivity",
        "()Landroid/app/Activity;",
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
.field private final account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

.field private final activity:Landroid/app/Activity;

.field private final bagService:Lcom/apple/mediaservices/amskit/bag/BagService;

.field private final buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

.field private final externalStoreDetail:Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

.field private final handler:Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Landroid/app/Activity;)V
    .locals 1

    const-string v0, "bagService"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "handler"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->bagService:Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 4
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->handler:Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 5
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 6
    iput-object p5, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->externalStoreDetail:Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

    .line 7
    iput-object p6, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->activity:Landroid/app/Activity;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Landroid/app/Activity;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p8, p7, 0x8

    const/4 v0, 0x0

    if-eqz p8, :cond_0

    move-object p4, v0

    :cond_0
    and-int/lit8 p8, p7, 0x10

    if-eqz p8, :cond_1

    move-object p5, v0

    :cond_1
    and-int/lit8 p7, p7, 0x20

    if-eqz p7, :cond_2

    move-object p6, v0

    .line 8
    :cond_2
    invoke-direct/range {p0 .. p6}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;-><init>(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Landroid/app/Activity;)V

    return-void
.end method


# virtual methods
.method public final getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->account:Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getActivity()Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->activity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBagService()Lcom/apple/mediaservices/amskit/bag/BagService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->bagService:Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBuyParams()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExternalStoreDetail()Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->externalStoreDetail:Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHandler()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->handler:Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 2
    .line 3
    return-object p0
.end method
