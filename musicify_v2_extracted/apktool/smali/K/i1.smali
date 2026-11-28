.class public final LK/i1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(LO0/i;LK/p1;I)LO0/i;
    .locals 1

    .line 1
    and-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    const/4 p2, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move p2, v0

    .line 9
    :goto_0
    invoke-static {p0, p1, p2, v0}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final b(Lz0/n;)LK/p1;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    sget-object v2, LK/p1;->j:LL0/u;

    .line 5
    .line 6
    invoke-interface {p0, v0}, Lz0/n;->e(I)Z

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    if-nez v3, :cond_0

    .line 15
    .line 16
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 17
    .line 18
    if-ne v4, v3, :cond_1

    .line 19
    .line 20
    :cond_0
    new-instance v4, LK/h1;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v4, v3}, LK/h1;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p0, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    check-cast v4, Loi/a;

    .line 30
    .line 31
    invoke-static {v1, v2, v4, p0, v0}, LL0/d;->b([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, LK/p1;

    .line 36
    .line 37
    return-object p0
.end method

.method public static c(LO0/i;LK/p1;ZZ)LO0/i;
    .locals 10

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    sget-object v0, LO/D0;->Vertical:LO/D0;

    .line 4
    .line 5
    :goto_0
    move-object v4, v0

    .line 6
    goto :goto_1

    .line 7
    :cond_0
    sget-object v0, LO/D0;->Horizontal:LO/D0;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :goto_1
    iget-object v6, p1, LK/p1;->d:LQ/l;

    .line 11
    .line 12
    sget v0, LK/X;->a:F

    .line 13
    .line 14
    sget-object v0, LO/D0;->Vertical:LO/D0;

    .line 15
    .line 16
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 17
    .line 18
    if-ne v4, v0, :cond_1

    .line 19
    .line 20
    sget-object v0, LK/x1;->a:LK/x1;

    .line 21
    .line 22
    invoke-static {v1, v0}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_2

    .line 27
    :cond_1
    sget-object v0, LK/q0;->a:LK/q0;

    .line 28
    .line 29
    invoke-static {v1, v0}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :goto_2
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    new-instance v1, LK/q1;

    .line 38
    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v9, 0x1

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v2, 0x0

    .line 43
    move-object v5, p1

    .line 44
    move v8, p2

    .line 45
    invoke-direct/range {v1 .. v9}, LK/q1;-><init>(LK/X0;LO/f0;LO/D0;LO/e1;LQ/l;LX/p;ZZ)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p0, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    new-instance p1, LK/t1;

    .line 53
    .line 54
    invoke-direct {p1, v5, p3}, LK/t1;-><init>(LK/p1;Z)V

    .line 55
    .line 56
    .line 57
    invoke-interface {p0, p1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method
