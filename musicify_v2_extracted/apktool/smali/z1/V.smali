.class public final Lz1/V;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(LV0/x;Lz1/Q;)V
    .locals 11

    .line 1
    invoke-virtual {p1}, Lz1/Q;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p1, Lz1/Q;->a:Lz1/P;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    iget v2, v1, Lz1/P;->f:I

    .line 11
    .line 12
    if-ne v2, v0, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    :goto_0
    move v2, v0

    .line 17
    goto :goto_2

    .line 18
    :cond_1
    :goto_1
    const/4 v0, 0x0

    .line 19
    goto :goto_0

    .line 20
    :goto_2
    if-eqz v2, :cond_2

    .line 21
    .line 22
    iget-wide v3, p1, Lz1/Q;->c:J

    .line 23
    .line 24
    const/16 v0, 0x20

    .line 25
    .line 26
    shr-long v5, v3, v0

    .line 27
    .line 28
    long-to-int v5, v5

    .line 29
    int-to-float v5, v5

    .line 30
    const-wide v6, 0xffffffffL

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    and-long/2addr v3, v6

    .line 36
    long-to-int v3, v3

    .line 37
    int-to-float v3, v3

    .line 38
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    int-to-long v4, v4

    .line 43
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    int-to-long v8, v3

    .line 48
    shl-long v3, v4, v0

    .line 49
    .line 50
    and-long v5, v8, v6

    .line 51
    .line 52
    or-long/2addr v3, v5

    .line 53
    const-wide/16 v5, 0x0

    .line 54
    .line 55
    invoke-static {v5, v6, v3, v4}, LL0/a;->e(JJ)LU0/d;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-interface {p0}, LV0/x;->save()V

    .line 60
    .line 61
    .line 62
    invoke-interface {p0, v0}, LV0/x;->r(LU0/d;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    iget-object v0, v1, Lz1/P;->b:Lz1/X;

    .line 66
    .line 67
    iget-object v0, v0, Lz1/X;->a:Lz1/L;

    .line 68
    .line 69
    iget-object v1, v0, Lz1/L;->m:LK1/i;

    .line 70
    .line 71
    iget-object v3, v0, Lz1/L;->a:LK1/k;

    .line 72
    .line 73
    if-nez v1, :cond_3

    .line 74
    .line 75
    sget-object v1, LK1/i;->b:LK1/i;

    .line 76
    .line 77
    :cond_3
    move-object v9, v1

    .line 78
    iget-object v1, v0, Lz1/L;->n:LV0/e0;

    .line 79
    .line 80
    if-nez v1, :cond_4

    .line 81
    .line 82
    sget-object v1, LV0/e0;->d:LV0/e0;

    .line 83
    .line 84
    :cond_4
    move-object v8, v1

    .line 85
    iget-object v0, v0, Lz1/L;->p:LX0/f;

    .line 86
    .line 87
    if-nez v0, :cond_5

    .line 88
    .line 89
    sget-object v0, LX0/i;->a:LX0/i;

    .line 90
    .line 91
    :cond_5
    move-object v10, v0

    .line 92
    :try_start_0
    invoke-interface {v3}, LK1/k;->d()LV0/v;

    .line 93
    .line 94
    .line 95
    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 96
    sget-object v0, LK1/k$a;->a:LK1/k$a;

    .line 97
    .line 98
    iget-object v4, p1, Lz1/Q;->b:Lz1/s;

    .line 99
    .line 100
    if-eqz v6, :cond_7

    .line 101
    .line 102
    if-eq v3, v0, :cond_6

    .line 103
    .line 104
    :try_start_1
    invoke-interface {v3}, LK1/k;->getAlpha()F

    .line 105
    .line 106
    .line 107
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 108
    :goto_3
    move-object v5, p0

    .line 109
    move v7, p1

    .line 110
    goto :goto_4

    .line 111
    :catchall_0
    move-exception v0

    .line 112
    move-object p1, v0

    .line 113
    move-object v5, p0

    .line 114
    goto :goto_9

    .line 115
    :cond_6
    const/high16 p1, 0x3f800000    # 1.0f

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :goto_4
    :try_start_2
    invoke-static/range {v4 .. v10}, Lz1/s;->j(Lz1/s;LV0/x;LV0/v;FLV0/e0;LK1/i;LX0/f;)V

    .line 119
    .line 120
    .line 121
    goto :goto_8

    .line 122
    :catchall_1
    move-exception v0

    .line 123
    :goto_5
    move-object p1, v0

    .line 124
    goto :goto_9

    .line 125
    :cond_7
    move-object v5, p0

    .line 126
    if-eq v3, v0, :cond_8

    .line 127
    .line 128
    invoke-interface {v3}, LK1/k;->a()J

    .line 129
    .line 130
    .line 131
    move-result-wide p0

    .line 132
    :goto_6
    move-wide v6, p0

    .line 133
    goto :goto_7

    .line 134
    :cond_8
    sget-wide p0, LV0/y;->b:J

    .line 135
    .line 136
    goto :goto_6

    .line 137
    :goto_7
    invoke-static/range {v4 .. v10}, Lz1/s;->i(Lz1/s;LV0/x;JLV0/e0;LK1/i;LX0/f;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 138
    .line 139
    .line 140
    :goto_8
    if-eqz v2, :cond_9

    .line 141
    .line 142
    invoke-interface {v5}, LV0/x;->g()V

    .line 143
    .line 144
    .line 145
    :cond_9
    return-void

    .line 146
    :catchall_2
    move-exception v0

    .line 147
    move-object v5, p0

    .line 148
    goto :goto_5

    .line 149
    :goto_9
    if-eqz v2, :cond_a

    .line 150
    .line 151
    invoke-interface {v5}, LV0/x;->g()V

    .line 152
    .line 153
    .line 154
    :cond_a
    throw p1
.end method
