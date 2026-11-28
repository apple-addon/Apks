.class public final Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->loadSubscriptionData()V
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
    c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$loadSubscriptionData$1"
    f = "Subscriptions3ViewModel.kt"
    l = {
        0x49
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;->b:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;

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
    new-instance p1, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;->b:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;-><init>(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;->b:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;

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
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->getSUBSCRIPTIONTYPE_MUSIC()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput v3, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$b;->a:I

    .line 35
    .line 36
    invoke-static {p1, p0}, LNb/j;->a(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-ne p1, v0, :cond_2

    .line 41
    .line 42
    return-object v0

    .line 43
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;

    .line 44
    .line 45
    invoke-static {v2, p1}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->access$setSubscriptionResponse$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;->getActive()Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-static {p0}, Lbi/v;->B0(Ljava/util/List;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 57
    .line 58
    if-eqz p0, :cond_3

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getSubscriptionId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    const/4 p0, 0x0

    .line 66
    :goto_1
    if-eqz p0, :cond_4

    .line 67
    .line 68
    invoke-static {v2, p0}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->access$setShowDetailsForSubscription$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, p0}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->loadSubscriptionDetails(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_4
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;->getActive()Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getSubscriptionsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 90
    .line 91
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionsResponse;->getActive()Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    check-cast p0, Ljava/lang/Iterable;

    .line 99
    .line 100
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-eqz p1, :cond_5

    .line 109
    .line 110
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 115
    .line 116
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getSubscriptionId()Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 120
    .line 121
    .line 122
    goto :goto_3

    .line 123
    :catch_0
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getSubscriptionsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 131
    .line 132
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p0
.end method
