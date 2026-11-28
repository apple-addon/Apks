.class public final Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->performForResult(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1"
    f = "ExecuteHTTPRequestTask.kt"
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

.field final synthetic $encodeResult$inlined:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;

.field final synthetic $option$inlined:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

.field final synthetic $option$inlined$1:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->$amsKit$inlined:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->$encodeResult$inlined:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->$option$inlined:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

    .line 6
    .line 7
    iput-object p5, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->$option$inlined$1:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

    .line 8
    .line 9
    const/4 p2, 0x2

    .line 10
    invoke-direct {p0, p2, p1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;

    .line 2
    .line 3
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->$amsKit$inlined:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    .line 5
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->$encodeResult$inlined:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->$option$inlined:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

    .line 8
    .line 9
    iget-object v5, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->$option$inlined$1:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

    .line 10
    .line 11
    move-object v1, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->L$0:Ljava/lang/Object;

    .line 16
    .line 17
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
            "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const-class v3, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 7
    .line 8
    const-string v4, "cleaning up task for "

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->L$0:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, LNj/r0;

    .line 17
    .line 18
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->L$0:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, LNj/G;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    :try_start_1
    sget-object v5, LNj/I;->UNDISPATCHED:LNj/I;

    .line 41
    .line 42
    new-instance v6, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1$1;

    .line 43
    .line 44
    iget-object v7, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->$option$inlined$1:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

    .line 45
    .line 46
    invoke-direct {v6, v1, v7}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1$1;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;)V

    .line 47
    .line 48
    .line 49
    invoke-static {p1, v1, v5, v6, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 50
    .line 51
    .line 52
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 53
    :try_start_2
    iget-object v5, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->$amsKit$inlined:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 54
    .line 55
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    sget-object v6, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;

    .line 60
    .line 61
    iget-object v7, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->$encodeResult$inlined:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;

    .line 62
    .line 63
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;->getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    iget-object v8, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->$option$inlined:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

    .line 68
    .line 69
    invoke-virtual {v8}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    invoke-virtual {v6, v5, v7, v8}, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings;->perform(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;)Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestResultTask;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->L$0:Ljava/lang/Object;

    .line 78
    .line 79
    iput v2, p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;->label:I

    .line 80
    .line 81
    invoke-virtual {v5, v1, p0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 85
    if-ne p0, v0, :cond_2

    .line 86
    .line 87
    return-object v0

    .line 88
    :cond_2
    move-object v9, p1

    .line 89
    move-object p1, p0

    .line 90
    move-object p0, v9

    .line 91
    :goto_0
    if-eqz p0, :cond_3

    .line 92
    .line 93
    new-instance v0, Ljava/util/concurrent/CancellationException;

    .line 94
    .line 95
    invoke-static {v3, v4}, LHd/a;->c(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-interface {p0, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 103
    .line 104
    .line 105
    :cond_3
    return-object p1

    .line 106
    :catchall_1
    move-exception p0

    .line 107
    move-object v9, p1

    .line 108
    move-object p1, p0

    .line 109
    move-object p0, v9

    .line 110
    goto :goto_1

    .line 111
    :catchall_2
    move-exception p0

    .line 112
    move-object p1, p0

    .line 113
    move-object p0, v1

    .line 114
    :goto_1
    if-eqz p0, :cond_4

    .line 115
    .line 116
    new-instance v0, Ljava/util/concurrent/CancellationException;

    .line 117
    .line 118
    invoke-static {v3, v4}, LHd/a;->c(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-interface {p0, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 126
    .line 127
    .line 128
    :cond_4
    throw p1
.end method
