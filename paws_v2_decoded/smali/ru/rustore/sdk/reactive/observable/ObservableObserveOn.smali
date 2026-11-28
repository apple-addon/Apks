.class final Lru/rustore/sdk/reactive/observable/ObservableObserveOn;
.super Lru/rustore/sdk/reactive/observable/Observable;
.source "_"


# instance fields
.field public final B:Lru/rustore/sdk/reactive/core/Dispatcher;

.field public final А:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

.field public final В:Lru/rustore/sdk/reactive/observable/Observable;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/observable/Observable;Lru/rustore/sdk/reactive/core/Dispatcher;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;)V
    .locals 1

    .line 1
    const-string v0, "upstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dispatcher"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "backpressureStrategy"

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
    iput-object p1, p0, Lru/rustore/sdk/reactive/observable/ObservableObserveOn;->В:Lru/rustore/sdk/reactive/observable/Observable;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/reactive/observable/ObservableObserveOn;->B:Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/reactive/observable/ObservableObserveOn;->А:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V
    .locals 2

    .line 1
    const-string v0, "downstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/reactive/observable/ObservableObserveOn;->А:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

    .line 7
    .line 8
    iget-object v1, p0, Lru/rustore/sdk/reactive/observable/ObservableObserveOn;->B:Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 9
    .line 10
    invoke-static {v0, p1, v1}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessorFactoryKt;->createBufferEmitProcessor(Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;Lru/rustore/sdk/reactive/observable/ObservableObserver;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lru/rustore/sdk/reactive/observable/ObservableObserveOn$subscribe$wrappedDownstream$1;

    .line 15
    .line 16
    invoke-direct {v1, p1, v0}, Lru/rustore/sdk/reactive/observable/ObservableObserveOn$subscribe$wrappedDownstream$1;-><init>(Lru/rustore/sdk/reactive/observable/ObservableObserver;Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lru/rustore/sdk/reactive/observable/ObservableObserveOn;->В:Lru/rustore/sdk/reactive/observable/Observable;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Lru/rustore/sdk/reactive/observable/Observable;->subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
