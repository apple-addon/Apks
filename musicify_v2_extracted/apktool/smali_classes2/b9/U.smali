.class public final Lb9/U;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Lg8/a;LO0/i$a;FLz0/n;II)V
    .locals 30

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    const v0, -0x2f10a2b0

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p4

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object/from16 v1, p0

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    const/4 v3, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v3, 0x2

    .line 23
    :goto_0
    or-int v3, p5, v3

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_1

    .line 30
    .line 31
    const/16 v4, 0x20

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/16 v4, 0x10

    .line 35
    .line 36
    :goto_1
    or-int/2addr v3, v4

    .line 37
    or-int/lit16 v3, v3, 0x180

    .line 38
    .line 39
    and-int/lit8 v4, p6, 0x8

    .line 40
    .line 41
    if-nez v4, :cond_2

    .line 42
    .line 43
    move/from16 v4, p3

    .line 44
    .line 45
    invoke-virtual {v0, v4}, Lz0/q;->d(F)Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_3

    .line 50
    .line 51
    const/16 v5, 0x800

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    move/from16 v4, p3

    .line 55
    .line 56
    :cond_3
    const/16 v5, 0x400

    .line 57
    .line 58
    :goto_2
    or-int/2addr v3, v5

    .line 59
    and-int/lit16 v5, v3, 0x493

    .line 60
    .line 61
    const/16 v6, 0x492

    .line 62
    .line 63
    if-ne v5, v6, :cond_5

    .line 64
    .line 65
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-nez v5, :cond_4

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 73
    .line 74
    .line 75
    move-object/from16 v3, p2

    .line 76
    .line 77
    move-object/from16 v24, v0

    .line 78
    .line 79
    goto/16 :goto_6

    .line 80
    .line 81
    :cond_5
    :goto_3
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 82
    .line 83
    .line 84
    and-int/lit8 v5, p5, 0x1

    .line 85
    .line 86
    if-eqz v5, :cond_8

    .line 87
    .line 88
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-eqz v5, :cond_6

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_6
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 96
    .line 97
    .line 98
    and-int/lit8 v5, p6, 0x8

    .line 99
    .line 100
    if-eqz v5, :cond_7

    .line 101
    .line 102
    and-int/lit16 v3, v3, -0x1c01

    .line 103
    .line 104
    :cond_7
    move v10, v3

    .line 105
    move v6, v4

    .line 106
    move-object/from16 v3, p2

    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_8
    :goto_4
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 110
    .line 111
    and-int/lit8 v6, p6, 0x8

    .line 112
    .line 113
    if-eqz v6, :cond_9

    .line 114
    .line 115
    const v4, 0x7f07050a

    .line 116
    .line 117
    .line 118
    invoke-static {v0, v4}, LE1/M;->f(Lz0/n;I)F

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    and-int/lit16 v3, v3, -0x1c01

    .line 123
    .line 124
    :cond_9
    move v10, v3

    .line 125
    move v6, v4

    .line 126
    move-object v3, v5

    .line 127
    :goto_5
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 128
    .line 129
    .line 130
    const/high16 v4, 0x3f800000    # 1.0f

    .line 131
    .line 132
    invoke-static {v3, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    const v5, 0x7f0703c3

    .line 137
    .line 138
    .line 139
    invoke-static {v0, v5}, LE1/M;->f(Lz0/n;I)F

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    invoke-static {v0, v5}, LE1/M;->f(Lz0/n;I)F

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    const/16 v9, 0x8

    .line 148
    .line 149
    const/4 v8, 0x0

    .line 150
    move/from16 v29, v7

    .line 151
    .line 152
    move v7, v5

    .line 153
    move/from16 v5, v29

    .line 154
    .line 155
    invoke-static/range {v4 .. v9}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    move/from16 v28, v6

    .line 160
    .line 161
    invoke-virtual {v2, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 162
    .line 163
    .line 164
    move-result-object v23

    .line 165
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 166
    .line 167
    invoke-virtual {v0, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    check-cast v5, Lbc/a;

    .line 172
    .line 173
    iget-wide v5, v5, Lbc/a;->z:J

    .line 174
    .line 175
    new-instance v15, LK1/h;

    .line 176
    .line 177
    const/4 v7, 0x3

    .line 178
    invoke-direct {v15, v7}, LK1/h;-><init>(I)V

    .line 179
    .line 180
    .line 181
    and-int/lit8 v25, v10, 0xe

    .line 182
    .line 183
    const/16 v21, 0x0

    .line 184
    .line 185
    const/16 v22, 0x0

    .line 186
    .line 187
    const-wide/16 v7, 0x0

    .line 188
    .line 189
    const/4 v9, 0x0

    .line 190
    const/4 v10, 0x0

    .line 191
    const/4 v11, 0x0

    .line 192
    const-wide/16 v12, 0x0

    .line 193
    .line 194
    const/4 v14, 0x0

    .line 195
    const-wide/16 v16, 0x0

    .line 196
    .line 197
    const/16 v18, 0x0

    .line 198
    .line 199
    const/16 v19, 0x0

    .line 200
    .line 201
    const/16 v20, 0x0

    .line 202
    .line 203
    const/16 v26, 0x0

    .line 204
    .line 205
    const v27, 0x1fbf8

    .line 206
    .line 207
    .line 208
    move-object/from16 v24, v0

    .line 209
    .line 210
    move-object v0, v3

    .line 211
    move-object v3, v1

    .line 212
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 213
    .line 214
    .line 215
    move-object v3, v0

    .line 216
    move/from16 v4, v28

    .line 217
    .line 218
    :goto_6
    invoke-virtual/range {v24 .. v24}, Lz0/q;->a0()Lz0/S0;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    if-eqz v7, :cond_a

    .line 223
    .line 224
    new-instance v0, Lb9/T;

    .line 225
    .line 226
    move-object/from16 v1, p0

    .line 227
    .line 228
    move/from16 v5, p5

    .line 229
    .line 230
    move/from16 v6, p6

    .line 231
    .line 232
    invoke-direct/range {v0 .. v6}, Lb9/T;-><init>(Ljava/lang/String;Lg8/a;LO0/i$a;FII)V

    .line 233
    .line 234
    .line 235
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 236
    .line 237
    :cond_a
    return-void
.end method
