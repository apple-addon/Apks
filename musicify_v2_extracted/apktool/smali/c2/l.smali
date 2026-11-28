.class public final Lc2/l;
.super Lc2/m;
.source "MusicApp"


# virtual methods
.method public final a0(IIII)V
    .locals 5

    .line 1
    iget v0, p0, Lc2/m;->B0:I

    .line 2
    .line 3
    iget v1, p0, Lc2/m;->C0:I

    .line 4
    .line 5
    iget v2, p0, Lc2/m;->x0:I

    .line 6
    .line 7
    iget v3, p0, Lc2/m;->y0:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    add-int/2addr v2, v3

    .line 11
    iget v1, p0, Lc2/j;->w0:I

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    if-lez v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lc2/j;->v0:[Lc2/e;

    .line 17
    .line 18
    aget-object v1, v1, v3

    .line 19
    .line 20
    invoke-virtual {v1}, Lc2/e;->v()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    add-int/2addr v0, v1

    .line 25
    iget-object v1, p0, Lc2/j;->v0:[Lc2/e;

    .line 26
    .line 27
    aget-object v1, v1, v3

    .line 28
    .line 29
    invoke-virtual {v1}, Lc2/e;->p()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v2, v1

    .line 34
    :cond_0
    iget v1, p0, Lc2/e;->e0:I

    .line 35
    .line 36
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget v1, p0, Lc2/e;->f0:I

    .line 41
    .line 42
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/high16 v2, -0x80000000

    .line 47
    .line 48
    const/high16 v4, 0x40000000    # 2.0f

    .line 49
    .line 50
    if-ne p1, v4, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    if-ne p1, v2, :cond_2

    .line 54
    .line 55
    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    if-nez p1, :cond_3

    .line 61
    .line 62
    move p2, v0

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    move p2, v3

    .line 65
    :goto_0
    if-ne p3, v4, :cond_4

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    if-ne p3, v2, :cond_5

    .line 69
    .line 70
    invoke-static {v1, p4}, Ljava/lang/Math;->min(II)I

    .line 71
    .line 72
    .line 73
    move-result p4

    .line 74
    goto :goto_1

    .line 75
    :cond_5
    if-nez p3, :cond_6

    .line 76
    .line 77
    move p4, v1

    .line 78
    goto :goto_1

    .line 79
    :cond_6
    move p4, v3

    .line 80
    :goto_1
    iput p2, p0, Lc2/m;->E0:I

    .line 81
    .line 82
    iput p4, p0, Lc2/m;->F0:I

    .line 83
    .line 84
    invoke-virtual {p0, p2}, Lc2/e;->W(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, p4}, Lc2/e;->R(I)V

    .line 88
    .line 89
    .line 90
    iget p1, p0, Lc2/j;->w0:I

    .line 91
    .line 92
    if-lez p1, :cond_7

    .line 93
    .line 94
    const/4 v3, 0x1

    .line 95
    :cond_7
    iput-boolean v3, p0, Lc2/m;->D0:Z

    .line 96
    .line 97
    return-void
.end method

.method public final f(LV1/d;Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lc2/e;->f(LV1/d;Z)V

    .line 2
    .line 3
    .line 4
    iget p1, p0, Lc2/j;->w0:I

    .line 5
    .line 6
    if-lez p1, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lc2/j;->v0:[Lc2/e;

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    aget-object p1, p1, p2

    .line 12
    .line 13
    invoke-virtual {p1}, Lc2/e;->I()V

    .line 14
    .line 15
    .line 16
    const/high16 v0, 0x3f000000    # 0.5f

    .line 17
    .line 18
    iput v0, p1, Lc2/e;->h0:F

    .line 19
    .line 20
    iput v0, p1, Lc2/e;->g0:F

    .line 21
    .line 22
    sget-object v0, Lc2/d$a;->LEFT:Lc2/d$a;

    .line 23
    .line 24
    invoke-virtual {p1, v0, p0, v0, p2}, Lc2/e;->i(Lc2/d$a;Lc2/e;Lc2/d$a;I)V

    .line 25
    .line 26
    .line 27
    sget-object v0, Lc2/d$a;->RIGHT:Lc2/d$a;

    .line 28
    .line 29
    invoke-virtual {p1, v0, p0, v0, p2}, Lc2/e;->i(Lc2/d$a;Lc2/e;Lc2/d$a;I)V

    .line 30
    .line 31
    .line 32
    sget-object v0, Lc2/d$a;->TOP:Lc2/d$a;

    .line 33
    .line 34
    invoke-virtual {p1, v0, p0, v0, p2}, Lc2/e;->i(Lc2/d$a;Lc2/e;Lc2/d$a;I)V

    .line 35
    .line 36
    .line 37
    sget-object v0, Lc2/d$a;->BOTTOM:Lc2/d$a;

    .line 38
    .line 39
    invoke-virtual {p1, v0, p0, v0, p2}, Lc2/e;->i(Lc2/d$a;Lc2/e;Lc2/d$a;I)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method
