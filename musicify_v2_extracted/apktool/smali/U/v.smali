.class public final LU/v;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LU/L;LS/T0;ZLO/C;ZLK/X0;LO0/e$a;LS/e$m;LO0/e$b;LS/e$e;Loi/l;Lz0/n;III)V
    .locals 37

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move-object/from16 v5, p2

    .line 6
    .line 7
    move/from16 v4, p3

    .line 8
    .line 9
    move/from16 v0, p5

    .line 10
    .line 11
    move-object/from16 v14, p11

    .line 12
    .line 13
    move/from16 v15, p13

    .line 14
    .line 15
    move/from16 v2, p14

    .line 16
    .line 17
    move/from16 v6, p15

    .line 18
    .line 19
    const/16 v7, 0x400

    .line 20
    .line 21
    const v10, 0x37213af3

    .line 22
    .line 23
    .line 24
    move-object/from16 v11, p12

    .line 25
    .line 26
    invoke-interface {v11, v10}, Lz0/n;->i(I)Lz0/q;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    and-int/lit8 v11, v15, 0x6

    .line 31
    .line 32
    if-nez v11, :cond_1

    .line 33
    .line 34
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v11

    .line 38
    if-eqz v11, :cond_0

    .line 39
    .line 40
    const/4 v11, 0x4

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v11, 0x2

    .line 43
    :goto_0
    or-int/2addr v11, v15

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v11, v15

    .line 46
    :goto_1
    and-int/lit8 v16, v15, 0x30

    .line 47
    .line 48
    const/16 v17, 0x10

    .line 49
    .line 50
    if-nez v16, :cond_3

    .line 51
    .line 52
    invoke-virtual {v10, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v16

    .line 56
    if-eqz v16, :cond_2

    .line 57
    .line 58
    const/16 v16, 0x20

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    move/from16 v16, v17

    .line 62
    .line 63
    :goto_2
    or-int v11, v11, v16

    .line 64
    .line 65
    :cond_3
    and-int/lit16 v12, v15, 0x180

    .line 66
    .line 67
    const/16 v18, 0x80

    .line 68
    .line 69
    const/16 v19, 0x1

    .line 70
    .line 71
    if-nez v12, :cond_5

    .line 72
    .line 73
    invoke-virtual {v10, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v12

    .line 77
    if-eqz v12, :cond_4

    .line 78
    .line 79
    const/16 v12, 0x100

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_4
    move/from16 v12, v18

    .line 83
    .line 84
    :goto_3
    or-int/2addr v11, v12

    .line 85
    :cond_5
    and-int/lit16 v12, v15, 0xc00

    .line 86
    .line 87
    const/4 v9, 0x0

    .line 88
    if-nez v12, :cond_7

    .line 89
    .line 90
    invoke-virtual {v10, v9}, Lz0/q;->c(Z)Z

    .line 91
    .line 92
    .line 93
    move-result v12

    .line 94
    if-eqz v12, :cond_6

    .line 95
    .line 96
    const/16 v12, 0x800

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_6
    move v12, v7

    .line 100
    :goto_4
    or-int/2addr v11, v12

    .line 101
    :cond_7
    and-int/lit16 v12, v15, 0x6000

    .line 102
    .line 103
    if-nez v12, :cond_9

    .line 104
    .line 105
    invoke-virtual {v10, v4}, Lz0/q;->c(Z)Z

    .line 106
    .line 107
    .line 108
    move-result v12

    .line 109
    if-eqz v12, :cond_8

    .line 110
    .line 111
    const/16 v12, 0x4000

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_8
    const/16 v12, 0x2000

    .line 115
    .line 116
    :goto_5
    or-int/2addr v11, v12

    .line 117
    :cond_9
    const/high16 v12, 0x30000

    .line 118
    .line 119
    and-int/2addr v12, v15

    .line 120
    if-nez v12, :cond_b

    .line 121
    .line 122
    move-object/from16 v12, p4

    .line 123
    .line 124
    invoke-virtual {v10, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v22

    .line 128
    if-eqz v22, :cond_a

    .line 129
    .line 130
    const/high16 v22, 0x20000

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_a
    const/high16 v22, 0x10000

    .line 134
    .line 135
    :goto_6
    or-int v11, v11, v22

    .line 136
    .line 137
    goto :goto_7

    .line 138
    :cond_b
    move-object/from16 v12, p4

    .line 139
    .line 140
    :goto_7
    const/high16 v22, 0x180000

    .line 141
    .line 142
    and-int v23, v15, v22

    .line 143
    .line 144
    if-nez v23, :cond_d

    .line 145
    .line 146
    invoke-virtual {v10, v0}, Lz0/q;->c(Z)Z

    .line 147
    .line 148
    .line 149
    move-result v23

    .line 150
    if-eqz v23, :cond_c

    .line 151
    .line 152
    const/high16 v23, 0x100000

    .line 153
    .line 154
    goto :goto_8

    .line 155
    :cond_c
    const/high16 v23, 0x80000

    .line 156
    .line 157
    :goto_8
    or-int v11, v11, v23

    .line 158
    .line 159
    :cond_d
    const/high16 v23, 0xc00000

    .line 160
    .line 161
    and-int v24, v15, v23

    .line 162
    .line 163
    move-object/from16 v9, p6

    .line 164
    .line 165
    if-nez v24, :cond_f

    .line 166
    .line 167
    invoke-virtual {v10, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v25

    .line 171
    if-eqz v25, :cond_e

    .line 172
    .line 173
    const/high16 v25, 0x800000

    .line 174
    .line 175
    goto :goto_9

    .line 176
    :cond_e
    const/high16 v25, 0x400000

    .line 177
    .line 178
    :goto_9
    or-int v11, v11, v25

    .line 179
    .line 180
    :cond_f
    const/high16 v25, 0x6000000

    .line 181
    .line 182
    and-int v26, v15, v25

    .line 183
    .line 184
    if-nez v26, :cond_10

    .line 185
    .line 186
    const/high16 v26, 0x2000000

    .line 187
    .line 188
    or-int v11, v11, v26

    .line 189
    .line 190
    :cond_10
    and-int/lit16 v13, v6, 0x200

    .line 191
    .line 192
    const/high16 v27, 0x30000000

    .line 193
    .line 194
    if-eqz v13, :cond_11

    .line 195
    .line 196
    or-int v11, v11, v27

    .line 197
    .line 198
    goto :goto_b

    .line 199
    :cond_11
    and-int v28, v15, v27

    .line 200
    .line 201
    move-object/from16 v8, p7

    .line 202
    .line 203
    if-nez v28, :cond_13

    .line 204
    .line 205
    invoke-virtual {v10, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v29

    .line 209
    if-eqz v29, :cond_12

    .line 210
    .line 211
    const/high16 v29, 0x20000000

    .line 212
    .line 213
    goto :goto_a

    .line 214
    :cond_12
    const/high16 v29, 0x10000000

    .line 215
    .line 216
    :goto_a
    or-int v11, v11, v29

    .line 217
    .line 218
    :cond_13
    :goto_b
    and-int/lit16 v8, v6, 0x400

    .line 219
    .line 220
    if-eqz v8, :cond_14

    .line 221
    .line 222
    or-int/lit8 v29, v2, 0x6

    .line 223
    .line 224
    move/from16 p12, v8

    .line 225
    .line 226
    move/from16 v30, v29

    .line 227
    .line 228
    :goto_c
    const/16 v7, 0x800

    .line 229
    .line 230
    goto :goto_f

    .line 231
    :cond_14
    and-int/lit8 v29, v2, 0x6

    .line 232
    .line 233
    move-object/from16 v7, p8

    .line 234
    .line 235
    if-nez v29, :cond_16

    .line 236
    .line 237
    invoke-virtual {v10, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v30

    .line 241
    if-eqz v30, :cond_15

    .line 242
    .line 243
    const/16 v30, 0x4

    .line 244
    .line 245
    goto :goto_d

    .line 246
    :cond_15
    const/16 v30, 0x2

    .line 247
    .line 248
    :goto_d
    or-int v30, v2, v30

    .line 249
    .line 250
    :goto_e
    move/from16 p12, v8

    .line 251
    .line 252
    goto :goto_c

    .line 253
    :cond_16
    move/from16 v30, v2

    .line 254
    .line 255
    goto :goto_e

    .line 256
    :goto_f
    and-int/lit16 v8, v6, 0x800

    .line 257
    .line 258
    if-eqz v8, :cond_17

    .line 259
    .line 260
    or-int/lit8 v30, v30, 0x30

    .line 261
    .line 262
    :goto_10
    move/from16 v7, v30

    .line 263
    .line 264
    goto :goto_11

    .line 265
    :cond_17
    and-int/lit8 v7, v2, 0x30

    .line 266
    .line 267
    if-nez v7, :cond_19

    .line 268
    .line 269
    move-object/from16 v7, p9

    .line 270
    .line 271
    invoke-virtual {v10, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v31

    .line 275
    if-eqz v31, :cond_18

    .line 276
    .line 277
    const/16 v17, 0x20

    .line 278
    .line 279
    :cond_18
    or-int v30, v30, v17

    .line 280
    .line 281
    goto :goto_10

    .line 282
    :cond_19
    move-object/from16 v7, p9

    .line 283
    .line 284
    goto :goto_10

    .line 285
    :goto_11
    move/from16 v17, v8

    .line 286
    .line 287
    and-int/lit16 v8, v6, 0x1000

    .line 288
    .line 289
    if-eqz v8, :cond_1a

    .line 290
    .line 291
    or-int/lit16 v7, v7, 0x180

    .line 292
    .line 293
    goto :goto_12

    .line 294
    :cond_1a
    and-int/lit16 v6, v2, 0x180

    .line 295
    .line 296
    if-nez v6, :cond_1c

    .line 297
    .line 298
    move-object/from16 v6, p10

    .line 299
    .line 300
    invoke-virtual {v10, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v30

    .line 304
    if-eqz v30, :cond_1b

    .line 305
    .line 306
    const/16 v18, 0x100

    .line 307
    .line 308
    :cond_1b
    or-int v7, v7, v18

    .line 309
    .line 310
    goto :goto_12

    .line 311
    :cond_1c
    move-object/from16 v6, p10

    .line 312
    .line 313
    :goto_12
    and-int/lit16 v6, v2, 0xc00

    .line 314
    .line 315
    if-nez v6, :cond_1e

    .line 316
    .line 317
    invoke-virtual {v10, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v6

    .line 321
    if-eqz v6, :cond_1d

    .line 322
    .line 323
    const/16 v29, 0x800

    .line 324
    .line 325
    goto :goto_13

    .line 326
    :cond_1d
    const/16 v29, 0x400

    .line 327
    .line 328
    :goto_13
    or-int v7, v7, v29

    .line 329
    .line 330
    :cond_1e
    const v6, 0x12492493

    .line 331
    .line 332
    .line 333
    and-int/2addr v6, v11

    .line 334
    const v2, 0x12492492

    .line 335
    .line 336
    .line 337
    if-ne v6, v2, :cond_20

    .line 338
    .line 339
    and-int/lit16 v2, v7, 0x493

    .line 340
    .line 341
    const/16 v6, 0x492

    .line 342
    .line 343
    if-eq v2, v6, :cond_1f

    .line 344
    .line 345
    goto :goto_14

    .line 346
    :cond_1f
    const/4 v2, 0x0

    .line 347
    goto :goto_15

    .line 348
    :cond_20
    :goto_14
    move/from16 v2, v19

    .line 349
    .line 350
    :goto_15
    and-int/lit8 v6, v11, 0x1

    .line 351
    .line 352
    invoke-virtual {v10, v6, v2}, Lz0/q;->s(IZ)Z

    .line 353
    .line 354
    .line 355
    move-result v2

    .line 356
    if-eqz v2, :cond_57

    .line 357
    .line 358
    invoke-virtual {v10}, Lz0/q;->z0()V

    .line 359
    .line 360
    .line 361
    and-int/lit8 v2, v15, 0x1

    .line 362
    .line 363
    const v6, -0xe000001

    .line 364
    .line 365
    .line 366
    const/16 v18, 0x0

    .line 367
    .line 368
    if-eqz v2, :cond_22

    .line 369
    .line 370
    invoke-virtual {v10}, Lz0/q;->g0()Z

    .line 371
    .line 372
    .line 373
    move-result v2

    .line 374
    if-eqz v2, :cond_21

    .line 375
    .line 376
    goto :goto_16

    .line 377
    :cond_21
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 378
    .line 379
    .line 380
    and-int v2, v11, v6

    .line 381
    .line 382
    move-object/from16 v6, p7

    .line 383
    .line 384
    move-object/from16 v13, p9

    .line 385
    .line 386
    move-object/from16 v8, p10

    .line 387
    .line 388
    move v11, v7

    .line 389
    move-object/from16 v7, p8

    .line 390
    .line 391
    goto :goto_1a

    .line 392
    :cond_22
    :goto_16
    and-int v2, v11, v6

    .line 393
    .line 394
    if-eqz v13, :cond_23

    .line 395
    .line 396
    move-object/from16 v6, v18

    .line 397
    .line 398
    goto :goto_17

    .line 399
    :cond_23
    move-object/from16 v6, p7

    .line 400
    .line 401
    :goto_17
    if-eqz p12, :cond_24

    .line 402
    .line 403
    move-object/from16 v11, v18

    .line 404
    .line 405
    goto :goto_18

    .line 406
    :cond_24
    move-object/from16 v11, p8

    .line 407
    .line 408
    :goto_18
    if-eqz v17, :cond_25

    .line 409
    .line 410
    move-object/from16 v13, v18

    .line 411
    .line 412
    goto :goto_19

    .line 413
    :cond_25
    move-object/from16 v13, p9

    .line 414
    .line 415
    :goto_19
    if-eqz v8, :cond_26

    .line 416
    .line 417
    move-object v8, v11

    .line 418
    move v11, v7

    .line 419
    move-object v7, v8

    .line 420
    move-object/from16 v8, v18

    .line 421
    .line 422
    goto :goto_1a

    .line 423
    :cond_26
    move-object v8, v11

    .line 424
    move v11, v7

    .line 425
    move-object v7, v8

    .line 426
    move-object/from16 v8, p10

    .line 427
    .line 428
    :goto_1a
    invoke-virtual {v10}, Lz0/q;->Z()V

    .line 429
    .line 430
    .line 431
    shr-int/lit8 v17, v2, 0x3

    .line 432
    .line 433
    and-int/lit8 v29, v17, 0xe

    .line 434
    .line 435
    shr-int/lit8 v30, v11, 0x6

    .line 436
    .line 437
    and-int/lit8 v30, v30, 0x70

    .line 438
    .line 439
    or-int v30, v29, v30

    .line 440
    .line 441
    move/from16 p7, v2

    .line 442
    .line 443
    invoke-static {v14, v10}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    and-int/lit8 v31, v30, 0xe

    .line 448
    .line 449
    xor-int/lit8 v9, v31, 0x6

    .line 450
    .line 451
    move/from16 p8, v11

    .line 452
    .line 453
    const/4 v11, 0x4

    .line 454
    if-le v9, v11, :cond_27

    .line 455
    .line 456
    invoke-virtual {v10, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result v9

    .line 460
    if-nez v9, :cond_28

    .line 461
    .line 462
    :cond_27
    and-int/lit8 v9, v30, 0x6

    .line 463
    .line 464
    if-ne v9, v11, :cond_29

    .line 465
    .line 466
    :cond_28
    move/from16 v9, v19

    .line 467
    .line 468
    goto :goto_1b

    .line 469
    :cond_29
    const/4 v9, 0x0

    .line 470
    :goto_1b
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    move-result-object v11

    .line 474
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 475
    .line 476
    if-nez v9, :cond_2b

    .line 477
    .line 478
    if-ne v11, v14, :cond_2a

    .line 479
    .line 480
    goto :goto_1c

    .line 481
    :cond_2a
    move/from16 v15, v19

    .line 482
    .line 483
    goto :goto_1d

    .line 484
    :cond_2b
    :goto_1c
    new-instance v9, LU/e;

    .line 485
    .line 486
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 487
    .line 488
    .line 489
    new-instance v11, Lz0/A0;

    .line 490
    .line 491
    const v12, 0x7fffffff

    .line 492
    .line 493
    .line 494
    invoke-direct {v11, v12}, Lz0/A0;-><init>(I)V

    .line 495
    .line 496
    .line 497
    iput-object v11, v9, LU/e;->a:Lz0/A0;

    .line 498
    .line 499
    new-instance v11, Lz0/A0;

    .line 500
    .line 501
    invoke-direct {v11, v12}, Lz0/A0;-><init>(I)V

    .line 502
    .line 503
    .line 504
    iput-object v11, v9, LU/e;->b:Lz0/A0;

    .line 505
    .line 506
    sget-object v11, Lz0/a1;->a:Lz0/a1;

    .line 507
    .line 508
    new-instance v12, LF7/c;

    .line 509
    .line 510
    move/from16 v15, v19

    .line 511
    .line 512
    invoke-direct {v12, v2, v15}, LF7/c;-><init>(Ljava/lang/Object;I)V

    .line 513
    .line 514
    .line 515
    invoke-static {v12, v11}, LC4/f;->g(Loi/a;Lz0/t1;)Lz0/M;

    .line 516
    .line 517
    .line 518
    move-result-object v2

    .line 519
    new-instance v12, LU/q;

    .line 520
    .line 521
    invoke-direct {v12, v2, v3, v9}, LU/q;-><init>(Lz0/M;LU/L;LU/e;)V

    .line 522
    .line 523
    .line 524
    invoke-static {v12, v11}, LC4/f;->g(Loi/a;Lz0/t1;)Lz0/M;

    .line 525
    .line 526
    .line 527
    move-result-object v31

    .line 528
    new-instance v30, LU/r;

    .line 529
    .line 530
    const-class v32, Lz0/D1;

    .line 531
    .line 532
    const-string v33, "value"

    .line 533
    .line 534
    const-string v34, "getValue()Ljava/lang/Object;"

    .line 535
    .line 536
    const/16 v35, 0x0

    .line 537
    .line 538
    invoke-direct/range {v30 .. v35}, Lkotlin/jvm/internal/A;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 539
    .line 540
    .line 541
    move-object/from16 v11, v30

    .line 542
    .line 543
    invoke-virtual {v10, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 544
    .line 545
    .line 546
    :goto_1d
    check-cast v11, Lvi/m;

    .line 547
    .line 548
    shr-int/lit8 v2, p7, 0x9

    .line 549
    .line 550
    and-int/lit8 v9, v2, 0x70

    .line 551
    .line 552
    or-int v9, v29, v9

    .line 553
    .line 554
    and-int/lit8 v12, v9, 0xe

    .line 555
    .line 556
    xor-int/lit8 v12, v12, 0x6

    .line 557
    .line 558
    const/4 v15, 0x4

    .line 559
    if-le v12, v15, :cond_2c

    .line 560
    .line 561
    invoke-virtual {v10, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 562
    .line 563
    .line 564
    move-result v12

    .line 565
    if-nez v12, :cond_2d

    .line 566
    .line 567
    :cond_2c
    and-int/lit8 v12, v9, 0x6

    .line 568
    .line 569
    if-ne v12, v15, :cond_2e

    .line 570
    .line 571
    :cond_2d
    const/4 v12, 0x1

    .line 572
    goto :goto_1e

    .line 573
    :cond_2e
    const/4 v12, 0x0

    .line 574
    :goto_1e
    and-int/lit8 v26, v9, 0x70

    .line 575
    .line 576
    xor-int/lit8 v15, v26, 0x30

    .line 577
    .line 578
    move/from16 p9, v2

    .line 579
    .line 580
    const/16 v2, 0x20

    .line 581
    .line 582
    if-le v15, v2, :cond_2f

    .line 583
    .line 584
    invoke-virtual {v10, v4}, Lz0/q;->c(Z)Z

    .line 585
    .line 586
    .line 587
    move-result v15

    .line 588
    if-nez v15, :cond_30

    .line 589
    .line 590
    :cond_2f
    and-int/lit8 v9, v9, 0x30

    .line 591
    .line 592
    if-ne v9, v2, :cond_31

    .line 593
    .line 594
    :cond_30
    const/4 v2, 0x1

    .line 595
    goto :goto_1f

    .line 596
    :cond_31
    const/4 v2, 0x0

    .line 597
    :goto_1f
    or-int/2addr v2, v12

    .line 598
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v9

    .line 602
    if-nez v2, :cond_32

    .line 603
    .line 604
    if-ne v9, v14, :cond_33

    .line 605
    .line 606
    :cond_32
    new-instance v9, LU/f;

    .line 607
    .line 608
    invoke-direct {v9, v3, v4}, LU/f;-><init>(LU/L;Z)V

    .line 609
    .line 610
    .line 611
    invoke-virtual {v10, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 612
    .line 613
    .line 614
    :cond_33
    move-object v15, v9

    .line 615
    check-cast v15, LW/o0;

    .line 616
    .line 617
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 618
    .line 619
    .line 620
    move-result-object v2

    .line 621
    if-ne v2, v14, :cond_34

    .line 622
    .line 623
    sget-object v2, Lz0/V;->a:Lz0/S;

    .line 624
    .line 625
    invoke-virtual {v10}, Lz0/q;->p()Lei/e;

    .line 626
    .line 627
    .line 628
    move-result-object v2

    .line 629
    invoke-static {v2, v10}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 630
    .line 631
    .line 632
    move-result-object v2

    .line 633
    :cond_34
    move-object v9, v2

    .line 634
    check-cast v9, LNj/G;

    .line 635
    .line 636
    sget-object v2, Lp1/o0;->g:Lz0/E1;

    .line 637
    .line 638
    invoke-virtual {v10, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 639
    .line 640
    .line 641
    move-result-object v2

    .line 642
    check-cast v2, LV0/I;

    .line 643
    .line 644
    sget-object v12, Lp1/o0;->v:Lz0/T;

    .line 645
    .line 646
    invoke-virtual {v10, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 647
    .line 648
    .line 649
    move-result-object v12

    .line 650
    check-cast v12, Ljava/lang/Boolean;

    .line 651
    .line 652
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 653
    .line 654
    .line 655
    move-result v12

    .line 656
    if-nez v12, :cond_35

    .line 657
    .line 658
    sget-object v18, LW/K0;->a:LW/K0$a;

    .line 659
    .line 660
    :cond_35
    move-object/from16 v12, v18

    .line 661
    .line 662
    const v18, 0xfff0

    .line 663
    .line 664
    .line 665
    and-int v18, p7, v18

    .line 666
    .line 667
    const/high16 v26, 0x380000

    .line 668
    .line 669
    and-int v30, p9, v26

    .line 670
    .line 671
    or-int v18, v18, v30

    .line 672
    .line 673
    shl-int/lit8 v30, p8, 0x12

    .line 674
    .line 675
    const/high16 v31, 0x1c00000

    .line 676
    .line 677
    and-int v32, v30, v31

    .line 678
    .line 679
    or-int v18, v18, v32

    .line 680
    .line 681
    const/high16 v32, 0xe000000

    .line 682
    .line 683
    and-int v30, v30, v32

    .line 684
    .line 685
    or-int v18, v18, v30

    .line 686
    .line 687
    shl-int/lit8 v30, p8, 0x1b

    .line 688
    .line 689
    const/high16 v33, 0x70000000

    .line 690
    .line 691
    and-int v30, v30, v33

    .line 692
    .line 693
    move-object/from16 p7, v9

    .line 694
    .line 695
    or-int v9, v18, v30

    .line 696
    .line 697
    and-int/lit8 v18, v9, 0x70

    .line 698
    .line 699
    move-object/from16 p8, v11

    .line 700
    .line 701
    xor-int/lit8 v11, v18, 0x30

    .line 702
    .line 703
    const/16 v0, 0x20

    .line 704
    .line 705
    if-le v11, v0, :cond_36

    .line 706
    .line 707
    invoke-virtual {v10, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 708
    .line 709
    .line 710
    move-result v11

    .line 711
    if-nez v11, :cond_37

    .line 712
    .line 713
    :cond_36
    and-int/lit8 v11, v9, 0x30

    .line 714
    .line 715
    if-ne v11, v0, :cond_38

    .line 716
    .line 717
    :cond_37
    const/4 v0, 0x1

    .line 718
    goto :goto_20

    .line 719
    :cond_38
    const/4 v0, 0x0

    .line 720
    :goto_20
    and-int/lit16 v11, v9, 0x380

    .line 721
    .line 722
    xor-int/lit16 v11, v11, 0x180

    .line 723
    .line 724
    move/from16 p9, v0

    .line 725
    .line 726
    const/16 v0, 0x100

    .line 727
    .line 728
    if-le v11, v0, :cond_39

    .line 729
    .line 730
    invoke-virtual {v10, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 731
    .line 732
    .line 733
    move-result v11

    .line 734
    if-nez v11, :cond_3a

    .line 735
    .line 736
    :cond_39
    and-int/lit16 v11, v9, 0x180

    .line 737
    .line 738
    if-ne v11, v0, :cond_3b

    .line 739
    .line 740
    :cond_3a
    const/4 v0, 0x1

    .line 741
    goto :goto_21

    .line 742
    :cond_3b
    const/4 v0, 0x0

    .line 743
    :goto_21
    or-int v0, p9, v0

    .line 744
    .line 745
    and-int/lit16 v11, v9, 0x1c00

    .line 746
    .line 747
    xor-int/lit16 v11, v11, 0xc00

    .line 748
    .line 749
    move/from16 p9, v0

    .line 750
    .line 751
    const/16 v0, 0x800

    .line 752
    .line 753
    if-le v11, v0, :cond_3c

    .line 754
    .line 755
    const/4 v11, 0x0

    .line 756
    invoke-virtual {v10, v11}, Lz0/q;->c(Z)Z

    .line 757
    .line 758
    .line 759
    move-result v16

    .line 760
    if-nez v16, :cond_3d

    .line 761
    .line 762
    :cond_3c
    and-int/lit16 v11, v9, 0xc00

    .line 763
    .line 764
    if-ne v11, v0, :cond_3e

    .line 765
    .line 766
    :cond_3d
    const/4 v11, 0x1

    .line 767
    goto :goto_22

    .line 768
    :cond_3e
    const/4 v11, 0x0

    .line 769
    :goto_22
    or-int v0, p9, v11

    .line 770
    .line 771
    const v11, 0xe000

    .line 772
    .line 773
    .line 774
    and-int/2addr v11, v9

    .line 775
    xor-int/lit16 v11, v11, 0x6000

    .line 776
    .line 777
    move/from16 p9, v0

    .line 778
    .line 779
    const/16 v0, 0x4000

    .line 780
    .line 781
    if-le v11, v0, :cond_3f

    .line 782
    .line 783
    invoke-virtual {v10, v4}, Lz0/q;->c(Z)Z

    .line 784
    .line 785
    .line 786
    move-result v11

    .line 787
    if-nez v11, :cond_40

    .line 788
    .line 789
    :cond_3f
    and-int/lit16 v11, v9, 0x6000

    .line 790
    .line 791
    if-ne v11, v0, :cond_41

    .line 792
    .line 793
    :cond_40
    const/4 v11, 0x1

    .line 794
    goto :goto_23

    .line 795
    :cond_41
    const/4 v11, 0x0

    .line 796
    :goto_23
    or-int v0, p9, v11

    .line 797
    .line 798
    const/4 v11, 0x0

    .line 799
    invoke-virtual {v10, v11}, Lz0/q;->e(I)Z

    .line 800
    .line 801
    .line 802
    move-result v16

    .line 803
    or-int v0, v0, v16

    .line 804
    .line 805
    and-int v16, v9, v26

    .line 806
    .line 807
    xor-int v11, v16, v22

    .line 808
    .line 809
    move/from16 p9, v0

    .line 810
    .line 811
    const/high16 v0, 0x100000

    .line 812
    .line 813
    if-le v11, v0, :cond_42

    .line 814
    .line 815
    invoke-virtual {v10, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 816
    .line 817
    .line 818
    move-result v11

    .line 819
    if-nez v11, :cond_43

    .line 820
    .line 821
    :cond_42
    and-int v11, v9, v22

    .line 822
    .line 823
    if-ne v11, v0, :cond_44

    .line 824
    .line 825
    :cond_43
    const/4 v11, 0x1

    .line 826
    goto :goto_24

    .line 827
    :cond_44
    const/4 v11, 0x0

    .line 828
    :goto_24
    or-int v0, p9, v11

    .line 829
    .line 830
    and-int v11, v9, v31

    .line 831
    .line 832
    xor-int v11, v11, v23

    .line 833
    .line 834
    move/from16 p9, v0

    .line 835
    .line 836
    const/high16 v0, 0x800000

    .line 837
    .line 838
    if-le v11, v0, :cond_45

    .line 839
    .line 840
    invoke-virtual {v10, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 841
    .line 842
    .line 843
    move-result v11

    .line 844
    if-nez v11, :cond_46

    .line 845
    .line 846
    :cond_45
    and-int v11, v9, v23

    .line 847
    .line 848
    if-ne v11, v0, :cond_47

    .line 849
    .line 850
    :cond_46
    const/4 v11, 0x1

    .line 851
    goto :goto_25

    .line 852
    :cond_47
    const/4 v11, 0x0

    .line 853
    :goto_25
    or-int v0, p9, v11

    .line 854
    .line 855
    and-int v11, v9, v32

    .line 856
    .line 857
    xor-int v11, v11, v25

    .line 858
    .line 859
    move/from16 p9, v0

    .line 860
    .line 861
    const/high16 v0, 0x4000000

    .line 862
    .line 863
    if-le v11, v0, :cond_48

    .line 864
    .line 865
    invoke-virtual {v10, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 866
    .line 867
    .line 868
    move-result v11

    .line 869
    if-nez v11, :cond_49

    .line 870
    .line 871
    :cond_48
    and-int v11, v9, v25

    .line 872
    .line 873
    if-ne v11, v0, :cond_4a

    .line 874
    .line 875
    :cond_49
    const/4 v11, 0x1

    .line 876
    goto :goto_26

    .line 877
    :cond_4a
    const/4 v11, 0x0

    .line 878
    :goto_26
    or-int v0, p9, v11

    .line 879
    .line 880
    and-int v11, v9, v33

    .line 881
    .line 882
    xor-int v11, v11, v27

    .line 883
    .line 884
    move/from16 p9, v0

    .line 885
    .line 886
    const/high16 v0, 0x20000000

    .line 887
    .line 888
    if-le v11, v0, :cond_4b

    .line 889
    .line 890
    invoke-virtual {v10, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 891
    .line 892
    .line 893
    move-result v11

    .line 894
    if-nez v11, :cond_4c

    .line 895
    .line 896
    :cond_4b
    and-int v9, v9, v27

    .line 897
    .line 898
    if-ne v9, v0, :cond_4d

    .line 899
    .line 900
    :cond_4c
    const/4 v11, 0x1

    .line 901
    goto :goto_27

    .line 902
    :cond_4d
    const/4 v11, 0x0

    .line 903
    :goto_27
    or-int v0, p9, v11

    .line 904
    .line 905
    invoke-virtual {v10, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 906
    .line 907
    .line 908
    move-result v9

    .line 909
    or-int/2addr v0, v9

    .line 910
    invoke-virtual {v10, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 911
    .line 912
    .line 913
    move-result v9

    .line 914
    or-int/2addr v0, v9

    .line 915
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 916
    .line 917
    .line 918
    move-result-object v9

    .line 919
    if-nez v0, :cond_4e

    .line 920
    .line 921
    if-ne v9, v14, :cond_4f

    .line 922
    .line 923
    :cond_4e
    move-object/from16 v20, v10

    .line 924
    .line 925
    move-object v10, v2

    .line 926
    goto :goto_28

    .line 927
    :cond_4f
    move-object/from16 v4, p8

    .line 928
    .line 929
    move-object v12, v6

    .line 930
    move-object v11, v7

    .line 931
    move-object v0, v10

    .line 932
    move-object/from16 p7, v15

    .line 933
    .line 934
    const/4 v15, 0x4

    .line 935
    const/16 v19, 0x1

    .line 936
    .line 937
    move-object v10, v8

    .line 938
    goto :goto_29

    .line 939
    :goto_28
    new-instance v2, LU/u;

    .line 940
    .line 941
    move-object/from16 v9, p7

    .line 942
    .line 943
    move-object v11, v12

    .line 944
    move-object/from16 p7, v15

    .line 945
    .line 946
    move-object/from16 v0, v20

    .line 947
    .line 948
    const/4 v15, 0x4

    .line 949
    const/16 v19, 0x1

    .line 950
    .line 951
    move-object v12, v6

    .line 952
    move-object/from16 v6, p8

    .line 953
    .line 954
    invoke-direct/range {v2 .. v13}, LU/u;-><init>(LU/L;ZLS/T0;Lvi/m;LS/e$m;LS/e$e;LNj/G;LV0/I;LW/K0$a;LO0/e$a;LO0/e$b;)V

    .line 955
    .line 956
    .line 957
    move-object v4, v6

    .line 958
    move-object v11, v7

    .line 959
    move-object v10, v8

    .line 960
    invoke-virtual {v0, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 961
    .line 962
    .line 963
    move-object v9, v2

    .line 964
    :goto_29
    move-object/from16 v16, v9

    .line 965
    .line 966
    check-cast v16, LW/V;

    .line 967
    .line 968
    if-eqz p3, :cond_50

    .line 969
    .line 970
    sget-object v2, LO/D0;->Vertical:LO/D0;

    .line 971
    .line 972
    goto :goto_2a

    .line 973
    :cond_50
    sget-object v2, LO/D0;->Horizontal:LO/D0;

    .line 974
    .line 975
    :goto_2a
    if-eqz p5, :cond_56

    .line 976
    .line 977
    const v5, -0x7bcec0e8

    .line 978
    .line 979
    .line 980
    invoke-virtual {v0, v5}, Lz0/q;->P(I)V

    .line 981
    .line 982
    .line 983
    and-int/lit8 v5, v17, 0xe

    .line 984
    .line 985
    xor-int/lit8 v5, v5, 0x6

    .line 986
    .line 987
    if-le v5, v15, :cond_51

    .line 988
    .line 989
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 990
    .line 991
    .line 992
    move-result v5

    .line 993
    if-nez v5, :cond_52

    .line 994
    .line 995
    :cond_51
    and-int/lit8 v5, v17, 0x6

    .line 996
    .line 997
    if-ne v5, v15, :cond_53

    .line 998
    .line 999
    :cond_52
    move/from16 v9, v19

    .line 1000
    .line 1001
    :goto_2b
    const/4 v5, 0x0

    .line 1002
    goto :goto_2c

    .line 1003
    :cond_53
    const/4 v9, 0x0

    .line 1004
    goto :goto_2b

    .line 1005
    :goto_2c
    invoke-virtual {v0, v5}, Lz0/q;->e(I)Z

    .line 1006
    .line 1007
    .line 1008
    move-result v6

    .line 1009
    or-int/2addr v6, v9

    .line 1010
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v7

    .line 1014
    if-nez v6, :cond_54

    .line 1015
    .line 1016
    if-ne v7, v14, :cond_55

    .line 1017
    .line 1018
    :cond_54
    new-instance v7, LU/g;

    .line 1019
    .line 1020
    invoke-direct {v7, v3}, LU/g;-><init>(LU/L;)V

    .line 1021
    .line 1022
    .line 1023
    invoke-virtual {v0, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1024
    .line 1025
    .line 1026
    :cond_55
    check-cast v7, LU/g;

    .line 1027
    .line 1028
    iget-object v6, v3, LU/L;->o:LW/k;

    .line 1029
    .line 1030
    invoke-static {v7, v6, v2}, LW/m;->a(LW/p;LW/k;LO/D0;)LO0/i;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v6

    .line 1034
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 1035
    .line 1036
    .line 1037
    goto :goto_2d

    .line 1038
    :cond_56
    const/4 v5, 0x0

    .line 1039
    const v6, -0x7bc835d1

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual {v0, v6}, Lz0/q;->P(I)V

    .line 1043
    .line 1044
    .line 1045
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 1046
    .line 1047
    .line 1048
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 1049
    .line 1050
    :goto_2d
    iget-object v5, v3, LU/L;->l:LU/K;

    .line 1051
    .line 1052
    invoke-interface {v1, v5}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v5

    .line 1056
    iget-object v7, v3, LU/L;->m:LW/c;

    .line 1057
    .line 1058
    invoke-interface {v5, v7}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v5

    .line 1062
    move/from16 v7, p5

    .line 1063
    .line 1064
    move-object/from16 v9, p7

    .line 1065
    .line 1066
    invoke-static {v5, v4, v9, v2, v7}, LW/p0;->a(LO0/i;Lvi/m;LW/o0;LO/D0;Z)LO0/i;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v5

    .line 1070
    invoke-interface {v5, v6}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v5

    .line 1074
    iget-object v6, v3, LU/L;->n:LW/A;

    .line 1075
    .line 1076
    iget-object v6, v6, LW/A;->k:LO0/i;

    .line 1077
    .line 1078
    invoke-interface {v5, v6}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v5

    .line 1082
    const/4 v9, 0x0

    .line 1083
    iget-object v8, v3, LU/L;->g:LQ/l;

    .line 1084
    .line 1085
    move-object v14, v4

    .line 1086
    move v6, v7

    .line 1087
    move-object/from16 v7, p4

    .line 1088
    .line 1089
    move-object v4, v2

    .line 1090
    move-object v2, v5

    .line 1091
    move-object/from16 v5, p6

    .line 1092
    .line 1093
    invoke-static/range {v2 .. v9}, LK/r1;->a(LO0/i;LO/e1;LO/D0;LK/X0;ZLO/f0;LQ/l;LX/p;)LO0/i;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v17

    .line 1097
    const/16 v21, 0x0

    .line 1098
    .line 1099
    iget-object v2, v3, LU/L;->p:LW/f0;

    .line 1100
    .line 1101
    move-object/from16 v20, v0

    .line 1102
    .line 1103
    move-object/from16 v18, v2

    .line 1104
    .line 1105
    move-object/from16 v19, v16

    .line 1106
    .line 1107
    move-object/from16 v16, v14

    .line 1108
    .line 1109
    invoke-static/range {v16 .. v21}, LW/U;->a(Lvi/m;LO0/i;LW/f0;LW/V;Lz0/n;I)V

    .line 1110
    .line 1111
    .line 1112
    move-object v9, v11

    .line 1113
    move-object v8, v12

    .line 1114
    move-object v11, v10

    .line 1115
    move-object v10, v13

    .line 1116
    goto :goto_2e

    .line 1117
    :cond_57
    move-object/from16 v20, v10

    .line 1118
    .line 1119
    invoke-virtual/range {v20 .. v20}, Lz0/q;->I()V

    .line 1120
    .line 1121
    .line 1122
    move-object/from16 v8, p7

    .line 1123
    .line 1124
    move-object/from16 v9, p8

    .line 1125
    .line 1126
    move-object/from16 v10, p9

    .line 1127
    .line 1128
    move-object/from16 v11, p10

    .line 1129
    .line 1130
    :goto_2e
    invoke-virtual/range {v20 .. v20}, Lz0/q;->a0()Lz0/S0;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v0

    .line 1134
    if-eqz v0, :cond_58

    .line 1135
    .line 1136
    move-object v2, v0

    .line 1137
    new-instance v0, LU/s;

    .line 1138
    .line 1139
    move/from16 v4, p3

    .line 1140
    .line 1141
    move-object/from16 v5, p4

    .line 1142
    .line 1143
    move/from16 v6, p5

    .line 1144
    .line 1145
    move-object/from16 v7, p6

    .line 1146
    .line 1147
    move-object/from16 v12, p11

    .line 1148
    .line 1149
    move/from16 v13, p13

    .line 1150
    .line 1151
    move/from16 v14, p14

    .line 1152
    .line 1153
    move/from16 v15, p15

    .line 1154
    .line 1155
    move-object/from16 v36, v2

    .line 1156
    .line 1157
    move-object v2, v3

    .line 1158
    move-object/from16 v3, p2

    .line 1159
    .line 1160
    invoke-direct/range {v0 .. v15}, LU/s;-><init>(LO0/i;LU/L;LS/T0;ZLO/C;ZLK/X0;LO0/e$a;LS/e$m;LO0/e$b;LS/e$e;Loi/l;III)V

    .line 1161
    .line 1162
    .line 1163
    move-object/from16 v2, v36

    .line 1164
    .line 1165
    iput-object v0, v2, Lz0/S0;->d:Loi/p;

    .line 1166
    .line 1167
    :cond_58
    return-void
.end method
