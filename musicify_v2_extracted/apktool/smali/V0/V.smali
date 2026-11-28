.class public final LV0/V;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LV0/k;LV0/U;)V
    .locals 1

    .line 1
    instance-of v0, p1, LV0/U$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LV0/U$b;

    .line 6
    .line 7
    iget-object p1, p1, LV0/U$b;->a:LU0/d;

    .line 8
    .line 9
    invoke-static {p0, p1}, LV0/X;->H(LV0/X;LU0/d;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    instance-of v0, p1, LV0/U$c;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    check-cast p1, LV0/U$c;

    .line 18
    .line 19
    iget-object p1, p1, LV0/U$c;->a:LU0/e;

    .line 20
    .line 21
    invoke-static {p0, p1}, LV0/X;->F(LV0/X;LU0/e;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    instance-of v0, p1, LV0/U$a;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    check-cast p1, LV0/U$a;

    .line 30
    .line 31
    iget-object p1, p1, LV0/U$a;->a:LV0/k;

    .line 32
    .line 33
    invoke-static {p0, p1}, LV0/X;->B(LV0/k;LV0/X;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_2
    new-instance p0, Lai/n;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 40
    .line 41
    .line 42
    throw p0
.end method

.method public static b(LX0/e;LV0/U;J)V
    .locals 11

    .line 1
    sget-object v5, LX0/i;->a:LX0/i;

    .line 2
    .line 3
    instance-of v0, p1, LV0/U$b;

    .line 4
    .line 5
    const-wide v6, 0xffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    const/16 v8, 0x20

    .line 11
    .line 12
    const/high16 v4, 0x3f800000    # 1.0f

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    check-cast p1, LV0/U$b;

    .line 17
    .line 18
    iget-object p1, p1, LV0/U$b;->a:LU0/d;

    .line 19
    .line 20
    iget v0, p1, LU0/d;->a:F

    .line 21
    .line 22
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    int-to-long v0, v0

    .line 27
    iget v2, p1, LU0/d;->b:F

    .line 28
    .line 29
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    int-to-long v2, v2

    .line 34
    shl-long/2addr v0, v8

    .line 35
    and-long/2addr v2, v6

    .line 36
    or-long/2addr v0, v2

    .line 37
    invoke-static {p1}, LV0/V;->c(LU0/d;)J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    const/4 v9, 0x3

    .line 42
    move v7, v4

    .line 43
    move-object v8, v5

    .line 44
    move-wide v5, v2

    .line 45
    move-wide v3, v0

    .line 46
    move-object v0, p0

    .line 47
    move-wide v1, p2

    .line 48
    invoke-interface/range {v0 .. v9}, LX0/e;->i0(JJJFLX0/f;I)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    move-object v0, p0

    .line 53
    move-wide v1, p2

    .line 54
    instance-of p0, p1, LV0/U$c;

    .line 55
    .line 56
    if-eqz p0, :cond_2

    .line 57
    .line 58
    check-cast p1, LV0/U$c;

    .line 59
    .line 60
    move-wide v2, v1

    .line 61
    iget-object v1, p1, LV0/U$c;->b:LV0/k;

    .line 62
    .line 63
    if-eqz v1, :cond_1

    .line 64
    .line 65
    invoke-interface/range {v0 .. v5}, LX0/e;->R(LV0/X;JFLX0/f;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    move-wide v1, v2

    .line 70
    iget-object p0, p1, LV0/U$c;->a:LU0/e;

    .line 71
    .line 72
    iget-wide p1, p0, LU0/e;->h:J

    .line 73
    .line 74
    shr-long/2addr p1, v8

    .line 75
    long-to-int p1, p1

    .line 76
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    iget p2, p0, LU0/e;->a:F

    .line 81
    .line 82
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    int-to-long p2, p2

    .line 87
    iget v3, p0, LU0/e;->b:F

    .line 88
    .line 89
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    int-to-long v3, v3

    .line 94
    shl-long/2addr p2, v8

    .line 95
    and-long/2addr v3, v6

    .line 96
    or-long/2addr v3, p2

    .line 97
    invoke-virtual {p0}, LU0/e;->b()F

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    invoke-virtual {p0}, LU0/e;->a()F

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    int-to-long p2, p2

    .line 110
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    int-to-long v9, p0

    .line 115
    shl-long/2addr p2, v8

    .line 116
    and-long/2addr v9, v6

    .line 117
    or-long/2addr p2, v9

    .line 118
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    int-to-long v9, p0

    .line 123
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    int-to-long p0, p0

    .line 128
    shl-long v8, v9, v8

    .line 129
    .line 130
    and-long/2addr p0, v6

    .line 131
    or-long v7, v8, p0

    .line 132
    .line 133
    const/4 v10, 0x0

    .line 134
    move-object v9, v5

    .line 135
    move-wide v5, p2

    .line 136
    invoke-interface/range {v0 .. v10}, LX0/e;->a0(JJJJLX0/f;LV0/z;)V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :cond_2
    instance-of p0, p1, LV0/U$a;

    .line 141
    .line 142
    if-eqz p0, :cond_3

    .line 143
    .line 144
    check-cast p1, LV0/U$a;

    .line 145
    .line 146
    iget-object p0, p1, LV0/U$a;->a:LV0/k;

    .line 147
    .line 148
    move-wide v2, v1

    .line 149
    move-object v1, p0

    .line 150
    invoke-interface/range {v0 .. v5}, LX0/e;->R(LV0/X;JFLX0/f;)V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_3
    new-instance p0, Lai/n;

    .line 155
    .line 156
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 157
    .line 158
    .line 159
    throw p0
.end method

.method public static final c(LU0/d;)J
    .locals 6

    .line 1
    iget v0, p0, LU0/d;->c:F

    .line 2
    .line 3
    iget v1, p0, LU0/d;->a:F

    .line 4
    .line 5
    sub-float/2addr v0, v1

    .line 6
    iget v1, p0, LU0/d;->d:F

    .line 7
    .line 8
    iget p0, p0, LU0/d;->b:F

    .line 9
    .line 10
    sub-float/2addr v1, p0

    .line 11
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    int-to-long v2, p0

    .line 16
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    int-to-long v0, p0

    .line 21
    const/16 p0, 0x20

    .line 22
    .line 23
    shl-long/2addr v2, p0

    .line 24
    const-wide v4, 0xffffffffL

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    and-long/2addr v0, v4

    .line 30
    or-long/2addr v0, v2

    .line 31
    return-wide v0
.end method
