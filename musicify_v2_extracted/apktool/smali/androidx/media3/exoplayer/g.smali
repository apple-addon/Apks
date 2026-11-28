.class public final Landroidx/media3/exoplayer/g;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lz3/M$b;

.field public final b:Lz3/M$d;

.field public final c:LJ3/a;

.field public final d:LC3/t;

.field public final e:LI3/W;

.field public f:J

.field public g:I

.field public h:Z

.field public i:Landroidx/media3/exoplayer/ExoPlayer$c;

.field public j:LI3/d0;

.field public k:LI3/d0;

.field public l:LI3/d0;

.field public m:LI3/d0;

.field public n:LI3/d0;

.field public o:I

.field public p:Ljava/lang/Object;

.field public q:J

.field public r:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(LJ3/a;LC3/t;LI3/W;)V
    .locals 1

    .line 1
    sget-object v0, Landroidx/media3/exoplayer/ExoPlayer$c;->a:Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/g;->c:LJ3/a;

    .line 7
    .line 8
    iput-object p2, p0, Landroidx/media3/exoplayer/g;->d:LC3/t;

    .line 9
    .line 10
    iput-object p3, p0, Landroidx/media3/exoplayer/g;->e:LI3/W;

    .line 11
    .line 12
    iput-object v0, p0, Landroidx/media3/exoplayer/g;->i:Landroidx/media3/exoplayer/ExoPlayer$c;

    .line 13
    .line 14
    new-instance p1, Lz3/M$b;

    .line 15
    .line 16
    invoke-direct {p1}, Lz3/M$b;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 20
    .line 21
    new-instance p1, Lz3/M$d;

    .line 22
    .line 23
    invoke-direct {p1}, Lz3/M$d;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Landroidx/media3/exoplayer/g;->b:Lz3/M$d;

    .line 27
    .line 28
    new-instance p1, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 34
    .line 35
    return-void
.end method

.method public static q(Lz3/M;Ljava/lang/Object;JJLz3/M$d;Lz3/M$b;)LR3/v$b;
    .locals 14

    .line 1
    move-wide/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v2, p6

    .line 4
    .line 5
    move-object/from16 v4, p7

    .line 6
    .line 7
    invoke-virtual {p0, p1, v4}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 8
    .line 9
    .line 10
    iget v5, v4, Lz3/M$b;->c:I

    .line 11
    .line 12
    invoke-virtual {p0, v5, v2}, Lz3/M;->n(ILz3/M$d;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual/range {p0 .. p1}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    move-object v7, p1

    .line 20
    :goto_0
    iget-object v3, v4, Lz3/M$b;->g:Lz3/a;

    .line 21
    .line 22
    iget v3, v3, Lz3/a;->a:I

    .line 23
    .line 24
    const/4 v6, -0x1

    .line 25
    if-eqz v3, :cond_5

    .line 26
    .line 27
    const/4 v8, 0x1

    .line 28
    const/4 v9, 0x0

    .line 29
    if-ne v3, v8, :cond_0

    .line 30
    .line 31
    invoke-virtual {v4, v9}, Lz3/M$b;->g(I)Z

    .line 32
    .line 33
    .line 34
    move-result v10

    .line 35
    if-nez v10, :cond_5

    .line 36
    .line 37
    :cond_0
    iget-object v10, v4, Lz3/M$b;->g:Lz3/a;

    .line 38
    .line 39
    iget v10, v10, Lz3/a;->d:I

    .line 40
    .line 41
    invoke-virtual {v4, v10}, Lz3/M$b;->h(I)Z

    .line 42
    .line 43
    .line 44
    move-result v10

    .line 45
    if-eqz v10, :cond_5

    .line 46
    .line 47
    const-wide/16 v10, 0x0

    .line 48
    .line 49
    invoke-virtual {v4, v10, v11}, Lz3/M$b;->c(J)I

    .line 50
    .line 51
    .line 52
    move-result v12

    .line 53
    if-eq v12, v6, :cond_1

    .line 54
    .line 55
    goto :goto_4

    .line 56
    :cond_1
    iget-wide v12, v4, Lz3/M$b;->d:J

    .line 57
    .line 58
    cmp-long v12, v12, v10

    .line 59
    .line 60
    if-nez v12, :cond_2

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_2
    add-int/lit8 v12, v3, -0x1

    .line 64
    .line 65
    invoke-virtual {v4, v12}, Lz3/M$b;->g(I)Z

    .line 66
    .line 67
    .line 68
    move-result v12

    .line 69
    if-eqz v12, :cond_3

    .line 70
    .line 71
    const/4 v12, 0x2

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    move v12, v8

    .line 74
    :goto_1
    sub-int/2addr v3, v12

    .line 75
    :goto_2
    if-gt v9, v3, :cond_4

    .line 76
    .line 77
    iget-object v12, v4, Lz3/M$b;->g:Lz3/a;

    .line 78
    .line 79
    invoke-virtual {v12, v9}, Lz3/a;->a(I)Lz3/a$a;

    .line 80
    .line 81
    .line 82
    move-result-object v12

    .line 83
    iget-wide v12, v12, Lz3/a$a;->j:J

    .line 84
    .line 85
    add-long/2addr v10, v12

    .line 86
    add-int/lit8 v9, v9, 0x1

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    iget-wide v12, v4, Lz3/M$b;->d:J

    .line 90
    .line 91
    cmp-long v3, v12, v10

    .line 92
    .line 93
    if-gtz v3, :cond_5

    .line 94
    .line 95
    :goto_3
    iget v3, v2, Lz3/M$d;->p:I

    .line 96
    .line 97
    if-gt v5, v3, :cond_5

    .line 98
    .line 99
    invoke-virtual {p0, v5, v4, v8}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 100
    .line 101
    .line 102
    iget-object v7, v4, Lz3/M$b;->b:Ljava/lang/Object;

    .line 103
    .line 104
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    add-int/lit8 v5, v5, 0x1

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_5
    :goto_4
    invoke-virtual {p0, v7, v4}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v4, v0, v1}, Lz3/M$b;->c(J)I

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    if-ne v8, v6, :cond_6

    .line 118
    .line 119
    invoke-virtual {v4, v0, v1}, Lz3/M$b;->b(J)I

    .line 120
    .line 121
    .line 122
    move-result p0

    .line 123
    new-instance v0, LR3/v$b;

    .line 124
    .line 125
    move-wide/from16 v10, p4

    .line 126
    .line 127
    invoke-direct {v0, v7, v10, v11, p0}, LR3/v$b;-><init>(Ljava/lang/Object;JI)V

    .line 128
    .line 129
    .line 130
    return-object v0

    .line 131
    :cond_6
    move-wide/from16 v10, p4

    .line 132
    .line 133
    invoke-virtual {v4, v8}, Lz3/M$b;->f(I)I

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    new-instance v6, LR3/v$b;

    .line 138
    .line 139
    const/4 v12, -0x1

    .line 140
    invoke-direct/range {v6 .. v12}, LR3/v$b;-><init>(Ljava/lang/Object;IIJI)V

    .line 141
    .line 142
    .line 143
    return-object v6
.end method


# virtual methods
.method public final a()LI3/d0;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 8
    .line 9
    if-ne v0, v2, :cond_1

    .line 10
    .line 11
    iget-object v2, v0, LI3/d0;->m:LI3/d0;

    .line 12
    .line 13
    iput-object v2, p0, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 14
    .line 15
    :cond_1
    iget-object v2, p0, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 16
    .line 17
    if-ne v0, v2, :cond_2

    .line 18
    .line 19
    iget-object v2, v0, LI3/d0;->m:LI3/d0;

    .line 20
    .line 21
    iput-object v2, p0, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 22
    .line 23
    :cond_2
    invoke-virtual {v0}, LI3/d0;->i()V

    .line 24
    .line 25
    .line 26
    iget v0, p0, Landroidx/media3/exoplayer/g;->o:I

    .line 27
    .line 28
    add-int/lit8 v0, v0, -0x1

    .line 29
    .line 30
    iput v0, p0, Landroidx/media3/exoplayer/g;->o:I

    .line 31
    .line 32
    if-nez v0, :cond_3

    .line 33
    .line 34
    iput-object v1, p0, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 35
    .line 36
    iget-object v0, p0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 37
    .line 38
    iget-object v1, v0, LI3/d0;->b:Ljava/lang/Object;

    .line 39
    .line 40
    iput-object v1, p0, Landroidx/media3/exoplayer/g;->p:Ljava/lang/Object;

    .line 41
    .line 42
    iget-object v0, v0, LI3/d0;->g:LI3/e0;

    .line 43
    .line 44
    iget-object v0, v0, LI3/e0;->a:LR3/v$b;

    .line 45
    .line 46
    iget-wide v0, v0, LR3/v$b;->d:J

    .line 47
    .line 48
    iput-wide v0, p0, Landroidx/media3/exoplayer/g;->q:J

    .line 49
    .line 50
    :cond_3
    iget-object v0, p0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 51
    .line 52
    iget-object v0, v0, LI3/d0;->m:LI3/d0;

    .line 53
    .line 54
    iput-object v0, p0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 55
    .line 56
    invoke-virtual {p0}, Landroidx/media3/exoplayer/g;->m()V

    .line 57
    .line 58
    .line 59
    iget-object p0, p0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 60
    .line 61
    return-object p0
