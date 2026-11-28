.class public final LV/D;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LV/Z;LV/Q;LS/T0;LO/C;ZLK/X0;LS/e$m;LS/e$e;Loi/l;Lz0/n;II)V
    .locals 39

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move-object/from16 v6, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move/from16 v0, p5

    .line 10
    .line 11
    move-object/from16 v7, p7

    .line 12
    .line 13
    move-object/from16 v8, p8

    .line 14
    .line 15
    move-object/from16 v12, p9

    .line 16
    .line 17
    move/from16 v13, p11

    .line 18
    .line 19
    const/4 v14, 0x1

    .line 20
    const/4 v15, 0x0

    .line 21
    const v2, 0x2a3e8512

    .line 22
    .line 23
    .line 24
    move-object/from16 v5, p10

    .line 25
    .line 26
    invoke-interface {v5, v2}, Lz0/n;->i(I)Lz0/q;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    and-int/lit8 v5, v13, 0x6

    .line 31
    .line 32
    if-nez v5, :cond_1

    .line 33
    .line 34
    invoke-virtual {v2, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-eqz v5, :cond_0

    .line 39
    .line 40
    const/4 v5, 0x4

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v5, 0x2

    .line 43
    :goto_0
    or-int/2addr v5, v13

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v5, v13

    .line 46
    :goto_1
    and-int/lit8 v11, v13, 0x30

    .line 47
    .line 48
    const/16 v16, 0x10

    .line 49
    .line 50
    if-nez v11, :cond_3

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v11

    .line 56
    if-eqz v11, :cond_2

    .line 57
    .line 58
    const/16 v11, 0x20

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    move/from16 v11, v16

    .line 62
    .line 63
    :goto_2
    or-int/2addr v5, v11

    .line 64
    :cond_3
    and-int/lit16 v11, v13, 0x180

    .line 65
    .line 66
    if-nez v11, :cond_6

    .line 67
    .line 68
    and-int/lit16 v11, v13, 0x200

    .line 69
    .line 70
    if-nez v11, :cond_4

    .line 71
    .line 72
    invoke-virtual {v2, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v11

    .line 76
    goto :goto_3

    .line 77
    :cond_4
    invoke-virtual {v2, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v11

    .line 81
    :goto_3
    if-eqz v11, :cond_5

    .line 82
    .line 83
    const/16 v11, 0x100

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_5
    const/16 v11, 0x80

    .line 87
    .line 88
    :goto_4
    or-int/2addr v5, v11

    .line 89
    :cond_6
    and-int/lit16 v11, v13, 0xc00

    .line 90
    .line 91
    if-nez v11, :cond_8

    .line 92
    .line 93
    invoke-virtual {v2, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v11

    .line 97
    if-eqz v11, :cond_7

    .line 98
    .line 99
    const/16 v11, 0x800

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_7
    const/16 v11, 0x400

    .line 103
    .line 104
    :goto_5
    or-int/2addr v5, v11

    .line 105
    :cond_8
    and-int/lit16 v11, v13, 0x6000

    .line 106
    .line 107
    if-nez v11, :cond_a

    .line 108
    .line 109
    invoke-virtual {v2, v15}, Lz0/q;->c(Z)Z

    .line 110
    .line 111
    .line 112
    move-result v11

    .line 113
    if-eqz v11, :cond_9

    .line 114
    .line 115
    const/16 v11, 0x4000

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_9
    const/16 v11, 0x2000

    .line 119
    .line 120
    :goto_6
    or-int/2addr v5, v11

    .line 121
    :cond_a
    const/high16 v11, 0x30000

    .line 122
    .line 123
    and-int v18, v13, v11

    .line 124
    .line 125
    move/from16 v19, v11

    .line 126
    .line 127
    if-nez v18, :cond_c

    .line 128
    .line 129
    invoke-virtual {v2, v14}, Lz0/q;->c(Z)Z

    .line 130
    .line 131
    .line 132
    move-result v18

    .line 133
    if-eqz v18, :cond_b

    .line 134
    .line 135
    const/high16 v18, 0x20000

    .line 136
    .line 137
    goto :goto_7

    .line 138
    :cond_b
    const/high16 v18, 0x10000

    .line 139
    .line 140
    :goto_7
    or-int v5, v5, v18

    .line 141
    .line 142
    :cond_c
    const/high16 v18, 0x180000

    .line 143
    .line 144
    and-int v20, v13, v18

    .line 145
    .line 146
    move/from16 v21, v14

    .line 147
    .line 148
    move-object/from16 v14, p4

    .line 149
    .line 150
    if-nez v20, :cond_e

    .line 151
    .line 152
    invoke-virtual {v2, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v22

    .line 156
    if-eqz v22, :cond_d

    .line 157
    .line 158
    const/high16 v22, 0x100000

    .line 159
    .line 160
    goto :goto_8

    .line 161
    :cond_d
    const/high16 v22, 0x80000

    .line 162
    .line 163
    :goto_8
    or-int v5, v5, v22

    .line 164
    .line 165
    :cond_e
    const/high16 v22, 0xc00000

    .line 166
    .line 167
    and-int v23, v13, v22

    .line 168
    .line 169
    if-nez v23, :cond_10

    .line 170
    .line 171
    invoke-virtual {v2, v0}, Lz0/q;->c(Z)Z

    .line 172
    .line 173
    .line 174
    move-result v23

    .line 175
    if-eqz v23, :cond_f

    .line 176
    .line 177
    const/high16 v23, 0x800000

    .line 178
    .line 179
    goto :goto_9

    .line 180
    :cond_f
    const/high16 v23, 0x400000

    .line 181
    .line 182
    :goto_9
    or-int v5, v5, v23

    .line 183
    .line 184
    :cond_10
    const/high16 v23, 0x6000000

    .line 185
    .line 186
    and-int v23, v13, v23

    .line 187
    .line 188
    move-object/from16 v11, p6

    .line 189
    .line 190
    if-nez v23, :cond_12

    .line 191
    .line 192
    invoke-virtual {v2, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v24

    .line 196
    if-eqz v24, :cond_11

    .line 197
    .line 198
    const/high16 v24, 0x4000000

    .line 199
    .line 200
    goto :goto_a

    .line 201
    :cond_11
    const/high16 v24, 0x2000000

    .line 202
    .line 203
    :goto_a
    or-int v5, v5, v24

    .line 204
    .line 205
    :cond_12
    const/high16 v24, 0x30000000

    .line 206
    .line 207
    and-int v24, v13, v24

    .line 208
    .line 209
    if-nez v24, :cond_14

    .line 210
    .line 211
    invoke-virtual {v2, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v24

    .line 215
    if-eqz v24, :cond_13

    .line 216
    .line 217
    const/high16 v24, 0x20000000

    .line 218
    .line 219
    goto :goto_b

    .line 220
    :cond_13
    const/high16 v24, 0x10000000

    .line 221
    .line 222
    :goto_b
    or-int v5, v5, v24

    .line 223
    .line 224
    :cond_14
    and-int/lit8 v24, p12, 0x6

    .line 225
    .line 226
    if-nez v24, :cond_16

    .line 227
    .line 228
    invoke-virtual {v2, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v24

    .line 232
    if-eqz v24, :cond_15

    .line 233
    .line 234
    const/16 v24, 0x4

    .line 235
    .line 236
    goto :goto_c

    .line 237
    :cond_15
    const/16 v24, 0x2

    .line 238
    .line 239
    :goto_c
    or-int v24, p12, v24

    .line 240
    .line 241
    goto :goto_d

    .line 242
    :cond_16
    move/from16 v24, p12

    .line 243
    .line 244
    :goto_d
    and-int/lit8 v25, p12, 0x30

    .line 245
    .line 246
    if-nez v25, :cond_18

    .line 247
    .line 248
    invoke-virtual {v2, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v25

    .line 252
    if-eqz v25, :cond_17

    .line 253
    .line 254
    const/16 v16, 0x20

    .line 255
    .line 256
    :cond_17
    or-int v24, v24, v16

    .line 257
    .line 258
    :cond_18
    const v16, 0x12492493

    .line 259
    .line 260
    .line 261
    and-int v9, v5, v16

    .line 262
    .line 263
    const v15, 0x12492492

    .line 264
    .line 265
    .line 266
    const/16 v10, 0x12

    .line 267
    .line 268
    if-ne v9, v15, :cond_1a

    .line 269
    .line 270
    and-int/lit8 v9, v24, 0x13

    .line 271
    .line 272
    if-eq v9, v10, :cond_19

    .line 273
    .line 274
    goto :goto_e

    .line 275
    :cond_19
    const/4 v9, 0x0

    .line 276
    goto :goto_f

    .line 277
    :cond_1a
    :goto_e
    move/from16 v9, v21

    .line 278
    .line 279
    :goto_f
    and-int/lit8 v15, v5, 0x1

    .line 280
    .line 281
    invoke-virtual {v2, v15, v9}, Lz0/q;->s(IZ)Z

    .line 282
    .line 283
    .line 284
    move-result v9

    .line 285
    if-eqz v9, :cond_49

    .line 286
    .line 287
    invoke-virtual {v2}, Lz0/q;->z0()V

    .line 288
    .line 289
    .line 290
    and-int/lit8 v9, v13, 0x1

    .line 291
    .line 292
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 293
    .line 294
    if-eqz v9, :cond_1c

    .line 295
    .line 296
    invoke-virtual {v2}, Lz0/q;->g0()Z

    .line 297
    .line 298
    .line 299
    move-result v9

    .line 300
    if-eqz v9, :cond_1b

    .line 301
    .line 302
    goto :goto_10

    .line 303
    :cond_1b
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 304
    .line 305
    .line 306
    :cond_1c
    :goto_10
    invoke-virtual {v2}, Lz0/q;->Z()V

    .line 307
    .line 308
    .line 309
    shr-int/lit8 v26, v5, 0x3

    .line 310
    .line 311
    and-int/lit8 v27, v26, 0xe

    .line 312
    .line 313
    and-int/lit8 v9, v24, 0x70

    .line 314
    .line 315
    or-int v9, v27, v9

    .line 316
    .line 317
    move/from16 v28, v10

    .line 318
    .line 319
    invoke-static {v12, v2}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 320
    .line 321
    .line 322
    move-result-object v10

    .line 323
    and-int/lit8 v29, v9, 0xe

    .line 324
    .line 325
    move/from16 v30, v5

    .line 326
    .line 327
    xor-int/lit8 v5, v29, 0x6

    .line 328
    .line 329
    move/from16 v29, v9

    .line 330
    .line 331
    const/4 v9, 0x4

    .line 332
    if-le v5, v9, :cond_1d

    .line 333
    .line 334
    invoke-virtual {v2, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move-result v5

    .line 338
    if-nez v5, :cond_1e

    .line 339
    .line 340
    :cond_1d
    and-int/lit8 v5, v29, 0x6

    .line 341
    .line 342
    if-ne v5, v9, :cond_1f

    .line 343
    .line 344
    :cond_1e
    move/from16 v5, v21

    .line 345
    .line 346
    goto :goto_11

    .line 347
    :cond_1f
    const/4 v5, 0x0

    .line 348
    :goto_11
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v9

    .line 352
    if-nez v5, :cond_20

    .line 353
    .line 354
    if-ne v9, v15, :cond_21

    .line 355
    .line 356
    :cond_20
    sget-object v5, Lz0/a1;->a:Lz0/a1;

    .line 357
    .line 358
    new-instance v9, LV/s;

    .line 359
    .line 360
    const/4 v11, 0x0

    .line 361
    invoke-direct {v9, v10, v11}, LV/s;-><init>(Lz0/t0;I)V

    .line 362
    .line 363
    .line 364
    invoke-static {v9, v5}, LC4/f;->g(Loi/a;Lz0/t1;)Lz0/M;

    .line 365
    .line 366
    .line 367
    move-result-object v9

    .line 368
    new-instance v10, LV/t;

    .line 369
    .line 370
    invoke-direct {v10, v9, v11, v3}, LV/t;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    invoke-static {v10, v5}, LC4/f;->g(Loi/a;Lz0/t1;)Lz0/M;

    .line 374
    .line 375
    .line 376
    move-result-object v32

    .line 377
    new-instance v31, LV/u;

    .line 378
    .line 379
    const-class v33, Lz0/D1;

    .line 380
    .line 381
    const-string v34, "value"

    .line 382
    .line 383
    const-string v35, "getValue()Ljava/lang/Object;"

    .line 384
    .line 385
    const/16 v36, 0x0

    .line 386
    .line 387
    invoke-direct/range {v31 .. v36}, Lkotlin/jvm/internal/A;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 388
    .line 389
    .line 390
    move-object/from16 v9, v31

    .line 391
    .line 392
    invoke-virtual {v2, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    :cond_21
    move-object v5, v9

    .line 396
    check-cast v5, Lvi/m;

    .line 397
    .line 398
    shr-int/lit8 v9, v30, 0x9

    .line 399
    .line 400
    and-int/lit8 v9, v9, 0x70

    .line 401
    .line 402
    or-int v9, v27, v9

    .line 403
    .line 404
    and-int/lit8 v10, v9, 0xe

    .line 405
    .line 406
    xor-int/lit8 v10, v10, 0x6

    .line 407
    .line 408
    const/4 v11, 0x4

    .line 409
    if-le v10, v11, :cond_22

    .line 410
    .line 411
    invoke-virtual {v2, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    move-result v10

    .line 415
    if-nez v10, :cond_23

    .line 416
    .line 417
    :cond_22
    and-int/lit8 v10, v9, 0x6

    .line 418
    .line 419
    if-ne v10, v11, :cond_24

    .line 420
    .line 421
    :cond_23
    move/from16 v10, v21

    .line 422
    .line 423
    goto :goto_12

    .line 424
    :cond_24
    const/4 v10, 0x0

    .line 425
    :goto_12
    and-int/lit8 v25, v9, 0x70

    .line 426
    .line 427
    xor-int/lit8 v11, v25, 0x30

    .line 428
    .line 429
    move-object/from16 v25, v5

    .line 430
    .line 431
    const/16 v5, 0x20

    .line 432
    .line 433
    if-le v11, v5, :cond_25

    .line 434
    .line 435
    const/4 v11, 0x0

    .line 436
    invoke-virtual {v2, v11}, Lz0/q;->c(Z)Z

    .line 437
    .line 438
    .line 439
    move-result v17

    .line 440
    if-nez v17, :cond_26

    .line 441
    .line 442
    :cond_25
    and-int/lit8 v9, v9, 0x30

    .line 443
    .line 444
    if-ne v9, v5, :cond_27

    .line 445
    .line 446
    :cond_26
    move/from16 v5, v21

    .line 447
    .line 448
    goto :goto_13

    .line 449
    :cond_27
    const/4 v5, 0x0

    .line 450
    :goto_13
    or-int/2addr v5, v10

    .line 451
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    move-result-object v9

    .line 455
    if-nez v5, :cond_28

    .line 456
    .line 457
    if-ne v9, v15, :cond_29

    .line 458
    .line 459
    :cond_28
    new-instance v9, LV/d0;

    .line 460
    .line 461
    invoke-direct {v9, v3}, LV/d0;-><init>(LV/Z;)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v2, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 465
    .line 466
    .line 467
    :cond_29
    check-cast v9, LV/d0;

    .line 468
    .line 469
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v5

    .line 473
    if-ne v5, v15, :cond_2a

    .line 474
    .line 475
    sget-object v5, Lz0/V;->a:Lz0/S;

    .line 476
    .line 477
    invoke-virtual {v2}, Lz0/q;->p()Lei/e;

    .line 478
    .line 479
    .line 480
    move-result-object v5

    .line 481
    invoke-static {v5, v2}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 482
    .line 483
    .line 484
    move-result-object v5

    .line 485
    :cond_2a
    check-cast v5, LNj/G;

    .line 486
    .line 487
    sget-object v10, Lp1/o0;->g:Lz0/E1;

    .line 488
    .line 489
    invoke-virtual {v2, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v10

    .line 493
    check-cast v10, LV0/I;

    .line 494
    .line 495
    sget-object v11, Lp1/o0;->v:Lz0/T;

    .line 496
    .line 497
    invoke-virtual {v2, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v11

    .line 501
    check-cast v11, Ljava/lang/Boolean;

    .line 502
    .line 503
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 504
    .line 505
    .line 506
    move-result v11

    .line 507
    if-nez v11, :cond_2b

    .line 508
    .line 509
    sget-object v11, LW/K0;->a:LW/K0$a;

    .line 510
    .line 511
    goto :goto_14

    .line 512
    :cond_2b
    const/4 v11, 0x0

    .line 513
    :goto_14
    const v31, 0x7fff0

    .line 514
    .line 515
    .line 516
    and-int v31, v30, v31

    .line 517
    .line 518
    shl-int/lit8 v24, v24, 0x12

    .line 519
    .line 520
    const/high16 v28, 0x380000

    .line 521
    .line 522
    and-int v24, v24, v28

    .line 523
    .line 524
    or-int v24, v31, v24

    .line 525
    .line 526
    shr-int/lit8 v30, v30, 0x6

    .line 527
    .line 528
    const/high16 v31, 0x1c00000

    .line 529
    .line 530
    and-int v30, v30, v31

    .line 531
    .line 532
    move-object/from16 v32, v5

    .line 533
    .line 534
    or-int v5, v24, v30

    .line 535
    .line 536
    and-int/lit8 v24, v5, 0x70

    .line 537
    .line 538
    move-object/from16 v30, v9

    .line 539
    .line 540
    xor-int/lit8 v9, v24, 0x30

    .line 541
    .line 542
    move-object/from16 v24, v11

    .line 543
    .line 544
    const/16 v11, 0x20

    .line 545
    .line 546
    if-le v9, v11, :cond_2c

    .line 547
    .line 548
    invoke-virtual {v2, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 549
    .line 550
    .line 551
    move-result v9

    .line 552
    if-nez v9, :cond_2d

    .line 553
    .line 554
    :cond_2c
    and-int/lit8 v9, v5, 0x30

    .line 555
    .line 556
    if-ne v9, v11, :cond_2e

    .line 557
    .line 558
    :cond_2d
    move/from16 v9, v21

    .line 559
    .line 560
    goto :goto_15

    .line 561
    :cond_2e
    const/4 v9, 0x0

    .line 562
    :goto_15
    and-int/lit16 v11, v5, 0x380

    .line 563
    .line 564
    xor-int/lit16 v11, v11, 0x180

    .line 565
    .line 566
    const/16 v3, 0x100

    .line 567
    .line 568
    if-le v11, v3, :cond_2f

    .line 569
    .line 570
    invoke-virtual {v2, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 571
    .line 572
    .line 573
    move-result v11

    .line 574
    if-nez v11, :cond_30

    .line 575
    .line 576
    :cond_2f
    and-int/lit16 v11, v5, 0x180

    .line 577
    .line 578
    if-ne v11, v3, :cond_31

    .line 579
    .line 580
    :cond_30
    move/from16 v3, v21

    .line 581
    .line 582
    goto :goto_16

    .line 583
    :cond_31
    const/4 v3, 0x0

    .line 584
    :goto_16
    or-int/2addr v3, v9

    .line 585
    and-int/lit16 v9, v5, 0x1c00

    .line 586
    .line 587
    xor-int/lit16 v9, v9, 0xc00

    .line 588
    .line 589
    const/16 v11, 0x800

    .line 590
    .line 591
    if-le v9, v11, :cond_32

    .line 592
    .line 593
    invoke-virtual {v2, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 594
    .line 595
    .line 596
    move-result v9

    .line 597
    if-nez v9, :cond_33

    .line 598
    .line 599
    :cond_32
    and-int/lit16 v9, v5, 0xc00

    .line 600
    .line 601
    if-ne v9, v11, :cond_34

    .line 602
    .line 603
    :cond_33
    move/from16 v9, v21

    .line 604
    .line 605
    goto :goto_17

    .line 606
    :cond_34
    const/4 v9, 0x0

    .line 607
    :goto_17
    or-int/2addr v3, v9

    .line 608
    const v9, 0xe000

    .line 609
    .line 610
    .line 611
    and-int/2addr v9, v5

    .line 612
    xor-int/lit16 v9, v9, 0x6000

    .line 613
    .line 614
    const/16 v11, 0x4000

    .line 615
    .line 616
    if-le v9, v11, :cond_35

    .line 617
    .line 618
    const/4 v9, 0x0

    .line 619
    invoke-virtual {v2, v9}, Lz0/q;->c(Z)Z

    .line 620
    .line 621
    .line 622
    move-result v17

    .line 623
    if-nez v17, :cond_36

    .line 624
    .line 625
    :cond_35
    and-int/lit16 v9, v5, 0x6000

    .line 626
    .line 627
    if-ne v9, v11, :cond_37

    .line 628
    .line 629
    :cond_36
    move/from16 v11, v21

    .line 630
    .line 631
    goto :goto_18

    .line 632
    :cond_37
    const/4 v11, 0x0

    .line 633
    :goto_18
    or-int/2addr v3, v11

    .line 634
    const/high16 v9, 0x70000

    .line 635
    .line 636
    and-int/2addr v9, v5

    .line 637
    xor-int v9, v9, v19

    .line 638
    .line 639
    const/high16 v11, 0x20000

    .line 640
    .line 641
    if-le v9, v11, :cond_38

    .line 642
    .line 643
    move/from16 v9, v21

    .line 644
    .line 645
    invoke-virtual {v2, v9}, Lz0/q;->c(Z)Z

    .line 646
    .line 647
    .line 648
    move-result v17

    .line 649
    if-nez v17, :cond_39

    .line 650
    .line 651
    :cond_38
    and-int v9, v5, v19

    .line 652
    .line 653
    if-ne v9, v11, :cond_3a

    .line 654
    .line 655
    :cond_39
    const/4 v11, 0x1

    .line 656
    goto :goto_19

    .line 657
    :cond_3a
    const/4 v11, 0x0

    .line 658
    :goto_19
    or-int/2addr v3, v11

    .line 659
    and-int v9, v5, v28

    .line 660
    .line 661
    xor-int v9, v9, v18

    .line 662
    .line 663
    const/high16 v11, 0x100000

    .line 664
    .line 665
    if-le v9, v11, :cond_3b

    .line 666
    .line 667
    invoke-virtual {v2, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 668
    .line 669
    .line 670
    move-result v9

    .line 671
    if-nez v9, :cond_3c

    .line 672
    .line 673
    :cond_3b
    and-int v9, v5, v18

    .line 674
    .line 675
    if-ne v9, v11, :cond_3d

    .line 676
    .line 677
    :cond_3c
    const/4 v11, 0x1

    .line 678
    goto :goto_1a

    .line 679
    :cond_3d
    const/4 v11, 0x0

    .line 680
    :goto_1a
    or-int/2addr v3, v11

    .line 681
    and-int v9, v5, v31

    .line 682
    .line 683
    xor-int v9, v9, v22

    .line 684
    .line 685
    const/high16 v11, 0x800000

    .line 686
    .line 687
    if-le v9, v11, :cond_3e

    .line 688
    .line 689
    invoke-virtual {v2, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 690
    .line 691
    .line 692
    move-result v9

    .line 693
    if-nez v9, :cond_3f

    .line 694
    .line 695
    :cond_3e
    and-int v5, v5, v22

    .line 696
    .line 697
    if-ne v5, v11, :cond_40

    .line 698
    .line 699
    :cond_3f
    const/4 v11, 0x1

    .line 700
    goto :goto_1b

    .line 701
    :cond_40
    const/4 v11, 0x0

    .line 702
    :goto_1b
    or-int/2addr v3, v11

    .line 703
    invoke-virtual {v2, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 704
    .line 705
    .line 706
    move-result v5

    .line 707
    or-int/2addr v3, v5

    .line 708
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    move-result-object v5

    .line 712
    if-nez v3, :cond_41

    .line 713
    .line 714
    if-ne v5, v15, :cond_42

    .line 715
    .line 716
    :cond_41
    move-object v3, v2

    .line 717
    goto :goto_1c

    .line 718
    :cond_42
    move-object/from16 v3, p1

    .line 719
    .line 720
    move-object v12, v2

    .line 721
    move-object/from16 v10, v25

    .line 722
    .line 723
    move-object/from16 v37, v30

    .line 724
    .line 725
    const/4 v13, 0x4

    .line 726
    const/16 v21, 0x1

    .line 727
    .line 728
    goto :goto_1d

    .line 729
    :goto_1c
    new-instance v2, LV/C;

    .line 730
    .line 731
    move-object v12, v3

    .line 732
    move-object/from16 v11, v24

    .line 733
    .line 734
    move-object/from16 v5, v25

    .line 735
    .line 736
    move-object/from16 v37, v30

    .line 737
    .line 738
    move-object/from16 v9, v32

    .line 739
    .line 740
    const/4 v13, 0x4

    .line 741
    const/16 v21, 0x1

    .line 742
    .line 743
    move-object/from16 v3, p1

    .line 744
    .line 745
    invoke-direct/range {v2 .. v11}, LV/C;-><init>(LV/Z;LS/T0;Lvi/m;LV/Q;LS/e$m;LS/e$e;LNj/G;LV0/I;LW/K0$a;)V

    .line 746
    .line 747
    .line 748
    move-object v10, v5

    .line 749
    invoke-virtual {v12, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 750
    .line 751
    .line 752
    move-object v5, v2

    .line 753
    :goto_1d
    move-object v11, v5

    .line 754
    check-cast v11, LW/V;

    .line 755
    .line 756
    sget-object v4, LO/D0;->Vertical:LO/D0;

    .line 757
    .line 758
    if-eqz v0, :cond_48

    .line 759
    .line 760
    const v2, 0x1a048e3

    .line 761
    .line 762
    .line 763
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    .line 764
    .line 765
    .line 766
    xor-int/lit8 v2, v27, 0x6

    .line 767
    .line 768
    if-le v2, v13, :cond_43

    .line 769
    .line 770
    invoke-virtual {v12, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 771
    .line 772
    .line 773
    move-result v2

    .line 774
    if-nez v2, :cond_45

    .line 775
    .line 776
    :cond_43
    and-int/lit8 v2, v26, 0x6

    .line 777
    .line 778
    if-ne v2, v13, :cond_44

    .line 779
    .line 780
    goto :goto_1e

    .line 781
    :cond_44
    const/16 v21, 0x0

    .line 782
    .line 783
    :cond_45
    :goto_1e
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v2

    .line 787
    if-nez v21, :cond_46

    .line 788
    .line 789
    if-ne v2, v15, :cond_47

    .line 790
    .line 791
    :cond_46
    new-instance v2, LV/e;

    .line 792
    .line 793
    invoke-direct {v2, v3}, LV/e;-><init>(LV/Z;)V

    .line 794
    .line 795
    .line 796
    invoke-virtual {v12, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 797
    .line 798
    .line 799
    :cond_47
    check-cast v2, LV/e;

    .line 800
    .line 801
    iget-object v5, v3, LV/Z;->n:LW/k;

    .line 802
    .line 803
    invoke-static {v2, v5, v4}, LW/m;->a(LW/p;LW/k;LO/D0;)LO0/i;

    .line 804
    .line 805
    .line 806
    move-result-object v2

    .line 807
    const/4 v9, 0x0

    .line 808
    invoke-virtual {v12, v9}, Lz0/q;->Y(Z)V

    .line 809
    .line 810
    .line 811
    goto :goto_1f

    .line 812
    :cond_48
    const/4 v9, 0x0

    .line 813
    const v2, 0x1a4cdf0

    .line 814
    .line 815
    .line 816
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    .line 817
    .line 818
    .line 819
    invoke-virtual {v12, v9}, Lz0/q;->Y(Z)V

    .line 820
    .line 821
    .line 822
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 823
    .line 824
    :goto_1f
    iget-object v5, v3, LV/Z;->k:LV/X;

    .line 825
    .line 826
    invoke-interface {v1, v5}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 827
    .line 828
    .line 829
    move-result-object v5

    .line 830
    iget-object v6, v3, LV/Z;->l:LW/c;

    .line 831
    .line 832
    invoke-interface {v5, v6}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 833
    .line 834
    .line 835
    move-result-object v5

    .line 836
    move-object/from16 v9, v37

    .line 837
    .line 838
    invoke-static {v5, v10, v9, v4, v0}, LW/p0;->a(LO0/i;Lvi/m;LW/o0;LO/D0;Z)LO0/i;

    .line 839
    .line 840
    .line 841
    move-result-object v5

    .line 842
    invoke-interface {v5, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 843
    .line 844
    .line 845
    move-result-object v2

    .line 846
    iget-object v5, v3, LV/Z;->m:LW/A;

    .line 847
    .line 848
    iget-object v5, v5, LW/A;->k:LO0/i;

    .line 849
    .line 850
    invoke-interface {v2, v5}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 851
    .line 852
    .line 853
    move-result-object v2

    .line 854
    const/4 v9, 0x0

    .line 855
    iget-object v8, v3, LV/Z;->f:LQ/l;

    .line 856
    .line 857
    move-object/from16 v5, p6

    .line 858
    .line 859
    move v6, v0

    .line 860
    move-object v7, v14

    .line 861
    invoke-static/range {v2 .. v9}, LK/r1;->a(LO0/i;LO/e1;LO/D0;LK/X0;ZLO/f0;LQ/l;LX/p;)LO0/i;

    .line 862
    .line 863
    .line 864
    move-result-object v4

    .line 865
    move-object v2, v3

    .line 866
    const/4 v8, 0x0

    .line 867
    iget-object v5, v2, LV/Z;->o:LW/f0;

    .line 868
    .line 869
    move-object v3, v10

    .line 870
    move-object v6, v11

    .line 871
    move-object v7, v12

    .line 872
    invoke-static/range {v3 .. v8}, LW/U;->a(Lvi/m;LO0/i;LW/f0;LW/V;Lz0/n;I)V

    .line 873
    .line 874
    .line 875
    move-object v3, v7

    .line 876
    goto :goto_20

    .line 877
    :cond_49
    move-object/from16 v38, v3

    .line 878
    .line 879
    move-object v3, v2

    .line 880
    move-object/from16 v2, v38

    .line 881
    .line 882
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 883
    .line 884
    .line 885
    :goto_20
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 886
    .line 887
    .line 888
    move-result-object v13

    .line 889
    if-eqz v13, :cond_4a

    .line 890
    .line 891
    new-instance v0, LV/y;

    .line 892
    .line 893
    move-object/from16 v3, p2

    .line 894
    .line 895
    move-object/from16 v4, p3

    .line 896
    .line 897
    move-object/from16 v5, p4

    .line 898
    .line 899
    move/from16 v6, p5

    .line 900
    .line 901
    move-object/from16 v7, p6

    .line 902
    .line 903
    move-object/from16 v8, p7

    .line 904
    .line 905
    move-object/from16 v9, p8

    .line 906
    .line 907
    move-object/from16 v10, p9

    .line 908
    .line 909
    move/from16 v11, p11

    .line 910
    .line 911
    move/from16 v12, p12

    .line 912
    .line 913
    invoke-direct/range {v0 .. v12}, LV/y;-><init>(LO0/i;LV/Z;LV/Q;LS/T0;LO/C;ZLK/X0;LS/e$m;LS/e$e;Loi/l;II)V

    .line 914
    .line 915
    .line 916
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 917
    .line 918
    :cond_4a
    return-void
.end method
