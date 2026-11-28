.class public final LN5/Z;
.super LM5/D;
.source "MusicApp"


# static fields
.field public static k:LN5/Z;

.field public static l:LN5/Z;

.field public static final m:Ljava/lang/Object;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroidx/work/a;

.field public final c:Landroidx/work/impl/WorkDatabase;

.field public final d:LV5/b;

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LN5/r;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LN5/p;

.field public final g:Landroidx/work/impl/utils/k;

.field public h:Z

.field public i:Landroid/content/BroadcastReceiver$PendingResult;

.field public final j:LS5/p;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "WorkManagerImpl"

    .line 2
    .line 3
    invoke-static {v0}, LM5/r;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    sput-object v0, LN5/Z;->k:LN5/Z;

    .line 8
    .line 9
    sput-object v0, LN5/Z;->l:LN5/Z;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v0, LN5/Z;->m:Ljava/lang/Object;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/a;LV5/b;Landroidx/work/impl/WorkDatabase;Ljava/util/List;LN5/p;LS5/p;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/work/a;",
            "LV5/b;",
            "Landroidx/work/impl/WorkDatabase;",
            "Ljava/util/List<",
            "LN5/r;",
            ">;",
            "LN5/p;",
            "LS5/p;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LN5/Z;->h:Z

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->isDeviceProtectedStorage()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    new-instance v0, LM5/r$a;

    .line 18
    .line 19
    iget v1, p2, Landroidx/work/a;->h:I

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    sget-object v1, LM5/r;->a:Ljava/lang/Object;

    .line 25
    .line 26
    monitor-enter v1

    .line 27
    :try_start_0
    sget-object v2, LM5/r;->b:LM5/r$a;

    .line 28
    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    sput-object v0, LM5/r;->b:LM5/r$a;

    .line 32
    .line 33
    :cond_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    iput-object p1, p0, LN5/Z;->a:Landroid/content/Context;

    .line 35
    .line 36
    iput-object p3, p0, LN5/Z;->d:LV5/b;

    .line 37
    .line 38
    iput-object p4, p0, LN5/Z;->c:Landroidx/work/impl/WorkDatabase;

    .line 39
    .line 40
    iput-object p6, p0, LN5/Z;->f:LN5/p;

    .line 41
    .line 42
    iput-object p7, p0, LN5/Z;->j:LS5/p;

    .line 43
    .line 44
    iput-object p2, p0, LN5/Z;->b:Landroidx/work/a;

    .line 45
    .line 46
    iput-object p5, p0, LN5/Z;->e:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {p3}, LV5/b;->a()LNj/C;

    .line 49
    .line 50
    .line 51
    move-result-object p7

    .line 52
    const-string v0, "getTaskCoroutineDispatcher(...)"

    .line 53
    .line 54
    invoke-static {p7, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p7}, LNj/H;->a(Lei/e;)LUj/d;

    .line 58
    .line 59
    .line 60
    move-result-object p7

    .line 61
    new-instance v0, Landroidx/work/impl/utils/k;

    .line 62
    .line 63
    invoke-direct {v0, p4}, Landroidx/work/impl/utils/k;-><init>(Landroidx/work/impl/WorkDatabase;)V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, LN5/Z;->g:Landroidx/work/impl/utils/k;

    .line 67
    .line 68
    invoke-interface {p3}, LV5/b;->b()Landroidx/work/impl/utils/m;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sget v1, LN5/u;->a:I

    .line 73
    .line 74
    new-instance v1, LN5/s;

    .line 75
    .line 76
    invoke-direct {v1, v0, p5, p2, p4}, LN5/s;-><init>(LV5/a;Ljava/util/List;Landroidx/work/a;Landroidx/work/impl/WorkDatabase;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p6, v1}, LN5/p;->a(LN5/b;)V

    .line 80
    .line 81
    .line 82
    new-instance p5, Landroidx/work/impl/utils/ForceStopRunnable;

    .line 83
    .line 84
    invoke-direct {p5, p1, p0}, Landroidx/work/impl/utils/ForceStopRunnable;-><init>(Landroid/content/Context;LN5/Z;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p3, p5}, LV5/b;->c(Ljava/lang/Runnable;)V

    .line 88
    .line 89
    .line 90
    sget p0, LN5/A;->b:I

    .line 91
    .line 92
    invoke-static {p1, p2}, Landroidx/work/impl/utils/l;->a(Landroid/content/Context;Landroidx/work/a;)Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    if-eqz p0, :cond_1

    .line 97
    .line 98
    invoke-virtual {p4}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-interface {p0}, LU5/A;->r()Lf5/f;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    new-instance p2, LN5/y;

    .line 107
    .line 108
    const/4 p3, 0x4

    .line 109
    const/4 p4, 0x0

    .line 110
    invoke-direct {p2, p3, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 111
    .line 112
    .line 113
    new-instance p3, LQj/C;

    .line 114
    .line 115
    invoke-direct {p3, p0, p2}, LQj/C;-><init>(LQj/g;Loi/r;)V

    .line 116
    .line 117
    .line 118
    const/4 p0, -0x1

    .line 119
    invoke-static {p3, p0}, Lcom/apple/android/music/library3/Q0;->g(LQj/g;I)LQj/g;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-static {p0}, Lcom/apple/android/music/library3/Q0;->o(LQj/g;)LQj/g;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    new-instance p2, LN5/z;

    .line 128
    .line 129
    invoke-direct {p2, p1, p4}, LN5/z;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 130
    .line 131
    .line 132
    new-instance p1, LQj/b0;

    .line 133
    .line 134
    invoke-direct {p1, p0, p2}, LQj/b0;-><init>(LQj/g;Loi/p;)V

    .line 135
    .line 136
    .line 137
    invoke-static {p1, p7}, Lcom/apple/android/music/library3/Q0;->B(LQj/g;LNj/G;)LNj/J0;

    .line 138
    .line 139
    .line 140
    :cond_1
    return-void

    .line 141
    :catchall_0
    move-exception p0

    .line 142
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 143
    throw p0

    .line 144
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 145
    .line 146
    const-string p1, "Cannot initialize WorkManager in direct boot mode"

    .line 147
    .line 148
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p0
.end method

.method public static e()LN5/Z;
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, LN5/Z;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LN5/Z;->k:LN5/Z;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-object v1

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v1, LN5/Z;->l:LN5/Z;

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-object v1

    .line 16
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v1
.end method

.method public static f(Landroid/content/Context;)LN5/Z;
    .locals 2

    .line 1
    sget-object v0, LN5/Z;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, LN5/Z;->e()LN5/Z;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    instance-of v1, p0, Landroidx/work/a$b;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    move-object v1, p0

    .line 19
    check-cast v1, Landroidx/work/a$b;

    .line 20
    .line 21
    invoke-interface {v1}, Landroidx/work/a$b;->a()Landroidx/work/a;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {p0, v1}, LN5/Z;->g(Landroid/content/Context;Landroidx/work/a;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    const-string v1, "WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider."

    .line 38
    .line 39
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :cond_1
    :goto_0
    monitor-exit v0

    .line 44
    return-object v1

    .line 45
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p0
.end method

.method public static g(Landroid/content/Context;Landroidx/work/a;)V
    .locals 3

    .line 1
    sget-object v0, LN5/Z;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LN5/Z;->k:LN5/Z;

    .line 5
    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    sget-object v2, LN5/Z;->l:LN5/Z;

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string p1, "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    if-nez v1, :cond_3

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    sget-object v1, LN5/Z;->l:LN5/Z;

    .line 30
    .line 31
    if-nez v1, :cond_2

    .line 32
    .line 33
    invoke-static {p0, p1}, LN5/b0;->d(Landroid/content/Context;Landroidx/work/a;)LN5/Z;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    sput-object p0, LN5/Z;->l:LN5/Z;

    .line 38
    .line 39
    :cond_2
    sget-object p0, LN5/Z;->l:LN5/Z;

    .line 40
    .line 41
    sput-object p0, LN5/Z;->k:LN5/Z;

    .line 42
    .line 43
    :cond_3
    monitor-exit v0

    .line 44
    return-void

    .line 45
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p0
.end method


# virtual methods
.method public final b(Ljava/lang/String;LM5/j;Ljava/util/List;)LM5/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LM5/j;",
            "Ljava/util/List<",
            "LM5/u;",
            ">;)",
            "LM5/v;"
        }
    .end annotation

    .line 1
    new-instance v0, LN5/C;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LN5/C;-><init>(LN5/Z;Ljava/lang/String;LM5/j;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LN5/C;->h1()LM5/v;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final c(Ljava/lang/String;)LM5/w;
    .locals 5

    .line 1
    iget-object v0, p0, LN5/Z;->b:Landroidx/work/a;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/work/a;->m:LM5/c;

    .line 4
    .line 5
    const-string v1, "CancelWorkByTag_"

    .line 6
    .line 7
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, LN5/Z;->d:LV5/b;

    .line 12
    .line 13
    invoke-interface {v2}, LV5/b;->b()Landroidx/work/impl/utils/m;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-string v3, "getSerialTaskExecutor(...)"

    .line 18
    .line 19
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Landroidx/work/impl/utils/b;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-direct {v3, p0, v4, p1}, Landroidx/work/impl/utils/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0, v1, v2, v3}, LM5/z;->a(LM5/c;Ljava/lang/String;LV5/a;Loi/a;)LM5/w;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public final d(Ljava/lang/String;LM5/i;LM5/B;)LM5/v;
    .locals 4

    .line 1
    sget-object v0, LM5/i;->UPDATE:LM5/i;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    const-string p2, "name"

    .line 6
    .line 7
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p2, "workRequest"

    .line 11
    .line 12
    invoke-static {p3, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, LN5/Z;->b:Landroidx/work/a;

    .line 16
    .line 17
    iget-object p2, p2, Landroidx/work/a;->m:LM5/c;

    .line 18
    .line 19
    const-string v0, "enqueueUniquePeriodic_"

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, LN5/Z;->d:LV5/b;

    .line 26
    .line 27
    invoke-interface {v1}, LV5/b;->b()Landroidx/work/impl/utils/m;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const-string v2, "getSerialTaskExecutor(...)"

    .line 32
    .line 33
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance v2, LN5/e0;

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-direct {v2, p0, p1, p3, v3}, LN5/e0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    invoke-static {p2, v0, v1, v2}, LM5/z;->a(LM5/c;Ljava/lang/String;LV5/a;Loi/a;)LM5/w;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_0
    sget-object v0, LM5/i;->KEEP:LM5/i;

    .line 48
    .line 49
    if-ne p2, v0, :cond_1

    .line 50
    .line 51
    sget-object p2, LM5/j;->KEEP:LM5/j;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    sget-object p2, LM5/j;->REPLACE:LM5/j;

    .line 55
    .line 56
    :goto_0
    new-instance v0, LN5/C;

    .line 57
    .line 58
    invoke-static {p3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    invoke-direct {v0, p0, p1, p2, p3}, LN5/C;-><init>(LN5/Z;Ljava/lang/String;LM5/j;Ljava/util/List;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, LN5/C;->h1()LM5/v;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method public final h()V
    .locals 2

    .line 1
    sget-object v0, LN5/Z;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, LN5/Z;->h:Z

    .line 6
    .line 7
    iget-object v1, p0, LN5/Z;->i:Landroid/content/BroadcastReceiver$PendingResult;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iput-object v1, p0, LN5/Z;->i:Landroid/content/BroadcastReceiver$PendingResult;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p0
.end method

.method public final i()V
    .locals 4

    .line 1
    iget-object v0, p0, LN5/Z;->b:Landroidx/work/a;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/work/a;->m:LM5/c;

    .line 4
    .line 5
    const-string v1, "ReschedulingWork"

    .line 6
    .line 7
    new-instance v2, LN5/Y;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v2, p0, v3}, LN5/Y;-><init>(Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    const-string p0, "<this>"

    .line 14
    .line 15
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Landroid/os/Trace;->isEnabled()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    :try_start_0
    invoke-static {v1}, Lu5/a;->b(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {v2}, LN5/Y;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 40
    .line 41
    .line 42
    :cond_2
    throw v0
.end method
