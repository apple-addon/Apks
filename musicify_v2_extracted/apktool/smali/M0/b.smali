.class public LM0/b;
.super LM0/g;
.source "MusicApp"


# static fields
.field public static final n:[I


# instance fields
.field public final e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public g:I

.field public h:LF/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/L<",
            "LM0/w;",
            ">;"
        }
    .end annotation
.end field

.field public i:Ljava/util/ArrayList;

.field public j:LM0/l;

.field public k:[I

.field public l:I

.field public m:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, LM0/b;->n:[I

    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(JLM0/l;Loi/l;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LM0/l;",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, LM0/g;-><init>(JLM0/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, LM0/b;->e:Loi/l;

    .line 5
    .line 6
    iput-object p5, p0, LM0/b;->f:Loi/l;

    .line 7
    .line 8
    sget-object p1, LM0/l;->e:LM0/l;

    .line 9
    .line 10
    iput-object p1, p0, LM0/b;->j:LM0/l;

    .line 11
    .line 12
    sget-object p1, LM0/b;->n:[I

    .line 13
    .line 14
    iput-object p1, p0, LM0/b;->k:[I

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    iput p1, p0, LM0/b;->l:I

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final A(J)V
    .locals 2

    .line 1
    sget-object v0, LM0/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LM0/b;->j:LM0/l;

    .line 5
    .line 6
    invoke-virtual {v1, p1, p2}, LM0/l;->q(J)LM0/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LM0/b;->j:LM0/l;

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
    move-exception p0

    .line 17
    monitor-exit v0

    .line 18
    throw p0
.end method

.method public B(LF/L;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF/L<",
            "LM0/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM0/b;->h:LF/L;

    .line 2
    .line 3
    return-void
.end method

.method public C(Loi/l;Loi/l;)LM0/b;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)",
            "LM0/b;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LM0/g;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "Cannot use a disposed snapshot"

    .line 6
    .line 7
    invoke-static {v0}, Lz0/K0;->a(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-boolean v0, p0, LM0/b;->m:Z

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget v0, p0, LM0/g;->d:I

    .line 15
    .line 16
    if-ltz v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const-string v0, "Unsupported operation on a disposed or applied snapshot"

    .line 20
    .line 21
    invoke-static {v0}, Lz0/K0;->b(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_2
    :goto_0
    invoke-virtual {p0}, LM0/g;->g()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    invoke-virtual {p0, v0, v1}, LM0/b;->A(J)V

    .line 29
    .line 30
    .line 31
    sget-object v1, LM0/n;->c:Ljava/lang/Object;

    .line 32
    .line 33
    monitor-enter v1

    .line 34
    :try_start_0
    sget-wide v3, LM0/n;->e:J

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    int-to-long v9, v0

    .line 38
    add-long v5, v3, v9

    .line 39
    .line 40
    sput-wide v5, LM0/n;->e:J

    .line 41
    .line 42
    sget-object v2, LM0/n;->d:LM0/l;

    .line 43
    .line 44
    invoke-virtual {v2, v3, v4}, LM0/l;->q(J)LM0/l;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    sput-object v2, LM0/n;->d:LM0/l;

    .line 49
    .line 50
    invoke-virtual {p0}, LM0/g;->d()LM0/l;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v2, v3, v4}, LM0/l;->q(J)LM0/l;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-virtual {p0, v5}, LM0/g;->r(LM0/l;)V

    .line 59
    .line 60
    .line 61
    move-object v5, v2

    .line 62
    new-instance v2, LM0/c;

    .line 63
    .line 64
    invoke-virtual {p0}, LM0/g;->g()J

    .line 65
    .line 66
    .line 67
    move-result-wide v6

    .line 68
    add-long/2addr v6, v9

    .line 69
    invoke-static {v5, v6, v7, v3, v4}, LM0/n;->d(LM0/l;JJ)LM0/l;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {p0}, LM0/b;->y()Loi/l;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-static {p1, v6, v0}, LM0/n;->k(Loi/l;Loi/l;Z)Loi/l;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    invoke-virtual {p0}, LM0/b;->i()Loi/l;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-static {p2, p1}, LM0/n;->l(Loi/l;Loi/l;)Loi/l;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    move-object v8, p0

    .line 90
    invoke-direct/range {v2 .. v8}, LM0/c;-><init>(JLM0/l;Loi/l;Loi/l;LM0/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 91
    .line 92
    .line 93
    monitor-exit v1

    .line 94
    iget-boolean p0, v8, LM0/b;->m:Z

    .line 95
    .line 96
    if-nez p0, :cond_3

    .line 97
    .line 98
    iget-boolean p0, v8, LM0/g;->c:Z

    .line 99
    .line 100
    if-nez p0, :cond_3

    .line 101
    .line 102
    invoke-virtual {v8}, LM0/g;->g()J

    .line 103
    .line 104
    .line 105
    move-result-wide p0

    .line 106
    monitor-enter v1

    .line 107
    :try_start_1
    sget-wide v3, LM0/n;->e:J

    .line 108
    .line 109
    add-long v5, v3, v9

    .line 110
    .line 111
    sput-wide v5, LM0/n;->e:J

    .line 112
    .line 113
    invoke-virtual {v8, v3, v4}, LM0/g;->s(J)V

    .line 114
    .line 115
    .line 116
    sget-object p2, LM0/n;->d:LM0/l;

    .line 117
    .line 118
    invoke-virtual {v8}, LM0/g;->g()J

    .line 119
    .line 120
    .line 121
    move-result-wide v3

    .line 122
    invoke-virtual {p2, v3, v4}, LM0/l;->q(J)LM0/l;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    sput-object p2, LM0/n;->d:LM0/l;

    .line 127
    .line 128
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 129
    .line 130
    monitor-exit v1

    .line 131
    invoke-virtual {v8}, LM0/g;->d()LM0/l;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    add-long/2addr p0, v9

    .line 136
    invoke-virtual {v8}, LM0/g;->g()J

    .line 137
    .line 138
    .line 139
    move-result-wide v0

    .line 140
    invoke-static {p2, p0, p1, v0, v1}, LM0/n;->d(LM0/l;JJ)LM0/l;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {v8, p0}, LM0/g;->r(LM0/l;)V

    .line 145
    .line 146
    .line 147
    return-object v2

    .line 148
    :catchall_0
    move-exception v0

    .line 149
    move-object p0, v0

    .line 150
    monitor-exit v1

    .line 151
    throw p0

    .line 152
    :cond_3
    return-object v2

    .line 153
    :catchall_1
    move-exception v0

    .line 154
    move-object p0, v0

    .line 155
    monitor-exit v1

    .line 156
    throw p0
.end method

.method public final b()V
    .locals 3

    .line 1
    sget-object v0, LM0/n;->d:LM0/l;

    .line 2
    .line 3
    invoke-virtual {p0}, LM0/g;->g()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    invoke-virtual {v0, v1, v2}, LM0/l;->e(J)LM0/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object p0, p0, LM0/b;->j:LM0/l;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, LM0/l;->d(LM0/l;)LM0/l;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sput-object p0, LM0/n;->d:LM0/l;

    .line 18
    .line 19
    return-void
.end method

.method public c()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LM0/g;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, LM0/g;->c()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LM0/b;->l()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public bridge synthetic e()Loi/l;
    .locals 0

    .line 1
    invoke-virtual {p0}, LM0/b;->y()Loi/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public f()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public h()I
    .locals 0

    .line 1
    iget p0, p0, LM0/b;->g:I

    .line 2
    .line 3
    return p0
.end method

.method public i()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LM0/b;->f:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public k()V
    .locals 1

    .line 1
    iget v0, p0, LM0/b;->l:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, LM0/b;->l:I

    .line 6
    .line 7
    return-void
.end method

.method public l()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LM0/b;->l:I

    .line 4
    .line 5
    if-lez v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v1, "no pending nested snapshots"

    .line 9
    .line 10
    invoke-static {v1}, Lz0/K0;->a(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    iget v1, v0, LM0/b;->l:I

    .line 14
    .line 15
    add-int/lit8 v1, v1, -0x1

    .line 16
    .line 17
    iput v1, v0, LM0/b;->l:I

    .line 18
    .line 19
    if-nez v1, :cond_8

    .line 20
    .line 21
    iget-boolean v1, v0, LM0/b;->m:Z

    .line 22
    .line 23
    if-nez v1, :cond_8

    .line 24
    .line 25
    invoke-virtual {v0}, LM0/b;->x()LF/L;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_7

    .line 30
    .line 31
    iget-boolean v2, v0, LM0/b;->m:Z

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    const-string v2, "Unsupported operation on a snapshot that has been applied"

    .line 36
    .line 37
    invoke-static {v2}, Lz0/K0;->b(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    const/4 v2, 0x0

    .line 41
    invoke-virtual {v0, v2}, LM0/b;->B(LF/L;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, LM0/g;->g()J

    .line 45
    .line 46
    .line 47
    move-result-wide v2

    .line 48
    iget-object v4, v1, LF/X;->b:[Ljava/lang/Object;

    .line 49
    .line 50
    iget-object v1, v1, LF/X;->a:[J

    .line 51
    .line 52
    array-length v5, v1

    .line 53
    add-int/lit8 v5, v5, -0x2

    .line 54
    .line 55
    if-ltz v5, :cond_7

    .line 56
    .line 57
    const/4 v7, 0x0

    .line 58
    :goto_1
    aget-wide v8, v1, v7

    .line 59
    .line 60
    not-long v10, v8

    .line 61
    const/4 v12, 0x7

    .line 62
    shl-long/2addr v10, v12

    .line 63
    and-long/2addr v10, v8

    .line 64
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    and-long/2addr v10, v12

    .line 70
    cmp-long v10, v10, v12

    .line 71
    .line 72
    if-eqz v10, :cond_6

    .line 73
    .line 74
    sub-int v10, v7, v5

    .line 75
    .line 76
    not-int v10, v10

    .line 77
    ushr-int/lit8 v10, v10, 0x1f

    .line 78
    .line 79
    const/16 v11, 0x8

    .line 80
    .line 81
    rsub-int/lit8 v10, v10, 0x8

    .line 82
    .line 83
    const/4 v12, 0x0

    .line 84
    :goto_2
    if-ge v12, v10, :cond_5

    .line 85
    .line 86
    const-wide/16 v13, 0xff

    .line 87
    .line 88
    and-long/2addr v13, v8

    .line 89
    const-wide/16 v15, 0x80

    .line 90
    .line 91
    cmp-long v13, v13, v15

    .line 92
    .line 93
    if-gez v13, :cond_4

    .line 94
    .line 95
    shl-int/lit8 v13, v7, 0x3

    .line 96
    .line 97
    add-int/2addr v13, v12

    .line 98
    aget-object v13, v4, v13

    .line 99
    .line 100
    check-cast v13, LM0/w;

    .line 101
    .line 102
    invoke-interface {v13}, LM0/w;->L()LM0/y;

    .line 103
    .line 104
    .line 105
    move-result-object v13

    .line 106
    :goto_3
    if-eqz v13, :cond_4

    .line 107
    .line 108
    iget-wide v14, v13, LM0/y;->a:J

    .line 109
    .line 110
    cmp-long v16, v14, v2

    .line 111
    .line 112
    if-eqz v16, :cond_2

    .line 113
    .line 114
    iget-object v6, v0, LM0/b;->j:LM0/l;

    .line 115
    .line 116
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 117
    .line 118
    .line 119
    move-result-object v14

    .line 120
    invoke-static {v6, v14}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    if-eqz v6, :cond_3

    .line 125
    .line 126
    :cond_2
    sget-object v6, LM0/n;->a:LCk/J;

    .line 127
    .line 128
    const-wide/16 v14, 0x0

    .line 129
    .line 130
    iput-wide v14, v13, LM0/y;->a:J

    .line 131
    .line 132
    :cond_3
    iget-object v13, v13, LM0/y;->b:LM0/y;

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_4
    shr-long/2addr v8, v11

    .line 136
    add-int/lit8 v12, v12, 0x1

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_5
    if-ne v10, v11, :cond_7

    .line 140
    .line 141
    :cond_6
    if-eq v7, v5, :cond_7

    .line 142
    .line 143
    add-int/lit8 v7, v7, 0x1

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_7
    invoke-virtual {v0}, LM0/g;->a()V

    .line 147
    .line 148
    .line 149
    :cond_8
    return-void
.end method

.method public m()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LM0/b;->m:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, LM0/g;->c:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, LM0/b;->v()V

    .line 11
    .line 12
    .line 13
    :cond_1
    :goto_0
    return-void
.end method

.method public n(LM0/w;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LM0/b;->x()LF/L;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, LF/Y;->a()LF/L;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, LM0/b;->B(LF/L;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {v0, p1}, LF/L;->d(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final p()V
    .locals 3

    .line 1
    iget-object v0, p0, LM0/b;->k:[I

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, LM0/b;->k:[I

    .line 8
    .line 9
    aget v2, v2, v1

    .line 10
    .line 11
    invoke-static {v2}, LM0/n;->u(I)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, LM0/g;->o()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public t(I)V
    .locals 0

    .line 1
    iput p1, p0, LM0/b;->g:I

    .line 2
    .line 3
    return-void
.end method

.method public u(Loi/l;)LM0/g;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)",
            "LM0/g;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LM0/g;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "Cannot use a disposed snapshot"

    .line 6
    .line 7
    invoke-static {v0}, Lz0/K0;->a(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-boolean v0, p0, LM0/b;->m:Z

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget v0, p0, LM0/g;->d:I

    .line 15
    .line 16
    if-ltz v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const-string v0, "Unsupported operation on a disposed or applied snapshot"

    .line 20
    .line 21
    invoke-static {v0}, Lz0/K0;->b(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_2
    :goto_0
    invoke-virtual {p0}, LM0/g;->g()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    instance-of v2, p0, LM0/a;

    .line 29
    .line 30
    invoke-virtual {p0}, LM0/g;->g()J

    .line 31
    .line 32
    .line 33
    move-result-wide v2

    .line 34
    invoke-virtual {p0, v2, v3}, LM0/b;->A(J)V

    .line 35
    .line 36
    .line 37
    sget-object v2, LM0/n;->c:Ljava/lang/Object;

    .line 38
    .line 39
    monitor-enter v2

    .line 40
    :try_start_0
    sget-wide v4, LM0/n;->e:J

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    int-to-long v9, v3

    .line 44
    add-long v6, v4, v9

    .line 45
    .line 46
    sput-wide v6, LM0/n;->e:J

    .line 47
    .line 48
    sget-object v6, LM0/n;->d:LM0/l;

    .line 49
    .line 50
    invoke-virtual {v6, v4, v5}, LM0/l;->q(J)LM0/l;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    sput-object v6, LM0/n;->d:LM0/l;

    .line 55
    .line 56
    move v6, v3

    .line 57
    new-instance v3, LM0/d;

    .line 58
    .line 59
    invoke-virtual {p0}, LM0/g;->d()LM0/l;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    add-long/2addr v0, v9

    .line 64
    invoke-static {v7, v0, v1, v4, v5}, LM0/n;->d(LM0/l;JJ)LM0/l;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p0}, LM0/b;->y()Loi/l;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-static {p1, v1, v6}, LM0/n;->k(Loi/l;Loi/l;Z)Loi/l;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    move-object v8, p0

    .line 77
    move-object v6, v0

    .line 78
    invoke-direct/range {v3 .. v8}, LM0/d;-><init>(JLM0/l;Loi/l;LM0/g;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 79
    .line 80
    .line 81
    monitor-exit v2

    .line 82
    iget-boolean p0, v8, LM0/b;->m:Z

    .line 83
    .line 84
    if-nez p0, :cond_3

    .line 85
    .line 86
    iget-boolean p0, v8, LM0/g;->c:Z

    .line 87
    .line 88
    if-nez p0, :cond_3

    .line 89
    .line 90
    invoke-virtual {v8}, LM0/g;->g()J

    .line 91
    .line 92
    .line 93
    move-result-wide p0

    .line 94
    monitor-enter v2

    .line 95
    :try_start_1
    sget-wide v0, LM0/n;->e:J

    .line 96
    .line 97
    add-long v4, v0, v9

    .line 98
    .line 99
    sput-wide v4, LM0/n;->e:J

    .line 100
    .line 101
    invoke-virtual {v8, v0, v1}, LM0/g;->s(J)V

    .line 102
    .line 103
    .line 104
    sget-object v0, LM0/n;->d:LM0/l;

    .line 105
    .line 106
    invoke-virtual {v8}, LM0/g;->g()J

    .line 107
    .line 108
    .line 109
    move-result-wide v4

    .line 110
    invoke-virtual {v0, v4, v5}, LM0/l;->q(J)LM0/l;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    sput-object v0, LM0/n;->d:LM0/l;

    .line 115
    .line 116
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 117
    .line 118
    monitor-exit v2

    .line 119
    invoke-virtual {v8}, LM0/g;->d()LM0/l;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    add-long/2addr p0, v9

    .line 124
    invoke-virtual {v8}, LM0/g;->g()J

    .line 125
    .line 126
    .line 127
    move-result-wide v1

    .line 128
    invoke-static {v0, p0, p1, v1, v2}, LM0/n;->d(LM0/l;JJ)LM0/l;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-virtual {v8, p0}, LM0/g;->r(LM0/l;)V

    .line 133
    .line 134
    .line 135
    return-object v3

    .line 136
    :catchall_0
    move-exception v0

    .line 137
    move-object p0, v0

    .line 138
    monitor-exit v2

    .line 139
    throw p0

    .line 140
    :cond_3
    return-object v3

    .line 141
    :catchall_1
    move-exception v0

    .line 142
    move-object p0, v0

    .line 143
    monitor-exit v2

    .line 144
    throw p0
.end method

.method public final v()V
    .locals 9

    .line 1
    invoke-virtual {p0}, LM0/g;->g()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, v0, v1}, LM0/b;->A(J)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    iget-boolean v0, p0, LM0/b;->m:Z

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-boolean v0, p0, LM0/g;->c:Z

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, LM0/g;->g()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    sget-object v2, LM0/n;->c:Ljava/lang/Object;

    .line 23
    .line 24
    monitor-enter v2

    .line 25
    :try_start_0
    sget-wide v3, LM0/n;->e:J

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    int-to-long v5, v5

    .line 29
    add-long v7, v3, v5

    .line 30
    .line 31
    sput-wide v7, LM0/n;->e:J

    .line 32
    .line 33
    invoke-virtual {p0, v3, v4}, LM0/g;->s(J)V

    .line 34
    .line 35
    .line 36
    sget-object v3, LM0/n;->d:LM0/l;

    .line 37
    .line 38
    invoke-virtual {p0}, LM0/g;->g()J

    .line 39
    .line 40
    .line 41
    move-result-wide v7

    .line 42
    invoke-virtual {v3, v7, v8}, LM0/l;->q(J)LM0/l;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    sput-object v3, LM0/n;->d:LM0/l;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    monitor-exit v2

    .line 49
    invoke-virtual {p0}, LM0/g;->d()LM0/l;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    add-long/2addr v0, v5

    .line 54
    invoke-virtual {p0}, LM0/g;->g()J

    .line 55
    .line 56
    .line 57
    move-result-wide v3

    .line 58
    invoke-static {v2, v0, v1, v3, v4}, LM0/n;->d(LM0/l;JJ)LM0/l;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p0, v0}, LM0/g;->r(LM0/l;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :catchall_0
    move-exception p0

    .line 67
    monitor-exit v2

    .line 68
    throw p0

    .line 69
    :cond_0
    return-void
.end method

.method public w()LM0/i;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v6, 0x1

    .line 4
    invoke-virtual {v0}, LM0/b;->x()LF/L;

    .line 5
    .line 6
    .line 7
    move-result-object v3

    .line 8
    const/4 v7, 0x0

    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    sget-object v1, LM0/n;->j:LM0/a;

    .line 12
    .line 13
    iget-wide v1, v1, LM0/g;->b:J

    .line 14
    .line 15
    sget-object v4, LM0/n;->d:LM0/l;

    .line 16
    .line 17
    invoke-virtual {v4, v1, v2}, LM0/l;->e(J)LM0/l;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-static {v1, v2, v0, v4}, LM0/n;->b(JLM0/b;LM0/l;)Ljava/util/HashMap;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    move-object v4, v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v4, v7

    .line 28
    :goto_0
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 29
    .line 30
    sget-object v8, LM0/n;->c:Ljava/lang/Object;

    .line 31
    .line 32
    monitor-enter v8

    .line 33
    :try_start_0
    invoke-static {v0}, LM0/n;->c(LM0/g;)V

    .line 34
    .line 35
    .line 36
    if-eqz v3, :cond_3

    .line 37
    .line 38
    iget v2, v3, LF/X;->d:I

    .line 39
    .line 40
    if-nez v2, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    sget-object v9, LM0/n;->j:LM0/a;

    .line 44
    .line 45
    sget-wide v1, LM0/n;->e:J

    .line 46
    .line 47
    sget-object v5, LM0/n;->d:LM0/l;

    .line 48
    .line 49
    iget-wide v10, v9, LM0/g;->b:J

    .line 50
    .line 51
    invoke-virtual {v5, v10, v11}, LM0/l;->e(J)LM0/l;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-virtual/range {v0 .. v5}, LM0/b;->z(JLF/L;Ljava/util/HashMap;LM0/l;)LM0/i;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    sget-object v2, LM0/i$b;->a:LM0/i$b;

    .line 60
    .line 61
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    if-nez v2, :cond_2

    .line 66
    .line 67
    monitor-exit v8

    .line 68
    return-object v1

    .line 69
    :cond_2
    :try_start_1
    invoke-virtual {v0}, LM0/b;->b()V

    .line 70
    .line 71
    .line 72
    iget-object v1, v9, LM0/b;->h:LF/L;

    .line 73
    .line 74
    sget-object v2, LM0/n;->a:LCk/J;

    .line 75
    .line 76
    invoke-static {v9, v2}, LM0/n;->v(LM0/a;Loi/l;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v7}, LM0/b;->B(LF/L;)V

    .line 80
    .line 81
    .line 82
    iput-object v7, v9, LM0/b;->h:LF/L;

    .line 83
    .line 84
    sget-object v2, LM0/n;->h:Ljava/lang/Object;

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :catchall_0
    move-exception v0

    .line 88
    goto/16 :goto_c

    .line 89
    .line 90
    :cond_3
    :goto_1
    invoke-virtual {v0}, LM0/b;->b()V

    .line 91
    .line 92
    .line 93
    sget-object v2, LM0/n;->j:LM0/a;

    .line 94
    .line 95
    iget-object v4, v2, LM0/b;->h:LF/L;

    .line 96
    .line 97
    sget-object v5, LM0/n;->a:LCk/J;

    .line 98
    .line 99
    invoke-static {v2, v5}, LM0/n;->v(LM0/a;Loi/l;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    if-eqz v4, :cond_4

    .line 103
    .line 104
    invoke-virtual {v4}, LF/X;->c()Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-eqz v2, :cond_4

    .line 109
    .line 110
    sget-object v1, LM0/n;->h:Ljava/lang/Object;

    .line 111
    .line 112
    move-object v2, v1

    .line 113
    move-object v1, v4

    .line 114
    goto :goto_2

    .line 115
    :cond_4
    move-object v2, v1

    .line 116
    move-object v1, v7

    .line 117
    :goto_2
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 118
    .line 119
    monitor-exit v8

    .line 120
    iput-boolean v6, v0, LM0/b;->m:Z

    .line 121
    .line 122
    if-eqz v1, :cond_5

    .line 123
    .line 124
    new-instance v5, LB0/e;

    .line 125
    .line 126
    invoke-direct {v5, v1}, LB0/e;-><init>(LF/X;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1}, LF/X;->b()Z

    .line 130
    .line 131
    .line 132
    move-result v8

    .line 133
    if-nez v8, :cond_5

    .line 134
    .line 135
    move-object v8, v2

    .line 136
    check-cast v8, Ljava/util/Collection;

    .line 137
    .line 138
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    const/4 v9, 0x0

    .line 143
    :goto_3
    if-ge v9, v8, :cond_5

    .line 144
    .line 145
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v10

    .line 149
    check-cast v10, Loi/p;

    .line 150
    .line 151
    invoke-interface {v10, v5, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    add-int/2addr v9, v6

    .line 155
    goto :goto_3

    .line 156
    :cond_5
    if-eqz v3, :cond_6

    .line 157
    .line 158
    invoke-virtual {v3}, LF/X;->c()Z

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    if-eqz v5, :cond_6

    .line 163
    .line 164
    new-instance v5, LB0/e;

    .line 165
    .line 166
    invoke-direct {v5, v3}, LB0/e;-><init>(LF/X;)V

    .line 167
    .line 168
    .line 169
    move-object v8, v2

    .line 170
    check-cast v8, Ljava/util/Collection;

    .line 171
    .line 172
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 173
    .line 174
    .line 175
    move-result v8

    .line 176
    const/4 v9, 0x0

    .line 177
    :goto_4
    if-ge v9, v8, :cond_6

    .line 178
    .line 179
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v10

    .line 183
    check-cast v10, Loi/p;

    .line 184
    .line 185
    invoke-interface {v10, v5, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    add-int/2addr v9, v6

    .line 189
    goto :goto_4

    .line 190
    :cond_6
    sget-object v2, LM0/n;->c:Ljava/lang/Object;

    .line 191
    .line 192
    monitor-enter v2

    .line 193
    :try_start_2
    invoke-virtual {v0}, LM0/b;->p()V

    .line 194
    .line 195
    .line 196
    invoke-static {}, LM0/n;->f()V

    .line 197
    .line 198
    .line 199
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    const/16 v14, 0x8

    .line 205
    .line 206
    if-eqz v1, :cond_a

    .line 207
    .line 208
    iget-object v15, v1, LF/X;->b:[Ljava/lang/Object;

    .line 209
    .line 210
    iget-object v1, v1, LF/X;->a:[J

    .line 211
    .line 212
    array-length v4, v1

    .line 213
    add-int/lit8 v4, v4, -0x2

    .line 214
    .line 215
    if-ltz v4, :cond_a

    .line 216
    .line 217
    const/4 v5, 0x0

    .line 218
    const/16 v16, 0x7

    .line 219
    .line 220
    const-wide/16 v17, 0x80

    .line 221
    .line 222
    :goto_5
    aget-wide v8, v1, v5

    .line 223
    .line 224
    const-wide/16 v19, 0xff

    .line 225
    .line 226
    not-long v10, v8

    .line 227
    shl-long v10, v10, v16

    .line 228
    .line 229
    and-long/2addr v10, v8

    .line 230
    and-long/2addr v10, v12

    .line 231
    cmp-long v10, v10, v12

    .line 232
    .line 233
    if-eqz v10, :cond_9

    .line 234
    .line 235
    sub-int v10, v5, v4

    .line 236
    .line 237
    not-int v10, v10

    .line 238
    ushr-int/lit8 v10, v10, 0x1f

    .line 239
    .line 240
    rsub-int/lit8 v10, v10, 0x8

    .line 241
    .line 242
    const/4 v11, 0x0

    .line 243
    :goto_6
    if-ge v11, v10, :cond_8

    .line 244
    .line 245
    and-long v21, v8, v19

    .line 246
    .line 247
    cmp-long v21, v21, v17

    .line 248
    .line 249
    if-gez v21, :cond_7

    .line 250
    .line 251
    shl-int/lit8 v21, v5, 0x3

    .line 252
    .line 253
    add-int v21, v21, v11

    .line 254
    .line 255
    aget-object v21, v15, v21

    .line 256
    .line 257
    check-cast v21, LM0/w;

    .line 258
    .line 259
    invoke-static/range {v21 .. v21}, LM0/n;->q(LM0/w;)V

    .line 260
    .line 261
    .line 262
    goto :goto_7

    .line 263
    :catchall_1
    move-exception v0

    .line 264
    goto :goto_b

    .line 265
    :cond_7
    :goto_7
    shr-long/2addr v8, v14

    .line 266
    add-int/2addr v11, v6

    .line 267
    goto :goto_6

    .line 268
    :cond_8
    if-ne v10, v14, :cond_b

    .line 269
    .line 270
    :cond_9
    if-eq v5, v4, :cond_b

    .line 271
    .line 272
    add-int/2addr v5, v6

    .line 273
    goto :goto_5

    .line 274
    :cond_a
    const/16 v16, 0x7

    .line 275
    .line 276
    const-wide/16 v17, 0x80

    .line 277
    .line 278
    const-wide/16 v19, 0xff

    .line 279
    .line 280
    :cond_b
    if-eqz v3, :cond_f

    .line 281
    .line 282
    iget-object v1, v3, LF/X;->b:[Ljava/lang/Object;

    .line 283
    .line 284
    iget-object v3, v3, LF/X;->a:[J

    .line 285
    .line 286
    array-length v4, v3

    .line 287
    add-int/lit8 v4, v4, -0x2

    .line 288
    .line 289
    if-ltz v4, :cond_f

    .line 290
    .line 291
    const/4 v5, 0x0

    .line 292
    :goto_8
    aget-wide v8, v3, v5

    .line 293
    .line 294
    not-long v10, v8

    .line 295
    shl-long v10, v10, v16

    .line 296
    .line 297
    and-long/2addr v10, v8

    .line 298
    and-long/2addr v10, v12

    .line 299
    cmp-long v10, v10, v12

    .line 300
    .line 301
    if-eqz v10, :cond_e

    .line 302
    .line 303
    sub-int v10, v5, v4

    .line 304
    .line 305
    not-int v10, v10

    .line 306
    ushr-int/lit8 v10, v10, 0x1f

    .line 307
    .line 308
    rsub-int/lit8 v10, v10, 0x8

    .line 309
    .line 310
    const/4 v11, 0x0

    .line 311
    :goto_9
    if-ge v11, v10, :cond_d

    .line 312
    .line 313
    and-long v21, v8, v19

    .line 314
    .line 315
    cmp-long v15, v21, v17

    .line 316
    .line 317
    if-gez v15, :cond_c

    .line 318
    .line 319
    shl-int/lit8 v15, v5, 0x3

    .line 320
    .line 321
    add-int/2addr v15, v11

    .line 322
    aget-object v15, v1, v15

    .line 323
    .line 324
    check-cast v15, LM0/w;

    .line 325
    .line 326
    invoke-static {v15}, LM0/n;->q(LM0/w;)V

    .line 327
    .line 328
    .line 329
    :cond_c
    shr-long/2addr v8, v14

    .line 330
    add-int/2addr v11, v6

    .line 331
    goto :goto_9

    .line 332
    :cond_d
    if-ne v10, v14, :cond_f

    .line 333
    .line 334
    :cond_e
    if-eq v5, v4, :cond_f

    .line 335
    .line 336
    add-int/2addr v5, v6

    .line 337
    goto :goto_8

    .line 338
    :cond_f
    iget-object v1, v0, LM0/b;->i:Ljava/util/ArrayList;

    .line 339
    .line 340
    if-eqz v1, :cond_10

    .line 341
    .line 342
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 343
    .line 344
    .line 345
    move-result v3

    .line 346
    const/4 v4, 0x0

    .line 347
    :goto_a
    if-ge v4, v3, :cond_10

    .line 348
    .line 349
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v5

    .line 353
    check-cast v5, LM0/w;

    .line 354
    .line 355
    invoke-static {v5}, LM0/n;->q(LM0/w;)V

    .line 356
    .line 357
    .line 358
    add-int/2addr v4, v6

    .line 359
    goto :goto_a

    .line 360
    :cond_10
    iput-object v7, v0, LM0/b;->i:Ljava/util/ArrayList;

    .line 361
    .line 362
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 363
    .line 364
    monitor-exit v2

    .line 365
    sget-object v0, LM0/i$b;->a:LM0/i$b;

    .line 366
    .line 367
    return-object v0

    .line 368
    :goto_b
    monitor-exit v2

    .line 369
    throw v0

    .line 370
    :goto_c
    monitor-exit v8

    .line 371
    throw v0
.end method

.method public x()LF/L;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LF/L<",
            "LM0/w;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LM0/b;->h:LF/L;

    .line 2
    .line 3
    return-object p0
.end method

.method public y()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LM0/b;->e:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final z(JLF/L;Ljava/util/HashMap;LM0/l;)LM0/i;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v4, p4

    .line 8
    .line 9
    invoke-virtual {v0}, LM0/g;->d()LM0/l;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    invoke-virtual {v0}, LM0/g;->g()J

    .line 14
    .line 15
    .line 16
    move-result-wide v7

    .line 17
    invoke-virtual {v6, v7, v8}, LM0/l;->q(J)LM0/l;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    iget-object v7, v0, LM0/b;->j:LM0/l;

    .line 22
    .line 23
    invoke-virtual {v6, v7}, LM0/l;->g(LM0/l;)LM0/l;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    iget-object v7, v3, LF/X;->b:[Ljava/lang/Object;

    .line 28
    .line 29
    iget-object v8, v3, LF/X;->a:[J

    .line 30
    .line 31
    array-length v9, v8

    .line 32
    add-int/lit8 v9, v9, -0x2

    .line 33
    .line 34
    if-ltz v9, :cond_11

    .line 35
    .line 36
    const/4 v12, 0x0

    .line 37
    const/4 v13, 0x0

    .line 38
    const/4 v14, 0x0

    .line 39
    const/4 v15, 0x0

    .line 40
    :goto_0
    aget-wide v10, v8, v12

    .line 41
    .line 42
    move-object/from16 v17, v6

    .line 43
    .line 44
    not-long v5, v10

    .line 45
    const/16 v18, 0x7

    .line 46
    .line 47
    shl-long v5, v5, v18

    .line 48
    .line 49
    and-long/2addr v5, v10

    .line 50
    const-wide v18, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    and-long v5, v5, v18

    .line 56
    .line 57
    cmp-long v5, v5, v18

    .line 58
    .line 59
    if-eqz v5, :cond_f

    .line 60
    .line 61
    sub-int v5, v12, v9

    .line 62
    .line 63
    not-int v5, v5

    .line 64
    ushr-int/lit8 v5, v5, 0x1f

    .line 65
    .line 66
    const/16 v6, 0x8

    .line 67
    .line 68
    rsub-int/lit8 v5, v5, 0x8

    .line 69
    .line 70
    move-object/from16 v18, v15

    .line 71
    .line 72
    const/4 v15, 0x0

    .line 73
    :goto_1
    if-ge v15, v5, :cond_e

    .line 74
    .line 75
    const-wide/16 v19, 0xff

    .line 76
    .line 77
    and-long v19, v10, v19

    .line 78
    .line 79
    const-wide/16 v21, 0x80

    .line 80
    .line 81
    cmp-long v19, v19, v21

    .line 82
    .line 83
    if-gez v19, :cond_d

    .line 84
    .line 85
    shl-int/lit8 v19, v12, 0x3

    .line 86
    .line 87
    add-int v19, v19, v15

    .line 88
    .line 89
    aget-object v19, v7, v19

    .line 90
    .line 91
    move/from16 v20, v6

    .line 92
    .line 93
    move-object/from16 v6, v19

    .line 94
    .line 95
    check-cast v6, LM0/w;

    .line 96
    .line 97
    move-object/from16 v19, v7

    .line 98
    .line 99
    invoke-interface {v6}, LM0/w;->L()LM0/y;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    move-object/from16 v21, v8

    .line 104
    .line 105
    move-wide/from16 v22, v10

    .line 106
    .line 107
    move-object/from16 v8, p5

    .line 108
    .line 109
    invoke-static {v7, v1, v2, v8}, LM0/n;->s(LM0/y;JLM0/l;)LM0/y;

    .line 110
    .line 111
    .line 112
    move-result-object v10

    .line 113
    if-nez v10, :cond_0

    .line 114
    .line 115
    move-object v11, v13

    .line 116
    move-object/from16 v24, v14

    .line 117
    .line 118
    move-object/from16 v25, v17

    .line 119
    .line 120
    :goto_2
    move/from16 v17, v15

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_0
    move-object v11, v13

    .line 124
    move-object/from16 v24, v14

    .line 125
    .line 126
    invoke-virtual {v0}, LM0/g;->g()J

    .line 127
    .line 128
    .line 129
    move-result-wide v13

    .line 130
    move-object/from16 v8, v17

    .line 131
    .line 132
    invoke-static {v7, v13, v14, v8}, LM0/n;->s(LM0/y;JLM0/l;)LM0/y;

    .line 133
    .line 134
    .line 135
    move-result-object v13

    .line 136
    if-nez v13, :cond_1

    .line 137
    .line 138
    move-object/from16 v25, v8

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_1
    move/from16 v17, v15

    .line 142
    .line 143
    iget-wide v14, v13, LM0/y;->a:J

    .line 144
    .line 145
    move-object/from16 v25, v8

    .line 146
    .line 147
    move-wide/from16 v26, v14

    .line 148
    .line 149
    const/4 v8, 0x1

    .line 150
    int-to-long v14, v8

    .line 151
    cmp-long v8, v26, v14

    .line 152
    .line 153
    if-nez v8, :cond_2

    .line 154
    .line 155
    :goto_3
    goto/16 :goto_7

    .line 156
    .line 157
    :cond_2
    invoke-virtual {v10, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    if-nez v8, :cond_b

    .line 162
    .line 163
    invoke-virtual {v0}, LM0/g;->g()J

    .line 164
    .line 165
    .line 166
    move-result-wide v14

    .line 167
    invoke-virtual {v0}, LM0/g;->d()LM0/l;

    .line 168
    .line 169
    .line 170
    move-result-object v8

    .line 171
    invoke-static {v7, v14, v15, v8}, LM0/n;->s(LM0/y;JLM0/l;)LM0/y;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    if-eqz v7, :cond_c

    .line 176
    .line 177
    if-eqz v4, :cond_3

    .line 178
    .line 179
    invoke-interface {v4, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    check-cast v8, LM0/y;

    .line 184
    .line 185
    if-nez v8, :cond_4

    .line 186
    .line 187
    :cond_3
    invoke-interface {v6, v13, v10, v7}, LM0/w;->u(LM0/y;LM0/y;LM0/y;)LM0/y;

    .line 188
    .line 189
    .line 190
    move-result-object v8

    .line 191
    :cond_4
    if-nez v8, :cond_5

    .line 192
    .line 193
    new-instance v1, LM0/i$a;

    .line 194
    .line 195
    invoke-direct {v1, v0}, LM0/i$a;-><init>(LM0/b;)V

    .line 196
    .line 197
    .line 198
    return-object v1

    .line 199
    :cond_5
    invoke-virtual {v8, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v7

    .line 203
    if-nez v7, :cond_b

    .line 204
    .line 205
    invoke-virtual {v8, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v7

    .line 209
    if-eqz v7, :cond_8

    .line 210
    .line 211
    if-nez v11, :cond_6

    .line 212
    .line 213
    new-instance v13, Ljava/util/ArrayList;

    .line 214
    .line 215
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 216
    .line 217
    .line 218
    goto :goto_4

    .line 219
    :cond_6
    move-object v13, v11

    .line 220
    :goto_4
    invoke-virtual {v0}, LM0/g;->g()J

    .line 221
    .line 222
    .line 223
    move-result-wide v7

    .line 224
    invoke-virtual {v10, v7, v8}, LM0/y;->c(J)LM0/y;

    .line 225
    .line 226
    .line 227
    move-result-object v7

    .line 228
    new-instance v8, Lkotlin/Pair;

    .line 229
    .line 230
    invoke-direct {v8, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    invoke-interface {v13, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    if-nez v24, :cond_7

    .line 237
    .line 238
    new-instance v14, Ljava/util/ArrayList;

    .line 239
    .line 240
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 241
    .line 242
    .line 243
    goto :goto_5

    .line 244
    :cond_7
    move-object/from16 v14, v24

    .line 245
    .line 246
    :goto_5
    invoke-interface {v14, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    goto :goto_8

    .line 250
    :cond_8
    if-nez v11, :cond_9

    .line 251
    .line 252
    new-instance v7, Ljava/util/ArrayList;

    .line 253
    .line 254
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 255
    .line 256
    .line 257
    move-object v11, v7

    .line 258
    :cond_9
    invoke-virtual {v8, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v7

    .line 262
    if-nez v7, :cond_a

    .line 263
    .line 264
    new-instance v7, Lkotlin/Pair;

    .line 265
    .line 266
    invoke-direct {v7, v6, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    goto :goto_6

    .line 270
    :cond_a
    invoke-virtual {v0}, LM0/g;->g()J

    .line 271
    .line 272
    .line 273
    move-result-wide v7

    .line 274
    invoke-virtual {v13, v7, v8}, LM0/y;->c(J)LM0/y;

    .line 275
    .line 276
    .line 277
    move-result-object v7

    .line 278
    new-instance v8, Lkotlin/Pair;

    .line 279
    .line 280
    invoke-direct {v8, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    move-object v7, v8

    .line 284
    :goto_6
    invoke-interface {v11, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    :cond_b
    :goto_7
    move-object v13, v11

    .line 288
    move-object/from16 v14, v24

    .line 289
    .line 290
    goto :goto_8

    .line 291
    :cond_c
    invoke-static {}, LM0/n;->r()V

    .line 292
    .line 293
    .line 294
    throw v18

    .line 295
    :cond_d
    move/from16 v20, v6

    .line 296
    .line 297
    move-object/from16 v19, v7

    .line 298
    .line 299
    move-object/from16 v21, v8

    .line 300
    .line 301
    move-wide/from16 v22, v10

    .line 302
    .line 303
    move-object v11, v13

    .line 304
    move-object/from16 v24, v14

    .line 305
    .line 306
    move-object/from16 v25, v17

    .line 307
    .line 308
    move/from16 v17, v15

    .line 309
    .line 310
    :goto_8
    shr-long v10, v22, v20

    .line 311
    .line 312
    const/16 v16, 0x1

    .line 313
    .line 314
    add-int/lit8 v15, v17, 0x1

    .line 315
    .line 316
    move-object/from16 v7, v19

    .line 317
    .line 318
    move/from16 v6, v20

    .line 319
    .line 320
    move-object/from16 v8, v21

    .line 321
    .line 322
    move-object/from16 v17, v25

    .line 323
    .line 324
    goto/16 :goto_1

    .line 325
    .line 326
    :cond_e
    move-object/from16 v19, v7

    .line 327
    .line 328
    move-object/from16 v21, v8

    .line 329
    .line 330
    move-object v11, v13

    .line 331
    move-object/from16 v24, v14

    .line 332
    .line 333
    move-object/from16 v25, v17

    .line 334
    .line 335
    const/16 v16, 0x1

    .line 336
    .line 337
    if-ne v5, v6, :cond_12

    .line 338
    .line 339
    goto :goto_9

    .line 340
    :cond_f
    move-object/from16 v19, v7

    .line 341
    .line 342
    move-object/from16 v21, v8

    .line 343
    .line 344
    move-object/from16 v18, v15

    .line 345
    .line 346
    move-object/from16 v25, v17

    .line 347
    .line 348
    const/16 v16, 0x1

    .line 349
    .line 350
    :goto_9
    if-eq v12, v9, :cond_10

    .line 351
    .line 352
    add-int/lit8 v12, v12, 0x1

    .line 353
    .line 354
    move-object/from16 v15, v18

    .line 355
    .line 356
    move-object/from16 v7, v19

    .line 357
    .line 358
    move-object/from16 v8, v21

    .line 359
    .line 360
    move-object/from16 v6, v25

    .line 361
    .line 362
    goto/16 :goto_0

    .line 363
    .line 364
    :cond_10
    move-object v10, v13

    .line 365
    goto :goto_a

    .line 366
    :cond_11
    const/16 v18, 0x0

    .line 367
    .line 368
    move-object/from16 v10, v18

    .line 369
    .line 370
    move-object v14, v10

    .line 371
    :goto_a
    move-object v13, v10

    .line 372
    :cond_12
    if-eqz v13, :cond_13

    .line 373
    .line 374
    invoke-virtual {v0}, LM0/b;->v()V

    .line 375
    .line 376
    .line 377
    invoke-interface {v13}, Ljava/util/Collection;->size()I

    .line 378
    .line 379
    .line 380
    move-result v4

    .line 381
    const/4 v5, 0x0

    .line 382
    :goto_b
    if-ge v5, v4, :cond_13

    .line 383
    .line 384
    invoke-interface {v13, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v6

    .line 388
    check-cast v6, Lkotlin/Pair;

    .line 389
    .line 390
    invoke-virtual {v6}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object v7

    .line 394
    check-cast v7, LM0/w;

    .line 395
    .line 396
    invoke-virtual {v6}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v6

    .line 400
    check-cast v6, LM0/y;

    .line 401
    .line 402
    iput-wide v1, v6, LM0/y;->a:J

    .line 403
    .line 404
    sget-object v8, LM0/n;->c:Ljava/lang/Object;

    .line 405
    .line 406
    monitor-enter v8

    .line 407
    :try_start_0
    invoke-interface {v7}, LM0/w;->L()LM0/y;

    .line 408
    .line 409
    .line 410
    move-result-object v9

    .line 411
    iput-object v9, v6, LM0/y;->b:LM0/y;

    .line 412
    .line 413
    invoke-interface {v7, v6}, LM0/w;->d(LM0/y;)V

    .line 414
    .line 415
    .line 416
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 417
    .line 418
    monitor-exit v8

    .line 419
    const/16 v16, 0x1

    .line 420
    .line 421
    add-int/lit8 v5, v5, 0x1

    .line 422
    .line 423
    goto :goto_b

    .line 424
    :catchall_0
    move-exception v0

    .line 425
    monitor-exit v8

    .line 426
    throw v0

    .line 427
    :cond_13
    if-eqz v14, :cond_16

    .line 428
    .line 429
    invoke-interface {v14}, Ljava/util/Collection;->size()I

    .line 430
    .line 431
    .line 432
    move-result v1

    .line 433
    const/4 v11, 0x0

    .line 434
    :goto_c
    if-ge v11, v1, :cond_14

    .line 435
    .line 436
    invoke-interface {v14, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v2

    .line 440
    check-cast v2, LM0/w;

    .line 441
    .line 442
    invoke-virtual {v3, v2}, LF/L;->l(Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    const/16 v16, 0x1

    .line 446
    .line 447
    add-int/lit8 v11, v11, 0x1

    .line 448
    .line 449
    goto :goto_c

    .line 450
    :cond_14
    iget-object v1, v0, LM0/b;->i:Ljava/util/ArrayList;

    .line 451
    .line 452
    if-nez v1, :cond_15

    .line 453
    .line 454
    goto :goto_d

    .line 455
    :cond_15
    invoke-static {v14, v1}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 456
    .line 457
    .line 458
    move-result-object v14

    .line 459
    :goto_d
    iput-object v14, v0, LM0/b;->i:Ljava/util/ArrayList;

    .line 460
    .line 461
    :cond_16
    sget-object v0, LM0/i$b;->a:LM0/i$b;

    .line 462
    .line 463
    return-object v0
.end method
