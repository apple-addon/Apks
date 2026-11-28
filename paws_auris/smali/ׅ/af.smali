.class public abstract Lׅ/af;
.super Lׅ/pd;
.source "_"


# virtual methods
.method public R0(Lׅ/z22;ZLׅ/xc;I)Z
    .locals 8

    .line 1
    iget-object p2, p0, Lׅ/sd;->р:Lׅ/rj0;

    .line 2
    .line 3
    check-cast p2, Lׅ/z62;

    .line 4
    .line 5
    invoke-virtual {p0, p4, p1}, Lׅ/yc;->x0(ILׅ/z22;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    const-wide/16 v3, 0x0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    cmp-long p4, v1, v3

    .line 13
    .line 14
    if-eqz p4, :cond_4

    .line 15
    .line 16
    iget-object p4, p0, Lׅ/sd;->p:Lׅ/c81;

    .line 17
    .line 18
    instance-of v0, p4, Lׅ/j0;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    check-cast p4, Lׅ/j0;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object p4, v3

    .line 27
    :goto_0
    if-eqz p4, :cond_1

    .line 28
    .line 29
    iget-object p4, p4, Lׅ/j0;->B:Lׅ/w71;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-object p4, v3

    .line 33
    :goto_1
    instance-of v0, p4, Lׅ/sa0;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    move-object v3, p4

    .line 38
    check-cast v3, Lׅ/sa0;

    .line 39
    .line 40
    :cond_2
    move-object p4, v3

    .line 41
    const/4 v7, 0x1

    .line 42
    if-eqz p4, :cond_3

    .line 43
    .line 44
    iget v0, p2, Lׅ/h0;->d:I

    .line 45
    .line 46
    int-to-float v0, v0

    .line 47
    iget v3, p2, Lׅ/h0;->О:I

    .line 48
    .line 49
    int-to-float v3, v3

    .line 50
    div-float/2addr v0, v3

    .line 51
    float-to-double v3, v0

    .line 52
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 53
    .line 54
    .line 55
    move-result-wide v3

    .line 56
    double-to-int v0, v3

    .line 57
    iget v3, p2, Lׅ/h0;->p:I

    .line 58
    .line 59
    add-int/2addr v0, v7

    .line 60
    mul-int v0, v0, v3

    .line 61
    .line 62
    iget-object v4, p2, Lׅ/rj0;->B:Lׅ/u9;

    .line 63
    .line 64
    invoke-virtual {v4}, Lׅ/u9;->B()I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    sub-int/2addr v4, v3

    .line 69
    invoke-static {p1, v4}, Ljava/lang/Math;->max(II)I

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    iget p1, p3, Lׅ/f71;->x:I

    .line 74
    .line 75
    iget-object v3, p2, Lׅ/rj0;->B:Lׅ/u9;

    .line 76
    .line 77
    invoke-virtual {v3}, Lׅ/u9;->А()I

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    add-int/2addr v3, v0

    .line 82
    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    move-object v0, p3

    .line 87
    check-cast v0, Lׅ/wc;

    .line 88
    .line 89
    const/4 v3, -0x1

    .line 90
    const/4 v6, 0x1

    .line 91
    invoke-interface/range {v0 .. v6}, Lׅ/wc;->А(JIIIZ)I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    const/4 p3, -0x1

    .line 96
    if-eq p1, p3, :cond_3

    .line 97
    .line 98
    invoke-virtual {p4, p1, p2}, Lׅ/sa0;->В(ILׅ/v61;)V

    .line 99
    .line 100
    .line 101
    :cond_3
    return v7

    .line 102
    :cond_4
    return p1
.end method
