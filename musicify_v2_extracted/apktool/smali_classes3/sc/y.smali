.class public final Lsc/y;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;LO0/i;ILz0/n;I)V
    .locals 18

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move/from16 v1, p2

    .line 6
    .line 7
    const-string v3, "modifier"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v3, 0x7a7b968a

    .line 13
    .line 14
    .line 15
    move-object/from16 v4, p3

    .line 16
    .line 17
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v13

    .line 21
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    const/4 v3, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v3, 0x2

    .line 30
    :goto_0
    or-int v3, p4, v3

    .line 31
    .line 32
    and-int/lit8 v4, p4, 0x30

    .line 33
    .line 34
    if-nez v4, :cond_2

    .line 35
    .line 36
    invoke-virtual {v13, v1}, Lz0/q;->e(I)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    const/16 v4, 0x20

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/16 v4, 0x10

    .line 46
    .line 47
    :goto_1
    or-int/2addr v3, v4

    .line 48
    :cond_2
    invoke-virtual {v13, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_3

    .line 53
    .line 54
    const/16 v4, 0x100

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    const/16 v4, 0x80

    .line 58
    .line 59
    :goto_2
    or-int/2addr v3, v4

    .line 60
    and-int/lit16 v4, v3, 0x93

    .line 61
    .line 62
    const/16 v5, 0x92

    .line 63
    .line 64
    if-ne v4, v5, :cond_5

    .line 65
    .line 66
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-nez v4, :cond_4

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_4
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 74
    .line 75
    .line 76
    move-object v10, v2

    .line 77
    goto/16 :goto_5

    .line 78
    .line 79
    :cond_5
    :goto_3
    shr-int/lit8 v4, v3, 0x3

    .line 80
    .line 81
    and-int/lit8 v4, v4, 0xe

    .line 82
    .line 83
    invoke-static {v1, v13, v4}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 84
    .line 85
    .line 86
    move-result-object v10

    .line 87
    sget-object v4, Lm1/k$a;->a:Lm1/k$a$a;

    .line 88
    .line 89
    const/4 v5, 0x0

    .line 90
    if-eqz v2, :cond_6

    .line 91
    .line 92
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    if-eqz v6, :cond_7

    .line 97
    .line 98
    :cond_6
    move v15, v5

    .line 99
    move-object v0, v10

    .line 100
    move-object v10, v2

    .line 101
    move-object v5, v4

    .line 102
    goto :goto_4

    .line 103
    :cond_7
    const v6, -0x9265310

    .line 104
    .line 105
    .line 106
    invoke-virtual {v13, v6}, Lz0/q;->P(I)V

    .line 107
    .line 108
    .line 109
    shr-int/lit8 v6, v3, 0x6

    .line 110
    .line 111
    and-int/lit8 v6, v6, 0xe

    .line 112
    .line 113
    const/high16 v7, 0x30000

    .line 114
    .line 115
    or-int/2addr v6, v7

    .line 116
    shl-int/lit8 v3, v3, 0x6

    .line 117
    .line 118
    and-int/lit16 v3, v3, 0x380

    .line 119
    .line 120
    or-int v14, v6, v3

    .line 121
    .line 122
    const/4 v11, 0x0

    .line 123
    const/4 v12, 0x0

    .line 124
    const/4 v1, 0x0

    .line 125
    const/4 v3, 0x0

    .line 126
    move v6, v5

    .line 127
    move-object v5, v4

    .line 128
    const/4 v4, 0x0

    .line 129
    move v7, v6

    .line 130
    const/4 v6, 0x0

    .line 131
    move v8, v7

    .line 132
    const/4 v7, 0x0

    .line 133
    move v9, v8

    .line 134
    const/4 v8, 0x0

    .line 135
    move v15, v9

    .line 136
    const/4 v9, 0x0

    .line 137
    move/from16 v16, v15

    .line 138
    .line 139
    const/16 v15, 0x8

    .line 140
    .line 141
    move/from16 v17, v16

    .line 142
    .line 143
    const/16 v16, 0x1bda

    .line 144
    .line 145
    invoke-static/range {v0 .. v16}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 146
    .line 147
    .line 148
    move-object v10, v2

    .line 149
    const/4 v15, 0x0

    .line 150
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 151
    .line 152
    .line 153
    move-object/from16 v0, p1

    .line 154
    .line 155
    goto :goto_5

    .line 156
    :goto_4
    const v1, -0x9293429

    .line 157
    .line 158
    .line 159
    invoke-virtual {v13, v1}, Lz0/q;->P(I)V

    .line 160
    .line 161
    .line 162
    const/16 v1, 0x6038

    .line 163
    .line 164
    and-int/lit16 v2, v3, 0x380

    .line 165
    .line 166
    or-int v8, v1, v2

    .line 167
    .line 168
    move-object v4, v5

    .line 169
    const/4 v5, 0x0

    .line 170
    const/4 v6, 0x0

    .line 171
    const/4 v1, 0x0

    .line 172
    const/4 v3, 0x0

    .line 173
    const/16 v9, 0x68

    .line 174
    .line 175
    move-object/from16 v2, p1

    .line 176
    .line 177
    move-object v7, v13

    .line 178
    invoke-static/range {v0 .. v9}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 179
    .line 180
    .line 181
    move-object v0, v2

    .line 182
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 183
    .line 184
    .line 185
    :goto_5
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    if-eqz v1, :cond_8

    .line 190
    .line 191
    new-instance v2, Lsc/x;

    .line 192
    .line 193
    move/from16 v3, p2

    .line 194
    .line 195
    move/from16 v4, p4

    .line 196
    .line 197
    invoke-direct {v2, v10, v3, v0, v4}, Lsc/x;-><init>(Ljava/lang/String;ILO0/i;I)V

    .line 198
    .line 199
    .line 200
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 201
    .line 202
    :cond_8
    return-void
.end method

.method public static final b(Ljava/lang/String;ZZLjava/lang/String;LH0/h;Lz0/n;II)V
    .locals 36

    .line 1
    move-object/from16 v5, p4

    .line 2
    .line 3
    move/from16 v6, p6

    .line 4
    .line 5
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 6
    .line 7
    const v1, -0x60018113

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p5

    .line 11
    .line 12
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v12

    .line 16
    and-int/lit8 v1, v6, 0x6

    .line 17
    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, 0x2

    .line 29
    :goto_0
    or-int/2addr v1, v6

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v1, v6

    .line 32
    :goto_1
    and-int/lit8 v2, p7, 0x2

    .line 33
    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    or-int/lit8 v1, v1, 0x30

    .line 37
    .line 38
    :cond_2
    move-object/from16 v3, p0

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v3, v6, 0x30

    .line 42
    .line 43
    if-nez v3, :cond_2

    .line 44
    .line 45
    move-object/from16 v3, p0

    .line 46
    .line 47
    invoke-virtual {v12, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_4

    .line 52
    .line 53
    const/16 v4, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v4, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v1, v4

    .line 59
    :goto_3
    and-int/lit8 v4, p7, 0x4

    .line 60
    .line 61
    if-eqz v4, :cond_6

    .line 62
    .line 63
    or-int/lit16 v1, v1, 0x180

    .line 64
    .line 65
    :cond_5
    move/from16 v7, p1

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v7, v6, 0x180

    .line 69
    .line 70
    if-nez v7, :cond_5

    .line 71
    .line 72
    move/from16 v7, p1

    .line 73
    .line 74
    invoke-virtual {v12, v7}, Lz0/q;->c(Z)Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_7

    .line 79
    .line 80
    const/16 v8, 0x100

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v8, 0x80

    .line 84
    .line 85
    :goto_4
    or-int/2addr v1, v8

    .line 86
    :goto_5
    or-int/lit16 v8, v1, 0xc00

    .line 87
    .line 88
    and-int/lit8 v9, p7, 0x10

    .line 89
    .line 90
    if-eqz v9, :cond_9

    .line 91
    .line 92
    or-int/lit16 v8, v1, 0x6c00

    .line 93
    .line 94
    :cond_8
    move-object/from16 v1, p3

    .line 95
    .line 96
    goto :goto_7

    .line 97
    :cond_9
    and-int/lit16 v1, v6, 0x6000

    .line 98
    .line 99
    if-nez v1, :cond_8

    .line 100
    .line 101
    move-object/from16 v1, p3

    .line 102
    .line 103
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v10

    .line 107
    if-eqz v10, :cond_a

    .line 108
    .line 109
    const/16 v10, 0x4000

    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_a
    const/16 v10, 0x2000

    .line 113
    .line 114
    :goto_6
    or-int/2addr v8, v10

    .line 115
    :goto_7
    const/high16 v10, 0x30000

    .line 116
    .line 117
    and-int/2addr v10, v6

    .line 118
    if-nez v10, :cond_c

    .line 119
    .line 120
    invoke-virtual {v12, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v10

    .line 124
    if-eqz v10, :cond_b

    .line 125
    .line 126
    const/high16 v10, 0x20000

    .line 127
    .line 128
    goto :goto_8

    .line 129
    :cond_b
    const/high16 v10, 0x10000

    .line 130
    .line 131
    :goto_8
    or-int/2addr v8, v10

    .line 132
    :cond_c
    move v13, v8

    .line 133
    const v8, 0x12493

    .line 134
    .line 135
    .line 136
    and-int/2addr v8, v13

    .line 137
    const v10, 0x12492

    .line 138
    .line 139
    .line 140
    if-ne v8, v10, :cond_e

    .line 141
    .line 142
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 143
    .line 144
    .line 145
    move-result v8

    .line 146
    if-nez v8, :cond_d

    .line 147
    .line 148
    goto :goto_9

    .line 149
    :cond_d
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 150
    .line 151
    .line 152
    move-object v4, v1

    .line 153
    move-object v1, v3

    .line 154
    move v2, v7

    .line 155
    move/from16 v3, p2

    .line 156
    .line 157
    goto/16 :goto_13

    .line 158
    .line 159
    :cond_e
    :goto_9
    const/4 v8, 0x0

    .line 160
    if-eqz v2, :cond_f

    .line 161
    .line 162
    move-object v3, v8

    .line 163
    :cond_f
    if-eqz v4, :cond_10

    .line 164
    .line 165
    const/4 v4, 0x1

    .line 166
    goto :goto_a

    .line 167
    :cond_10
    move v4, v7

    .line 168
    :goto_a
    if-eqz v9, :cond_11

    .line 169
    .line 170
    move-object v1, v8

    .line 171
    :cond_11
    sget-object v7, Lsc/A;->a:Lz0/T;

    .line 172
    .line 173
    invoke-virtual {v12, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    move-object v14, v7

    .line 178
    check-cast v14, Lsc/q;

    .line 179
    .line 180
    const/high16 v15, 0x3f800000    # 1.0f

    .line 181
    .line 182
    invoke-static {v0, v15}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 183
    .line 184
    .line 185
    move-result-object v7

    .line 186
    const/4 v9, 0x3

    .line 187
    invoke-static {v7, v8, v9}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 188
    .line 189
    .line 190
    move-result-object v7

    .line 191
    sget v8, Loc/b;->k:F

    .line 192
    .line 193
    invoke-static {v8}, La0/h;->a(F)La0/g;

    .line 194
    .line 195
    .line 196
    move-result-object v8

    .line 197
    invoke-static {v7, v8}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 198
    .line 199
    .line 200
    move-result-object v7

    .line 201
    sget-object v8, LO0/c$a;->a:LO0/e;

    .line 202
    .line 203
    const/4 v10, 0x0

    .line 204
    invoke-static {v8, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 205
    .line 206
    .line 207
    move-result-object v8

    .line 208
    move-object/from16 p0, v3

    .line 209
    .line 210
    iget-wide v2, v12, Lz0/q;->T:J

    .line 211
    .line 212
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    invoke-static {v7, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 221
    .line 222
    .line 223
    move-result-object v7

    .line 224
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    .line 225
    .line 226
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 227
    .line 228
    .line 229
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 230
    .line 231
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 232
    .line 233
    .line 234
    iget-boolean v9, v12, Lz0/q;->S:Z

    .line 235
    .line 236
    if-eqz v9, :cond_12

    .line 237
    .line 238
    invoke-virtual {v12, v11}, Lz0/q;->H(Loi/a;)V

    .line 239
    .line 240
    .line 241
    goto :goto_b

    .line 242
    :cond_12
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 243
    .line 244
    .line 245
    :goto_b
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 246
    .line 247
    invoke-static {v8, v9, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 248
    .line 249
    .line 250
    sget-object v8, Lo1/g$a;->e:Lo1/g$a$e;

    .line 251
    .line 252
    invoke-static {v3, v8, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 253
    .line 254
    .line 255
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 260
    .line 261
    invoke-static {v12, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 262
    .line 263
    .line 264
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 265
    .line 266
    invoke-static {v12, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 267
    .line 268
    .line 269
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 270
    .line 271
    invoke-static {v7, v10, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 272
    .line 273
    .line 274
    sget-object v7, LS/q;->a:LS/q;

    .line 275
    .line 276
    iget-object v15, v14, Lsc/q;->d:LV0/y;

    .line 277
    .line 278
    invoke-virtual {v7}, LS/q;->b()LO0/i;

    .line 279
    .line 280
    .line 281
    move-result-object v7

    .line 282
    move-object/from16 v16, v1

    .line 283
    .line 284
    const v1, 0x7f080351

    .line 285
    .line 286
    .line 287
    move/from16 v32, v4

    .line 288
    .line 289
    const/4 v4, 0x6

    .line 290
    invoke-static {v1, v15, v7, v12, v4}, Lsc/y;->e(ILV0/y;LO0/i;Lz0/n;I)V

    .line 291
    .line 292
    .line 293
    const v1, -0xd1c1a9b

    .line 294
    .line 295
    .line 296
    invoke-virtual {v12, v1}, Lz0/q;->P(I)V

    .line 297
    .line 298
    .line 299
    const/high16 v1, 0x3f800000    # 1.0f

    .line 300
    .line 301
    invoke-static {v0, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 302
    .line 303
    .line 304
    move-result-object v17

    .line 305
    sget v19, Loc/b;->s:F

    .line 306
    .line 307
    const/16 v18, 0x0

    .line 308
    .line 309
    const/16 v21, 0x0

    .line 310
    .line 311
    const/16 v22, 0x9

    .line 312
    .line 313
    move/from16 v20, v19

    .line 314
    .line 315
    invoke-static/range {v17 .. v22}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    sget-object v4, LO0/c$a;->c:LO0/e;

    .line 320
    .line 321
    const/4 v7, 0x0

    .line 322
    invoke-static {v4, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 323
    .line 324
    .line 325
    move-result-object v4

    .line 326
    iget-wide v6, v12, Lz0/q;->T:J

    .line 327
    .line 328
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 329
    .line 330
    .line 331
    move-result v6

    .line 332
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 333
    .line 334
    .line 335
    move-result-object v7

    .line 336
    invoke-static {v1, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 341
    .line 342
    .line 343
    iget-boolean v15, v12, Lz0/q;->S:Z

    .line 344
    .line 345
    if-eqz v15, :cond_13

    .line 346
    .line 347
    invoke-virtual {v12, v11}, Lz0/q;->H(Loi/a;)V

    .line 348
    .line 349
    .line 350
    goto :goto_c

    .line 351
    :cond_13
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 352
    .line 353
    .line 354
    :goto_c
    invoke-static {v4, v9, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 355
    .line 356
    .line 357
    invoke-static {v7, v8, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 358
    .line 359
    .line 360
    invoke-static {v6, v12, v3, v12, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 361
    .line 362
    .line 363
    invoke-static {v1, v10, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 364
    .line 365
    .line 366
    sget v1, Loc/b;->r:F

    .line 367
    .line 368
    invoke-static {v0, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 369
    .line 370
    .line 371
    move-result-object v4

    .line 372
    sget-object v6, LO0/c$a;->e:LO0/e;

    .line 373
    .line 374
    const/4 v7, 0x0

    .line 375
    invoke-static {v6, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 376
    .line 377
    .line 378
    move-result-object v6

    .line 379
    move-object/from16 p3, v8

    .line 380
    .line 381
    iget-wide v7, v12, Lz0/q;->T:J

    .line 382
    .line 383
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 384
    .line 385
    .line 386
    move-result v7

    .line 387
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 388
    .line 389
    .line 390
    move-result-object v8

    .line 391
    invoke-static {v4, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 392
    .line 393
    .line 394
    move-result-object v4

    .line 395
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 396
    .line 397
    .line 398
    iget-boolean v15, v12, Lz0/q;->S:Z

    .line 399
    .line 400
    if-eqz v15, :cond_14

    .line 401
    .line 402
    invoke-virtual {v12, v11}, Lz0/q;->H(Loi/a;)V

    .line 403
    .line 404
    .line 405
    goto :goto_d

    .line 406
    :cond_14
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 407
    .line 408
    .line 409
    :goto_d
    invoke-static {v6, v9, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 410
    .line 411
    .line 412
    move-object/from16 v6, p3

    .line 413
    .line 414
    invoke-static {v8, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 415
    .line 416
    .line 417
    invoke-static {v7, v12, v3, v12, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 418
    .line 419
    .line 420
    invoke-static {v4, v10, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 421
    .line 422
    .line 423
    const v4, 0x3f19999a    # 0.6f

    .line 424
    .line 425
    .line 426
    mul-float/2addr v1, v4

    .line 427
    invoke-static {v0, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 428
    .line 429
    .line 430
    move-result-object v1

    .line 431
    const v7, 0x7f080664

    .line 432
    .line 433
    .line 434
    move-object v4, v9

    .line 435
    move-object v8, v10

    .line 436
    iget-wide v9, v14, Lsc/q;->c:J

    .line 437
    .line 438
    move-object v15, v8

    .line 439
    const/16 v8, 0x186

    .line 440
    .line 441
    move-object/from16 v33, v11

    .line 442
    .line 443
    move-object v11, v1

    .line 444
    move-object v1, v6

    .line 445
    move-object/from16 v6, v33

    .line 446
    .line 447
    move-object/from16 v33, v15

    .line 448
    .line 449
    move-object v15, v4

    .line 450
    const/4 v4, 0x0

    .line 451
    invoke-static/range {v7 .. v12}, Lsc/y;->f(IIJLO0/i;Lz0/n;)V

    .line 452
    .line 453
    .line 454
    const/4 v7, 0x1

    .line 455
    invoke-static {v12, v7, v7, v4}, LF9/k;->g(Lz0/q;ZZZ)V

    .line 456
    .line 457
    .line 458
    const/high16 v7, 0x3f800000    # 1.0f

    .line 459
    .line 460
    invoke-static {v0, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 461
    .line 462
    .line 463
    move-result-object v8

    .line 464
    sget-object v7, LS/e;->c:LS/e$l;

    .line 465
    .line 466
    sget-object v9, LO0/c$a;->m:LO0/e$a;

    .line 467
    .line 468
    invoke-static {v7, v9, v12, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 469
    .line 470
    .line 471
    move-result-object v7

    .line 472
    iget-wide v9, v12, Lz0/q;->T:J

    .line 473
    .line 474
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 475
    .line 476
    .line 477
    move-result v9

    .line 478
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 479
    .line 480
    .line 481
    move-result-object v10

    .line 482
    invoke-static {v8, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 483
    .line 484
    .line 485
    move-result-object v8

    .line 486
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 487
    .line 488
    .line 489
    iget-boolean v11, v12, Lz0/q;->S:Z

    .line 490
    .line 491
    if-eqz v11, :cond_15

    .line 492
    .line 493
    invoke-virtual {v12, v6}, Lz0/q;->H(Loi/a;)V

    .line 494
    .line 495
    .line 496
    goto :goto_e

    .line 497
    :cond_15
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 498
    .line 499
    .line 500
    :goto_e
    invoke-static {v7, v15, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 501
    .line 502
    .line 503
    invoke-static {v10, v1, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 504
    .line 505
    .line 506
    invoke-static {v9, v12, v3, v12, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 507
    .line 508
    .line 509
    move-object/from16 v7, v33

    .line 510
    .line 511
    invoke-static {v8, v7, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 512
    .line 513
    .line 514
    const v8, -0x62de042c

    .line 515
    .line 516
    .line 517
    invoke-virtual {v12, v8}, Lz0/q;->P(I)V

    .line 518
    .line 519
    .line 520
    if-eqz v32, :cond_16

    .line 521
    .line 522
    if-eqz p0, :cond_16

    .line 523
    .line 524
    shr-int/lit8 v8, v13, 0x3

    .line 525
    .line 526
    and-int/lit8 v8, v8, 0xe

    .line 527
    .line 528
    move-object/from16 v9, p0

    .line 529
    .line 530
    invoke-static {v9, v12, v8}, Lsc/y;->g(Ljava/lang/String;Lz0/n;I)V

    .line 531
    .line 532
    .line 533
    goto :goto_f

    .line 534
    :cond_16
    move-object/from16 v9, p0

    .line 535
    .line 536
    :goto_f
    invoke-virtual {v12, v4}, Lz0/q;->Y(Z)V

    .line 537
    .line 538
    .line 539
    if-eqz v16, :cond_18

    .line 540
    .line 541
    const v10, 0x7201646

    .line 542
    .line 543
    .line 544
    invoke-virtual {v12, v10}, Lz0/q;->P(I)V

    .line 545
    .line 546
    .line 547
    sget v10, Loc/b;->F:F

    .line 548
    .line 549
    invoke-static {v0, v10}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 550
    .line 551
    .line 552
    move-result-object v11

    .line 553
    invoke-static {v11, v12}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 554
    .line 555
    .line 556
    const/16 p0, 0xf

    .line 557
    .line 558
    const/high16 v11, 0x3f800000    # 1.0f

    .line 559
    .line 560
    invoke-static {v0, v11}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 561
    .line 562
    .line 563
    move-result-object v8

    .line 564
    invoke-static {v8, v10}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 565
    .line 566
    .line 567
    move-result-object v8

    .line 568
    sget-object v11, LO0/c$a;->h:LO0/e;

    .line 569
    .line 570
    invoke-static {v11, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 571
    .line 572
    .line 573
    move-result-object v11

    .line 574
    iget-wide v4, v12, Lz0/q;->T:J

    .line 575
    .line 576
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 577
    .line 578
    .line 579
    move-result v4

    .line 580
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 581
    .line 582
    .line 583
    move-result-object v5

    .line 584
    invoke-static {v8, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 585
    .line 586
    .line 587
    move-result-object v8

    .line 588
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 589
    .line 590
    .line 591
    move-object/from16 v17, v9

    .line 592
    .line 593
    iget-boolean v9, v12, Lz0/q;->S:Z

    .line 594
    .line 595
    if-eqz v9, :cond_17

    .line 596
    .line 597
    invoke-virtual {v12, v6}, Lz0/q;->H(Loi/a;)V

    .line 598
    .line 599
    .line 600
    goto :goto_10

    .line 601
    :cond_17
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 602
    .line 603
    .line 604
    :goto_10
    invoke-static {v11, v15, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 605
    .line 606
    .line 607
    invoke-static {v5, v1, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 608
    .line 609
    .line 610
    invoke-static {v4, v12, v3, v12, v2}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 611
    .line 612
    .line 613
    invoke-static {v8, v7, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 614
    .line 615
    .line 616
    move-object/from16 v28, v12

    .line 617
    .line 618
    invoke-static/range {p0 .. p0}, LO1/q;->k(I)J

    .line 619
    .line 620
    .line 621
    move-result-wide v11

    .line 622
    sget-object v1, LD1/p;->e:LD1/p;

    .line 623
    .line 624
    const/high16 v7, 0x3f800000    # 1.0f

    .line 625
    .line 626
    invoke-static {v0, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 627
    .line 628
    .line 629
    move-result-object v8

    .line 630
    new-instance v2, LK1/h;

    .line 631
    .line 632
    const/4 v3, 0x3

    .line 633
    invoke-direct {v2, v3}, LK1/h;-><init>(I)V

    .line 634
    .line 635
    .line 636
    shr-int/lit8 v3, v13, 0xc

    .line 637
    .line 638
    and-int/lit8 v3, v3, 0xe

    .line 639
    .line 640
    const v4, 0x186030

    .line 641
    .line 642
    .line 643
    or-int v29, v3, v4

    .line 644
    .line 645
    const/16 v26, 0x0

    .line 646
    .line 647
    const/16 v27, 0x0

    .line 648
    .line 649
    iget-wide v3, v14, Lsc/q;->b:J

    .line 650
    .line 651
    const/4 v13, 0x0

    .line 652
    const/4 v15, 0x0

    .line 653
    move-object/from16 v7, v16

    .line 654
    .line 655
    move-object/from16 v9, v17

    .line 656
    .line 657
    const-wide/16 v16, 0x0

    .line 658
    .line 659
    const/16 v18, 0x0

    .line 660
    .line 661
    const-wide/16 v20, 0x0

    .line 662
    .line 663
    const/16 v22, 0x0

    .line 664
    .line 665
    const/16 v23, 0x0

    .line 666
    .line 667
    const/16 v24, 0x2

    .line 668
    .line 669
    const/16 v25, 0x0

    .line 670
    .line 671
    const/16 v30, 0x6000

    .line 672
    .line 673
    const v31, 0x3bba8

    .line 674
    .line 675
    .line 676
    move-object v14, v1

    .line 677
    move-object/from16 v19, v2

    .line 678
    .line 679
    move v1, v10

    .line 680
    move-wide/from16 v34, v3

    .line 681
    .line 682
    move-object v3, v9

    .line 683
    move-wide/from16 v9, v34

    .line 684
    .line 685
    invoke-static/range {v7 .. v31}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 686
    .line 687
    .line 688
    move-object/from16 v12, v28

    .line 689
    .line 690
    const/4 v2, 0x1

    .line 691
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    .line 692
    .line 693
    .line 694
    invoke-static {v0, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 695
    .line 696
    .line 697
    move-result-object v0

    .line 698
    invoke-static {v0, v12}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 699
    .line 700
    .line 701
    const/4 v15, 0x0

    .line 702
    invoke-virtual {v12, v15}, Lz0/q;->Y(Z)V

    .line 703
    .line 704
    .line 705
    move-object/from16 v5, p4

    .line 706
    .line 707
    :goto_11
    const/4 v2, 0x1

    .line 708
    goto :goto_12

    .line 709
    :cond_18
    move v15, v4

    .line 710
    move-object v3, v9

    .line 711
    move-object/from16 v7, v16

    .line 712
    .line 713
    const/16 p0, 0xf

    .line 714
    .line 715
    const v0, 0x72d2cb2

    .line 716
    .line 717
    .line 718
    invoke-virtual {v12, v0}, Lz0/q;->P(I)V

    .line 719
    .line 720
    .line 721
    shr-int/lit8 v0, v13, 0xf

    .line 722
    .line 723
    and-int/lit8 v0, v0, 0xe

    .line 724
    .line 725
    move-object/from16 v5, p4

    .line 726
    .line 727
    invoke-static {v0, v5, v12, v15}, LI/B0;->g(ILH0/h;Lz0/q;Z)V

    .line 728
    .line 729
    .line 730
    goto :goto_11

    .line 731
    :goto_12
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    .line 732
    .line 733
    .line 734
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    .line 735
    .line 736
    .line 737
    move-object v1, v3

    .line 738
    move-object v4, v7

    .line 739
    move v3, v2

    .line 740
    move/from16 v2, v32

    .line 741
    .line 742
    :goto_13
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 743
    .line 744
    .line 745
    move-result-object v8

    .line 746
    if-eqz v8, :cond_19

    .line 747
    .line 748
    new-instance v0, Lsc/r;

    .line 749
    .line 750
    move/from16 v6, p6

    .line 751
    .line 752
    move/from16 v7, p7

    .line 753
    .line 754
    invoke-direct/range {v0 .. v7}, Lsc/r;-><init>(Ljava/lang/String;ZZLjava/lang/String;LH0/h;II)V

    .line 755
    .line 756
    .line 757
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 758
    .line 759
    :cond_19
    return-void
.end method

.method public static final c(Lsc/k;Lz0/n;I)V
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    sget v2, Loc/b;->C:F

    .line 6
    .line 7
    const-string v3, "item"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v3, 0x39f553f7

    .line 13
    .line 14
    .line 15
    move-object/from16 v4, p1

    .line 16
    .line 17
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v7

    .line 21
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/4 v10, 0x2

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    const/4 v3, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v3, v10

    .line 31
    :goto_0
    or-int/2addr v3, v1

    .line 32
    and-int/lit16 v5, v3, 0x93

    .line 33
    .line 34
    const/16 v6, 0x92

    .line 35
    .line 36
    if-ne v5, v6, :cond_2

    .line 37
    .line 38
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-nez v5, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_b

    .line 49
    .line 50
    :cond_2
    :goto_1
    sget-object v5, Lsc/A;->a:Lz0/T;

    .line 51
    .line 52
    invoke-virtual {v7, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    move-object v11, v5

    .line 57
    check-cast v11, Lsc/q;

    .line 58
    .line 59
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 60
    .line 61
    invoke-virtual {v7, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    check-cast v5, Landroid/content/Context;

    .line 66
    .line 67
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v5}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    iget v12, v5, Landroid/content/res/Configuration;->fontScale:F

    .line 76
    .line 77
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 78
    .line 79
    sget v5, Loc/b;->m:F

    .line 80
    .line 81
    int-to-float v6, v10

    .line 82
    mul-float/2addr v6, v5

    .line 83
    add-float/2addr v6, v2

    .line 84
    invoke-static {v13, v6}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-static {v6, v5}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    sget-object v6, LO0/c$a;->n:LO0/e$a;

    .line 93
    .line 94
    sget-object v8, LS/e;->c:LS/e$l;

    .line 95
    .line 96
    const/16 v9, 0x30

    .line 97
    .line 98
    invoke-static {v8, v6, v7, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    iget-wide v8, v7, Lz0/q;->T:J

    .line 103
    .line 104
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 109
    .line 110
    .line 111
    move-result-object v9

    .line 112
    invoke-static {v5, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 117
    .line 118
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 122
    .line 123
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 124
    .line 125
    .line 126
    iget-boolean v15, v7, Lz0/q;->S:Z

    .line 127
    .line 128
    if-eqz v15, :cond_3

    .line 129
    .line 130
    invoke-virtual {v7, v14}, Lz0/q;->H(Loi/a;)V

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_3
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 135
    .line 136
    .line 137
    :goto_2
    sget-object v15, Lo1/g$a;->f:Lo1/g$a$c;

    .line 138
    .line 139
    invoke-static {v6, v15, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 140
    .line 141
    .line 142
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 143
    .line 144
    invoke-static {v9, v6, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 145
    .line 146
    .line 147
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 148
    .line 149
    .line 150
    move-result-object v8

    .line 151
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 152
    .line 153
    invoke-static {v7, v8, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 154
    .line 155
    .line 156
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 157
    .line 158
    invoke-static {v7, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 159
    .line 160
    .line 161
    sget-object v10, Lo1/g$a;->d:Lo1/g$a$d;

    .line 162
    .line 163
    invoke-static {v5, v10, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 164
    .line 165
    .line 166
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 167
    .line 168
    move/from16 v16, v12

    .line 169
    .line 170
    const/4 v12, 0x0

    .line 171
    invoke-static {v5, v12}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    move-object/from16 v18, v5

    .line 176
    .line 177
    iget-wide v4, v7, Lz0/q;->T:J

    .line 178
    .line 179
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    invoke-static {v13, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 188
    .line 189
    .line 190
    move-result-object v12

    .line 191
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 192
    .line 193
    .line 194
    move/from16 v20, v3

    .line 195
    .line 196
    iget-boolean v3, v7, Lz0/q;->S:Z

    .line 197
    .line 198
    if-eqz v3, :cond_4

    .line 199
    .line 200
    invoke-virtual {v7, v14}, Lz0/q;->H(Loi/a;)V

    .line 201
    .line 202
    .line 203
    :goto_3
    move-object/from16 v3, v18

    .line 204
    .line 205
    goto :goto_4

    .line 206
    :cond_4
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 207
    .line 208
    .line 209
    goto :goto_3

    .line 210
    :goto_4
    invoke-static {v3, v15, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 211
    .line 212
    .line 213
    invoke-static {v5, v6, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 214
    .line 215
    .line 216
    invoke-static {v4, v7, v9, v7, v8}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 217
    .line 218
    .line 219
    invoke-static {v12, v10, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 220
    .line 221
    .line 222
    const/4 v3, 0x6

    .line 223
    iget-boolean v4, v0, Lsc/k;->h:Z

    .line 224
    .line 225
    invoke-static {v2, v4, v7, v3}, Lsc/y;->h(FZLz0/n;I)LO0/i;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    iget-object v4, v0, Lsc/k;->d:Ljava/lang/String;

    .line 230
    .line 231
    iget v5, v0, Lsc/k;->i:I

    .line 232
    .line 233
    const/4 v12, 0x0

    .line 234
    invoke-static {v4, v3, v5, v7, v12}, Lsc/y;->a(Ljava/lang/String;LO0/i;ILz0/n;I)V

    .line 235
    .line 236
    .line 237
    const v3, -0x282d83e5

    .line 238
    .line 239
    .line 240
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 241
    .line 242
    .line 243
    iget-object v3, v0, Lsc/k;->f:Ljava/lang/Integer;

    .line 244
    .line 245
    if-eqz v3, :cond_9

    .line 246
    .line 247
    invoke-static {v13, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 248
    .line 249
    .line 250
    move-result-object v21

    .line 251
    sget v24, Loc/b;->w:F

    .line 252
    .line 253
    const/16 v22, 0x0

    .line 254
    .line 255
    const/16 v23, 0x0

    .line 256
    .line 257
    const/16 v26, 0x3

    .line 258
    .line 259
    move/from16 v25, v24

    .line 260
    .line 261
    invoke-static/range {v21 .. v26}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    sget-object v3, LO0/c$a;->i:LO0/e;

    .line 266
    .line 267
    const/4 v4, 0x0

    .line 268
    invoke-static {v3, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    iget-wide v4, v7, Lz0/q;->T:J

    .line 273
    .line 274
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 275
    .line 276
    .line 277
    move-result v4

    .line 278
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 279
    .line 280
    .line 281
    move-result-object v5

    .line 282
    invoke-static {v2, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 287
    .line 288
    .line 289
    iget-boolean v12, v7, Lz0/q;->S:Z

    .line 290
    .line 291
    if-eqz v12, :cond_5

    .line 292
    .line 293
    invoke-virtual {v7, v14}, Lz0/q;->H(Loi/a;)V

    .line 294
    .line 295
    .line 296
    goto :goto_5

    .line 297
    :cond_5
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 298
    .line 299
    .line 300
    :goto_5
    invoke-static {v3, v15, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 301
    .line 302
    .line 303
    invoke-static {v5, v6, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 304
    .line 305
    .line 306
    invoke-static {v4, v7, v9, v7, v8}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 307
    .line 308
    .line 309
    invoke-static {v2, v10, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 310
    .line 311
    .line 312
    const v2, 0x10d13d6

    .line 313
    .line 314
    .line 315
    invoke-virtual {v7, v2}, Lz0/q;->P(I)V

    .line 316
    .line 317
    .line 318
    and-int/lit8 v2, v20, 0xe

    .line 319
    .line 320
    const/4 v3, 0x4

    .line 321
    if-ne v2, v3, :cond_6

    .line 322
    .line 323
    const/4 v2, 0x1

    .line 324
    goto :goto_6

    .line 325
    :cond_6
    const/4 v2, 0x0

    .line 326
    :goto_6
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    if-nez v2, :cond_7

    .line 331
    .line 332
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 333
    .line 334
    if-ne v3, v2, :cond_8

    .line 335
    .line 336
    :cond_7
    new-instance v3, LBa/W;

    .line 337
    .line 338
    const/16 v2, 0xd

    .line 339
    .line 340
    invoke-direct {v3, v0, v2}, LBa/W;-><init>(Ljava/lang/Object;I)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v7, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    :cond_8
    move-object v4, v3

    .line 347
    check-cast v4, Loi/l;

    .line 348
    .line 349
    const/4 v12, 0x0

    .line 350
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 351
    .line 352
    .line 353
    sget v2, Loc/b;->N:F

    .line 354
    .line 355
    invoke-static {v13, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 356
    .line 357
    .line 358
    move-result-object v5

    .line 359
    const/4 v9, 0x4

    .line 360
    const/4 v6, 0x0

    .line 361
    const/16 v8, 0x30

    .line 362
    .line 363
    invoke-static/range {v4 .. v9}, LR1/e;->b(Loi/l;LO0/i;Loi/l;Lz0/n;II)V

    .line 364
    .line 365
    .line 366
    const/4 v2, 0x1

    .line 367
    invoke-virtual {v7, v2}, Lz0/q;->Y(Z)V

    .line 368
    .line 369
    .line 370
    :goto_7
    const/4 v12, 0x0

    .line 371
    goto :goto_8

    .line 372
    :cond_9
    const/4 v2, 0x1

    .line 373
    goto :goto_7

    .line 374
    :goto_8
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v7, v2}, Lz0/q;->Y(Z)V

    .line 378
    .line 379
    .line 380
    const v3, -0x97d26bb

    .line 381
    .line 382
    .line 383
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 384
    .line 385
    .line 386
    iget-object v3, v0, Lsc/k;->a:Ljava/lang/String;

    .line 387
    .line 388
    if-eqz v3, :cond_d

    .line 389
    .line 390
    sget v4, Loc/b;->v:F

    .line 391
    .line 392
    invoke-static {v13, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    invoke-static {v4, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 397
    .line 398
    .line 399
    iget-boolean v4, v0, Lsc/k;->g:Z

    .line 400
    .line 401
    if-eqz v4, :cond_a

    .line 402
    .line 403
    sget-object v4, Lmc/O;->a:Lmc/O;

    .line 404
    .line 405
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 406
    .line 407
    .line 408
    invoke-static {v3}, Lmc/O;->b(Ljava/lang/String;)Landroid/text/SpannableString;

    .line 409
    .line 410
    .line 411
    move-result-object v4

    .line 412
    if-eqz v4, :cond_a

    .line 413
    .line 414
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v4

    .line 418
    if-nez v4, :cond_b

    .line 419
    .line 420
    :cond_a
    move-object v4, v3

    .line 421
    :cond_b
    iget-wide v5, v11, Lsc/q;->a:J

    .line 422
    .line 423
    const/16 v3, 0xc

    .line 424
    .line 425
    invoke-static {v3}, LO1/q;->k(I)J

    .line 426
    .line 427
    .line 428
    move-result-wide v8

    .line 429
    sget-object v11, LD1/p;->e:LD1/p;

    .line 430
    .line 431
    const/high16 v3, 0x3fc00000    # 1.5f

    .line 432
    .line 433
    cmpl-float v3, v16, v3

    .line 434
    .line 435
    const/4 v10, 0x3

    .line 436
    if-lez v3, :cond_c

    .line 437
    .line 438
    move/from16 v21, v10

    .line 439
    .line 440
    goto :goto_9

    .line 441
    :cond_c
    const/16 v21, 0x2

    .line 442
    .line 443
    :goto_9
    const/high16 v3, 0x3f800000    # 1.0f

    .line 444
    .line 445
    invoke-static {v13, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 446
    .line 447
    .line 448
    move-result-object v3

    .line 449
    new-instance v13, LK1/h;

    .line 450
    .line 451
    invoke-direct {v13, v10}, LK1/h;-><init>(I)V

    .line 452
    .line 453
    .line 454
    const/16 v24, 0x0

    .line 455
    .line 456
    const v26, 0x186030

    .line 457
    .line 458
    .line 459
    const/4 v10, 0x0

    .line 460
    move/from16 v19, v12

    .line 461
    .line 462
    const/4 v12, 0x0

    .line 463
    move-object/from16 v16, v13

    .line 464
    .line 465
    const-wide/16 v13, 0x0

    .line 466
    .line 467
    const/4 v15, 0x0

    .line 468
    const-wide/16 v17, 0x0

    .line 469
    .line 470
    move/from16 v20, v19

    .line 471
    .line 472
    const/16 v19, 0x2

    .line 473
    .line 474
    move/from16 v22, v20

    .line 475
    .line 476
    const/16 v20, 0x0

    .line 477
    .line 478
    move/from16 v23, v22

    .line 479
    .line 480
    const/16 v22, 0x0

    .line 481
    .line 482
    move/from16 v25, v23

    .line 483
    .line 484
    const/16 v23, 0x0

    .line 485
    .line 486
    const/16 v27, 0x180

    .line 487
    .line 488
    const v28, 0x3aba8

    .line 489
    .line 490
    .line 491
    move-object/from16 v29, v3

    .line 492
    .line 493
    move v3, v2

    .line 494
    move/from16 v2, v25

    .line 495
    .line 496
    move-object/from16 v25, v7

    .line 497
    .line 498
    move-wide v6, v5

    .line 499
    move-object/from16 v5, v29

    .line 500
    .line 501
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 502
    .line 503
    .line 504
    move-object/from16 v7, v25

    .line 505
    .line 506
    goto :goto_a

    .line 507
    :cond_d
    move v3, v2

    .line 508
    move v2, v12

    .line 509
    :goto_a
    invoke-virtual {v7, v2}, Lz0/q;->Y(Z)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v7, v3}, Lz0/q;->Y(Z)V

    .line 513
    .line 514
    .line 515
    :goto_b
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 516
    .line 517
    .line 518
    move-result-object v2

    .line 519
    if-eqz v2, :cond_e

    .line 520
    .line 521
    new-instance v3, Lb3/j;

    .line 522
    .line 523
    invoke-direct {v3, v0, v1}, Lb3/j;-><init>(Lsc/k;I)V

    .line 524
    .line 525
    .line 526
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 527
    .line 528
    :cond_e
    return-void
.end method

.method public static final d(Lsc/k;FZZLz0/n;II)V
    .locals 46

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v5, p5

    .line 4
    .line 5
    const-string v0, "item"

    .line 6
    .line 7
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, -0xa28ac05

    .line 11
    .line 12
    .line 13
    move-object/from16 v2, p4

    .line 14
    .line 15
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v11

    .line 19
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v2, 0x2

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v0, v2

    .line 29
    :goto_0
    or-int/2addr v0, v5

    .line 30
    and-int/lit8 v3, p6, 0x2

    .line 31
    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    or-int/lit8 v0, v0, 0x30

    .line 35
    .line 36
    :cond_1
    move/from16 v4, p1

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    and-int/lit8 v4, v5, 0x30

    .line 40
    .line 41
    if-nez v4, :cond_1

    .line 42
    .line 43
    move/from16 v4, p1

    .line 44
    .line 45
    invoke-virtual {v11, v4}, Lz0/q;->d(F)Z

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_3

    .line 50
    .line 51
    const/16 v6, 0x20

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_3
    const/16 v6, 0x10

    .line 55
    .line 56
    :goto_1
    or-int/2addr v0, v6

    .line 57
    :goto_2
    and-int/lit8 v6, p6, 0x4

    .line 58
    .line 59
    if-eqz v6, :cond_5

    .line 60
    .line 61
    or-int/lit16 v0, v0, 0x180

    .line 62
    .line 63
    :cond_4
    move/from16 v7, p2

    .line 64
    .line 65
    goto :goto_4

    .line 66
    :cond_5
    and-int/lit16 v7, v5, 0x180

    .line 67
    .line 68
    if-nez v7, :cond_4

    .line 69
    .line 70
    move/from16 v7, p2

    .line 71
    .line 72
    invoke-virtual {v11, v7}, Lz0/q;->c(Z)Z

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    if-eqz v8, :cond_6

    .line 77
    .line 78
    const/16 v8, 0x100

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_6
    const/16 v8, 0x80

    .line 82
    .line 83
    :goto_3
    or-int/2addr v0, v8

    .line 84
    :goto_4
    or-int/lit16 v0, v0, 0xc00

    .line 85
    .line 86
    and-int/lit16 v8, v0, 0x493

    .line 87
    .line 88
    const/16 v9, 0x492

    .line 89
    .line 90
    if-ne v8, v9, :cond_8

    .line 91
    .line 92
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-nez v8, :cond_7

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_7
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 100
    .line 101
    .line 102
    move v2, v4

    .line 103
    move v3, v7

    .line 104
    move/from16 v4, p3

    .line 105
    .line 106
    goto/16 :goto_18

    .line 107
    .line 108
    :cond_8
    :goto_5
    if-eqz v3, :cond_9

    .line 109
    .line 110
    sget v3, Loc/b;->x:F

    .line 111
    .line 112
    goto :goto_6

    .line 113
    :cond_9
    move v3, v4

    .line 114
    :goto_6
    if-eqz v6, :cond_a

    .line 115
    .line 116
    const/16 v31, 0x0

    .line 117
    .line 118
    goto :goto_7

    .line 119
    :cond_a
    move/from16 v31, v7

    .line 120
    .line 121
    :goto_7
    sget-object v6, Lsc/A;->a:Lz0/T;

    .line 122
    .line 123
    invoke-virtual {v11, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    check-cast v6, Lsc/q;

    .line 128
    .line 129
    sget-object v7, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 130
    .line 131
    invoke-virtual {v11, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    check-cast v7, Landroid/content/Context;

    .line 136
    .line 137
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    invoke-virtual {v7}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    iget v7, v7, Landroid/content/res/Configuration;->fontScale:F

    .line 146
    .line 147
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 148
    .line 149
    const/high16 v9, 0x3f800000    # 1.0f

    .line 150
    .line 151
    invoke-static {v8, v9}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 152
    .line 153
    .line 154
    move-result-object v10

    .line 155
    sget v14, Loc/b;->m:F

    .line 156
    .line 157
    const/4 v12, 0x0

    .line 158
    invoke-static {v10, v14, v12, v2}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 159
    .line 160
    .line 161
    move-result-object v10

    .line 162
    sget-object v12, LO0/c$a;->k:LO0/e$b;

    .line 163
    .line 164
    sget-object v13, LS/e;->a:LS/e$k;

    .line 165
    .line 166
    const/16 v15, 0x30

    .line 167
    .line 168
    invoke-static {v13, v12, v11, v15}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    iget-wide v4, v11, Lz0/q;->T:J

    .line 173
    .line 174
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    invoke-static {v10, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 183
    .line 184
    .line 185
    move-result-object v10

    .line 186
    sget-object v16, Lo1/g;->I:Lo1/g$a;

    .line 187
    .line 188
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    .line 190
    .line 191
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 192
    .line 193
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 194
    .line 195
    .line 196
    iget-boolean v9, v11, Lz0/q;->S:Z

    .line 197
    .line 198
    if-eqz v9, :cond_b

    .line 199
    .line 200
    invoke-virtual {v11, v15}, Lz0/q;->H(Loi/a;)V

    .line 201
    .line 202
    .line 203
    goto :goto_8

    .line 204
    :cond_b
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 205
    .line 206
    .line 207
    :goto_8
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 208
    .line 209
    invoke-static {v2, v9, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 210
    .line 211
    .line 212
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 213
    .line 214
    invoke-static {v5, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 215
    .line 216
    .line 217
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 222
    .line 223
    invoke-static {v11, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 224
    .line 225
    .line 226
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 227
    .line 228
    invoke-static {v11, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 229
    .line 230
    .line 231
    move-object/from16 v16, v15

    .line 232
    .line 233
    sget-object v15, Lo1/g$a;->d:Lo1/g$a$d;

    .line 234
    .line 235
    invoke-static {v10, v15, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 236
    .line 237
    .line 238
    move-object/from16 v17, v12

    .line 239
    .line 240
    const/high16 v10, 0x3f800000    # 1.0f

    .line 241
    .line 242
    invoke-static {v8, v10}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 243
    .line 244
    .line 245
    move-result-object v12

    .line 246
    move-object/from16 v18, v13

    .line 247
    .line 248
    sget v13, Loc/b;->n:F

    .line 249
    .line 250
    move-object/from16 v19, v17

    .line 251
    .line 252
    const/16 v17, 0x4

    .line 253
    .line 254
    move-object/from16 v20, v15

    .line 255
    .line 256
    const/4 v15, 0x0

    .line 257
    move-object/from16 v21, v16

    .line 258
    .line 259
    move/from16 v16, v14

    .line 260
    .line 261
    move/from16 v32, v0

    .line 262
    .line 263
    move/from16 v33, v3

    .line 264
    .line 265
    move-object/from16 p2, v8

    .line 266
    .line 267
    move-object/from16 v0, v18

    .line 268
    .line 269
    move-object/from16 v10, v19

    .line 270
    .line 271
    move-object/from16 v8, v20

    .line 272
    .line 273
    move-object/from16 v3, v21

    .line 274
    .line 275
    move/from16 v18, v7

    .line 276
    .line 277
    const/16 v7, 0x30

    .line 278
    .line 279
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 280
    .line 281
    .line 282
    move-result-object v12

    .line 283
    invoke-static {v0, v10, v11, v7}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    move v7, v14

    .line 288
    iget-wide v13, v11, Lz0/q;->T:J

    .line 289
    .line 290
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 291
    .line 292
    .line 293
    move-result v10

    .line 294
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 295
    .line 296
    .line 297
    move-result-object v13

    .line 298
    invoke-static {v12, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 299
    .line 300
    .line 301
    move-result-object v12

    .line 302
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 303
    .line 304
    .line 305
    iget-boolean v14, v11, Lz0/q;->S:Z

    .line 306
    .line 307
    if-eqz v14, :cond_c

    .line 308
    .line 309
    invoke-virtual {v11, v3}, Lz0/q;->H(Loi/a;)V

    .line 310
    .line 311
    .line 312
    goto :goto_9

    .line 313
    :cond_c
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 314
    .line 315
    .line 316
    :goto_9
    invoke-static {v0, v9, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 317
    .line 318
    .line 319
    invoke-static {v13, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 320
    .line 321
    .line 322
    invoke-static {v10, v11, v5, v11, v4}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 323
    .line 324
    .line 325
    invoke-static {v12, v8, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 326
    .line 327
    .line 328
    const v0, 0x3d48a237

    .line 329
    .line 330
    .line 331
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 332
    .line 333
    .line 334
    const/16 v34, 0xf

    .line 335
    .line 336
    if-eqz v31, :cond_d

    .line 337
    .line 338
    iget-object v10, v1, Lsc/k;->e:Ljava/lang/Integer;

    .line 339
    .line 340
    if-eqz v10, :cond_d

    .line 341
    .line 342
    invoke-virtual {v10}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v10

    .line 346
    move-object/from16 v20, v8

    .line 347
    .line 348
    move-object v12, v9

    .line 349
    iget-wide v8, v6, Lsc/q;->a:J

    .line 350
    .line 351
    move-object v13, v6

    .line 352
    move-object v6, v10

    .line 353
    move-object/from16 v27, v11

    .line 354
    .line 355
    invoke-static/range {v34 .. v34}, LO1/q;->k(I)J

    .line 356
    .line 357
    .line 358
    move-result-wide v10

    .line 359
    move-object v14, v13

    .line 360
    sget-object v13, LD1/p;->e:LD1/p;

    .line 361
    .line 362
    const/16 v15, 0x12

    .line 363
    .line 364
    int-to-float v15, v15

    .line 365
    move-object/from16 v0, p2

    .line 366
    .line 367
    invoke-static {v0, v15}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 368
    .line 369
    .line 370
    move-result-object v15

    .line 371
    move-object/from16 p2, v0

    .line 372
    .line 373
    new-instance v0, LK1/h;

    .line 374
    .line 375
    move-object/from16 v16, v6

    .line 376
    .line 377
    const/4 v6, 0x3

    .line 378
    invoke-direct {v0, v6}, LK1/h;-><init>(I)V

    .line 379
    .line 380
    .line 381
    const/16 v26, 0x0

    .line 382
    .line 383
    const v28, 0x186030

    .line 384
    .line 385
    .line 386
    move-object v6, v12

    .line 387
    const/4 v12, 0x0

    .line 388
    move-object/from16 v17, v14

    .line 389
    .line 390
    const/4 v14, 0x0

    .line 391
    move-object/from16 v19, v6

    .line 392
    .line 393
    move/from16 v21, v7

    .line 394
    .line 395
    move-object v7, v15

    .line 396
    move-object/from16 v6, v16

    .line 397
    .line 398
    const-wide/16 v15, 0x0

    .line 399
    .line 400
    move-object/from16 v22, v17

    .line 401
    .line 402
    const/16 v17, 0x0

    .line 403
    .line 404
    move-object/from16 v23, v19

    .line 405
    .line 406
    move-object/from16 v24, v20

    .line 407
    .line 408
    const-wide/16 v19, 0x0

    .line 409
    .line 410
    move/from16 v25, v21

    .line 411
    .line 412
    const/16 v21, 0x0

    .line 413
    .line 414
    move-object/from16 v29, v22

    .line 415
    .line 416
    const/16 v22, 0x0

    .line 417
    .line 418
    move-object/from16 v30, v23

    .line 419
    .line 420
    const/16 v23, 0x0

    .line 421
    .line 422
    move-object/from16 v36, v24

    .line 423
    .line 424
    const/16 v24, 0x0

    .line 425
    .line 426
    move/from16 v37, v25

    .line 427
    .line 428
    const/16 v25, 0x0

    .line 429
    .line 430
    move-object/from16 v38, v29

    .line 431
    .line 432
    const/16 v29, 0x0

    .line 433
    .line 434
    move-object/from16 v39, v30

    .line 435
    .line 436
    const v30, 0x3fba8

    .line 437
    .line 438
    .line 439
    move-object/from16 v40, v36

    .line 440
    .line 441
    move/from16 v36, v18

    .line 442
    .line 443
    move-object/from16 v18, v0

    .line 444
    .line 445
    move-object/from16 v0, p2

    .line 446
    .line 447
    move-object/from16 p2, v4

    .line 448
    .line 449
    move/from16 v4, v37

    .line 450
    .line 451
    move-object/from16 v37, v5

    .line 452
    .line 453
    move-object/from16 v5, v39

    .line 454
    .line 455
    invoke-static/range {v6 .. v30}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 456
    .line 457
    .line 458
    move-object/from16 v11, v27

    .line 459
    .line 460
    invoke-static {v0, v4}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 461
    .line 462
    .line 463
    move-result-object v6

    .line 464
    invoke-static {v6, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 465
    .line 466
    .line 467
    :goto_a
    const/4 v6, 0x0

    .line 468
    goto :goto_b

    .line 469
    :cond_d
    move-object/from16 v0, p2

    .line 470
    .line 471
    move-object/from16 p2, v4

    .line 472
    .line 473
    move-object/from16 v37, v5

    .line 474
    .line 475
    move-object/from16 v38, v6

    .line 476
    .line 477
    move v4, v7

    .line 478
    move-object/from16 v40, v8

    .line 479
    .line 480
    move-object v5, v9

    .line 481
    move/from16 v36, v18

    .line 482
    .line 483
    goto :goto_a

    .line 484
    :goto_b
    invoke-virtual {v11, v6}, Lz0/q;->Y(Z)V

    .line 485
    .line 486
    .line 487
    const/16 v35, 0x3

    .line 488
    .line 489
    shr-int/lit8 v7, v32, 0x3

    .line 490
    .line 491
    and-int/lit8 v7, v7, 0xe

    .line 492
    .line 493
    iget-boolean v8, v1, Lsc/k;->h:Z

    .line 494
    .line 495
    move/from16 v9, v33

    .line 496
    .line 497
    invoke-static {v9, v8, v11, v7}, Lsc/y;->h(FZLz0/n;I)LO0/i;

    .line 498
    .line 499
    .line 500
    move-result-object v7

    .line 501
    iget-object v8, v1, Lsc/k;->d:Ljava/lang/String;

    .line 502
    .line 503
    iget v10, v1, Lsc/k;->i:I

    .line 504
    .line 505
    invoke-static {v8, v7, v10, v11, v6}, Lsc/y;->a(Ljava/lang/String;LO0/i;ILz0/n;I)V

    .line 506
    .line 507
    .line 508
    const/4 v6, 0x1

    .line 509
    const/high16 v32, 0x3fc00000    # 1.5f

    .line 510
    .line 511
    iget-object v7, v1, Lsc/k;->b:Ljava/lang/String;

    .line 512
    .line 513
    if-eqz v7, :cond_f

    .line 514
    .line 515
    invoke-static {v7}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 516
    .line 517
    .line 518
    move-result v8

    .line 519
    if-eqz v8, :cond_e

    .line 520
    .line 521
    goto :goto_d

    .line 522
    :cond_e
    cmpg-float v8, v36, v32

    .line 523
    .line 524
    if-gez v8, :cond_f

    .line 525
    .line 526
    move/from16 v33, v6

    .line 527
    .line 528
    :goto_c
    const/high16 v10, 0x3f800000    # 1.0f

    .line 529
    .line 530
    goto :goto_e

    .line 531
    :cond_f
    :goto_d
    const/16 v33, 0x0

    .line 532
    .line 533
    goto :goto_c

    .line 534
    :goto_e
    float-to-double v12, v10

    .line 535
    const-wide/16 v14, 0x0

    .line 536
    .line 537
    cmpl-double v8, v12, v14

    .line 538
    .line 539
    if-lez v8, :cond_10

    .line 540
    .line 541
    goto :goto_f

    .line 542
    :cond_10
    const-string v8, "invalid weight; must be greater than zero"

    .line 543
    .line 544
    invoke-static {v8}, LT/a;->a(Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    :goto_f
    new-instance v12, LS/x0;

    .line 548
    .line 549
    invoke-direct {v12, v10, v6}, LS/x0;-><init>(FZ)V

    .line 550
    .line 551
    .line 552
    sget v13, Loc/b;->l:F

    .line 553
    .line 554
    sget v15, Loc/b;->o:F

    .line 555
    .line 556
    const/4 v14, 0x0

    .line 557
    const/16 v16, 0x0

    .line 558
    .line 559
    const/16 v17, 0xa

    .line 560
    .line 561
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 562
    .line 563
    .line 564
    move-result-object v8

    .line 565
    sget-object v10, LS/e;->e:LS/e$c;

    .line 566
    .line 567
    sget-object v12, LO0/c$a;->m:LO0/e$a;

    .line 568
    .line 569
    const/4 v13, 0x6

    .line 570
    invoke-static {v10, v12, v11, v13}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 571
    .line 572
    .line 573
    move-result-object v10

    .line 574
    iget-wide v12, v11, Lz0/q;->T:J

    .line 575
    .line 576
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 577
    .line 578
    .line 579
    move-result v12

    .line 580
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 581
    .line 582
    .line 583
    move-result-object v13

    .line 584
    invoke-static {v8, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 585
    .line 586
    .line 587
    move-result-object v8

    .line 588
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 589
    .line 590
    .line 591
    iget-boolean v14, v11, Lz0/q;->S:Z

    .line 592
    .line 593
    if-eqz v14, :cond_11

    .line 594
    .line 595
    invoke-virtual {v11, v3}, Lz0/q;->H(Loi/a;)V

    .line 596
    .line 597
    .line 598
    goto :goto_10

    .line 599
    :cond_11
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 600
    .line 601
    .line 602
    :goto_10
    invoke-static {v10, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 603
    .line 604
    .line 605
    invoke-static {v13, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 606
    .line 607
    .line 608
    move-object/from16 v13, p2

    .line 609
    .line 610
    move-object/from16 v10, v37

    .line 611
    .line 612
    invoke-static {v12, v11, v10, v11, v13}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 613
    .line 614
    .line 615
    move-object/from16 v12, v40

    .line 616
    .line 617
    invoke-static {v8, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 618
    .line 619
    .line 620
    const v8, 0x220d4c65

    .line 621
    .line 622
    .line 623
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 624
    .line 625
    .line 626
    move v8, v6

    .line 627
    iget-object v6, v1, Lsc/k;->c:Ljava/lang/String;

    .line 628
    .line 629
    if-eqz v6, :cond_12

    .line 630
    .line 631
    const v14, 0x3f99999a    # 1.2f

    .line 632
    .line 633
    .line 634
    cmpg-float v14, v36, v14

    .line 635
    .line 636
    if-gtz v14, :cond_12

    .line 637
    .line 638
    move/from16 v16, v8

    .line 639
    .line 640
    move v15, v9

    .line 641
    move-object/from16 v14, v38

    .line 642
    .line 643
    iget-wide v8, v14, Lsc/q;->b:J

    .line 644
    .line 645
    const/16 v17, 0xb

    .line 646
    .line 647
    invoke-static/range {v17 .. v17}, LO1/q;->k(I)J

    .line 648
    .line 649
    .line 650
    move-result-wide v17

    .line 651
    move-object/from16 v19, v13

    .line 652
    .line 653
    sget-object v13, LD1/p;->e:LD1/p;

    .line 654
    .line 655
    const/16 v26, 0x0

    .line 656
    .line 657
    const v28, 0x186000

    .line 658
    .line 659
    .line 660
    move-object/from16 v20, v7

    .line 661
    .line 662
    const/4 v7, 0x0

    .line 663
    move-object/from16 v24, v12

    .line 664
    .line 665
    const/4 v12, 0x0

    .line 666
    move-object/from16 v38, v14

    .line 667
    .line 668
    const/4 v14, 0x0

    .line 669
    move/from16 v21, v15

    .line 670
    .line 671
    move/from16 v22, v16

    .line 672
    .line 673
    const-wide/16 v15, 0x0

    .line 674
    .line 675
    move-object/from16 v37, v10

    .line 676
    .line 677
    move-object/from16 v27, v11

    .line 678
    .line 679
    move-wide/from16 v10, v17

    .line 680
    .line 681
    const/16 v17, 0x0

    .line 682
    .line 683
    const/16 v18, 0x0

    .line 684
    .line 685
    move-object/from16 v23, v19

    .line 686
    .line 687
    move-object/from16 v25, v20

    .line 688
    .line 689
    const-wide/16 v19, 0x0

    .line 690
    .line 691
    move/from16 v29, v21

    .line 692
    .line 693
    const/16 v21, 0x2

    .line 694
    .line 695
    move/from16 v30, v22

    .line 696
    .line 697
    const/16 v22, 0x0

    .line 698
    .line 699
    move-object/from16 v35, v23

    .line 700
    .line 701
    const/16 v23, 0x1

    .line 702
    .line 703
    move-object/from16 v40, v24

    .line 704
    .line 705
    const/16 v24, 0x0

    .line 706
    .line 707
    move-object/from16 v39, v25

    .line 708
    .line 709
    const/16 v25, 0x0

    .line 710
    .line 711
    move/from16 v41, v29

    .line 712
    .line 713
    const/16 v29, 0x6180

    .line 714
    .line 715
    move/from16 v42, v30

    .line 716
    .line 717
    const v30, 0x3afaa

    .line 718
    .line 719
    .line 720
    move-object/from16 p2, v2

    .line 721
    .line 722
    move-object/from16 v44, v35

    .line 723
    .line 724
    move-object/from16 v43, v37

    .line 725
    .line 726
    move-object/from16 v2, v38

    .line 727
    .line 728
    move-object/from16 v35, v39

    .line 729
    .line 730
    move-object/from16 v45, v40

    .line 731
    .line 732
    move-object/from16 v39, v5

    .line 733
    .line 734
    move/from16 v5, v42

    .line 735
    .line 736
    invoke-static/range {v6 .. v30}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 737
    .line 738
    .line 739
    move-object/from16 v11, v27

    .line 740
    .line 741
    :goto_11
    const/4 v6, 0x0

    .line 742
    goto :goto_12

    .line 743
    :cond_12
    move-object/from16 p2, v2

    .line 744
    .line 745
    move-object/from16 v39, v5

    .line 746
    .line 747
    move-object/from16 v35, v7

    .line 748
    .line 749
    move v5, v8

    .line 750
    move/from16 v41, v9

    .line 751
    .line 752
    move-object/from16 v43, v10

    .line 753
    .line 754
    move-object/from16 v45, v12

    .line 755
    .line 756
    move-object/from16 v44, v13

    .line 757
    .line 758
    move-object/from16 v2, v38

    .line 759
    .line 760
    goto :goto_11

    .line 761
    :goto_12
    invoke-virtual {v11, v6}, Lz0/q;->Y(Z)V

    .line 762
    .line 763
    .line 764
    iget-boolean v6, v1, Lsc/k;->g:Z

    .line 765
    .line 766
    const-string v7, ""

    .line 767
    .line 768
    iget-object v8, v1, Lsc/k;->a:Ljava/lang/String;

    .line 769
    .line 770
    if-eqz v6, :cond_15

    .line 771
    .line 772
    sget-object v6, Lmc/O;->a:Lmc/O;

    .line 773
    .line 774
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 775
    .line 776
    .line 777
    invoke-static {v8}, Lmc/O;->b(Ljava/lang/String;)Landroid/text/SpannableString;

    .line 778
    .line 779
    .line 780
    move-result-object v6

    .line 781
    if-eqz v6, :cond_13

    .line 782
    .line 783
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 784
    .line 785
    .line 786
    move-result-object v6

    .line 787
    if-nez v6, :cond_16

    .line 788
    .line 789
    :cond_13
    if-nez v8, :cond_14

    .line 790
    .line 791
    :goto_13
    move-object v6, v7

    .line 792
    goto :goto_14

    .line 793
    :cond_14
    move-object v6, v8

    .line 794
    goto :goto_14

    .line 795
    :cond_15
    if-nez v8, :cond_14

    .line 796
    .line 797
    goto :goto_13

    .line 798
    :cond_16
    :goto_14
    iget-wide v8, v2, Lsc/q;->a:J

    .line 799
    .line 800
    move-object/from16 v27, v11

    .line 801
    .line 802
    invoke-static/range {v34 .. v34}, LO1/q;->k(I)J

    .line 803
    .line 804
    .line 805
    move-result-wide v10

    .line 806
    sget-object v13, LD1/p;->e:LD1/p;

    .line 807
    .line 808
    if-eqz v35, :cond_17

    .line 809
    .line 810
    invoke-static/range {v35 .. v35}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 811
    .line 812
    .line 813
    move-result v7

    .line 814
    if-eqz v7, :cond_18

    .line 815
    .line 816
    :cond_17
    cmpg-float v7, v36, v32

    .line 817
    .line 818
    if-gez v7, :cond_18

    .line 819
    .line 820
    const/16 v23, 0x2

    .line 821
    .line 822
    goto :goto_15

    .line 823
    :cond_18
    move/from16 v23, v5

    .line 824
    .line 825
    :goto_15
    const/16 v26, 0x0

    .line 826
    .line 827
    const v28, 0x186000

    .line 828
    .line 829
    .line 830
    const/4 v7, 0x0

    .line 831
    const/4 v12, 0x0

    .line 832
    const/4 v14, 0x0

    .line 833
    const-wide/16 v15, 0x0

    .line 834
    .line 835
    const/16 v17, 0x0

    .line 836
    .line 837
    const/16 v18, 0x0

    .line 838
    .line 839
    const-wide/16 v19, 0x0

    .line 840
    .line 841
    const/16 v21, 0x2

    .line 842
    .line 843
    const/16 v22, 0x0

    .line 844
    .line 845
    const/16 v24, 0x0

    .line 846
    .line 847
    const/16 v25, 0x0

    .line 848
    .line 849
    const/16 v29, 0x180

    .line 850
    .line 851
    const v30, 0x3afaa

    .line 852
    .line 853
    .line 854
    invoke-static/range {v6 .. v30}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 855
    .line 856
    .line 857
    move-object/from16 v11, v27

    .line 858
    .line 859
    const v6, 0x220ddd6b

    .line 860
    .line 861
    .line 862
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 863
    .line 864
    .line 865
    if-eqz v33, :cond_19

    .line 866
    .line 867
    invoke-static/range {v35 .. v35}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 868
    .line 869
    .line 870
    invoke-static/range {v34 .. v34}, LO1/q;->k(I)J

    .line 871
    .line 872
    .line 873
    move-result-wide v6

    .line 874
    sget-object v13, LD1/p;->d:LD1/p;

    .line 875
    .line 876
    const/16 v26, 0x0

    .line 877
    .line 878
    const v28, 0x186000

    .line 879
    .line 880
    .line 881
    move-object/from16 v27, v11

    .line 882
    .line 883
    move-wide v10, v6

    .line 884
    const/4 v7, 0x0

    .line 885
    iget-wide v8, v2, Lsc/q;->b:J

    .line 886
    .line 887
    const/4 v12, 0x0

    .line 888
    const/4 v14, 0x0

    .line 889
    const-wide/16 v15, 0x0

    .line 890
    .line 891
    const/16 v17, 0x0

    .line 892
    .line 893
    const/16 v18, 0x0

    .line 894
    .line 895
    const-wide/16 v19, 0x0

    .line 896
    .line 897
    const/16 v21, 0x2

    .line 898
    .line 899
    const/16 v22, 0x0

    .line 900
    .line 901
    const/16 v23, 0x1

    .line 902
    .line 903
    const/16 v24, 0x0

    .line 904
    .line 905
    const/16 v25, 0x0

    .line 906
    .line 907
    const/16 v29, 0x6180

    .line 908
    .line 909
    const v30, 0x3afaa

    .line 910
    .line 911
    .line 912
    move-object/from16 v6, v35

    .line 913
    .line 914
    invoke-static/range {v6 .. v30}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 915
    .line 916
    .line 917
    move-object/from16 v11, v27

    .line 918
    .line 919
    :cond_19
    const/4 v6, 0x0

    .line 920
    invoke-virtual {v11, v6}, Lz0/q;->Y(Z)V

    .line 921
    .line 922
    .line 923
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 924
    .line 925
    .line 926
    const v7, 0x3d49f9fe

    .line 927
    .line 928
    .line 929
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 930
    .line 931
    .line 932
    invoke-static {v0, v4}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 933
    .line 934
    .line 935
    move-result-object v4

    .line 936
    sget-object v7, LO0/c$a;->a:LO0/e;

    .line 937
    .line 938
    invoke-static {v7, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 939
    .line 940
    .line 941
    move-result-object v7

    .line 942
    iget-wide v8, v11, Lz0/q;->T:J

    .line 943
    .line 944
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 945
    .line 946
    .line 947
    move-result v6

    .line 948
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 949
    .line 950
    .line 951
    move-result-object v8

    .line 952
    invoke-static {v4, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 953
    .line 954
    .line 955
    move-result-object v4

    .line 956
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 957
    .line 958
    .line 959
    iget-boolean v9, v11, Lz0/q;->S:Z

    .line 960
    .line 961
    if-eqz v9, :cond_1a

    .line 962
    .line 963
    invoke-virtual {v11, v3}, Lz0/q;->H(Loi/a;)V

    .line 964
    .line 965
    .line 966
    :goto_16
    move-object/from16 v12, v39

    .line 967
    .line 968
    goto :goto_17

    .line 969
    :cond_1a
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 970
    .line 971
    .line 972
    goto :goto_16

    .line 973
    :goto_17
    invoke-static {v7, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 974
    .line 975
    .line 976
    move-object/from16 v3, p2

    .line 977
    .line 978
    invoke-static {v8, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 979
    .line 980
    .line 981
    move-object/from16 v10, v43

    .line 982
    .line 983
    move-object/from16 v13, v44

    .line 984
    .line 985
    invoke-static {v6, v11, v10, v11, v13}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 986
    .line 987
    .line 988
    move-object/from16 v12, v45

    .line 989
    .line 990
    invoke-static {v4, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 991
    .line 992
    .line 993
    sget v3, Loc/b;->M:F

    .line 994
    .line 995
    invoke-static {v0, v3}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 996
    .line 997
    .line 998
    move-result-object v10

    .line 999
    const v6, 0x7f080355

    .line 1000
    .line 1001
    .line 1002
    iget-wide v8, v2, Lsc/q;->b:J

    .line 1003
    .line 1004
    const/16 v7, 0x186

    .line 1005
    .line 1006
    invoke-static/range {v6 .. v11}, Lsc/y;->f(IIJLO0/i;Lz0/n;)V

    .line 1007
    .line 1008
    .line 1009
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 1010
    .line 1011
    .line 1012
    const/4 v6, 0x0

    .line 1013
    invoke-virtual {v11, v6}, Lz0/q;->Y(Z)V

    .line 1014
    .line 1015
    .line 1016
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 1017
    .line 1018
    .line 1019
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 1020
    .line 1021
    .line 1022
    move v4, v5

    .line 1023
    move/from16 v3, v31

    .line 1024
    .line 1025
    move/from16 v2, v41

    .line 1026
    .line 1027
    :goto_18
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v7

    .line 1031
    if-eqz v7, :cond_1b

    .line 1032
    .line 1033
    new-instance v0, Lsc/s;

    .line 1034
    .line 1035
    move/from16 v5, p5

    .line 1036
    .line 1037
    move/from16 v6, p6

    .line 1038
    .line 1039
    invoke-direct/range {v0 .. v6}, Lsc/s;-><init>(Lsc/k;FZZII)V

    .line 1040
    .line 1041
    .line 1042
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 1043
    .line 1044
    :cond_1b
    return-void
.end method

.method public static final e(ILV0/y;LO0/i;Lz0/n;I)V
    .locals 7

    .line 1
    const v0, -0x60bb53d4

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v4

    .line 8
    invoke-virtual {v4, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    const/16 v0, 0x20

    .line 13
    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    move p3, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 p3, 0x10

    .line 19
    .line 20
    :goto_0
    or-int/2addr p3, p4

    .line 21
    invoke-virtual {v4, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    const/16 v1, 0x100

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/16 v1, 0x80

    .line 31
    .line 32
    :goto_1
    or-int/2addr p3, v1

    .line 33
    and-int/lit16 v1, p3, 0x93

    .line 34
    .line 35
    const/16 v2, 0x92

    .line 36
    .line 37
    if-ne v1, v2, :cond_3

    .line 38
    .line 39
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 47
    .line 48
    .line 49
    move-object v2, p2

    .line 50
    goto :goto_4

    .line 51
    :cond_3
    :goto_2
    const v1, 0x3dd49f4f

    .line 52
    .line 53
    .line 54
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 62
    .line 63
    if-ne v1, v2, :cond_4

    .line 64
    .line 65
    new-instance v1, LQ7/b;

    .line 66
    .line 67
    const/16 v3, 0x8

    .line 68
    .line 69
    invoke-direct {v1, v3}, LQ7/b;-><init>(I)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_4
    check-cast v1, Loi/l;

    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    invoke-virtual {v4, v3}, Lz0/q;->Y(Z)V

    .line 79
    .line 80
    .line 81
    const v5, 0x3dd4af15

    .line 82
    .line 83
    .line 84
    invoke-virtual {v4, v5}, Lz0/q;->P(I)V

    .line 85
    .line 86
    .line 87
    and-int/lit8 v5, p3, 0x70

    .line 88
    .line 89
    if-ne v5, v0, :cond_5

    .line 90
    .line 91
    const/4 v0, 0x1

    .line 92
    goto :goto_3

    .line 93
    :cond_5
    move v0, v3

    .line 94
    :goto_3
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    if-nez v0, :cond_6

    .line 99
    .line 100
    if-ne v5, v2, :cond_7

    .line 101
    .line 102
    :cond_6
    new-instance v5, Lsc/w;

    .line 103
    .line 104
    invoke-direct {v5, p0, p1}, Lsc/w;-><init>(ILV0/y;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v4, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    :cond_7
    check-cast v5, Loi/l;

    .line 111
    .line 112
    invoke-virtual {v4, v3}, Lz0/q;->Y(Z)V

    .line 113
    .line 114
    .line 115
    shr-int/lit8 p3, p3, 0x3

    .line 116
    .line 117
    and-int/lit8 p3, p3, 0x70

    .line 118
    .line 119
    or-int/lit8 p3, p3, 0x6

    .line 120
    .line 121
    const/4 v6, 0x0

    .line 122
    move-object v2, p2

    .line 123
    move-object v3, v5

    .line 124
    move v5, p3

    .line 125
    invoke-static/range {v1 .. v6}, LR1/e;->b(Loi/l;LO0/i;Loi/l;Lz0/n;II)V

    .line 126
    .line 127
    .line 128
    :goto_4
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    if-eqz p2, :cond_8

    .line 133
    .line 134
    new-instance p3, Lcb/D;

    .line 135
    .line 136
    invoke-direct {p3, p0, p1, v2, p4}, Lcb/D;-><init>(ILV0/y;LO0/i;I)V

    .line 137
    .line 138
    .line 139
    iput-object p3, p2, Lz0/S0;->d:Loi/p;

    .line 140
    .line 141
    :cond_8
    return-void
.end method

.method public static final f(IIJLO0/i;Lz0/n;)V
    .locals 7

    .line 1
    const v0, 0x5e3ada01

    .line 2
    .line 3
    .line 4
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v4

    .line 8
    invoke-virtual {v4, p2, p3}, Lz0/q;->f(J)Z

    .line 9
    .line 10
    .line 11
    move-result p5

    .line 12
    const/16 v0, 0x20

    .line 13
    .line 14
    if-eqz p5, :cond_0

    .line 15
    .line 16
    move p5, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 p5, 0x10

    .line 19
    .line 20
    :goto_0
    or-int/2addr p5, p1

    .line 21
    and-int/lit16 v1, p5, 0x93

    .line 22
    .line 23
    const/16 v2, 0x92

    .line 24
    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 35
    .line 36
    .line 37
    move-object p5, p4

    .line 38
    goto :goto_3

    .line 39
    :cond_2
    :goto_1
    const v1, 0x38935dde

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 50
    .line 51
    if-ne v1, v2, :cond_3

    .line 52
    .line 53
    new-instance v1, LS/z1;

    .line 54
    .line 55
    const/4 v3, 0x7

    .line 56
    invoke-direct {v1, v3}, LS/z1;-><init>(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_3
    check-cast v1, Loi/l;

    .line 63
    .line 64
    const/4 v3, 0x0

    .line 65
    invoke-virtual {v4, v3}, Lz0/q;->Y(Z)V

    .line 66
    .line 67
    .line 68
    const v5, 0x38936dad

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4, v5}, Lz0/q;->P(I)V

    .line 72
    .line 73
    .line 74
    and-int/lit8 p5, p5, 0x70

    .line 75
    .line 76
    if-ne p5, v0, :cond_4

    .line 77
    .line 78
    const/4 p5, 0x1

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    move p5, v3

    .line 81
    :goto_2
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-nez p5, :cond_5

    .line 86
    .line 87
    if-ne v0, v2, :cond_6

    .line 88
    .line 89
    :cond_5
    new-instance v0, Lsc/u;

    .line 90
    .line 91
    invoke-direct {v0, p0, p2, p3}, Lsc/u;-><init>(IJ)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v4, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    :cond_6
    check-cast v0, Loi/l;

    .line 98
    .line 99
    invoke-virtual {v4, v3}, Lz0/q;->Y(Z)V

    .line 100
    .line 101
    .line 102
    const/16 v5, 0x36

    .line 103
    .line 104
    const/4 v6, 0x0

    .line 105
    move-object v2, p4

    .line 106
    move-object v3, v0

    .line 107
    invoke-static/range {v1 .. v6}, LR1/e;->b(Loi/l;LO0/i;Loi/l;Lz0/n;II)V

    .line 108
    .line 109
    .line 110
    move-object p5, v2

    .line 111
    :goto_3
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    if-eqz v0, :cond_7

    .line 116
    .line 117
    move-wide p3, p2

    .line 118
    move p2, p1

    .line 119
    move p1, p0

    .line 120
    new-instance p0, Lsc/v;

    .line 121
    .line 122
    invoke-direct/range {p0 .. p5}, Lsc/v;-><init>(IIJLO0/i;)V

    .line 123
    .line 124
    .line 125
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 126
    .line 127
    :cond_7
    return-void
.end method

.method public static final g(Ljava/lang/String;Lz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const v1, 0x378bb64d

    .line 4
    .line 5
    .line 6
    move-object/from16 v2, p1

    .line 7
    .line 8
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p2, 0x6

    .line 13
    .line 14
    const/4 v3, 0x4

    .line 15
    const/4 v4, 0x2

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    move v2, v3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v2, v4

    .line 27
    :goto_0
    or-int v2, p2, v2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move/from16 v2, p2

    .line 31
    .line 32
    :goto_1
    and-int/lit8 v5, v2, 0x3

    .line 33
    .line 34
    if-ne v5, v4, :cond_3

    .line 35
    .line 36
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-nez v5, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_4

    .line 47
    .line 48
    :cond_3
    :goto_2
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 49
    .line 50
    invoke-virtual {v1, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    check-cast v5, Landroid/content/Context;

    .line 55
    .line 56
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-virtual {v5}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    iget v5, v5, Landroid/content/res/Configuration;->fontScale:F

    .line 65
    .line 66
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 67
    .line 68
    sget v7, Loc/b;->j:F

    .line 69
    .line 70
    int-to-float v4, v4

    .line 71
    mul-float/2addr v4, v7

    .line 72
    const/4 v8, 0x6

    .line 73
    int-to-float v8, v8

    .line 74
    add-float/2addr v4, v8

    .line 75
    sget v8, Loc/b;->t:F

    .line 76
    .line 77
    div-float/2addr v8, v5

    .line 78
    int-to-float v3, v3

    .line 79
    invoke-static {v6, v7, v8, v4, v3}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    sget-object v4, LS/e;->a:LS/e$k;

    .line 84
    .line 85
    sget-object v5, LO0/c$a;->j:LO0/e$b;

    .line 86
    .line 87
    const/4 v6, 0x0

    .line 88
    invoke-static {v4, v5, v1, v6}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    iget-wide v5, v1, Lz0/q;->T:J

    .line 93
    .line 94
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    invoke-virtual {v1}, Lz0/q;->T()Lz0/J0;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    invoke-static {v3, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 107
    .line 108
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 112
    .line 113
    invoke-virtual {v1}, Lz0/q;->G()V

    .line 114
    .line 115
    .line 116
    iget-boolean v8, v1, Lz0/q;->S:Z

    .line 117
    .line 118
    if-eqz v8, :cond_4

    .line 119
    .line 120
    invoke-virtual {v1, v7}, Lz0/q;->H(Loi/a;)V

    .line 121
    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_4
    invoke-virtual {v1}, Lz0/q;->r()V

    .line 125
    .line 126
    .line 127
    :goto_3
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 128
    .line 129
    invoke-static {v4, v7, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 133
    .line 134
    invoke-static {v6, v4, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 135
    .line 136
    .line 137
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 142
    .line 143
    invoke-static {v1, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 144
    .line 145
    .line 146
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 147
    .line 148
    invoke-static {v1, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 149
    .line 150
    .line 151
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 152
    .line 153
    invoke-static {v3, v4, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 154
    .line 155
    .line 156
    sget-object v3, Lsc/A;->a:Lz0/T;

    .line 157
    .line 158
    invoke-virtual {v1, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    check-cast v3, Lsc/q;

    .line 163
    .line 164
    iget-wide v3, v3, Lsc/q;->c:J

    .line 165
    .line 166
    const/16 v5, 0x11

    .line 167
    .line 168
    invoke-static {v5}, LO1/q;->k(I)J

    .line 169
    .line 170
    .line 171
    move-result-wide v5

    .line 172
    sget-object v7, LD1/p;->e:LD1/p;

    .line 173
    .line 174
    and-int/lit8 v2, v2, 0xe

    .line 175
    .line 176
    const v8, 0x186000

    .line 177
    .line 178
    .line 179
    or-int v22, v2, v8

    .line 180
    .line 181
    const/16 v19, 0x0

    .line 182
    .line 183
    const/16 v20, 0x0

    .line 184
    .line 185
    move-object/from16 v21, v1

    .line 186
    .line 187
    const/4 v1, 0x0

    .line 188
    move-wide v2, v3

    .line 189
    move-wide v4, v5

    .line 190
    const/4 v6, 0x0

    .line 191
    const/4 v8, 0x0

    .line 192
    const-wide/16 v9, 0x0

    .line 193
    .line 194
    const/4 v11, 0x0

    .line 195
    const/4 v12, 0x0

    .line 196
    const-wide/16 v13, 0x0

    .line 197
    .line 198
    const/4 v15, 0x2

    .line 199
    const/16 v16, 0x0

    .line 200
    .line 201
    const/16 v17, 0x1

    .line 202
    .line 203
    const/16 v18, 0x0

    .line 204
    .line 205
    const/16 v23, 0x6180

    .line 206
    .line 207
    const v24, 0x3afaa

    .line 208
    .line 209
    .line 210
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 211
    .line 212
    .line 213
    move-object/from16 v1, v21

    .line 214
    .line 215
    const/4 v2, 0x1

    .line 216
    invoke-virtual {v1, v2}, Lz0/q;->Y(Z)V

    .line 217
    .line 218
    .line 219
    :goto_4
    invoke-virtual {v1}, Lz0/q;->a0()Lz0/S0;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    if-eqz v1, :cond_5

    .line 224
    .line 225
    new-instance v2, Lsc/t;

    .line 226
    .line 227
    move/from16 v3, p2

    .line 228
    .line 229
    invoke-direct {v2, v0, v3}, Lsc/t;-><init>(Ljava/lang/String;I)V

    .line 230
    .line 231
    .line 232
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 233
    .line 234
    :cond_5
    return-void
.end method

.method public static final h(FZLz0/n;I)LO0/i;
    .locals 0

    .line 1
    const p3, 0x4da7dbe9    # 3.520259E8f

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, p3}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    sget-object p1, La0/h;->a:La0/g;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p0}, Loc/b;->a(F)F

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    sget p3, Loc/b;->B:F

    .line 17
    .line 18
    add-float/2addr p1, p3

    .line 19
    invoke-static {p1}, La0/h;->a(F)La0/g;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-static {p0, p1, p2}, Lsc/y;->i(FLa0/g;Lz0/n;)LO0/i;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-interface {p2}, Lz0/n;->J()V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method public static final i(FLa0/g;Lz0/n;)LO0/i;
    .locals 3

    .line 1
    const-string v0, "shape"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x64b0324

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 10
    .line 11
    .line 12
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 13
    .line 14
    invoke-static {v0, p0}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0, p1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    sget v0, Loc/b;->B:F

    .line 23
    .line 24
    const v1, 0x7f06002b

    .line 25
    .line 26
    .line 27
    invoke-static {p2, v1}, Lu1/a;->a(Lz0/n;I)J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    invoke-static {v0, v1, v2, p0, p1}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-interface {p2}, Lz0/n;->J()V

    .line 36
    .line 37
    .line 38
    return-object p0
.end method
