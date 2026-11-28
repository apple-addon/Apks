.class final Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->ackPurchases(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$2$1"
    f = "BillingDataRepository.kt"
    l = {
        0x77
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $it:Lcom/apple/android/music/commerce/model/AMPurchase;

.field final synthetic $purchasedAcked:Lkotlin/jvm/internal/B;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/model/AMPurchase;Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;Lkotlin/jvm/internal/B;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/model/AMPurchase;",
            "Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;",
            "Lkotlin/jvm/internal/B;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->$it:Lcom/apple/android/music/commerce/model/AMPurchase;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->this$0:Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->$purchasedAcked:Lkotlin/jvm/internal/B;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->$it:Lcom/apple/android/music/commerce/model/AMPurchase;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->this$0:Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->$purchasedAcked:Lkotlin/jvm/internal/B;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;-><init>(Lcom/apple/android/music/commerce/model/AMPurchase;Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;Lkotlin/jvm/internal/B;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->$it:Lcom/apple/android/music/commerce/model/AMPurchase;

    .line 26
    .line 27
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->this$0:Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->$it:Lcom/apple/android/music/commerce/model/AMPurchase;

    .line 33
    .line 34
    iput v2, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->label:I

    .line 35
    .line 36
    invoke-virtual {p1, v1, p0}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->updatePurchaseToken(Lcom/apple/android/music/commerce/model/AMPurchase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    check-cast p1, Lcom/apple/android/music/commerce/model/UpdateTokenResponse;

    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    move-object v1, v0

    .line 54
    :goto_1
    if-nez v1, :cond_5

    .line 55
    .line 56
    if-eqz p1, :cond_4

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getErrors()[LJ7/c;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    move-object v1, v0

    .line 64
    :goto_2
    if-eqz v1, :cond_a

    .line 65
    .line 66
    array-length v1, v1

    .line 67
    if-nez v1, :cond_5

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_5
    if-eqz p1, :cond_6

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    :cond_6
    if-eqz p1, :cond_7

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getErrors()[LJ7/c;

    .line 78
    .line 79
    .line 80
    :cond_7
    if-eqz p1, :cond_8

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getResponseCode()Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    :cond_8
    if-eqz p1, :cond_9

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getResponseCode()Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    :cond_9
    if-eqz v0, :cond_a

    .line 92
    .line 93
    new-instance v0, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;

    .line 94
    .line 95
    sget-object v1, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;->SUBSCRIPTION_PURCHASE:Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;

    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getResponseCode()Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    const-string v3, "null cannot be cast to non-null type kotlin.Int"

    .line 102
    .line 103
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;-><init>(Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;I)V

    .line 111
    .line 112
    .line 113
    invoke-static {v0}, Lcom/apple/android/music/metrics/b;->s(Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;)V

    .line 114
    .line 115
    .line 116
    :cond_a
    :goto_3
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository$ackPurchases$2$1;->$purchasedAcked:Lkotlin/jvm/internal/B;

    .line 117
    .line 118
    iput-boolean v2, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 119
    .line 120
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0
.end method
