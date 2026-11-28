.class public final Lru/rustore/sdk/pay/internal/lk;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/mk;

.field public final synthetic b:Lru/rustore/sdk/pay/model/PurchaseId;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/mk;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/lk;->a:Lru/rustore/sdk/pay/internal/mk;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/lk;->b:Lru/rustore/sdk/pay/model/PurchaseId;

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
    .locals 5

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
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/lk;->a:Lru/rustore/sdk/pay/internal/mk;

    .line 9
    .line 10
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/lk;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 11
    .line 12
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/mk;->k:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 13
    .line 14
    sget-object v2, Lru/rustore/sdk/pay/internal/e9$b;->a:Lru/rustore/sdk/pay/internal/e9$b;

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/mk;->f:Lru/rustore/sdk/pay/internal/om;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    const-string v2, "purchaseId"

    .line 25
    .line 26
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/om;->a:Lru/rustore/sdk/pay/internal/dj;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/dj;->a:Lru/rustore/sdk/pay/internal/hi;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/hi;->a:Lru/rustore/sdk/pay/internal/ti;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    sget-object v2, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 45
    .line 46
    new-instance v3, Lru/rustore/sdk/pay/internal/pi;

    .line 47
    .line 48
    invoke-direct {v3, v0}, Lru/rustore/sdk/pay/internal/pi;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v3}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    sget-object v3, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 56
    .line 57
    invoke-virtual {v3}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-static {v2, v4}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    new-instance v4, Lru/rustore/sdk/pay/internal/si;

    .line 66
    .line 67
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ti;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 68
    .line 69
    invoke-direct {v4, v1}, Lru/rustore/sdk/pay/internal/si;-><init>(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-static {v2, v4}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    sget-object v2, Lru/rustore/sdk/pay/internal/gi;->a:Lru/rustore/sdk/pay/internal/gi;

    .line 77
    .line 78
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v3}, Lru/rustore/sdk/reactive/core/Dispatchers;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleObserveOnKt;->observeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    new-instance v2, Lru/rustore/sdk/pay/internal/ik;

    .line 91
    .line 92
    invoke-direct {v2, p1, v0}, Lru/rustore/sdk/pay/internal/ik;-><init>(Lru/rustore/sdk/pay/internal/mk;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 93
    .line 94
    .line 95
    new-instance v0, Lru/rustore/sdk/pay/internal/jk;

    .line 96
    .line 97
    invoke-direct {v0, p1}, Lru/rustore/sdk/pay/internal/jk;-><init>(Lru/rustore/sdk/pay/internal/mk;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v1, v2, v0}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/mk;->m:Ljava/util/ArrayList;

    .line 105
    .line 106
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 110
    .line 111
    return-object p1
.end method
