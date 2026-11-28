.class final Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;->getCookiesVirtual()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;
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
    c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$getCookiesVirtual$1"
    f = "HTTPCookieProviderAdaptor.kt"
    l = {
        0x39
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
.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;",
            "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;->$task:Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;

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
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;->$task:Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;->label:I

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
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;->access$getCookieProvider$p(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;)Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput v2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;->label:I

    .line 32
    .line 33
    invoke-interface {p1, p0}, Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;->getCookies(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-ne p1, v0, :cond_2

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;->$task:Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;

    .line 43
    .line 44
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 45
    .line 46
    if-eqz v1, :cond_4

    .line 47
    .line 48
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Ljava/util/List;

    .line 55
    .line 56
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;

    .line 57
    .line 58
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    int-to-long v1, v1

    .line 66
    invoke-virtual {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;->reserve(J)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_3

    .line 78
    .line 79
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    check-cast v1, Lcom/apple/mediaservices/amskit/accounts/Cookie;

    .line 84
    .line 85
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImplKt;->toHTTPCookieImpl(Lcom/apple/mediaservices/amskit/accounts/Cookie;)Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;->emplaceBack(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$getCookiesVirtual$1;->$task:Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;

    .line 94
    .line 95
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieVector;

    .line 96
    .line 97
    invoke-direct {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieVector;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieVector;)V

    .line 101
    .line 102
    .line 103
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0

    .line 106
    :cond_4
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 107
    .line 108
    if-eqz p0, :cond_5

    .line 109
    .line 110
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieVector;

    .line 117
    .line 118
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 119
    .line 120
    invoke-virtual {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieVector;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieVector;)V

    .line 128
    .line 129
    .line 130
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object p0

    .line 133
    :cond_5
    new-instance p0, Lai/n;

    .line 134
    .line 135
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 136
    .line 137
    .line 138
    throw p0
.end method
