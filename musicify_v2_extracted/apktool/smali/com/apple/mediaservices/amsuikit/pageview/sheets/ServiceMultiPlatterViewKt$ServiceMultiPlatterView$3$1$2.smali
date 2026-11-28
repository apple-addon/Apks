.class final Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->ServiceMultiPlatterView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/a;Loi/l;Lz0/n;I)V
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
    c = "com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2"
    f = "ServiceMultiPlatterView.kt"
    l = {
        0x5f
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

.field final synthetic $page:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

.field final synthetic $plan:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;

.field final synthetic $state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$plan:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$onComplete:Loi/l;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$page:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$plan:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$onComplete:Loi/l;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$page:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->label:I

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
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    move-object v6, p0

    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    move-object p1, v0

    .line 17
    move-object v6, p0

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :try_start_1
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 31
    .line 32
    move p1, v2

    .line 33
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$handlerFactory:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 34
    .line 35
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$plan:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;

    .line 36
    .line 37
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;->getBuyParams()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$plan:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;

    .line 42
    .line 43
    invoke-virtual {v4}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;->getExternalStoreDetail()Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$onComplete:Loi/l;

    .line 48
    .line 49
    iput p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->label:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 50
    .line 51
    move-object v6, p0

    .line 52
    :try_start_2
    invoke-static/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BuyKt;->buy(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 56
    if-ne p0, v0, :cond_2

    .line 57
    .line 58
    return-object v0

    .line 59
    :cond_2
    :goto_0
    iget-object p0, v6, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$page:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;->isLoading()Lz0/t0;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 66
    .line 67
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    .line 72
    return-object p0

    .line 73
    :catchall_1
    move-exception v0

    .line 74
    :goto_1
    move-object p1, v0

    .line 75
    goto :goto_2

    .line 76
    :catchall_2
    move-exception v0

    .line 77
    move-object v6, p0

    .line 78
    goto :goto_1

    .line 79
    :goto_2
    iget-object p0, v6, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2;->$page:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;->isLoading()Lz0/t0;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 86
    .line 87
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    throw p1
.end method
