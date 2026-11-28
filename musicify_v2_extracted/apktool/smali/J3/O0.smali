.class public final LJ3/O0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ3/O0$b;,
        LJ3/O0$a;
    }
.end annotation


# instance fields
.field public A:I

.field public B:Z

.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:LJ3/M;

.field public final d:Landroid/media/metrics/PlaybackSession;

.field public final e:J

.field public final f:Lz3/M$d;

.field public final g:Lz3/M$b;

.field public final h:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/lang/String;

.field public k:Landroid/media/metrics/PlaybackMetrics$Builder;

.field public l:I

.field public m:I

.field public n:I

.field public o:Lz3/D;

.field public p:LJ3/O0$b;

.field public q:LJ3/O0$b;

.field public r:LJ3/O0$b;

.field public s:Lz3/r;

.field public t:Lz3/r;

.field public u:Lz3/r;

.field public v:Z

.field public w:I

.field public x:Z

.field public y:I

.field public z:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/media/metrics/PlaybackSession;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LJ3/O0;->a:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p2, p0, LJ3/O0;->d:Landroid/media/metrics/PlaybackSession;

    .line 11
    .line 12
    invoke-static {}, LC3/b;->e()Ljava/util/concurrent/Executor;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, LJ3/O0;->b:Ljava/util/concurrent/Executor;

    .line 17
    .line 18
    new-instance p1, Lz3/M$d;

    .line 19
    .line 20
    invoke-direct {p1}, Lz3/M$d;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LJ3/O0;->f:Lz3/M$d;

    .line 24
    .line 25
    new-instance p1, Lz3/M$b;

    .line 26
    .line 27
    invoke-direct {p1}, Lz3/M$b;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LJ3/O0;->g:Lz3/M$b;

    .line 31
    .line 32
    new-instance p1, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LJ3/O0;->i:Ljava/util/HashMap;

    .line 38
    .line 39
    new-instance p1, Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LJ3/O0;->h:Ljava/util/HashMap;

    .line 45
    .line 46
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 47
    .line 48
    .line 49
    move-result-wide p1

    .line 50
    iput-wide p1, p0, LJ3/O0;->e:J

    .line 51
    .line 52
    const/4 p1, 0x0

    .line 53
    iput p1, p0, LJ3/O0;->m:I

    .line 54
    .line 55
    iput p1, p0, LJ3/O0;->n:I

    .line 56
    .line 57
    new-instance p1, LJ3/M;

    .line 58
    .line 59
    invoke-direct {p1}, LJ3/M;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, LJ3/O0;->c:LJ3/M;

    .line 63
    .line 64
    iput-object p0, p1, LJ3/M;->d:LJ3/O0;

    .line 65
    .line 66
    return-void
.end method


# virtual methods
.method public final a(LI3/e;)V
    .locals 2

    .line 1
    iget v0, p0, LJ3/O0;->y:I

    .line 2
    .line 3
    iget v1, p1, LI3/e;->g:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    iput v0, p0, LJ3/O0;->y:I

    .line 7
    .line 8
    iget v0, p0, LJ3/O0;->z:I

    .line 9
    .line 10
    iget p1, p1, LI3/e;->e:I

    .line 11
    .line 12
    add-int/2addr v0, p1

    .line 13
    iput v0, p0, LJ3/O0;->z:I

    .line 14
    .line 15
    return-void
.end method

