.class final Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->takeSnapshot()Lcom/apple/mediaservices/amskit/bindings/IViewTask;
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
    c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$takeSnapshot$1"
    f = "IWebView.kt"
    l = {
        0xb9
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
.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/IViewTask$Completable;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/IViewTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/IViewTask$Completable;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;->$task:Lcom/apple/mediaservices/amskit/bindings/IViewTask$Completable;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;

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

.method public static synthetic c(Lcom/apple/mediaservices/amskit/webcontainers/IView;)Lcom/apple/mediaservices/amskit/bindings/IView;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;->invokeSuspend$lambda$2$lambda$1(Lcom/apple/mediaservices/amskit/webcontainers/IView;)Lcom/apple/mediaservices/amskit/bindings/IView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$2$lambda$1(Lcom/apple/mediaservices/amskit/webcontainers/IView;)Lcom/apple/mediaservices/amskit/bindings/IView;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IViewKt;->viewNativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IView;)Lcom/apple/mediaservices/amskit/bindings/AndroidView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    new-instance p1, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;->$task:Lcom/apple/mediaservices/amskit/bindings/IViewTask$Completable;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/IViewTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Lkotlin/coroutines/Continuation;)V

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

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;->label:I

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
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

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
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;

    .line 30
    .line 31
    :try_start_1
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;->label:I

    .line 36
    .line 37
    invoke-interface {p1, p0}, Lcom/apple/mediaservices/amskit/webcontainers/IWebView;->takeSnapshot(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-ne p1, v0, :cond_2

    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 45
    .line 46
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/l;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-static {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 56
    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 60
    .line 61
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedIView;

    .line 72
    .line 73
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedIView;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 78
    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/IView;

    .line 88
    .line 89
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedIView;

    .line 90
    .line 91
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedIView;-><init>(Lcom/apple/mediaservices/amskit/bindings/IView;)V

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    new-instance p1, Lai/n;

    .line 96
    .line 97
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 98
    .line 99
    .line 100
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 101
    :goto_1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 102
    .line 103
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedIView;

    .line 108
    .line 109
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedIView;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 110
    .line 111
    .line 112
    :goto_2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$takeSnapshot$1;->$task:Lcom/apple/mediaservices/amskit/bindings/IViewTask$Completable;

    .line 113
    .line 114
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/IViewTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedIView;)V

    .line 115
    .line 116
    .line 117
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0
.end method
