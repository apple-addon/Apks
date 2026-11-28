.class public final LEi/k0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/Q;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LEi/k0;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final b(FF)J
    .locals 4

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    int-to-long v0, p0

    .line 6
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    int-to-long p0, p0

    .line 11
    const/16 v2, 0x20

    .line 12
    .line 13
    shl-long/2addr v0, v2

    .line 14
    const-wide v2, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long/2addr p0, v2

    .line 20
    or-long/2addr p0, v0

    .line 21
    return-wide p0
.end method

.method public static final c(Loi/a;Loi/a;JLH0/h;Lz0/n;I)V
    .locals 31

    .line 1
    move-object/from16 v3, p0

    .line 2
    .line 3
    move/from16 v7, p6

    .line 4
    .line 5
    const/4 v8, 0x1

    .line 6
    const-string v0, "onDismiss"

    .line 7
    .line 8
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, -0x51a9284b

    .line 12
    .line 13
    .line 14
    move-object/from16 v1, p5

    .line 15
    .line 16
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v13

    .line 20
    and-int/lit8 v0, v7, 0x6

    .line 21
    .line 22
    const/4 v15, 0x4

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v13, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    move v0, v15

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v0, 0x2

    .line 34
    :goto_0
    or-int/2addr v0, v7

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v0, v7

    .line 37
    :goto_1
    and-int/lit8 v1, v7, 0x30

    .line 38
    .line 39
    move-object/from16 v4, p1

    .line 40
    .line 41
    if-nez v1, :cond_3

    .line 42
    .line 43
    invoke-virtual {v13, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    const/16 v1, 0x20

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v1, 0x10

    .line 53
    .line 54
    :goto_2
    or-int/2addr v0, v1

    .line 55
    :cond_3
    and-int/lit16 v1, v7, 0x180

    .line 56
    .line 57
    if-nez v1, :cond_4

    .line 58
    .line 59
    or-int/lit16 v0, v0, 0x80

    .line 60
    .line 61
    :cond_4
    and-int/lit16 v1, v7, 0xc00

    .line 62
    .line 63
    if-nez v1, :cond_6

    .line 64
    .line 65
    move-object/from16 v1, p4

    .line 66
    .line 67
    invoke-virtual {v13, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-eqz v5, :cond_5

    .line 72
    .line 73
    const/16 v5, 0x800

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_5
    const/16 v5, 0x400

    .line 77
    .line 78
    :goto_3
    or-int/2addr v0, v5

    .line 79
    goto :goto_4

    .line 80
    :cond_6
    move-object/from16 v1, p4

    .line 81
    .line 82
    :goto_4
    and-int/lit16 v5, v0, 0x493

    .line 83
    .line 84
    const/16 v6, 0x492

    .line 85
    .line 86
    if-ne v5, v6, :cond_8

    .line 87
    .line 88
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-nez v5, :cond_7

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_7
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 96
    .line 97
    .line 98
    move-wide/from16 v3, p2

    .line 99
    .line 100
    goto/16 :goto_e

    .line 101
    .line 102
    :cond_8
    :goto_5
    invoke-virtual {v13}, Lz0/q;->z0()V

    .line 103
    .line 104
    .line 105
    and-int/lit8 v5, v7, 0x1

    .line 106
    .line 107
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 108
    .line 109
    if-eqz v5, :cond_a

    .line 110
    .line 111
    invoke-virtual {v13}, Lz0/q;->g0()Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-eqz v5, :cond_9

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_9
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 119
    .line 120
    .line 121
    and-int/lit16 v0, v0, -0x381

    .line 122
    .line 123
    move-wide/from16 v19, p2

    .line 124
    .line 125
    goto :goto_7

    .line 126
    :cond_a
    :goto_6
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 127
    .line 128
    invoke-virtual {v13, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    check-cast v5, Lbc/a;

    .line 133
    .line 134
    iget-wide v9, v5, Lbc/a;->q:J

    .line 135
    .line 136
    and-int/lit16 v0, v0, -0x381

    .line 137
    .line 138
    move-wide/from16 v19, v9

    .line 139
    .line 140
    :goto_7
    invoke-virtual {v13}, Lz0/q;->Z()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    if-ne v5, v6, :cond_b

    .line 148
    .line 149
    sget-object v5, Lz0/V;->a:Lz0/S;

    .line 150
    .line 151
    invoke-virtual {v13}, Lz0/q;->p()Lei/e;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    invoke-static {v5, v13}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    :cond_b
    check-cast v5, LNj/G;

    .line 160
    .line 161
    sget-object v9, LSb/v;->a:LSb/v;

    .line 162
    .line 163
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    const/4 v9, 0x0

    .line 167
    const/16 v10, 0x36

    .line 168
    .line 169
    invoke-static {v9, v13, v10, v9}, LSb/v;->g(ZLz0/n;II)LS/T0;

    .line 170
    .line 171
    .line 172
    move-result-object v10

    .line 173
    sget-object v11, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 174
    .line 175
    invoke-static {v13}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 176
    .line 177
    .line 178
    move-result-object v11

    .line 179
    iget-object v11, v11, LS/w1;->e:LS/b;

    .line 180
    .line 181
    invoke-static {v11, v13}, LS/x1;->b(LS/t1;Lz0/n;)LS/m0;

    .line 182
    .line 183
    .line 184
    move-result-object v11

    .line 185
    invoke-virtual {v11}, LS/m0;->a()F

    .line 186
    .line 187
    .line 188
    move-result v11

    .line 189
    sget-object v12, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 190
    .line 191
    invoke-virtual {v13, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v12

    .line 195
    check-cast v12, Landroid/content/res/Configuration;

    .line 196
    .line 197
    const v14, -0x177cac79

    .line 198
    .line 199
    .line 200
    invoke-virtual {v13, v14}, Lz0/q;->P(I)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v13, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v14

    .line 207
    iget v10, v10, LS/T0;->c:F

    .line 208
    .line 209
    invoke-virtual {v13, v10}, Lz0/q;->d(F)Z

    .line 210
    .line 211
    .line 212
    move-result v16

    .line 213
    or-int v14, v14, v16

    .line 214
    .line 215
    invoke-virtual {v13, v11}, Lz0/q;->d(F)Z

    .line 216
    .line 217
    .line 218
    move-result v16

    .line 219
    or-int v14, v14, v16

    .line 220
    .line 221
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v8

    .line 225
    if-nez v14, :cond_c

    .line 226
    .line 227
    if-ne v8, v6, :cond_d

    .line 228
    .line 229
    :cond_c
    iget v8, v12, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 230
    .line 231
    int-to-float v8, v8

    .line 232
    sub-float/2addr v8, v10

    .line 233
    sub-float/2addr v8, v11

    .line 234
    sget v11, Lcom/apple/android/music/ui/modal/N0;->a:F

    .line 235
    .line 236
    sub-float/2addr v8, v11

    .line 237
    new-instance v11, LO1/f;

    .line 238
    .line 239
    invoke-direct {v11, v8}, LO1/f;-><init>(F)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v13, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    move-object v8, v11

    .line 246
    :cond_d
    check-cast v8, LO1/f;

    .line 247
    .line 248
    iget v8, v8, LO1/f;->a:F

    .line 249
    .line 250
    invoke-virtual {v13, v9}, Lz0/q;->Y(Z)V

    .line 251
    .line 252
    .line 253
    sget-object v11, Lcom/apple/android/music/ui/modal/u0;->COLLAPSED:Lcom/apple/android/music/ui/modal/u0;

    .line 254
    .line 255
    const v12, -0x177c890f

    .line 256
    .line 257
    .line 258
    invoke-virtual {v13, v12}, Lz0/q;->P(I)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v13, v10}, Lz0/q;->d(F)Z

    .line 262
    .line 263
    .line 264
    move-result v12

    .line 265
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v14

    .line 269
    if-nez v12, :cond_e

    .line 270
    .line 271
    if-ne v14, v6, :cond_f

    .line 272
    .line 273
    :cond_e
    new-instance v14, Lcom/apple/android/music/ui/modal/E0;

    .line 274
    .line 275
    invoke-direct {v14, v10}, Lcom/apple/android/music/ui/modal/E0;-><init>(F)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v13, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    :cond_f
    move-object v10, v14

    .line 282
    check-cast v10, Loi/l;

    .line 283
    .line 284
    invoke-virtual {v13, v9}, Lz0/q;->Y(Z)V

    .line 285
    .line 286
    .line 287
    move v12, v9

    .line 288
    move-object v9, v11

    .line 289
    const/4 v11, 0x0

    .line 290
    move v14, v12

    .line 291
    const/4 v12, 0x0

    .line 292
    move/from16 v16, v14

    .line 293
    .line 294
    const/16 v14, 0x3c

    .line 295
    .line 296
    move/from16 v2, v16

    .line 297
    .line 298
    invoke-static/range {v9 .. v14}, LO2/j;->k(Lcom/apple/android/music/ui/modal/u0;Loi/l;LI/R0;Loi/p;Lz0/n;I)Lxh/Q;

    .line 299
    .line 300
    .line 301
    move-result-object v9

    .line 302
    const v10, -0x177c72fd

    .line 303
    .line 304
    .line 305
    invoke-virtual {v13, v10}, Lz0/q;->P(I)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v10

    .line 312
    if-ne v10, v6, :cond_10

    .line 313
    .line 314
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 315
    .line 316
    invoke-static {v10}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 317
    .line 318
    .line 319
    move-result-object v10

    .line 320
    invoke-virtual {v13, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 321
    .line 322
    .line 323
    :cond_10
    check-cast v10, Lz0/t0;

    .line 324
    .line 325
    const v11, -0x177c6b9d

    .line 326
    .line 327
    .line 328
    invoke-static {v11, v13, v2}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v11

    .line 332
    if-ne v11, v6, :cond_11

    .line 333
    .line 334
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 335
    .line 336
    invoke-static {v11}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 337
    .line 338
    .line 339
    move-result-object v11

    .line 340
    invoke-virtual {v13, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 341
    .line 342
    .line 343
    :cond_11
    check-cast v11, Lz0/t0;

    .line 344
    .line 345
    invoke-virtual {v13, v2}, Lz0/q;->Y(Z)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v9}, Lxh/Q;->b()Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v12

    .line 352
    const v14, -0x177c441b

    .line 353
    .line 354
    .line 355
    invoke-virtual {v13, v14}, Lz0/q;->P(I)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v13, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v14

    .line 362
    and-int/lit8 v7, v0, 0xe

    .line 363
    .line 364
    if-ne v7, v15, :cond_12

    .line 365
    .line 366
    const/16 v16, 0x1

    .line 367
    .line 368
    goto :goto_8

    .line 369
    :cond_12
    move/from16 v16, v2

    .line 370
    .line 371
    :goto_8
    or-int v14, v14, v16

    .line 372
    .line 373
    and-int/lit8 v0, v0, 0x70

    .line 374
    .line 375
    const/16 v2, 0x20

    .line 376
    .line 377
    if-ne v0, v2, :cond_13

    .line 378
    .line 379
    const/16 v17, 0x1

    .line 380
    .line 381
    goto :goto_9

    .line 382
    :cond_13
    const/16 v17, 0x0

    .line 383
    .line 384
    :goto_9
    or-int v14, v14, v17

    .line 385
    .line 386
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    if-nez v14, :cond_14

    .line 391
    .line 392
    if-ne v2, v6, :cond_15

    .line 393
    .line 394
    :cond_14
    move v2, v0

    .line 395
    goto :goto_a

    .line 396
    :cond_15
    move/from16 v24, v0

    .line 397
    .line 398
    move-object v10, v5

    .line 399
    move-object v14, v6

    .line 400
    move-object v1, v9

    .line 401
    move-object v5, v11

    .line 402
    const/16 v9, 0x20

    .line 403
    .line 404
    const/4 v11, 0x0

    .line 405
    goto :goto_b

    .line 406
    :goto_a
    new-instance v0, Lcom/apple/android/music/ui/modal/H0;

    .line 407
    .line 408
    move-object v14, v6

    .line 409
    const/4 v6, 0x0

    .line 410
    move/from16 v24, v2

    .line 411
    .line 412
    move-object v1, v9

    .line 413
    move-object v2, v10

    .line 414
    const/16 v9, 0x20

    .line 415
    .line 416
    move-object v10, v5

    .line 417
    move-object v5, v11

    .line 418
    const/4 v11, 0x0

    .line 419
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/ui/modal/H0;-><init>(Lxh/Q;Lz0/t0;Loi/a;Loi/a;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {v13, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 423
    .line 424
    .line 425
    move-object v2, v0

    .line 426
    :goto_b
    check-cast v2, Loi/p;

    .line 427
    .line 428
    invoke-virtual {v13, v11}, Lz0/q;->Y(Z)V

    .line 429
    .line 430
    .line 431
    invoke-static {v12, v2, v13}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 432
    .line 433
    .line 434
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 435
    .line 436
    const v2, -0x177c2124

    .line 437
    .line 438
    .line 439
    invoke-virtual {v13, v2}, Lz0/q;->P(I)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    move-result v2

    .line 446
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    move-result-object v3

    .line 450
    if-nez v2, :cond_16

    .line 451
    .line 452
    if-ne v3, v14, :cond_17

    .line 453
    .line 454
    :cond_16
    new-instance v3, Lcom/apple/android/music/ui/modal/I0;

    .line 455
    .line 456
    const/4 v2, 0x0

    .line 457
    invoke-direct {v3, v1, v2}, Lcom/apple/android/music/ui/modal/I0;-><init>(Lxh/Q;Lkotlin/coroutines/Continuation;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v13, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 461
    .line 462
    .line 463
    :cond_17
    check-cast v3, Loi/p;

    .line 464
    .line 465
    invoke-virtual {v13, v11}, Lz0/q;->Y(Z)V

    .line 466
    .line 467
    .line 468
    invoke-static {v0, v3, v13}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 469
    .line 470
    .line 471
    const v0, -0x177c1122

    .line 472
    .line 473
    .line 474
    invoke-virtual {v13, v0}, Lz0/q;->P(I)V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v13, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    move-result v0

    .line 481
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 482
    .line 483
    .line 484
    move-result v2

    .line 485
    or-int/2addr v0, v2

    .line 486
    if-ne v7, v15, :cond_18

    .line 487
    .line 488
    const/4 v2, 0x1

    .line 489
    goto :goto_c

    .line 490
    :cond_18
    move v2, v11

    .line 491
    :goto_c
    or-int/2addr v0, v2

    .line 492
    move/from16 v2, v24

    .line 493
    .line 494
    if-ne v2, v9, :cond_19

    .line 495
    .line 496
    const/4 v9, 0x1

    .line 497
    goto :goto_d

    .line 498
    :cond_19
    move v9, v11

    .line 499
    :goto_d
    or-int/2addr v0, v9

    .line 500
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    move-result-object v2

    .line 504
    if-nez v0, :cond_1a

    .line 505
    .line 506
    if-ne v2, v14, :cond_1b

    .line 507
    .line 508
    :cond_1a
    new-instance v0, Lcom/apple/android/music/ui/modal/F0;

    .line 509
    .line 510
    move-object/from16 v3, p0

    .line 511
    .line 512
    move-object/from16 v4, p1

    .line 513
    .line 514
    move-object v2, v1

    .line 515
    move-object v1, v10

    .line 516
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/ui/modal/F0;-><init>(LNj/G;Lxh/Q;Loi/a;Loi/a;Lz0/t0;)V

    .line 517
    .line 518
    .line 519
    move-object v1, v2

    .line 520
    invoke-virtual {v13, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 521
    .line 522
    .line 523
    move-object v2, v0

    .line 524
    :cond_1b
    check-cast v2, Loi/l;

    .line 525
    .line 526
    invoke-virtual {v13, v11}, Lz0/q;->Y(Z)V

    .line 527
    .line 528
    .line 529
    const v0, -0x177bf8c4

    .line 530
    .line 531
    .line 532
    invoke-virtual {v13, v0}, Lz0/q;->P(I)V

    .line 533
    .line 534
    .line 535
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 536
    .line 537
    .line 538
    move-result v0

    .line 539
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 540
    .line 541
    .line 542
    move-result-object v3

    .line 543
    if-nez v0, :cond_1c

    .line 544
    .line 545
    if-ne v3, v14, :cond_1d

    .line 546
    .line 547
    :cond_1c
    new-instance v3, LAa/f;

    .line 548
    .line 549
    const/16 v0, 0xa

    .line 550
    .line 551
    invoke-direct {v3, v2, v0}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 552
    .line 553
    .line 554
    invoke-virtual {v13, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 555
    .line 556
    .line 557
    :cond_1d
    move-object/from16 v17, v3

    .line 558
    .line 559
    check-cast v17, Loi/a;

    .line 560
    .line 561
    invoke-virtual {v13, v11}, Lz0/q;->Y(Z)V

    .line 562
    .line 563
    .line 564
    const v0, -0x177bf0a3

    .line 565
    .line 566
    .line 567
    invoke-virtual {v13, v0}, Lz0/q;->P(I)V

    .line 568
    .line 569
    .line 570
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 571
    .line 572
    .line 573
    move-result v0

    .line 574
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    move-result-object v3

    .line 578
    if-nez v0, :cond_1e

    .line 579
    .line 580
    if-ne v3, v14, :cond_1f

    .line 581
    .line 582
    :cond_1e
    new-instance v3, LBa/A;

    .line 583
    .line 584
    const/4 v0, 0x7

    .line 585
    invoke-direct {v3, v2, v0}, LBa/A;-><init>(Ljava/lang/Object;I)V

    .line 586
    .line 587
    .line 588
    invoke-virtual {v13, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 589
    .line 590
    .line 591
    :cond_1f
    move-object/from16 v23, v3

    .line 592
    .line 593
    check-cast v23, Loi/a;

    .line 594
    .line 595
    invoke-virtual {v13, v11}, Lz0/q;->Y(Z)V

    .line 596
    .line 597
    .line 598
    new-instance v24, LS1/H;

    .line 599
    .line 600
    const/16 v28, 0x0

    .line 601
    .line 602
    const/16 v29, 0x0

    .line 603
    .line 604
    const/16 v25, 0x0

    .line 605
    .line 606
    const/16 v26, 0x0

    .line 607
    .line 608
    const/16 v27, 0x0

    .line 609
    .line 610
    const/16 v30, 0x27

    .line 611
    .line 612
    invoke-direct/range {v24 .. v30}, LS1/H;-><init>(ZZLS1/U;ZZI)V

    .line 613
    .line 614
    .line 615
    move-object/from16 v0, v24

    .line 616
    .line 617
    new-instance v16, Lcom/apple/android/music/ui/modal/L0;

    .line 618
    .line 619
    move-object/from16 v21, p4

    .line 620
    .line 621
    move-object/from16 v18, v1

    .line 622
    .line 623
    move/from16 v22, v8

    .line 624
    .line 625
    invoke-direct/range {v16 .. v23}, Lcom/apple/android/music/ui/modal/L0;-><init>(Loi/a;Lxh/Q;JLH0/h;FLoi/a;)V

    .line 626
    .line 627
    .line 628
    move-object/from16 v1, v16

    .line 629
    .line 630
    move-object/from16 v3, v17

    .line 631
    .line 632
    const v2, -0x69a3c334

    .line 633
    .line 634
    .line 635
    const/4 v4, 0x1

    .line 636
    invoke-static {v2, v4, v1, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 637
    .line 638
    .line 639
    move-result-object v1

    .line 640
    const/16 v2, 0x1b0

    .line 641
    .line 642
    invoke-static {v3, v0, v1, v13, v2}, LS1/j;->a(Loi/a;LS1/H;LH0/h;Lz0/n;I)V

    .line 643
    .line 644
    .line 645
    move-wide/from16 v3, v19

    .line 646
    .line 647
    :goto_e
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 648
    .line 649
    .line 650
    move-result-object v7

    .line 651
    if-eqz v7, :cond_20

    .line 652
    .line 653
    new-instance v0, Lcom/apple/android/music/ui/modal/G0;

    .line 654
    .line 655
    move-object/from16 v1, p0

    .line 656
    .line 657
    move-object/from16 v2, p1

    .line 658
    .line 659
    move-object/from16 v5, p4

    .line 660
    .line 661
    move/from16 v6, p6

    .line 662
    .line 663
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/ui/modal/G0;-><init>(Loi/a;Loi/a;JLH0/h;I)V

    .line 664
    .line 665
    .line 666
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 667
    .line 668
    :cond_20
    return-void
.end method

.method public static final d(JJ)F
    .locals 4

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    shr-long v1, p2, v0

    .line 4
    .line 5
    long-to-int v1, v1

    .line 6
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    shr-long v2, p0, v0

    .line 11
    .line 12
    long-to-int v0, v2

    .line 13
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    div-float/2addr v1, v0

    .line 18
    const-wide v2, 0xffffffffL

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    and-long/2addr p2, v2

    .line 24
    long-to-int p2, p2

    .line 25
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    and-long/2addr p0, v2

    .line 30
    long-to-int p0, p0

    .line 31
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    div-float/2addr p2, p0

    .line 36
    invoke-static {v1, p2}, Ljava/lang/Math;->min(FF)F

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    return p0
.end method

.method public static e(Landroid/os/Bundle;Landroid/os/Bundle;)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    const-string v2, "android.media.browse.extra.PAGE_SIZE"

    .line 7
    .line 8
    const-string v3, "android.media.browse.extra.PAGE"

    .line 9
    .line 10
    const/4 v4, -0x1

    .line 11
    if-nez p0, :cond_2

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-ne p0, v4, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1, v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-ne p0, v4, :cond_1

    .line 27
    .line 28
    return v0

    .line 29
    :cond_1
    return v1

    .line 30
    :cond_2
    if-nez p1, :cond_4

    .line 31
    .line 32
    invoke-virtual {p0, v3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-ne p1, v4, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0, v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-ne p0, v4, :cond_3

    .line 43
    .line 44
    return v0

    .line 45
    :cond_3
    return v1

    .line 46
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    invoke-virtual {p1, v3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-ne v5, v3, :cond_5

    .line 58
    .line 59
    invoke-virtual {p0, v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    invoke-virtual {p1, v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-ne p0, p1, :cond_5

    .line 68
    .line 69
    return v0

    .line 70
    :cond_5
    return v1
.end method

.method public static final f(Luj/H;LEi/i;I)LEi/S;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_4

    .line 3
    .line 4
    invoke-static {p1}, Lwj/l;->f(LEi/k;)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-interface {p1}, LEi/i;->n()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    add-int/2addr v1, p2

    .line 20
    invoke-interface {p1}, LEi/i;->A()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Luj/z;->y()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eq v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p1}, Lgj/h;->o(LEi/k;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    :cond_1
    new-instance v1, LEi/S;

    .line 41
    .line 42
    invoke-virtual {p0}, Luj/z;->y()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {p0}, Luj/z;->y()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    invoke-interface {v2, p2, p0}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-direct {v1, p1, p0, v0}, LEi/S;-><init>(LEi/i;Ljava/util/List;LEi/S;)V

    .line 59
    .line 60
    .line 61
    return-object v1

    .line 62
    :cond_2
    invoke-virtual {p0}, Luj/z;->y()Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-interface {v2, p2, v1}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    new-instance v2, LEi/S;

    .line 71
    .line 72
    invoke-interface {p1}, LEi/k;->d()LEi/k;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    instance-of v4, v3, LEi/i;

    .line 77
    .line 78
    if-eqz v4, :cond_3

    .line 79
    .line 80
    move-object v0, v3

    .line 81
    check-cast v0, LEi/i;

    .line 82
    .line 83
    :cond_3
    invoke-static {p0, v0, v1}, LEi/k0;->f(Luj/H;LEi/i;I)LEi/S;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-direct {v2, p1, p2, p0}, LEi/S;-><init>(LEi/i;Ljava/util/List;LEi/S;)V

    .line 88
    .line 89
    .line 90
    return-object v2

    .line 91
    :cond_4
    :goto_0
    return-object v0
.end method

.method public static final g(LEi/i;)Ljava/util/List;
    .locals 8

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LEi/i;->n()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "getDeclaredTypeParameters(...)"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0}, LEi/i;->A()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    invoke-interface {p0}, LEi/k;->d()LEi/k;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    instance-of v2, v2, LEi/a;

    .line 26
    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    sget v2, Lkj/d;->a:I

    .line 31
    .line 32
    sget-object v2, Lkj/b;->a:Lkj/b;

    .line 33
    .line 34
    invoke-static {v2, p0}, LFj/p;->x(Loi/l;Ljava/lang/Object;)LFj/i;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    const/4 v4, 0x1

    .line 39
    invoke-static {v3, v4}, LFj/t;->A(LFj/i;I)LFj/i;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    sget-object v5, LEi/h0;->a:LEi/h0;

    .line 44
    .line 45
    new-instance v6, LFj/w;

    .line 46
    .line 47
    invoke-direct {v6, v3, v5}, LFj/w;-><init>(LFj/i;Loi/l;)V

    .line 48
    .line 49
    .line 50
    sget-object v3, LEi/i0;->a:LEi/i0;

    .line 51
    .line 52
    new-instance v5, LFj/e;

    .line 53
    .line 54
    invoke-direct {v5, v6, v4, v3}, LFj/e;-><init>(LFj/i;ZLoi/l;)V

    .line 55
    .line 56
    .line 57
    sget-object v3, LEi/j0;->a:LEi/j0;

    .line 58
    .line 59
    new-instance v6, LFj/f;

    .line 60
    .line 61
    sget-object v7, LFj/s;->a:LFj/s;

    .line 62
    .line 63
    invoke-direct {v6, v5, v3, v7}, LFj/f;-><init>(LFj/i;Loi/l;Loi/l;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v6}, LFj/t;->M(LFj/i;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-static {v2, p0}, LFj/p;->x(Loi/l;Ljava/lang/Object;)LFj/i;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-static {v2, v4}, LFj/t;->A(LFj/i;I)LFj/i;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-interface {v2}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    const/4 v5, 0x0

    .line 87
    if-eqz v4, :cond_2

    .line 88
    .line 89
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    instance-of v6, v4, LEi/e;

    .line 94
    .line 95
    if-eqz v6, :cond_1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    move-object v4, v5

    .line 99
    :goto_0
    check-cast v4, LEi/e;

    .line 100
    .line 101
    if-eqz v4, :cond_3

    .line 102
    .line 103
    invoke-interface {v4}, LEi/h;->i()Luj/Y;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    if-eqz v2, :cond_3

    .line 108
    .line 109
    invoke-interface {v2}, Luj/Y;->getParameters()Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    :cond_3
    if-nez v5, :cond_4

    .line 114
    .line 115
    sget-object v5, Lbi/x;->a:Lbi/x;

    .line 116
    .line 117
    :cond_4
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_5

    .line 122
    .line 123
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_5

    .line 128
    .line 129
    invoke-interface {p0}, LEi/i;->n()Ljava/util/List;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    return-object p0

    .line 137
    :cond_5
    check-cast v3, Ljava/util/Collection;

    .line 138
    .line 139
    check-cast v5, Ljava/lang/Iterable;

    .line 140
    .line 141
    invoke-static {v5, v3}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    new-instance v2, Ljava/util/ArrayList;

    .line 146
    .line 147
    const/16 v3, 0xa

    .line 148
    .line 149
    invoke-static {v1, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    if-eqz v3, :cond_6

    .line 165
    .line 166
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    check-cast v3, LEi/g0;

    .line 171
    .line 172
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    new-instance v5, LEi/c;

    .line 180
    .line 181
    invoke-direct {v5, v3, p0, v4}, LEi/c;-><init>(LEi/g0;LEi/i;I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_6
    check-cast v0, Ljava/util/Collection;

    .line 189
    .line 190
    invoke-static {v2, v0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    return-object p0
.end method

.method public static final h(Lm1/Z;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-interface {p0}, Lm1/u;->d()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, LU1/o;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, LU1/o;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p0, v1

    .line 14
    :goto_0
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-interface {p0}, LU1/o;->a()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    return-object v1
.end method

.method public static final i(ZLoi/a;Lz0/n;)Lu0/m;
    .locals 7

    .line 1
    sget v0, Lu0/b;->a:F

    .line 2
    .line 3
    sget v1, Lu0/b;->b:F

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    int-to-float v2, v2

    .line 7
    invoke-static {v0, v2}, LO1/f;->a(FF)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-lez v2, :cond_5

    .line 12
    .line 13
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 18
    .line 19
    if-ne v2, v3, :cond_0

    .line 20
    .line 21
    sget-object v2, Lz0/V;->a:Lz0/S;

    .line 22
    .line 23
    invoke-interface {p2}, Lz0/n;->p()Lei/e;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    new-instance v4, Lz0/e1;

    .line 28
    .line 29
    invoke-direct {v4, v2}, Lz0/e1;-><init>(Lei/e;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p2, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    move-object v2, v4

    .line 36
    :cond_0
    check-cast v2, LNj/G;

    .line 37
    .line 38
    invoke-static {p1, p2}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v4, Lkotlin/jvm/internal/C;

    .line 43
    .line 44
    invoke-direct {v4}, Lkotlin/jvm/internal/C;-><init>()V

    .line 45
    .line 46
    .line 47
    new-instance v5, Lkotlin/jvm/internal/C;

    .line 48
    .line 49
    invoke-direct {v5}, Lkotlin/jvm/internal/C;-><init>()V

    .line 50
    .line 51
    .line 52
    sget-object v6, Lp1/o0;->h:Lz0/E1;

    .line 53
    .line 54
    invoke-interface {p2, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    check-cast v6, LO1/c;

    .line 59
    .line 60
    invoke-interface {v6, v0}, LO1/c;->A1(F)F

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iput v0, v4, Lkotlin/jvm/internal/C;->a:F

    .line 65
    .line 66
    invoke-interface {v6, v1}, LO1/c;->A1(F)F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iput v0, v5, Lkotlin/jvm/internal/C;->a:F

    .line 71
    .line 72
    invoke-interface {p2, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    if-nez v0, :cond_1

    .line 81
    .line 82
    if-ne v1, v3, :cond_2

    .line 83
    .line 84
    :cond_1
    new-instance v1, Lu0/m;

    .line 85
    .line 86
    iget v0, v5, Lkotlin/jvm/internal/C;->a:F

    .line 87
    .line 88
    iget v6, v4, Lkotlin/jvm/internal/C;->a:F

    .line 89
    .line 90
    invoke-direct {v1, v2, p1, v0, v6}, Lu0/m;-><init>(LNj/G;Lz0/t0;FF)V

    .line 91
    .line 92
    .line 93
    invoke-interface {p2, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_2
    check-cast v1, Lu0/m;

    .line 97
    .line 98
    invoke-interface {p2, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    invoke-interface {p2, p0}, Lz0/n;->c(Z)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    or-int/2addr p1, v0

    .line 107
    iget v0, v4, Lkotlin/jvm/internal/C;->a:F

    .line 108
    .line 109
    invoke-interface {p2, v0}, Lz0/n;->d(F)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    or-int/2addr p1, v0

    .line 114
    iget v0, v5, Lkotlin/jvm/internal/C;->a:F

    .line 115
    .line 116
    invoke-interface {p2, v0}, Lz0/n;->d(F)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    or-int/2addr p1, v0

    .line 121
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    if-nez p1, :cond_3

    .line 126
    .line 127
    if-ne v0, v3, :cond_4

    .line 128
    .line 129
    :cond_3
    new-instance v0, Lu0/n;

    .line 130
    .line 131
    invoke-direct {v0, v1, p0, v4, v5}, Lu0/n;-><init>(Lu0/m;ZLkotlin/jvm/internal/C;Lkotlin/jvm/internal/C;)V

    .line 132
    .line 133
    .line 134
    invoke-interface {p2, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    :cond_4
    check-cast v0, Loi/a;

    .line 138
    .line 139
    sget-object p0, Lz0/V;->a:Lz0/S;

    .line 140
    .line 141
    invoke-interface {p2, v0}, Lz0/n;->D(Loi/a;)V

    .line 142
    .line 143
    .line 144
    return-object v1

    .line 145
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 146
    .line 147
    const-string p1, "The refresh trigger must be greater than zero!"

    .line 148
    .line 149
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw p0
.end method

.method public static final j(Lmc/a;)Lsc/k;
    .locals 11

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lsc/k;

    .line 7
    .line 8
    invoke-interface {p0}, Lmc/a;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    instance-of v0, p0, Lmc/x;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    move-object v0, p0

    .line 18
    check-cast v0, Lmc/x;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v0, v3

    .line 22
    :goto_0
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Lmc/x;->getSubtitle()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object v0, v3

    .line 30
    :goto_1
    instance-of v4, p0, Lmc/w;

    .line 31
    .line 32
    if-eqz v4, :cond_2

    .line 33
    .line 34
    move-object v4, p0

    .line 35
    check-cast v4, Lmc/w;

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move-object v4, v3

    .line 39
    :goto_2
    if-eqz v4, :cond_3

    .line 40
    .line 41
    invoke-interface {v4}, Lmc/w;->getCaption()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    goto :goto_3

    .line 46
    :cond_3
    move-object v4, v3

    .line 47
    :goto_3
    invoke-interface {p0}, Lmc/a;->getArtworkUrl()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    instance-of v6, p0, Lmc/o;

    .line 52
    .line 53
    if-eqz v6, :cond_4

    .line 54
    .line 55
    move-object v6, p0

    .line 56
    check-cast v6, Lmc/o;

    .line 57
    .line 58
    goto :goto_4

    .line 59
    :cond_4
    move-object v6, v3

    .line 60
    :goto_4
    const/4 v7, 0x1

    .line 61
    if-eqz v6, :cond_5

    .line 62
    .line 63
    iget-object v6, v6, Lmc/o;->h:Ljava/lang/Integer;

    .line 64
    .line 65
    if-eqz v6, :cond_5

    .line 66
    .line 67
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    add-int/2addr v6, v7

    .line 72
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    goto :goto_5

    .line 77
    :cond_5
    move-object v6, v3

    .line 78
    :goto_5
    instance-of v8, p0, Lmc/F;

    .line 79
    .line 80
    if-eqz v8, :cond_6

    .line 81
    .line 82
    move-object v9, p0

    .line 83
    check-cast v9, Lmc/F;

    .line 84
    .line 85
    goto :goto_6

    .line 86
    :cond_6
    move-object v9, v3

    .line 87
    :goto_6
    if-eqz v9, :cond_a

    .line 88
    .line 89
    iget-object v9, v9, Lmc/F;->h:Ljava/lang/Integer;

    .line 90
    .line 91
    if-nez v9, :cond_7

    .line 92
    .line 93
    goto :goto_7

    .line 94
    :cond_7
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 95
    .line 96
    .line 97
    move-result v10

    .line 98
    if-ne v10, v7, :cond_8

    .line 99
    .line 100
    const v3, 0x7f08067d

    .line 101
    .line 102
    .line 103
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    goto :goto_8

    .line 108
    :cond_8
    :goto_7
    if-nez v9, :cond_9

    .line 109
    .line 110
    goto :goto_8

    .line 111
    :cond_9
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 112
    .line 113
    .line 114
    move-result v9

    .line 115
    const/4 v10, 0x2

    .line 116
    if-ne v9, v10, :cond_a

    .line 117
    .line 118
    const v3, 0x7f08067e

    .line 119
    .line 120
    .line 121
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    :cond_a
    :goto_8
    move v9, v8

    .line 126
    invoke-interface {p0}, Lmc/a;->isExplicit()Z

    .line 127
    .line 128
    .line 129
    move-result v8

    .line 130
    if-eqz v9, :cond_b

    .line 131
    .line 132
    move-object v9, p0

    .line 133
    check-cast v9, Lmc/F;

    .line 134
    .line 135
    iget-object v9, v9, Lmc/F;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 136
    .line 137
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 138
    .line 139
    .line 140
    move-result v9

    .line 141
    const/4 v10, 0x6

    .line 142
    if-ne v9, v10, :cond_b

    .line 143
    .line 144
    :goto_9
    move v9, v7

    .line 145
    goto :goto_a

    .line 146
    :cond_b
    const/4 v7, 0x0

    .line 147
    goto :goto_9

    .line 148
    :goto_a
    invoke-interface {p0}, Lmc/a;->a()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-static {p0}, Lpc/I;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 153
    .line 154
    .line 155
    move-result v10

    .line 156
    move-object v7, v3

    .line 157
    move-object v3, v0

    .line 158
    invoke-direct/range {v1 .. v10}, Lsc/k;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZZI)V

    .line 159
    .line 160
    .line 161
    return-object v1
.end method

.method public static final k(ILjava/util/List;)Ljava/util/ArrayList;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Iterable;

    .line 2
    .line 3
    invoke-static {p1, p0}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Iterable;

    .line 8
    .line 9
    new-instance p1, Ljava/util/ArrayList;

    .line 10
    .line 11
    const/16 v0, 0xa

    .line 12
    .line 13
    invoke-static {p0, v0}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lmc/a;

    .line 35
    .line 36
    invoke-static {v0}, LEi/k0;->j(Lmc/a;)Lsc/k;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    return-object p1
.end method

.method public static l(LJe/K;)Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-virtual {p0}, LJe/K;->f()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-virtual {p0}, LJe/K;->f()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_4

    .line 16
    .line 17
    invoke-virtual {p0, v1}, LJe/K;->d(I)B

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/16 v3, 0x22

    .line 22
    .line 23
    if-eq v2, v3, :cond_3

    .line 24
    .line 25
    const/16 v3, 0x27

    .line 26
    .line 27
    if-eq v2, v3, :cond_2

    .line 28
    .line 29
    const/16 v3, 0x5c

    .line 30
    .line 31
    if-eq v2, v3, :cond_1

    .line 32
    .line 33
    packed-switch v2, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    const/16 v4, 0x20

    .line 37
    .line 38
    if-lt v2, v4, :cond_0

    .line 39
    .line 40
    const/16 v4, 0x7e

    .line 41
    .line 42
    if-gt v2, v4, :cond_0

    .line 43
    .line 44
    int-to-char v2, v2

    .line 45
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    ushr-int/lit8 v3, v2, 0x6

    .line 53
    .line 54
    and-int/lit8 v3, v3, 0x3

    .line 55
    .line 56
    add-int/lit8 v3, v3, 0x30

    .line 57
    .line 58
    int-to-char v3, v3

    .line 59
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    ushr-int/lit8 v3, v2, 0x3

    .line 63
    .line 64
    and-int/lit8 v3, v3, 0x7

    .line 65
    .line 66
    add-int/lit8 v3, v3, 0x30

    .line 67
    .line 68
    int-to-char v3, v3

    .line 69
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    and-int/lit8 v2, v2, 0x7

    .line 73
    .line 74
    add-int/lit8 v2, v2, 0x30

    .line 75
    .line 76
    int-to-char v2, v2

    .line 77
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :pswitch_0
    const-string v2, "\\r"

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :pswitch_1
    const-string v2, "\\f"

    .line 88
    .line 89
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :pswitch_2
    const-string v2, "\\v"

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :pswitch_3
    const-string v2, "\\n"

    .line 100
    .line 101
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :pswitch_4
    const-string v2, "\\t"

    .line 106
    .line 107
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :pswitch_5
    const-string v2, "\\b"

    .line 112
    .line 113
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :pswitch_6
    const-string v2, "\\a"

    .line 118
    .line 119
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_1
    const-string v2, "\\\\"

    .line 124
    .line 125
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_2
    const-string v2, "\\\'"

    .line 130
    .line 131
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_3
    const-string v2, "\\\""

    .line 136
    .line 137
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 141
    .line 142
    goto/16 :goto_0

    .line 143
    .line 144
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0

    .line 149
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static synthetic m(Lcom/google/android/gms/internal/measurement/P2;LRe/M3;)Ljava/util/AbstractMap$SimpleImmutableEntry;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Ljava/util/AbstractMap$SimpleImmutableEntry;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, LEi/k0;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->m()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/X5;->b:Lcom/google/android/gms/internal/measurement/X5;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/X5;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/google/android/gms/internal/measurement/W5;

    .line 30
    .line 31
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/W5;->a()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method
