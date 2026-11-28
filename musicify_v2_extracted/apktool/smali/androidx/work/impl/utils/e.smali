.class public final Landroidx/work/impl/utils/e;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroidx/work/impl/WorkDatabase;Landroidx/work/a;LN5/C;)V
    .locals 5

    .line 1
    const-string v0, "workDatabase"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "configuration"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "continuation"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    filled-new-array {p2}, [LN5/C;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-static {p2}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const/4 v0, 0x0

    .line 25
    move v1, v0

    .line 26
    :goto_0
    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_4

    .line 31
    .line 32
    invoke-static {p2}, Lbi/s;->M(Ljava/util/List;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, LN5/C;

    .line 37
    .line 38
    iget-object v2, v2, LN5/C;->e:Ljava/util/List;

    .line 39
    .line 40
    const-string v3, "getWork(...)"

    .line 41
    .line 42
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    check-cast v2, Ljava/lang/Iterable;

    .line 46
    .line 47
    instance-of v3, v2, Ljava/util/Collection;

    .line 48
    .line 49
    if-eqz v3, :cond_0

    .line 50
    .line 51
    move-object v3, v2

    .line 52
    check-cast v3, Ljava/util/Collection;

    .line 53
    .line 54
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_0

    .line 59
    .line 60
    move v3, v0

    .line 61
    goto :goto_2

    .line 62
    :cond_0
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    move v3, v0

    .line 67
    :cond_1
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_3

    .line 72
    .line 73
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, LM5/E;

    .line 78
    .line 79
    iget-object v4, v4, LM5/E;->b:LU5/z;

    .line 80
    .line 81
    iget-object v4, v4, LU5/z;->j:LM5/e;

    .line 82
    .line 83
    invoke-virtual {v4}, LM5/e;->a()Z

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-eqz v4, :cond_1

    .line 88
    .line 89
    add-int/lit8 v3, v3, 0x1

    .line 90
    .line 91
    if-ltz v3, :cond_2

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_2
    invoke-static {}, Lbi/o;->y()V

    .line 95
    .line 96
    .line 97
    const/4 p0, 0x0

    .line 98
    throw p0

    .line 99
    :cond_3
    :goto_2
    add-int/2addr v1, v3

    .line 100
    goto :goto_0

    .line 101
    :cond_4
    if-nez v1, :cond_5

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_5
    invoke-virtual {p0}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-interface {p0}, LU5/A;->B()I

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    add-int p2, p0, v1

    .line 113
    .line 114
    iget p1, p1, Landroidx/work/a;->j:I

    .line 115
    .line 116
    if-gt p2, p1, :cond_6

    .line 117
    .line 118
    :goto_3
    return-void

    .line 119
    :cond_6
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 120
    .line 121
    const-string v0, "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: "

    .line 122
    .line 123
    const-string v2, ";\nalready enqueued count: "

    .line 124
    .line 125
    const-string v3, ";\ncurrent enqueue operation count: "

    .line 126
    .line 127
    invoke-static {v0, p1, v2, p0, v3}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    const-string p1, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."

    .line 132
    .line 133
    invoke-static {v1, p1, p0}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    throw p2
.end method

.method public static final b(Ljava/util/List;LU5/z;)LU5/z;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LN5/r;",
            ">;",
            "LU5/z;",
            ")",
            "LU5/z;"
        }
    .end annotation

    .line 1
    const-string v1, "schedulers"

    .line 2
    .line 3
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "workSpec"

    .line 7
    .line 8
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p1, LU5/z;->e:Landroidx/work/b;

    .line 12
    .line 13
    const-string v2, "androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME"

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroidx/work/b;->a(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget-object v3, p1, LU5/z;->e:Landroidx/work/b;

    .line 20
    .line 21
    const-string v4, "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME"

    .line 22
    .line 23
    invoke-virtual {v3, v4}, Landroidx/work/b;->a(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iget-object v4, p1, LU5/z;->e:Landroidx/work/b;

    .line 28
    .line 29
    const-string v5, "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME"

    .line 30
    .line 31
    invoke-virtual {v4, v5}, Landroidx/work/b;->a(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    new-instance v1, Landroidx/work/b$a;

    .line 42
    .line 43
    invoke-direct {v1}, Landroidx/work/b$a;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object v3, p1, LU5/z;->e:Landroidx/work/b;

    .line 47
    .line 48
    const-string v4, "data"

    .line 49
    .line 50
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iget-object v3, v3, Landroidx/work/b;->a:Ljava/util/HashMap;

    .line 54
    .line 55
    invoke-virtual {v1, v3}, Landroidx/work/b$a;->b(Ljava/util/HashMap;)V

    .line 56
    .line 57
    .line 58
    iget-object v3, p1, LU5/z;->c:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v1, v1, Landroidx/work/b$a;->a:Ljava/util/LinkedHashMap;

    .line 61
    .line 62
    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    new-instance v4, Landroidx/work/b;

    .line 66
    .line 67
    invoke-direct {v4, v1}, Landroidx/work/b;-><init>(Ljava/util/LinkedHashMap;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v4}, Landroidx/work/b$b;->c(Landroidx/work/b;)[B

    .line 71
    .line 72
    .line 73
    const/4 v12, 0x0

    .line 74
    const v13, 0x1ffffeb

    .line 75
    .line 76
    .line 77
    const/4 v1, 0x0

    .line 78
    const/4 v2, 0x0

    .line 79
    const-string v3, "androidx.work.multiprocess.RemoteListenableDelegatingWorker"

    .line 80
    .line 81
    const/4 v5, 0x0

    .line 82
    const-wide/16 v6, 0x0

    .line 83
    .line 84
    const/4 v8, 0x0

    .line 85
    const/4 v9, 0x0

    .line 86
    const-wide/16 v10, 0x0

    .line 87
    .line 88
    move-object v0, p1

    .line 89
    invoke-static/range {v0 .. v13}, LU5/z;->b(LU5/z;Ljava/lang/String;LM5/C$b;Ljava/lang/String;Landroidx/work/b;IJIIJII)LU5/z;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    return-object v0

    .line 94
    :cond_0
    return-object p1
.end method
