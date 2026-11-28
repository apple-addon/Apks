.class public final Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J<\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0008\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008H\u0087H\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJA\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0014\u0008\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u0014\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;",
        "",
        "<init>",
        "()V",
        "Ljava/net/URL;",
        "url",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "bagService",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;",
        "",
        "cb",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;",
        "build",
        "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/BagService;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bag",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "bundleInfo",
        "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;-><init>()V

    return-void
.end method

.method private final build$$forInline(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/BagService;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->Companion:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p4}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;->make(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 8
    .line 9
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;

    .line 20
    .line 21
    invoke-interface {p3, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_0
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 46
    .line 47
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0

    .line 52
    :cond_1
    new-instance p0, Lai/n;

    .line 53
    .line 54
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 55
    .line 56
    .line 57
    throw p0
.end method

.method public static synthetic build$default(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;
    .locals 0

    and-int/lit8 p0, p5, 0x8

    if-eqz p0, :cond_0

    .line 12
    sget-object p4, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$3;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$3;

    .line 13
    :cond_0
    const-string p0, "url"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "bag"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "bundleInfo"

    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "cb"

    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    new-instance p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;-><init>(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    invoke-interface {p4, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;

    move-result-object p0

    return-object p0
.end method

.method public static build$default(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/BagService;Loi/l;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    and-int/lit8 p0, p5, 0x4

    if-eqz p0, :cond_0

    .line 1
    sget-object p3, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$2;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$2;

    .line 2
    :cond_0
    sget-object p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->Companion:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;

    invoke-virtual {p0, p1, p2, p4}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;->make(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 3
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    if-eqz p1, :cond_1

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    move-result-object p0

    .line 4
    check-cast p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;

    .line 5
    invoke-interface {p3, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;

    move-result-object p0

    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    return-object p0

    .line 7
    :cond_1
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    if-eqz p1, :cond_2

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    move-result-object p0

    .line 8
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    return-object p0

    .line 9
    :cond_2
    new-instance p0, Lai/n;

    .line 10
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 11
    throw p0
.end method


# virtual methods
.method public final build(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;"
        }
    .end annotation

    const-string p0, "url"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "bag"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "bundleInfo"

    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "cb"

    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    new-instance p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;-><init>(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    invoke-interface {p4, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;

    move-result-object p0

    return-object p0
.end method

.method public final build(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/BagService;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p4, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$1;

    iget v1, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$1;

    invoke-direct {v0, p0, p4}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$1;-><init>(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$1;->result:Ljava/lang/Object;

    .line 1
    sget-object p4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    iget v1, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    if-ne v1, v2, :cond_1

    iget-object p1, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$1;->L$0:Ljava/lang/Object;

    move-object p3, p1

    check-cast p3, Loi/l;

    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 3
    sget-object p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->Companion:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;

    iput-object p3, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$1;->L$0:Ljava/lang/Object;

    iput v2, v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion$build$1;->label:I

    invoke-virtual {p0, p1, p2, v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;->make(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, p4, :cond_3

    return-object p4

    .line 4
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 5
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    if-eqz p1, :cond_4

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    move-result-object p0

    .line 6
    check-cast p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;

    .line 7
    invoke-interface {p3, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;

    move-result-object p0

    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    return-object p0

    .line 9
    :cond_4
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    if-eqz p1, :cond_5

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    move-result-object p0

    .line 10
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    return-object p0

    .line 11
    :cond_5
    new-instance p0, Lai/n;

    .line 12
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 13
    throw p0
.end method
