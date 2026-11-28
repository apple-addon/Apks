.class final Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt;->PageEventMetricsHandler(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;Lz0/n;II)V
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
    c = "com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1"
    f = "PageEventMetricsHandler.kt"
    l = {}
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
.field final synthetic $builderAction:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lgk/z;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $didAppearState:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $metricsOverlay:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

.field final synthetic $state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

.field label:I


# direct methods
.method public constructor <init>(Lz0/t0;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Loi/l<",
            "-",
            "Lgk/z;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->$didAppearState:Lz0/t0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->$metricsOverlay:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->$builderAction:Loi/l;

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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->$didAppearState:Lz0/t0;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->$metricsOverlay:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->$builderAction:Loi/l;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;-><init>(Lz0/t0;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->$didAppearState:Lz0/t0;

    .line 11
    .line 12
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->$didAppearState:Lz0/t0;

    .line 28
    .line 29
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-interface {p1, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getOnMetricsEvent$AMSUIKit_release()Loi/l;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-nez p1, :cond_1

    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Page;

    .line 46
    .line 47
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->$metricsOverlay:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 48
    .line 49
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1;->$builderAction:Loi/l;

    .line 50
    .line 51
    invoke-direct {v0, v1, p0}, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Page;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0

    .line 60
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0
.end method
