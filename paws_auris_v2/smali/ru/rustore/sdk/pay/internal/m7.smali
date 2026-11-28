.class public final Lru/rustore/sdk/pay/internal/m7;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/cb;

.field public final b:Lru/rustore/sdk/pay/internal/h6;

.field public final c:Lru/rustore/sdk/pay/internal/ec;

.field public final d:Lru/rustore/sdk/pay/internal/t8;

.field public final e:Lru/rustore/sdk/pay/internal/k0;

.field public final f:Lru/rustore/sdk/pay/internal/po;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/cb;Lru/rustore/sdk/pay/internal/h6;Lru/rustore/sdk/pay/internal/ec;Lru/rustore/sdk/pay/internal/t8;Lru/rustore/sdk/pay/internal/k0;Lru/rustore/sdk/pay/internal/po;)V
    .locals 1

    .line 1
    const-string v0, "paymentExtrasRepository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "discountRepository"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "paymentMethodsRepository"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "lastUsedPaymentMethodRepository"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "appInstallationStatusRepository"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "sdkThemeRepository"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/m7;->a:Lru/rustore/sdk/pay/internal/cb;

    .line 35
    .line 36
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/m7;->b:Lru/rustore/sdk/pay/internal/h6;

    .line 37
    .line 38
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/m7;->c:Lru/rustore/sdk/pay/internal/ec;

    .line 39
    .line 40
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/m7;->d:Lru/rustore/sdk/pay/internal/t8;

    .line 41
    .line 42
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/m7;->e:Lru/rustore/sdk/pay/internal/k0;

    .line 43
    .line 44
    iput-object p6, p0, Lru/rustore/sdk/pay/internal/m7;->f:Lru/rustore/sdk/pay/internal/po;

    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/model/PurchaseId;)Lru/rustore/sdk/reactive/single/Single;
    .locals 7

    .line 1
    const-string v0, "purchaseId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/m7;->f:Lru/rustore/sdk/pay/internal/po;

    .line 7
    .line 8
    invoke-virtual {v0}, Lru/rustore/sdk/pay/internal/po;->a()Lru/rustore/sdk/pay/model/SdkTheme;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/m7;->a:Lru/rustore/sdk/pay/internal/cb;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/cb;->a:Lru/rustore/sdk/pay/internal/ua;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v3, v2, Lru/rustore/sdk/pay/internal/ua;->a:Lru/rustore/sdk/pay/internal/wa;

    .line 23
    .line 24
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iget-object v4, v3, Lru/rustore/sdk/pay/internal/wa;->d:Lru/rustore/sdk/pay/internal/w8;

    .line 28
    .line 29
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    sget-object v5, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 33
    .line 34
    new-instance v6, Lru/rustore/sdk/pay/internal/x8;

    .line 35
    .line 36
    invoke-direct {v6, v4}, Lru/rustore/sdk/pay/internal/x8;-><init>(Lru/rustore/sdk/pay/internal/w8;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v5, v6}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    sget-object v6, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 44
    .line 45
    invoke-virtual {v6}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    invoke-static {v5, v6}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    new-instance v6, Lru/rustore/sdk/pay/internal/z8;

    .line 54
    .line 55
    invoke-direct {v6, v4}, Lru/rustore/sdk/pay/internal/z8;-><init>(Lru/rustore/sdk/pay/internal/w8;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v5, v6}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    sget-object v5, Lru/rustore/sdk/pay/internal/a9;->a:Lru/rustore/sdk/pay/internal/a9;

    .line 63
    .line 64
    invoke-static {v4, v5}, Lru/rustore/sdk/reactive/single/SingleOnErrorReturnKt;->onErrorReturn(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    new-instance v5, Lru/rustore/sdk/pay/internal/ya;

    .line 69
    .line 70
    invoke-direct {v5, v3, p1, v0}, Lru/rustore/sdk/pay/internal/ya;-><init>(Lru/rustore/sdk/pay/internal/wa;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/SdkTheme;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v4, v5}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    new-instance v0, Lru/rustore/sdk/pay/internal/za;

    .line 78
    .line 79
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/wa;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 80
    .line 81
    invoke-direct {v0, v3}, Lru/rustore/sdk/pay/internal/za;-><init>(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance v0, Lru/rustore/sdk/pay/internal/ta;

    .line 89
    .line 90
    invoke-direct {v0, v2}, Lru/rustore/sdk/pay/internal/ta;-><init>(Lru/rustore/sdk/pay/internal/ua;)V

    .line 91
    .line 92
    .line 93
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    new-instance v0, Lru/rustore/sdk/pay/internal/bb;

    .line 98
    .line 99
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/cb;->c:Lru/rustore/sdk/pay/internal/ab;

    .line 100
    .line 101
    invoke-direct {v0, v1}, Lru/rustore/sdk/pay/internal/bb;-><init>(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    new-instance v0, Lru/rustore/sdk/pay/internal/m7$a;

    .line 109
    .line 110
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/m7$a;-><init>(Lru/rustore/sdk/pay/internal/m7;)V

    .line 111
    .line 112
    .line 113
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    return-object p1
.end method
