.class public final LY5/l;
.super LZ0/c;
.source "MusicApp"


# instance fields
.field public final H:Lz0/z0;

.field public final L:Lz0/C0;

.field public f:LZ0/c;

.field public final g:LZ0/c;

.field public final h:Lm1/k;

.field public final j:I

.field public final k:Z

.field public final l:Lz0/A0;

.field public x:J

.field public y:Z


# direct methods
.method public constructor <init>(LZ0/c;LZ0/c;Lm1/k;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ0/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY5/l;->f:LZ0/c;

    .line 5
    .line 6
    iput-object p2, p0, LY5/l;->g:LZ0/c;

    .line 7
    .line 8
    iput-object p3, p0, LY5/l;->h:Lm1/k;

    .line 9
    .line 10
    iput p4, p0, LY5/l;->j:I

    .line 11
    .line 12
    iput-boolean p5, p0, LY5/l;->k:Z

    .line 13
    .line 14
    new-instance p1, Lz0/A0;

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    invoke-direct {p1, p2}, Lz0/A0;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LY5/l;->l:Lz0/A0;

    .line 21
    .line 22
    const-wide/16 p1, -0x1

    .line 23
    .line 24
    iput-wide p1, p0, LY5/l;->x:J

    .line 25
    .line 26
    new-instance p1, Lz0/z0;

    .line 27
    .line 28
    const/high16 p2, 0x3f800000    # 1.0f

    .line 29
    .line 30
    invoke-direct {p1, p2}, Lz0/z0;-><init>(F)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, LY5/l;->H:Lz0/z0;

    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, LY5/l;->L:Lz0/C0;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final a(F)Z
    .locals 0

    .line 1
    iget-object p0, p0, LY5/l;->H:Lz0/z0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz0/p1;->o(F)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method public final b(LV0/z;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LY5/l;->L:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method public final h()J
    .locals 9

    .line 1
    iget-object v0, p0, LY5/l;->f:LZ0/c;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, LZ0/c;->h()J

    .line 8
    .line 9
    .line 10
    move-result-wide v3

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide v3, v1

    .line 13
    :goto_0
    iget-object p0, p0, LY5/l;->g:LZ0/c;

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, LZ0/c;->h()J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    :cond_1
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    cmp-long p0, v3, v5

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    const/4 v7, 0x1

    .line 30
    if-eqz p0, :cond_2

    .line 31
    .line 32
    move p0, v7

    .line 33
    goto :goto_1

    .line 34
    :cond_2
    move p0, v0

    .line 35
    :goto_1
    cmp-long v8, v1, v5

    .line 36
    .line 37
    if-eqz v8, :cond_3

    .line 38
    .line 39
    move v0, v7

    .line 40
    :cond_3
    if-eqz p0, :cond_4

    .line 41
    .line 42
    if-eqz v0, :cond_4

    .line 43
    .line 44
    invoke-static {v3, v4}, LU0/f;->d(J)F

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    invoke-static {v1, v2}, LU0/f;->d(J)F

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-static {p0, v0}, Ljava/lang/Math;->max(FF)F

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    invoke-static {v3, v4}, LU0/f;->b(J)F

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-static {v1, v2}, LU0/f;->b(J)F

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    invoke-static {p0, v0}, LJ2/a;->b(FF)J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    return-wide v0

    .line 73
    :cond_4
    return-wide v5
.end method

.method public final i(LX0/e;)V
    .locals 9

    .line 1
    iget-boolean v0, p0, LY5/l;->y:Z

    .line 2
    .line 3
    iget-object v1, p0, LY5/l;->g:LZ0/c;

    .line 4
    .line 5
    iget-object v2, p0, LY5/l;->H:Lz0/z0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v2}, Lz0/p1;->a()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0, p1, v1, v0}, LY5/l;->j(LX0/e;LZ0/c;F)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    iget-wide v5, p0, LY5/l;->x:J

    .line 22
    .line 23
    const-wide/16 v7, -0x1

    .line 24
    .line 25
    cmp-long v0, v5, v7

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iput-wide v3, p0, LY5/l;->x:J

    .line 30
    .line 31
    :cond_1
    iget-wide v5, p0, LY5/l;->x:J

    .line 32
    .line 33
    sub-long/2addr v3, v5

    .line 34
    long-to-float v0, v3

    .line 35
    iget v3, p0, LY5/l;->j:I

    .line 36
    .line 37
    int-to-float v3, v3

    .line 38
    div-float/2addr v0, v3

    .line 39
    const/4 v3, 0x0

    .line 40
    const/high16 v4, 0x3f800000    # 1.0f

    .line 41
    .line 42
    invoke-static {v0, v3, v4}, Lui/j;->g(FFF)F

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    invoke-virtual {v2}, Lz0/p1;->a()F

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    mul-float/2addr v5, v3

    .line 51
    iget-boolean v3, p0, LY5/l;->k:Z

    .line 52
    .line 53
    if-eqz v3, :cond_2

    .line 54
    .line 55
    invoke-virtual {v2}, Lz0/p1;->a()F

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    sub-float/2addr v2, v5

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    invoke-virtual {v2}, Lz0/p1;->a()F

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    :goto_0
    cmpl-float v0, v0, v4

    .line 66
    .line 67
    const/4 v3, 0x1

    .line 68
    if-ltz v0, :cond_3

    .line 69
    .line 70
    move v0, v3

    .line 71
    goto :goto_1

    .line 72
    :cond_3
    const/4 v0, 0x0

    .line 73
    :goto_1
    iput-boolean v0, p0, LY5/l;->y:Z

    .line 74
    .line 75
    iget-object v0, p0, LY5/l;->f:LZ0/c;

    .line 76
    .line 77
    invoke-virtual {p0, p1, v0, v2}, LY5/l;->j(LX0/e;LZ0/c;F)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, p1, v1, v5}, LY5/l;->j(LX0/e;LZ0/c;F)V

    .line 81
    .line 82
    .line 83
    iget-boolean p1, p0, LY5/l;->y:Z

    .line 84
    .line 85
    if-eqz p1, :cond_4

    .line 86
    .line 87
    const/4 p1, 0x0

    .line 88
    iput-object p1, p0, LY5/l;->f:LZ0/c;

    .line 89
    .line 90
    return-void

    .line 91
    :cond_4
    iget-object p0, p0, LY5/l;->l:Lz0/A0;

    .line 92
    .line 93
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    add-int/2addr p1, v3

    .line 98
    invoke-virtual {p0, p1}, Lz0/q1;->f(I)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public final j(LX0/e;LZ0/c;F)V
    .locals 12

    .line 1
    if-eqz p2, :cond_7

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    cmpg-float v0, p3, v0

    .line 5
    .line 6
    if-gtz v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_4

    .line 9
    .line 10
    :cond_0
    invoke-interface {p1}, LX0/e;->c()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    invoke-virtual {p2}, LZ0/c;->h()J

    .line 15
    .line 16
    .line 17
    move-result-wide v2

    .line 18
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    cmp-long v6, v2, v4

    .line 24
    .line 25
    if-nez v6, :cond_1

    .line 26
    .line 27
    :goto_0
    move-wide v8, v0

    .line 28
    goto :goto_2

    .line 29
    :cond_1
    invoke-static {v2, v3}, LU0/f;->e(J)Z

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-eqz v6, :cond_2

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    cmp-long v6, v0, v4

    .line 37
    .line 38
    if-nez v6, :cond_3

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    invoke-static {v0, v1}, LU0/f;->e(J)Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-eqz v6, :cond_4

    .line 46
    .line 47
    :goto_1
    goto :goto_0

    .line 48
    :cond_4
    iget-object v6, p0, LY5/l;->h:Lm1/k;

    .line 49
    .line 50
    invoke-interface {v6, v2, v3, v0, v1}, Lm1/k;->a(JJ)J

    .line 51
    .line 52
    .line 53
    move-result-wide v6

    .line 54
    invoke-static {v2, v3, v6, v7}, LF2/a;->o(JJ)J

    .line 55
    .line 56
    .line 57
    move-result-wide v2

    .line 58
    move-wide v8, v2

    .line 59
    :goto_2
    cmp-long v2, v0, v4

    .line 60
    .line 61
    iget-object p0, p0, LY5/l;->L:Lz0/C0;

    .line 62
    .line 63
    if-nez v2, :cond_5

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_5
    invoke-static {v0, v1}, LU0/f;->e(J)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_6

    .line 71
    .line 72
    :goto_3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    move-object v11, p0

    .line 77
    check-cast v11, LV0/z;

    .line 78
    .line 79
    move-object v7, p1

    .line 80
    move-object v6, p2

    .line 81
    move v10, p3

    .line 82
    invoke-virtual/range {v6 .. v11}, LZ0/c;->g(LX0/e;JFLV0/z;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_6
    move-object v7, p1

    .line 87
    move-object v6, p2

    .line 88
    move v10, p3

    .line 89
    invoke-static {v0, v1}, LU0/f;->d(J)F

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-static {v8, v9}, LU0/f;->d(J)F

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    sub-float/2addr p1, p2

    .line 98
    const/4 p2, 0x2

    .line 99
    int-to-float p2, p2

    .line 100
    div-float/2addr p1, p2

    .line 101
    invoke-static {v0, v1}, LU0/f;->b(J)F

    .line 102
    .line 103
    .line 104
    move-result p3

    .line 105
    invoke-static {v8, v9}, LU0/f;->b(J)F

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    sub-float/2addr p3, v0

    .line 110
    div-float/2addr p3, p2

    .line 111
    invoke-interface {v7}, LX0/e;->E1()LX0/a$b;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    iget-object p2, p2, LX0/a$b;->a:LX0/b;

    .line 116
    .line 117
    invoke-virtual {p2, p1, p3, p1, p3}, LX0/b;->h(FFFF)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    move-object v11, p0

    .line 125
    check-cast v11, LV0/z;

    .line 126
    .line 127
    invoke-virtual/range {v6 .. v11}, LZ0/c;->g(LX0/e;JFLV0/z;)V

    .line 128
    .line 129
    .line 130
    invoke-interface {v7}, LX0/e;->E1()LX0/a$b;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    iget-object p0, p0, LX0/a$b;->a:LX0/b;

    .line 135
    .line 136
    neg-float p1, p1

    .line 137
    neg-float p2, p3

    .line 138
    invoke-virtual {p0, p1, p2, p1, p2}, LX0/b;->h(FFFF)V

    .line 139
    .line 140
    .line 141
    :cond_7
    :goto_4
    return-void
.end method
