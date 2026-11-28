.class public final Lru/rustore/sdk/core/tasks/TaskThreadHelper;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Lkotlin/Lazy;

.field public static final INSTANCE:Lru/rustore/sdk/core/tasks/TaskThreadHelper;

.field public static final В:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/core/tasks/TaskThreadHelper;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/core/tasks/TaskThreadHelper;->INSTANCE:Lru/rustore/sdk/core/tasks/TaskThreadHelper;

    .line 7
    .line 8
    sget-object v0, Lru/rustore/sdk/core/tasks/TaskThreadHelper$executorService$2;->INSTANCE:Lru/rustore/sdk/core/tasks/TaskThreadHelper$executorService$2;

    .line 9
    .line 10
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lru/rustore/sdk/core/tasks/TaskThreadHelper;->В:Lkotlin/Lazy;

    .line 15
    .line 16
    sget-object v0, Lru/rustore/sdk/core/tasks/TaskThreadHelper$mainHandler$2;->INSTANCE:Lru/rustore/sdk/core/tasks/TaskThreadHelper$mainHandler$2;

    .line 17
    .line 18
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lru/rustore/sdk/core/tasks/TaskThreadHelper;->B:Lkotlin/Lazy;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final getExecutorService()Ljava/util/concurrent/ExecutorService;
    .locals 1

    .line 1
    sget-object v0, Lru/rustore/sdk/core/tasks/TaskThreadHelper;->В:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/concurrent/ExecutorService;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getMainHandler()Landroid/os/Handler;
    .locals 1

    .line 1
    sget-object v0, Lru/rustore/sdk/core/tasks/TaskThreadHelper;->B:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/os/Handler;

    .line 8
    .line 9
    return-object v0
.end method