.end method

.method public final b()V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/g;->o:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v1, v0, LI3/d0;->b:Ljava/lang/Object;

    .line 12
    .line 13
    iput-object v1, p0, Landroidx/media3/exoplayer/g;->p:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v1, v0, LI3/d0;->g:LI3/e0;

    .line 16
    .line 17
    iget-object v1, v1, LI3/e0;->a:LR3/v$b;

    .line 18
    .line 19
    iget-wide v1, v1, LR3/v$b;->d:J

    .line 20
    .line 21
    iput-wide v1, p0, Landroidx/media3/exoplayer/g;->q:J

    .line 22
    .line 23
    :goto_0
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, LI3/d0;->i()V

    .line 26
    .line 27
    .line 28
    iget-object v0, v0, LI3/d0;->m:LI3/d0;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 33
    .line 34
    iput-object v0, p0, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 35
    .line 36
    iput-object v0, p0, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 37
    .line 38
    iput-object v0, p0, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    iput v0, p0, Landroidx/media3/exoplayer/g;->o:I

    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/media3/exoplayer/g;->m()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final c(Lz3/M;LI3/d0;J)LI3/e0;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    iget-object v10, v9, LI3/d0;->g:LI3/e0;

    .line 8
    .line 9
    iget-object v11, v10, LI3/e0;->a:LR3/v$b;

    .line 10
    .line 11
    iget-object v2, v11, LR3/v$b;->a:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    iget v5, v0, Landroidx/media3/exoplayer/g;->g:I

    .line 18
    .line 19
    iget-boolean v6, v0, Landroidx/media3/exoplayer/g;->h:Z

    .line 20
    .line 21
    iget-object v3, v0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 22
    .line 23
    iget-object v4, v0, Landroidx/media3/exoplayer/g;->b:Lz3/M$d;

    .line 24
    .line 25
    invoke-virtual/range {v1 .. v6}, Lz3/M;->d(ILz3/M$b;Lz3/M$d;IZ)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v3, -0x1

    .line 30
    if-ne v2, v3, :cond_0

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_0
    iget-object v12, v0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 34
    .line 35
    const/4 v13, 0x1

    .line 36
    invoke-virtual {v1, v2, v12, v13}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    iget v4, v3, Lz3/M$b;->c:I

    .line 41
    .line 42
    iget-object v3, v12, Lz3/M$b;->b:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    iget-wide v5, v11, LR3/v$b;->d:J

    .line 48
    .line 49
    iget-object v7, v0, Landroidx/media3/exoplayer/g;->b:Lz3/M$d;

    .line 50
    .line 51
    const-wide/16 v14, 0x0

    .line 52
    .line 53
    invoke-virtual {v1, v4, v7, v14, v15}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    iget v8, v8, Lz3/M$d;->o:I

    .line 58
    .line 59
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    if-ne v8, v2, :cond_6

    .line 65
    .line 66
    iget v2, v12, Lz3/M$b;->c:I

    .line 67
    .line 68
    iget-wide v5, v12, Lz3/M$b;->d:J

    .line 69
    .line 70
    cmp-long v3, v5, v16

    .line 71
    .line 72
    if-eqz v3, :cond_1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-virtual {v1, v2, v7}, Lz3/M;->n(ILz3/M$d;)V

    .line 76
    .line 77
    .line 78
    iget-boolean v2, v7, Lz3/M$d;->j:Z

    .line 79
    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    iget-boolean v2, v7, Lz3/M$d;->l:Z

    .line 83
    .line 84
    if-nez v2, :cond_2

    .line 85
    .line 86
    move-wide/from16 v2, p3

    .line 87
    .line 88
    invoke-static {v14, v15, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 89
    .line 90
    .line 91
    move-result-wide v2

    .line 92
    move-wide v7, v2

    .line 93
    goto :goto_1

    .line 94
    :cond_2
    :goto_0
    move-wide/from16 v7, v16

    .line 95
    .line 96
    :goto_1
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    iget-object v2, v0, Landroidx/media3/exoplayer/g;->b:Lz3/M$d;

    .line 102
    .line 103
    iget-object v3, v0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 104
    .line 105
    invoke-virtual/range {v1 .. v8}, Lz3/M;->j(Lz3/M$d;Lz3/M$b;IJJ)Landroid/util/Pair;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    if-nez v2, :cond_3

    .line 110
    .line 111
    :goto_2
    const/4 v0, 0x0

    .line 112
    return-object v0

    .line 113
    :cond_3
    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 114
    .line 115
    iget-object v1, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v1, Ljava/lang/Long;

    .line 118
    .line 119
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 120
    .line 121
    .line 122
    move-result-wide v14

    .line 123
    iget-object v1, v9, LI3/d0;->m:LI3/d0;

    .line 124
    .line 125
    if-eqz v1, :cond_4

    .line 126
    .line 127
    iget-object v2, v1, LI3/d0;->b:Ljava/lang/Object;

    .line 128
    .line 129
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_4

    .line 134
    .line 135
    iget-object v1, v1, LI3/d0;->g:LI3/e0;

    .line 136
    .line 137
    iget-object v1, v1, LI3/e0;->a:LR3/v$b;

    .line 138
    .line 139
    iget-wide v5, v1, LR3/v$b;->d:J

    .line 140
    .line 141
    :goto_3
    move-object v2, v3

    .line 142
    move-wide v3, v14

    .line 143
    move-wide/from16 v18, v16

    .line 144
    .line 145
    move-wide v14, v7

    .line 146
    goto :goto_4

    .line 147
    :cond_4
    invoke-virtual {v0, v3}, Landroidx/media3/exoplayer/g;->s(Ljava/lang/Object;)J

    .line 148
    .line 149
    .line 150
    move-result-wide v1

    .line 151
    const-wide/16 v4, -0x1

    .line 152
    .line 153
    cmp-long v4, v1, v4

    .line 154
    .line 155
    if-nez v4, :cond_5

    .line 156
    .line 157
    iget-wide v1, v0, Landroidx/media3/exoplayer/g;->f:J

    .line 158
    .line 159
    const-wide/16 v4, 0x1

    .line 160
    .line 161
    add-long/2addr v4, v1

    .line 162
    iput-wide v4, v0, Landroidx/media3/exoplayer/g;->f:J

    .line 163
    .line 164
    :cond_5
    move-wide v5, v1

    .line 165
    goto :goto_3

    .line 166
    :cond_6
    move-object v2, v3

    .line 167
    move-wide v3, v14

    .line 168
    move-wide/from16 v18, v3

    .line 169
    .line 170
    move-wide/from16 v14, v16

    .line 171
    .line 172
    :goto_4
    iget-object v7, v0, Landroidx/media3/exoplayer/g;->b:Lz3/M$d;

    .line 173
    .line 174
    iget-object v8, v0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 175
    .line 176
    move-object/from16 v1, p1

    .line 177
    .line 178
    invoke-static/range {v1 .. v8}, Landroidx/media3/exoplayer/g;->q(Lz3/M;Ljava/lang/Object;JJLz3/M$d;Lz3/M$b;)LR3/v$b;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    cmp-long v5, v18, v16

    .line 183
    .line 184
    if-eqz v5, :cond_a

    .line 185
    .line 186
    iget-wide v5, v10, LI3/e0;->d:J

    .line 187
    .line 188
    cmp-long v7, v5, v16

    .line 189
    .line 190
    if-eqz v7, :cond_a

    .line 191
    .line 192
    iget-object v7, v11, LR3/v$b;->a:Ljava/lang/Object;

    .line 193
    .line 194
    invoke-virtual {v1, v7, v12}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    iget-object v7, v7, Lz3/M$b;->g:Lz3/a;

    .line 199
    .line 200
    iget v7, v7, Lz3/a;->a:I

    .line 201
    .line 202
    iget-object v8, v12, Lz3/M$b;->g:Lz3/a;

    .line 203
    .line 204
    iget v8, v8, Lz3/a;->d:I

    .line 205
    .line 206
    if-lez v7, :cond_7

    .line 207
    .line 208
    invoke-virtual {v12, v8}, Lz3/M$b;->h(I)Z

    .line 209
    .line 210
    .line 211
    move-result v9

    .line 212
    if-eqz v9, :cond_7

    .line 213
    .line 214
    if-gt v7, v13, :cond_8

    .line 215
    .line 216
    invoke-virtual {v12, v8}, Lz3/M$b;->d(I)J

    .line 217
    .line 218
    .line 219
    move-result-wide v7

    .line 220
    const-wide/high16 v9, -0x8000000000000000L

    .line 221
    .line 222
    cmp-long v7, v7, v9

    .line 223
    .line 224
    if-eqz v7, :cond_7

    .line 225
    .line 226
    goto :goto_5

    .line 227
    :cond_7
    const/4 v13, 0x0

    .line 228
    :cond_8
    :goto_5
    invoke-virtual {v2}, LR3/v$b;->b()Z

    .line 229
    .line 230
    .line 231
    move-result v7

    .line 232
    if-eqz v7, :cond_9

    .line 233
    .line 234
    if-eqz v13, :cond_9

    .line 235
    .line 236
    move-wide v7, v5

    .line 237
    move-wide v5, v3

    .line 238
    move-wide v3, v7

    .line 239
    move-wide v7, v14

    .line 240
    goto :goto_7

    .line 241
    :cond_9
    if-eqz v13, :cond_a

    .line 242
    .line 243
    :goto_6
    move-wide v7, v14

    .line 244
    move-wide/from16 v3, v18

    .line 245
    .line 246
    goto :goto_7

    .line 247
    :cond_a
    move-wide v5, v3

    .line 248
    goto :goto_6

    .line 249
    :goto_7
    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/g;->e(Lz3/M;LR3/v$b;JJJ)LI3/e0;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    return-object v0
.end method

.method public final d(Lz3/M;LI3/d0;J)LI3/e0;
    .locals 18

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
    iget-object v8, v2, LI3/d0;->g:LI3/e0;

    .line 8
    .line 9
    iget-wide v3, v2, LI3/d0;->p:J

    .line 10
    .line 11
    iget-wide v5, v8, LI3/e0;->f:J

    .line 12
    .line 13
    add-long/2addr v3, v5

    .line 14
    sub-long v3, v3, p3

    .line 15
    .line 16
    iget-boolean v5, v8, LI3/e0;->i:Z

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/media3/exoplayer/g;->c(Lz3/M;LI3/d0;J)LI3/e0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0

    .line 25
    :cond_0
    iget-object v9, v8, LI3/e0;->a:LR3/v$b;

    .line 26
    .line 27
    iget-object v5, v9, LR3/v$b;->a:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v6, v2

    .line 30
    iget-object v2, v0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 31
    .line 32
    invoke-virtual {v1, v5, v2}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v9}, LR3/v$b;->b()Z

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    const-wide/high16 v10, -0x8000000000000000L

    .line 40
    .line 41
    const/4 v7, -0x1

    .line 42
    iget-object v12, v9, LR3/v$b;->a:Ljava/lang/Object;

    .line 43
    .line 44
    iget-boolean v13, v8, LI3/e0;->h:Z

    .line 45
    .line 46
    if-eqz v5, :cond_8

    .line 47
    .line 48
    iget-object v5, v2, Lz3/M$b;->g:Lz3/a;

    .line 49
    .line 50
    move-wide v14, v3

    .line 51
    iget v3, v9, LR3/v$b;->b:I

    .line 52
    .line 53
    invoke-virtual {v5, v3}, Lz3/a;->a(I)Lz3/a$a;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iget v4, v4, Lz3/a$a;->b:I

    .line 58
    .line 59
    if-ne v4, v7, :cond_1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    iget-object v5, v2, Lz3/M$b;->g:Lz3/a;

    .line 63
    .line 64
    invoke-virtual {v5, v3}, Lz3/a;->a(I)Lz3/a$a;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    iget v6, v9, LR3/v$b;->c:I

    .line 69
    .line 70
    invoke-virtual {v5, v6}, Lz3/a$a;->a(I)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-ge v5, v4, :cond_2

    .line 75
    .line 76
    iget-object v2, v9, LR3/v$b;->a:Ljava/lang/Object;

    .line 77
    .line 78
    move v4, v5

    .line 79
    iget-wide v5, v8, LI3/e0;->d:J

    .line 80
    .line 81
    iget-wide v7, v9, LR3/v$b;->d:J

    .line 82
    .line 83
    move v9, v13

    .line 84
    invoke-virtual/range {v0 .. v9}, Landroidx/media3/exoplayer/g;->f(Lz3/M;Ljava/lang/Object;IIJJZ)LI3/e0;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    return-object v0

    .line 89
    :cond_2
    move-wide/from16 v16, v10

    .line 90
    .line 91
    move v11, v13

    .line 92
    move-object v13, v0

    .line 93
    iget-wide v3, v8, LI3/e0;->d:J

    .line 94
    .line 95
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    cmp-long v0, v3, v5

    .line 101
    .line 102
    if-nez v0, :cond_6

    .line 103
    .line 104
    iget v0, v2, Lz3/M$b;->c:I

    .line 105
    .line 106
    iget-wide v3, v2, Lz3/M$b;->d:J

    .line 107
    .line 108
    cmp-long v3, v3, v5

    .line 109
    .line 110
    if-eqz v3, :cond_3

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_3
    iget-object v3, v13, Landroidx/media3/exoplayer/g;->b:Lz3/M$d;

    .line 114
    .line 115
    invoke-virtual {v1, v0, v3}, Lz3/M;->n(ILz3/M$d;)V

    .line 116
    .line 117
    .line 118
    iget-boolean v0, v3, Lz3/M$d;->j:Z

    .line 119
    .line 120
    if-eqz v0, :cond_4

    .line 121
    .line 122
    iget-boolean v0, v3, Lz3/M$d;->l:Z

    .line 123
    .line 124
    if-nez v0, :cond_4

    .line 125
    .line 126
    const-wide/16 v3, 0x0

    .line 127
    .line 128
    invoke-static {v3, v4, v14, v15}, Ljava/lang/Math;->max(JJ)J

    .line 129
    .line 130
    .line 131
    move-result-wide v5

    .line 132
    :cond_4
    :goto_0
    move-wide v6, v5

    .line 133
    iget v3, v2, Lz3/M$b;->c:I

    .line 134
    .line 135
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    iget-object v1, v13, Landroidx/media3/exoplayer/g;->b:Lz3/M$d;

    .line 141
    .line 142
    move-object/from16 v0, p1

    .line 143
    .line 144
    invoke-virtual/range {v0 .. v7}, Lz3/M;->j(Lz3/M$d;Lz3/M$b;IJJ)Landroid/util/Pair;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    if-nez v1, :cond_5

    .line 149
    .line 150
    :goto_1
    const/4 v0, 0x0

    .line 151
    return-object v0

    .line 152
    :cond_5
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v1, Ljava/lang/Long;

    .line 155
    .line 156
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 157
    .line 158
    .line 159
    move-result-wide v3

    .line 160
    move-wide v5, v6

    .line 161
    goto :goto_2

    .line 162
    :cond_6
    move-object v0, v1

    .line 163
    :goto_2
    invoke-virtual {v0, v12, v2}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 164
    .line 165
    .line 166
    iget v1, v9, LR3/v$b;->b:I

    .line 167
    .line 168
    invoke-virtual {v2, v1}, Lz3/M$b;->d(I)J

    .line 169
    .line 170
    .line 171
    move-result-wide v14

    .line 172
    cmp-long v7, v14, v16

    .line 173
    .line 174
    if-nez v7, :cond_7

    .line 175
    .line 176
    iget-wide v1, v2, Lz3/M$b;->d:J

    .line 177
    .line 178
    goto :goto_3

    .line 179
    :cond_7
    iget-object v2, v2, Lz3/M$b;->g:Lz3/a;

    .line 180
    .line 181
    invoke-virtual {v2, v1}, Lz3/a;->a(I)Lz3/a$a;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    iget-wide v1, v1, Lz3/a$a;->j:J

    .line 186
    .line 187
    add-long/2addr v1, v14

    .line 188
    :goto_3
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 189
    .line 190
    .line 191
    move-result-wide v3

    .line 192
    iget-object v2, v9, LR3/v$b;->a:Ljava/lang/Object;

    .line 193
    .line 194
    iget-wide v7, v8, LI3/e0;->d:J

    .line 195
    .line 196
    iget-wide v9, v9, LR3/v$b;->d:J

    .line 197
    .line 198
    move-object v1, v0

    .line 199
    move-object v0, v13

    .line 200
    invoke-virtual/range {v0 .. v11}, Landroidx/media3/exoplayer/g;->g(Lz3/M;Ljava/lang/Object;JJJJZ)LI3/e0;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    return-object v0

    .line 205
    :cond_8
    move-wide v14, v3

    .line 206
    move-wide/from16 v16, v10

    .line 207
    .line 208
    move v11, v13

    .line 209
    iget v3, v9, LR3/v$b;->e:I

    .line 210
    .line 211
    if-eq v3, v7, :cond_9

    .line 212
    .line 213
    invoke-virtual {v2, v3}, Lz3/M$b;->g(I)Z

    .line 214
    .line 215
    .line 216
    move-result v4

    .line 217
    if-eqz v4, :cond_9

    .line 218
    .line 219
    invoke-virtual {v0, v1, v6, v14, v15}, Landroidx/media3/exoplayer/g;->c(Lz3/M;LI3/d0;J)LI3/e0;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    return-object v0

    .line 224
    :cond_9
    invoke-virtual {v2, v3}, Lz3/M$b;->f(I)I

    .line 225
    .line 226
    .line 227
    move-result v4

    .line 228
    invoke-virtual {v2, v3}, Lz3/M$b;->h(I)Z

    .line 229
    .line 230
    .line 231
    move-result v5

    .line 232
    if-eqz v5, :cond_a

    .line 233
    .line 234
    invoke-virtual {v2, v3, v4}, Lz3/M$b;->e(II)I

    .line 235
    .line 236
    .line 237
    move-result v5

    .line 238
    const/4 v6, 0x3

    .line 239
    if-ne v5, v6, :cond_a

    .line 240
    .line 241
    const/4 v5, 0x1

    .line 242
    goto :goto_4

    .line 243
    :cond_a
    const/4 v5, 0x0

    .line 244
    :goto_4
    iget-object v6, v2, Lz3/M$b;->g:Lz3/a;

    .line 245
    .line 246
    invoke-virtual {v6, v3}, Lz3/a;->a(I)Lz3/a$a;

    .line 247
    .line 248
    .line 249
    move-result-object v6

    .line 250
    iget v6, v6, Lz3/a$a;->b:I

    .line 251
    .line 252
    if-eq v4, v6, :cond_c

    .line 253
    .line 254
    if-eqz v5, :cond_b

    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_b
    iget-wide v5, v8, LI3/e0;->f:J

    .line 258
    .line 259
    iget-wide v7, v9, LR3/v$b;->d:J

    .line 260
    .line 261
    iget-object v2, v9, LR3/v$b;->a:Ljava/lang/Object;

    .line 262
    .line 263
    iget v3, v9, LR3/v$b;->e:I

    .line 264
    .line 265
    move v9, v11

    .line 266
    invoke-virtual/range {v0 .. v9}, Landroidx/media3/exoplayer/g;->f(Lz3/M;Ljava/lang/Object;IIJJZ)LI3/e0;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    return-object v0

    .line 271
    :cond_c
    :goto_5
    invoke-virtual {v1, v12, v2}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v2, v3}, Lz3/M$b;->d(I)J

    .line 275
    .line 276
    .line 277
    move-result-wide v4

    .line 278
    cmp-long v0, v4, v16

    .line 279
    .line 280
    if-nez v0, :cond_d

    .line 281
    .line 282
    iget-wide v2, v2, Lz3/M$b;->d:J

    .line 283
    .line 284
    :goto_6
    move-wide v3, v2

    .line 285
    goto :goto_7

    .line 286
    :cond_d
    iget-object v0, v2, Lz3/M$b;->g:Lz3/a;

    .line 287
    .line 288
    invoke-virtual {v0, v3}, Lz3/a;->a(I)Lz3/a$a;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    iget-wide v2, v0, Lz3/a$a;->j:J

    .line 293
    .line 294
    add-long/2addr v2, v4

    .line 295
    goto :goto_6

    .line 296
    :goto_7
    iget-wide v5, v9, LR3/v$b;->d:J

    .line 297
    .line 298
    const/4 v11, 0x0

    .line 299
    iget-object v2, v9, LR3/v$b;->a:Ljava/lang/Object;

    .line 300
    .line 301
    move-wide v9, v5

    .line 302
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    iget-wide v7, v8, LI3/e0;->f:J

    .line 308
    .line 309
    move-object/from16 v0, p0

    .line 310
    .line 311
    invoke-virtual/range {v0 .. v11}, Landroidx/media3/exoplayer/g;->g(Lz3/M;Ljava/lang/Object;JJJJZ)LI3/e0;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    return-object v0
