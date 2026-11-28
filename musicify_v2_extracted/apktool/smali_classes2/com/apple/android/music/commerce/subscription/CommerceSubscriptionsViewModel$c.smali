.class public final Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->loadSubscriptionData()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$loadSubscriptionData$1"
    f = "CommerceSubscriptionsViewModel.kt"
    l = {
        0x33,
        0x34
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;->c:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;->c:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;-><init>(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;->c:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v4, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;->a:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;->a:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 30
    .line 31
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :try_start_2
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getGoogleBilling$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getCommerceApi()Lcom/apple/android/music/commerce/billing/network/CommerceApi;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object v2, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;->a:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 47
    .line 48
    iput v4, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;->b:I

    .line 49
    .line 50
    invoke-interface {p1, p0}, Lcom/apple/android/music/commerce/billing/network/CommerceApi;->getOffers(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-ne p1, v0, :cond_3

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    move-object v1, v2

    .line 58
    :goto_0
    check-cast p1, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 59
    .line 60
    invoke-static {v1, p1}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$setCommerceResponse$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Lcom/apple/android/music/commerce/model/CommerceOffersResponse;)V

    .line 61
    .line 62
    .line 63
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getGoogleBilling$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getRepository()Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getCommerceResponse$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iput-object v2, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;->a:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 76
    .line 77
    iput v3, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$c;->b:I

    .line 78
    .line 79
    invoke-virtual {p1, v1, p0}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->querySkuDetails(Lcom/apple/android/music/commerce/model/CommerceOffersResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    if-ne p1, v0, :cond_4

    .line 84
    .line 85
    :goto_1
    return-object v0

    .line 86
    :cond_4
    move-object p0, v2

    .line 87
    :goto_2
    check-cast p1, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 88
    .line 89
    invoke-static {p0, p1}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$setFuseSkuDetails$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getCommerceResponse$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getSubscriptionsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 107
    .line 108
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 109
    .line 110
    .line 111
    goto :goto_3

    .line 112
    :catch_0
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getSubscriptionsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 120
    .line 121
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0
.end method
