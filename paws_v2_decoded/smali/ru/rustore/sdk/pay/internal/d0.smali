.class public final Lru/rustore/sdk/pay/internal/d0;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/g0;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/g0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/d0;->a:Lru/rustore/sdk/pay/internal/g0;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/d0;->a:Lru/rustore/sdk/pay/internal/g0;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/g0;->a:Lru/rustore/sdk/pay/internal/qm;

    .line 6
    .line 7
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/qm;->a:Lru/rustore/sdk/pay/internal/z;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v2, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 13
    .line 14
    new-instance v3, Lru/rustore/sdk/pay/internal/x;

    .line 15
    .line 16
    invoke-direct {v3, v1, p1}, Lru/rustore/sdk/pay/internal/x;-><init>(Lru/rustore/sdk/pay/internal/z;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v3}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object v2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 24
    .line 25
    invoke-virtual {v2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {p1, v2}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    new-instance v2, Lru/rustore/sdk/pay/internal/y;

    .line 34
    .line 35
    invoke-direct {v2, v1}, Lru/rustore/sdk/pay/internal/y;-><init>(Lru/rustore/sdk/pay/internal/z;)V

    .line 36
    .line 37
    .line 38
    invoke-static {p1, v2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v1, Lru/rustore/sdk/pay/internal/pm;

    .line 43
    .line 44
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/pm;-><init>(Lru/rustore/sdk/pay/internal/qm;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p1, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1
.end method