.method public final b(LJ3/b$a;LR3/t;)V
    .locals 4

    .line 1
    iget-object v0, p1, LJ3/b$a;->d:LR3/v$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v1, LJ3/O0$b;

    .line 7
    .line 8
    iget-object v2, p2, LR3/t;->c:Lz3/r;

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object p1, p1, LJ3/b$a;->b:Lz3/M;

    .line 17
    .line 18
    iget-object v3, p0, LJ3/O0;->c:LJ3/M;

    .line 19
    .line 20
    invoke-virtual {v3, p1, v0}, LJ3/M;->c(Lz3/M;LR3/v$b;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget v0, p2, LR3/t;->d:I

    .line 25
    .line 26
    invoke-direct {v1, v2, v0, p1}, LJ3/O0$b;-><init>(Lz3/r;ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget p1, p2, LR3/t;->b:I

    .line 30
    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    const/4 p2, 0x1

    .line 34
    if-eq p1, p2, :cond_2

    .line 35
    .line 36
    const/4 p2, 0x2

    .line 37
    if-eq p1, p2, :cond_3

    .line 38
    .line 39
    const/4 p2, 0x3

    .line 40
    if-eq p1, p2, :cond_1

    .line 41
    .line 42
    :goto_0
    return-void

    .line 43
    :cond_1
    iput-object v1, p0, LJ3/O0;->r:LJ3/O0$b;

    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    iput-object v1, p0, LJ3/O0;->q:LJ3/O0$b;

    .line 47
    .line 48
    return-void

    .line 49
    :cond_3
    iput-object v1, p0, LJ3/O0;->p:LJ3/O0$b;

    .line 50
    .line 51
    return-void
.end method

.method public final c(LJ3/b$a;IJ)V
    .locals 7

    .line 1
    iget-object v0, p1, LJ3/b$a;->d:LR3/v$b;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object p1, p1, LJ3/b$a;->b:Lz3/M;

    .line 6
    .line 7
    iget-object v1, p0, LJ3/O0;->c:LJ3/M;

    .line 8
    .line 9
    invoke-virtual {v1, p1, v0}, LJ3/M;->c(Lz3/M;LR3/v$b;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v0, p0, LJ3/O0;->i:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/Long;

    .line 20
    .line 21
    iget-object p0, p0, LJ3/O0;->h:Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ljava/lang/Long;

    .line 28
    .line 29
    const-wide/16 v3, 0x0

    .line 30
    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    move-wide v5, v3

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 36
    .line 37
    .line 38
    move-result-wide v5

    .line 39
    :goto_0
    add-long/2addr v5, p3

    .line 40
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object p3

    .line 44
    invoke-virtual {v0, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    if-nez v2, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 51
    .line 52
    .line 53
    move-result-wide v3

    .line 54
    :goto_1
    int-to-long p2, p2

    .line 55
    add-long/2addr v3, p2

    .line 56
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method

.method public final d(LR3/t;)V
    .locals 0

    .line 1
    iget p1, p1, LR3/t;->a:I

    .line 2
    .line 3
    iput p1, p0, LJ3/O0;->w:I

    .line 4
    .line 5
    return-void
.end method

.method public final e(Landroidx/media3/exoplayer/c;LJ3/b$b;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p2

    .line 4
    .line 5
    const/4 v7, 0x0

    .line 6
    const/4 v8, 0x1

    .line 7
    iget-object v1, v6, LJ3/b$b;->a:Lz3/q;

    .line 8
    .line 9
    iget-object v1, v1, Lz3/q;->a:Landroid/util/SparseBooleanArray;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/util/SparseBooleanArray;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    goto/16 :goto_33

    .line 18
    .line 19
    :cond_0
    move v1, v7

    .line 20
    :goto_0
    iget-object v2, v6, LJ3/b$b;->a:Lz3/q;

    .line 21
    .line 22
    iget-object v2, v2, Lz3/q;->a:Landroid/util/SparseBooleanArray;

    .line 23
    .line 24
    invoke-virtual {v2}, Landroid/util/SparseBooleanArray;->size()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/16 v9, 0xb

    .line 29
    .line 30
    if-ge v1, v2, :cond_c

    .line 31
    .line 32
    iget-object v2, v6, LJ3/b$b;->a:Lz3/q;

    .line 33
    .line 34
    invoke-virtual {v2, v1}, Lz3/q;->b(I)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    iget-object v3, v6, LJ3/b$b;->b:Landroid/util/SparseArray;

    .line 39
    .line 40
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, LJ3/b$a;

    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    if-nez v2, :cond_5

    .line 50
    .line 51
    iget-object v4, v0, LJ3/O0;->c:LJ3/M;

    .line 52
    .line 53
    monitor-enter v4

    .line 54
    :try_start_0
    iget-object v2, v4, LJ3/M;->d:LJ3/O0;

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    iget-object v2, v4, LJ3/M;->e:Lz3/M;

    .line 60
    .line 61
    iget-object v5, v3, LJ3/b$a;->b:Lz3/M;

    .line 62
    .line 63
    iput-object v5, v4, LJ3/M;->e:Lz3/M;

    .line 64
    .line 65
    iget-object v5, v4, LJ3/M;->c:Ljava/util/HashMap;

    .line 66
    .line 67
    invoke-virtual {v5}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    :cond_1
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    if-eqz v9, :cond_4

    .line 80
    .line 81
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    check-cast v9, LJ3/M$a;

    .line 86
    .line 87
    iget-object v10, v4, LJ3/M;->e:Lz3/M;

    .line 88
    .line 89
    invoke-virtual {v9, v2, v10}, LJ3/M$a;->b(Lz3/M;Lz3/M;)Z

    .line 90
    .line 91
    .line 92
    move-result v10

    .line 93
    if-eqz v10, :cond_2

    .line 94
    .line 95
    invoke-virtual {v9, v3}, LJ3/M$a;->a(LJ3/b$a;)Z

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    if-eqz v10, :cond_1

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :catchall_0
    move-exception v0

    .line 103
    goto :goto_3

    .line 104
    :cond_2
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->remove()V

    .line 105
    .line 106
    .line 107
    iget-object v10, v9, LJ3/M$a;->a:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v11, v4, LJ3/M;->f:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    if-eqz v10, :cond_3

    .line 116
    .line 117
    invoke-virtual {v4, v9}, LJ3/M;->a(LJ3/M$a;)V

    .line 118
    .line 119
    .line 120
    :cond_3
    iget-boolean v10, v9, LJ3/M$a;->e:Z

    .line 121
    .line 122
    if-eqz v10, :cond_1

    .line 123
    .line 124
    iget-object v10, v4, LJ3/M;->d:LJ3/O0;

    .line 125
    .line 126
    iget-object v9, v9, LJ3/M$a;->a:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v10, v3, v9}, LJ3/O0;->i(LJ3/b$a;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_4
    invoke-virtual {v4, v3}, LJ3/M;->d(LJ3/b$a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 133
    .line 134
    .line 135
    monitor-exit v4

    .line 136
    goto :goto_8

    .line 137
    :goto_3
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 138
    throw v0

    .line 139
    :cond_5
    if-ne v2, v9, :cond_b

    .line 140
    .line 141
    iget-object v2, v0, LJ3/O0;->c:LJ3/M;

    .line 142
    .line 143
    iget v4, v0, LJ3/O0;->l:I

    .line 144
    .line 145
    monitor-enter v2

    .line 146
    :try_start_2
    iget-object v5, v2, LJ3/M;->d:LJ3/O0;

    .line 147
    .line 148
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    if-nez v4, :cond_6

    .line 152
    .line 153
    move v4, v8

    .line 154
    goto :goto_4

    .line 155
    :cond_6
    move v4, v7

    .line 156
    :goto_4
    iget-object v5, v2, LJ3/M;->c:Ljava/util/HashMap;

    .line 157
    .line 158
    invoke-virtual {v5}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    :cond_7
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 167
    .line 168
    .line 169
    move-result v9

    .line 170
    if-eqz v9, :cond_a

    .line 171
    .line 172
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v9

    .line 176
    check-cast v9, LJ3/M$a;

    .line 177
    .line 178
    invoke-virtual {v9, v3}, LJ3/M$a;->a(LJ3/b$a;)Z

    .line 179
    .line 180
    .line 181
    move-result v10

    .line 182
    if-eqz v10, :cond_7

    .line 183
    .line 184
    invoke-interface {v5}, Ljava/util/Iterator;->remove()V

    .line 185
    .line 186
    .line 187
    iget-object v10, v9, LJ3/M$a;->a:Ljava/lang/String;

    .line 188
    .line 189
    iget-object v11, v2, LJ3/M;->f:Ljava/lang/String;

    .line 190
    .line 191
    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v10

    .line 195
    if-eqz v10, :cond_8

    .line 196
    .line 197
    invoke-virtual {v2, v9}, LJ3/M;->a(LJ3/M$a;)V

    .line 198
    .line 199
    .line 200
    goto :goto_6

    .line 201
    :catchall_1
    move-exception v0

    .line 202
    goto :goto_7

    .line 203
    :cond_8
    :goto_6
    iget-boolean v11, v9, LJ3/M$a;->e:Z

    .line 204
    .line 205
    if-eqz v11, :cond_7

    .line 206
    .line 207
    if-eqz v4, :cond_9

    .line 208
    .line 209
    if-eqz v10, :cond_9

    .line 210
    .line 211
    iget-boolean v10, v9, LJ3/M$a;->f:Z

    .line 212
    .line 213
    :cond_9
    iget-object v10, v2, LJ3/M;->d:LJ3/O0;

    .line 214
    .line 215
    iget-object v9, v9, LJ3/M$a;->a:Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {v10, v3, v9}, LJ3/O0;->i(LJ3/b$a;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    goto :goto_5

    .line 221
    :cond_a
    invoke-virtual {v2, v3}, LJ3/M;->d(LJ3/b$a;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 222
    .line 223
    .line 224
    monitor-exit v2

    .line 225
    goto :goto_8

    .line 226
    :goto_7
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 227
    throw v0

    .line 228
    :cond_b
    iget-object v2, v0, LJ3/O0;->c:LJ3/M;

    .line 229
    .line 230
    invoke-virtual {v2, v3}, LJ3/M;->e(LJ3/b$a;)V

    .line 231
    .line 232
    .line 233
    :goto_8
    add-int/2addr v1, v8

    .line 234
    goto/16 :goto_0

    .line 235
    .line 236
    :cond_c
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 237
    .line 238
    .line 239
    move-result-wide v2

    .line 240
    invoke-virtual {v6, v7}, LJ3/b$b;->a(I)Z

    .line 241
    .line 242
    .line 243
    move-result v1

    .line 244
    if-eqz v1, :cond_d

    .line 245
    .line 246
    iget-object v1, v6, LJ3/b$b;->b:Landroid/util/SparseArray;

    .line 247
    .line 248
    invoke-virtual {v1, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    check-cast v1, LJ3/b$a;

    .line 253
    .line 254
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 255
    .line 256
    .line 257
    iget-object v4, v0, LJ3/O0;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 258
    .line 259
    if-eqz v4, :cond_d

    .line 260
    .line 261
    iget-object v4, v1, LJ3/b$a;->b:Lz3/M;

    .line 262
    .line 263
    iget-object v1, v1, LJ3/b$a;->d:LR3/v$b;

    .line 264
    .line 265
    invoke-virtual {v0, v4, v1}, LJ3/O0;->h(Lz3/M;LR3/v$b;)V

    .line 266
    .line 267
    .line 268
    :cond_d
    const/4 v10, 0x2

    .line 269
    invoke-virtual {v6, v10}, LJ3/b$b;->a(I)Z

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    if-eqz v1, :cond_15

    .line 274
    .line 275
    iget-object v1, v0, LJ3/O0;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 276
    .line 277
    if-eqz v1, :cond_15

    .line 278
    .line 279
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/exoplayer/c;->A()Lz3/Q;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    iget-object v1, v1, Lz3/Q;->a:LUf/E;

    .line 284
    .line 285
    invoke-virtual {v1, v7}, LUf/E;->B(I)LUf/E$b;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    :cond_e
    invoke-virtual {v1}, LUf/a;->hasNext()Z

    .line 290
    .line 291
    .line 292
    move-result v5

    .line 293
    if-eqz v5, :cond_10

    .line 294
    .line 295
    invoke-virtual {v1}, LUf/a;->next()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v5

    .line 299
    check-cast v5, Lz3/Q$a;

    .line 300
    .line 301
    move v13, v7

    .line 302
    :goto_9
    iget v14, v5, Lz3/Q$a;->a:I

    .line 303
    .line 304
    if-ge v13, v14, :cond_e

    .line 305
    .line 306
    iget-object v14, v5, Lz3/Q$a;->e:[Z

    .line 307
    .line 308
    aget-boolean v14, v14, v13

    .line 309
    .line 310
    if-eqz v14, :cond_f

    .line 311
    .line 312
    iget-object v14, v5, Lz3/Q$a;->b:Lz3/N;

    .line 313
    .line 314
    iget-object v14, v14, Lz3/N;->d:[Lz3/r;

    .line 315
    .line 316
    aget-object v14, v14, v13

    .line 317
    .line 318
    iget-object v14, v14, Lz3/r;->s:Lz3/p;

    .line 319
    .line 320
    if-eqz v14, :cond_f

    .line 321
    .line 322
    goto :goto_a

    .line 323
    :cond_f
    add-int/2addr v13, v8

    .line 324
    goto :goto_9

    .line 325
    :cond_10
    const/4 v14, 0x0

    .line 326
    :goto_a
    if-eqz v14, :cond_15

    .line 327
    .line 328
    iget-object v1, v0, LJ3/O0;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 329
    .line 330
    sget v5, LC3/d0;->a:I

    .line 331
    .line 332
    invoke-static {v1}, LJ3/c0;->a(Ljava/lang/Object;)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    move v5, v7

    .line 337
    :goto_b
    iget v13, v14, Lz3/p;->d:I

    .line 338
    .line 339
    if-ge v5, v13, :cond_14

    .line 340
    .line 341
    iget-object v13, v14, Lz3/p;->a:[Lz3/p$b;

    .line 342
    .line 343
    aget-object v13, v13, v5

    .line 344
    .line 345
    iget-object v13, v13, Lz3/p$b;->b:Ljava/util/UUID;

    .line 346
    .line 347
    sget-object v15, Lz3/k;->e:Ljava/util/UUID;

    .line 348
    .line 349
    invoke-virtual {v13, v15}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v15

    .line 353
    if-eqz v15, :cond_11

    .line 354
    .line 355
    const/4 v5, 0x3

    .line 356
    goto :goto_c

    .line 357
    :cond_11
    sget-object v15, Lz3/k;->f:Ljava/util/UUID;

    .line 358
    .line 359
    invoke-virtual {v13, v15}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result v15

    .line 363
    if-eqz v15, :cond_12

    .line 364
    .line 365
    move v5, v10

    .line 366
    goto :goto_c

    .line 367
    :cond_12
    sget-object v15, Lz3/k;->d:Ljava/util/UUID;

    .line 368
    .line 369
    invoke-virtual {v13, v15}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v13

    .line 373
    if-eqz v13, :cond_13

    .line 374
    .line 375
    const/4 v5, 0x6

    .line 376
    goto :goto_c

    .line 377
    :cond_13
    add-int/2addr v5, v8

    .line 378
    goto :goto_b

    .line 379
    :cond_14
    move v5, v8

    .line 380
    :goto_c
    invoke-static {v1, v5}, LJ3/d0;->b(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    .line 381
    .line 382
    .line 383
    :cond_15
    const/16 v1, 0x3f3

    .line 384
    .line 385
    invoke-virtual {v6, v1}, LJ3/b$b;->a(I)Z

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    if-eqz v1, :cond_16

    .line 390
    .line 391
    iget v1, v0, LJ3/O0;->A:I

    .line 392
    .line 393
    add-int/2addr v1, v8

    .line 394
    iput v1, v0, LJ3/O0;->A:I

    .line 395
    .line 396
    :cond_16
    iget-object v1, v0, LJ3/O0;->o:Lz3/D;

    .line 397
    .line 398
    const/4 v14, 0x5

    .line 399
    const/4 v4, 0x4

    .line 400
    if-nez v1, :cond_17

    .line 401
    .line 402
    move/from16 v17, v4

    .line 403
    .line 404
    move v4, v10

    .line 405
    const/16 v16, 0x8

    .line 406
    .line 407
    const/16 v18, 0x7

    .line 408
    .line 409
    const/16 v19, 0x6

    .line 410
    .line 411
    const/16 v22, 0x9

    .line 412
    .line 413
    move v10, v8

    .line 414
    const/16 v8, 0xd

    .line 415
    .line 416
    goto/16 :goto_1c

    .line 417
    .line 418
    :cond_17
    iget v13, v0, LJ3/O0;->w:I

    .line 419
    .line 420
    if-ne v13, v4, :cond_18

    .line 421
    .line 422
    move v13, v8

    .line 423
    goto :goto_d

    .line 424
    :cond_18
    move v13, v7

    .line 425
    :goto_d
    iget v10, v1, Lz3/D;->a:I

    .line 426
    .line 427
    const/16 v15, 0x3e9

    .line 428
    .line 429
    if-ne v10, v15, :cond_19

    .line 430
    .line 431
    new-instance v10, LJ3/O0$a;

    .line 432
    .line 433
    const/16 v13, 0x14

    .line 434
    .line 435
    invoke-direct {v10, v13, v7}, LJ3/O0$a;-><init>(II)V

    .line 436
    .line 437
    .line 438
    move/from16 v17, v4

    .line 439
    .line 440
    const/16 v8, 0xd

    .line 441
    .line 442
    const/16 v16, 0x8

    .line 443
    .line 444
    :goto_e
    const/16 v18, 0x7

    .line 445
    .line 446
    const/16 v19, 0x6

    .line 447
    .line 448
    const/16 v22, 0x9

    .line 449
    .line 450
    goto/16 :goto_1b

    .line 451
    .line 452
    :cond_19
    instance-of v15, v1, LI3/k;

    .line 453
    .line 454
    if-eqz v15, :cond_1b

    .line 455
    .line 456
    move-object v15, v1

    .line 457
    check-cast v15, LI3/k;

    .line 458
    .line 459
    iget v4, v15, LI3/k;->k:I

    .line 460
    .line 461
    if-ne v4, v8, :cond_1a

    .line 462
    .line 463
    move v4, v8

    .line 464
    goto :goto_f

    .line 465
    :cond_1a
    move v4, v7

    .line 466
    :goto_f
    iget v15, v15, LI3/k;->H:I

    .line 467
    .line 468
    goto :goto_10

    .line 469
    :cond_1b
    move v4, v7

    .line 470
    move v15, v4

    .line 471
    :goto_10
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 472
    .line 473
    .line 474
    move-result-object v5

    .line 475
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 476
    .line 477
    .line 478
    instance-of v11, v5, Ljava/io/IOException;

    .line 479
    .line 480
    const/16 v20, 0x19

    .line 481
    .line 482
    const/16 v21, 0x1a

    .line 483
    .line 484
    const/16 v12, 0x18

    .line 485
    .line 486
    const/16 v9, 0x1b

    .line 487
    .line 488
    const/16 v8, 0x17

    .line 489
    .line 490
    if-eqz v11, :cond_30

    .line 491
    .line 492
    instance-of v4, v5, LF3/w;

    .line 493
    .line 494
    if-eqz v4, :cond_1c

    .line 495
    .line 496
    check-cast v5, LF3/w;

    .line 497
    .line 498
    new-instance v10, LJ3/O0$a;

    .line 499
    .line 500
    iget v4, v5, LF3/w;->c:I

    .line 501
    .line 502
    invoke-direct {v10, v14, v4}, LJ3/O0$a;-><init>(II)V

    .line 503
    .line 504
    .line 505
    :goto_11
    const/16 v8, 0xd

    .line 506
    .line 507
    const/16 v16, 0x8

    .line 508
    .line 509
    const/16 v17, 0x4

    .line 510
    .line 511
    goto :goto_e

    .line 512
    :cond_1c
    instance-of v4, v5, LF3/v;

    .line 513
    .line 514
    if-nez v4, :cond_1d

    .line 515
    .line 516
    instance-of v4, v5, Lz3/B;

    .line 517
    .line 518
    if-eqz v4, :cond_1e

    .line 519
    .line 520
    :cond_1d
    const/4 v4, 0x4

    .line 521
    const/16 v5, 0x8

    .line 522
    .line 523
    const/16 v8, 0x9

    .line 524
    .line 525
    const/4 v9, 0x7

    .line 526
    const/4 v11, 0x6

    .line 527
    goto/16 :goto_17

    .line 528
    .line 529
    :cond_1e
    instance-of v4, v5, LF3/u;

    .line 530
    .line 531
    if-nez v4, :cond_1f

    .line 532
    .line 533
    instance-of v11, v5, LF3/D$a;

    .line 534
    .line 535
    if-eqz v11, :cond_20

    .line 536
    .line 537
    :cond_1f
    const/16 v8, 0x9

    .line 538
    .line 539
    goto/16 :goto_14

    .line 540
    .line 541
    :cond_20
    const/16 v4, 0x3ea

    .line 542
    .line 543
    if-ne v10, v4, :cond_21

    .line 544
    .line 545
    new-instance v10, LJ3/O0$a;

    .line 546
    .line 547
    const/16 v4, 0x15

    .line 548
    .line 549
    invoke-direct {v10, v4, v7}, LJ3/O0$a;-><init>(II)V

    .line 550
    .line 551
    .line 552
    goto :goto_11

    .line 553
    :cond_21
    instance-of v4, v5, Landroidx/media3/exoplayer/drm/f$a;

    .line 554
    .line 555
    if-eqz v4, :cond_28

    .line 556
    .line 557
    invoke-virtual {v5}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 558
    .line 559
    .line 560
    move-result-object v4

    .line 561
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 562
    .line 563
    .line 564
    instance-of v5, v4, Landroid/media/MediaDrm$MediaDrmStateException;

    .line 565
    .line 566
    if-eqz v5, :cond_22

    .line 567
    .line 568
    check-cast v4, Landroid/media/MediaDrm$MediaDrmStateException;

    .line 569
    .line 570
    invoke-virtual {v4}, Landroid/media/MediaDrm$MediaDrmStateException;->getDiagnosticInfo()Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object v4

    .line 574
    invoke-static {v4}, LC3/d0;->x(Ljava/lang/String;)I

    .line 575
    .line 576
    .line 577
    move-result v4

    .line 578
    invoke-static {v4}, LC3/d0;->w(I)I

    .line 579
    .line 580
    .line 581
    move-result v5

    .line 582
    packed-switch v5, :pswitch_data_0

    .line 583
    .line 584
    .line 585
    goto :goto_12

    .line 586
    :pswitch_0
    move/from16 v9, v21

    .line 587
    .line 588
    goto :goto_12

    .line 589
    :pswitch_1
    move/from16 v9, v20

    .line 590
    .line 591
    goto :goto_12

    .line 592
    :pswitch_2
    const/16 v9, 0x1c

    .line 593
    .line 594
    goto :goto_12

    .line 595
    :pswitch_3
    move v9, v12

    .line 596
    :goto_12
    new-instance v10, LJ3/O0$a;

    .line 597
    .line 598
    invoke-direct {v10, v9, v4}, LJ3/O0$a;-><init>(II)V

    .line 599
    .line 600
    .line 601
    goto :goto_11

    .line 602
    :cond_22
    instance-of v5, v4, Landroid/media/MediaDrmResetException;

    .line 603
    .line 604
    if-eqz v5, :cond_23

    .line 605
    .line 606
    new-instance v10, LJ3/O0$a;

    .line 607
    .line 608
    invoke-direct {v10, v9, v7}, LJ3/O0$a;-><init>(II)V

    .line 609
    .line 610
    .line 611
    goto :goto_11

    .line 612
    :cond_23
    instance-of v5, v4, Landroid/media/NotProvisionedException;

    .line 613
    .line 614
    if-eqz v5, :cond_24

    .line 615
    .line 616
    new-instance v10, LJ3/O0$a;

    .line 617
    .line 618
    invoke-direct {v10, v12, v7}, LJ3/O0$a;-><init>(II)V

    .line 619
    .line 620
    .line 621
    goto :goto_11

    .line 622
    :cond_24
    instance-of v5, v4, Landroid/media/DeniedByServerException;

    .line 623
    .line 624
    if-eqz v5, :cond_25

    .line 625
    .line 626
    new-instance v10, LJ3/O0$a;

    .line 627
    .line 628
    const/16 v4, 0x1d

    .line 629
    .line 630
    invoke-direct {v10, v4, v7}, LJ3/O0$a;-><init>(II)V

    .line 631
    .line 632
    .line 633
    goto/16 :goto_11

    .line 634
    .line 635
    :cond_25
    instance-of v5, v4, Landroidx/media3/exoplayer/drm/z;

    .line 636
    .line 637
    if-eqz v5, :cond_26

    .line 638
    .line 639
    new-instance v10, LJ3/O0$a;

    .line 640
    .line 641
    invoke-direct {v10, v8, v7}, LJ3/O0$a;-><init>(II)V

    .line 642
    .line 643
    .line 644
    goto/16 :goto_11

    .line 645
    .line 646
    :cond_26
    instance-of v4, v4, Landroidx/media3/exoplayer/drm/b$c;

    .line 647
    .line 648
    if-eqz v4, :cond_27

    .line 649
    .line 650
    new-instance v10, LJ3/O0$a;

    .line 651
    .line 652
    const/16 v11, 0x1c

    .line 653
    .line 654
    invoke-direct {v10, v11, v7}, LJ3/O0$a;-><init>(II)V

    .line 655
    .line 656
    .line 657
    goto/16 :goto_11

    .line 658
    .line 659
    :cond_27
    new-instance v10, LJ3/O0$a;

    .line 660
    .line 661
    const/16 v4, 0x1e

    .line 662
    .line 663
    invoke-direct {v10, v4, v7}, LJ3/O0$a;-><init>(II)V

    .line 664
    .line 665
    .line 666
    goto/16 :goto_11

    .line 667
    .line 668
    :cond_28
    instance-of v4, v5, LF3/s$b;

    .line 669
    .line 670
    if-eqz v4, :cond_2a

    .line 671
    .line 672
    invoke-virtual {v5}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 673
    .line 674
    .line 675
    move-result-object v4

    .line 676
    instance-of v4, v4, Ljava/io/FileNotFoundException;

    .line 677
    .line 678
    if-eqz v4, :cond_2a

    .line 679
    .line 680
    invoke-virtual {v5}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 681
    .line 682
    .line 683
    move-result-object v4

    .line 684
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 685
    .line 686
    .line 687
    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 688
    .line 689
    .line 690
    move-result-object v4

    .line 691
    instance-of v5, v4, Landroid/system/ErrnoException;

    .line 692
    .line 693
    if-eqz v5, :cond_29

    .line 694
    .line 695
    check-cast v4, Landroid/system/ErrnoException;

    .line 696
    .line 697
    iget v4, v4, Landroid/system/ErrnoException;->errno:I

    .line 698
    .line 699
    sget v5, Landroid/system/OsConstants;->EACCES:I

    .line 700
    .line 701
    if-ne v4, v5, :cond_29

    .line 702
    .line 703
    new-instance v10, LJ3/O0$a;

    .line 704
    .line 705
    const/16 v4, 0x20

    .line 706
    .line 707
    invoke-direct {v10, v4, v7}, LJ3/O0$a;-><init>(II)V

    .line 708
    .line 709
    .line 710
    goto/16 :goto_11

    .line 711
    .line 712
    :cond_29
    new-instance v10, LJ3/O0$a;

    .line 713
    .line 714
    const/16 v4, 0x1f

    .line 715
    .line 716
    invoke-direct {v10, v4, v7}, LJ3/O0$a;-><init>(II)V

    .line 717
    .line 718
    .line 719
    goto/16 :goto_11

    .line 720
    .line 721
    :cond_2a
    new-instance v10, LJ3/O0$a;

    .line 722
    .line 723
    const/16 v8, 0x9

    .line 724
    .line 725
    invoke-direct {v10, v8, v7}, LJ3/O0$a;-><init>(II)V

    .line 726
    .line 727
    .line 728
    :goto_13
    move/from16 v22, v8

    .line 729
    .line 730
    const/16 v8, 0xd

    .line 731
    .line 732
    const/16 v16, 0x8

    .line 733
    .line 734
    const/16 v17, 0x4

    .line 735
    .line 736
    const/16 v18, 0x7

    .line 737
    .line 738
    const/16 v19, 0x6

    .line 739
    .line 740
    goto/16 :goto_1b

    .line 741
    .line 742
    :goto_14
    iget-object v9, v0, LJ3/O0;->a:Landroid/content/Context;

    .line 743
    .line 744
    invoke-static {v9}, LC3/F;->a(Landroid/content/Context;)LC3/F;

    .line 745
    .line 746
    .line 747
    move-result-object v9

    .line 748
    invoke-virtual {v9}, LC3/F;->b()I

    .line 749
    .line 750
    .line 751
    move-result v9

    .line 752
    const/4 v10, 0x1

    .line 753
    if-ne v9, v10, :cond_2b

    .line 754
    .line 755
    new-instance v10, LJ3/O0$a;

    .line 756
    .line 757
    const/4 v4, 0x3

    .line 758
    invoke-direct {v10, v4, v7}, LJ3/O0$a;-><init>(II)V

    .line 759
    .line 760
    .line 761
    goto :goto_13

    .line 762
    :cond_2b
    invoke-virtual {v5}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 763
    .line 764
    .line 765
    move-result-object v9

    .line 766
    instance-of v10, v9, Ljava/net/UnknownHostException;

    .line 767
    .line 768
    if-eqz v10, :cond_2c

    .line 769
    .line 770
    new-instance v10, LJ3/O0$a;

    .line 771
    .line 772
    const/4 v11, 0x6

    .line 773
    invoke-direct {v10, v11, v7}, LJ3/O0$a;-><init>(II)V

    .line 774
    .line 775
    .line 776
    move/from16 v22, v8

    .line 777
    .line 778
    move/from16 v19, v11

    .line 779
    .line 780
    const/16 v8, 0xd

    .line 781
    .line 782
    const/16 v16, 0x8

    .line 783
    .line 784
    const/16 v17, 0x4

    .line 785
    .line 786
    const/16 v18, 0x7

    .line 787
    .line 788
    goto/16 :goto_1b

    .line 789
    .line 790
    :cond_2c
    const/4 v11, 0x6

    .line 791
    instance-of v9, v9, Ljava/net/SocketTimeoutException;

    .line 792
    .line 793
    if-eqz v9, :cond_2d

    .line 794
    .line 795
    new-instance v10, LJ3/O0$a;

    .line 796
    .line 797
    const/4 v9, 0x7

    .line 798
    invoke-direct {v10, v9, v7}, LJ3/O0$a;-><init>(II)V

    .line 799
    .line 800
    .line 801
    move/from16 v22, v8

    .line 802
    .line 803
    move/from16 v18, v9

    .line 804
    .line 805
    move/from16 v19, v11

    .line 806
    .line 807
    const/16 v8, 0xd

    .line 808
    .line 809
    const/16 v16, 0x8

    .line 810
    .line 811
    const/16 v17, 0x4

    .line 812
    .line 813
    goto/16 :goto_1b

    .line 814
    .line 815
    :cond_2d
    const/4 v9, 0x7

    .line 816
    if-eqz v4, :cond_2e

    .line 817
    .line 818
    check-cast v5, LF3/u;

    .line 819
    .line 820
    iget v4, v5, LF3/u;->b:I

    .line 821
    .line 822
    const/4 v10, 0x1

    .line 823
    if-ne v4, v10, :cond_2e

    .line 824
    .line 825
    new-instance v10, LJ3/O0$a;

    .line 826
    .line 827
    const/4 v4, 0x4

    .line 828
    invoke-direct {v10, v4, v7}, LJ3/O0$a;-><init>(II)V

    .line 829
    .line 830
    .line 831
    move/from16 v17, v4

    .line 832
    .line 833
    move/from16 v22, v8

    .line 834
    .line 835
    move/from16 v18, v9

    .line 836
    .line 837
    move/from16 v19, v11

    .line 838
    .line 839
    const/16 v8, 0xd

    .line 840
    .line 841
    const/16 v16, 0x8

    .line 842
    .line 843
    goto/16 :goto_1b

    .line 844
    .line 845
    :cond_2e
    const/4 v4, 0x4

    .line 846
    new-instance v10, LJ3/O0$a;

    .line 847
    .line 848
    const/16 v5, 0x8

    .line 849
    .line 850
    invoke-direct {v10, v5, v7}, LJ3/O0$a;-><init>(II)V

    .line 851
    .line 852
    .line 853
    :goto_15
    move/from16 v17, v4

    .line 854
    .line 855
    move/from16 v16, v5

    .line 856
    .line 857
    move/from16 v22, v8

    .line 858
    .line 859
    move/from16 v18, v9

    .line 860
    .line 861
    move/from16 v19, v11

    .line 862
    .line 863
    :goto_16
    const/16 v8, 0xd

    .line 864
    .line 865
    goto/16 :goto_1b

    .line 866
    .line 867
    :goto_17
    new-instance v10, LJ3/O0$a;

    .line 868
    .line 869
    if-eqz v13, :cond_2f

    .line 870
    .line 871
    const/16 v12, 0xa

    .line 872
    .line 873
    goto :goto_18

    .line 874
    :cond_2f
    const/16 v12, 0xb

    .line 875
    .line 876
    :goto_18
    invoke-direct {v10, v12, v7}, LJ3/O0$a;-><init>(II)V

    .line 877
    .line 878
    .line 879
    goto :goto_15

    .line 880
    :cond_30
    const/16 v11, 0x1c

    .line 881
    .line 882
    const/16 v16, 0x8

    .line 883
    .line 884
    const/16 v17, 0x4

    .line 885
    .line 886
    const/16 v18, 0x7

    .line 887
    .line 888
    const/16 v19, 0x6

    .line 889
    .line 890
    const/16 v22, 0x9

    .line 891
    .line 892
    if-eqz v4, :cond_32

    .line 893
    .line 894
    if-eqz v15, :cond_31

    .line 895
    .line 896
    const/4 v10, 0x1

    .line 897
    if-ne v15, v10, :cond_32

    .line 898
    .line 899
    :cond_31
    new-instance v10, LJ3/O0$a;

    .line 900
    .line 901
    const/16 v4, 0x23

    .line 902
    .line 903
    invoke-direct {v10, v4, v7}, LJ3/O0$a;-><init>(II)V

    .line 904
    .line 905
    .line 906
    goto :goto_16

    .line 907
    :cond_32
    if-eqz v4, :cond_33

    .line 908
    .line 909
    const/4 v10, 0x3

    .line 910
    if-ne v15, v10, :cond_33

    .line 911
    .line 912
    new-instance v10, LJ3/O0$a;

    .line 913
    .line 914
    const/16 v4, 0xf

    .line 915
    .line 916
    invoke-direct {v10, v4, v7}, LJ3/O0$a;-><init>(II)V

    .line 917
    .line 918
    .line 919
    goto :goto_16

    .line 920
    :cond_33
    if-eqz v4, :cond_34

    .line 921
    .line 922
    const/4 v4, 0x2

    .line 923
    if-ne v15, v4, :cond_34

    .line 924
    .line 925
    new-instance v10, LJ3/O0$a;

    .line 926
    .line 927
    invoke-direct {v10, v8, v7}, LJ3/O0$a;-><init>(II)V

    .line 928
    .line 929
    .line 930
    goto :goto_16

    .line 931
    :cond_34
    instance-of v4, v5, LO3/u$a;

    .line 932
    .line 933
    if-eqz v4, :cond_35

    .line 934
    .line 935
    check-cast v5, LO3/u$a;

    .line 936
    .line 937
    iget-object v4, v5, LO3/u$a;->d:Ljava/lang/String;

    .line 938
    .line 939
    invoke-static {v4}, LC3/d0;->x(Ljava/lang/String;)I

    .line 940
    .line 941
    .line 942
    move-result v4

    .line 943
    new-instance v10, LJ3/O0$a;

    .line 944
    .line 945
    const/16 v8, 0xd

    .line 946
    .line 947
    invoke-direct {v10, v8, v4}, LJ3/O0$a;-><init>(II)V

    .line 948
    .line 949
    .line 950
    goto/16 :goto_1b

    .line 951
    .line 952
    :cond_35
    const/16 v8, 0xd

    .line 953
    .line 954
    instance-of v4, v5, LO3/q;

    .line 955
    .line 956
    const/16 v10, 0xe

    .line 957
    .line 958
    if-eqz v4, :cond_36

    .line 959
    .line 960
    check-cast v5, LO3/q;

    .line 961
    .line 962
    new-instance v4, LJ3/O0$a;

    .line 963
    .line 964
    iget v5, v5, LO3/q;->a:I

    .line 965
    .line 966
    invoke-direct {v4, v10, v5}, LJ3/O0$a;-><init>(II)V

    .line 967
    .line 968
    .line 969
    :goto_19
    move-object v10, v4

    .line 970
    goto :goto_1b

    .line 971
    :cond_36
    instance-of v4, v5, Ljava/lang/OutOfMemoryError;

    .line 972
    .line 973
    if-eqz v4, :cond_37

    .line 974
    .line 975
    new-instance v4, LJ3/O0$a;

    .line 976
    .line 977
    invoke-direct {v4, v10, v7}, LJ3/O0$a;-><init>(II)V

    .line 978
    .line 979
    .line 980
    goto :goto_19

    .line 981
    :cond_37
    instance-of v4, v5, LK3/s;

    .line 982
    .line 983
    if-eqz v4, :cond_38

    .line 984
    .line 985
    check-cast v5, LK3/s;

    .line 986
    .line 987
    new-instance v10, LJ3/O0$a;

    .line 988
    .line 989
    const/16 v4, 0x11

    .line 990
    .line 991
    invoke-direct {v10, v4, v7}, LJ3/O0$a;-><init>(II)V

    .line 992
    .line 993
    .line 994
    goto :goto_1b

    .line 995
    :cond_38
    instance-of v4, v5, LK3/u;

    .line 996
    .line 997
    if-eqz v4, :cond_39

    .line 998
    .line 999
    check-cast v5, LK3/u;

    .line 1000
    .line 1001
    new-instance v10, LJ3/O0$a;

    .line 1002
    .line 1003
    const/16 v4, 0x12

    .line 1004
    .line 1005
    iget v5, v5, LK3/u;->a:I

    .line 1006
    .line 1007
    invoke-direct {v10, v4, v5}, LJ3/O0$a;-><init>(II)V

    .line 1008
    .line 1009
    .line 1010
    goto :goto_1b

    .line 1011
    :cond_39
    instance-of v4, v5, Landroid/media/MediaCodec$CryptoException;

    .line 1012
    .line 1013
    if-eqz v4, :cond_3a

    .line 1014
    .line 1015
    check-cast v5, Landroid/media/MediaCodec$CryptoException;

    .line 1016
    .line 1017
    invoke-virtual {v5}, Landroid/media/MediaCodec$CryptoException;->getErrorCode()I

    .line 1018
    .line 1019
    .line 1020
    move-result v4

    .line 1021
    invoke-static {v4}, LC3/d0;->w(I)I

    .line 1022
    .line 1023
    .line 1024
    move-result v5

    .line 1025
    packed-switch v5, :pswitch_data_1

    .line 1026
    .line 1027
    .line 1028
    goto :goto_1a

    .line 1029
    :pswitch_4
    move/from16 v9, v21

    .line 1030
    .line 1031
    goto :goto_1a

    .line 1032
    :pswitch_5
    move/from16 v9, v20

    .line 1033
    .line 1034
    goto :goto_1a

    .line 1035
    :pswitch_6
    move v9, v11

    .line 1036
    goto :goto_1a

    .line 1037
    :pswitch_7
    move v9, v12

    .line 1038
    :goto_1a
    new-instance v10, LJ3/O0$a;

    .line 1039
    .line 1040
    invoke-direct {v10, v9, v4}, LJ3/O0$a;-><init>(II)V

    .line 1041
    .line 1042
    .line 1043
    goto :goto_1b

    .line 1044
    :cond_3a
    new-instance v10, LJ3/O0$a;

    .line 1045
    .line 1046
    const/16 v4, 0x16

    .line 1047
    .line 1048
    invoke-direct {v10, v4, v7}, LJ3/O0$a;-><init>(II)V

    .line 1049
    .line 1050
    .line 1051
    :goto_1b
    invoke-static {}, LJ3/u0;->b()Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v4

    .line 1055
    iget-wide v11, v0, LJ3/O0;->e:J

    .line 1056
    .line 1057
    sub-long v11, v2, v11

    .line 1058
    .line 1059
    invoke-static {v4, v11, v12}, LC3/C;->b(Landroid/media/metrics/PlaybackErrorEvent$Builder;J)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v4

    .line 1063
    iget v5, v10, LJ3/O0$a;->a:I

    .line 1064
    .line 1065
    invoke-static {v4, v5}, LC3/D;->c(Landroid/media/metrics/PlaybackErrorEvent$Builder;I)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v4

    .line 1069
    iget v5, v10, LJ3/O0$a;->b:I

    .line 1070
    .line 1071
    invoke-static {v4, v5}, LJ3/g0;->b(Landroid/media/metrics/PlaybackErrorEvent$Builder;I)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v4

    .line 1075
    invoke-static {v4, v1}, LJ3/h0;->b(Landroid/media/metrics/PlaybackErrorEvent$Builder;Ljava/lang/Exception;)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v1

    .line 1079
    invoke-static {v1}, LJ3/j0;->b(Landroid/media/metrics/PlaybackErrorEvent$Builder;)Landroid/media/metrics/PlaybackErrorEvent;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v1

    .line 1083
    new-instance v4, LJ3/M0;

    .line 1084
    .line 1085
    invoke-direct {v4, v0, v1}, LJ3/M0;-><init>(LJ3/O0;Landroid/media/metrics/PlaybackErrorEvent;)V

    .line 1086
    .line 1087
    .line 1088
    iget-object v1, v0, LJ3/O0;->b:Ljava/util/concurrent/Executor;

    .line 1089
    .line 1090
    invoke-interface {v1, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 1091
    .line 1092
    .line 1093
    const/4 v10, 0x1

    .line 1094
    iput-boolean v10, v0, LJ3/O0;->B:Z

    .line 1095
    .line 1096
    const/4 v4, 0x0

    .line 1097
    iput-object v4, v0, LJ3/O0;->o:Lz3/D;

    .line 1098
    .line 1099
    const/4 v4, 0x2

    .line 1100
    :goto_1c
    invoke-virtual {v6, v4}, LJ3/b$b;->a(I)Z

    .line 1101
    .line 1102
    .line 1103
    move-result v1

    .line 1104
    if-eqz v1, :cond_3b

    .line 1105
    .line 1106
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/exoplayer/c;->A()Lz3/Q;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v1

    .line 1110
    invoke-virtual {v1, v4}, Lz3/Q;->a(I)Z

    .line 1111
    .line 1112
    .line 1113
    move-result v5

    .line 1114
    invoke-virtual {v1, v10}, Lz3/Q;->a(I)Z

    .line 1115
    .line 1116
    .line 1117
    move-result v9

    .line 1118
    const/4 v4, 0x3

    .line 1119
    invoke-virtual {v1, v4}, Lz3/Q;->a(I)Z

    .line 1120
    .line 1121
    .line 1122
    move-result v10

    .line 1123
    if-nez v5, :cond_3c

    .line 1124
    .line 1125
    if-nez v9, :cond_3c

    .line 1126
    .line 1127
    if-eqz v10, :cond_3b

    .line 1128
    .line 1129
    goto :goto_1d

    .line 1130
    :cond_3b
    move/from16 v11, v17

    .line 1131
    .line 1132
    const/4 v9, 0x0

    .line 1133
    goto :goto_24

    .line 1134
    :cond_3c
    :goto_1d
    if-nez v5, :cond_3f

    .line 1135
    .line 1136
    iget-object v1, v0, LJ3/O0;->s:Lz3/r;

    .line 1137
    .line 1138
    const/4 v4, 0x0

    .line 1139
    invoke-static {v1, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1140
    .line 1141
    .line 1142
    move-result v1

    .line 1143
    if-eqz v1, :cond_3d

    .line 1144
    .line 1145
    move/from16 v11, v17

    .line 1146
    .line 1147
    goto :goto_1f

    .line 1148
    :cond_3d
    iget-object v1, v0, LJ3/O0;->s:Lz3/r;

    .line 1149
    .line 1150
    if-nez v1, :cond_3e

    .line 1151
    .line 1152
    const/4 v5, 0x1

    .line 1153
    goto :goto_1e

    .line 1154
    :cond_3e
    move v5, v7

    .line 1155
    :goto_1e
    iput-object v4, v0, LJ3/O0;->s:Lz3/r;

    .line 1156
    .line 1157
    const/4 v1, 0x1

    .line 1158
    move/from16 v11, v17

    .line 1159
    .line 1160
    invoke-virtual/range {v0 .. v5}, LJ3/O0;->j(IJLz3/r;I)V

    .line 1161
    .line 1162
    .line 1163
    goto :goto_1f

    .line 1164
    :cond_3f
    move/from16 v11, v17

    .line 1165
    .line 1166
    const/4 v4, 0x0

    .line 1167
    :goto_1f
    if-nez v9, :cond_42

    .line 1168
    .line 1169
    iget-object v1, v0, LJ3/O0;->t:Lz3/r;

    .line 1170
    .line 1171
    invoke-static {v1, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1172
    .line 1173
    .line 1174
    move-result v1

    .line 1175
    if-eqz v1, :cond_40

    .line 1176
    .line 1177
    goto :goto_21

    .line 1178
    :cond_40
    iget-object v1, v0, LJ3/O0;->t:Lz3/r;

    .line 1179
    .line 1180
    if-nez v1, :cond_41

    .line 1181
    .line 1182
    const/4 v5, 0x1

    .line 1183
    goto :goto_20

    .line 1184
    :cond_41
    move v5, v7

    .line 1185
    :goto_20
    iput-object v4, v0, LJ3/O0;->t:Lz3/r;

    .line 1186
    .line 1187
    const/4 v1, 0x0

    .line 1188
    invoke-virtual/range {v0 .. v5}, LJ3/O0;->j(IJLz3/r;I)V

    .line 1189
    .line 1190
    .line 1191
    :cond_42
    :goto_21
    if-nez v10, :cond_45

    .line 1192
    .line 1193
    iget-object v1, v0, LJ3/O0;->u:Lz3/r;

    .line 1194
    .line 1195
    invoke-static {v1, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1196
    .line 1197
    .line 1198
    move-result v1

    .line 1199
    if-eqz v1, :cond_43

    .line 1200
    .line 1201
    goto :goto_23

    .line 1202
    :cond_43
    iget-object v1, v0, LJ3/O0;->u:Lz3/r;

    .line 1203
    .line 1204
    if-nez v1, :cond_44

    .line 1205
    .line 1206
    const/4 v5, 0x1

    .line 1207
    goto :goto_22

    .line 1208
    :cond_44
    move v5, v7

    .line 1209
    :goto_22
    iput-object v4, v0, LJ3/O0;->u:Lz3/r;

    .line 1210
    .line 1211
    const/4 v1, 0x2

    .line 1212
    invoke-virtual/range {v0 .. v5}, LJ3/O0;->j(IJLz3/r;I)V

    .line 1213
    .line 1214
    .line 1215
    :cond_45
    :goto_23
    move-object v9, v4

    .line 1216
    :goto_24
    iget-object v1, v0, LJ3/O0;->p:LJ3/O0$b;

    .line 1217
    .line 1218
    invoke-virtual {v0, v1}, LJ3/O0;->f(LJ3/O0$b;)Z

    .line 1219
    .line 1220
    .line 1221
    move-result v1

    .line 1222
    if-eqz v1, :cond_48

    .line 1223
    .line 1224
    iget-object v1, v0, LJ3/O0;->p:LJ3/O0$b;

    .line 1225
    .line 1226
    iget-object v4, v1, LJ3/O0$b;->a:Lz3/r;

    .line 1227
    .line 1228
    iget v5, v4, Lz3/r;->w:I

    .line 1229
    .line 1230
    const/4 v10, -0x1

    .line 1231
    if-eq v5, v10, :cond_48

    .line 1232
    .line 1233
    iget v1, v1, LJ3/O0$b;->b:I

    .line 1234
    .line 1235
    iget-object v5, v0, LJ3/O0;->s:Lz3/r;

    .line 1236
    .line 1237
    invoke-static {v5, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1238
    .line 1239
    .line 1240
    move-result v5

    .line 1241
    if-eqz v5, :cond_46

    .line 1242
    .line 1243
    goto :goto_26

    .line 1244
    :cond_46
    iget-object v5, v0, LJ3/O0;->s:Lz3/r;

    .line 1245
    .line 1246
    if-nez v5, :cond_47

    .line 1247
    .line 1248
    if-nez v1, :cond_47

    .line 1249
    .line 1250
    const/4 v5, 0x1

    .line 1251
    goto :goto_25

    .line 1252
    :cond_47
    move v5, v1

    .line 1253
    :goto_25
    iput-object v4, v0, LJ3/O0;->s:Lz3/r;

    .line 1254
    .line 1255
    const/4 v1, 0x1

    .line 1256
    invoke-virtual/range {v0 .. v5}, LJ3/O0;->j(IJLz3/r;I)V

    .line 1257
    .line 1258
    .line 1259
    :goto_26
    iput-object v9, v0, LJ3/O0;->p:LJ3/O0$b;

    .line 1260
    .line 1261
    :cond_48
    iget-object v1, v0, LJ3/O0;->q:LJ3/O0$b;

    .line 1262
    .line 1263
    invoke-virtual {v0, v1}, LJ3/O0;->f(LJ3/O0$b;)Z

    .line 1264
    .line 1265
    .line 1266
    move-result v1

    .line 1267
    if-eqz v1, :cond_4b

    .line 1268
    .line 1269
    iget-object v1, v0, LJ3/O0;->q:LJ3/O0$b;

    .line 1270
    .line 1271
    iget-object v4, v1, LJ3/O0$b;->a:Lz3/r;

    .line 1272
    .line 1273
    iget v1, v1, LJ3/O0$b;->b:I

    .line 1274
    .line 1275
    iget-object v5, v0, LJ3/O0;->t:Lz3/r;

    .line 1276
    .line 1277
    invoke-static {v5, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1278
    .line 1279
    .line 1280
    move-result v5

    .line 1281
    if-eqz v5, :cond_49

    .line 1282
    .line 1283
    goto :goto_28

    .line 1284
    :cond_49
    iget-object v5, v0, LJ3/O0;->t:Lz3/r;

    .line 1285
    .line 1286
    if-nez v5, :cond_4a

    .line 1287
    .line 1288
    if-nez v1, :cond_4a

    .line 1289
    .line 1290
    const/4 v5, 0x1

    .line 1291
    goto :goto_27

    .line 1292
    :cond_4a
    move v5, v1

    .line 1293
    :goto_27
    iput-object v4, v0, LJ3/O0;->t:Lz3/r;

    .line 1294
    .line 1295
    const/4 v1, 0x0

    .line 1296
    invoke-virtual/range {v0 .. v5}, LJ3/O0;->j(IJLz3/r;I)V

    .line 1297
    .line 1298
    .line 1299
    :goto_28
    iput-object v9, v0, LJ3/O0;->q:LJ3/O0$b;

    .line 1300
    .line 1301
    :cond_4b
    iget-object v1, v0, LJ3/O0;->r:LJ3/O0$b;

    .line 1302
    .line 1303
    invoke-virtual {v0, v1}, LJ3/O0;->f(LJ3/O0$b;)Z

    .line 1304
    .line 1305
    .line 1306
    move-result v1

    .line 1307
    if-eqz v1, :cond_4e

    .line 1308
    .line 1309
    iget-object v1, v0, LJ3/O0;->r:LJ3/O0$b;

    .line 1310
    .line 1311
    iget-object v4, v1, LJ3/O0$b;->a:Lz3/r;

    .line 1312
    .line 1313
    iget v1, v1, LJ3/O0$b;->b:I

    .line 1314
    .line 1315
    iget-object v5, v0, LJ3/O0;->u:Lz3/r;

    .line 1316
    .line 1317
    invoke-static {v5, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1318
    .line 1319
    .line 1320
    move-result v5

    .line 1321
    if-eqz v5, :cond_4c

    .line 1322
    .line 1323
    goto :goto_2a

    .line 1324
    :cond_4c
    iget-object v5, v0, LJ3/O0;->u:Lz3/r;

    .line 1325
    .line 1326
    if-nez v5, :cond_4d

    .line 1327
    .line 1328
    if-nez v1, :cond_4d

    .line 1329
    .line 1330
    const/4 v5, 0x1

    .line 1331
    goto :goto_29

    .line 1332
    :cond_4d
    move v5, v1

    .line 1333
    :goto_29
    iput-object v4, v0, LJ3/O0;->u:Lz3/r;

    .line 1334
    .line 1335
    const/4 v1, 0x2

    .line 1336
    invoke-virtual/range {v0 .. v5}, LJ3/O0;->j(IJLz3/r;I)V

    .line 1337
    .line 1338
    .line 1339
    :goto_2a
    iput-object v9, v0, LJ3/O0;->r:LJ3/O0$b;

    .line 1340
    .line 1341
    :cond_4e
    iget-object v1, v0, LJ3/O0;->a:Landroid/content/Context;

    .line 1342
    .line 1343
    invoke-static {v1}, LC3/F;->a(Landroid/content/Context;)LC3/F;

    .line 1344
    .line 1345
    .line 1346
    move-result-object v1

    .line 1347
    invoke-virtual {v1}, LC3/F;->b()I

    .line 1348
    .line 1349
    .line 1350
    move-result v1

    .line 1351
    packed-switch v1, :pswitch_data_2

    .line 1352
    .line 1353
    .line 1354
    :pswitch_8
    const/4 v15, 0x1

    .line 1355
    goto :goto_2b

    .line 1356
    :pswitch_9
    move/from16 v15, v18

    .line 1357
    .line 1358
    goto :goto_2b

    .line 1359
    :pswitch_a
    move/from16 v15, v16

    .line 1360
    .line 1361
    goto :goto_2b

    .line 1362
    :pswitch_b
    const/4 v15, 0x3

    .line 1363
    goto :goto_2b

    .line 1364
    :pswitch_c
    move/from16 v15, v19

    .line 1365
    .line 1366
    goto :goto_2b

    .line 1367
    :pswitch_d
    move v15, v14

    .line 1368
    goto :goto_2b

    .line 1369
    :pswitch_e
    move v15, v11

    .line 1370
    goto :goto_2b

    .line 1371
    :pswitch_f
    const/4 v15, 0x2

    .line 1372
    goto :goto_2b

    .line 1373
    :pswitch_10
    move/from16 v15, v22

    .line 1374
    .line 1375
    goto :goto_2b

    .line 1376
    :pswitch_11
    move v15, v7

    .line 1377
    :goto_2b
    iget v1, v0, LJ3/O0;->n:I

    .line 1378
    .line 1379
    if-eq v15, v1, :cond_4f

    .line 1380
    .line 1381
    iput v15, v0, LJ3/O0;->n:I

    .line 1382
    .line 1383
    invoke-static {}, LJ3/t0;->a()Landroid/media/metrics/NetworkEvent$Builder;

    .line 1384
    .line 1385
    .line 1386
    move-result-object v1

    .line 1387
    invoke-static {v1, v15}, LJ3/Y;->a(Landroid/media/metrics/NetworkEvent$Builder;I)Landroid/media/metrics/NetworkEvent$Builder;

    .line 1388
    .line 1389
    .line 1390
    move-result-object v1

    .line 1391
    iget-wide v4, v0, LJ3/O0;->e:J

    .line 1392
    .line 1393
    sub-long v4, v2, v4

    .line 1394
    .line 1395
    invoke-static {v1, v4, v5}, LJ3/a0;->a(Landroid/media/metrics/NetworkEvent$Builder;J)Landroid/media/metrics/NetworkEvent$Builder;

    .line 1396
    .line 1397
    .line 1398
    move-result-object v1

    .line 1399
    invoke-static {v1}, LJ3/b0;->a(Landroid/media/metrics/NetworkEvent$Builder;)Landroid/media/metrics/NetworkEvent;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v1

    .line 1403
    new-instance v4, LJ3/L0;

    .line 1404
    .line 1405
    invoke-direct {v4, v0, v7, v1}, LJ3/L0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1406
    .line 1407
    .line 1408
    iget-object v1, v0, LJ3/O0;->b:Ljava/util/concurrent/Executor;

    .line 1409
    .line 1410
    invoke-interface {v1, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 1411
    .line 1412
    .line 1413
    :cond_4f
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/exoplayer/c;->getPlaybackState()I

    .line 1414
    .line 1415
    .line 1416
    move-result v1

    .line 1417
    const/4 v4, 0x2

    .line 1418
    if-eq v1, v4, :cond_50

    .line 1419
    .line 1420
    iput-boolean v7, v0, LJ3/O0;->v:Z

    .line 1421
    .line 1422
    :cond_50
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/exoplayer/c;->a()LI3/k;

    .line 1423
    .line 1424
    .line 1425
    move-result-object v1

    .line 1426
    if-nez v1, :cond_51

    .line 1427
    .line 1428
    iput-boolean v7, v0, LJ3/O0;->x:Z

    .line 1429
    .line 1430
    const/16 v1, 0xa

    .line 1431
    .line 1432
    goto :goto_2c

    .line 1433
    :cond_51
    const/16 v1, 0xa

    .line 1434
    .line 1435
    invoke-virtual {v6, v1}, LJ3/b$b;->a(I)Z

    .line 1436
    .line 1437
    .line 1438
    move-result v4

    .line 1439
    if-eqz v4, :cond_52

    .line 1440
    .line 1441
    const/4 v10, 0x1

    .line 1442
    iput-boolean v10, v0, LJ3/O0;->x:Z

    .line 1443
    .line 1444
    :cond_52
    :goto_2c
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/exoplayer/c;->getPlaybackState()I

    .line 1445
    .line 1446
    .line 1447
    move-result v4

    .line 1448
    iget-boolean v5, v0, LJ3/O0;->v:Z

    .line 1449
    .line 1450
    if-eqz v5, :cond_53

    .line 1451
    .line 1452
    move v9, v14

    .line 1453
    :goto_2d
    const/4 v10, 0x1

    .line 1454
    goto/16 :goto_2f

    .line 1455
    .line 1456
    :cond_53
    iget-boolean v5, v0, LJ3/O0;->x:Z

    .line 1457
    .line 1458
    if-eqz v5, :cond_54

    .line 1459
    .line 1460
    move v9, v8

    .line 1461
    goto :goto_2d

    .line 1462
    :cond_54
    if-ne v4, v11, :cond_55

    .line 1463
    .line 1464
    const/16 v9, 0xb

    .line 1465
    .line 1466
    goto :goto_2d

    .line 1467
    :cond_55
    const/16 v9, 0xc

    .line 1468
    .line 1469
    const/4 v5, 0x2

    .line 1470
    if-ne v4, v5, :cond_5a

    .line 1471
    .line 1472
    iget v4, v0, LJ3/O0;->m:I

    .line 1473
    .line 1474
    if-eqz v4, :cond_59

    .line 1475
    .line 1476
    if-eq v4, v5, :cond_59

    .line 1477
    .line 1478
    if-ne v4, v9, :cond_56

    .line 1479
    .line 1480
    goto :goto_2e

    .line 1481
    :cond_56
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/exoplayer/c;->getPlayWhenReady()Z

    .line 1482
    .line 1483
    .line 1484
    move-result v4

    .line 1485
    if-nez v4, :cond_57

    .line 1486
    .line 1487
    move/from16 v9, v18

    .line 1488
    .line 1489
    goto :goto_2d

    .line 1490
    :cond_57
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/exoplayer/c;->getPlaybackSuppressionReason()I

    .line 1491
    .line 1492
    .line 1493
    move-result v4

    .line 1494
    if-eqz v4, :cond_58

    .line 1495
    .line 1496
    move v9, v1

    .line 1497
    goto :goto_2d

    .line 1498
    :cond_58
    move/from16 v9, v19

    .line 1499
    .line 1500
    goto :goto_2d

    .line 1501
    :cond_59
    :goto_2e
    move v9, v5

    .line 1502
    goto :goto_2d

    .line 1503
    :cond_5a
    const/4 v10, 0x3

    .line 1504
    if-ne v4, v10, :cond_5d

    .line 1505
    .line 1506
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/exoplayer/c;->getPlayWhenReady()Z

    .line 1507
    .line 1508
    .line 1509
    move-result v1

    .line 1510
    if-nez v1, :cond_5b

    .line 1511
    .line 1512
    move v9, v11

    .line 1513
    goto :goto_2d

    .line 1514
    :cond_5b
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/exoplayer/c;->getPlaybackSuppressionReason()I

    .line 1515
    .line 1516
    .line 1517
    move-result v1

    .line 1518
    if-eqz v1, :cond_5c

    .line 1519
    .line 1520
    move/from16 v9, v22

    .line 1521
    .line 1522
    goto :goto_2d

    .line 1523
    :cond_5c
    move v9, v10

    .line 1524
    goto :goto_2d

    .line 1525
    :cond_5d
    const/4 v10, 0x1

    .line 1526
    if-ne v4, v10, :cond_5e

    .line 1527
    .line 1528
    iget v1, v0, LJ3/O0;->m:I

    .line 1529
    .line 1530
    if-eqz v1, :cond_5e

    .line 1531
    .line 1532
    goto :goto_2f

    .line 1533
    :cond_5e
    iget v9, v0, LJ3/O0;->m:I

    .line 1534
    .line 1535
    :goto_2f
    iget v1, v0, LJ3/O0;->m:I

    .line 1536
    .line 1537
    if-eq v1, v9, :cond_5f

    .line 1538
    .line 1539
    iput v9, v0, LJ3/O0;->m:I

    .line 1540
    .line 1541
    iput-boolean v10, v0, LJ3/O0;->B:Z

    .line 1542
    .line 1543
    invoke-static {}, LJ3/N;->b()Landroid/media/metrics/PlaybackStateEvent$Builder;

    .line 1544
    .line 1545
    .line 1546
    move-result-object v1

    .line 1547
    iget v4, v0, LJ3/O0;->m:I

    .line 1548
    .line 1549
    invoke-static {v1, v4}, LJ3/n0;->c(Landroid/media/metrics/PlaybackStateEvent$Builder;I)Landroid/media/metrics/PlaybackStateEvent$Builder;

    .line 1550
    .line 1551
    .line 1552
    move-result-object v1

    .line 1553
    iget-wide v4, v0, LJ3/O0;->e:J

    .line 1554
    .line 1555
    sub-long/2addr v2, v4

    .line 1556
    invoke-static {v1, v2, v3}, LJ3/o0;->a(Landroid/media/metrics/PlaybackStateEvent$Builder;J)Landroid/media/metrics/PlaybackStateEvent$Builder;

    .line 1557
    .line 1558
    .line 1559
    move-result-object v1

    .line 1560
    invoke-static {v1}, LJ3/q0;->b(Landroid/media/metrics/PlaybackStateEvent$Builder;)Landroid/media/metrics/PlaybackStateEvent;

    .line 1561
    .line 1562
    .line 1563
    move-result-object v1

    .line 1564
    new-instance v2, LCg/d;

    .line 1565
    .line 1566
    invoke-direct {v2, v0, v10, v1}, LCg/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1567
    .line 1568
    .line 1569
    iget-object v1, v0, LJ3/O0;->b:Ljava/util/concurrent/Executor;

    .line 1570
    .line 1571
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 1572
    .line 1573
    .line 1574
    :cond_5f
    const/16 v1, 0x404

    .line 1575
    .line 1576
    invoke-virtual {v6, v1}, LJ3/b$b;->a(I)Z

    .line 1577
    .line 1578
    .line 1579
    move-result v2

    .line 1580
    if-eqz v2, :cond_63

    .line 1581
    .line 1582
    iget-object v2, v0, LJ3/O0;->c:LJ3/M;

    .line 1583
    .line 1584
    iget-object v0, v6, LJ3/b$b;->b:Landroid/util/SparseArray;

    .line 1585
    .line 1586
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 1587
    .line 1588
    .line 1589
    move-result-object v0

    .line 1590
    check-cast v0, LJ3/b$a;

    .line 1591
    .line 1592
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1593
    .line 1594
    .line 1595
    monitor-enter v2

    .line 1596
    :try_start_4
    iget-object v1, v2, LJ3/M;->f:Ljava/lang/String;

    .line 1597
    .line 1598
    if-eqz v1, :cond_60

    .line 1599
    .line 1600
    iget-object v3, v2, LJ3/M;->c:Ljava/util/HashMap;

    .line 1601
    .line 1602
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1603
    .line 1604
    .line 1605
    move-result-object v1

    .line 1606
    check-cast v1, LJ3/M$a;

    .line 1607
    .line 1608
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1609
    .line 1610
    .line 1611
    invoke-virtual {v2, v1}, LJ3/M;->a(LJ3/M$a;)V

    .line 1612
    .line 1613
    .line 1614
    goto :goto_30

    .line 1615
    :catchall_2
    move-exception v0

    .line 1616
    goto :goto_32

    .line 1617
    :cond_60
    :goto_30
    iget-object v1, v2, LJ3/M;->c:Ljava/util/HashMap;

    .line 1618
    .line 1619
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 1620
    .line 1621
    .line 1622
    move-result-object v1

    .line 1623
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1624
    .line 1625
    .line 1626
    move-result-object v1

    .line 1627
    :cond_61
    :goto_31
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1628
    .line 1629
    .line 1630
    move-result v3

    .line 1631
    if-eqz v3, :cond_62

    .line 1632
    .line 1633
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1634
    .line 1635
    .line 1636
    move-result-object v3

    .line 1637
    check-cast v3, LJ3/M$a;

    .line 1638
    .line 1639
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 1640
    .line 1641
    .line 1642
    iget-boolean v4, v3, LJ3/M$a;->e:Z

    .line 1643
    .line 1644
    if-eqz v4, :cond_61

    .line 1645
    .line 1646
    iget-object v4, v2, LJ3/M;->d:LJ3/O0;

    .line 1647
    .line 1648
    if-eqz v4, :cond_61

    .line 1649
    .line 1650
    iget-object v3, v3, LJ3/M$a;->a:Ljava/lang/String;

    .line 1651
    .line 1652
    invoke-virtual {v4, v0, v3}, LJ3/O0;->i(LJ3/b$a;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 1653
    .line 1654
    .line 1655
    goto :goto_31

    .line 1656
    :cond_62
    monitor-exit v2

    .line 1657
    return-void

    .line 1658
    :goto_32
    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 1659
    throw v0

    .line 1660
    :cond_63
    :goto_33
    return-void

    .line 1661
    :pswitch_data_0
    .packed-switch 0x1772
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    :pswitch_data_1
    .packed-switch 0x1772
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_8
        :pswitch_b
        :pswitch_8
        :pswitch_a
        :pswitch_9
    .end packed-switch
.end method

.method public final f(LJ3/O0$b;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p1, LJ3/O0$b;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, LJ3/O0;->c:LJ3/M;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v0, p0, LJ3/M;->f:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw p1

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final g()V
    .locals 7

    .line 1
    iget-object v0, p0, LJ3/O0;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    iget-boolean v2, p0, LJ3/O0;->B:Z

    .line 7
    .line 8
    if-eqz v2, :cond_3

    .line 9
    .line 10
    iget v2, p0, LJ3/O0;->A:I

    .line 11
    .line 12
    invoke-static {v0, v2}, LA1/i;->f(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LJ3/O0;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 16
    .line 17
    iget v2, p0, LJ3/O0;->y:I

    .line 18
    .line 19
    invoke-static {v0, v2}, LA1/j;->e(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, LJ3/O0;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 23
    .line 24
    iget v2, p0, LJ3/O0;->z:I

    .line 25
    .line 26
    invoke-static {v0, v2}, LA1/k;->e(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LJ3/O0;->h:Ljava/util/HashMap;

    .line 30
    .line 31
    iget-object v2, p0, LJ3/O0;->j:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/lang/Long;

    .line 38
    .line 39
    iget-object v2, p0, LJ3/O0;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 40
    .line 41
    const-wide/16 v3, 0x0

    .line 42
    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    move-wide v5, v3

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 48
    .line 49
    .line 50
    move-result-wide v5

    .line 51
    :goto_0
    invoke-static {v2, v5, v6}, LC3/W;->b(Landroid/media/metrics/PlaybackMetrics$Builder;J)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, LJ3/O0;->i:Ljava/util/HashMap;

    .line 55
    .line 56
    iget-object v2, p0, LJ3/O0;->j:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Ljava/lang/Long;

    .line 63
    .line 64
    iget-object v2, p0, LJ3/O0;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 65
    .line 66
    if-nez v0, :cond_1

    .line 67
    .line 68
    move-wide v5, v3

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 71
    .line 72
    .line 73
    move-result-wide v5

    .line 74
    :goto_1
    invoke-static {v2, v5, v6}, LJ3/k0;->b(Landroid/media/metrics/PlaybackMetrics$Builder;J)V

    .line 75
    .line 76
    .line 77
    iget-object v2, p0, LJ3/O0;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 78
    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 82
    .line 83
    .line 84
    move-result-wide v5

    .line 85
    cmp-long v0, v5, v3

    .line 86
    .line 87
    if-lez v0, :cond_2

    .line 88
    .line 89
    const/4 v0, 0x1

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    move v0, v1

    .line 92
    :goto_2
    invoke-static {v2, v0}, LJ3/l0;->b(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, LJ3/O0;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 96
    .line 97
    invoke-static {v0}, LJ3/m0;->a(Landroid/media/metrics/PlaybackMetrics$Builder;)Landroid/media/metrics/PlaybackMetrics;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    new-instance v2, LJ3/N0;

    .line 102
    .line 103
    const/4 v3, 0x0

    .line 104
    invoke-direct {v2, p0, v3, v0}, LJ3/N0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, LJ3/O0;->b:Ljava/util/concurrent/Executor;

    .line 108
    .line 109
    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 110
    .line 111
    .line 112
    :cond_3
    const/4 v0, 0x0

    .line 113
    iput-object v0, p0, LJ3/O0;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 114
    .line 115
    iput-object v0, p0, LJ3/O0;->j:Ljava/lang/String;

    .line 116
    .line 117
    iput v1, p0, LJ3/O0;->A:I

    .line 118
    .line 119
    iput v1, p0, LJ3/O0;->y:I

    .line 120
    .line 121
    iput v1, p0, LJ3/O0;->z:I

    .line 122
    .line 123
    iput-object v0, p0, LJ3/O0;->s:Lz3/r;

    .line 124
    .line 125
    iput-object v0, p0, LJ3/O0;->t:Lz3/r;

    .line 126
    .line 127
    iput-object v0, p0, LJ3/O0;->u:Lz3/r;

    .line 128
    .line 129
    iput-boolean v1, p0, LJ3/O0;->B:Z

    .line 130
    .line 131
    return-void
.end method

.method public final h(Lz3/M;LR3/v$b;)V
    .locals 8

    .line 1
    iget-object v0, p0, LJ3/O0;->k:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object p2, p2, LR3/v$b;->a:Ljava/lang/Object;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const/4 v1, -0x1

    .line 13
    if-ne p2, v1, :cond_1

    .line 14
    .line 15
    :goto_0
    return-void

    .line 16
    :cond_1
    iget-object v1, p0, LJ3/O0;->g:Lz3/M$b;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {p1, p2, v1, v2}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 20
    .line 21
    .line 22
    iget p2, v1, Lz3/M$b;->c:I

    .line 23
    .line 24
    iget-object v1, p0, LJ3/O0;->f:Lz3/M$d;

    .line 25
    .line 26
    invoke-virtual {p1, p2, v1}, Lz3/M;->n(ILz3/M$d;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, v1, Lz3/M$d;->c:Lz3/w;

    .line 30
    .line 31
    iget-object p1, p1, Lz3/w;->b:Lz3/w$g;

    .line 32
    .line 33
    const/4 p2, 0x2

    .line 34
    const/4 v3, 0x1

    .line 35
    if-nez p1, :cond_2

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    iget-object v2, p1, Lz3/w$g;->a:Landroid/net/Uri;

    .line 39
    .line 40
    iget-object p1, p1, Lz3/w$g;->b:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v2, p1}, LC3/d0;->F(Landroid/net/Uri;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_5

    .line 47
    .line 48
    if-eq p1, v3, :cond_4

    .line 49
    .line 50
    if-eq p1, p2, :cond_3

    .line 51
    .line 52
    move v2, v3

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    const/4 v2, 0x4

    .line 55
    goto :goto_1

    .line 56
    :cond_4
    const/4 v2, 0x5

    .line 57
    goto :goto_1

    .line 58
    :cond_5
    const/4 v2, 0x3

    .line 59
    :goto_1
    invoke-static {v0, v2}, LJ3/z0;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    .line 60
    .line 61
    .line 62
    iget-wide v4, v1, Lz3/M$d;->n:J

    .line 63
    .line 64
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    cmp-long p1, v4, v6

    .line 70
    .line 71
    if-eqz p1, :cond_6

    .line 72
    .line 73
    iget-boolean p1, v1, Lz3/M$d;->l:Z

    .line 74
    .line 75
    if-nez p1, :cond_6

    .line 76
    .line 77
    iget-boolean p1, v1, Lz3/M$d;->j:Z

    .line 78
    .line 79
    if-nez p1, :cond_6

    .line 80
    .line 81
    invoke-virtual {v1}, Lz3/M$d;->a()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-nez p1, :cond_6

    .line 86
    .line 87
    iget-wide v4, v1, Lz3/M$d;->n:J

    .line 88
    .line 89
    invoke-static {v4, v5}, LC3/d0;->e0(J)J

    .line 90
    .line 91
    .line 92
    move-result-wide v4

    .line 93
    invoke-static {v0, v4, v5}, LJ3/B0;->b(Landroid/media/metrics/PlaybackMetrics$Builder;J)V

    .line 94
    .line 95
    .line 96
    :cond_6
    invoke-virtual {v1}, Lz3/M$d;->a()Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_7

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_7
    move p2, v3

    .line 104
    :goto_2
    invoke-static {v0, p2}, LJ3/C0;->b(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    .line 105
    .line 106
    .line 107
    iput-boolean v3, p0, LJ3/O0;->B:Z

    .line 108
    .line 109
    return-void
.end method

.method public final i(LJ3/b$a;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p1, LJ3/b$a;->d:LR3/v$b;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, LR3/v$b;->b()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_2

    .line 10
    .line 11
    :cond_0
    iget-object p1, p0, LJ3/O0;->j:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p0}, LJ3/O0;->g()V

    .line 21
    .line 22
    .line 23
    :cond_2
    :goto_0
    iget-object p1, p0, LJ3/O0;->h:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, LJ3/O0;->i:Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-virtual {p0, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final j(IJLz3/r;I)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1}, LJ3/s0;->a(I)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-wide v1, p0, LJ3/O0;->e:J

    .line 7
    .line 8
    sub-long/2addr p2, v1

    .line 9
    invoke-static {p1, p2, p3}, LJ3/p0;->b(Landroid/media/metrics/TrackChangeEvent$Builder;J)Landroid/media/metrics/TrackChangeEvent$Builder;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 p2, 0x1

    .line 14
    if-eqz p4, :cond_d

    .line 15
    .line 16
    invoke-static {p1}, LJ3/O;->c(Landroid/media/metrics/TrackChangeEvent$Builder;)V

    .line 17
    .line 18
    .line 19
    const/4 p3, 0x2

    .line 20
    if-eq p5, p2, :cond_1

    .line 21
    .line 22
    const/4 v1, 0x3

    .line 23
    if-eq p5, p3, :cond_2

    .line 24
    .line 25
    if-eq p5, v1, :cond_0

    .line 26
    .line 27
    move v1, p2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v1, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move v1, p3

    .line 32
    :cond_2
    :goto_0
    invoke-static {p1, v1}, LJ3/P;->c(Landroid/media/metrics/TrackChangeEvent$Builder;I)V

    .line 33
    .line 34
    .line 35
    iget-object p5, p4, Lz3/r;->n:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz p5, :cond_3

    .line 38
    .line 39
    invoke-static {p1, p5}, LJ3/Q;->a(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_3
    iget-object p5, p4, Lz3/r;->o:Ljava/lang/String;

    .line 43
    .line 44
    if-eqz p5, :cond_4

    .line 45
    .line 46
    invoke-static {p1, p5}, LJ3/S;->b(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :cond_4
    iget-object p5, p4, Lz3/r;->k:Ljava/lang/String;

    .line 50
    .line 51
    if-eqz p5, :cond_5

    .line 52
    .line 53
    invoke-static {p1, p5}, LJ3/T;->b(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :cond_5
    const/4 p5, -0x1

    .line 57
    iget v1, p4, Lz3/r;->j:I

    .line 58
    .line 59
    if-eq v1, p5, :cond_6

    .line 60
    .line 61
    invoke-static {p1, v1}, LJ3/U;->b(Landroid/media/metrics/TrackChangeEvent$Builder;I)V

    .line 62
    .line 63
    .line 64
    :cond_6
    iget v1, p4, Lz3/r;->v:I

    .line 65
    .line 66
    if-eq v1, p5, :cond_7

    .line 67
    .line 68
    invoke-static {p1, v1}, LJ3/V;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)V

    .line 69
    .line 70
    .line 71
    :cond_7
    iget v1, p4, Lz3/r;->w:I

    .line 72
    .line 73
    if-eq v1, p5, :cond_8

    .line 74
    .line 75
    invoke-static {p1, v1}, LJ3/W;->b(Landroid/media/metrics/TrackChangeEvent$Builder;I)V

    .line 76
    .line 77
    .line 78
    :cond_8
    iget v1, p4, Lz3/r;->G:I

    .line 79
    .line 80
    if-eq v1, p5, :cond_9

    .line 81
    .line 82
    invoke-static {p1, v1}, LJ3/X;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)V

    .line 83
    .line 84
    .line 85
    :cond_9
    iget v1, p4, Lz3/r;->H:I

    .line 86
    .line 87
    if-eq v1, p5, :cond_a

    .line 88
    .line 89
    invoke-static {p1, v1}, LJ3/A0;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)V

    .line 90
    .line 91
    .line 92
    :cond_a
    iget-object v1, p4, Lz3/r;->d:Ljava/lang/String;

    .line 93
    .line 94
    if-eqz v1, :cond_c

    .line 95
    .line 96
    sget v2, LC3/d0;->a:I

    .line 97
    .line 98
    const-string v2, "-"

    .line 99
    .line 100
    invoke-virtual {v1, v2, p5}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p5

    .line 104
    aget-object v1, p5, v0

    .line 105
    .line 106
    array-length v2, p5

    .line 107
    if-lt v2, p3, :cond_b

    .line 108
    .line 109
    aget-object p3, p5, p2

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_b
    const/4 p3, 0x0

    .line 113
    :goto_1
    invoke-static {v1, p3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 114
    .line 115
    .line 116
    move-result-object p3

    .line 117
    iget-object p5, p3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast p5, Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {p1, p5}, LJ3/F0;->a(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    iget-object p3, p3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 125
    .line 126
    if-eqz p3, :cond_c

    .line 127
    .line 128
    check-cast p3, Ljava/lang/String;

    .line 129
    .line 130
    invoke-static {p1, p3}, LJ3/G0;->a(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    :cond_c
    iget p3, p4, Lz3/r;->z:F

    .line 134
    .line 135
    const/high16 p4, -0x40800000    # -1.0f

    .line 136
    .line 137
    cmpl-float p4, p3, p4

    .line 138
    .line 139
    if-eqz p4, :cond_e

    .line 140
    .line 141
    invoke-static {p1, p3}, LJ3/H0;->a(Landroid/media/metrics/TrackChangeEvent$Builder;F)V

    .line 142
    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_d
    invoke-static {p1}, LJ3/I0;->a(Landroid/media/metrics/TrackChangeEvent$Builder;)V

    .line 146
    .line 147
    .line 148
    :cond_e
    :goto_2
    iput-boolean p2, p0, LJ3/O0;->B:Z

    .line 149
    .line 150
    invoke-static {p1}, LJ3/J0;->a(Landroid/media/metrics/TrackChangeEvent$Builder;)Landroid/media/metrics/TrackChangeEvent;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    new-instance p2, LJ3/K0;

    .line 155
    .line 156
    invoke-direct {p2, p0, v0, p1}, LJ3/K0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    iget-object p0, p0, LJ3/O0;->b:Ljava/util/concurrent/Executor;

    .line 160
    .line 161
    invoke-interface {p0, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 162
    .line 163
    .line 164
    return-void
.end method

.method public final onPlayerError(Lz3/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ3/O0;->o:Lz3/D;

    .line 2
    .line 3
    return-void
.end method

.method public final onPositionDiscontinuity(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iput-boolean v0, p0, LJ3/O0;->v:Z

    .line 5
    .line 6
    :cond_0
    iput p1, p0, LJ3/O0;->l:I

    .line 7
    .line 8
    return-void
.end method

.method public final onVideoSizeChanged(Lz3/W;)V
    .locals 4

    .line 1
    iget-object v0, p0, LJ3/O0;->p:LJ3/O0$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, v0, LJ3/O0$b;->a:Lz3/r;

    .line 6
    .line 7
    iget v2, v1, Lz3/r;->w:I

    .line 8
    .line 9
    const/4 v3, -0x1

    .line 10
    if-ne v2, v3, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, Lz3/r;->a()Lz3/r$a;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget v2, p1, Lz3/W;->a:I

    .line 17
    .line 18
    iput v2, v1, Lz3/r$a;->u:I

    .line 19
    .line 20
    iget p1, p1, Lz3/W;->b:I

    .line 21
    .line 22
    iput p1, v1, Lz3/r$a;->v:I

    .line 23
    .line 24
    new-instance p1, Lz3/r;

    .line 25
    .line 26
    invoke-direct {p1, v1}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 27
    .line 28
    .line 29
    new-instance v1, LJ3/O0$b;

    .line 30
    .line 31
    iget v2, v0, LJ3/O0$b;->b:I

    .line 32
    .line 33
    iget-object v0, v0, LJ3/O0$b;->c:Ljava/lang/String;

    .line 34
    .line 35
    invoke-direct {v1, p1, v2, v0}, LJ3/O0$b;-><init>(Lz3/r;ILjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, LJ3/O0;->p:LJ3/O0$b;

    .line 39
    .line 40
    :cond_0
    return-void
.end method
