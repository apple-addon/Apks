.class public final LM0/t;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM0/t$a;
    }
.end annotation


# instance fields
.field public final a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public c:Z

.field public final d:LI/N;

.field public final e:LM0/s;

.field public final f:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "LM0/t$a;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ljava/lang/Object;

.field public h:LJ4/o3;

.field public i:LM0/t$a;

.field public j:J


# direct methods
.method public constructor <init>(Loi/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM0/t;->a:Loi/l;

    .line 5
    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, LM0/t;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    .line 14
    new-instance p1, LI/N;

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-direct {p1, p0, v0}, LI/N;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LM0/t;->d:LI/N;

    .line 21
    .line 22
    new-instance p1, LM0/s;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-direct {p1, p0, v0}, LM0/s;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, LM0/t;->e:LM0/s;

    .line 29
    .line 30
    new-instance p1, LB0/c;

    .line 31
    .line 32
    const/16 v0, 0x10

    .line 33
    .line 34
    new-array v0, v0, [LM0/t$a;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-direct {p1, v1, v0}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, LM0/t;->f:LB0/c;

    .line 41
    .line 42
    new-instance p1, Ljava/lang/Object;

    .line 43
    .line 44
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, LM0/t;->g:Ljava/lang/Object;

    .line 48
    .line 49
    const-wide/16 v0, -0x1

    .line 50
    .line 51
    iput-wide v0, p0, LM0/t;->j:J

    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, LM0/t;->g:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LM0/t;->f:LB0/c;

    .line 5
    .line 6
    iget-object v1, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 7
    .line 8
    iget p0, p0, LB0/c;->c:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, p0, :cond_0

    .line 12
    .line 13
    aget-object v3, v1, v2

    .line 14
    .line 15
    check-cast v3, LM0/t$a;

    .line 16
    .line 17
    iget-object v4, v3, LM0/t$a;->e:LF/K;

    .line 18
    .line 19
    invoke-virtual {v4}, LF/K;->g()V

    .line 20
    .line 21
    .line 22
    iget-object v4, v3, LM0/t$a;->f:LF/K;

    .line 23
    .line 24
    invoke-virtual {v4}, LF/K;->g()V

    .line 25
    .line 26
    .line 27
    iget-object v4, v3, LM0/t$a;->l:LF/K;

    .line 28
    .line 29
    invoke-virtual {v4}, LF/K;->g()V

    .line 30
    .line 31
    .line 32
    iget-object v3, v3, LM0/t$a;->m:Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/util/HashMap;->clear()V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    monitor-exit v0

    .line 45
    return-void

    .line 46
    :goto_1
    monitor-exit v0

    .line 47
    throw p0
.end method

.method public final b()Z
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LM0/t;->g:Ljava/lang/Object;

    .line 3
    .line 4
    monitor-enter v1

    .line 5
    :try_start_0
    iget-boolean v2, p0, LM0/t;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 6
    .line 7
    monitor-exit v1

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    move v2, v1

    .line 13
    :goto_0
    iget-object v3, p0, LM0/t;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const/4 v5, 0x0

    .line 20
    if-nez v4, :cond_1

    .line 21
    .line 22
    goto :goto_3

    .line 23
    :cond_1
    instance-of v6, v4, Ljava/util/Set;

    .line 24
    .line 25
    if-eqz v6, :cond_2

    .line 26
    .line 27
    move-object v6, v4

    .line 28
    check-cast v6, Ljava/util/Set;

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_2
    instance-of v6, v4, Ljava/util/List;

    .line 32
    .line 33
    if-eqz v6, :cond_b

    .line 34
    .line 35
    move-object v6, v4

    .line 36
    check-cast v6, Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v6, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    check-cast v7, Ljava/util/Set;

    .line 43
    .line 44
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    const/4 v9, 0x2

    .line 49
    if-ne v8, v9, :cond_3

    .line 50
    .line 51
    invoke-interface {v6, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    goto :goto_1

    .line 56
    :cond_3
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    if-le v8, v9, :cond_4

    .line 61
    .line 62
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    invoke-interface {v6, v0, v5}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    :cond_4
    :goto_1
    move-object v6, v7

    .line 71
    :cond_5
    :goto_2
    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    if-eqz v7, :cond_a

    .line 76
    .line 77
    move-object v5, v6

    .line 78
    :goto_3
    if-nez v5, :cond_6

    .line 79
    .line 80
    return v2

    .line 81
    :cond_6
    iget-object v3, p0, LM0/t;->g:Ljava/lang/Object;

    .line 82
    .line 83
    monitor-enter v3

    .line 84
    :try_start_1
    iget-object v4, p0, LM0/t;->f:LB0/c;

    .line 85
    .line 86
    iget-object v6, v4, LB0/c;->a:[Ljava/lang/Object;

    .line 87
    .line 88
    iget v4, v4, LB0/c;->c:I

    .line 89
    .line 90
    move v7, v1

    .line 91
    :goto_4
    if-ge v7, v4, :cond_9

    .line 92
    .line 93
    aget-object v8, v6, v7

    .line 94
    .line 95
    check-cast v8, LM0/t$a;

    .line 96
    .line 97
    invoke-virtual {v8, v5}, LM0/t$a;->a(Ljava/util/Set;)Z

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    if-nez v8, :cond_8

    .line 102
    .line 103
    if-eqz v2, :cond_7

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_7
    move v2, v1

    .line 107
    goto :goto_6

    .line 108
    :cond_8
    :goto_5
    move v2, v0

    .line 109
    :goto_6
    add-int/2addr v7, v0

    .line 110
    goto :goto_4

    .line 111
    :catchall_0
    move-exception p0

    .line 112
    goto :goto_7

    .line 113
    :cond_9
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 114
    .line 115
    monitor-exit v3

    .line 116
    goto :goto_0

    .line 117
    :goto_7
    monitor-exit v3

    .line 118
    throw p0

    .line 119
    :cond_a
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    if-eq v7, v4, :cond_5

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_b
    const-string p0, "Unexpected notification"

    .line 127
    .line 128
    invoke-static {p0}, Lz0/v;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 129
    .line 130
    .line 131
    new-instance p0, Lai/h;

    .line 132
    .line 133
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 134
    .line 135
    .line 136
    throw p0

    .line 137
    :catchall_1
    move-exception p0

    .line 138
    monitor-exit v1

    .line 139
    throw p0
.end method

.method public final c(Ljava/lang/Object;Loi/l;Loi/a;)V
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Loi/l<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v1, LM0/t;->g:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v3

    .line 10
    :try_start_0
    iget-object v4, v1, LM0/t;->f:LB0/c;

    .line 11
    .line 12
    iget-object v5, v4, LB0/c;->a:[Ljava/lang/Object;

    .line 13
    .line 14
    iget v6, v4, LB0/c;->c:I

    .line 15
    .line 16
    const/4 v8, 0x0

    .line 17
    :goto_0
    const/4 v9, 0x0

    .line 18
    if-ge v8, v6, :cond_1

    .line 19
    .line 20
    aget-object v10, v5, v8

    .line 21
    .line 22
    move-object v11, v10

    .line 23
    check-cast v11, LM0/t$a;

    .line 24
    .line 25
    iget-object v11, v11, LM0/t$a;->a:Loi/l;

    .line 26
    .line 27
    if-ne v11, v2, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    add-int/lit8 v8, v8, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move-object v10, v9

    .line 34
    :goto_1
    check-cast v10, LM0/t$a;

    .line 35
    .line 36
    const/4 v5, 0x1

    .line 37
    if-nez v10, :cond_2

    .line 38
    .line 39
    new-instance v10, LM0/t$a;

    .line 40
    .line 41
    const-string v6, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>"

    .line 42
    .line 43
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v5, v2}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-direct {v10, v2}, LM0/t$a;-><init>(Loi/l;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4, v10}, LB0/c;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_7

    .line 53
    .line 54
    .line 55
    :cond_2
    monitor-exit v3

    .line 56
    iget-object v2, v1, LM0/t;->i:LM0/t$a;

    .line 57
    .line 58
    iget-wide v3, v1, LM0/t;->j:J

    .line 59
    .line 60
    const-wide/16 v11, -0x1

    .line 61
    .line 62
    cmp-long v6, v3, v11

    .line 63
    .line 64
    if-eqz v6, :cond_4

    .line 65
    .line 66
    invoke-static {}, LF2/a;->e()J

    .line 67
    .line 68
    .line 69
    move-result-wide v11

    .line 70
    cmp-long v6, v3, v11

    .line 71
    .line 72
    if-nez v6, :cond_3

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_3
    const-string v6, "Detected multithreaded access to SnapshotStateObserver: previousThreadId="

    .line 76
    .line 77
    const-string v8, "), currentThread={id="

    .line 78
    .line 79
    invoke-static {v3, v4, v6, v8}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    invoke-static {}, LF2/a;->e()J

    .line 84
    .line 85
    .line 86
    move-result-wide v11

    .line 87
    invoke-virtual {v6, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v8, ", name="

    .line 91
    .line 92
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    invoke-virtual {v8}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v8, "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread."

    .line 107
    .line 108
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    invoke-static {v6}, Lz0/K0;->a(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_4
    :goto_2
    :try_start_1
    iput-object v10, v1, LM0/t;->i:LM0/t$a;

    .line 119
    .line 120
    invoke-static {}, LF2/a;->e()J

    .line 121
    .line 122
    .line 123
    move-result-wide v11

    .line 124
    iput-wide v11, v1, LM0/t;->j:J

    .line 125
    .line 126
    iget-object v15, v1, LM0/t;->e:LM0/s;

    .line 127
    .line 128
    iget-object v6, v10, LM0/t$a;->b:Ljava/lang/Object;

    .line 129
    .line 130
    iget-object v8, v10, LM0/t$a;->c:LF/G;

    .line 131
    .line 132
    iget v11, v10, LM0/t$a;->d:I

    .line 133
    .line 134
    iput-object v0, v10, LM0/t$a;->b:Ljava/lang/Object;

    .line 135
    .line 136
    iget-object v12, v10, LM0/t$a;->f:LF/K;

    .line 137
    .line 138
    invoke-virtual {v12, v0}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    check-cast v0, LF/G;

    .line 143
    .line 144
    iput-object v0, v10, LM0/t$a;->c:LF/G;

    .line 145
    .line 146
    iget v0, v10, LM0/t$a;->d:I

    .line 147
    .line 148
    const/4 v12, -0x1

    .line 149
    if-ne v0, v12, :cond_5

    .line 150
    .line 151
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v0}, LM0/g;->g()J

    .line 156
    .line 157
    .line 158
    move-result-wide v12

    .line 159
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    iput v0, v10, LM0/t$a;->d:I

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :catchall_0
    move-exception v0

    .line 167
    goto/16 :goto_f

    .line 168
    .line 169
    :cond_5
    :goto_3
    iget-object v0, v10, LM0/t$a;->i:LM0/t$a$a;

    .line 170
    .line 171
    invoke-static {}, LC4/f;->e()LB0/c;

    .line 172
    .line 173
    .line 174
    move-result-object v12
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 175
    :try_start_2
    invoke-virtual {v12, v0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    if-nez v15, :cond_6

    .line 179
    .line 180
    invoke-interface/range {p3 .. p3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-object/from16 p2, v8

    .line 184
    .line 185
    goto/16 :goto_6

    .line 186
    .line 187
    :catchall_1
    move-exception v0

    .line 188
    move/from16 v16, v5

    .line 189
    .line 190
    goto/16 :goto_e

    .line 191
    .line 192
    :cond_6
    sget-object v0, LM0/n;->b:LH0/p;

    .line 193
    .line 194
    invoke-virtual {v0}, LH0/p;->a()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    move-object v13, v0

    .line 199
    check-cast v13, LM0/g;

    .line 200
    .line 201
    instance-of v0, v13, LM0/A;

    .line 202
    .line 203
    if-eqz v0, :cond_7

    .line 204
    .line 205
    move-object v0, v13

    .line 206
    check-cast v0, LM0/A;

    .line 207
    .line 208
    move-object/from16 p2, v8

    .line 209
    .line 210
    iget-wide v7, v0, LM0/A;->t:J

    .line 211
    .line 212
    invoke-static {}, LF2/a;->e()J

    .line 213
    .line 214
    .line 215
    move-result-wide v16

    .line 216
    cmp-long v0, v7, v16

    .line 217
    .line 218
    if-nez v0, :cond_8

    .line 219
    .line 220
    move-object v0, v13

    .line 221
    check-cast v0, LM0/A;

    .line 222
    .line 223
    iget-object v7, v0, LM0/A;->r:Loi/l;

    .line 224
    .line 225
    move-object v0, v13

    .line 226
    check-cast v0, LM0/A;

    .line 227
    .line 228
    iget-object v8, v0, LM0/A;->s:Loi/l;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 229
    .line 230
    :try_start_3
    move-object v0, v13

    .line 231
    check-cast v0, LM0/A;

    .line 232
    .line 233
    invoke-static {v15, v7, v5}, LM0/n;->k(Loi/l;Loi/l;Z)Loi/l;

    .line 234
    .line 235
    .line 236
    move-result-object v9

    .line 237
    iput-object v9, v0, LM0/A;->r:Loi/l;

    .line 238
    .line 239
    move-object v0, v13

    .line 240
    check-cast v0, LM0/A;

    .line 241
    .line 242
    iput-object v8, v0, LM0/A;->s:Loi/l;

    .line 243
    .line 244
    invoke-interface/range {p3 .. p3}, Loi/a;->invoke()Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 245
    .line 246
    .line 247
    :try_start_4
    move-object v0, v13

    .line 248
    check-cast v0, LM0/A;

    .line 249
    .line 250
    iput-object v7, v0, LM0/A;->r:Loi/l;

    .line 251
    .line 252
    check-cast v13, LM0/A;

    .line 253
    .line 254
    iput-object v8, v13, LM0/A;->s:Loi/l;

    .line 255
    .line 256
    goto :goto_6

    .line 257
    :catchall_2
    move-exception v0

    .line 258
    move-object v6, v13

    .line 259
    check-cast v6, LM0/A;

    .line 260
    .line 261
    iput-object v7, v6, LM0/A;->r:Loi/l;

    .line 262
    .line 263
    check-cast v13, LM0/A;

    .line 264
    .line 265
    iput-object v8, v13, LM0/A;->s:Loi/l;

    .line 266
    .line 267
    throw v0

    .line 268
    :cond_7
    move-object/from16 p2, v8

    .line 269
    .line 270
    :cond_8
    if-eqz v13, :cond_a

    .line 271
    .line 272
    instance-of v0, v13, LM0/b;

    .line 273
    .line 274
    if-eqz v0, :cond_9

    .line 275
    .line 276
    goto :goto_4

    .line 277
    :cond_9
    invoke-virtual {v13, v15}, LM0/g;->u(Loi/l;)LM0/g;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    move-object v13, v0

    .line 282
    goto :goto_5

    .line 283
    :cond_a
    :goto_4
    new-instance v0, LM0/A;

    .line 284
    .line 285
    instance-of v7, v13, LM0/b;

    .line 286
    .line 287
    if-eqz v7, :cond_b

    .line 288
    .line 289
    move-object v9, v13

    .line 290
    check-cast v9, LM0/b;

    .line 291
    .line 292
    :cond_b
    move-object v14, v9

    .line 293
    const/16 v18, 0x0

    .line 294
    .line 295
    const/16 v16, 0x0

    .line 296
    .line 297
    const/16 v17, 0x1

    .line 298
    .line 299
    move-object v13, v0

    .line 300
    invoke-direct/range {v13 .. v18}, LM0/A;-><init>(LM0/b;Loi/l;Loi/l;ZZ)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 301
    .line 302
    .line 303
    :goto_5
    :try_start_5
    invoke-virtual {v13}, LM0/g;->j()LM0/g;

    .line 304
    .line 305
    .line 306
    move-result-object v7
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 307
    :try_start_6
    invoke-interface/range {p3 .. p3}, Loi/a;->invoke()Ljava/lang/Object;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 308
    .line 309
    .line 310
    :try_start_7
    invoke-static {v7}, LM0/g;->q(LM0/g;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 311
    .line 312
    .line 313
    :try_start_8
    invoke-virtual {v13}, LM0/g;->c()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 314
    .line 315
    .line 316
    :goto_6
    :try_start_9
    iget v0, v12, LB0/c;->c:I

    .line 317
    .line 318
    sub-int/2addr v0, v5

    .line 319
    invoke-virtual {v12, v0}, LB0/c;->t(I)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    iget-object v0, v10, LM0/t$a;->b:Ljava/lang/Object;

    .line 323
    .line 324
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    iget v7, v10, LM0/t$a;->d:I

    .line 328
    .line 329
    iget-object v8, v10, LM0/t$a;->c:LF/G;

    .line 330
    .line 331
    if-eqz v8, :cond_13

    .line 332
    .line 333
    iget-object v9, v8, LF/N;->a:[J

    .line 334
    .line 335
    array-length v12, v9

    .line 336
    add-int/lit8 v12, v12, -0x2

    .line 337
    .line 338
    if-ltz v12, :cond_13

    .line 339
    .line 340
    const/4 v13, 0x0

    .line 341
    :goto_7
    aget-wide v14, v9, v13

    .line 342
    .line 343
    move/from16 v16, v5

    .line 344
    .line 345
    move-object/from16 v17, v6

    .line 346
    .line 347
    not-long v5, v14

    .line 348
    const/16 v18, 0x7

    .line 349
    .line 350
    shl-long v5, v5, v18

    .line 351
    .line 352
    and-long/2addr v5, v14

    .line 353
    const-wide v19, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    and-long v5, v5, v19

    .line 359
    .line 360
    cmp-long v5, v5, v19

    .line 361
    .line 362
    if-eqz v5, :cond_12

    .line 363
    .line 364
    sub-int v5, v13, v12

    .line 365
    .line 366
    not-int v5, v5

    .line 367
    ushr-int/lit8 v5, v5, 0x1f

    .line 368
    .line 369
    const/16 v6, 0x8

    .line 370
    .line 371
    rsub-int/lit8 v5, v5, 0x8

    .line 372
    .line 373
    move/from16 p1, v6

    .line 374
    .line 375
    const/4 v6, 0x0

    .line 376
    :goto_8
    if-ge v6, v5, :cond_10

    .line 377
    .line 378
    const-wide/16 v19, 0xff

    .line 379
    .line 380
    and-long v19, v14, v19

    .line 381
    .line 382
    const-wide/16 v21, 0x80

    .line 383
    .line 384
    cmp-long v18, v19, v21

    .line 385
    .line 386
    if-gez v18, :cond_e

    .line 387
    .line 388
    shl-int/lit8 v18, v13, 0x3

    .line 389
    .line 390
    move/from16 v19, v6

    .line 391
    .line 392
    add-int v6, v18, v19

    .line 393
    .line 394
    move-object/from16 v18, v9

    .line 395
    .line 396
    iget-object v9, v8, LF/N;->b:[Ljava/lang/Object;

    .line 397
    .line 398
    aget-object v9, v9, v6

    .line 399
    .line 400
    move-wide/from16 v20, v14

    .line 401
    .line 402
    iget-object v14, v8, LF/N;->c:[I

    .line 403
    .line 404
    aget v14, v14, v6

    .line 405
    .line 406
    if-eq v14, v7, :cond_c

    .line 407
    .line 408
    move/from16 v14, v16

    .line 409
    .line 410
    goto :goto_9

    .line 411
    :cond_c
    const/4 v14, 0x0

    .line 412
    :goto_9
    if-eqz v14, :cond_d

    .line 413
    .line 414
    invoke-virtual {v10, v0, v9}, LM0/t$a;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 415
    .line 416
    .line 417
    :cond_d
    if-eqz v14, :cond_f

    .line 418
    .line 419
    invoke-virtual {v8, v6}, LF/G;->g(I)V

    .line 420
    .line 421
    .line 422
    goto :goto_a

    .line 423
    :cond_e
    move/from16 v19, v6

    .line 424
    .line 425
    move-object/from16 v18, v9

    .line 426
    .line 427
    move-wide/from16 v20, v14

    .line 428
    .line 429
    :cond_f
    :goto_a
    shr-long v14, v20, p1

    .line 430
    .line 431
    add-int/lit8 v6, v19, 0x1

    .line 432
    .line 433
    move-object/from16 v9, v18

    .line 434
    .line 435
    goto :goto_8

    .line 436
    :cond_10
    move/from16 v6, p1

    .line 437
    .line 438
    move-object/from16 v18, v9

    .line 439
    .line 440
    if-ne v5, v6, :cond_11

    .line 441
    .line 442
    goto :goto_b

    .line 443
    :cond_11
    move-object/from16 v0, v17

    .line 444
    .line 445
    goto :goto_c

    .line 446
    :cond_12
    move-object/from16 v18, v9

    .line 447
    .line 448
    :goto_b
    if-eq v13, v12, :cond_11

    .line 449
    .line 450
    add-int/lit8 v13, v13, 0x1

    .line 451
    .line 452
    move/from16 v5, v16

    .line 453
    .line 454
    move-object/from16 v6, v17

    .line 455
    .line 456
    move-object/from16 v9, v18

    .line 457
    .line 458
    goto :goto_7

    .line 459
    :cond_13
    move-object v0, v6

    .line 460
    :goto_c
    iput-object v0, v10, LM0/t$a;->b:Ljava/lang/Object;

    .line 461
    .line 462
    move-object/from16 v0, p2

    .line 463
    .line 464
    iput-object v0, v10, LM0/t$a;->c:LF/G;

    .line 465
    .line 466
    iput v11, v10, LM0/t$a;->d:I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 467
    .line 468
    iput-object v2, v1, LM0/t;->i:LM0/t$a;

    .line 469
    .line 470
    iput-wide v3, v1, LM0/t;->j:J

    .line 471
    .line 472
    return-void

    .line 473
    :catchall_3
    move-exception v0

    .line 474
    move/from16 v16, v5

    .line 475
    .line 476
    :try_start_a
    invoke-static {v7}, LM0/g;->q(LM0/g;)V

    .line 477
    .line 478
    .line 479
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 480
    :catchall_4
    move-exception v0

    .line 481
    goto :goto_d

    .line 482
    :catchall_5
    move-exception v0

    .line 483
    move/from16 v16, v5

    .line 484
    .line 485
    :goto_d
    :try_start_b
    invoke-virtual {v13}, LM0/g;->c()V

    .line 486
    .line 487
    .line 488
    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 489
    :catchall_6
    move-exception v0

    .line 490
    :goto_e
    :try_start_c
    iget v5, v12, LB0/c;->c:I

    .line 491
    .line 492
    add-int/lit8 v5, v5, -0x1

    .line 493
    .line 494
    invoke-virtual {v12, v5}, LB0/c;->t(I)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 498
    :goto_f
    iput-object v2, v1, LM0/t;->i:LM0/t$a;

    .line 499
    .line 500
    iput-wide v3, v1, LM0/t;->j:J

    .line 501
    .line 502
    throw v0

    .line 503
    :catchall_7
    move-exception v0

    .line 504
    monitor-exit v3

    .line 505
    throw v0
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, LM0/t;->d:LI/N;

    .line 2
    .line 3
    sget-object v1, LM0/n;->a:LCk/J;

    .line 4
    .line 5
    invoke-static {v1}, LM0/n;->e(Loi/l;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    sget-object v1, LM0/n;->c:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v1

    .line 11
    :try_start_0
    sget-object v2, LM0/n;->h:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, Ljava/util/Collection;

    .line 14
    .line 15
    invoke-static {v0, v2}, Lbi/v;->v0(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sput-object v2, LM0/n;->h:Ljava/lang/Object;

    .line 20
    .line 21
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    monitor-exit v1

    .line 24
    new-instance v1, LJ4/o3;

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-direct {v1, v0, v2}, LJ4/o3;-><init>(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, LM0/t;->h:LJ4/o3;

    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    monitor-exit v1

    .line 35
    throw p0
.end method
