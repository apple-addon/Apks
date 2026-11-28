.class final Lru/rustore/sdk/reactive/single/SingleTimeout;
.super Lru/rustore/sdk/reactive/single/Single;
.source "_"


# instance fields
.field public final A:Lru/rustore/sdk/reactive/core/Dispatcher;

.field public final B:J

.field public final А:Ljava/util/concurrent/TimeUnit;

.field public final В:Lru/rustore/sdk/reactive/single/Single;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/single/Single;JLjava/util/concurrent/TimeUnit;Lru/rustore/sdk/reactive/core/Dispatcher;)V
    .locals 1

    .line 1
    const-string v0, "upstream"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "timeUnit"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "dispatcher"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleTimeout;->В:Lru/rustore/sdk/reactive/single/Single;

    .line 20
    .line 21
    iput-wide p2, p0, Lru/rustore/sdk/reactive/single/SingleTimeout;->B:J

    .line 22
    .line 23
    iput-object p4, p0, Lru/rustore/sdk/reactive/single/SingleTimeout;->А:Ljava/util/concurrent/TimeUnit;

    .line 24
    .line 25
    iput-object p5, p0, Lru/rustore/sdk/reactive/single/SingleTimeout;->A:Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 26
    .line 27
    return-void
.end method

.method public static final synthetic access$getDelay$p(Lru/rustore/sdk/reactive/single/SingleTimeout;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lru/rustore/sdk/reactive/single/SingleTimeout;->B:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic access$getDispatcher$p(Lru/rustore/sdk/reactive/single/SingleTimeout;)Lru/rustore/sdk/reactive/core/Dispatcher;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/reactive/single/SingleTimeout;->A:Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTimeUnit$p(Lru/rustore/sdk/reactive/single/SingleTimeout;)Ljava/util/concurrent/TimeUnit;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/reactive/single/SingleTimeout;->А:Ljava/util/concurrent/TimeUnit;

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
    new-instance v0, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lru/rustore/sdk/reactive/single/SingleTimeout$subscribe$wrappedObserver$1;-><init>(Lru/rustore/sdk/reactive/single/SingleTimeout;Lru/rustore/sdk/reactive/single/SingleObserver;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lru/rustore/sdk/reactive/single/SingleTimeout;->В:Lru/rustore/sdk/reactive/single/Single;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lru/rustore/sdk/reactive/single/Single;->subscribe(Lru/rustore/sdk/reactive/single/SingleObserver;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
