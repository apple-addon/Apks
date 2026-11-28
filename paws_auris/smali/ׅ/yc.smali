.class public abstract Lׅ/yc;
.super Lׅ/sd;
.source "_"


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 2
    .line 3
    check-cast v0, Lׅ/xc;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/xc;->e:Lׅ/c5;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Lׅ/c5;

    .line 10
    .line 11
    const/16 v2, 0xd

    .line 12
    .line 13
    invoke-direct {v1, v2, v0}, Lׅ/c5;-><init>(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, v0, Lׅ/xc;->e:Lׅ/c5;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 19
    .line 20
    invoke-static {v0, v1}, Lׅ/yu0;->t(Lׅ/rj0;Lׅ/y61;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public n0(JILׅ/sd;Z)I
    .locals 7

    .line 1
    iget-object p4, p0, Lׅ/sd;->О:Lׅ/em0;

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    cmp-long v2, p1, v0

    .line 6
    .line 7
    if-eqz v2, :cond_2

    .line 8
    .line 9
    const-wide/16 v0, -0x2

    .line 10
    .line 11
    cmp-long v2, p1, v0

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    if-eqz p4, :cond_1

    .line 17
    .line 18
    iget-boolean v0, p4, Lׅ/em0;->Х:Z

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-wide v0, p4, Lׅ/em0;->H:J

    .line 23
    .line 24
    cmp-long v2, v0, p1

    .line 25
    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    iget p1, p4, Lׅ/em0;->Р:I

    .line 29
    .line 30
    return p1

    .line 31
    :cond_1
    iget-object p4, p0, Lׅ/sd;->P:Lׅ/md;

    .line 32
    .line 33
    move-object v0, p4

    .line 34
    check-cast v0, Lׅ/xc;

    .line 35
    .line 36
    iget-object p4, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 37
    .line 38
    iget-object v1, p4, Lׅ/rj0;->B:Lׅ/u9;

    .line 39
    .line 40
    invoke-virtual {v1}, Lׅ/u9;->B()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    iget-object p4, p4, Lׅ/rj0;->B:Lׅ/u9;

    .line 45
    .line 46
    invoke-virtual {p4}, Lׅ/u9;->А()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    move-wide v1, p1

    .line 51
    move v3, p3

    .line 52
    move v6, p5

    .line 53
    invoke-virtual/range {v0 .. v6}, Lׅ/xc;->В(JIIIZ)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    return p1

    .line 58
    :cond_2
    :goto_0
    const/4 p1, -0x1

    .line 59
    return p1
.end method

.method public final x0(ILׅ/z22;)J
    .locals 7

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object v2, p2, Lׅ/z22;->W:Lׅ/ci1;

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 8
    .line 9
    iget-object v3, v3, Lׅ/tj1;->В:Lׅ/ci1;

    .line 10
    .line 11
    invoke-interface {v2, v3}, Lׅ/ci1;->q(Lׅ/ci1;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p2}, Lׅ/z22;->X()J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-wide v2, v0

    .line 23
    :goto_0
    iget-object p2, p0, Lׅ/sd;->P:Lׅ/md;

    .line 24
    .line 25
    check-cast p2, Lׅ/xc;

    .line 26
    .line 27
    invoke-virtual {p2}, Lׅ/xc;->h()J

    .line 28
    .line 29
    .line 30
    move-result-wide v4

    .line 31
    cmp-long v6, v4, v2

    .line 32
    .line 33
    if-eqz v6, :cond_5

    .line 34
    .line 35
    invoke-virtual {p2, v2, v3}, Lׅ/xc;->z(J)V

    .line 36
    .line 37
    .line 38
    iget p2, p0, Lׅ/sd;->x:I

    .line 39
    .line 40
    const/4 v4, 0x4

    .line 41
    if-ne p2, v4, :cond_5

    .line 42
    .line 43
    iget-object p2, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 44
    .line 45
    invoke-virtual {p2}, Lׅ/rj0;->g()Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_5

    .line 50
    .line 51
    invoke-static {p2}, Lׅ/yu0;->с(Lׅ/rj0;)Lׅ/n82;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    if-eqz p2, :cond_4

    .line 56
    .line 57
    iget-object p2, p2, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p2, [Lׅ/x61;

    .line 60
    .line 61
    if-eqz p2, :cond_4

    .line 62
    .line 63
    array-length v0, p2

    .line 64
    add-int/lit8 v0, v0, -0x1

    .line 65
    .line 66
    if-ltz v0, :cond_4

    .line 67
    .line 68
    :goto_1
    add-int/lit8 v1, v0, -0x1

    .line 69
    .line 70
    aget-object v0, p2, v0

    .line 71
    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    iget-boolean v4, v0, Lׅ/x61;->x:Z

    .line 75
    .line 76
    if-nez v4, :cond_2

    .line 77
    .line 78
    iget-object v4, v0, Lׅ/x61;->A:Landroid/view/View;

    .line 79
    .line 80
    instance-of v5, v4, Lׅ/j71;

    .line 81
    .line 82
    if-eqz v5, :cond_2

    .line 83
    .line 84
    iget v0, v0, Lׅ/x61;->В:I

    .line 85
    .line 86
    if-lt v0, p1, :cond_1

    .line 87
    .line 88
    move-object v0, v4

    .line 89
    check-cast v0, Lׅ/j71;

    .line 90
    .line 91
    invoke-interface {v0}, Lׅ/j71;->B()J

    .line 92
    .line 93
    .line 94
    move-result-wide v5

    .line 95
    cmp-long v0, v5, v2

    .line 96
    .line 97
    if-nez v0, :cond_1

    .line 98
    .line 99
    const/4 v0, 0x1

    .line 100
    goto :goto_2

    .line 101
    :cond_1
    const/4 v0, 0x0

    .line 102
    :goto_2
    invoke-virtual {v4, v0}, Landroid/view/View;->setActivated(Z)V

    .line 103
    .line 104
    .line 105
    :cond_2
    if-gez v1, :cond_3

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_3
    move v0, v1

    .line 109
    goto :goto_1

    .line 110
    :cond_4
    :goto_3
    return-wide v2

    .line 111
    :cond_5
    return-wide v0
.end method

.method public final Х(Lׅ/xn0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 2
    .line 3
    check-cast v0, Lׅ/xc;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/xc;->E(Lׅ/xn0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
