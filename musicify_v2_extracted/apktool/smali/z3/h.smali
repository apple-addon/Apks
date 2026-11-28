.class public abstract Lz3/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F;


# instance fields
.field public final a:Lz3/M$d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lz3/M$d;

    .line 5
    .line 6
    invoke-direct {v0}, Lz3/M$d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lz3/h;->a:Lz3/M$d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final B()Z
    .locals 6

    .line 1
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    const/4 v4, -0x1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    move p0, v4

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 23
    .line 24
    .line 25
    iget v5, p0, Landroidx/media3/exoplayer/c;->H:I

    .line 26
    .line 27
    if-ne v5, v3, :cond_1

    .line 28
    .line 29
    move v5, v2

    .line 30
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 31
    .line 32
    .line 33
    iget-boolean p0, p0, Landroidx/media3/exoplayer/c;->I:Z

    .line 34
    .line 35
    invoke-virtual {v0, v1, v5, p0}, Lz3/M;->e(IIZ)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    :goto_0
    if-eq p0, v4, :cond_2

    .line 40
    .line 41
    return v3

    .line 42
    :cond_2
    return v2
.end method

.method public final I()V
    .locals 8

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->isPlayingAd()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    :cond_0
    move-object v2, p0

    .line 21
    goto/16 :goto_1

    .line 22
    .line 23
    :cond_1
    invoke-virtual {p0}, Lz3/h;->B()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/16 v4, 0x9

    .line 28
    .line 29
    if-eqz v1, :cond_6

    .line 30
    .line 31
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const/4 v3, -0x1

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    move v1, v3

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 49
    .line 50
    .line 51
    iget v5, v0, Landroidx/media3/exoplayer/c;->H:I

    .line 52
    .line 53
    const/4 v6, 0x1

    .line 54
    if-ne v5, v6, :cond_3

    .line 55
    .line 56
    const/4 v5, 0x0

    .line 57
    :cond_3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 58
    .line 59
    .line 60
    iget-boolean v6, v0, Landroidx/media3/exoplayer/c;->I:Z

    .line 61
    .line 62
    invoke-virtual {v1, v2, v5, v6}, Lz3/M;->e(IIZ)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    :goto_0
    if-ne v1, v3, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0}, Lz3/h;->g()V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-ne v1, v2, :cond_5

    .line 77
    .line 78
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    const/4 v7, 0x1

    .line 88
    move-object v2, p0

    .line 89
    invoke-virtual/range {v2 .. v7}, Lz3/h;->m0(IIJZ)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_5
    move-object v2, p0

    .line 94
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    const/4 v7, 0x0

    .line 100
    move v3, v1

    .line 101
    invoke-virtual/range {v2 .. v7}, Lz3/h;->m0(IIJZ)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_6
    move-object v2, p0

    .line 106
    invoke-virtual {v2}, Lz3/h;->l0()Z

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    if-eqz p0, :cond_7

    .line 111
    .line 112
    invoke-virtual {v2}, Lz3/h;->i()Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    if-eqz p0, :cond_7

    .line 117
    .line 118
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    const/4 v7, 0x0

    .line 128
    invoke-virtual/range {v2 .. v7}, Lz3/h;->m0(IIJZ)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_7
    invoke-virtual {v2}, Lz3/h;->g()V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :goto_1
    invoke-virtual {v2}, Lz3/h;->g()V

    .line 137
    .line 138
    .line 139
    return-void
.end method

.method public final K()J
    .locals 7

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    return-wide v3

    .line 20
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const-wide/16 v5, 0x0

    .line 25
    .line 26
    iget-object p0, p0, Lz3/h;->a:Lz3/M$d;

    .line 27
    .line 28
    invoke-virtual {v1, v2, p0, v5, v6}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-wide v1, v1, Lz3/M$d;->g:J

    .line 33
    .line 34
    cmp-long v1, v1, v3

    .line 35
    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    return-wide v3

    .line 39
    :cond_1
    iget-wide v1, p0, Lz3/M$d;->h:J

    .line 40
    .line 41
    invoke-static {v1, v2}, LC3/d0;->z(J)J

    .line 42
    .line 43
    .line 44
    move-result-wide v1

    .line 45
    iget-wide v3, p0, Lz3/M$d;->g:J

    .line 46
    .line 47
    sub-long/2addr v1, v3

    .line 48
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getContentPosition()J

    .line 49
    .line 50
    .line 51
    move-result-wide v3

    .line 52
    sub-long/2addr v1, v3

    .line 53
    return-wide v1
