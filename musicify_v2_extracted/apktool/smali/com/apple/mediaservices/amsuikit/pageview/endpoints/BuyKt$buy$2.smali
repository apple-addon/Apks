.class final Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt;->buy(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt$buy$2"
    f = "Buy.kt"
    l = {
        0x1b,
        0x27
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
.field final synthetic $buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

.field final synthetic $externalStoreDetail:Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

.field final synthetic $handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

.field final synthetic $onComplete:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $this_buy:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$this_buy:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$externalStoreDetail:Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$onComplete:Loi/l;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$this_buy:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$externalStoreDetail:Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$onComplete:Loi/l;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$this_buy:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 33
    .line 34
    iput v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->label:I

    .line 35
    .line 36
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt;->awaitActivity(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-ne p1, v0, :cond_3

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_3
    :goto_0
    move-object v10, p1

    .line 44
    check-cast v10, Landroid/app/Activity;

    .line 45
    .line 46
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$this_buy:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getBagService$AMSUIKit_release()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$this_buy:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAccount$AMSUIKit_release()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->make()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    new-instance v4, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;

    .line 65
    .line 66
    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$buyParams:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 67
    .line 68
    iget-object v9, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$externalStoreDetail:Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

    .line 69
    .line 70
    invoke-direct/range {v4 .. v10}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;-><init>(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Landroid/app/Activity;)V

    .line 71
    .line 72
    .line 73
    sget-object p1, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;

    .line 74
    .line 75
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$this_buy:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAmsKit$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    iput v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->label:I

    .line 82
    .line 83
    invoke-virtual {p1, v1, v4, p0}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p1, v0, :cond_4

    .line 88
    .line 89
    :goto_1
    return-object v0

    .line 90
    :cond_4
    :goto_2
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 91
    .line 92
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 93
    .line 94
    if-eqz v0, :cond_6

    .line 95
    .line 96
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;

    .line 103
    .line 104
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    if-eqz p1, :cond_5

    .line 109
    .line 110
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$this_buy:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 111
    .line 112
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getPageViewContext$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;->setAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V

    .line 117
    .line 118
    .line 119
    :cond_5
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt$buy$2;->$onComplete:Loi/l;

    .line 120
    .line 121
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UpsellComplete;

    .line 122
    .line 123
    invoke-direct {p1, v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$UpsellComplete;-><init>(Z)V

    .line 124
    .line 125
    .line 126
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object p0

    .line 132
    :cond_6
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 133
    .line 134
    if-eqz p0, :cond_7

    .line 135
    .line 136
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 137
    .line 138
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AMSException;->amsErrorCode:Lcom/apple/mediaservices/amskit/AMSErrorCode;

    .line 143
    .line 144
    sget-object p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->Ok:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 145
    .line 146
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    .line 148
    return-object p0

    .line 149
    :cond_7
    new-instance p0, Lai/n;

    .line 150
    .line 151
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 152
    .line 153
    .line 154
    throw p0
.end method
