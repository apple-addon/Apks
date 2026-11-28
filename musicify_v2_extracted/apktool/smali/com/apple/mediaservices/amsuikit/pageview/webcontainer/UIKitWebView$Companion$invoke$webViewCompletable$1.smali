.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion;->invoke(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;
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
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1"
    f = "UIKitWebView.kt"
    l = {
        0x5d
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;",
        "<anonymous>",
        "(LNj/G;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $activityContext:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic $applicationContext:Landroid/content/Context;

.field final synthetic $bag:Lcom/apple/mediaservices/amskit/bag/Bag;

.field final synthetic $scope:LNj/G;

.field final synthetic $scripts:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $scrollY:Lz0/q0;

.field final synthetic $webClientContext:Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(LQj/j0;Landroid/content/Context;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;LNj/G;Ljava/util/List;Lz0/q0;Lcom/apple/mediaservices/amskit/bag/Bag;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;",
            "Landroid/content/Context;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
            "LNj/G;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lz0/q0;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$activityContext:LQj/j0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$applicationContext:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$webClientContext:Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$scope:LNj/G;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$scripts:Ljava/util/List;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$scrollY:Lz0/q0;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$bag:Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$activityContext:LQj/j0;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$applicationContext:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$webClientContext:Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$scope:LNj/G;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$scripts:Ljava/util/List;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$scrollY:Lz0/q0;

    .line 14
    .line 15
    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$bag:Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;-><init>(LQj/j0;Landroid/content/Context;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;LNj/G;Ljava/util/List;Lz0/q0;Lcom/apple/mediaservices/amskit/bag/Bag;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->L$0:Ljava/lang/Object;

    .line 22
    .line 23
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
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->label:I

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
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, LNj/G;

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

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
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->L$0:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, LNj/G;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$activityContext:LQj/j0;

    .line 34
    .line 35
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1$invokeSuspend$$inlined$mapNotNull$1;

    .line 36
    .line 37
    invoke-direct {v3, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1$invokeSuspend$$inlined$mapNotNull$1;-><init>(LQj/g;)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    iput v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->label:I

    .line 43
    .line 44
    invoke-static {v3, p0}, Lcom/apple/android/music/library3/Q0;->v(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-ne v1, v0, :cond_2

    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_2
    move-object v0, p1

    .line 52
    move-object p1, v1

    .line 53
    :goto_0
    move-object v3, p1

    .line 54
    check-cast v3, Landroid/content/Context;

    .line 55
    .line 56
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;

    .line 57
    .line 58
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$applicationContext:Landroid/content/Context;

    .line 59
    .line 60
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$webClientContext:Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;->getWebJSDataProvider()Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$scope:LNj/G;

    .line 67
    .line 68
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$scripts:Ljava/util/List;

    .line 69
    .line 70
    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$scrollY:Lz0/q0;

    .line 71
    .line 72
    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$bag:Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 73
    .line 74
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;->$webClientContext:Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    invoke-direct/range {v1 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;-><init>(Landroid/content/Context;Landroid/content/Context;Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;LNj/G;Ljava/util/List;Lz0/q0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AMSKit;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    return-object v1
.end method
