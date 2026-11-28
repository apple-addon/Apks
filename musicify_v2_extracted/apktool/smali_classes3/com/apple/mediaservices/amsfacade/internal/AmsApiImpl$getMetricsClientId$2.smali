.class final Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->getMetricsClientId(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/String;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMetricsClientId$2"
    f = "AmsApiImpl.kt"
    l = {
        0xbe,
        0xc5
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"
    }
    d2 = {
        "<anonymous>",
        ""
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;->invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;->label:I

    .line 4
    .line 5
    const/4 v7, 0x2

    .line 6
    const/4 v1, 0x1

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    if-ne v0, v7, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    move-object v0, p1

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    move-object v0, p1

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    sget-object v8, Lcom/apple/mediaservices/amskit/bag/BagService;->Companion:Lcom/apple/mediaservices/amskit/bag/BagService$Companion;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getAmsKit$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AMSKit;

    .line 39
    .line 40
    .line 41
    move-result-object v9

    .line 42
    iget-object v0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getBundleInfo$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 45
    .line 46
    .line 47
    move-result-object v10

    .line 48
    const/4 v12, 0x4

    .line 49
    const/4 v13, 0x0

    .line 50
    const/4 v11, 0x0

    .line 51
    invoke-static/range {v8 .. v13}, Lcom/apple/mediaservices/amskit/bag/BagService$Companion;->invoke$default(Lcom/apple/mediaservices/amskit/bag/BagService$Companion;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    move-object v2, v0

    .line 56
    sget-object v0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;->Companion:Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;

    .line 57
    .line 58
    sget-object v3, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->Companion:Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;

    .line 59
    .line 60
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;->local()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    iput v1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;->label:I

    .line 65
    .line 66
    move-object v1, v2

    .line 67
    const-string v2, "bagNamespace"

    .line 68
    .line 69
    const-string v4, "clientDomain"

    .line 70
    .line 71
    move-object v5, p0

    .line 72
    invoke-virtual/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;->make(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-ne v0, v6, :cond_3

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    :goto_0
    check-cast v0, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;

    .line 80
    .line 81
    iget-object v1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 82
    .line 83
    invoke-static {v1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getMetricsIdentifierProvider(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    iput v7, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$getMetricsClientId$2;->label:I

    .line 88
    .line 89
    invoke-virtual {v1, v0, p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;->getMetricsIdentifier(Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    if-ne v0, v6, :cond_4

    .line 94
    .line 95
    :goto_1
    return-object v6

    .line 96
    :cond_4
    :goto_2
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 97
    .line 98
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    move-object v1, v0

    .line 103
    check-cast v1, Ljava/lang/String;

    .line 104
    .line 105
    return-object v0
.end method
