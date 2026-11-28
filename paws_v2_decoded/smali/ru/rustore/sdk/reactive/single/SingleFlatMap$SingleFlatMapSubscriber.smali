.class final Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/reactive/core/Disposable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/reactive/single/SingleFlatMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "SingleFlatMapSubscriber"
.end annotation


# instance fields
.field public final B:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic А:Lru/rustore/sdk/reactive/single/SingleFlatMap;

.field public final В:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/single/SingleFlatMap;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;->А:Lru/rustore/sdk/reactive/single/SingleFlatMap;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;->В:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 20
    .line 21
    return-void
.end method

.method public static final synthetic access$getDisposed$p(Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;->В:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getUpstreamDisposable$p(Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;)Ljava/util/concurrent/atomic/AtomicReference;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final dispose()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;->В:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lru/rustore/sdk/reactive/core/Disposable;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {v0}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final isDisposed()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;->В:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final subscribe(Lru/rustore/sdk/reactive/single/SingleObserver;Ljava/lang/Object;)V
    .locals 3

    .line 1
    const-string v0, "downstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber$subscribe$singleFlatMapObserver$1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber$subscribe$singleFlatMapObserver$1;-><init>(Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;Lru/rustore/sdk/reactive/single/SingleObserver;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;->В:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber;->А:Lru/rustore/sdk/reactive/single/SingleFlatMap;

    .line 20
    .line 21
    :try_start_0
    iget-object v1, v1, Lru/rustore/sdk/reactive/single/SingleFlatMap;->B:Lkotlin/jvm/functions/Function1;

    .line 22
    .line 23
    invoke-interface {v1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Lru/rustore/sdk/reactive/single/Single;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p2

    .line 31
    invoke-static {p2}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    :goto_0
    instance-of v1, p2, Lkotlin/Result$Failure;

    .line 36
    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    move-object v1, p2

    .line 40
    check-cast v1, Lru/rustore/sdk/reactive/single/Single;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_0

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Lru/rustore/sdk/reactive/single/Single;->subscribe(Lru/rustore/sdk/reactive/single/SingleObserver;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    invoke-static {p2}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    if-eqz p2, :cond_1

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_1

    .line 62
    .line 63
    invoke-virtual {v0, p2}, Lru/rustore/sdk/reactive/single/SingleFlatMap$SingleFlatMapSubscriber$subscribe$singleFlatMapObserver$1;->onError(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    return-void
.end method
