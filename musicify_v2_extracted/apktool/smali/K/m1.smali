.class public final LK/m1;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B;
.implements Lo1/G0;


# instance fields
.field public L:LK/p1;

.field public M:Z


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 4

    .line 1
    invoke-static {p1}, Lw1/H;->r(Lw1/L;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lw1/n;

    .line 5
    .line 6
    new-instance v1, LK/k1;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, p0, v2}, LK/k1;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    new-instance v2, LK/l1;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct {v2, p0, v3}, LK/l1;-><init>(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Lw1/n;-><init>(Loi/a;Loi/a;)V

    .line 19
    .line 20
    .line 21
    iget-boolean p0, p0, LK/m1;->M:Z

    .line 22
    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    sget-object p0, Lw1/D;->v:Lw1/K;

    .line 26
    .line 27
    sget-object v1, Lw1/H;->a:[Lvi/l;

    .line 28
    .line 29
    const/16 v2, 0xd

    .line 30
    .line 31
    aget-object v1, v1, v2

    .line 32
    .line 33
    invoke-interface {p1, p0, v0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    sget-object p0, Lw1/D;->u:Lw1/K;

    .line 38
    .line 39
    sget-object v1, Lw1/H;->a:[Lvi/l;

    .line 40
    .line 41
    const/16 v2, 0xc

    .line 42
    .line 43
    aget-object v1, v1, v2

    .line 44
    .line 45
    invoke-interface {p1, p0, v0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final h(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    iget-boolean p0, p0, LK/m1;->M:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const p3, 0x7fffffff

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-interface {p2, p3}, Lm1/u;->v(I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public final k(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    iget-boolean p0, p0, LK/m1;->M:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const p3, 0x7fffffff

    .line 7
    .line 8
    .line 9
    :goto_0
    invoke-interface {p2, p3}, Lm1/u;->o(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final n(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    iget-boolean p0, p0, LK/m1;->M:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const p3, 0x7fffffff

    .line 7
    .line 8
    .line 9
    :goto_0
    invoke-interface {p2, p3}, Lm1/u;->f(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 9

    .line 1
    iget-boolean v0, p0, LK/m1;->M:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LO/D0;->Vertical:LO/D0;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v0, LO/D0;->Horizontal:LO/D0;

    .line 9
    .line 10
    :goto_0
    invoke-static {p3, p4, v0}, Ls7/x;->c(JLO/D0;)V

    .line 11
    .line 12
    .line 13
    iget-boolean v0, p0, LK/m1;->M:Z

    .line 14
    .line 15
    const v1, 0x7fffffff

    .line 16
    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    move v7, v1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-static {p3, p4}, LO1/a;->g(J)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    move v7, v0

    .line 27
    :goto_1
    iget-boolean v0, p0, LK/m1;->M:Z

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-static {p3, p4}, LO1/a;->h(J)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    :cond_2
    move v5, v1

    .line 36
    const/4 v4, 0x0

    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v8, 0x5

    .line 39
    move-wide v2, p3

    .line 40
    invoke-static/range {v2 .. v8}, LO1/a;->a(JIIIII)J

    .line 41
    .line 42
    .line 43
    move-result-wide p3

    .line 44
    invoke-interface {p2, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    iget p3, p2, Lm1/y0;->a:I

    .line 49
    .line 50
    invoke-static {v2, v3}, LO1/a;->h(J)I

    .line 51
    .line 52
    .line 53
    move-result p4

    .line 54
    if-le p3, p4, :cond_3

    .line 55
    .line 56
    move p3, p4

    .line 57
    :cond_3
    iget p4, p2, Lm1/y0;->b:I

    .line 58
    .line 59
    invoke-static {v2, v3}, LO1/a;->g(J)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-le p4, v0, :cond_4

    .line 64
    .line 65
    move p4, v0

    .line 66
    :cond_4
    iget v0, p2, Lm1/y0;->b:I

    .line 67
    .line 68
    sub-int/2addr v0, p4

    .line 69
    iget v1, p2, Lm1/y0;->a:I

    .line 70
    .line 71
    sub-int/2addr v1, p3

    .line 72
    iget-boolean v2, p0, LK/m1;->M:Z

    .line 73
    .line 74
    if-eqz v2, :cond_5

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_5
    move v0, v1

    .line 78
    :goto_2
    iget-object v1, p0, LK/m1;->L:LK/p1;

    .line 79
    .line 80
    invoke-virtual {v1, v0}, LK/p1;->f(I)V

    .line 81
    .line 82
    .line 83
    iget-object v1, p0, LK/m1;->L:LK/p1;

    .line 84
    .line 85
    iget-boolean v2, p0, LK/m1;->M:Z

    .line 86
    .line 87
    if-eqz v2, :cond_6

    .line 88
    .line 89
    move v2, p4

    .line 90
    goto :goto_3

    .line 91
    :cond_6
    move v2, p3

    .line 92
    :goto_3
    iget-object v1, v1, LK/p1;->b:Lz0/A0;

    .line 93
    .line 94
    invoke-virtual {v1, v2}, Lz0/q1;->f(I)V

    .line 95
    .line 96
    .line 97
    iget-object v1, p0, LK/m1;->L:LK/p1;

    .line 98
    .line 99
    iget-boolean v2, p0, LK/m1;->M:Z

    .line 100
    .line 101
    if-eqz v2, :cond_7

    .line 102
    .line 103
    iget v2, p2, Lm1/y0;->b:I

    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_7
    iget v2, p2, Lm1/y0;->a:I

    .line 107
    .line 108
    :goto_4
    iget-object v1, v1, LK/p1;->c:Lz0/A0;

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Lz0/q1;->f(I)V

    .line 111
    .line 112
    .line 113
    new-instance v1, LK/j1;

    .line 114
    .line 115
    invoke-direct {v1, p0, v0, p2}, LK/j1;-><init>(LK/m1;ILm1/y0;)V

    .line 116
    .line 117
    .line 118
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 119
    .line 120
    invoke-interface {p1, p3, p4, p0, v1}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    return-object p0
.end method

.method public final s(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    iget-boolean p0, p0, LK/m1;->M:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const p3, 0x7fffffff

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-interface {p2, p3}, Lm1/u;->x(I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method
