.class public final Lru/rustore/sdk/reactive/backpressure/processor/BufferDropOldestEmitProcessor;
.super Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;
.source "_"


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/observable/ObservableObserver;ILru/rustore/sdk/reactive/core/Dispatcher;)V
    .locals 1

    const-string v0, "downStream"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;-><init>(Lru/rustore/sdk/reactive/observable/ObservableObserver;ILru/rustore/sdk/reactive/core/Dispatcher;)V

    return-void
.end method

.method public synthetic constructor <init>(Lru/rustore/sdk/reactive/observable/ObservableObserver;ILru/rustore/sdk/reactive/core/Dispatcher;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lru/rustore/sdk/reactive/backpressure/processor/BufferDropOldestEmitProcessor;-><init>(Lru/rustore/sdk/reactive/observable/ObservableObserver;ILru/rustore/sdk/reactive/core/Dispatcher;)V

    return-void
.end method


# virtual methods
.method public final onOverflow(Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;)V
    .locals 1

    .line 1
    const-string v0, "buffer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "item"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->popFirstOrNull()Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lru/rustore/sdk/reactive/backpressure/buffer/Buffer;->offer(Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
