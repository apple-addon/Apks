.class public final Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Lcom/apple/mediaservices/amskit/bindings/Expected<",
        "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1"
    f = "CredentialsAuthenticateTask.kt"
    l = {
        0x26
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00028\u0000\"\u0006\u0008\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n\u00a8\u0006\u0002"
    }
    d2 = {
        "T",
        "LNj/G;",
        "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $amsKit$inlined:Lcom/apple/mediaservices/amskit/AMSKit;

.field final synthetic $options$inlined:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

.field final synthetic $options$inlined$1:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->$amsKit$inlined:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->$options$inlined:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->$options$inlined$1:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

    .line 6
    .line 7
    const/4 p2, 0x2

    .line 8
    invoke-direct {p0, p2, p1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->$amsKit$inlined:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->$options$inlined:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->$options$inlined$1:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

    .line 8
    .line 9
    invoke-direct {v0, p2, v1, v2, p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->L$0:Ljava/lang/Object;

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
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    const-class v4, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 8
    .line 9
    const-string v5, "cleaning up task for "

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->L$1:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Ljava/lang/AutoCloseable;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->L$0:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, LNj/r0;

    .line 22
    .line 23
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 32
    .line 33
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0

    .line 37
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, LNj/G;

    .line 43
    .line 44
    :try_start_1
    sget-object v1, LNj/I;->UNDISPATCHED:LNj/I;

    .line 45
    .line 46
    new-instance v6, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;

    .line 47
    .line 48
    iget-object v7, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->$options$inlined$1:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

    .line 49
    .line 50
    invoke-direct {v6, v2, v7}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1$1;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p1, v2, v1, v6, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 54
    .line 55
    .line 56
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 57
    :try_start_2
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->$amsKit$inlined:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iget-object v6, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->$options$inlined:Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

    .line 64
    .line 65
    invoke-virtual {v6}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    invoke-static {v1, v6}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->perform(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;

    .line 70
    .line 71
    .line 72
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 73
    :try_start_3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->L$0:Ljava/lang/Object;

    .line 74
    .line 75
    iput-object v1, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->L$1:Ljava/lang/Object;

    .line 76
    .line 77
    iput v3, p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$perform$$inlined$launchWithCancellationListener$1;->label:I

    .line 78
    .line 79
    invoke-virtual {v1, v2, p0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 83
    if-ne p0, v0, :cond_2

    .line 84
    .line 85
    return-object v0

    .line 86
    :cond_2
    move-object v0, p1

    .line 87
    move-object p1, p0

    .line 88
    move-object p0, v0

    .line 89
    move-object v0, v1

    .line 90
    :goto_0
    :try_start_4
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 91
    .line 92
    :try_start_5
    invoke-static {v0, v2}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 93
    .line 94
    .line 95
    if-eqz p0, :cond_3

    .line 96
    .line 97
    new-instance v0, Ljava/util/concurrent/CancellationException;

    .line 98
    .line 99
    invoke-static {v4, v5}, LHd/a;->c(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-interface {p0, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 107
    .line 108
    .line 109
    :cond_3
    return-object p1

    .line 110
    :catchall_1
    move-exception p1

    .line 111
    goto :goto_5

    .line 112
    :goto_1
    move-object v1, v0

    .line 113
    goto :goto_2

    .line 114
    :catchall_2
    move-exception p0

    .line 115
    move-object v8, p1

    .line 116
    move-object p1, p0

    .line 117
    move-object p0, v8

    .line 118
    :goto_2
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 119
    :catchall_3
    move-exception v0

    .line 120
    :try_start_7
    invoke-static {v1, p1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 121
    .line 122
    .line 123
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 124
    :catchall_4
    move-exception p0

    .line 125
    move-object v2, p1

    .line 126
    :goto_3
    move-object p1, p0

    .line 127
    goto :goto_4

    .line 128
    :catchall_5
    move-exception p0

    .line 129
    goto :goto_3

    .line 130
    :goto_4
    move-object p0, v2

    .line 131
    :goto_5
    if-eqz p0, :cond_4

    .line 132
    .line 133
    new-instance v0, Ljava/util/concurrent/CancellationException;

    .line 134
    .line 135
    invoke-static {v4, v5}, LHd/a;->c(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-interface {p0, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 143
    .line 144
    .line 145
    :cond_4
    throw p1
.end method
