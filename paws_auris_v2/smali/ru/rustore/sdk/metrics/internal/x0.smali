.class public final Lru/rustore/sdk/metrics/internal/x0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final d:Ljava/lang/Object;


# instance fields
.field public final a:Lru/rustore/sdk/metrics/internal/r0;

.field public final b:Lru/rustore/sdk/metrics/internal/w0;

.field public final c:Lru/rustore/sdk/metrics/internal/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/metrics/internal/x0;->d:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lru/rustore/sdk/metrics/internal/r0;Lru/rustore/sdk/metrics/internal/w0;Lru/rustore/sdk/metrics/internal/e;)V
    .locals 1

    .line 1
    const-string v0, "persistentMetricsEventRepository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sendMetricsEventBatchUseCase"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "isolatePoisonMetricsEventUseCase"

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
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/x0;->a:Lru/rustore/sdk/metrics/internal/r0;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/metrics/internal/x0;->b:Lru/rustore/sdk/metrics/internal/w0;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/metrics/internal/x0;->c:Lru/rustore/sdk/metrics/internal/e;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    sget-object v0, Lru/rustore/sdk/metrics/internal/x0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :goto_0
    :try_start_0
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/x0;->b:Lru/rustore/sdk/metrics/internal/w0;

    .line 5
    .line 6
    invoke-virtual {v1}, Lru/rustore/sdk/metrics/internal/w0;->a()Lru/rustore/sdk/metrics/internal/z0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    instance-of v2, v1, Lru/rustore/sdk/metrics/internal/z0$d;

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    iget-object v2, p0, Lru/rustore/sdk/metrics/internal/x0;->a:Lru/rustore/sdk/metrics/internal/r0;

    .line 15
    .line 16
    check-cast v1, Lru/rustore/sdk/metrics/internal/z0$d;

    .line 17
    .line 18
    iget-object v1, v1, Lru/rustore/sdk/metrics/internal/z0$d;->a:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Lru/rustore/sdk/metrics/internal/r0;->a(Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v1

    .line 25
    goto :goto_2

    .line 26
    :cond_0
    instance-of v2, v1, Lru/rustore/sdk/metrics/internal/z0$c;

    .line 27
    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    iget-object v2, p0, Lru/rustore/sdk/metrics/internal/x0;->c:Lru/rustore/sdk/metrics/internal/e;

    .line 31
    .line 32
    check-cast v1, Lru/rustore/sdk/metrics/internal/z0$c;

    .line 33
    .line 34
    iget-object v1, v1, Lru/rustore/sdk/metrics/internal/z0$c;->a:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v2, v1}, Lru/rustore/sdk/metrics/internal/e;->a(Ljava/util/List;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    sget-object v2, Lru/rustore/sdk/metrics/internal/z0$b;->a:Lru/rustore/sdk/metrics/internal/z0$b;

    .line 41
    .line 42
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    sget-object v2, Lru/rustore/sdk/metrics/internal/z0$a;->a:Lru/rustore/sdk/metrics/internal/z0$a;

    .line 51
    .line 52
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    :goto_1
    if-eqz v1, :cond_3

    .line 57
    .line 58
    monitor-exit v0

    .line 59
    return-void

    .line 60
    :cond_3
    :try_start_1
    new-instance v1, Lׅ/zm;

    .line 61
    .line 62
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 63
    .line 64
    .line 65
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    :goto_2
    monitor-exit v0

    .line 67
    throw v1
.end method
