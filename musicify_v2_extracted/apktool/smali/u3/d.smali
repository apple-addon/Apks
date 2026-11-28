.class public final Lu3/d;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroidx/lifecycle/f0;

.field public final b:Landroidx/lifecycle/e0$c;

.field public final c:Ls3/a;

.field public final d:LO2/j;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V
    .locals 1

    .line 1
    const-string v0, "store"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "factory"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "defaultExtras"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lu3/d;->a:Landroidx/lifecycle/f0;

    .line 20
    .line 21
    iput-object p2, p0, Lu3/d;->b:Landroidx/lifecycle/e0$c;

    .line 22
    .line 23
    iput-object p3, p0, Lu3/d;->c:Ls3/a;

    .line 24
    .line 25
    new-instance p1, LO2/j;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lu3/d;->d:LO2/j;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;
    .locals 4

    .line 1
    const-string v0, "modelClass"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "key"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lu3/d;->d:LO2/j;

    .line 12
    .line 13
    monitor-enter v0

    .line 14
    :try_start_0
    iget-object v1, p0, Lu3/d;->a:Landroidx/lifecycle/f0;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget-object v1, v1, Landroidx/lifecycle/f0;->a:Ljava/util/LinkedHashMap;

    .line 20
    .line 21
    invoke-virtual {v1, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Landroidx/lifecycle/b0;

    .line 26
    .line 27
    invoke-interface {p2, v1}, Lvi/d;->c(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    iget-object p0, p0, Lu3/d;->b:Landroidx/lifecycle/e0$c;

    .line 34
    .line 35
    instance-of p1, p0, Landroidx/lifecycle/e0$e;

    .line 36
    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    check-cast p0, Landroidx/lifecycle/e0$e;

    .line 40
    .line 41
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v1}, Landroidx/lifecycle/e0$e;->d(Landroidx/lifecycle/b0;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    goto :goto_4

    .line 50
    :cond_0
    :goto_0
    const-string p0, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl.getViewModel"

    .line 51
    .line 52
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_1
    new-instance v1, Ls3/d;

    .line 57
    .line 58
    iget-object v2, p0, Lu3/d;->c:Ls3/a;

    .line 59
    .line 60
    invoke-direct {v1, v2}, Ls3/d;-><init>(Ls3/a;)V

    .line 61
    .line 62
    .line 63
    sget-object v2, Landroidx/lifecycle/e0;->b:Landroidx/lifecycle/e0$f;

    .line 64
    .line 65
    iget-object v3, v1, Ls3/a;->a:Ljava/util/LinkedHashMap;

    .line 66
    .line 67
    invoke-interface {v3, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    iget-object v2, p0, Lu3/d;->b:Landroidx/lifecycle/e0$c;

    .line 71
    .line 72
    const-string v3, "factory"

    .line 73
    .line 74
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    .line 76
    .line 77
    :try_start_1
    invoke-interface {v2, p2, v1}, Landroidx/lifecycle/e0$c;->c(Lvi/d;Ls3/d;)Landroidx/lifecycle/b0;

    .line 78
    .line 79
    .line 80
    move-result-object p2
    :try_end_1
    .catch Ljava/lang/AbstractMethodError; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    :goto_1
    move-object v1, p2

    .line 82
    goto :goto_2

    .line 83
    :catch_0
    :try_start_2
    invoke-static {p2}, Lni/a;->h(Lvi/d;)Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-interface {v2, v3, v1}, Landroidx/lifecycle/e0$c;->b(Ljava/lang/Class;Ls3/d;)Landroidx/lifecycle/b0;

    .line 88
    .line 89
    .line 90
    move-result-object p2
    :try_end_2
    .catch Ljava/lang/AbstractMethodError; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 91
    goto :goto_1

    .line 92
    :catch_1
    :try_start_3
    invoke-static {p2}, Lni/a;->h(Lvi/d;)Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-interface {v2, p2}, Landroidx/lifecycle/e0$c;->a(Ljava/lang/Class;)Landroidx/lifecycle/b0;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    goto :goto_1

    .line 101
    :goto_2
    iget-object p0, p0, Lu3/d;->a:Landroidx/lifecycle/f0;

    .line 102
    .line 103
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    const-string p2, "viewModel"

    .line 107
    .line 108
    invoke-static {v1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    iget-object p0, p0, Landroidx/lifecycle/f0;->a:Ljava/util/LinkedHashMap;

    .line 112
    .line 113
    invoke-interface {p0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    check-cast p0, Landroidx/lifecycle/b0;

    .line 118
    .line 119
    if-eqz p0, :cond_2

    .line 120
    .line 121
    invoke-virtual {p0}, Landroidx/lifecycle/b0;->clear$lifecycle_viewmodel()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 122
    .line 123
    .line 124
    :cond_2
    :goto_3
    monitor-exit v0

    .line 125
    return-object v1

    .line 126
    :goto_4
    monitor-exit v0

    .line 127
    throw p0
.end method
