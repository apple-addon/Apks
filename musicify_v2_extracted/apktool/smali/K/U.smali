.class public final LK/U;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LQ/k;LK/B0;ZLw1/l;Loi/a;)LO0/i;
    .locals 9

    .line 1
    instance-of v0, p2, LK/I0;

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object v3, p2

    .line 7
    check-cast v3, LK/I0;

    .line 8
    .line 9
    new-instance v1, LK/O;

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    move-object v2, p1

    .line 13
    move v5, p3

    .line 14
    move-object v7, p4

    .line 15
    move-object v8, p5

    .line 16
    invoke-direct/range {v1 .. v8}, LK/O;-><init>(LQ/k;LK/I0;ZZLjava/lang/String;Lw1/l;Loi/a;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v2, p1

    .line 21
    move v5, p3

    .line 22
    move-object v7, p4

    .line 23
    move-object v8, p5

    .line 24
    if-nez p2, :cond_1

    .line 25
    .line 26
    new-instance v1, LK/O;

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-direct/range {v1 .. v8}, LK/O;-><init>(LQ/k;LK/I0;ZZLjava/lang/String;Lw1/l;Loi/a;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    invoke-static {p1, v2, p2}, LK/E0;->a(LO0/i;LQ/k;LK/B0;)LO0/i;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v1, LK/O;

    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-direct/range {v1 .. v8}, LK/O;-><init>(LQ/k;LK/I0;ZZLjava/lang/String;Lw1/l;Loi/a;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    new-instance p3, LK/S;

    .line 55
    .line 56
    invoke-direct {p3, p2, v5, v7, v8}, LK/S;-><init>(LK/B0;ZLw1/l;Loi/a;)V

    .line 57
    .line 58
    .line 59
    sget-object p2, Lp1/G0;->a:Lp1/G0$a;

    .line 60
    .line 61
    invoke-static {p1, p2, p3}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    :goto_0
    invoke-interface {p0, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method public static synthetic b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;
    .locals 6

    .line 1
    and-int/lit8 v0, p6, 0x4

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x1

    .line 6
    :cond_0
    move v3, p3

    .line 7
    and-int/lit8 p3, p6, 0x10

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    const/4 p4, 0x0

    .line 12
    :cond_1
    move-object v0, p0

    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v4, p4

    .line 16
    move-object v5, p5

    .line 17
    invoke-static/range {v0 .. v5}, LK/U;->a(LO0/i;LQ/k;LK/B0;ZLw1/l;Loi/a;)LO0/i;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;
    .locals 8

    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    :cond_0
    move v4, p1

    .line 7
    and-int/lit8 p1, p5, 0x2

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    move-object v5, v0

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move-object v5, p2

    .line 15
    :goto_0
    and-int/lit8 p1, p5, 0x4

    .line 16
    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_2
    move-object v6, p3

    .line 22
    :goto_1
    new-instance v0, LK/O;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x1

    .line 26
    const/4 v1, 0x0

    .line 27
    move-object v7, p4

    .line 28
    invoke-direct/range {v0 .. v7}, LK/O;-><init>(LQ/k;LK/I0;ZZLjava/lang/String;Lw1/l;Loi/a;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;
    .locals 7

    .line 1
    and-int/lit8 v0, p6, 0x4

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x1

    .line 6
    :cond_0
    move v4, p3

    .line 7
    and-int/lit8 p3, p6, 0x40

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    const/4 p4, 0x0

    .line 12
    :cond_1
    move-object v6, p4

    .line 13
    if-eqz p2, :cond_2

    .line 14
    .line 15
    new-instance v0, LK/Y;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    move-object v1, p1

    .line 19
    move-object v2, p2

    .line 20
    move-object v5, p5

    .line 21
    invoke-direct/range {v0 .. v6}, LK/Y;-><init>(LQ/k;LK/I0;ZZLoi/a;Loi/a;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_2
    move-object v1, p1

    .line 26
    move-object v2, p2

    .line 27
    move-object v5, p5

    .line 28
    if-nez v2, :cond_3

    .line 29
    .line 30
    new-instance v0, LK/Y;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-direct/range {v0 .. v6}, LK/Y;-><init>(LQ/k;LK/I0;ZZLoi/a;Loi/a;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 39
    .line 40
    if-eqz v1, :cond_4

    .line 41
    .line 42
    invoke-static {p1, v1, v2}, LK/E0;->a(LO0/i;LQ/k;LK/B0;)LO0/i;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance v0, LK/Y;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-direct/range {v0 .. v6}, LK/Y;-><init>(LQ/k;LK/I0;ZZLoi/a;Loi/a;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {p1, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    goto :goto_0

    .line 58
    :cond_4
    new-instance p2, LK/T;

    .line 59
    .line 60
    invoke-direct {p2, v2, v4, v5, v6}, LK/T;-><init>(Lw0/D3;ZLoi/a;Loi/a;)V

    .line 61
    .line 62
    .line 63
    sget-object p3, Lp1/G0;->a:Lp1/G0$a;

    .line 64
    .line 65
    invoke-static {p1, p3, p2}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    :goto_0
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0
.end method

.method public static e(LO0/i;Loi/a;Loi/a;)LO0/i;
    .locals 7

    .line 1
    new-instance v0, LK/Y;

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v4, 0x1

    .line 7
    move-object v6, p1

    .line 8
    move-object v5, p2

    .line 9
    invoke-direct/range {v0 .. v6}, LK/Y;-><init>(LQ/k;LK/I0;ZZLoi/a;Loi/a;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static final f(Landroid/view/KeyEvent;)Z
    .locals 4

    .line 1
    invoke-static {p0}, Lg1/c;->i(Landroid/view/KeyEvent;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sget p0, Lg1/a;->F:I

    .line 6
    .line 7
    sget-wide v2, Lg1/a;->h:J

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, Lg1/a;->a(JJ)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_1

    .line 14
    .line 15
    sget-wide v2, Lg1/a;->r:J

    .line 16
    .line 17
    invoke-static {v0, v1, v2, v3}, Lg1/a;->a(JJ)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_1

    .line 22
    .line 23
    sget-wide v2, Lg1/a;->E:J

    .line 24
    .line 25
    invoke-static {v0, v1, v2, v3}, Lg1/a;->a(JJ)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    sget-wide v2, Lg1/a;->q:J

    .line 32
    .line 33
    invoke-static {v0, v1, v2, v3}, Lg1/a;->a(JJ)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p0, 0x0

    .line 41
    return p0

    .line 42
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 43
    return p0
.end method
