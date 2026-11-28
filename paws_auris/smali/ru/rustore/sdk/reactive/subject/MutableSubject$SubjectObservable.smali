.class final Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable;
.super Lru/rustore/sdk/reactive/observable/Observable;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/reactive/subject/MutableSubject;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "SubjectObservable"
.end annotation


# instance fields
.field public final synthetic B:Lru/rustore/sdk/reactive/subject/MutableSubject;

.field public final В:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/subject/MutableSubject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;)V
    .locals 1

    .line 1
    const-string v0, "backpressureStrategy"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable;->B:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable;->В:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V
    .locals 6

    .line 1
    const-string v0, "downstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable$subscribe$subjectObservableDisposable$1;

    .line 7
    .line 8
    iget-object v1, p0, Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable;->B:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable$subscribe$subjectObservableDisposable$1;-><init>(Lru/rustore/sdk/reactive/subject/MutableSubject;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/observable/ObservableObserver;->onSubscribe(Lru/rustore/sdk/reactive/core/Disposable;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable;->B:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 17
    .line 18
    iget v2, v1, Lru/rustore/sdk/reactive/subject/MutableSubject;->В:I

    .line 19
    .line 20
    const/4 v3, 0x2

    .line 21
    const/4 v4, 0x0

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable;->В:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

    .line 25
    .line 26
    invoke-static {v1, p1, v4, v3, v4}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessorFactoryKt;->createBufferEmitProcessor$default(Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;Lru/rustore/sdk/reactive/observable/ObservableObserver;Lru/rustore/sdk/reactive/core/Dispatcher;ILjava/lang/Object;)Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object v1, p0, Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable;->B:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 31
    .line 32
    iget-object v1, v1, Lru/rustore/sdk/reactive/subject/MutableSubject;->A:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 33
    .line 34
    invoke-virtual {v1, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v2, v1, Lru/rustore/sdk/reactive/subject/MutableSubject;->B:Ljava/lang/Object;

    .line 39
    .line 40
    monitor-enter v2

    .line 41
    :try_start_0
    iget-object v5, p0, Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable;->В:Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;

    .line 42
    .line 43
    invoke-static {v5, p1, v4, v3, v4}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessorFactoryKt;->createBufferEmitProcessor$default(Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;Lru/rustore/sdk/reactive/observable/ObservableObserver;Lru/rustore/sdk/reactive/core/Dispatcher;ILjava/lang/Object;)Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object v3, v1, Lru/rustore/sdk/reactive/subject/MutableSubject;->А:Lkotlin/collections/ArrayDeque;

    .line 48
    .line 49
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Iterable;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {p1, v3}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->emitAll(Ljava/util/List;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, v1, Lru/rustore/sdk/reactive/subject/MutableSubject;->A:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 57
    .line 58
    invoke-virtual {v1, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    monitor-exit v2

    .line 62
    :goto_0
    invoke-virtual {v0, p1}, Lru/rustore/sdk/reactive/subject/MutableSubject$SubjectObservable$subscribe$subjectObservableDisposable$1;->attach(Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->drain()V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :catchall_0
    move-exception p1

    .line 70
    monitor-exit v2

    .line 71
    throw p1
.end method
