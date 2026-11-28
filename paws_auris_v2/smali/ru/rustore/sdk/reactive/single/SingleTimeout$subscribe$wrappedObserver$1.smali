.class public final Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/reactive/single/SingleObserver;
.implements Lru/rustore/sdk/reactive/core/Disposable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/reactive/single/SingleTimeout;->subscribe(Lru/rustore/sdk/reactive/single/SingleObserver;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Lru/rustore/sdk/reactive/single/SingleTimeout;

.field public final B:Ljava/util/concurrent/atomic/AtomicReference;

.field public final А:Ljava/util/concurrent/atomic/AtomicReference;

.field public final В:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic х:Lru/rustore/sdk/reactive/single/SingleObserver;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/single/SingleTimeout;Lru/rustore/sdk/reactive/single/SingleObserver;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->A:Lru/rustore/sdk/reactive/single/SingleTimeout;

    .line 5
    .line 6
    iput-object p2, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->х:Lru/rustore/sdk/reactive/single/SingleObserver;

    .line 7
    .line 8
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->В:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    .line 23
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 24
    .line 25
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->А:Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    .line 30
    return-void
.end method

.method public static final synthetic access$getUpstreamDisposable$p(Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;)Ljava/util/concurrent/atomic/AtomicReference;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->B:Ljava/util/concurrent/atomic/AtomicReference;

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
    iget-object v2, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->В:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->B:Ljava/util/concurrent/atomic/AtomicReference;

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
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->А:Ljava/util/concurrent/atomic/AtomicReference;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lru/rustore/sdk/reactive/core/Disposable;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-interface {v0}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public final isDisposed()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->В:Ljava/util/concurrent/atomic/AtomicBoolean;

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

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    iget-object v2, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->В:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 9
    .line 10
    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->А:Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lru/rustore/sdk/reactive/core/Disposable;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-interface {v0}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->х:Lru/rustore/sdk/reactive/single/SingleObserver;

    .line 31
    .line 32
    invoke-interface {v0, p1}, Lru/rustore/sdk/reactive/single/SingleObserver;->onError(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public final onSubscribe(Lru/rustore/sdk/reactive/core/Disposable;)V
    .locals 6

    .line 1
    const-string v0, "d"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1, p1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    :goto_0
    iget-object p1, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->В:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    iget-object v2, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->А:Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    .line 30
    if-eqz p1, :cond_3

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lru/rustore/sdk/reactive/core/Disposable;

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    invoke-interface {p1}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 41
    .line 42
    .line 43
    :cond_2
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Lru/rustore/sdk/reactive/core/Disposable;

    .line 48
    .line 49
    if-eqz p1, :cond_4

    .line 50
    .line 51
    invoke-interface {p1}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    iget-object p1, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->A:Lru/rustore/sdk/reactive/single/SingleTimeout;

    .line 56
    .line 57
    iget-object v0, p1, Lru/rustore/sdk/reactive/single/SingleTimeout;->A:Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 58
    .line 59
    iget-wide v3, p1, Lru/rustore/sdk/reactive/single/SingleTimeout;->B:J

    .line 60
    .line 61
    iget-object v1, p1, Lru/rustore/sdk/reactive/single/SingleTimeout;->А:Ljava/util/concurrent/TimeUnit;

    .line 62
    .line 63
    new-instance v5, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1$onSubscribe$delayedTask$1;

    .line 64
    .line 65
    invoke-direct {v5, p0, p1}, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1$onSubscribe$delayedTask$1;-><init>(Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;Lru/rustore/sdk/reactive/single/SingleTimeout;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {v0, v3, v4, v1, v5}, Lru/rustore/sdk/reactive/core/Dispatcher;->executeDelayed(JLjava/util/concurrent/TimeUnit;Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v2, p1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Lru/rustore/sdk/reactive/core/Disposable;

    .line 77
    .line 78
    if-eqz p1, :cond_4

    .line 79
    .line 80
    invoke-interface {p1}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 81
    .line 82
    .line 83
    :cond_4
    :goto_1
    iget-object p1, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->х:Lru/rustore/sdk/reactive/single/SingleObserver;

    .line 84
    .line 85
    invoke-interface {p1, p0}, Lru/rustore/sdk/reactive/single/SingleObserver;->onSubscribe(Lru/rustore/sdk/reactive/core/Disposable;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->В:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->А:Ljava/util/concurrent/atomic/AtomicReference;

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
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->х:Lru/rustore/sdk/reactive/single/SingleObserver;

    .line 26
    .line 27
    invoke-interface {v0, p1}, Lru/rustore/sdk/reactive/single/SingleObserver;->onSuccess(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method
