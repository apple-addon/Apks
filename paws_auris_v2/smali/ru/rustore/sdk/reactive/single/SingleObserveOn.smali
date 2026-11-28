.class final Lru/rustore/sdk/reactive/single/SingleObserveOn;
.super Lru/rustore/sdk/reactive/single/Single;
.source "_"


# instance fields
.field public final B:Lru/rustore/sdk/reactive/core/Dispatcher;

.field public final В:Lru/rustore/sdk/reactive/single/Single;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)V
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleObserveOn;->В:Lru/rustore/sdk/reactive/single/Single;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/reactive/single/SingleObserveOn;->B:Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic access$getDispatcher$p(Lru/rustore/sdk/reactive/single/SingleObserveOn;)Lru/rustore/sdk/reactive/core/Dispatcher;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/reactive/single/SingleObserveOn;->B:Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final subscribe(Lru/rustore/sdk/reactive/single/SingleObserver;)V
    .locals 1

    .line 1
    const-string v0, "downstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lru/rustore/sdk/reactive/single/SingleObserveOn$subscribe$wrappedObserver$1;-><init>(Lru/rustore/sdk/reactive/single/SingleObserveOn;Lru/rustore/sdk/reactive/single/SingleObserver;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lru/rustore/sdk/reactive/single/SingleObserveOn;->В:Lru/rustore/sdk/reactive/single/Single;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/single/Single;->subscribe(Lru/rustore/sdk/reactive/single/SingleObserver;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
