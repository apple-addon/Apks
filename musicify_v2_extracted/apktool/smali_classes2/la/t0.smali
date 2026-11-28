.class public final Lla/t0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/a;ILjava/lang/String;JJFLO0/i;ZLz0/n;II)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;I",
            "Ljava/lang/String;",
            "JJF",
            "LO0/i;",
            "Z",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v13, p1

    .line 4
    .line 5
    move-object/from16 v14, p2

    .line 6
    .line 7
    move-wide/from16 v3, p3

    .line 8
    .line 9
    move/from16 v15, p7

    .line 10
    .line 11
    move/from16 v11, p11

    .line 12
    .line 13
    const-string v1, "onClick"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v1, "label"

    .line 19
    .line 20
    invoke-static {v14, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const v1, -0x1b9c3d26

    .line 24
    .line 25
    .line 26
    move-object/from16 v2, p10

    .line 27
    .line 28
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 29
    .line 30
    .line 31
    move-result-object v9

    .line 32
    and-int/lit8 v1, v11, 0x6

    .line 33
    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {v9, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    const/4 v1, 0x4

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v1, 0x2

    .line 45
    :goto_0
    or-int/2addr v1, v11

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move v1, v11

    .line 48
    :goto_1
    and-int/lit8 v2, v11, 0x30

    .line 49
    .line 50
    if-nez v2, :cond_3

    .line 51
    .line 52
    invoke-virtual {v9, v13}, Lz0/q;->e(I)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    const/16 v2, 0x20

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    const/16 v2, 0x10

    .line 62
    .line 63
    :goto_2
    or-int/2addr v1, v2

    .line 64
    :cond_3
    and-int/lit16 v2, v11, 0x180

    .line 65
    .line 66
    if-nez v2, :cond_5

    .line 67
    .line 68
    invoke-virtual {v9, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-eqz v2, :cond_4

    .line 73
    .line 74
    const/16 v2, 0x100

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_4
    const/16 v2, 0x80

    .line 78
    .line 79
    :goto_3
    or-int/2addr v1, v2

    .line 80
    :cond_5
    and-int/lit16 v2, v11, 0xc00

    .line 81
    .line 82
    if-nez v2, :cond_7

    .line 83
    .line 84
    invoke-virtual {v9, v3, v4}, Lz0/q;->f(J)Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_6

    .line 89
    .line 90
    const/16 v2, 0x800

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_6
    const/16 v2, 0x400

    .line 94
    .line 95
    :goto_4
    or-int/2addr v1, v2

    .line 96
    :cond_7
    and-int/lit16 v2, v11, 0x6000

    .line 97
    .line 98
    move-wide/from16 v6, p5

    .line 99
    .line 100
    if-nez v2, :cond_9

    .line 101
    .line 102
    invoke-virtual {v9, v6, v7}, Lz0/q;->f(J)Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-eqz v2, :cond_8

    .line 107
    .line 108
    const/16 v2, 0x4000

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_8
    const/16 v2, 0x2000

    .line 112
    .line 113
    :goto_5
    or-int/2addr v1, v2

    .line 114
    :cond_9
    const/high16 v2, 0x30000

    .line 115
    .line 116
    and-int/2addr v2, v11

    .line 117
    if-nez v2, :cond_b

    .line 118
    .line 119
    invoke-virtual {v9, v15}, Lz0/q;->d(F)Z

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    if-eqz v2, :cond_a

    .line 124
    .line 125
    const/high16 v2, 0x20000

    .line 126
    .line 127
    goto :goto_6

    .line 128
    :cond_a
    const/high16 v2, 0x10000

    .line 129
    .line 130
    :goto_6
    or-int/2addr v1, v2

    .line 131
    :cond_b
    const/high16 v2, 0x180000

    .line 132
    .line 133
    or-int/2addr v2, v1

    .line 134
    move/from16 v12, p12

    .line 135
    .line 136
    and-int/lit16 v8, v12, 0x80

    .line 137
    .line 138
    if-eqz v8, :cond_d

    .line 139
    .line 140
    const/high16 v2, 0xd80000

    .line 141
    .line 142
    or-int/2addr v2, v1

    .line 143
    :cond_c
    move/from16 v1, p9

    .line 144
    .line 145
    goto :goto_8

    .line 146
    :cond_d
    const/high16 v1, 0xc00000

    .line 147
    .line 148
    and-int/2addr v1, v11

    .line 149
    if-nez v1, :cond_c

    .line 150
    .line 151
    move/from16 v1, p9

    .line 152
    .line 153
    invoke-virtual {v9, v1}, Lz0/q;->c(Z)Z

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    if-eqz v10, :cond_e

    .line 158
    .line 159
    const/high16 v10, 0x800000

    .line 160
    .line 161
    goto :goto_7

    .line 162
    :cond_e
    const/high16 v10, 0x400000

    .line 163
    .line 164
    :goto_7
    or-int/2addr v2, v10

    .line 165
    :goto_8
    const v10, 0x492493

    .line 166
    .line 167
    .line 168
    and-int/2addr v10, v2

    .line 169
    const v5, 0x492492

    .line 170
    .line 171
    .line 172
    if-ne v10, v5, :cond_10

    .line 173
    .line 174
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    if-nez v5, :cond_f

    .line 179
    .line 180
    goto :goto_9

    .line 181
    :cond_f
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 182
    .line 183
    .line 184
    move-object/from16 v20, p8

    .line 185
    .line 186
    move v10, v1

    .line 187
    goto/16 :goto_d

    .line 188
    .line 189
    :cond_10
    :goto_9
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 190
    .line 191
    if-eqz v8, :cond_11

    .line 192
    .line 193
    const/16 v16, 0x1

    .line 194
    .line 195
    goto :goto_a

    .line 196
    :cond_11
    move/from16 v16, v1

    .line 197
    .line 198
    :goto_a
    invoke-static {v5, v15}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    if-eqz v16, :cond_12

    .line 203
    .line 204
    const/high16 v8, 0x3f800000    # 1.0f

    .line 205
    .line 206
    goto :goto_b

    .line 207
    :cond_12
    const v8, 0x3eb33333    # 0.35f

    .line 208
    .line 209
    .line 210
    :goto_b
    invoke-static {v1, v8}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    const v8, 0x556f993

    .line 215
    .line 216
    .line 217
    invoke-virtual {v9, v8}, Lz0/q;->P(I)V

    .line 218
    .line 219
    .line 220
    and-int/lit16 v8, v2, 0x380

    .line 221
    .line 222
    const/16 v10, 0x100

    .line 223
    .line 224
    if-ne v8, v10, :cond_13

    .line 225
    .line 226
    const/4 v8, 0x1

    .line 227
    goto :goto_c

    .line 228
    :cond_13
    const/4 v8, 0x0

    .line 229
    :goto_c
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v10

    .line 233
    if-nez v8, :cond_14

    .line 234
    .line 235
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 236
    .line 237
    if-ne v10, v8, :cond_15

    .line 238
    .line 239
    :cond_14
    new-instance v10, LU5/B;

    .line 240
    .line 241
    const/4 v8, 0x2

    .line 242
    invoke-direct {v10, v14, v8}, LU5/B;-><init>(Ljava/lang/String;I)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v9, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    :cond_15
    check-cast v10, Loi/l;

    .line 249
    .line 250
    const/4 v8, 0x0

    .line 251
    invoke-virtual {v9, v8}, Lz0/q;->Y(Z)V

    .line 252
    .line 253
    .line 254
    invoke-static {v1, v8, v10}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 255
    .line 256
    .line 257
    move-result-object v17

    .line 258
    sget-object v18, La0/h;->a:La0/g;

    .line 259
    .line 260
    const/4 v10, 0x0

    .line 261
    move-object v1, v5

    .line 262
    move-wide/from16 v5, p5

    .line 263
    .line 264
    move/from16 v19, v8

    .line 265
    .line 266
    move-wide/from16 v7, p3

    .line 267
    .line 268
    move-object/from16 v20, v1

    .line 269
    .line 270
    move/from16 v0, v19

    .line 271
    .line 272
    move/from16 v19, v2

    .line 273
    .line 274
    move-wide/from16 v1, p5

    .line 275
    .line 276
    invoke-static/range {v1 .. v10}, Lw0/C;->a(JJJJLz0/n;I)Lw0/B;

    .line 277
    .line 278
    .line 279
    move-result-object v5

    .line 280
    move-wide v1, v3

    .line 281
    int-to-float v0, v0

    .line 282
    const/16 v3, 0x1e

    .line 283
    .line 284
    invoke-static {v0, v3}, Lw0/C;->b(FI)Lw0/F;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    new-instance v7, LS/T0;

    .line 289
    .line 290
    invoke-direct {v7, v0, v0, v0, v0}, LS/T0;-><init>(FFFF)V

    .line 291
    .line 292
    .line 293
    new-instance v0, Lla/t0$a;

    .line 294
    .line 295
    invoke-direct {v0, v13, v1, v2}, Lla/t0$a;-><init>(IJ)V

    .line 296
    .line 297
    .line 298
    const v4, -0xe65bd36

    .line 299
    .line 300
    .line 301
    const/4 v6, 0x1

    .line 302
    invoke-static {v4, v6, v0, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    and-int/lit8 v4, v19, 0xe

    .line 307
    .line 308
    const/high16 v6, 0x30c00000

    .line 309
    .line 310
    or-int/2addr v4, v6

    .line 311
    shr-int/lit8 v6, v19, 0xf

    .line 312
    .line 313
    and-int/lit16 v6, v6, 0x380

    .line 314
    .line 315
    or-int/2addr v4, v6

    .line 316
    const/4 v6, 0x0

    .line 317
    const/4 v8, 0x0

    .line 318
    const/16 v12, 0x140

    .line 319
    .line 320
    move v11, v4

    .line 321
    move-object v4, v5

    .line 322
    move-object v10, v9

    .line 323
    move/from16 v2, v16

    .line 324
    .line 325
    move-object/from16 v1, v17

    .line 326
    .line 327
    move-object v9, v0

    .line 328
    move-object v5, v3

    .line 329
    move-object/from16 v3, v18

    .line 330
    .line 331
    move-object/from16 v0, p0

    .line 332
    .line 333
    invoke-static/range {v0 .. v12}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 334
    .line 335
    .line 336
    move-object v9, v10

    .line 337
    move v10, v2

    .line 338
    :goto_d
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    if-eqz v0, :cond_16

    .line 343
    .line 344
    move-object v1, v0

    .line 345
    new-instance v0, Lla/s0;

    .line 346
    .line 347
    move-wide/from16 v4, p3

    .line 348
    .line 349
    move-wide/from16 v6, p5

    .line 350
    .line 351
    move/from16 v11, p11

    .line 352
    .line 353
    move/from16 v12, p12

    .line 354
    .line 355
    move v2, v13

    .line 356
    move-object v3, v14

    .line 357
    move v8, v15

    .line 358
    move-object/from16 v9, v20

    .line 359
    .line 360
    move-object v13, v1

    .line 361
    move-object/from16 v1, p0

    .line 362
    .line 363
    invoke-direct/range {v0 .. v12}, Lla/s0;-><init>(Loi/a;ILjava/lang/String;JJFLO0/i;ZII)V

    .line 364
    .line 365
    .line 366
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 367
    .line 368
    :cond_16
    return-void
.end method

.method public static final b(ILO0/i$a;Ljava/lang/String;Lz0/n;)V
    .locals 26

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "title"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v2, 0x430ac009

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p3

    .line 14
    .line 15
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    const/4 v3, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v3, 0x2

    .line 28
    :goto_0
    or-int/2addr v3, v0

    .line 29
    or-int/lit8 v3, v3, 0x30

    .line 30
    .line 31
    and-int/lit8 v4, v3, 0x13

    .line 32
    .line 33
    const/16 v5, 0x12

    .line 34
    .line 35
    if-ne v4, v5, :cond_2

    .line 36
    .line 37
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-nez v4, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 45
    .line 46
    .line 47
    move-object/from16 v22, v2

    .line 48
    .line 49
    move-object/from16 v2, p1

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    :goto_1
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 53
    .line 54
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 55
    .line 56
    invoke-virtual {v2, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    check-cast v5, Lbc/g;

    .line 61
    .line 62
    iget-object v5, v5, Lbc/g;->b:Lg8/a;

    .line 63
    .line 64
    invoke-virtual {v5, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 65
    .line 66
    .line 67
    move-result-object v21

    .line 68
    move-object/from16 v22, v2

    .line 69
    .line 70
    move v5, v3

    .line 71
    move-object v2, v4

    .line 72
    invoke-static/range {v22 .. v22}, LRb/a;->f(Lz0/n;)J

    .line 73
    .line 74
    .line 75
    move-result-wide v3

    .line 76
    new-instance v13, LK1/h;

    .line 77
    .line 78
    const/4 v6, 0x3

    .line 79
    invoke-direct {v13, v6}, LK1/h;-><init>(I)V

    .line 80
    .line 81
    .line 82
    and-int/lit8 v23, v5, 0x7e

    .line 83
    .line 84
    const/16 v19, 0x1

    .line 85
    .line 86
    const/16 v20, 0x0

    .line 87
    .line 88
    const-wide/16 v5, 0x0

    .line 89
    .line 90
    const/4 v7, 0x0

    .line 91
    const/4 v8, 0x0

    .line 92
    const/4 v9, 0x0

    .line 93
    const-wide/16 v10, 0x0

    .line 94
    .line 95
    const/4 v12, 0x0

    .line 96
    const-wide/16 v14, 0x0

    .line 97
    .line 98
    const/16 v16, 0x2

    .line 99
    .line 100
    const/16 v17, 0x0

    .line 101
    .line 102
    const/16 v18, 0x2

    .line 103
    .line 104
    const v24, 0x36180

    .line 105
    .line 106
    .line 107
    const v25, 0x12bf8

    .line 108
    .line 109
    .line 110
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 111
    .line 112
    .line 113
    :goto_2
    invoke-virtual/range {v22 .. v22}, Lz0/q;->a0()Lz0/S0;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    if-eqz v3, :cond_3

    .line 118
    .line 119
    new-instance v4, Lcom/apple/android/music/commerce/activities/h;

    .line 120
    .line 121
    invoke-direct {v4, v1, v2, v0}, Lcom/apple/android/music/commerce/activities/h;-><init>(Ljava/lang/String;LO0/i$a;I)V

    .line 122
    .line 123
    .line 124
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 125
    .line 126
    :cond_3
    return-void
.end method

.method public static final c(LO0/i$a;Ljava/lang/String;Lmh/w;Loi/a;Lz0/n;I)V
    .locals 23

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move/from16 v0, p5

    .line 8
    .line 9
    const-string v1, "text"

    .line 10
    .line 11
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v1, 0x6ec85686    # 3.1000801E28f

    .line 15
    .line 16
    .line 17
    move-object/from16 v5, p4

    .line 18
    .line 19
    invoke-interface {v5, v1}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    or-int/lit8 v5, v0, 0x6

    .line 24
    .line 25
    and-int/lit8 v6, v0, 0x30

    .line 26
    .line 27
    const/16 v7, 0x20

    .line 28
    .line 29
    if-nez v6, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-eqz v6, :cond_0

    .line 36
    .line 37
    move v6, v7

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/16 v6, 0x10

    .line 40
    .line 41
    :goto_0
    or-int/2addr v5, v6

    .line 42
    :cond_1
    and-int/lit16 v6, v0, 0x180

    .line 43
    .line 44
    if-nez v6, :cond_3

    .line 45
    .line 46
    invoke-virtual {v1, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_2

    .line 51
    .line 52
    const/16 v6, 0x100

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    const/16 v6, 0x80

    .line 56
    .line 57
    :goto_1
    or-int/2addr v5, v6

    .line 58
    :cond_3
    and-int/lit16 v6, v0, 0xc00

    .line 59
    .line 60
    if-nez v6, :cond_5

    .line 61
    .line 62
    invoke-virtual {v1, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-eqz v6, :cond_4

    .line 67
    .line 68
    const/16 v6, 0x800

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    const/16 v6, 0x400

    .line 72
    .line 73
    :goto_2
    or-int/2addr v5, v6

    .line 74
    :cond_5
    and-int/lit16 v6, v5, 0x493

    .line 75
    .line 76
    const/16 v8, 0x492

    .line 77
    .line 78
    if-ne v6, v8, :cond_7

    .line 79
    .line 80
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-nez v6, :cond_6

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_6
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 88
    .line 89
    .line 90
    move-object v8, v1

    .line 91
    move-object/from16 v1, p0

    .line 92
    .line 93
    goto/16 :goto_7

    .line 94
    .line 95
    :cond_7
    :goto_3
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 96
    .line 97
    invoke-static {v1}, LRb/a;->f(Lz0/n;)J

    .line 98
    .line 99
    .line 100
    move-result-wide v10

    .line 101
    new-instance v12, Lla/r0;

    .line 102
    .line 103
    sget-wide v8, LV0/y;->e:J

    .line 104
    .line 105
    invoke-direct {v12, v8, v9}, Lla/r0;-><init>(J)V

    .line 106
    .line 107
    .line 108
    sget v6, Lla/F1;->c:F

    .line 109
    .line 110
    invoke-static {v6}, La0/h;->a(F)La0/g;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    const v8, 0x7f1409e3

    .line 115
    .line 116
    .line 117
    invoke-static {v1, v8}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    invoke-static {v4, v6}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    const v9, 0x7fdc8fc8

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1, v9}, Lz0/q;->P(I)V

    .line 129
    .line 130
    .line 131
    and-int/lit8 v5, v5, 0x70

    .line 132
    .line 133
    const/4 v13, 0x1

    .line 134
    const/4 v14, 0x0

    .line 135
    if-ne v5, v7, :cond_8

    .line 136
    .line 137
    move v5, v13

    .line 138
    goto :goto_4

    .line 139
    :cond_8
    move v5, v14

    .line 140
    :goto_4
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    if-nez v5, :cond_9

    .line 145
    .line 146
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 147
    .line 148
    if-ne v7, v5, :cond_a

    .line 149
    .line 150
    :cond_9
    new-instance v7, LF7/e;

    .line 151
    .line 152
    const/4 v5, 0x6

    .line 153
    invoke-direct {v7, v2, v5}, LF7/e;-><init>(Ljava/lang/Object;I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    :cond_a
    check-cast v7, Loi/l;

    .line 160
    .line 161
    invoke-virtual {v1, v14}, Lz0/q;->Y(Z)V

    .line 162
    .line 163
    .line 164
    invoke-static {v6, v13, v7}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 165
    .line 166
    .line 167
    move-result-object v15

    .line 168
    if-eqz p3, :cond_b

    .line 169
    .line 170
    new-instance v7, Lw1/l;

    .line 171
    .line 172
    invoke-direct {v7, v14}, Lw1/l;-><init>(I)V

    .line 173
    .line 174
    .line 175
    const/16 v9, 0x9

    .line 176
    .line 177
    const/4 v5, 0x0

    .line 178
    move-object v6, v8

    .line 179
    move-object/from16 v8, p3

    .line 180
    .line 181
    invoke-static/range {v4 .. v9}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    move-object/from16 v16, v4

    .line 186
    .line 187
    move-object v4, v5

    .line 188
    goto :goto_5

    .line 189
    :cond_b
    move-object/from16 v16, v4

    .line 190
    .line 191
    :goto_5
    invoke-interface {v15, v4}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 196
    .line 197
    invoke-static {v5, v14}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    iget-wide v6, v1, Lz0/q;->T:J

    .line 202
    .line 203
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 204
    .line 205
    .line 206
    move-result v6

    .line 207
    invoke-virtual {v1}, Lz0/q;->T()Lz0/J0;

    .line 208
    .line 209
    .line 210
    move-result-object v7

    .line 211
    invoke-static {v4, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 216
    .line 217
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 218
    .line 219
    .line 220
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 221
    .line 222
    invoke-virtual {v1}, Lz0/q;->G()V

    .line 223
    .line 224
    .line 225
    iget-boolean v9, v1, Lz0/q;->S:Z

    .line 226
    .line 227
    if-eqz v9, :cond_c

    .line 228
    .line 229
    invoke-virtual {v1, v8}, Lz0/q;->H(Loi/a;)V

    .line 230
    .line 231
    .line 232
    goto :goto_6

    .line 233
    :cond_c
    invoke-virtual {v1}, Lz0/q;->r()V

    .line 234
    .line 235
    .line 236
    :goto_6
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 237
    .line 238
    invoke-static {v5, v8, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 239
    .line 240
    .line 241
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 242
    .line 243
    invoke-static {v7, v5, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 244
    .line 245
    .line 246
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 251
    .line 252
    invoke-static {v1, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 253
    .line 254
    .line 255
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 256
    .line 257
    invoke-static {v1, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 258
    .line 259
    .line 260
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 261
    .line 262
    invoke-static {v4, v5, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 263
    .line 264
    .line 265
    sget-object v4, LS/q;->a:LS/q;

    .line 266
    .line 267
    const v5, -0x163f1b8d

    .line 268
    .line 269
    .line 270
    invoke-virtual {v1, v5}, Lz0/q;->P(I)V

    .line 271
    .line 272
    .line 273
    invoke-static {v1}, LRb/I;->e(Lz0/n;)Z

    .line 274
    .line 275
    .line 276
    move-result v5

    .line 277
    if-eqz v5, :cond_d

    .line 278
    .line 279
    invoke-virtual {v4}, LS/q;->b()LO0/i;

    .line 280
    .line 281
    .line 282
    move-result-object v4

    .line 283
    new-instance v17, Lmh/x;

    .line 284
    .line 285
    sget-wide v20, LV0/y;->h:J

    .line 286
    .line 287
    sget-object v22, Lbi/x;->a:Lbi/x;

    .line 288
    .line 289
    const/16 v5, 0x14

    .line 290
    .line 291
    int-to-float v5, v5

    .line 292
    const/16 v19, 0x18

    .line 293
    .line 294
    move/from16 v18, v5

    .line 295
    .line 296
    invoke-direct/range {v17 .. v22}, Lmh/x;-><init>(FIJLjava/util/List;)V

    .line 297
    .line 298
    .line 299
    move-object/from16 v5, v17

    .line 300
    .line 301
    const/4 v6, 0x4

    .line 302
    const/4 v7, 0x0

    .line 303
    invoke-static {v4, v3, v5, v7, v6}, Lmh/h;->b(LO0/i;Lmh/w;Lmh/x;Loi/l;I)LO0/i;

    .line 304
    .line 305
    .line 306
    move-result-object v4

    .line 307
    invoke-static {v4, v1}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 308
    .line 309
    .line 310
    :cond_d
    invoke-virtual {v1, v14}, Lz0/q;->Y(Z)V

    .line 311
    .line 312
    .line 313
    new-instance v4, Lla/u0;

    .line 314
    .line 315
    invoke-direct {v4, v10, v11, v2}, Lla/u0;-><init>(JLjava/lang/String;)V

    .line 316
    .line 317
    .line 318
    const v5, -0x278b225

    .line 319
    .line 320
    .line 321
    invoke-static {v5, v13, v4, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 322
    .line 323
    .line 324
    move-result-object v7

    .line 325
    const/4 v4, 0x0

    .line 326
    const/4 v6, 0x0

    .line 327
    const v9, 0x186d80

    .line 328
    .line 329
    .line 330
    const/16 v10, 0x21

    .line 331
    .line 332
    move-object v8, v1

    .line 333
    move-object v5, v12

    .line 334
    invoke-static/range {v4 .. v10}, LUb/r;->a(LO0/i;Lla/r0;LO0/e;LH0/h;Lz0/n;II)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v8, v13}, Lz0/q;->Y(Z)V

    .line 338
    .line 339
    .line 340
    move-object/from16 v1, v16

    .line 341
    .line 342
    :goto_7
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 343
    .line 344
    .line 345
    move-result-object v7

    .line 346
    if-eqz v7, :cond_e

    .line 347
    .line 348
    new-instance v0, LBa/c;

    .line 349
    .line 350
    const/4 v6, 0x1

    .line 351
    move-object/from16 v4, p3

    .line 352
    .line 353
    move/from16 v5, p5

    .line 354
    .line 355
    invoke-direct/range {v0 .. v6}, LBa/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/a;II)V

    .line 356
    .line 357
    .line 358
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 359
    .line 360
    :cond_e
    return-void
.end method
