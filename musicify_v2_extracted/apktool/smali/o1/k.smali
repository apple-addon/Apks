.class public final Lo1/k;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LB0/c;LO0/i$c;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lo1/E;->K()LB0/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget v0, p1, LB0/c;->c:I

    .line 10
    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    iget-object p1, p1, LB0/c;->a:[Ljava/lang/Object;

    .line 14
    .line 15
    array-length v1, p1

    .line 16
    if-ge v0, v1, :cond_0

    .line 17
    .line 18
    :goto_0
    if-ltz v0, :cond_0

    .line 19
    .line 20
    aget-object v1, p1, v0

    .line 21
    .line 22
    check-cast v1, Lo1/E;

    .line 23
    .line 24
    iget-object v1, v1, Lo1/E;->i0:Lo1/b0;

    .line 25
    .line 26
    iget-object v1, v1, Lo1/b0;->f:LO0/i$c;

    .line 27
    .line 28
    invoke-virtual {p0, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v0, v0, -0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-void
.end method

.method public static final b(LB0/c;)LO0/i$c;
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    iget v0, p0, LB0/c;->c:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 9
    .line 10
    invoke-virtual {p0, v0}, LB0/c;->t(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, LO0/i$c;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public static final c(LO0/i$c;)Lo1/B;
    .locals 2

    .line 1
    iget v0, p0, LO0/i$c;->c:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    instance-of v0, p0, Lo1/B;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p0, Lo1/B;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    instance-of v0, p0, Lo1/m;

    .line 16
    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    check-cast p0, Lo1/m;

    .line 20
    .line 21
    iget-object p0, p0, Lo1/m;->M:LO0/i$c;

    .line 22
    .line 23
    :goto_0
    if-eqz p0, :cond_3

    .line 24
    .line 25
    instance-of v0, p0, Lo1/B;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    check-cast p0, Lo1/B;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_1
    instance-of v0, p0, Lo1/m;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    iget v0, p0, LO0/i$c;->c:I

    .line 37
    .line 38
    and-int/lit8 v0, v0, 0x2

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    check-cast p0, Lo1/m;

    .line 43
    .line 44
    iget-object p0, p0, Lo1/m;->M:LO0/i$c;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    return-object v1
.end method

.method public static final d(Lo1/j;)V
    .locals 4

    .line 1
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-boolean v0, p0, Lo1/E;->W:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroidx/compose/ui/platform/a;

    .line 15
    .line 16
    iget-object v0, v0, Landroidx/compose/ui/platform/a;->q0:LP0/b;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v1, v0, LP0/b;->d:Lx1/d;

    .line 21
    .line 22
    iget-object v1, v1, Lx1/d;->a:Lx1/a;

    .line 23
    .line 24
    iget v2, p0, Lo1/E;->b:I

    .line 25
    .line 26
    new-instance v3, LP0/d;

    .line 27
    .line 28
    invoke-direct {v3, v0, p0}, LP0/d;-><init>(LP0/b;Lo1/E;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2, v3}, Lx1/a;->e(ILoi/r;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    return-void
.end method

.method public static final e(Lo1/j;I)Lo1/d0;
    .locals 2

    .line 1
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, LO0/i$c;->h:Lo1/d0;

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lo1/d0;->n1()LO0/i$c;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eq v1, p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-static {p1}, Lo1/h0;->g(I)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    iget-object p0, v0, Lo1/d0;->U:Lo1/d0;

    .line 24
    .line 25
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1
    :goto_0
    return-object v0
.end method

.method public static final f(Lo1/j;)Lo1/d0;
    .locals 1

    .line 1
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "Cannot get LayoutCoordinates, Modifier.Node is not attached."

    .line 10
    .line 11
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x2

    .line 15
    invoke-static {p0, v0}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    const-string v0, "LayoutCoordinates is not attached."

    .line 28
    .line 29
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-object p0
.end method

.method public static final g(Lo1/j;)Lo1/E;
    .locals 0

    .line 1
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, LO0/i$c;->h:Lo1/d0;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string p0, "Cannot obtain node coordinator. Is the Modifier.Node attached?"

    .line 13
    .line 14
    invoke-static {p0}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    throw p0
.end method

.method public static final h(Lo1/j;)Lo1/q0;
    .locals 0

    .line 1
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string p0, "This node does not have an owner."

    .line 11
    .line 12
    invoke-static {p0}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    throw p0
.end method
