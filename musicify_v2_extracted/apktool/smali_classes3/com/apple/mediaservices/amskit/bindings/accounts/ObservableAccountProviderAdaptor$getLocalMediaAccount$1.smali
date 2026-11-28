.class final Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->getLocalMediaAccount(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;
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
    c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getLocalMediaAccount$1"
    f = "ObservableAccountProviderAdaptor.kt"
    l = {
        0x58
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
.field final synthetic $clientIdentifier:Ljava/lang/String;

.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->$clientIdentifier:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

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
    .locals 3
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
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->$clientIdentifier:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 13
    .line 14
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->label:I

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
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->L$0:Ljava/lang/Object;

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
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, LNj/G;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;

    .line 34
    .line 35
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->access$getAccountProvider$p(Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;)Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->$clientIdentifier:Ljava/lang/String;

    .line 40
    .line 41
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 42
    .line 43
    iput v2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->label:I

    .line 44
    .line 45
    invoke-interface {v1, v3, p0}, Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;->getLocalMediaAccount(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-ne p1, v0, :cond_2

    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 53
    .line 54
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

    .line 55
    .line 56
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 57
    .line 58
    if-eqz v1, :cond_4

    .line 59
    .line 60
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 67
    .line 68
    if-nez p1, :cond_3

    .line 69
    .line 70
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

    .line 71
    .line 72
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;

    .line 73
    .line 74
    invoke-direct {p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;)V

    .line 78
    .line 79
    .line 80
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0

    .line 83
    :cond_3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;

    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->clone()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$getLocalMediaAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

    .line 97
    .line 98
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;)V

    .line 99
    .line 100
    .line 101
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_4
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 105
    .line 106
    if-eqz p0, :cond_5

    .line 107
    .line 108
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 109
    .line 110
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;

    .line 115
    .line 116
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 117
    .line 118
    invoke-virtual {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;)V

    .line 126
    .line 127
    .line 128
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0

    .line 131
    :cond_5
    new-instance p0, Lai/n;

    .line 132
    .line 133
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 134
    .line 135
    .line 136
    throw p0
.end method
