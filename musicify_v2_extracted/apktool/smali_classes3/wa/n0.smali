.class public final Lwa/n0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(IILU/L;Lz0/n;)V
    .locals 36

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const v3, -0x492ba968

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p3

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v8

    .line 16
    invoke-virtual {v8, v0}, Lz0/q;->e(I)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const/4 v4, 0x2

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    const/4 v3, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v3, v4

    .line 26
    :goto_0
    or-int/2addr v3, v1

    .line 27
    invoke-virtual {v8, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    const/16 v6, 0x20

    .line 32
    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    move v5, v6

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v5, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v3, v5

    .line 40
    and-int/lit8 v5, v3, 0x13

    .line 41
    .line 42
    const/16 v7, 0x12

    .line 43
    .line 44
    if-ne v5, v7, :cond_3

    .line 45
    .line 46
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-nez v5, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_4

    .line 57
    .line 58
    :cond_3
    :goto_2
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 59
    .line 60
    invoke-virtual {v8, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    check-cast v7, Landroid/content/res/Configuration;

    .line 65
    .line 66
    iget v7, v7, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 67
    .line 68
    int-to-float v7, v7

    .line 69
    invoke-static {v7, v8}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    invoke-virtual {v8, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    check-cast v5, Landroid/content/res/Configuration;

    .line 78
    .line 79
    iget v5, v5, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 80
    .line 81
    int-to-float v5, v5

    .line 82
    invoke-static {v5, v8}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    int-to-float v9, v7

    .line 87
    const/high16 v10, 0x40000000    # 2.0f

    .line 88
    .line 89
    div-float v11, v9, v10

    .line 90
    .line 91
    const/high16 v12, 0x41800000    # 16.0f

    .line 92
    .line 93
    div-float/2addr v11, v12

    .line 94
    int-to-float v13, v5

    .line 95
    const/high16 v14, 0x40400000    # 3.0f

    .line 96
    .line 97
    div-float v14, v13, v14

    .line 98
    .line 99
    div-float/2addr v14, v12

    .line 100
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 101
    .line 102
    .line 103
    move-result v11

    .line 104
    move/from16 p3, v10

    .line 105
    .line 106
    int-to-long v10, v11

    .line 107
    invoke-static {v14}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 108
    .line 109
    .line 110
    move-result v15

    .line 111
    move/from16 v16, v12

    .line 112
    .line 113
    move/from16 v17, v13

    .line 114
    .line 115
    int-to-long v12, v15

    .line 116
    shl-long/2addr v10, v6

    .line 117
    const-wide v18, 0xffffffffL

    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    and-long v12, v12, v18

    .line 123
    .line 124
    or-long v23, v10, v12

    .line 125
    .line 126
    const/high16 v10, 0x3fc00000    # 1.5f

    .line 127
    .line 128
    div-float v11, v9, v10

    .line 129
    .line 130
    div-float v11, v11, v16

    .line 131
    .line 132
    sget v12, Lwa/j;->e:F

    .line 133
    .line 134
    invoke-static {v12, v8}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 135
    .line 136
    .line 137
    move-result v12

    .line 138
    int-to-float v12, v12

    .line 139
    div-float v12, v12, v16

    .line 140
    .line 141
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 142
    .line 143
    .line 144
    move-result v11

    .line 145
    move v13, v10

    .line 146
    int-to-long v10, v11

    .line 147
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 148
    .line 149
    .line 150
    move-result v12

    .line 151
    move/from16 v20, v13

    .line 152
    .line 153
    move v15, v14

    .line 154
    int-to-long v13, v12

    .line 155
    shl-long/2addr v10, v6

    .line 156
    and-long v12, v13, v18

    .line 157
    .line 158
    or-long v28, v10, v12

    .line 159
    .line 160
    invoke-static {v15}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 161
    .line 162
    .line 163
    move-result v10

    .line 164
    int-to-long v10, v10

    .line 165
    invoke-static {v15}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 166
    .line 167
    .line 168
    move-result v12

    .line 169
    int-to-long v12, v12

    .line 170
    shl-long/2addr v10, v6

    .line 171
    and-long v12, v12, v18

    .line 172
    .line 173
    or-long v33, v10, v12

    .line 174
    .line 175
    invoke-static {v8, v0}, Lwa/P0;->a(Lz0/n;I)Ljava/util/List;

    .line 176
    .line 177
    .line 178
    move-result-object v10

    .line 179
    move-object v11, v10

    .line 180
    check-cast v11, Ljava/util/Collection;

    .line 181
    .line 182
    if-eqz v11, :cond_b

    .line 183
    .line 184
    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    if-eqz v11, :cond_4

    .line 189
    .line 190
    goto/16 :goto_5

    .line 191
    .line 192
    :cond_4
    div-float v11, v9, v16

    .line 193
    .line 194
    float-to-int v11, v11

    .line 195
    div-float v13, v17, v16

    .line 196
    .line 197
    float-to-int v12, v13

    .line 198
    sget-object v13, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 199
    .line 200
    invoke-static {v11, v12, v13}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 201
    .line 202
    .line 203
    move-result-object v11

    .line 204
    new-instance v12, Landroid/graphics/Canvas;

    .line 205
    .line 206
    invoke-direct {v12, v11}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 207
    .line 208
    .line 209
    const/4 v13, 0x0

    .line 210
    invoke-interface {v10, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v14

    .line 214
    check-cast v14, LV0/y;

    .line 215
    .line 216
    iget-wide v14, v14, LV0/y;->a:J

    .line 217
    .line 218
    invoke-static {v14, v15}, LF3/m;->L(J)I

    .line 219
    .line 220
    .line 221
    move-result v25

    .line 222
    shr-long v14, v28, v6

    .line 223
    .line 224
    long-to-int v14, v14

    .line 225
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 226
    .line 227
    .line 228
    move-result v14

    .line 229
    sub-float/2addr v9, v14

    .line 230
    div-float v26, v9, v16

    .line 231
    .line 232
    const/4 v9, 0x1

    .line 233
    int-to-float v14, v9

    .line 234
    move/from16 v21, v14

    .line 235
    .line 236
    and-long v13, v28, v18

    .line 237
    .line 238
    long-to-int v13, v13

    .line 239
    invoke-static {v13}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 240
    .line 241
    .line 242
    move-result v13

    .line 243
    div-float v13, v13, p3

    .line 244
    .line 245
    mul-float v13, v13, v21

    .line 246
    .line 247
    sub-float v13, v17, v13

    .line 248
    .line 249
    div-float v27, v13, v16

    .line 250
    .line 251
    move-object/from16 v30, v12

    .line 252
    .line 253
    invoke-static/range {v25 .. v30}, Lwa/n0;->c(IFFJLandroid/graphics/Canvas;)V

    .line 254
    .line 255
    .line 256
    invoke-interface {v10, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v4

    .line 260
    check-cast v4, LV0/y;

    .line 261
    .line 262
    iget-wide v12, v4, LV0/y;->a:J

    .line 263
    .line 264
    invoke-static {v12, v13}, LF3/m;->L(J)I

    .line 265
    .line 266
    .line 267
    move-result v4

    .line 268
    shr-long v12, v33, v6

    .line 269
    .line 270
    long-to-int v12, v12

    .line 271
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 272
    .line 273
    .line 274
    move-result v12

    .line 275
    div-float v12, v12, v20

    .line 276
    .line 277
    const/high16 v13, -0x40800000    # -1.0f

    .line 278
    .line 279
    mul-float/2addr v12, v13

    .line 280
    div-float v31, v12, v16

    .line 281
    .line 282
    and-long v12, v33, v18

    .line 283
    .line 284
    long-to-int v12, v12

    .line 285
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 286
    .line 287
    .line 288
    move-result v12

    .line 289
    sub-float v13, v17, v12

    .line 290
    .line 291
    div-float v32, v13, v16

    .line 292
    .line 293
    move-object/from16 v35, v30

    .line 294
    .line 295
    move/from16 v30, v4

    .line 296
    .line 297
    invoke-static/range {v30 .. v35}, Lwa/n0;->c(IFFJLandroid/graphics/Canvas;)V

    .line 298
    .line 299
    .line 300
    move-object/from16 v30, v35

    .line 301
    .line 302
    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v4

    .line 306
    check-cast v4, LV0/y;

    .line 307
    .line 308
    iget-wide v12, v4, LV0/y;->a:J

    .line 309
    .line 310
    invoke-static {v12, v13}, LF3/m;->L(J)I

    .line 311
    .line 312
    .line 313
    move-result v20

    .line 314
    and-long v12, v23, v18

    .line 315
    .line 316
    long-to-int v4, v12

    .line 317
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 318
    .line 319
    .line 320
    move-result v4

    .line 321
    div-float v4, v4, p3

    .line 322
    .line 323
    sub-float v13, v17, v4

    .line 324
    .line 325
    div-float v22, v13, v16

    .line 326
    .line 327
    const/16 v21, 0x0

    .line 328
    .line 329
    move-object/from16 v25, v30

    .line 330
    .line 331
    invoke-static/range {v20 .. v25}, Lwa/n0;->c(IFFJLandroid/graphics/Canvas;)V

    .line 332
    .line 333
    .line 334
    sget-object v4, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 335
    .line 336
    const/16 v10, 0x19

    .line 337
    .line 338
    invoke-static {v4, v11, v10}, Lcom/google/android/renderscript/Toolkit;->a(Lcom/google/android/renderscript/Toolkit;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    invoke-static {v4, v7, v5}, Lcom/google/android/renderscript/Toolkit;->b(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    const v7, -0x703262b1

    .line 347
    .line 348
    .line 349
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v7

    .line 356
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 357
    .line 358
    if-ne v7, v10, :cond_5

    .line 359
    .line 360
    new-instance v7, Lz0/z0;

    .line 361
    .line 362
    move/from16 v11, v17

    .line 363
    .line 364
    invoke-direct {v7, v11}, Lz0/z0;-><init>(F)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v8, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 368
    .line 369
    .line 370
    :cond_5
    check-cast v7, Lz0/q0;

    .line 371
    .line 372
    const/4 v15, 0x0

    .line 373
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 374
    .line 375
    .line 376
    const v11, -0x7032511c

    .line 377
    .line 378
    .line 379
    invoke-virtual {v8, v11}, Lz0/q;->P(I)V

    .line 380
    .line 381
    .line 382
    and-int/lit8 v3, v3, 0x70

    .line 383
    .line 384
    if-ne v3, v6, :cond_6

    .line 385
    .line 386
    goto :goto_3

    .line 387
    :cond_6
    const/4 v9, 0x0

    .line 388
    :goto_3
    invoke-virtual {v8, v5}, Lz0/q;->e(I)Z

    .line 389
    .line 390
    .line 391
    move-result v3

    .line 392
    or-int/2addr v3, v9

    .line 393
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v6

    .line 397
    if-nez v3, :cond_7

    .line 398
    .line 399
    if-ne v6, v10, :cond_8

    .line 400
    .line 401
    :cond_7
    new-instance v6, Lwa/n0$a;

    .line 402
    .line 403
    const/4 v3, 0x0

    .line 404
    invoke-direct {v6, v2, v5, v7, v3}, Lwa/n0$a;-><init>(LU/L;ILz0/q0;Lkotlin/coroutines/Continuation;)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v8, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    :cond_8
    check-cast v6, Loi/p;

    .line 411
    .line 412
    const/4 v15, 0x0

    .line 413
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 414
    .line 415
    .line 416
    invoke-static {v2, v6, v8}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 417
    .line 418
    .line 419
    sget-object v3, LRb/n;->b:Lz0/E1;

    .line 420
    .line 421
    invoke-virtual {v8, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v3

    .line 425
    check-cast v3, Lmh/w;

    .line 426
    .line 427
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 428
    .line 429
    if-eqz v3, :cond_9

    .line 430
    .line 431
    const/4 v6, 0x6

    .line 432
    const/4 v9, 0x0

    .line 433
    invoke-static {v5, v3, v9, v6}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 434
    .line 435
    .line 436
    move-result-object v5

    .line 437
    :cond_9
    const v3, -0x7031b303

    .line 438
    .line 439
    .line 440
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 441
    .line 442
    .line 443
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v3

    .line 447
    if-ne v3, v10, :cond_a

    .line 448
    .line 449
    new-instance v3, LVb/A0;

    .line 450
    .line 451
    const/4 v6, 0x7

    .line 452
    invoke-direct {v3, v7, v6}, LVb/A0;-><init>(Ljava/lang/Object;I)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v8, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 456
    .line 457
    .line 458
    :cond_a
    check-cast v3, Loi/l;

    .line 459
    .line 460
    const/4 v15, 0x0

    .line 461
    invoke-virtual {v8, v15}, Lz0/q;->Y(Z)V

    .line 462
    .line 463
    .line 464
    invoke-static {v5, v3}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 465
    .line 466
    .line 467
    move-result-object v6

    .line 468
    new-instance v3, LV0/g;

    .line 469
    .line 470
    invoke-direct {v3, v4}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 471
    .line 472
    .line 473
    sget-object v7, Lm1/k$a;->g:Lm1/k$a$b;

    .line 474
    .line 475
    const/16 v10, 0xe8

    .line 476
    .line 477
    const/4 v5, 0x0

    .line 478
    const/16 v9, 0x6030

    .line 479
    .line 480
    move-object v4, v3

    .line 481
    invoke-static/range {v4 .. v10}, LK/A0;->c(LV0/O;Ljava/lang/String;LO0/i;Lm1/k;Lz0/n;II)V

    .line 482
    .line 483
    .line 484
    :goto_4
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 485
    .line 486
    .line 487
    move-result-object v3

    .line 488
    if-eqz v3, :cond_c

    .line 489
    .line 490
    new-instance v4, Lwa/k0;

    .line 491
    .line 492
    invoke-direct {v4, v0, v2, v1}, Lwa/k0;-><init>(ILU/L;I)V

    .line 493
    .line 494
    .line 495
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 496
    .line 497
    return-void

    .line 498
    :cond_b
    :goto_5
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 499
    .line 500
    .line 501
    move-result-object v3

    .line 502
    if-eqz v3, :cond_c

    .line 503
    .line 504
    new-instance v4, Lwa/j0;

    .line 505
    .line 506
    invoke-direct {v4, v0, v2, v1}, Lwa/j0;-><init>(ILU/L;I)V

    .line 507
    .line 508
    .line 509
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 510
    .line 511
    :cond_c
    return-void
.end method

.method public static final b(ILoi/a;Loi/a;Lz0/n;I)V
    .locals 35
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    const-string v4, "alpha"

    .line 10
    .line 11
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v4, "translateY"

    .line 15
    .line 16
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const v4, 0x49a93d99

    .line 20
    .line 21
    .line 22
    move-object/from16 v5, p3

    .line 23
    .line 24
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v9

    .line 28
    invoke-virtual {v9, v0}, Lz0/q;->e(I)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    const/4 v5, 0x2

    .line 33
    if-eqz v4, :cond_0

    .line 34
    .line 35
    const/4 v4, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v4, v5

    .line 38
    :goto_0
    or-int/2addr v4, v3

    .line 39
    and-int/lit16 v4, v4, 0x93

    .line 40
    .line 41
    const/16 v6, 0x92

    .line 42
    .line 43
    if-ne v4, v6, :cond_2

    .line 44
    .line 45
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_2

    .line 56
    .line 57
    :cond_2
    :goto_1
    sget-object v4, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 58
    .line 59
    invoke-virtual {v9, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    check-cast v6, Landroid/content/res/Configuration;

    .line 64
    .line 65
    iget v6, v6, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 66
    .line 67
    int-to-float v6, v6

    .line 68
    invoke-static {v6, v9}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    invoke-virtual {v9, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    check-cast v4, Landroid/content/res/Configuration;

    .line 77
    .line 78
    iget v4, v4, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 79
    .line 80
    int-to-float v4, v4

    .line 81
    invoke-static {v4, v9}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    int-to-float v7, v6

    .line 86
    const/high16 v8, 0x40000000    # 2.0f

    .line 87
    .line 88
    div-float v10, v7, v8

    .line 89
    .line 90
    const/high16 v11, 0x41800000    # 16.0f

    .line 91
    .line 92
    div-float/2addr v10, v11

    .line 93
    sget v12, Lwa/j;->a:F

    .line 94
    .line 95
    invoke-static {v12, v9}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 96
    .line 97
    .line 98
    move-result v12

    .line 99
    int-to-float v12, v12

    .line 100
    div-float/2addr v12, v11

    .line 101
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 102
    .line 103
    .line 104
    move-result v10

    .line 105
    int-to-long v13, v10

    .line 106
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 107
    .line 108
    .line 109
    move-result v10

    .line 110
    move/from16 p3, v11

    .line 111
    .line 112
    int-to-long v11, v10

    .line 113
    const/16 v10, 0x20

    .line 114
    .line 115
    shl-long/2addr v13, v10

    .line 116
    const-wide v15, 0xffffffffL

    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    and-long/2addr v11, v15

    .line 122
    or-long v20, v13, v11

    .line 123
    .line 124
    sget v11, Lwa/j;->c:F

    .line 125
    .line 126
    invoke-static {v11, v9}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 127
    .line 128
    .line 129
    move-result v12

    .line 130
    int-to-float v12, v12

    .line 131
    div-float v12, v12, p3

    .line 132
    .line 133
    int-to-float v13, v4

    .line 134
    const/high16 v14, 0x40200000    # 2.5f

    .line 135
    .line 136
    div-float v17, v13, v14

    .line 137
    .line 138
    div-float v17, v17, p3

    .line 139
    .line 140
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 141
    .line 142
    .line 143
    move-result v12

    .line 144
    move/from16 v18, v10

    .line 145
    .line 146
    move/from16 v19, v11

    .line 147
    .line 148
    int-to-long v10, v12

    .line 149
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 150
    .line 151
    .line 152
    move-result v12

    .line 153
    move-wide/from16 v22, v15

    .line 154
    .line 155
    move/from16 v16, v14

    .line 156
    .line 157
    int-to-long v14, v12

    .line 158
    shl-long v10, v10, v18

    .line 159
    .line 160
    and-long v14, v14, v22

    .line 161
    .line 162
    or-long v27, v10, v14

    .line 163
    .line 164
    const/high16 v10, 0x3fc00000    # 1.5f

    .line 165
    .line 166
    div-float v11, v7, v10

    .line 167
    .line 168
    div-float v11, v11, p3

    .line 169
    .line 170
    sget v12, Lwa/j;->d:F

    .line 171
    .line 172
    invoke-static {v12, v9}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 173
    .line 174
    .line 175
    move-result v12

    .line 176
    int-to-float v12, v12

    .line 177
    div-float v12, v12, p3

    .line 178
    .line 179
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 180
    .line 181
    .line 182
    move-result v11

    .line 183
    int-to-long v14, v11

    .line 184
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    int-to-long v11, v11

    .line 189
    shl-long v14, v14, v18

    .line 190
    .line 191
    and-long v11, v11, v22

    .line 192
    .line 193
    or-long v32, v14, v11

    .line 194
    .line 195
    invoke-static {v9, v0}, Lwa/P0;->a(Lz0/n;I)Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object v11

    .line 199
    move-object v12, v11

    .line 200
    check-cast v12, Ljava/util/Collection;

    .line 201
    .line 202
    if-eqz v12, :cond_6

    .line 203
    .line 204
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    .line 205
    .line 206
    .line 207
    move-result v12

    .line 208
    if-eqz v12, :cond_3

    .line 209
    .line 210
    goto/16 :goto_3

    .line 211
    .line 212
    :cond_3
    div-float v12, v7, p3

    .line 213
    .line 214
    float-to-int v12, v12

    .line 215
    div-float v13, v13, p3

    .line 216
    .line 217
    float-to-int v13, v13

    .line 218
    sget-object v14, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 219
    .line 220
    invoke-static {v12, v13, v14}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 221
    .line 222
    .line 223
    move-result-object v12

    .line 224
    new-instance v13, Landroid/graphics/Canvas;

    .line 225
    .line 226
    invoke-direct {v13, v12}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 227
    .line 228
    .line 229
    const/4 v14, 0x0

    .line 230
    invoke-interface {v11, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v15

    .line 234
    check-cast v15, LV0/y;

    .line 235
    .line 236
    iget-wide v14, v15, LV0/y;->a:J

    .line 237
    .line 238
    invoke-static {v14, v15}, LF3/m;->L(J)I

    .line 239
    .line 240
    .line 241
    move-result v24

    .line 242
    div-float v14, v19, v16

    .line 243
    .line 244
    invoke-static {v14, v9}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 245
    .line 246
    .line 247
    move-result v14

    .line 248
    sub-int v14, v6, v14

    .line 249
    .line 250
    int-to-float v14, v14

    .line 251
    div-float v25, v14, p3

    .line 252
    .line 253
    const/16 v26, 0x0

    .line 254
    .line 255
    move-object/from16 v29, v13

    .line 256
    .line 257
    invoke-static/range {v24 .. v29}, Lwa/n0;->c(IFFJLandroid/graphics/Canvas;)V

    .line 258
    .line 259
    .line 260
    invoke-interface {v11, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    check-cast v5, LV0/y;

    .line 265
    .line 266
    iget-wide v13, v5, LV0/y;->a:J

    .line 267
    .line 268
    invoke-static {v13, v14}, LF3/m;->L(J)I

    .line 269
    .line 270
    .line 271
    move-result v5

    .line 272
    shr-long v13, v32, v18

    .line 273
    .line 274
    long-to-int v13, v13

    .line 275
    invoke-static {v13}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 276
    .line 277
    .line 278
    move-result v13

    .line 279
    sub-float v13, v7, v13

    .line 280
    .line 281
    div-float v30, v13, p3

    .line 282
    .line 283
    const/4 v13, -0x1

    .line 284
    int-to-float v13, v13

    .line 285
    and-long v14, v32, v22

    .line 286
    .line 287
    long-to-int v14, v14

    .line 288
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 289
    .line 290
    .line 291
    move-result v14

    .line 292
    div-float/2addr v14, v8

    .line 293
    mul-float/2addr v14, v13

    .line 294
    div-float v31, v14, p3

    .line 295
    .line 296
    move-object/from16 v34, v29

    .line 297
    .line 298
    move/from16 v29, v5

    .line 299
    .line 300
    invoke-static/range {v29 .. v34}, Lwa/n0;->c(IFFJLandroid/graphics/Canvas;)V

    .line 301
    .line 302
    .line 303
    move-object/from16 v29, v34

    .line 304
    .line 305
    const/4 v5, 0x1

    .line 306
    invoke-interface {v11, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    check-cast v5, LV0/y;

    .line 311
    .line 312
    iget-wide v13, v5, LV0/y;->a:J

    .line 313
    .line 314
    invoke-static {v13, v14}, LF3/m;->L(J)I

    .line 315
    .line 316
    .line 317
    move-result v17

    .line 318
    shr-long v13, v20, v18

    .line 319
    .line 320
    long-to-int v5, v13

    .line 321
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 322
    .line 323
    .line 324
    move-result v5

    .line 325
    div-float/2addr v5, v10

    .line 326
    sub-float/2addr v7, v5

    .line 327
    div-float v18, v7, p3

    .line 328
    .line 329
    sget v5, Lwa/j;->b:F

    .line 330
    .line 331
    invoke-static {v5, v9}, Lcom/apple/android/music/utils/ExtensionsKt;->f(FLz0/n;)I

    .line 332
    .line 333
    .line 334
    move-result v5

    .line 335
    int-to-float v5, v5

    .line 336
    div-float v19, v5, p3

    .line 337
    .line 338
    move-object/from16 v22, v29

    .line 339
    .line 340
    invoke-static/range {v17 .. v22}, Lwa/n0;->c(IFFJLandroid/graphics/Canvas;)V

    .line 341
    .line 342
    .line 343
    sget-object v5, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 344
    .line 345
    const/16 v7, 0x19

    .line 346
    .line 347
    invoke-static {v5, v12, v7}, Lcom/google/android/renderscript/Toolkit;->a(Lcom/google/android/renderscript/Toolkit;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 348
    .line 349
    .line 350
    move-result-object v5

    .line 351
    invoke-static {v5, v6, v4}, Lcom/google/android/renderscript/Toolkit;->b(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 352
    .line 353
    .line 354
    move-result-object v4

    .line 355
    sget-object v5, LRb/n;->b:Lz0/E1;

    .line 356
    .line 357
    invoke-virtual {v9, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v5

    .line 361
    check-cast v5, Lmh/w;

    .line 362
    .line 363
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 364
    .line 365
    if-eqz v5, :cond_4

    .line 366
    .line 367
    const/4 v7, 0x6

    .line 368
    const/4 v8, 0x0

    .line 369
    invoke-static {v6, v5, v8, v7}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 370
    .line 371
    .line 372
    move-result-object v6

    .line 373
    :cond_4
    const v5, 0x5ade21c2

    .line 374
    .line 375
    .line 376
    invoke-virtual {v9, v5}, Lz0/q;->P(I)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v5

    .line 383
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 384
    .line 385
    if-ne v5, v7, :cond_5

    .line 386
    .line 387
    new-instance v5, LSa/P;

    .line 388
    .line 389
    const/4 v7, 0x5

    .line 390
    invoke-direct {v5, v1, v7, v2}, LSa/P;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v9, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 394
    .line 395
    .line 396
    :cond_5
    check-cast v5, Loi/l;

    .line 397
    .line 398
    const/4 v7, 0x0

    .line 399
    invoke-virtual {v9, v7}, Lz0/q;->Y(Z)V

    .line 400
    .line 401
    .line 402
    invoke-static {v6, v5}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 403
    .line 404
    .line 405
    move-result-object v7

    .line 406
    new-instance v5, LV0/g;

    .line 407
    .line 408
    invoke-direct {v5, v4}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 409
    .line 410
    .line 411
    sget-object v8, Lm1/k$a;->g:Lm1/k$a$b;

    .line 412
    .line 413
    const/16 v11, 0xe8

    .line 414
    .line 415
    const/4 v6, 0x0

    .line 416
    const/16 v10, 0x6030

    .line 417
    .line 418
    invoke-static/range {v5 .. v11}, LK/A0;->c(LV0/O;Ljava/lang/String;LO0/i;Lm1/k;Lz0/n;II)V

    .line 419
    .line 420
    .line 421
    :goto_2
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 422
    .line 423
    .line 424
    move-result-object v4

    .line 425
    if-eqz v4, :cond_7

    .line 426
    .line 427
    new-instance v5, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;

    .line 428
    .line 429
    invoke-direct {v5, v0, v1, v2, v3}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;-><init>(ILoi/a;Loi/a;I)V

    .line 430
    .line 431
    .line 432
    iput-object v5, v4, Lz0/S0;->d:Loi/p;

    .line 433
    .line 434
    return-void

    .line 435
    :cond_6
    :goto_3
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 436
    .line 437
    .line 438
    move-result-object v4

    .line 439
    if-eqz v4, :cond_7

    .line 440
    .line 441
    new-instance v5, Lwa/l0;

    .line 442
    .line 443
    invoke-direct {v5, v0, v1, v2, v3}, Lwa/l0;-><init>(ILoi/a;Loi/a;I)V

    .line 444
    .line 445
    .line 446
    iput-object v5, v4, Lz0/S0;->d:Loi/p;

    .line 447
    .line 448
    :cond_7
    return-void
.end method

.method public static final c(IFFJLandroid/graphics/Canvas;)V
    .locals 4

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Landroid/graphics/Paint;->setColor(I)V

    .line 12
    .line 13
    .line 14
    new-instance p0, Landroid/graphics/RectF;

    .line 15
    .line 16
    const/16 v1, 0x20

    .line 17
    .line 18
    shr-long v1, p3, v1

    .line 19
    .line 20
    long-to-int v1, v1

    .line 21
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    add-float/2addr v1, p1

    .line 26
    const-wide v2, 0xffffffffL

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    and-long/2addr p3, v2

    .line 32
    long-to-int p3, p3

    .line 33
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    .line 35
    .line 36
    move-result p3

    .line 37
    add-float/2addr p3, p2

    .line 38
    invoke-direct {p0, p1, p2, v1, p3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p5, p0, v0}, Landroid/graphics/Canvas;->drawOval(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method
