.class public final Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J$\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\nH\u0087@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;",
        "",
        "<init>",
        "()V",
        "make",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;",
        "url",
        "Ljava/net/URL;",
        "bagService",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;->make$lambda$0(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final make$lambda$0(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;Lkotlin/jvm/internal/g;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public final make(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1;-><init>(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1;->label:I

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
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->Companion:Lcom/apple/mediaservices/amskit/bindings/AMSURL$Companion;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const-string v1, "toString(...)"

    .line 58
    .line 59
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AMSURL$Companion;->parse(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSURL;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 75
    .line 76
    const-string p1, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl"

    .line 77
    .line 78
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    check-cast p2, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 82
    .line 83
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;->make(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/bindings/BagService;)Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilderTask;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    iput v2, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1;->label:I

    .line 92
    .line 93
    const/4 p1, 0x0

    .line 94
    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    if-ne p0, p3, :cond_3

    .line 99
    .line 100
    return-object p3

    .line 101
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 102
    .line 103
    new-instance p1, LI/h1;

    .line 104
    .line 105
    const/4 p2, 0x4

    .line 106
    invoke-direct {p1, p2}, LI/h1;-><init>(I)V

    .line 107
    .line 108
    .line 109
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    return-object p0
.end method
