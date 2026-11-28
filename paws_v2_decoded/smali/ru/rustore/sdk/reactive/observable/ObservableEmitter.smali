.class public final Lru/rustore/sdk/reactive/observable/ObservableEmitter;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final В:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;)V
    .locals 1

    .line 1
    const-string v0, "emitProcessor"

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
    iput-object p1, p0, Lru/rustore/sdk/reactive/observable/ObservableEmitter;->В:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final isDisposed()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/observable/ObservableEmitter;->В:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->isDisposed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/observable/ObservableEmitter;->В:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->complete()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->drain()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/reactive/observable/ObservableEmitter;->В:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->error(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->drain()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/observable/ObservableEmitter;->В:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->emit(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->drain()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
