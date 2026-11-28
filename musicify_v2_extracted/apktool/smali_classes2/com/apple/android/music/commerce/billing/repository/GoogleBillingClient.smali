.class public final Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0008\u000e\u0008\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ \u0010\u0011\u001a\u00020\u00102\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0096@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00102\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0096@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J0\u0010\u001a\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u0018H\u0086@\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00082\u0006\u0010\u001f\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008 \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\"\u001a\u0004\u0008#\u0010$\u00a8\u0006&"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;",
        "Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;",
        "Lcom/android/billingclient/api/a;",
        "googleBillingClient",
        "<init>",
        "(Lcom/android/billingclient/api/a;)V",
        "",
        "productType",
        "",
        "fromServer",
        "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;",
        "getPurchase",
        "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "Lcom/apple/android/music/commerce/model/CommerceOffer;",
        "commerceOffersList",
        "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
        "getSkuDetails",
        "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "commerceOffer",
        "getSkuDetailForOffer",
        "(Lcom/apple/android/music/commerce/model/CommerceOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/android/billingclient/api/f;",
        "productDetailsParams",
        "",
        "skuIdToCommerceOfferMap",
        "querySkuDetails",
        "(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/f;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "isServiceReady",
        "()Z",
        "isProductTypeFeatureSupported",
        "feature",
        "isFeatureAvailable",
        "(Ljava/lang/String;)Z",
        "Lcom/android/billingclient/api/a;",
        "getGoogleBillingClient",
        "()Lcom/android/billingclient/api/a;",
        "Companion",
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
.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final googleBillingClient:Lcom/android/billingclient/api/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->Companion:Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->$stable:I

    .line 12
    .line 13
    const-string v0, "GoogleBillingClient"

    .line 14
    .line 15
    sput-object v0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->TAG:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Lcom/android/billingclient/api/a;)V
    .locals 1

    .line 1
    const-string v0, "googleBillingClient"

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
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final getGoogleBillingClient()Lcom/android/billingclient/api/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPurchase(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object p2, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v0, Lei/g;

    .line 4
    .line 5
    invoke-static {p3}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-direct {v0, p3}, Lei/g;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->isProductTypeFeatureSupported()Z

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    if-eqz p3, :cond_1

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    new-instance p2, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$getPurchase$2$1;

    .line 23
    .line 24
    invoke-direct {p2, v0}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$getPurchase$2$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    check-cast p0, Lcom/android/billingclient/api/b;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    new-instance v1, Ls6/z;

    .line 33
    .line 34
    invoke-direct {v1, p0, p2, p1}, Ls6/z;-><init>(Lcom/android/billingclient/api/b;Ls6/m;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    new-instance v4, LRe/N1;

    .line 38
    .line 39
    invoke-direct {v4, p0, p2}, LRe/N1;-><init>(Lcom/android/billingclient/api/b;Ls6/m;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->i()Landroid/os/Handler;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->g()Ljava/util/concurrent/ExecutorService;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    const-wide/16 v2, 0x7530

    .line 51
    .line 52
    invoke-static/range {v1 .. v6}, Lcom/android/billingclient/api/b;->h(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-nez p1, :cond_2

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->l()Lcom/android/billingclient/api/d;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    sget-object p3, Lcom/google/android/gms/internal/play_billing/A2;->zzy:Lcom/google/android/gms/internal/play_billing/A2;

    .line 63
    .line 64
    const/16 v1, 0x9

    .line 65
    .line 66
    invoke-virtual {p0, v1, p1, p3}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 67
    .line 68
    .line 69
    sget-object p0, Lcom/google/android/gms/internal/play_billing/D;->b:Lcom/google/android/gms/internal/play_billing/A;

    .line 70
    .line 71
    sget-object p0, Lcom/google/android/gms/internal/play_billing/J;->e:Lcom/google/android/gms/internal/play_billing/J;

    .line 72
    .line 73
    invoke-interface {p2, p1, p0}, Ls6/m;->onQueryPurchasesResponse(Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 78
    .line 79
    const-string p1, "Product type must be set"

    .line 80
    .line 81
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p0

    .line 85
    :cond_1
    const-string p0, "getPurchase: error! NA as feature not supported"

    .line 86
    .line 87
    invoke-static {p2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    invoke-static {p0}, LNj/K;->c(I)V

    .line 92
    .line 93
    .line 94
    :cond_2
    :goto_0
    invoke-virtual {v0}, Lei/g;->a()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 99
    .line 100
    return-object p0
.end method

.method public getSkuDetailForOffer(Lcom/apple/android/music/commerce/model/CommerceOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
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
    sget-object v0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move-object v2, v1

    .line 17
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v4, "getSkuDetails: got commerce offer "

    .line 20
    .line 21
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-static {v0, v2, v3}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 33
    .line 34
    .line 35
    new-instance v0, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v2, Lcom/android/billingclient/api/f$b$a;

    .line 41
    .line 42
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v3, "subs"

    .line 46
    .line 47
    iput-object v3, v2, Lcom/android/billingclient/api/f$b$a;->b:Ljava/lang/String;

    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :cond_2
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iput-object v1, v2, Lcom/android/billingclient/api/f$b$a;->a:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/android/billingclient/api/f$b$a;->a()Lcom/android/billingclient/api/f$b;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    new-instance v1, Lcom/android/billingclient/api/f$a;

    .line 68
    .line 69
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v0}, Lcom/android/billingclient/api/f$a;->b(Ljava/util/List;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Lcom/android/billingclient/api/f$a;->a()Lcom/android/billingclient/api/f;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 80
    .line 81
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-interface {v1, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 95
    .line 96
    invoke-virtual {p0, p1, v0, v1, p2}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->querySkuDetails(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/f;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0
.end method

.method public getSkuDetails(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-instance v1, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 15
    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    move-object v1, p1

    .line 20
    check-cast v1, Ljava/lang/Iterable;

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lcom/apple/android/music/commerce/model/CommerceOffer;

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->isProductTypeFeatureSupported()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_6

    .line 54
    .line 55
    new-instance v1, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 58
    .line 59
    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    check-cast p1, Ljava/lang/Iterable;

    .line 63
    .line 64
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-eqz v2, :cond_3

    .line 73
    .line 74
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    check-cast v2, Lcom/apple/android/music/commerce/model/CommerceOffer;

    .line 79
    .line 80
    sget-object v3, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->TAG:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    new-instance v5, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    const-string v6, " getSkuDetails: new productIdList got commerce offer "

    .line 92
    .line 93
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    const/4 v5, 0x0

    .line 104
    invoke-static {v3, v4, v5}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/model/CommerceOffer;->getSkuId()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    if-eqz v2, :cond_2

    .line 112
    .line 113
    new-instance v3, Lcom/android/billingclient/api/f$b$a;

    .line 114
    .line 115
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 116
    .line 117
    .line 118
    const-string v4, "subs"

    .line 119
    .line 120
    iput-object v4, v3, Lcom/android/billingclient/api/f$b$a;->b:Ljava/lang/String;

    .line 121
    .line 122
    iput-object v2, v3, Lcom/android/billingclient/api/f$b$a;->a:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v3}, Lcom/android/billingclient/api/f$b$a;->a()Lcom/android/billingclient/api/f$b;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-nez p1, :cond_4

    .line 137
    .line 138
    new-instance p1, Lcom/android/billingclient/api/f$a;

    .line 139
    .line 140
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, v1}, Lcom/android/billingclient/api/f$a;->b(Ljava/util/List;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/android/billingclient/api/f$a;->a()Lcom/android/billingclient/api/f;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 151
    .line 152
    invoke-virtual {p0, v1, p1, v0, p2}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->querySkuDetails(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/f;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    return-object p0

    .line 157
    :cond_4
    sget-object v2, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->TAG:Ljava/lang/String;

    .line 158
    .line 159
    sget-object v0, LR6/b;->b:LW6/a;

    .line 160
    .line 161
    if-nez v0, :cond_5

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_5
    const/4 v5, 0x0

    .line 165
    const/4 v1, 0x5

    .line 166
    const-string v3, "getSkuDetails: Error! Not able to find appleProductIdList, sending empty response "

    .line 167
    .line 168
    const/4 v4, 0x0

    .line 169
    invoke-virtual/range {v0 .. v5}, LW6/a;->a(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)I

    .line 170
    .line 171
    .line 172
    :goto_2
    new-instance p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 173
    .line 174
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;-><init>()V

    .line 175
    .line 176
    .line 177
    return-object p0

    .line 178
    :cond_6
    new-instance p0, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 179
    .line 180
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;-><init>()V

    .line 181
    .line 182
    .line 183
    return-object p0
.end method

.method public isFeatureAvailable(Ljava/lang/String;)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "feature"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, v0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 11
    .line 12
    check-cast v2, Lcom/android/billingclient/api/b;

    .line 13
    .line 14
    invoke-virtual {v2}, Lcom/android/billingclient/api/b;->H()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const-string v4, "BillingClient"

    .line 19
    .line 20
    const/4 v6, 0x1

    .line 21
    const/4 v7, 0x5

    .line 22
    if-nez v3, :cond_1

    .line 23
    .line 24
    sget-object v1, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 25
    .line 26
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzb:Lcom/google/android/gms/internal/play_billing/A2;

    .line 27
    .line 28
    iget v8, v1, Lcom/android/billingclient/api/d;->a:I

    .line 29
    .line 30
    if-eqz v8, :cond_0

    .line 31
    .line 32
    invoke-virtual {v2, v7, v1, v3}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    const/16 v16, 0x0

    .line 36
    .line 37
    goto/16 :goto_15

    .line 38
    .line 39
    :cond_0
    :try_start_0
    sget v3, Ls6/O;->a:I

    .line 40
    .line 41
    sget-object v3, Lcom/google/android/gms/internal/play_billing/F2;->zza:Lcom/google/android/gms/internal/play_billing/F2;

    .line 42
    .line 43
    invoke-static {v7, v3}, Ls6/O;->c(ILcom/google/android/gms/internal/play_billing/F2;)Lcom/google/android/gms/internal/play_billing/x2;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v2, v3}, Lcom/android/billingclient/api/b;->C(Lcom/google/android/gms/internal/play_billing/x2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    invoke-static {v4}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    sget-object v3, Lcom/android/billingclient/api/i;->a:Lcom/android/billingclient/api/d;

    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    const/4 v11, 0x7

    .line 62
    const/16 v12, 0x8

    .line 63
    .line 64
    const/16 v13, 0x9

    .line 65
    .line 66
    const/16 v14, 0xa

    .line 67
    .line 68
    const/16 v15, 0xb

    .line 69
    .line 70
    const/16 v16, 0x0

    .line 71
    .line 72
    const/16 v5, 0xc

    .line 73
    .line 74
    const/16 v9, 0xd

    .line 75
    .line 76
    const/16 v8, 0xe

    .line 77
    .line 78
    const/4 v10, 0x2

    .line 79
    sparse-switch v3, :sswitch_data_0

    .line 80
    .line 81
    .line 82
    goto/16 :goto_1

    .line 83
    .line 84
    :sswitch_0
    const-string v3, "subscriptions"

    .line 85
    .line 86
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-eqz v3, :cond_2

    .line 91
    .line 92
    move/from16 v3, v16

    .line 93
    .line 94
    goto/16 :goto_2

    .line 95
    .line 96
    :sswitch_1
    const-string v3, "priceChangeConfirmation"

    .line 97
    .line 98
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    if-eqz v3, :cond_2

    .line 103
    .line 104
    move v3, v10

    .line 105
    goto/16 :goto_2

    .line 106
    .line 107
    :sswitch_2
    const-string v3, "ooo"

    .line 108
    .line 109
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-eqz v3, :cond_2

    .line 114
    .line 115
    const/16 v3, 0x11

    .line 116
    .line 117
    goto/16 :goto_2

    .line 118
    .line 119
    :sswitch_3
    const-string v3, "nnn"

    .line 120
    .line 121
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    if-eqz v3, :cond_2

    .line 126
    .line 127
    const/16 v3, 0x10

    .line 128
    .line 129
    goto/16 :goto_2

    .line 130
    .line 131
    :sswitch_4
    const-string v3, "mmm"

    .line 132
    .line 133
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    if-eqz v3, :cond_2

    .line 138
    .line 139
    const/16 v3, 0xf

    .line 140
    .line 141
    goto/16 :goto_2

    .line 142
    .line 143
    :sswitch_5
    const-string v3, "lll"

    .line 144
    .line 145
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    if-eqz v3, :cond_2

    .line 150
    .line 151
    move v3, v8

    .line 152
    goto/16 :goto_2

    .line 153
    .line 154
    :sswitch_6
    const-string v3, "kkk"

    .line 155
    .line 156
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    if-eqz v3, :cond_2

    .line 161
    .line 162
    move v3, v9

    .line 163
    goto/16 :goto_2

    .line 164
    .line 165
    :sswitch_7
    const-string v3, "jjj"

    .line 166
    .line 167
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    if-eqz v3, :cond_2

    .line 172
    .line 173
    move v3, v5

    .line 174
    goto/16 :goto_2

    .line 175
    .line 176
    :sswitch_8
    const-string v3, "iii"

    .line 177
    .line 178
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-eqz v3, :cond_2

    .line 183
    .line 184
    move v3, v15

    .line 185
    goto/16 :goto_2

    .line 186
    .line 187
    :sswitch_9
    const-string v3, "hhh"

    .line 188
    .line 189
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    if-eqz v3, :cond_2

    .line 194
    .line 195
    move v3, v14

    .line 196
    goto :goto_2

    .line 197
    :sswitch_a
    const-string v3, "ggg"

    .line 198
    .line 199
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    if-eqz v3, :cond_2

    .line 204
    .line 205
    move v3, v13

    .line 206
    goto :goto_2

    .line 207
    :sswitch_b
    const-string v3, "fff"

    .line 208
    .line 209
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    if-eqz v3, :cond_2

    .line 214
    .line 215
    move v3, v12

    .line 216
    goto :goto_2

    .line 217
    :sswitch_c
    const-string v3, "eee"

    .line 218
    .line 219
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    if-eqz v3, :cond_2

    .line 224
    .line 225
    move v3, v11

    .line 226
    goto :goto_2

    .line 227
    :sswitch_d
    const-string v3, "ddd"

    .line 228
    .line 229
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    if-eqz v3, :cond_2

    .line 234
    .line 235
    move v3, v7

    .line 236
    goto :goto_2

    .line 237
    :sswitch_e
    const-string v3, "ccc"

    .line 238
    .line 239
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    if-eqz v3, :cond_2

    .line 244
    .line 245
    const/4 v3, 0x6

    .line 246
    goto :goto_2

    .line 247
    :sswitch_f
    const-string v3, "bbb"

    .line 248
    .line 249
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v3

    .line 253
    if-eqz v3, :cond_2

    .line 254
    .line 255
    const/4 v3, 0x3

    .line 256
    goto :goto_2

    .line 257
    :sswitch_10
    const-string v3, "aaa"

    .line 258
    .line 259
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v3

    .line 263
    if-eqz v3, :cond_2

    .line 264
    .line 265
    const/4 v3, 0x4

    .line 266
    goto :goto_2

    .line 267
    :sswitch_11
    const-string v3, "subscriptionsUpdate"

    .line 268
    .line 269
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v3

    .line 273
    if-eqz v3, :cond_2

    .line 274
    .line 275
    move v3, v6

    .line 276
    goto :goto_2

    .line 277
    :cond_2
    :goto_1
    const/4 v3, -0x1

    .line 278
    :goto_2
    packed-switch v3, :pswitch_data_0

    .line 279
    .line 280
    .line 281
    const-string v3, "Unsupported feature: "

    .line 282
    .line 283
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    sget v1, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 287
    .line 288
    invoke-static {v4, v7}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 289
    .line 290
    .line 291
    sget-object v1, Lcom/android/billingclient/api/i;->y:Lcom/android/billingclient/api/d;

    .line 292
    .line 293
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzH:Lcom/google/android/gms/internal/play_billing/A2;

    .line 294
    .line 295
    invoke-virtual {v2, v6, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 296
    .line 297
    .line 298
    goto/16 :goto_15

    .line 299
    .line 300
    :pswitch_0
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->C:Z

    .line 301
    .line 302
    if-eqz v1, :cond_3

    .line 303
    .line 304
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 305
    .line 306
    goto :goto_3

    .line 307
    :cond_3
    sget-object v1, Lcom/android/billingclient/api/i;->r:Lcom/android/billingclient/api/d;

    .line 308
    .line 309
    :goto_3
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzbM:Lcom/google/android/gms/internal/play_billing/A2;

    .line 310
    .line 311
    const/16 v4, 0x16

    .line 312
    .line 313
    invoke-virtual {v2, v4, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 314
    .line 315
    .line 316
    goto/16 :goto_15

    .line 317
    .line 318
    :pswitch_1
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->B:Z

    .line 319
    .line 320
    if-eqz v1, :cond_4

    .line 321
    .line 322
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 323
    .line 324
    goto :goto_4

    .line 325
    :cond_4
    sget-object v1, Lcom/android/billingclient/api/i;->x:Lcom/android/billingclient/api/d;

    .line 326
    .line 327
    :goto_4
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzbH:Lcom/google/android/gms/internal/play_billing/A2;

    .line 328
    .line 329
    const/16 v4, 0x15

    .line 330
    .line 331
    invoke-virtual {v2, v4, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 332
    .line 333
    .line 334
    goto/16 :goto_15

    .line 335
    .line 336
    :pswitch_2
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->A:Z

    .line 337
    .line 338
    if-eqz v1, :cond_5

    .line 339
    .line 340
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 341
    .line 342
    goto :goto_5

    .line 343
    :cond_5
    sget-object v1, Lcom/android/billingclient/api/i;->w:Lcom/android/billingclient/api/d;

    .line 344
    .line 345
    :goto_5
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzbo:Lcom/google/android/gms/internal/play_billing/A2;

    .line 346
    .line 347
    const/16 v4, 0x14

    .line 348
    .line 349
    invoke-virtual {v2, v4, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 350
    .line 351
    .line 352
    goto/16 :goto_15

    .line 353
    .line 354
    :pswitch_3
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->z:Z

    .line 355
    .line 356
    if-eqz v1, :cond_6

    .line 357
    .line 358
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 359
    .line 360
    goto :goto_6

    .line 361
    :cond_6
    sget-object v1, Lcom/android/billingclient/api/i;->v:Lcom/android/billingclient/api/d;

    .line 362
    .line 363
    :goto_6
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzaZ:Lcom/google/android/gms/internal/play_billing/A2;

    .line 364
    .line 365
    const/16 v4, 0x13

    .line 366
    .line 367
    invoke-virtual {v2, v4, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 368
    .line 369
    .line 370
    goto/16 :goto_15

    .line 371
    .line 372
    :pswitch_4
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->A:Z

    .line 373
    .line 374
    if-eqz v1, :cond_7

    .line 375
    .line 376
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 377
    .line 378
    goto :goto_7

    .line 379
    :cond_7
    sget-object v1, Lcom/android/billingclient/api/i;->u:Lcom/android/billingclient/api/d;

    .line 380
    .line 381
    :goto_7
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzaE:Lcom/google/android/gms/internal/play_billing/A2;

    .line 382
    .line 383
    const/16 v4, 0x12

    .line 384
    .line 385
    invoke-virtual {v2, v4, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 386
    .line 387
    .line 388
    goto/16 :goto_15

    .line 389
    .line 390
    :pswitch_5
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->y:Z

    .line 391
    .line 392
    if-eqz v1, :cond_8

    .line 393
    .line 394
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 395
    .line 396
    goto :goto_8

    .line 397
    :cond_8
    sget-object v1, Lcom/android/billingclient/api/i;->D:Lcom/android/billingclient/api/d;

    .line 398
    .line 399
    :goto_8
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzan:Lcom/google/android/gms/internal/play_billing/A2;

    .line 400
    .line 401
    invoke-virtual {v2, v8, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 402
    .line 403
    .line 404
    goto/16 :goto_15

    .line 405
    .line 406
    :pswitch_6
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->x:Z

    .line 407
    .line 408
    if-eqz v1, :cond_9

    .line 409
    .line 410
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 411
    .line 412
    goto :goto_9

    .line 413
    :cond_9
    sget-object v1, Lcom/android/billingclient/api/i;->C:Lcom/android/billingclient/api/d;

    .line 414
    .line 415
    :goto_9
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzah:Lcom/google/android/gms/internal/play_billing/A2;

    .line 416
    .line 417
    invoke-virtual {v2, v9, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 418
    .line 419
    .line 420
    goto/16 :goto_15

    .line 421
    .line 422
    :pswitch_7
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->v:Z

    .line 423
    .line 424
    if-eqz v1, :cond_a

    .line 425
    .line 426
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 427
    .line 428
    goto :goto_a

    .line 429
    :cond_a
    sget-object v1, Lcom/android/billingclient/api/i;->A:Lcom/android/billingclient/api/d;

    .line 430
    .line 431
    :goto_a
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzG:Lcom/google/android/gms/internal/play_billing/A2;

    .line 432
    .line 433
    invoke-virtual {v2, v5, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 434
    .line 435
    .line 436
    goto/16 :goto_15

    .line 437
    .line 438
    :pswitch_8
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->v:Z

    .line 439
    .line 440
    if-eqz v1, :cond_b

    .line 441
    .line 442
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 443
    .line 444
    goto :goto_b

    .line 445
    :cond_b
    sget-object v1, Lcom/android/billingclient/api/i;->z:Lcom/android/billingclient/api/d;

    .line 446
    .line 447
    :goto_b
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzF:Lcom/google/android/gms/internal/play_billing/A2;

    .line 448
    .line 449
    invoke-virtual {v2, v15, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 450
    .line 451
    .line 452
    goto/16 :goto_15

    .line 453
    .line 454
    :pswitch_9
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->u:Z

    .line 455
    .line 456
    if-eqz v1, :cond_c

    .line 457
    .line 458
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 459
    .line 460
    goto :goto_c

    .line 461
    :cond_c
    sget-object v1, Lcom/android/billingclient/api/i;->s:Lcom/android/billingclient/api/d;

    .line 462
    .line 463
    :goto_c
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzt:Lcom/google/android/gms/internal/play_billing/A2;

    .line 464
    .line 465
    invoke-virtual {v2, v14, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 466
    .line 467
    .line 468
    goto/16 :goto_15

    .line 469
    .line 470
    :pswitch_a
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->t:Z

    .line 471
    .line 472
    if-eqz v1, :cond_d

    .line 473
    .line 474
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 475
    .line 476
    goto :goto_d

    .line 477
    :cond_d
    sget-object v1, Lcom/android/billingclient/api/i;->p:Lcom/android/billingclient/api/d;

    .line 478
    .line 479
    :goto_d
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzai:Lcom/google/android/gms/internal/play_billing/A2;

    .line 480
    .line 481
    invoke-virtual {v2, v13, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 482
    .line 483
    .line 484
    goto/16 :goto_15

    .line 485
    .line 486
    :pswitch_b
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->t:Z

    .line 487
    .line 488
    if-eqz v1, :cond_e

    .line 489
    .line 490
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 491
    .line 492
    goto :goto_e

    .line 493
    :cond_e
    sget-object v1, Lcom/android/billingclient/api/i;->p:Lcom/android/billingclient/api/d;

    .line 494
    .line 495
    :goto_e
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzs:Lcom/google/android/gms/internal/play_billing/A2;

    .line 496
    .line 497
    invoke-virtual {v2, v12, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 498
    .line 499
    .line 500
    goto :goto_15

    .line 501
    :pswitch_c
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->r:Z

    .line 502
    .line 503
    if-eqz v1, :cond_f

    .line 504
    .line 505
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 506
    .line 507
    goto :goto_f

    .line 508
    :cond_f
    sget-object v1, Lcom/android/billingclient/api/i;->q:Lcom/android/billingclient/api/d;

    .line 509
    .line 510
    :goto_f
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzu:Lcom/google/android/gms/internal/play_billing/A2;

    .line 511
    .line 512
    invoke-virtual {v2, v11, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 513
    .line 514
    .line 515
    goto :goto_15

    .line 516
    :pswitch_d
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->s:Z

    .line 517
    .line 518
    if-eqz v1, :cond_10

    .line 519
    .line 520
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 521
    .line 522
    goto :goto_10

    .line 523
    :cond_10
    sget-object v1, Lcom/android/billingclient/api/i;->o:Lcom/android/billingclient/api/d;

    .line 524
    .line 525
    :goto_10
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzE:Lcom/google/android/gms/internal/play_billing/A2;

    .line 526
    .line 527
    const/4 v4, 0x6

    .line 528
    invoke-virtual {v2, v4, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 529
    .line 530
    .line 531
    goto :goto_15

    .line 532
    :pswitch_e
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->q:Z

    .line 533
    .line 534
    if-eqz v1, :cond_11

    .line 535
    .line 536
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 537
    .line 538
    goto :goto_11

    .line 539
    :cond_11
    sget-object v1, Lcom/android/billingclient/api/i;->t:Lcom/android/billingclient/api/d;

    .line 540
    .line 541
    :goto_11
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzD:Lcom/google/android/gms/internal/play_billing/A2;

    .line 542
    .line 543
    invoke-virtual {v2, v7, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 544
    .line 545
    .line 546
    goto :goto_15

    .line 547
    :pswitch_f
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->o:Z

    .line 548
    .line 549
    if-eqz v1, :cond_12

    .line 550
    .line 551
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 552
    .line 553
    goto :goto_12

    .line 554
    :cond_12
    sget-object v1, Lcom/android/billingclient/api/i;->n:Lcom/android/billingclient/api/d;

    .line 555
    .line 556
    :goto_12
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzI:Lcom/google/android/gms/internal/play_billing/A2;

    .line 557
    .line 558
    const/4 v4, 0x4

    .line 559
    invoke-virtual {v2, v4, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 560
    .line 561
    .line 562
    goto :goto_15

    .line 563
    :pswitch_10
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->l:Z

    .line 564
    .line 565
    if-eqz v1, :cond_13

    .line 566
    .line 567
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 568
    .line 569
    goto :goto_13

    .line 570
    :cond_13
    sget-object v1, Lcom/android/billingclient/api/i;->m:Lcom/android/billingclient/api/d;

    .line 571
    .line 572
    :goto_13
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzj:Lcom/google/android/gms/internal/play_billing/A2;

    .line 573
    .line 574
    const/4 v4, 0x3

    .line 575
    invoke-virtual {v2, v4, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 576
    .line 577
    .line 578
    goto :goto_15

    .line 579
    :pswitch_11
    iget-boolean v1, v2, Lcom/android/billingclient/api/b;->k:Z

    .line 580
    .line 581
    if-eqz v1, :cond_14

    .line 582
    .line 583
    sget-object v1, Lcom/android/billingclient/api/i;->i:Lcom/android/billingclient/api/d;

    .line 584
    .line 585
    goto :goto_14

    .line 586
    :cond_14
    sget-object v1, Lcom/android/billingclient/api/i;->l:Lcom/android/billingclient/api/d;

    .line 587
    .line 588
    :goto_14
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzi:Lcom/google/android/gms/internal/play_billing/A2;

    .line 589
    .line 590
    invoke-virtual {v2, v10, v1, v3}, Lcom/android/billingclient/api/b;->t(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 591
    .line 592
    .line 593
    :goto_15
    iget v1, v1, Lcom/android/billingclient/api/d;->a:I

    .line 594
    .line 595
    iget-object v0, v0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 596
    .line 597
    check-cast v0, Lcom/android/billingclient/api/b;

    .line 598
    .line 599
    invoke-virtual {v0}, Lcom/android/billingclient/api/b;->J()Z

    .line 600
    .line 601
    .line 602
    if-nez v1, :cond_15

    .line 603
    .line 604
    return v6

    .line 605
    :cond_15
    return v16

    .line 606
    nop

    .line 607
    :sswitch_data_0
    .sparse-switch
        -0x1928a0a1 -> :sswitch_11
        0x17841 -> :sswitch_10
        0x17c22 -> :sswitch_f
        0x18003 -> :sswitch_e
        0x183e4 -> :sswitch_d
        0x187c5 -> :sswitch_c
        0x18ba6 -> :sswitch_b
        0x18f87 -> :sswitch_a
        0x19368 -> :sswitch_9
        0x19749 -> :sswitch_8
        0x19b2a -> :sswitch_7
        0x19f0b -> :sswitch_6
        0x1a2ec -> :sswitch_5
        0x1a6cd -> :sswitch_4
        0x1aaae -> :sswitch_3
        0x1ae8f -> :sswitch_2
        0xc5ff92e -> :sswitch_1
        0x7674caf6 -> :sswitch_0
    .end sparse-switch

    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final isProductTypeFeatureSupported()Z
    .locals 1

    .line 1
    const-string v0, "fff"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->isFeatureAvailable(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->isFeatureAvailable(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isServiceReady()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->googleBillingClient:Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    check-cast p0, Lcom/android/billingclient/api/b;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->J()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final querySkuDetails(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/f;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/a;",
            "Lcom/android/billingclient/api/f;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p0, Lei/g;

    .line 2
    .line 3
    invoke-static {p4}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-direct {p0, p4}, Lei/g;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    sget-object p4, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;->TAG:Ljava/lang/String;

    .line 11
    .line 12
    invoke-interface {p3}, Ljava/util/Map;->size()I

    .line 13
    .line 14
    .line 15
    invoke-interface {p3}, Ljava/util/Map;->size()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v2, "querySkuDetails: skuIdToCommerceOfferMap = "

    .line 22
    .line 23
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-static {p4, v0, v1}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 35
    .line 36
    .line 37
    new-instance p4, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$querySkuDetails$2$1;

    .line 38
    .line 39
    invoke-direct {p4, p0, p3}, Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$querySkuDetails$2$1;-><init>(Lkotlin/coroutines/Continuation;Ljava/util/Map;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p2, p4}, Lcom/android/billingclient/api/a;->d(Lcom/android/billingclient/api/f;Ls6/j;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lei/g;->a()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 50
    .line 51
    return-object p0
.end method
