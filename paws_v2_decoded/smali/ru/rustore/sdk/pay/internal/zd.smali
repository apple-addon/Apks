.class public final Lru/rustore/sdk/pay/internal/zd;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/m9;

.field public final b:Lru/rustore/sdk/pay/internal/a4;

.field public final c:Lru/rustore/sdk/pay/internal/lf;

.field public final d:Lru/rustore/sdk/pay/internal/yd;

.field public final e:Lru/rustore/sdk/pay/internal/ud;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/m9;Lru/rustore/sdk/pay/internal/a4;Lru/rustore/sdk/pay/internal/lf;Lru/rustore/sdk/pay/internal/yd;Lru/rustore/sdk/pay/internal/ud;)V
    .locals 1

    .line 1
    const-string v0, "networkDataSource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "cachedDataSource"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "purchaseBrandingDataSource"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "productPurchaseMapper"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "productPurchaseErrorMapper"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/zd;->a:Lru/rustore/sdk/pay/internal/m9;

    .line 30
    .line 31
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 32
    .line 33
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/zd;->c:Lru/rustore/sdk/pay/internal/lf;

    .line 34
    .line 35
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/zd;->d:Lru/rustore/sdk/pay/internal/yd;

    .line 36
    .line 37
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/zd;->e:Lru/rustore/sdk/pay/internal/ud;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/internal/p$a;Z)Lru/rustore/sdk/reactive/single/Single;
    .locals 4

    .line 1
    const-string v0, "params"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "purchaseType"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/zd;->a:Lru/rustore/sdk/pay/internal/m9;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/m9;->a:Lru/rustore/sdk/pay/internal/xd;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    sget-object v2, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 22
    .line 23
    new-instance v3, Lru/rustore/sdk/pay/internal/wd;

    .line 24
    .line 25
    invoke-direct {v3, v1, p1, p2, p3}, Lru/rustore/sdk/pay/internal/wd;-><init>(Lru/rustore/sdk/pay/internal/xd;Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/internal/p$a;Z)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v3}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    sget-object p2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 33
    .line 34
    invoke-virtual {p2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance p2, Lru/rustore/sdk/pay/internal/vd;

    .line 43
    .line 44
    iget-object p3, v1, Lru/rustore/sdk/pay/internal/xd;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 45
    .line 46
    invoke-direct {p2, p3}, Lru/rustore/sdk/pay/internal/vd;-><init>(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    new-instance p2, Lru/rustore/sdk/pay/internal/l9;

    .line 54
    .line 55
    invoke-direct {p2, v0}, Lru/rustore/sdk/pay/internal/l9;-><init>(Lru/rustore/sdk/pay/internal/m9;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    new-instance p2, Lru/rustore/sdk/pay/internal/zd$a;

    .line 63
    .line 64
    invoke-direct {p2, p0}, Lru/rustore/sdk/pay/internal/zd$a;-><init>(Lru/rustore/sdk/pay/internal/zd;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleDoOnSuccessKt;->doOnSuccess(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance p2, Lru/rustore/sdk/pay/internal/zd$b;

    .line 72
    .line 73
    invoke-direct {p2, p0}, Lru/rustore/sdk/pay/internal/zd$b;-><init>(Lru/rustore/sdk/pay/internal/zd;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    new-instance p2, Lru/rustore/sdk/pay/internal/zd$c;

    .line 81
    .line 82
    invoke-direct {p2, p0}, Lru/rustore/sdk/pay/internal/zd$c;-><init>(Lru/rustore/sdk/pay/internal/zd;)V

    .line 83
    .line 84
    .line 85
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleDoOnSuccessKt;->doOnSuccess(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    new-instance p2, Lru/rustore/sdk/pay/internal/zd$d;

    .line 90
    .line 91
    invoke-direct {p2, p0}, Lru/rustore/sdk/pay/internal/zd$d;-><init>(Lru/rustore/sdk/pay/internal/zd;)V

    .line 92
    .line 93
    .line 94
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleMapErrorKt;->mapError(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    return-object p1
.end method