.end method

.method public final e(Lz3/M;LR3/v$b;JJJ)LI3/e0;
    .locals 12

    .line 1
    iget-object v1, p2, LR3/v$b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v2, p0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 4
    .line 5
    invoke-virtual {p1, v1, v2}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2}, LR3/v$b;->b()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-wide v9, p2, LR3/v$b;->d:J

    .line 15
    .line 16
    const/4 v11, 0x0

    .line 17
    iget-object v4, p2, LR3/v$b;->a:Ljava/lang/Object;

    .line 18
    .line 19
    iget v5, p2, LR3/v$b;->b:I

    .line 20
    .line 21
    iget v6, p2, LR3/v$b;->c:I

    .line 22
    .line 23
    move-object v2, p0

    .line 24
    move-object v3, p1

    .line 25
    move-wide v7, p3

    .line 26
    invoke-virtual/range {v2 .. v11}, Landroidx/media3/exoplayer/g;->f(Lz3/M;Ljava/lang/Object;IIJJZ)LI3/e0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_0
    iget-wide v9, p2, LR3/v$b;->d:J

    .line 32
    .line 33
    const/4 v11, 0x0

    .line 34
    iget-object v2, p2, LR3/v$b;->a:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v0, p0

    .line 37
    move-object v1, p1

    .line 38
    move-wide v7, p3

    .line 39
    move-wide/from16 v3, p5

    .line 40
    .line 41
    move-wide/from16 v5, p7

    .line 42
    .line 43
    invoke-virtual/range {v0 .. v11}, Landroidx/media3/exoplayer/g;->g(Lz3/M;Ljava/lang/Object;JJJJZ)LI3/e0;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

