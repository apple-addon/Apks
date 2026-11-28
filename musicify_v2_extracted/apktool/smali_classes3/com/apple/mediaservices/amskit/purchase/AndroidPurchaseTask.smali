.class public final Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;,
        Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;,
        Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J$\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\nH\u0087@\u00a2\u0006\u0002\u0010\u000bJ.\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\n2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0082@\u00a2\u0006\u0002\u0010\u000fJ.\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\n2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0082@\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;",
        "",
        "<init>",
        "()V",
        "perform",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "options",
        "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "applePurchase",
        "account",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "playStorePurchase",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;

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

.method public static synthetic a(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;->playStorePurchase$lambda$5$lambda$4(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$applePurchase(Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;->applePurchase(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$playStorePurchase(Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;->playStorePurchase(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final applePurchase(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$applePurchase$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$applePurchase$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$applePurchase$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$applePurchase$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$applePurchase$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$applePurchase$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$applePurchase$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$applePurchase$1;->label:I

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
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0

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
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->getBuyParams()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-nez p0, :cond_3

    .line 56
    .line 57
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 58
    .line 59
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 60
    .line 61
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->ValueMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 62
    .line 63
    const/16 v6, 0x1c

    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    const-string v2, "An Apple purchase requires buyParams, but none were provided"

    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    const/4 v4, 0x0

    .line 70
    const/4 v5, 0x0

    .line 71
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :cond_3
    :try_start_1
    sget-object v1, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->Companion:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options$Companion;

    .line 80
    .line 81
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->getBagService()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    new-instance v3, Lcom/apple/mediaservices/amskit/purchase/FinancePurchaseHandler;

    .line 86
    .line 87
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->getHandler()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-direct {v3, p2}, Lcom/apple/mediaservices/amskit/purchase/FinancePurchaseHandler;-><init>(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;)V

    .line 92
    .line 93
    .line 94
    sget-object p2, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->Companion:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;

    .line 95
    .line 96
    invoke-virtual {p2, p1, p0, v1, v3}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;->invoke(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;)Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-virtual {p0, p3}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->setAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    sget-object p2, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;

    .line 108
    .line 109
    iput v2, v0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$applePurchase$1;->label:I

    .line 110
    .line 111
    invoke-virtual {p2, p1, p0, v0}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-ne p0, p4, :cond_4

    .line 116
    .line 117
    return-object p4

    .line 118
    :cond_4
    :goto_1
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 119
    .line 120
    new-instance p1, LBc/a;

    .line 121
    .line 122
    const/4 p2, 0x6

    .line 123
    invoke-direct {p1, p2}, LBc/a;-><init>(I)V

    .line 124
    .line 125
    .line 126
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 127
    .line 128
    .line 129
    move-result-object p0
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_0

    .line 130
    return-object p0

    .line 131
    :catch_0
    move-exception v0

    .line 132
    move-object p0, v0

    .line 133
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 134
    .line 135
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    return-object p0
.end method

.method private static final applePurchase$lambda$2(Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;)Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;-><init>(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;)Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;->applePurchase$lambda$2(Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;)Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final playStorePurchase(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    instance-of v1, v0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;

    .line 9
    .line 10
    iget v2, v1, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->label:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->label:I

    .line 20
    .line 21
    :goto_0
    move-object v11, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v1, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;

    .line 24
    .line 25
    move-object/from16 v2, p0

    .line 26
    .line 27
    invoke-direct {v1, v2, v0}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v0, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v2, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->label:I

    .line 36
    .line 37
    const/4 v9, 0x2

    .line 38
    const/4 v3, 0x1

    .line 39
    const/4 v14, 0x0

    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    if-eq v2, v3, :cond_2

    .line 43
    .line 44
    if-ne v2, v9, :cond_1

    .line 45
    .line 46
    iget-object v1, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$0:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v1, Ljava/lang/AutoCloseable;

    .line 49
    .line 50
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :catchall_0
    move-exception v0

    .line 56
    goto/16 :goto_5

    .line 57
    .line 58
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_2
    iget-object v2, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$4:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v2, Landroid/app/Activity;

    .line 69
    .line 70
    iget-object v3, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$3:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v3, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

    .line 73
    .line 74
    iget-object v4, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$2:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v4, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 77
    .line 78
    iget-object v5, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$1:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v5, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;

    .line 81
    .line 82
    iget-object v6, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$0:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v6, Lcom/apple/mediaservices/amskit/AMSKit;

    .line 85
    .line 86
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object v12, v3

    .line 90
    move-object v3, v2

    .line 91
    move-object v2, v12

    .line 92
    move-object v13, v5

    .line 93
    move-object v12, v6

    .line 94
    move-object v5, v4

    .line 95
    goto/16 :goto_2

    .line 96
    .line 97
    :cond_3
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual/range {p2 .. p2}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->getExternalStoreDetail()Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-nez v0, :cond_4

    .line 105
    .line 106
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 107
    .line 108
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 109
    .line 110
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->ValueMissing:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 111
    .line 112
    const/16 v7, 0x1c

    .line 113
    .line 114
    const/4 v8, 0x0

    .line 115
    const-string v3, "A Play Store purchase requires an externalStoreDetail, but none was provided"

    .line 116
    .line 117
    const/4 v4, 0x0

    .line 118
    const/4 v5, 0x0

    .line 119
    const/4 v6, 0x0

    .line 120
    invoke-direct/range {v1 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    return-object v0

    .line 128
    :cond_4
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->getPartner()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    const-string v4, "EXTERNAL_STORE_PARTNER_GOOGLE_PLAY"

    .line 133
    .line 134
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-nez v2, :cond_5

    .line 139
    .line 140
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 141
    .line 142
    new-instance v2, Lcom/apple/mediaservices/amskit/AMSException;

    .line 143
    .line 144
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->NotSupported:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 145
    .line 146
    new-instance v4, Ljava/lang/StringBuilder;

    .line 147
    .line 148
    const-string v5, "Play Store billing can\'t buy an offer sold by partner "

    .line 149
    .line 150
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->getPartner()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    const/16 v8, 0x1c

    .line 165
    .line 166
    const/4 v9, 0x0

    .line 167
    const/4 v5, 0x0

    .line 168
    const/4 v6, 0x0

    .line 169
    const/4 v7, 0x0

    .line 170
    invoke-direct/range {v2 .. v9}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1, v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    return-object v0

    .line 178
    :cond_5
    invoke-virtual/range {p2 .. p2}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->getActivity()Landroid/app/Activity;

    .line 179
    .line 180
    .line 181
    move-result-object v10

    .line 182
    if-nez v10, :cond_6

    .line 183
    .line 184
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 185
    .line 186
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 187
    .line 188
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->InvalidArgument:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 189
    .line 190
    const/16 v7, 0x1c

    .line 191
    .line 192
    const/4 v8, 0x0

    .line 193
    const-string v3, "A Play Store purchase requires an Activity, but none was provided"

    .line 194
    .line 195
    const/4 v4, 0x0

    .line 196
    const/4 v5, 0x0

    .line 197
    const/4 v6, 0x0

    .line 198
    invoke-direct/range {v1 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    return-object v0

    .line 206
    :cond_6
    invoke-virtual/range {p2 .. p2}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->getBagService()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    move-object/from16 v12, p1

    .line 211
    .line 212
    iput-object v12, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$0:Ljava/lang/Object;

    .line 213
    .line 214
    move-object/from16 v13, p2

    .line 215
    .line 216
    iput-object v13, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$1:Ljava/lang/Object;

    .line 217
    .line 218
    move-object/from16 v15, p3

    .line 219
    .line 220
    iput-object v15, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$2:Ljava/lang/Object;

    .line 221
    .line 222
    iput-object v0, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$3:Ljava/lang/Object;

    .line 223
    .line 224
    iput-object v10, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$4:Ljava/lang/Object;

    .line 225
    .line 226
    iput v3, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->label:I

    .line 227
    .line 228
    const/4 v7, 0x7

    .line 229
    const/4 v8, 0x0

    .line 230
    const/4 v3, 0x0

    .line 231
    const/4 v4, 0x0

    .line 232
    const/4 v5, 0x0

    .line 233
    move-object v6, v11

    .line 234
    invoke-static/range {v2 .. v8}, Lcom/apple/mediaservices/amskit/bag/BagService;->createBag$default(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    if-ne v2, v1, :cond_7

    .line 239
    .line 240
    goto :goto_3

    .line 241
    :cond_7
    move-object v3, v2

    .line 242
    move-object v2, v0

    .line 243
    move-object v0, v3

    .line 244
    move-object v3, v10

    .line 245
    move-object v5, v15

    .line 246
    :goto_2
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 247
    .line 248
    instance-of v4, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 249
    .line 250
    if-eqz v4, :cond_9

    .line 251
    .line 252
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 253
    .line 254
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    move-object v4, v0

    .line 259
    check-cast v4, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 260
    .line 261
    move-object v0, v2

    .line 262
    new-instance v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 263
    .line 264
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 265
    .line 266
    .line 267
    move-result-object v6

    .line 268
    const-string v7, "getApplicationContext(...)"

    .line 269
    .line 270
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    invoke-direct {v2, v12, v6}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Landroid/content/Context;)V

    .line 274
    .line 275
    .line 276
    :try_start_1
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->getSkuId-XDnIXWU()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v6

    .line 280
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;->getOfferId-T_o1NVU()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v7

    .line 284
    invoke-virtual {v13}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->getHandler()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    iput-object v2, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$0:Ljava/lang/Object;

    .line 289
    .line 290
    iput-object v14, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$1:Ljava/lang/Object;

    .line 291
    .line 292
    iput-object v14, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$2:Ljava/lang/Object;

    .line 293
    .line 294
    iput-object v14, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$3:Ljava/lang/Object;

    .line 295
    .line 296
    iput-object v14, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->L$4:Ljava/lang/Object;

    .line 297
    .line 298
    iput v9, v11, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$playStorePurchase$1;->label:I

    .line 299
    .line 300
    const/4 v8, 0x0

    .line 301
    const/4 v10, 0x0

    .line 302
    const/16 v12, 0xa0

    .line 303
    .line 304
    const/4 v13, 0x0

    .line 305
    move-object v9, v0

    .line 306
    invoke-static/range {v2 .. v13}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->purchase-DFOHRDs$default(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 310
    if-ne v0, v1, :cond_8

    .line 311
    .line 312
    :goto_3
    return-object v1

    .line 313
    :cond_8
    move-object v1, v2

    .line 314
    :goto_4
    :try_start_2
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 315
    .line 316
    new-instance v2, LSb/O4;

    .line 317
    .line 318
    const/4 v3, 0x4

    .line 319
    invoke-direct {v2, v3}, LSb/O4;-><init>(I)V

    .line 320
    .line 321
    .line 322
    invoke-static {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 323
    .line 324
    .line 325
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 326
    invoke-static {v1, v14}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 327
    .line 328
    .line 329
    return-object v0

    .line 330
    :goto_5
    move-object v2, v1

    .line 331
    :goto_6
    move-object v1, v0

    .line 332
    goto :goto_7

    .line 333
    :catchall_1
    move-exception v0

    .line 334
    goto :goto_6

    .line 335
    :goto_7
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 336
    :catchall_2
    move-exception v0

    .line 337
    invoke-static {v2, v1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 338
    .line 339
    .line 340
    throw v0

    .line 341
    :cond_9
    instance-of v1, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 342
    .line 343
    if-eqz v1, :cond_a

    .line 344
    .line 345
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 346
    .line 347
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 352
    .line 353
    invoke-virtual {v1, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    return-object v0

    .line 358
    :cond_a
    new-instance v0, Lai/n;

    .line 359
    .line 360
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 361
    .line 362
    .line 363
    throw v0
.end method

.method private static final playStorePurchase$lambda$5$lambda$4(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;-><init>(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method


# virtual methods
.method public final perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIsLocal()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getAndroidOptions$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/AndroidOptions;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/AndroidOptions;->getBillingMode()Lcom/apple/mediaservices/amskit/BillingMode;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget-object v2, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    aget v2, v2, v3

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eq v2, v3, :cond_3

    .line 33
    .line 34
    const/4 v3, 0x2

    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    const/4 p0, 0x3

    .line 38
    if-ne v2, p0, :cond_1

    .line 39
    .line 40
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 41
    .line 42
    new-instance v2, Lcom/apple/mediaservices/amskit/AMSException;

    .line 43
    .line 44
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;->PurchaseFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;

    .line 45
    .line 46
    new-instance p1, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    const-string p2, "Purchases are unavailable because AMSKit was created with "

    .line 49
    .line 50
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p2, " billing mode"

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    const/16 v8, 0x1c

    .line 66
    .line 67
    const/4 v9, 0x0

    .line 68
    const/4 v5, 0x0

    .line 69
    const/4 v6, 0x0

    .line 70
    const/4 v7, 0x0

    .line 71
    invoke-direct/range {v2 .. v9}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :cond_1
    new-instance p0, Lai/n;

    .line 80
    .line 81
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 82
    .line 83
    .line 84
    throw p0

    .line 85
    :cond_2
    invoke-direct {p0, p1, p2, v0, p3}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;->playStorePurchase(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :cond_3
    invoke-direct {p0, p1, p2, v0, p3}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;->applePurchase(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Options;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0
.end method
