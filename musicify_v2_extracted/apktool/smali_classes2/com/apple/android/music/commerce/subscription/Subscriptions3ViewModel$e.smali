.class public final Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->purchaseSubscription(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e$a;
    }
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
    c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$purchaseSubscription$2$1"
    f = "Subscriptions3ViewModel.kt"
    l = {
        0x184,
        0x189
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
            "Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;->c:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;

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
    new-instance p1, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;->c:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;-><init>(Ljava/lang/String;Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;->c:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v3, :cond_1

    .line 13
    .line 14
    if-ne v1, v4, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto/16 :goto_2

    .line 20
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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    sget-object p1, LQb/a;->a:LQb/a;

    .line 37
    .line 38
    iput v3, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;->a:I

    .line 39
    .line 40
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;->b:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    invoke-static {v1, p0}, LQb/a;->l(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-ne p1, v0, :cond_3

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_0
    check-cast p1, LQb/g;

    .line 53
    .line 54
    sget-object v1, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e$a;->a:[I

    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    aget p1, v1, p1

    .line 61
    .line 62
    if-eq p1, v3, :cond_6

    .line 63
    .line 64
    if-eq p1, v4, :cond_5

    .line 65
    .line 66
    const/4 p0, 0x3

    .line 67
    if-ne p1, p0, :cond_4

    .line 68
    .line 69
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->getPurchaseResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    new-instance p1, Ljava/lang/Integer;

    .line 74
    .line 75
    const/16 v0, 0x6f

    .line 76
    .line 77
    invoke-direct {p1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v5}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->setPurchaseSubscriptionInProgress(Z)V

    .line 84
    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_4
    new-instance p0, Lai/n;

    .line 88
    .line 89
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 90
    .line 91
    .line 92
    throw p0

    .line 93
    :cond_5
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->getPurchaseResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    new-instance p1, Ljava/lang/Integer;

    .line 98
    .line 99
    const/16 v0, 0x70

    .line 100
    .line 101
    invoke-direct {p1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v5}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->setPurchaseSubscriptionInProgress(Z)V

    .line 108
    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_6
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->getPurchaseResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    new-instance v1, Ljava/lang/Integer;

    .line 116
    .line 117
    const/16 v6, 0x6e

    .line 118
    .line 119
    invoke-direct {v1, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    invoke-static {v2, v3}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->access$setSubscriptionChanged$p(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Z)V

    .line 126
    .line 127
    .line 128
    sget-object p1, LQb/a;->a:LQb/a;

    .line 129
    .line 130
    iput v4, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$e;->a:I

    .line 131
    .line 132
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    invoke-static {p1, v3, p0, v4}, LQb/a;->d(LQb/a;ZLkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    if-ne p1, v0, :cond_7

    .line 140
    .line 141
    :goto_1
    return-object v0

    .line 142
    :cond_7
    :goto_2
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 143
    .line 144
    invoke-virtual {v2, v5}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->setPurchaseSubscriptionInProgress(Z)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->loadSubscriptionData()V

    .line 148
    .line 149
    .line 150
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 151
    .line 152
    return-object p0
.end method
