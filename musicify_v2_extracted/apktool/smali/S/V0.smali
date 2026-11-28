.class public final LS/V0;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B;


# instance fields
.field public L:LS/R0;


# virtual methods
.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 8

    .line 1
    iget-object v0, p0, LS/V0;->L:LS/R0;

    .line 2
    .line 3
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, LS/R0;->c(LO1/n;)F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, LS/V0;->L:LS/R0;

    .line 12
    .line 13
    invoke-interface {v1}, LS/R0;->d()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, LS/V0;->L:LS/R0;

    .line 18
    .line 19
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-interface {v2, v3}, LS/R0;->b(LO1/n;)F

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iget-object p0, p0, LS/V0;->L:LS/R0;

    .line 28
    .line 29
    invoke-interface {p0}, LS/R0;->a()F

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    const/4 v3, 0x0

    .line 34
    int-to-float v4, v3

    .line 35
    invoke-static {v0, v4}, LO1/f;->a(FF)I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    const/4 v6, 0x1

    .line 40
    if-ltz v5, :cond_0

    .line 41
    .line 42
    move v5, v6

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move v5, v3

    .line 45
    :goto_0
    invoke-static {v1, v4}, LO1/f;->a(FF)I

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    if-ltz v7, :cond_1

    .line 50
    .line 51
    move v7, v6

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move v7, v3

    .line 54
    :goto_1
    and-int/2addr v5, v7

    .line 55
    invoke-static {v2, v4}, LO1/f;->a(FF)I

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-ltz v7, :cond_2

    .line 60
    .line 61
    move v7, v6

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    move v7, v3

    .line 64
    :goto_2
    and-int/2addr v5, v7

    .line 65
    invoke-static {p0, v4}, LO1/f;->a(FF)I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-ltz v4, :cond_3

    .line 70
    .line 71
    move v3, v6

    .line 72
    :cond_3
    and-int/2addr v3, v5

    .line 73
    if-nez v3, :cond_4

    .line 74
    .line 75
    const-string v3, "Padding must be non-negative"

    .line 76
    .line 77
    invoke-static {v3}, LT/a;->a(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :cond_4
    invoke-interface {p1, v0}, LO1/c;->x0(F)I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    invoke-interface {p1, v2}, LO1/c;->x0(F)I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    add-int/2addr v2, v0

    .line 89
    invoke-interface {p1, v1}, LO1/c;->x0(F)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    invoke-interface {p1, p0}, LO1/c;->x0(F)I

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    add-int/2addr p0, v1

    .line 98
    neg-int v3, v2

    .line 99
    neg-int v4, p0

    .line 100
    invoke-static {v3, v4, p3, p4}, LO1/b;->i(IIJ)J

    .line 101
    .line 102
    .line 103
    move-result-wide v3

    .line 104
    invoke-interface {p2, v3, v4}, Lm1/Z;->z(J)Lm1/y0;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    iget v3, p2, Lm1/y0;->a:I

    .line 109
    .line 110
    add-int/2addr v3, v2

    .line 111
    invoke-static {v3, p3, p4}, LO1/b;->g(IJ)I

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    iget v3, p2, Lm1/y0;->b:I

    .line 116
    .line 117
    add-int/2addr v3, p0

    .line 118
    invoke-static {v3, p3, p4}, LO1/b;->f(IJ)I

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    new-instance p3, LS/U0;

    .line 123
    .line 124
    invoke-direct {p3, v0, v1, p2}, LS/U0;-><init>(IILm1/y0;)V

    .line 125
    .line 126
    .line 127
    sget-object p2, Lbi/y;->a:Lbi/y;

    .line 128
    .line 129
    invoke-interface {p1, v2, p0, p2, p3}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    return-object p0
.end method
