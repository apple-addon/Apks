.class final Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->loadRequest(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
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
    c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$loadRequest$1"
    f = "IWebView.kt"
    l = {
        0xde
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
.field final synthetic $request:Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

.field final synthetic $response:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;",
            "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;",
            "Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->$request:Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->$response:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->$task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;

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
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->$request:Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->$response:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->$task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;Lkotlin/coroutines/Continuation;)V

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

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->label:I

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
    goto :goto_1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_2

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
    new-instance p1, Lcom/apple/mediaservices/amskit/network/HTTPRequest;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->$request:Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;

    .line 30
    .line 31
    invoke-direct {p1, v1}, Lcom/apple/mediaservices/amskit/network/HTTPRequest;-><init>(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->$response:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    new-instance v1, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 45
    .line 46
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->$response:Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;

    .line 47
    .line 48
    invoke-direct {v1, v3}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;-><init>(Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 v1, 0x0

    .line 53
    :goto_0
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 54
    .line 55
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;

    .line 56
    .line 57
    :try_start_1
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;->getView()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    iput v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->label:I

    .line 62
    .line 63
    invoke-interface {v3, p1, v1, p0}, Lcom/apple/mediaservices/amskit/webcontainers/IWebView;->loadRequest(Lcom/apple/mediaservices/amskit/network/HTTPRequest;Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-ne p1, v0, :cond_3

    .line 68
    .line 69
    return-object v0

    .line 70
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 71
    .line 72
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 73
    .line 74
    if-eqz v0, :cond_4

    .line 75
    .line 76
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 77
    .line 78
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 89
    .line 90
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 91
    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_4
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 95
    .line 96
    if-eqz v0, :cond_5

    .line 97
    .line 98
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Lkotlin/Unit;

    .line 105
    .line 106
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 107
    .line 108
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>(Lkotlin/Unit;)V

    .line 109
    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_5
    new-instance p1, Lai/n;

    .line 113
    .line 114
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 115
    .line 116
    .line 117
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 118
    :goto_2
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 119
    .line 120
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 125
    .line 126
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 127
    .line 128
    .line 129
    :goto_3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper$loadRequest$1;->$task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 130
    .line 131
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;)V

    .line 132
    .line 133
    .line 134
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0
.end method
