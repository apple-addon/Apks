.class public final LSb/K3;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Ljava/util/List;Loi/l;Ljava/lang/String;ZZLoi/q;Loi/p;ZLS/T0;Lz0/n;II)V
    .locals 26

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move/from16 v7, p4

    .line 6
    .line 7
    move-object/from16 v4, p6

    .line 8
    .line 9
    move-object/from16 v5, p7

    .line 10
    .line 11
    move-object/from16 v10, p9

    .line 12
    .line 13
    move/from16 v11, p11

    .line 14
    .line 15
    move/from16 v12, p12

    .line 16
    .line 17
    const-string v0, "entities"

    .line 18
    .line 19
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "onLockupClicked"

    .line 23
    .line 24
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "onLockupLongClicked"

    .line 28
    .line 29
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const v0, 0x6ea691b1

    .line 33
    .line 34
    .line 35
    move-object/from16 v1, p10

    .line 36
    .line 37
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    and-int/lit8 v0, v11, 0x6

    .line 42
    .line 43
    move-object/from16 v13, p0

    .line 44
    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    invoke-virtual {v8, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    const/4 v0, 0x4

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    const/4 v0, 0x2

    .line 56
    :goto_0
    or-int/2addr v0, v11

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move v0, v11

    .line 59
    :goto_1
    and-int/lit8 v1, v11, 0x30

    .line 60
    .line 61
    if-nez v1, :cond_3

    .line 62
    .line 63
    invoke-virtual {v8, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    const/16 v1, 0x20

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    const/16 v1, 0x10

    .line 73
    .line 74
    :goto_2
    or-int/2addr v0, v1

    .line 75
    :cond_3
    and-int/lit16 v1, v11, 0x180

    .line 76
    .line 77
    if-nez v1, :cond_5

    .line 78
    .line 79
    invoke-virtual {v8, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_4

    .line 84
    .line 85
    const/16 v1, 0x100

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_4
    const/16 v1, 0x80

    .line 89
    .line 90
    :goto_3
    or-int/2addr v0, v1

    .line 91
    :cond_5
    and-int/lit8 v1, v12, 0x8

    .line 92
    .line 93
    if-eqz v1, :cond_7

    .line 94
    .line 95
    or-int/lit16 v0, v0, 0xc00

    .line 96
    .line 97
    :cond_6
    move-object/from16 v14, p3

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_7
    and-int/lit16 v14, v11, 0xc00

    .line 101
    .line 102
    if-nez v14, :cond_6

    .line 103
    .line 104
    move-object/from16 v14, p3

    .line 105
    .line 106
    invoke-virtual {v8, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v15

    .line 110
    if-eqz v15, :cond_8

    .line 111
    .line 112
    const/16 v15, 0x800

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_8
    const/16 v15, 0x400

    .line 116
    .line 117
    :goto_4
    or-int/2addr v0, v15

    .line 118
    :goto_5
    and-int/lit16 v15, v11, 0x6000

    .line 119
    .line 120
    if-nez v15, :cond_a

    .line 121
    .line 122
    invoke-virtual {v8, v7}, Lz0/q;->c(Z)Z

    .line 123
    .line 124
    .line 125
    move-result v15

    .line 126
    if-eqz v15, :cond_9

    .line 127
    .line 128
    const/16 v15, 0x4000

    .line 129
    .line 130
    goto :goto_6

    .line 131
    :cond_9
    const/16 v15, 0x2000

    .line 132
    .line 133
    :goto_6
    or-int/2addr v0, v15

    .line 134
    :cond_a
    and-int/lit8 v15, v12, 0x20

    .line 135
    .line 136
    const/high16 v16, 0x30000

    .line 137
    .line 138
    if-eqz v15, :cond_b

    .line 139
    .line 140
    or-int v0, v0, v16

    .line 141
    .line 142
    move/from16 v9, p5

    .line 143
    .line 144
    goto :goto_8

    .line 145
    :cond_b
    and-int v16, v11, v16

    .line 146
    .line 147
    move/from16 v9, p5

    .line 148
    .line 149
    if-nez v16, :cond_d

    .line 150
    .line 151
    invoke-virtual {v8, v9}, Lz0/q;->c(Z)Z

    .line 152
    .line 153
    .line 154
    move-result v16

    .line 155
    if-eqz v16, :cond_c

    .line 156
    .line 157
    const/high16 v16, 0x20000

    .line 158
    .line 159
    goto :goto_7

    .line 160
    :cond_c
    const/high16 v16, 0x10000

    .line 161
    .line 162
    :goto_7
    or-int v0, v0, v16

    .line 163
    .line 164
    :cond_d
    :goto_8
    const/high16 v16, 0x180000

    .line 165
    .line 166
    and-int v16, v11, v16

    .line 167
    .line 168
    if-nez v16, :cond_f

    .line 169
    .line 170
    invoke-virtual {v8, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v16

    .line 174
    if-eqz v16, :cond_e

    .line 175
    .line 176
    const/high16 v16, 0x100000

    .line 177
    .line 178
    goto :goto_9

    .line 179
    :cond_e
    const/high16 v16, 0x80000

    .line 180
    .line 181
    :goto_9
    or-int v0, v0, v16

    .line 182
    .line 183
    :cond_f
    const/high16 v16, 0xc00000

    .line 184
    .line 185
    and-int v16, v11, v16

    .line 186
    .line 187
    if-nez v16, :cond_11

    .line 188
    .line 189
    invoke-virtual {v8, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v16

    .line 193
    if-eqz v16, :cond_10

    .line 194
    .line 195
    const/high16 v16, 0x800000

    .line 196
    .line 197
    goto :goto_a

    .line 198
    :cond_10
    const/high16 v16, 0x400000

    .line 199
    .line 200
    :goto_a
    or-int v0, v0, v16

    .line 201
    .line 202
    :cond_11
    and-int/lit16 v6, v12, 0x100

    .line 203
    .line 204
    move/from16 v19, v0

    .line 205
    .line 206
    const/high16 v20, 0x6000000

    .line 207
    .line 208
    if-eqz v6, :cond_12

    .line 209
    .line 210
    or-int v19, v19, v20

    .line 211
    .line 212
    move/from16 v0, p8

    .line 213
    .line 214
    goto :goto_c

    .line 215
    :cond_12
    and-int v20, v11, v20

    .line 216
    .line 217
    move/from16 v0, p8

    .line 218
    .line 219
    if-nez v20, :cond_14

    .line 220
    .line 221
    invoke-virtual {v8, v0}, Lz0/q;->c(Z)Z

    .line 222
    .line 223
    .line 224
    move-result v21

    .line 225
    if-eqz v21, :cond_13

    .line 226
    .line 227
    const/high16 v21, 0x4000000

    .line 228
    .line 229
    goto :goto_b

    .line 230
    :cond_13
    const/high16 v21, 0x2000000

    .line 231
    .line 232
    :goto_b
    or-int v19, v19, v21

    .line 233
    .line 234
    :cond_14
    :goto_c
    const/high16 v21, 0x30000000

    .line 235
    .line 236
    and-int v21, v11, v21

    .line 237
    .line 238
    if-nez v21, :cond_16

    .line 239
    .line 240
    invoke-virtual {v8, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v21

    .line 244
    if-eqz v21, :cond_15

    .line 245
    .line 246
    const/high16 v21, 0x20000000

    .line 247
    .line 248
    goto :goto_d

    .line 249
    :cond_15
    const/high16 v21, 0x10000000

    .line 250
    .line 251
    :goto_d
    or-int v19, v19, v21

    .line 252
    .line 253
    :cond_16
    move/from16 v7, v19

    .line 254
    .line 255
    const v19, 0x12492493

    .line 256
    .line 257
    .line 258
    and-int v0, v7, v19

    .line 259
    .line 260
    move/from16 v19, v1

    .line 261
    .line 262
    const v1, 0x12492492

    .line 263
    .line 264
    .line 265
    if-ne v0, v1, :cond_18

    .line 266
    .line 267
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 268
    .line 269
    .line 270
    move-result v0

    .line 271
    if-nez v0, :cond_17

    .line 272
    .line 273
    goto :goto_e

    .line 274
    :cond_17
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 275
    .line 276
    .line 277
    move-object/from16 v22, v8

    .line 278
    .line 279
    move v6, v9

    .line 280
    move-object v4, v14

    .line 281
    move/from16 v9, p8

    .line 282
    .line 283
    goto/16 :goto_1c

    .line 284
    .line 285
    :cond_18
    :goto_e
    if-eqz v19, :cond_19

    .line 286
    .line 287
    const/4 v0, 0x0

    .line 288
    move-object v14, v0

    .line 289
    :cond_19
    const/4 v0, 0x0

    .line 290
    if-eqz v15, :cond_1a

    .line 291
    .line 292
    move v9, v0

    .line 293
    :cond_1a
    if-eqz v6, :cond_1b

    .line 294
    .line 295
    move v6, v0

    .line 296
    goto :goto_f

    .line 297
    :cond_1b
    move/from16 v6, p8

    .line 298
    .line 299
    :goto_f
    const/4 v1, 0x3

    .line 300
    invoke-static {v0, v8, v1}, LU/O;->a(ILz0/n;I)LU/L;

    .line 301
    .line 302
    .line 303
    move-result-object v15

    .line 304
    const v1, 0x6e8ce17a

    .line 305
    .line 306
    .line 307
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 308
    .line 309
    .line 310
    const v1, 0x6e8cb1bb

    .line 311
    .line 312
    .line 313
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 314
    .line 315
    .line 316
    if-eqz v3, :cond_1c

    .line 317
    .line 318
    int-to-float v1, v0

    .line 319
    goto :goto_10

    .line 320
    :cond_1c
    sget-object v1, LRb/n;->c:Lz0/E1;

    .line 321
    .line 322
    invoke-virtual {v8, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    check-cast v1, Lbc/l;

    .line 327
    .line 328
    iget v1, v1, Lbc/l;->h:F

    .line 329
    .line 330
    :goto_10
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 331
    .line 332
    .line 333
    const v0, 0x6e8cbd9b

    .line 334
    .line 335
    .line 336
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 337
    .line 338
    .line 339
    if-eqz v3, :cond_1d

    .line 340
    .line 341
    const/4 v0, 0x0

    .line 342
    int-to-float v3, v0

    .line 343
    goto :goto_11

    .line 344
    :cond_1d
    const/4 v0, 0x0

    .line 345
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 346
    .line 347
    invoke-virtual {v8, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v3

    .line 351
    check-cast v3, Lbc/l;

    .line 352
    .line 353
    iget v3, v3, Lbc/l;->h:F

    .line 354
    .line 355
    :goto_11
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 356
    .line 357
    .line 358
    const v0, 0x6e8cc96d

    .line 359
    .line 360
    .line 361
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 362
    .line 363
    .line 364
    if-nez p4, :cond_1e

    .line 365
    .line 366
    if-eqz p2, :cond_1f

    .line 367
    .line 368
    :cond_1e
    const/4 v0, 0x0

    .line 369
    goto :goto_12

    .line 370
    :cond_1f
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 371
    .line 372
    invoke-virtual {v8, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    check-cast v0, Lbc/l;

    .line 377
    .line 378
    iget v0, v0, Lbc/l;->b:F

    .line 379
    .line 380
    move v4, v0

    .line 381
    const/4 v0, 0x0

    .line 382
    goto :goto_13

    .line 383
    :goto_12
    int-to-float v4, v0

    .line 384
    :goto_13
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 385
    .line 386
    .line 387
    const v0, 0x6e8cd718

    .line 388
    .line 389
    .line 390
    invoke-virtual {v8, v0}, Lz0/q;->P(I)V

    .line 391
    .line 392
    .line 393
    if-eqz v9, :cond_20

    .line 394
    .line 395
    const/4 v0, 0x0

    .line 396
    int-to-float v5, v0

    .line 397
    goto :goto_14

    .line 398
    :cond_20
    const/4 v0, 0x0

    .line 399
    sget-object v5, LRb/n;->c:Lz0/E1;

    .line 400
    .line 401
    invoke-virtual {v8, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v5

    .line 405
    check-cast v5, Lbc/l;

    .line 406
    .line 407
    iget v5, v5, Lbc/l;->b:F

    .line 408
    .line 409
    :goto_14
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 410
    .line 411
    .line 412
    new-instance v0, LS/T0;

    .line 413
    .line 414
    invoke-direct {v0, v4, v1, v5, v3}, LS/T0;-><init>(FFFF)V

    .line 415
    .line 416
    .line 417
    const v1, 0x6e8ce554

    .line 418
    .line 419
    .line 420
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 421
    .line 422
    .line 423
    if-eqz v10, :cond_21

    .line 424
    .line 425
    invoke-static {v0, v10, v8}, LO2/j;->j(LS/T0;LS/R0;Lz0/n;)LS/T0;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    :cond_21
    move-object/from16 v19, v0

    .line 430
    .line 431
    const/4 v0, 0x0

    .line 432
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v8, v0}, Lz0/q;->Y(Z)V

    .line 436
    .line 437
    .line 438
    const v1, 0x6e8d081a

    .line 439
    .line 440
    .line 441
    invoke-virtual {v8, v1}, Lz0/q;->P(I)V

    .line 442
    .line 443
    .line 444
    and-int/lit16 v1, v7, 0x380

    .line 445
    .line 446
    const/4 v3, 0x1

    .line 447
    const/16 v4, 0x100

    .line 448
    .line 449
    if-ne v1, v4, :cond_22

    .line 450
    .line 451
    move v1, v3

    .line 452
    goto :goto_15

    .line 453
    :cond_22
    move v1, v0

    .line 454
    :goto_15
    invoke-virtual {v8, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 455
    .line 456
    .line 457
    move-result v4

    .line 458
    or-int/2addr v1, v4

    .line 459
    and-int/lit16 v4, v7, 0x1c00

    .line 460
    .line 461
    const/16 v5, 0x800

    .line 462
    .line 463
    if-ne v4, v5, :cond_23

    .line 464
    .line 465
    move v4, v3

    .line 466
    goto :goto_16

    .line 467
    :cond_23
    move v4, v0

    .line 468
    :goto_16
    or-int/2addr v1, v4

    .line 469
    const/high16 v4, 0x380000

    .line 470
    .line 471
    and-int/2addr v4, v7

    .line 472
    const/high16 v5, 0x100000

    .line 473
    .line 474
    if-ne v4, v5, :cond_24

    .line 475
    .line 476
    move v4, v3

    .line 477
    goto :goto_17

    .line 478
    :cond_24
    move v4, v0

    .line 479
    :goto_17
    or-int/2addr v1, v4

    .line 480
    const/high16 v4, 0x1c00000

    .line 481
    .line 482
    and-int/2addr v4, v7

    .line 483
    const/high16 v5, 0x800000

    .line 484
    .line 485
    if-ne v4, v5, :cond_25

    .line 486
    .line 487
    move v4, v3

    .line 488
    goto :goto_18

    .line 489
    :cond_25
    move v4, v0

    .line 490
    :goto_18
    or-int/2addr v1, v4

    .line 491
    const/high16 v4, 0xe000000

    .line 492
    .line 493
    and-int/2addr v4, v7

    .line 494
    const/high16 v5, 0x4000000

    .line 495
    .line 496
    if-ne v4, v5, :cond_26

    .line 497
    .line 498
    goto :goto_19

    .line 499
    :cond_26
    move v3, v0

    .line 500
    :goto_19
    or-int/2addr v1, v3

    .line 501
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v3

    .line 505
    if-nez v1, :cond_27

    .line 506
    .line 507
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 508
    .line 509
    if-ne v3, v1, :cond_28

    .line 510
    .line 511
    :cond_27
    move v1, v0

    .line 512
    goto :goto_1a

    .line 513
    :cond_28
    move-object/from16 v25, v14

    .line 514
    .line 515
    move v14, v0

    .line 516
    move-object v0, v3

    .line 517
    move-object/from16 v3, v25

    .line 518
    .line 519
    goto :goto_1b

    .line 520
    :goto_1a
    new-instance v0, LSb/H3;

    .line 521
    .line 522
    move-object/from16 v4, p6

    .line 523
    .line 524
    move-object/from16 v5, p7

    .line 525
    .line 526
    move-object v3, v14

    .line 527
    move v14, v1

    .line 528
    move-object/from16 v1, p2

    .line 529
    .line 530
    invoke-direct/range {v0 .. v6}, LSb/H3;-><init>(Loi/l;Ljava/util/List;Ljava/lang/String;Loi/q;Loi/p;Z)V

    .line 531
    .line 532
    .line 533
    invoke-virtual {v8, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 534
    .line 535
    .line 536
    :goto_1b
    move-object/from16 v21, v0

    .line 537
    .line 538
    check-cast v21, Loi/l;

    .line 539
    .line 540
    invoke-virtual {v8, v14}, Lz0/q;->Y(Z)V

    .line 541
    .line 542
    .line 543
    and-int/lit8 v23, v7, 0xe

    .line 544
    .line 545
    move-object v14, v15

    .line 546
    move-object/from16 v15, v19

    .line 547
    .line 548
    const/16 v19, 0x0

    .line 549
    .line 550
    const/16 v20, 0x0

    .line 551
    .line 552
    const/16 v16, 0x0

    .line 553
    .line 554
    const/16 v17, 0x0

    .line 555
    .line 556
    const/16 v18, 0x0

    .line 557
    .line 558
    const/16 v24, 0x1f8

    .line 559
    .line 560
    move-object/from16 v22, v8

    .line 561
    .line 562
    invoke-static/range {v13 .. v24}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 563
    .line 564
    .line 565
    move v4, v9

    .line 566
    move v9, v6

    .line 567
    move v6, v4

    .line 568
    move-object v4, v3

    .line 569
    :goto_1c
    invoke-virtual/range {v22 .. v22}, Lz0/q;->a0()Lz0/S0;

    .line 570
    .line 571
    .line 572
    move-result-object v13

    .line 573
    if-eqz v13, :cond_29

    .line 574
    .line 575
    new-instance v0, LSb/I3;

    .line 576
    .line 577
    move-object/from16 v1, p0

    .line 578
    .line 579
    move-object/from16 v2, p1

    .line 580
    .line 581
    move-object/from16 v3, p2

    .line 582
    .line 583
    move/from16 v5, p4

    .line 584
    .line 585
    move-object/from16 v7, p6

    .line 586
    .line 587
    move-object/from16 v8, p7

    .line 588
    .line 589
    invoke-direct/range {v0 .. v12}, LSb/I3;-><init>(LO0/i;Ljava/util/List;Loi/l;Ljava/lang/String;ZZLoi/q;Loi/p;ZLS/T0;II)V

    .line 590
    .line 591
    .line 592
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 593
    .line 594
    :cond_29
    return-void
.end method
