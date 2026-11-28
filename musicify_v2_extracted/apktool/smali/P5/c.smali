.class public final LP5/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LN5/r;


# static fields
.field public static final synthetic f:I


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroid/app/job/JobScheduler;

.field public final c:LP5/b;

.field public final d:Landroidx/work/impl/WorkDatabase;

.field public final e:Landroidx/work/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "SystemJobScheduler"

    .line 2
    .line 3
    invoke-static {v0}, LM5/r;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;Landroidx/work/a;)V
    .locals 4

    .line 1
    invoke-static {p1}, LP5/a;->a(Landroid/content/Context;)Landroid/app/job/JobScheduler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LP5/b;

    .line 6
    .line 7
    iget-object v2, p3, Landroidx/work/a;->d:LC4/f;

    .line 8
    .line 9
    iget-boolean v3, p3, Landroidx/work/a;->l:Z

    .line 10
    .line 11
    invoke-direct {v1, p1, v2, v3}, LP5/b;-><init>(Landroid/content/Context;LC4/f;Z)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, LP5/c;->a:Landroid/content/Context;

    .line 18
    .line 19
    iput-object v0, p0, LP5/c;->b:Landroid/app/job/JobScheduler;

    .line 20
    .line 21
    iput-object v1, p0, LP5/c;->c:LP5/b;

    .line 22
    .line 23
    iput-object p2, p0, LP5/c;->d:Landroidx/work/impl/WorkDatabase;

    .line 24
    .line 25
    iput-object p3, p0, LP5/c;->e:Landroidx/work/a;

    .line 26
    .line 27
    return-void
.end method

