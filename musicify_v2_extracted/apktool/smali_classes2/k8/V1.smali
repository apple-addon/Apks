.class public final Lk8/V1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;ILz0/n;I)V
    .locals 35

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p9

    .line 4
    .line 5
    move/from16 v0, p13

    .line 6
    .line 7
    const-string v2, "artworkShape"

    .line 8
    .line 9
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v2, 0x6de35ff5

    .line 13
    .line 14
    .line 15
    move-object/from16 v3, p12

    .line 16
    .line 17
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    and-int/lit8 v3, v0, 0x6

    .line 22
    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    const/4 v3, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v3, 0x2

    .line 34
    :goto_0
    or-int/2addr v3, v0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v3, v0

    .line 37
    :goto_1
    and-int/lit8 v5, v0, 0x30

    .line 38
    .line 39
    const/16 v7, 0x10

    .line 40
    .line 41
    const/16 v8, 0x20

    .line 42
    .line 43
    move-object/from16 v11, p1

    .line 44
    .line 45
    if-nez v5, :cond_3

    .line 46
    .line 47
    invoke-virtual {v2, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_2

    .line 52
    .line 53
    move v5, v8

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    move v5, v7

    .line 56
    :goto_2
    or-int/2addr v3, v5

    .line 57
    :cond_3
    and-int/lit16 v5, v0, 0x180

    .line 58
    .line 59
    move-object/from16 v15, p2

    .line 60
    .line 61
    if-nez v5, :cond_5

    .line 62
    .line 63
    invoke-virtual {v2, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-eqz v5, :cond_4

    .line 68
    .line 69
    const/16 v5, 0x100

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    const/16 v5, 0x80

    .line 73
    .line 74
    :goto_3
    or-int/2addr v3, v5

    .line 75
    :cond_5
    and-int/lit16 v5, v0, 0xc00

    .line 76
    .line 77
    if-nez v5, :cond_7

    .line 78
    .line 79
    move-object/from16 v5, p3

    .line 80
    .line 81
    invoke-virtual {v2, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    if-eqz v9, :cond_6

    .line 86
    .line 87
    const/16 v9, 0x800

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_6
    const/16 v9, 0x400

    .line 91
    .line 92
    :goto_4
    or-int/2addr v3, v9

    .line 93
    goto :goto_5

    .line 94
    :cond_7
    move-object/from16 v5, p3

    .line 95
    .line 96
    :goto_5
    and-int/lit16 v9, v0, 0x6000

    .line 97
    .line 98
    if-nez v9, :cond_9

    .line 99
    .line 100
    move-object/from16 v9, p4

    .line 101
    .line 102
    invoke-virtual {v2, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    if-eqz v10, :cond_8

    .line 107
    .line 108
    const/16 v10, 0x4000

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_8
    const/16 v10, 0x2000

    .line 112
    .line 113
    :goto_6
    or-int/2addr v3, v10

    .line 114
    goto :goto_7

    .line 115
    :cond_9
    move-object/from16 v9, p4

    .line 116
    .line 117
    :goto_7
    const/high16 v10, 0x30000

    .line 118
    .line 119
    and-int/2addr v10, v0

    .line 120
    if-nez v10, :cond_b

    .line 121
    .line 122
    move-object/from16 v10, p5

    .line 123
    .line 124
    invoke-virtual {v2, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v12

    .line 128
    if-eqz v12, :cond_a

    .line 129
    .line 130
    const/high16 v12, 0x20000

    .line 131
    .line 132
    goto :goto_8

    .line 133
    :cond_a
    const/high16 v12, 0x10000

    .line 134
    .line 135
    :goto_8
    or-int/2addr v3, v12

    .line 136
    goto :goto_9

    .line 137
    :cond_b
    move-object/from16 v10, p5

    .line 138
    .line 139
    :goto_9
    const/high16 v12, 0x180000

    .line 140
    .line 141
    and-int/2addr v12, v0

    .line 142
    if-nez v12, :cond_d

    .line 143
    .line 144
    move-object/from16 v12, p6

    .line 145
    .line 146
    invoke-virtual {v2, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v13

    .line 150
    if-eqz v13, :cond_c

    .line 151
    .line 152
    const/high16 v13, 0x100000

    .line 153
    .line 154
    goto :goto_a

    .line 155
    :cond_c
    const/high16 v13, 0x80000

    .line 156
    .line 157
    :goto_a
    or-int/2addr v3, v13

    .line 158
    goto :goto_b

    .line 159
    :cond_d
    move-object/from16 v12, p6

    .line 160
    .line 161
    :goto_b
    const/high16 v13, 0xc00000

    .line 162
    .line 163
    and-int/2addr v13, v0

    .line 164
    if-nez v13, :cond_f

    .line 165
    .line 166
    move-object/from16 v13, p7

    .line 167
    .line 168
    invoke-virtual {v2, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v14

    .line 172
    if-eqz v14, :cond_e

    .line 173
    .line 174
    const/high16 v14, 0x800000

    .line 175
    .line 176
    goto :goto_c

    .line 177
    :cond_e
    const/high16 v14, 0x400000

    .line 178
    .line 179
    :goto_c
    or-int/2addr v3, v14

    .line 180
    goto :goto_d

    .line 181
    :cond_f
    move-object/from16 v13, p7

    .line 182
    .line 183
    :goto_d
    const/high16 v14, 0x6000000

    .line 184
    .line 185
    and-int/2addr v14, v0

    .line 186
    if-nez v14, :cond_11

    .line 187
    .line 188
    move/from16 v14, p8

    .line 189
    .line 190
    invoke-virtual {v2, v14}, Lz0/q;->d(F)Z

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
    or-int v3, v3, v16

    .line 202
    .line 203
    goto :goto_f

    .line 204
    :cond_11
    move/from16 v14, p8

    .line 205
    .line 206
    :goto_f
    const/high16 v16, 0x30000000

    .line 207
    .line 208
    and-int v16, v0, v16

    .line 209
    .line 210
    if-nez v16, :cond_13

    .line 211
    .line 212
    invoke-virtual {v2, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v16

    .line 216
    if-eqz v16, :cond_12

    .line 217
    .line 218
    const/high16 v16, 0x20000000

    .line 219
    .line 220
    goto :goto_10

    .line 221
    :cond_12
    const/high16 v16, 0x10000000

    .line 222
    .line 223
    :goto_10
    or-int v3, v3, v16

    .line 224
    .line 225
    :cond_13
    move/from16 v16, v8

    .line 226
    .line 227
    move/from16 v8, p11

    .line 228
    .line 229
    invoke-virtual {v2, v8}, Lz0/q;->e(I)Z

    .line 230
    .line 231
    .line 232
    move-result v17

    .line 233
    if-eqz v17, :cond_14

    .line 234
    .line 235
    move/from16 v7, v16

    .line 236
    .line 237
    :cond_14
    const/4 v4, 0x6

    .line 238
    or-int/2addr v7, v4

    .line 239
    const v16, 0x12492493

    .line 240
    .line 241
    .line 242
    and-int v3, v3, v16

    .line 243
    .line 244
    const v4, 0x12492492

    .line 245
    .line 246
    .line 247
    if-ne v3, v4, :cond_16

    .line 248
    .line 249
    and-int/lit8 v3, v7, 0x13

    .line 250
    .line 251
    const/16 v4, 0x12

    .line 252
    .line 253
    if-ne v3, v4, :cond_16

    .line 254
    .line 255
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    if-nez v3, :cond_15

    .line 260
    .line 261
    goto :goto_11

    .line 262
    :cond_15
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 263
    .line 264
    .line 265
    move-object/from16 v11, p10

    .line 266
    .line 267
    move-object v3, v2

    .line 268
    goto/16 :goto_13

    .line 269
    .line 270
    :cond_16
    :goto_11
    sget-object v3, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 271
    .line 272
    sget-object v4, LRb/n;->f:Lz0/E1;

    .line 273
    .line 274
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v4

    .line 278
    check-cast v4, Lbc/f;

    .line 279
    .line 280
    iget-object v4, v4, Lbc/f;->j:La0/g;

    .line 281
    .line 282
    sget-object v7, LRb/n;->e:Lz0/E1;

    .line 283
    .line 284
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v17

    .line 288
    move-object/from16 v0, v17

    .line 289
    .line 290
    check-cast v0, Lbc/g;

    .line 291
    .line 292
    iget-object v0, v0, Lbc/g;->u:Lg8/a;

    .line 293
    .line 294
    invoke-virtual {v0, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 295
    .line 296
    .line 297
    move-result-object v18

    .line 298
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    check-cast v0, Lbc/g;

    .line 303
    .line 304
    iget-object v0, v0, Lbc/g;->w:Lg8/a;

    .line 305
    .line 306
    invoke-virtual {v0, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 307
    .line 308
    .line 309
    move-result-object v20

    .line 310
    invoke-virtual {v2, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    check-cast v0, Lbc/g;

    .line 315
    .line 316
    iget-object v0, v0, Lbc/g;->I:Lg8/a;

    .line 317
    .line 318
    invoke-virtual {v0, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    const/4 v7, 0x6

    .line 323
    invoke-static {v2}, LRb/a;->f(Lz0/n;)J

    .line 324
    .line 325
    .line 326
    move-result-wide v16

    .line 327
    const-wide/16 v7, 0x0

    .line 328
    .line 329
    move-object/from16 v19, v0

    .line 330
    .line 331
    const/4 v0, 0x1

    .line 332
    invoke-static {v7, v8, v2, v0}, LRb/a;->g(JLz0/n;I)J

    .line 333
    .line 334
    .line 335
    move-result-wide v7

    .line 336
    const v0, -0x778671ca

    .line 337
    .line 338
    .line 339
    invoke-virtual {v2, v0}, Lz0/q;->P(I)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    move-object/from16 v21, v3

    .line 347
    .line 348
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 349
    .line 350
    if-ne v0, v3, :cond_17

    .line 351
    .line 352
    new-instance v22, LSb/V$a;

    .line 353
    .line 354
    const/16 v0, 0x28

    .line 355
    .line 356
    int-to-float v0, v0

    .line 357
    new-instance v23, Lg8/a;

    .line 358
    .line 359
    const/16 v24, 0x9

    .line 360
    .line 361
    invoke-static/range {v24 .. v24}, LO1/q;->k(I)J

    .line 362
    .line 363
    .line 364
    move-result-wide v24

    .line 365
    const/16 v26, 0xa

    .line 366
    .line 367
    invoke-static/range {v26 .. v26}, LO1/q;->k(I)J

    .line 368
    .line 369
    .line 370
    move-result-wide v28

    .line 371
    const v26, 0x7f090041

    .line 372
    .line 373
    .line 374
    const/16 v27, 0x14

    .line 375
    .line 376
    invoke-direct/range {v23 .. v29}, Lg8/a;-><init>(JIIJ)V

    .line 377
    .line 378
    .line 379
    new-instance v24, Lg8/a;

    .line 380
    .line 381
    const/16 v25, 0x19

    .line 382
    .line 383
    move/from16 v27, v25

    .line 384
    .line 385
    invoke-static/range {v27 .. v27}, LO1/q;->k(I)J

    .line 386
    .line 387
    .line 388
    move-result-wide v25

    .line 389
    invoke-static/range {v27 .. v27}, LO1/q;->k(I)J

    .line 390
    .line 391
    .line 392
    move-result-wide v29

    .line 393
    const v27, 0x7f09001f

    .line 394
    .line 395
    .line 396
    const/16 v28, 0x14

    .line 397
    .line 398
    invoke-direct/range {v24 .. v30}, Lg8/a;-><init>(JIIJ)V

    .line 399
    .line 400
    .line 401
    move/from16 v25, v0

    .line 402
    .line 403
    const/4 v0, 0x6

    .line 404
    int-to-float v0, v0

    .line 405
    move/from16 v26, v0

    .line 406
    .line 407
    const/4 v0, 0x3

    .line 408
    int-to-float v0, v0

    .line 409
    move/from16 v27, v0

    .line 410
    .line 411
    const/4 v0, 0x2

    .line 412
    int-to-float v5, v0

    .line 413
    move-object/from16 v28, v24

    .line 414
    .line 415
    move-object/from16 v24, v23

    .line 416
    .line 417
    move/from16 v23, v25

    .line 418
    .line 419
    move-object/from16 v25, v28

    .line 420
    .line 421
    move/from16 v28, v5

    .line 422
    .line 423
    invoke-direct/range {v22 .. v28}, LSb/V$a;-><init>(FLg8/a;Lg8/a;FFF)V

    .line 424
    .line 425
    .line 426
    move-object/from16 v0, v22

    .line 427
    .line 428
    invoke-virtual {v2, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    :cond_17
    check-cast v0, LSb/V$a;

    .line 432
    .line 433
    const/4 v5, 0x0

    .line 434
    invoke-virtual {v2, v5}, Lz0/q;->Y(Z)V

    .line 435
    .line 436
    .line 437
    filled-new-array/range {p1 .. p4}, [Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v22

    .line 441
    invoke-static/range {v22 .. v22}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 442
    .line 443
    .line 444
    move-result-object v23

    .line 445
    const/16 v26, 0x0

    .line 446
    .line 447
    const/16 v27, 0x0

    .line 448
    .line 449
    const-string v24, ", "

    .line 450
    .line 451
    const/16 v25, 0x0

    .line 452
    .line 453
    const/16 v28, 0x3e

    .line 454
    .line 455
    invoke-static/range {v23 .. v28}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v5

    .line 459
    move-object/from16 v22, v0

    .line 460
    .line 461
    const/high16 v0, 0x3f800000    # 1.0f

    .line 462
    .line 463
    invoke-static {v1, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 464
    .line 465
    .line 466
    move-result-object v6

    .line 467
    sget v0, Lk8/W1;->e:F

    .line 468
    .line 469
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 470
    .line 471
    invoke-virtual {v2, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 472
    .line 473
    .line 474
    move-result-object v1

    .line 475
    check-cast v1, Lbc/l;

    .line 476
    .line 477
    iget v1, v1, Lbc/l;->b:F

    .line 478
    .line 479
    invoke-static {v6, v1, v0}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 480
    .line 481
    .line 482
    move-result-object v0

    .line 483
    const v1, -0x77863daa

    .line 484
    .line 485
    .line 486
    invoke-virtual {v2, v1}, Lz0/q;->P(I)V

    .line 487
    .line 488
    .line 489
    invoke-virtual {v2, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    move-result v1

    .line 493
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v6

    .line 497
    if-nez v1, :cond_18

    .line 498
    .line 499
    if-ne v6, v3, :cond_19

    .line 500
    .line 501
    :cond_18
    new-instance v6, LU5/M;

    .line 502
    .line 503
    const/4 v1, 0x1

    .line 504
    invoke-direct {v6, v5, v1}, LU5/M;-><init>(Ljava/lang/String;I)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v2, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 508
    .line 509
    .line 510
    :cond_19
    check-cast v6, Loi/l;

    .line 511
    .line 512
    const/4 v1, 0x0

    .line 513
    invoke-virtual {v2, v1}, Lz0/q;->Y(Z)V

    .line 514
    .line 515
    .line 516
    invoke-static {v0, v1, v6}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    const-string v5, "concert_hub_spotlight_lockup"

    .line 521
    .line 522
    invoke-static {v0, v5, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 523
    .line 524
    .line 525
    move-result-object v0

    .line 526
    sget-object v5, LS/e;->a:LS/e$k;

    .line 527
    .line 528
    sget-object v6, LO0/c$a;->j:LO0/e$b;

    .line 529
    .line 530
    invoke-static {v5, v6, v2, v1}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 531
    .line 532
    .line 533
    move-result-object v5

    .line 534
    move-wide/from16 v24, v7

    .line 535
    .line 536
    iget-wide v6, v2, Lz0/q;->T:J

    .line 537
    .line 538
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 539
    .line 540
    .line 541
    move-result v1

    .line 542
    invoke-virtual {v2}, Lz0/q;->T()Lz0/J0;

    .line 543
    .line 544
    .line 545
    move-result-object v6

    .line 546
    invoke-static {v0, v2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 547
    .line 548
    .line 549
    move-result-object v0

    .line 550
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 551
    .line 552
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 553
    .line 554
    .line 555
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 556
    .line 557
    invoke-virtual {v2}, Lz0/q;->G()V

    .line 558
    .line 559
    .line 560
    iget-boolean v8, v2, Lz0/q;->S:Z

    .line 561
    .line 562
    if-eqz v8, :cond_1a

    .line 563
    .line 564
    invoke-virtual {v2, v7}, Lz0/q;->H(Loi/a;)V

    .line 565
    .line 566
    .line 567
    goto :goto_12

    .line 568
    :cond_1a
    invoke-virtual {v2}, Lz0/q;->r()V

    .line 569
    .line 570
    .line 571
    :goto_12
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 572
    .line 573
    invoke-static {v5, v7, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 574
    .line 575
    .line 576
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 577
    .line 578
    invoke-static {v6, v5, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 579
    .line 580
    .line 581
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 582
    .line 583
    .line 584
    move-result-object v1

    .line 585
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 586
    .line 587
    invoke-static {v2, v1, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 588
    .line 589
    .line 590
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 591
    .line 592
    invoke-static {v2, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 593
    .line 594
    .line 595
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 596
    .line 597
    invoke-static {v0, v1, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 598
    .line 599
    .line 600
    const v0, -0x1257fc0

    .line 601
    .line 602
    .line 603
    invoke-virtual {v2, v0}, Lz0/q;->P(I)V

    .line 604
    .line 605
    .line 606
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    move-result-object v0

    .line 610
    if-ne v0, v3, :cond_1b

    .line 611
    .line 612
    new-instance v26, Lw0/N;

    .line 613
    .line 614
    sget-wide v27, Lk8/W1;->d:J

    .line 615
    .line 616
    sget-wide v29, LV0/y;->i:J

    .line 617
    .line 618
    move-wide/from16 v31, v27

    .line 619
    .line 620
    move-wide/from16 v33, v29

    .line 621
    .line 622
    invoke-direct/range {v26 .. v34}, Lw0/N;-><init>(JJJJ)V

    .line 623
    .line 624
    .line 625
    move-object/from16 v0, v26

    .line 626
    .line 627
    invoke-virtual {v2, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 628
    .line 629
    .line 630
    :cond_1b
    check-cast v0, Lw0/N;

    .line 631
    .line 632
    const/4 v1, 0x0

    .line 633
    invoke-virtual {v2, v1}, Lz0/q;->Y(Z)V

    .line 634
    .line 635
    .line 636
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 637
    .line 638
    const/high16 v3, 0x3f800000    # 1.0f

    .line 639
    .line 640
    invoke-static {v1, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 641
    .line 642
    .line 643
    move-result-object v1

    .line 644
    sget v3, Lk8/W1;->a:F

    .line 645
    .line 646
    const/4 v5, 0x0

    .line 647
    const/4 v6, 0x2

    .line 648
    invoke-static {v1, v3, v5, v6}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 649
    .line 650
    .line 651
    move-result-object v1

    .line 652
    sget v3, Lk8/W1;->b:F

    .line 653
    .line 654
    sget-wide v5, Lk8/W1;->c:J

    .line 655
    .line 656
    invoke-static {v3, v5, v6, v1, v4}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 657
    .line 658
    .line 659
    move-result-object v1

    .line 660
    move-object v3, v2

    .line 661
    new-instance v2, Lk8/U1;

    .line 662
    .line 663
    move-object/from16 v6, p9

    .line 664
    .line 665
    move/from16 v8, p11

    .line 666
    .line 667
    move-object/from16 p10, v0

    .line 668
    .line 669
    move-object v0, v3

    .line 670
    move-object v7, v13

    .line 671
    move v5, v14

    .line 672
    move-object/from16 v14, v19

    .line 673
    .line 674
    move-object/from16 v3, v21

    .line 675
    .line 676
    move-object/from16 v19, p3

    .line 677
    .line 678
    move-object/from16 v21, v9

    .line 679
    .line 680
    move-object v9, v10

    .line 681
    move-object/from16 v10, v22

    .line 682
    .line 683
    move-object/from16 v22, v4

    .line 684
    .line 685
    move-object v4, v12

    .line 686
    move-wide/from16 v12, v24

    .line 687
    .line 688
    invoke-direct/range {v2 .. v21}, Lk8/U1;-><init>(Lj7/a;Ljava/lang/String;FLa0/g;LV0/y;ILjava/time/LocalDateTime;LSb/V$a;Ljava/lang/String;JLz1/X;Ljava/lang/String;JLz1/X;Ljava/lang/String;Lz1/X;Ljava/lang/String;)V

    .line 689
    .line 690
    .line 691
    move-object/from16 v21, v3

    .line 692
    .line 693
    const v3, 0x714266cb

    .line 694
    .line 695
    .line 696
    const/4 v12, 0x1

    .line 697
    invoke-static {v3, v12, v2, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 698
    .line 699
    .line 700
    move-result-object v8

    .line 701
    const/4 v6, 0x0

    .line 702
    const/4 v7, 0x0

    .line 703
    const v10, 0x30180

    .line 704
    .line 705
    .line 706
    const/16 v11, 0x18

    .line 707
    .line 708
    move-object/from16 v5, p10

    .line 709
    .line 710
    move-object v9, v0

    .line 711
    move-object v3, v1

    .line 712
    move-object/from16 v4, v22

    .line 713
    .line 714
    invoke-static/range {v3 .. v11}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 715
    .line 716
    .line 717
    move-object v3, v9

    .line 718
    invoke-virtual {v3, v12}, Lz0/q;->Y(Z)V

    .line 719
    .line 720
    .line 721
    move-object/from16 v11, v21

    .line 722
    .line 723
    :goto_13
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 724
    .line 725
    .line 726
    move-result-object v14

    .line 727
    if-eqz v14, :cond_1c

    .line 728
    .line 729
    new-instance v0, Lk8/T1;

    .line 730
    .line 731
    move-object/from16 v1, p0

    .line 732
    .line 733
    move-object/from16 v2, p1

    .line 734
    .line 735
    move-object/from16 v3, p2

    .line 736
    .line 737
    move-object/from16 v4, p3

    .line 738
    .line 739
    move-object/from16 v5, p4

    .line 740
    .line 741
    move-object/from16 v6, p5

    .line 742
    .line 743
    move-object/from16 v7, p6

    .line 744
    .line 745
    move-object/from16 v8, p7

    .line 746
    .line 747
    move/from16 v9, p8

    .line 748
    .line 749
    move-object/from16 v10, p9

    .line 750
    .line 751
    move/from16 v12, p11

    .line 752
    .line 753
    move/from16 v13, p13

    .line 754
    .line 755
    invoke-direct/range {v0 .. v13}, Lk8/T1;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;LV0/y;FLa0/g;Lj7/a;II)V

    .line 756
    .line 757
    .line 758
    iput-object v0, v14, Lz0/S0;->d:Loi/p;

    .line 759
    .line 760
    :cond_1c
    return-void
.end method
