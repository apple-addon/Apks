.class final Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper;->makeWebSnapshotView(Lcom/apple/mediaservices/amskit/bindings/IWebView;)Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask;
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
    c = "com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeWebSnapshotView$1"
    f = "IViewFactory.kt"
    l = {
        0xc3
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
.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$Completable;

.field final synthetic $view:Lcom/apple/mediaservices/amskit/bindings/IWebView;

.field L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper;Lcom/apple/mediaservices/amskit/bindings/IWebView;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$Completable;",
            "Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper;",
            "Lcom/apple/mediaservices/amskit/bindings/IWebView;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->$task:Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$Completable;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->$view:Lcom/apple/mediaservices/amskit/bindings/IWebView;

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
    new-instance p1, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->$task:Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$Completable;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->$view:Lcom/apple/mediaservices/amskit/bindings/IWebView;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper;Lcom/apple/mediaservices/amskit/bindings/IWebView;Lkotlin/coroutines/Continuation;)V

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

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->label:I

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
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->$view:Lcom/apple/mediaservices/amskit/bindings/IWebView;

    .line 36
    .line 37
    :try_start_1
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper;->getViewFactory()Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/webcontainers/IWebViewKt;->unwrap(Lcom/apple/mediaservices/amskit/bindings/IWebView;)Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iput-object v3, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->L$0:Ljava/lang/Object;

    .line 48
    .line 49
    iput v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->label:I

    .line 50
    .line 51
    invoke-interface {p1, v1, p0}, Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;->makeWebSnapshotView(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p1, v0, :cond_2

    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_2
    move-object v0, v3

    .line 59
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotViewKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;)Lcom/apple/mediaservices/amskit/bindings/AndroidWebSnapshotView;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 70
    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 74
    .line 75
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebSnapshotView;

    .line 86
    .line 87
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebSnapshotView;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_3
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 92
    .line 93
    if-eqz v0, :cond_4

    .line 94
    .line 95
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotView;

    .line 102
    .line 103
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebSnapshotView;

    .line 104
    .line 105
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebSnapshotView;-><init>(Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotView;)V

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_4
    new-instance p1, Lai/n;

    .line 110
    .line 111
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 112
    .line 113
    .line 114
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 115
    :goto_1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 116
    .line 117
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebSnapshotView;

    .line 122
    .line 123
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebSnapshotView;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 124
    .line 125
    .line 126
    :goto_2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper$makeWebSnapshotView$1;->$task:Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$Completable;

    .line 127
    .line 128
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebSnapshotView;)V

    .line 129
    .line 130
    .line 131
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0
.end method
