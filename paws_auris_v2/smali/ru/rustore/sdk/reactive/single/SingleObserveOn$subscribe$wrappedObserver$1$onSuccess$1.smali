.class final Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1$onSuccess$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1;->onSuccess(Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Lru/rustore/sdk/reactive/single/SingleObserver;

.field public final synthetic B:Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1;

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1;Lru/rustore/sdk/reactive/single/SingleObserver;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1$onSuccess$1;->B:Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1$onSuccess$1;->A:Lru/rustore/sdk/reactive/single/SingleObserver;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1$onSuccess$1;->X:Ljava/lang/Object;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1$onSuccess$1;->invoke()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1$onSuccess$1;->B:Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1;

    .line 3
    iget-object v0, v0, Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1;->В:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    .line 4
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1$onSuccess$1;->A:Lru/rustore/sdk/reactive/single/SingleObserver;

    iget-object v1, p0, Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1$onSuccess$1;->X:Ljava/lang/Object;

    invoke-interface {v0, v1}, Lru/rustore/sdk/reactive/single/SingleObserver;->onSuccess(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
