.class public final Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->launchBillingFlow(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Landroid/os/Bundle;)V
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
    c = "com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel$launchBillingFlow$1"
    f = "CommerceSubscriptionsViewModel.kt"
    l = {
        0x162
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

.field public final synthetic d:Landroid/os/Bundle;

.field public final synthetic e:Landroid/app/Activity;

.field public final synthetic f:Lcom/apple/android/music/commerce/model/FuseSkuDetails;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Landroid/os/Bundle;Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;",
            "Landroid/os/Bundle;",
            "Landroid/app/Activity;",
            "Lcom/apple/android/music/commerce/model/FuseSkuDetails;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->c:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->d:Landroid/os/Bundle;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->e:Landroid/app/Activity;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->f:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->e:Landroid/app/Activity;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->f:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->c:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->d:Landroid/os/Bundle;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;-><init>(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Landroid/os/Bundle;Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->c:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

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
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->a:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    new-instance p1, Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v1, "x-android-apple-music-source"

    .line 35
    .line 36
    const-string v4, "GooglePlay"

    .line 37
    .line 38
    invoke-virtual {p1, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    iget-object v4, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->d:Landroid/os/Bundle;

    .line 43
    .line 44
    if-eqz v4, :cond_2

    .line 45
    .line 46
    const-string v5, "intent_key_bundle_extra"

    .line 47
    .line 48
    invoke-virtual {v4, v5}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    move-object v4, v1

    .line 54
    :goto_0
    instance-of v5, v4, Ljava/util/HashMap;

    .line 55
    .line 56
    if-eqz v5, :cond_3

    .line 57
    .line 58
    move-object v1, v4

    .line 59
    check-cast v1, Ljava/util/HashMap;

    .line 60
    .line 61
    :cond_3
    iput-object v2, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->a:Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;

    .line 62
    .line 63
    iput v3, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->b:I

    .line 64
    .line 65
    invoke-interface {v2, p1, v1, p0}, Lcom/apple/android/music/commerce/billing/viewmodel/PartnerBillingViewModelApi;->updateUnidaysStatus(Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v0, :cond_4

    .line 70
    .line 71
    return-object v0

    .line 72
    :cond_4
    move-object v0, v2

    .line 73
    :goto_1
    check-cast p1, Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 74
    .line 75
    invoke-static {v0, p1}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$setUnidaysResponse$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getUnidaysResponse$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getUnidaysResponse$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    if-eqz v0, :cond_5

    .line 90
    .line 91
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;->getStatus()I

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    new-instance v1, Ljava/lang/Integer;

    .line 96
    .line 97
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 98
    .line 99
    .line 100
    :cond_5
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getUnidaysResponse$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-eqz p1, :cond_6

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;->getStatus()I

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-nez p1, :cond_6

    .line 114
    .line 115
    invoke-static {v2}, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;->access$getGoogleBilling$p(Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel;)Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-static {v2}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->e:Landroid/app/Activity;

    .line 124
    .line 125
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/CommerceSubscriptionsViewModel$b;->f:Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 126
    .line 127
    invoke-virtual {p1, v1, p0, v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;->launchBillingFlow(Landroid/app/Activity;Lcom/apple/android/music/commerce/model/FuseSkuDetails;LNj/G;)V

    .line 128
    .line 129
    .line 130
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object p0
.end method
