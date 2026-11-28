.class final Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->getCookieProvider(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;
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
    c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getCookieProvider$1"
    f = "ObservableAccountProviderAdaptor.kt"
    l = {
        0x42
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
.field final synthetic $account:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;",
            "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->$account:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->$task:Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;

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
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->$account:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->$task:Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->label:I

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
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->access$getAccountProvider$p(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;)Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 32
    .line 33
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->$account:Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 34
    .line 35
    invoke-direct {v1, v3}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)V

    .line 36
    .line 37
    .line 38
    iput v2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->label:I

    .line 39
    .line 40
    invoke-interface {p1, v1, p0}, Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;->getCookieProvider(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->$task:Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;

    .line 54
    .line 55
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieProviderImpl;

    .line 56
    .line 57
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 58
    .line 59
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {v1, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieProviderImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieProviderImpl;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 77
    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->$task:Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;

    .line 81
    .line 82
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieProviderImpl;

    .line 83
    .line 84
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;

    .line 85
    .line 86
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getCookieProvider$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;

    .line 87
    .line 88
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->access$getScope$p(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;)LNj/G;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;

    .line 99
    .line 100
    invoke-direct {v2, p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;-><init>(LNj/G;Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {v1, v2}, Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieProviderImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieProviderImpl;)V

    .line 107
    .line 108
    .line 109
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 110
    .line 111
    return-object p0

    .line 112
    :cond_4
    new-instance p0, Lai/n;

    .line 113
    .line 114
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 115
    .line 116
    .line 117
    throw p0
.end method
