.class final Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;->handleAction(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;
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
    c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAction$1"
    f = "IWebHandler.kt"
    l = {
        0x77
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
.field final synthetic $action:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;",
            "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->$action:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->$task:Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;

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

.method public static synthetic c(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->invokeSuspend$lambda$2$lambda$1(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$2$lambda$1(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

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
    new-instance p1, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->$action:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->$task:Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->label:I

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
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->this$0:Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;->getWebHandler()Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->$action:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput v2, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->label:I

    .line 38
    .line 39
    invoke-interface {p1, v1, p0}, Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;->handleAction(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 49
    .line 50
    :try_start_0
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/e;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-static {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 60
    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 64
    .line 65
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;

    .line 76
    .line 77
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :catchall_0
    move-exception p1

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 84
    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    .line 94
    .line 95
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;

    .line 96
    .line 97
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)V

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    new-instance p1, Lai/n;

    .line 102
    .line 103
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 104
    .line 105
    .line 106
    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 107
    :goto_1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 108
    .line 109
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;

    .line 114
    .line 115
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 116
    .line 117
    .line 118
    :goto_2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper$handleAction$1;->$task:Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;

    .line 119
    .line 120
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyImpl;)V

    .line 121
    .line 122
    .line 123
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0
.end method
