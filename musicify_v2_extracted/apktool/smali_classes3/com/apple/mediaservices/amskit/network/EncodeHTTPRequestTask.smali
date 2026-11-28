.class public final Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;,
        Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;,
        Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;,
        Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;,
        Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;,
        Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;,
        Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;,
        Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0008\u000c\r\u000e\u000f\u0010\u0011\u0012\u0013B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J$\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\nH\u0087@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;",
        "",
        "<init>",
        "()V",
        "perform",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "options",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "FPDIInfo",
        "MescalType",
        "AnisetteType",
        "IHTTPMethod",
        "Encoding",
        "OptionsBuilder",
        "Options",
        "Result",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;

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

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;->perform$lambda$0(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final perform$lambda$0(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;-><init>(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$perform$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$perform$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$perform$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$perform$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$perform$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$perform$1;-><init>(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$perform$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$perform$1;->label:I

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
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings;

    .line 56
    .line 57
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;->getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings;->perform(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;)Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestResultTask;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    iput v2, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$perform$1;->label:I

    .line 66
    .line 67
    const/4 p1, 0x0

    .line 68
    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-ne p0, p3, :cond_3

    .line 73
    .line 74
    return-object p3

    .line 75
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 76
    .line 77
    new-instance p1, LI/g1;

    .line 78
    .line 79
    const/4 p2, 0x7

    .line 80
    invoke-direct {p1, p2}, LI/g1;-><init>(I)V

    .line 81
    .line 82
    .line 83
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0
.end method
