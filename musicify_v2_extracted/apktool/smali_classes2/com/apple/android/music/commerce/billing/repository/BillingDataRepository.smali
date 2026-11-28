.class public final Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001a\u0010\u0008\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\n\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u000cJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\r\u001a\u00020\u000e2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010\u0019J$\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b2\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001bH\u0086@\u00a2\u0006\u0002\u0010\u001fJ\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u001eH\u0086@\u00a2\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;",
        "",
        "billingClient",
        "Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;",
        "commerceApi",
        "Lcom/apple/android/music/commerce/billing/network/CommerceApi;",
        "<init>",
        "(Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;Lcom/apple/android/music/commerce/billing/network/CommerceApi;)V",
        "queryPurchases",
        "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;",
        "fromServer",
        "",
        "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "querySkuDetails",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "commerceResponse",
        "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;",
        "(Lcom/apple/android/music/commerce/model/CommerceOffersResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "sku",
        "",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "querySkuDetailsForOffer",
        "commerceOffer",
        "Lcom/apple/android/music/commerce/model/CommerceOffer;",
        "(Lcom/apple/android/music/commerce/model/CommerceOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "updatePurchaseToken",
        "",
        "Lcom/apple/android/music/commerce/model/UpdateTokenResponse;",
        "purchases",
        "Lcom/apple/android/music/commerce/model/AMPurchase;",
        "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "purchase",
        "(Lcom/apple/android/music/commerce/model/AMPurchase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "ackPurchases",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final billingClient:Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;

