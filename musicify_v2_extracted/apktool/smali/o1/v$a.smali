.class public final Lo1/v$a;
.super Lo1/N;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo1/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# virtual methods
.method public final W0()V
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/N;->M:Lo1/d0;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 4
    .line 5
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 6
    .line 7
    iget-object p0, p0, Lo1/J;->q:Lo1/O;

    .line 8
    .line 9
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lo1/O;->u0()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final e0(Lm1/a;)I
    .locals 6

    .line 1
    iget-object v0, p0, Lo1/N;->M:Lo1/d0;

    .line 2
    .line 3
    iget-object v0, v0, Lo1/d0;->M:Lo1/E;

    .line 4
    .line 5
    iget-object v0, v0, Lo1/E;->j0:Lo1/J;

    .line 6
    .line 7
    iget-object v0, v0, Lo1/J;->q:Lo1/O;

    .line 8
    .line 9
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-boolean v1, v0, Lo1/O;->l:Z

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    iget-object v3, v0, Lo1/O;->U:Lo1/K;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    iget-object v1, v0, Lo1/O;->f:Lo1/J;

    .line 20
    .line 21
    iget-object v4, v1, Lo1/J;->d:Lo1/E$d;

    .line 22
    .line 23
    sget-object v5, Lo1/E$d;->LookaheadMeasuring:Lo1/E$d;

    .line 24
    .line 25
    if-ne v4, v5, :cond_0

    .line 26
    .line 27
    iput-boolean v2, v3, Lo1/a;->f:Z

    .line 28
    .line 29
    iget-boolean v4, v3, Lo1/a;->b:Z

    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    iput-boolean v2, v1, Lo1/J;->f:Z

    .line 34
    .line 35
    iput-boolean v2, v1, Lo1/J;->g:Z

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iput-boolean v2, v3, Lo1/a;->g:Z

    .line 39
    .line 40
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lo1/O;->s()Lo1/v;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v1, v1, Lo1/v;->A0:Lo1/v$a;

    .line 45
    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    iput-boolean v2, v1, Lo1/L;->l:Z

    .line 49
    .line 50
    :cond_2
    invoke-virtual {v0}, Lo1/O;->l()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Lo1/O;->s()Lo1/v;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v0, v0, Lo1/v;->A0:Lo1/v$a;

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    iput-boolean v1, v0, Lo1/L;->l:Z

    .line 63
    .line 64
    :cond_3
    iget-object v0, v3, Lo1/a;->i:Ljava/util/HashMap;

    .line 65
    .line 66
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Ljava/lang/Integer;

    .line 71
    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    goto :goto_1

    .line 79
    :cond_4
    const/high16 v0, -0x80000000

    .line 80
    .line 81
    :goto_1
    iget-object p0, p0, Lo1/N;->W:LF/G;

    .line 82
    .line 83
    invoke-virtual {p0, v0, p1}, LF/G;->h(ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    return v0
.end method

.method public final f(I)I
    .locals 2

    .line 1
    iget-object p0, p0, Lo1/N;->M:Lo1/d0;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/E;->G()Lo1/x;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lo1/x;->a()Lm1/a0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object p0, p0, Lo1/x;->a:Lo1/E;

    .line 14
    .line 15
    iget-object v1, p0, Lo1/E;->i0:Lo1/b0;

    .line 16
    .line 17
    iget-object v1, v1, Lo1/b0;->d:Lo1/d0;

    .line 18
    .line 19
    invoke-virtual {p0}, Lo1/E;->y()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {v0, v1, p0, p1}, Lm1/a0;->k(Lm1/v;Ljava/util/List;I)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0
.end method

.method public final o(I)I
    .locals 2

    .line 1
    iget-object p0, p0, Lo1/N;->M:Lo1/d0;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/E;->G()Lo1/x;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lo1/x;->a()Lm1/a0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object p0, p0, Lo1/x;->a:Lo1/E;

    .line 14
    .line 15
    iget-object v1, p0, Lo1/E;->i0:Lo1/b0;

    .line 16
    .line 17
    iget-object v1, v1, Lo1/b0;->d:Lo1/d0;

    .line 18
    .line 19
    invoke-virtual {p0}, Lo1/E;->y()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {v0, v1, p0, p1}, Lm1/a0;->j(Lm1/v;Ljava/util/List;I)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0
.end method

.method public final v(I)I
    .locals 2

    .line 1
    iget-object p0, p0, Lo1/N;->M:Lo1/d0;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/E;->G()Lo1/x;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lo1/x;->a()Lm1/a0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object p0, p0, Lo1/x;->a:Lo1/E;

    .line 14
    .line 15
    iget-object v1, p0, Lo1/E;->i0:Lo1/b0;

    .line 16
    .line 17
    iget-object v1, v1, Lo1/b0;->d:Lo1/d0;

    .line 18
    .line 19
    invoke-virtual {p0}, Lo1/E;->y()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {v0, v1, p0, p1}, Lm1/a0;->g(Lm1/v;Ljava/util/List;I)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0
.end method

.method public final x(I)I
    .locals 2

    .line 1
    iget-object p0, p0, Lo1/N;->M:Lo1/d0;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/E;->G()Lo1/x;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lo1/x;->a()Lm1/a0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object p0, p0, Lo1/x;->a:Lo1/E;

    .line 14
    .line 15
    iget-object v1, p0, Lo1/E;->i0:Lo1/b0;

    .line 16
    .line 17
    iget-object v1, v1, Lo1/b0;->d:Lo1/d0;

    .line 18
    .line 19
    invoke-virtual {p0}, Lo1/E;->y()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {v0, v1, p0, p1}, Lm1/a0;->l(Lm1/v;Ljava/util/List;I)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0
.end method

.method public final z(J)Lm1/y0;
    .locals 6

    .line 1
    invoke-virtual {p0, p1, p2}, Lm1/y0;->Z(J)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lo1/N;->M:Lo1/d0;

    .line 5
    .line 6
    iget-object v1, v0, Lo1/d0;->M:Lo1/E;

    .line 7
    .line 8
    invoke-virtual {v1}, Lo1/E;->K()LB0/c;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v2, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 13
    .line 14
    iget v1, v1, LB0/c;->c:I

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    if-ge v3, v1, :cond_0

    .line 18
    .line 19
    aget-object v4, v2, v3

    .line 20
    .line 21
    check-cast v4, Lo1/E;

    .line 22
    .line 23
    iget-object v4, v4, Lo1/E;->j0:Lo1/J;

    .line 24
    .line 25
    iget-object v4, v4, Lo1/J;->q:Lo1/O;

    .line 26
    .line 27
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    sget-object v5, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 31
    .line 32
    iput-object v5, v4, Lo1/O;->k:Lo1/E$f;

    .line 33
    .line 34
    add-int/lit8 v3, v3, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, v0, Lo1/d0;->M:Lo1/E;

    .line 38
    .line 39
    iget-object v1, v0, Lo1/E;->Z:Lm1/a0;

    .line 40
    .line 41
    invoke-virtual {v0}, Lo1/E;->y()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v1, p0, v0, p1, p2}, Lm1/a0;->h(Lm1/d0;Ljava/util/List;J)Lm1/b0;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {p0, p1}, Lo1/N;->S0(Lo1/N;Lm1/b0;)V

    .line 50
    .line 51
    .line 52
    return-object p0
.end method
