.class public final Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J,\u0010\u0006\u001a\u00020\u00072\u0008\u0010\u0008\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00052\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u000c2\u0008\u0010\r\u001a\u0004\u0018\u00010\u0005J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00052\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u000c2\u0008\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0086@\u00a2\u0006\u0002\u0010\u0010J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00052\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0008\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0086@\u00a2\u0006\u0002\u0010\u0013J*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "make",
        "Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;",
        "bag",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bagNamespace",
        "accountIdentity",
        "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
        "clientDomain",
        "bagService",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "account",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "bagDomain",
        "resetIntervalSeconds",
        "",
        "dsid",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;-><init>()V

    return-void
.end method

.method public static synthetic make$default(Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;Ljava/lang/String;JJLjava/lang/String;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;
    .locals 7

    .line 1
    and-int/lit8 p7, p7, 0x8

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    const/4 p6, 0x0

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-wide v2, p2

    .line 9
    move-wide v4, p4

    .line 10
    move-object v6, p6

    .line 11
    invoke-virtual/range {v0 .. v6}, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;->make(Ljava/lang/String;JJLjava/lang/String;)Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method


# virtual methods
.method public final make(Lcom/apple/mediaservices/amskit/bag/Bag;Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;
    .locals 3

    const-string p0, "bagNamespace"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;

    .line 2
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;->Companion:Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding$Companion;

    .line 3
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast p1, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    goto :goto_0

    :cond_0
    move-object p1, v2

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bag/BagImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/IBag;

    move-result-object v2

    :cond_1
    if-nez p3, :cond_2

    .line 4
    sget-object p1, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->Companion:Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;->local()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    move-result-object p3

    :cond_2
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    move-result-object p1

    .line 5
    invoke-virtual {v0, v2, p2, p1, p4}, Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding$Companion;->make(Lcom/apple/mediaservices/amskit/bindings/IBag;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;

    move-result-object p1

    .line 6
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;-><init>(Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;)V

    return-object p0
.end method

.method public final make(Ljava/lang/String;JJLjava/lang/String;)Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;
    .locals 2

    const-string p0, "bagDomain"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    new-instance p0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;

    move-wide v0, p2

    move-object p2, p1

    .line 9
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;->Companion:Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding$Companion;

    .line 10
    new-instance p3, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;

    invoke-direct {p3, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;-><init>(J)V

    .line 11
    invoke-virtual/range {p1 .. p6}, Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding$Companion;->make(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;JLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;

    move-result-object p1

    .line 12
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;-><init>(Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;)V

    return-object p0
.end method

.method public final make(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p5, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;

    iget v1, v0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;->label:I

    :goto_0
    move-object v5, v0

    goto :goto_1

    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;

    invoke-direct {v0, p0, p5}, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;-><init>(Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;Lkotlin/coroutines/Continuation;)V

    goto :goto_0

    :goto_1
    iget-object p0, v5, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;->result:Ljava/lang/Object;

    .line 13
    sget-object p5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 14
    iget v0, v5, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;->label:I

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    if-ne v0, v1, :cond_1

    iget-object p1, v5, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;->L$2:Ljava/lang/Object;

    move-object p4, p1

    check-cast p4, Ljava/lang/String;

    iget-object p1, v5, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;->L$1:Ljava/lang/Object;

    move-object p3, p1

    check-cast p3, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    iget-object p1, v5, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;->L$0:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, Ljava/lang/String;

    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    iput-object p2, v5, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;->L$0:Ljava/lang/Object;

    iput-object p3, v5, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;->L$1:Ljava/lang/Object;

    iput-object p4, v5, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;->L$2:Ljava/lang/Object;

    iput v1, v5, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion$make$1;->label:I

    const/4 v6, 0x7

    const/4 v7, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, p1

    invoke-static/range {v1 .. v7}, Lcom/apple/mediaservices/amskit/bag/BagService;->createBag$default(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, p5, :cond_3

    return-object p5

    .line 16
    :cond_3
    :goto_2
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 17
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    const/4 p5, 0x0

    if-eqz p1, :cond_4

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    move-result-object p0

    goto :goto_3

    .line 18
    :cond_4
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    if-eqz p1, :cond_8

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    move-object p0, p5

    .line 19
    :goto_3
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    if-eqz p1, :cond_5

    check-cast p0, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    goto :goto_4

    :cond_5
    move-object p0, p5

    .line 20
    :goto_4
    new-instance p1, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;

    .line 21
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;->Companion:Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding$Companion;

    if-eqz p0, :cond_6

    .line 22
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bag/BagImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/IBag;

    move-result-object p5

    :cond_6
    if-nez p3, :cond_7

    .line 23
    sget-object p0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->Companion:Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;->local()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    move-result-object p3

    :cond_7
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    move-result-object p0

    .line 24
    invoke-virtual {v0, p5, p2, p0, p4}, Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding$Companion;->make(Lcom/apple/mediaservices/amskit/bindings/IBag;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;

    move-result-object p0

    .line 25
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;-><init>(Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;)V

    return-object p1

    .line 26
    :cond_8
    new-instance p0, Lai/n;

    .line 27
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 28
    throw p0
.end method

.method public final make(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    if-eqz p3, :cond_0

    .line 7
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    move-result-object p3

    :goto_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    goto :goto_1

    :cond_0
    const/4 p3, 0x0

    goto :goto_0

    :goto_1
    invoke-virtual/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;->make(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
