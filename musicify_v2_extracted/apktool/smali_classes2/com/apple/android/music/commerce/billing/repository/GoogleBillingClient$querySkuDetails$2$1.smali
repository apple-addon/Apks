.class final Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$querySkuDetails$2$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ls6/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->querySkuDetails(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/f;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
.field final synthetic $cont:Lkotlin/coroutines/Continuation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/coroutines/Continuation<",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $skuIdToCommerceOfferMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$querySkuDetails$2$1;->$cont:Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$querySkuDetails$2$1;->$skuIdToCommerceOfferMap:Ljava/util/Map;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onProductDetailsResponse(Lcom/android/billingclient/api/d;Ls6/o;)V
    .locals 7

    .line 1
    const-string v0, "billingResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "queryProductDetailResult"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->setBillingResult(Lcom/android/billingclient/api/d;)V

    .line 17
    .line 18
    .line 19
    iget-object p2, p2, Ls6/o;->a:Ljava/util/AbstractCollection;

    .line 20
    .line 21
    const-string v1, "getProductDetailsList(...)"

    .line 22
    .line 23
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->access$getTAG$cp()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/android/billingclient/api/d;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->access$getTAG$cp()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Lcom/android/billingclient/api/e;

    .line 52
    .line 53
    iget-object v4, v4, Lcom/android/billingclient/api/e;->j:Ljava/util/ArrayList;

    .line 54
    .line 55
    if-eqz v4, :cond_0

    .line 56
    .line 57
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    check-cast v4, Lcom/android/billingclient/api/e$d;

    .line 62
    .line 63
    if-eqz v4, :cond_0

    .line 64
    .line 65
    iget-object v4, v4, Lcom/android/billingclient/api/e$d;->a:Ljava/lang/String;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    const/4 v4, 0x0

    .line 69
    :goto_0
    new-instance v5, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    const-string v6, "querySkuDetails: google returned result "

    .line 72
    .line 73
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string p1, ", skulist: "

    .line 80
    .line 81
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string p1, ", "

    .line 88
    .line 89
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-static {v1, p1, v3}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$querySkuDetails$2$1;->$skuIdToCommerceOfferMap:Ljava/util/Map;

    .line 103
    .line 104
    new-instance v1, Lcom/apple/android/music/commerce/model/mappers/DataListMapper;

    .line 105
    .line 106
    new-instance v2, Lcom/apple/android/music/commerce/model/mappers/GoogleProductDetailsMapper;

    .line 107
    .line 108
    invoke-direct {v2, p1}, Lcom/apple/android/music/commerce/model/mappers/GoogleProductDetailsMapper;-><init>(Ljava/util/Map;)V

    .line 109
    .line 110
    .line 111
    invoke-direct {v1, v2}, Lcom/apple/android/music/commerce/model/mappers/DataListMapper;-><init>(Lcom/apple/android/music/commerce/model/mappers/DataMapper;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1, p2}, Lcom/apple/android/music/commerce/model/mappers/DataListMapper;->map(Ljava/util/List;)Ljava/util/List;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->setSkuList(Ljava/util/List;)V

    .line 119
    .line 120
    .line 121
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$querySkuDetails$2$1;->$cont:Lkotlin/coroutines/Continuation;

    .line 122
    .line 123
    invoke-interface {p0, v0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    return-void
.end method
