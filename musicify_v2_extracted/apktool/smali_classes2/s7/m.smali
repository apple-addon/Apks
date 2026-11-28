.class public final Ls7/m;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Loi/l;Lz1/X;LH0/h;ILw0/u5;JILoi/l;Lz0/n;II)V
    .locals 55

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p10

    .line 6
    .line 7
    move/from16 v15, p12

    .line 8
    .line 9
    move/from16 v0, p13

    .line 10
    .line 11
    const/16 v5, 0x80

    .line 12
    .line 13
    const/16 v6, 0x100

    .line 14
    .line 15
    const/4 v7, 0x6

    .line 16
    const-string v8, "value"

    .line 17
    .line 18
    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v8, "onValueChange"

    .line 22
    .line 23
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v8, "onDone"

    .line 27
    .line 28
    invoke-static {v4, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const v8, -0x3cda00a0

    .line 32
    .line 33
    .line 34
    move-object/from16 v9, p11

    .line 35
    .line 36
    invoke-interface {v9, v8}, Lz0/n;->i(I)Lz0/q;

    .line 37
    .line 38
    .line 39
    move-result-object v8

    .line 40
    and-int/lit8 v9, v15, 0x6

    .line 41
    .line 42
    if-nez v9, :cond_1

    .line 43
    .line 44
    move-object/from16 v9, p0

    .line 45
    .line 46
    invoke-virtual {v8, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v10

    .line 50
    if-eqz v10, :cond_0

    .line 51
    .line 52
    const/4 v10, 0x4

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const/4 v10, 0x2

    .line 55
    :goto_0
    or-int/2addr v10, v15

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    move-object/from16 v9, p0

    .line 58
    .line 59
    move v10, v15

    .line 60
    :goto_1
    and-int/lit8 v11, v15, 0x30

    .line 61
    .line 62
    if-nez v11, :cond_3

    .line 63
    .line 64
    invoke-virtual {v8, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v11

    .line 68
    if-eqz v11, :cond_2

    .line 69
    .line 70
    const/16 v11, 0x20

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_2
    const/16 v11, 0x10

    .line 74
    .line 75
    :goto_2
    or-int/2addr v10, v11

    .line 76
    :cond_3
    and-int/lit16 v11, v15, 0x180

    .line 77
    .line 78
    if-nez v11, :cond_5

    .line 79
    .line 80
    invoke-virtual {v8, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v11

    .line 84
    if-eqz v11, :cond_4

    .line 85
    .line 86
    move v11, v6

    .line 87
    goto :goto_3

    .line 88
    :cond_4
    move v11, v5

    .line 89
    :goto_3
    or-int/2addr v10, v11

    .line 90
    :cond_5
    and-int/lit16 v11, v15, 0xc00

    .line 91
    .line 92
    if-nez v11, :cond_8

    .line 93
    .line 94
    and-int/lit8 v11, v0, 0x8

    .line 95
    .line 96
    if-nez v11, :cond_6

    .line 97
    .line 98
    move-object/from16 v11, p3

    .line 99
    .line 100
    invoke-virtual {v8, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v12

    .line 104
    if-eqz v12, :cond_7

    .line 105
    .line 106
    const/16 v12, 0x800

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_6
    move-object/from16 v11, p3

    .line 110
    .line 111
    :cond_7
    const/16 v12, 0x400

    .line 112
    .line 113
    :goto_4
    or-int/2addr v10, v12

    .line 114
    goto :goto_5

    .line 115
    :cond_8
    move-object/from16 v11, p3

    .line 116
    .line 117
    :goto_5
    and-int/lit16 v12, v15, 0x6000

    .line 118
    .line 119
    if-nez v12, :cond_a

    .line 120
    .line 121
    move-object/from16 v12, p4

    .line 122
    .line 123
    invoke-virtual {v8, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v13

    .line 127
    if-eqz v13, :cond_9

    .line 128
    .line 129
    const/16 v13, 0x4000

    .line 130
    .line 131
    goto :goto_6

    .line 132
    :cond_9
    const/16 v13, 0x2000

    .line 133
    .line 134
    :goto_6
    or-int/2addr v10, v13

    .line 135
    goto :goto_7

    .line 136
    :cond_a
    move-object/from16 v12, p4

    .line 137
    .line 138
    :goto_7
    const/high16 v13, 0x30000

    .line 139
    .line 140
    and-int/2addr v13, v15

    .line 141
    if-nez v13, :cond_c

    .line 142
    .line 143
    move/from16 v13, p5

    .line 144
    .line 145
    invoke-virtual {v8, v13}, Lz0/q;->e(I)Z

    .line 146
    .line 147
    .line 148
    move-result v14

    .line 149
    if-eqz v14, :cond_b

    .line 150
    .line 151
    const/high16 v14, 0x20000

    .line 152
    .line 153
    goto :goto_8

    .line 154
    :cond_b
    const/high16 v14, 0x10000

    .line 155
    .line 156
    :goto_8
    or-int/2addr v10, v14

    .line 157
    goto :goto_9

    .line 158
    :cond_c
    move/from16 v13, p5

    .line 159
    .line 160
    :goto_9
    const/high16 v14, 0x180000

    .line 161
    .line 162
    and-int/2addr v14, v15

    .line 163
    if-nez v14, :cond_f

    .line 164
    .line 165
    and-int/lit8 v14, v0, 0x40

    .line 166
    .line 167
    if-nez v14, :cond_d

    .line 168
    .line 169
    move-object/from16 v14, p6

    .line 170
    .line 171
    invoke-virtual {v8, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v16

    .line 175
    if-eqz v16, :cond_e

    .line 176
    .line 177
    const/high16 v16, 0x100000

    .line 178
    .line 179
    goto :goto_a

    .line 180
    :cond_d
    move-object/from16 v14, p6

    .line 181
    .line 182
    :cond_e
    const/high16 v16, 0x80000

    .line 183
    .line 184
    :goto_a
    or-int v10, v10, v16

    .line 185
    .line 186
    goto :goto_b

    .line 187
    :cond_f
    move-object/from16 v14, p6

    .line 188
    .line 189
    :goto_b
    and-int/2addr v5, v0

    .line 190
    const/high16 v16, 0xc00000

    .line 191
    .line 192
    if-eqz v5, :cond_10

    .line 193
    .line 194
    or-int v10, v10, v16

    .line 195
    .line 196
    move-wide/from16 v1, p7

    .line 197
    .line 198
    const/16 v53, 0x1

    .line 199
    .line 200
    goto :goto_d

    .line 201
    :cond_10
    and-int v16, v15, v16

    .line 202
    .line 203
    move-wide/from16 v1, p7

    .line 204
    .line 205
    const/16 v53, 0x1

    .line 206
    .line 207
    if-nez v16, :cond_12

    .line 208
    .line 209
    invoke-virtual {v8, v1, v2}, Lz0/q;->f(J)Z

    .line 210
    .line 211
    .line 212
    move-result v16

    .line 213
    if-eqz v16, :cond_11

    .line 214
    .line 215
    const/high16 v16, 0x800000

    .line 216
    .line 217
    goto :goto_c

    .line 218
    :cond_11
    const/high16 v16, 0x400000

    .line 219
    .line 220
    :goto_c
    or-int v10, v10, v16

    .line 221
    .line 222
    :cond_12
    :goto_d
    and-int/2addr v6, v0

    .line 223
    const/high16 v16, 0x6000000

    .line 224
    .line 225
    if-eqz v6, :cond_13

    .line 226
    .line 227
    or-int v10, v10, v16

    .line 228
    .line 229
    move/from16 v7, p9

    .line 230
    .line 231
    goto :goto_f

    .line 232
    :cond_13
    and-int v16, v15, v16

    .line 233
    .line 234
    move/from16 v7, p9

    .line 235
    .line 236
    if-nez v16, :cond_15

    .line 237
    .line 238
    invoke-virtual {v8, v7}, Lz0/q;->e(I)Z

    .line 239
    .line 240
    .line 241
    move-result v16

    .line 242
    if-eqz v16, :cond_14

    .line 243
    .line 244
    const/high16 v16, 0x4000000

    .line 245
    .line 246
    goto :goto_e

    .line 247
    :cond_14
    const/high16 v16, 0x2000000

    .line 248
    .line 249
    :goto_e
    or-int v10, v10, v16

    .line 250
    .line 251
    :cond_15
    :goto_f
    const/high16 v16, 0x30000000

    .line 252
    .line 253
    and-int v16, v15, v16

    .line 254
    .line 255
    if-nez v16, :cond_17

    .line 256
    .line 257
    invoke-virtual {v8, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v16

    .line 261
    if-eqz v16, :cond_16

    .line 262
    .line 263
    const/high16 v16, 0x20000000

    .line 264
    .line 265
    goto :goto_10

    .line 266
    :cond_16
    const/high16 v16, 0x10000000

    .line 267
    .line 268
    :goto_10
    or-int v10, v10, v16

    .line 269
    .line 270
    :cond_17
    const v16, 0x12492493

    .line 271
    .line 272
    .line 273
    and-int v10, v10, v16

    .line 274
    .line 275
    const v0, 0x12492492

    .line 276
    .line 277
    .line 278
    if-ne v10, v0, :cond_19

    .line 279
    .line 280
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    if-nez v0, :cond_18

    .line 285
    .line 286
    goto :goto_11

    .line 287
    :cond_18
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 288
    .line 289
    .line 290
    move v10, v7

    .line 291
    move-object v15, v8

    .line 292
    move-object v4, v11

    .line 293
    move-object v7, v14

    .line 294
    move-wide v8, v1

    .line 295
    goto/16 :goto_17

    .line 296
    .line 297
    :cond_19
    :goto_11
    invoke-virtual {v8}, Lz0/q;->z0()V

    .line 298
    .line 299
    .line 300
    and-int/lit8 v0, v15, 0x1

    .line 301
    .line 302
    if-eqz v0, :cond_1b

    .line 303
    .line 304
    invoke-virtual {v8}, Lz0/q;->g0()Z

    .line 305
    .line 306
    .line 307
    move-result v0

    .line 308
    if-eqz v0, :cond_1a

    .line 309
    .line 310
    goto :goto_12

    .line 311
    :cond_1a
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 312
    .line 313
    .line 314
    move-object v5, v11

    .line 315
    move-object v6, v14

    .line 316
    move-wide v13, v1

    .line 317
    move-object v1, v8

    .line 318
    move v8, v7

    .line 319
    goto/16 :goto_16

    .line 320
    .line 321
    :cond_1b
    :goto_12
    and-int/lit8 v0, p13, 0x8

    .line 322
    .line 323
    if-eqz v0, :cond_1c

    .line 324
    .line 325
    sget-object v0, Lw0/S5;->a:Lz0/T;

    .line 326
    .line 327
    invoke-virtual {v8, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    check-cast v0, Lz1/X;

    .line 332
    .line 333
    move-object v11, v0

    .line 334
    :cond_1c
    and-int/lit8 v0, p13, 0x40

    .line 335
    .line 336
    if-eqz v0, :cond_1d

    .line 337
    .line 338
    const v0, 0x8375dc3

    .line 339
    .line 340
    .line 341
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 342
    .line 343
    .line 344
    sget-object v0, Lw0/B5;->a:Lw0/B5;

    .line 345
    .line 346
    move-object/from16 p3, v11

    .line 347
    .line 348
    sget-wide v10, LV0/y;->e:J

    .line 349
    .line 350
    const v0, 0x3e4ccccd    # 0.2f

    .line 351
    .line 352
    .line 353
    invoke-static {v10, v11, v0}, LV0/y;->b(JF)J

    .line 354
    .line 355
    .line 356
    move-result-wide v22

    .line 357
    sget-wide v0, LV0/y;->h:J

    .line 358
    .line 359
    const v2, 0x3ecccccd    # 0.4f

    .line 360
    .line 361
    .line 362
    invoke-static {v0, v1, v2}, LV0/y;->b(JF)J

    .line 363
    .line 364
    .line 365
    move-result-wide v20

    .line 366
    const v2, 0x3f4ccccd    # 0.8f

    .line 367
    .line 368
    .line 369
    invoke-static {v10, v11, v2}, LV0/y;->b(JF)J

    .line 370
    .line 371
    .line 372
    move-result-wide v16

    .line 373
    const v2, 0x3f19999a    # 0.6f

    .line 374
    .line 375
    .line 376
    invoke-static {v10, v11, v2}, LV0/y;->b(JF)J

    .line 377
    .line 378
    .line 379
    move-result-wide v18

    .line 380
    const v51, 0x7fffc7cc

    .line 381
    .line 382
    .line 383
    const/16 v52, 0xfff

    .line 384
    .line 385
    const-wide/16 v24, 0x0

    .line 386
    .line 387
    const-wide/16 v26, 0x0

    .line 388
    .line 389
    const-wide/16 v28, 0x0

    .line 390
    .line 391
    const-wide/16 v36, 0x0

    .line 392
    .line 393
    const-wide/16 v38, 0x0

    .line 394
    .line 395
    const-wide/16 v40, 0x0

    .line 396
    .line 397
    const-wide/16 v42, 0x0

    .line 398
    .line 399
    const-wide/16 v44, 0x0

    .line 400
    .line 401
    const-wide/16 v46, 0x0

    .line 402
    .line 403
    const-wide/16 v48, 0x0

    .line 404
    .line 405
    move-wide/from16 v32, v0

    .line 406
    .line 407
    move-wide/from16 v34, v0

    .line 408
    .line 409
    move-wide/from16 v30, v0

    .line 410
    .line 411
    move-object/from16 v50, v8

    .line 412
    .line 413
    invoke-static/range {v16 .. v52}, Lw0/B5;->d(JJJJJJJJJJJJJJJJJLz0/n;II)Lw0/u5;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    move-object/from16 v1, v50

    .line 418
    .line 419
    const/4 v2, 0x0

    .line 420
    invoke-virtual {v1, v2}, Lz0/q;->Y(Z)V

    .line 421
    .line 422
    .line 423
    move-object v14, v0

    .line 424
    goto :goto_13

    .line 425
    :cond_1d
    move-object v1, v8

    .line 426
    move-object/from16 p3, v11

    .line 427
    .line 428
    :goto_13
    if-eqz v5, :cond_1e

    .line 429
    .line 430
    sget-wide v10, LV0/y;->e:J

    .line 431
    .line 432
    goto :goto_14

    .line 433
    :cond_1e
    move-wide/from16 v10, p7

    .line 434
    .line 435
    :goto_14
    move-object/from16 v5, p3

    .line 436
    .line 437
    if-eqz v6, :cond_1f

    .line 438
    .line 439
    move-object v6, v14

    .line 440
    move/from16 v8, v53

    .line 441
    .line 442
    :goto_15
    move-wide v13, v10

    .line 443
    goto :goto_16

    .line 444
    :cond_1f
    move v8, v7

    .line 445
    move-object v6, v14

    .line 446
    goto :goto_15

    .line 447
    :goto_16
    invoke-virtual {v1}, Lz0/q;->Z()V

    .line 448
    .line 449
    .line 450
    const v0, 0x49e4e9f3

    .line 451
    .line 452
    .line 453
    invoke-virtual {v1, v0}, Lz0/q;->P(I)V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 461
    .line 462
    if-ne v0, v2, :cond_20

    .line 463
    .line 464
    const/4 v0, 0x0

    .line 465
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 466
    .line 467
    .line 468
    move-result-object v7

    .line 469
    sget-wide v10, LV0/y;->e:J

    .line 470
    .line 471
    const v0, 0x3d4ccccd    # 0.05f

    .line 472
    .line 473
    .line 474
    invoke-static {v10, v11, v0}, LV0/y;->b(JF)J

    .line 475
    .line 476
    .line 477
    move-result-wide v10

    .line 478
    new-instance v0, LV0/y;

    .line 479
    .line 480
    invoke-direct {v0, v10, v11}, LV0/y;-><init>(J)V

    .line 481
    .line 482
    .line 483
    new-instance v10, Lkotlin/Pair;

    .line 484
    .line 485
    invoke-direct {v10, v7, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 486
    .line 487
    .line 488
    const/high16 v0, 0x3f800000    # 1.0f

    .line 489
    .line 490
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    sget-wide v3, LV0/y;->b:J

    .line 495
    .line 496
    const v7, 0x3d4ccccd    # 0.05f

    .line 497
    .line 498
    .line 499
    invoke-static {v3, v4, v7}, LV0/y;->b(JF)J

    .line 500
    .line 501
    .line 502
    move-result-wide v3

    .line 503
    new-instance v7, LV0/y;

    .line 504
    .line 505
    invoke-direct {v7, v3, v4}, LV0/y;-><init>(J)V

    .line 506
    .line 507
    .line 508
    new-instance v3, Lkotlin/Pair;

    .line 509
    .line 510
    invoke-direct {v3, v0, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 511
    .line 512
    .line 513
    filled-new-array {v10, v3}, [Lkotlin/Pair;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    const/4 v3, 0x0

    .line 518
    const/4 v4, 0x6

    .line 519
    invoke-static {v0, v3, v3, v4}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    invoke-virtual {v1, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 524
    .line 525
    .line 526
    :cond_20
    check-cast v0, LV0/v;

    .line 527
    .line 528
    const v3, 0x49e505f3

    .line 529
    .line 530
    .line 531
    const/4 v4, 0x0

    .line 532
    invoke-static {v3, v1, v4}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v3

    .line 536
    if-ne v3, v2, :cond_21

    .line 537
    .line 538
    invoke-static {v1}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 539
    .line 540
    .line 541
    move-result-object v3

    .line 542
    :cond_21
    move-object v10, v3

    .line 543
    check-cast v10, LQ/k;

    .line 544
    .line 545
    invoke-virtual {v1, v4}, Lz0/q;->Y(Z)V

    .line 546
    .line 547
    .line 548
    move/from16 v2, v53

    .line 549
    .line 550
    if-ne v8, v2, :cond_22

    .line 551
    .line 552
    move v4, v2

    .line 553
    :cond_22
    sget-object v3, Lp0/B0;->a:Lz0/T;

    .line 554
    .line 555
    iget-object v7, v6, Lw0/u5;->k:Lp0/A0;

    .line 556
    .line 557
    invoke-virtual {v3, v7}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 558
    .line 559
    .line 560
    move-result-object v3

    .line 561
    move-object v9, v0

    .line 562
    new-instance v0, Ls7/l;

    .line 563
    .line 564
    move-object/from16 v7, p2

    .line 565
    .line 566
    move-object v15, v1

    .line 567
    move-object/from16 v54, v3

    .line 568
    .line 569
    move v2, v4

    .line 570
    move-object v11, v12

    .line 571
    move-object/from16 v1, p0

    .line 572
    .line 573
    move-object/from16 v3, p1

    .line 574
    .line 575
    move/from16 v12, p5

    .line 576
    .line 577
    move-object/from16 v4, p10

    .line 578
    .line 579
    invoke-direct/range {v0 .. v14}, Ls7/l;-><init>(LO0/i;ZLjava/lang/String;Loi/l;Lz1/X;Lw0/u5;Loi/l;ILV0/v;LQ/k;LH0/h;IJ)V

    .line 580
    .line 581
    .line 582
    const v1, 0x71c562a0

    .line 583
    .line 584
    .line 585
    const/4 v2, 0x1

    .line 586
    invoke-static {v1, v2, v0, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 587
    .line 588
    .line 589
    move-result-object v0

    .line 590
    const/16 v1, 0x38

    .line 591
    .line 592
    move-object/from16 v2, v54

    .line 593
    .line 594
    invoke-static {v2, v0, v15, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 595
    .line 596
    .line 597
    move-object v4, v5

    .line 598
    move-object v7, v6

    .line 599
    move v10, v8

    .line 600
    move-wide v8, v13

    .line 601
    :goto_17
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 602
    .line 603
    .line 604
    move-result-object v14

    .line 605
    if-eqz v14, :cond_23

    .line 606
    .line 607
    new-instance v0, Ls7/g;

    .line 608
    .line 609
    move-object/from16 v1, p0

    .line 610
    .line 611
    move-object/from16 v2, p1

    .line 612
    .line 613
    move-object/from16 v3, p2

    .line 614
    .line 615
    move-object/from16 v5, p4

    .line 616
    .line 617
    move/from16 v6, p5

    .line 618
    .line 619
    move-object/from16 v11, p10

    .line 620
    .line 621
    move/from16 v12, p12

    .line 622
    .line 623
    move/from16 v13, p13

    .line 624
    .line 625
    invoke-direct/range {v0 .. v13}, Ls7/g;-><init>(LO0/i;Ljava/lang/String;Loi/l;Lz1/X;LH0/h;ILw0/u5;JILoi/l;II)V

    .line 626
    .line 627
    .line 628
    iput-object v0, v14, Lz0/S0;->d:Loi/p;

    .line 629
    .line 630
    :cond_23
    return-void
.end method
