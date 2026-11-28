.class public final Lru/rustore/sdk/reactive/observable/ObservableCreate;
.super Lru/rustore/sdk/reactive/observable/Observable;
.source "_"


# instance fields
.field public final B:Lkotlin/jvm/functions/Function1;

.field public final В:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const-string v0, "backpressureStrategy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "source"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/reactive/observable/ObservableCreate;->В:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/reactive/observable/ObservableCreate;->B:Lkotlin/jvm/functions/Function1;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V
    .locals 3

    .line 1
    const-string v0, "downstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x2

    .line 8
    iget-object v2, p0, Lru/rustore/sdk/reactive/observable/ObservableCreate;->В:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

    .line 9
    .line 10
    invoke-static {v2, p1, v0, v1, v0}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessorFactoryKt;->createBufferEmitProcessor$default(Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;Lru/rustore/sdk/reactive/observable/ObservableObserver;Lru/rustore/sdk/reactive/core/Dispatcher;ILjava/lang/Object;)Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/observable/ObservableObserver;->onSubscribe(Lru/rustore/sdk/reactive/core/Disposable;)V

    .line 15
    .line 16
    .line 17
    new-instance p1, Lru/rustore/sdk/reactive/observable/ObservableEmitter;

    .line 18
    .line 19
    invoke-direct {p1, v0}, Lru/rustore/sdk/reactive/observable/ObservableEmitter;-><init>(Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lru/rustore/sdk/reactive/observable/ObservableCreate;->B:Lkotlin/jvm/functions/Function1;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    return-void
.end method
