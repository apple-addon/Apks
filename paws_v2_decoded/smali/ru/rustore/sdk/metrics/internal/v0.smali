.class public final Lru/rustore/sdk/metrics/internal/v0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/metrics/internal/f1;

.field public final b:Lru/rustore/sdk/metrics/internal/g0;

.field public final c:Lru/rustore/sdk/metrics/internal/s0;

.field public final d:Lru/rustore/sdk/metrics/internal/i1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/metrics/internal/f1;Lru/rustore/sdk/metrics/internal/g0;Lru/rustore/sdk/metrics/internal/s0;Lru/rustore/sdk/metrics/internal/i1;)V
    .locals 1

    .line 1
    const-string v0, "userIdDataSource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "packageNameDataSource"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "remoteMetricsEventDataSource"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "versionNameDataSource"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/v0;->a:Lru/rustore/sdk/metrics/internal/f1;

    .line 25
    .line 26
    iput-object p2, p0, Lru/rustore/sdk/metrics/internal/v0;->b:Lru/rustore/sdk/metrics/internal/g0;

    .line 27
    .line 28
    iput-object p3, p0, Lru/rustore/sdk/metrics/internal/v0;->c:Lru/rustore/sdk/metrics/internal/s0;

    .line 29
    .line 30
    iput-object p4, p0, Lru/rustore/sdk/metrics/internal/v0;->d:Lru/rustore/sdk/metrics/internal/i1;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)V
    .locals 7

    .line 1
    const-string v0, "values"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/metrics/internal/v0;->b:Lru/rustore/sdk/metrics/internal/g0;

    .line 7
    .line 8
    iget-object v0, v0, Lru/rustore/sdk/metrics/internal/g0;->a:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iget-object v0, p0, Lru/rustore/sdk/metrics/internal/v0;->a:Lru/rustore/sdk/metrics/internal/f1;

    .line 15
    .line 16
    iget-object v1, v0, Lru/rustore/sdk/metrics/internal/f1;->a:Lru/rustore/sdk/metrics/internal/c1;

    .line 17
    .line 18
    iget-object v1, v1, Lru/rustore/sdk/metrics/internal/c1;->a:Landroid/content/SharedPreferences;

    .line 19
    .line 20
    const-string v3, "USER_ID_KEY"

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object v1, v4

    .line 31
    :goto_0
    if-nez v1, :cond_3

    .line 32
    .line 33
    sget-object v1, Lru/rustore/sdk/metrics/internal/f1;->c:Ljava/lang/Object;

    .line 34
    .line 35
    monitor-enter v1

    .line 36
    :try_start_0
    iget-object v3, v0, Lru/rustore/sdk/metrics/internal/f1;->a:Lru/rustore/sdk/metrics/internal/c1;

    .line 37
    .line 38
    iget-object v3, v3, Lru/rustore/sdk/metrics/internal/c1;->a:Landroid/content/SharedPreferences;

    .line 39
    .line 40
    const-string v5, "USER_ID_KEY"

    .line 41
    .line 42
    invoke-interface {v3, v5, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move-object v3, v4

    .line 50
    :goto_1
    if-nez v3, :cond_2

    .line 51
    .line 52
    invoke-virtual {v0}, Lru/rustore/sdk/metrics/internal/f1;->a()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    goto :goto_2

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    move-object p1, v0

    .line 59
    goto :goto_3

    .line 60
    :cond_2
    move-object v0, v3

    .line 61
    :goto_2
    monitor-exit v1

    .line 62
    move-object v1, v0

    .line 63
    goto :goto_4

    .line 64
    :goto_3
    monitor-exit v1

    .line 65
    throw p1

    .line 66
    :cond_3
    :goto_4
    iget-object v0, p0, Lru/rustore/sdk/metrics/internal/v0;->d:Lru/rustore/sdk/metrics/internal/i1;

    .line 67
    .line 68
    iget-object v0, v0, Lru/rustore/sdk/metrics/internal/i1;->b:Lkotlin/Lazy;

    .line 69
    .line 70
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Lru/rustore/sdk/metrics/internal/h1;

    .line 75
    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    iget-object v4, v0, Lru/rustore/sdk/metrics/internal/h1;->a:Ljava/lang/String;

    .line 79
    .line 80
    :cond_4
    move-object v5, v4

    .line 81
    new-instance v0, Ljava/util/ArrayList;

    .line 82
    .line 83
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-eqz v3, :cond_5

    .line 99
    .line 100
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    check-cast v3, Lru/rustore/sdk/metrics/internal/h0;

    .line 105
    .line 106
    move-object v4, v1

    .line 107
    new-instance v1, Lru/rustore/sdk/metrics/internal/t0;

    .line 108
    .line 109
    move-object v6, v3

    .line 110
    iget-object v3, v6, Lru/rustore/sdk/metrics/internal/h0;->a:Ljava/lang/String;

    .line 111
    .line 112
    iget-object v6, v6, Lru/rustore/sdk/metrics/internal/h0;->b:Lru/rustore/sdk/metrics/MetricsEvent;

    .line 113
    .line 114
    invoke-direct/range {v1 .. v6}, Lru/rustore/sdk/metrics/internal/t0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/metrics/MetricsEvent;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-object v1, v4

    .line 121
    goto :goto_5

    .line 122
    :cond_5
    iget-object p1, p0, Lru/rustore/sdk/metrics/internal/v0;->c:Lru/rustore/sdk/metrics/internal/s0;

    .line 123
    .line 124
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    iget-object p1, p1, Lru/rustore/sdk/metrics/internal/s0;->a:Lru/rustore/sdk/metrics/internal/w;

    .line 128
    .line 129
    invoke-virtual {p1, v0}, Lru/rustore/sdk/metrics/internal/w;->b(Ljava/util/ArrayList;)V

    .line 130
    .line 131
    .line 132
    return-void
.end method
