.class public final LU9/d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU9/d$a;,
        LU9/d$b;
    }
.end annotation


# static fields
.field public static final synthetic d:I


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/concurrent/ExecutorService;

.field public c:LU9/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LU9/d;->b:Ljava/util/concurrent/ExecutorService;

    .line 9
    .line 10
    iput-object p1, p0, LU9/d;->a:Landroid/content/Context;

    .line 11
    .line 12
    new-instance v0, LU9/a;

    .line 13
    .line 14
    invoke-direct {v0, p1}, LU9/a;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LU9/d;->c:LU9/a;

    .line 18
    .line 19
    return-void
.end method

.method public static b()V
    .locals 14

    .line 1
    :try_start_0
    sget-object v0, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LQb/a;->h()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    invoke-static {}, LN5/Z;->e()LN5/Z;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    new-instance v1, Landroidx/work/impl/utils/h;

    .line 19
    .line 20
    sget-object v1, LM5/s;->NOT_REQUIRED:LM5/s;

    .line 21
    .line 22
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 25
    .line 26
    .line 27
    sget-object v4, LM5/s;->CONNECTED:LM5/s;

    .line 28
    .line 29
    const-string v2, "networkType"

    .line 30
    .line 31
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v3, Landroidx/work/impl/utils/h;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-direct {v3, v2}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 41
    .line 42
    .line 43
    move-result-object v13

    .line 44
    new-instance v2, LM5/e;

    .line 45
    .line 46
    const/4 v7, 0x0

    .line 47
    const/4 v8, 0x0

    .line 48
    const/4 v6, 0x0

    .line 49
    const/4 v5, 0x0

    .line 50
    const-wide/16 v9, -0x1

    .line 51
    .line 52
    move-wide v11, v9

    .line 53
    invoke-direct/range {v2 .. v13}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 54
    .line 55
    .line 56
    sget-object v1, LU9/d$a;->SYNC_DELAY_PUSH_LOCAL_CHANGE_NOW:LU9/d$a;

    .line 57
    .line 58
    sget-object v3, LU9/d$a;->SYNC_DELAY_PUSH_UNSCHEDULED_CHANGES:LU9/d$a;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    const-class v4, Lcom/apple/android/music/player/bookkeeper/BookKeeperSyncWorker;

    .line 61
    .line 62
    if-ne v1, v3, :cond_0

    .line 63
    .line 64
    :try_start_1
    new-instance v2, LM5/B$a;

    .line 65
    .line 66
    invoke-static {v1}, LU9/d$a;->a(LU9/d$a;)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    int-to-long v5, v1

    .line 71
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 72
    .line 73
    invoke-direct {v2, v4, v5, v6, v1}, LM5/B$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 74
    .line 75
    .line 76
    const-string v1, "BOOKKEEPER_SYNC_PERIODIC_WORK_NAME"

    .line 77
    .line 78
    sget-object v3, LM5/i;->REPLACE:LM5/i;

    .line 79
    .line 80
    invoke-virtual {v2}, LM5/E$a;->a()LM5/E;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, LM5/B;

    .line 85
    .line 86
    invoke-virtual {v0, v1, v3, v2}, LN5/Z;->d(Ljava/lang/String;LM5/i;LM5/B;)LM5/v;

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_0
    new-instance v3, LM5/u$a;

    .line 91
    .line 92
    invoke-direct {v3, v4}, LM5/E$a;-><init>(Ljava/lang/Class;)V

    .line 93
    .line 94
    .line 95
    iget-object v4, v3, LM5/E$a;->b:LU5/z;

    .line 96
    .line 97
    iput-object v2, v4, LU5/z;->j:LM5/e;

    .line 98
    .line 99
    invoke-static {v1}, LU9/d$a;->a(LU9/d$a;)I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    int-to-long v1, v1

    .line 104
    sget-object v4, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 105
    .line 106
    invoke-virtual {v3, v1, v2, v4}, LM5/E$a;->d(JLjava/util/concurrent/TimeUnit;)LM5/E$a;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, LM5/u$a;

    .line 111
    .line 112
    const-string v2, "OUTPUT"

    .line 113
    .line 114
    iget-object v3, v1, LM5/E$a;->c:Ljava/util/Set;

    .line 115
    .line 116
    invoke-interface {v3, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    sget-object v2, LM5/j;->REPLACE:LM5/j;

    .line 120
    .line 121
    invoke-virtual {v1}, LM5/E$a;->a()LM5/E;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    check-cast v1, LM5/u;

    .line 126
    .line 127
    const-string v3, "existingWorkPolicy"

    .line 128
    .line 129
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    if-nez v3, :cond_1

    .line 141
    .line 142
    new-instance v3, LN5/C;

    .line 143
    .line 144
    const-string v4, "BOOKKEEPER_SYNC_UNIQUE_WORK_NAME"

    .line 145
    .line 146
    invoke-direct {v3, v0, v4, v2, v1}, LN5/C;-><init>(LN5/Z;Ljava/lang/String;LM5/j;Ljava/util/List;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v3}, LN5/C;->h1()LM5/v;

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 154
    .line 155
    const-string v1, "beginUniqueWork needs at least one OneTimeWorkRequest."

    .line 156
    .line 157
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw v0

    .line 161
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 162
    .line 163
    const-string v1, "WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider."

    .line 164
    .line 165
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 169
    :catch_0
    move-exception v0

    .line 170
    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 171
    .line 172
    .line 173
    :cond_3
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/ArrayList;)LF/a;
    .locals 2

    .line 1
    iget-object p0, p0, LU9/d;->c:LU9/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, LU9/a;->c:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string p0, " ("

    .line 18
    .line 19
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p0, ","

    .line 23
    .line 24
    invoke-static {p0, p1}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p0, ")"

    .line 32
    .line 33
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const/4 p1, 0x0

    .line 41
    invoke-virtual {v0, p0, p1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, LU9/a;->a(Landroid/database/Cursor;)LF/a;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method
