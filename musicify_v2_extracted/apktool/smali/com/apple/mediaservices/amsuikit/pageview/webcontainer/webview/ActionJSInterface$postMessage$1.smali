.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->postMessage(ILjava/lang/String;)V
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
    c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$postMessage$1"
    f = "ActionJSInterface.kt"
    l = {
        0x1c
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
.field final synthetic $args:Ljava/lang/String;

.field final synthetic $eventId:I

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;Ljava/lang/String;ILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;",
            "Ljava/lang/String;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->$args:Ljava/lang/String;

    .line 4
    .line 5
    iput p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->$eventId:I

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
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->$args:Ljava/lang/String;

    .line 6
    .line 7
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->$eventId:I

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;Ljava/lang/String;ILkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->label:I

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
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :catch_0
    move-exception p1

    .line 17
    goto :goto_2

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
    :try_start_1
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->getWebJSDataProvider()Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->$args:Ljava/lang/String;

    .line 36
    .line 37
    iput v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->label:I

    .line 38
    .line 39
    invoke-virtual {p1, v1, p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;->postMessage(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 47
    .line 48
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, [B

    .line 53
    .line 54
    invoke-static {p1}, LGj/w;->w([B)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->$eventId:I

    .line 59
    .line 60
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;

    .line 61
    .line 62
    invoke-static {v1, v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->access$handleResponse(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;ILjava/lang/String;)LNj/r0;
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    .line 64
    .line 65
    goto :goto_3

    .line 66
    :goto_1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->$eventId:I

    .line 67
    .line 68
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;

    .line 69
    .line 70
    invoke-static {p0, v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->access$handleError(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;ILjava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    goto :goto_3

    .line 74
    :goto_2
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->$eventId:I

    .line 75
    .line 76
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface$postMessage$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;

    .line 77
    .line 78
    invoke-static {p0, v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;->access$handleError(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;ILcom/apple/mediaservices/amskit/AMSException;)LNj/r0;

    .line 79
    .line 80
    .line 81
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method
