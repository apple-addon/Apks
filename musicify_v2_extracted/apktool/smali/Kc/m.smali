.class public final LKc/m;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKc/m$b;,
        LKc/m$a;,
        LKc/m$c;,
        LKc/m$d;
    }
.end annotation


# static fields
.field public static final h:Z


# instance fields
.field public final a:LKc/s;

.field public final b:LF2/a;

.field public final c:LMc/d;

.field public final d:LKc/m$b;

.field public final e:LKc/y;

.field public final f:LKc/m$a;

.field public final g:LKc/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "Engine"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput-boolean v0, LKc/m;->h:Z

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(LMc/d;LD5/j;LNc/a;LNc/a;LNc/a;LNc/a;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKc/m;->c:LMc/d;

    .line 5
    .line 6
    new-instance v0, LKc/m$c;

    .line 7
    .line 8
    invoke-direct {v0, p2}, LKc/m$c;-><init>(LD5/j;)V

    .line 9
    .line 10
    .line 11
    new-instance p2, LKc/c;

    .line 12
    .line 13
    invoke-direct {p2}, LKc/c;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, LKc/m;->g:LKc/c;

    .line 17
    .line 18
    monitor-enter p0

    .line 19
    :try_start_0
    monitor-enter p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    :try_start_1
    iput-object p0, p2, LKc/c;->d:LKc/m;

    .line 21
    .line 22
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 24
    new-instance p2, LF2/a;

    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    invoke-direct {p2, v1}, LF2/a;-><init>(I)V

    .line 28
    .line 29
    .line 30
    iput-object p2, p0, LKc/m;->b:LF2/a;

    .line 31
    .line 32
    new-instance p2, LKc/s;

    .line 33
    .line 34
    invoke-direct {p2}, LKc/s;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p2, p0, LKc/m;->a:LKc/s;

    .line 38
    .line 39
    new-instance v1, LKc/m$b;

    .line 40
    .line 41
    move-object v7, p0

    .line 42
    move-object v6, p0

    .line 43
    move-object v2, p3

    .line 44
    move-object v3, p4

    .line 45
    move-object v4, p5

    .line 46
    move-object v5, p6

    .line 47
    invoke-direct/range {v1 .. v7}, LKc/m$b;-><init>(LNc/a;LNc/a;LNc/a;LNc/a;LKc/m;LKc/m;)V

    .line 48
    .line 49
    .line 50
    iput-object v1, v6, LKc/m;->d:LKc/m$b;

    .line 51
    .line 52
    new-instance p0, LKc/m$a;

    .line 53
    .line 54
    invoke-direct {p0, v0}, LKc/m$a;-><init>(LKc/m$c;)V

    .line 55
    .line 56
    .line 57
    iput-object p0, v6, LKc/m;->f:LKc/m$a;

    .line 58
    .line 59
    new-instance p0, LKc/y;

    .line 60
    .line 61
    invoke-direct {p0}, LKc/y;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object p0, v6, LKc/m;->e:LKc/y;

    .line 65
    .line 66
    iput-object v6, p1, LMc/d;->d:LKc/m;

    .line 67
    .line 68
    return-void

    .line 69
    :catchall_0
    move-exception v0

    .line 70
    move-object v6, p0

    .line 71
    :goto_0
    move-object p0, v0

    .line 72
    goto :goto_2

    .line 73
    :catchall_1
    move-exception v0

    .line 74
    move-object v6, p0

    .line 75
    :goto_1
    move-object p0, v0

    .line 76
    :try_start_3
    monitor-exit p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 77
    :try_start_4
    throw p0

    .line 78
    :catchall_2
    move-exception v0

    .line 79
    goto :goto_0

    .line 80
    :catchall_3
    move-exception v0

    .line 81
    goto :goto_1

    .line 82
    :goto_2
    monitor-exit v6
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 83
    throw p0
.end method

.method public static e(LKc/v;)V
    .locals 1

    .line 1
    instance-of v0, p0, LKc/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, LKc/p;

    .line 6
    .line 7
    invoke-virtual {p0}, LKc/p;->d()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string v0, "Cannot release anything but an EngineResource"

    .line 14
    .line 15
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0
.end method


# virtual methods
.method public final a(Lcom/bumptech/glide/e;Ljava/lang/Object;LIc/f;IILjava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/g;LKc/l;Led/b;ZZLIc/i;ZZZLad/i;Ljava/util/concurrent/Executor;)LKc/m$d;
    .locals 24

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    sget-boolean v0, LKc/m;->h:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget v0, Led/h;->a:I

    .line 8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide/16 v0, 0x0

    .line 15
    .line 16
    :goto_0
    iget-object v3, v2, LKc/m;->b:LF2/a;

    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    new-instance v4, LKc/o;

    .line 22
    .line 23
    move-object/from16 v5, p2

    .line 24
    .line 25
    move-object/from16 v6, p3

    .line 26
    .line 27
    move/from16 v7, p4

    .line 28
    .line 29
    move/from16 v8, p5

    .line 30
    .line 31
    move-object/from16 v10, p6

    .line 32
    .line 33
    move-object/from16 v11, p7

    .line 34
    .line 35
    move-object/from16 v9, p10

    .line 36
    .line 37
    move-object/from16 v12, p13

    .line 38
    .line 39
    invoke-direct/range {v4 .. v12}, LKc/o;-><init>(Ljava/lang/Object;LIc/f;IILed/b;Ljava/lang/Class;Ljava/lang/Class;LIc/i;)V

    .line 40
    .line 41
    .line 42
    monitor-enter p0

    .line 43
    move/from16 v3, p14

    .line 44
    .line 45
    :try_start_0
    invoke-virtual {v2, v4, v3, v0, v1}, LKc/m;->b(LKc/o;ZJ)LKc/p;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    if-nez v5, :cond_1

    .line 50
    .line 51
    move-object/from16 v5, p3

    .line 52
    .line 53
    move/from16 v6, p4

    .line 54
    .line 55
    move/from16 v7, p5

    .line 56
    .line 57
    move-object/from16 v8, p6

    .line 58
    .line 59
    move-object/from16 v9, p7

    .line 60
    .line 61
    move-object/from16 v10, p8

    .line 62
    .line 63
    move-object/from16 v11, p9

    .line 64
    .line 65
    move-object/from16 v12, p10

    .line 66
    .line 67
    move/from16 v13, p11

    .line 68
    .line 69
    move/from16 v14, p12

    .line 70
    .line 71
    move-object/from16 v15, p13

    .line 72
    .line 73
    move/from16 v17, p15

    .line 74
    .line 75
    move/from16 v18, p16

    .line 76
    .line 77
    move-object/from16 v19, p17

    .line 78
    .line 79
    move-object/from16 v20, p18

    .line 80
    .line 81
    move-wide/from16 v22, v0

    .line 82
    .line 83
    move/from16 v16, v3

    .line 84
    .line 85
    move-object/from16 v21, v4

    .line 86
    .line 87
    move-object/from16 v3, p1

    .line 88
    .line 89
    move-object/from16 v4, p2

    .line 90
    .line 91
    invoke-virtual/range {v2 .. v23}, LKc/m;->f(Lcom/bumptech/glide/e;Ljava/lang/Object;LIc/f;IILjava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/g;LKc/l;Led/b;ZZLIc/i;ZZZLad/i;Ljava/util/concurrent/Executor;LKc/o;J)LKc/m$d;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    monitor-exit p0

    .line 96
    return-object v0

    .line 97
    :catchall_0
    move-exception v0

    .line 98
    goto :goto_1

    .line 99
    :cond_1
    move-object v0, v5

    .line 100
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    sget-object v1, LIc/a;->MEMORY_CACHE:LIc/a;

    .line 102
    .line 103
    const/4 v2, 0x0

    .line 104
    move-object/from16 v3, p17

    .line 105
    .line 106
    invoke-virtual {v3, v0, v1, v2}, Lad/i;->i(LKc/v;LIc/a;Z)V

    .line 107
    .line 108
    .line 109
    const/4 v0, 0x0

    .line 110
    return-object v0

    .line 111
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    throw v0
.end method

.method public final b(LKc/o;ZJ)LKc/p;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKc/o;",
            "ZJ)",
            "LKc/p<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    goto/16 :goto_4

    .line 5
    .line 6
    :cond_0
    iget-object p2, p0, LKc/m;->g:LKc/c;

    .line 7
    .line 8
    monitor-enter p2

    .line 9
    :try_start_0
    iget-object p4, p2, LKc/c;->b:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {p4, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p4

    .line 15
    check-cast p4, LKc/c$a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    if-nez p4, :cond_1

    .line 18
    .line 19
    monitor-exit p2

    .line 20
    move-object v0, p3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :try_start_1
    invoke-virtual {p4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, LKc/p;

    .line 27
    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {p2, p4}, LKc/c;->b(LKc/c$a;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    move-object p0, v0

    .line 36
    goto/16 :goto_5

    .line 37
    .line 38
    :cond_2
    :goto_0
    monitor-exit p2

    .line 39
    :goto_1
    if-eqz v0, :cond_3

    .line 40
    .line 41
    invoke-virtual {v0}, LKc/p;->a()V

    .line 42
    .line 43
    .line 44
    :cond_3
    if-eqz v0, :cond_5

    .line 45
    .line 46
    sget-boolean p0, LKc/m;->h:Z

    .line 47
    .line 48
    if-eqz p0, :cond_4

    .line 49
    .line 50
    sget p0, Led/h;->a:I

    .line 51
    .line 52
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 53
    .line 54
    .line 55
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    :cond_4
    return-object v0

    .line 59
    :cond_5
    iget-object p4, p0, LKc/m;->c:LMc/d;

    .line 60
    .line 61
    monitor-enter p4

    .line 62
    :try_start_2
    iget-object p2, p4, Led/i;->a:Ljava/util/LinkedHashMap;

    .line 63
    .line 64
    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    check-cast p2, Led/i$a;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 69
    .line 70
    if-nez p2, :cond_6

    .line 71
    .line 72
    monitor-exit p4

    .line 73
    move-object p2, p3

    .line 74
    goto :goto_2

    .line 75
    :cond_6
    :try_start_3
    iget-wide v0, p4, Led/i;->c:J

    .line 76
    .line 77
    iget v2, p2, Led/i$a;->b:I

    .line 78
    .line 79
    int-to-long v2, v2

    .line 80
    sub-long/2addr v0, v2

    .line 81
    iput-wide v0, p4, Led/i;->c:J

    .line 82
    .line 83
    iget-object p2, p2, Led/i$a;->a:Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 84
    .line 85
    monitor-exit p4

    .line 86
    :goto_2
    move-object v1, p2

    .line 87
    check-cast v1, LKc/v;

    .line 88
    .line 89
    if-nez v1, :cond_7

    .line 90
    .line 91
    move-object v5, p0

    .line 92
    move-object v4, p1

    .line 93
    move-object v1, p3

    .line 94
    goto :goto_3

    .line 95
    :cond_7
    instance-of p2, v1, LKc/p;

    .line 96
    .line 97
    if-eqz p2, :cond_8

    .line 98
    .line 99
    check-cast v1, LKc/p;

    .line 100
    .line 101
    move-object v5, p0

    .line 102
    move-object v4, p1

    .line 103
    goto :goto_3

    .line 104
    :cond_8
    new-instance v0, LKc/p;

    .line 105
    .line 106
    const/4 v2, 0x1

    .line 107
    const/4 v3, 0x1

    .line 108
    move-object v5, p0

    .line 109
    move-object v4, p1

    .line 110
    invoke-direct/range {v0 .. v5}, LKc/p;-><init>(LKc/v;ZZLKc/o;LKc/m;)V

    .line 111
    .line 112
    .line 113
    move-object v1, v0

    .line 114
    :goto_3
    if-eqz v1, :cond_9

    .line 115
    .line 116
    invoke-virtual {v1}, LKc/p;->a()V

    .line 117
    .line 118
    .line 119
    iget-object p0, v5, LKc/m;->g:LKc/c;

    .line 120
    .line 121
    invoke-virtual {p0, v4, v1}, LKc/c;->a(LKc/o;LKc/p;)V

    .line 122
    .line 123
    .line 124
    :cond_9
    if-eqz v1, :cond_b

    .line 125
    .line 126
    sget-boolean p0, LKc/m;->h:Z

    .line 127
    .line 128
    if-eqz p0, :cond_a

    .line 129
    .line 130
    sget p0, Led/h;->a:I

    .line 131
    .line 132
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 133
    .line 134
    .line 135
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    :cond_a
    return-object v1

    .line 139
    :cond_b
    :goto_4
    return-object p3

    .line 140
    :catchall_1
    move-exception v0

    .line 141
    move-object p0, v0

    .line 142
    :try_start_4
    monitor-exit p4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 143
    throw p0

    .line 144
    :goto_5
    :try_start_5
    monitor-exit p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 145
    throw p0
.end method

.method public final declared-synchronized c(LKc/n;LKc/o;LKc/p;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    :try_start_0
    iget-boolean v0, p3, LKc/p;->a:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, LKc/m;->g:LKc/c;

    .line 9
    .line 10
    invoke-virtual {v0, p2, p3}, LKc/c;->a(LKc/o;LKc/p;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_3

    .line 16
    :cond_0
    :goto_0
    iget-object p3, p0, LKc/m;->a:LKc/s;

    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-boolean v0, p1, LKc/n;->H:Z

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object p3, p3, LKc/s;->b:Ljava/lang/Object;

    .line 26
    .line 27
    :goto_1
    check-cast p3, Ljava/util/HashMap;

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_1
    iget-object p3, p3, LKc/s;->a:Ljava/lang/Object;

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :goto_2
    invoke-virtual {p3, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    invoke-virtual {p3, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    :cond_2
    monitor-exit p0

    .line 47
    return-void

    .line 48
    :goto_3
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    throw p1
.end method

.method public final d(LKc/o;LKc/p;)V
    .locals 3

    .line 1
    iget-object v0, p0, LKc/m;->g:LKc/c;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, v0, LKc/c;->b:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, LKc/c$a;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    iput-object v2, v1, LKc/c$a;->c:LKc/v;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    :cond_0
    monitor-exit v0

    .line 21
    iget-boolean v0, p2, LKc/p;->a:Z

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object p0, p0, LKc/m;->c:LMc/d;

    .line 26
    .line 27
    invoke-virtual {p0, p1, p2}, Led/i;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, LKc/v;

    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    iget-object p0, p0, LKc/m;->e:LKc/y;

    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    invoke-virtual {p0, p2, p1}, LKc/y;->a(LKc/v;Z)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    throw p0
.end method

.method public final f(Lcom/bumptech/glide/e;Ljava/lang/Object;LIc/f;IILjava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/g;LKc/l;Led/b;ZZLIc/i;ZZZLad/i;Ljava/util/concurrent/Executor;LKc/o;J)LKc/m$d;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move/from16 v4, p4

    .line 10
    .line 11
    move/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p8

    .line 14
    .line 15
    move-object/from16 v7, p9

    .line 16
    .line 17
    move-object/from16 v8, p13

    .line 18
    .line 19
    move/from16 v9, p16

    .line 20
    .line 21
    move-object/from16 v10, p17

    .line 22
    .line 23
    move-object/from16 v11, p18

    .line 24
    .line 25
    move-object/from16 v12, p19

    .line 26
    .line 27
    iget-object v13, v0, LKc/m;->a:LKc/s;

    .line 28
    .line 29
    if-eqz v9, :cond_0

    .line 30
    .line 31
    iget-object v13, v13, LKc/s;->b:Ljava/lang/Object;

    .line 32
    .line 33
    :goto_0
    check-cast v13, Ljava/util/HashMap;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    iget-object v13, v13, LKc/s;->a:Ljava/lang/Object;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :goto_1
    invoke-virtual {v13, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v13

    .line 43
    check-cast v13, LKc/n;

    .line 44
    .line 45
    if-eqz v13, :cond_2

    .line 46
    .line 47
    invoke-virtual {v13, v10, v11}, LKc/n;->a(Lad/i;Ljava/util/concurrent/Executor;)V

    .line 48
    .line 49
    .line 50
    sget-boolean v1, LKc/m;->h:Z

    .line 51
    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    sget v1, Led/h;->a:I

    .line 55
    .line 56
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 57
    .line 58
    .line 59
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    :cond_1
    new-instance v1, LKc/m$d;

    .line 63
    .line 64
    invoke-direct {v1, v0, v10, v13}, LKc/m$d;-><init>(LKc/m;Lad/i;LKc/n;)V

    .line 65
    .line 66
    .line 67
    return-object v1

    .line 68
    :cond_2
    iget-object v13, v0, LKc/m;->d:LKc/m$b;

    .line 69
    .line 70
    iget-object v13, v13, LKc/m$b;->g:Lfd/a$c;

    .line 71
    .line 72
    invoke-virtual {v13}, Lfd/a$c;->a()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v13

    .line 76
    check-cast v13, LKc/n;

    .line 77
    .line 78
    monitor-enter v13

    .line 79
    :try_start_0
    iput-object v12, v13, LKc/n;->l:LKc/o;

    .line 80
    .line 81
    move/from16 v14, p14

    .line 82
    .line 83
    iput-boolean v14, v13, LKc/n;->x:Z

    .line 84
    .line 85
    move/from16 v14, p15

    .line 86
    .line 87
    iput-boolean v14, v13, LKc/n;->y:Z

    .line 88
    .line 89
    iput-boolean v9, v13, LKc/n;->H:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 90
    .line 91
    monitor-exit v13

    .line 92
    iget-object v14, v0, LKc/m;->f:LKc/m$a;

    .line 93
    .line 94
    iget-object v15, v14, LKc/m$a;->b:Lfd/a$c;

    .line 95
    .line 96
    invoke-virtual {v15}, Lfd/a$c;->a()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v15

    .line 100
    check-cast v15, LKc/j;

    .line 101
    .line 102
    iget v10, v14, LKc/m$a;->c:I

    .line 103
    .line 104
    add-int/lit8 v11, v10, 0x1

    .line 105
    .line 106
    iput v11, v14, LKc/m$a;->c:I

    .line 107
    .line 108
    iget-object v11, v15, LKc/j;->a:LKc/i;

    .line 109
    .line 110
    iput-object v1, v11, LKc/i;->c:Lcom/bumptech/glide/e;

    .line 111
    .line 112
    iput-object v2, v11, LKc/i;->d:Ljava/lang/Object;

    .line 113
    .line 114
    iput-object v3, v11, LKc/i;->n:LIc/f;

    .line 115
    .line 116
    iput v4, v11, LKc/i;->e:I

    .line 117
    .line 118
    iput v5, v11, LKc/i;->f:I

    .line 119
    .line 120
    iput-object v7, v11, LKc/i;->p:LKc/l;

    .line 121
    .line 122
    move-object/from16 v14, p6

    .line 123
    .line 124
    iput-object v14, v11, LKc/i;->g:Ljava/lang/Class;

    .line 125
    .line 126
    iget-object v14, v15, LKc/j;->d:LKc/m$c;

    .line 127
    .line 128
    iput-object v14, v11, LKc/i;->h:LKc/m$c;

    .line 129
    .line 130
    move-object/from16 v14, p7

    .line 131
    .line 132
    iput-object v14, v11, LKc/i;->k:Ljava/lang/Class;

    .line 133
    .line 134
    iput-object v6, v11, LKc/i;->o:Lcom/bumptech/glide/g;

    .line 135
    .line 136
    iput-object v8, v11, LKc/i;->i:LIc/i;

    .line 137
    .line 138
    move-object/from16 v14, p10

    .line 139
    .line 140
    iput-object v14, v11, LKc/i;->j:Led/b;

    .line 141
    .line 142
    move/from16 v14, p11

    .line 143
    .line 144
    iput-boolean v14, v11, LKc/i;->q:Z

    .line 145
    .line 146
    move/from16 v14, p12

    .line 147
    .line 148
    iput-boolean v14, v11, LKc/i;->r:Z

    .line 149
    .line 150
    iput-object v1, v15, LKc/j;->h:Lcom/bumptech/glide/e;

    .line 151
    .line 152
    iput-object v3, v15, LKc/j;->j:LIc/f;

    .line 153
    .line 154
    iput-object v6, v15, LKc/j;->k:Lcom/bumptech/glide/g;

    .line 155
    .line 156
    iput-object v12, v15, LKc/j;->l:LKc/o;

    .line 157
    .line 158
    iput v4, v15, LKc/j;->x:I

    .line 159
    .line 160
    iput v5, v15, LKc/j;->y:I

    .line 161
    .line 162
    iput-object v7, v15, LKc/j;->H:LKc/l;

    .line 163
    .line 164
    iput-boolean v9, v15, LKc/j;->V:Z

    .line 165
    .line 166
    iput-object v8, v15, LKc/j;->L:LIc/i;

    .line 167
    .line 168
    iput-object v13, v15, LKc/j;->M:LKc/n;

    .line 169
    .line 170
    iput v10, v15, LKc/j;->Q:I

    .line 171
    .line 172
    sget-object v1, LKc/j$e;->INITIALIZE:LKc/j$e;

    .line 173
    .line 174
    iput-object v1, v15, LKc/j;->U:LKc/j$e;

    .line 175
    .line 176
    iput-object v2, v15, LKc/j;->W:Ljava/lang/Object;

    .line 177
    .line 178
    iget-object v1, v0, LKc/m;->a:LKc/s;

    .line 179
    .line 180
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    iget-boolean v2, v13, LKc/n;->H:Z

    .line 184
    .line 185
    if-eqz v2, :cond_3

    .line 186
    .line 187
    iget-object v1, v1, LKc/s;->b:Ljava/lang/Object;

    .line 188
    .line 189
    :goto_2
    check-cast v1, Ljava/util/HashMap;

    .line 190
    .line 191
    goto :goto_3

    .line 192
    :cond_3
    iget-object v1, v1, LKc/s;->a:Ljava/lang/Object;

    .line 193
    .line 194
    goto :goto_2

    .line 195
    :goto_3
    invoke-virtual {v1, v12, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-object/from16 v10, p17

    .line 199
    .line 200
    move-object/from16 v11, p18

    .line 201
    .line 202
    invoke-virtual {v13, v10, v11}, LKc/n;->a(Lad/i;Ljava/util/concurrent/Executor;)V

    .line 203
    .line 204
    .line 205
    monitor-enter v13

    .line 206
    :try_start_1
    iput-object v15, v13, LKc/n;->W:LKc/j;

    .line 207
    .line 208
    sget-object v1, LKc/j$f;->INITIALIZE:LKc/j$f;

    .line 209
    .line 210
    invoke-virtual {v15, v1}, LKc/j;->r(LKc/j$f;)LKc/j$f;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    sget-object v2, LKc/j$f;->RESOURCE_CACHE:LKc/j$f;

    .line 215
    .line 216
    if-eq v1, v2, :cond_6

    .line 217
    .line 218
    sget-object v2, LKc/j$f;->DATA_CACHE:LKc/j$f;

    .line 219
    .line 220
    if-ne v1, v2, :cond_4

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_4
    iget-boolean v1, v13, LKc/n;->y:Z

    .line 224
    .line 225
    if-eqz v1, :cond_5

    .line 226
    .line 227
    iget-object v1, v13, LKc/n;->j:LNc/a;

    .line 228
    .line 229
    goto :goto_5

    .line 230
    :cond_5
    iget-object v1, v13, LKc/n;->h:LNc/a;

    .line 231
    .line 232
    goto :goto_5

    .line 233
    :cond_6
    :goto_4
    iget-object v1, v13, LKc/n;->g:LNc/a;

    .line 234
    .line 235
    :goto_5
    invoke-virtual {v1, v15}, LNc/a;->execute(Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 236
    .line 237
    .line 238
    monitor-exit v13

    .line 239
    sget-boolean v1, LKc/m;->h:Z

    .line 240
    .line 241
    if-eqz v1, :cond_7

    .line 242
    .line 243
    sget v1, Led/h;->a:I

    .line 244
    .line 245
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 246
    .line 247
    .line 248
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    :cond_7
    new-instance v1, LKc/m$d;

    .line 252
    .line 253
    invoke-direct {v1, v0, v10, v13}, LKc/m$d;-><init>(LKc/m;Lad/i;LKc/n;)V

    .line 254
    .line 255
    .line 256
    return-object v1

    .line 257
    :catchall_0
    move-exception v0

    .line 258
    :try_start_2
    monitor-exit v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 259
    throw v0

    .line 260
    :catchall_1
    move-exception v0

    .line 261
    :try_start_3
    monitor-exit v13
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 262
    throw v0
.end method
