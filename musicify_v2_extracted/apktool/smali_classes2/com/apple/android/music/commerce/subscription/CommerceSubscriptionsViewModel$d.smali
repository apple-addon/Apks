.class public final Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->onOfferClicked(Landroid/app/Activity;Ljava/lang/String;)V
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
    c = "com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$onOfferClicked$2"
    f = "CommerceSubscriptionsViewModel.kt"
    l = {
        0xd7
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

.field public final synthetic c:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Lkotlin/jvm/internal/F;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;",
            "Lkotlin/jvm/internal/F<",
            "Lcom/apple/android/music/commerce/model/CommerceOffer;",
            ">;",
            "Landroid/app/Activity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;->b:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;->c:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;->d:Landroid/app/Activity;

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
    new-instance p1, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;->c:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;->d:Landroid/app/Activity;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;->b:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;-><init>(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Lkotlin/jvm/internal/F;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;->b:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getGoogleBilling$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->getRepository()Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;->c:Lkotlin/jvm/internal/F;

    .line 36
    .line 37
    iget-object v1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 38
    .line 39
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    check-cast v1, Lcom/apple/android/music/commerce/model/CommerceOffer;

    .line 43
    .line 44
    iput v3, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;->a:I

    .line 45
    .line 46
    invoke-virtual {p1, v1, p0}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->querySkuDetailsForOffer(Lcom/apple/android/music/commerce/model/CommerceOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-ne p1, v0, :cond_2

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;->getSkuList()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    invoke-static {v0, p1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    const/4 p1, 0x0

    .line 70
    :goto_1
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    if-eqz p1, :cond_4

    .line 74
    .line 75
    invoke-interface {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetails;->getSku()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    :cond_4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    if-eqz p1, :cond_5

    .line 86
    .line 87
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getGoogleBilling$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {v2}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$d;->d:Landroid/app/Activity;

    .line 96
    .line 97
    invoke-virtual {v0, p0, p1, v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->launchBillingFlow(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;LNj/G;)V

    .line 98
    .line 99
    .line 100
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0
.end method
