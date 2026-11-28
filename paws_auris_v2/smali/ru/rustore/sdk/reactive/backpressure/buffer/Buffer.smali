.class public final Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Lkotlin/collections/ArrayDeque;

.field public final В:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 1

    const-string v0, "monitor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->В:Ljava/lang/Object;

    .line 3
    new-instance p1, Lkotlin/collections/ArrayDeque;

    invoke-direct {p1}, Lkotlin/collections/ArrayDeque;-><init>()V

    iput-object p1, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->B:Lkotlin/collections/ArrayDeque;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 4
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    :cond_0
    invoke-direct {p0, p1}, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final clear()V
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->B:Lkotlin/collections/ArrayDeque;

    .line 5
    .line 6
    invoke-virtual {v1}, Lkotlin/collections/ArrayDeque;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v1

    .line 12
    monitor-exit v0

    .line 13
    throw v1
.end method

.method public final isEmpty()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->B:Lkotlin/collections/ArrayDeque;

    .line 5
    .line 6
    invoke-virtual {v1}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit v0

    .line 11
    return v1

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0

    .line 14
    throw v1
.end method

.method public final offer(Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType;)V
    .locals 2

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->В:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->B:Lkotlin/collections/ArrayDeque;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    monitor-exit v0

    .line 18
    throw p1
.end method

.method public final popFirstOrNull()Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType;
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->B:Lkotlin/collections/ArrayDeque;

    .line 5
    .line 6
    invoke-virtual {v1}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    move-object v1, v3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v1}, Lkotlin/collections/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :goto_0
    check-cast v1, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType;

    .line 20
    .line 21
    instance-of v2, v1, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Error;

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    instance-of v2, v1, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    move-object v3, v1

    .line 31
    check-cast v3, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    goto :goto_3

    .line 36
    :cond_2
    sget-object v2, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Complete;->INSTANCE:Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Complete;

    .line 37
    .line 38
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    :goto_1
    move-object v3, v1

    .line 45
    goto :goto_2

    .line 46
    :cond_3
    if-nez v1, :cond_4

    .line 47
    .line 48
    :goto_2
    monitor-exit v0

    .line 49
    return-object v3

    .line 50
    :cond_4
    :try_start_1
    new-instance v1, Lׅ/zm;

    .line 51
    .line 52
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 53
    .line 54
    .line 55
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    :goto_3
    monitor-exit v0

    .line 57
    throw v1
.end method

.method public final popLastOrNull()Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType;
    .locals 4

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->B:Lkotlin/collections/ArrayDeque;

    .line 5
    .line 6
    invoke-virtual {v1}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    move-object v1, v3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v1}, Lkotlin/collections/ArrayDeque;->removeLast()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :goto_0
    check-cast v1, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType;

    .line 20
    .line 21
    instance-of v2, v1, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Error;

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    instance-of v2, v1, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    move-object v3, v1

    .line 31
    check-cast v3, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    goto :goto_3

    .line 36
    :cond_2
    sget-object v2, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Complete;->INSTANCE:Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Complete;

    .line 37
    .line 38
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    :goto_1
    move-object v3, v1

    .line 45
    goto :goto_2

    .line 46
    :cond_3
    if-nez v1, :cond_4

    .line 47
    .line 48
    :goto_2
    monitor-exit v0

    .line 49
    return-object v3

    .line 50
    :cond_4
    :try_start_1
    new-instance v1, Lׅ/zm;

    .line 51
    .line 52
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 53
    .line 54
    .line 55
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    :goto_3
    monitor-exit v0

    .line 57
    throw v1
.end method

.method public final size()I
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->B:Lkotlin/collections/ArrayDeque;

    .line 5
    .line 6
    invoke-virtual {v1}, Lkotlin/collections/ArrayDeque;->getSize()I

    .line 7
    .line 8
    .line 9
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit v0

    .line 11
    return v1

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0

    .line 14
    throw v1
.end method

.method public final toList()Ljava/util/List;
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->B:Lkotlin/collections/ArrayDeque;

    .line 5
    .line 6
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Iterable;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit v0

    .line 11
    return-object v1

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0

    .line 14
    throw v1
.end method
