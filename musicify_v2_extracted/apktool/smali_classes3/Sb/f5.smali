.class public final LSb/f5;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ZLz0/n;I)V
    .locals 18

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const v2, 0x6ee43ca6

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
    move-result-object v8

    .line 14
    and-int/lit8 v2, v1, 0x6

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x4

    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v8, v3}, Lz0/q;->c(Z)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    move v2, v4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v2, 0x2

    .line 29
    :goto_0
    or-int/2addr v2, v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v1

    .line 32
    :goto_1
    and-int/lit8 v5, v1, 0x30

    .line 33
    .line 34
    if-nez v5, :cond_3

    .line 35
    .line 36
    invoke-virtual {v8, v0}, Lz0/q;->c(Z)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    const/16 v5, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v5, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v2, v5

    .line 48
    :cond_3
    and-int/lit16 v5, v1, 0x180

    .line 49
    .line 50
    const/16 v6, 0x100

    .line 51
    .line 52
    if-nez v5, :cond_5

    .line 53
    .line 54
    const/4 v5, 0x0

    .line 55
    invoke-virtual {v8, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_4

    .line 60
    .line 61
    move v5, v6

    .line 62
    goto :goto_3

    .line 63
    :cond_4
    const/16 v5, 0x80

    .line 64
    .line 65
    :goto_3
    or-int/2addr v2, v5

    .line 66
    :cond_5
    and-int/lit16 v5, v2, 0x93

    .line 67
    .line 68
    const/16 v7, 0x92

    .line 69
    .line 70
    if-ne v5, v7, :cond_7

    .line 71
    .line 72
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-nez v5, :cond_6

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_6
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 80
    .line 81
    .line 82
    goto/16 :goto_9

    .line 83
    .line 84
    :cond_7
    :goto_4
    if-nez v0, :cond_8

    .line 85
    .line 86
    const v5, -0x6d6f1c26

    .line 87
    .line 88
    .line 89
    invoke-virtual {v8, v5}, Lz0/q;->P(I)V

    .line 90
    .line 91
    .line 92
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 93
    .line 94
    invoke-virtual {v8, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    check-cast v5, Lbc/a;

    .line 99
    .line 100
    iget-wide v9, v5, Lbc/a;->J:J

    .line 101
    .line 102
    invoke-virtual {v8, v3}, Lz0/q;->Y(Z)V

    .line 103
    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_8
    const v5, -0x6d6e3acb

    .line 107
    .line 108
    .line 109
    invoke-virtual {v8, v5}, Lz0/q;->P(I)V

    .line 110
    .line 111
    .line 112
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 113
    .line 114
    invoke-virtual {v8, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    check-cast v5, Lbc/a;

    .line 119
    .line 120
    iget-wide v9, v5, Lbc/a;->C:J

    .line 121
    .line 122
    invoke-virtual {v8, v3}, Lz0/q;->Y(Z)V

    .line 123
    .line 124
    .line 125
    :goto_5
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 126
    .line 127
    sget v7, LSb/t5;->d:F

    .line 128
    .line 129
    invoke-static {v5, v7}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 130
    .line 131
    .line 132
    move-result-object v11

    .line 133
    xor-int/lit8 v14, v0, 0x1

    .line 134
    .line 135
    const v7, 0x78576d7b

    .line 136
    .line 137
    .line 138
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 146
    .line 147
    if-ne v7, v12, :cond_9

    .line 148
    .line 149
    invoke-static {v8}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    :cond_9
    check-cast v7, LQ/k;

    .line 154
    .line 155
    invoke-virtual {v8, v3}, Lz0/q;->Y(Z)V

    .line 156
    .line 157
    .line 158
    new-instance v15, Lw1/l;

    .line 159
    .line 160
    const/4 v13, 0x1

    .line 161
    invoke-direct {v15, v13}, Lw1/l;-><init>(I)V

    .line 162
    .line 163
    .line 164
    const v13, 0x78577a42

    .line 165
    .line 166
    .line 167
    invoke-virtual {v8, v13}, Lz0/q;->P(I)V

    .line 168
    .line 169
    .line 170
    and-int/lit16 v13, v2, 0x380

    .line 171
    .line 172
    if-ne v13, v6, :cond_a

    .line 173
    .line 174
    const/4 v6, 0x1

    .line 175
    goto :goto_6

    .line 176
    :cond_a
    move v6, v3

    .line 177
    :goto_6
    and-int/lit8 v2, v2, 0xe

    .line 178
    .line 179
    if-ne v2, v4, :cond_b

    .line 180
    .line 181
    const/4 v2, 0x1

    .line 182
    goto :goto_7

    .line 183
    :cond_b
    move v2, v3

    .line 184
    :goto_7
    or-int/2addr v2, v6

    .line 185
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    if-nez v2, :cond_c

    .line 190
    .line 191
    if-ne v4, v12, :cond_d

    .line 192
    .line 193
    :cond_c
    new-instance v4, LCk/v0;

    .line 194
    .line 195
    const/4 v2, 0x4

    .line 196
    invoke-direct {v4, v2}, LCk/v0;-><init>(I)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v8, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    :cond_d
    move-object/from16 v16, v4

    .line 203
    .line 204
    check-cast v16, Loi/a;

    .line 205
    .line 206
    invoke-virtual {v8, v3}, Lz0/q;->Y(Z)V

    .line 207
    .line 208
    .line 209
    const/16 v17, 0x8

    .line 210
    .line 211
    const/4 v13, 0x0

    .line 212
    move-object v12, v7

    .line 213
    const/4 v2, 0x1

    .line 214
    invoke-static/range {v11 .. v17}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    sget-object v6, LO0/c$a;->e:LO0/e;

    .line 219
    .line 220
    invoke-static {v6, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    iget-wide v11, v8, Lz0/q;->T:J

    .line 225
    .line 226
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 227
    .line 228
    .line 229
    move-result v7

    .line 230
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 231
    .line 232
    .line 233
    move-result-object v11

    .line 234
    invoke-static {v4, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 235
    .line 236
    .line 237
    move-result-object v4

    .line 238
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 239
    .line 240
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 241
    .line 242
    .line 243
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 244
    .line 245
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 246
    .line 247
    .line 248
    iget-boolean v13, v8, Lz0/q;->S:Z

    .line 249
    .line 250
    if-eqz v13, :cond_e

    .line 251
    .line 252
    invoke-virtual {v8, v12}, Lz0/q;->H(Loi/a;)V

    .line 253
    .line 254
    .line 255
    goto :goto_8

    .line 256
    :cond_e
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 257
    .line 258
    .line 259
    :goto_8
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 260
    .line 261
    invoke-static {v6, v12, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 262
    .line 263
    .line 264
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 265
    .line 266
    invoke-static {v11, v6, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 267
    .line 268
    .line 269
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 270
    .line 271
    .line 272
    move-result-object v6

    .line 273
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 274
    .line 275
    invoke-static {v8, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 276
    .line 277
    .line 278
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 279
    .line 280
    invoke-static {v8, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 281
    .line 282
    .line 283
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 284
    .line 285
    invoke-static {v4, v6, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 286
    .line 287
    .line 288
    const v4, -0x53b72cac

    .line 289
    .line 290
    .line 291
    const v6, 0x7f140b7f

    .line 292
    .line 293
    .line 294
    invoke-static {v8, v4, v6, v8, v3}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    sget v3, LSb/t5;->c:F

    .line 299
    .line 300
    invoke-static {v5, v3}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 301
    .line 302
    .line 303
    move-result-object v5

    .line 304
    const v3, 0x7f0807a2

    .line 305
    .line 306
    .line 307
    const/4 v6, 0x6

    .line 308
    invoke-static {v3, v8, v6}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 309
    .line 310
    .line 311
    move-result-object v3

    .line 312
    move-wide v6, v9

    .line 313
    const/16 v9, 0x180

    .line 314
    .line 315
    const/4 v10, 0x0

    .line 316
    invoke-static/range {v3 .. v10}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v8, v2}, Lz0/q;->Y(Z)V

    .line 320
    .line 321
    .line 322
    :goto_9
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    if-eqz v2, :cond_f

    .line 327
    .line 328
    new-instance v3, LSb/d5;

    .line 329
    .line 330
    invoke-direct {v3, v0, v1}, LSb/d5;-><init>(ZI)V

    .line 331
    .line 332
    .line 333
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 334
    .line 335
    :cond_f
    return-void
.end method

.method public static final b(FLz0/n;I)V
    .locals 17

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const v2, 0x56bae5a7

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
    move-result-object v11

    .line 14
    and-int/lit8 v2, v1, 0x6

    .line 15
    .line 16
    const/4 v3, 0x2

    .line 17
    const/4 v4, 0x4

    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v11, v0}, Lz0/q;->d(F)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    move v2, v4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v2, v3

    .line 29
    :goto_0
    or-int/2addr v2, v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v1

    .line 32
    :goto_1
    and-int/lit8 v5, v2, 0x3

    .line 33
    .line 34
    if-ne v5, v3, :cond_3

    .line 35
    .line 36
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 44
    .line 45
    .line 46
    move-object v12, v11

    .line 47
    goto/16 :goto_5

    .line 48
    .line 49
    :cond_3
    :goto_2
    invoke-static {v11}, LRb/a;->f(Lz0/n;)J

    .line 50
    .line 51
    .line 52
    move-result-wide v5

    .line 53
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 54
    .line 55
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Lbc/a;

    .line 60
    .line 61
    iget-wide v7, v3, Lbc/a;->D:J

    .line 62
    .line 63
    const/4 v15, 0x0

    .line 64
    invoke-static {v7, v8, v11, v15}, LRb/a;->h(JLz0/n;I)J

    .line 65
    .line 66
    .line 67
    move-result-wide v7

    .line 68
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 69
    .line 70
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    check-cast v3, Landroid/content/Context;

    .line 75
    .line 76
    const/4 v9, 0x0

    .line 77
    cmpg-float v10, v0, v9

    .line 78
    .line 79
    if-gtz v10, :cond_4

    .line 80
    .line 81
    const v10, 0x7f140acc

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_4
    const/16 v10, 0x64

    .line 93
    .line 94
    int-to-float v10, v10

    .line 95
    mul-float/2addr v10, v0

    .line 96
    float-to-int v10, v10

    .line 97
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v10

    .line 101
    filled-new-array {v10}, [Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v10

    .line 105
    const v12, 0x7f1407ba

    .line 106
    .line 107
    .line 108
    invoke-virtual {v3, v12, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :goto_3
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 116
    .line 117
    sget v12, LSb/t5;->a:F

    .line 118
    .line 119
    invoke-static {v10, v12}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 120
    .line 121
    .line 122
    move-result-object v10

    .line 123
    const v12, -0x74496c12

    .line 124
    .line 125
    .line 126
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v12

    .line 133
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v13

    .line 137
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 138
    .line 139
    if-nez v12, :cond_5

    .line 140
    .line 141
    if-ne v13, v14, :cond_6

    .line 142
    .line 143
    :cond_5
    new-instance v13, LCk/k0;

    .line 144
    .line 145
    const/4 v12, 0x2

    .line 146
    invoke-direct {v13, v3, v12}, LCk/k0;-><init>(Ljava/lang/Object;I)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    :cond_6
    check-cast v13, Loi/l;

    .line 153
    .line 154
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 155
    .line 156
    .line 157
    invoke-static {v10, v15, v13}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    cmpl-float v9, v0, v9

    .line 162
    .line 163
    if-ltz v9, :cond_a

    .line 164
    .line 165
    const v9, -0x14e2ffe6

    .line 166
    .line 167
    .line 168
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 169
    .line 170
    .line 171
    move-wide v8, v7

    .line 172
    sget v7, LSb/t5;->e:F

    .line 173
    .line 174
    int-to-float v10, v15

    .line 175
    const v12, -0x74495cd9

    .line 176
    .line 177
    .line 178
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 179
    .line 180
    .line 181
    and-int/lit8 v2, v2, 0xe

    .line 182
    .line 183
    if-ne v2, v4, :cond_7

    .line 184
    .line 185
    const/4 v2, 0x1

    .line 186
    goto :goto_4

    .line 187
    :cond_7
    move v2, v15

    .line 188
    :goto_4
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    if-nez v2, :cond_8

    .line 193
    .line 194
    if-ne v4, v14, :cond_9

    .line 195
    .line 196
    :cond_8
    new-instance v4, LSb/a5;

    .line 197
    .line 198
    invoke-direct {v4, v0}, LSb/a5;-><init>(F)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v11, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    :cond_9
    check-cast v4, Loi/a;

    .line 205
    .line 206
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 207
    .line 208
    .line 209
    const/4 v14, 0x0

    .line 210
    move-object v12, v11

    .line 211
    move v11, v10

    .line 212
    const/4 v10, 0x1

    .line 213
    const v13, 0x180c00

    .line 214
    .line 215
    .line 216
    move-object/from16 v16, v4

    .line 217
    .line 218
    move-object v4, v3

    .line 219
    move-object/from16 v3, v16

    .line 220
    .line 221
    invoke-static/range {v3 .. v14}, Lw0/w3;->b(Loi/a;LO0/i;JFJIFLz0/n;II)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v12, v15}, Lz0/q;->Y(Z)V

    .line 225
    .line 226
    .line 227
    goto :goto_5

    .line 228
    :cond_a
    move-wide v4, v5

    .line 229
    move-wide v8, v7

    .line 230
    move-object v12, v11

    .line 231
    const v2, -0x14dda2f0

    .line 232
    .line 233
    .line 234
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    .line 235
    .line 236
    .line 237
    sget v6, LSb/t5;->e:F

    .line 238
    .line 239
    int-to-float v10, v15

    .line 240
    const/4 v13, 0x0

    .line 241
    move-wide v7, v8

    .line 242
    const/4 v9, 0x1

    .line 243
    move-object v11, v12

    .line 244
    const v12, 0x30180

    .line 245
    .line 246
    .line 247
    invoke-static/range {v3 .. v13}, Lw0/w3;->a(LO0/i;JFJIFLz0/n;II)V

    .line 248
    .line 249
    .line 250
    move-object v12, v11

    .line 251
    invoke-virtual {v12, v15}, Lz0/q;->Y(Z)V

    .line 252
    .line 253
    .line 254
    :goto_5
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    if-eqz v2, :cond_b

    .line 259
    .line 260
    new-instance v3, LSb/b5;

    .line 261
    .line 262
    invoke-direct {v3, v0, v1}, LSb/b5;-><init>(FI)V

    .line 263
    .line 264
    .line 265
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 266
    .line 267
    :cond_b
    return-void
.end method

.method public static final c(IIZLz0/n;I)V
    .locals 9

    .line 1
    const v0, -0x656f7c48

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    invoke-virtual {v6, p0}, Lz0/q;->e(I)Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    if-eqz p3, :cond_0

    .line 13
    .line 14
    const/4 p3, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p3, 0x2

    .line 17
    :goto_0
    or-int/2addr p3, p4

    .line 18
    invoke-virtual {v6, p1}, Lz0/q;->e(I)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v0, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr p3, v0

    .line 30
    invoke-virtual {v6, p2}, Lz0/q;->c(Z)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const/16 v0, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v0, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr p3, v0

    .line 42
    and-int/lit16 v0, p3, 0x93

    .line 43
    .line 44
    const/16 v1, 0x92

    .line 45
    .line 46
    if-ne v0, v1, :cond_4

    .line 47
    .line 48
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_3

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_3
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 56
    .line 57
    .line 58
    goto :goto_6

    .line 59
    :cond_4
    :goto_3
    const/4 v0, 0x0

    .line 60
    const/4 v1, 0x1

    .line 61
    const-wide/16 v2, 0x0

    .line 62
    .line 63
    if-eqz p2, :cond_5

    .line 64
    .line 65
    const v4, 0x50e98432

    .line 66
    .line 67
    .line 68
    invoke-virtual {v6, v4}, Lz0/q;->P(I)V

    .line 69
    .line 70
    .line 71
    invoke-static {v2, v3, v6, v1}, LRb/a;->h(JLz0/n;I)J

    .line 72
    .line 73
    .line 74
    move-result-wide v1

    .line 75
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 76
    .line 77
    .line 78
    :goto_4
    move-wide v4, v1

    .line 79
    goto :goto_5

    .line 80
    :cond_5
    const v4, 0x50ea144c

    .line 81
    .line 82
    .line 83
    invoke-virtual {v6, v4}, Lz0/q;->P(I)V

    .line 84
    .line 85
    .line 86
    invoke-static {v2, v3, v6, v1}, LRb/a;->g(JLz0/n;I)J

    .line 87
    .line 88
    .line 89
    move-result-wide v1

    .line 90
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 91
    .line 92
    .line 93
    goto :goto_4

    .line 94
    :goto_5
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 95
    .line 96
    sget v1, LSb/t5;->b:F

    .line 97
    .line 98
    invoke-static {v0, v1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    shl-int/lit8 p3, p3, 0x3

    .line 103
    .line 104
    and-int/lit8 p3, p3, 0x70

    .line 105
    .line 106
    or-int/lit8 p3, p3, 0x6

    .line 107
    .line 108
    invoke-static {p0, v6, p3}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-static {v6, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    const/16 v7, 0x180

    .line 117
    .line 118
    const/4 v8, 0x0

    .line 119
    invoke-static/range {v1 .. v8}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 120
    .line 121
    .line 122
    :goto_6
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 123
    .line 124
    .line 125
    move-result-object p3

    .line 126
    if-eqz p3, :cond_6

    .line 127
    .line 128
    new-instance v0, LSb/c5;

    .line 129
    .line 130
    invoke-direct {v0, p0, p1, p4, p2}, LSb/c5;-><init>(IIIZ)V

    .line 131
    .line 132
    .line 133
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 134
    .line 135
    :cond_6
    return-void
.end method

.method public static final d(LO0/i;IFILSb/g5;Lz0/n;II)V
    .locals 14

    .line 1
    move/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v5, p4

    .line 4
    .line 5
    move/from16 v6, p6

    .line 6
    .line 7
    const v0, 0xc6794bc

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p5

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    and-int/lit8 v1, p7, 0x1

    .line 17
    .line 18
    const/4 v4, 0x4

    .line 19
    const/4 v7, 0x2

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    or-int/lit8 v8, v6, 0x6

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v8, v6, 0x6

    .line 26
    .line 27
    if-nez v8, :cond_2

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v8

    .line 33
    if-eqz v8, :cond_1

    .line 34
    .line 35
    move v8, v4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move v8, v7

    .line 38
    :goto_0
    or-int/2addr v8, v6

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v8, v6

    .line 41
    :goto_1
    and-int/lit8 v9, v6, 0x30

    .line 42
    .line 43
    if-nez v9, :cond_4

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Lz0/q;->e(I)Z

    .line 46
    .line 47
    .line 48
    move-result v9

    .line 49
    if-eqz v9, :cond_3

    .line 50
    .line 51
    const/16 v9, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    const/16 v9, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v8, v9

    .line 57
    :cond_4
    and-int/lit16 v9, v6, 0x180

    .line 58
    .line 59
    if-nez v9, :cond_6

    .line 60
    .line 61
    invoke-virtual {v0, v3}, Lz0/q;->d(F)Z

    .line 62
    .line 63
    .line 64
    move-result v9

    .line 65
    if-eqz v9, :cond_5

    .line 66
    .line 67
    const/16 v9, 0x100

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_5
    const/16 v9, 0x80

    .line 71
    .line 72
    :goto_3
    or-int/2addr v8, v9

    .line 73
    :cond_6
    and-int/lit16 v9, v6, 0xc00

    .line 74
    .line 75
    if-nez v9, :cond_8

    .line 76
    .line 77
    move/from16 v9, p3

    .line 78
    .line 79
    invoke-virtual {v0, v9}, Lz0/q;->e(I)Z

    .line 80
    .line 81
    .line 82
    move-result v10

    .line 83
    if-eqz v10, :cond_7

    .line 84
    .line 85
    const/16 v10, 0x800

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_7
    const/16 v10, 0x400

    .line 89
    .line 90
    :goto_4
    or-int/2addr v8, v10

    .line 91
    goto :goto_5

    .line 92
    :cond_8
    move/from16 v9, p3

    .line 93
    .line 94
    :goto_5
    and-int/lit16 v10, v6, 0x6000

    .line 95
    .line 96
    if-nez v10, :cond_a

    .line 97
    .line 98
    invoke-virtual {v0, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v10

    .line 102
    if-eqz v10, :cond_9

    .line 103
    .line 104
    const/16 v10, 0x4000

    .line 105
    .line 106
    goto :goto_6

    .line 107
    :cond_9
    const/16 v10, 0x2000

    .line 108
    .line 109
    :goto_6
    or-int/2addr v8, v10

    .line 110
    :cond_a
    and-int/lit8 v10, p7, 0x20

    .line 111
    .line 112
    const/high16 v11, 0x30000

    .line 113
    .line 114
    if-eqz v10, :cond_b

    .line 115
    .line 116
    or-int/2addr v8, v11

    .line 117
    goto :goto_8

    .line 118
    :cond_b
    and-int v10, v6, v11

    .line 119
    .line 120
    if-nez v10, :cond_d

    .line 121
    .line 122
    const/4 v10, 0x0

    .line 123
    invoke-virtual {v0, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v10

    .line 127
    if-eqz v10, :cond_c

    .line 128
    .line 129
    const/high16 v10, 0x20000

    .line 130
    .line 131
    goto :goto_7

    .line 132
    :cond_c
    const/high16 v10, 0x10000

    .line 133
    .line 134
    :goto_7
    or-int/2addr v8, v10

    .line 135
    :cond_d
    :goto_8
    const v10, 0x12493

    .line 136
    .line 137
    .line 138
    and-int/2addr v10, v8

    .line 139
    const v11, 0x12492

    .line 140
    .line 141
    .line 142
    if-ne v10, v11, :cond_f

    .line 143
    .line 144
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 145
    .line 146
    .line 147
    move-result v10

    .line 148
    if-nez v10, :cond_e

    .line 149
    .line 150
    goto :goto_9

    .line 151
    :cond_e
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 152
    .line 153
    .line 154
    move-object v1, p0

    .line 155
    goto/16 :goto_10

    .line 156
    .line 157
    :cond_f
    :goto_9
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 158
    .line 159
    .line 160
    and-int/lit8 v10, v6, 0x1

    .line 161
    .line 162
    if-eqz v10, :cond_12

    .line 163
    .line 164
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 165
    .line 166
    .line 167
    move-result v10

    .line 168
    if-eqz v10, :cond_10

    .line 169
    .line 170
    goto :goto_b

    .line 171
    :cond_10
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 172
    .line 173
    .line 174
    :cond_11
    :goto_a
    move-object v1, p0

    .line 175
    goto :goto_c

    .line 176
    :cond_12
    :goto_b
    if-eqz v1, :cond_11

    .line 177
    .line 178
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 179
    .line 180
    goto :goto_a

    .line 181
    :goto_c
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 182
    .line 183
    .line 184
    const/16 p0, 0x64

    .line 185
    .line 186
    if-eq p1, p0, :cond_22

    .line 187
    .line 188
    if-nez p1, :cond_13

    .line 189
    .line 190
    goto/16 :goto_11

    .line 191
    .line 192
    :cond_13
    const/4 p0, 0x0

    .line 193
    const/16 v10, 0x9

    .line 194
    .line 195
    const v11, 0x7f140480

    .line 196
    .line 197
    .line 198
    const v12, 0x7f0804c3

    .line 199
    .line 200
    .line 201
    if-eq p1, v7, :cond_18

    .line 202
    .line 203
    const/4 v13, 0x3

    .line 204
    if-eq p1, v13, :cond_17

    .line 205
    .line 206
    if-eq p1, v4, :cond_16

    .line 207
    .line 208
    const/16 v4, 0x8

    .line 209
    .line 210
    if-eq p1, v4, :cond_15

    .line 211
    .line 212
    if-eq p1, v10, :cond_14

    .line 213
    .line 214
    sget-object v4, LSb/v5;->a:LSb/v5;

    .line 215
    .line 216
    goto :goto_d

    .line 217
    :cond_14
    new-instance v4, LSb/x5;

    .line 218
    .line 219
    invoke-direct {v4, v12, v11}, LSb/x5;-><init>(II)V

    .line 220
    .line 221
    .line 222
    goto :goto_d

    .line 223
    :cond_15
    new-instance v4, LSb/x5;

    .line 224
    .line 225
    const v11, 0x7f0804c4

    .line 226
    .line 227
    .line 228
    const v12, 0x7f140acc

    .line 229
    .line 230
    .line 231
    invoke-direct {v4, v11, v12}, LSb/x5;-><init>(II)V

    .line 232
    .line 233
    .line 234
    goto :goto_d

    .line 235
    :cond_16
    sget-object v4, LSb/w5;->a:LSb/w5;

    .line 236
    .line 237
    goto :goto_d

    .line 238
    :cond_17
    new-instance v4, LSb/x5;

    .line 239
    .line 240
    const v11, 0x7f0804c0

    .line 241
    .line 242
    .line 243
    const v12, 0x7f140487

    .line 244
    .line 245
    .line 246
    invoke-direct {v4, v11, v12}, LSb/x5;-><init>(II)V

    .line 247
    .line 248
    .line 249
    goto :goto_d

    .line 250
    :cond_18
    cmpl-float v4, v3, p0

    .line 251
    .line 252
    if-lez v4, :cond_19

    .line 253
    .line 254
    sget-object v4, LSb/w5;->a:LSb/w5;

    .line 255
    .line 256
    goto :goto_d

    .line 257
    :cond_19
    iget-boolean v4, v5, LSb/g5;->b:Z

    .line 258
    .line 259
    if-nez v4, :cond_1a

    .line 260
    .line 261
    sget-object v4, LSb/y5;->a:LSb/y5;

    .line 262
    .line 263
    goto :goto_d

    .line 264
    :cond_1a
    new-instance v4, LSb/x5;

    .line 265
    .line 266
    invoke-direct {v4, v12, v11}, LSb/x5;-><init>(II)V

    .line 267
    .line 268
    .line 269
    :goto_d
    sget-object v11, LSb/v5;->a:LSb/v5;

    .line 270
    .line 271
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v12

    .line 275
    if-eqz v12, :cond_1b

    .line 276
    .line 277
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    if-eqz p0, :cond_23

    .line 282
    .line 283
    new-instance v0, LSb/Y4;

    .line 284
    .line 285
    move v2, p1

    .line 286
    move/from16 v7, p7

    .line 287
    .line 288
    move v4, v9

    .line 289
    invoke-direct/range {v0 .. v7}, LSb/Y4;-><init>(LO0/i;IFILSb/g5;II)V

    .line 290
    .line 291
    .line 292
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 293
    .line 294
    return-void

    .line 295
    :cond_1b
    sget v2, LSb/t5;->b:F

    .line 296
    .line 297
    invoke-static {v1, v2, p0, v7}, LS/f1;->t(LO0/i;FFI)LO0/i;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    sget-object v2, LO0/c$a;->e:LO0/e;

    .line 302
    .line 303
    const/4 v6, 0x0

    .line 304
    invoke-static {v2, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    iget-wide v12, v0, Lz0/q;->T:J

    .line 309
    .line 310
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 311
    .line 312
    .line 313
    move-result v7

    .line 314
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 315
    .line 316
    .line 317
    move-result-object v9

    .line 318
    invoke-static {p0, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 319
    .line 320
    .line 321
    move-result-object p0

    .line 322
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 323
    .line 324
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 325
    .line 326
    .line 327
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 328
    .line 329
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 330
    .line 331
    .line 332
    iget-boolean v13, v0, Lz0/q;->S:Z

    .line 333
    .line 334
    if-eqz v13, :cond_1c

    .line 335
    .line 336
    invoke-virtual {v0, v12}, Lz0/q;->H(Loi/a;)V

    .line 337
    .line 338
    .line 339
    goto :goto_e

    .line 340
    :cond_1c
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 341
    .line 342
    .line 343
    :goto_e
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 344
    .line 345
    invoke-static {v2, v12, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 346
    .line 347
    .line 348
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 349
    .line 350
    invoke-static {v9, v2, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 351
    .line 352
    .line 353
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 358
    .line 359
    invoke-static {v0, v2, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 360
    .line 361
    .line 362
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 363
    .line 364
    invoke-static {v0, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 365
    .line 366
    .line 367
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 368
    .line 369
    invoke-static {p0, v2, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 370
    .line 371
    .line 372
    instance-of p0, v4, LSb/u5;

    .line 373
    .line 374
    iget-boolean v2, v5, LSb/g5;->a:Z

    .line 375
    .line 376
    if-eqz p0, :cond_1d

    .line 377
    .line 378
    const p0, -0x140606eb

    .line 379
    .line 380
    .line 381
    invoke-virtual {v0, p0}, Lz0/q;->P(I)V

    .line 382
    .line 383
    .line 384
    shr-int/lit8 p0, v8, 0x9

    .line 385
    .line 386
    and-int/lit16 p0, p0, 0x380

    .line 387
    .line 388
    invoke-static {v2, v0, p0}, LSb/f5;->a(ZLz0/n;I)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v0, v6}, Lz0/q;->Y(Z)V

    .line 392
    .line 393
    .line 394
    goto :goto_f

    .line 395
    :cond_1d
    instance-of p0, v4, LSb/w5;

    .line 396
    .line 397
    if-eqz p0, :cond_1e

    .line 398
    .line 399
    const p0, -0x1405e92c

    .line 400
    .line 401
    .line 402
    invoke-virtual {v0, p0}, Lz0/q;->P(I)V

    .line 403
    .line 404
    .line 405
    shr-int/lit8 p0, v8, 0x6

    .line 406
    .line 407
    and-int/lit8 p0, p0, 0xe

    .line 408
    .line 409
    invoke-static {v3, v0, p0}, LSb/f5;->b(FLz0/n;I)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v0, v6}, Lz0/q;->Y(Z)V

    .line 413
    .line 414
    .line 415
    goto :goto_f

    .line 416
    :cond_1e
    instance-of p0, v4, LSb/y5;

    .line 417
    .line 418
    if-eqz p0, :cond_1f

    .line 419
    .line 420
    const p0, -0x1405de9c

    .line 421
    .line 422
    .line 423
    invoke-virtual {v0, p0}, Lz0/q;->P(I)V

    .line 424
    .line 425
    .line 426
    invoke-static {v0, v6}, LSb/f5;->e(Lz0/n;I)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v0, v6}, Lz0/q;->Y(Z)V

    .line 430
    .line 431
    .line 432
    goto :goto_f

    .line 433
    :cond_1f
    instance-of p0, v4, LSb/x5;

    .line 434
    .line 435
    if-eqz p0, :cond_20

    .line 436
    .line 437
    const p0, -0x1405d589

    .line 438
    .line 439
    .line 440
    invoke-virtual {v0, p0}, Lz0/q;->P(I)V

    .line 441
    .line 442
    .line 443
    check-cast v4, LSb/x5;

    .line 444
    .line 445
    iget p0, v4, LSb/x5;->a:I

    .line 446
    .line 447
    iget v4, v4, LSb/x5;->b:I

    .line 448
    .line 449
    invoke-static {p0, v4, v2, v0, v6}, LSb/f5;->c(IIZLz0/n;I)V

    .line 450
    .line 451
    .line 452
    invoke-virtual {v0, v6}, Lz0/q;->Y(Z)V

    .line 453
    .line 454
    .line 455
    goto :goto_f

    .line 456
    :cond_20
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result p0

    .line 460
    if-eqz p0, :cond_21

    .line 461
    .line 462
    const p0, -0x6cb15170

    .line 463
    .line 464
    .line 465
    invoke-virtual {v0, p0}, Lz0/q;->P(I)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v0, v6}, Lz0/q;->Y(Z)V

    .line 469
    .line 470
    .line 471
    :goto_f
    const/4 p0, 0x1

    .line 472
    invoke-virtual {v0, p0}, Lz0/q;->Y(Z)V

    .line 473
    .line 474
    .line 475
    :goto_10
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 476
    .line 477
    .line 478
    move-result-object p0

    .line 479
    if-eqz p0, :cond_23

    .line 480
    .line 481
    new-instance v0, LSb/Z4;

    .line 482
    .line 483
    move v2, p1

    .line 484
    move/from16 v4, p3

    .line 485
    .line 486
    move/from16 v6, p6

    .line 487
    .line 488
    move/from16 v7, p7

    .line 489
    .line 490
    invoke-direct/range {v0 .. v7}, LSb/Z4;-><init>(LO0/i;IFILSb/g5;II)V

    .line 491
    .line 492
    .line 493
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 494
    .line 495
    return-void

    .line 496
    :cond_21
    const p0, -0x14060d27

    .line 497
    .line 498
    .line 499
    invoke-static {p0, v0, v6}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 500
    .line 501
    .line 502
    move-result-object p0

    .line 503
    throw p0

    .line 504
    :cond_22
    :goto_11
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 505
    .line 506
    .line 507
    move-result-object p0

    .line 508
    if-eqz p0, :cond_23

    .line 509
    .line 510
    new-instance v0, LSb/X4;

    .line 511
    .line 512
    move v2, p1

    .line 513
    move/from16 v3, p2

    .line 514
    .line 515
    move/from16 v4, p3

    .line 516
    .line 517
    move-object/from16 v5, p4

    .line 518
    .line 519
    move/from16 v6, p6

    .line 520
    .line 521
    move/from16 v7, p7

    .line 522
    .line 523
    invoke-direct/range {v0 .. v7}, LSb/X4;-><init>(LO0/i;IFILSb/g5;II)V

    .line 524
    .line 525
    .line 526
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 527
    .line 528
    :cond_23
    return-void
.end method

.method public static final e(Lz0/n;I)V
    .locals 19

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    const v1, -0x7103516d

    .line 4
    .line 5
    .line 6
    move-object/from16 v2, p0

    .line 7
    .line 8
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v10

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 26
    .line 27
    invoke-virtual {v10, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lbc/a;

    .line 32
    .line 33
    iget-wide v1, v1, Lbc/a;->D:J

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    invoke-static {v1, v2, v10, v3}, LRb/a;->h(JLz0/n;I)J

    .line 37
    .line 38
    .line 39
    move-result-wide v1

    .line 40
    invoke-static {v10}, LRb/a;->f(Lz0/n;)J

    .line 41
    .line 42
    .line 43
    move-result-wide v5

    .line 44
    const v4, 0x7f140acc

    .line 45
    .line 46
    .line 47
    invoke-static {v10, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 52
    .line 53
    sget v8, LSb/t5;->a:F

    .line 54
    .line 55
    invoke-static {v7, v8}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    const v8, 0x70009f02

    .line 60
    .line 61
    .line 62
    invoke-virtual {v10, v8}, Lz0/q;->P(I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v10, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v8

    .line 69
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    if-nez v8, :cond_2

    .line 74
    .line 75
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 76
    .line 77
    if-ne v9, v8, :cond_3

    .line 78
    .line 79
    :cond_2
    new-instance v9, LSb/e5;

    .line 80
    .line 81
    const/4 v8, 0x0

    .line 82
    invoke-direct {v9, v4, v8}, LSb/e5;-><init>(Ljava/lang/String;I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v10, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    check-cast v9, Loi/l;

    .line 89
    .line 90
    invoke-virtual {v10, v3}, Lz0/q;->Y(Z)V

    .line 91
    .line 92
    .line 93
    invoke-static {v7, v3, v9}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    sget-object v4, Lp1/o0;->h:Lz0/E1;

    .line 98
    .line 99
    invoke-virtual {v10, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    check-cast v4, LO1/c;

    .line 104
    .line 105
    sget v7, LSb/t5;->e:F

    .line 106
    .line 107
    invoke-interface {v4, v7}, LO1/c;->A1(F)F

    .line 108
    .line 109
    .line 110
    move-result v14

    .line 111
    new-instance v7, LX0/j;

    .line 112
    .line 113
    const/4 v13, 0x0

    .line 114
    const/16 v16, 0x1e

    .line 115
    .line 116
    const/4 v15, 0x0

    .line 117
    const/4 v12, 0x0

    .line 118
    move-object v11, v7

    .line 119
    invoke-direct/range {v11 .. v16}, LX0/j;-><init>(IIFFI)V

    .line 120
    .line 121
    .line 122
    const/4 v8, 0x0

    .line 123
    const/4 v9, 0x0

    .line 124
    const/16 v11, 0x1000

    .line 125
    .line 126
    move-wide/from16 v17, v1

    .line 127
    .line 128
    move-object v2, v3

    .line 129
    move-wide/from16 v3, v17

    .line 130
    .line 131
    invoke-static/range {v2 .. v11}, LTb/c;->a(LO0/i;JJLX0/j;FILz0/n;I)V

    .line 132
    .line 133
    .line 134
    :goto_1
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    if-eqz v1, :cond_4

    .line 139
    .line 140
    new-instance v2, LS/c;

    .line 141
    .line 142
    const/4 v3, 0x1

    .line 143
    invoke-direct {v2, v0, v3}, LS/c;-><init>(II)V

    .line 144
    .line 145
    .line 146
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 147
    .line 148
    :cond_4
    return-void
.end method