.method public static c(Landroid/app/job/JobScheduler;I)V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Landroid/app/job/JobScheduler;->cancel(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catchall_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-string v1, "Exception while trying to cancel job (%d)"

    .line 22
    .line 23
    invoke-static {v0, v1, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static d(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;
    .locals 3

    .line 1
    sget v0, LP5/a;->a:I

    .line 2
    .line 3
    const-string v0, "<this>"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    :try_start_0
    invoke-virtual {p1}, Landroid/app/job/JobScheduler;->getAllPendingJobs()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v1, "getAllPendingJobs(...)"

    .line 14
    .line 15
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-object p1, v0

    .line 27
    :goto_0
    if-nez p1, :cond_0

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    new-instance v1, Landroid/content/ComponentName;

    .line 40
    .line 41
    const-class v2, Landroidx/work/impl/background/systemjob/SystemJobService;

    .line 42
    .line 43
    invoke-direct {v1, p0, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    :cond_1
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Landroid/app/job/JobInfo;

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/app/job/JobInfo;->getService()Landroid/content/ComponentName;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v1, v2}, Landroid/content/ComponentName;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_1

    .line 71
    .line 72
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    return-object v0
.end method

.method public static f(Landroid/app/job/JobInfo;)LU5/r;
    .locals 3

    .line 1
    const-string v0, "EXTRA_WORK_SPEC_ID"

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/job/JobInfo;->getExtras()Landroid/os/PersistableBundle;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const-string v1, "EXTRA_WORK_SPEC_GENERATION"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {p0, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    new-instance v2, LU5/r;

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-direct {v2, p0, v1}, LU5/r;-><init>(Ljava/lang/String;I)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    return-object v2

    .line 32
    :catch_0
    :cond_0
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 5

    .line 1
    iget-object v0, p0, LP5/c;->a:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, LP5/c;->b:Landroid/app/job/JobScheduler;

    .line 4
    .line 5
    invoke-static {v0, v1}, LP5/c;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 14
    .line 15
    const/4 v3, 0x2

    .line 16
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_2

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Landroid/app/job/JobInfo;

    .line 34
    .line 35
    invoke-static {v3}, LP5/c;->f(Landroid/app/job/JobInfo;)LU5/r;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    iget-object v4, v4, LU5/r;->a:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_1

    .line 48
    .line 49
    invoke-virtual {v3}, Landroid/app/job/JobInfo;->getId()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    move-object v0, v2

    .line 62
    :goto_1
    if-eqz v0, :cond_4

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-nez v2, :cond_4

    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_3

    .line 79
    .line 80
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Ljava/lang/Integer;

    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-static {v1, v2}, LP5/c;->c(Landroid/app/job/JobScheduler;I)V

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_3
    iget-object p0, p0, LP5/c;->d:Landroidx/work/impl/WorkDatabase;

    .line 95
    .line 96
    invoke-virtual {p0}, Landroidx/work/impl/WorkDatabase;->d()LU5/n;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-interface {p0, p1}, LU5/n;->e(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    :cond_4
    return-void
.end method

.method public final varargs b([LU5/z;)V
    .locals 10

    .line 1
    iget-object v0, p0, LP5/c;->e:Landroidx/work/a;

    .line 2
    .line 3
    new-instance v1, LB5/c;

    .line 4
    .line 5
    iget-object v2, p0, LP5/c;->d:Landroidx/work/impl/WorkDatabase;

    .line 6
    .line 7
    invoke-direct {v1, v2}, LB5/c;-><init>(Landroidx/work/impl/WorkDatabase;)V

    .line 8
    .line 9
    .line 10
    array-length v3, p1

    .line 11
    const/4 v4, 0x0

    .line 12
    :goto_0
    if-ge v4, v3, :cond_4

    .line 13
    .line 14
    aget-object v5, p1, v4

    .line 15
    .line 16
    invoke-virtual {v2}, Landroidx/room/w;->beginTransaction()V

    .line 17
    .line 18
    .line 19
    :try_start_0
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    iget-object v7, v5, LU5/z;->a:Ljava/lang/String;

    .line 24
    .line 25
    invoke-interface {v6, v7}, LU5/A;->i(Ljava/lang/String;)LU5/z;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    if-nez v6, :cond_0

    .line 30
    .line 31
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Landroidx/room/w;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    .line 41
    :goto_1
    invoke-virtual {v2}, Landroidx/room/w;->endTransaction()V

    .line 42
    .line 43
    .line 44
    goto :goto_3

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    goto :goto_4

    .line 47
    :cond_0
    :try_start_1
    iget-object v6, v6, LU5/z;->b:LM5/C$b;

    .line 48
    .line 49
    sget-object v7, LM5/C$b;->ENQUEUED:LM5/C$b;

    .line 50
    .line 51
    if-eq v6, v7, :cond_1

    .line 52
    .line 53
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Landroidx/room/w;->setTransactionSuccessful()V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    invoke-static {v5}, LGj/f;->j(LU5/z;)LU5/r;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->d()LU5/n;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    invoke-interface {v7, v6}, LU5/n;->b(LU5/r;)LU5/m;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    if-eqz v7, :cond_2

    .line 77
    .line 78
    iget v8, v7, LU5/m;->c:I

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    iget v8, v0, Landroidx/work/a;->i:I

    .line 85
    .line 86
    new-instance v9, Landroidx/work/impl/utils/f;

    .line 87
    .line 88
    invoke-direct {v9, v1, v8}, Landroidx/work/impl/utils/f;-><init>(LB5/c;I)V

    .line 89
    .line 90
    .line 91
    iget-object v8, v1, LB5/c;->b:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v8, Landroidx/work/impl/WorkDatabase;

    .line 94
    .line 95
    invoke-virtual {v8, v9}, Landroidx/room/w;->runInTransaction(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    const-string v9, "runInTransaction(...)"

    .line 100
    .line 101
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    check-cast v8, Ljava/lang/Number;

    .line 105
    .line 106
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    :goto_2
    if-nez v7, :cond_3

    .line 111
    .line 112
    new-instance v7, LU5/m;

    .line 113
    .line 114
    iget-object v9, v6, LU5/r;->a:Ljava/lang/String;

    .line 115
    .line 116
    iget v6, v6, LU5/r;->b:I

    .line 117
    .line 118
    invoke-direct {v7, v9, v6, v8}, LU5/m;-><init>(Ljava/lang/String;II)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->d()LU5/n;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    invoke-interface {v6, v7}, LU5/n;->c(LU5/m;)V

    .line 126
    .line 127
    .line 128
    :cond_3
    invoke-virtual {p0, v5, v8}, LP5/c;->g(LU5/z;I)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2}, Landroidx/room/w;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 136
    .line 137
    goto :goto_0

    .line 138
    :goto_4
    invoke-virtual {v2}, Landroidx/room/w;->endTransaction()V

    .line 139
    .line 140
    .line 141
    throw p0

    .line 142
    :cond_4
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final g(LU5/z;I)V
    .locals 10

    .line 1
    iget-object v0, p0, LP5/c;->c:LP5/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p1, LU5/z;->j:LM5/e;

    .line 7
    .line 8
    new-instance v2, Landroid/os/PersistableBundle;

    .line 9
    .line 10
    invoke-direct {v2}, Landroid/os/PersistableBundle;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v3, "EXTRA_WORK_SPEC_ID"

    .line 14
    .line 15
    iget-object v4, p1, LU5/z;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v3, "EXTRA_WORK_SPEC_GENERATION"

    .line 21
    .line 22
    iget v4, p1, LU5/z;->t:I

    .line 23
    .line 24
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    const-string v3, "EXTRA_IS_PERIODIC"

    .line 28
    .line 29
    invoke-virtual {p1}, LU5/z;->c()Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 34
    .line 35
    .line 36
    new-instance v3, Landroid/app/job/JobInfo$Builder;

    .line 37
    .line 38
    iget-object v4, v0, LP5/b;->a:Landroid/content/ComponentName;

    .line 39
    .line 40
    invoke-direct {v3, p2, v4}, Landroid/app/job/JobInfo$Builder;-><init>(ILandroid/content/ComponentName;)V

    .line 41
    .line 42
    .line 43
    iget-boolean v4, v1, LM5/e;->c:Z

    .line 44
    .line 45
    invoke-virtual {v3, v4}, Landroid/app/job/JobInfo$Builder;->setRequiresCharging(Z)Landroid/app/job/JobInfo$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    iget-boolean v4, v1, LM5/e;->d:Z

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Landroid/app/job/JobInfo$Builder;->setRequiresDeviceIdle(Z)Landroid/app/job/JobInfo$Builder;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3, v2}, Landroid/app/job/JobInfo$Builder;->setExtras(Landroid/os/PersistableBundle;)Landroid/app/job/JobInfo$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    iget-object v3, v1, LM5/e;->b:Landroidx/work/impl/utils/h;

    .line 60
    .line 61
    iget-object v3, v3, Landroidx/work/impl/utils/h;->a:Landroid/net/NetworkRequest;

    .line 62
    .line 63
    const/4 v5, 0x0

    .line 64
    const/4 v6, 0x1

    .line 65
    if-eqz v3, :cond_0

    .line 66
    .line 67
    const-string v7, "builder"

    .line 68
    .line 69
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, v3}, Landroid/app/job/JobInfo$Builder;->setRequiredNetwork(Landroid/net/NetworkRequest;)Landroid/app/job/JobInfo$Builder;

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_0
    sget-object v3, LM5/s;->TEMPORARILY_UNMETERED:LM5/s;

    .line 77
    .line 78
    iget-object v7, v1, LM5/e;->a:LM5/s;

    .line 79
    .line 80
    if-ne v7, v3, :cond_1

    .line 81
    .line 82
    new-instance v3, Landroid/net/NetworkRequest$Builder;

    .line 83
    .line 84
    invoke-direct {v3}, Landroid/net/NetworkRequest$Builder;-><init>()V

    .line 85
    .line 86
    .line 87
    const/16 v7, 0x19

    .line 88
    .line 89
    invoke-virtual {v3, v7}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {v3}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-virtual {v2, v3}, Landroid/app/job/JobInfo$Builder;->setRequiredNetwork(Landroid/net/NetworkRequest;)Landroid/app/job/JobInfo$Builder;

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    sget-object v3, LP5/b$a;->a:[I

    .line 102
    .line 103
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    aget v3, v3, v8

    .line 108
    .line 109
    if-eq v3, v6, :cond_4

    .line 110
    .line 111
    const/4 v8, 0x2

    .line 112
    if-eq v3, v8, :cond_2

    .line 113
    .line 114
    const/4 v9, 0x3

    .line 115
    if-eq v3, v9, :cond_5

    .line 116
    .line 117
    const/4 v8, 0x4

    .line 118
    if-eq v3, v8, :cond_3

    .line 119
    .line 120
    const/4 v9, 0x5

    .line 121
    if-eq v3, v9, :cond_5

    .line 122
    .line 123
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    :cond_2
    move v8, v6

    .line 134
    goto :goto_0

    .line 135
    :cond_3
    move v8, v9

    .line 136
    goto :goto_0

    .line 137
    :cond_4
    move v8, v5

    .line 138
    :cond_5
    :goto_0
    invoke-virtual {v2, v8}, Landroid/app/job/JobInfo$Builder;->setRequiredNetworkType(I)Landroid/app/job/JobInfo$Builder;

    .line 139
    .line 140
    .line 141
    :goto_1
    if-nez v4, :cond_7

    .line 142
    .line 143
    iget-object v3, p1, LU5/z;->l:LM5/a;

    .line 144
    .line 145
    sget-object v4, LM5/a;->LINEAR:LM5/a;

    .line 146
    .line 147
    if-ne v3, v4, :cond_6

    .line 148
    .line 149
    move v3, v5

    .line 150
    goto :goto_2

    .line 151
    :cond_6
    move v3, v6

    .line 152
    :goto_2
    iget-wide v7, p1, LU5/z;->m:J

    .line 153
    .line 154
    invoke-virtual {v2, v7, v8, v3}, Landroid/app/job/JobInfo$Builder;->setBackoffCriteria(JI)Landroid/app/job/JobInfo$Builder;

    .line 155
    .line 156
    .line 157
    :cond_7
    invoke-virtual {p1}, LU5/z;->a()J

    .line 158
    .line 159
    .line 160
    move-result-wide v3

    .line 161
    iget-object v7, v0, LP5/b;->b:LC4/f;

    .line 162
    .line 163
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 167
    .line 168
    .line 169
    move-result-wide v7

    .line 170
    sub-long/2addr v3, v7

    .line 171
    const-wide/16 v7, 0x0

    .line 172
    .line 173
    invoke-static {v3, v4, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 174
    .line 175
    .line 176
    move-result-wide v3

    .line 177
    cmp-long v7, v3, v7

    .line 178
    .line 179
    if-lez v7, :cond_8

    .line 180
    .line 181
    invoke-virtual {v2, v3, v4}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    .line 182
    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_8
    iget-boolean v3, p1, LU5/z;->q:Z

    .line 186
    .line 187
    if-nez v3, :cond_9

    .line 188
    .line 189
    iget-boolean v0, v0, LP5/b;->c:Z

    .line 190
    .line 191
    if-eqz v0, :cond_9

    .line 192
    .line 193
    invoke-virtual {v2, v6}, Landroid/app/job/JobInfo$Builder;->setImportantWhileForeground(Z)Landroid/app/job/JobInfo$Builder;

    .line 194
    .line 195
    .line 196
    :cond_9
    :goto_3
    invoke-virtual {v1}, LM5/e;->a()Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-eqz v0, :cond_b

    .line 201
    .line 202
    iget-object v0, v1, LM5/e;->i:Ljava/util/Set;

    .line 203
    .line 204
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 209
    .line 210
    .line 211
    move-result v3

    .line 212
    if-eqz v3, :cond_a

    .line 213
    .line 214
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    check-cast v3, LM5/e$a;

    .line 219
    .line 220
    iget-boolean v4, v3, LM5/e$a;->b:Z

    .line 221
    .line 222
    new-instance v8, Landroid/app/job/JobInfo$TriggerContentUri;

    .line 223
    .line 224
    iget-object v3, v3, LM5/e$a;->a:Landroid/net/Uri;

    .line 225
    .line 226
    invoke-direct {v8, v3, v4}, Landroid/app/job/JobInfo$TriggerContentUri;-><init>(Landroid/net/Uri;I)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v2, v8}, Landroid/app/job/JobInfo$Builder;->addTriggerContentUri(Landroid/app/job/JobInfo$TriggerContentUri;)Landroid/app/job/JobInfo$Builder;

    .line 230
    .line 231
    .line 232
    goto :goto_4

    .line 233
    :cond_a
    iget-wide v3, v1, LM5/e;->g:J

    .line 234
    .line 235
    invoke-virtual {v2, v3, v4}, Landroid/app/job/JobInfo$Builder;->setTriggerContentUpdateDelay(J)Landroid/app/job/JobInfo$Builder;

    .line 236
    .line 237
    .line 238
    iget-wide v3, v1, LM5/e;->h:J

    .line 239
    .line 240
    invoke-virtual {v2, v3, v4}, Landroid/app/job/JobInfo$Builder;->setTriggerContentMaxDelay(J)Landroid/app/job/JobInfo$Builder;

    .line 241
    .line 242
    .line 243
    :cond_b
    invoke-virtual {v2, v5}, Landroid/app/job/JobInfo$Builder;->setPersisted(Z)Landroid/app/job/JobInfo$Builder;

    .line 244
    .line 245
    .line 246
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 247
    .line 248
    iget-boolean v3, v1, LM5/e;->e:Z

    .line 249
    .line 250
    invoke-virtual {v2, v3}, Landroid/app/job/JobInfo$Builder;->setRequiresBatteryNotLow(Z)Landroid/app/job/JobInfo$Builder;

    .line 251
    .line 252
    .line 253
    iget-boolean v1, v1, LM5/e;->f:Z

    .line 254
    .line 255
    invoke-virtual {v2, v1}, Landroid/app/job/JobInfo$Builder;->setRequiresStorageNotLow(Z)Landroid/app/job/JobInfo$Builder;

    .line 256
    .line 257
    .line 258
    iget v1, p1, LU5/z;->k:I

    .line 259
    .line 260
    if-lez v1, :cond_c

    .line 261
    .line 262
    move v1, v6

    .line 263
    goto :goto_5

    .line 264
    :cond_c
    move v1, v5

    .line 265
    :goto_5
    if-lez v7, :cond_d

    .line 266
    .line 267
    goto :goto_6

    .line 268
    :cond_d
    move v6, v5

    .line 269
    :goto_6
    const/16 v3, 0x1f

    .line 270
    .line 271
    if-lt v0, v3, :cond_e

    .line 272
    .line 273
    iget-boolean v4, p1, LU5/z;->q:Z

    .line 274
    .line 275
    if-eqz v4, :cond_e

    .line 276
    .line 277
    if-nez v1, :cond_e

    .line 278
    .line 279
    if-nez v6, :cond_e

    .line 280
    .line 281
    invoke-static {v2}, LC3/D;->d(Landroid/app/job/JobInfo$Builder;)V

    .line 282
    .line 283
    .line 284
    :cond_e
    const/16 v1, 0x23

    .line 285
    .line 286
    if-lt v0, v1, :cond_f

    .line 287
    .line 288
    iget-object v0, p1, LU5/z;->x:Ljava/lang/String;

    .line 289
    .line 290
    if-eqz v0, :cond_f

    .line 291
    .line 292
    invoke-static {v2, v0}, LO3/j;->a(Landroid/app/job/JobInfo$Builder;Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    :cond_f
    invoke-virtual {v2}, Landroid/app/job/JobInfo$Builder;->build()Landroid/app/job/JobInfo;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 304
    .line 305
    .line 306
    :try_start_0
    iget-object v1, p0, LP5/c;->b:Landroid/app/job/JobScheduler;

    .line 307
    .line 308
    invoke-virtual {v1, v0}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    if-nez v0, :cond_10

    .line 313
    .line 314
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 319
    .line 320
    .line 321
    iget-boolean v0, p1, LU5/z;->q:Z

    .line 322
    .line 323
    if-eqz v0, :cond_10

    .line 324
    .line 325
    iget-object v0, p1, LU5/z;->r:LM5/A;

    .line 326
    .line 327
    sget-object v1, LM5/A;->RUN_AS_NON_EXPEDITED_WORK_REQUEST:LM5/A;

    .line 328
    .line 329
    if-ne v0, v1, :cond_10

    .line 330
    .line 331
    iput-boolean v5, p1, LU5/z;->q:Z

    .line 332
    .line 333
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 338
    .line 339
    .line 340
    invoke-virtual {p0, p1, p2}, LP5/c;->g(LU5/z;I)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 341
    .line 342
    .line 343
    return-void

    .line 344
    :catch_0
    move-exception v0

    .line 345
    move-object p1, v0

    .line 346
    goto :goto_7

    .line 347
    :catchall_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 348
    .line 349
    .line 350
    move-result-object p0

    .line 351
    invoke-virtual {p1}, LU5/z;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 355
    .line 356
    .line 357
    :cond_10
    return-void

    .line 358
    :goto_7
    sget p2, LP5/a;->a:I

    .line 359
    .line 360
    iget-object p2, p0, LP5/c;->a:Landroid/content/Context;

    .line 361
    .line 362
    const-string v0, "context"

    .line 363
    .line 364
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    iget-object v0, p0, LP5/c;->d:Landroidx/work/impl/WorkDatabase;

    .line 368
    .line 369
    const-string v1, "workDatabase"

    .line 370
    .line 371
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    iget-object p0, p0, LP5/c;->e:Landroidx/work/a;

    .line 375
    .line 376
    const-string v1, "configuration"

    .line 377
    .line 378
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 382
    .line 383
    if-lt v1, v3, :cond_11

    .line 384
    .line 385
    const/16 v2, 0x96

    .line 386
    .line 387
    goto :goto_8

    .line 388
    :cond_11
    const/16 v2, 0x64

    .line 389
    .line 390
    :goto_8
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 391
    .line 392
    .line 393
    move-result-object v0

    .line 394
    invoke-interface {v0}, LU5/A;->f()Ljava/util/List;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 399
    .line 400
    .line 401
    move-result v0

    .line 402
    const/16 v3, 0x22

    .line 403
    .line 404
    const-string v4, "<faulty JobScheduler failed to getPendingJobs>"

    .line 405
    .line 406
    if-lt v1, v3, :cond_16

    .line 407
    .line 408
    invoke-static {p2}, LP5/a;->a(Landroid/content/Context;)Landroid/app/job/JobScheduler;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    const/4 v3, 0x0

    .line 413
    :try_start_1
    invoke-virtual {v1}, Landroid/app/job/JobScheduler;->getAllPendingJobs()Ljava/util/List;

    .line 414
    .line 415
    .line 416
    move-result-object v6

    .line 417
    const-string v7, "getAllPendingJobs(...)"

    .line 418
    .line 419
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 420
    .line 421
    .line 422
    goto :goto_9

    .line 423
    :catchall_1
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 424
    .line 425
    .line 426
    move-result-object v6

    .line 427
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 428
    .line 429
    .line 430
    move-object v6, v3

    .line 431
    :goto_9
    if-eqz v6, :cond_18

    .line 432
    .line 433
    invoke-static {p2, v1}, LP5/c;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    if-eqz v1, :cond_12

    .line 438
    .line 439
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 440
    .line 441
    .line 442
    move-result v4

    .line 443
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 444
    .line 445
    .line 446
    move-result v1

    .line 447
    sub-int/2addr v4, v1

    .line 448
    goto :goto_a

    .line 449
    :cond_12
    move v4, v5

    .line 450
    :goto_a
    if-nez v4, :cond_13

    .line 451
    .line 452
    move-object v1, v3

    .line 453
    goto :goto_b

    .line 454
    :cond_13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 455
    .line 456
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 457
    .line 458
    .line 459
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 460
    .line 461
    .line 462
    const-string v4, " of which are not owned by WorkManager"

    .line 463
    .line 464
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 465
    .line 466
    .line 467
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v1

    .line 471
    :goto_b
    const-string v4, "jobscheduler"

    .line 472
    .line 473
    invoke-virtual {p2, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    move-result-object v4

    .line 477
    const-string v7, "null cannot be cast to non-null type android.app.job.JobScheduler"

    .line 478
    .line 479
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    check-cast v4, Landroid/app/job/JobScheduler;

    .line 483
    .line 484
    invoke-static {p2, v4}, LP5/c;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    .line 485
    .line 486
    .line 487
    move-result-object p2

    .line 488
    if-eqz p2, :cond_14

    .line 489
    .line 490
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 491
    .line 492
    .line 493
    move-result v5

    .line 494
    :cond_14
    if-nez v5, :cond_15

    .line 495
    .line 496
    goto :goto_c

    .line 497
    :cond_15
    new-instance p2, Ljava/lang/StringBuilder;

    .line 498
    .line 499
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 500
    .line 501
    .line 502
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 503
    .line 504
    .line 505
    const-string v3, " from WorkManager in the default namespace"

    .line 506
    .line 507
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 508
    .line 509
    .line 510
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 511
    .line 512
    .line 513
    move-result-object v3

    .line 514
    :goto_c
    new-instance p2, Ljava/lang/StringBuilder;

    .line 515
    .line 516
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 517
    .line 518
    .line 519
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 520
    .line 521
    .line 522
    move-result v4

    .line 523
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 524
    .line 525
    .line 526
    const-string v4, " jobs in \"androidx.work.systemjobscheduler\" namespace"

    .line 527
    .line 528
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 529
    .line 530
    .line 531
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object p2

    .line 535
    filled-new-array {p2, v1, v3}, [Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object p2

    .line 539
    invoke-static {p2}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 540
    .line 541
    .line 542
    move-result-object v3

    .line 543
    const/4 v6, 0x0

    .line 544
    const/16 v8, 0x3e

    .line 545
    .line 546
    const-string v4, ",\n"

    .line 547
    .line 548
    const/4 v5, 0x0

    .line 549
    const/4 v7, 0x0

    .line 550
    invoke-static/range {v3 .. v8}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v4

    .line 554
    goto :goto_d

    .line 555
    :cond_16
    invoke-static {p2}, LP5/a;->a(Landroid/content/Context;)Landroid/app/job/JobScheduler;

    .line 556
    .line 557
    .line 558
    move-result-object v1

    .line 559
    invoke-static {p2, v1}, LP5/c;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    .line 560
    .line 561
    .line 562
    move-result-object p2

    .line 563
    if-nez p2, :cond_17

    .line 564
    .line 565
    goto :goto_d

    .line 566
    :cond_17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 567
    .line 568
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 569
    .line 570
    .line 571
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 572
    .line 573
    .line 574
    move-result p2

    .line 575
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 576
    .line 577
    .line 578
    const-string p2, " jobs from WorkManager"

    .line 579
    .line 580
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 581
    .line 582
    .line 583
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v4

    .line 587
    :cond_18
    :goto_d
    new-instance p2, Ljava/lang/StringBuilder;

    .line 588
    .line 589
    const-string v1, "JobScheduler "

    .line 590
    .line 591
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 595
    .line 596
    .line 597
    const-string v1, " job limit exceeded.\nIn JobScheduler there are "

    .line 598
    .line 599
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 600
    .line 601
    .line 602
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 603
    .line 604
    .line 605
    const-string v1, ".\nThere are "

    .line 606
    .line 607
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 608
    .line 609
    .line 610
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 611
    .line 612
    .line 613
    const-string v0, " jobs tracked by WorkManager\'s database;\nthe Configuration limit is "

    .line 614
    .line 615
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 616
    .line 617
    .line 618
    iget p0, p0, Landroidx/work/a;->k:I

    .line 619
    .line 620
    const/16 v0, 0x2e

    .line 621
    .line 622
    invoke-static {p2, p0, v0}, LJ3/x;->d(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object p0

    .line 626
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 627
    .line 628
    .line 629
    move-result-object p2

    .line 630
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 631
    .line 632
    .line 633
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 634
    .line 635
    invoke-direct {p2, p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 636
    .line 637
    .line 638
    throw p2
.end method