.end method

.method public final P(Lz3/w;I)V
    .locals 1

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    invoke-static {p1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 8
    .line 9
    invoke-virtual {p0, p2, v0, p1}, Landroidx/media3/exoplayer/c;->s(IILjava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final S(Lz3/w;)V
    .locals 0

    .line 1
    invoke-static {p1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/c;->j0(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final W(Lz3/w;J)V
    .locals 1

    .line 1
    invoke-static {p1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0, p2, p3}, Landroidx/media3/exoplayer/c;->T(Ljava/util/List;IJ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final a0(II)V
    .locals 1

    .line 1
    if-eq p1, p2, :cond_0

    .line 2
    .line 3
    add-int/lit8 v0, p1, 0x1

    .line 4
    .line 5
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0, p2}, Landroidx/media3/exoplayer/c;->b0(III)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final c()Lz3/w;
    .locals 4

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    return-object p0

    .line 16
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const-wide/16 v2, 0x0

    .line 21
    .line 22
    iget-object p0, p0, Lz3/h;->a:Lz3/M$d;

    .line 23
    .line 24
    invoke-virtual {v1, v0, p0, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iget-object p0, p0, Lz3/M$d;->c:Lz3/w;

    .line 29
    .line 30
    return-object p0
.end method

.method public final c0(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 5
    .line 6
    invoke-virtual {p0, v0, p1}, Landroidx/media3/exoplayer/c;->V(ILjava/util/List;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final d()Z
    .locals 6

    .line 1
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    const/4 v4, -0x1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    move p0, v4

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 23
    .line 24
    .line 25
    iget v5, p0, Landroidx/media3/exoplayer/c;->H:I

    .line 26
    .line 27
    if-ne v5, v3, :cond_1

    .line 28
    .line 29
    move v5, v2

    .line 30
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 31
    .line 32
    .line 33
    iget-boolean p0, p0, Landroidx/media3/exoplayer/c;->I:Z

    .line 34
    .line 35
    invoke-virtual {v0, v1, v5, p0}, Lz3/M;->k(IIZ)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    :goto_0
    if-eq p0, v4, :cond_2

    .line 40
    .line 41
    return v3

    .line 42
    :cond_2
    return v2
.end method

.method public final e()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final f()I
    .locals 0

    .line 1
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lz3/M;->o()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final g()V
    .locals 0

    .line 1
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g0()V
    .locals 4

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 5
    .line 6
    .line 7
    const/16 v1, 0xc

    .line 8
    .line 9
    iget-wide v2, v0, Landroidx/media3/exoplayer/c;->l0:J

    .line 10
    .line 11
    invoke-virtual {p0, v1, v2, v3}, Lz3/h;->n0(IJ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final getBufferedPercentage()I
    .locals 8

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lz3/h;->h(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getBufferedPosition()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getDuration()J

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    cmp-long p0, v2, v6

    .line 27
    .line 28
    if-eqz p0, :cond_3

    .line 29
    .line 30
    cmp-long p0, v4, v6

    .line 31
    .line 32
    if-nez p0, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const-wide/16 v6, 0x0

    .line 36
    .line 37
    cmp-long p0, v4, v6

    .line 38
    .line 39
    const/16 v0, 0x64

    .line 40
    .line 41
    if-nez p0, :cond_2

    .line 42
    .line 43
    return v0

    .line 44
    :cond_2
    invoke-static {v2, v3, v4, v5}, LC3/d0;->R(JJ)I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    invoke-static {p0, v1, v0}, LC3/d0;->j(III)I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    return p0

    .line 53
    :cond_3
    :goto_0
    return v1
.end method

.method public final getContentDuration()J
    .locals 4

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    return-wide v0

    .line 20
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const-wide/16 v2, 0x0

    .line 25
    .line 26
    iget-object p0, p0, Lz3/h;->a:Lz3/M$d;

    .line 27
    .line 28
    invoke-virtual {v1, v0, p0, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    iget-wide v0, p0, Lz3/M$d;->n:J

    .line 33
    .line 34
    invoke-static {v0, v1}, LC3/d0;->e0(J)J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    return-wide v0
.end method

.method public final h(I)Z
    .locals 0

    .line 1
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->Q:Lz3/F$a;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lz3/F$a;->a(I)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public final h0()V
    .locals 3

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 5
    .line 6
    .line 7
    iget-wide v0, v0, Landroidx/media3/exoplayer/c;->k0:J

    .line 8
    .line 9
    neg-long v0, v0

    .line 10
    const/16 v2, 0xb

    .line 11
    .line 12
    invoke-virtual {p0, v2, v0, v1}, Lz3/h;->n0(IJ)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final i()Z
    .locals 4

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    iget-object p0, p0, Lz3/h;->a:Lz3/M$d;

    .line 21
    .line 22
    invoke-virtual {v1, v0, p0, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    iget-boolean p0, p0, Lz3/M$d;->j:Z

    .line 27
    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public final isPlaying()Z
    .locals 2

    .line 1
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getPlaybackState()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x3

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getPlayWhenReady()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getPlaybackSuppressionReason()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
.end method

.method public final j(F)V
    .locals 2

    .line 1
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getPlaybackParameters()Lz3/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lz3/E;

    .line 8
    .line 9
    iget v0, v0, Lz3/E;->b:F

    .line 10
    .line 11
    invoke-direct {v1, p1, v0}, Lz3/E;-><init>(FF)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/c;->b(Lz3/E;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final k()Z
    .locals 4

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    iget-object p0, p0, Lz3/h;->a:Lz3/M$d;

    .line 21
    .line 22
    invoke-virtual {v1, v0, p0, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    iget-boolean p0, p0, Lz3/M$d;->i:Z

    .line 27
    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public final l()V
    .locals 2

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p0, v1, v0}, Landroidx/media3/exoplayer/c;->v(II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final l0()Z
    .locals 4

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    iget-object p0, p0, Lz3/h;->a:Lz3/M$d;

    .line 21
    .line 22
    invoke-virtual {v1, v0, p0, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Lz3/M$d;->a()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    return p0
.end method

.method public abstract m0(IIJZ)V
.end method

.method public final n()V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-virtual {p0, v0}, Lz3/h;->o0(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final n0(IJ)V
    .locals 9

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentPosition()J

    .line 5
    .line 6
    .line 7
    move-result-wide v1

    .line 8
    add-long/2addr v1, p2

    .line 9
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getDuration()J

    .line 10
    .line 11
    .line 12
    move-result-wide p2

    .line 13
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    cmp-long v3, p2, v3

    .line 19
    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    invoke-static {v1, v2, p2, p3}, Ljava/lang/Math;->min(JJ)J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    :cond_0
    const-wide/16 p2, 0x0

    .line 27
    .line 28
    invoke-static {v1, v2, p2, p3}, Ljava/lang/Math;->max(JJ)J

    .line 29
    .line 30
    .line 31
    move-result-wide v6

    .line 32
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    const/4 v8, 0x0

    .line 37
    move-object v3, p0

    .line 38
    move v5, p1

    .line 39
    invoke-virtual/range {v3 .. v8}, Lz3/h;->m0(IIJZ)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final o0(I)V
    .locals 12

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, -0x1

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    move v5, v3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 22
    .line 23
    .line 24
    iget v4, v0, Landroidx/media3/exoplayer/c;->H:I

    .line 25
    .line 26
    const/4 v5, 0x1

    .line 27
    if-ne v4, v5, :cond_1

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    :cond_1
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 31
    .line 32
    .line 33
    iget-boolean v5, v0, Landroidx/media3/exoplayer/c;->I:Z

    .line 34
    .line 35
    invoke-virtual {v1, v2, v4, v5}, Lz3/M;->k(IIZ)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    move v5, v1

    .line 40
    :goto_0
    if-ne v5, v3, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lz3/h;->g()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-ne v5, v1, :cond_3

    .line 51
    .line 52
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    const/4 v11, 0x1

    .line 62
    move-object v6, p0

    .line 63
    move v8, p1

    .line 64
    invoke-virtual/range {v6 .. v11}, Lz3/h;->m0(IIJZ)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_3
    move-object v4, p0

    .line 69
    move v6, p1

    .line 70
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    const/4 v9, 0x0

    .line 76
    invoke-virtual/range {v4 .. v9}, Lz3/h;->m0(IIJZ)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final pause()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/c;->setPlayWhenReady(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final play()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/c;->setPlayWhenReady(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final r(Lz3/w;)V
    .locals 0

    .line 1
    invoke-static {p1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/c;->j0(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final seekTo(IJ)V
    .locals 6

    const/16 v2, 0xa

    const/4 v5, 0x0

    move-object v0, p0

    move v1, p1

    move-wide v3, p2

    .line 1
    invoke-virtual/range {v0 .. v5}, Lz3/h;->m0(IIJZ)V

    return-void
.end method

.method public final seekTo(J)V
    .locals 7

    .line 2
    move-object v0, p0

    check-cast v0, Landroidx/media3/exoplayer/c;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    move-result v2

    const/4 v6, 0x0

    const/4 v3, 0x5

    move-object v1, p0

    move-wide v4, p1

    .line 3
    invoke-virtual/range {v1 .. v6}, Lz3/h;->m0(IIJZ)V

    return-void
.end method

.method public final seekToDefaultPosition()V
    .locals 7

    .line 1
    move-object v0, p0

    check-cast v0, Landroidx/media3/exoplayer/c;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    move-result v2

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v6, 0x0

    const/4 v3, 0x4

    move-object v1, p0

    .line 2
    invoke-virtual/range {v1 .. v6}, Lz3/h;->m0(IIJZ)V

    return-void
.end method

.method public final seekToDefaultPosition(I)V
    .locals 6

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v5, 0x0

    const/16 v2, 0xa

    move-object v0, p0

    move v1, p1

    .line 3
    invoke-virtual/range {v0 .. v5}, Lz3/h;->m0(IIJZ)V

    return-void
.end method

.method public final t(I)V
    .locals 1

    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, Landroidx/media3/exoplayer/c;->v(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final w()V
    .locals 9

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->isPlayingAd()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    :cond_0
    move-object v3, p0

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-virtual {p0}, Lz3/h;->d()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {p0}, Lz3/h;->l0()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v5, 0x7

    .line 31
    if-eqz v2, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0}, Lz3/h;->k()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0, v5}, Lz3/h;->o0(I)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    invoke-virtual {p0}, Lz3/h;->g()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_3
    if-eqz v1, :cond_4

    .line 50
    .line 51
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentPosition()J

    .line 52
    .line 53
    .line 54
    move-result-wide v1

    .line 55
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 56
    .line 57
    .line 58
    iget-wide v3, v0, Landroidx/media3/exoplayer/c;->m0:J

    .line 59
    .line 60
    cmp-long v1, v1, v3

    .line 61
    .line 62
    if-gtz v1, :cond_4

    .line 63
    .line 64
    invoke-virtual {p0, v5}, Lz3/h;->o0(I)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    const/4 v8, 0x0

    .line 73
    const-wide/16 v6, 0x0

    .line 74
    .line 75
    move-object v3, p0

    .line 76
    invoke-virtual/range {v3 .. v8}, Lz3/h;->m0(IIJZ)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :goto_0
    invoke-virtual {v3}, Lz3/h;->g()V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final y()V
    .locals 12

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, -0x1

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    move v5, v3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 22
    .line 23
    .line 24
    iget v4, v0, Landroidx/media3/exoplayer/c;->H:I

    .line 25
    .line 26
    const/4 v5, 0x1

    .line 27
    if-ne v4, v5, :cond_1

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    :cond_1
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 31
    .line 32
    .line 33
    iget-boolean v5, v0, Landroidx/media3/exoplayer/c;->I:Z

    .line 34
    .line 35
    invoke-virtual {v1, v2, v4, v5}, Lz3/M;->e(IIZ)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    move v5, v1

    .line 40
    :goto_0
    if-ne v5, v3, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lz3/h;->g()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    const/16 v6, 0x8

    .line 51
    .line 52
    if-ne v5, v1, :cond_3

    .line 53
    .line 54
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    const/4 v11, 0x1

    .line 64
    move v8, v6

    .line 65
    move-object v6, p0

    .line 66
    invoke-virtual/range {v6 .. v11}, Lz3/h;->m0(IIJZ)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_3
    move-object v4, p0

    .line 71
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    const/4 v9, 0x0

    .line 77
    invoke-virtual/range {v4 .. v9}, Lz3/h;->m0(IIJZ)V

    .line 78
    .line 79
    .line 80
    return-void
.end method
