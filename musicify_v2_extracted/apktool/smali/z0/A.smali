.class public final Lz0/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/L;
.implements Lz0/f1;
.implements Lz0/T0;
.implements Lz0/D0;


# instance fields
.field public H:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public L:Z

.field public M:Lz0/i1;

.field public Q:Lz0/G0;

.field public T:Lz0/A;

.field public U:I

.field public final V:Lcom/google/android/gms/internal/measurement/t2;

.field public final W:LH0/o;

.field public final X:Lz0/q;

.field public Y:I

.field public Z:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final a:Lz0/x;

.field public final b:Lp/b;

.field public final c:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/lang/Object;

.field public final e:LF/M;

.field public final f:Lz0/l1;

.field public final g:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final h:LF/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/L<",
            "Lz0/S0;",
            ">;"
        }
    .end annotation
.end field

.field public final j:LF/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/L<",
            "Lz0/S0;",
            ">;"
        }
    .end annotation
.end field

.field public final k:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final l:LA0/a;

.field public final x:LA0/a;

.field public final y:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lz0/x;Lp/b;)V
    .locals 11

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lz0/A;->a:Lz0/x;

    .line 3
    iput-object p2, p0, Lz0/A;->b:Lp/b;

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lz0/A;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object v0, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 7
    new-instance v0, LF/L;

    invoke-direct {v0, v1}, LF/L;-><init>(Ljava/lang/Object;)V

    .line 8
    new-instance v6, LF/M;

    invoke-direct {v6, v0}, LF/M;-><init>(LF/L;)V

    .line 9
    iput-object v6, p0, Lz0/A;->e:LF/M;

    .line 10
    new-instance v5, Lz0/l1;

    invoke-direct {v5}, Lz0/l1;-><init>()V

    .line 11
    invoke-virtual {p1}, Lz0/x;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 12
    new-instance v0, LF/B;

    invoke-direct {v0}, LF/B;-><init>()V

    iput-object v0, v5, Lz0/l1;->l:LF/B;

    .line 13
    :cond_0
    invoke-virtual {p1}, Lz0/x;->g()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v5}, Lz0/l1;->e()V

    .line 14
    :cond_1
    iput-object v5, p0, Lz0/A;->f:Lz0/l1;

    .line 15
    invoke-static {}, LF/W;->b()LF/K;

    move-result-object v0

    .line 16
    iput-object v0, p0, Lz0/A;->g:LF/K;

    .line 17
    new-instance v0, LF/L;

    invoke-direct {v0, v1}, LF/L;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lz0/A;->h:LF/L;

    .line 18
    new-instance v0, LF/L;

    invoke-direct {v0, v1}, LF/L;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lz0/A;->j:LF/L;

    .line 19
    invoke-static {}, LF/W;->b()LF/K;

    move-result-object v0

    .line 20
    iput-object v0, p0, Lz0/A;->k:LF/K;

    .line 21
    new-instance v7, LA0/a;

    invoke-direct {v7}, LA0/a;-><init>()V

    iput-object v7, p0, Lz0/A;->l:LA0/a;

    .line 22
    new-instance v8, LA0/a;

    invoke-direct {v8}, LA0/a;-><init>()V

    iput-object v8, p0, Lz0/A;->x:LA0/a;

    .line 23
    invoke-static {}, LF/W;->b()LF/K;

    move-result-object v0

    .line 24
    iput-object v0, p0, Lz0/A;->y:LF/K;

    .line 25
    invoke-static {}, LF/W;->b()LF/K;

    move-result-object v0

    .line 26
    iput-object v0, p0, Lz0/A;->H:LF/K;

    .line 27
    new-instance v9, Lcom/google/android/gms/internal/measurement/t2;

    .line 28
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 29
    iput-object p1, v9, Lcom/google/android/gms/internal/measurement/t2;->a:Ljava/lang/Object;

    .line 30
    iput-object v9, p0, Lz0/A;->V:Lcom/google/android/gms/internal/measurement/t2;

    .line 31
    new-instance v0, LH0/o;

    invoke-direct {v0}, LH0/o;-><init>()V

    iput-object v0, p0, Lz0/A;->W:LH0/o;

    .line 32
    new-instance v2, Lz0/q;

    move-object v10, p0

    move-object v4, p1

    move-object v3, p2

    invoke-direct/range {v2 .. v10}, Lz0/q;-><init>(Lp/b;Lz0/x;Lz0/l1;LF/M;LA0/a;LA0/a;Lcom/google/android/gms/internal/measurement/t2;Lz0/A;)V

    .line 33
    invoke-virtual {v4, v2}, Lz0/x;->r(Lz0/q;)V

    iput-object v2, v10, Lz0/A;->X:Lz0/q;

    .line 34
    instance-of p0, v4, Lz0/U0;

    .line 35
    sget-object p0, Lz0/i;->a:LH0/h;

    iput-object p0, v10, Lz0/A;->Z:Loi/p;

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 5

    .line 1
    iget-object v0, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lz0/A;->f:Lz0/l1;

    .line 5
    .line 6
    iget-object p0, p0, Lz0/l1;->c:[Ljava/lang/Object;

    .line 7
    .line 8
    array-length v1, p0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_2

    .line 11
    .line 12
    aget-object v3, p0, v2

    .line 13
    .line 14
    instance-of v4, v3, Lz0/S0;

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    check-cast v3, Lz0/S0;

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_2

    .line 23
    :cond_0
    const/4 v3, 0x0

    .line 24
    :goto_1
    if-eqz v3, :cond_1

    .line 25
    .line 26
    invoke-virtual {v3}, Lz0/S0;->invalidate()V

    .line 27
    .line 28
    .line 29
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    monitor-exit v0

    .line 35
    return-void

    .line 36
    :goto_2
    monitor-exit v0

    .line 37
    throw p0
.end method

.method public final B(Lz0/L;ILoi/a;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lz0/L;",
            "I",
            "Loi/a<",
            "+TR;>;)TR;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    if-ltz p2, :cond_0

    .line 10
    .line 11
    check-cast p1, Lz0/A;

    .line 12
    .line 13
    iput-object p1, p0, Lz0/A;->T:Lz0/A;

    .line 14
    .line 15
    iput p2, p0, Lz0/A;->U:I

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    const/4 p2, 0x0

    .line 19
    :try_start_0
    invoke-interface {p3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    iput-object p2, p0, Lz0/A;->T:Lz0/A;

    .line 24
    .line 25
    iput p1, p0, Lz0/A;->U:I

    .line 26
    .line 27
    return-object p3

    .line 28
    :catchall_0
    move-exception p3

    .line 29
    iput-object p2, p0, Lz0/A;->T:Lz0/A;

    .line 30
    .line 31
    iput p1, p0, Lz0/A;->U:I

    .line 32
    .line 33
    throw p3

    .line 34
    :cond_0
    invoke-interface {p3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public final C(LA0/a;)V
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, v1, Lz0/A;->x:LA0/a;

    .line 7
    .line 8
    iget-object v4, v1, Lz0/A;->X:Lz0/q;

    .line 9
    .line 10
    invoke-virtual {v4}, Lz0/q;->h0()LN0/h;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    iget-object v6, v1, Lz0/A;->W:LH0/o;

    .line 15
    .line 16
    iget-object v7, v1, Lz0/A;->e:LF/M;

    .line 17
    .line 18
    invoke-virtual {v6, v7, v5}, LH0/o;->g(Ljava/util/Set;LN0/h;)V

    .line 19
    .line 20
    .line 21
    :try_start_0
    iget-object v5, v0, LA0/a;->b:LA0/h;

    .line 22
    .line 23
    invoke-virtual {v5}, LA0/h;->j1()Z

    .line 24
    .line 25
    .line 26
    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 27
    if-eqz v5, :cond_1

    .line 28
    .line 29
    :try_start_1
    iget-object v0, v3, LA0/a;->b:LA0/h;

    .line 30
    .line 31
    invoke-virtual {v0}, LA0/h;->j1()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object v0, v1, Lz0/A;->Q:Lz0/G0;

    .line 38
    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    invoke-virtual {v6}, LH0/o;->b()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    :goto_0
    invoke-virtual {v6}, LH0/o;->a()V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :goto_1
    invoke-virtual {v6}, LH0/o;->a()V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_1
    :try_start_2
    iget-object v5, v1, Lz0/A;->Q:Lz0/G0;

    .line 56
    .line 57
    if-eqz v5, :cond_2

    .line 58
    .line 59
    iget-object v7, v5, Lz0/G0;->l:Lz0/Z0;

    .line 60
    .line 61
    if-eqz v7, :cond_2

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :goto_2
    move-object v2, v3

    .line 65
    goto/16 :goto_16

    .line 66
    .line 67
    :cond_2
    iget-object v7, v1, Lz0/A;->b:Lp/b;

    .line 68
    .line 69
    :goto_3
    if-eqz v5, :cond_3

    .line 70
    .line 71
    iget-object v5, v5, Lz0/G0;->l:Lz0/Z0;

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_3
    const/4 v5, 0x0

    .line 75
    :goto_4
    invoke-static {v7, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-eqz v5, :cond_4

    .line 80
    .line 81
    const-string v5, "Compose:recordChanges"

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :catchall_1
    move-exception v0

    .line 85
    goto :goto_2

    .line 86
    :cond_4
    const-string v5, "Compose:applyChanges"

    .line 87
    .line 88
    :goto_5
    invoke-static {v5}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 89
    .line 90
    .line 91
    :try_start_3
    iget-object v5, v1, Lz0/A;->Q:Lz0/G0;

    .line 92
    .line 93
    if-eqz v5, :cond_5

    .line 94
    .line 95
    iget-object v5, v5, Lz0/G0;->k:LH0/o;

    .line 96
    .line 97
    if-nez v5, :cond_6

    .line 98
    .line 99
    goto :goto_7

    .line 100
    :goto_6
    move-object v2, v3

    .line 101
    goto/16 :goto_15

    .line 102
    .line 103
    :cond_5
    :goto_7
    move-object v5, v6

    .line 104
    :cond_6
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    iget-object v8, v1, Lz0/A;->f:Lz0/l1;

    .line 108
    .line 109
    invoke-virtual {v8}, Lz0/l1;->g()Lz0/o1;

    .line 110
    .line 111
    .line 112
    move-result-object v8
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_7

    .line 113
    const/4 v9, 0x0

    .line 114
    :try_start_4
    invoke-virtual {v4}, Lz0/q;->h0()LN0/h;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-virtual {v0, v7, v8, v5, v4}, LA0/a;->h1(Lz0/c;Lz0/o1;LH0/o;LA0/e;)V

    .line 119
    .line 120
    .line 121
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_8

    .line 122
    .line 123
    :try_start_5
    invoke-virtual {v8, v2}, Lz0/o1;->e(Z)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v7}, Lz0/c;->g()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_7

    .line 127
    .line 128
    .line 129
    :try_start_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v6}, LH0/o;->c()V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v6}, LH0/o;->d()V

    .line 136
    .line 137
    .line 138
    iget-boolean v0, v1, Lz0/A;->L:Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 139
    .line 140
    if-eqz v0, :cond_15

    .line 141
    .line 142
    :try_start_7
    const-string v0, "Compose:unobserve"

    .line 143
    .line 144
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 145
    .line 146
    .line 147
    :try_start_8
    iput-boolean v9, v1, Lz0/A;->L:Z

    .line 148
    .line 149
    iget-object v0, v1, Lz0/A;->g:LF/K;

    .line 150
    .line 151
    iget-object v4, v0, LF/V;->a:[J

    .line 152
    .line 153
    array-length v5, v4

    .line 154
    add-int/lit8 v5, v5, -0x2

    .line 155
    .line 156
    if-ltz v5, :cond_13

    .line 157
    .line 158
    move v7, v9

    .line 159
    :goto_8
    aget-wide v10, v4, v7

    .line 160
    .line 161
    not-long v12, v10

    .line 162
    const/4 v8, 0x7

    .line 163
    shl-long/2addr v12, v8

    .line 164
    and-long/2addr v12, v10

    .line 165
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    and-long/2addr v12, v14

    .line 171
    cmp-long v12, v12, v14

    .line 172
    .line 173
    if-eqz v12, :cond_12

    .line 174
    .line 175
    sub-int v12, v7, v5

    .line 176
    .line 177
    not-int v12, v12

    .line 178
    ushr-int/lit8 v12, v12, 0x1f

    .line 179
    .line 180
    const/16 v13, 0x8

    .line 181
    .line 182
    rsub-int/lit8 v12, v12, 0x8

    .line 183
    .line 184
    move/from16 v16, v2

    .line 185
    .line 186
    move v2, v9

    .line 187
    :goto_9
    if-ge v2, v12, :cond_11

    .line 188
    .line 189
    const-wide/16 v17, 0xff

    .line 190
    .line 191
    and-long v19, v10, v17

    .line 192
    .line 193
    const-wide/16 v21, 0x80

    .line 194
    .line 195
    cmp-long v19, v19, v21

    .line 196
    .line 197
    if-gez v19, :cond_10

    .line 198
    .line 199
    shl-int/lit8 v19, v7, 0x3

    .line 200
    .line 201
    move/from16 p1, v8

    .line 202
    .line 203
    add-int v8, v19, v2

    .line 204
    .line 205
    move-wide/from16 v19, v14

    .line 206
    .line 207
    iget-object v14, v0, LF/V;->b:[Ljava/lang/Object;

    .line 208
    .line 209
    aget-object v14, v14, v8

    .line 210
    .line 211
    iget-object v14, v0, LF/V;->c:[Ljava/lang/Object;

    .line 212
    .line 213
    aget-object v14, v14, v8

    .line 214
    .line 215
    instance-of v15, v14, LF/L;

    .line 216
    .line 217
    if-eqz v15, :cond_d

    .line 218
    .line 219
    const-string v15, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>"

    .line 220
    .line 221
    invoke-static {v14, v15}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    check-cast v14, LF/L;

    .line 225
    .line 226
    iget-object v15, v14, LF/X;->b:[Ljava/lang/Object;

    .line 227
    .line 228
    iget-object v9, v14, LF/X;->a:[J

    .line 229
    .line 230
    move/from16 v23, v13

    .line 231
    .line 232
    array-length v13, v9

    .line 233
    add-int/lit8 v13, v13, -0x2

    .line 234
    .line 235
    move/from16 v24, v2

    .line 236
    .line 237
    if-ltz v13, :cond_b

    .line 238
    .line 239
    move-wide/from16 v25, v10

    .line 240
    .line 241
    const/4 v2, 0x0

    .line 242
    move-object v11, v9

    .line 243
    :goto_a
    aget-wide v9, v11, v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 244
    .line 245
    move-object/from16 v27, v3

    .line 246
    .line 247
    move-object/from16 v28, v4

    .line 248
    .line 249
    not-long v3, v9

    .line 250
    shl-long v3, v3, p1

    .line 251
    .line 252
    and-long/2addr v3, v9

    .line 253
    and-long v3, v3, v19

    .line 254
    .line 255
    cmp-long v3, v3, v19

    .line 256
    .line 257
    if-eqz v3, :cond_a

    .line 258
    .line 259
    sub-int v3, v2, v13

    .line 260
    .line 261
    not-int v3, v3

    .line 262
    ushr-int/lit8 v3, v3, 0x1f

    .line 263
    .line 264
    rsub-int/lit8 v3, v3, 0x8

    .line 265
    .line 266
    const/4 v4, 0x0

    .line 267
    :goto_b
    if-ge v4, v3, :cond_9

    .line 268
    .line 269
    and-long v29, v9, v17

    .line 270
    .line 271
    cmp-long v29, v29, v21

    .line 272
    .line 273
    if-gez v29, :cond_7

    .line 274
    .line 275
    shl-int/lit8 v29, v2, 0x3

    .line 276
    .line 277
    move/from16 v30, v4

    .line 278
    .line 279
    add-int v4, v29, v30

    .line 280
    .line 281
    :try_start_9
    aget-object v29, v15, v4

    .line 282
    .line 283
    check-cast v29, Lz0/S0;

    .line 284
    .line 285
    invoke-virtual/range {v29 .. v29}, Lz0/S0;->b()Z

    .line 286
    .line 287
    .line 288
    move-result v29

    .line 289
    if-nez v29, :cond_8

    .line 290
    .line 291
    invoke-virtual {v14, v4}, LF/L;->m(I)V

    .line 292
    .line 293
    .line 294
    goto :goto_c

    .line 295
    :catchall_2
    move-exception v0

    .line 296
    goto/16 :goto_11

    .line 297
    .line 298
    :cond_7
    move/from16 v30, v4

    .line 299
    .line 300
    :cond_8
    :goto_c
    shr-long v9, v9, v23

    .line 301
    .line 302
    add-int/lit8 v4, v30, 0x1

    .line 303
    .line 304
    goto :goto_b

    .line 305
    :cond_9
    move/from16 v4, v23

    .line 306
    .line 307
    if-ne v3, v4, :cond_c

    .line 308
    .line 309
    :cond_a
    if-eq v2, v13, :cond_c

    .line 310
    .line 311
    add-int/lit8 v2, v2, 0x1

    .line 312
    .line 313
    move-object/from16 v3, v27

    .line 314
    .line 315
    move-object/from16 v4, v28

    .line 316
    .line 317
    const/16 v23, 0x8

    .line 318
    .line 319
    goto :goto_a

    .line 320
    :catchall_3
    move-exception v0

    .line 321
    move-object/from16 v27, v3

    .line 322
    .line 323
    goto/16 :goto_11

    .line 324
    .line 325
    :cond_b
    move-object/from16 v27, v3

    .line 326
    .line 327
    move-object/from16 v28, v4

    .line 328
    .line 329
    move-wide/from16 v25, v10

    .line 330
    .line 331
    :cond_c
    invoke-virtual {v14}, LF/X;->b()Z

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    goto :goto_d

    .line 336
    :cond_d
    move/from16 v24, v2

    .line 337
    .line 338
    move-object/from16 v27, v3

    .line 339
    .line 340
    move-object/from16 v28, v4

    .line 341
    .line 342
    move-wide/from16 v25, v10

    .line 343
    .line 344
    const-string v2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap"

    .line 345
    .line 346
    invoke-static {v14, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    check-cast v14, Lz0/S0;

    .line 350
    .line 351
    invoke-virtual {v14}, Lz0/S0;->b()Z

    .line 352
    .line 353
    .line 354
    move-result v2

    .line 355
    if-nez v2, :cond_e

    .line 356
    .line 357
    move/from16 v2, v16

    .line 358
    .line 359
    goto :goto_d

    .line 360
    :cond_e
    const/4 v2, 0x0

    .line 361
    :goto_d
    if-eqz v2, :cond_f

    .line 362
    .line 363
    invoke-virtual {v0, v8}, LF/K;->l(I)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    :cond_f
    const/16 v4, 0x8

    .line 367
    .line 368
    goto :goto_e

    .line 369
    :cond_10
    move/from16 v24, v2

    .line 370
    .line 371
    move-object/from16 v27, v3

    .line 372
    .line 373
    move-object/from16 v28, v4

    .line 374
    .line 375
    move/from16 p1, v8

    .line 376
    .line 377
    move-wide/from16 v25, v10

    .line 378
    .line 379
    move-wide/from16 v19, v14

    .line 380
    .line 381
    move v4, v13

    .line 382
    :goto_e
    shr-long v10, v25, v4

    .line 383
    .line 384
    add-int/lit8 v2, v24, 0x1

    .line 385
    .line 386
    move/from16 v8, p1

    .line 387
    .line 388
    move v13, v4

    .line 389
    move-wide/from16 v14, v19

    .line 390
    .line 391
    move-object/from16 v3, v27

    .line 392
    .line 393
    move-object/from16 v4, v28

    .line 394
    .line 395
    const/4 v9, 0x0

    .line 396
    goto/16 :goto_9

    .line 397
    .line 398
    :cond_11
    move-object/from16 v27, v3

    .line 399
    .line 400
    move-object/from16 v28, v4

    .line 401
    .line 402
    move v4, v13

    .line 403
    if-ne v12, v4, :cond_14

    .line 404
    .line 405
    goto :goto_f

    .line 406
    :cond_12
    move/from16 v16, v2

    .line 407
    .line 408
    move-object/from16 v27, v3

    .line 409
    .line 410
    move-object/from16 v28, v4

    .line 411
    .line 412
    :goto_f
    if-eq v7, v5, :cond_14

    .line 413
    .line 414
    add-int/lit8 v7, v7, 0x1

    .line 415
    .line 416
    move/from16 v2, v16

    .line 417
    .line 418
    move-object/from16 v3, v27

    .line 419
    .line 420
    move-object/from16 v4, v28

    .line 421
    .line 422
    const/4 v9, 0x0

    .line 423
    goto/16 :goto_8

    .line 424
    .line 425
    :cond_13
    move-object/from16 v27, v3

    .line 426
    .line 427
    :cond_14
    invoke-virtual {v1}, Lz0/A;->D()V

    .line 428
    .line 429
    .line 430
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 431
    .line 432
    :try_start_a
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 433
    .line 434
    .line 435
    move-object/from16 v2, v27

    .line 436
    .line 437
    goto :goto_12

    .line 438
    :goto_10
    move-object/from16 v2, v27

    .line 439
    .line 440
    goto :goto_16

    .line 441
    :goto_11
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 442
    .line 443
    .line 444
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 445
    :catchall_4
    move-exception v0

    .line 446
    goto :goto_10

    .line 447
    :catchall_5
    move-exception v0

    .line 448
    move-object/from16 v27, v3

    .line 449
    .line 450
    goto :goto_10

    .line 451
    :cond_15
    move-object v2, v3

    .line 452
    :goto_12
    :try_start_b
    iget-object v0, v2, LA0/a;->b:LA0/h;

    .line 453
    .line 454
    invoke-virtual {v0}, LA0/h;->j1()Z

    .line 455
    .line 456
    .line 457
    move-result v0

    .line 458
    if-eqz v0, :cond_16

    .line 459
    .line 460
    iget-object v0, v1, Lz0/A;->Q:Lz0/G0;

    .line 461
    .line 462
    if-nez v0, :cond_16

    .line 463
    .line 464
    invoke-virtual {v6}, LH0/o;->b()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 465
    .line 466
    .line 467
    goto :goto_13

    .line 468
    :catchall_6
    move-exception v0

    .line 469
    goto :goto_14

    .line 470
    :cond_16
    :goto_13
    invoke-virtual {v6}, LH0/o;->a()V

    .line 471
    .line 472
    .line 473
    return-void

    .line 474
    :goto_14
    invoke-virtual {v6}, LH0/o;->a()V

    .line 475
    .line 476
    .line 477
    throw v0

    .line 478
    :catchall_7
    move-exception v0

    .line 479
    goto/16 :goto_6

    .line 480
    .line 481
    :catchall_8
    move-exception v0

    .line 482
    move-object v2, v3

    .line 483
    const/4 v3, 0x0

    .line 484
    :try_start_c
    invoke-virtual {v8, v3}, Lz0/o1;->e(Z)V

    .line 485
    .line 486
    .line 487
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_9

    .line 488
    :catchall_9
    move-exception v0

    .line 489
    :goto_15
    :try_start_d
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 490
    .line 491
    .line 492
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_a

    .line 493
    :catchall_a
    move-exception v0

    .line 494
    :goto_16
    :try_start_e
    iget-object v2, v2, LA0/a;->b:LA0/h;

    .line 495
    .line 496
    invoke-virtual {v2}, LA0/h;->j1()Z

    .line 497
    .line 498
    .line 499
    move-result v2

    .line 500
    if-eqz v2, :cond_17

    .line 501
    .line 502
    iget-object v1, v1, Lz0/A;->Q:Lz0/G0;

    .line 503
    .line 504
    if-nez v1, :cond_17

    .line 505
    .line 506
    invoke-virtual {v6}, LH0/o;->b()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_b

    .line 507
    .line 508
    .line 509
    goto :goto_17

    .line 510
    :catchall_b
    move-exception v0

    .line 511
    goto :goto_18

    .line 512
    :cond_17
    :goto_17
    invoke-virtual {v6}, LH0/o;->a()V

    .line 513
    .line 514
    .line 515
    throw v0

    .line 516
    :goto_18
    invoke-virtual {v6}, LH0/o;->a()V

    .line 517
    .line 518
    .line 519
    throw v0
.end method

.method public final D()V
    .locals 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lz0/A;->k:LF/K;

    .line 4
    .line 5
    iget-object v2, v1, LF/V;->a:[J

    .line 6
    .line 7
    array-length v3, v2

    .line 8
    add-int/lit8 v3, v3, -0x2

    .line 9
    .line 10
    const/4 v8, 0x7

    .line 11
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    const/16 v12, 0x8

    .line 17
    .line 18
    if-ltz v3, :cond_c

    .line 19
    .line 20
    const/4 v14, 0x0

    .line 21
    const-wide/16 v15, 0x80

    .line 22
    .line 23
    :goto_0
    aget-wide v4, v2, v14

    .line 24
    .line 25
    const-wide/16 v17, 0xff

    .line 26
    .line 27
    not-long v6, v4

    .line 28
    shl-long/2addr v6, v8

    .line 29
    and-long/2addr v6, v4

    .line 30
    and-long/2addr v6, v9

    .line 31
    cmp-long v6, v6, v9

    .line 32
    .line 33
    if-eqz v6, :cond_b

    .line 34
    .line 35
    sub-int v6, v14, v3

    .line 36
    .line 37
    not-int v6, v6

    .line 38
    ushr-int/lit8 v6, v6, 0x1f

    .line 39
    .line 40
    rsub-int/lit8 v6, v6, 0x8

    .line 41
    .line 42
    const/4 v7, 0x0

    .line 43
    :goto_1
    if-ge v7, v6, :cond_a

    .line 44
    .line 45
    and-long v19, v4, v17

    .line 46
    .line 47
    cmp-long v19, v19, v15

    .line 48
    .line 49
    if-gez v19, :cond_9

    .line 50
    .line 51
    shl-int/lit8 v19, v14, 0x3

    .line 52
    .line 53
    move/from16 v20, v8

    .line 54
    .line 55
    add-int v8, v19, v7

    .line 56
    .line 57
    move-wide/from16 v21, v9

    .line 58
    .line 59
    iget-object v9, v1, LF/V;->b:[Ljava/lang/Object;

    .line 60
    .line 61
    aget-object v9, v9, v8

    .line 62
    .line 63
    iget-object v9, v1, LF/V;->c:[Ljava/lang/Object;

    .line 64
    .line 65
    aget-object v9, v9, v8

    .line 66
    .line 67
    instance-of v10, v9, LF/L;

    .line 68
    .line 69
    iget-object v11, v0, Lz0/A;->g:LF/K;

    .line 70
    .line 71
    if-eqz v10, :cond_6

    .line 72
    .line 73
    const-string v10, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>"

    .line 74
    .line 75
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    check-cast v9, LF/L;

    .line 79
    .line 80
    iget-object v10, v9, LF/X;->b:[Ljava/lang/Object;

    .line 81
    .line 82
    iget-object v13, v9, LF/X;->a:[J

    .line 83
    .line 84
    move-wide/from16 v23, v15

    .line 85
    .line 86
    array-length v15, v13

    .line 87
    add-int/lit8 v15, v15, -0x2

    .line 88
    .line 89
    if-ltz v15, :cond_4

    .line 90
    .line 91
    move-wide/from16 v25, v4

    .line 92
    .line 93
    move/from16 v16, v12

    .line 94
    .line 95
    const/4 v12, 0x0

    .line 96
    :goto_2
    aget-wide v4, v13, v12

    .line 97
    .line 98
    move-object/from16 v27, v2

    .line 99
    .line 100
    move/from16 v28, v3

    .line 101
    .line 102
    not-long v2, v4

    .line 103
    shl-long v2, v2, v20

    .line 104
    .line 105
    and-long/2addr v2, v4

    .line 106
    and-long v2, v2, v21

    .line 107
    .line 108
    cmp-long v2, v2, v21

    .line 109
    .line 110
    if-eqz v2, :cond_3

    .line 111
    .line 112
    sub-int v2, v12, v15

    .line 113
    .line 114
    not-int v2, v2

    .line 115
    ushr-int/lit8 v2, v2, 0x1f

    .line 116
    .line 117
    rsub-int/lit8 v2, v2, 0x8

    .line 118
    .line 119
    const/4 v3, 0x0

    .line 120
    :goto_3
    if-ge v3, v2, :cond_2

    .line 121
    .line 122
    and-long v29, v4, v17

    .line 123
    .line 124
    cmp-long v29, v29, v23

    .line 125
    .line 126
    if-gez v29, :cond_0

    .line 127
    .line 128
    shl-int/lit8 v29, v12, 0x3

    .line 129
    .line 130
    move/from16 v30, v3

    .line 131
    .line 132
    add-int v3, v29, v30

    .line 133
    .line 134
    aget-object v29, v10, v3

    .line 135
    .line 136
    move-wide/from16 v31, v4

    .line 137
    .line 138
    move-object/from16 v4, v29

    .line 139
    .line 140
    check-cast v4, Lz0/N;

    .line 141
    .line 142
    invoke-virtual {v11, v4}, LF/V;->b(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    if-nez v4, :cond_1

    .line 147
    .line 148
    invoke-virtual {v9, v3}, LF/L;->m(I)V

    .line 149
    .line 150
    .line 151
    goto :goto_4

    .line 152
    :cond_0
    move/from16 v30, v3

    .line 153
    .line 154
    move-wide/from16 v31, v4

    .line 155
    .line 156
    :cond_1
    :goto_4
    shr-long v4, v31, v16

    .line 157
    .line 158
    add-int/lit8 v3, v30, 0x1

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_2
    move/from16 v3, v16

    .line 162
    .line 163
    if-ne v2, v3, :cond_5

    .line 164
    .line 165
    :cond_3
    if-eq v12, v15, :cond_5

    .line 166
    .line 167
    add-int/lit8 v12, v12, 0x1

    .line 168
    .line 169
    move-object/from16 v2, v27

    .line 170
    .line 171
    move/from16 v3, v28

    .line 172
    .line 173
    const/16 v16, 0x8

    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_4
    move-object/from16 v27, v2

    .line 177
    .line 178
    move/from16 v28, v3

    .line 179
    .line 180
    move-wide/from16 v25, v4

    .line 181
    .line 182
    :cond_5
    invoke-virtual {v9}, LF/X;->b()Z

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    goto :goto_5

    .line 187
    :cond_6
    move-object/from16 v27, v2

    .line 188
    .line 189
    move/from16 v28, v3

    .line 190
    .line 191
    move-wide/from16 v25, v4

    .line 192
    .line 193
    move-wide/from16 v23, v15

    .line 194
    .line 195
    const-string v2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap"

    .line 196
    .line 197
    invoke-static {v9, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    check-cast v9, Lz0/N;

    .line 201
    .line 202
    invoke-virtual {v11, v9}, LF/V;->b(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v2

    .line 206
    if-nez v2, :cond_7

    .line 207
    .line 208
    const/4 v2, 0x1

    .line 209
    goto :goto_5

    .line 210
    :cond_7
    const/4 v2, 0x0

    .line 211
    :goto_5
    if-eqz v2, :cond_8

    .line 212
    .line 213
    invoke-virtual {v1, v8}, LF/K;->l(I)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    :cond_8
    const/16 v3, 0x8

    .line 217
    .line 218
    goto :goto_6

    .line 219
    :cond_9
    move-object/from16 v27, v2

    .line 220
    .line 221
    move/from16 v28, v3

    .line 222
    .line 223
    move-wide/from16 v25, v4

    .line 224
    .line 225
    move/from16 v20, v8

    .line 226
    .line 227
    move-wide/from16 v21, v9

    .line 228
    .line 229
    move-wide/from16 v23, v15

    .line 230
    .line 231
    move v3, v12

    .line 232
    :goto_6
    shr-long v4, v25, v3

    .line 233
    .line 234
    add-int/lit8 v7, v7, 0x1

    .line 235
    .line 236
    move v12, v3

    .line 237
    move/from16 v8, v20

    .line 238
    .line 239
    move-wide/from16 v9, v21

    .line 240
    .line 241
    move-wide/from16 v15, v23

    .line 242
    .line 243
    move-object/from16 v2, v27

    .line 244
    .line 245
    move/from16 v3, v28

    .line 246
    .line 247
    goto/16 :goto_1

    .line 248
    .line 249
    :cond_a
    move-object/from16 v27, v2

    .line 250
    .line 251
    move/from16 v28, v3

    .line 252
    .line 253
    move/from16 v20, v8

    .line 254
    .line 255
    move-wide/from16 v21, v9

    .line 256
    .line 257
    move v3, v12

    .line 258
    move-wide/from16 v23, v15

    .line 259
    .line 260
    if-ne v6, v3, :cond_d

    .line 261
    .line 262
    move/from16 v3, v28

    .line 263
    .line 264
    goto :goto_7

    .line 265
    :cond_b
    move-object/from16 v27, v2

    .line 266
    .line 267
    move/from16 v20, v8

    .line 268
    .line 269
    move-wide/from16 v21, v9

    .line 270
    .line 271
    move-wide/from16 v23, v15

    .line 272
    .line 273
    :goto_7
    if-eq v14, v3, :cond_d

    .line 274
    .line 275
    add-int/lit8 v14, v14, 0x1

    .line 276
    .line 277
    move/from16 v8, v20

    .line 278
    .line 279
    move-wide/from16 v9, v21

    .line 280
    .line 281
    move-wide/from16 v15, v23

    .line 282
    .line 283
    move-object/from16 v2, v27

    .line 284
    .line 285
    const/16 v12, 0x8

    .line 286
    .line 287
    goto/16 :goto_0

    .line 288
    .line 289
    :cond_c
    move/from16 v20, v8

    .line 290
    .line 291
    move-wide/from16 v21, v9

    .line 292
    .line 293
    const-wide/16 v17, 0xff

    .line 294
    .line 295
    const-wide/16 v23, 0x80

    .line 296
    .line 297
    :cond_d
    iget-object v0, v0, Lz0/A;->j:LF/L;

    .line 298
    .line 299
    invoke-virtual {v0}, LF/X;->c()Z

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    if-eqz v1, :cond_13

    .line 304
    .line 305
    iget-object v1, v0, LF/X;->b:[Ljava/lang/Object;

    .line 306
    .line 307
    iget-object v2, v0, LF/X;->a:[J

    .line 308
    .line 309
    array-length v3, v2

    .line 310
    add-int/lit8 v3, v3, -0x2

    .line 311
    .line 312
    if-ltz v3, :cond_13

    .line 313
    .line 314
    const/4 v4, 0x0

    .line 315
    :goto_8
    aget-wide v5, v2, v4

    .line 316
    .line 317
    not-long v7, v5

    .line 318
    shl-long v7, v7, v20

    .line 319
    .line 320
    and-long/2addr v7, v5

    .line 321
    and-long v7, v7, v21

    .line 322
    .line 323
    cmp-long v7, v7, v21

    .line 324
    .line 325
    if-eqz v7, :cond_12

    .line 326
    .line 327
    sub-int v7, v4, v3

    .line 328
    .line 329
    not-int v7, v7

    .line 330
    ushr-int/lit8 v7, v7, 0x1f

    .line 331
    .line 332
    const/16 v16, 0x8

    .line 333
    .line 334
    rsub-int/lit8 v12, v7, 0x8

    .line 335
    .line 336
    const/4 v7, 0x0

    .line 337
    :goto_9
    if-ge v7, v12, :cond_11

    .line 338
    .line 339
    and-long v8, v5, v17

    .line 340
    .line 341
    cmp-long v8, v8, v23

    .line 342
    .line 343
    if-gez v8, :cond_e

    .line 344
    .line 345
    const/4 v8, 0x1

    .line 346
    goto :goto_a

    .line 347
    :cond_e
    const/4 v8, 0x0

    .line 348
    :goto_a
    if-eqz v8, :cond_10

    .line 349
    .line 350
    shl-int/lit8 v8, v4, 0x3

    .line 351
    .line 352
    add-int/2addr v8, v7

    .line 353
    aget-object v9, v1, v8

    .line 354
    .line 355
    check-cast v9, Lz0/S0;

    .line 356
    .line 357
    iget-object v9, v9, Lz0/S0;->g:LF/K;

    .line 358
    .line 359
    if-eqz v9, :cond_f

    .line 360
    .line 361
    const/4 v9, 0x1

    .line 362
    goto :goto_b

    .line 363
    :cond_f
    const/4 v9, 0x0

    .line 364
    :goto_b
    if-nez v9, :cond_10

    .line 365
    .line 366
    invoke-virtual {v0, v8}, LF/L;->m(I)V

    .line 367
    .line 368
    .line 369
    :cond_10
    const/16 v8, 0x8

    .line 370
    .line 371
    shr-long/2addr v5, v8

    .line 372
    add-int/lit8 v7, v7, 0x1

    .line 373
    .line 374
    goto :goto_9

    .line 375
    :cond_11
    const/16 v8, 0x8

    .line 376
    .line 377
    if-ne v12, v8, :cond_13

    .line 378
    .line 379
    goto :goto_c

    .line 380
    :cond_12
    const/16 v8, 0x8

    .line 381
    .line 382
    :goto_c
    if-eq v4, v3, :cond_13

    .line 383
    .line 384
    add-int/lit8 v4, v4, 0x1

    .line 385
    .line 386
    goto :goto_8

    .line 387
    :cond_13
    return-void
.end method

.method public final E()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lz0/A;->Y:I

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x1

    .line 8
    if-ne v1, v3, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v3, v2

    .line 12
    :goto_0
    if-eqz v3, :cond_1

    .line 13
    .line 14
    iput v2, p0, Lz0/A;->Y:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto :goto_2

    .line 19
    :cond_1
    :goto_1
    monitor-exit v0

    .line 20
    return v3

    .line 21
    :goto_2
    monitor-exit v0

    .line 22
    throw p0
.end method

.method public final F(ZLoi/p;)Lz0/G0;
    .locals 10

    .line 1
    iget-object v0, p0, Lz0/A;->Q:Lz0/G0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v0, "A pausable composition is in progress"

    .line 7
    .line 8
    invoke-static {v0}, Lz0/K0;->b(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    iget-object v9, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 12
    .line 13
    new-instance v1, Lz0/G0;

    .line 14
    .line 15
    iget-object v4, p0, Lz0/A;->X:Lz0/q;

    .line 16
    .line 17
    iget-object v8, p0, Lz0/A;->b:Lp/b;

    .line 18
    .line 19
    iget-object v3, p0, Lz0/A;->a:Lz0/x;

    .line 20
    .line 21
    iget-object v5, p0, Lz0/A;->e:LF/M;

    .line 22
    .line 23
    move-object v2, p0

    .line 24
    move v7, p1

    .line 25
    move-object v6, p2

    .line 26
    invoke-direct/range {v1 .. v9}, Lz0/G0;-><init>(Lz0/A;Lz0/x;Lz0/q;LF/M;Loi/p;ZLp/b;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iput-object v1, v2, Lz0/A;->Q:Lz0/G0;

    .line 30
    .line 31
    return-object v1
.end method

.method public final G()V
    .locals 5

    .line 1
    iget-object v0, p0, Lz0/A;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    sget-object v1, Lz0/B;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-eqz v2, :cond_3

    .line 10
    .line 11
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_2

    .line 16
    .line 17
    instance-of v1, v2, Ljava/util/Set;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    check-cast v2, Ljava/util/Set;

    .line 23
    .line 24
    invoke-virtual {p0, v2, v3}, Lz0/A;->u(Ljava/util/Set;Z)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    instance-of v1, v2, [Ljava/lang/Object;

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    check-cast v2, [Ljava/util/Set;

    .line 33
    .line 34
    array-length v0, v2

    .line 35
    const/4 v1, 0x0

    .line 36
    :goto_0
    if-ge v1, v0, :cond_3

    .line 37
    .line 38
    aget-object v4, v2, v1

    .line 39
    .line 40
    invoke-virtual {p0, v4, v3}, Lz0/A;->u(Ljava/util/Set;Z)V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    const-string v1, "corrupt pendingModifications drain: "

    .line 49
    .line 50
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0}, Lz0/v;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 61
    .line 62
    .line 63
    new-instance p0, Lai/h;

    .line 64
    .line 65
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_2
    const-string p0, "pending composition has not been applied"

    .line 70
    .line 71
    invoke-static {p0}, Lz0/v;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 72
    .line 73
    .line 74
    new-instance p0, Lai/h;

    .line 75
    .line 76
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 77
    .line 78
    .line 79
    throw p0

    .line 80
    :cond_3
    return-void
.end method

.method public final H()V
    .locals 5

    .line 1
    iget-object v0, p0, Lz0/A;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    sget-object v2, Lz0/B;->a:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_3

    .line 15
    .line 16
    instance-of v2, v1, Ljava/util/Set;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    check-cast v1, Ljava/util/Set;

    .line 22
    .line 23
    invoke-virtual {p0, v1, v3}, Lz0/A;->u(Ljava/util/Set;Z)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    instance-of v2, v1, [Ljava/lang/Object;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    check-cast v1, [Ljava/util/Set;

    .line 32
    .line 33
    array-length v0, v1

    .line 34
    move v2, v3

    .line 35
    :goto_0
    if-ge v2, v0, :cond_3

    .line 36
    .line 37
    aget-object v4, v1, v2

    .line 38
    .line 39
    invoke-virtual {p0, v4, v3}, Lz0/A;->u(Ljava/util/Set;Z)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    if-nez v1, :cond_2

    .line 46
    .line 47
    iget-object p0, p0, Lz0/A;->Q:Lz0/G0;

    .line 48
    .line 49
    if-nez p0, :cond_3

    .line 50
    .line 51
    const-string p0, "calling recordModificationsOf and applyChanges concurrently is not supported"

    .line 52
    .line 53
    invoke-static {p0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string v1, "corrupt pendingModifications drain: "

    .line 60
    .line 61
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-static {p0}, Lz0/v;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 72
    .line 73
    .line 74
    new-instance p0, Lai/h;

    .line 75
    .line 76
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 77
    .line 78
    .line 79
    throw p0

    .line 80
    :cond_3
    return-void
.end method

.method public final I()V
    .locals 5

    .line 1
    iget-object v0, p0, Lz0/A;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    sget-object v1, Lbi/z;->a:Lbi/z;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lz0/B;->a:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_3

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    instance-of v2, v1, Ljava/util/Set;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    check-cast v1, Ljava/util/Set;

    .line 26
    .line 27
    invoke-virtual {p0, v1, v3}, Lz0/A;->u(Ljava/util/Set;Z)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    instance-of v2, v1, [Ljava/lang/Object;

    .line 32
    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    check-cast v1, [Ljava/util/Set;

    .line 36
    .line 37
    array-length v0, v1

    .line 38
    move v2, v3

    .line 39
    :goto_0
    if-ge v2, v0, :cond_3

    .line 40
    .line 41
    aget-object v4, v1, v2

    .line 42
    .line 43
    invoke-virtual {p0, v4, v3}, Lz0/A;->u(Ljava/util/Set;Z)V

    .line 44
    .line 45
    .line 46
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v1, "corrupt pendingModifications drain: "

    .line 52
    .line 53
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0}, Lz0/v;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 64
    .line 65
    .line 66
    new-instance p0, Lai/h;

    .line 67
    .line 68
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 69
    .line 70
    .line 71
    throw p0

    .line 72
    :cond_3
    :goto_1
    return-void
.end method

.method public final J()V
    .locals 2

    .line 1
    iget v0, p0, Lz0/A;->Y:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/4 v1, 0x1

    .line 7
    if-eq v0, v1, :cond_3

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    if-eq v0, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    const-string v0, ""

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const-string v0, "The composition is disposed"

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_2
    const-string v0, "A previous pausable composition for this composition was cancelled. This composition must be disposed."

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_3
    const-string v0, "The composition should be activated before setting content."

    .line 25
    .line 26
    :goto_0
    invoke-static {v0}, Lz0/K0;->b(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :goto_1
    iget-object p0, p0, Lz0/A;->Q:Lz0/G0;

    .line 30
    .line 31
    if-nez p0, :cond_4

    .line 32
    .line 33
    return-void

    .line 34
    :cond_4
    const-string p0, "A pausable composition is in progress"

    .line 35
    .line 36
    invoke-static {p0}, Lz0/K0;->b(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final K(Lz0/S0;Lz0/a;Ljava/lang/Object;)Lz0/c0;
    .locals 20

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
    iget-object v4, v0, Lz0/A;->d:Ljava/lang/Object;

    .line 10
    .line 11
    monitor-enter v4

    .line 12
    :try_start_0
    iget-object v5, v0, Lz0/A;->T:Lz0/A;

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    if-eqz v5, :cond_3

    .line 16
    .line 17
    iget-object v7, v0, Lz0/A;->f:Lz0/l1;

    .line 18
    .line 19
    iget v8, v0, Lz0/A;->U:I

    .line 20
    .line 21
    iget-boolean v9, v7, Lz0/l1;->g:Z

    .line 22
    .line 23
    if-eqz v9, :cond_0

    .line 24
    .line 25
    const-string v9, "Writer is active"

    .line 26
    .line 27
    invoke-static {v9}, Lz0/v;->a(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    if-ltz v8, :cond_1

    .line 31
    .line 32
    iget v9, v7, Lz0/l1;->b:I

    .line 33
    .line 34
    if-ge v8, v9, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const-string v9, "Invalid group index"

    .line 38
    .line 39
    invoke-static {v9}, Lz0/v;->a(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    invoke-virtual {v7, v2}, Lz0/l1;->q(Lz0/a;)Z

    .line 43
    .line 44
    .line 45
    move-result v9

    .line 46
    if-eqz v9, :cond_2

    .line 47
    .line 48
    iget-object v7, v7, Lz0/l1;->a:[I

    .line 49
    .line 50
    mul-int/lit8 v9, v8, 0x5

    .line 51
    .line 52
    add-int/lit8 v9, v9, 0x3

    .line 53
    .line 54
    aget v7, v7, v9

    .line 55
    .line 56
    add-int/2addr v7, v8

    .line 57
    iget v9, v2, Lz0/a;->a:I

    .line 58
    .line 59
    if-gt v8, v9, :cond_2

    .line 60
    .line 61
    if-ge v9, v7, :cond_2

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    move-object v5, v6

    .line 65
    :goto_1
    move-object v6, v5

    .line 66
    goto :goto_2

    .line 67
    :catchall_0
    move-exception v0

    .line 68
    goto/16 :goto_7

    .line 69
    .line 70
    :cond_3
    :goto_2
    if-nez v6, :cond_e

    .line 71
    .line 72
    iget-object v5, v0, Lz0/A;->X:Lz0/q;

    .line 73
    .line 74
    iget-boolean v7, v5, Lz0/q;->F:Z

    .line 75
    .line 76
    if-eqz v7, :cond_4

    .line 77
    .line 78
    invoke-virtual {v5, v1, v3}, Lz0/q;->D0(Lz0/S0;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-eqz v5, :cond_4

    .line 83
    .line 84
    const/4 v5, 0x1

    .line 85
    goto :goto_3

    .line 86
    :cond_4
    const/4 v5, 0x0

    .line 87
    :goto_3
    if-eqz v5, :cond_5

    .line 88
    .line 89
    sget-object v0, Lz0/c0;->IMMINENT:Lz0/c0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    monitor-exit v4

    .line 92
    return-object v0

    .line 93
    :cond_5
    if-nez v3, :cond_6

    .line 94
    .line 95
    :try_start_1
    iget-object v5, v0, Lz0/A;->H:LF/K;

    .line 96
    .line 97
    sget-object v7, Lz0/h1;->a:Lz0/h1;

    .line 98
    .line 99
    invoke-virtual {v5, v1, v7}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    goto/16 :goto_6

    .line 103
    .line 104
    :cond_6
    instance-of v5, v3, Lz0/N;

    .line 105
    .line 106
    if-nez v5, :cond_7

    .line 107
    .line 108
    iget-object v5, v0, Lz0/A;->H:LF/K;

    .line 109
    .line 110
    sget-object v7, Lz0/h1;->a:Lz0/h1;

    .line 111
    .line 112
    invoke-virtual {v5, v1, v7}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    goto/16 :goto_6

    .line 116
    .line 117
    :cond_7
    iget-object v5, v0, Lz0/A;->H:LF/K;

    .line 118
    .line 119
    invoke-virtual {v5, v1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    if-eqz v5, :cond_d

    .line 124
    .line 125
    instance-of v7, v5, LF/L;

    .line 126
    .line 127
    if-eqz v7, :cond_c

    .line 128
    .line 129
    check-cast v5, LF/L;

    .line 130
    .line 131
    iget-object v7, v5, LF/X;->b:[Ljava/lang/Object;

    .line 132
    .line 133
    iget-object v5, v5, LF/X;->a:[J

    .line 134
    .line 135
    array-length v9, v5

    .line 136
    add-int/lit8 v9, v9, -0x2

    .line 137
    .line 138
    if-ltz v9, :cond_d

    .line 139
    .line 140
    const/4 v10, 0x0

    .line 141
    :goto_4
    aget-wide v11, v5, v10

    .line 142
    .line 143
    not-long v13, v11

    .line 144
    const/4 v15, 0x7

    .line 145
    shl-long/2addr v13, v15

    .line 146
    and-long/2addr v13, v11

    .line 147
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    and-long/2addr v13, v15

    .line 153
    cmp-long v13, v13, v15

    .line 154
    .line 155
    if-eqz v13, :cond_b

    .line 156
    .line 157
    sub-int v13, v10, v9

    .line 158
    .line 159
    not-int v13, v13

    .line 160
    ushr-int/lit8 v13, v13, 0x1f

    .line 161
    .line 162
    const/16 v14, 0x8

    .line 163
    .line 164
    rsub-int/lit8 v13, v13, 0x8

    .line 165
    .line 166
    const/4 v15, 0x0

    .line 167
    :goto_5
    if-ge v15, v13, :cond_a

    .line 168
    .line 169
    const-wide/16 v16, 0xff

    .line 170
    .line 171
    and-long v16, v11, v16

    .line 172
    .line 173
    const-wide/16 v18, 0x80

    .line 174
    .line 175
    cmp-long v16, v16, v18

    .line 176
    .line 177
    if-gez v16, :cond_8

    .line 178
    .line 179
    shl-int/lit8 v16, v10, 0x3

    .line 180
    .line 181
    add-int v16, v16, v15

    .line 182
    .line 183
    aget-object v8, v7, v16

    .line 184
    .line 185
    move/from16 v16, v14

    .line 186
    .line 187
    sget-object v14, Lz0/h1;->a:Lz0/h1;

    .line 188
    .line 189
    if-ne v8, v14, :cond_9

    .line 190
    .line 191
    goto :goto_6

    .line 192
    :cond_8
    move/from16 v16, v14

    .line 193
    .line 194
    :cond_9
    shr-long v11, v11, v16

    .line 195
    .line 196
    add-int/lit8 v15, v15, 0x1

    .line 197
    .line 198
    move/from16 v14, v16

    .line 199
    .line 200
    goto :goto_5

    .line 201
    :cond_a
    move v8, v14

    .line 202
    if-ne v13, v8, :cond_d

    .line 203
    .line 204
    :cond_b
    if-eq v10, v9, :cond_d

    .line 205
    .line 206
    add-int/lit8 v10, v10, 0x1

    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_c
    sget-object v7, Lz0/h1;->a:Lz0/h1;

    .line 210
    .line 211
    if-ne v5, v7, :cond_d

    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_d
    iget-object v5, v0, Lz0/A;->H:LF/K;

    .line 215
    .line 216
    invoke-static {v5, v1, v3}, LB0/f;->a(LF/K;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 217
    .line 218
    .line 219
    :cond_e
    :goto_6
    monitor-exit v4

    .line 220
    if-eqz v6, :cond_f

    .line 221
    .line 222
    invoke-virtual {v6, v1, v2, v3}, Lz0/A;->K(Lz0/S0;Lz0/a;Ljava/lang/Object;)Lz0/c0;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    return-object v0

    .line 227
    :cond_f
    iget-object v1, v0, Lz0/A;->a:Lz0/x;

    .line 228
    .line 229
    invoke-virtual {v1, v0}, Lz0/x;->m(Lz0/L;)V

    .line 230
    .line 231
    .line 232
    iget-object v0, v0, Lz0/A;->X:Lz0/q;

    .line 233
    .line 234
    iget-boolean v0, v0, Lz0/q;->F:Z

    .line 235
    .line 236
    if-eqz v0, :cond_10

    .line 237
    .line 238
    sget-object v0, Lz0/c0;->DEFERRED:Lz0/c0;

    .line 239
    .line 240
    return-object v0

    .line 241
    :cond_10
    sget-object v0, Lz0/c0;->SCHEDULED:Lz0/c0;

    .line 242
    .line 243
    return-object v0

    .line 244
    :goto_7
    monitor-exit v4

    .line 245
    throw v0
.end method

.method public final L(Ljava/lang/Object;)V
    .locals 14

    .line 1
    iget-object v0, p0, Lz0/A;->g:LF/K;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    instance-of v1, v0, LF/L;

    .line 10
    .line 11
    iget-object p0, p0, Lz0/A;->y:LF/K;

    .line 12
    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    check-cast v0, LF/L;

    .line 16
    .line 17
    iget-object v1, v0, LF/X;->b:[Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v0, v0, LF/X;->a:[J

    .line 20
    .line 21
    array-length v2, v0

    .line 22
    add-int/lit8 v2, v2, -0x2

    .line 23
    .line 24
    if-ltz v2, :cond_4

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    move v4, v3

    .line 28
    :goto_0
    aget-wide v5, v0, v4

    .line 29
    .line 30
    not-long v7, v5

    .line 31
    const/4 v9, 0x7

    .line 32
    shl-long/2addr v7, v9

    .line 33
    and-long/2addr v7, v5

    .line 34
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    and-long/2addr v7, v9

    .line 40
    cmp-long v7, v7, v9

    .line 41
    .line 42
    if-eqz v7, :cond_2

    .line 43
    .line 44
    sub-int v7, v4, v2

    .line 45
    .line 46
    not-int v7, v7

    .line 47
    ushr-int/lit8 v7, v7, 0x1f

    .line 48
    .line 49
    const/16 v8, 0x8

    .line 50
    .line 51
    rsub-int/lit8 v7, v7, 0x8

    .line 52
    .line 53
    move v9, v3

    .line 54
    :goto_1
    if-ge v9, v7, :cond_1

    .line 55
    .line 56
    const-wide/16 v10, 0xff

    .line 57
    .line 58
    and-long/2addr v10, v5

    .line 59
    const-wide/16 v12, 0x80

    .line 60
    .line 61
    cmp-long v10, v10, v12

    .line 62
    .line 63
    if-gez v10, :cond_0

    .line 64
    .line 65
    shl-int/lit8 v10, v4, 0x3

    .line 66
    .line 67
    add-int/2addr v10, v9

    .line 68
    aget-object v10, v1, v10

    .line 69
    .line 70
    check-cast v10, Lz0/S0;

    .line 71
    .line 72
    invoke-virtual {v10, p1}, Lz0/S0;->c(Ljava/lang/Object;)Lz0/c0;

    .line 73
    .line 74
    .line 75
    move-result-object v11

    .line 76
    sget-object v12, Lz0/c0;->IMMINENT:Lz0/c0;

    .line 77
    .line 78
    if-ne v11, v12, :cond_0

    .line 79
    .line 80
    invoke-static {p0, p1, v10}, LB0/f;->a(LF/K;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_0
    shr-long/2addr v5, v8

    .line 84
    add-int/lit8 v9, v9, 0x1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_1
    if-ne v7, v8, :cond_4

    .line 88
    .line 89
    :cond_2
    if-eq v4, v2, :cond_4

    .line 90
    .line 91
    add-int/lit8 v4, v4, 0x1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_3
    check-cast v0, Lz0/S0;

    .line 95
    .line 96
    invoke-virtual {v0, p1}, Lz0/S0;->c(Ljava/lang/Object;)Lz0/c0;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    sget-object v2, Lz0/c0;->IMMINENT:Lz0/c0;

    .line 101
    .line 102
    if-ne v1, v2, :cond_4

    .line 103
    .line 104
    invoke-static {p0, p1, v0}, LB0/f;->a(LF/K;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_4
    return-void
.end method

.method public final a(Ljava/lang/Object;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lz0/A;->X:Lz0/q;

    .line 6
    .line 7
    iget v3, v2, Lz0/q;->A:I

    .line 8
    .line 9
    if-lez v3, :cond_0

    .line 10
    .line 11
    goto/16 :goto_5

    .line 12
    .line 13
    :cond_0
    invoke-virtual {v2}, Lz0/q;->f0()Lz0/S0;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_c

    .line 18
    .line 19
    iget v3, v2, Lz0/S0;->b:I

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    or-int/2addr v3, v4

    .line 23
    iput v3, v2, Lz0/S0;->b:I

    .line 24
    .line 25
    and-int/lit8 v3, v3, 0x20

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    if-eqz v3, :cond_2

    .line 29
    .line 30
    :cond_1
    const/4 v3, 0x0

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    iget-object v3, v2, Lz0/S0;->f:LF/G;

    .line 33
    .line 34
    if-nez v3, :cond_3

    .line 35
    .line 36
    new-instance v3, LF/G;

    .line 37
    .line 38
    invoke-direct {v3, v5}, LF/G;-><init>(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iput-object v3, v2, Lz0/S0;->f:LF/G;

    .line 42
    .line 43
    :cond_3
    iget v7, v2, Lz0/S0;->e:I

    .line 44
    .line 45
    invoke-virtual {v3, v1}, LF/G;->e(Ljava/lang/Object;)I

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    if-gez v8, :cond_4

    .line 50
    .line 51
    not-int v8, v8

    .line 52
    const/4 v9, -0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_4
    iget-object v9, v3, LF/N;->c:[I

    .line 55
    .line 56
    aget v9, v9, v8

    .line 57
    .line 58
    :goto_0
    iget-object v10, v3, LF/N;->b:[Ljava/lang/Object;

    .line 59
    .line 60
    aput-object v1, v10, v8

    .line 61
    .line 62
    iget-object v3, v3, LF/N;->c:[I

    .line 63
    .line 64
    aput v7, v3, v8

    .line 65
    .line 66
    iget v3, v2, Lz0/S0;->e:I

    .line 67
    .line 68
    if-ne v9, v3, :cond_1

    .line 69
    .line 70
    move v3, v4

    .line 71
    :goto_1
    iget-object v7, v0, Lz0/A;->V:Lcom/google/android/gms/internal/measurement/t2;

    .line 72
    .line 73
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t2;->a()V

    .line 74
    .line 75
    .line 76
    if-nez v3, :cond_c

    .line 77
    .line 78
    instance-of v3, v1, LM0/x;

    .line 79
    .line 80
    if-eqz v3, :cond_5

    .line 81
    .line 82
    move-object v3, v1

    .line 83
    check-cast v3, LM0/x;

    .line 84
    .line 85
    invoke-virtual {v3, v4}, LM0/x;->j(I)V

    .line 86
    .line 87
    .line 88
    :cond_5
    iget-object v3, v0, Lz0/A;->g:LF/K;

    .line 89
    .line 90
    invoke-static {v3, v1, v2}, LB0/f;->a(LF/K;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    instance-of v3, v1, Lz0/N;

    .line 94
    .line 95
    if-eqz v3, :cond_c

    .line 96
    .line 97
    move-object v3, v1

    .line 98
    check-cast v3, Lz0/N;

    .line 99
    .line 100
    invoke-interface {v3}, Lz0/N;->t()Lz0/M$a;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    iget-object v0, v0, Lz0/A;->k:LF/K;

    .line 105
    .line 106
    invoke-static {v0, v1}, LB0/f;->c(LF/K;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object v8, v7, Lz0/M$a;->e:LF/G;

    .line 110
    .line 111
    iget-object v9, v8, LF/N;->b:[Ljava/lang/Object;

    .line 112
    .line 113
    iget-object v8, v8, LF/N;->a:[J

    .line 114
    .line 115
    array-length v10, v8

    .line 116
    add-int/lit8 v10, v10, -0x2

    .line 117
    .line 118
    if-ltz v10, :cond_a

    .line 119
    .line 120
    const/4 v11, 0x0

    .line 121
    :goto_2
    aget-wide v12, v8, v11

    .line 122
    .line 123
    not-long v14, v12

    .line 124
    const/16 v16, 0x7

    .line 125
    .line 126
    shl-long v14, v14, v16

    .line 127
    .line 128
    and-long/2addr v14, v12

    .line 129
    const-wide v16, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    and-long v14, v14, v16

    .line 135
    .line 136
    cmp-long v14, v14, v16

    .line 137
    .line 138
    if-eqz v14, :cond_9

    .line 139
    .line 140
    sub-int v14, v11, v10

    .line 141
    .line 142
    not-int v14, v14

    .line 143
    ushr-int/lit8 v14, v14, 0x1f

    .line 144
    .line 145
    const/16 v15, 0x8

    .line 146
    .line 147
    rsub-int/lit8 v14, v14, 0x8

    .line 148
    .line 149
    const/4 v6, 0x0

    .line 150
    :goto_3
    if-ge v6, v14, :cond_8

    .line 151
    .line 152
    const-wide/16 v17, 0xff

    .line 153
    .line 154
    and-long v17, v12, v17

    .line 155
    .line 156
    const-wide/16 v19, 0x80

    .line 157
    .line 158
    cmp-long v17, v17, v19

    .line 159
    .line 160
    if-gez v17, :cond_7

    .line 161
    .line 162
    shl-int/lit8 v17, v11, 0x3

    .line 163
    .line 164
    add-int v17, v17, v6

    .line 165
    .line 166
    aget-object v17, v9, v17

    .line 167
    .line 168
    move-object/from16 v5, v17

    .line 169
    .line 170
    check-cast v5, LM0/w;

    .line 171
    .line 172
    move/from16 p0, v15

    .line 173
    .line 174
    instance-of v15, v5, LM0/x;

    .line 175
    .line 176
    if-eqz v15, :cond_6

    .line 177
    .line 178
    move-object v15, v5

    .line 179
    check-cast v15, LM0/x;

    .line 180
    .line 181
    invoke-virtual {v15, v4}, LM0/x;->j(I)V

    .line 182
    .line 183
    .line 184
    :cond_6
    invoke-static {v0, v5, v1}, LB0/f;->a(LF/K;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_7
    move/from16 p0, v15

    .line 189
    .line 190
    :goto_4
    shr-long v12, v12, p0

    .line 191
    .line 192
    add-int/lit8 v6, v6, 0x1

    .line 193
    .line 194
    move/from16 v15, p0

    .line 195
    .line 196
    const/4 v5, 0x0

    .line 197
    goto :goto_3

    .line 198
    :cond_8
    move v5, v15

    .line 199
    if-ne v14, v5, :cond_a

    .line 200
    .line 201
    :cond_9
    if-eq v11, v10, :cond_a

    .line 202
    .line 203
    add-int/lit8 v11, v11, 0x1

    .line 204
    .line 205
    const/4 v5, 0x0

    .line 206
    goto :goto_2

    .line 207
    :cond_a
    iget-object v0, v7, Lz0/M$a;->f:Ljava/lang/Object;

    .line 208
    .line 209
    iget-object v1, v2, Lz0/S0;->g:LF/K;

    .line 210
    .line 211
    if-nez v1, :cond_b

    .line 212
    .line 213
    new-instance v1, LF/K;

    .line 214
    .line 215
    const/4 v4, 0x0

    .line 216
    invoke-direct {v1, v4}, LF/K;-><init>(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    iput-object v1, v2, Lz0/S0;->g:LF/K;

    .line 220
    .line 221
    :cond_b
    invoke-virtual {v1, v3, v0}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    :cond_c
    :goto_5
    return-void
.end method

.method public final b(Loi/p;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lz0/A;->E()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lz0/A;->J()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lz0/A;->X:Lz0/q;

    .line 8
    .line 9
    const/16 v1, 0x64

    .line 10
    .line 11
    iput v1, v0, Lz0/q;->z:I

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    iput-boolean v1, v0, Lz0/q;->y:Z

    .line 15
    .line 16
    iput-object p1, p0, Lz0/A;->Z:Loi/p;

    .line 17
    .line 18
    iget-object v1, p0, Lz0/A;->a:Lz0/x;

    .line 19
    .line 20
    invoke-virtual {v1, p0, p1}, Lz0/x;->a(Lz0/L;Loi/p;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lz0/q;->b0()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final c(Loi/p;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lz0/A;->E()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lz0/A;->J()V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lz0/A;->a:Lz0/x;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lz0/A;->X:Lz0/q;

    .line 13
    .line 14
    const/16 v2, 0x64

    .line 15
    .line 16
    iput v2, v0, Lz0/q;->z:I

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    iput-boolean v2, v0, Lz0/q;->y:Z

    .line 20
    .line 21
    iput-object p1, p0, Lz0/A;->Z:Loi/p;

    .line 22
    .line 23
    invoke-virtual {v1, p0, p1}, Lz0/x;->a(Lz0/L;Loi/p;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lz0/q;->b0()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    iput-object p1, p0, Lz0/A;->Z:Loi/p;

    .line 31
    .line 32
    invoke-virtual {v1, p0, p1}, Lz0/x;->a(Lz0/L;Loi/p;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lz0/A;->L:Z

    .line 3
    .line 4
    iget-object p0, p0, Lz0/A;->V:Lcom/google/android/gms/internal/measurement/t2;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t2;->a()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final dispose()V
    .locals 9

    .line 1
    const/4 v0, 0x3

    .line 2
    iget-object v1, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 3
    .line 4
    monitor-enter v1

    .line 5
    :try_start_0
    iget-object v2, p0, Lz0/A;->X:Lz0/q;

    .line 6
    .line 7
    iget-boolean v2, v2, Lz0/q;->F:Z

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    const-string v2, "Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block."

    .line 12
    .line 13
    invoke-static {v2}, Lz0/K0;->b(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto/16 :goto_5

    .line 19
    .line 20
    :cond_0
    :goto_0
    iget v2, p0, Lz0/A;->Y:I

    .line 21
    .line 22
    if-eq v2, v0, :cond_6

    .line 23
    .line 24
    iput v0, p0, Lz0/A;->Y:I

    .line 25
    .line 26
    sget-object v2, Lz0/i;->b:LH0/h;

    .line 27
    .line 28
    iput-object v2, p0, Lz0/A;->Z:Loi/p;

    .line 29
    .line 30
    iget-object v2, p0, Lz0/A;->X:Lz0/q;

    .line 31
    .line 32
    iget-object v2, v2, Lz0/q;->L:LA0/a;

    .line 33
    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0, v2}, Lz0/A;->C(LA0/a;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object v2, p0, Lz0/A;->f:Lz0/l1;

    .line 40
    .line 41
    iget v2, v2, Lz0/l1;->b:I

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    const/4 v4, 0x1

    .line 45
    if-lez v2, :cond_2

    .line 46
    .line 47
    move v2, v4

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    move v2, v3

    .line 50
    :goto_1
    if-nez v2, :cond_3

    .line 51
    .line 52
    iget-object v5, p0, Lz0/A;->e:LF/M;

    .line 53
    .line 54
    iget-object v5, v5, LF/Z;->a:LF/L;

    .line 55
    .line 56
    invoke-virtual {v5}, LF/X;->b()Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-nez v5, :cond_5

    .line 61
    .line 62
    :cond_3
    iget-object v5, p0, Lz0/A;->W:LH0/o;

    .line 63
    .line 64
    iget-object v6, p0, Lz0/A;->e:LF/M;

    .line 65
    .line 66
    iget-object v7, p0, Lz0/A;->X:Lz0/q;

    .line 67
    .line 68
    invoke-virtual {v7}, Lz0/q;->h0()LN0/h;

    .line 69
    .line 70
    .line 71
    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    :try_start_1
    invoke-virtual {v5, v6, v7}, LH0/o;->g(Ljava/util/Set;LN0/h;)V

    .line 73
    .line 74
    .line 75
    if-eqz v2, :cond_4

    .line 76
    .line 77
    iget-object v2, p0, Lz0/A;->b:Lp/b;

    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    iget-object v2, p0, Lz0/A;->f:Lz0/l1;

    .line 83
    .line 84
    invoke-virtual {v2}, Lz0/l1;->g()Lz0/o1;

    .line 85
    .line 86
    .line 87
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 88
    :try_start_2
    iget-object v6, p0, Lz0/A;->W:LH0/o;

    .line 89
    .line 90
    iget v7, v2, Lz0/o1;->t:I

    .line 91
    .line 92
    new-instance v8, Lcom/apple/android/music/browse/i;

    .line 93
    .line 94
    invoke-direct {v8, v6, v0}, Lcom/apple/android/music/browse/i;-><init>(Ljava/lang/Object;I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2, v7, v8}, Lz0/o1;->n(ILoi/p;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v2}, Lz0/o1;->J()Z

    .line 101
    .line 102
    .line 103
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 104
    .line 105
    :try_start_3
    invoke-virtual {v2, v4}, Lz0/o1;->e(Z)V

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, Lz0/A;->b:Lp/b;

    .line 109
    .line 110
    invoke-virtual {v0}, Lp/b;->clear()V

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lz0/A;->b:Lp/b;

    .line 114
    .line 115
    invoke-interface {v0}, Lz0/c;->g()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v5}, LH0/o;->c()V

    .line 119
    .line 120
    .line 121
    goto :goto_2

    .line 122
    :catchall_1
    move-exception p0

    .line 123
    goto :goto_3

    .line 124
    :catchall_2
    move-exception p0

    .line 125
    invoke-virtual {v2, v3}, Lz0/o1;->e(Z)V

    .line 126
    .line 127
    .line 128
    throw p0

    .line 129
    :cond_4
    :goto_2
    invoke-virtual {v5}, LH0/o;->b()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 130
    .line 131
    .line 132
    :try_start_4
    invoke-virtual {v5}, LH0/o;->a()V

    .line 133
    .line 134
    .line 135
    :cond_5
    iget-object v0, p0, Lz0/A;->X:Lz0/q;

    .line 136
    .line 137
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    const-string v2, "Compose:Composer.dispose"

    .line 141
    .line 142
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 143
    .line 144
    .line 145
    :try_start_5
    iget-object v2, v0, Lz0/q;->b:Lz0/x;

    .line 146
    .line 147
    invoke-virtual {v2, v0}, Lz0/x;->w(Lz0/n;)V

    .line 148
    .line 149
    .line 150
    iget-object v2, v0, Lz0/q;->E:Ljava/util/ArrayList;

    .line 151
    .line 152
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 153
    .line 154
    .line 155
    iget-object v2, v0, Lz0/q;->s:Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 158
    .line 159
    .line 160
    iget-object v2, v0, Lz0/q;->e:LA0/a;

    .line 161
    .line 162
    iget-object v2, v2, LA0/a;->b:LA0/h;

    .line 163
    .line 164
    invoke-virtual {v2}, LA0/h;->h1()V

    .line 165
    .line 166
    .line 167
    const/4 v2, 0x0

    .line 168
    iput-object v2, v0, Lz0/q;->v:LF/B;

    .line 169
    .line 170
    iget-object v0, v0, Lz0/q;->a:Lp/b;

    .line 171
    .line 172
    invoke-virtual {v0}, Lp/b;->clear()V

    .line 173
    .line 174
    .line 175
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 176
    .line 177
    :try_start_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 178
    .line 179
    .line 180
    goto :goto_4

    .line 181
    :catchall_3
    move-exception p0

    .line 182
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 183
    .line 184
    .line 185
    throw p0

    .line 186
    :goto_3
    invoke-virtual {v5}, LH0/o;->a()V

    .line 187
    .line 188
    .line 189
    throw p0

    .line 190
    :cond_6
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 191
    .line 192
    monitor-exit v1

    .line 193
    iget-object v0, p0, Lz0/A;->a:Lz0/x;

    .line 194
    .line 195
    invoke-virtual {v0, p0}, Lz0/x;->x(Lz0/A;)V

    .line 196
    .line 197
    .line 198
    return-void

    .line 199
    :goto_5
    monitor-exit v1

    .line 200
    throw p0
.end method

.method public final e()Z
    .locals 1

    .line 1
    iget p0, p0, Lz0/A;->Y:I

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final f()V
    .locals 5

    .line 1
    iget-object v0, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/A;->x:LA0/a;

    .line 5
    .line 6
    iget-object v1, v1, LA0/a;->b:LA0/h;

    .line 7
    .line 8
    invoke-virtual {v1}, LA0/h;->k1()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lz0/A;->x:LA0/a;

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Lz0/A;->C(LA0/a;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :goto_1
    :try_start_1
    iget-object v2, p0, Lz0/A;->e:LF/M;

    .line 27
    .line 28
    iget-object v2, v2, LF/Z;->a:LF/L;

    .line 29
    .line 30
    invoke-virtual {v2}, LF/X;->b()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    iget-object v2, p0, Lz0/A;->W:LH0/o;

    .line 37
    .line 38
    iget-object v3, p0, Lz0/A;->e:LF/M;

    .line 39
    .line 40
    iget-object v4, p0, Lz0/A;->X:Lz0/q;

    .line 41
    .line 42
    invoke-virtual {v4}, Lz0/q;->h0()LN0/h;

    .line 43
    .line 44
    .line 45
    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 46
    :try_start_2
    invoke-virtual {v2, v3, v4}, LH0/o;->g(Ljava/util/Set;LN0/h;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, LH0/o;->b()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 50
    .line 51
    .line 52
    :try_start_3
    invoke-virtual {v2}, LH0/o;->a()V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :catchall_1
    move-exception v1

    .line 57
    goto :goto_3

    .line 58
    :catchall_2
    move-exception v1

    .line 59
    invoke-virtual {v2}, LH0/o;->a()V

    .line 60
    .line 61
    .line 62
    throw v1

    .line 63
    :cond_1
    :goto_2
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 64
    :goto_3
    :try_start_4
    invoke-virtual {p0}, Lz0/A;->y()V

    .line 65
    .line 66
    .line 67
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 68
    :catchall_3
    move-exception p0

    .line 69
    monitor-exit v0

    .line 70
    throw p0
.end method

.method public final g(LRb/r;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lz0/A;->X:Lz0/q;

    .line 2
    .line 3
    iget-boolean v0, p0, Lz0/q;->F:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "Preparing a composition while composing is not supported"

    .line 8
    .line 9
    invoke-static {v0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lz0/q;->F:Z

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    :try_start_0
    invoke-virtual {p1}, LRb/r;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    iput-boolean v0, p0, Lz0/q;->F:Z

    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    iput-boolean v0, p0, Lz0/q;->F:Z

    .line 24
    .line 25
    throw p1
.end method

.method public final h(LB0/e;)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    :goto_0
    iget-object v1, p0, Lz0/A;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_3

    .line 9
    .line 10
    sget-object v2, Lz0/B;->a:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    instance-of v2, v1, Ljava/util/Set;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    new-array v2, v2, [Ljava/util/Set;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    aput-object v1, v2, v3

    .line 28
    .line 29
    aput-object p1, v2, v0

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_1
    instance-of v2, v1, [Ljava/lang/Object;

    .line 33
    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    move-object v2, v1

    .line 37
    check-cast v2, [Ljava/util/Set;

    .line 38
    .line 39
    array-length v3, v2

    .line 40
    add-int/lit8 v4, v3, 0x1

    .line 41
    .line 42
    invoke-static {v2, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    aput-object p1, v2, v3

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    new-instance v0, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string v1, "corrupt pendingModifications: "

    .line 54
    .line 55
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, Lz0/A;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 59
    .line 60
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p1

    .line 75
    :cond_3
    :goto_1
    move-object v2, p1

    .line 76
    :goto_2
    iget-object v3, p0, Lz0/A;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 77
    .line 78
    :cond_4
    invoke-virtual {v3, v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    if-eqz v4, :cond_6

    .line 83
    .line 84
    if-nez v1, :cond_5

    .line 85
    .line 86
    iget-object p1, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 87
    .line 88
    monitor-enter p1

    .line 89
    :try_start_0
    invoke-virtual {p0}, Lz0/A;->H()V

    .line 90
    .line 91
    .line 92
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    monitor-exit p1

    .line 95
    return-void

    .line 96
    :catchall_0
    move-exception p0

    .line 97
    monitor-exit p1

    .line 98
    throw p0

    .line 99
    :cond_5
    return-void

    .line 100
    :cond_6
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    if-eq v4, v1, :cond_4

    .line 105
    .line 106
    goto :goto_0
.end method

.method public final i(Lz0/S0;Ljava/lang/Object;)Lz0/c0;
    .locals 2

    .line 1
    iget v0, p1, Lz0/S0;->b:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    or-int/lit8 v0, v0, 0x4

    .line 8
    .line 9
    iput v0, p1, Lz0/S0;->b:I

    .line 10
    .line 11
    :cond_0
    iget-object v0, p1, Lz0/S0;->c:Lz0/a;

    .line 12
    .line 13
    if-eqz v0, :cond_6

    .line 14
    .line 15
    invoke-virtual {v0}, Lz0/a;->a()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object v1, p0, Lz0/A;->f:Lz0/l1;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Lz0/l1;->q(Lz0/a;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    iget-object v0, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 31
    .line 32
    monitor-enter v0

    .line 33
    :try_start_0
    iget-object p0, p0, Lz0/A;->T:Lz0/A;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    monitor-exit v0

    .line 36
    if-eqz p0, :cond_2

    .line 37
    .line 38
    iget-object p0, p0, Lz0/A;->X:Lz0/q;

    .line 39
    .line 40
    iget-boolean v0, p0, Lz0/q;->F:Z

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0, p1, p2}, Lz0/q;->D0(Lz0/S0;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    sget-object p0, Lz0/c0;->IMMINENT:Lz0/c0;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_2
    sget-object p0, Lz0/c0;->IGNORED:Lz0/c0;

    .line 54
    .line 55
    return-object p0

    .line 56
    :catchall_0
    move-exception p0

    .line 57
    monitor-exit v0

    .line 58
    throw p0

    .line 59
    :cond_3
    iget-object v1, p1, Lz0/S0;->d:Loi/p;

    .line 60
    .line 61
    if-eqz v1, :cond_5

    .line 62
    .line 63
    invoke-virtual {p0, p1, v0, p2}, Lz0/A;->K(Lz0/S0;Lz0/a;Ljava/lang/Object;)Lz0/c0;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    sget-object p2, Lz0/c0;->IGNORED:Lz0/c0;

    .line 68
    .line 69
    if-eq p1, p2, :cond_4

    .line 70
    .line 71
    iget-object p0, p0, Lz0/A;->V:Lcom/google/android/gms/internal/measurement/t2;

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t2;->a()V

    .line 74
    .line 75
    .line 76
    :cond_4
    return-object p1

    .line 77
    :cond_5
    sget-object p0, Lz0/c0;->IGNORED:Lz0/c0;

    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_6
    :goto_0
    sget-object p0, Lz0/c0;->IGNORED:Lz0/c0;

    .line 81
    .line 82
    return-object p0
.end method

.method public final j(Lz0/o0;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lz0/A;->W:LH0/o;

    .line 2
    .line 3
    iget-object v1, p0, Lz0/A;->e:LF/M;

    .line 4
    .line 5
    iget-object p0, p0, Lz0/A;->X:Lz0/q;

    .line 6
    .line 7
    invoke-virtual {p0}, Lz0/q;->h0()LN0/h;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :try_start_0
    invoke-virtual {v0, v1, p0}, LH0/o;->g(Ljava/util/Set;LN0/h;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p1, Lz0/o0;->a:Lz0/l1;

    .line 15
    .line 16
    invoke-virtual {p0}, Lz0/l1;->g()Lz0/o1;

    .line 17
    .line 18
    .line 19
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    :try_start_1
    iget p1, p0, Lz0/o1;->t:I

    .line 21
    .line 22
    new-instance v1, Lcom/apple/android/music/browse/i;

    .line 23
    .line 24
    const/4 v2, 0x3

    .line 25
    invoke-direct {v1, v0, v2}, Lcom/apple/android/music/browse/i;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1, v1}, Lz0/o1;->n(ILoi/p;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lz0/o1;->J()Z

    .line 32
    .line 33
    .line 34
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    :try_start_2
    invoke-virtual {p0, p1}, Lz0/o1;->e(Z)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, LH0/o;->c()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, LH0/o;->a()V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :catchall_0
    move-exception p0

    .line 48
    goto :goto_0

    .line 49
    :catchall_1
    move-exception p1

    .line 50
    const/4 v1, 0x0

    .line 51
    :try_start_3
    invoke-virtual {p0, v1}, Lz0/o1;->e(Z)V

    .line 52
    .line 53
    .line 54
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 55
    :goto_0
    invoke-virtual {v0}, LH0/o;->a()V

    .line 56
    .line 57
    .line 58
    throw p0
.end method

.method public final k(Loi/p;)Lz0/G0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lz0/A;->E()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lz0/A;->J()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p0, v0, p1}, Lz0/A;->F(ZLoi/p;)Lz0/G0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final l()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/A;->Q:Lz0/G0;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_3

    .line 8
    .line 9
    iget-object v3, v1, Lz0/G0;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    sget-object v4, Lz0/H0;->Recomposing:Lz0/H0;

    .line 16
    .line 17
    if-ne v3, v4, :cond_0

    .line 18
    .line 19
    iget-wide v3, v1, Lz0/G0;->i:J

    .line 20
    .line 21
    invoke-static {}, LF2/a;->e()J

    .line 22
    .line 23
    .line 24
    move-result-wide v5

    .line 25
    cmp-long v3, v3, v5

    .line 26
    .line 27
    if-nez v3, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    iget-object p0, v1, Lz0/G0;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 31
    .line 32
    sget-object v3, Lz0/H0;->ApplyPending:Lz0/H0;

    .line 33
    .line 34
    sget-object v4, Lz0/H0;->RecomposePending:Lz0/H0;

    .line 35
    .line 36
    :cond_1
    invoke-virtual {p0, v3, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    if-eq v5, v3, :cond_1

    .line 48
    .line 49
    :goto_0
    iget-object p0, v1, Lz0/G0;->l:Lz0/Z0;

    .line 50
    .line 51
    iget-object p0, p0, Lz0/Z0;->a:LF/A;

    .line 52
    .line 53
    const/16 v1, 0x9

    .line 54
    .line 55
    invoke-virtual {p0, v1}, LF/A;->e(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 56
    .line 57
    .line 58
    monitor-exit v0

    .line 59
    return v2

    .line 60
    :cond_3
    :goto_1
    :try_start_1
    invoke-virtual {p0}, Lz0/A;->G()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 61
    .line 62
    .line 63
    :try_start_2
    iget-object v1, p0, Lz0/A;->H:LF/K;

    .line 64
    .line 65
    invoke-static {}, LF/W;->b()LF/K;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    iput-object v3, p0, Lz0/A;->H:LF/K;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 70
    .line 71
    :try_start_3
    iget-object v3, p0, Lz0/A;->X:Lz0/q;

    .line 72
    .line 73
    iget-object v4, p0, Lz0/A;->M:Lz0/i1;

    .line 74
    .line 75
    iget-object v5, v3, Lz0/q;->e:LA0/a;

    .line 76
    .line 77
    iget-object v5, v5, LA0/a;->b:LA0/h;

    .line 78
    .line 79
    invoke-virtual {v5}, LA0/h;->j1()Z

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    if-nez v6, :cond_4

    .line 84
    .line 85
    const-string v6, "Expected applyChanges() to have been called"

    .line 86
    .line 87
    invoke-static {v6}, Lz0/v;->a(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_4
    iget v6, v1, LF/V;->e:I

    .line 91
    .line 92
    if-gtz v6, :cond_5

    .line 93
    .line 94
    iget-object v6, v3, Lz0/q;->s:Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    if-eqz v6, :cond_5

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_5
    iput-object v4, v3, Lz0/q;->P:Lz0/i1;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 104
    .line 105
    const/4 v2, 0x0

    .line 106
    :try_start_4
    invoke-virtual {v3, v1, v2}, Lz0/q;->W(LF/K;Loi/p;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 107
    .line 108
    .line 109
    :try_start_5
    iput-object v2, v3, Lz0/q;->P:Lz0/i1;

    .line 110
    .line 111
    invoke-virtual {v5}, LA0/h;->k1()Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    :goto_2
    if-nez v2, :cond_6

    .line 116
    .line 117
    invoke-virtual {p0}, Lz0/A;->H()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 118
    .line 119
    .line 120
    goto :goto_3

    .line 121
    :catchall_0
    move-exception v2

    .line 122
    goto :goto_4

    .line 123
    :cond_6
    :goto_3
    monitor-exit v0

    .line 124
    return v2

    .line 125
    :catchall_1
    move-exception v4

    .line 126
    :try_start_6
    iput-object v2, v3, Lz0/q;->P:Lz0/i1;

    .line 127
    .line 128
    throw v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 129
    :goto_4
    :try_start_7
    iput-object v1, p0, Lz0/A;->H:LF/K;

    .line 130
    .line 131
    throw v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 132
    :catchall_2
    move-exception v1

    .line 133
    :try_start_8
    iget-object v2, p0, Lz0/A;->e:LF/M;

    .line 134
    .line 135
    iget-object v2, v2, LF/Z;->a:LF/L;

    .line 136
    .line 137
    invoke-virtual {v2}, LF/X;->b()Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-nez v2, :cond_7

    .line 142
    .line 143
    iget-object v2, p0, Lz0/A;->W:LH0/o;

    .line 144
    .line 145
    iget-object v3, p0, Lz0/A;->e:LF/M;

    .line 146
    .line 147
    iget-object v4, p0, Lz0/A;->X:Lz0/q;

    .line 148
    .line 149
    invoke-virtual {v4}, Lz0/q;->h0()LN0/h;

    .line 150
    .line 151
    .line 152
    move-result-object v4
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 153
    :try_start_9
    invoke-virtual {v2, v3, v4}, LH0/o;->g(Ljava/util/Set;LN0/h;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2}, LH0/o;->b()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 157
    .line 158
    .line 159
    :try_start_a
    invoke-virtual {v2}, LH0/o;->a()V

    .line 160
    .line 161
    .line 162
    goto :goto_5

    .line 163
    :catchall_3
    move-exception v1

    .line 164
    goto :goto_6

    .line 165
    :catchall_4
    move-exception v1

    .line 166
    invoke-virtual {v2}, LH0/o;->a()V

    .line 167
    .line 168
    .line 169
    throw v1

    .line 170
    :cond_7
    :goto_5
    throw v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 171
    :goto_6
    :try_start_b
    invoke-virtual {p0}, Lz0/A;->y()V

    .line 172
    .line 173
    .line 174
    throw v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 175
    :catchall_5
    move-exception p0

    .line 176
    monitor-exit v0

    .line 177
    throw p0
.end method

.method public final m(Ljava/lang/Object;Z)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lz0/A;->g:LF/K;

    .line 6
    .line 7
    invoke-virtual {v2, v1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-eqz v2, :cond_6

    .line 12
    .line 13
    instance-of v3, v2, LF/L;

    .line 14
    .line 15
    iget-object v4, v0, Lz0/A;->h:LF/L;

    .line 16
    .line 17
    iget-object v5, v0, Lz0/A;->j:LF/L;

    .line 18
    .line 19
    iget-object v0, v0, Lz0/A;->y:LF/K;

    .line 20
    .line 21
    if-eqz v3, :cond_4

    .line 22
    .line 23
    check-cast v2, LF/L;

    .line 24
    .line 25
    iget-object v3, v2, LF/X;->b:[Ljava/lang/Object;

    .line 26
    .line 27
    iget-object v2, v2, LF/X;->a:[J

    .line 28
    .line 29
    array-length v6, v2

    .line 30
    add-int/lit8 v6, v6, -0x2

    .line 31
    .line 32
    if-ltz v6, :cond_6

    .line 33
    .line 34
    const/4 v8, 0x0

    .line 35
    :goto_0
    aget-wide v9, v2, v8

    .line 36
    .line 37
    not-long v11, v9

    .line 38
    const/4 v13, 0x7

    .line 39
    shl-long/2addr v11, v13

    .line 40
    and-long/2addr v11, v9

    .line 41
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    and-long/2addr v11, v13

    .line 47
    cmp-long v11, v11, v13

    .line 48
    .line 49
    if-eqz v11, :cond_3

    .line 50
    .line 51
    sub-int v11, v8, v6

    .line 52
    .line 53
    not-int v11, v11

    .line 54
    ushr-int/lit8 v11, v11, 0x1f

    .line 55
    .line 56
    const/16 v12, 0x8

    .line 57
    .line 58
    rsub-int/lit8 v11, v11, 0x8

    .line 59
    .line 60
    const/4 v13, 0x0

    .line 61
    :goto_1
    if-ge v13, v11, :cond_2

    .line 62
    .line 63
    const-wide/16 v14, 0xff

    .line 64
    .line 65
    and-long/2addr v14, v9

    .line 66
    const-wide/16 v16, 0x80

    .line 67
    .line 68
    cmp-long v14, v14, v16

    .line 69
    .line 70
    if-gez v14, :cond_1

    .line 71
    .line 72
    shl-int/lit8 v14, v8, 0x3

    .line 73
    .line 74
    add-int/2addr v14, v13

    .line 75
    aget-object v14, v3, v14

    .line 76
    .line 77
    check-cast v14, Lz0/S0;

    .line 78
    .line 79
    invoke-static {v0, v1, v14}, LB0/f;->b(LF/K;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v15

    .line 83
    if-nez v15, :cond_1

    .line 84
    .line 85
    invoke-virtual {v14, v1}, Lz0/S0;->c(Ljava/lang/Object;)Lz0/c0;

    .line 86
    .line 87
    .line 88
    move-result-object v15

    .line 89
    sget-object v7, Lz0/c0;->IGNORED:Lz0/c0;

    .line 90
    .line 91
    if-eq v15, v7, :cond_1

    .line 92
    .line 93
    iget-object v7, v14, Lz0/S0;->g:LF/K;

    .line 94
    .line 95
    if-eqz v7, :cond_0

    .line 96
    .line 97
    if-nez p2, :cond_0

    .line 98
    .line 99
    invoke-virtual {v5, v14}, LF/L;->d(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_0
    invoke-virtual {v4, v14}, LF/L;->d(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    :cond_1
    :goto_2
    shr-long/2addr v9, v12

    .line 107
    add-int/lit8 v13, v13, 0x1

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_2
    if-ne v11, v12, :cond_6

    .line 111
    .line 112
    :cond_3
    if-eq v8, v6, :cond_6

    .line 113
    .line 114
    add-int/lit8 v8, v8, 0x1

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_4
    check-cast v2, Lz0/S0;

    .line 118
    .line 119
    invoke-static {v0, v1, v2}, LB0/f;->b(LF/K;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-nez v0, :cond_6

    .line 124
    .line 125
    invoke-virtual {v2, v1}, Lz0/S0;->c(Ljava/lang/Object;)Lz0/c0;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    sget-object v1, Lz0/c0;->IGNORED:Lz0/c0;

    .line 130
    .line 131
    if-eq v0, v1, :cond_6

    .line 132
    .line 133
    iget-object v0, v2, Lz0/S0;->g:LF/K;

    .line 134
    .line 135
    if-eqz v0, :cond_5

    .line 136
    .line 137
    if-nez p2, :cond_5

    .line 138
    .line 139
    invoke-virtual {v5, v2}, LF/L;->d(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :cond_5
    invoke-virtual {v4, v2}, LF/L;->d(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    :cond_6
    return-void
.end method

.method public final n(Ljava/util/Set;)Z
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "+",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, LB0/e;

    .line 6
    .line 7
    iget-object v3, v0, Lz0/A;->k:LF/K;

    .line 8
    .line 9
    iget-object v0, v0, Lz0/A;->g:LF/K;

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x1

    .line 13
    if-eqz v2, :cond_4

    .line 14
    .line 15
    check-cast v1, LB0/e;

    .line 16
    .line 17
    iget-object v1, v1, LB0/e;->a:LF/X;

    .line 18
    .line 19
    iget-object v2, v1, LF/X;->b:[Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v1, v1, LF/X;->a:[J

    .line 22
    .line 23
    array-length v6, v1

    .line 24
    add-int/lit8 v6, v6, -0x2

    .line 25
    .line 26
    if-ltz v6, :cond_7

    .line 27
    .line 28
    move v7, v4

    .line 29
    :goto_0
    aget-wide v8, v1, v7

    .line 30
    .line 31
    not-long v10, v8

    .line 32
    const/4 v12, 0x7

    .line 33
    shl-long/2addr v10, v12

    .line 34
    and-long/2addr v10, v8

    .line 35
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    and-long/2addr v10, v12

    .line 41
    cmp-long v10, v10, v12

    .line 42
    .line 43
    if-eqz v10, :cond_3

    .line 44
    .line 45
    sub-int v10, v7, v6

    .line 46
    .line 47
    not-int v10, v10

    .line 48
    ushr-int/lit8 v10, v10, 0x1f

    .line 49
    .line 50
    const/16 v11, 0x8

    .line 51
    .line 52
    rsub-int/lit8 v10, v10, 0x8

    .line 53
    .line 54
    move v12, v4

    .line 55
    :goto_1
    if-ge v12, v10, :cond_2

    .line 56
    .line 57
    const-wide/16 v13, 0xff

    .line 58
    .line 59
    and-long/2addr v13, v8

    .line 60
    const-wide/16 v15, 0x80

    .line 61
    .line 62
    cmp-long v13, v13, v15

    .line 63
    .line 64
    if-gez v13, :cond_1

    .line 65
    .line 66
    shl-int/lit8 v13, v7, 0x3

    .line 67
    .line 68
    add-int/2addr v13, v12

    .line 69
    aget-object v13, v2, v13

    .line 70
    .line 71
    invoke-virtual {v0, v13}, LF/V;->b(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v14

    .line 75
    if-nez v14, :cond_0

    .line 76
    .line 77
    invoke-virtual {v3, v13}, LF/V;->b(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v13

    .line 81
    if-eqz v13, :cond_1

    .line 82
    .line 83
    :cond_0
    return v5

    .line 84
    :cond_1
    shr-long/2addr v8, v11

    .line 85
    add-int/lit8 v12, v12, 0x1

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    if-ne v10, v11, :cond_7

    .line 89
    .line 90
    :cond_3
    if-eq v7, v6, :cond_7

    .line 91
    .line 92
    add-int/lit8 v7, v7, 0x1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_4
    check-cast v1, Ljava/lang/Iterable;

    .line 96
    .line 97
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    :cond_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_7

    .line 106
    .line 107
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v0, v2}, LF/V;->b(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    if-nez v6, :cond_6

    .line 116
    .line 117
    invoke-virtual {v3, v2}, LF/V;->b(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_5

    .line 122
    .line 123
    :cond_6
    return v5

    .line 124
    :cond_7
    return v4
.end method

.method public final o(Ljava/util/ArrayList;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lz0/A;->X:Lz0/q;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_1

    .line 9
    .line 10
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    check-cast v3, Lkotlin/Pair;

    .line 15
    .line 16
    invoke-virtual {v3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Lz0/p0;

    .line 21
    .line 22
    iget-object v3, v3, Lz0/p0;->c:Lz0/L;

    .line 23
    .line 24
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    const-string v1, "Check failed"

    .line 31
    .line 32
    invoke-static {v1}, Lz0/v;->a(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    :goto_1
    :try_start_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    :try_start_1
    invoke-virtual {v0, p1}, Lz0/q;->i0(Ljava/util/ArrayList;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 43
    .line 44
    .line 45
    :try_start_2
    invoke-virtual {v0}, Lz0/q;->S()V

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-void

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto :goto_2

    .line 53
    :catchall_1
    move-exception p1

    .line 54
    invoke-virtual {v0}, Lz0/q;->Q()V

    .line 55
    .line 56
    .line 57
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 58
    :goto_2
    iget-object v1, p0, Lz0/A;->e:LF/M;

    .line 59
    .line 60
    :try_start_3
    iget-object v2, v1, LF/Z;->a:LF/L;

    .line 61
    .line 62
    invoke-virtual {v2}, LF/X;->b()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-nez v2, :cond_2

    .line 67
    .line 68
    iget-object v2, p0, Lz0/A;->W:LH0/o;

    .line 69
    .line 70
    invoke-virtual {v0}, Lz0/q;->h0()LN0/h;

    .line 71
    .line 72
    .line 73
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 74
    :try_start_4
    invoke-virtual {v2, v1, v0}, LH0/o;->g(Ljava/util/Set;LN0/h;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2}, LH0/o;->b()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 78
    .line 79
    .line 80
    :try_start_5
    invoke-virtual {v2}, LH0/o;->a()V

    .line 81
    .line 82
    .line 83
    goto :goto_3

    .line 84
    :catchall_2
    move-exception p1

    .line 85
    goto :goto_4

    .line 86
    :catchall_3
    move-exception p1

    .line 87
    invoke-virtual {v2}, LH0/o;->a()V

    .line 88
    .line 89
    .line 90
    throw p1

    .line 91
    :cond_2
    :goto_3
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 92
    :goto_4
    invoke-virtual {p0}, Lz0/A;->y()V

    .line 93
    .line 94
    .line 95
    throw p1
.end method

.method public final p(Loi/p;)Lz0/G0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lz0/A;->E()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0, p1}, Lz0/A;->F(ZLoi/p;)Lz0/G0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final q(Lz0/i1;)Lz0/i1;
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/A;->M:Lz0/i1;

    .line 2
    .line 3
    iput-object p1, p0, Lz0/A;->M:Lz0/i1;

    .line 4
    .line 5
    return-object v0
.end method

.method public final r()V
    .locals 5

    .line 1
    iget-object v0, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/A;->l:LA0/a;

    .line 5
    .line 6
    invoke-virtual {p0, v1}, Lz0/A;->C(LA0/a;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lz0/A;->H()V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    :try_start_1
    iget-object v2, p0, Lz0/A;->e:LF/M;

    .line 18
    .line 19
    iget-object v2, v2, LF/Z;->a:LF/L;

    .line 20
    .line 21
    invoke-virtual {v2}, LF/X;->b()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    iget-object v2, p0, Lz0/A;->W:LH0/o;

    .line 28
    .line 29
    iget-object v3, p0, Lz0/A;->e:LF/M;

    .line 30
    .line 31
    iget-object v4, p0, Lz0/A;->X:Lz0/q;

    .line 32
    .line 33
    invoke-virtual {v4}, Lz0/q;->h0()LN0/h;

    .line 34
    .line 35
    .line 36
    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 37
    :try_start_2
    invoke-virtual {v2, v3, v4}, LH0/o;->g(Ljava/util/Set;LN0/h;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, LH0/o;->b()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 41
    .line 42
    .line 43
    :try_start_3
    invoke-virtual {v2}, LH0/o;->a()V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_1
    move-exception v1

    .line 48
    goto :goto_1

    .line 49
    :catchall_2
    move-exception v1

    .line 50
    invoke-virtual {v2}, LH0/o;->a()V

    .line 51
    .line 52
    .line 53
    throw v1

    .line 54
    :cond_0
    :goto_0
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 55
    :goto_1
    :try_start_4
    invoke-virtual {p0}, Lz0/A;->y()V

    .line 56
    .line 57
    .line 58
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 59
    :catchall_3
    move-exception p0

    .line 60
    monitor-exit v0

    .line 61
    throw p0
.end method

.method public final s(Loi/p;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    :try_start_1
    invoke-virtual {p0}, Lz0/A;->G()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lz0/A;->H:LF/K;

    .line 8
    .line 9
    invoke-static {}, LF/W;->b()LF/K;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iput-object v2, p0, Lz0/A;->H:LF/K;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 14
    .line 15
    :try_start_2
    iget-object v2, p0, Lz0/A;->X:Lz0/q;

    .line 16
    .line 17
    iget-object v3, p0, Lz0/A;->M:Lz0/i1;

    .line 18
    .line 19
    iget-object v4, v2, Lz0/q;->e:LA0/a;

    .line 20
    .line 21
    iget-object v4, v4, LA0/a;->b:LA0/h;

    .line 22
    .line 23
    invoke-virtual {v4}, LA0/h;->j1()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-nez v4, :cond_0

    .line 28
    .line 29
    const-string v4, "Expected applyChanges() to have been called"

    .line 30
    .line 31
    invoke-static {v4}, Lz0/v;->a(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iput-object v3, v2, Lz0/q;->P:Lz0/i1;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    :try_start_3
    invoke-virtual {v2, v1, p1}, Lz0/q;->W(LF/K;Loi/p;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 38
    .line 39
    .line 40
    :try_start_4
    iput-object v3, v2, Lz0/q;->P:Lz0/i1;

    .line 41
    .line 42
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 43
    .line 44
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto :goto_1

    .line 48
    :catchall_1
    move-exception p1

    .line 49
    goto :goto_0

    .line 50
    :catchall_2
    move-exception p1

    .line 51
    :try_start_6
    iput-object v3, v2, Lz0/q;->P:Lz0/i1;

    .line 52
    .line 53
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 54
    :goto_0
    :try_start_7
    iput-object v1, p0, Lz0/A;->H:LF/K;

    .line 55
    .line 56
    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 57
    :catchall_3
    move-exception p1

    .line 58
    :try_start_8
    monitor-exit v0

    .line 59
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 60
    :goto_1
    :try_start_9
    iget-object v0, p0, Lz0/A;->e:LF/M;

    .line 61
    .line 62
    iget-object v0, v0, LF/Z;->a:LF/L;

    .line 63
    .line 64
    invoke-virtual {v0}, LF/X;->b()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_1

    .line 69
    .line 70
    iget-object v0, p0, Lz0/A;->W:LH0/o;

    .line 71
    .line 72
    iget-object v1, p0, Lz0/A;->e:LF/M;

    .line 73
    .line 74
    iget-object v2, p0, Lz0/A;->X:Lz0/q;

    .line 75
    .line 76
    invoke-virtual {v2}, Lz0/q;->h0()LN0/h;

    .line 77
    .line 78
    .line 79
    move-result-object v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 80
    :try_start_a
    invoke-virtual {v0, v1, v2}, LH0/o;->g(Ljava/util/Set;LN0/h;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, LH0/o;->b()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 84
    .line 85
    .line 86
    :try_start_b
    invoke-virtual {v0}, LH0/o;->a()V

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :catchall_4
    move-exception p1

    .line 91
    goto :goto_3

    .line 92
    :catchall_5
    move-exception p1

    .line 93
    invoke-virtual {v0}, LH0/o;->a()V

    .line 94
    .line 95
    .line 96
    throw p1

    .line 97
    :cond_1
    :goto_2
    throw p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 98
    :goto_3
    invoke-virtual {p0}, Lz0/A;->y()V

    .line 99
    .line 100
    .line 101
    throw p1
.end method

.method public final t()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/A;->X:Lz0/q;

    .line 2
    .line 3
    iget-boolean p0, p0, Lz0/q;->F:Z

    .line 4
    .line 5
    return p0
.end method

.method public final u(Ljava/util/Set;Z)V
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "+",
            "Ljava/lang/Object;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    instance-of v4, v1, LB0/e;

    .line 8
    .line 9
    iget-object v5, v0, Lz0/A;->k:LF/K;

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    const/16 v15, 0x8

    .line 13
    .line 14
    if-eqz v4, :cond_b

    .line 15
    .line 16
    check-cast v1, LB0/e;

    .line 17
    .line 18
    iget-object v1, v1, LB0/e;->a:LF/X;

    .line 19
    .line 20
    iget-object v4, v1, LF/X;->b:[Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v1, v1, LF/X;->a:[J

    .line 23
    .line 24
    const/16 v16, 0x1

    .line 25
    .line 26
    array-length v3, v1

    .line 27
    add-int/lit8 v3, v3, -0x2

    .line 28
    .line 29
    if-ltz v3, :cond_a

    .line 30
    .line 31
    const/4 v7, 0x0

    .line 32
    const-wide/16 v17, 0x80

    .line 33
    .line 34
    const-wide/16 v19, 0xff

    .line 35
    .line 36
    :goto_0
    aget-wide v9, v1, v7

    .line 37
    .line 38
    const/4 v8, 0x7

    .line 39
    const-wide v21, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    not-long v11, v9

    .line 45
    shl-long/2addr v11, v8

    .line 46
    and-long/2addr v11, v9

    .line 47
    and-long v11, v11, v21

    .line 48
    .line 49
    cmp-long v11, v11, v21

    .line 50
    .line 51
    if-eqz v11, :cond_9

    .line 52
    .line 53
    sub-int v11, v7, v3

    .line 54
    .line 55
    not-int v11, v11

    .line 56
    ushr-int/lit8 v11, v11, 0x1f

    .line 57
    .line 58
    rsub-int/lit8 v11, v11, 0x8

    .line 59
    .line 60
    const/4 v12, 0x0

    .line 61
    :goto_1
    if-ge v12, v11, :cond_8

    .line 62
    .line 63
    and-long v23, v9, v19

    .line 64
    .line 65
    cmp-long v13, v23, v17

    .line 66
    .line 67
    if-gez v13, :cond_7

    .line 68
    .line 69
    shl-int/lit8 v13, v7, 0x3

    .line 70
    .line 71
    add-int/2addr v13, v12

    .line 72
    aget-object v13, v4, v13

    .line 73
    .line 74
    move/from16 v23, v8

    .line 75
    .line 76
    instance-of v8, v13, Lz0/S0;

    .line 77
    .line 78
    if-eqz v8, :cond_0

    .line 79
    .line 80
    check-cast v13, Lz0/S0;

    .line 81
    .line 82
    invoke-virtual {v13, v6}, Lz0/S0;->c(Ljava/lang/Object;)Lz0/c0;

    .line 83
    .line 84
    .line 85
    move-wide/from16 v26, v9

    .line 86
    .line 87
    move/from16 p1, v12

    .line 88
    .line 89
    goto/16 :goto_6

    .line 90
    .line 91
    :cond_0
    invoke-virtual {v0, v13, v2}, Lz0/A;->m(Ljava/lang/Object;Z)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v5, v13}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    if-eqz v8, :cond_5

    .line 99
    .line 100
    instance-of v13, v8, LF/L;

    .line 101
    .line 102
    if-eqz v13, :cond_4

    .line 103
    .line 104
    check-cast v8, LF/L;

    .line 105
    .line 106
    iget-object v13, v8, LF/X;->b:[Ljava/lang/Object;

    .line 107
    .line 108
    iget-object v8, v8, LF/X;->a:[J

    .line 109
    .line 110
    array-length v14, v8

    .line 111
    add-int/lit8 v14, v14, -0x2

    .line 112
    .line 113
    if-ltz v14, :cond_5

    .line 114
    .line 115
    move-wide/from16 v26, v9

    .line 116
    .line 117
    const/4 v6, 0x0

    .line 118
    move-object v10, v8

    .line 119
    :goto_2
    aget-wide v8, v10, v6

    .line 120
    .line 121
    move/from16 p1, v12

    .line 122
    .line 123
    move-object/from16 v28, v13

    .line 124
    .line 125
    not-long v12, v8

    .line 126
    shl-long v12, v12, v23

    .line 127
    .line 128
    and-long/2addr v12, v8

    .line 129
    and-long v12, v12, v21

    .line 130
    .line 131
    cmp-long v12, v12, v21

    .line 132
    .line 133
    if-eqz v12, :cond_3

    .line 134
    .line 135
    sub-int v12, v6, v14

    .line 136
    .line 137
    not-int v12, v12

    .line 138
    ushr-int/lit8 v12, v12, 0x1f

    .line 139
    .line 140
    rsub-int/lit8 v12, v12, 0x8

    .line 141
    .line 142
    const/4 v13, 0x0

    .line 143
    :goto_3
    if-ge v13, v12, :cond_2

    .line 144
    .line 145
    and-long v29, v8, v19

    .line 146
    .line 147
    cmp-long v29, v29, v17

    .line 148
    .line 149
    if-gez v29, :cond_1

    .line 150
    .line 151
    shl-int/lit8 v29, v6, 0x3

    .line 152
    .line 153
    add-int v29, v29, v13

    .line 154
    .line 155
    aget-object v29, v28, v29

    .line 156
    .line 157
    move/from16 v30, v15

    .line 158
    .line 159
    move-object/from16 v15, v29

    .line 160
    .line 161
    check-cast v15, Lz0/N;

    .line 162
    .line 163
    invoke-virtual {v0, v15, v2}, Lz0/A;->m(Ljava/lang/Object;Z)V

    .line 164
    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_1
    move/from16 v30, v15

    .line 168
    .line 169
    :goto_4
    shr-long v8, v8, v30

    .line 170
    .line 171
    add-int/lit8 v13, v13, 0x1

    .line 172
    .line 173
    move/from16 v15, v30

    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_2
    move v8, v15

    .line 177
    if-ne v12, v8, :cond_6

    .line 178
    .line 179
    :cond_3
    if-eq v6, v14, :cond_6

    .line 180
    .line 181
    add-int/lit8 v6, v6, 0x1

    .line 182
    .line 183
    move/from16 v12, p1

    .line 184
    .line 185
    move-object/from16 v13, v28

    .line 186
    .line 187
    const/16 v15, 0x8

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_4
    move-wide/from16 v26, v9

    .line 191
    .line 192
    move/from16 p1, v12

    .line 193
    .line 194
    check-cast v8, Lz0/N;

    .line 195
    .line 196
    invoke-virtual {v0, v8, v2}, Lz0/A;->m(Ljava/lang/Object;Z)V

    .line 197
    .line 198
    .line 199
    goto :goto_5

    .line 200
    :cond_5
    move-wide/from16 v26, v9

    .line 201
    .line 202
    move/from16 p1, v12

    .line 203
    .line 204
    :cond_6
    :goto_5
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 205
    .line 206
    :goto_6
    const/16 v8, 0x8

    .line 207
    .line 208
    goto :goto_7

    .line 209
    :cond_7
    move/from16 v23, v8

    .line 210
    .line 211
    move-wide/from16 v26, v9

    .line 212
    .line 213
    move/from16 p1, v12

    .line 214
    .line 215
    move v8, v15

    .line 216
    :goto_7
    shr-long v9, v26, v8

    .line 217
    .line 218
    add-int/lit8 v12, p1, 0x1

    .line 219
    .line 220
    move v15, v8

    .line 221
    move/from16 v8, v23

    .line 222
    .line 223
    const/4 v6, 0x0

    .line 224
    goto/16 :goto_1

    .line 225
    .line 226
    :cond_8
    move/from16 v23, v8

    .line 227
    .line 228
    move v8, v15

    .line 229
    if-ne v11, v8, :cond_12

    .line 230
    .line 231
    goto :goto_8

    .line 232
    :cond_9
    move/from16 v23, v8

    .line 233
    .line 234
    :goto_8
    if-eq v7, v3, :cond_12

    .line 235
    .line 236
    add-int/lit8 v7, v7, 0x1

    .line 237
    .line 238
    const/4 v6, 0x0

    .line 239
    const/16 v15, 0x8

    .line 240
    .line 241
    goto/16 :goto_0

    .line 242
    .line 243
    :cond_a
    const-wide/16 v17, 0x80

    .line 244
    .line 245
    const-wide/16 v19, 0xff

    .line 246
    .line 247
    const-wide v21, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    const/16 v23, 0x7

    .line 253
    .line 254
    goto/16 :goto_c

    .line 255
    .line 256
    :cond_b
    const/16 v16, 0x1

    .line 257
    .line 258
    const-wide/16 v17, 0x80

    .line 259
    .line 260
    const-wide/16 v19, 0xff

    .line 261
    .line 262
    const-wide v21, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    const/16 v23, 0x7

    .line 268
    .line 269
    check-cast v1, Ljava/lang/Iterable;

    .line 270
    .line 271
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 276
    .line 277
    .line 278
    move-result v3

    .line 279
    if-eqz v3, :cond_12

    .line 280
    .line 281
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    instance-of v4, v3, Lz0/S0;

    .line 286
    .line 287
    if-eqz v4, :cond_c

    .line 288
    .line 289
    check-cast v3, Lz0/S0;

    .line 290
    .line 291
    const/4 v4, 0x0

    .line 292
    invoke-virtual {v3, v4}, Lz0/S0;->c(Ljava/lang/Object;)Lz0/c0;

    .line 293
    .line 294
    .line 295
    goto :goto_9

    .line 296
    :cond_c
    const/4 v4, 0x0

    .line 297
    invoke-virtual {v0, v3, v2}, Lz0/A;->m(Ljava/lang/Object;Z)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v5, v3}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    if-eqz v3, :cond_11

    .line 305
    .line 306
    instance-of v6, v3, LF/L;

    .line 307
    .line 308
    if-eqz v6, :cond_10

    .line 309
    .line 310
    check-cast v3, LF/L;

    .line 311
    .line 312
    iget-object v6, v3, LF/X;->b:[Ljava/lang/Object;

    .line 313
    .line 314
    iget-object v3, v3, LF/X;->a:[J

    .line 315
    .line 316
    array-length v7, v3

    .line 317
    add-int/lit8 v7, v7, -0x2

    .line 318
    .line 319
    if-ltz v7, :cond_11

    .line 320
    .line 321
    const/4 v8, 0x0

    .line 322
    :goto_a
    aget-wide v9, v3, v8

    .line 323
    .line 324
    not-long v11, v9

    .line 325
    shl-long v11, v11, v23

    .line 326
    .line 327
    and-long/2addr v11, v9

    .line 328
    and-long v11, v11, v21

    .line 329
    .line 330
    cmp-long v11, v11, v21

    .line 331
    .line 332
    if-eqz v11, :cond_f

    .line 333
    .line 334
    sub-int v11, v8, v7

    .line 335
    .line 336
    not-int v11, v11

    .line 337
    ushr-int/lit8 v11, v11, 0x1f

    .line 338
    .line 339
    const/16 v30, 0x8

    .line 340
    .line 341
    rsub-int/lit8 v15, v11, 0x8

    .line 342
    .line 343
    const/4 v11, 0x0

    .line 344
    :goto_b
    if-ge v11, v15, :cond_e

    .line 345
    .line 346
    and-long v12, v9, v19

    .line 347
    .line 348
    cmp-long v12, v12, v17

    .line 349
    .line 350
    if-gez v12, :cond_d

    .line 351
    .line 352
    shl-int/lit8 v12, v8, 0x3

    .line 353
    .line 354
    add-int/2addr v12, v11

    .line 355
    aget-object v12, v6, v12

    .line 356
    .line 357
    check-cast v12, Lz0/N;

    .line 358
    .line 359
    invoke-virtual {v0, v12, v2}, Lz0/A;->m(Ljava/lang/Object;Z)V

    .line 360
    .line 361
    .line 362
    :cond_d
    const/16 v12, 0x8

    .line 363
    .line 364
    shr-long/2addr v9, v12

    .line 365
    add-int/lit8 v11, v11, 0x1

    .line 366
    .line 367
    goto :goto_b

    .line 368
    :cond_e
    const/16 v12, 0x8

    .line 369
    .line 370
    if-ne v15, v12, :cond_11

    .line 371
    .line 372
    :cond_f
    if-eq v8, v7, :cond_11

    .line 373
    .line 374
    add-int/lit8 v8, v8, 0x1

    .line 375
    .line 376
    goto :goto_a

    .line 377
    :cond_10
    check-cast v3, Lz0/N;

    .line 378
    .line 379
    invoke-virtual {v0, v3, v2}, Lz0/A;->m(Ljava/lang/Object;Z)V

    .line 380
    .line 381
    .line 382
    :cond_11
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 383
    .line 384
    goto :goto_9

    .line 385
    :cond_12
    :goto_c
    const-string v1, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap"

    .line 386
    .line 387
    const-string v3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>"

    .line 388
    .line 389
    iget-object v4, v0, Lz0/A;->g:LF/K;

    .line 390
    .line 391
    iget-object v5, v0, Lz0/A;->h:LF/L;

    .line 392
    .line 393
    if-eqz v2, :cond_22

    .line 394
    .line 395
    iget-object v2, v0, Lz0/A;->j:LF/L;

    .line 396
    .line 397
    invoke-virtual {v2}, LF/X;->c()Z

    .line 398
    .line 399
    .line 400
    move-result v6

    .line 401
    if-eqz v6, :cond_22

    .line 402
    .line 403
    iget-object v6, v4, LF/V;->a:[J

    .line 404
    .line 405
    array-length v7, v6

    .line 406
    add-int/lit8 v7, v7, -0x2

    .line 407
    .line 408
    if-ltz v7, :cond_21

    .line 409
    .line 410
    const/4 v8, 0x0

    .line 411
    :goto_d
    aget-wide v9, v6, v8

    .line 412
    .line 413
    not-long v11, v9

    .line 414
    shl-long v11, v11, v23

    .line 415
    .line 416
    and-long/2addr v11, v9

    .line 417
    and-long v11, v11, v21

    .line 418
    .line 419
    cmp-long v11, v11, v21

    .line 420
    .line 421
    if-eqz v11, :cond_20

    .line 422
    .line 423
    sub-int v11, v8, v7

    .line 424
    .line 425
    not-int v11, v11

    .line 426
    ushr-int/lit8 v11, v11, 0x1f

    .line 427
    .line 428
    const/16 v30, 0x8

    .line 429
    .line 430
    rsub-int/lit8 v15, v11, 0x8

    .line 431
    .line 432
    const/4 v11, 0x0

    .line 433
    :goto_e
    if-ge v11, v15, :cond_1f

    .line 434
    .line 435
    and-long v12, v9, v19

    .line 436
    .line 437
    cmp-long v12, v12, v17

    .line 438
    .line 439
    if-gez v12, :cond_1e

    .line 440
    .line 441
    shl-int/lit8 v12, v8, 0x3

    .line 442
    .line 443
    add-int/2addr v12, v11

    .line 444
    iget-object v13, v4, LF/V;->b:[Ljava/lang/Object;

    .line 445
    .line 446
    aget-object v13, v13, v12

    .line 447
    .line 448
    iget-object v13, v4, LF/V;->c:[Ljava/lang/Object;

    .line 449
    .line 450
    aget-object v13, v13, v12

    .line 451
    .line 452
    instance-of v14, v13, LF/L;

    .line 453
    .line 454
    if-eqz v14, :cond_1a

    .line 455
    .line 456
    invoke-static {v13, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    check-cast v13, LF/L;

    .line 460
    .line 461
    iget-object v14, v13, LF/X;->b:[Ljava/lang/Object;

    .line 462
    .line 463
    iget-object v0, v13, LF/X;->a:[J

    .line 464
    .line 465
    move-object/from16 v25, v6

    .line 466
    .line 467
    array-length v6, v0

    .line 468
    add-int/lit8 v6, v6, -0x2

    .line 469
    .line 470
    if-ltz v6, :cond_18

    .line 471
    .line 472
    move-object/from16 v26, v0

    .line 473
    .line 474
    move-wide/from16 p1, v9

    .line 475
    .line 476
    const/4 v0, 0x0

    .line 477
    :goto_f
    aget-wide v9, v26, v0

    .line 478
    .line 479
    move/from16 v27, v7

    .line 480
    .line 481
    move/from16 v28, v8

    .line 482
    .line 483
    not-long v7, v9

    .line 484
    shl-long v7, v7, v23

    .line 485
    .line 486
    and-long/2addr v7, v9

    .line 487
    and-long v7, v7, v21

    .line 488
    .line 489
    cmp-long v7, v7, v21

    .line 490
    .line 491
    if-eqz v7, :cond_17

    .line 492
    .line 493
    sub-int v7, v0, v6

    .line 494
    .line 495
    not-int v7, v7

    .line 496
    ushr-int/lit8 v7, v7, 0x1f

    .line 497
    .line 498
    const/16 v30, 0x8

    .line 499
    .line 500
    rsub-int/lit8 v7, v7, 0x8

    .line 501
    .line 502
    const/4 v8, 0x0

    .line 503
    :goto_10
    if-ge v8, v7, :cond_16

    .line 504
    .line 505
    and-long v31, v9, v19

    .line 506
    .line 507
    cmp-long v29, v31, v17

    .line 508
    .line 509
    if-gez v29, :cond_15

    .line 510
    .line 511
    shl-int/lit8 v29, v0, 0x3

    .line 512
    .line 513
    move/from16 v31, v8

    .line 514
    .line 515
    add-int v8, v29, v31

    .line 516
    .line 517
    aget-object v29, v14, v8

    .line 518
    .line 519
    move-wide/from16 v32, v9

    .line 520
    .line 521
    move-object/from16 v9, v29

    .line 522
    .line 523
    check-cast v9, Lz0/S0;

    .line 524
    .line 525
    invoke-virtual {v2, v9}, LF/X;->a(Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    move-result v10

    .line 529
    if-nez v10, :cond_13

    .line 530
    .line 531
    invoke-virtual {v5, v9}, LF/X;->a(Ljava/lang/Object;)Z

    .line 532
    .line 533
    .line 534
    move-result v9

    .line 535
    if-eqz v9, :cond_14

    .line 536
    .line 537
    :cond_13
    invoke-virtual {v13, v8}, LF/L;->m(I)V

    .line 538
    .line 539
    .line 540
    :cond_14
    :goto_11
    const/16 v8, 0x8

    .line 541
    .line 542
    goto :goto_12

    .line 543
    :cond_15
    move/from16 v31, v8

    .line 544
    .line 545
    move-wide/from16 v32, v9

    .line 546
    .line 547
    goto :goto_11

    .line 548
    :goto_12
    shr-long v9, v32, v8

    .line 549
    .line 550
    add-int/lit8 v29, v31, 0x1

    .line 551
    .line 552
    move/from16 v8, v29

    .line 553
    .line 554
    goto :goto_10

    .line 555
    :cond_16
    const/16 v8, 0x8

    .line 556
    .line 557
    if-ne v7, v8, :cond_19

    .line 558
    .line 559
    :cond_17
    if-eq v0, v6, :cond_19

    .line 560
    .line 561
    add-int/lit8 v0, v0, 0x1

    .line 562
    .line 563
    move/from16 v7, v27

    .line 564
    .line 565
    move/from16 v8, v28

    .line 566
    .line 567
    goto :goto_f

    .line 568
    :cond_18
    move/from16 v27, v7

    .line 569
    .line 570
    move/from16 v28, v8

    .line 571
    .line 572
    move-wide/from16 p1, v9

    .line 573
    .line 574
    :cond_19
    invoke-virtual {v13}, LF/X;->b()Z

    .line 575
    .line 576
    .line 577
    move-result v0

    .line 578
    goto :goto_14

    .line 579
    :cond_1a
    move-object/from16 v25, v6

    .line 580
    .line 581
    move/from16 v27, v7

    .line 582
    .line 583
    move/from16 v28, v8

    .line 584
    .line 585
    move-wide/from16 p1, v9

    .line 586
    .line 587
    invoke-static {v13, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 588
    .line 589
    .line 590
    check-cast v13, Lz0/S0;

    .line 591
    .line 592
    invoke-virtual {v2, v13}, LF/X;->a(Ljava/lang/Object;)Z

    .line 593
    .line 594
    .line 595
    move-result v0

    .line 596
    if-nez v0, :cond_1c

    .line 597
    .line 598
    invoke-virtual {v5, v13}, LF/X;->a(Ljava/lang/Object;)Z

    .line 599
    .line 600
    .line 601
    move-result v0

    .line 602
    if-eqz v0, :cond_1b

    .line 603
    .line 604
    goto :goto_13

    .line 605
    :cond_1b
    const/4 v0, 0x0

    .line 606
    goto :goto_14

    .line 607
    :cond_1c
    :goto_13
    move/from16 v0, v16

    .line 608
    .line 609
    :goto_14
    if-eqz v0, :cond_1d

    .line 610
    .line 611
    invoke-virtual {v4, v12}, LF/K;->l(I)Ljava/lang/Object;

    .line 612
    .line 613
    .line 614
    :cond_1d
    :goto_15
    const/16 v8, 0x8

    .line 615
    .line 616
    goto :goto_16

    .line 617
    :cond_1e
    move-object/from16 v25, v6

    .line 618
    .line 619
    move/from16 v27, v7

    .line 620
    .line 621
    move/from16 v28, v8

    .line 622
    .line 623
    move-wide/from16 p1, v9

    .line 624
    .line 625
    goto :goto_15

    .line 626
    :goto_16
    shr-long v9, p1, v8

    .line 627
    .line 628
    add-int/lit8 v11, v11, 0x1

    .line 629
    .line 630
    move-object/from16 v0, p0

    .line 631
    .line 632
    move-object/from16 v6, v25

    .line 633
    .line 634
    move/from16 v7, v27

    .line 635
    .line 636
    move/from16 v8, v28

    .line 637
    .line 638
    goto/16 :goto_e

    .line 639
    .line 640
    :cond_1f
    move-object/from16 v25, v6

    .line 641
    .line 642
    move/from16 v27, v7

    .line 643
    .line 644
    move/from16 v28, v8

    .line 645
    .line 646
    const/16 v8, 0x8

    .line 647
    .line 648
    if-ne v15, v8, :cond_21

    .line 649
    .line 650
    move/from16 v7, v27

    .line 651
    .line 652
    move/from16 v0, v28

    .line 653
    .line 654
    goto :goto_17

    .line 655
    :cond_20
    move-object/from16 v25, v6

    .line 656
    .line 657
    move v0, v8

    .line 658
    :goto_17
    if-eq v0, v7, :cond_21

    .line 659
    .line 660
    add-int/lit8 v8, v0, 0x1

    .line 661
    .line 662
    move-object/from16 v0, p0

    .line 663
    .line 664
    move-object/from16 v6, v25

    .line 665
    .line 666
    goto/16 :goto_d

    .line 667
    .line 668
    :cond_21
    invoke-virtual {v2}, LF/L;->e()V

    .line 669
    .line 670
    .line 671
    invoke-virtual/range {p0 .. p0}, Lz0/A;->D()V

    .line 672
    .line 673
    .line 674
    return-void

    .line 675
    :cond_22
    invoke-virtual {v5}, LF/X;->c()Z

    .line 676
    .line 677
    .line 678
    move-result v0

    .line 679
    if-eqz v0, :cond_31

    .line 680
    .line 681
    iget-object v0, v4, LF/V;->a:[J

    .line 682
    .line 683
    array-length v2, v0

    .line 684
    add-int/lit8 v2, v2, -0x2

    .line 685
    .line 686
    if-ltz v2, :cond_30

    .line 687
    .line 688
    const/4 v6, 0x0

    .line 689
    :goto_18
    aget-wide v7, v0, v6

    .line 690
    .line 691
    not-long v9, v7

    .line 692
    shl-long v9, v9, v23

    .line 693
    .line 694
    and-long/2addr v9, v7

    .line 695
    and-long v9, v9, v21

    .line 696
    .line 697
    cmp-long v9, v9, v21

    .line 698
    .line 699
    if-eqz v9, :cond_2f

    .line 700
    .line 701
    sub-int v9, v6, v2

    .line 702
    .line 703
    not-int v9, v9

    .line 704
    ushr-int/lit8 v9, v9, 0x1f

    .line 705
    .line 706
    const/16 v30, 0x8

    .line 707
    .line 708
    rsub-int/lit8 v15, v9, 0x8

    .line 709
    .line 710
    const/4 v9, 0x0

    .line 711
    :goto_19
    if-ge v9, v15, :cond_2e

    .line 712
    .line 713
    and-long v10, v7, v19

    .line 714
    .line 715
    cmp-long v10, v10, v17

    .line 716
    .line 717
    if-gez v10, :cond_23

    .line 718
    .line 719
    move/from16 v10, v16

    .line 720
    .line 721
    goto :goto_1a

    .line 722
    :cond_23
    const/4 v10, 0x0

    .line 723
    :goto_1a
    if-eqz v10, :cond_2d

    .line 724
    .line 725
    shl-int/lit8 v10, v6, 0x3

    .line 726
    .line 727
    add-int/2addr v10, v9

    .line 728
    iget-object v11, v4, LF/V;->b:[Ljava/lang/Object;

    .line 729
    .line 730
    aget-object v11, v11, v10

    .line 731
    .line 732
    iget-object v11, v4, LF/V;->c:[Ljava/lang/Object;

    .line 733
    .line 734
    aget-object v11, v11, v10

    .line 735
    .line 736
    instance-of v12, v11, LF/L;

    .line 737
    .line 738
    if-eqz v12, :cond_2b

    .line 739
    .line 740
    invoke-static {v11, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 741
    .line 742
    .line 743
    check-cast v11, LF/L;

    .line 744
    .line 745
    iget-object v12, v11, LF/X;->b:[Ljava/lang/Object;

    .line 746
    .line 747
    iget-object v13, v11, LF/X;->a:[J

    .line 748
    .line 749
    array-length v14, v13

    .line 750
    add-int/lit8 v14, v14, -0x2

    .line 751
    .line 752
    move-object/from16 v25, v0

    .line 753
    .line 754
    if-ltz v14, :cond_29

    .line 755
    .line 756
    move-wide/from16 p1, v7

    .line 757
    .line 758
    const/4 v0, 0x0

    .line 759
    :goto_1b
    aget-wide v7, v13, v0

    .line 760
    .line 761
    move-object/from16 v26, v12

    .line 762
    .line 763
    move-object/from16 v27, v13

    .line 764
    .line 765
    not-long v12, v7

    .line 766
    shl-long v12, v12, v23

    .line 767
    .line 768
    and-long/2addr v12, v7

    .line 769
    and-long v12, v12, v21

    .line 770
    .line 771
    cmp-long v12, v12, v21

    .line 772
    .line 773
    if-eqz v12, :cond_28

    .line 774
    .line 775
    sub-int v12, v0, v14

    .line 776
    .line 777
    not-int v12, v12

    .line 778
    ushr-int/lit8 v12, v12, 0x1f

    .line 779
    .line 780
    const/16 v30, 0x8

    .line 781
    .line 782
    rsub-int/lit8 v12, v12, 0x8

    .line 783
    .line 784
    const/4 v13, 0x0

    .line 785
    :goto_1c
    if-ge v13, v12, :cond_27

    .line 786
    .line 787
    and-long v28, v7, v19

    .line 788
    .line 789
    cmp-long v28, v28, v17

    .line 790
    .line 791
    if-gez v28, :cond_24

    .line 792
    .line 793
    move/from16 v28, v16

    .line 794
    .line 795
    goto :goto_1d

    .line 796
    :cond_24
    const/16 v28, 0x0

    .line 797
    .line 798
    :goto_1d
    if-eqz v28, :cond_26

    .line 799
    .line 800
    shl-int/lit8 v28, v0, 0x3

    .line 801
    .line 802
    move-object/from16 v29, v3

    .line 803
    .line 804
    add-int v3, v28, v13

    .line 805
    .line 806
    aget-object v28, v26, v3

    .line 807
    .line 808
    move-wide/from16 v31, v7

    .line 809
    .line 810
    move-object/from16 v7, v28

    .line 811
    .line 812
    check-cast v7, Lz0/S0;

    .line 813
    .line 814
    invoke-virtual {v5, v7}, LF/X;->a(Ljava/lang/Object;)Z

    .line 815
    .line 816
    .line 817
    move-result v7

    .line 818
    if-eqz v7, :cond_25

    .line 819
    .line 820
    invoke-virtual {v11, v3}, LF/L;->m(I)V

    .line 821
    .line 822
    .line 823
    :cond_25
    :goto_1e
    const/16 v8, 0x8

    .line 824
    .line 825
    goto :goto_1f

    .line 826
    :cond_26
    move-object/from16 v29, v3

    .line 827
    .line 828
    move-wide/from16 v31, v7

    .line 829
    .line 830
    goto :goto_1e

    .line 831
    :goto_1f
    shr-long v30, v31, v8

    .line 832
    .line 833
    add-int/lit8 v13, v13, 0x1

    .line 834
    .line 835
    move-object/from16 v3, v29

    .line 836
    .line 837
    move-wide/from16 v7, v30

    .line 838
    .line 839
    goto :goto_1c

    .line 840
    :cond_27
    move-object/from16 v29, v3

    .line 841
    .line 842
    const/16 v8, 0x8

    .line 843
    .line 844
    if-ne v12, v8, :cond_2a

    .line 845
    .line 846
    goto :goto_20

    .line 847
    :cond_28
    move-object/from16 v29, v3

    .line 848
    .line 849
    :goto_20
    if-eq v0, v14, :cond_2a

    .line 850
    .line 851
    add-int/lit8 v0, v0, 0x1

    .line 852
    .line 853
    move-object/from16 v12, v26

    .line 854
    .line 855
    move-object/from16 v13, v27

    .line 856
    .line 857
    move-object/from16 v3, v29

    .line 858
    .line 859
    goto :goto_1b

    .line 860
    :cond_29
    move-object/from16 v29, v3

    .line 861
    .line 862
    move-wide/from16 p1, v7

    .line 863
    .line 864
    :cond_2a
    invoke-virtual {v11}, LF/X;->b()Z

    .line 865
    .line 866
    .line 867
    move-result v0

    .line 868
    goto :goto_21

    .line 869
    :cond_2b
    move-object/from16 v25, v0

    .line 870
    .line 871
    move-object/from16 v29, v3

    .line 872
    .line 873
    move-wide/from16 p1, v7

    .line 874
    .line 875
    invoke-static {v11, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 876
    .line 877
    .line 878
    check-cast v11, Lz0/S0;

    .line 879
    .line 880
    invoke-virtual {v5, v11}, LF/X;->a(Ljava/lang/Object;)Z

    .line 881
    .line 882
    .line 883
    move-result v0

    .line 884
    :goto_21
    if-eqz v0, :cond_2c

    .line 885
    .line 886
    invoke-virtual {v4, v10}, LF/K;->l(I)Ljava/lang/Object;

    .line 887
    .line 888
    .line 889
    :cond_2c
    :goto_22
    const/16 v8, 0x8

    .line 890
    .line 891
    goto :goto_23

    .line 892
    :cond_2d
    move-object/from16 v25, v0

    .line 893
    .line 894
    move-object/from16 v29, v3

    .line 895
    .line 896
    move-wide/from16 p1, v7

    .line 897
    .line 898
    goto :goto_22

    .line 899
    :goto_23
    shr-long v10, p1, v8

    .line 900
    .line 901
    add-int/lit8 v9, v9, 0x1

    .line 902
    .line 903
    move-wide v7, v10

    .line 904
    move-object/from16 v0, v25

    .line 905
    .line 906
    move-object/from16 v3, v29

    .line 907
    .line 908
    goto/16 :goto_19

    .line 909
    .line 910
    :cond_2e
    move-object/from16 v25, v0

    .line 911
    .line 912
    move-object/from16 v29, v3

    .line 913
    .line 914
    const/16 v8, 0x8

    .line 915
    .line 916
    if-ne v15, v8, :cond_30

    .line 917
    .line 918
    goto :goto_24

    .line 919
    :cond_2f
    move-object/from16 v25, v0

    .line 920
    .line 921
    move-object/from16 v29, v3

    .line 922
    .line 923
    const/16 v8, 0x8

    .line 924
    .line 925
    :goto_24
    if-eq v6, v2, :cond_30

    .line 926
    .line 927
    add-int/lit8 v6, v6, 0x1

    .line 928
    .line 929
    move-object/from16 v0, v25

    .line 930
    .line 931
    move-object/from16 v3, v29

    .line 932
    .line 933
    goto/16 :goto_18

    .line 934
    .line 935
    :cond_30
    invoke-virtual/range {p0 .. p0}, Lz0/A;->D()V

    .line 936
    .line 937
    .line 938
    invoke-virtual {v5}, LF/L;->e()V

    .line 939
    .line 940
    .line 941
    :cond_31
    return-void
.end method

.method public final v(Ljava/lang/Object;)V
    .locals 14

    .line 1
    iget-object v0, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0, p1}, Lz0/A;->L(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lz0/A;->k:LF/K;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_4

    .line 14
    .line 15
    instance-of v1, p1, LF/L;

    .line 16
    .line 17
    if-eqz v1, :cond_3

    .line 18
    .line 19
    check-cast p1, LF/L;

    .line 20
    .line 21
    iget-object v1, p1, LF/X;->b:[Ljava/lang/Object;

    .line 22
    .line 23
    iget-object p1, p1, LF/X;->a:[J

    .line 24
    .line 25
    array-length v2, p1

    .line 26
    add-int/lit8 v2, v2, -0x2

    .line 27
    .line 28
    if-ltz v2, :cond_4

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    move v4, v3

    .line 32
    :goto_0
    aget-wide v5, p1, v4

    .line 33
    .line 34
    not-long v7, v5

    .line 35
    const/4 v9, 0x7

    .line 36
    shl-long/2addr v7, v9

    .line 37
    and-long/2addr v7, v5

    .line 38
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    and-long/2addr v7, v9

    .line 44
    cmp-long v7, v7, v9

    .line 45
    .line 46
    if-eqz v7, :cond_2

    .line 47
    .line 48
    sub-int v7, v4, v2

    .line 49
    .line 50
    not-int v7, v7

    .line 51
    ushr-int/lit8 v7, v7, 0x1f

    .line 52
    .line 53
    const/16 v8, 0x8

    .line 54
    .line 55
    rsub-int/lit8 v7, v7, 0x8

    .line 56
    .line 57
    move v9, v3

    .line 58
    :goto_1
    if-ge v9, v7, :cond_1

    .line 59
    .line 60
    const-wide/16 v10, 0xff

    .line 61
    .line 62
    and-long/2addr v10, v5

    .line 63
    const-wide/16 v12, 0x80

    .line 64
    .line 65
    cmp-long v10, v10, v12

    .line 66
    .line 67
    if-gez v10, :cond_0

    .line 68
    .line 69
    shl-int/lit8 v10, v4, 0x3

    .line 70
    .line 71
    add-int/2addr v10, v9

    .line 72
    aget-object v10, v1, v10

    .line 73
    .line 74
    check-cast v10, Lz0/N;

    .line 75
    .line 76
    invoke-virtual {p0, v10}, Lz0/A;->L(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :catchall_0
    move-exception p0

    .line 81
    goto :goto_3

    .line 82
    :cond_0
    :goto_2
    shr-long/2addr v5, v8

    .line 83
    add-int/lit8 v9, v9, 0x1

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_1
    if-ne v7, v8, :cond_4

    .line 87
    .line 88
    :cond_2
    if-eq v4, v2, :cond_4

    .line 89
    .line 90
    add-int/lit8 v4, v4, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    check-cast p1, Lz0/N;

    .line 94
    .line 95
    invoke-virtual {p0, p1}, Lz0/A;->L(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    .line 100
    monitor-exit v0

    .line 101
    return-void

    .line 102
    :goto_3
    monitor-exit v0

    .line 103
    throw p0
.end method

.method public final w()V
    .locals 8

    .line 1
    iget-object v0, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/A;->Q:Lz0/G0;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string v1, "Deactivate is not supported while pausable composition is in progress"

    .line 10
    .line 11
    invoke-static {v1}, Lz0/K0;->b(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    iget-object v1, p0, Lz0/A;->f:Lz0/l1;

    .line 15
    .line 16
    iget v1, v1, Lz0/l1;->b:I

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x1

    .line 20
    if-lez v1, :cond_1

    .line 21
    .line 22
    move v1, v3

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v1, v2

    .line 25
    :goto_1
    if-nez v1, :cond_2

    .line 26
    .line 27
    iget-object v4, p0, Lz0/A;->e:LF/M;

    .line 28
    .line 29
    iget-object v4, v4, LF/Z;->a:LF/L;

    .line 30
    .line 31
    invoke-virtual {v4}, LF/X;->b()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-nez v4, :cond_4

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :catchall_0
    move-exception p0

    .line 39
    goto/16 :goto_6

    .line 40
    .line 41
    :cond_2
    :goto_2
    const-string v4, "Compose:deactivate"

    .line 42
    .line 43
    invoke-static {v4}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    :try_start_1
    iget-object v4, p0, Lz0/A;->W:LH0/o;

    .line 47
    .line 48
    iget-object v5, p0, Lz0/A;->e:LF/M;

    .line 49
    .line 50
    iget-object v6, p0, Lz0/A;->X:Lz0/q;

    .line 51
    .line 52
    invoke-virtual {v6}, Lz0/q;->h0()LN0/h;

    .line 53
    .line 54
    .line 55
    move-result-object v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 56
    :try_start_2
    invoke-virtual {v4, v5, v6}, LH0/o;->g(Ljava/util/Set;LN0/h;)V

    .line 57
    .line 58
    .line 59
    if-eqz v1, :cond_3

    .line 60
    .line 61
    iget-object v1, p0, Lz0/A;->b:Lp/b;

    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, Lz0/A;->f:Lz0/l1;

    .line 67
    .line 68
    invoke-virtual {v1}, Lz0/l1;->g()Lz0/o1;

    .line 69
    .line 70
    .line 71
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 72
    :try_start_3
    iget-object v5, p0, Lz0/A;->W:LH0/o;

    .line 73
    .line 74
    iget v6, v1, Lz0/o1;->t:I

    .line 75
    .line 76
    new-instance v7, Lz0/t;

    .line 77
    .line 78
    invoke-direct {v7, v5, v1}, Lz0/t;-><init>(LH0/o;Lz0/o1;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v6, v7}, Lz0/o1;->n(ILoi/p;)V

    .line 82
    .line 83
    .line 84
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 85
    .line 86
    :try_start_4
    invoke-virtual {v1, v3}, Lz0/o1;->e(Z)V

    .line 87
    .line 88
    .line 89
    iget-object v1, p0, Lz0/A;->b:Lp/b;

    .line 90
    .line 91
    invoke-interface {v1}, Lz0/c;->g()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v4}, LH0/o;->c()V

    .line 95
    .line 96
    .line 97
    goto :goto_3

    .line 98
    :catchall_1
    move-exception p0

    .line 99
    goto :goto_4

    .line 100
    :catchall_2
    move-exception p0

    .line 101
    invoke-virtual {v1, v2}, Lz0/o1;->e(Z)V

    .line 102
    .line 103
    .line 104
    throw p0

    .line 105
    :cond_3
    :goto_3
    invoke-virtual {v4}, LH0/o;->b()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 106
    .line 107
    .line 108
    :try_start_5
    invoke-virtual {v4}, LH0/o;->a()V

    .line 109
    .line 110
    .line 111
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 112
    .line 113
    :try_start_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 114
    .line 115
    .line 116
    :cond_4
    iget-object v1, p0, Lz0/A;->g:LF/K;

    .line 117
    .line 118
    invoke-virtual {v1}, LF/K;->g()V

    .line 119
    .line 120
    .line 121
    iget-object v1, p0, Lz0/A;->k:LF/K;

    .line 122
    .line 123
    invoke-virtual {v1}, LF/K;->g()V

    .line 124
    .line 125
    .line 126
    iget-object v1, p0, Lz0/A;->H:LF/K;

    .line 127
    .line 128
    invoke-virtual {v1}, LF/K;->g()V

    .line 129
    .line 130
    .line 131
    iget-object v1, p0, Lz0/A;->l:LA0/a;

    .line 132
    .line 133
    iget-object v1, v1, LA0/a;->b:LA0/h;

    .line 134
    .line 135
    invoke-virtual {v1}, LA0/h;->h1()V

    .line 136
    .line 137
    .line 138
    iget-object v1, p0, Lz0/A;->x:LA0/a;

    .line 139
    .line 140
    iget-object v1, v1, LA0/a;->b:LA0/h;

    .line 141
    .line 142
    invoke-virtual {v1}, LA0/h;->h1()V

    .line 143
    .line 144
    .line 145
    iget-object v1, p0, Lz0/A;->X:Lz0/q;

    .line 146
    .line 147
    iget-object v2, v1, Lz0/q;->E:Ljava/util/ArrayList;

    .line 148
    .line 149
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 150
    .line 151
    .line 152
    iget-object v2, v1, Lz0/q;->s:Ljava/util/ArrayList;

    .line 153
    .line 154
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 155
    .line 156
    .line 157
    iget-object v2, v1, Lz0/q;->e:LA0/a;

    .line 158
    .line 159
    iget-object v2, v2, LA0/a;->b:LA0/h;

    .line 160
    .line 161
    invoke-virtual {v2}, LA0/h;->h1()V

    .line 162
    .line 163
    .line 164
    const/4 v2, 0x0

    .line 165
    iput-object v2, v1, Lz0/q;->v:LF/B;

    .line 166
    .line 167
    iput v3, p0, Lz0/A;->Y:I

    .line 168
    .line 169
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 170
    .line 171
    monitor-exit v0

    .line 172
    return-void

    .line 173
    :catchall_3
    move-exception p0

    .line 174
    goto :goto_5

    .line 175
    :goto_4
    :try_start_7
    invoke-virtual {v4}, LH0/o;->a()V

    .line 176
    .line 177
    .line 178
    throw p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 179
    :goto_5
    :try_start_8
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 180
    .line 181
    .line 182
    throw p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 183
    :goto_6
    monitor-exit v0

    .line 184
    throw p0
.end method

.method public final x()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lz0/A;->H:LF/K;

    .line 5
    .line 6
    iget p0, p0, LF/V;->e:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    if-lez p0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    monitor-exit v0

    .line 14
    return p0

    .line 15
    :catchall_0
    move-exception p0

    .line 16
    monitor-exit v0

    .line 17
    throw p0
.end method

.method public final y()V
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/A;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lz0/A;->l:LA0/a;

    .line 8
    .line 9
    iget-object v0, v0, LA0/a;->b:LA0/h;

    .line 10
    .line 11
    invoke-virtual {v0}, LA0/h;->h1()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lz0/A;->x:LA0/a;

    .line 15
    .line 16
    iget-object v0, v0, LA0/a;->b:LA0/h;

    .line 17
    .line 18
    invoke-virtual {v0}, LA0/h;->h1()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lz0/A;->e:LF/M;

    .line 22
    .line 23
    iget-object v1, v0, LF/Z;->a:LF/L;

    .line 24
    .line 25
    invoke-virtual {v1}, LF/X;->b()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    iget-object v1, p0, Lz0/A;->W:LH0/o;

    .line 32
    .line 33
    iget-object p0, p0, Lz0/A;->X:Lz0/q;

    .line 34
    .line 35
    invoke-virtual {p0}, Lz0/q;->h0()LN0/h;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    :try_start_0
    invoke-virtual {v1, v0, p0}, LH0/o;->g(Ljava/util/Set;LN0/h;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, LH0/o;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, LH0/o;->a()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    invoke-virtual {v1}, LH0/o;->a()V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_0
    return-void
.end method

.method public final z()V
    .locals 5

    .line 1
    iget-object v0, p0, Lz0/A;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lz0/A;->X:Lz0/q;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    iput-object v2, v1, Lz0/q;->v:LF/B;

    .line 8
    .line 9
    iget-object v1, p0, Lz0/A;->e:LF/M;

    .line 10
    .line 11
    iget-object v1, v1, LF/Z;->a:LF/L;

    .line 12
    .line 13
    invoke-virtual {v1}, LF/X;->b()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lz0/A;->W:LH0/o;

    .line 20
    .line 21
    iget-object v2, p0, Lz0/A;->e:LF/M;

    .line 22
    .line 23
    iget-object v3, p0, Lz0/A;->X:Lz0/q;

    .line 24
    .line 25
    invoke-virtual {v3}, Lz0/q;->h0()LN0/h;

    .line 26
    .line 27
    .line 28
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    :try_start_1
    invoke-virtual {v1, v2, v3}, LH0/o;->g(Ljava/util/Set;LN0/h;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, LH0/o;->b()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 33
    .line 34
    .line 35
    :try_start_2
    invoke-virtual {v1}, LH0/o;->a()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception v1

    .line 40
    goto :goto_1

    .line 41
    :catchall_1
    move-exception v2

    .line 42
    invoke-virtual {v1}, LH0/o;->a()V

    .line 43
    .line 44
    .line 45
    throw v2

    .line 46
    :cond_0
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 47
    .line 48
    monitor-exit v0

    .line 49
    return-void

    .line 50
    :goto_1
    :try_start_3
    iget-object v2, p0, Lz0/A;->e:LF/M;

    .line 51
    .line 52
    iget-object v2, v2, LF/Z;->a:LF/L;

    .line 53
    .line 54
    invoke-virtual {v2}, LF/X;->b()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-nez v2, :cond_1

    .line 59
    .line 60
    iget-object v2, p0, Lz0/A;->W:LH0/o;

    .line 61
    .line 62
    iget-object v3, p0, Lz0/A;->e:LF/M;

    .line 63
    .line 64
    iget-object v4, p0, Lz0/A;->X:Lz0/q;

    .line 65
    .line 66
    invoke-virtual {v4}, Lz0/q;->h0()LN0/h;

    .line 67
    .line 68
    .line 69
    move-result-object v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 70
    :try_start_4
    invoke-virtual {v2, v3, v4}, LH0/o;->g(Ljava/util/Set;LN0/h;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, LH0/o;->b()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 74
    .line 75
    .line 76
    :try_start_5
    invoke-virtual {v2}, LH0/o;->a()V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :catchall_2
    move-exception v1

    .line 81
    goto :goto_3

    .line 82
    :catchall_3
    move-exception v1

    .line 83
    invoke-virtual {v2}, LH0/o;->a()V

    .line 84
    .line 85
    .line 86
    throw v1

    .line 87
    :cond_1
    :goto_2
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 88
    :goto_3
    :try_start_6
    invoke-virtual {p0}, Lz0/A;->y()V

    .line 89
    .line 90
    .line 91
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 92
    :catchall_4
    move-exception p0

    .line 93
    monitor-exit v0

    .line 94
    throw p0
.end method
