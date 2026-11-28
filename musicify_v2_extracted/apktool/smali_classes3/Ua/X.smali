.class public final LUa/X;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LUa/N;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LUa/N;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/T;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, LUa/X;->a:Lz0/T;

    .line 13
    .line 14
    return-void
.end method

.method public static final a(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;FIILz0/n;II)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "LV0/y;",
            ">;",
            "Loi/a<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;FII",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v7, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    move-object/from16 v6, p5

    .line 12
    .line 13
    move/from16 v10, p10

    .line 14
    .line 15
    move/from16 v11, p11

    .line 16
    .line 17
    const-string v0, "color"

    .line 18
    .line 19
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "artwork"

    .line 23
    .line 24
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "blackScrimAlpha"

    .line 28
    .line 29
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v0, "rotation"

    .line 33
    .line 34
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string v0, "scale"

    .line 38
    .line 39
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v0, "translationY"

    .line 43
    .line 44
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const v0, -0x61087ed2

    .line 48
    .line 49
    .line 50
    move-object/from16 v3, p9

    .line 51
    .line 52
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 53
    .line 54
    .line 55
    move-result-object v12

    .line 56
    and-int/lit8 v0, v10, 0x6

    .line 57
    .line 58
    if-nez v0, :cond_1

    .line 59
    .line 60
    invoke-virtual {v12, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_0

    .line 65
    .line 66
    const/4 v0, 0x4

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    const/4 v0, 0x2

    .line 69
    :goto_0
    or-int/2addr v0, v10

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    move v0, v10

    .line 72
    :goto_1
    and-int/lit8 v8, v10, 0x30

    .line 73
    .line 74
    if-nez v8, :cond_3

    .line 75
    .line 76
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    if-eqz v8, :cond_2

    .line 81
    .line 82
    const/16 v8, 0x20

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    const/16 v8, 0x10

    .line 86
    .line 87
    :goto_2
    or-int/2addr v0, v8

    .line 88
    :cond_3
    and-int/lit16 v8, v10, 0x180

    .line 89
    .line 90
    if-nez v8, :cond_5

    .line 91
    .line 92
    invoke-virtual {v12, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-eqz v8, :cond_4

    .line 97
    .line 98
    const/16 v8, 0x100

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_4
    const/16 v8, 0x80

    .line 102
    .line 103
    :goto_3
    or-int/2addr v0, v8

    .line 104
    :cond_5
    and-int/lit16 v8, v10, 0xc00

    .line 105
    .line 106
    if-nez v8, :cond_7

    .line 107
    .line 108
    invoke-virtual {v12, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    if-eqz v8, :cond_6

    .line 113
    .line 114
    const/16 v8, 0x800

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_6
    const/16 v8, 0x400

    .line 118
    .line 119
    :goto_4
    or-int/2addr v0, v8

    .line 120
    :cond_7
    and-int/lit16 v8, v10, 0x6000

    .line 121
    .line 122
    if-nez v8, :cond_9

    .line 123
    .line 124
    invoke-virtual {v12, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    if-eqz v8, :cond_8

    .line 129
    .line 130
    const/16 v8, 0x4000

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_8
    const/16 v8, 0x2000

    .line 134
    .line 135
    :goto_5
    or-int/2addr v0, v8

    .line 136
    :cond_9
    const/high16 v8, 0x30000

    .line 137
    .line 138
    and-int/2addr v8, v10

    .line 139
    if-nez v8, :cond_b

    .line 140
    .line 141
    invoke-virtual {v12, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v8

    .line 145
    if-eqz v8, :cond_a

    .line 146
    .line 147
    const/high16 v8, 0x20000

    .line 148
    .line 149
    goto :goto_6

    .line 150
    :cond_a
    const/high16 v8, 0x10000

    .line 151
    .line 152
    :goto_6
    or-int/2addr v0, v8

    .line 153
    :cond_b
    and-int/lit8 v8, v11, 0x40

    .line 154
    .line 155
    const/high16 v16, 0x180000

    .line 156
    .line 157
    if-eqz v8, :cond_c

    .line 158
    .line 159
    or-int v0, v0, v16

    .line 160
    .line 161
    move/from16 v14, p6

    .line 162
    .line 163
    goto :goto_8

    .line 164
    :cond_c
    and-int v16, v10, v16

    .line 165
    .line 166
    move/from16 v14, p6

    .line 167
    .line 168
    if-nez v16, :cond_e

    .line 169
    .line 170
    invoke-virtual {v12, v14}, Lz0/q;->d(F)Z

    .line 171
    .line 172
    .line 173
    move-result v17

    .line 174
    if-eqz v17, :cond_d

    .line 175
    .line 176
    const/high16 v17, 0x100000

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_d
    const/high16 v17, 0x80000

    .line 180
    .line 181
    :goto_7
    or-int v0, v0, v17

    .line 182
    .line 183
    :cond_e
    :goto_8
    and-int/lit16 v15, v11, 0x100

    .line 184
    .line 185
    const/high16 v18, 0x6000000

    .line 186
    .line 187
    if-eqz v15, :cond_f

    .line 188
    .line 189
    or-int v0, v0, v18

    .line 190
    .line 191
    move/from16 v3, p8

    .line 192
    .line 193
    goto :goto_a

    .line 194
    :cond_f
    and-int v18, v10, v18

    .line 195
    .line 196
    move/from16 v3, p8

    .line 197
    .line 198
    if-nez v18, :cond_11

    .line 199
    .line 200
    invoke-virtual {v12, v3}, Lz0/q;->e(I)Z

    .line 201
    .line 202
    .line 203
    move-result v19

    .line 204
    if-eqz v19, :cond_10

    .line 205
    .line 206
    const/high16 v19, 0x4000000

    .line 207
    .line 208
    goto :goto_9

    .line 209
    :cond_10
    const/high16 v19, 0x2000000

    .line 210
    .line 211
    :goto_9
    or-int v0, v0, v19

    .line 212
    .line 213
    :cond_11
    :goto_a
    const v19, 0x2092493

    .line 214
    .line 215
    .line 216
    and-int v9, v0, v19

    .line 217
    .line 218
    const v13, 0x2092492

    .line 219
    .line 220
    .line 221
    if-ne v9, v13, :cond_13

    .line 222
    .line 223
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 224
    .line 225
    .line 226
    move-result v9

    .line 227
    if-nez v9, :cond_12

    .line 228
    .line 229
    goto :goto_b

    .line 230
    :cond_12
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 231
    .line 232
    .line 233
    move/from16 v8, p7

    .line 234
    .line 235
    move v9, v3

    .line 236
    move-object v4, v12

    .line 237
    move v7, v14

    .line 238
    goto/16 :goto_1b

    .line 239
    .line 240
    :cond_13
    :goto_b
    if-eqz v8, :cond_14

    .line 241
    .line 242
    const/high16 v8, 0x40200000    # 2.5f

    .line 243
    .line 244
    goto :goto_c

    .line 245
    :cond_14
    move v8, v14

    .line 246
    :goto_c
    if-eqz v15, :cond_15

    .line 247
    .line 248
    const/16 v3, 0x19

    .line 249
    .line 250
    :cond_15
    invoke-static {v12}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    if-eqz v9, :cond_27

    .line 255
    .line 256
    instance-of v13, v9, Landroidx/lifecycle/q;

    .line 257
    .line 258
    if-eqz v13, :cond_16

    .line 259
    .line 260
    move-object v13, v9

    .line 261
    check-cast v13, Landroidx/lifecycle/q;

    .line 262
    .line 263
    invoke-interface {v13}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 264
    .line 265
    .line 266
    move-result-object v13

    .line 267
    goto :goto_d

    .line 268
    :cond_16
    sget-object v13, Ls3/a$a;->b:Ls3/a$a;

    .line 269
    .line 270
    :goto_d
    sget-object v14, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 271
    .line 272
    const-class v15, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 273
    .line 274
    invoke-virtual {v14, v15}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 275
    .line 276
    .line 277
    move-result-object v14

    .line 278
    invoke-static {v14, v9, v13, v12}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 279
    .line 280
    .line 281
    move-result-object v9

    .line 282
    check-cast v9, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 283
    .line 284
    invoke-virtual {v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getCpuLoadState()LQj/x0;

    .line 285
    .line 286
    .line 287
    move-result-object v9

    .line 288
    invoke-static {v9, v12}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 289
    .line 290
    .line 291
    move-result-object v9

    .line 292
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 293
    .line 294
    const/high16 v14, 0x3f800000    # 1.0f

    .line 295
    .line 296
    invoke-static {v13, v14}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 297
    .line 298
    .line 299
    move-result-object v15

    .line 300
    sget-object v14, LO0/c$a;->a:LO0/e;

    .line 301
    .line 302
    const/4 v10, 0x0

    .line 303
    invoke-static {v14, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 304
    .line 305
    .line 306
    move-result-object v14

    .line 307
    iget-wide v10, v12, Lz0/q;->T:J

    .line 308
    .line 309
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 310
    .line 311
    .line 312
    move-result v10

    .line 313
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 314
    .line 315
    .line 316
    move-result-object v11

    .line 317
    invoke-static {v15, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 318
    .line 319
    .line 320
    move-result-object v15

    .line 321
    sget-object v20, Lo1/g;->I:Lo1/g$a;

    .line 322
    .line 323
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 324
    .line 325
    .line 326
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 327
    .line 328
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 329
    .line 330
    .line 331
    iget-boolean v2, v12, Lz0/q;->S:Z

    .line 332
    .line 333
    if-eqz v2, :cond_17

    .line 334
    .line 335
    invoke-virtual {v12, v1}, Lz0/q;->H(Loi/a;)V

    .line 336
    .line 337
    .line 338
    goto :goto_e

    .line 339
    :cond_17
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 340
    .line 341
    .line 342
    :goto_e
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 343
    .line 344
    invoke-static {v14, v1, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 345
    .line 346
    .line 347
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 348
    .line 349
    invoke-static {v11, v1, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 350
    .line 351
    .line 352
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 357
    .line 358
    invoke-static {v12, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 359
    .line 360
    .line 361
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 362
    .line 363
    invoke-static {v12, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 364
    .line 365
    .line 366
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 367
    .line 368
    invoke-static {v15, v1, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 369
    .line 370
    .line 371
    const/high16 v1, 0x3f800000    # 1.0f

    .line 372
    .line 373
    invoke-static {v13, v1}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 374
    .line 375
    .line 376
    move-result-object v10

    .line 377
    const v1, 0x78b0f379

    .line 378
    .line 379
    .line 380
    invoke-virtual {v12, v1}, Lz0/q;->P(I)V

    .line 381
    .line 382
    .line 383
    const/high16 v1, 0x380000

    .line 384
    .line 385
    and-int/2addr v1, v0

    .line 386
    const/high16 v2, 0x100000

    .line 387
    .line 388
    if-ne v1, v2, :cond_18

    .line 389
    .line 390
    const/4 v2, 0x1

    .line 391
    goto :goto_f

    .line 392
    :cond_18
    const/4 v2, 0x0

    .line 393
    :goto_f
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v13

    .line 397
    or-int/2addr v2, v13

    .line 398
    const/high16 v13, 0xe000000

    .line 399
    .line 400
    and-int/2addr v13, v0

    .line 401
    const/high16 v14, 0x4000000

    .line 402
    .line 403
    if-ne v13, v14, :cond_19

    .line 404
    .line 405
    const/4 v14, 0x1

    .line 406
    goto :goto_10

    .line 407
    :cond_19
    const/4 v14, 0x0

    .line 408
    :goto_10
    or-int/2addr v2, v14

    .line 409
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v14

    .line 413
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 414
    .line 415
    if-nez v2, :cond_1a

    .line 416
    .line 417
    if-ne v14, v15, :cond_1b

    .line 418
    .line 419
    :cond_1a
    new-instance v14, LUa/W;

    .line 420
    .line 421
    invoke-direct {v14, v8, v3, v9}, LUa/W;-><init>(FILz0/t0;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v12, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 425
    .line 426
    .line 427
    :cond_1b
    check-cast v14, Loi/l;

    .line 428
    .line 429
    const/4 v2, 0x0

    .line 430
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    .line 431
    .line 432
    .line 433
    const v2, 0x78b11e5c

    .line 434
    .line 435
    .line 436
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    .line 437
    .line 438
    .line 439
    and-int/lit8 v2, v0, 0xe

    .line 440
    .line 441
    const/4 v11, 0x4

    .line 442
    if-ne v2, v11, :cond_1c

    .line 443
    .line 444
    const/4 v2, 0x1

    .line 445
    goto :goto_11

    .line 446
    :cond_1c
    const/4 v2, 0x0

    .line 447
    :goto_11
    and-int/lit8 v11, v0, 0x70

    .line 448
    .line 449
    move/from16 p8, v2

    .line 450
    .line 451
    const/16 v2, 0x20

    .line 452
    .line 453
    if-ne v11, v2, :cond_1d

    .line 454
    .line 455
    const/4 v2, 0x1

    .line 456
    goto :goto_12

    .line 457
    :cond_1d
    const/4 v2, 0x0

    .line 458
    :goto_12
    or-int v2, p8, v2

    .line 459
    .line 460
    const v11, 0xe000

    .line 461
    .line 462
    .line 463
    and-int/2addr v11, v0

    .line 464
    move/from16 p8, v2

    .line 465
    .line 466
    const/16 v2, 0x4000

    .line 467
    .line 468
    if-ne v11, v2, :cond_1e

    .line 469
    .line 470
    const/4 v2, 0x1

    .line 471
    goto :goto_13

    .line 472
    :cond_1e
    const/4 v2, 0x0

    .line 473
    :goto_13
    or-int v2, p8, v2

    .line 474
    .line 475
    and-int/lit16 v11, v0, 0x1c00

    .line 476
    .line 477
    move/from16 p8, v2

    .line 478
    .line 479
    const/16 v2, 0x800

    .line 480
    .line 481
    if-ne v11, v2, :cond_1f

    .line 482
    .line 483
    const/4 v2, 0x1

    .line 484
    goto :goto_14

    .line 485
    :cond_1f
    const/4 v2, 0x0

    .line 486
    :goto_14
    or-int v2, p8, v2

    .line 487
    .line 488
    const/high16 v11, 0x70000

    .line 489
    .line 490
    and-int/2addr v11, v0

    .line 491
    move/from16 p8, v2

    .line 492
    .line 493
    const/high16 v2, 0x20000

    .line 494
    .line 495
    if-ne v11, v2, :cond_20

    .line 496
    .line 497
    const/4 v2, 0x1

    .line 498
    goto :goto_15

    .line 499
    :cond_20
    const/4 v2, 0x0

    .line 500
    :goto_15
    or-int v2, p8, v2

    .line 501
    .line 502
    const/high16 v11, 0x100000

    .line 503
    .line 504
    if-ne v1, v11, :cond_21

    .line 505
    .line 506
    const/4 v1, 0x1

    .line 507
    goto :goto_16

    .line 508
    :cond_21
    const/4 v1, 0x0

    .line 509
    :goto_16
    or-int/2addr v1, v2

    .line 510
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 511
    .line 512
    .line 513
    move-result v2

    .line 514
    or-int/2addr v1, v2

    .line 515
    and-int/lit16 v0, v0, 0x380

    .line 516
    .line 517
    const/16 v2, 0x100

    .line 518
    .line 519
    if-ne v0, v2, :cond_22

    .line 520
    .line 521
    const/4 v2, 0x1

    .line 522
    goto :goto_17

    .line 523
    :cond_22
    const/4 v2, 0x0

    .line 524
    :goto_17
    or-int v0, v1, v2

    .line 525
    .line 526
    const/high16 v1, 0x4000000

    .line 527
    .line 528
    if-ne v13, v1, :cond_23

    .line 529
    .line 530
    const/4 v2, 0x1

    .line 531
    goto :goto_18

    .line 532
    :cond_23
    const/4 v2, 0x0

    .line 533
    :goto_18
    or-int/2addr v0, v2

    .line 534
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    move-result-object v1

    .line 538
    if-nez v0, :cond_25

    .line 539
    .line 540
    if-ne v1, v15, :cond_24

    .line 541
    .line 542
    goto :goto_19

    .line 543
    :cond_24
    move v7, v3

    .line 544
    goto :goto_1a

    .line 545
    :cond_25
    :goto_19
    new-instance v0, LUa/O;

    .line 546
    .line 547
    move v1, v8

    .line 548
    move v8, v3

    .line 549
    move-object v3, v5

    .line 550
    move-object v5, v6

    .line 551
    move v6, v1

    .line 552
    move-object/from16 v1, p0

    .line 553
    .line 554
    move-object/from16 v2, p1

    .line 555
    .line 556
    invoke-direct/range {v0 .. v9}, LUa/O;-><init>(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;FLoi/a;ILz0/t0;)V

    .line 557
    .line 558
    .line 559
    move v7, v8

    .line 560
    move v8, v6

    .line 561
    invoke-virtual {v12, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 562
    .line 563
    .line 564
    move-object v1, v0

    .line 565
    :goto_1a
    move-object v3, v1

    .line 566
    check-cast v3, Loi/l;

    .line 567
    .line 568
    const/4 v2, 0x0

    .line 569
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    .line 570
    .line 571
    .line 572
    const/16 v5, 0x30

    .line 573
    .line 574
    const/4 v6, 0x0

    .line 575
    move-object v2, v10

    .line 576
    move-object v4, v12

    .line 577
    move-object v1, v14

    .line 578
    invoke-static/range {v1 .. v6}, LR1/e;->b(Loi/l;LO0/i;Loi/l;Lz0/n;II)V

    .line 579
    .line 580
    .line 581
    const/4 v0, 0x1

    .line 582
    invoke-virtual {v4, v0}, Lz0/q;->Y(Z)V

    .line 583
    .line 584
    .line 585
    const/16 v0, 0x18

    .line 586
    .line 587
    move v9, v7

    .line 588
    move v7, v8

    .line 589
    move v8, v0

    .line 590
    :goto_1b
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 591
    .line 592
    .line 593
    move-result-object v12

    .line 594
    if-eqz v12, :cond_26

    .line 595
    .line 596
    new-instance v0, LUa/P;

    .line 597
    .line 598
    move-object/from16 v1, p0

    .line 599
    .line 600
    move-object/from16 v2, p1

    .line 601
    .line 602
    move-object/from16 v3, p2

    .line 603
    .line 604
    move-object/from16 v4, p3

    .line 605
    .line 606
    move-object/from16 v5, p4

    .line 607
    .line 608
    move-object/from16 v6, p5

    .line 609
    .line 610
    move/from16 v10, p10

    .line 611
    .line 612
    move/from16 v11, p11

    .line 613
    .line 614
    invoke-direct/range {v0 .. v11}, LUa/P;-><init>(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;FIIII)V

    .line 615
    .line 616
    .line 617
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 618
    .line 619
    :cond_26
    return-void

    .line 620
    :cond_27
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 621
    .line 622
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 623
    .line 624
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    throw v0
.end method

.method public static final b(Loi/a;Loi/a;LH0/h;Lz0/n;I)V
    .locals 14

    .line 1
    const-string v0, "artworkUrl"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "firstColor"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, 0x6927170f

    .line 12
    .line 13
    .line 14
    move-object/from16 v1, p3

    .line 15
    .line 16
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v7

    .line 20
    invoke-virtual {v7, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x4

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    move v0, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x2

    .line 30
    :goto_0
    or-int v0, p4, v0

    .line 31
    .line 32
    invoke-virtual {v7, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/16 v4, 0x20

    .line 37
    .line 38
    if-eqz v3, :cond_1

    .line 39
    .line 40
    move v3, v4

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v3, 0x10

    .line 43
    .line 44
    :goto_1
    or-int/2addr v0, v3

    .line 45
    and-int/lit16 v3, v0, 0x93

    .line 46
    .line 47
    const/16 v5, 0x92

    .line 48
    .line 49
    if-ne v3, v5, :cond_3

    .line 50
    .line 51
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-nez v3, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 59
    .line 60
    .line 61
    move-object/from16 v4, p2

    .line 62
    .line 63
    goto/16 :goto_7

    .line 64
    .line 65
    :cond_3
    :goto_2
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 66
    .line 67
    invoke-virtual {v7, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    check-cast v3, Landroid/content/Context;

    .line 72
    .line 73
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    iget v6, v5, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 82
    .line 83
    iget v5, v5, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 84
    .line 85
    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    const v6, 0x4ad82522    # 7082641.0f

    .line 90
    .line 91
    .line 92
    invoke-virtual {v7, v6}, Lz0/q;->P(I)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 100
    .line 101
    if-ne v6, v8, :cond_4

    .line 102
    .line 103
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    check-cast v6, LV0/y;

    .line 108
    .line 109
    iget-wide v9, v6, LV0/y;->a:J

    .line 110
    .line 111
    invoke-static {v9, v10}, LF3/m;->L(J)I

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    new-instance v9, Landroid/graphics/drawable/ColorDrawable;

    .line 116
    .line 117
    invoke-direct {v9, v6}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 118
    .line 119
    .line 120
    invoke-static {v9, v5, v5, v1}, Lo2/b;->b(Landroid/graphics/drawable/Drawable;III)Landroid/graphics/Bitmap;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    invoke-static {v6}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    invoke-virtual {v7, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    :cond_4
    check-cast v6, Lz0/t0;

    .line 132
    .line 133
    const/4 v9, 0x0

    .line 134
    invoke-virtual {v7, v9}, Lz0/q;->Y(Z)V

    .line 135
    .line 136
    .line 137
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    const v11, 0x4ad8389f    # 7085135.5f

    .line 142
    .line 143
    .line 144
    invoke-virtual {v7, v11}, Lz0/q;->P(I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v7, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v11

    .line 151
    and-int/lit8 v12, v0, 0xe

    .line 152
    .line 153
    const/4 v13, 0x1

    .line 154
    if-ne v12, v1, :cond_5

    .line 155
    .line 156
    move v1, v13

    .line 157
    goto :goto_3

    .line 158
    :cond_5
    move v1, v9

    .line 159
    :goto_3
    or-int/2addr v1, v11

    .line 160
    invoke-virtual {v7, v5}, Lz0/q;->e(I)Z

    .line 161
    .line 162
    .line 163
    move-result v11

    .line 164
    or-int/2addr v1, v11

    .line 165
    and-int/lit8 v0, v0, 0x70

    .line 166
    .line 167
    if-ne v0, v4, :cond_6

    .line 168
    .line 169
    move v0, v13

    .line 170
    goto :goto_4

    .line 171
    :cond_6
    move v0, v9

    .line 172
    :goto_4
    or-int/2addr v0, v1

    .line 173
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    if-nez v0, :cond_8

    .line 178
    .line 179
    if-ne v1, v8, :cond_7

    .line 180
    .line 181
    goto :goto_5

    .line 182
    :cond_7
    move-object v0, v1

    .line 183
    move-object v5, v6

    .line 184
    goto :goto_6

    .line 185
    :cond_8
    :goto_5
    new-instance v0, LUa/Y;

    .line 186
    .line 187
    move-object v1, v3

    .line 188
    move v3, v5

    .line 189
    move-object v5, v6

    .line 190
    const/4 v6, 0x0

    .line 191
    move-object v2, p0

    .line 192
    move-object v4, p1

    .line 193
    invoke-direct/range {v0 .. v6}, LUa/Y;-><init>(Landroid/content/Context;Loi/a;ILoi/a;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v7, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    :goto_6
    check-cast v0, Loi/p;

    .line 200
    .line 201
    invoke-virtual {v7, v9}, Lz0/q;->Y(Z)V

    .line 202
    .line 203
    .line 204
    invoke-static {v10, v0, v7}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 205
    .line 206
    .line 207
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 208
    .line 209
    const v3, 0x4ad8b747    # 7101347.5f

    .line 210
    .line 211
    .line 212
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    if-ne v3, v8, :cond_9

    .line 220
    .line 221
    new-instance v3, LS/M0;

    .line 222
    .line 223
    const/4 v4, 0x3

    .line 224
    invoke-direct {v3, v5, v4}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v7, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    :cond_9
    check-cast v3, Loi/l;

    .line 231
    .line 232
    invoke-virtual {v7, v9}, Lz0/q;->Y(Z)V

    .line 233
    .line 234
    .line 235
    invoke-static {v0, v3, v7}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 236
    .line 237
    .line 238
    const v0, 0x4ad8cf6e    # 7104439.0f

    .line 239
    .line 240
    .line 241
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    if-ne v0, v8, :cond_a

    .line 249
    .line 250
    new-instance v0, LUa/U;

    .line 251
    .line 252
    const/4 v3, 0x0

    .line 253
    invoke-direct {v0, v5, v3}, LUa/U;-><init>(Lz0/t0;I)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v7, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    :cond_a
    check-cast v0, Loi/a;

    .line 260
    .line 261
    invoke-virtual {v7, v9}, Lz0/q;->Y(Z)V

    .line 262
    .line 263
    .line 264
    new-instance v3, LUa/c;

    .line 265
    .line 266
    invoke-direct {v3, p0, p1, v0}, LUa/c;-><init>(Loi/a;Loi/a;Loi/a;)V

    .line 267
    .line 268
    .line 269
    sget-object v0, LUa/X;->a:Lz0/T;

    .line 270
    .line 271
    invoke-virtual {v0, v3}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    new-instance v3, LUa/Z;

    .line 276
    .line 277
    move-object/from16 v4, p2

    .line 278
    .line 279
    invoke-direct {v3, v4}, LUa/Z;-><init>(LH0/h;)V

    .line 280
    .line 281
    .line 282
    const v5, -0x38aaf431

    .line 283
    .line 284
    .line 285
    invoke-static {v5, v13, v3, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    const/16 v5, 0x38

    .line 290
    .line 291
    invoke-static {v0, v3, v7, v5}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 292
    .line 293
    .line 294
    :goto_7
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    if-eqz v6, :cond_b

    .line 299
    .line 300
    new-instance v0, LUa/V;

    .line 301
    .line 302
    const/4 v5, 0x0

    .line 303
    move-object v1, p0

    .line 304
    move-object v2, p1

    .line 305
    move-object v3, v4

    .line 306
    move/from16 v4, p4

    .line 307
    .line 308
    invoke-direct/range {v0 .. v5}, LUa/V;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 309
    .line 310
    .line 311
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 312
    .line 313
    :cond_b
    return-void
.end method

.method public static final c(Loi/a;Loi/a;ZLz0/n;II)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "LV0/y;",
            ">;",
            "Loi/a<",
            "Landroid/graphics/Bitmap;",
            ">;Z",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v0, p4

    .line 6
    .line 7
    const-string v3, "firstColor"

    .line 8
    .line 9
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "artwork"

    .line 13
    .line 14
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v3, 0x5894a57f

    .line 18
    .line 19
    .line 20
    move-object/from16 v4, p3

    .line 21
    .line 22
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v11

    .line 26
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    const/4 v3, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v3, 0x2

    .line 35
    :goto_0
    or-int/2addr v3, v0

    .line 36
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_1

    .line 41
    .line 42
    const/16 v5, 0x20

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/16 v5, 0x10

    .line 46
    .line 47
    :goto_1
    or-int/2addr v3, v5

    .line 48
    and-int/lit8 v5, p5, 0x4

    .line 49
    .line 50
    const/16 v6, 0x100

    .line 51
    .line 52
    if-eqz v5, :cond_3

    .line 53
    .line 54
    or-int/lit16 v3, v3, 0x180

    .line 55
    .line 56
    :cond_2
    move/from16 v7, p2

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_3
    and-int/lit16 v7, v0, 0x180

    .line 60
    .line 61
    if-nez v7, :cond_2

    .line 62
    .line 63
    move/from16 v7, p2

    .line 64
    .line 65
    invoke-virtual {v11, v7}, Lz0/q;->c(Z)Z

    .line 66
    .line 67
    .line 68
    move-result v8

    .line 69
    if-eqz v8, :cond_4

    .line 70
    .line 71
    move v8, v6

    .line 72
    goto :goto_2

    .line 73
    :cond_4
    const/16 v8, 0x80

    .line 74
    .line 75
    :goto_2
    or-int/2addr v3, v8

    .line 76
    :goto_3
    and-int/lit16 v8, v3, 0x93

    .line 77
    .line 78
    const/16 v9, 0x92

    .line 79
    .line 80
    if-ne v8, v9, :cond_6

    .line 81
    .line 82
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    if-nez v8, :cond_5

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_5
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 90
    .line 91
    .line 92
    move v3, v7

    .line 93
    goto/16 :goto_a

    .line 94
    .line 95
    :cond_6
    :goto_4
    if-eqz v5, :cond_7

    .line 96
    .line 97
    const/4 v14, 0x1

    .line 98
    goto :goto_5

    .line 99
    :cond_7
    move v14, v7

    .line 100
    :goto_5
    sget-object v5, LTa/s;->a:LTa/s;

    .line 101
    .line 102
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    sget-object v5, LTa/s;->h:LQj/l0;

    .line 106
    .line 107
    invoke-static {v5, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 108
    .line 109
    .line 110
    move-result-object v13

    .line 111
    const v5, -0x53ae6fec

    .line 112
    .line 113
    .line 114
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 122
    .line 123
    if-ne v5, v7, :cond_8

    .line 124
    .line 125
    const/high16 v5, 0x3f800000    # 1.0f

    .line 126
    .line 127
    invoke-static {v5}, LI/e;->a(F)LI/c;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    invoke-virtual {v11, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    :cond_8
    move-object v15, v5

    .line 135
    check-cast v15, LI/c;

    .line 136
    .line 137
    const/4 v5, 0x0

    .line 138
    const v9, -0x53ae6a0c

    .line 139
    .line 140
    .line 141
    invoke-static {v9, v11, v5}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    const/4 v10, 0x0

    .line 146
    if-ne v9, v7, :cond_9

    .line 147
    .line 148
    invoke-static {v10}, LI/e;->a(F)LI/c;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    invoke-virtual {v11, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :cond_9
    check-cast v9, LI/c;

    .line 156
    .line 157
    const v12, -0x53ae63ac

    .line 158
    .line 159
    .line 160
    invoke-static {v12, v11, v5}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v12

    .line 164
    if-ne v12, v7, :cond_a

    .line 165
    .line 166
    invoke-static {v10}, LI/e;->a(F)LI/c;

    .line 167
    .line 168
    .line 169
    move-result-object v12

    .line 170
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    :cond_a
    check-cast v12, LI/c;

    .line 174
    .line 175
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 176
    .line 177
    .line 178
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 179
    .line 180
    .line 181
    move-result-object v10

    .line 182
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v16

    .line 186
    move-object/from16 v8, v16

    .line 187
    .line 188
    check-cast v8, LTa/a;

    .line 189
    .line 190
    iget-object v8, v8, LTa/a;->b:LTa/c;

    .line 191
    .line 192
    const v4, -0x53ae53fb

    .line 193
    .line 194
    .line 195
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v11, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v4

    .line 202
    and-int/lit16 v5, v3, 0x380

    .line 203
    .line 204
    if-ne v5, v6, :cond_b

    .line 205
    .line 206
    const/4 v5, 0x1

    .line 207
    goto :goto_6

    .line 208
    :cond_b
    const/4 v5, 0x0

    .line 209
    :goto_6
    or-int/2addr v4, v5

    .line 210
    invoke-virtual {v11, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v5

    .line 214
    or-int/2addr v4, v5

    .line 215
    invoke-virtual {v11, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    or-int/2addr v4, v5

    .line 220
    invoke-virtual {v11, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v5

    .line 224
    or-int/2addr v4, v5

    .line 225
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    if-nez v4, :cond_c

    .line 230
    .line 231
    if-ne v5, v7, :cond_d

    .line 232
    .line 233
    :cond_c
    move-object/from16 v17, v12

    .line 234
    .line 235
    goto :goto_7

    .line 236
    :cond_d
    move-object v4, v12

    .line 237
    goto :goto_8

    .line 238
    :goto_7
    new-instance v12, LUa/X$b;

    .line 239
    .line 240
    const/16 v18, 0x0

    .line 241
    .line 242
    move-object/from16 v16, v9

    .line 243
    .line 244
    invoke-direct/range {v12 .. v18}, LUa/X$b;-><init>(Lz0/t0;ZLI/c;LI/c;LI/c;Lkotlin/coroutines/Continuation;)V

    .line 245
    .line 246
    .line 247
    move-object/from16 v4, v17

    .line 248
    .line 249
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    move-object v5, v12

    .line 253
    :goto_8
    check-cast v5, Loi/p;

    .line 254
    .line 255
    const/4 v6, 0x0

    .line 256
    invoke-virtual {v11, v6}, Lz0/q;->Y(Z)V

    .line 257
    .line 258
    .line 259
    invoke-static {v10, v8, v5, v11}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 260
    .line 261
    .line 262
    const v5, -0x53ade4a0

    .line 263
    .line 264
    .line 265
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 266
    .line 267
    .line 268
    and-int/lit8 v5, v3, 0xe

    .line 269
    .line 270
    const/4 v6, 0x4

    .line 271
    if-ne v5, v6, :cond_e

    .line 272
    .line 273
    const/4 v8, 0x1

    .line 274
    goto :goto_9

    .line 275
    :cond_e
    const/4 v8, 0x0

    .line 276
    :goto_9
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v5

    .line 280
    if-nez v8, :cond_f

    .line 281
    .line 282
    if-ne v5, v7, :cond_10

    .line 283
    .line 284
    :cond_f
    new-instance v5, LUa/X$c;

    .line 285
    .line 286
    invoke-direct {v5, v1}, LUa/X$c;-><init>(Loi/a;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v11, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    :cond_10
    check-cast v5, Loi/a;

    .line 293
    .line 294
    const v6, -0x53adc624

    .line 295
    .line 296
    .line 297
    const/4 v8, 0x0

    .line 298
    invoke-static {v6, v11, v8}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    if-ne v6, v7, :cond_11

    .line 303
    .line 304
    new-instance v6, LUa/S;

    .line 305
    .line 306
    const/4 v8, 0x0

    .line 307
    invoke-direct {v6, v8}, LUa/S;-><init>(I)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v11, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    :cond_11
    check-cast v6, Loi/a;

    .line 314
    .line 315
    const/4 v8, 0x0

    .line 316
    invoke-virtual {v11, v8}, Lz0/q;->Y(Z)V

    .line 317
    .line 318
    .line 319
    const v8, -0x53add5f5

    .line 320
    .line 321
    .line 322
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v11, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v8

    .line 329
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v10

    .line 333
    if-nez v8, :cond_12

    .line 334
    .line 335
    if-ne v10, v7, :cond_13

    .line 336
    .line 337
    :cond_12
    new-instance v10, LO4/z;

    .line 338
    .line 339
    const/4 v8, 0x2

    .line 340
    invoke-direct {v10, v9, v8}, LO4/z;-><init>(Ljava/lang/Object;I)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v11, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    :cond_13
    check-cast v10, Loi/a;

    .line 347
    .line 348
    const/4 v8, 0x0

    .line 349
    invoke-virtual {v11, v8}, Lz0/q;->Y(Z)V

    .line 350
    .line 351
    .line 352
    const v8, -0x53add178

    .line 353
    .line 354
    .line 355
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v11, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v8

    .line 362
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v9

    .line 366
    if-nez v8, :cond_14

    .line 367
    .line 368
    if-ne v9, v7, :cond_15

    .line 369
    .line 370
    :cond_14
    new-instance v9, LO4/A;

    .line 371
    .line 372
    const/4 v8, 0x1

    .line 373
    invoke-direct {v9, v15, v8}, LO4/A;-><init>(Ljava/lang/Object;I)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v11, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 377
    .line 378
    .line 379
    :cond_15
    check-cast v9, Loi/a;

    .line 380
    .line 381
    const/4 v8, 0x0

    .line 382
    invoke-virtual {v11, v8}, Lz0/q;->Y(Z)V

    .line 383
    .line 384
    .line 385
    const v8, -0x53adcc71

    .line 386
    .line 387
    .line 388
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v11, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    move-result v8

    .line 395
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v12

    .line 399
    if-nez v8, :cond_16

    .line 400
    .line 401
    if-ne v12, v7, :cond_17

    .line 402
    .line 403
    :cond_16
    new-instance v12, LO4/B;

    .line 404
    .line 405
    const/4 v7, 0x2

    .line 406
    invoke-direct {v12, v4, v7}, LO4/B;-><init>(Ljava/lang/Object;I)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 410
    .line 411
    .line 412
    :cond_17
    move-object v7, v12

    .line 413
    check-cast v7, Loi/a;

    .line 414
    .line 415
    const/4 v8, 0x0

    .line 416
    invoke-virtual {v11, v8}, Lz0/q;->Y(Z)V

    .line 417
    .line 418
    .line 419
    and-int/lit8 v3, v3, 0x70

    .line 420
    .line 421
    const v4, 0x6000180

    .line 422
    .line 423
    .line 424
    or-int v12, v3, v4

    .line 425
    .line 426
    move-object v4, v6

    .line 427
    move-object v6, v9

    .line 428
    const/4 v9, 0x0

    .line 429
    move-object v2, v5

    .line 430
    move-object v5, v10

    .line 431
    const/4 v10, 0x6

    .line 432
    const/4 v8, 0x0

    .line 433
    const/16 v13, 0xc0

    .line 434
    .line 435
    move-object/from16 v3, p1

    .line 436
    .line 437
    invoke-static/range {v2 .. v13}, LUa/X;->a(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;FIILz0/n;II)V

    .line 438
    .line 439
    .line 440
    move v3, v14

    .line 441
    :goto_a
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 442
    .line 443
    .line 444
    move-result-object v6

    .line 445
    if-eqz v6, :cond_18

    .line 446
    .line 447
    new-instance v0, LUa/T;

    .line 448
    .line 449
    move-object/from16 v2, p1

    .line 450
    .line 451
    move/from16 v4, p4

    .line 452
    .line 453
    move/from16 v5, p5

    .line 454
    .line 455
    invoke-direct/range {v0 .. v5}, LUa/T;-><init>(Loi/a;Loi/a;ZII)V

    .line 456
    .line 457
    .line 458
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 459
    .line 460
    :cond_18
    return-void
.end method

.method public static final d(Li6/g;ILandroid/graphics/Bitmap$Config;IJLgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p6, LUa/b0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p6

    .line 6
    check-cast v0, LUa/b0;

    .line 7
    .line 8
    iget v1, v0, LUa/b0;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LUa/b0;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LUa/b0;

    .line 21
    .line 22
    invoke-direct {v0, p6}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p6, v0, LUa/b0;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LUa/b0;->f:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-wide p4, v0, LUa/b0;->d:J

    .line 37
    .line 38
    iget p3, v0, LUa/b0;->b:I

    .line 39
    .line 40
    iget p1, v0, LUa/b0;->a:I

    .line 41
    .line 42
    iget-object p2, v0, LUa/b0;->c:Landroid/graphics/Bitmap$Config;

    .line 43
    .line 44
    invoke-static {p6}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p6}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lcom/apple/android/music/common/coil/f;->a()LX5/g;

    .line 60
    .line 61
    .line 62
    move-result-object p6

    .line 63
    iput-object p2, v0, LUa/b0;->c:Landroid/graphics/Bitmap$Config;

    .line 64
    .line 65
    iput p1, v0, LUa/b0;->a:I

    .line 66
    .line 67
    iput p3, v0, LUa/b0;->b:I

    .line 68
    .line 69
    iput-wide p4, v0, LUa/b0;->d:J

    .line 70
    .line 71
    iput v3, v0, LUa/b0;->f:I

    .line 72
    .line 73
    invoke-interface {p6, p0, v0}, LX5/g;->b(Li6/g;Lgi/c;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p6

    .line 77
    if-ne p6, v1, :cond_3

    .line 78
    .line 79
    return-object v1

    .line 80
    :cond_3
    :goto_1
    check-cast p6, Li6/h;

    .line 81
    .line 82
    invoke-virtual {p6}, Li6/h;->a()Landroid/graphics/drawable/Drawable;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-nez p0, :cond_4

    .line 87
    .line 88
    invoke-static {p4, p5}, LF3/m;->L(J)I

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    new-instance p4, Landroid/graphics/drawable/ColorDrawable;

    .line 93
    .line 94
    invoke-direct {p4, p0}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 95
    .line 96
    .line 97
    move-object p0, p4

    .line 98
    :cond_4
    div-int/2addr p1, p3

    .line 99
    invoke-static {v3, p1}, Ljava/lang/Math;->max(II)I

    .line 100
    .line 101
    .line 102
    move-result p3

    .line 103
    invoke-static {v3, p1}, Ljava/lang/Math;->max(II)I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    invoke-static {p0, p3, p1, p2}, Lo2/b;->a(Landroid/graphics/drawable/Drawable;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    return-object p0
.end method
