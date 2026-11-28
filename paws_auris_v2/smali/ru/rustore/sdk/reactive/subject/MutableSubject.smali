.class public final Lru/rustore/sdk/reactive/subject/MutableSubject;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/reactive/subject/Subject;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable;
    }
.end annotation


# instance fields
.field public final A:Ljava/util/concurrent/CopyOnWriteArraySet;

.field public final B:Ljava/lang/Object;

.field public final А:Lkotlin/collections/ArrayDeque;

.field public final В:I

.field public final х:Lru/rustore/sdk/reactive/backpressure/processor/BufferDropOldestEmitProcessor;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    const/4 v0, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v2, v0, v1}, Lru/rustore/sdk/reactive/subject/MutableSubject;-><init>(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 6

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->В:I

    .line 4
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->B:Ljava/lang/Object;

    .line 5
    new-instance p1, Lkotlin/collections/ArrayDeque;

    invoke-direct {p1}, Lkotlin/collections/ArrayDeque;-><init>()V

    iput-object p1, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->А:Lkotlin/collections/ArrayDeque;

    .line 6
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    iput-object p1, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->A:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    new-instance v1, Lru/rustore/sdk/reactive/subject/MutableSubject$downstream$1;

    invoke-direct {v1, p0}, Lru/rustore/sdk/reactive/subject/MutableSubject$downstream$1;-><init>(Lru/rustore/sdk/reactive/subject/MutableSubject;)V

    .line 8
    new-instance v0, Lru/rustore/sdk/reactive/backpressure/processor/BufferDropOldestEmitProcessor;

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move v2, p2

    invoke-direct/range {v0 .. v5}, Lru/rustore/sdk/reactive/backpressure/processor/BufferDropOldestEmitProcessor;-><init>(Lru/rustore/sdk/reactive/observable/ObservableObserver;ILru/rustore/sdk/reactive/core/Dispatcher;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v0, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->х:Lru/rustore/sdk/reactive/backpressure/processor/BufferDropOldestEmitProcessor;

    return-void
.end method

.method public synthetic constructor <init>(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    const/16 p2, 0x80

    .line 9
    :cond_1
    invoke-direct {p0, p1, p2}, Lru/rustore/sdk/reactive/subject/MutableSubject;-><init>(II)V

    return-void
.end method

.method public static final synthetic access$getObservers$p(Lru/rustore/sdk/reactive/subject/MutableSubject;)Ljava/util/concurrent/CopyOnWriteArraySet;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->A:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getReplayBuffer$p(Lru/rustore/sdk/reactive/subject/MutableSubject;)Lkotlin/collections/ArrayDeque;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->А:Lkotlin/collections/ArrayDeque;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getReplayBufferMonitor$p(Lru/rustore/sdk/reactive/subject/MutableSubject;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->B:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getReplayCount$p(Lru/rustore/sdk/reactive/subject/MutableSubject;)I
    .locals 0

    .line 1
    iget p0, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->В:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->В:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->B:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->А:Lkotlin/collections/ArrayDeque;

    .line 10
    .line 11
    invoke-virtual {v1}, Lkotlin/collections/ArrayDeque;->getSize()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget v2, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->В:I

    .line 16
    .line 17
    if-lt v1, v2, :cond_2

    .line 18
    .line 19
    iget-object v1, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->А:Lkotlin/collections/ArrayDeque;

    .line 20
    .line 21
    invoke-virtual {v1}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {v1}, Lkotlin/collections/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    :goto_0
    iget-object v1, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->А:Lkotlin/collections/ArrayDeque;

    .line 35
    .line 36
    invoke-virtual {v1, p1}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    monitor-exit v0

    .line 40
    :goto_1
    iget-object v0, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->х:Lru/rustore/sdk/reactive/backpressure/processor/BufferDropOldestEmitProcessor;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->emit(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lru/rustore/sdk/reactive/subject/MutableSubject;->х:Lru/rustore/sdk/reactive/backpressure/processor/BufferDropOldestEmitProcessor;

    .line 46
    .line 47
    invoke-virtual {p1}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->drain()V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :goto_2
    monitor-exit v0

    .line 52
    throw p1
.end method

.method public final observe(Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;)Lru/rustore/sdk/reactive/observable/Observable;
    .locals 1

    .line 1
    const-string v0, "backpressureStrategy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable;-><init>(Lru/rustore/sdk/reactive/subject/MutableSubject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
