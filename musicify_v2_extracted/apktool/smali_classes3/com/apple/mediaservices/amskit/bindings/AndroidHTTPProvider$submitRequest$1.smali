.class final Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;->submitRequest(Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;)V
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
    c = "com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider$submitRequest$1"
    f = "AndroidHTTPProvider.kt"
    l = {
        0x17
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
.field final synthetic $callback:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;

.field final synthetic $httpResponse:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;",
            "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;",
            "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$httpResponse:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$callback:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;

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
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$httpResponse:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$callback:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->label:I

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
    move-object v9, p0

    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    move-object p1, v0

    .line 17
    move-object v9, p0

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :try_start_1
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;->getScope()LNj/G;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {p1}, LNj/H;->f(LNj/G;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;->getProvider()Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$httpResponse:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;->urlString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$httpResponse:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;->method()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const-string v1, "null cannot be cast to non-null type com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod"

    .line 58
    .line 59
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    move-object v5, p1

    .line 63
    check-cast v5, Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;

    .line 64
    .line 65
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$httpResponse:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;->headers()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const-string v1, "null cannot be cast to non-null type kotlin.collections.Iterable<kotlin.Pair<kotlin.String, kotlin.String>>"

    .line 72
    .line 73
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    move-object v6, p1

    .line 77
    check-cast v6, Ljava/lang/Iterable;

    .line 78
    .line 79
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$httpResponse:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;->body()[B

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$httpResponse:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;->msTimeout()I

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    iput v2, p0, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->label:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 92
    .line 93
    move-object v9, p0

    .line 94
    :try_start_2
    invoke-interface/range {v3 .. v9}, Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;->submitRequest(Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;Ljava/lang/Iterable;[BILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-ne p1, v0, :cond_2

    .line 99
    .line 100
    return-object v0

    .line 101
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;

    .line 102
    .line 103
    iget-object p0, v9, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$callback:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;

    .line 104
    .line 105
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;->complete(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 106
    .line 107
    .line 108
    goto :goto_3

    .line 109
    :catchall_1
    move-exception v0

    .line 110
    :goto_1
    move-object p1, v0

    .line 111
    goto :goto_2

    .line 112
    :catchall_2
    move-exception v0

    .line 113
    move-object v9, p0

    .line 114
    goto :goto_1

    .line 115
    :goto_2
    :try_start_3
    iget-object p0, v9, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$callback:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;

    .line 116
    .line 117
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;->completeExceptionally(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 118
    .line 119
    .line 120
    :goto_3
    iget-object p0, v9, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$httpResponse:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;

    .line 121
    .line 122
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 123
    .line 124
    .line 125
    iget-object p0, v9, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$callback:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;

    .line 126
    .line 127
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 128
    .line 129
    .line 130
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object p0

    .line 133
    :catchall_3
    move-exception v0

    .line 134
    move-object p0, v0

    .line 135
    iget-object p1, v9, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$httpResponse:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;

    .line 136
    .line 137
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 138
    .line 139
    .line 140
    iget-object p1, v9, Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider$submitRequest$1;->$callback:Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;

    .line 141
    .line 142
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 143
    .line 144
    .line 145
    throw p0
.end method
