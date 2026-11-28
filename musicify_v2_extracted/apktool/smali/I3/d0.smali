.class public final LI3/d0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:[LR3/J;

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:LI3/e0;

.field public h:Z

.field public final i:[Z

.field public final j:[Landroidx/media3/exoplayer/k;

.field public final k:LU3/v;

.field public final l:Landroidx/media3/exoplayer/h;

.field public m:LI3/d0;

.field public n:LR3/T;

.field public o:LU3/w;

.field public p:J


# direct methods
.method public constructor <init>([Landroidx/media3/exoplayer/k;JLU3/v;LV3/b;Landroidx/media3/exoplayer/h;LI3/e0;LU3/w;)V
    .locals 7

    .line 1
    move-object v2, p7

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, LI3/d0;->j:[Landroidx/media3/exoplayer/k;

    .line 6
    .line 7
    iput-wide p2, p0, LI3/d0;->p:J

    .line 8
    .line 9
    iput-object p4, p0, LI3/d0;->k:LU3/v;

    .line 10
    .line 11
    iput-object p6, p0, LI3/d0;->l:Landroidx/media3/exoplayer/h;

    .line 12
    .line 13
    iget-object v3, v2, LI3/e0;->a:LR3/v$b;

    .line 14
    .line 15
    iget-object v4, v3, LR3/v$b;->a:Ljava/lang/Object;

    .line 16
    .line 17
    iput-object v4, p0, LI3/d0;->b:Ljava/lang/Object;

    .line 18
    .line 19
    iput-object v2, p0, LI3/d0;->g:LI3/e0;

    .line 20
    .line 21
    sget-object v4, LR3/T;->d:LR3/T;

    .line 22
    .line 23
    iput-object v4, p0, LI3/d0;->n:LR3/T;

    .line 24
    .line 25
    move-object v4, p8

    .line 26
    iput-object v4, p0, LI3/d0;->o:LU3/w;

    .line 27
    .line 28
    array-length v4, p1

    .line 29
    new-array v4, v4, [LR3/J;

    .line 30
    .line 31
    iput-object v4, p0, LI3/d0;->c:[LR3/J;

    .line 32
    .line 33
    array-length v0, p1

    .line 34
    new-array v0, v0, [Z

    .line 35
    .line 36
    iput-object v0, p0, LI3/d0;->i:[Z

    .line 37
    .line 38
    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    sget v0, LI3/a;->g:I

    .line 42
    .line 43
    iget-object v0, v3, LR3/v$b;->a:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Landroid/util/Pair;

    .line 46
    .line 47
    iget-object v4, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 48
    .line 49
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 50
    .line 51
    invoke-virtual {v3, v0}, LR3/v$b;->a(Ljava/lang/Object;)LR3/v$b;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v3, p6, Landroidx/media3/exoplayer/h;->d:Ljava/util/HashMap;

    .line 56
    .line 57
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Landroidx/media3/exoplayer/h$c;

    .line 62
    .line 63
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    iget-object v4, p6, Landroidx/media3/exoplayer/h;->g:Ljava/util/HashSet;

    .line 67
    .line 68
    invoke-virtual {v4, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    iget-object v4, p6, Landroidx/media3/exoplayer/h;->f:Ljava/util/HashMap;

    .line 72
    .line 73
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Landroidx/media3/exoplayer/h$b;

    .line 78
    .line 79
    if-eqz v4, :cond_0

    .line 80
    .line 81
    iget-object v5, v4, Landroidx/media3/exoplayer/h$b;->b:LI3/h0;

    .line 82
    .line 83
    iget-object v4, v4, Landroidx/media3/exoplayer/h$b;->a:LR3/v;

    .line 84
    .line 85
    invoke-interface {v4, v5}, LR3/v;->a(LR3/v$c;)V

    .line 86
    .line 87
    .line 88
    :cond_0
    iget-object v4, v3, Landroidx/media3/exoplayer/h$c;->c:Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    iget-object v4, v3, Landroidx/media3/exoplayer/h$c;->a:LR3/s;

    .line 94
    .line 95
    iget-wide v5, v2, LI3/e0;->b:J

    .line 96
    .line 97
    invoke-virtual {v4, v0, p5, v5, v6}, LR3/s;->D(LR3/v$b;LV3/b;J)LR3/r;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iget-object v4, p6, Landroidx/media3/exoplayer/h;->c:Ljava/util/IdentityHashMap;

    .line 102
    .line 103
    invoke-virtual {v4, v0, v3}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p6}, Landroidx/media3/exoplayer/h;->c()V

    .line 107
    .line 108
    .line 109
    iget-wide v3, v2, LI3/e0;->e:J

    .line 110
    .line 111
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    cmp-long v1, v3, v5

    .line 117
    .line 118
    if-eqz v1, :cond_1

    .line 119
    .line 120
    new-instance v1, LR3/d;

    .line 121
    .line 122
    iget-boolean v2, v2, LI3/e0;->g:Z

    .line 123
    .line 124
    xor-int/lit8 v2, v2, 0x1

    .line 125
    .line 126
    const-wide/16 v5, 0x0

    .line 127
    .line 128
    move-object p2, v0

    .line 129
    move-object p1, v1

    .line 130
    move p3, v2

    .line 131
    move-wide p6, v3

    .line 132
    move-wide p4, v5

    .line 133
    invoke-direct/range {p1 .. p7}, LR3/d;-><init>(LR3/u;ZJJ)V

    .line 134
    .line 135
    .line 136
    move-object v0, p1

    .line 137
    :cond_1
    iput-object v0, p0, LI3/d0;->a:Ljava/lang/Object;

    .line 138
    .line 139
    return-void
.end method


# virtual methods
.method public final a(LU3/w;JZ[Z)J
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    move v3, v2

    .line 7
    :goto_0
    iget v4, v1, LU3/w;->a:I

    .line 8
    .line 9
    const/4 v5, 0x1

    .line 10
    if-ge v3, v4, :cond_1

    .line 11
    .line 12
    if-nez p4, :cond_0

    .line 13
    .line 14
    iget-object v4, v0, LI3/d0;->o:LU3/w;

    .line 15
    .line 16
    invoke-virtual {v1, v4, v3}, LU3/w;->a(LU3/w;I)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    move v5, v2

    .line 24
    :goto_1
    iget-object v4, v0, LI3/d0;->i:[Z

    .line 25
    .line 26
    aput-boolean v5, v4, v3

    .line 27
    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move v3, v2

    .line 32
    :goto_2
    iget-object v4, v0, LI3/d0;->j:[Landroidx/media3/exoplayer/k;

    .line 33
    .line 34
    array-length v6, v4

    .line 35
    const/4 v7, -0x2

    .line 36
    iget-object v8, v0, LI3/d0;->c:[LR3/J;

    .line 37
    .line 38
    if-ge v3, v6, :cond_3

    .line 39
    .line 40
    aget-object v4, v4, v3

    .line 41
    .line 42
    check-cast v4, Landroidx/media3/exoplayer/a;

    .line 43
    .line 44
    iget v4, v4, Landroidx/media3/exoplayer/a;->b:I

    .line 45
    .line 46
    if-ne v4, v7, :cond_2

    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    aput-object v4, v8, v3

    .line 50
    .line 51
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    invoke-virtual {v0}, LI3/d0;->b()V

    .line 55
    .line 56
    .line 57
    iput-object v1, v0, LI3/d0;->o:LU3/w;

    .line 58
    .line 59
    invoke-virtual {v0}, LI3/d0;->c()V

    .line 60
    .line 61
    .line 62
    iget-object v9, v0, LI3/d0;->a:Ljava/lang/Object;

    .line 63
    .line 64
    iget-object v12, v0, LI3/d0;->c:[LR3/J;

    .line 65
    .line 66
    iget-object v10, v1, LU3/w;->c:[LU3/q;

    .line 67
    .line 68
    iget-object v11, v0, LI3/d0;->i:[Z

    .line 69
    .line 70
    move-wide/from16 v14, p2

    .line 71
    .line 72
    move-object/from16 v13, p5

    .line 73
    .line 74
    invoke-interface/range {v9 .. v15}, LR3/u;->g([LU3/q;[Z[LR3/J;[ZJ)J

    .line 75
    .line 76
    .line 77
    move-result-wide v9

    .line 78
    move v3, v2

    .line 79
    :goto_3
    array-length v6, v4

    .line 80
    if-ge v3, v6, :cond_5

    .line 81
    .line 82
    aget-object v6, v4, v3

    .line 83
    .line 84
    check-cast v6, Landroidx/media3/exoplayer/a;

    .line 85
    .line 86
    iget v6, v6, Landroidx/media3/exoplayer/a;->b:I

    .line 87
    .line 88
    if-ne v6, v7, :cond_4

    .line 89
    .line 90
    iget-object v6, v0, LI3/d0;->o:LU3/w;

    .line 91
    .line 92
    invoke-virtual {v6, v3}, LU3/w;->b(I)Z

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    if-eqz v6, :cond_4

    .line 97
    .line 98
    new-instance v6, LG/b;

    .line 99
    .line 100
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 101
    .line 102
    .line 103
    aput-object v6, v8, v3

    .line 104
    .line 105
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_5
    iput-boolean v2, v0, LI3/d0;->f:Z

    .line 109
    .line 110
    move v3, v2

    .line 111
    :goto_4
    array-length v6, v8

    .line 112
    if-ge v3, v6, :cond_9

    .line 113
    .line 114
    aget-object v6, v8, v3

    .line 115
    .line 116
    if-eqz v6, :cond_6

    .line 117
    .line 118
    invoke-virtual {v1, v3}, LU3/w;->b(I)Z

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    invoke-static {v6}, LF3/m;->y(Z)V

    .line 123
    .line 124
    .line 125
    aget-object v6, v4, v3

    .line 126
    .line 127
    check-cast v6, Landroidx/media3/exoplayer/a;

    .line 128
    .line 129
    iget v6, v6, Landroidx/media3/exoplayer/a;->b:I

    .line 130
    .line 131
    if-eq v6, v7, :cond_8

    .line 132
    .line 133
    iput-boolean v5, v0, LI3/d0;->f:Z

    .line 134
    .line 135
    goto :goto_6

    .line 136
    :cond_6
    iget-object v6, v1, LU3/w;->c:[LU3/q;

    .line 137
    .line 138
    aget-object v6, v6, v3

    .line 139
    .line 140
    if-nez v6, :cond_7

    .line 141
    .line 142
    move v6, v5

    .line 143
    goto :goto_5

    .line 144
    :cond_7
    move v6, v2

    .line 145
    :goto_5
    invoke-static {v6}, LF3/m;->y(Z)V

    .line 146
    .line 147
    .line 148
    :cond_8
    :goto_6
    add-int/lit8 v3, v3, 0x1

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_9
    return-wide v9
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, LI3/d0;->m:LI3/d0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    iget-object v1, p0, LI3/d0;->o:LU3/w;

    .line 7
    .line 8
    iget v2, v1, LU3/w;->a:I

    .line 9
    .line 10
    if-ge v0, v2, :cond_1

    .line 11
    .line 12
    invoke-virtual {v1, v0}, LU3/w;->b(I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, LI3/d0;->o:LU3/w;

    .line 17
    .line 18
    iget-object v2, v2, LU3/w;->c:[LU3/q;

    .line 19
    .line 20
    aget-object v2, v2, v0

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-interface {v2}, LU3/q;->disable()V

    .line 27
    .line 28
    .line 29
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
.end method

.method public final c()V
    .locals 3

    .line 1
    iget-object v0, p0, LI3/d0;->m:LI3/d0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    iget-object v1, p0, LI3/d0;->o:LU3/w;

    .line 7
    .line 8
    iget v2, v1, LU3/w;->a:I

    .line 9
    .line 10
    if-ge v0, v2, :cond_1

    .line 11
    .line 12
    invoke-virtual {v1, v0}, LU3/w;->b(I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, LI3/d0;->o:LU3/w;

    .line 17
    .line 18
    iget-object v2, v2, LU3/w;->c:[LU3/q;

    .line 19
    .line 20
    aget-object v2, v2, v0

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-interface {v2}, LU3/q;->enable()V

    .line 27
    .line 28
    .line 29
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
.end method

.method public final d()J
    .locals 5

    .line 1
    iget-boolean v0, p0, LI3/d0;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LI3/d0;->g:LI3/e0;

    .line 6
    .line 7
    iget-wide v0, p0, LI3/e0;->b:J

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-boolean v0, p0, LI3/d0;->f:Z

    .line 11
    .line 12
    const-wide/high16 v1, -0x8000000000000000L

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, LI3/d0;->a:Ljava/lang/Object;

    .line 17
    .line 18
    invoke-interface {v0}, LR3/K;->getBufferedPositionUs()J

    .line 19
    .line 20
    .line 21
    move-result-wide v3

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move-wide v3, v1

    .line 24
    :goto_0
    cmp-long v0, v3, v1

    .line 25
    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    iget-object p0, p0, LI3/d0;->g:LI3/e0;

    .line 29
    .line 30
    iget-wide v0, p0, LI3/e0;->f:J

    .line 31
    .line 32
    return-wide v0

    .line 33
    :cond_2
    return-wide v3
.end method

.method public final e()J
    .locals 4

    .line 1
    iget-object v0, p0, LI3/d0;->g:LI3/e0;

    .line 2
    .line 3
    iget-wide v0, v0, LI3/e0;->b:J

    .line 4
    .line 5
    iget-wide v2, p0, LI3/d0;->p:J

    .line 6
    .line 7
    add-long/2addr v0, v2

    .line 8
    return-wide v0
.end method

.method public final f(FLz3/M;Z)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LI3/d0;->e:Z

    .line 3
    .line 4
    iget-object v0, p0, LI3/d0;->a:Ljava/lang/Object;

    .line 5
    .line 6
    invoke-interface {v0}, LR3/u;->getTrackGroups()LR3/T;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, LI3/d0;->n:LR3/T;

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2, p3}, LI3/d0;->j(FLz3/M;Z)LU3/w;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-object p1, p0, LI3/d0;->g:LI3/e0;

    .line 17
    .line 18
    const-wide p2, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    iget-wide v0, p1, LI3/e0;->f:J

    .line 24
    .line 25
    cmp-long p2, v0, p2

    .line 26
    .line 27
    iget-wide v3, p1, LI3/e0;->b:J

    .line 28
    .line 29
    if-eqz p2, :cond_0

    .line 30
    .line 31
    cmp-long p1, v3, v0

    .line 32
    .line 33
    if-ltz p1, :cond_0

    .line 34
    .line 35
    const-wide/16 p1, 0x1

    .line 36
    .line 37
    sub-long/2addr v0, p1

    .line 38
    const-wide/16 p1, 0x0

    .line 39
    .line 40
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 41
    .line 42
    .line 43
    move-result-wide v3

    .line 44
    :cond_0
    iget-object p1, p0, LI3/d0;->j:[Landroidx/media3/exoplayer/k;

    .line 45
    .line 46
    array-length p1, p1

    .line 47
    new-array v6, p1, [Z

    .line 48
    .line 49
    const/4 v5, 0x0

    .line 50
    move-object v1, p0

    .line 51
    invoke-virtual/range {v1 .. v6}, LI3/d0;->a(LU3/w;JZ[Z)J

    .line 52
    .line 53
    .line 54
    move-result-wide p0

    .line 55
    iget-wide p2, v1, LI3/d0;->p:J

    .line 56
    .line 57
    iget-object v0, v1, LI3/d0;->g:LI3/e0;

    .line 58
    .line 59
    iget-wide v2, v0, LI3/e0;->b:J

    .line 60
    .line 61
    sub-long/2addr v2, p0

    .line 62
    add-long/2addr v2, p2

    .line 63
    iput-wide v2, v1, LI3/d0;->p:J

    .line 64
    .line 65
    iget-wide p2, v0, LI3/e0;->c:J

    .line 66
    .line 67
    invoke-virtual {v0, p0, p1, p2, p3}, LI3/e0;->b(JJ)LI3/e0;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    iput-object p0, v1, LI3/d0;->g:LI3/e0;

    .line 72
    .line 73
    return-void
.end method

.method public final g()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, LI3/d0;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, LI3/d0;->f:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LI3/d0;->a:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-interface {p0}, LR3/K;->getBufferedPositionUs()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    const-wide/high16 v2, -0x8000000000000000L

    .line 16
    .line 17
    cmp-long p0, v0, v2

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    :cond_0
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final h()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, LI3/d0;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, LI3/d0;->g()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LI3/d0;->d()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iget-object p0, p0, LI3/d0;->g:LI3/e0;

    .line 16
    .line 17
    iget-wide v2, p0, LI3/e0;->b:J

    .line 18
    .line 19
    sub-long/2addr v0, v2

    .line 20
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    cmp-long p0, v0, v2

    .line 26
    .line 27
    if-ltz p0, :cond_1

    .line 28
    .line 29
    :cond_0
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_1
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public final i()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LI3/d0;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LI3/d0;->a:Ljava/lang/Object;

    .line 5
    .line 6
    :try_start_0
    instance-of v1, v0, LR3/d;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    iget-object p0, p0, LI3/d0;->l:Landroidx/media3/exoplayer/h;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    :try_start_1
    check-cast v0, LR3/d;

    .line 13
    .line 14
    iget-object v0, v0, LR3/d;->a:LR3/u;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/h;->f(LR3/u;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/h;->f(LR3/u;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception p0

    .line 25
    const-string v0, "Period release failed."

    .line 26
    .line 27
    invoke-static {v0, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final j(FLz3/M;Z)LU3/w;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/d0;->n:LR3/T;

    .line 2
    .line 3
    iget-object v1, p0, LI3/d0;->g:LI3/e0;

    .line 4
    .line 5
    iget-object v2, p0, LI3/d0;->k:LU3/v;

    .line 6
    .line 7
    iget-object p0, p0, LI3/d0;->j:[Landroidx/media3/exoplayer/k;

    .line 8
    .line 9
    iget-object v1, v1, LI3/e0;->a:LR3/v$b;

    .line 10
    .line 11
    invoke-virtual {v2, p0, v0, v1, p2}, LU3/v;->e([Landroidx/media3/exoplayer/k;LR3/T;LR3/v$b;Lz3/M;)LU3/w;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const/4 v0, 0x0

    .line 16
    move v1, v0

    .line 17
    :goto_0
    iget v2, p2, LU3/w;->a:I

    .line 18
    .line 19
    iget-object v3, p2, LU3/w;->c:[LU3/q;

    .line 20
    .line 21
    if-ge v1, v2, :cond_4

    .line 22
    .line 23
    invoke-virtual {p2, v1}, LU3/w;->b(I)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/4 v4, 0x1

    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    aget-object v2, v3, v1

    .line 31
    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    aget-object v2, p0, v1

    .line 35
    .line 36
    check-cast v2, Landroidx/media3/exoplayer/a;

    .line 37
    .line 38
    iget v2, v2, Landroidx/media3/exoplayer/a;->b:I

    .line 39
    .line 40
    const/4 v3, -0x2

    .line 41
    if-ne v2, v3, :cond_0

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    move v4, v0

    .line 45
    :cond_1
    :goto_1
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 46
    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_2
    aget-object v2, v3, v1

    .line 50
    .line 51
    if-nez v2, :cond_3

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    move v4, v0

    .line 55
    :goto_2
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 56
    .line 57
    .line 58
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_4
    array-length p0, v3

    .line 62
    :goto_4
    if-ge v0, p0, :cond_6

    .line 63
    .line 64
    aget-object v1, v3, v0

    .line 65
    .line 66
    if-eqz v1, :cond_5

    .line 67
    .line 68
    invoke-interface {v1, p1}, LU3/q;->onPlaybackSpeed(F)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v1, p3}, LU3/q;->e(Z)V

    .line 72
    .line 73
    .line 74
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_6
    return-object p2
.end method

.method public final k()V
    .locals 5

    .line 1
    iget-object v0, p0, LI3/d0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, LR3/d;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, LI3/d0;->g:LI3/e0;

    .line 8
    .line 9
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    iget-wide v3, p0, LI3/e0;->e:J

    .line 15
    .line 16
    cmp-long p0, v3, v1

    .line 17
    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    const-wide/high16 v3, -0x8000000000000000L

    .line 21
    .line 22
    :cond_0
    check-cast v0, LR3/d;

    .line 23
    .line 24
    const-wide/16 v1, 0x0

    .line 25
    .line 26
    iput-wide v1, v0, LR3/d;->f:J

    .line 27
    .line 28
    iput-wide v3, v0, LR3/d;->g:J

    .line 29
    .line 30
    :cond_1
    return-void
.end method
