.class final Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;->handleAuthenticateRequest(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;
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
    c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAuthenticateRequest$1"
    f = "IWebHandler.kt"
    l = {
        0x63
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
.field final synthetic $request:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask$Completable;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask$Completable;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;",
            "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;",
            "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask$Completable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->$request:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->$task:Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask$Completable;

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

.method public static synthetic c(Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->invokeSuspend$lambda$2$lambda$1(Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$2$lambda$1(Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    new-instance p1, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->$request:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->$task:Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask$Completable;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask$Completable;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->label:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;->getWebHandler()Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v1, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;

    .line 32
    .line 33
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->$request:Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;

    .line 34
    .line 35
    invoke-direct {v1, v3}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)V

    .line 36
    .line 37
    .line 38
    iput v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->label:I

    .line 39
    .line 40
    invoke-interface {p1, v1, p0}, Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;->handleAuthenticateRequest(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-ne p1, v0, :cond_2

    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 48
    .line 49
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 50
    .line 51
    :try_start_0
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/f;

    .line 52
    .line 53
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-static {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 61
    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 65
    .line 66
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedAuthenticateResult;

    .line 77
    .line 78
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedAuthenticateResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :catchall_0
    move-exception p1

    .line 83
    goto :goto_1

    .line 84
    :cond_3
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 85
    .line 86
    if-eqz v0, :cond_4

    .line 87
    .line 88
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;

    .line 95
    .line 96
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedAuthenticateResult;

    .line 97
    .line 98
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedAuthenticateResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;)V

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_4
    new-instance p1, Lai/n;

    .line 103
    .line 104
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 105
    .line 106
    .line 107
    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 108
    :goto_1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 109
    .line 110
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedAuthenticateResult;

    .line 115
    .line 116
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedAuthenticateResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 117
    .line 118
    .line 119
    :goto_2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAuthenticateRequest$1;->$task:Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask$Completable;

    .line 120
    .line 121
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedAuthenticateResult;)V

    .line 122
    .line 123
    .line 124
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0
.end method
