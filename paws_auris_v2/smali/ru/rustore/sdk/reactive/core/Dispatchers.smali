.class public final Lru/rustore/sdk/reactive/core/Dispatchers;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Lkotlin/Lazy;

.field public static final B:Lkotlin/Lazy;

.field public static final INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

.field public static final А:Lkotlin/Lazy;

.field public static final В:Lkotlin/Lazy;

.field public static final х:Lru/rustore/sdk/reactive/core/TrampolineDispatcher;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 7
    .line 8
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers$scheduler$2;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers$scheduler$2;

    .line 9
    .line 10
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->В:Lkotlin/Lazy;

    .line 15
    .line 16
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers$threadPool$2;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers$threadPool$2;

    .line 17
    .line 18
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->B:Lkotlin/Lazy;

    .line 23
    .line 24
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers$mainDispatcher$2;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers$mainDispatcher$2;

    .line 25
    .line 26
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->А:Lkotlin/Lazy;

    .line 31
    .line 32
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers$ioDispatcher$2;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers$ioDispatcher$2;

    .line 33
    .line 34
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->A:Lkotlin/Lazy;

    .line 39
    .line 40
    sget-object v0, Lru/rustore/sdk/reactive/core/TrampolineDispatcher;->INSTANCE:Lru/rustore/sdk/reactive/core/TrampolineDispatcher;

    .line 41
    .line 42
    sput-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->х:Lru/rustore/sdk/reactive/core/TrampolineDispatcher;

    .line 43
    .line 44
    return-void
.end method

.method public static final access$getScheduler(Lru/rustore/sdk/reactive/core/Dispatchers;)Ljava/util/concurrent/ScheduledThreadPoolExecutor;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lru/rustore/sdk/reactive/core/Dispatchers;->В:Lkotlin/Lazy;

    .line 5
    .line 6
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/util/concurrent/ScheduledThreadPoolExecutor;

    .line 11
    .line 12
    return-object p0
.end method

.method public static final access$getThreadPool(Lru/rustore/sdk/reactive/core/Dispatchers;)Ljava/util/concurrent/ThreadPoolExecutor;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lru/rustore/sdk/reactive/core/Dispatchers;->B:Lkotlin/Lazy;

    .line 5
    .line 6
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 11
    .line 12
    return-object p0
.end method


# virtual methods
.method public final getIo()Lru/rustore/sdk/reactive/core/Dispatcher;
    .locals 1

    .line 1
    sget-object v0, Lru/rustore/sdk/reactive/core/DispatchersPlugin;->INSTANCE:Lru/rustore/sdk/reactive/core/DispatchersPlugin;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/core/DispatchersPlugin;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->A:Lkotlin/Lazy;

    .line 10
    .line 11
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 16
    .line 17
    :cond_0
    return-object v0
.end method

.method public final getMain()Lru/rustore/sdk/reactive/core/Dispatcher;
    .locals 1

    .line 1
    sget-object v0, Lru/rustore/sdk/reactive/core/DispatchersPlugin;->INSTANCE:Lru/rustore/sdk/reactive/core/DispatchersPlugin;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/core/DispatchersPlugin;->getMain()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->А:Lkotlin/Lazy;

    .line 10
    .line 11
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 16
    .line 17
    :cond_0
    return-object v0
.end method

.method public final getTrampoline()Lru/rustore/sdk/reactive/core/Dispatcher;
    .locals 1

    .line 1
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->х:Lru/rustore/sdk/reactive/core/TrampolineDispatcher;

    .line 2
    .line 3
    return-object v0
.end method
