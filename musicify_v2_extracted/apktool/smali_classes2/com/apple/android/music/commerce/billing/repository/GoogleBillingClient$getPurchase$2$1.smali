.class final Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$getPurchase$2$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ls6/m;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->getPurchase(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $continuation:Lkotlin/coroutines/Continuation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/coroutines/Continuation<",
            "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$getPurchase$2$1;->$continuation:Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onQueryPurchasesResponse(Lcom/android/billingclient/api/d;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/d;",
            "Ljava/util/List<",
            "Ls6/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "billingResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mutableList"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lcom/apple/android/music/commerce/model/mappers/GoogleBillingResultMapper;

    .line 17
    .line 18
    invoke-direct {v1}, Lcom/apple/android/music/commerce/model/mappers/GoogleBillingResultMapper;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p1}, Lcom/apple/android/music/commerce/model/mappers/GoogleBillingResultMapper;->map(Lcom/android/billingclient/api/d;)Lcom/apple/android/music/commerce/model/AMBillingResult;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->setBillingResult(Lcom/apple/android/music/commerce/model/AMBillingResult;)V

    .line 26
    .line 27
    .line 28
    new-instance p1, Lcom/apple/android/music/commerce/model/mappers/DataListMapper;

    .line 29
    .line 30
    new-instance v1, Lcom/apple/android/music/commerce/model/mappers/GooglePurchaseMapper;

    .line 31
    .line 32
    invoke-direct {v1}, Lcom/apple/android/music/commerce/model/mappers/GooglePurchaseMapper;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-direct {p1, v1}, Lcom/apple/android/music/commerce/model/mappers/DataListMapper;-><init>(Lcom/apple/android/music/commerce/model/mappers/DataMapper;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2}, Lcom/apple/android/music/commerce/model/mappers/DataListMapper;->map(Ljava/util/List;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->setPurchaseList(Ljava/util/List;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$getPurchase$2$1;->$continuation:Lkotlin/coroutines/Continuation;

    .line 46
    .line 47
    invoke-interface {p0, v0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
