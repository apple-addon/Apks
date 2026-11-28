.class public final Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;,
        Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;,
        Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;,
        Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0004\u0010\u0011\u0012\u0013B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J,\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000cH\u0087@\u00a2\u0006\u0002\u0010\rJ,\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000cH\u0087@\u00a2\u0006\u0002\u0010\r\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;",
        "",
        "<init>",
        "()V",
        "perform",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "encodeResult",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;",
        "option",
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "performForResult",
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;",
        "OptionsBuilder",
        "Options",
        "Result",
        "IHandler",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->INSTANCE:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;)Lcom/apple/mediaservices/amskit/network/HTTPResponse;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->perform$lambda$0(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;)Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final perform$lambda$0(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;)Lcom/apple/mediaservices/amskit/network/HTTPResponse;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;->getHttpResponse()Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;",
            "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$perform$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$perform$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$perform$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$perform$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$perform$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$perform$1;-><init>(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$perform$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$perform$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput v3, v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$perform$1;->label:I

    .line 52
    .line 53
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->performForResult(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p4

    .line 57
    if-ne p4, v1, :cond_3

    .line 58
    .line 59
    return-object v1

    .line 60
    :cond_3
    :goto_1
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 61
    .line 62
    new-instance p0, LDc/a;

    .line 63
    .line 64
    const/16 p1, 0x8

    .line 65
    .line 66
    invoke-direct {p0, p1}, LDc/a;-><init>(I)V

    .line 67
    .line 68
    .line 69
    invoke-static {p4, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0
.end method

.method public final performForResult(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;",
            "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$1;-><init>(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance v3, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;

    .line 52
    .line 53
    const/4 v4, 0x0

    .line 54
    move-object v8, p3

    .line 55
    move-object v5, p1

    .line 56
    move-object v6, p2

    .line 57
    move-object v7, p3

    .line 58
    invoke-direct/range {v3 .. v8}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;)V

    .line 59
    .line 60
    .line 61
    iput v2, v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$performForResult$1;->label:I

    .line 62
    .line 63
    invoke-static {v3, v0}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    if-ne p0, p4, :cond_3

    .line 68
    .line 69
    return-object p4

    .line 70
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 71
    .line 72
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 73
    .line 74
    if-eqz p1, :cond_4

    .line 75
    .line 76
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Ljava/lang/AutoCloseable;

    .line 83
    .line 84
    :try_start_0
    move-object p1, p0

    .line 85
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;

    .line 86
    .line 87
    sget-object p2, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 88
    .line 89
    new-instance p3, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;

    .line 90
    .line 91
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-direct {p3, p1}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;-><init>(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, p3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 98
    .line 99
    .line 100
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    const/4 p2, 0x0

    .line 102
    invoke-static {p0, p2}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 103
    .line 104
    .line 105
    return-object p1

    .line 106
    :catchall_0
    move-exception v0

    .line 107
    move-object p1, v0

    .line 108
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 109
    :catchall_1
    move-exception v0

    .line 110
    move-object p2, v0

    .line 111
    invoke-static {p0, p1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 112
    .line 113
    .line 114
    throw p2

    .line 115
    :cond_4
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 116
    .line 117
    if-eqz p1, :cond_5

    .line 118
    .line 119
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 120
    .line 121
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 126
    .line 127
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    return-object p0

    .line 132
    :cond_5
    new-instance p0, Lai/n;

    .line 133
    .line 134
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 135
    .line 136
    .line 137
    throw p0
.end method
