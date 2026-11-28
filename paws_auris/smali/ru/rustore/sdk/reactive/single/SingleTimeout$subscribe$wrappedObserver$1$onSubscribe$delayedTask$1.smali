.class final Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1$onSubscribe$delayedTask$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->onSubscribe(Lru/rustore/sdk/reactive/core/Disposable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Lru/rustore/sdk/reactive/single/SingleTimeout;

.field public final synthetic B:Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;Lru/rustore/sdk/reactive/single/SingleTimeout;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1$onSubscribe$delayedTask$1;->B:Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1$onSubscribe$delayedTask$1;->A:Lru/rustore/sdk/reactive/single/SingleTimeout;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 8
    invoke-virtual {p0}, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1$onSubscribe$delayedTask$1;->invoke()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1$onSubscribe$delayedTask$1;->B:Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;

    iget-object v1, v0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->B:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v2, 0x0

    .line 2
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/reactive/core/Disposable;

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 3
    :cond_0
    new-instance v1, Ljava/util/concurrent/TimeoutException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "No value after timeout "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    iget-object v3, p0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1$onSubscribe$delayedTask$1;->A:Lru/rustore/sdk/reactive/single/SingleTimeout;

    iget-wide v4, v3, Lru/rustore/sdk/reactive/single/SingleTimeout;->B:J

    .line 5
    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const/16 v4, 0x20

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 6
    iget-object v3, v3, Lru/rustore/sdk/reactive/single/SingleTimeout;->А:Ljava/util/concurrent/TimeUnit;

    .line 7
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/concurrent/TimeoutException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;->onError(Ljava/lang/Throwable;)V

    return-void
.end method
