.class public final Lw7/Y;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ZLz0/n;I)V
    .locals 28

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const v2, -0x1579a883

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2, v0}, Lz0/q;->c(Z)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x2

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    const/4 v3, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v3, v4

    .line 24
    :goto_0
    or-int/2addr v3, v1

    .line 25
    const/4 v5, 0x3

    .line 26
    and-int/2addr v3, v5

    .line 27
    if-ne v3, v4, :cond_2

    .line 28
    .line 29
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 37
    .line 38
    .line 39
    move-object/from16 v24, v2

    .line 40
    .line 41
    goto/16 :goto_3

    .line 42
    .line 43
    :cond_2
    :goto_1
    sget-object v3, Lp1/o0;->h:Lz0/E1;

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, LO1/c;

    .line 50
    .line 51
    const v4, 0x2df7ed7

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, v4}, Lz0/q;->P(I)V

    .line 55
    .line 56
    .line 57
    sget-object v4, Lp1/o0;->t:Lz0/E1;

    .line 58
    .line 59
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    check-cast v4, Lp1/r1;

    .line 64
    .line 65
    invoke-interface {v4}, Lp1/r1;->a()J

    .line 66
    .line 67
    .line 68
    move-result-wide v6

    .line 69
    const-wide v8, 0xffffffffL

    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    and-long/2addr v6, v8

    .line 75
    long-to-int v4, v6

    .line 76
    invoke-interface {v3, v4}, LO1/c;->q1(I)F

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    const v4, 0x3df5c28f    # 0.12f

    .line 81
    .line 82
    .line 83
    mul-float/2addr v3, v4

    .line 84
    const/4 v4, 0x0

    .line 85
    invoke-virtual {v2, v4}, Lz0/q;->Y(Z)V

    .line 86
    .line 87
    .line 88
    if-eqz v0, :cond_3

    .line 89
    .line 90
    const v6, 0x5913aabb

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2, v6}, Lz0/q;->P(I)V

    .line 94
    .line 95
    .line 96
    sget-object v6, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 97
    .line 98
    invoke-virtual {v2, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    check-cast v6, Landroid/content/Context;

    .line 103
    .line 104
    const v7, 0x7f1407f8

    .line 105
    .line 106
    .line 107
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    invoke-virtual {v2, v4}, Lz0/q;->Y(Z)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_3
    const v6, 0x59151fd2

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2, v6}, Lz0/q;->P(I)V

    .line 119
    .line 120
    .line 121
    sget-object v6, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 122
    .line 123
    invoke-virtual {v2, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    check-cast v6, Landroid/content/Context;

    .line 128
    .line 129
    const v7, 0x7f1407f9

    .line 130
    .line 131
    .line 132
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-virtual {v2, v4}, Lz0/q;->Y(Z)V

    .line 137
    .line 138
    .line 139
    :goto_2
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 143
    .line 144
    const/high16 v8, 0x3f800000    # 1.0f

    .line 145
    .line 146
    invoke-static {v7, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    int-to-float v4, v4

    .line 151
    const/16 v8, 0x24

    .line 152
    .line 153
    int-to-float v8, v8

    .line 154
    invoke-static {v7, v8, v3, v8, v4}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 159
    .line 160
    invoke-virtual {v2, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    check-cast v3, Lbc/a;

    .line 165
    .line 166
    iget-wide v7, v3, Lbc/a;->B:J

    .line 167
    .line 168
    const v3, 0x3f266666    # 0.65f

    .line 169
    .line 170
    .line 171
    invoke-static {v7, v8, v3}, LV0/y;->b(JF)J

    .line 172
    .line 173
    .line 174
    move-result-wide v7

    .line 175
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 176
    .line 177
    invoke-virtual {v2, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    check-cast v3, Lbc/g;

    .line 182
    .line 183
    iget-object v3, v3, Lbc/g;->q:Lg8/a;

    .line 184
    .line 185
    invoke-virtual {v3, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 186
    .line 187
    .line 188
    move-result-object v23

    .line 189
    const/16 v3, 0x10

    .line 190
    .line 191
    invoke-static {v3}, LO1/q;->k(I)J

    .line 192
    .line 193
    .line 194
    move-result-wide v9

    .line 195
    new-instance v15, LK1/h;

    .line 196
    .line 197
    invoke-direct {v15, v5}, LK1/h;-><init>(I)V

    .line 198
    .line 199
    .line 200
    const/16 v22, 0x0

    .line 201
    .line 202
    const/16 v25, 0x6000

    .line 203
    .line 204
    move-object v3, v6

    .line 205
    move-wide v5, v7

    .line 206
    move-wide v7, v9

    .line 207
    const/4 v9, 0x0

    .line 208
    const/4 v10, 0x0

    .line 209
    const/4 v11, 0x0

    .line 210
    const-wide/16 v12, 0x0

    .line 211
    .line 212
    const/4 v14, 0x0

    .line 213
    const-wide/16 v16, 0x0

    .line 214
    .line 215
    const/16 v18, 0x0

    .line 216
    .line 217
    const/16 v19, 0x0

    .line 218
    .line 219
    const/16 v20, 0x0

    .line 220
    .line 221
    const/16 v21, 0x0

    .line 222
    .line 223
    const/16 v26, 0x0

    .line 224
    .line 225
    const v27, 0x1fbe8

    .line 226
    .line 227
    .line 228
    move-object/from16 v24, v2

    .line 229
    .line 230
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 231
    .line 232
    .line 233
    :goto_3
    invoke-virtual/range {v24 .. v24}, Lz0/q;->a0()Lz0/S0;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    if-eqz v2, :cond_4

    .line 238
    .line 239
    new-instance v3, Lw7/X;

    .line 240
    .line 241
    invoke-direct {v3, v0, v1}, Lw7/X;-><init>(ZI)V

    .line 242
    .line 243
    .line 244
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 245
    .line 246
    :cond_4
    return-void
.end method
