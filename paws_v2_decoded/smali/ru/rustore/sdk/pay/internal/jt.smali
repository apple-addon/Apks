.class public final Lru/rustore/sdk/pay/internal/jt;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/kt;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/m6;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/kt;Lru/rustore/sdk/pay/internal/m6;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/jt;->a:Lru/rustore/sdk/pay/internal/kt;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/jt;->b:Lru/rustore/sdk/pay/internal/m6;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/jt;->a:Lru/rustore/sdk/pay/internal/kt;

    .line 9
    .line 10
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kt;->a:Lru/rustore/sdk/pay/internal/h6;

    .line 11
    .line 12
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/jt;->b:Lru/rustore/sdk/pay/internal/m6;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const-string v1, "params"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/h6;->b:Lru/rustore/sdk/pay/internal/um;

    .line 23
    .line 24
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/m6;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 25
    .line 26
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/m6;->b:Ljava/util/List;

    .line 27
    .line 28
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/m6;->c:Lru/rustore/sdk/pay/internal/s3;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const-string v4, "purchaseId"

    .line 34
    .line 35
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v4, v1, Lru/rustore/sdk/pay/internal/um;->a:Lru/rustore/sdk/pay/internal/l6;

    .line 39
    .line 40
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    sget-object v5, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 44
    .line 45
    new-instance v6, Lru/rustore/sdk/pay/internal/j6;

    .line 46
    .line 47
    invoke-direct {v6, v2, v4, v3, v0}, Lru/rustore/sdk/pay/internal/j6;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/l6;Ljava/util/List;Lru/rustore/sdk/pay/internal/s3;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5, v6}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sget-object v2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 55
    .line 56
    invoke-virtual {v2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {v0, v2}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    new-instance v2, Lru/rustore/sdk/pay/internal/k6;

    .line 65
    .line 66
    iget-object v3, v4, Lru/rustore/sdk/pay/internal/l6;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 67
    .line 68
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/internal/k6;-><init>(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v0, v2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    new-instance v2, Lru/rustore/sdk/pay/internal/tm;

    .line 76
    .line 77
    invoke-direct {v2, v1}, Lru/rustore/sdk/pay/internal/tm;-><init>(Lru/rustore/sdk/pay/internal/um;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v0, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    new-instance v1, Lru/rustore/sdk/pay/internal/f6;

    .line 85
    .line 86
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/f6;-><init>(Lru/rustore/sdk/pay/internal/h6;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    new-instance v1, Lru/rustore/sdk/pay/internal/g6;

    .line 94
    .line 95
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/g6;-><init>(Lru/rustore/sdk/pay/internal/h6;)V

    .line 96
    .line 97
    .line 98
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleDoOnSuccessKt;->doOnSuccess(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    return-object p1
.end method
