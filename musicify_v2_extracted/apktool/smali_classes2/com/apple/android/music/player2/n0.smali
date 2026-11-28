.class public final Lcom/apple/android/music/player2/n0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ZJJLz0/n;I)V
    .locals 19

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move/from16 v6, p6

    .line 4
    .line 5
    const v2, 0x3d13aa4c

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p5

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v13

    .line 14
    and-int/lit8 v2, v6, 0x6

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v13, v1}, Lz0/q;->c(Z)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v6

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v2, v6

    .line 30
    :goto_1
    and-int/lit8 v4, v6, 0x30

    .line 31
    .line 32
    move-wide/from16 v9, p1

    .line 33
    .line 34
    if-nez v4, :cond_3

    .line 35
    .line 36
    invoke-virtual {v13, v9, v10}, Lz0/q;->f(J)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_2

    .line 41
    .line 42
    const/16 v4, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v4, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v2, v4

    .line 48
    :cond_3
    and-int/lit16 v4, v6, 0x180

    .line 49
    .line 50
    move-wide/from16 v11, p3

    .line 51
    .line 52
    if-nez v4, :cond_5

    .line 53
    .line 54
    invoke-virtual {v13, v11, v12}, Lz0/q;->f(J)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_4

    .line 59
    .line 60
    const/16 v4, 0x100

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_4
    const/16 v4, 0x80

    .line 64
    .line 65
    :goto_3
    or-int/2addr v2, v4

    .line 66
    :cond_5
    and-int/lit16 v2, v2, 0x93

    .line 67
    .line 68
    const/16 v4, 0x92

    .line 69
    .line 70
    if-ne v2, v4, :cond_7

    .line 71
    .line 72
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-nez v2, :cond_6

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_6
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 80
    .line 81
    .line 82
    goto/16 :goto_e

    .line 83
    .line 84
    :cond_7
    :goto_4
    invoke-static {v13}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    if-eqz v2, :cond_1c

    .line 89
    .line 90
    instance-of v4, v2, Landroidx/lifecycle/q;

    .line 91
    .line 92
    if-eqz v4, :cond_8

    .line 93
    .line 94
    move-object v4, v2

    .line 95
    check-cast v4, Landroidx/lifecycle/q;

    .line 96
    .line 97
    invoke-interface {v4}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    goto :goto_5

    .line 102
    :cond_8
    sget-object v4, Ls3/a$a;->b:Ls3/a$a;

    .line 103
    .line 104
    :goto_5
    sget-object v5, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 105
    .line 106
    const-class v7, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 107
    .line 108
    invoke-virtual {v5, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    invoke-static {v5, v2, v4, v13}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    check-cast v2, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 117
    .line 118
    invoke-virtual {v2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getLanguageTracks()Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    check-cast v4, Ljava/util/Collection;

    .line 123
    .line 124
    const/4 v5, 0x0

    .line 125
    if-eqz v4, :cond_a

    .line 126
    .line 127
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    if-eqz v4, :cond_9

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_9
    move v4, v5

    .line 135
    goto :goto_7

    .line 136
    :cond_a
    :goto_6
    const/4 v4, 0x1

    .line 137
    :goto_7
    invoke-virtual {v2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSubtitleTracks()Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    check-cast v7, Ljava/util/Collection;

    .line 142
    .line 143
    if-eqz v7, :cond_c

    .line 144
    .line 145
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 146
    .line 147
    .line 148
    move-result v7

    .line 149
    if-eqz v7, :cond_b

    .line 150
    .line 151
    goto :goto_8

    .line 152
    :cond_b
    move/from16 v16, v5

    .line 153
    .line 154
    goto :goto_9

    .line 155
    :cond_c
    :goto_8
    const/16 v16, 0x1

    .line 156
    .line 157
    :goto_9
    const v7, -0x7a34c690

    .line 158
    .line 159
    .line 160
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 168
    .line 169
    if-ne v7, v15, :cond_f

    .line 170
    .line 171
    invoke-static {}, Lcom/apple/android/music/player2/m;->a()Lhi/a;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    new-instance v8, Ljava/util/ArrayList;

    .line 176
    .line 177
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    :goto_a
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 185
    .line 186
    .line 187
    move-result v14

    .line 188
    if-eqz v14, :cond_e

    .line 189
    .line 190
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v14

    .line 194
    move-object v0, v14

    .line 195
    check-cast v0, Lcom/apple/android/music/player2/m;

    .line 196
    .line 197
    sget-object v3, Lcom/apple/android/music/player2/m;->OVERFLOW:Lcom/apple/android/music/player2/m;

    .line 198
    .line 199
    if-ne v0, v3, :cond_d

    .line 200
    .line 201
    goto :goto_a

    .line 202
    :cond_d
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    goto :goto_a

    .line 206
    :cond_e
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object v7

    .line 214
    invoke-virtual {v13, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    :cond_f
    check-cast v7, Ljava/lang/Number;

    .line 218
    .line 219
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    invoke-virtual {v13, v5}, Lz0/q;->Y(Z)V

    .line 224
    .line 225
    .line 226
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 227
    .line 228
    if-nez v1, :cond_10

    .line 229
    .line 230
    const/4 v7, 0x2

    .line 231
    if-gt v0, v7, :cond_11

    .line 232
    .line 233
    :cond_10
    move-object v0, v3

    .line 234
    goto/16 :goto_c

    .line 235
    .line 236
    :cond_11
    const v0, 0x33b8568f

    .line 237
    .line 238
    .line 239
    invoke-virtual {v13, v0}, Lz0/q;->P(I)V

    .line 240
    .line 241
    .line 242
    sget-object v0, Lcom/apple/android/music/player2/m;->OVERFLOW:Lcom/apple/android/music/player2/m;

    .line 243
    .line 244
    invoke-virtual {v0}, Lcom/apple/android/music/player2/m;->e()I

    .line 245
    .line 246
    .line 247
    move-result v18

    .line 248
    sget v7, Lcom/apple/android/music/player2/H;->a:F

    .line 249
    .line 250
    sget v7, Lcom/apple/android/music/player2/o0;->c:F

    .line 251
    .line 252
    const/16 v14, 0x32

    .line 253
    .line 254
    const/4 v8, 0x0

    .line 255
    invoke-static/range {v7 .. v14}, Lcom/apple/android/music/player2/H;->a(FFJJLz0/n;I)Lcom/apple/android/music/player2/H$a;

    .line 256
    .line 257
    .line 258
    move-result-object v14

    .line 259
    invoke-virtual {v0}, Lcom/apple/android/music/player2/m;->getTitle()I

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    invoke-static {v13, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    if-nez v4, :cond_12

    .line 268
    .line 269
    if-nez v16, :cond_12

    .line 270
    .line 271
    const/4 v4, 0x1

    .line 272
    goto :goto_b

    .line 273
    :cond_12
    move v4, v5

    .line 274
    :goto_b
    sget-object v7, LRb/n;->c:Lz0/E1;

    .line 275
    .line 276
    invoke-virtual {v13, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v7

    .line 280
    check-cast v7, Lbc/l;

    .line 281
    .line 282
    iget v8, v7, Lbc/l;->B:F

    .line 283
    .line 284
    const/4 v10, 0x0

    .line 285
    const/4 v11, 0x0

    .line 286
    const/4 v9, 0x0

    .line 287
    const/16 v12, 0xe

    .line 288
    .line 289
    move-object v7, v3

    .line 290
    invoke-static/range {v7 .. v12}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 291
    .line 292
    .line 293
    move-result-object v7

    .line 294
    const v3, -0x7a3389e5

    .line 295
    .line 296
    .line 297
    invoke-virtual {v13, v3}, Lz0/q;->P(I)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v13, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v8

    .line 308
    if-nez v3, :cond_13

    .line 309
    .line 310
    if-ne v8, v15, :cond_14

    .line 311
    .line 312
    :cond_13
    new-instance v8, Lbb/b;

    .line 313
    .line 314
    const/4 v3, 0x1

    .line 315
    invoke-direct {v8, v2, v3}, Lbb/b;-><init>(Ljava/lang/Object;I)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v13, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    :cond_14
    move-object v10, v8

    .line 322
    check-cast v10, Loi/a;

    .line 323
    .line 324
    invoke-virtual {v13, v5}, Lz0/q;->Y(Z)V

    .line 325
    .line 326
    .line 327
    move-object v9, v14

    .line 328
    const/16 v14, 0x30

    .line 329
    .line 330
    const/4 v15, 0x0

    .line 331
    move-object v12, v0

    .line 332
    move v11, v4

    .line 333
    move/from16 v8, v18

    .line 334
    .line 335
    invoke-static/range {v7 .. v15}, Lcom/apple/android/music/player2/G;->a(LO0/i;ILcom/apple/android/music/player2/H$a;Loi/a;ZLjava/lang/String;Lz0/n;II)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v13, v5}, Lz0/q;->Y(Z)V

    .line 339
    .line 340
    .line 341
    goto/16 :goto_e

    .line 342
    .line 343
    :goto_c
    const v3, 0x33a0301e

    .line 344
    .line 345
    .line 346
    invoke-virtual {v13, v3}, Lz0/q;->P(I)V

    .line 347
    .line 348
    .line 349
    const v3, -0x7a34a592

    .line 350
    .line 351
    .line 352
    invoke-virtual {v13, v3}, Lz0/q;->P(I)V

    .line 353
    .line 354
    .line 355
    if-nez v4, :cond_17

    .line 356
    .line 357
    sget-object v3, Lcom/apple/android/music/player2/m;->LANGUAGES:Lcom/apple/android/music/player2/m;

    .line 358
    .line 359
    invoke-virtual {v3}, Lcom/apple/android/music/player2/m;->e()I

    .line 360
    .line 361
    .line 362
    move-result v4

    .line 363
    sget v7, Lcom/apple/android/music/player2/H;->a:F

    .line 364
    .line 365
    sget v7, Lcom/apple/android/music/player2/o0;->a:F

    .line 366
    .line 367
    const/4 v8, 0x0

    .line 368
    const-wide/16 v11, 0x0

    .line 369
    .line 370
    const/16 v14, 0x3a

    .line 371
    .line 372
    move-wide/from16 v9, p1

    .line 373
    .line 374
    invoke-static/range {v7 .. v14}, Lcom/apple/android/music/player2/H;->a(FFJJLz0/n;I)Lcom/apple/android/music/player2/H$a;

    .line 375
    .line 376
    .line 377
    move-result-object v14

    .line 378
    invoke-virtual {v3}, Lcom/apple/android/music/player2/m;->getTitle()I

    .line 379
    .line 380
    .line 381
    move-result v3

    .line 382
    invoke-static {v13, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v3

    .line 386
    sget-object v7, LRb/n;->c:Lz0/E1;

    .line 387
    .line 388
    invoke-virtual {v13, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v7

    .line 392
    check-cast v7, Lbc/l;

    .line 393
    .line 394
    iget v8, v7, Lbc/l;->B:F

    .line 395
    .line 396
    const/4 v10, 0x0

    .line 397
    const/4 v11, 0x0

    .line 398
    const/4 v9, 0x0

    .line 399
    const/16 v12, 0xe

    .line 400
    .line 401
    move-object v7, v0

    .line 402
    invoke-static/range {v7 .. v12}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    move-object/from16 v17, v7

    .line 407
    .line 408
    const v7, -0x7a345a58

    .line 409
    .line 410
    .line 411
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v13, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 415
    .line 416
    .line 417
    move-result v7

    .line 418
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v8

    .line 422
    if-nez v7, :cond_15

    .line 423
    .line 424
    if-ne v8, v15, :cond_16

    .line 425
    .line 426
    :cond_15
    new-instance v8, LF7/c;

    .line 427
    .line 428
    const/4 v7, 0x5

    .line 429
    invoke-direct {v8, v2, v7}, LF7/c;-><init>(Ljava/lang/Object;I)V

    .line 430
    .line 431
    .line 432
    invoke-virtual {v13, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 433
    .line 434
    .line 435
    :cond_16
    move-object v10, v8

    .line 436
    check-cast v10, Loi/a;

    .line 437
    .line 438
    invoke-virtual {v13, v5}, Lz0/q;->Y(Z)V

    .line 439
    .line 440
    .line 441
    move-object v7, v15

    .line 442
    const/16 v15, 0x10

    .line 443
    .line 444
    const/4 v11, 0x0

    .line 445
    move-object v9, v14

    .line 446
    const/16 v14, 0x30

    .line 447
    .line 448
    move-object v8, v7

    .line 449
    move-object v7, v0

    .line 450
    move-object v0, v8

    .line 451
    move-object v12, v3

    .line 452
    move v8, v4

    .line 453
    invoke-static/range {v7 .. v15}, Lcom/apple/android/music/player2/G;->a(LO0/i;ILcom/apple/android/music/player2/H$a;Loi/a;ZLjava/lang/String;Lz0/n;II)V

    .line 454
    .line 455
    .line 456
    goto :goto_d

    .line 457
    :cond_17
    move-object/from16 v17, v0

    .line 458
    .line 459
    move-object v0, v15

    .line 460
    :goto_d
    invoke-virtual {v13, v5}, Lz0/q;->Y(Z)V

    .line 461
    .line 462
    .line 463
    if-nez v16, :cond_1a

    .line 464
    .line 465
    sget-object v3, Lcom/apple/android/music/player2/m;->SUBTITLES:Lcom/apple/android/music/player2/m;

    .line 466
    .line 467
    invoke-virtual {v3}, Lcom/apple/android/music/player2/m;->e()I

    .line 468
    .line 469
    .line 470
    move-result v4

    .line 471
    sget v7, Lcom/apple/android/music/player2/H;->a:F

    .line 472
    .line 473
    sget v7, Lcom/apple/android/music/player2/o0;->b:F

    .line 474
    .line 475
    const/4 v8, 0x0

    .line 476
    const-wide/16 v11, 0x0

    .line 477
    .line 478
    const/16 v14, 0x3a

    .line 479
    .line 480
    move-wide/from16 v9, p1

    .line 481
    .line 482
    invoke-static/range {v7 .. v14}, Lcom/apple/android/music/player2/H;->a(FFJJLz0/n;I)Lcom/apple/android/music/player2/H$a;

    .line 483
    .line 484
    .line 485
    move-result-object v14

    .line 486
    invoke-virtual {v3}, Lcom/apple/android/music/player2/m;->getTitle()I

    .line 487
    .line 488
    .line 489
    move-result v3

    .line 490
    invoke-static {v13, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object v3

    .line 494
    sget-object v7, LRb/n;->c:Lz0/E1;

    .line 495
    .line 496
    invoke-virtual {v13, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v7

    .line 500
    check-cast v7, Lbc/l;

    .line 501
    .line 502
    iget v8, v7, Lbc/l;->B:F

    .line 503
    .line 504
    const/4 v10, 0x0

    .line 505
    const/4 v11, 0x0

    .line 506
    const/4 v9, 0x0

    .line 507
    const/16 v12, 0xe

    .line 508
    .line 509
    move-object/from16 v7, v17

    .line 510
    .line 511
    invoke-static/range {v7 .. v12}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 512
    .line 513
    .line 514
    move-result-object v7

    .line 515
    const v8, -0x7a33f598

    .line 516
    .line 517
    .line 518
    invoke-virtual {v13, v8}, Lz0/q;->P(I)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {v13, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    move-result v8

    .line 525
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    move-result-object v9

    .line 529
    if-nez v8, :cond_18

    .line 530
    .line 531
    if-ne v9, v0, :cond_19

    .line 532
    .line 533
    :cond_18
    new-instance v9, LI/A0;

    .line 534
    .line 535
    const/16 v0, 0xa

    .line 536
    .line 537
    invoke-direct {v9, v2, v0}, LI/A0;-><init>(Ljava/lang/Object;I)V

    .line 538
    .line 539
    .line 540
    invoke-virtual {v13, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 541
    .line 542
    .line 543
    :cond_19
    move-object v10, v9

    .line 544
    check-cast v10, Loi/a;

    .line 545
    .line 546
    invoke-virtual {v13, v5}, Lz0/q;->Y(Z)V

    .line 547
    .line 548
    .line 549
    const/16 v15, 0x10

    .line 550
    .line 551
    const/4 v11, 0x0

    .line 552
    move-object v9, v14

    .line 553
    const/16 v14, 0x30

    .line 554
    .line 555
    move-object v12, v3

    .line 556
    move v8, v4

    .line 557
    invoke-static/range {v7 .. v15}, Lcom/apple/android/music/player2/G;->a(LO0/i;ILcom/apple/android/music/player2/H$a;Loi/a;ZLjava/lang/String;Lz0/n;II)V

    .line 558
    .line 559
    .line 560
    :cond_1a
    invoke-virtual {v13, v5}, Lz0/q;->Y(Z)V

    .line 561
    .line 562
    .line 563
    :goto_e
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 564
    .line 565
    .line 566
    move-result-object v7

    .line 567
    if-eqz v7, :cond_1b

    .line 568
    .line 569
    new-instance v0, Lcom/apple/android/music/player2/m0;

    .line 570
    .line 571
    move-wide/from16 v2, p1

    .line 572
    .line 573
    move-wide/from16 v4, p3

    .line 574
    .line 575
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/player2/m0;-><init>(ZJJI)V

    .line 576
    .line 577
    .line 578
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 579
    .line 580
    :cond_1b
    return-void

    .line 581
    :cond_1c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 582
    .line 583
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 584
    .line 585
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 586
    .line 587
    .line 588
    throw v0
.end method
