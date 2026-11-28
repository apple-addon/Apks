.class public final Lru/rustore/sdk/pay/internal/v9;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/n5;

.field public final b:Lru/rustore/sdk/pay/internal/sj;

.field public final c:Lru/rustore/sdk/pay/internal/l;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/n5;Lru/rustore/sdk/pay/internal/sj;Lru/rustore/sdk/pay/internal/l;)V
    .locals 1

    .line 1
    const-string v0, "currentTimeMillisRepository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "purchaseStatusRepository"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "activePurchaseRepository"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/v9;->a:Lru/rustore/sdk/pay/internal/n5;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/v9;->b:Lru/rustore/sdk/pay/internal/sj;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/v9;->c:Lru/rustore/sdk/pay/internal/l;

    .line 24
    .line 25
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/v9;Lru/rustore/sdk/reactive/observable/ObservableEmitter;Lru/rustore/sdk/pay/model/PurchaseId;J)V
    .locals 5

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/v9;->a:Lru/rustore/sdk/pay/internal/n5;

    .line 2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    cmp-long v2, v0, p3

    if-gez v2, :cond_4

    .line 4
    iget-object v0, p1, Lru/rustore/sdk/reactive/observable/ObservableEmitter;->В:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 5
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->isDisposed()Z

    move-result v0

    if-nez v0, :cond_4

    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/v9;->b:Lru/rustore/sdk/pay/internal/sj;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    const-string v1, "purchaseId"

    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/sj;->a:Lru/rustore/sdk/pay/internal/oj;

    .line 9
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/oj;->a:Lru/rustore/sdk/pay/internal/ti;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    sget-object v2, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    new-instance v3, Lru/rustore/sdk/pay/internal/ni;

    invoke-direct {v3, p2}, Lru/rustore/sdk/pay/internal/ni;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;)V

    invoke-virtual {v2, v3}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v2

    .line 11
    sget-object v3, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    invoke-virtual {v3}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    move-result-object v3

    invoke-static {v2, v3}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v2

    .line 12
    new-instance v3, Lru/rustore/sdk/pay/internal/qi;

    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ti;->a:Lru/rustore/sdk/pay/internal/h1;

    invoke-direct {v3, v1}, Lru/rustore/sdk/pay/internal/qi;-><init>(Ljava/lang/Object;)V

    invoke-static {v2, v3}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v1

    .line 13
    new-instance v2, Lru/rustore/sdk/pay/internal/nj;

    const/4 v3, 0x1

    .line 14
    invoke-direct {v2, v3}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 15
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v1

    .line 16
    new-instance v2, Lru/rustore/sdk/pay/internal/rj;

    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/rj;-><init>(Lru/rustore/sdk/pay/internal/sj;)V

    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object v0

    .line 17
    invoke-static {v0}, Lru/rustore/sdk/reactive/single/SingleBlockingGetKt;->blockingGet(Lru/rustore/sdk/reactive/single/Single;)Ljava/lang/Object;

    move-result-object v0

    .line 18
    invoke-static {v0}, Lkotlin/LazyKt;->throwOnFailure(Ljava/lang/Object;)V

    check-cast v0, Lru/rustore/sdk/pay/model/PurchaseStatus;

    .line 19
    iget-object v1, p1, Lru/rustore/sdk/reactive/observable/ObservableEmitter;->В:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    invoke-virtual {v1}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->isDisposed()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_2

    .line 20
    :cond_1
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/observable/ObservableEmitter;->onNext(Ljava/lang/Object;)V

    .line 21
    invoke-virtual {p0, v0}, Lru/rustore/sdk/pay/internal/v9;->a(Lru/rustore/sdk/pay/model/PurchaseStatus;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 22
    invoke-virtual {p1}, Lru/rustore/sdk/reactive/observable/ObservableEmitter;->onComplete()V

    goto :goto_2

    .line 23
    :cond_2
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/v9;->a:Lru/rustore/sdk/pay/internal/n5;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    sub-long v0, p3, v0

    const-wide/16 v2, 0x5dc

    cmp-long v4, v0, v2

    if-lez v4, :cond_3

    move-wide v0, v2

    :cond_3
    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-lez v4, :cond_0

    .line 25
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    .line 26
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    .line 27
    invoke-static {v0}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    .line 28
    :goto_1
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 29
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    goto/16 :goto_0

    :cond_4
    :goto_2
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/model/PurchaseStatus;)Z
    .locals 3

    .line 30
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/v9;->c:Lru/rustore/sdk/pay/internal/l;

    .line 31
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 32
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 33
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$b;

    if-eqz v1, :cond_0

    check-cast v0, Lru/rustore/sdk/pay/internal/j$b;

    .line 34
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/j$b;->b:Lru/rustore/sdk/pay/internal/p;

    goto :goto_1

    .line 35
    :cond_0
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$c;

    if-eqz v1, :cond_1

    goto :goto_0

    .line 36
    :cond_1
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/j$a;

    if-eqz v1, :cond_2

    goto :goto_0

    :cond_2
    if-nez v0, :cond_8

    :goto_0
    const/4 v0, 0x0

    .line 37
    :goto_1
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/p$a$b;

    const/4 v2, 0x1

    if-eqz v1, :cond_3

    sget-object v1, Lru/rustore/sdk/pay/model/ProductPurchaseStatus;->PAID:Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    if-ne p1, v1, :cond_3

    return v2

    .line 38
    :cond_3
    instance-of v0, v0, Lru/rustore/sdk/pay/internal/o;

    if-eqz v0, :cond_4

    sget-object v0, Lru/rustore/sdk/pay/model/ProductPurchaseStatus;->PAID:Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    if-ne p1, v0, :cond_4

    return v2

    .line 39
    :cond_4
    sget-object v0, Lru/rustore/sdk/pay/model/ApplicationPurchaseStatus;->CONFIRMED:Lru/rustore/sdk/pay/model/ApplicationPurchaseStatus;

    if-eq p1, v0, :cond_7

    .line 40
    sget-object v0, Lru/rustore/sdk/pay/model/ProductPurchaseStatus;->CONFIRMED:Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    if-eq p1, v0, :cond_7

    .line 41
    sget-object v0, Lru/rustore/sdk/pay/model/ProductPurchaseStatus;->PAID:Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    if-eq p1, v0, :cond_7

    .line 42
    sget-object v0, Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;->ACTIVE:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    if-ne p1, v0, :cond_5

    goto :goto_2

    .line 43
    :cond_5
    sget-object v0, Lru/rustore/sdk/pay/model/ProductPurchaseStatus;->REJECTED:Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    if-eq p1, v0, :cond_7

    .line 44
    sget-object v0, Lru/rustore/sdk/pay/model/ApplicationPurchaseStatus;->REJECTED:Lru/rustore/sdk/pay/model/ApplicationPurchaseStatus;

    if-eq p1, v0, :cond_7

    .line 45
    sget-object v0, Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;->REJECTED:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    if-ne p1, v0, :cond_6

    goto :goto_2

    :cond_6
    const/4 p1, 0x0

    return p1

    :cond_7
    :goto_2
    return v2

    .line 46
    :cond_8
    new-instance p1, Lׅ/zm;

    .line 47
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 48
    throw p1
.end method
