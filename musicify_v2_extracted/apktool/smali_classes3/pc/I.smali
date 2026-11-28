.class public final Lpc/I;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(FLmc/a;Lz0/n;I)V
    .locals 10

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x40e8e241

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v7

    .line 13
    invoke-virtual {v7, p0}, Lz0/q;->d(F)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/4 v0, 0x2

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    const/4 p2, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move p2, v0

    .line 23
    :goto_0
    or-int/2addr p2, p3

    .line 24
    invoke-virtual {v7, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    const/16 v1, 0x20

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/16 v1, 0x10

    .line 34
    .line 35
    :goto_1
    or-int/2addr p2, v1

    .line 36
    and-int/lit8 v1, p2, 0x13

    .line 37
    .line 38
    const/16 v2, 0x12

    .line 39
    .line 40
    if-ne v1, v2, :cond_3

    .line 41
    .line 42
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_2

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 50
    .line 51
    .line 52
    move v2, p0

    .line 53
    goto :goto_7

    .line 54
    :cond_3
    :goto_2
    instance-of v1, p1, Lmc/F;

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    if-eqz v1, :cond_4

    .line 58
    .line 59
    move-object v1, p1

    .line 60
    check-cast v1, Lmc/F;

    .line 61
    .line 62
    iget-object v1, v1, Lmc/F;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 63
    .line 64
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    const/4 v3, 0x6

    .line 69
    if-ne v1, v3, :cond_4

    .line 70
    .line 71
    const/4 v1, 0x1

    .line 72
    goto :goto_3

    .line 73
    :cond_4
    move v1, v2

    .line 74
    :goto_3
    if-eqz v1, :cond_6

    .line 75
    .line 76
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 77
    .line 78
    const/16 v3, 0x1e

    .line 79
    .line 80
    if-le v1, v3, :cond_5

    .line 81
    .line 82
    sget v1, Loc/b;->B:F

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_5
    int-to-float v1, v2

    .line 86
    :goto_4
    int-to-float v0, v0

    .line 87
    mul-float/2addr v1, v0

    .line 88
    sub-float v1, p0, v1

    .line 89
    .line 90
    div-float/2addr v1, v0

    .line 91
    new-instance v0, LO1/f;

    .line 92
    .line 93
    invoke-direct {v0, v1}, LO1/f;-><init>(F)V

    .line 94
    .line 95
    .line 96
    :goto_5
    move-object v5, v0

    .line 97
    goto :goto_6

    .line 98
    :cond_6
    const/4 v0, 0x0

    .line 99
    goto :goto_5

    .line 100
    :goto_6
    invoke-interface {p1}, Lmc/a;->getArtworkUrl()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-static {p1}, Lpc/I;->d(Lmc/a;)I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    shl-int/lit8 p2, p2, 0x3

    .line 109
    .line 110
    and-int/lit8 v8, p2, 0x70

    .line 111
    .line 112
    const/4 v1, 0x0

    .line 113
    const/4 v6, 0x0

    .line 114
    const/16 v9, 0x21

    .line 115
    .line 116
    move v2, p0

    .line 117
    invoke-static/range {v1 .. v9}, Lpc/I;->b(LX2/s;FLjava/lang/String;ILO1/f;Ljava/lang/String;Lz0/n;II)V

    .line 118
    .line 119
    .line 120
    :goto_7
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    if-eqz p0, :cond_7

    .line 125
    .line 126
    new-instance p2, Lpc/H;

    .line 127
    .line 128
    invoke-direct {p2, v2, p1, p3}, Lpc/H;-><init>(FLmc/a;I)V

    .line 129
    .line 130
    .line 131
    iput-object p2, p0, Lz0/S0;->d:Loi/p;

    .line 132
    .line 133
    :cond_7
    return-void
.end method

.method public static final b(LX2/s;FLjava/lang/String;ILO1/f;Ljava/lang/String;Lz0/n;II)V
    .locals 16

    .line 1
    move/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move/from16 v8, p3

    .line 6
    .line 7
    move-object/from16 v0, p4

    .line 8
    .line 9
    move/from16 v1, p7

    .line 10
    .line 11
    const v4, 0x137a9e4f

    .line 12
    .line 13
    .line 14
    move-object/from16 v5, p6

    .line 15
    .line 16
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v11

    .line 20
    and-int/lit8 v4, p8, 0x1

    .line 21
    .line 22
    const/4 v5, 0x2

    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    or-int/lit8 v6, v1, 0x6

    .line 26
    .line 27
    move v7, v6

    .line 28
    move-object/from16 v6, p0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    and-int/lit8 v6, v1, 0x6

    .line 32
    .line 33
    if-nez v6, :cond_2

    .line 34
    .line 35
    move-object/from16 v6, p0

    .line 36
    .line 37
    invoke-virtual {v11, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-eqz v7, :cond_1

    .line 42
    .line 43
    const/4 v7, 0x4

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move v7, v5

    .line 46
    :goto_0
    or-int/2addr v7, v1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move-object/from16 v6, p0

    .line 49
    .line 50
    move v7, v1

    .line 51
    :goto_1
    and-int/lit8 v9, v1, 0x30

    .line 52
    .line 53
    if-nez v9, :cond_4

    .line 54
    .line 55
    invoke-virtual {v11, v2}, Lz0/q;->d(F)Z

    .line 56
    .line 57
    .line 58
    move-result v9

    .line 59
    if-eqz v9, :cond_3

    .line 60
    .line 61
    const/16 v9, 0x20

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    const/16 v9, 0x10

    .line 65
    .line 66
    :goto_2
    or-int/2addr v7, v9

    .line 67
    :cond_4
    and-int/lit16 v9, v1, 0x180

    .line 68
    .line 69
    if-nez v9, :cond_6

    .line 70
    .line 71
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v9

    .line 75
    if-eqz v9, :cond_5

    .line 76
    .line 77
    const/16 v9, 0x100

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_5
    const/16 v9, 0x80

    .line 81
    .line 82
    :goto_3
    or-int/2addr v7, v9

    .line 83
    :cond_6
    and-int/lit16 v9, v1, 0xc00

    .line 84
    .line 85
    if-nez v9, :cond_8

    .line 86
    .line 87
    invoke-virtual {v11, v8}, Lz0/q;->e(I)Z

    .line 88
    .line 89
    .line 90
    move-result v9

    .line 91
    if-eqz v9, :cond_7

    .line 92
    .line 93
    const/16 v9, 0x800

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_7
    const/16 v9, 0x400

    .line 97
    .line 98
    :goto_4
    or-int/2addr v7, v9

    .line 99
    :cond_8
    and-int/lit16 v9, v1, 0x6000

    .line 100
    .line 101
    if-nez v9, :cond_a

    .line 102
    .line 103
    invoke-virtual {v11, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v9

    .line 107
    if-eqz v9, :cond_9

    .line 108
    .line 109
    const/16 v9, 0x4000

    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_9
    const/16 v9, 0x2000

    .line 113
    .line 114
    :goto_5
    or-int/2addr v7, v9

    .line 115
    :cond_a
    and-int/lit8 v9, p8, 0x20

    .line 116
    .line 117
    const/high16 v13, 0x30000

    .line 118
    .line 119
    if-eqz v9, :cond_c

    .line 120
    .line 121
    or-int/2addr v7, v13

    .line 122
    :cond_b
    move-object/from16 v13, p5

    .line 123
    .line 124
    goto :goto_7

    .line 125
    :cond_c
    and-int/2addr v13, v1

    .line 126
    if-nez v13, :cond_b

    .line 127
    .line 128
    move-object/from16 v13, p5

    .line 129
    .line 130
    invoke-virtual {v11, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v14

    .line 134
    if-eqz v14, :cond_d

    .line 135
    .line 136
    const/high16 v14, 0x20000

    .line 137
    .line 138
    goto :goto_6

    .line 139
    :cond_d
    const/high16 v14, 0x10000

    .line 140
    .line 141
    :goto_6
    or-int/2addr v7, v14

    .line 142
    :goto_7
    const v14, 0x12493

    .line 143
    .line 144
    .line 145
    and-int/2addr v14, v7

    .line 146
    const v15, 0x12492

    .line 147
    .line 148
    .line 149
    if-ne v14, v15, :cond_f

    .line 150
    .line 151
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 152
    .line 153
    .line 154
    move-result v14

    .line 155
    if-nez v14, :cond_e

    .line 156
    .line 157
    goto :goto_9

    .line 158
    :cond_e
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 159
    .line 160
    .line 161
    move-object v1, v6

    .line 162
    move v4, v8

    .line 163
    move-object v8, v11

    .line 164
    :goto_8
    move-object v6, v13

    .line 165
    goto/16 :goto_14

    .line 166
    .line 167
    :cond_f
    :goto_9
    if-eqz v4, :cond_10

    .line 168
    .line 169
    sget-object v4, LX2/s$a;->a:LX2/s$a;

    .line 170
    .line 171
    move-object v14, v4

    .line 172
    goto :goto_a

    .line 173
    :cond_10
    move-object v14, v6

    .line 174
    :goto_a
    if-eqz v9, :cond_11

    .line 175
    .line 176
    const/4 v13, 0x0

    .line 177
    :cond_11
    sget-object v6, LX2/j;->b:Lz0/E1;

    .line 178
    .line 179
    invoke-virtual {v11, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    check-cast v6, Landroid/content/Context;

    .line 184
    .line 185
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 186
    .line 187
    const/16 v15, 0x1e

    .line 188
    .line 189
    const/4 v12, 0x0

    .line 190
    if-le v9, v15, :cond_12

    .line 191
    .line 192
    const/4 v15, 0x1

    .line 193
    goto :goto_b

    .line 194
    :cond_12
    move v15, v12

    .line 195
    :goto_b
    if-eqz v15, :cond_13

    .line 196
    .line 197
    sget v9, Loc/b;->B:F

    .line 198
    .line 199
    goto :goto_c

    .line 200
    :cond_13
    int-to-float v9, v12

    .line 201
    :goto_c
    int-to-float v5, v5

    .line 202
    mul-float/2addr v5, v9

    .line 203
    sub-float v5, v2, v5

    .line 204
    .line 205
    const/16 p0, 0x0

    .line 206
    .line 207
    if-eqz v0, :cond_14

    .line 208
    .line 209
    iget v4, v0, LO1/f;->a:F

    .line 210
    .line 211
    goto :goto_d

    .line 212
    :cond_14
    invoke-static {v2}, Loc/b;->a(F)F

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    :goto_d
    add-float v10, v4, v9

    .line 217
    .line 218
    const v12, -0x550e7b5f

    .line 219
    .line 220
    .line 221
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v12

    .line 228
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 229
    .line 230
    if-ne v12, v0, :cond_15

    .line 231
    .line 232
    invoke-static/range {p0 .. p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 233
    .line 234
    .line 235
    move-result-object v12

    .line 236
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    :cond_15
    check-cast v12, Lz0/t0;

    .line 240
    .line 241
    const/4 v1, 0x0

    .line 242
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 243
    .line 244
    .line 245
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    new-instance v8, LO1/f;

    .line 250
    .line 251
    invoke-direct {v8, v5}, LO1/f;-><init>(F)V

    .line 252
    .line 253
    .line 254
    move/from16 p0, v9

    .line 255
    .line 256
    new-instance v9, LO1/f;

    .line 257
    .line 258
    invoke-direct {v9, v4}, LO1/f;-><init>(F)V

    .line 259
    .line 260
    .line 261
    filled-new-array {v3, v1, v8, v9}, [Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    const v8, -0x550e6acb

    .line 266
    .line 267
    .line 268
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 269
    .line 270
    .line 271
    and-int/lit16 v8, v7, 0x380

    .line 272
    .line 273
    const/16 v9, 0x100

    .line 274
    .line 275
    if-ne v8, v9, :cond_16

    .line 276
    .line 277
    const/4 v8, 0x1

    .line 278
    goto :goto_e

    .line 279
    :cond_16
    const/4 v8, 0x0

    .line 280
    :goto_e
    invoke-virtual {v11, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v9

    .line 284
    or-int/2addr v8, v9

    .line 285
    invoke-virtual {v11, v5}, Lz0/q;->d(F)Z

    .line 286
    .line 287
    .line 288
    move-result v9

    .line 289
    or-int/2addr v8, v9

    .line 290
    invoke-virtual {v11, v4}, Lz0/q;->d(F)Z

    .line 291
    .line 292
    .line 293
    move-result v9

    .line 294
    or-int/2addr v8, v9

    .line 295
    and-int/lit16 v7, v7, 0x1c00

    .line 296
    .line 297
    const/16 v9, 0x800

    .line 298
    .line 299
    if-ne v7, v9, :cond_17

    .line 300
    .line 301
    const/4 v7, 0x1

    .line 302
    goto :goto_f

    .line 303
    :cond_17
    const/4 v7, 0x0

    .line 304
    :goto_f
    or-int/2addr v7, v8

    .line 305
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v8

    .line 309
    if-nez v7, :cond_19

    .line 310
    .line 311
    if-ne v8, v0, :cond_18

    .line 312
    .line 313
    goto :goto_10

    .line 314
    :cond_18
    move v7, v4

    .line 315
    move v0, v10

    .line 316
    move-object v9, v12

    .line 317
    move/from16 v12, p0

    .line 318
    .line 319
    move/from16 v4, p3

    .line 320
    .line 321
    goto :goto_11

    .line 322
    :cond_19
    :goto_10
    new-instance v3, Lpc/I$a;

    .line 323
    .line 324
    move v9, v10

    .line 325
    const/4 v10, 0x0

    .line 326
    move-object v0, v6

    .line 327
    move v6, v5

    .line 328
    move-object v5, v0

    .line 329
    move/from16 v8, p3

    .line 330
    .line 331
    move v7, v4

    .line 332
    move v0, v9

    .line 333
    move-object v9, v12

    .line 334
    move/from16 v12, p0

    .line 335
    .line 336
    move-object/from16 v4, p2

    .line 337
    .line 338
    invoke-direct/range {v3 .. v10}, Lpc/I$a;-><init>(Ljava/lang/String;Landroid/content/Context;FFILz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 339
    .line 340
    .line 341
    move v4, v8

    .line 342
    invoke-virtual {v11, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 343
    .line 344
    .line 345
    move-object v8, v3

    .line 346
    :goto_11
    check-cast v8, Loi/p;

    .line 347
    .line 348
    const/4 v3, 0x0

    .line 349
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 350
    .line 351
    .line 352
    invoke-static {v1, v8, v11}, Lz0/V;->h([Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 353
    .line 354
    .line 355
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    check-cast v1, Landroid/graphics/Bitmap;

    .line 360
    .line 361
    if-eqz v1, :cond_1a

    .line 362
    .line 363
    new-instance v3, LX2/e;

    .line 364
    .line 365
    invoke-direct {v3, v1}, LX2/e;-><init>(Landroid/graphics/Bitmap;)V

    .line 366
    .line 367
    .line 368
    goto :goto_12

    .line 369
    :cond_1a
    new-instance v3, LX2/a;

    .line 370
    .line 371
    invoke-direct {v3, v4}, LX2/a;-><init>(I)V

    .line 372
    .line 373
    .line 374
    :goto_12
    if-eqz v15, :cond_1b

    .line 375
    .line 376
    const v1, -0x4cb5ccdc

    .line 377
    .line 378
    .line 379
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    .line 380
    .line 381
    .line 382
    invoke-static {v14, v2}, Lg3/B;->e(LX2/s;F)LX2/s;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    invoke-static {v1, v0}, LZ2/H;->a(LX2/s;F)LX2/s;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    new-instance v1, Lm3/d;

    .line 391
    .line 392
    const v5, 0x7f06002b

    .line 393
    .line 394
    .line 395
    invoke-direct {v1, v5}, Lm3/d;-><init>(I)V

    .line 396
    .line 397
    .line 398
    new-instance v5, LX2/d$a;

    .line 399
    .line 400
    invoke-direct {v5, v1}, LX2/d$a;-><init>(Lm3/d;)V

    .line 401
    .line 402
    .line 403
    invoke-interface {v0, v5}, LX2/s;->d(LX2/s;)LX2/s;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    invoke-static {v0, v12}, Lg3/t;->b(LX2/s;F)LX2/s;

    .line 408
    .line 409
    .line 410
    move-result-object v5

    .line 411
    new-instance v0, Lpc/I$b;

    .line 412
    .line 413
    invoke-direct {v0, v7, v3, v13}, Lpc/I$b;-><init>(FLX2/E;Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    const v1, 0x15eeaab6

    .line 417
    .line 418
    .line 419
    const/4 v3, 0x1

    .line 420
    invoke-static {v1, v3, v0, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 421
    .line 422
    .line 423
    move-result-object v7

    .line 424
    const/4 v10, 0x2

    .line 425
    const/4 v6, 0x0

    .line 426
    const/16 v9, 0x180

    .line 427
    .line 428
    move-object v8, v11

    .line 429
    invoke-static/range {v5 .. v10}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 430
    .line 431
    .line 432
    const/4 v1, 0x0

    .line 433
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 434
    .line 435
    .line 436
    goto :goto_13

    .line 437
    :cond_1b
    move-object v8, v11

    .line 438
    const v0, -0x4cad091d

    .line 439
    .line 440
    .line 441
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 442
    .line 443
    .line 444
    invoke-static {v14}, Lg3/B;->h(LX2/s;)LX2/s;

    .line 445
    .line 446
    .line 447
    move-result-object v5

    .line 448
    new-instance v0, Lpc/I$c;

    .line 449
    .line 450
    invoke-direct {v0, v2, v3, v13}, Lpc/I$c;-><init>(FLX2/E;Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    const v1, -0x3e0cd373

    .line 454
    .line 455
    .line 456
    const/4 v3, 0x1

    .line 457
    invoke-static {v1, v3, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 458
    .line 459
    .line 460
    move-result-object v7

    .line 461
    const/4 v10, 0x2

    .line 462
    const/4 v6, 0x0

    .line 463
    const/16 v9, 0x180

    .line 464
    .line 465
    invoke-static/range {v5 .. v10}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 466
    .line 467
    .line 468
    const/4 v1, 0x0

    .line 469
    invoke-virtual {v8, v1}, Lz0/q;->Y(Z)V

    .line 470
    .line 471
    .line 472
    :goto_13
    move-object v1, v14

    .line 473
    goto/16 :goto_8

    .line 474
    .line 475
    :goto_14
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 476
    .line 477
    .line 478
    move-result-object v9

    .line 479
    if-eqz v9, :cond_1c

    .line 480
    .line 481
    new-instance v0, Lpc/G;

    .line 482
    .line 483
    move-object/from16 v3, p2

    .line 484
    .line 485
    move-object/from16 v5, p4

    .line 486
    .line 487
    move/from16 v7, p7

    .line 488
    .line 489
    move/from16 v8, p8

    .line 490
    .line 491
    invoke-direct/range {v0 .. v8}, Lpc/G;-><init>(LX2/s;FLjava/lang/String;ILO1/f;Ljava/lang/String;II)V

    .line 492
    .line 493
    .line 494
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 495
    .line 496
    :cond_1c
    return-void
.end method

.method public static final c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 3

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x4

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    instance-of v2, p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isSmart()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    const p0, 0x7f08078d

    .line 24
    .line 25
    .line 26
    return p0

    .line 27
    :cond_0
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    const p0, 0x7f080787

    .line 30
    .line 31
    .line 32
    return p0

    .line 33
    :cond_1
    const/4 p0, 0x6

    .line 34
    if-ne v0, p0, :cond_2

    .line 35
    .line 36
    const p0, 0x7f080785

    .line 37
    .line 38
    .line 39
    return p0

    .line 40
    :cond_2
    const/4 p0, 0x2

    .line 41
    if-eq v0, p0, :cond_4

    .line 42
    .line 43
    const/16 p0, 0x1e

    .line 44
    .line 45
    if-ne v0, p0, :cond_3

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    const p0, 0x7f08078a

    .line 49
    .line 50
    .line 51
    return p0

    .line 52
    :cond_4
    :goto_0
    const p0, 0x7f08078e

    .line 53
    .line 54
    .line 55
    return p0
.end method

.method public static final d(Lmc/a;)I
    .locals 1

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lmc/a;->a()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Lpc/I;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method
