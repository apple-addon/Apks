.class public final Lru/rustore/sdk/reactive/core/DispatchersPlugin;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static B:Lru/rustore/sdk/reactive/core/Dispatcher;

.field public static final INSTANCE:Lru/rustore/sdk/reactive/core/DispatchersPlugin;

.field public static В:Lru/rustore/sdk/reactive/core/Dispatcher;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/reactive/core/DispatchersPlugin;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/reactive/core/DispatchersPlugin;->INSTANCE:Lru/rustore/sdk/reactive/core/DispatchersPlugin;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getIo()Lru/rustore/sdk/reactive/core/Dispatcher;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lru/rustore/sdk/reactive/core/DispatchersPlugin;->B:Lru/rustore/sdk/reactive/core/Dispatcher;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0

    .line 8
    throw v0
.end method

.method public final getMain()Lru/rustore/sdk/reactive/core/Dispatcher;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lru/rustore/sdk/reactive/core/DispatchersPlugin;->В:Lru/rustore/sdk/reactive/core/Dispatcher;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0

    .line 8
    throw v0
.end method

.method public final setIo(Lru/rustore/sdk/reactive/core/Dispatcher;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sput-object p1, Lru/rustore/sdk/reactive/core/DispatchersPlugin;->B:Lru/rustore/sdk/reactive/core/Dispatcher;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0

    .line 8
    throw p1
.end method

.method public final setMain(Lru/rustore/sdk/reactive/core/Dispatcher;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sput-object p1, Lru/rustore/sdk/reactive/core/DispatchersPlugin;->В:Lru/rustore/sdk/reactive/core/Dispatcher;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0

    .line 8
    throw p1
.end method
