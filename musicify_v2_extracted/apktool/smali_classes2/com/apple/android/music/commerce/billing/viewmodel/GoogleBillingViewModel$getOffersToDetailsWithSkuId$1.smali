.class final Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getOffersToDetailsWithSkuId(Ljava/lang/String;)V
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
    c = "com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel$getOffersToDetailsWithSkuId$1"
    f = "GoogleBillingViewModel.kt"
    l = {
        0xe5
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
.field final synthetic $skuId:Ljava/lang/String;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->$skuId:Ljava/lang/String;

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
    new-instance p1, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->$skuId:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;-><init>(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->label:I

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
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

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
    :try_start_1
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getGoogleBilling$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingUIInterface;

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
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->$skuId:Ljava/lang/String;

    .line 36
    .line 37
    iput v2, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->label:I

    .line 38
    .line 39
    invoke-virtual {p1, v1, p0}, Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;->querySkuDetails(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-ne p1, v0, :cond_2

    .line 44
    .line 45
    return-object v0

    .line 46
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 47
    .line 48
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    if-eqz p1, :cond_3

    .line 57
    .line 58
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getGoogleSkuDetailsLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :catch_0
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 69
    .line 70
    invoke-static {p1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->access$getTAG$p(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel$getOffersToDetailsWithSkuId$1;->this$0:Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->getGoogleSkuDetailsLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    new-instance p1, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;

    .line 80
    .line 81
    invoke-direct {p1}, Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0
.end method
