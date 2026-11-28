.class public final Lru/rustore/sdk/metrics/internal/q;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/metrics/internal/x0;

.field public final b:Lru/rustore/sdk/metrics/internal/c;

.field public final c:Lru/rustore/sdk/metrics/internal/y0;

.field public final d:Lru/rustore/sdk/reactive/core/Dispatcher;

.field public final e:Lru/rustore/sdk/metrics/internal/h;

.field public f:Z


# direct methods
.method public constructor <init>(Lru/rustore/sdk/metrics/internal/x0;Lru/rustore/sdk/metrics/internal/c;Lru/rustore/sdk/metrics/internal/y0;Lru/rustore/sdk/metrics/internal/d1;Lru/rustore/sdk/metrics/internal/b1$b;)V
    .locals 1

    .line 1
    const-string v0, "sendMetricsEventInteractor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "enqueueMetricsEventUseCase"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "sendMetricsEventJobScheduler"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "singleThreadDispatcher"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "logger"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/q;->a:Lru/rustore/sdk/metrics/internal/x0;

    .line 30
    .line 31
    iput-object p2, p0, Lru/rustore/sdk/metrics/internal/q;->b:Lru/rustore/sdk/metrics/internal/c;

    .line 32
    .line 33
    iput-object p3, p0, Lru/rustore/sdk/metrics/internal/q;->c:Lru/rustore/sdk/metrics/internal/y0;

    .line 34
    .line 35
    iput-object p4, p0, Lru/rustore/sdk/metrics/internal/q;->d:Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 36
    .line 37
    iput-object p5, p0, Lru/rustore/sdk/metrics/internal/q;->e:Lru/rustore/sdk/metrics/internal/h;

    .line 38
    .line 39
    return-void
.end method
