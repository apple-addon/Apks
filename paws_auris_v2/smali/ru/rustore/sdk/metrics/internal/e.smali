.class public final Lru/rustore/sdk/metrics/internal/e;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/metrics/internal/r0;

.field public final b:Lru/rustore/sdk/metrics/internal/v0;

.field public final c:Lru/rustore/sdk/metrics/internal/h;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/metrics/internal/r0;Lru/rustore/sdk/metrics/internal/v0;Lru/rustore/sdk/metrics/internal/b1$b;)V
    .locals 1

    .line 1
    const-string v0, "persistentMetricsEventRepository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "remoteMetricsEventRepository"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "logger"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/e;->a:Lru/rustore/sdk/metrics/internal/r0;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/metrics/internal/e;->b:Lru/rustore/sdk/metrics/internal/v0;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/metrics/internal/e;->c:Lru/rustore/sdk/metrics/internal/h;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)V
    .locals 3

    .line 1
    const-string v0, "rejectedEvents"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lru/rustore/sdk/metrics/internal/h0;

    .line 21
    .line 22
    :try_start_0
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/e;->b:Lru/rustore/sdk/metrics/internal/v0;

    .line 23
    .line 24
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, v2}, Lru/rustore/sdk/metrics/internal/v0;->a(Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    invoke-static {v1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    :goto_1
    invoke-static {v1}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-nez v1, :cond_0

    .line 44
    .line 45
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/e;->a:Lru/rustore/sdk/metrics/internal/r0;

    .line 46
    .line 47
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v1, v0}, Lru/rustore/sdk/metrics/internal/r0;->a(Ljava/util/List;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    instance-of v1, v1, Lru/rustore/sdk/metrics/internal/i;

    .line 56
    .line 57
    if-eqz v1, :cond_1

    .line 58
    .line 59
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/e;->c:Lru/rustore/sdk/metrics/internal/h;

    .line 60
    .line 61
    new-instance v2, Lru/rustore/sdk/metrics/internal/e$a;

    .line 62
    .line 63
    invoke-direct {v2, v0}, Lru/rustore/sdk/metrics/internal/e$a;-><init>(Lru/rustore/sdk/metrics/internal/h0;)V

    .line 64
    .line 65
    .line 66
    invoke-interface {v1, v2}, Lru/rustore/sdk/metrics/internal/h;->a(Lkotlin/jvm/functions/Function0;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/e;->a:Lru/rustore/sdk/metrics/internal/r0;

    .line 70
    .line 71
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v1, v0}, Lru/rustore/sdk/metrics/internal/r0;->a(Ljava/util/List;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    return-void
.end method
