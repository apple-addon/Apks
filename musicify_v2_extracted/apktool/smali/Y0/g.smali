.class public final LY0/g;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LX0/e;LY0/e;)V
    .locals 1

    .line 1
    invoke-interface {p0}, LX0/e;->E1()LX0/a$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LX0/a$b;->a()LV0/x;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p0}, LX0/e;->E1()LX0/a$b;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object p0, p0, LX0/a$b;->b:LY0/e;

    .line 14
    .line 15
    invoke-virtual {p1, v0, p0}, LY0/e;->c(LV0/x;LY0/e;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static final b(LY0/e;LV0/U;)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    instance-of v1, v0, LV0/U$b;

    .line 4
    .line 5
    const-wide v2, 0xffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    const/16 v4, 0x20

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    check-cast v0, LV0/U$b;

    .line 15
    .line 16
    iget-object v1, v0, LV0/U$b;->a:LU0/d;

    .line 17
    .line 18
    iget v5, v1, LU0/d;->a:F

    .line 19
    .line 20
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    int-to-long v5, v5

    .line 25
    iget v1, v1, LU0/d;->b:F

    .line 26
    .line 27
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    int-to-long v7, v1

    .line 32
    shl-long/2addr v5, v4

    .line 33
    and-long/2addr v7, v2

    .line 34
    or-long/2addr v5, v7

    .line 35
    iget-object v0, v0, LV0/U$b;->a:LU0/d;

    .line 36
    .line 37
    iget v1, v0, LU0/d;->c:F

    .line 38
    .line 39
    iget v7, v0, LU0/d;->a:F

    .line 40
    .line 41
    sub-float/2addr v1, v7

    .line 42
    iget v7, v0, LU0/d;->b:F

    .line 43
    .line 44
    iget v0, v0, LU0/d;->d:F

    .line 45
    .line 46
    sub-float/2addr v0, v7

    .line 47
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    int-to-long v7, v1

    .line 52
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    int-to-long v0, v0

    .line 57
    shl-long/2addr v7, v4

    .line 58
    and-long/2addr v0, v2

    .line 59
    or-long v3, v7, v0

    .line 60
    .line 61
    move-wide v1, v5

    .line 62
    const/4 v5, 0x0

    .line 63
    move-object/from16 v0, p0

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v5}, LY0/e;->k(JJF)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_0
    move-object/from16 v1, p0

    .line 70
    .line 71
    instance-of v5, v0, LV0/U$a;

    .line 72
    .line 73
    const/4 v6, 0x0

    .line 74
    const/4 v7, 0x1

    .line 75
    const/4 v8, 0x0

    .line 76
    const-wide/16 v9, 0x0

    .line 77
    .line 78
    const-wide v11, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    const/4 v13, 0x0

    .line 84
    if-eqz v5, :cond_1

    .line 85
    .line 86
    check-cast v0, LV0/U$a;

    .line 87
    .line 88
    iget-object v0, v0, LV0/U$a;->a:LV0/k;

    .line 89
    .line 90
    iput-object v13, v1, LY0/e;->k:LV0/U;

    .line 91
    .line 92
    iput-wide v11, v1, LY0/e;->i:J

    .line 93
    .line 94
    iput-wide v9, v1, LY0/e;->h:J

    .line 95
    .line 96
    iput v8, v1, LY0/e;->j:F

    .line 97
    .line 98
    iput-boolean v7, v1, LY0/e;->g:Z

    .line 99
    .line 100
    iput-boolean v6, v1, LY0/e;->n:Z

    .line 101
    .line 102
    iput-object v0, v1, LY0/e;->l:LV0/k;

    .line 103
    .line 104
    invoke-virtual {v1}, LY0/e;->a()V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_1
    instance-of v5, v0, LV0/U$c;

    .line 109
    .line 110
    if-eqz v5, :cond_3

    .line 111
    .line 112
    check-cast v0, LV0/U$c;

    .line 113
    .line 114
    iget-object v5, v0, LV0/U$c;->b:LV0/k;

    .line 115
    .line 116
    if-eqz v5, :cond_2

    .line 117
    .line 118
    iput-object v13, v1, LY0/e;->k:LV0/U;

    .line 119
    .line 120
    iput-wide v11, v1, LY0/e;->i:J

    .line 121
    .line 122
    iput-wide v9, v1, LY0/e;->h:J

    .line 123
    .line 124
    iput v8, v1, LY0/e;->j:F

    .line 125
    .line 126
    iput-boolean v7, v1, LY0/e;->g:Z

    .line 127
    .line 128
    iput-boolean v6, v1, LY0/e;->n:Z

    .line 129
    .line 130
    iput-object v5, v1, LY0/e;->l:LV0/k;

    .line 131
    .line 132
    invoke-virtual {v1}, LY0/e;->a()V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_2
    iget-object v0, v0, LV0/U$c;->a:LU0/e;

    .line 137
    .line 138
    iget v5, v0, LU0/e;->a:F

    .line 139
    .line 140
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    int-to-long v5, v5

    .line 145
    iget v7, v0, LU0/e;->b:F

    .line 146
    .line 147
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    int-to-long v7, v7

    .line 152
    shl-long/2addr v5, v4

    .line 153
    and-long/2addr v7, v2

    .line 154
    or-long/2addr v5, v7

    .line 155
    invoke-virtual {v0}, LU0/e;->b()F

    .line 156
    .line 157
    .line 158
    move-result v7

    .line 159
    invoke-virtual {v0}, LU0/e;->a()F

    .line 160
    .line 161
    .line 162
    move-result v8

    .line 163
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    int-to-long v9, v7

    .line 168
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 169
    .line 170
    .line 171
    move-result v7

    .line 172
    int-to-long v7, v7

    .line 173
    shl-long/2addr v9, v4

    .line 174
    and-long/2addr v2, v7

    .line 175
    or-long/2addr v2, v9

    .line 176
    iget-wide v7, v0, LU0/e;->h:J

    .line 177
    .line 178
    shr-long/2addr v7, v4

    .line 179
    long-to-int v0, v7

    .line 180
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    move-wide v3, v2

    .line 185
    move-wide v14, v5

    .line 186
    move v5, v0

    .line 187
    move-object v0, v1

    .line 188
    move-wide v1, v14

    .line 189
    invoke-virtual/range {v0 .. v5}, LY0/e;->k(JJF)V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :cond_3
    new-instance v0, Lai/n;

    .line 194
    .line 195
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 196
    .line 197
    .line 198
    throw v0
.end method
