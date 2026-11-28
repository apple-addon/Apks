.class final Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;->handleMediaAccount(Loi/l;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;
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
    c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$handleMediaAccount$1"
    f = "ObservableAccountProviderAdaptor.kt"
    l = {
        0xbc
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
.field final synthetic $cb:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Loi/l;Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->$cb:Loi/l;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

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
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->$cb:Loi/l;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;-><init>(Loi/l;Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->label:I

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
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->L$0:Ljava/lang/Object;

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
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, LNj/G;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->$cb:Loi/l;

    .line 34
    .line 35
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->L$0:Ljava/lang/Object;

    .line 36
    .line 37
    iput v2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->label:I

    .line 38
    .line 39
    invoke-interface {v1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

    .line 49
    .line 50
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 51
    .line 52
    if-eqz v1, :cond_5

    .line 53
    .line 54
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 61
    .line 62
    if-nez p1, :cond_3

    .line 63
    .line 64
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

    .line 65
    .line 66
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;

    .line 67
    .line 68
    invoke-direct {p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;)V

    .line 72
    .line 73
    .line 74
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0

    .line 77
    :cond_3
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->getIsLocal()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->getActiveClients()Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->empty()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    :cond_4
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;->clone()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;)V

    .line 110
    .line 111
    .line 112
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$handleMediaAccount$1;->$task:Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;

    .line 113
    .line 114
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;)V

    .line 115
    .line 116
    .line 117
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0

    .line 120
    :cond_5
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 121
    .line 122
    if-eqz p0, :cond_6

    .line 123
    .line 124
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;

    .line 131
    .line 132
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 133
    .line 134
    invoke-virtual {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaAccountAdaptorUptr;)V

    .line 142
    .line 143
    .line 144
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    .line 146
    return-object p0

    .line 147
    :cond_6
    new-instance p0, Lai/n;

    .line 148
    .line 149
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 150
    .line 151
    .line 152
    throw p0
.end method
