.class public abstract Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/reactive/core/Disposable;


# instance fields
.field public final A:Ljava/lang/Object;

.field public final B:I

.field public X:Z

.field public final А:Lru/rustore/sdk/reactive/core/Dispatcher;

.field public final В:Lru/rustore/sdk/reactive/observable/ObservableObserver;

.field public Х:Z

.field public final х:Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/observable/ObservableObserver;ILru/rustore/sdk/reactive/core/Dispatcher;)V
    .locals 1

    .line 1
    const-string v0, "downStream"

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
    iput-object p1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->В:Lru/rustore/sdk/reactive/observable/ObservableObserver;

    .line 10
    .line 11
    iput p2, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->B:I

    .line 12
    .line 13
    iput-object p3, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->А:Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 14
    .line 15
    new-instance p1, Ljava/lang/Object;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->A:Ljava/lang/Object;

    .line 21
    .line 22
    new-instance p2, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;

    .line 23
    .line 24
    invoke-direct {p2, p1}, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;-><init>(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iput-object p2, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->х:Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;

    .line 28
    .line 29
    return-void
.end method

.method public static final synthetic access$loop(Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->В()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final complete()V
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->A:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->Х:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    const/4 v1, 0x1

    .line 11
    :try_start_1
    iput-boolean v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->Х:Z

    .line 12
    .line 13
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->х:Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;

    .line 14
    .line 15
    sget-object v2, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Complete;->INSTANCE:Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Complete;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->offer(Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    monitor-exit v0

    .line 24
    throw v1
.end method

.method public final dispose()V
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->A:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->Х:Z

    .line 6
    .line 7
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->х:Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;

    .line 8
    .line 9
    invoke-virtual {v1}, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    monitor-exit v0

    .line 16
    throw v1
.end method

.method public final drain()V
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->A:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->X:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    const/4 v1, 0x1

    .line 11
    :try_start_1
    iput-boolean v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->X:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->А:Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    new-instance v1, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor$drain$2;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor$drain$2;-><init>(Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Lru/rustore/sdk/reactive/core/Dispatcher;->execute(Lkotlin/jvm/functions/Function0;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    invoke-virtual {p0}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->В()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception v1

    .line 32
    monitor-exit v0

    .line 33
    throw v1
.end method

.method public final emit(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->A:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->Х:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->х:Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;

    .line 11
    .line 12
    invoke-virtual {v1}, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget v2, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->B:I

    .line 17
    .line 18
    if-lt v1, v2, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->х:Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;

    .line 21
    .line 22
    new-instance v2, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;

    .line 23
    .line 24
    invoke-direct {v2, p1}, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;-><init>(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v1, v2}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->onOverflow(Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->х:Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;

    .line 34
    .line 35
    new-instance v2, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;

    .line 36
    .line 37
    invoke-direct {v2, p1}, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->offer(Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    :goto_0
    monitor-exit v0

    .line 44
    return-void

    .line 45
    :goto_1
    monitor-exit v0

    .line 46
    throw p1
.end method

.method public final emitAll(Ljava/util/List;)V
    .locals 2

    .line 1
    const-string v0, "items"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->A:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p0, v1}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->emit(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    monitor-exit v0

    .line 30
    return-void

    .line 31
    :goto_1
    monitor-exit v0

    .line 32
    throw p1
.end method

.method public final error(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->A:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-boolean v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->Х:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    :try_start_1
    iput-boolean v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->Х:Z

    .line 17
    .line 18
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->х:Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;

    .line 19
    .line 20
    invoke-virtual {v1}, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->clear()V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->х:Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;

    .line 24
    .line 25
    new-instance v2, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Error;

    .line 26
    .line 27
    invoke-direct {v2, p1}, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Error;-><init>(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->offer(Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    .line 32
    .line 33
    monitor-exit v0

    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    monitor-exit v0

    .line 37
    throw p1
.end method

.method public final isDisposed()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->A:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->Х:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0

    .line 10
    throw v1
.end method

.method public abstract onOverflow(Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;)V
.end method

.method public final В()V
    .locals 2

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->A:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->х:Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;

    .line 5
    .line 6
    invoke-virtual {v1}, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->popFirstOrNull()Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput-boolean v1, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->X:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    monitor-exit v0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    monitor-exit v0

    .line 20
    instance-of v0, v1, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->В:Lru/rustore/sdk/reactive/observable/ObservableObserver;

    .line 25
    .line 26
    check-cast v1, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;

    .line 27
    .line 28
    iget-object v1, v1, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;->В:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-interface {v0, v1}, Lru/rustore/sdk/reactive/observable/ObservableObserver;->onNext(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    instance-of v0, v1, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Error;

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->В:Lru/rustore/sdk/reactive/observable/ObservableObserver;

    .line 39
    .line 40
    check-cast v1, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Error;

    .line 41
    .line 42
    iget-object v1, v1, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Error;->В:Ljava/lang/Throwable;

    .line 43
    .line 44
    invoke-interface {v0, v1}, Lru/rustore/sdk/reactive/observable/ObservableObserver;->onError(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    sget-object v0, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Complete;->INSTANCE:Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Complete;

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->В:Lru/rustore/sdk/reactive/observable/ObservableObserver;

    .line 57
    .line 58
    invoke-interface {v0}, Lru/rustore/sdk/reactive/observable/ObservableObserver;->onComplete()V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :goto_1
    monitor-exit v0

    .line 63
    throw v1
.end method
