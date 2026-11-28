.class public final Lru/rustore/sdk/pay/ProductInteractor;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final В:Lru/rustore/sdk/pay/internal/gd;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/gd;)V
    .locals 1

    .line 1
    const-string v0, "controller"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/pay/ProductInteractor;->В:Lru/rustore/sdk/pay/internal/gd;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getProducts(Ljava/util/List;)Lru/rustore/sdk/core/tasks/Task;
    .locals 5

    .line 1
    const-string v0, "productsId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/ProductInteractor;->В:Lru/rustore/sdk/pay/internal/gd;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gd;->a:Lru/rustore/sdk/pay/internal/o7;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/o7;->a:Lru/rustore/sdk/pay/internal/ce;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/ce;->a:Lru/rustore/sdk/pay/internal/id;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/id;->a:Lru/rustore/sdk/pay/internal/od;

    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    sget-object v3, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 32
    .line 33
    new-instance v4, Lru/rustore/sdk/pay/internal/ld;

    .line 34
    .line 35
    invoke-direct {v4, v2, p1}, Lru/rustore/sdk/pay/internal/ld;-><init>(Lru/rustore/sdk/pay/internal/od;Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3, v4}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    sget-object v3, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 43
    .line 44
    invoke-virtual {v3}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-static {p1, v3}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-instance v3, Lru/rustore/sdk/pay/internal/md;

    .line 53
    .line 54
    invoke-direct {v3, v2}, Lru/rustore/sdk/pay/internal/md;-><init>(Lru/rustore/sdk/pay/internal/od;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1, v3}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    new-instance v3, Lru/rustore/sdk/pay/internal/nd;

    .line 62
    .line 63
    invoke-direct {v3, v2}, Lru/rustore/sdk/pay/internal/nd;-><init>(Lru/rustore/sdk/pay/internal/od;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p1, v3}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance v2, Lru/rustore/sdk/pay/internal/hd;

    .line 71
    .line 72
    invoke-direct {v2, v1}, Lru/rustore/sdk/pay/internal/hd;-><init>(Lru/rustore/sdk/pay/internal/id;)V

    .line 73
    .line 74
    .line 75
    invoke-static {p1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    new-instance v1, Lru/rustore/sdk/pay/internal/be;

    .line 80
    .line 81
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/be;-><init>(Lru/rustore/sdk/pay/internal/ce;)V

    .line 82
    .line 83
    .line 84
    invoke-static {p1, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/ql;->a(Lru/rustore/sdk/reactive/single/Single;)Lru/rustore/sdk/core/tasks/Task;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    return-object p1
.end method