.method public final f(Lz3/M;Ljava/lang/Object;IIJJZ)LI3/e0;
    .locals 17

    .line 1
    new-instance v0, LR3/v$b;

    .line 2
    .line 3
    const/4 v6, -0x1

    .line 4
    move-object/from16 v1, p2

    .line 5
    .line 6
    move/from16 v2, p3

    .line 7
    .line 8
    move/from16 v3, p4

    .line 9
    .line 10
    move-wide/from16 v4, p7

    .line 11
    .line 12
    invoke-direct/range {v0 .. v6}, LR3/v$b;-><init>(Ljava/lang/Object;IIJI)V

    .line 13
    .line 14
    .line 15
    move-object/from16 v1, p0

    .line 16
    .line 17
    iget-object v1, v1, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 18
    .line 19
    move-object/from16 v4, p1

    .line 20
    .line 21
    move-object/from16 v5, p2

    .line 22
    .line 23
    invoke-virtual {v4, v5, v1}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v4, v2, v3}, Lz3/M$b;->a(II)J

    .line 28
    .line 29
    .line 30
    move-result-wide v10

    .line 31
    invoke-virtual {v1, v2}, Lz3/M$b;->f(I)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    const-wide/16 v5, 0x0

    .line 36
    .line 37
    if-ne v3, v4, :cond_0

    .line 38
    .line 39
    iget-object v3, v1, Lz3/M$b;->g:Lz3/a;

    .line 40
    .line 41
    iget-wide v3, v3, Lz3/a;->b:J

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move-wide v3, v5

    .line 45
    :goto_0
    invoke-virtual {v1, v2}, Lz3/M$b;->h(I)Z

    .line 46
    .line 47
    .line 48
    move-result v13

    .line 49
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    cmp-long v1, v10, v1

    .line 55
    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    cmp-long v1, v3, v10

    .line 59
    .line 60
    if-ltz v1, :cond_1

    .line 61
    .line 62
    const-wide/16 v1, 0x1

    .line 63
    .line 64
    sub-long v1, v10, v1

    .line 65
    .line 66
    invoke-static {v5, v6, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 67
    .line 68
    .line 69
    move-result-wide v3

    .line 70
    :cond_1
    move-object v1, v0

    .line 71
    move-wide v2, v3

    .line 72
    new-instance v0, LI3/e0;

    .line 73
    .line 74
    const/4 v15, 0x0

    .line 75
    const/16 v16, 0x0

    .line 76
    .line 77
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    const/4 v14, 0x0

    .line 88
    move-wide/from16 v6, p5

    .line 89
    .line 90
    move/from16 v12, p9

    .line 91
    .line 92
    invoke-direct/range {v0 .. v16}, LI3/e0;-><init>(LR3/v$b;JJJJJZZZZZ)V

    .line 93
    .line 94
    .line 95
    return-object v0
.end method

.method public final g(Lz3/M;Ljava/lang/Object;JJJJZ)LI3/e0;
    .locals 28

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
    move-wide/from16 v3, p3

    .line 8
    .line 9
    iget-object v5, v0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 10
    .line 11
    invoke-virtual {v1, v2, v5}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v5, v3, v4}, Lz3/M$b;->b(J)I

    .line 15
    .line 16
    .line 17
    move-result v6

    .line 18
    const/4 v7, 0x1

    .line 19
    const/4 v8, 0x0

    .line 20
    const/4 v9, -0x1

    .line 21
    if-ne v6, v9, :cond_0

    .line 22
    .line 23
    iget-object v10, v5, Lz3/M$b;->g:Lz3/a;

    .line 24
    .line 25
    iget v11, v10, Lz3/a;->a:I

    .line 26
    .line 27
    if-lez v11, :cond_4

    .line 28
    .line 29
    iget v10, v10, Lz3/a;->d:I

    .line 30
    .line 31
    invoke-virtual {v5, v10}, Lz3/M$b;->h(I)Z

    .line 32
    .line 33
    .line 34
    move-result v10

    .line 35
    if-eqz v10, :cond_4

    .line 36
    .line 37
    move v10, v7

    .line 38
    goto :goto_2

    .line 39
    :cond_0
    invoke-virtual {v5, v6}, Lz3/M$b;->h(I)Z

    .line 40
    .line 41
    .line 42
    move-result v10

    .line 43
    if-eqz v10, :cond_4

    .line 44
    .line 45
    invoke-virtual {v5, v6}, Lz3/M$b;->d(I)J

    .line 46
    .line 47
    .line 48
    move-result-wide v10

    .line 49
    iget-wide v12, v5, Lz3/M$b;->d:J

    .line 50
    .line 51
    cmp-long v10, v10, v12

    .line 52
    .line 53
    if-nez v10, :cond_4

    .line 54
    .line 55
    iget-object v10, v5, Lz3/M$b;->g:Lz3/a;

    .line 56
    .line 57
    invoke-virtual {v10, v6}, Lz3/a;->a(I)Lz3/a$a;

    .line 58
    .line 59
    .line 60
    move-result-object v10

    .line 61
    iget v11, v10, Lz3/a$a;->b:I

    .line 62
    .line 63
    if-ne v11, v9, :cond_1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    move v12, v8

    .line 67
    :goto_0
    if-ge v12, v11, :cond_3

    .line 68
    .line 69
    iget-object v13, v10, Lz3/a$a;->f:[I

    .line 70
    .line 71
    aget v13, v13, v12

    .line 72
    .line 73
    if-eqz v13, :cond_4

    .line 74
    .line 75
    if-ne v13, v7, :cond_2

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    add-int/lit8 v12, v12, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    move v10, v7

    .line 82
    move v6, v9

    .line 83
    goto :goto_2

    .line 84
    :cond_4
    :goto_1
    move v10, v8

    .line 85
    :goto_2
    new-instance v12, LR3/v$b;

    .line 86
    .line 87
    move-wide/from16 v13, p9

    .line 88
    .line 89
    invoke-direct {v12, v2, v13, v14, v6}, LR3/v$b;-><init>(Ljava/lang/Object;JI)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v12}, LR3/v$b;->b()Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-nez v2, :cond_5

    .line 97
    .line 98
    if-ne v6, v9, :cond_5

    .line 99
    .line 100
    move v2, v7

    .line 101
    goto :goto_3

    .line 102
    :cond_5
    move v2, v8

    .line 103
    :goto_3
    invoke-virtual {v0, v1, v12}, Landroidx/media3/exoplayer/g;->k(Lz3/M;LR3/v$b;)Z

    .line 104
    .line 105
    .line 106
    move-result v26

    .line 107
    invoke-virtual {v0, v1, v12, v2}, Landroidx/media3/exoplayer/g;->j(Lz3/M;LR3/v$b;Z)Z

    .line 108
    .line 109
    .line 110
    move-result v27

    .line 111
    if-eq v6, v9, :cond_6

    .line 112
    .line 113
    invoke-virtual {v5, v6}, Lz3/M$b;->h(I)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_6

    .line 118
    .line 119
    invoke-virtual {v5, v6}, Lz3/M$b;->g(I)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-nez v0, :cond_6

    .line 124
    .line 125
    move/from16 v24, v7

    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_6
    move/from16 v24, v8

    .line 129
    .line 130
    :goto_4
    if-eq v6, v9, :cond_7

    .line 131
    .line 132
    invoke-virtual {v5, v6}, Lz3/M$b;->g(I)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_7

    .line 137
    .line 138
    invoke-virtual {v5, v6}, Lz3/M$b;->h(I)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_7

    .line 143
    .line 144
    move v0, v7

    .line 145
    goto :goto_5

    .line 146
    :cond_7
    move v0, v8

    .line 147
    :goto_5
    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    if-eq v6, v9, :cond_8

    .line 153
    .line 154
    if-nez v0, :cond_8

    .line 155
    .line 156
    invoke-virtual {v5, v6}, Lz3/M$b;->d(I)J

    .line 157
    .line 158
    .line 159
    move-result-wide v0

    .line 160
    :goto_6
    move-wide/from16 v19, v0

    .line 161
    .line 162
    goto :goto_7

    .line 163
    :cond_8
    if-eqz v10, :cond_9

    .line 164
    .line 165
    iget-wide v0, v5, Lz3/M$b;->d:J

    .line 166
    .line 167
    goto :goto_6

    .line 168
    :cond_9
    move-wide/from16 v19, v13

    .line 169
    .line 170
    :goto_7
    cmp-long v0, v19, v13

    .line 171
    .line 172
    if-eqz v0, :cond_b

    .line 173
    .line 174
    const-wide/high16 v0, -0x8000000000000000L

    .line 175
    .line 176
    cmp-long v0, v19, v0

    .line 177
    .line 178
    if-nez v0, :cond_a

    .line 179
    .line 180
    goto :goto_8

    .line 181
    :cond_a
    move-wide/from16 v21, v19

    .line 182
    .line 183
    goto :goto_9

    .line 184
    :cond_b
    :goto_8
    iget-wide v0, v5, Lz3/M$b;->d:J

    .line 185
    .line 186
    move-wide/from16 v21, v0

    .line 187
    .line 188
    :goto_9
    cmp-long v0, v21, v13

    .line 189
    .line 190
    if-eqz v0, :cond_e

    .line 191
    .line 192
    cmp-long v0, v3, v21

    .line 193
    .line 194
    if-ltz v0, :cond_e

    .line 195
    .line 196
    if-nez v27, :cond_d

    .line 197
    .line 198
    if-nez v10, :cond_c

    .line 199
    .line 200
    goto :goto_a

    .line 201
    :cond_c
    move v7, v8

    .line 202
    :cond_d
    :goto_a
    int-to-long v0, v7

    .line 203
    sub-long v0, v21, v0

    .line 204
    .line 205
    const-wide/16 v3, 0x0

    .line 206
    .line 207
    invoke-static {v3, v4, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 208
    .line 209
    .line 210
    move-result-wide v0

    .line 211
    move-wide v13, v0

    .line 212
    goto :goto_b

    .line 213
    :cond_e
    move-wide v13, v3

    .line 214
    :goto_b
    new-instance v11, LI3/e0;

    .line 215
    .line 216
    move-wide/from16 v15, p5

    .line 217
    .line 218
    move-wide/from16 v17, p7

    .line 219
    .line 220
    move/from16 v23, p11

    .line 221
    .line 222
    move/from16 v25, v2

    .line 223
    .line 224
    invoke-direct/range {v11 .. v27}, LI3/e0;-><init>(LR3/v$b;JJJJJZZZZZ)V

    .line 225
    .line 226
    .line 227
    return-object v11
.end method

.method public final h()LI3/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i(Lz3/M;LI3/e0;)LI3/e0;
    .locals 21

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
    iget-object v3, v2, LI3/e0;->a:LR3/v$b;

    .line 8
    .line 9
    invoke-virtual {v3}, LR3/v$b;->b()Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x1

    .line 15
    const/4 v7, -0x1

    .line 16
    iget v8, v3, LR3/v$b;->e:I

    .line 17
    .line 18
    if-nez v4, :cond_0

    .line 19
    .line 20
    if-ne v8, v7, :cond_0

    .line 21
    .line 22
    move v14, v6

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v14, v5

    .line 25
    :goto_0
    invoke-virtual {v0, v1, v3}, Landroidx/media3/exoplayer/g;->k(Lz3/M;LR3/v$b;)Z

    .line 26
    .line 27
    .line 28
    move-result v15

    .line 29
    invoke-virtual {v0, v1, v3, v14}, Landroidx/media3/exoplayer/g;->j(Lz3/M;LR3/v$b;Z)Z

    .line 30
    .line 31
    .line 32
    move-result v16

    .line 33
    iget-object v4, v3, LR3/v$b;->a:Ljava/lang/Object;

    .line 34
    .line 35
    iget-object v0, v0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 36
    .line 37
    invoke-virtual {v1, v4, v0}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3}, LR3/v$b;->b()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    if-nez v1, :cond_2

    .line 50
    .line 51
    if-ne v8, v7, :cond_1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    invoke-virtual {v0, v8}, Lz3/M$b;->d(I)J

    .line 55
    .line 56
    .line 57
    move-result-wide v11

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    :goto_1
    move-wide v11, v9

    .line 60
    :goto_2
    invoke-virtual {v3}, LR3/v$b;->b()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    iget v4, v3, LR3/v$b;->b:I

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    iget v1, v3, LR3/v$b;->c:I

    .line 69
    .line 70
    invoke-virtual {v0, v4, v1}, Lz3/M$b;->a(II)J

    .line 71
    .line 72
    .line 73
    move-result-wide v9

    .line 74
    goto :goto_4

    .line 75
    :cond_3
    cmp-long v1, v11, v9

    .line 76
    .line 77
    if-eqz v1, :cond_5

    .line 78
    .line 79
    const-wide/high16 v9, -0x8000000000000000L

    .line 80
    .line 81
    cmp-long v1, v11, v9

    .line 82
    .line 83
    if-nez v1, :cond_4

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_4
    move-wide v9, v11

    .line 87
    goto :goto_4

    .line 88
    :cond_5
    :goto_3
    iget-wide v9, v0, Lz3/M$b;->d:J

    .line 89
    .line 90
    :goto_4
    invoke-virtual {v3}, LR3/v$b;->b()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_7

    .line 95
    .line 96
    invoke-virtual {v0, v4}, Lz3/M$b;->h(I)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    :cond_6
    move v13, v5

    .line 101
    goto :goto_5

    .line 102
    :cond_7
    if-eq v8, v7, :cond_6

    .line 103
    .line 104
    invoke-virtual {v0, v8}, Lz3/M$b;->h(I)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_6

    .line 109
    .line 110
    move v13, v6

    .line 111
    :goto_5
    new-instance v0, LI3/e0;

    .line 112
    .line 113
    iget-wide v4, v2, LI3/e0;->b:J

    .line 114
    .line 115
    move-wide v6, v4

    .line 116
    iget-wide v4, v2, LI3/e0;->c:J

    .line 117
    .line 118
    move-wide/from16 v17, v6

    .line 119
    .line 120
    iget-wide v6, v2, LI3/e0;->d:J

    .line 121
    .line 122
    iget-boolean v1, v2, LI3/e0;->g:Z

    .line 123
    .line 124
    move-wide/from16 v19, v11

    .line 125
    .line 126
    move-wide v10, v9

    .line 127
    move-wide/from16 v8, v19

    .line 128
    .line 129
    move v12, v1

    .line 130
    move-object v1, v3

    .line 131
    move-wide/from16 v2, v17

    .line 132
    .line 133
    invoke-direct/range {v0 .. v16}, LI3/e0;-><init>(LR3/v$b;JJJJJZZZZZ)V

    .line 134
    .line 135
    .line 136
    return-object v0
