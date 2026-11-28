.class public final Lb0/S;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lz1/c;LO0/i;Lz1/X;Loi/l;IZIILjava/util/Map;Lz0/n;II)V
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v6, p6

    .line 4
    .line 5
    move/from16 v7, p7

    .line 6
    .line 7
    move/from16 v14, p10

    .line 8
    .line 9
    const/4 v15, 0x0

    .line 10
    const/4 v0, 0x3

    .line 11
    const v2, -0x5013ac4b

    .line 12
    .line 13
    .line 14
    move-object/from16 v3, p9

    .line 15
    .line 16
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    and-int/lit8 v2, v14, 0x6

    .line 21
    .line 22
    const/4 v5, 0x2

    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v2, v5

    .line 34
    :goto_0
    or-int/2addr v2, v14

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v2, v14

    .line 37
    :goto_1
    and-int/lit8 v9, v14, 0x30

    .line 38
    .line 39
    if-nez v9, :cond_3

    .line 40
    .line 41
    move-object/from16 v9, p1

    .line 42
    .line 43
    invoke-virtual {v4, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v10

    .line 47
    if-eqz v10, :cond_2

    .line 48
    .line 49
    const/16 v10, 0x20

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v10, 0x10

    .line 53
    .line 54
    :goto_2
    or-int/2addr v2, v10

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    move-object/from16 v9, p1

    .line 57
    .line 58
    :goto_3
    and-int/lit16 v10, v14, 0x180

    .line 59
    .line 60
    if-nez v10, :cond_5

    .line 61
    .line 62
    move-object/from16 v10, p2

    .line 63
    .line 64
    invoke-virtual {v4, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v11

    .line 68
    if-eqz v11, :cond_4

    .line 69
    .line 70
    const/16 v11, 0x100

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_4
    const/16 v11, 0x80

    .line 74
    .line 75
    :goto_4
    or-int/2addr v2, v11

    .line 76
    goto :goto_5

    .line 77
    :cond_5
    move-object/from16 v10, p2

    .line 78
    .line 79
    :goto_5
    and-int/lit16 v11, v14, 0xc00

    .line 80
    .line 81
    if-nez v11, :cond_7

    .line 82
    .line 83
    move-object/from16 v11, p3

    .line 84
    .line 85
    invoke-virtual {v4, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v12

    .line 89
    if-eqz v12, :cond_6

    .line 90
    .line 91
    const/16 v12, 0x800

    .line 92
    .line 93
    goto :goto_6

    .line 94
    :cond_6
    const/16 v12, 0x400

    .line 95
    .line 96
    :goto_6
    or-int/2addr v2, v12

    .line 97
    goto :goto_7

    .line 98
    :cond_7
    move-object/from16 v11, p3

    .line 99
    .line 100
    :goto_7
    and-int/lit16 v12, v14, 0x6000

    .line 101
    .line 102
    if-nez v12, :cond_9

    .line 103
    .line 104
    move/from16 v12, p4

    .line 105
    .line 106
    invoke-virtual {v4, v12}, Lz0/q;->e(I)Z

    .line 107
    .line 108
    .line 109
    move-result v13

    .line 110
    if-eqz v13, :cond_8

    .line 111
    .line 112
    const/16 v13, 0x4000

    .line 113
    .line 114
    goto :goto_8

    .line 115
    :cond_8
    const/16 v13, 0x2000

    .line 116
    .line 117
    :goto_8
    or-int/2addr v2, v13

    .line 118
    goto :goto_9

    .line 119
    :cond_9
    move/from16 v12, p4

    .line 120
    .line 121
    :goto_9
    const/high16 v13, 0x30000

    .line 122
    .line 123
    and-int/2addr v13, v14

    .line 124
    if-nez v13, :cond_b

    .line 125
    .line 126
    move/from16 v13, p5

    .line 127
    .line 128
    invoke-virtual {v4, v13}, Lz0/q;->c(Z)Z

    .line 129
    .line 130
    .line 131
    move-result v16

    .line 132
    if-eqz v16, :cond_a

    .line 133
    .line 134
    const/high16 v16, 0x20000

    .line 135
    .line 136
    goto :goto_a

    .line 137
    :cond_a
    const/high16 v16, 0x10000

    .line 138
    .line 139
    :goto_a
    or-int v2, v2, v16

    .line 140
    .line 141
    goto :goto_b

    .line 142
    :cond_b
    move/from16 v13, p5

    .line 143
    .line 144
    :goto_b
    const/high16 v16, 0x180000

    .line 145
    .line 146
    and-int v16, v14, v16

    .line 147
    .line 148
    if-nez v16, :cond_d

    .line 149
    .line 150
    invoke-virtual {v4, v6}, Lz0/q;->e(I)Z

    .line 151
    .line 152
    .line 153
    move-result v16

    .line 154
    if-eqz v16, :cond_c

    .line 155
    .line 156
    const/high16 v16, 0x100000

    .line 157
    .line 158
    goto :goto_c

    .line 159
    :cond_c
    const/high16 v16, 0x80000

    .line 160
    .line 161
    :goto_c
    or-int v2, v2, v16

    .line 162
    .line 163
    :cond_d
    const/high16 v16, 0xc00000

    .line 164
    .line 165
    and-int v16, v14, v16

    .line 166
    .line 167
    if-nez v16, :cond_f

    .line 168
    .line 169
    invoke-virtual {v4, v7}, Lz0/q;->e(I)Z

    .line 170
    .line 171
    .line 172
    move-result v16

    .line 173
    if-eqz v16, :cond_e

    .line 174
    .line 175
    const/high16 v16, 0x800000

    .line 176
    .line 177
    goto :goto_d

    .line 178
    :cond_e
    const/high16 v16, 0x400000

    .line 179
    .line 180
    :goto_d
    or-int v2, v2, v16

    .line 181
    .line 182
    :cond_f
    const/high16 v16, 0x6000000

    .line 183
    .line 184
    and-int v16, v14, v16

    .line 185
    .line 186
    move-object/from16 v9, p8

    .line 187
    .line 188
    if-nez v16, :cond_11

    .line 189
    .line 190
    invoke-virtual {v4, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v16

    .line 194
    if-eqz v16, :cond_10

    .line 195
    .line 196
    const/high16 v16, 0x4000000

    .line 197
    .line 198
    goto :goto_e

    .line 199
    :cond_10
    const/high16 v16, 0x2000000

    .line 200
    .line 201
    :goto_e
    or-int v2, v2, v16

    .line 202
    .line 203
    :cond_11
    const/high16 v16, 0x30000000

    .line 204
    .line 205
    or-int v2, v2, v16

    .line 206
    .line 207
    and-int/lit8 v16, p11, 0x6

    .line 208
    .line 209
    const/4 v3, 0x0

    .line 210
    if-nez v16, :cond_14

    .line 211
    .line 212
    and-int/lit8 v16, p11, 0x8

    .line 213
    .line 214
    if-nez v16, :cond_12

    .line 215
    .line 216
    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v16

    .line 220
    goto :goto_f

    .line 221
    :cond_12
    invoke-virtual {v4, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v16

    .line 225
    :goto_f
    if-eqz v16, :cond_13

    .line 226
    .line 227
    const/16 v16, 0x4

    .line 228
    .line 229
    goto :goto_10

    .line 230
    :cond_13
    move/from16 v16, v5

    .line 231
    .line 232
    :goto_10
    or-int v16, p11, v16

    .line 233
    .line 234
    goto :goto_11

    .line 235
    :cond_14
    move/from16 v16, p11

    .line 236
    .line 237
    :goto_11
    const v17, 0x12492493

    .line 238
    .line 239
    .line 240
    and-int v3, v2, v17

    .line 241
    .line 242
    const/16 v17, 0x1

    .line 243
    .line 244
    const v8, 0x12492492

    .line 245
    .line 246
    .line 247
    if-ne v3, v8, :cond_16

    .line 248
    .line 249
    and-int/lit8 v3, v16, 0x3

    .line 250
    .line 251
    if-eq v3, v5, :cond_15

    .line 252
    .line 253
    goto :goto_12

    .line 254
    :cond_15
    move v3, v15

    .line 255
    goto :goto_13

    .line 256
    :cond_16
    :goto_12
    move/from16 v3, v17

    .line 257
    .line 258
    :goto_13
    and-int/lit8 v5, v2, 0x1

    .line 259
    .line 260
    invoke-virtual {v4, v5, v3}, Lz0/q;->s(IZ)Z

    .line 261
    .line 262
    .line 263
    move-result v3

    .line 264
    if-eqz v3, :cond_25

    .line 265
    .line 266
    invoke-static {v7, v6}, Lb0/I0;->a(II)V

    .line 267
    .line 268
    .line 269
    sget-object v3, Lp0/a0;->a:Lz0/T;

    .line 270
    .line 271
    invoke-virtual {v4, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    check-cast v3, Lp0/Z;

    .line 276
    .line 277
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 278
    .line 279
    if-eqz v3, :cond_1b

    .line 280
    .line 281
    const v8, 0x5eab0cd5

    .line 282
    .line 283
    .line 284
    invoke-virtual {v4, v8}, Lz0/q;->P(I)V

    .line 285
    .line 286
    .line 287
    sget-object v8, Lp0/B0;->a:Lz0/T;

    .line 288
    .line 289
    invoke-virtual {v4, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v8

    .line 293
    check-cast v8, Lp0/A0;

    .line 294
    .line 295
    iget-wide v0, v8, Lp0/A0;->b:J

    .line 296
    .line 297
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v8

    .line 301
    move/from16 v26, v2

    .line 302
    .line 303
    new-instance v2, Lb0/P;

    .line 304
    .line 305
    invoke-direct {v2, v3, v15}, Lb0/P;-><init>(Ljava/lang/Object;I)V

    .line 306
    .line 307
    .line 308
    new-instance v15, LQ9/k;

    .line 309
    .line 310
    const/4 v6, 0x3

    .line 311
    invoke-direct {v15, v6}, LQ9/k;-><init>(I)V

    .line 312
    .line 313
    .line 314
    new-instance v6, LL0/u;

    .line 315
    .line 316
    invoke-direct {v6, v2, v15}, LL0/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v4, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v15

    .line 327
    if-nez v2, :cond_17

    .line 328
    .line 329
    if-ne v15, v5, :cond_18

    .line 330
    .line 331
    :cond_17
    new-instance v15, LX8/t;

    .line 332
    .line 333
    move/from16 v2, v17

    .line 334
    .line 335
    invoke-direct {v15, v3, v2}, LX8/t;-><init>(Ljava/lang/Object;I)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v4, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    :cond_18
    check-cast v15, Loi/a;

    .line 342
    .line 343
    const/4 v2, 0x0

    .line 344
    invoke-static {v8, v6, v15, v4, v2}, LL0/d;->b([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v6

    .line 348
    check-cast v6, Ljava/lang/Number;

    .line 349
    .line 350
    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    .line 351
    .line 352
    .line 353
    move-result-wide v6

    .line 354
    invoke-virtual {v4, v6, v7}, Lz0/q;->f(J)Z

    .line 355
    .line 356
    .line 357
    move-result v2

    .line 358
    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v8

    .line 362
    or-int/2addr v2, v8

    .line 363
    invoke-virtual {v4, v0, v1}, Lz0/q;->f(J)Z

    .line 364
    .line 365
    .line 366
    move-result v8

    .line 367
    or-int/2addr v2, v8

    .line 368
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v8

    .line 372
    if-nez v2, :cond_19

    .line 373
    .line 374
    if-ne v8, v5, :cond_1a

    .line 375
    .line 376
    :cond_19
    new-instance v19, Lo0/i;

    .line 377
    .line 378
    move-wide/from16 v23, v0

    .line 379
    .line 380
    move-object/from16 v22, v3

    .line 381
    .line 382
    move-wide/from16 v20, v6

    .line 383
    .line 384
    invoke-direct/range {v19 .. v24}, Lo0/i;-><init>(JLp0/Z;J)V

    .line 385
    .line 386
    .line 387
    move-object/from16 v8, v19

    .line 388
    .line 389
    invoke-virtual {v4, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    :cond_1a
    move-object v3, v8

    .line 393
    check-cast v3, Lo0/i;

    .line 394
    .line 395
    const/4 v2, 0x0

    .line 396
    invoke-virtual {v4, v2}, Lz0/q;->Y(Z)V

    .line 397
    .line 398
    .line 399
    move-object/from16 v18, v3

    .line 400
    .line 401
    goto :goto_14

    .line 402
    :cond_1b
    move/from16 v26, v2

    .line 403
    .line 404
    move v2, v15

    .line 405
    const v0, 0x5eb28b71

    .line 406
    .line 407
    .line 408
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v4, v2}, Lz0/q;->Y(Z)V

    .line 412
    .line 413
    .line 414
    const/16 v18, 0x0

    .line 415
    .line 416
    :goto_14
    sget-object v0, Lb0/h;->a:Lkotlin/Pair;

    .line 417
    .line 418
    move-object/from16 v1, p0

    .line 419
    .line 420
    iget-object v0, v1, Lz1/c;->b:Ljava/lang/String;

    .line 421
    .line 422
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 423
    .line 424
    .line 425
    move-result v0

    .line 426
    iget-object v2, v1, Lz1/c;->a:Ljava/util/List;

    .line 427
    .line 428
    if-eqz v2, :cond_1d

    .line 429
    .line 430
    move-object v3, v2

    .line 431
    check-cast v3, Ljava/util/Collection;

    .line 432
    .line 433
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 434
    .line 435
    .line 436
    move-result v3

    .line 437
    const/4 v6, 0x0

    .line 438
    :goto_15
    if-ge v6, v3, :cond_1d

    .line 439
    .line 440
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v7

    .line 444
    check-cast v7, Lz1/c$d;

    .line 445
    .line 446
    iget-object v8, v7, Lz1/c$d;->a:Ljava/lang/Object;

    .line 447
    .line 448
    instance-of v8, v8, Lz1/N;

    .line 449
    .line 450
    if-eqz v8, :cond_1c

    .line 451
    .line 452
    const-string v8, "androidx.compose.foundation.text.inlineContent"

    .line 453
    .line 454
    iget-object v15, v7, Lz1/c$d;->d:Ljava/lang/String;

    .line 455
    .line 456
    invoke-virtual {v8, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result v8

    .line 460
    if-eqz v8, :cond_1c

    .line 461
    .line 462
    iget v8, v7, Lz1/c$d;->b:I

    .line 463
    .line 464
    iget v7, v7, Lz1/c$d;->c:I

    .line 465
    .line 466
    const/4 v15, 0x0

    .line 467
    invoke-static {v15, v0, v8, v7}, Lz1/e;->b(IIII)Z

    .line 468
    .line 469
    .line 470
    move-result v7

    .line 471
    if-eqz v7, :cond_1c

    .line 472
    .line 473
    const/4 v3, 0x1

    .line 474
    const/16 v17, 0x1

    .line 475
    .line 476
    goto :goto_16

    .line 477
    :cond_1c
    const/16 v17, 0x1

    .line 478
    .line 479
    add-int/lit8 v6, v6, 0x1

    .line 480
    .line 481
    goto :goto_15

    .line 482
    :cond_1d
    const/16 v17, 0x1

    .line 483
    .line 484
    const/4 v3, 0x0

    .line 485
    :goto_16
    invoke-static {v1}, LD1/c;->o(Lz1/c;)Z

    .line 486
    .line 487
    .line 488
    move-result v0

    .line 489
    sget-object v2, Lp1/o0;->k:Lz0/E1;

    .line 490
    .line 491
    invoke-virtual {v4, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v2

    .line 495
    move-object v8, v2

    .line 496
    check-cast v8, LD1/f$a;

    .line 497
    .line 498
    if-nez v3, :cond_1f

    .line 499
    .line 500
    if-nez v0, :cond_1f

    .line 501
    .line 502
    const v0, 0x5eb64fb6

    .line 503
    .line 504
    .line 505
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 506
    .line 507
    .line 508
    and-int/lit8 v0, v26, 0xe

    .line 509
    .line 510
    or-int/lit16 v0, v0, 0xc00

    .line 511
    .line 512
    const/16 v25, 0x3

    .line 513
    .line 514
    shr-int/lit8 v2, v26, 0x3

    .line 515
    .line 516
    and-int/lit8 v2, v2, 0x70

    .line 517
    .line 518
    or-int v5, v0, v2

    .line 519
    .line 520
    const/4 v3, 0x0

    .line 521
    move-object v0, v1

    .line 522
    move-object v2, v8

    .line 523
    move-object v1, v10

    .line 524
    invoke-static/range {v0 .. v5}, Lb0/V;->a(Lz1/c;Lz1/X;LD1/f$a;Ljava/util/List;Lz0/n;I)V

    .line 525
    .line 526
    .line 527
    move-object v15, v4

    .line 528
    const/4 v13, 0x0

    .line 529
    const/4 v9, 0x0

    .line 530
    const/4 v10, 0x0

    .line 531
    const/4 v12, 0x0

    .line 532
    move-object/from16 v1, p0

    .line 533
    .line 534
    move-object/from16 v0, p1

    .line 535
    .line 536
    move-object/from16 v2, p2

    .line 537
    .line 538
    move/from16 v4, p4

    .line 539
    .line 540
    move/from16 v5, p5

    .line 541
    .line 542
    move/from16 v6, p6

    .line 543
    .line 544
    move/from16 v7, p7

    .line 545
    .line 546
    move-object v3, v11

    .line 547
    move/from16 v14, v17

    .line 548
    .line 549
    move-object/from16 v11, v18

    .line 550
    .line 551
    invoke-static/range {v0 .. v13}, Lb0/S;->e(LO0/i;Lz1/c;Lz1/X;Loi/l;IZIILD1/f$a;Ljava/util/List;Loi/l;Lo0/i;LV0/C;Loi/l;)LO0/i;

    .line 552
    .line 553
    .line 554
    move-result-object v8

    .line 555
    sget-object v0, Lb0/E0;->a:Lb0/E0;

    .line 556
    .line 557
    iget-wide v1, v15, Lz0/q;->T:J

    .line 558
    .line 559
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 560
    .line 561
    .line 562
    move-result v1

    .line 563
    invoke-static {v8, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 564
    .line 565
    .line 566
    move-result-object v2

    .line 567
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 568
    .line 569
    .line 570
    move-result-object v3

    .line 571
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 572
    .line 573
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 574
    .line 575
    .line 576
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 577
    .line 578
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 579
    .line 580
    .line 581
    iget-boolean v5, v15, Lz0/q;->S:Z

    .line 582
    .line 583
    if-eqz v5, :cond_1e

    .line 584
    .line 585
    invoke-virtual {v15, v4}, Lz0/q;->H(Loi/a;)V

    .line 586
    .line 587
    .line 588
    goto :goto_17

    .line 589
    :cond_1e
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 590
    .line 591
    .line 592
    :goto_17
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 593
    .line 594
    invoke-static {v0, v4, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 595
    .line 596
    .line 597
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 598
    .line 599
    invoke-static {v3, v0, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 600
    .line 601
    .line 602
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 603
    .line 604
    invoke-static {v15, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 605
    .line 606
    .line 607
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 608
    .line 609
    invoke-static {v2, v0, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 610
    .line 611
    .line 612
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 617
    .line 618
    invoke-static {v15, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 619
    .line 620
    .line 621
    invoke-virtual {v15, v14}, Lz0/q;->Y(Z)V

    .line 622
    .line 623
    .line 624
    const/4 v2, 0x0

    .line 625
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 626
    .line 627
    .line 628
    move-object v4, v15

    .line 629
    goto/16 :goto_1b

    .line 630
    .line 631
    :cond_1f
    move-object v15, v4

    .line 632
    move/from16 v14, v17

    .line 633
    .line 634
    move-object/from16 v11, v18

    .line 635
    .line 636
    const v0, 0x5ec5cfb6

    .line 637
    .line 638
    .line 639
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 640
    .line 641
    .line 642
    and-int/lit8 v0, v26, 0xe

    .line 643
    .line 644
    const/4 v1, 0x4

    .line 645
    if-ne v0, v1, :cond_20

    .line 646
    .line 647
    goto :goto_18

    .line 648
    :cond_20
    const/4 v14, 0x0

    .line 649
    :goto_18
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 650
    .line 651
    .line 652
    move-result-object v0

    .line 653
    if-nez v14, :cond_21

    .line 654
    .line 655
    if-ne v0, v5, :cond_22

    .line 656
    .line 657
    :cond_21
    invoke-static/range {p0 .. p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 658
    .line 659
    .line 660
    move-result-object v0

    .line 661
    invoke-virtual {v15, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 662
    .line 663
    .line 664
    :cond_22
    check-cast v0, Lz0/t0;

    .line 665
    .line 666
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    move-result-object v1

    .line 670
    check-cast v1, Lz1/c;

    .line 671
    .line 672
    invoke-virtual {v15, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 673
    .line 674
    .line 675
    move-result v2

    .line 676
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 677
    .line 678
    .line 679
    move-result-object v4

    .line 680
    if-nez v2, :cond_24

    .line 681
    .line 682
    if-ne v4, v5, :cond_23

    .line 683
    .line 684
    goto :goto_19

    .line 685
    :cond_23
    const/4 v2, 0x0

    .line 686
    goto :goto_1a

    .line 687
    :cond_24
    :goto_19
    new-instance v4, Lb0/N;

    .line 688
    .line 689
    const/4 v2, 0x0

    .line 690
    invoke-direct {v4, v0, v2}, Lb0/N;-><init>(Lz0/t0;I)V

    .line 691
    .line 692
    .line 693
    invoke-virtual {v15, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 694
    .line 695
    .line 696
    :goto_1a
    move-object v12, v4

    .line 697
    check-cast v12, Loi/l;

    .line 698
    .line 699
    const/16 v25, 0x3

    .line 700
    .line 701
    shr-int/lit8 v0, v26, 0x3

    .line 702
    .line 703
    and-int/lit16 v0, v0, 0x38e

    .line 704
    .line 705
    shr-int/lit8 v4, v26, 0xc

    .line 706
    .line 707
    const v5, 0xe000

    .line 708
    .line 709
    .line 710
    and-int/2addr v4, v5

    .line 711
    or-int/2addr v0, v4

    .line 712
    shl-int/lit8 v4, v26, 0x9

    .line 713
    .line 714
    const/high16 v6, 0x70000

    .line 715
    .line 716
    and-int/2addr v4, v6

    .line 717
    or-int/2addr v0, v4

    .line 718
    shl-int/lit8 v4, v26, 0x6

    .line 719
    .line 720
    const/high16 v6, 0x380000

    .line 721
    .line 722
    and-int/2addr v6, v4

    .line 723
    or-int/2addr v0, v6

    .line 724
    const/high16 v6, 0x1c00000

    .line 725
    .line 726
    and-int/2addr v6, v4

    .line 727
    or-int/2addr v0, v6

    .line 728
    const/high16 v6, 0xe000000

    .line 729
    .line 730
    and-int/2addr v6, v4

    .line 731
    or-int/2addr v0, v6

    .line 732
    const/high16 v6, 0x70000000

    .line 733
    .line 734
    and-int/2addr v4, v6

    .line 735
    or-int v14, v0, v4

    .line 736
    .line 737
    shr-int/lit8 v0, v26, 0x15

    .line 738
    .line 739
    and-int/lit16 v0, v0, 0x380

    .line 740
    .line 741
    shl-int/lit8 v4, v16, 0xc

    .line 742
    .line 743
    and-int/2addr v4, v5

    .line 744
    or-int/2addr v0, v4

    .line 745
    move-object/from16 v5, p2

    .line 746
    .line 747
    move-object/from16 v2, p3

    .line 748
    .line 749
    move/from16 v6, p4

    .line 750
    .line 751
    move/from16 v7, p5

    .line 752
    .line 753
    move/from16 v9, p7

    .line 754
    .line 755
    move-object/from16 v4, p8

    .line 756
    .line 757
    move-object v10, v8

    .line 758
    move-object v13, v15

    .line 759
    move/from16 v8, p6

    .line 760
    .line 761
    move v15, v0

    .line 762
    move-object/from16 v0, p1

    .line 763
    .line 764
    invoke-static/range {v0 .. v15}, Lb0/S;->c(LO0/i;Lz1/c;Loi/l;ZLjava/util/Map;Lz1/X;IZIILD1/f$a;Lo0/i;Loi/l;Lz0/n;II)V

    .line 765
    .line 766
    .line 767
    move-object v4, v13

    .line 768
    const/4 v2, 0x0

    .line 769
    invoke-virtual {v4, v2}, Lz0/q;->Y(Z)V

    .line 770
    .line 771
    .line 772
    goto :goto_1b

    .line 773
    :cond_25
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 774
    .line 775
    .line 776
    :goto_1b
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 777
    .line 778
    .line 779
    move-result-object v12

    .line 780
    if-eqz v12, :cond_26

    .line 781
    .line 782
    new-instance v0, Lb0/O;

    .line 783
    .line 784
    move-object/from16 v1, p0

    .line 785
    .line 786
    move-object/from16 v2, p1

    .line 787
    .line 788
    move-object/from16 v3, p2

    .line 789
    .line 790
    move-object/from16 v4, p3

    .line 791
    .line 792
    move/from16 v5, p4

    .line 793
    .line 794
    move/from16 v6, p5

    .line 795
    .line 796
    move/from16 v7, p6

    .line 797
    .line 798
    move/from16 v8, p7

    .line 799
    .line 800
    move-object/from16 v9, p8

    .line 801
    .line 802
    move/from16 v10, p10

    .line 803
    .line 804
    move/from16 v11, p11

    .line 805
    .line 806
    invoke-direct/range {v0 .. v11}, Lb0/O;-><init>(Lz1/c;LO0/i;Lz1/X;Loi/l;IZIILjava/util/Map;II)V

    .line 807
    .line 808
    .line 809
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 810
    .line 811
    :cond_26
    return-void
.end method

.method public static final b(Ljava/lang/String;LO0/i;Lz1/X;Loi/l;IZIILV0/C;Lz0/n;II)V
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v6, p6

    .line 8
    .line 9
    move/from16 v14, p10

    .line 10
    .line 11
    move/from16 v15, p11

    .line 12
    .line 13
    const v0, -0x3e089999

    .line 14
    .line 15
    .line 16
    move-object/from16 v3, p9

    .line 17
    .line 18
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v10

    .line 22
    and-int/lit8 v0, v14, 0x6

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x2

    .line 35
    :goto_0
    or-int/2addr v0, v14

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v0, v14

    .line 38
    :goto_1
    and-int/lit8 v4, v14, 0x30

    .line 39
    .line 40
    if-nez v4, :cond_3

    .line 41
    .line 42
    invoke-virtual {v10, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_2

    .line 47
    .line 48
    const/16 v4, 0x20

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v4, 0x10

    .line 52
    .line 53
    :goto_2
    or-int/2addr v0, v4

    .line 54
    :cond_3
    and-int/lit16 v4, v14, 0x180

    .line 55
    .line 56
    if-nez v4, :cond_5

    .line 57
    .line 58
    invoke-virtual {v10, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_4

    .line 63
    .line 64
    const/16 v4, 0x100

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    const/16 v4, 0x80

    .line 68
    .line 69
    :goto_3
    or-int/2addr v0, v4

    .line 70
    :cond_5
    and-int/lit8 v4, v15, 0x8

    .line 71
    .line 72
    if-eqz v4, :cond_7

    .line 73
    .line 74
    or-int/lit16 v0, v0, 0xc00

    .line 75
    .line 76
    :cond_6
    move-object/from16 v7, p3

    .line 77
    .line 78
    goto :goto_5

    .line 79
    :cond_7
    and-int/lit16 v7, v14, 0xc00

    .line 80
    .line 81
    if-nez v7, :cond_6

    .line 82
    .line 83
    move-object/from16 v7, p3

    .line 84
    .line 85
    invoke-virtual {v10, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v8

    .line 89
    if-eqz v8, :cond_8

    .line 90
    .line 91
    const/16 v8, 0x800

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_8
    const/16 v8, 0x400

    .line 95
    .line 96
    :goto_4
    or-int/2addr v0, v8

    .line 97
    :goto_5
    and-int/lit8 v8, v15, 0x10

    .line 98
    .line 99
    if-eqz v8, :cond_a

    .line 100
    .line 101
    or-int/lit16 v0, v0, 0x6000

    .line 102
    .line 103
    :cond_9
    move/from16 v11, p4

    .line 104
    .line 105
    goto :goto_7

    .line 106
    :cond_a
    and-int/lit16 v11, v14, 0x6000

    .line 107
    .line 108
    if-nez v11, :cond_9

    .line 109
    .line 110
    move/from16 v11, p4

    .line 111
    .line 112
    invoke-virtual {v10, v11}, Lz0/q;->e(I)Z

    .line 113
    .line 114
    .line 115
    move-result v12

    .line 116
    if-eqz v12, :cond_b

    .line 117
    .line 118
    const/16 v12, 0x4000

    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_b
    const/16 v12, 0x2000

    .line 122
    .line 123
    :goto_6
    or-int/2addr v0, v12

    .line 124
    :goto_7
    and-int/lit8 v12, v15, 0x20

    .line 125
    .line 126
    const/high16 v13, 0x30000

    .line 127
    .line 128
    if-eqz v12, :cond_d

    .line 129
    .line 130
    or-int/2addr v0, v13

    .line 131
    :cond_c
    move/from16 v13, p5

    .line 132
    .line 133
    goto :goto_9

    .line 134
    :cond_d
    and-int/2addr v13, v14

    .line 135
    if-nez v13, :cond_c

    .line 136
    .line 137
    move/from16 v13, p5

    .line 138
    .line 139
    invoke-virtual {v10, v13}, Lz0/q;->c(Z)Z

    .line 140
    .line 141
    .line 142
    move-result v16

    .line 143
    if-eqz v16, :cond_e

    .line 144
    .line 145
    const/high16 v16, 0x20000

    .line 146
    .line 147
    goto :goto_8

    .line 148
    :cond_e
    const/high16 v16, 0x10000

    .line 149
    .line 150
    :goto_8
    or-int v0, v0, v16

    .line 151
    .line 152
    :goto_9
    const/high16 v16, 0x180000

    .line 153
    .line 154
    and-int v16, v14, v16

    .line 155
    .line 156
    if-nez v16, :cond_10

    .line 157
    .line 158
    invoke-virtual {v10, v6}, Lz0/q;->e(I)Z

    .line 159
    .line 160
    .line 161
    move-result v16

    .line 162
    if-eqz v16, :cond_f

    .line 163
    .line 164
    const/high16 v16, 0x100000

    .line 165
    .line 166
    goto :goto_a

    .line 167
    :cond_f
    const/high16 v16, 0x80000

    .line 168
    .line 169
    :goto_a
    or-int v0, v0, v16

    .line 170
    .line 171
    :cond_10
    and-int/lit16 v3, v15, 0x80

    .line 172
    .line 173
    const/high16 v16, 0xc00000

    .line 174
    .line 175
    if-eqz v3, :cond_11

    .line 176
    .line 177
    or-int v0, v0, v16

    .line 178
    .line 179
    move/from16 v5, p7

    .line 180
    .line 181
    goto :goto_c

    .line 182
    :cond_11
    and-int v16, v14, v16

    .line 183
    .line 184
    move/from16 v5, p7

    .line 185
    .line 186
    if-nez v16, :cond_13

    .line 187
    .line 188
    invoke-virtual {v10, v5}, Lz0/q;->e(I)Z

    .line 189
    .line 190
    .line 191
    move-result v17

    .line 192
    if-eqz v17, :cond_12

    .line 193
    .line 194
    const/high16 v17, 0x800000

    .line 195
    .line 196
    goto :goto_b

    .line 197
    :cond_12
    const/high16 v17, 0x400000

    .line 198
    .line 199
    :goto_b
    or-int v0, v0, v17

    .line 200
    .line 201
    :cond_13
    :goto_c
    move/from16 v17, v0

    .line 202
    .line 203
    and-int/lit16 v0, v15, 0x100

    .line 204
    .line 205
    const/high16 v18, 0x6000000

    .line 206
    .line 207
    if-eqz v0, :cond_15

    .line 208
    .line 209
    or-int v17, v17, v18

    .line 210
    .line 211
    :cond_14
    move/from16 v18, v0

    .line 212
    .line 213
    move-object/from16 v0, p8

    .line 214
    .line 215
    goto :goto_e

    .line 216
    :cond_15
    and-int v18, v14, v18

    .line 217
    .line 218
    if-nez v18, :cond_14

    .line 219
    .line 220
    move/from16 v18, v0

    .line 221
    .line 222
    move-object/from16 v0, p8

    .line 223
    .line 224
    invoke-virtual {v10, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v19

    .line 228
    if-eqz v19, :cond_16

    .line 229
    .line 230
    const/high16 v19, 0x4000000

    .line 231
    .line 232
    goto :goto_d

    .line 233
    :cond_16
    const/high16 v19, 0x2000000

    .line 234
    .line 235
    :goto_d
    or-int v17, v17, v19

    .line 236
    .line 237
    :goto_e
    and-int/lit16 v0, v15, 0x200

    .line 238
    .line 239
    move/from16 v19, v0

    .line 240
    .line 241
    const/4 v0, 0x0

    .line 242
    const/high16 v20, 0x30000000

    .line 243
    .line 244
    if-eqz v19, :cond_17

    .line 245
    .line 246
    or-int v17, v17, v20

    .line 247
    .line 248
    goto :goto_11

    .line 249
    :cond_17
    and-int v19, v14, v20

    .line 250
    .line 251
    if-nez v19, :cond_1a

    .line 252
    .line 253
    const/high16 v19, 0x40000000    # 2.0f

    .line 254
    .line 255
    and-int v19, v14, v19

    .line 256
    .line 257
    if-nez v19, :cond_18

    .line 258
    .line 259
    invoke-virtual {v10, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v19

    .line 263
    goto :goto_f

    .line 264
    :cond_18
    invoke-virtual {v10, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result v19

    .line 268
    :goto_f
    if-eqz v19, :cond_19

    .line 269
    .line 270
    const/high16 v19, 0x20000000

    .line 271
    .line 272
    goto :goto_10

    .line 273
    :cond_19
    const/high16 v19, 0x10000000

    .line 274
    .line 275
    :goto_10
    or-int v17, v17, v19

    .line 276
    .line 277
    :cond_1a
    :goto_11
    const v19, 0x12492493

    .line 278
    .line 279
    .line 280
    and-int v0, v17, v19

    .line 281
    .line 282
    move/from16 v19, v3

    .line 283
    .line 284
    const v3, 0x12492492

    .line 285
    .line 286
    .line 287
    if-eq v0, v3, :cond_1b

    .line 288
    .line 289
    const/4 v0, 0x1

    .line 290
    goto :goto_12

    .line 291
    :cond_1b
    const/4 v0, 0x0

    .line 292
    :goto_12
    and-int/lit8 v3, v17, 0x1

    .line 293
    .line 294
    invoke-virtual {v10, v3, v0}, Lz0/q;->s(IZ)Z

    .line 295
    .line 296
    .line 297
    move-result v0

    .line 298
    if-eqz v0, :cond_31

    .line 299
    .line 300
    if-eqz v4, :cond_1c

    .line 301
    .line 302
    const/16 v21, 0x0

    .line 303
    .line 304
    goto :goto_13

    .line 305
    :cond_1c
    move-object/from16 v21, v7

    .line 306
    .line 307
    :goto_13
    if-eqz v8, :cond_1d

    .line 308
    .line 309
    const/4 v11, 0x1

    .line 310
    :cond_1d
    if-eqz v12, :cond_1e

    .line 311
    .line 312
    const/4 v7, 0x1

    .line 313
    goto :goto_14

    .line 314
    :cond_1e
    move/from16 v7, p5

    .line 315
    .line 316
    :goto_14
    move v8, v7

    .line 317
    if-eqz v19, :cond_1f

    .line 318
    .line 319
    const/4 v7, 0x1

    .line 320
    goto :goto_15

    .line 321
    :cond_1f
    move v7, v5

    .line 322
    :goto_15
    if-eqz v18, :cond_20

    .line 323
    .line 324
    const/4 v12, 0x0

    .line 325
    goto :goto_16

    .line 326
    :cond_20
    move-object/from16 v12, p8

    .line 327
    .line 328
    :goto_16
    invoke-static {v7, v6}, Lb0/I0;->a(II)V

    .line 329
    .line 330
    .line 331
    sget-object v0, Lp0/a0;->a:Lz0/T;

    .line 332
    .line 333
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    check-cast v0, Lp0/Z;

    .line 338
    .line 339
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 340
    .line 341
    if-eqz v0, :cond_25

    .line 342
    .line 343
    const v4, 0x153e95a3

    .line 344
    .line 345
    .line 346
    invoke-virtual {v10, v4}, Lz0/q;->P(I)V

    .line 347
    .line 348
    .line 349
    sget-object v4, Lp0/B0;->a:Lz0/T;

    .line 350
    .line 351
    invoke-virtual {v10, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v4

    .line 355
    check-cast v4, Lp0/A0;

    .line 356
    .line 357
    iget-wide v4, v4, Lp0/A0;->b:J

    .line 358
    .line 359
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v13

    .line 363
    new-instance v6, Lb0/P;

    .line 364
    .line 365
    move/from16 v19, v7

    .line 366
    .line 367
    const/4 v7, 0x0

    .line 368
    invoke-direct {v6, v0, v7}, Lb0/P;-><init>(Ljava/lang/Object;I)V

    .line 369
    .line 370
    .line 371
    new-instance v7, LQ9/k;

    .line 372
    .line 373
    move/from16 p3, v8

    .line 374
    .line 375
    const/4 v8, 0x3

    .line 376
    invoke-direct {v7, v8}, LQ9/k;-><init>(I)V

    .line 377
    .line 378
    .line 379
    new-instance v8, LL0/u;

    .line 380
    .line 381
    invoke-direct {v8, v6, v7}, LL0/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v10, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    move-result v6

    .line 388
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v7

    .line 392
    if-nez v6, :cond_21

    .line 393
    .line 394
    if-ne v7, v3, :cond_22

    .line 395
    .line 396
    :cond_21
    new-instance v7, LO/l;

    .line 397
    .line 398
    const/4 v6, 0x3

    .line 399
    invoke-direct {v7, v0, v6}, LO/l;-><init>(Ljava/lang/Object;I)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v10, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 403
    .line 404
    .line 405
    :cond_22
    check-cast v7, Loi/a;

    .line 406
    .line 407
    const/4 v6, 0x0

    .line 408
    invoke-static {v13, v8, v7, v10, v6}, LL0/d;->b([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v7

    .line 412
    check-cast v7, Ljava/lang/Number;

    .line 413
    .line 414
    invoke-virtual {v7}, Ljava/lang/Number;->longValue()J

    .line 415
    .line 416
    .line 417
    move-result-wide v6

    .line 418
    invoke-virtual {v10, v6, v7}, Lz0/q;->f(J)Z

    .line 419
    .line 420
    .line 421
    move-result v8

    .line 422
    invoke-virtual {v10, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 423
    .line 424
    .line 425
    move-result v13

    .line 426
    or-int/2addr v8, v13

    .line 427
    invoke-virtual {v10, v4, v5}, Lz0/q;->f(J)Z

    .line 428
    .line 429
    .line 430
    move-result v13

    .line 431
    or-int/2addr v8, v13

    .line 432
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v13

    .line 436
    if-nez v8, :cond_23

    .line 437
    .line 438
    if-ne v13, v3, :cond_24

    .line 439
    .line 440
    :cond_23
    new-instance v22, Lo0/i;

    .line 441
    .line 442
    move-object/from16 v25, v0

    .line 443
    .line 444
    move-wide/from16 v26, v4

    .line 445
    .line 446
    move-wide/from16 v23, v6

    .line 447
    .line 448
    invoke-direct/range {v22 .. v27}, Lo0/i;-><init>(JLp0/Z;J)V

    .line 449
    .line 450
    .line 451
    move-object/from16 v13, v22

    .line 452
    .line 453
    invoke-virtual {v10, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 454
    .line 455
    .line 456
    :cond_24
    move-object v0, v13

    .line 457
    check-cast v0, Lo0/i;

    .line 458
    .line 459
    const/4 v6, 0x0

    .line 460
    invoke-virtual {v10, v6}, Lz0/q;->Y(Z)V

    .line 461
    .line 462
    .line 463
    move-object/from16 v20, v0

    .line 464
    .line 465
    goto :goto_17

    .line 466
    :cond_25
    move/from16 v19, v7

    .line 467
    .line 468
    move/from16 p3, v8

    .line 469
    .line 470
    const/4 v6, 0x0

    .line 471
    const v0, 0x1546143f    # 4.0001753E-26f

    .line 472
    .line 473
    .line 474
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v10, v6}, Lz0/q;->Y(Z)V

    .line 478
    .line 479
    .line 480
    const/16 v20, 0x0

    .line 481
    .line 482
    :goto_17
    sget-object v0, Lp1/o0;->k:Lz0/E1;

    .line 483
    .line 484
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    move-object v5, v0

    .line 489
    check-cast v5, LD1/f$a;

    .line 490
    .line 491
    and-int/lit8 v0, v17, 0xe

    .line 492
    .line 493
    shr-int/lit8 v4, v17, 0x3

    .line 494
    .line 495
    and-int/lit8 v4, v4, 0x70

    .line 496
    .line 497
    or-int/2addr v0, v4

    .line 498
    sget-object v4, Lb0/V;->a:Lz0/E1;

    .line 499
    .line 500
    invoke-virtual {v10, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    move-result-object v4

    .line 504
    move-object v6, v4

    .line 505
    check-cast v6, Ljava/util/concurrent/Executor;

    .line 506
    .line 507
    if-eqz v6, :cond_2e

    .line 508
    .line 509
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 510
    .line 511
    .line 512
    move-result v4

    .line 513
    invoke-static {v4}, Lb0/V;->b(I)Z

    .line 514
    .line 515
    .line 516
    move-result v4

    .line 517
    if-eqz v4, :cond_2e

    .line 518
    .line 519
    const v4, 0x4ac2b5df    # 6380271.5f

    .line 520
    .line 521
    .line 522
    invoke-virtual {v10, v4}, Lz0/q;->P(I)V

    .line 523
    .line 524
    .line 525
    sget-object v4, Lp1/o0;->n:Lz0/E1;

    .line 526
    .line 527
    invoke-virtual {v10, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    move-result-object v4

    .line 531
    check-cast v4, LO1/n;

    .line 532
    .line 533
    sget-object v7, Lp1/o0;->h:Lz0/E1;

    .line 534
    .line 535
    invoke-virtual {v10, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v7

    .line 539
    check-cast v7, LO1/c;

    .line 540
    .line 541
    and-int/lit8 v8, v0, 0x70

    .line 542
    .line 543
    xor-int/lit8 v8, v8, 0x30

    .line 544
    .line 545
    const/16 v13, 0x20

    .line 546
    .line 547
    if-le v8, v13, :cond_26

    .line 548
    .line 549
    :try_start_0
    invoke-virtual {v10, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 550
    .line 551
    .line 552
    move-result v8

    .line 553
    if-nez v8, :cond_27

    .line 554
    .line 555
    :cond_26
    and-int/lit8 v8, v0, 0x30

    .line 556
    .line 557
    if-ne v8, v13, :cond_28

    .line 558
    .line 559
    :cond_27
    const/4 v8, 0x1

    .line 560
    goto :goto_18

    .line 561
    :cond_28
    const/4 v8, 0x0

    .line 562
    :goto_18
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 563
    .line 564
    .line 565
    move-result v13

    .line 566
    invoke-virtual {v10, v13}, Lz0/q;->e(I)Z

    .line 567
    .line 568
    .line 569
    move-result v13

    .line 570
    or-int/2addr v8, v13

    .line 571
    and-int/lit8 v13, v0, 0xe

    .line 572
    .line 573
    xor-int/lit8 v13, v13, 0x6

    .line 574
    .line 575
    move/from16 p4, v0

    .line 576
    .line 577
    const/4 v0, 0x4

    .line 578
    if-le v13, v0, :cond_29

    .line 579
    .line 580
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 581
    .line 582
    .line 583
    move-result v13

    .line 584
    if-nez v13, :cond_2a

    .line 585
    .line 586
    :cond_29
    and-int/lit8 v13, p4, 0x6

    .line 587
    .line 588
    if-ne v13, v0, :cond_2b

    .line 589
    .line 590
    :cond_2a
    const/4 v0, 0x1

    .line 591
    goto :goto_19

    .line 592
    :cond_2b
    const/4 v0, 0x0

    .line 593
    :goto_19
    or-int/2addr v0, v8

    .line 594
    invoke-virtual {v10, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 595
    .line 596
    .line 597
    move-result v8

    .line 598
    or-int/2addr v0, v8

    .line 599
    invoke-virtual {v10, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 600
    .line 601
    .line 602
    move-result v8

    .line 603
    or-int/2addr v0, v8

    .line 604
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 605
    .line 606
    .line 607
    move-result-object v8

    .line 608
    if-nez v0, :cond_2c

    .line 609
    .line 610
    if-ne v8, v3, :cond_2d

    .line 611
    .line 612
    :cond_2c
    new-instance v0, Lb0/U;

    .line 613
    .line 614
    move-object v3, v1

    .line 615
    move-object v1, v2

    .line 616
    move-object v2, v4

    .line 617
    move-object v4, v7

    .line 618
    invoke-direct/range {v0 .. v5}, Lb0/U;-><init>(Lz1/X;LO1/n;Ljava/lang/String;LO1/c;LD1/f$a;)V

    .line 619
    .line 620
    .line 621
    invoke-virtual {v10, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 622
    .line 623
    .line 624
    move-object v8, v0

    .line 625
    :cond_2d
    check-cast v8, Ljava/lang/Runnable;

    .line 626
    .line 627
    invoke-interface {v6, v8}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 628
    .line 629
    .line 630
    :catch_0
    const/4 v6, 0x0

    .line 631
    :goto_1a
    invoke-virtual {v10, v6}, Lz0/q;->Y(Z)V

    .line 632
    .line 633
    .line 634
    goto :goto_1b

    .line 635
    :cond_2e
    const/4 v6, 0x0

    .line 636
    const v0, 0x4a909e87    # 4738883.5f

    .line 637
    .line 638
    .line 639
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 640
    .line 641
    .line 642
    goto :goto_1a

    .line 643
    :goto_1b
    if-nez v20, :cond_2f

    .line 644
    .line 645
    if-nez v21, :cond_2f

    .line 646
    .line 647
    const v0, 0x1554c093

    .line 648
    .line 649
    .line 650
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 651
    .line 652
    .line 653
    invoke-virtual {v10, v6}, Lz0/q;->Y(Z)V

    .line 654
    .line 655
    .line 656
    new-instance v0, Lo0/p;

    .line 657
    .line 658
    move-object/from16 v1, p0

    .line 659
    .line 660
    move-object/from16 v2, p2

    .line 661
    .line 662
    move/from16 v6, p6

    .line 663
    .line 664
    move-object v3, v5

    .line 665
    move v4, v11

    .line 666
    move-object v8, v12

    .line 667
    move/from16 v7, v19

    .line 668
    .line 669
    move/from16 v5, p3

    .line 670
    .line 671
    invoke-direct/range {v0 .. v8}, Lo0/p;-><init>(Ljava/lang/String;Lz1/X;LD1/f$a;IZIILV0/C;)V

    .line 672
    .line 673
    .line 674
    move-object/from16 v28, v1

    .line 675
    .line 676
    move-object v1, v0

    .line 677
    move-object/from16 v0, v28

    .line 678
    .line 679
    invoke-interface {v9, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 680
    .line 681
    .line 682
    move-result-object v1

    .line 683
    move-object v14, v10

    .line 684
    move-object/from16 v3, v21

    .line 685
    .line 686
    goto :goto_1c

    .line 687
    :cond_2f
    move-object/from16 v0, p0

    .line 688
    .line 689
    move/from16 v5, p3

    .line 690
    .line 691
    move v4, v11

    .line 692
    move-object v8, v12

    .line 693
    move/from16 v7, v19

    .line 694
    .line 695
    const v1, 0x154aedf1

    .line 696
    .line 697
    .line 698
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 699
    .line 700
    .line 701
    new-instance v1, Lz1/c;

    .line 702
    .line 703
    invoke-direct {v1, v0}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 704
    .line 705
    .line 706
    sget-object v2, Lp1/o0;->k:Lz0/E1;

    .line 707
    .line 708
    invoke-virtual {v10, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    move-result-object v2

    .line 712
    check-cast v2, LD1/f$a;

    .line 713
    .line 714
    const/4 v13, 0x0

    .line 715
    const/4 v9, 0x0

    .line 716
    move-object v3, v10

    .line 717
    const/4 v10, 0x0

    .line 718
    move-object/from16 v0, p1

    .line 719
    .line 720
    move-object v14, v3

    .line 721
    move v15, v6

    .line 722
    move-object v12, v8

    .line 723
    move-object/from16 v11, v20

    .line 724
    .line 725
    move-object/from16 v3, v21

    .line 726
    .line 727
    move/from16 v6, p6

    .line 728
    .line 729
    move-object v8, v2

    .line 730
    move-object/from16 v2, p2

    .line 731
    .line 732
    invoke-static/range {v0 .. v13}, Lb0/S;->e(LO0/i;Lz1/c;Lz1/X;Loi/l;IZIILD1/f$a;Ljava/util/List;Loi/l;Lo0/i;LV0/C;Loi/l;)LO0/i;

    .line 733
    .line 734
    .line 735
    move-result-object v1

    .line 736
    move-object v8, v12

    .line 737
    invoke-virtual {v14, v15}, Lz0/q;->Y(Z)V

    .line 738
    .line 739
    .line 740
    :goto_1c
    sget-object v0, Lb0/E0;->a:Lb0/E0;

    .line 741
    .line 742
    iget-wide v9, v14, Lz0/q;->T:J

    .line 743
    .line 744
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 745
    .line 746
    .line 747
    move-result v2

    .line 748
    invoke-static {v1, v14}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 749
    .line 750
    .line 751
    move-result-object v1

    .line 752
    invoke-virtual {v14}, Lz0/q;->T()Lz0/J0;

    .line 753
    .line 754
    .line 755
    move-result-object v6

    .line 756
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 757
    .line 758
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 759
    .line 760
    .line 761
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 762
    .line 763
    invoke-virtual {v14}, Lz0/q;->G()V

    .line 764
    .line 765
    .line 766
    iget-boolean v10, v14, Lz0/q;->S:Z

    .line 767
    .line 768
    if-eqz v10, :cond_30

    .line 769
    .line 770
    invoke-virtual {v14, v9}, Lz0/q;->H(Loi/a;)V

    .line 771
    .line 772
    .line 773
    goto :goto_1d

    .line 774
    :cond_30
    invoke-virtual {v14}, Lz0/q;->r()V

    .line 775
    .line 776
    .line 777
    :goto_1d
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 778
    .line 779
    invoke-static {v0, v9, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 780
    .line 781
    .line 782
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 783
    .line 784
    invoke-static {v6, v0, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 785
    .line 786
    .line 787
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 788
    .line 789
    invoke-static {v14, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 790
    .line 791
    .line 792
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 793
    .line 794
    invoke-static {v1, v0, v14}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 795
    .line 796
    .line 797
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 798
    .line 799
    .line 800
    move-result-object v0

    .line 801
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 802
    .line 803
    invoke-static {v14, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 804
    .line 805
    .line 806
    const/4 v0, 0x1

    .line 807
    invoke-virtual {v14, v0}, Lz0/q;->Y(Z)V

    .line 808
    .line 809
    .line 810
    move v6, v5

    .line 811
    move-object v9, v8

    .line 812
    move v5, v4

    .line 813
    move v8, v7

    .line 814
    move-object v4, v3

    .line 815
    goto :goto_1e

    .line 816
    :cond_31
    move-object v14, v10

    .line 817
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 818
    .line 819
    .line 820
    move/from16 v6, p5

    .line 821
    .line 822
    move-object/from16 v9, p8

    .line 823
    .line 824
    move v8, v5

    .line 825
    move-object v4, v7

    .line 826
    move v5, v11

    .line 827
    :goto_1e
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 828
    .line 829
    .line 830
    move-result-object v12

    .line 831
    if-eqz v12, :cond_32

    .line 832
    .line 833
    new-instance v0, Lb0/M;

    .line 834
    .line 835
    move-object/from16 v1, p0

    .line 836
    .line 837
    move-object/from16 v2, p1

    .line 838
    .line 839
    move-object/from16 v3, p2

    .line 840
    .line 841
    move/from16 v7, p6

    .line 842
    .line 843
    move/from16 v10, p10

    .line 844
    .line 845
    move/from16 v11, p11

    .line 846
    .line 847
    invoke-direct/range {v0 .. v11}, Lb0/M;-><init>(Ljava/lang/String;LO0/i;Lz1/X;Loi/l;IZIILV0/C;II)V

    .line 848
    .line 849
    .line 850
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 851
    .line 852
    :cond_32
    return-void
.end method

.method public static final c(LO0/i;Lz1/c;Loi/l;ZLjava/util/Map;Lz1/X;IZIILD1/f$a;Lo0/i;Loi/l;Lz0/n;II)V
    .locals 33

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v6, p2

    .line 4
    .line 5
    move/from16 v7, p3

    .line 6
    .line 7
    move-object/from16 v8, p4

    .line 8
    .line 9
    move/from16 v14, p14

    .line 10
    .line 11
    move/from16 v15, p15

    .line 12
    .line 13
    const v1, -0x7e46da9f

    .line 14
    .line 15
    .line 16
    move-object/from16 v2, p13

    .line 17
    .line 18
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    and-int/lit8 v1, v14, 0x6

    .line 23
    .line 24
    move-object/from16 v13, p0

    .line 25
    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v4, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    const/4 v1, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v1, 0x2

    .line 37
    :goto_0
    or-int/2addr v1, v14

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v1, v14

    .line 40
    :goto_1
    and-int/lit8 v3, v14, 0x30

    .line 41
    .line 42
    if-nez v3, :cond_3

    .line 43
    .line 44
    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    const/16 v3, 0x20

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v3, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v1, v3

    .line 56
    :cond_3
    and-int/lit16 v3, v14, 0x180

    .line 57
    .line 58
    const/16 v16, 0x80

    .line 59
    .line 60
    if-nez v3, :cond_5

    .line 61
    .line 62
    invoke-virtual {v4, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_4

    .line 67
    .line 68
    const/16 v3, 0x100

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    move/from16 v3, v16

    .line 72
    .line 73
    :goto_3
    or-int/2addr v1, v3

    .line 74
    :cond_5
    and-int/lit16 v3, v14, 0xc00

    .line 75
    .line 76
    const/16 v17, 0x400

    .line 77
    .line 78
    const/16 v18, 0x800

    .line 79
    .line 80
    if-nez v3, :cond_7

    .line 81
    .line 82
    invoke-virtual {v4, v7}, Lz0/q;->c(Z)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_6

    .line 87
    .line 88
    move/from16 v3, v18

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_6
    move/from16 v3, v17

    .line 92
    .line 93
    :goto_4
    or-int/2addr v1, v3

    .line 94
    :cond_7
    and-int/lit16 v3, v14, 0x6000

    .line 95
    .line 96
    const/16 v19, 0x2000

    .line 97
    .line 98
    const/16 v20, 0x4000

    .line 99
    .line 100
    if-nez v3, :cond_9

    .line 101
    .line 102
    invoke-virtual {v4, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-eqz v3, :cond_8

    .line 107
    .line 108
    move/from16 v3, v20

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_8
    move/from16 v3, v19

    .line 112
    .line 113
    :goto_5
    or-int/2addr v1, v3

    .line 114
    :cond_9
    const/high16 v3, 0x30000

    .line 115
    .line 116
    and-int/2addr v3, v14

    .line 117
    if-nez v3, :cond_b

    .line 118
    .line 119
    move-object/from16 v3, p5

    .line 120
    .line 121
    invoke-virtual {v4, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v21

    .line 125
    if-eqz v21, :cond_a

    .line 126
    .line 127
    const/high16 v21, 0x20000

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_a
    const/high16 v21, 0x10000

    .line 131
    .line 132
    :goto_6
    or-int v1, v1, v21

    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_b
    move-object/from16 v3, p5

    .line 136
    .line 137
    :goto_7
    const/high16 v21, 0x180000

    .line 138
    .line 139
    and-int v21, v14, v21

    .line 140
    .line 141
    move/from16 v9, p6

    .line 142
    .line 143
    const/16 v30, 0x3

    .line 144
    .line 145
    if-nez v21, :cond_d

    .line 146
    .line 147
    invoke-virtual {v4, v9}, Lz0/q;->e(I)Z

    .line 148
    .line 149
    .line 150
    move-result v21

    .line 151
    if-eqz v21, :cond_c

    .line 152
    .line 153
    const/high16 v21, 0x100000

    .line 154
    .line 155
    goto :goto_8

    .line 156
    :cond_c
    const/high16 v21, 0x80000

    .line 157
    .line 158
    :goto_8
    or-int v1, v1, v21

    .line 159
    .line 160
    :cond_d
    const/high16 v21, 0xc00000

    .line 161
    .line 162
    and-int v21, v14, v21

    .line 163
    .line 164
    move/from16 v12, p7

    .line 165
    .line 166
    if-nez v21, :cond_f

    .line 167
    .line 168
    invoke-virtual {v4, v12}, Lz0/q;->c(Z)Z

    .line 169
    .line 170
    .line 171
    move-result v22

    .line 172
    if-eqz v22, :cond_e

    .line 173
    .line 174
    const/high16 v22, 0x800000

    .line 175
    .line 176
    goto :goto_9

    .line 177
    :cond_e
    const/high16 v22, 0x400000

    .line 178
    .line 179
    :goto_9
    or-int v1, v1, v22

    .line 180
    .line 181
    :cond_f
    const/high16 v22, 0x6000000

    .line 182
    .line 183
    and-int v22, v14, v22

    .line 184
    .line 185
    move/from16 v11, p8

    .line 186
    .line 187
    const/16 v31, 0x1

    .line 188
    .line 189
    if-nez v22, :cond_11

    .line 190
    .line 191
    invoke-virtual {v4, v11}, Lz0/q;->e(I)Z

    .line 192
    .line 193
    .line 194
    move-result v22

    .line 195
    if-eqz v22, :cond_10

    .line 196
    .line 197
    const/high16 v22, 0x4000000

    .line 198
    .line 199
    goto :goto_a

    .line 200
    :cond_10
    const/high16 v22, 0x2000000

    .line 201
    .line 202
    :goto_a
    or-int v1, v1, v22

    .line 203
    .line 204
    :cond_11
    const/high16 v22, 0x30000000

    .line 205
    .line 206
    and-int v22, v14, v22

    .line 207
    .line 208
    move/from16 v10, p9

    .line 209
    .line 210
    if-nez v22, :cond_13

    .line 211
    .line 212
    invoke-virtual {v4, v10}, Lz0/q;->e(I)Z

    .line 213
    .line 214
    .line 215
    move-result v22

    .line 216
    if-eqz v22, :cond_12

    .line 217
    .line 218
    const/high16 v22, 0x20000000

    .line 219
    .line 220
    goto :goto_b

    .line 221
    :cond_12
    const/high16 v22, 0x10000000

    .line 222
    .line 223
    :goto_b
    or-int v1, v1, v22

    .line 224
    .line 225
    :cond_13
    and-int/lit8 v22, v15, 0x6

    .line 226
    .line 227
    move-object/from16 v5, p10

    .line 228
    .line 229
    if-nez v22, :cond_15

    .line 230
    .line 231
    invoke-virtual {v4, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v23

    .line 235
    if-eqz v23, :cond_14

    .line 236
    .line 237
    const/16 v23, 0x4

    .line 238
    .line 239
    goto :goto_c

    .line 240
    :cond_14
    const/16 v23, 0x2

    .line 241
    .line 242
    :goto_c
    or-int v23, v15, v23

    .line 243
    .line 244
    goto :goto_d

    .line 245
    :cond_15
    move/from16 v23, v15

    .line 246
    .line 247
    :goto_d
    and-int/lit8 v24, v15, 0x30

    .line 248
    .line 249
    move-object/from16 v2, p11

    .line 250
    .line 251
    if-nez v24, :cond_17

    .line 252
    .line 253
    invoke-virtual {v4, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v24

    .line 257
    if-eqz v24, :cond_16

    .line 258
    .line 259
    const/16 v22, 0x20

    .line 260
    .line 261
    goto :goto_e

    .line 262
    :cond_16
    const/16 v22, 0x10

    .line 263
    .line 264
    :goto_e
    or-int v23, v23, v22

    .line 265
    .line 266
    :cond_17
    move/from16 v22, v1

    .line 267
    .line 268
    and-int/lit16 v1, v15, 0x180

    .line 269
    .line 270
    const/4 v7, 0x0

    .line 271
    if-nez v1, :cond_19

    .line 272
    .line 273
    invoke-virtual {v4, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v1

    .line 277
    if-eqz v1, :cond_18

    .line 278
    .line 279
    const/16 v16, 0x100

    .line 280
    .line 281
    :cond_18
    or-int v23, v23, v16

    .line 282
    .line 283
    :cond_19
    and-int/lit16 v1, v15, 0xc00

    .line 284
    .line 285
    if-nez v1, :cond_1b

    .line 286
    .line 287
    move-object/from16 v1, p12

    .line 288
    .line 289
    invoke-virtual {v4, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v16

    .line 293
    if-eqz v16, :cond_1a

    .line 294
    .line 295
    move/from16 v17, v18

    .line 296
    .line 297
    :cond_1a
    or-int v23, v23, v17

    .line 298
    .line 299
    goto :goto_f

    .line 300
    :cond_1b
    move-object/from16 v1, p12

    .line 301
    .line 302
    :goto_f
    and-int/lit16 v7, v15, 0x6000

    .line 303
    .line 304
    const/4 v1, 0x0

    .line 305
    if-nez v7, :cond_1e

    .line 306
    .line 307
    const v7, 0x8000

    .line 308
    .line 309
    .line 310
    and-int/2addr v7, v15

    .line 311
    if-nez v7, :cond_1c

    .line 312
    .line 313
    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v7

    .line 317
    goto :goto_10

    .line 318
    :cond_1c
    invoke-virtual {v4, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    move-result v7

    .line 322
    :goto_10
    if-eqz v7, :cond_1d

    .line 323
    .line 324
    move/from16 v19, v20

    .line 325
    .line 326
    :cond_1d
    or-int v23, v23, v19

    .line 327
    .line 328
    :cond_1e
    move/from16 v7, v23

    .line 329
    .line 330
    const v16, 0x12492493

    .line 331
    .line 332
    .line 333
    and-int v1, v22, v16

    .line 334
    .line 335
    const v2, 0x12492492

    .line 336
    .line 337
    .line 338
    if-ne v1, v2, :cond_20

    .line 339
    .line 340
    and-int/lit16 v1, v7, 0x2493

    .line 341
    .line 342
    const/16 v2, 0x2492

    .line 343
    .line 344
    if-eq v1, v2, :cond_1f

    .line 345
    .line 346
    goto :goto_11

    .line 347
    :cond_1f
    const/4 v1, 0x0

    .line 348
    goto :goto_12

    .line 349
    :cond_20
    :goto_11
    move/from16 v1, v31

    .line 350
    .line 351
    :goto_12
    and-int/lit8 v2, v22, 0x1

    .line 352
    .line 353
    invoke-virtual {v4, v2, v1}, Lz0/q;->s(IZ)Z

    .line 354
    .line 355
    .line 356
    move-result v1

    .line 357
    if-eqz v1, :cond_47

    .line 358
    .line 359
    invoke-static {v0}, LD1/c;->o(Lz1/c;)Z

    .line 360
    .line 361
    .line 362
    move-result v1

    .line 363
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 364
    .line 365
    if-eqz v1, :cond_24

    .line 366
    .line 367
    const v1, 0x8ae5063

    .line 368
    .line 369
    .line 370
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 371
    .line 372
    .line 373
    and-int/lit8 v1, v22, 0x70

    .line 374
    .line 375
    const/16 v3, 0x20

    .line 376
    .line 377
    if-ne v1, v3, :cond_21

    .line 378
    .line 379
    move/from16 v1, v31

    .line 380
    .line 381
    goto :goto_13

    .line 382
    :cond_21
    const/4 v1, 0x0

    .line 383
    :goto_13
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v3

    .line 387
    if-nez v1, :cond_22

    .line 388
    .line 389
    if-ne v3, v2, :cond_23

    .line 390
    .line 391
    :cond_22
    new-instance v3, Lb0/T1;

    .line 392
    .line 393
    invoke-direct {v3, v0}, Lb0/T1;-><init>(Lz1/c;)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v4, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    :cond_23
    check-cast v3, Lb0/T1;

    .line 400
    .line 401
    const/4 v1, 0x0

    .line 402
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 403
    .line 404
    .line 405
    move-object v1, v3

    .line 406
    goto :goto_14

    .line 407
    :cond_24
    const/4 v1, 0x0

    .line 408
    const v3, 0x8af50dc

    .line 409
    .line 410
    .line 411
    invoke-virtual {v4, v3}, Lz0/q;->P(I)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 415
    .line 416
    .line 417
    const/4 v1, 0x0

    .line 418
    :goto_14
    invoke-static {v0}, LD1/c;->o(Lz1/c;)Z

    .line 419
    .line 420
    .line 421
    move-result v3

    .line 422
    if-eqz v3, :cond_28

    .line 423
    .line 424
    const v3, 0x8b25723

    .line 425
    .line 426
    .line 427
    invoke-virtual {v4, v3}, Lz0/q;->P(I)V

    .line 428
    .line 429
    .line 430
    and-int/lit8 v3, v22, 0x70

    .line 431
    .line 432
    const/16 v5, 0x20

    .line 433
    .line 434
    if-ne v3, v5, :cond_25

    .line 435
    .line 436
    move/from16 v3, v31

    .line 437
    .line 438
    goto :goto_15

    .line 439
    :cond_25
    const/4 v3, 0x0

    .line 440
    :goto_15
    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 441
    .line 442
    .line 443
    move-result v5

    .line 444
    or-int/2addr v3, v5

    .line 445
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v5

    .line 449
    if-nez v3, :cond_27

    .line 450
    .line 451
    if-ne v5, v2, :cond_26

    .line 452
    .line 453
    goto :goto_16

    .line 454
    :cond_26
    const/4 v3, 0x0

    .line 455
    goto :goto_17

    .line 456
    :cond_27
    :goto_16
    new-instance v5, Lb0/Q;

    .line 457
    .line 458
    const/4 v3, 0x0

    .line 459
    invoke-direct {v5, v1, v3, v0}, Lb0/Q;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v4, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    :goto_17
    check-cast v5, Loi/a;

    .line 466
    .line 467
    invoke-virtual {v4, v3}, Lz0/q;->Y(Z)V

    .line 468
    .line 469
    .line 470
    :goto_18
    move-object/from16 v16, v5

    .line 471
    .line 472
    goto :goto_1a

    .line 473
    :cond_28
    const v3, 0x8b3d321

    .line 474
    .line 475
    .line 476
    invoke-virtual {v4, v3}, Lz0/q;->P(I)V

    .line 477
    .line 478
    .line 479
    and-int/lit8 v3, v22, 0x70

    .line 480
    .line 481
    const/16 v5, 0x20

    .line 482
    .line 483
    if-ne v3, v5, :cond_29

    .line 484
    .line 485
    move/from16 v3, v31

    .line 486
    .line 487
    goto :goto_19

    .line 488
    :cond_29
    const/4 v3, 0x0

    .line 489
    :goto_19
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v5

    .line 493
    if-nez v3, :cond_2a

    .line 494
    .line 495
    if-ne v5, v2, :cond_2b

    .line 496
    .line 497
    :cond_2a
    new-instance v5, LFj/m;

    .line 498
    .line 499
    const/4 v3, 0x5

    .line 500
    invoke-direct {v5, v0, v3}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 501
    .line 502
    .line 503
    invoke-virtual {v4, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 504
    .line 505
    .line 506
    :cond_2b
    check-cast v5, Loi/a;

    .line 507
    .line 508
    const/4 v3, 0x0

    .line 509
    invoke-virtual {v4, v3}, Lz0/q;->Y(Z)V

    .line 510
    .line 511
    .line 512
    goto :goto_18

    .line 513
    :goto_1a
    if-eqz p3, :cond_34

    .line 514
    .line 515
    if-eqz v8, :cond_2c

    .line 516
    .line 517
    sget-object v3, Lb0/h;->a:Lkotlin/Pair;

    .line 518
    .line 519
    invoke-interface {v8}, Ljava/util/Map;->isEmpty()Z

    .line 520
    .line 521
    .line 522
    move-result v3

    .line 523
    if-eqz v3, :cond_2d

    .line 524
    .line 525
    :cond_2c
    move-object/from16 v18, v1

    .line 526
    .line 527
    move/from16 v19, v7

    .line 528
    .line 529
    goto/16 :goto_1f

    .line 530
    .line 531
    :cond_2d
    iget-object v3, v0, Lz1/c;->b:Ljava/lang/String;

    .line 532
    .line 533
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 534
    .line 535
    .line 536
    move-result v3

    .line 537
    iget-object v5, v0, Lz1/c;->a:Ljava/util/List;

    .line 538
    .line 539
    if-eqz v5, :cond_30

    .line 540
    .line 541
    new-instance v0, Ljava/util/ArrayList;

    .line 542
    .line 543
    move-object/from16 v18, v1

    .line 544
    .line 545
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 546
    .line 547
    .line 548
    move-result v1

    .line 549
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 550
    .line 551
    .line 552
    move-object v1, v5

    .line 553
    check-cast v1, Ljava/util/Collection;

    .line 554
    .line 555
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 556
    .line 557
    .line 558
    move-result v1

    .line 559
    move/from16 v19, v7

    .line 560
    .line 561
    const/4 v7, 0x0

    .line 562
    :goto_1b
    if-ge v7, v1, :cond_31

    .line 563
    .line 564
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object v20

    .line 568
    move/from16 p13, v1

    .line 569
    .line 570
    move-object/from16 v1, v20

    .line 571
    .line 572
    check-cast v1, Lz1/c$d;

    .line 573
    .line 574
    move-object/from16 v20, v5

    .line 575
    .line 576
    iget-object v5, v1, Lz1/c$d;->a:Ljava/lang/Object;

    .line 577
    .line 578
    instance-of v5, v5, Lz1/N;

    .line 579
    .line 580
    if-eqz v5, :cond_2f

    .line 581
    .line 582
    const-string v5, "androidx.compose.foundation.text.inlineContent"

    .line 583
    .line 584
    move/from16 v23, v7

    .line 585
    .line 586
    iget-object v7, v1, Lz1/c$d;->d:Ljava/lang/String;

    .line 587
    .line 588
    invoke-virtual {v5, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 589
    .line 590
    .line 591
    move-result v5

    .line 592
    if-eqz v5, :cond_2e

    .line 593
    .line 594
    iget v5, v1, Lz1/c$d;->b:I

    .line 595
    .line 596
    iget v9, v1, Lz1/c$d;->c:I

    .line 597
    .line 598
    const/4 v10, 0x0

    .line 599
    invoke-static {v10, v3, v5, v9}, Lz1/e;->b(IIII)Z

    .line 600
    .line 601
    .line 602
    move-result v24

    .line 603
    if-eqz v24, :cond_2e

    .line 604
    .line 605
    new-instance v10, Lz1/c$d;

    .line 606
    .line 607
    move/from16 v24, v3

    .line 608
    .line 609
    const-string v3, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation"

    .line 610
    .line 611
    iget-object v1, v1, Lz1/c$d;->a:Ljava/lang/Object;

    .line 612
    .line 613
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 614
    .line 615
    .line 616
    check-cast v1, Lz1/N;

    .line 617
    .line 618
    iget-object v1, v1, Lz1/N;->a:Ljava/lang/String;

    .line 619
    .line 620
    invoke-direct {v10, v1, v5, v9, v7}, Lz1/c$d;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 621
    .line 622
    .line 623
    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 624
    .line 625
    .line 626
    goto :goto_1c

    .line 627
    :cond_2e
    move/from16 v24, v3

    .line 628
    .line 629
    goto :goto_1c

    .line 630
    :cond_2f
    move/from16 v24, v3

    .line 631
    .line 632
    move/from16 v23, v7

    .line 633
    .line 634
    :goto_1c
    add-int/lit8 v7, v23, 0x1

    .line 635
    .line 636
    move/from16 v9, p6

    .line 637
    .line 638
    move/from16 v10, p9

    .line 639
    .line 640
    move/from16 v1, p13

    .line 641
    .line 642
    move-object/from16 v5, v20

    .line 643
    .line 644
    move/from16 v3, v24

    .line 645
    .line 646
    goto :goto_1b

    .line 647
    :cond_30
    move-object/from16 v18, v1

    .line 648
    .line 649
    move/from16 v19, v7

    .line 650
    .line 651
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 652
    .line 653
    :cond_31
    new-instance v1, Ljava/util/ArrayList;

    .line 654
    .line 655
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 656
    .line 657
    .line 658
    new-instance v3, Ljava/util/ArrayList;

    .line 659
    .line 660
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 661
    .line 662
    .line 663
    move-object v5, v0

    .line 664
    check-cast v5, Ljava/util/Collection;

    .line 665
    .line 666
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 667
    .line 668
    .line 669
    move-result v5

    .line 670
    const/4 v7, 0x0

    .line 671
    :goto_1d
    if-ge v7, v5, :cond_33

    .line 672
    .line 673
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v9

    .line 677
    check-cast v9, Lz1/c$d;

    .line 678
    .line 679
    iget-object v10, v9, Lz1/c$d;->a:Ljava/lang/Object;

    .line 680
    .line 681
    invoke-interface {v8, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 682
    .line 683
    .line 684
    move-result-object v10

    .line 685
    check-cast v10, Lb0/L0;

    .line 686
    .line 687
    move-object/from16 p13, v0

    .line 688
    .line 689
    if-eqz v10, :cond_32

    .line 690
    .line 691
    new-instance v0, Lz1/c$d;

    .line 692
    .line 693
    move/from16 v20, v5

    .line 694
    .line 695
    iget-object v5, v10, Lb0/L0;->a:Lz1/A;

    .line 696
    .line 697
    move/from16 v23, v7

    .line 698
    .line 699
    iget v7, v9, Lz1/c$d;->b:I

    .line 700
    .line 701
    iget v9, v9, Lz1/c$d;->c:I

    .line 702
    .line 703
    invoke-direct {v0, v7, v9, v5}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 704
    .line 705
    .line 706
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 707
    .line 708
    .line 709
    new-instance v0, Lz1/c$d;

    .line 710
    .line 711
    iget-object v5, v10, Lb0/L0;->b:LH0/h;

    .line 712
    .line 713
    invoke-direct {v0, v7, v9, v5}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 714
    .line 715
    .line 716
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 717
    .line 718
    .line 719
    goto :goto_1e

    .line 720
    :cond_32
    move/from16 v20, v5

    .line 721
    .line 722
    move/from16 v23, v7

    .line 723
    .line 724
    :goto_1e
    add-int/lit8 v7, v23, 0x1

    .line 725
    .line 726
    move-object/from16 v0, p13

    .line 727
    .line 728
    move/from16 v5, v20

    .line 729
    .line 730
    goto :goto_1d

    .line 731
    :cond_33
    new-instance v0, Lkotlin/Pair;

    .line 732
    .line 733
    invoke-direct {v0, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 734
    .line 735
    .line 736
    goto :goto_20

    .line 737
    :goto_1f
    sget-object v0, Lb0/h;->a:Lkotlin/Pair;

    .line 738
    .line 739
    :goto_20
    const/4 v1, 0x0

    .line 740
    goto :goto_21

    .line 741
    :cond_34
    move-object/from16 v18, v1

    .line 742
    .line 743
    move/from16 v19, v7

    .line 744
    .line 745
    new-instance v0, Lkotlin/Pair;

    .line 746
    .line 747
    const/4 v1, 0x0

    .line 748
    invoke-direct {v0, v1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 749
    .line 750
    .line 751
    :goto_21
    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 752
    .line 753
    .line 754
    move-result-object v3

    .line 755
    check-cast v3, Ljava/util/List;

    .line 756
    .line 757
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 758
    .line 759
    .line 760
    move-result-object v0

    .line 761
    move-object v7, v0

    .line 762
    check-cast v7, Ljava/util/List;

    .line 763
    .line 764
    if-eqz p3, :cond_36

    .line 765
    .line 766
    const v0, 0x8b8a5ec

    .line 767
    .line 768
    .line 769
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 770
    .line 771
    .line 772
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 773
    .line 774
    .line 775
    move-result-object v0

    .line 776
    if-ne v0, v2, :cond_35

    .line 777
    .line 778
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 779
    .line 780
    .line 781
    move-result-object v0

    .line 782
    invoke-virtual {v4, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 783
    .line 784
    .line 785
    :cond_35
    check-cast v0, Lz0/t0;

    .line 786
    .line 787
    const/4 v10, 0x0

    .line 788
    invoke-virtual {v4, v10}, Lz0/q;->Y(Z)V

    .line 789
    .line 790
    .line 791
    move-object v9, v0

    .line 792
    goto :goto_22

    .line 793
    :cond_36
    const/4 v10, 0x0

    .line 794
    const v0, 0x8b9fcbc    # 1.11937E-33f

    .line 795
    .line 796
    .line 797
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 798
    .line 799
    .line 800
    invoke-virtual {v4, v10}, Lz0/q;->Y(Z)V

    .line 801
    .line 802
    .line 803
    move-object v9, v1

    .line 804
    :goto_22
    if-eqz p3, :cond_39

    .line 805
    .line 806
    const v0, 0x8bb68fd

    .line 807
    .line 808
    .line 809
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 810
    .line 811
    .line 812
    invoke-virtual {v4, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 813
    .line 814
    .line 815
    move-result v0

    .line 816
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 817
    .line 818
    .line 819
    move-result-object v1

    .line 820
    if-nez v0, :cond_37

    .line 821
    .line 822
    if-ne v1, v2, :cond_38

    .line 823
    .line 824
    :cond_37
    new-instance v1, LFj/n;

    .line 825
    .line 826
    move/from16 v0, v31

    .line 827
    .line 828
    invoke-direct {v1, v9, v0}, LFj/n;-><init>(Ljava/lang/Object;I)V

    .line 829
    .line 830
    .line 831
    invoke-virtual {v4, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 832
    .line 833
    .line 834
    :cond_38
    check-cast v1, Loi/l;

    .line 835
    .line 836
    const/4 v10, 0x0

    .line 837
    invoke-virtual {v4, v10}, Lz0/q;->Y(Z)V

    .line 838
    .line 839
    .line 840
    :goto_23
    move-object/from16 v26, v1

    .line 841
    .line 842
    goto :goto_24

    .line 843
    :cond_39
    const/4 v10, 0x0

    .line 844
    const v0, 0x8bc7ffc

    .line 845
    .line 846
    .line 847
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 848
    .line 849
    .line 850
    invoke-virtual {v4, v10}, Lz0/q;->Y(Z)V

    .line 851
    .line 852
    .line 853
    goto :goto_23

    .line 854
    :goto_24
    shr-int/lit8 v0, v22, 0x3

    .line 855
    .line 856
    and-int/lit8 v10, v0, 0xe

    .line 857
    .line 858
    shr-int/lit8 v0, v22, 0xc

    .line 859
    .line 860
    and-int/lit8 v0, v0, 0x70

    .line 861
    .line 862
    or-int/2addr v0, v10

    .line 863
    shl-int/lit8 v1, v19, 0x6

    .line 864
    .line 865
    and-int/lit16 v1, v1, 0x380

    .line 866
    .line 867
    or-int v5, v0, v1

    .line 868
    .line 869
    move-object/from16 v0, p1

    .line 870
    .line 871
    move-object/from16 v1, p5

    .line 872
    .line 873
    move-object v11, v2

    .line 874
    move-object/from16 v12, v18

    .line 875
    .line 876
    move/from16 v8, v22

    .line 877
    .line 878
    move-object/from16 v2, p10

    .line 879
    .line 880
    invoke-static/range {v0 .. v5}, Lb0/V;->a(Lz1/c;Lz1/X;LD1/f$a;Ljava/util/List;Lz0/n;I)V

    .line 881
    .line 882
    .line 883
    invoke-interface/range {v16 .. v16}, Loi/a;->invoke()Ljava/lang/Object;

    .line 884
    .line 885
    .line 886
    move-result-object v1

    .line 887
    move-object/from16 v17, v1

    .line 888
    .line 889
    check-cast v17, Lz1/c;

    .line 890
    .line 891
    invoke-virtual {v4, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 892
    .line 893
    .line 894
    move-result v1

    .line 895
    and-int/lit16 v2, v8, 0x380

    .line 896
    .line 897
    const/16 v5, 0x100

    .line 898
    .line 899
    if-ne v2, v5, :cond_3a

    .line 900
    .line 901
    const/4 v2, 0x1

    .line 902
    goto :goto_25

    .line 903
    :cond_3a
    const/4 v2, 0x0

    .line 904
    :goto_25
    or-int/2addr v1, v2

    .line 905
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 906
    .line 907
    .line 908
    move-result-object v2

    .line 909
    if-nez v1, :cond_3b

    .line 910
    .line 911
    if-ne v2, v11, :cond_3c

    .line 912
    .line 913
    :cond_3b
    new-instance v2, LK/H;

    .line 914
    .line 915
    move/from16 v1, v30

    .line 916
    .line 917
    invoke-direct {v2, v12, v1, v6}, LK/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 918
    .line 919
    .line 920
    invoke-virtual {v4, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 921
    .line 922
    .line 923
    :cond_3c
    move-object/from16 v19, v2

    .line 924
    .line 925
    check-cast v19, Loi/l;

    .line 926
    .line 927
    move-object/from16 v18, p5

    .line 928
    .line 929
    move/from16 v20, p6

    .line 930
    .line 931
    move/from16 v21, p7

    .line 932
    .line 933
    move/from16 v22, p8

    .line 934
    .line 935
    move/from16 v23, p9

    .line 936
    .line 937
    move-object/from16 v24, p10

    .line 938
    .line 939
    move-object/from16 v27, p11

    .line 940
    .line 941
    move-object/from16 v29, p12

    .line 942
    .line 943
    move-object/from16 v25, v3

    .line 944
    .line 945
    move-object/from16 v16, v13

    .line 946
    .line 947
    const/16 v28, 0x0

    .line 948
    .line 949
    invoke-static/range {v16 .. v29}, Lb0/S;->e(LO0/i;Lz1/c;Lz1/X;Loi/l;IZIILD1/f$a;Ljava/util/List;Loi/l;Lo0/i;LV0/C;Loi/l;)LO0/i;

    .line 950
    .line 951
    .line 952
    move-result-object v1

    .line 953
    if-nez p3, :cond_3f

    .line 954
    .line 955
    const v2, 0x8ce8017

    .line 956
    .line 957
    .line 958
    invoke-virtual {v4, v2}, Lz0/q;->P(I)V

    .line 959
    .line 960
    .line 961
    invoke-virtual {v4, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 962
    .line 963
    .line 964
    move-result v2

    .line 965
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 966
    .line 967
    .line 968
    move-result-object v3

    .line 969
    if-nez v2, :cond_3d

    .line 970
    .line 971
    if-ne v3, v11, :cond_3e

    .line 972
    .line 973
    :cond_3d
    new-instance v3, LCk/e0;

    .line 974
    .line 975
    const/4 v2, 0x4

    .line 976
    invoke-direct {v3, v12, v2}, LCk/e0;-><init>(Ljava/lang/Object;I)V

    .line 977
    .line 978
    .line 979
    invoke-virtual {v4, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 980
    .line 981
    .line 982
    :cond_3e
    check-cast v3, Loi/a;

    .line 983
    .line 984
    new-instance v2, Lb0/X0;

    .line 985
    .line 986
    invoke-direct {v2, v3}, Lb0/X0;-><init>(Loi/a;)V

    .line 987
    .line 988
    .line 989
    const/4 v3, 0x0

    .line 990
    invoke-virtual {v4, v3}, Lz0/q;->Y(Z)V

    .line 991
    .line 992
    .line 993
    goto :goto_28

    .line 994
    :cond_3f
    const v2, 0x8d13291

    .line 995
    .line 996
    .line 997
    invoke-virtual {v4, v2}, Lz0/q;->P(I)V

    .line 998
    .line 999
    .line 1000
    invoke-virtual {v4, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1001
    .line 1002
    .line 1003
    move-result v2

    .line 1004
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v3

    .line 1008
    if-nez v2, :cond_40

    .line 1009
    .line 1010
    if-ne v3, v11, :cond_41

    .line 1011
    .line 1012
    :cond_40
    new-instance v3, LI/Q;

    .line 1013
    .line 1014
    const/4 v2, 0x3

    .line 1015
    invoke-direct {v3, v12, v2}, LI/Q;-><init>(Ljava/lang/Object;I)V

    .line 1016
    .line 1017
    .line 1018
    invoke-virtual {v4, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1019
    .line 1020
    .line 1021
    :cond_41
    check-cast v3, Loi/a;

    .line 1022
    .line 1023
    invoke-virtual {v4, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1024
    .line 1025
    .line 1026
    move-result v2

    .line 1027
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v5

    .line 1031
    if-nez v2, :cond_43

    .line 1032
    .line 1033
    if-ne v5, v11, :cond_42

    .line 1034
    .line 1035
    goto :goto_26

    .line 1036
    :cond_42
    const/4 v2, 0x0

    .line 1037
    goto :goto_27

    .line 1038
    :cond_43
    :goto_26
    new-instance v5, Lb0/K;

    .line 1039
    .line 1040
    const/4 v2, 0x0

    .line 1041
    invoke-direct {v5, v9, v2}, Lb0/K;-><init>(Lz0/t0;I)V

    .line 1042
    .line 1043
    .line 1044
    invoke-virtual {v4, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1045
    .line 1046
    .line 1047
    :goto_27
    check-cast v5, Loi/a;

    .line 1048
    .line 1049
    new-instance v8, Lb0/V1;

    .line 1050
    .line 1051
    invoke-direct {v8, v3, v5}, Lb0/V1;-><init>(Loi/a;Loi/a;)V

    .line 1052
    .line 1053
    .line 1054
    invoke-virtual {v4, v2}, Lz0/q;->Y(Z)V

    .line 1055
    .line 1056
    .line 1057
    move-object v2, v8

    .line 1058
    :goto_28
    iget-wide v8, v4, Lz0/q;->T:J

    .line 1059
    .line 1060
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 1061
    .line 1062
    .line 1063
    move-result v3

    .line 1064
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v5

    .line 1068
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 1069
    .line 1070
    .line 1071
    move-result-object v1

    .line 1072
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 1073
    .line 1074
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1075
    .line 1076
    .line 1077
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 1078
    .line 1079
    invoke-virtual {v4}, Lz0/q;->G()V

    .line 1080
    .line 1081
    .line 1082
    iget-boolean v9, v4, Lz0/q;->S:Z

    .line 1083
    .line 1084
    if-eqz v9, :cond_44

    .line 1085
    .line 1086
    invoke-virtual {v4, v8}, Lz0/q;->H(Loi/a;)V

    .line 1087
    .line 1088
    .line 1089
    goto :goto_29

    .line 1090
    :cond_44
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 1091
    .line 1092
    .line 1093
    :goto_29
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 1094
    .line 1095
    invoke-static {v2, v8, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1096
    .line 1097
    .line 1098
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 1099
    .line 1100
    invoke-static {v5, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1101
    .line 1102
    .line 1103
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v2

    .line 1107
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 1108
    .line 1109
    invoke-static {v4, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 1110
    .line 1111
    .line 1112
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 1113
    .line 1114
    invoke-static {v4, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 1115
    .line 1116
    .line 1117
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 1118
    .line 1119
    invoke-static {v1, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1120
    .line 1121
    .line 1122
    if-nez v12, :cond_45

    .line 1123
    .line 1124
    const v1, -0x19d78e09

    .line 1125
    .line 1126
    .line 1127
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 1128
    .line 1129
    .line 1130
    const/4 v3, 0x0

    .line 1131
    invoke-virtual {v4, v3}, Lz0/q;->Y(Z)V

    .line 1132
    .line 1133
    .line 1134
    goto :goto_2a

    .line 1135
    :cond_45
    const/4 v3, 0x0

    .line 1136
    const v1, -0x115988b6

    .line 1137
    .line 1138
    .line 1139
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 1140
    .line 1141
    .line 1142
    invoke-virtual {v12, v4, v3}, Lb0/T1;->a(Lz0/n;I)V

    .line 1143
    .line 1144
    .line 1145
    invoke-virtual {v4, v3}, Lz0/q;->Y(Z)V

    .line 1146
    .line 1147
    .line 1148
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1149
    .line 1150
    :goto_2a
    if-nez v7, :cond_46

    .line 1151
    .line 1152
    const v1, -0x19d6c7af

    .line 1153
    .line 1154
    .line 1155
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 1156
    .line 1157
    .line 1158
    :goto_2b
    invoke-virtual {v4, v3}, Lz0/q;->Y(Z)V

    .line 1159
    .line 1160
    .line 1161
    const/4 v1, 0x1

    .line 1162
    goto :goto_2c

    .line 1163
    :cond_46
    const v1, -0x19d6c7ae

    .line 1164
    .line 1165
    .line 1166
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 1167
    .line 1168
    .line 1169
    invoke-static {v0, v7, v4, v10}, Lb0/h;->a(Lz1/c;Ljava/util/List;Lz0/n;I)V

    .line 1170
    .line 1171
    .line 1172
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1173
    .line 1174
    goto :goto_2b

    .line 1175
    :goto_2c
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 1176
    .line 1177
    .line 1178
    goto :goto_2d

    .line 1179
    :cond_47
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 1180
    .line 1181
    .line 1182
    :goto_2d
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v1

    .line 1186
    if-eqz v1, :cond_48

    .line 1187
    .line 1188
    new-instance v0, Lb0/L;

    .line 1189
    .line 1190
    move-object/from16 v2, p1

    .line 1191
    .line 1192
    move/from16 v4, p3

    .line 1193
    .line 1194
    move-object/from16 v5, p4

    .line 1195
    .line 1196
    move/from16 v7, p6

    .line 1197
    .line 1198
    move/from16 v8, p7

    .line 1199
    .line 1200
    move/from16 v9, p8

    .line 1201
    .line 1202
    move/from16 v10, p9

    .line 1203
    .line 1204
    move-object/from16 v11, p10

    .line 1205
    .line 1206
    move-object/from16 v12, p11

    .line 1207
    .line 1208
    move-object/from16 v13, p12

    .line 1209
    .line 1210
    move-object/from16 v32, v1

    .line 1211
    .line 1212
    move-object v3, v6

    .line 1213
    move-object/from16 v1, p0

    .line 1214
    .line 1215
    move-object/from16 v6, p5

    .line 1216
    .line 1217
    invoke-direct/range {v0 .. v15}, Lb0/L;-><init>(LO0/i;Lz1/c;Loi/l;ZLjava/util/Map;Lz1/X;IZIILD1/f$a;Lo0/i;Loi/l;II)V

    .line 1218
    .line 1219
    .line 1220
    move-object/from16 v1, v32

    .line 1221
    .line 1222
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    .line 1223
    .line 1224
    :cond_48
    return-void
.end method

.method public static final d(Ljava/util/List;Loi/a;)Ljava/util/ArrayList;
    .locals 9

    .line 1
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_3

    .line 12
    .line 13
    new-instance p1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    .line 21
    .line 22
    move-object v0, p0

    .line 23
    check-cast v0, Ljava/util/Collection;

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x0

    .line 30
    move v2, v1

    .line 31
    :goto_0
    if-ge v2, v0, :cond_2

    .line 32
    .line 33
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Lm1/Z;

    .line 38
    .line 39
    invoke-interface {v3}, Lm1/u;->d()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    const-string v5, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier"

    .line 44
    .line 45
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    check-cast v4, Lb0/Y1;

    .line 49
    .line 50
    iget-object v4, v4, Lb0/Y1;->a:Lb0/S1;

    .line 51
    .line 52
    iget-object v5, v4, Lb0/S1;->a:Lb0/T1;

    .line 53
    .line 54
    iget-object v5, v5, Lb0/T1;->a:Lz0/C0;

    .line 55
    .line 56
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    check-cast v5, Lz1/Q;

    .line 61
    .line 62
    if-nez v5, :cond_0

    .line 63
    .line 64
    new-instance v4, LUa/Q;

    .line 65
    .line 66
    const/4 v5, 0x1

    .line 67
    invoke-direct {v4, v5}, LUa/Q;-><init>(I)V

    .line 68
    .line 69
    .line 70
    new-instance v5, Lb0/X1;

    .line 71
    .line 72
    invoke-direct {v5, v1, v1, v4}, Lb0/X1;-><init>(IILoi/a;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_0
    iget-object v4, v4, Lb0/S1;->b:Lz1/c$d;

    .line 77
    .line 78
    invoke-static {v4, v5}, Lb0/T1;->c(Lz1/c$d;Lz1/Q;)Lz1/c$d;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    if-nez v4, :cond_1

    .line 83
    .line 84
    new-instance v4, LUa/S;

    .line 85
    .line 86
    const/4 v5, 0x2

    .line 87
    invoke-direct {v4, v5}, LUa/S;-><init>(I)V

    .line 88
    .line 89
    .line 90
    new-instance v5, Lb0/X1;

    .line 91
    .line 92
    invoke-direct {v5, v1, v1, v4}, Lb0/X1;-><init>(IILoi/a;)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_1
    iget v6, v4, Lz1/c$d;->b:I

    .line 97
    .line 98
    iget v4, v4, Lz1/c$d;->c:I

    .line 99
    .line 100
    invoke-virtual {v5, v6, v4}, Lz1/Q;->j(II)LV0/k;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-virtual {v4}, LV0/k;->a()LU0/d;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-static {v4}, LC3/b;->l(LU0/d;)LO1/k;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    invoke-virtual {v4}, LO1/k;->d()I

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    invoke-virtual {v4}, LO1/k;->b()I

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    new-instance v7, LO4/z;

    .line 121
    .line 122
    const/4 v8, 0x3

    .line 123
    invoke-direct {v7, v4, v8}, LO4/z;-><init>(Ljava/lang/Object;I)V

    .line 124
    .line 125
    .line 126
    new-instance v4, Lb0/X1;

    .line 127
    .line 128
    invoke-direct {v4, v5, v6, v7}, Lb0/X1;-><init>(IILoi/a;)V

    .line 129
    .line 130
    .line 131
    move-object v5, v4

    .line 132
    :goto_1
    iget v4, v5, Lb0/X1;->a:I

    .line 133
    .line 134
    iget v6, v5, Lb0/X1;->b:I

    .line 135
    .line 136
    invoke-static {v4, v4, v6, v6}, LO1/a$a;->b(IIII)J

    .line 137
    .line 138
    .line 139
    move-result-wide v6

    .line 140
    invoke-interface {v3, v6, v7}, Lm1/Z;->z(J)Lm1/y0;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    new-instance v4, Lkotlin/Pair;

    .line 145
    .line 146
    iget-object v5, v5, Lb0/X1;->c:Loi/a;

    .line 147
    .line 148
    invoke-direct {v4, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    add-int/lit8 v2, v2, 0x1

    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_2
    return-object p1

    .line 158
    :cond_3
    const/4 p0, 0x0

    .line 159
    return-object p0
.end method

.method public static final e(LO0/i;Lz1/c;Lz1/X;Loi/l;IZIILD1/f$a;Ljava/util/List;Loi/l;Lo0/i;LV0/C;Loi/l;)LO0/i;
    .locals 13

    .line 1
    if-nez p11, :cond_0

    .line 2
    .line 3
    new-instance v0, Lo0/n;

    .line 4
    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move/from16 v5, p4

    .line 10
    .line 11
    move/from16 v6, p5

    .line 12
    .line 13
    move/from16 v7, p6

    .line 14
    .line 15
    move/from16 v8, p7

    .line 16
    .line 17
    move-object/from16 v3, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-object/from16 v11, p12

    .line 24
    .line 25
    move-object/from16 v12, p13

    .line 26
    .line 27
    invoke-direct/range {v0 .. v12}, Lo0/n;-><init>(Lz1/c;Lz1/X;LD1/f$a;Loi/l;IZIILjava/util/List;Loi/l;LV0/C;Loi/l;)V

    .line 28
    .line 29
    .line 30
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 31
    .line 32
    invoke-interface {p0, p1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_0
    new-instance v0, Lo0/g;

    .line 42
    .line 43
    move-object v1, p1

    .line 44
    move-object v2, p2

    .line 45
    move-object/from16 v4, p3

    .line 46
    .line 47
    move/from16 v5, p4

    .line 48
    .line 49
    move/from16 v6, p5

    .line 50
    .line 51
    move/from16 v7, p6

    .line 52
    .line 53
    move/from16 v8, p7

    .line 54
    .line 55
    move-object/from16 v3, p8

    .line 56
    .line 57
    move-object/from16 v9, p9

    .line 58
    .line 59
    move-object/from16 v10, p10

    .line 60
    .line 61
    move-object/from16 v11, p11

    .line 62
    .line 63
    move-object/from16 v12, p12

    .line 64
    .line 65
    invoke-direct/range {v0 .. v12}, Lo0/g;-><init>(Lz1/c;Lz1/X;LD1/f$a;Loi/l;IZIILjava/util/List;Loi/l;Lo0/i;LV0/C;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, v11, Lo0/i;->e:LO0/i;

    .line 69
    .line 70
    invoke-interface {p0, p1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0
.end method
