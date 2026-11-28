.class public final LX/A;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LX/d;LO0/i;LS/T0;LX/n;IFLO0/e$b;LO/v1;ZLoi/l;LX/a;LP/o$a;LK/X0;LH0/h;Lz0/n;II)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p15

    .line 4
    .line 5
    move/from16 v2, p16

    .line 6
    .line 7
    const v3, 0x6eeaae29

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p14

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v15

    .line 16
    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    const/4 v3, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v3, 0x2

    .line 25
    :goto_0
    or-int/2addr v3, v0

    .line 26
    and-int/lit8 v6, v2, 0x2

    .line 27
    .line 28
    if-eqz v6, :cond_1

    .line 29
    .line 30
    or-int/lit8 v3, v3, 0x30

    .line 31
    .line 32
    move-object/from16 v7, p1

    .line 33
    .line 34
    :goto_1
    move-object/from16 v8, p2

    .line 35
    .line 36
    goto :goto_3

    .line 37
    :cond_1
    move-object/from16 v7, p1

    .line 38
    .line 39
    invoke-virtual {v15, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v8

    .line 43
    if-eqz v8, :cond_2

    .line 44
    .line 45
    const/16 v8, 0x20

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v8, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr v3, v8

    .line 51
    goto :goto_1

    .line 52
    :goto_3
    invoke-virtual {v15, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v9

    .line 56
    if-eqz v9, :cond_3

    .line 57
    .line 58
    const/16 v9, 0x100

    .line 59
    .line 60
    goto :goto_4

    .line 61
    :cond_3
    const/16 v9, 0x80

    .line 62
    .line 63
    :goto_4
    or-int/2addr v3, v9

    .line 64
    move-object/from16 v9, p3

    .line 65
    .line 66
    invoke-virtual {v15, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v10

    .line 70
    if-eqz v10, :cond_4

    .line 71
    .line 72
    const/16 v10, 0x800

    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_4
    const/16 v10, 0x400

    .line 76
    .line 77
    :goto_5
    or-int/2addr v3, v10

    .line 78
    and-int/lit8 v10, v2, 0x10

    .line 79
    .line 80
    if-eqz v10, :cond_6

    .line 81
    .line 82
    or-int/lit16 v3, v3, 0x6000

    .line 83
    .line 84
    :cond_5
    move/from16 v11, p4

    .line 85
    .line 86
    :goto_6
    move/from16 v8, p5

    .line 87
    .line 88
    goto :goto_8

    .line 89
    :cond_6
    and-int/lit16 v11, v0, 0x6000

    .line 90
    .line 91
    if-nez v11, :cond_5

    .line 92
    .line 93
    move/from16 v11, p4

    .line 94
    .line 95
    invoke-virtual {v15, v11}, Lz0/q;->e(I)Z

    .line 96
    .line 97
    .line 98
    move-result v12

    .line 99
    if-eqz v12, :cond_7

    .line 100
    .line 101
    const/16 v12, 0x4000

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_7
    const/16 v12, 0x2000

    .line 105
    .line 106
    :goto_7
    or-int/2addr v3, v12

    .line 107
    goto :goto_6

    .line 108
    :goto_8
    invoke-virtual {v15, v8}, Lz0/q;->d(F)Z

    .line 109
    .line 110
    .line 111
    move-result v12

    .line 112
    if-eqz v12, :cond_8

    .line 113
    .line 114
    const/high16 v12, 0x20000

    .line 115
    .line 116
    goto :goto_9

    .line 117
    :cond_8
    const/high16 v12, 0x10000

    .line 118
    .line 119
    :goto_9
    or-int/2addr v3, v12

    .line 120
    and-int/lit8 v12, v2, 0x40

    .line 121
    .line 122
    const/high16 v13, 0x180000

    .line 123
    .line 124
    if-eqz v12, :cond_a

    .line 125
    .line 126
    or-int/2addr v3, v13

    .line 127
    :cond_9
    move-object/from16 v14, p6

    .line 128
    .line 129
    goto :goto_b

    .line 130
    :cond_a
    and-int v14, v0, v13

    .line 131
    .line 132
    if-nez v14, :cond_9

    .line 133
    .line 134
    move-object/from16 v14, p6

    .line 135
    .line 136
    invoke-virtual {v15, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v16

    .line 140
    if-eqz v16, :cond_b

    .line 141
    .line 142
    const/high16 v16, 0x100000

    .line 143
    .line 144
    goto :goto_a

    .line 145
    :cond_b
    const/high16 v16, 0x80000

    .line 146
    .line 147
    :goto_a
    or-int v3, v3, v16

    .line 148
    .line 149
    :goto_b
    and-int/lit16 v4, v2, 0x80

    .line 150
    .line 151
    if-nez v4, :cond_c

    .line 152
    .line 153
    move-object/from16 v4, p7

    .line 154
    .line 155
    invoke-virtual {v15, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v16

    .line 159
    if-eqz v16, :cond_d

    .line 160
    .line 161
    const/high16 v16, 0x800000

    .line 162
    .line 163
    goto :goto_c

    .line 164
    :cond_c
    move-object/from16 v4, p7

    .line 165
    .line 166
    :cond_d
    const/high16 v16, 0x400000

    .line 167
    .line 168
    :goto_c
    or-int v3, v3, v16

    .line 169
    .line 170
    const/high16 v16, 0x36000000

    .line 171
    .line 172
    or-int v3, v3, v16

    .line 173
    .line 174
    move/from16 v16, v13

    .line 175
    .line 176
    and-int/lit16 v13, v2, 0x400

    .line 177
    .line 178
    if-eqz v13, :cond_e

    .line 179
    .line 180
    const/16 v18, 0x6006

    .line 181
    .line 182
    move-object/from16 v5, p9

    .line 183
    .line 184
    const/16 v19, 0x6000

    .line 185
    .line 186
    :goto_d
    move/from16 v0, v18

    .line 187
    .line 188
    goto :goto_f

    .line 189
    :cond_e
    move-object/from16 v5, p9

    .line 190
    .line 191
    const/16 v19, 0x6000

    .line 192
    .line 193
    invoke-virtual {v15, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v18

    .line 197
    if-eqz v18, :cond_f

    .line 198
    .line 199
    const/16 v18, 0x4

    .line 200
    .line 201
    goto :goto_e

    .line 202
    :cond_f
    const/16 v18, 0x2

    .line 203
    .line 204
    :goto_e
    or-int v18, v19, v18

    .line 205
    .line 206
    goto :goto_d

    .line 207
    :goto_f
    or-int/lit16 v0, v0, 0x590

    .line 208
    .line 209
    const v18, 0x12492493

    .line 210
    .line 211
    .line 212
    move/from16 p14, v3

    .line 213
    .line 214
    and-int v3, p14, v18

    .line 215
    .line 216
    const/16 v18, 0x1

    .line 217
    .line 218
    const v4, 0x12492492

    .line 219
    .line 220
    .line 221
    const/16 v20, 0x0

    .line 222
    .line 223
    if-ne v3, v4, :cond_11

    .line 224
    .line 225
    and-int/lit16 v3, v0, 0x2493

    .line 226
    .line 227
    const/16 v4, 0x2492

    .line 228
    .line 229
    if-eq v3, v4, :cond_10

    .line 230
    .line 231
    goto :goto_10

    .line 232
    :cond_10
    move/from16 v3, v20

    .line 233
    .line 234
    goto :goto_11

    .line 235
    :cond_11
    :goto_10
    move/from16 v3, v18

    .line 236
    .line 237
    :goto_11
    and-int/lit8 v4, p14, 0x1

    .line 238
    .line 239
    invoke-virtual {v15, v4, v3}, Lz0/q;->s(IZ)Z

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    if-eqz v3, :cond_1f

    .line 244
    .line 245
    invoke-virtual {v15}, Lz0/q;->z0()V

    .line 246
    .line 247
    .line 248
    and-int/lit8 v3, p15, 0x1

    .line 249
    .line 250
    const v4, -0x1c00001

    .line 251
    .line 252
    .line 253
    if-eqz v3, :cond_14

    .line 254
    .line 255
    invoke-virtual {v15}, Lz0/q;->g0()Z

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    if-eqz v3, :cond_12

    .line 260
    .line 261
    goto :goto_13

    .line 262
    :cond_12
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 263
    .line 264
    .line 265
    and-int/lit16 v3, v2, 0x80

    .line 266
    .line 267
    if-eqz v3, :cond_13

    .line 268
    .line 269
    and-int v3, p14, v4

    .line 270
    .line 271
    goto :goto_12

    .line 272
    :cond_13
    move/from16 v3, p14

    .line 273
    .line 274
    :goto_12
    and-int/lit16 v0, v0, -0x1c71

    .line 275
    .line 276
    move-object/from16 v4, p7

    .line 277
    .line 278
    move-object/from16 v10, p10

    .line 279
    .line 280
    move-object/from16 v13, p11

    .line 281
    .line 282
    move-object/from16 v6, p12

    .line 283
    .line 284
    move-object v12, v14

    .line 285
    move v14, v3

    .line 286
    move v3, v0

    .line 287
    move-object v0, v7

    .line 288
    move v7, v11

    .line 289
    move-object v11, v5

    .line 290
    move/from16 v5, p8

    .line 291
    .line 292
    goto/16 :goto_17

    .line 293
    .line 294
    :cond_14
    :goto_13
    if-eqz v6, :cond_15

    .line 295
    .line 296
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 297
    .line 298
    goto :goto_14

    .line 299
    :cond_15
    move-object v3, v7

    .line 300
    :goto_14
    if-eqz v10, :cond_16

    .line 301
    .line 302
    move/from16 v11, v20

    .line 303
    .line 304
    :cond_16
    if-eqz v12, :cond_17

    .line 305
    .line 306
    sget-object v6, LO0/c$a;->k:LO0/e$b;

    .line 307
    .line 308
    goto :goto_15

    .line 309
    :cond_17
    move-object v6, v14

    .line 310
    :goto_15
    and-int/lit16 v7, v2, 0x80

    .line 311
    .line 312
    const/4 v10, 0x0

    .line 313
    if-eqz v7, :cond_18

    .line 314
    .line 315
    and-int/lit8 v7, p14, 0xe

    .line 316
    .line 317
    const/high16 v12, 0x30000

    .line 318
    .line 319
    or-int/2addr v7, v12

    .line 320
    const/16 v12, 0x1e

    .line 321
    .line 322
    invoke-static {v1, v10, v15, v7, v12}, LEg/b;->c(LX/d;LX/O;Lz0/n;II)LO/v1;

    .line 323
    .line 324
    .line 325
    move-result-object v7

    .line 326
    and-int v4, p14, v4

    .line 327
    .line 328
    goto :goto_16

    .line 329
    :cond_18
    move-object/from16 v7, p7

    .line 330
    .line 331
    move/from16 v4, p14

    .line 332
    .line 333
    :goto_16
    if-eqz v13, :cond_19

    .line 334
    .line 335
    move-object v5, v10

    .line 336
    :cond_19
    sget-object v10, LO/D0;->Horizontal:LO/D0;

    .line 337
    .line 338
    and-int/lit8 v12, v4, 0xe

    .line 339
    .line 340
    or-int/lit16 v12, v12, 0x1b0

    .line 341
    .line 342
    and-int/lit8 v13, v12, 0xe

    .line 343
    .line 344
    xor-int/lit8 v13, v13, 0x6

    .line 345
    .line 346
    const/4 v14, 0x4

    .line 347
    if-le v13, v14, :cond_1a

    .line 348
    .line 349
    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v13

    .line 353
    if-nez v13, :cond_1b

    .line 354
    .line 355
    :cond_1a
    and-int/lit8 v12, v12, 0x6

    .line 356
    .line 357
    if-ne v12, v14, :cond_1c

    .line 358
    .line 359
    :cond_1b
    move/from16 v20, v18

    .line 360
    .line 361
    :cond_1c
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v12

    .line 365
    if-nez v20, :cond_1d

    .line 366
    .line 367
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 368
    .line 369
    if-ne v12, v13, :cond_1e

    .line 370
    .line 371
    :cond_1d
    new-instance v12, LX/a;

    .line 372
    .line 373
    invoke-direct {v12, v1, v10}, LX/a;-><init>(LX/d;LO/D0;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v15, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 377
    .line 378
    .line 379
    :cond_1e
    move-object v10, v12

    .line 380
    check-cast v10, LX/a;

    .line 381
    .line 382
    sget-object v12, LP/o$a;->a:LP/o$a;

    .line 383
    .line 384
    invoke-static {v15}, LK/a1;->a(Lz0/n;)LK/X0;

    .line 385
    .line 386
    .line 387
    move-result-object v13

    .line 388
    and-int/lit16 v0, v0, -0x1c71

    .line 389
    .line 390
    move-object v14, v3

    .line 391
    move v3, v0

    .line 392
    move-object v0, v14

    .line 393
    move-object v14, v12

    .line 394
    move-object v12, v6

    .line 395
    move-object v6, v13

    .line 396
    move-object v13, v14

    .line 397
    move v14, v4

    .line 398
    move-object v4, v7

    .line 399
    move v7, v11

    .line 400
    move-object v11, v5

    .line 401
    move/from16 v5, v18

    .line 402
    .line 403
    :goto_17
    invoke-virtual {v15}, Lz0/q;->Z()V

    .line 404
    .line 405
    .line 406
    move/from16 v17, v3

    .line 407
    .line 408
    sget-object v3, LO/D0;->Horizontal:LO/D0;

    .line 409
    .line 410
    shr-int/lit8 v18, v14, 0x3

    .line 411
    .line 412
    move-object/from16 p1, v0

    .line 413
    .line 414
    and-int/lit8 v0, v18, 0xe

    .line 415
    .line 416
    move/from16 v1, v19

    .line 417
    .line 418
    or-int/2addr v0, v1

    .line 419
    shl-int/lit8 v1, v14, 0x3

    .line 420
    .line 421
    and-int/lit8 v1, v1, 0x70

    .line 422
    .line 423
    or-int/2addr v0, v1

    .line 424
    and-int/lit16 v1, v14, 0x380

    .line 425
    .line 426
    or-int/2addr v0, v1

    .line 427
    or-int/lit16 v0, v0, 0xc00

    .line 428
    .line 429
    shr-int/lit8 v1, v14, 0x6

    .line 430
    .line 431
    const/high16 v18, 0x70000

    .line 432
    .line 433
    and-int v18, v1, v18

    .line 434
    .line 435
    or-int v0, v0, v18

    .line 436
    .line 437
    or-int v0, v0, v16

    .line 438
    .line 439
    shl-int/lit8 v16, v14, 0xc

    .line 440
    .line 441
    const/high16 v18, 0xe000000

    .line 442
    .line 443
    and-int v18, v16, v18

    .line 444
    .line 445
    or-int v0, v0, v18

    .line 446
    .line 447
    const/high16 v18, 0x70000000

    .line 448
    .line 449
    and-int v16, v16, v18

    .line 450
    .line 451
    or-int v16, v0, v16

    .line 452
    .line 453
    shr-int/lit8 v0, v14, 0x9

    .line 454
    .line 455
    and-int/lit8 v0, v0, 0xe

    .line 456
    .line 457
    or-int/lit16 v0, v0, 0xc00

    .line 458
    .line 459
    shl-int/lit8 v14, v17, 0x6

    .line 460
    .line 461
    and-int/lit16 v14, v14, 0x380

    .line 462
    .line 463
    or-int/2addr v0, v14

    .line 464
    const v14, 0xe000

    .line 465
    .line 466
    .line 467
    and-int/2addr v1, v14

    .line 468
    or-int/2addr v0, v1

    .line 469
    const/high16 v1, 0x1b0000

    .line 470
    .line 471
    or-int v17, v0, v1

    .line 472
    .line 473
    move-object/from16 v1, p0

    .line 474
    .line 475
    move-object/from16 v0, p1

    .line 476
    .line 477
    move-object/from16 v2, p2

    .line 478
    .line 479
    move-object/from16 v14, p13

    .line 480
    .line 481
    invoke-static/range {v0 .. v17}, LX/j;->a(LO0/i;LX/d;LS/T0;LO/D0;LO/v1;ZLK/X0;IFLX/n;LX/a;Loi/l;LO0/e$b;LP/o$a;LH0/h;Lz0/n;II)V

    .line 482
    .line 483
    .line 484
    move-object v2, v11

    .line 485
    move-object v11, v10

    .line 486
    move-object v10, v2

    .line 487
    move-object v2, v0

    .line 488
    move-object v8, v4

    .line 489
    move v9, v5

    .line 490
    move v5, v7

    .line 491
    move-object v7, v12

    .line 492
    move-object v12, v13

    .line 493
    move-object v13, v6

    .line 494
    goto :goto_18

    .line 495
    :cond_1f
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 496
    .line 497
    .line 498
    move-object/from16 v8, p7

    .line 499
    .line 500
    move/from16 v9, p8

    .line 501
    .line 502
    move-object/from16 v12, p11

    .line 503
    .line 504
    move-object/from16 v13, p12

    .line 505
    .line 506
    move-object v10, v5

    .line 507
    move-object v2, v7

    .line 508
    move v5, v11

    .line 509
    move-object v7, v14

    .line 510
    move-object/from16 v11, p10

    .line 511
    .line 512
    :goto_18
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 513
    .line 514
    .line 515
    move-result-object v0

    .line 516
    if-eqz v0, :cond_20

    .line 517
    .line 518
    move-object v1, v0

    .line 519
    new-instance v0, LX/t;

    .line 520
    .line 521
    move-object/from16 v3, p2

    .line 522
    .line 523
    move-object/from16 v4, p3

    .line 524
    .line 525
    move/from16 v6, p5

    .line 526
    .line 527
    move-object/from16 v14, p13

    .line 528
    .line 529
    move/from16 v15, p15

    .line 530
    .line 531
    move/from16 v16, p16

    .line 532
    .line 533
    move-object/from16 v21, v1

    .line 534
    .line 535
    move-object/from16 v1, p0

    .line 536
    .line 537
    invoke-direct/range {v0 .. v16}, LX/t;-><init>(LX/d;LO0/i;LS/T0;LX/n;IFLO0/e$b;LO/v1;ZLoi/l;LX/a;LP/o$a;LK/X0;LH0/h;II)V

    .line 538
    .line 539
    .line 540
    move-object/from16 v1, v21

    .line 541
    .line 542
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    .line 543
    .line 544
    :cond_20
    return-void
.end method