.field private final commerceApi:Lcom/apple/android/music/commerce/billing/network/CommerceApi;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;Lcom/apple/android/music/commerce/billing/network/CommerceApi;)V
    .locals 1

    .line 1
    const-string v0, "billingClient"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "commerceApi"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->billingClient:Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->commerceApi:Lcom/apple/android/music/commerce/billing/network/CommerceApi;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic queryPurchases$default(Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->queryPurchases(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final ackPurchases(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;-><init>(Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->L$3:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/commerce/model/AMPurchase;

    .line 43
    .line 44
    iget-object v2, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->L$2:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v2, Ljava/util/Iterator;

    .line 47
    .line 48
    iget-object v5, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->L$1:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v5, Lkotlin/jvm/internal/B;

    .line 51
    .line 52
    iget-object v6, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->L$0:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v6, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 55
    .line 56
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_5

    .line 60
    .line 61
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    .line 65
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->L$1:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p0, Lkotlin/jvm/internal/B;

    .line 72
    .line 73
    iget-object v2, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->L$0:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v2, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 76
    .line 77
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    new-instance p1, Lkotlin/jvm/internal/B;

    .line 85
    .line 86
    invoke-direct {p1}, Lkotlin/jvm/internal/B;-><init>()V

    .line 87
    .line 88
    .line 89
    iput-object p0, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->L$0:Ljava/lang/Object;

    .line 90
    .line 91
    iput-object p1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->L$1:Ljava/lang/Object;

    .line 92
    .line 93
    iput v5, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->label:I

    .line 94
    .line 95
    const/4 v2, 0x0

    .line 96
    invoke-static {p0, v2, v0, v5, v3}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->queryPurchases$default(Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    if-ne v2, v1, :cond_4

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_4
    move-object v9, v2

    .line 104
    move-object v2, p0

    .line 105
    move-object p0, p1

    .line 106
    move-object p1, v9

    .line 107
    :goto_1
    check-cast p1, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;

    .line 108
    .line 109
    if-eqz p1, :cond_5

    .line 110
    .line 111
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->getPurchaseList()Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    goto :goto_2

    .line 116
    :cond_5
    move-object v5, v3

    .line 117
    :goto_2
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    if-eqz p1, :cond_8

    .line 121
    .line 122
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;->getPurchaseList()Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    if-eqz p1, :cond_8

    .line 127
    .line 128
    check-cast p1, Ljava/lang/Iterable;

    .line 129
    .line 130
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    move-object v5, p0

    .line 135
    move-object v6, v2

    .line 136
    move-object v2, p1

    .line 137
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 138
    .line 139
    .line 140
    move-result p0

    .line 141
    if-eqz p0, :cond_7

    .line 142
    .line 143
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    check-cast p0, Lcom/apple/android/music/commerce/model/AMPurchase;

    .line 148
    .line 149
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/AMPurchase;->isAcknowledged()Z

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/AMPurchase;->isAcknowledged()Z

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    if-nez p1, :cond_6

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/AMPurchase;->getPurchaseToken()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 162
    .line 163
    sget-object p1, LXj/b;->b:LXj/b;

    .line 164
    .line 165
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    new-instance v7, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;

    .line 170
    .line 171
    invoke-direct {v7, p0, v6, v5, v3}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;-><init>(Lcom/apple/android/music/commerce/model/AMPurchase;Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;Lkotlin/jvm/internal/B;Lkotlin/coroutines/Continuation;)V

    .line 172
    .line 173
    .line 174
    const/4 v8, 0x3

    .line 175
    invoke-static {p1, v3, v3, v7, v8}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    iput-object v6, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->L$0:Ljava/lang/Object;

    .line 180
    .line 181
    iput-object v5, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->L$1:Ljava/lang/Object;

    .line 182
    .line 183
    iput-object v2, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->L$2:Ljava/lang/Object;

    .line 184
    .line 185
    iput-object p0, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->L$3:Ljava/lang/Object;

    .line 186
    .line 187
    iput v4, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$1;->label:I

    .line 188
    .line 189
    invoke-virtual {p1, v0}, LNj/x0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    if-ne p1, v1, :cond_6

    .line 194
    .line 195
    :goto_4
    return-object v1

    .line 196
    :cond_6
    :goto_5
    iget-boolean p1, v5, Lkotlin/jvm/internal/B;->a:Z

    .line 197
    .line 198
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_7
    move-object p0, v5

    .line 203
    :cond_8
    iget-boolean p0, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 204
    .line 205
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    return-object p0
.end method

.method public final queryPurchases(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->billingClient:Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;

    .line 2
    .line 3
    const-string v1, "fff"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;->isFeatureAvailable(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->billingClient:Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;

    .line 12
    .line 13
    const-string v0, "subs"

    .line 14
    .line 15
    invoke-interface {p0, v0, p1, p2}, Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;->getPurchase(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public final querySkuDetails(Lcom/apple/android/music/commerce/model/CommerceOffersResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$2;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$2;

    iget v1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$2;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$2;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$2;

    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$2;-><init>(Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$2;->result:Ljava/lang/Object;

    .line 1
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    iget v2, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$2;->label:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$2;->L$0:Ljava/lang/Object;

    move-object p1, p0

    check-cast p1, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    if-eqz p1, :cond_3

    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getOffers()Ljava/util/List;

    move-result-object p2

    goto :goto_1

    :cond_3
    move-object p2, v4

    .line 4
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->billingClient:Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;

    iput-object p1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$2;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$2;->label:I

    invoke-interface {p0, p2, v0}, Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;->getSkuDetails(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    return-object v1

    .line 5
    :cond_4
    :goto_2
    check-cast p2, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 6
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    if-eqz p1, :cond_5

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getDefaultSkuId()Ljava/lang/String;

    move-result-object p0

    goto :goto_3

    :cond_5
    move-object p0, v4

    :goto_3
    invoke-virtual {p2, p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->setDefaultSkuId(Ljava/lang/String;)V

    if-eqz p1, :cond_6

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getStudentVerificationUrl()Ljava/lang/String;

    move-result-object p0

    goto :goto_4

    :cond_6
    move-object p0, v4

    :goto_4
    invoke-virtual {p2, p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->setStudentVerificationUrl(Ljava/lang/String;)V

    if-eqz p1, :cond_7

    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    move-result-object p0

    if-eqz p0, :cond_7

    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/UserInfo;->isStudent()Z

    move-result p0

    goto :goto_5

    :cond_7
    const/4 p0, 0x0

    :goto_5
    invoke-virtual {p2, p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->setVerifiedStudent(Z)V

    if-eqz p1, :cond_8

    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    move-result-object p0

    if-eqz p0, :cond_8

    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    move-result-object p0

    if-eqz p0, :cond_8

    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getCurrentSkuId()Ljava/lang/String;

    move-result-object v4

    :cond_8
    invoke-virtual {p2, v4}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->setCurrentSkuId(Ljava/lang/String;)V

    return-object p2
.end method

.method public final querySkuDetails(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$3;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$3;

    iget v1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$3;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$3;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$3;

    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$3;-><init>(Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$3;->result:Ljava/lang/Object;

    .line 11
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 12
    iget v2, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$3;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 14
    new-instance v2, Lcom/apple/android/music/commerce/model/CommerceOffer;

    invoke-direct {v2}, Lcom/apple/android/music/commerce/model/CommerceOffer;-><init>()V

    .line 15
    invoke-virtual {v2, p1}, Lcom/apple/android/music/commerce/model/CommerceOffer;->setSkuId(Ljava/lang/String;)V

    .line 16
    invoke-interface {p2, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->billingClient:Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;

    iput v3, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$3;->label:I

    invoke-interface {p0, p2, v0}, Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;->getSkuDetails(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    .line 18
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 19
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    return-object p2
.end method

.method public final querySkuDetails(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;

    iget v1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;

    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;-><init>(Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;->result:Ljava/lang/Object;

    .line 20
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 21
    iget v2, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;->L$0:Ljava/lang/Object;

    check-cast p0, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_4

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;->L$0:Ljava/lang/Object;

    check-cast p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 22
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->commerceApi:Lcom/apple/android/music/commerce/billing/network/CommerceApi;

    iput-object p0, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;->label:I

    invoke-interface {p1, v0}, Lcom/apple/android/music/commerce/billing/network/CommerceApi;->getOffers(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    goto :goto_3

    .line 23
    :cond_4
    :goto_1
    check-cast p1, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    if-eqz p1, :cond_5

    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getOffers()Ljava/util/List;

    move-result-object v2

    goto :goto_2

    :cond_5
    move-object v2, v5

    :goto_2
    if-eqz v2, :cond_6

    .line 25
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    .line 26
    new-instance v6, Ljava/lang/Integer;

    invoke-direct {v6, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 27
    :cond_6
    move-object v4, v2

    check-cast v4, Ljava/util/Collection;

    if-eqz v4, :cond_b

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_7

    goto :goto_6

    .line 28
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->billingClient:Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;

    iput-object p1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$querySkuDetails$1;->label:I

    invoke-interface {p0, v2, v0}, Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;->getSkuDetails(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_8

    :goto_3
    return-object v1

    :cond_8
    move-object v7, p1

    move-object p1, p0

    move-object p0, v7

    .line 29
    :goto_4
    check-cast p1, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getDefaultSkuId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->setDefaultSkuId(Ljava/lang/String;)V

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getStudentVerificationUrl()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->setStudentVerificationUrl(Ljava/lang/String;)V

    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/UserInfo;->isStudent()Z

    move-result v0

    goto :goto_5

    :cond_9
    const/4 v0, 0x0

    :goto_5
    invoke-virtual {p1, v0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->setVerifiedStudent(Z)V

    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;

    move-result-object p0

    if-eqz p0, :cond_a

    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/UserInfo;->getPartnerSubscriptionInfo()Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;

    move-result-object p0

    if-eqz p0, :cond_a

    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/PartnerSubscriptionInfo;->getCurrentSkuId()Ljava/lang/String;

    move-result-object v5

    :cond_a
    invoke-virtual {p1, v5}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->setCurrentSkuId(Ljava/lang/String;)V

    return-object p1

    :cond_b
    :goto_6
    return-object v5
.end method

.method public final querySkuDetailsForOffer(Lcom/apple/android/music/commerce/model/CommerceOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->billingClient:Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;->getSkuDetailForOffer(Lcom/apple/android/music/commerce/model/CommerceOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final updatePurchaseToken(Lcom/apple/android/music/commerce/model/AMPurchase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/model/AMPurchase;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/UpdateTokenResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->commerceApi:Lcom/apple/android/music/commerce/billing/network/CommerceApi;

    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/AMPurchase;->getSku()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/AMPurchase;->getPurchaseToken()Ljava/lang/String;

    move-result-object v2

    const/16 v6, 0xc

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, p2

    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/commerce/billing/network/CommerceApi$DefaultImpls;->updateToken$default(Lcom/apple/android/music/commerce/billing/network/CommerceApi;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/billing/network/PriceInfo;Ljava/lang/String;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final updatePurchaseToken(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/commerce/model/AMPurchase;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/commerce/model/UpdateTokenResponse;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;

    iget v1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;

    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;-><init>(Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;->result:Ljava/lang/Object;

    .line 1
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    iget v2, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;->L$3:Ljava/lang/Object;

    check-cast p0, Ljava/util/List;

    iget-object p1, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;->L$2:Ljava/lang/Object;

    check-cast p1, Ljava/util/Iterator;

    iget-object v2, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;->L$1:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    iget-object v4, v0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    move-object v9, v0

    move-object v0, p1

    move-object p1, v4

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 3
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 4
    check-cast p1, Ljava/lang/Iterable;

    .line 5
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move-object v9, p1

    move-object p1, p0

    move-object p0, p2

    move-object p2, v9

    move-object v9, v0

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/commerce/model/AMPurchase;

    .line 6
    iget-object v4, p1, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->commerceApi:Lcom/apple/android/music/commerce/billing/network/CommerceApi;

    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/AMPurchase;->getSku()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/AMPurchase;->getPurchaseToken()Ljava/lang/String;

    move-result-object v6

    iput-object p1, v9, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;->L$0:Ljava/lang/Object;

    iput-object p0, v9, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;->L$1:Ljava/lang/Object;

    iput-object p2, v9, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;->L$2:Ljava/lang/Object;

    iput-object p0, v9, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;->L$3:Ljava/lang/Object;

    iput v3, v9, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$updatePurchaseToken$1;->label:I

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v10, 0xc

    const/4 v11, 0x0

    invoke-static/range {v4 .. v11}, Lcom/apple/android/music/commerce/billing/network/CommerceApi$DefaultImpls;->updateToken$default(Lcom/apple/android/music/commerce/billing/network/CommerceApi;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/billing/network/PriceInfo;Ljava/lang/String;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v2, v0

    move-object v0, p2

    move-object p2, v2

    move-object v2, p0

    :goto_2
    invoke-interface {p0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object p2, v0

    move-object p0, v2

    goto :goto_1

    :cond_4
    return-object p0
.end method