.end method

.method public final j(Lz3/M;LR3/v$b;Z)Z
    .locals 7

    .line 1
    iget-object p2, p2, LR3/v$b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 8
    .line 9
    const/4 v6, 0x0

    .line 10
    invoke-virtual {p1, v1, p2, v6}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iget p2, p2, Lz3/M$b;->c:I

    .line 15
    .line 16
    const-wide/16 v2, 0x0

    .line 17
    .line 18
    iget-object v0, p0, Landroidx/media3/exoplayer/g;->b:Lz3/M$d;

    .line 19
    .line 20
    invoke-virtual {p1, p2, v0, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    iget-boolean p2, p2, Lz3/M$d;->j:Z

    .line 25
    .line 26
    if-nez p2, :cond_0

    .line 27
    .line 28
    iget v4, p0, Landroidx/media3/exoplayer/g;->g:I

    .line 29
    .line 30
    iget-boolean v5, p0, Landroidx/media3/exoplayer/g;->h:Z

    .line 31
    .line 32
    iget-object v2, p0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 33
    .line 34
    iget-object v3, p0, Landroidx/media3/exoplayer/g;->b:Lz3/M$d;

    .line 35
    .line 36
    move-object v0, p1

    .line 37
    invoke-virtual/range {v0 .. v5}, Lz3/M;->d(ILz3/M$b;Lz3/M$d;IZ)I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    const/4 p1, -0x1

    .line 42
    if-ne p0, p1, :cond_0

    .line 43
    .line 44
    if-eqz p3, :cond_0

    .line 45
    .line 46
    const/4 p0, 0x1

    .line 47
    return p0

    .line 48
    :cond_0
    return v6
.end method

.method public final k(Lz3/M;LR3/v$b;)Z
    .locals 5

    .line 1
    invoke-virtual {p2}, LR3/v$b;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p2, LR3/v$b;->e:I

    .line 10
    .line 11
    const/4 v3, -0x1

    .line 12
    if-ne v0, v3, :cond_0

    .line 13
    .line 14
    move v0, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v0, v1

    .line 17
    :goto_0
    if-nez v0, :cond_1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    iget-object p2, p2, LR3/v$b;->a:Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 23
    .line 24
    invoke-virtual {p1, p2, v0}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget v0, v0, Lz3/M$b;->c:I

    .line 29
    .line 30
    invoke-virtual {p1, p2}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    const-wide/16 v3, 0x0

    .line 35
    .line 36
    iget-object p0, p0, Landroidx/media3/exoplayer/g;->b:Lz3/M$d;

    .line 37
    .line 38
    invoke-virtual {p1, v0, p0, v3, v4}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    iget p0, p0, Lz3/M$d;->p:I

    .line 43
    .line 44
    if-ne p0, p2, :cond_2

    .line 45
    .line 46
    return v2

    .line 47
    :cond_2
    :goto_1
    return v1
.end method

.method public final l()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g;->n:LI3/d0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LI3/d0;->h()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Landroidx/media3/exoplayer/g;->n:LI3/d0;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-ge v0, v1, :cond_2

    .line 23
    .line 24
    iget-object v1, p0, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, LI3/d0;

    .line 31
    .line 32
    invoke-virtual {v1}, LI3/d0;->h()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_1

    .line 37
    .line 38
    iput-object v1, p0, Landroidx/media3/exoplayer/g;->n:LI3/d0;

    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    :goto_1
    return-void
.end method

.method public final m()V
    .locals 3

    .line 1
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 2
    .line 3
    new-instance v0, LUf/E$a;

    .line 4
    .line 5
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 9
    .line 10
    :goto_0
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v2, v1, LI3/d0;->g:LI3/e0;

    .line 13
    .line 14
    iget-object v2, v2, LI3/e0;->a:LR3/v$b;

    .line 15
    .line 16
    invoke-virtual {v0, v2}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, v1, LI3/d0;->m:LI3/d0;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 23
    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    iget-object v1, v1, LI3/d0;->g:LI3/e0;

    .line 29
    .line 30
    iget-object v1, v1, LI3/e0;->a:LR3/v$b;

    .line 31
    .line 32
    :goto_1
    new-instance v2, LI3/f0;

    .line 33
    .line 34
    invoke-direct {v2, p0, v0, v1}, LI3/f0;-><init>(Landroidx/media3/exoplayer/g;LUf/E$a;LR3/v$b;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Landroidx/media3/exoplayer/g;->d:LC3/t;

    .line 38
    .line 39
    invoke-interface {p0, v2}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final n(J)V
    .locals 3

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LI3/d0;->m:LI3/d0;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 13
    .line 14
    .line 15
    iget-boolean v0, p0, LI3/d0;->e:Z

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, LI3/d0;->a:Ljava/lang/Object;

    .line 20
    .line 21
    iget-wide v1, p0, LI3/d0;->p:J

    .line 22
    .line 23
    sub-long/2addr p1, v1

    .line 24
    invoke-interface {v0, p1, p2}, LR3/K;->reevaluateBuffer(J)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final o(Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, LI3/d0;

    .line 17
    .line 18
    invoke-virtual {v1}, LI3/d0;->i()V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    iput-object p1, p0, Landroidx/media3/exoplayer/g;->n:LI3/d0;

    .line 28
    .line 29
    invoke-virtual {p0}, Landroidx/media3/exoplayer/g;->l()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final p(LI3/d0;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 15
    .line 16
    :goto_0
    iget-object p1, p1, LI3/d0;->m:LI3/d0;

    .line 17
    .line 18
    if-eqz p1, :cond_3

    .line 19
    .line 20
    iget-object v0, p0, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 21
    .line 22
    if-ne p1, v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 25
    .line 26
    iput-object v0, p0, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 27
    .line 28
    iput-object v0, p0, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 29
    .line 30
    const/4 v1, 0x3

    .line 31
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 32
    .line 33
    if-ne p1, v0, :cond_2

    .line 34
    .line 35
    iget-object v0, p0, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 36
    .line 37
    iput-object v0, p0, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 38
    .line 39
    or-int/lit8 v0, v1, 0x2

    .line 40
    .line 41
    move v1, v0

    .line 42
    :cond_2
    invoke-virtual {p1}, LI3/d0;->i()V

    .line 43
    .line 44
    .line 45
    iget v0, p0, Landroidx/media3/exoplayer/g;->o:I

    .line 46
    .line 47
    add-int/lit8 v0, v0, -0x1

    .line 48
    .line 49
    iput v0, p0, Landroidx/media3/exoplayer/g;->o:I

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    iget-object p1, p0, Landroidx/media3/exoplayer/g;->m:LI3/d0;

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    iget-object v0, p1, LI3/d0;->m:LI3/d0;

    .line 58
    .line 59
    if-nez v0, :cond_4

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    invoke-virtual {p1}, LI3/d0;->b()V

    .line 63
    .line 64
    .line 65
    const/4 v0, 0x0

    .line 66
    iput-object v0, p1, LI3/d0;->m:LI3/d0;

    .line 67
    .line 68
    invoke-virtual {p1}, LI3/d0;->c()V

    .line 69
    .line 70
    .line 71
    :goto_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/g;->m()V

    .line 72
    .line 73
    .line 74
    return v1
.end method

.method public final r(Lz3/M;Ljava/lang/Object;J)LR3/v$b;
    .locals 14

    .line 1
    move-object/from16 v1, p2

    .line 2
    .line 3
    iget-object v2, p0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 4
    .line 5
    invoke-virtual {p1, v1, v2}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    iget v3, v3, Lz3/M$b;->c:I

    .line 10
    .line 11
    iget-object v4, p0, Landroidx/media3/exoplayer/g;->p:Ljava/lang/Object;

    .line 12
    .line 13
    const/4 v5, -0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1, v4}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-eq v4, v5, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1, v4, v2, v6}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget v4, v4, Lz3/M$b;->c:I

    .line 28
    .line 29
    if-ne v4, v3, :cond_0

    .line 30
    .line 31
    iget-wide v3, p0, Landroidx/media3/exoplayer/g;->q:J

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_0
    iget-object v4, p0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 35
    .line 36
    :goto_0
    if-eqz v4, :cond_2

    .line 37
    .line 38
    iget-object v7, v4, LI3/d0;->b:Ljava/lang/Object;

    .line 39
    .line 40
    invoke-virtual {v7, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    if-eqz v7, :cond_1

    .line 45
    .line 46
    iget-object v3, v4, LI3/d0;->g:LI3/e0;

    .line 47
    .line 48
    iget-object v3, v3, LI3/e0;->a:LR3/v$b;

    .line 49
    .line 50
    iget-wide v3, v3, LR3/v$b;->d:J

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_1
    iget-object v4, v4, LI3/d0;->m:LI3/d0;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    iget-object v4, p0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 57
    .line 58
    :goto_1
    if-eqz v4, :cond_4

    .line 59
    .line 60
    iget-object v7, v4, LI3/d0;->b:Ljava/lang/Object;

    .line 61
    .line 62
    invoke-virtual {p1, v7}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    if-eq v7, v5, :cond_3

    .line 67
    .line 68
    invoke-virtual {p1, v7, v2, v6}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    iget v7, v7, Lz3/M$b;->c:I

    .line 73
    .line 74
    if-ne v7, v3, :cond_3

    .line 75
    .line 76
    iget-object v3, v4, LI3/d0;->g:LI3/e0;

    .line 77
    .line 78
    iget-object v3, v3, LI3/e0;->a:LR3/v$b;

    .line 79
    .line 80
    iget-wide v3, v3, LR3/v$b;->d:J

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_3
    iget-object v4, v4, LI3/d0;->m:LI3/d0;

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/g;->s(Ljava/lang/Object;)J

    .line 87
    .line 88
    .line 89
    move-result-wide v3

    .line 90
    const-wide/16 v7, -0x1

    .line 91
    .line 92
    cmp-long v7, v3, v7

    .line 93
    .line 94
    if-eqz v7, :cond_5

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_5
    iget-wide v3, p0, Landroidx/media3/exoplayer/g;->f:J

    .line 98
    .line 99
    const-wide/16 v7, 0x1

    .line 100
    .line 101
    add-long/2addr v7, v3

    .line 102
    iput-wide v7, p0, Landroidx/media3/exoplayer/g;->f:J

    .line 103
    .line 104
    iget-object v7, p0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 105
    .line 106
    if-nez v7, :cond_6

    .line 107
    .line 108
    iput-object v1, p0, Landroidx/media3/exoplayer/g;->p:Ljava/lang/Object;

    .line 109
    .line 110
    iput-wide v3, p0, Landroidx/media3/exoplayer/g;->q:J

    .line 111
    .line 112
    :cond_6
    :goto_2
    invoke-virtual {p1, v1, v2}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 113
    .line 114
    .line 115
    iget v7, v2, Lz3/M$b;->c:I

    .line 116
    .line 117
    iget-object v8, p0, Landroidx/media3/exoplayer/g;->b:Lz3/M$d;

    .line 118
    .line 119
    invoke-virtual {p1, v7, v8}, Lz3/M;->n(ILz3/M$d;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual/range {p1 .. p2}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    move v9, v6

    .line 127
    :goto_3
    iget v10, v8, Lz3/M$d;->o:I

    .line 128
    .line 129
    if-lt v7, v10, :cond_a

    .line 130
    .line 131
    const/4 v10, 0x1

    .line 132
    invoke-virtual {p1, v7, v2, v10}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 133
    .line 134
    .line 135
    iget-object v11, v2, Lz3/M$b;->g:Lz3/a;

    .line 136
    .line 137
    iget v11, v11, Lz3/a;->a:I

    .line 138
    .line 139
    if-lez v11, :cond_7

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_7
    move v10, v6

    .line 143
    :goto_4
    or-int/2addr v9, v10

    .line 144
    iget-wide v11, v2, Lz3/M$b;->d:J

    .line 145
    .line 146
    invoke-virtual {v2, v11, v12}, Lz3/M$b;->c(J)I

    .line 147
    .line 148
    .line 149
    move-result v11

    .line 150
    if-eq v11, v5, :cond_8

    .line 151
    .line 152
    iget-object v1, v2, Lz3/M$b;->b:Ljava/lang/Object;

    .line 153
    .line 154
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    :cond_8
    if-eqz v9, :cond_9

    .line 158
    .line 159
    if-eqz v10, :cond_a

    .line 160
    .line 161
    iget-wide v10, v2, Lz3/M$b;->d:J

    .line 162
    .line 163
    const-wide/16 v12, 0x0

    .line 164
    .line 165
    cmp-long v10, v10, v12

    .line 166
    .line 167
    if-eqz v10, :cond_9

    .line 168
    .line 169
    goto :goto_5

    .line 170
    :cond_9
    add-int/lit8 v7, v7, -0x1

    .line 171
    .line 172
    goto :goto_3

    .line 173
    :cond_a
    :goto_5
    iget-object v6, p0, Landroidx/media3/exoplayer/g;->b:Lz3/M$d;

    .line 174
    .line 175
    iget-object v7, p0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 176
    .line 177
    move-object v0, p1

    .line 178
    move-wide v4, v3

    .line 179
    move-wide/from16 v2, p3

    .line 180
    .line 181
    invoke-static/range {v0 .. v7}, Landroidx/media3/exoplayer/g;->q(Lz3/M;Ljava/lang/Object;JJLz3/M$d;Lz3/M$b;)LR3/v$b;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    return-object p0
.end method

.method public final s(Ljava/lang/Object;)J
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/g;->r:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, LI3/d0;

    .line 17
    .line 18
    iget-object v2, v1, LI3/d0;->b:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    iget-object p0, v1, LI3/d0;->g:LI3/e0;

    .line 27
    .line 28
    iget-object p0, p0, LI3/e0;->a:LR3/v$b;

    .line 29
    .line 30
    iget-wide p0, p0, LR3/v$b;->d:J

    .line 31
    .line 32
    return-wide p0

    .line 33
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const-wide/16 p0, -0x1

    .line 37
    .line 38
    return-wide p0
.end method

.method public final t(Lz3/M;)I
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    iget-object v1, v0, LI3/d0;->b:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {p1, v1}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    move v2, v1

    .line 14
    :goto_0
    iget v5, p0, Landroidx/media3/exoplayer/g;->g:I

    .line 15
    .line 16
    iget-boolean v6, p0, Landroidx/media3/exoplayer/g;->h:Z

    .line 17
    .line 18
    iget-object v3, p0, Landroidx/media3/exoplayer/g;->a:Lz3/M$b;

    .line 19
    .line 20
    iget-object v4, p0, Landroidx/media3/exoplayer/g;->b:Lz3/M$d;

    .line 21
    .line 22
    move-object v1, p1

    .line 23
    invoke-virtual/range {v1 .. v6}, Lz3/M;->d(ILz3/M$b;Lz3/M$d;IZ)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    iget-object p1, v0, LI3/d0;->m:LI3/d0;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iget-object v3, v0, LI3/d0;->g:LI3/e0;

    .line 35
    .line 36
    iget-boolean v3, v3, LI3/e0;->i:Z

    .line 37
    .line 38
    if-nez v3, :cond_1

    .line 39
    .line 40
    move-object v0, p1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/4 v3, -0x1

    .line 43
    if-eq v2, v3, :cond_4

    .line 44
    .line 45
    if-nez p1, :cond_2

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    iget-object v3, p1, LI3/d0;->b:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-virtual {v1, v3}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eq v3, v2, :cond_3

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    move-object v0, p1

    .line 58
    move-object p1, v1

    .line 59
    goto :goto_0

    .line 60
    :cond_4
    :goto_2
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/g;->p(LI3/d0;)I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    iget-object v2, v0, LI3/d0;->g:LI3/e0;

    .line 65
    .line 66
    invoke-virtual {p0, v1, v2}, Landroidx/media3/exoplayer/g;->i(Lz3/M;LI3/e0;)LI3/e0;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    iput-object p0, v0, LI3/d0;->g:LI3/e0;

    .line 71
    .line 72
    return p1
.end method

.method public final u(Lz3/M;JJJ)I
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Landroidx/media3/exoplayer/g;->j:LI3/d0;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    :goto_0
    if-eqz v2, :cond_11

    .line 9
    .line 10
    iget-object v5, v2, LI3/d0;->g:LI3/e0;

    .line 11
    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, v1, v5}, Landroidx/media3/exoplayer/g;->i(Lz3/M;LI3/e0;)LI3/e0;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    move-wide/from16 v8, p2

    .line 19
    .line 20
    move-object v4, v5

    .line 21
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    const/16 v18, 0x0

    .line 27
    .line 28
    goto :goto_3

    .line 29
    :cond_0
    move-wide/from16 v8, p2

    .line 30
    .line 31
    invoke-virtual {v0, v1, v3, v8, v9}, Landroidx/media3/exoplayer/g;->d(Lz3/M;LI3/d0;J)LI3/e0;

    .line 32
    .line 33
    .line 34
    move-result-object v10

    .line 35
    if-eqz v10, :cond_10

    .line 36
    .line 37
    iget-object v11, v5, LI3/e0;->a:LR3/v$b;

    .line 38
    .line 39
    iget-object v12, v10, LI3/e0;->a:LR3/v$b;

    .line 40
    .line 41
    invoke-virtual {v11, v12}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v11

    .line 45
    if-nez v11, :cond_1

    .line 46
    .line 47
    goto/16 :goto_9

    .line 48
    .line 49
    :cond_1
    iget-wide v11, v5, LI3/e0;->b:J

    .line 50
    .line 51
    iget-wide v13, v10, LI3/e0;->b:J

    .line 52
    .line 53
    cmp-long v15, v11, v13

    .line 54
    .line 55
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    iget-wide v6, v5, LI3/e0;->c:J

    .line 61
    .line 62
    if-nez v15, :cond_2

    .line 63
    .line 64
    move-object/from16 v19, v5

    .line 65
    .line 66
    const/16 v18, 0x0

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    cmp-long v18, v6, v16

    .line 70
    .line 71
    if-eqz v18, :cond_10

    .line 72
    .line 73
    move-object/from16 v19, v5

    .line 74
    .line 75
    const/16 v18, 0x0

    .line 76
    .line 77
    iget-wide v4, v10, LI3/e0;->c:J

    .line 78
    .line 79
    cmp-long v20, v4, v16

    .line 80
    .line 81
    if-nez v20, :cond_3

    .line 82
    .line 83
    goto/16 :goto_9

    .line 84
    .line 85
    :cond_3
    sub-long v20, v11, v6

    .line 86
    .line 87
    sub-long/2addr v13, v4

    .line 88
    sub-long v13, v13, v20

    .line 89
    .line 90
    invoke-static {v13, v14}, Ljava/lang/Math;->abs(J)J

    .line 91
    .line 92
    .line 93
    move-result-wide v4

    .line 94
    const-wide/32 v13, 0x4c4b40

    .line 95
    .line 96
    .line 97
    cmp-long v4, v4, v13

    .line 98
    .line 99
    if-gez v4, :cond_10

    .line 100
    .line 101
    :goto_1
    if-eqz v15, :cond_4

    .line 102
    .line 103
    invoke-virtual {v10, v11, v12, v6, v7}, LI3/e0;->b(JJ)LI3/e0;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    :goto_2
    move-object/from16 v4, v19

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_4
    move-object v3, v10

    .line 111
    goto :goto_2

    .line 112
    :goto_3
    iget-wide v5, v4, LI3/e0;->d:J

    .line 113
    .line 114
    invoke-virtual {v3, v5, v6}, LI3/e0;->a(J)LI3/e0;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    iput-object v5, v2, LI3/d0;->g:LI3/e0;

    .line 119
    .line 120
    iget-wide v5, v4, LI3/e0;->f:J

    .line 121
    .line 122
    iget-wide v10, v3, LI3/e0;->f:J

    .line 123
    .line 124
    cmp-long v7, v5, v10

    .line 125
    .line 126
    if-eqz v7, :cond_f

    .line 127
    .line 128
    invoke-virtual {v2}, LI3/d0;->k()V

    .line 129
    .line 130
    .line 131
    cmp-long v1, v10, v16

    .line 132
    .line 133
    if-nez v1, :cond_5

    .line 134
    .line 135
    const-wide v7, 0x7fffffffffffffffL

    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    goto :goto_4

    .line 141
    :cond_5
    iget-wide v7, v2, LI3/d0;->p:J

    .line 142
    .line 143
    add-long/2addr v7, v10

    .line 144
    :goto_4
    iget-object v1, v0, Landroidx/media3/exoplayer/g;->k:LI3/d0;

    .line 145
    .line 146
    const/4 v9, 0x1

    .line 147
    const-wide/high16 v10, -0x8000000000000000L

    .line 148
    .line 149
    if-ne v2, v1, :cond_7

    .line 150
    .line 151
    iget-object v1, v2, LI3/d0;->g:LI3/e0;

    .line 152
    .line 153
    iget-boolean v1, v1, LI3/e0;->h:Z

    .line 154
    .line 155
    if-nez v1, :cond_7

    .line 156
    .line 157
    cmp-long v1, p4, v10

    .line 158
    .line 159
    if-eqz v1, :cond_6

    .line 160
    .line 161
    cmp-long v1, p4, v7

    .line 162
    .line 163
    if-ltz v1, :cond_7

    .line 164
    .line 165
    :cond_6
    move v1, v9

    .line 166
    goto :goto_5

    .line 167
    :cond_7
    move/from16 v1, v18

    .line 168
    .line 169
    :goto_5
    iget-object v12, v0, Landroidx/media3/exoplayer/g;->l:LI3/d0;

    .line 170
    .line 171
    if-ne v2, v12, :cond_9

    .line 172
    .line 173
    cmp-long v12, p6, v10

    .line 174
    .line 175
    if-eqz v12, :cond_8

    .line 176
    .line 177
    cmp-long v7, p6, v7

    .line 178
    .line 179
    if-ltz v7, :cond_9

    .line 180
    .line 181
    :cond_8
    move v7, v9

    .line 182
    goto :goto_6

    .line 183
    :cond_9
    move/from16 v7, v18

    .line 184
    .line 185
    :goto_6
    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/g;->p(LI3/d0;)I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_a

    .line 190
    .line 191
    return v0

    .line 192
    :cond_a
    cmp-long v0, v5, v16

    .line 193
    .line 194
    if-nez v0, :cond_b

    .line 195
    .line 196
    iget-wide v4, v4, LI3/e0;->e:J

    .line 197
    .line 198
    cmp-long v2, v4, v10

    .line 199
    .line 200
    if-nez v2, :cond_b

    .line 201
    .line 202
    iget-wide v2, v3, LI3/e0;->e:J

    .line 203
    .line 204
    cmp-long v4, v2, v16

    .line 205
    .line 206
    if-eqz v4, :cond_b

    .line 207
    .line 208
    cmp-long v2, v2, v10

    .line 209
    .line 210
    if-eqz v2, :cond_b

    .line 211
    .line 212
    move v2, v9

    .line 213
    goto :goto_7

    .line 214
    :cond_b
    move/from16 v2, v18

    .line 215
    .line 216
    :goto_7
    if-eqz v1, :cond_d

    .line 217
    .line 218
    if-nez v0, :cond_c

    .line 219
    .line 220
    if-eqz v2, :cond_d

    .line 221
    .line 222
    :cond_c
    move v4, v9

    .line 223
    goto :goto_8

    .line 224
    :cond_d
    move/from16 v4, v18

    .line 225
    .line 226
    :goto_8
    if-eqz v7, :cond_e

    .line 227
    .line 228
    or-int/lit8 v0, v4, 0x2

    .line 229
    .line 230
    return v0

    .line 231
    :cond_e
    return v4

    .line 232
    :cond_f
    iget-object v3, v2, LI3/d0;->m:LI3/d0;

    .line 233
    .line 234
    move-object/from16 v22, v3

    .line 235
    .line 236
    move-object v3, v2

    .line 237
    move-object/from16 v2, v22

    .line 238
    .line 239
    goto/16 :goto_0

    .line 240
    .line 241
    :cond_10
    :goto_9
    invoke-virtual {v0, v3}, Landroidx/media3/exoplayer/g;->p(LI3/d0;)I

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    return v0

    .line 246
    :cond_11
    const/16 v18, 0x0

    .line 247
    .line 248
    return v18
.end method
