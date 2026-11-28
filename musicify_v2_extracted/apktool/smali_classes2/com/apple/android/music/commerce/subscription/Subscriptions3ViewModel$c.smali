.class public final Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->loadSubscriptionDetails(Ljava/lang/String;)V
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
    c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$loadSubscriptionDetails$1"
    f = "Subscriptions3ViewModel.kt"
    l = {
        0x60
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;->c:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;->c:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;-><init>(Ljava/lang/String;Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;->c:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;->b:Ljava/lang/String;

    .line 31
    .line 32
    iput v3, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$c;->a:I

    .line 33
    .line 34
    invoke-static {p1, p0}, LNb/f;->a(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-ne p1, v0, :cond_2

    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;

    .line 42
    .line 43
    invoke-static {v2, p1}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->access$setSubscriptionDetailResponse$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetailResponse;->getSubscription()Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-static {v2, p0}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->access$setCurrentlySelectedSubscription$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getSubscriptionDetailLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 58
    .line 59
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :catch_0
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getSubscriptionDetailLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 71
    .line 72
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0
.end method
