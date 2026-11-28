.class public final LVb/h;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;Ljava/lang/String;Ljava/lang/String;LSb/i5;Lmh/w;Loi/l;LG5/f;Lz0/n;I)V
    .locals 35

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move/from16 v9, p9

    .line 4
    .line 5
    const v0, 0x1b2c0439

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p8

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    and-int/lit8 v0, v9, 0x6

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    move-object/from16 v0, p0

    .line 20
    .line 21
    invoke-virtual {v7, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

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
    move v3, v1

    .line 30
    :goto_0
    or-int/2addr v3, v9

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-object/from16 v0, p0

    .line 33
    .line 34
    move v3, v9

    .line 35
    :goto_1
    and-int/lit8 v4, v9, 0x30

    .line 36
    .line 37
    if-nez v4, :cond_3

    .line 38
    .line 39
    invoke-virtual {v7, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    const/16 v4, 0x20

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v4, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr v3, v4

    .line 51
    :cond_3
    or-int/lit16 v3, v3, 0x180

    .line 52
    .line 53
    and-int/lit16 v4, v9, 0xc00

    .line 54
    .line 55
    if-nez v4, :cond_5

    .line 56
    .line 57
    move-object/from16 v4, p2

    .line 58
    .line 59
    invoke-virtual {v7, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-eqz v5, :cond_4

    .line 64
    .line 65
    const/16 v5, 0x800

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    const/16 v5, 0x400

    .line 69
    .line 70
    :goto_3
    or-int/2addr v3, v5

    .line 71
    goto :goto_4

    .line 72
    :cond_5
    move-object/from16 v4, p2

    .line 73
    .line 74
    :goto_4
    and-int/lit16 v5, v9, 0x6000

    .line 75
    .line 76
    if-nez v5, :cond_7

    .line 77
    .line 78
    move-object/from16 v5, p3

    .line 79
    .line 80
    invoke-virtual {v7, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_6

    .line 85
    .line 86
    const/16 v6, 0x4000

    .line 87
    .line 88
    goto :goto_5

    .line 89
    :cond_6
    const/16 v6, 0x2000

    .line 90
    .line 91
    :goto_5
    or-int/2addr v3, v6

    .line 92
    goto :goto_6

    .line 93
    :cond_7
    move-object/from16 v5, p3

    .line 94
    .line 95
    :goto_6
    const/high16 v6, 0x30000

    .line 96
    .line 97
    and-int/2addr v6, v9

    .line 98
    if-nez v6, :cond_9

    .line 99
    .line 100
    move-object/from16 v6, p4

    .line 101
    .line 102
    invoke-virtual {v7, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    if-eqz v8, :cond_8

    .line 107
    .line 108
    const/high16 v8, 0x20000

    .line 109
    .line 110
    goto :goto_7

    .line 111
    :cond_8
    const/high16 v8, 0x10000

    .line 112
    .line 113
    :goto_7
    or-int/2addr v3, v8

    .line 114
    goto :goto_8

    .line 115
    :cond_9
    move-object/from16 v6, p4

    .line 116
    .line 117
    :goto_8
    const/high16 v8, 0x180000

    .line 118
    .line 119
    and-int/2addr v8, v9

    .line 120
    move-object/from16 v10, p5

    .line 121
    .line 122
    if-nez v8, :cond_b

    .line 123
    .line 124
    invoke-virtual {v7, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    if-eqz v8, :cond_a

    .line 129
    .line 130
    const/high16 v8, 0x100000

    .line 131
    .line 132
    goto :goto_9

    .line 133
    :cond_a
    const/high16 v8, 0x80000

    .line 134
    .line 135
    :goto_9
    or-int/2addr v3, v8

    .line 136
    :cond_b
    const/high16 v8, 0xc00000

    .line 137
    .line 138
    and-int/2addr v8, v9

    .line 139
    if-nez v8, :cond_d

    .line 140
    .line 141
    move-object/from16 v8, p6

    .line 142
    .line 143
    invoke-virtual {v7, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v11

    .line 147
    if-eqz v11, :cond_c

    .line 148
    .line 149
    const/high16 v11, 0x800000

    .line 150
    .line 151
    goto :goto_a

    .line 152
    :cond_c
    const/high16 v11, 0x400000

    .line 153
    .line 154
    :goto_a
    or-int/2addr v3, v11

    .line 155
    goto :goto_b

    .line 156
    :cond_d
    move-object/from16 v8, p6

    .line 157
    .line 158
    :goto_b
    const/high16 v11, 0x6000000

    .line 159
    .line 160
    and-int/2addr v11, v9

    .line 161
    if-nez v11, :cond_f

    .line 162
    .line 163
    move-object/from16 v11, p7

    .line 164
    .line 165
    invoke-virtual {v7, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v12

    .line 169
    if-eqz v12, :cond_e

    .line 170
    .line 171
    const/high16 v12, 0x4000000

    .line 172
    .line 173
    goto :goto_c

    .line 174
    :cond_e
    const/high16 v12, 0x2000000

    .line 175
    .line 176
    :goto_c
    or-int/2addr v3, v12

    .line 177
    goto :goto_d

    .line 178
    :cond_f
    move-object/from16 v11, p7

    .line 179
    .line 180
    :goto_d
    const v12, 0x2492493

    .line 181
    .line 182
    .line 183
    and-int/2addr v3, v12

    .line 184
    const v12, 0x2492492

    .line 185
    .line 186
    .line 187
    if-ne v3, v12, :cond_11

    .line 188
    .line 189
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    if-nez v3, :cond_10

    .line 194
    .line 195
    goto :goto_e

    .line 196
    :cond_10
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 197
    .line 198
    .line 199
    move-object v0, v2

    .line 200
    goto/16 :goto_13

    .line 201
    .line 202
    :cond_11
    :goto_e
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 203
    .line 204
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v23

    .line 208
    if-nez v23, :cond_12

    .line 209
    .line 210
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 211
    .line 212
    .line 213
    move-result-object v12

    .line 214
    if-eqz v12, :cond_1a

    .line 215
    .line 216
    new-instance v0, LVb/d;

    .line 217
    .line 218
    move-object/from16 v1, p0

    .line 219
    .line 220
    move-object v3, v4

    .line 221
    move-object v4, v5

    .line 222
    move-object v5, v6

    .line 223
    move-object v7, v8

    .line 224
    move-object v6, v10

    .line 225
    move-object v8, v11

    .line 226
    invoke-direct/range {v0 .. v9}, LVb/d;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;Ljava/lang/String;Ljava/lang/String;LSb/i5;Lmh/w;Loi/l;LG5/f;I)V

    .line 227
    .line 228
    .line 229
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 230
    .line 231
    return-void

    .line 232
    :cond_12
    move-object v0, v2

    .line 233
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v13

    .line 237
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 238
    .line 239
    .line 240
    move-result v12

    .line 241
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isVideo()Z

    .line 242
    .line 243
    .line 244
    move-result v15

    .line 245
    const/4 v2, 0x0

    .line 246
    cmpl-float v4, v12, v2

    .line 247
    .line 248
    const/high16 v5, 0x3f800000    # 1.0f

    .line 249
    .line 250
    const/4 v6, 0x1

    .line 251
    const/4 v8, 0x0

    .line 252
    if-lez v4, :cond_13

    .line 253
    .line 254
    sub-float v4, v12, v5

    .line 255
    .line 256
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 257
    .line 258
    .line 259
    move-result v4

    .line 260
    const v9, 0x3c23d70a    # 0.01f

    .line 261
    .line 262
    .line 263
    cmpl-float v4, v4, v9

    .line 264
    .line 265
    if-lez v4, :cond_13

    .line 266
    .line 267
    move v11, v6

    .line 268
    goto :goto_f

    .line 269
    :cond_13
    move v11, v8

    .line 270
    :goto_f
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 271
    .line 272
    .line 273
    move-result v24

    .line 274
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 275
    .line 276
    .line 277
    move-result v25

    .line 278
    invoke-static/range {p0 .. p0}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 279
    .line 280
    .line 281
    move-result v16

    .line 282
    invoke-static {v7}, LRb/I;->d(Lz0/n;)Z

    .line 283
    .line 284
    .line 285
    move-result v18

    .line 286
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    if-eqz v4, :cond_14

    .line 291
    .line 292
    invoke-static {v4}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 293
    .line 294
    .line 295
    move-result v4

    .line 296
    invoke-static {v4}, LF3/m;->c(I)J

    .line 297
    .line 298
    .line 299
    move-result-wide v9

    .line 300
    new-instance v4, LV0/y;

    .line 301
    .line 302
    invoke-direct {v4, v9, v10}, LV0/y;-><init>(J)V

    .line 303
    .line 304
    .line 305
    :goto_10
    move-object v14, v4

    .line 306
    goto :goto_11

    .line 307
    :cond_14
    const/4 v4, 0x0

    .line 308
    goto :goto_10

    .line 309
    :goto_11
    invoke-static {v0, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    sget v5, LVb/i;->a:F

    .line 314
    .line 315
    invoke-static {v4, v2, v5, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 316
    .line 317
    .line 318
    move-result-object v4

    .line 319
    sget-object v5, LRb/n;->c:Lz0/E1;

    .line 320
    .line 321
    invoke-virtual {v7, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v5

    .line 325
    check-cast v5, Lbc/l;

    .line 326
    .line 327
    iget v5, v5, Lbc/l;->b:F

    .line 328
    .line 329
    invoke-static {v4, v5, v2, v1}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    sget-object v2, LS/e;->a:LS/e$k;

    .line 334
    .line 335
    sget-object v4, LO0/c$a;->j:LO0/e$b;

    .line 336
    .line 337
    invoke-static {v2, v4, v7, v8}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    iget-wide v4, v7, Lz0/q;->T:J

    .line 342
    .line 343
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 344
    .line 345
    .line 346
    move-result v4

    .line 347
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 348
    .line 349
    .line 350
    move-result-object v5

    .line 351
    invoke-static {v1, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 352
    .line 353
    .line 354
    move-result-object v1

    .line 355
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 356
    .line 357
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 358
    .line 359
    .line 360
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 361
    .line 362
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 363
    .line 364
    .line 365
    iget-boolean v10, v7, Lz0/q;->S:Z

    .line 366
    .line 367
    if-eqz v10, :cond_15

    .line 368
    .line 369
    invoke-virtual {v7, v9}, Lz0/q;->H(Loi/a;)V

    .line 370
    .line 371
    .line 372
    goto :goto_12

    .line 373
    :cond_15
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 374
    .line 375
    .line 376
    :goto_12
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 377
    .line 378
    invoke-static {v2, v9, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 379
    .line 380
    .line 381
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 382
    .line 383
    invoke-static {v5, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 384
    .line 385
    .line 386
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 391
    .line 392
    invoke-static {v7, v2, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 393
    .line 394
    .line 395
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 396
    .line 397
    invoke-static {v7, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 398
    .line 399
    .line 400
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 401
    .line 402
    invoke-static {v1, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 403
    .line 404
    .line 405
    sget-object v1, LRb/n;->f:Lz0/E1;

    .line 406
    .line 407
    invoke-virtual {v7, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v1

    .line 411
    check-cast v1, Lbc/f;

    .line 412
    .line 413
    iget-object v9, v1, Lbc/f;->j:La0/g;

    .line 414
    .line 415
    sget-wide v1, LV0/y;->b:J

    .line 416
    .line 417
    invoke-static {v1, v2, v7, v8}, LRb/a;->a(JLz0/n;I)J

    .line 418
    .line 419
    .line 420
    move-result-wide v1

    .line 421
    const v4, 0x76f8c254

    .line 422
    .line 423
    .line 424
    invoke-virtual {v7, v4}, Lz0/q;->P(I)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v7, v1, v2}, Lz0/q;->f(J)Z

    .line 428
    .line 429
    .line 430
    move-result v4

    .line 431
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object v5

    .line 435
    if-nez v4, :cond_16

    .line 436
    .line 437
    if-ne v5, v3, :cond_17

    .line 438
    .line 439
    :cond_16
    sget-wide v4, LV0/y;->e:J

    .line 440
    .line 441
    const v10, 0x3d23d70a    # 0.04f

    .line 442
    .line 443
    .line 444
    invoke-static {v4, v5, v10}, LV0/y;->b(JF)J

    .line 445
    .line 446
    .line 447
    move-result-wide v4

    .line 448
    invoke-static {v4, v5, v1, v2}, LF3/m;->A(JJ)J

    .line 449
    .line 450
    .line 451
    move-result-wide v1

    .line 452
    invoke-static {v1, v2}, LF3/m;->L(J)I

    .line 453
    .line 454
    .line 455
    move-result v1

    .line 456
    sget-object v2, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 457
    .line 458
    const/4 v2, 0x3

    .line 459
    new-array v2, v2, [F

    .line 460
    .line 461
    invoke-static {v1, v2}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 462
    .line 463
    .line 464
    aget v1, v2, v6

    .line 465
    .line 466
    const v4, 0x3ecccccd    # 0.4f

    .line 467
    .line 468
    .line 469
    mul-float/2addr v1, v4

    .line 470
    aput v1, v2, v6

    .line 471
    .line 472
    invoke-static {v2}, Landroid/graphics/Color;->HSVToColor([F)I

    .line 473
    .line 474
    .line 475
    move-result v1

    .line 476
    invoke-static {v1}, LF3/m;->c(I)J

    .line 477
    .line 478
    .line 479
    move-result-wide v1

    .line 480
    new-instance v5, LV0/y;

    .line 481
    .line 482
    invoke-direct {v5, v1, v2}, LV0/y;-><init>(J)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v7, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 486
    .line 487
    .line 488
    :cond_17
    check-cast v5, LV0/y;

    .line 489
    .line 490
    iget-wide v1, v5, LV0/y;->a:J

    .line 491
    .line 492
    invoke-virtual {v7, v8}, Lz0/q;->Y(Z)V

    .line 493
    .line 494
    .line 495
    const v4, 0x76f8f246

    .line 496
    .line 497
    .line 498
    invoke-virtual {v7, v4}, Lz0/q;->P(I)V

    .line 499
    .line 500
    .line 501
    invoke-virtual {v7, v1, v2}, Lz0/q;->f(J)Z

    .line 502
    .line 503
    .line 504
    move-result v4

    .line 505
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v5

    .line 509
    if-nez v4, :cond_18

    .line 510
    .line 511
    if-ne v5, v3, :cond_19

    .line 512
    .line 513
    :cond_18
    new-instance v26, Lw0/N;

    .line 514
    .line 515
    sget-wide v29, LV0/y;->i:J

    .line 516
    .line 517
    move-wide/from16 v31, v1

    .line 518
    .line 519
    move-wide/from16 v33, v29

    .line 520
    .line 521
    move-wide/from16 v27, v1

    .line 522
    .line 523
    invoke-direct/range {v26 .. v34}, Lw0/N;-><init>(JJJJ)V

    .line 524
    .line 525
    .line 526
    move-object/from16 v5, v26

    .line 527
    .line 528
    invoke-virtual {v7, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 529
    .line 530
    .line 531
    :cond_19
    move-object v3, v5

    .line 532
    check-cast v3, Lw0/N;

    .line 533
    .line 534
    invoke-virtual {v7, v8}, Lz0/q;->Y(Z)V

    .line 535
    .line 536
    .line 537
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 538
    .line 539
    sget v2, LVb/i;->b:F

    .line 540
    .line 541
    invoke-static {v1, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 542
    .line 543
    .line 544
    move-result-object v1

    .line 545
    sget v2, LVb/i;->d:F

    .line 546
    .line 547
    sget-wide v4, LVb/i;->e:J

    .line 548
    .line 549
    invoke-static {v2, v4, v5, v1, v9}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 550
    .line 551
    .line 552
    move-result-object v1

    .line 553
    new-instance v8, LVb/g;

    .line 554
    .line 555
    move-object/from16 v20, p0

    .line 556
    .line 557
    move-object/from16 v22, p2

    .line 558
    .line 559
    move-object/from16 v26, p3

    .line 560
    .line 561
    move-object/from16 v17, p4

    .line 562
    .line 563
    move-object/from16 v10, p5

    .line 564
    .line 565
    move-object/from16 v19, p6

    .line 566
    .line 567
    move-object/from16 v21, p7

    .line 568
    .line 569
    invoke-direct/range {v8 .. v26}, LVb/g;-><init>(La0/g;Lmh/w;ZFLjava/lang/String;LV0/y;ZILSb/i5;ZLoi/l;Lcom/apple/android/music/mediaapi/models/MediaEntity;LG5/f;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V

    .line 570
    .line 571
    .line 572
    const v2, 0x2477e8f

    .line 573
    .line 574
    .line 575
    invoke-static {v2, v6, v8, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 576
    .line 577
    .line 578
    move-result-object v2

    .line 579
    const/4 v4, 0x0

    .line 580
    const/4 v5, 0x0

    .line 581
    const/high16 v8, 0x30000

    .line 582
    .line 583
    move v10, v6

    .line 584
    move-object v6, v2

    .line 585
    move-object v2, v9

    .line 586
    const/16 v9, 0x18

    .line 587
    .line 588
    invoke-static/range {v1 .. v9}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 589
    .line 590
    .line 591
    invoke-virtual {v7, v10}, Lz0/q;->Y(Z)V

    .line 592
    .line 593
    .line 594
    :goto_13
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 595
    .line 596
    .line 597
    move-result-object v10

    .line 598
    if-eqz v10, :cond_1a

    .line 599
    .line 600
    new-instance v0, LVb/e;

    .line 601
    .line 602
    move-object/from16 v1, p0

    .line 603
    .line 604
    move-object/from16 v2, p1

    .line 605
    .line 606
    move-object/from16 v3, p2

    .line 607
    .line 608
    move-object/from16 v4, p3

    .line 609
    .line 610
    move-object/from16 v5, p4

    .line 611
    .line 612
    move-object/from16 v6, p5

    .line 613
    .line 614
    move-object/from16 v7, p6

    .line 615
    .line 616
    move-object/from16 v8, p7

    .line 617
    .line 618
    move/from16 v9, p9

    .line 619
    .line 620
    invoke-direct/range {v0 .. v9}, LVb/e;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;Ljava/lang/String;Ljava/lang/String;LSb/i5;Lmh/w;Loi/l;LG5/f;I)V

    .line 621
    .line 622
    .line 623
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 624
    .line 625
    :cond_1a
    return-void
.end method
