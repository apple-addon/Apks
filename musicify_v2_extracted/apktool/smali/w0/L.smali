.class public final Lw0/L;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V
    .locals 30

    .line 1
    move-object/from16 v10, p9

    .line 2
    .line 3
    move/from16 v11, p11

    .line 4
    .line 5
    move/from16 v12, p12

    .line 6
    .line 7
    const/16 v0, 0x80

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x4

    .line 11
    const v7, -0x4e1540b0

    .line 12
    .line 13
    .line 14
    move-object/from16 v8, p10

    .line 15
    .line 16
    invoke-interface {v8, v7}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v7

    .line 20
    and-int/lit8 v8, v11, 0x6

    .line 21
    .line 22
    move-object/from16 v13, p0

    .line 23
    .line 24
    if-nez v8, :cond_1

    .line 25
    .line 26
    invoke-virtual {v7, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v8

    .line 30
    if-eqz v8, :cond_0

    .line 31
    .line 32
    move v8, v3

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v8, v2

    .line 35
    :goto_0
    or-int/2addr v8, v11

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v8, v11

    .line 38
    :goto_1
    and-int/2addr v2, v12

    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    or-int/lit8 v8, v8, 0x30

    .line 42
    .line 43
    :cond_2
    move-object/from16 v9, p1

    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_3
    and-int/lit8 v9, v11, 0x30

    .line 47
    .line 48
    if-nez v9, :cond_2

    .line 49
    .line 50
    move-object/from16 v9, p1

    .line 51
    .line 52
    invoke-virtual {v7, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v14

    .line 56
    if-eqz v14, :cond_4

    .line 57
    .line 58
    const/16 v14, 0x20

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_4
    const/16 v14, 0x10

    .line 62
    .line 63
    :goto_2
    or-int/2addr v8, v14

    .line 64
    :goto_3
    and-int/lit8 v14, v12, 0x4

    .line 65
    .line 66
    if-eqz v14, :cond_6

    .line 67
    .line 68
    or-int/lit16 v8, v8, 0x180

    .line 69
    .line 70
    :cond_5
    move/from16 v15, p2

    .line 71
    .line 72
    goto :goto_5

    .line 73
    :cond_6
    and-int/lit16 v15, v11, 0x180

    .line 74
    .line 75
    if-nez v15, :cond_5

    .line 76
    .line 77
    move/from16 v15, p2

    .line 78
    .line 79
    invoke-virtual {v7, v15}, Lz0/q;->c(Z)Z

    .line 80
    .line 81
    .line 82
    move-result v16

    .line 83
    if-eqz v16, :cond_7

    .line 84
    .line 85
    const/16 v16, 0x100

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_7
    move/from16 v16, v0

    .line 89
    .line 90
    :goto_4
    or-int v8, v8, v16

    .line 91
    .line 92
    :goto_5
    const/16 v16, 0x10

    .line 93
    .line 94
    and-int/lit16 v5, v11, 0xc00

    .line 95
    .line 96
    if-nez v5, :cond_a

    .line 97
    .line 98
    and-int/lit8 v5, v12, 0x8

    .line 99
    .line 100
    if-nez v5, :cond_8

    .line 101
    .line 102
    move-object/from16 v5, p3

    .line 103
    .line 104
    invoke-virtual {v7, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v17

    .line 108
    if-eqz v17, :cond_9

    .line 109
    .line 110
    const/16 v17, 0x800

    .line 111
    .line 112
    goto :goto_6

    .line 113
    :cond_8
    move-object/from16 v5, p3

    .line 114
    .line 115
    :cond_9
    const/16 v17, 0x400

    .line 116
    .line 117
    :goto_6
    or-int v8, v8, v17

    .line 118
    .line 119
    goto :goto_7

    .line 120
    :cond_a
    move-object/from16 v5, p3

    .line 121
    .line 122
    :goto_7
    const/16 v17, 0x20

    .line 123
    .line 124
    and-int/lit16 v6, v11, 0x6000

    .line 125
    .line 126
    if-nez v6, :cond_d

    .line 127
    .line 128
    and-int/lit8 v6, v12, 0x10

    .line 129
    .line 130
    if-nez v6, :cond_b

    .line 131
    .line 132
    move-object/from16 v6, p4

    .line 133
    .line 134
    invoke-virtual {v7, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v18

    .line 138
    if-eqz v18, :cond_c

    .line 139
    .line 140
    const/16 v18, 0x4000

    .line 141
    .line 142
    goto :goto_8

    .line 143
    :cond_b
    move-object/from16 v6, p4

    .line 144
    .line 145
    :cond_c
    const/16 v18, 0x2000

    .line 146
    .line 147
    :goto_8
    or-int v8, v8, v18

    .line 148
    .line 149
    goto :goto_9

    .line 150
    :cond_d
    move-object/from16 v6, p4

    .line 151
    .line 152
    :goto_9
    const/high16 v18, 0x30000

    .line 153
    .line 154
    and-int v18, v11, v18

    .line 155
    .line 156
    if-nez v18, :cond_10

    .line 157
    .line 158
    and-int/lit8 v18, v12, 0x20

    .line 159
    .line 160
    move-object/from16 v4, p5

    .line 161
    .line 162
    if-nez v18, :cond_e

    .line 163
    .line 164
    const/16 v18, 0x1

    .line 165
    .line 166
    invoke-virtual {v7, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v19

    .line 170
    if-eqz v19, :cond_f

    .line 171
    .line 172
    const/high16 v19, 0x20000

    .line 173
    .line 174
    goto :goto_a

    .line 175
    :cond_e
    const/16 v18, 0x1

    .line 176
    .line 177
    :cond_f
    const/high16 v19, 0x10000

    .line 178
    .line 179
    :goto_a
    or-int v8, v8, v19

    .line 180
    .line 181
    goto :goto_b

    .line 182
    :cond_10
    move-object/from16 v4, p5

    .line 183
    .line 184
    const/16 v18, 0x1

    .line 185
    .line 186
    :goto_b
    and-int/lit8 v19, v12, 0x40

    .line 187
    .line 188
    const/high16 v20, 0x180000

    .line 189
    .line 190
    if-eqz v19, :cond_11

    .line 191
    .line 192
    or-int v8, v8, v20

    .line 193
    .line 194
    move-object/from16 v3, p6

    .line 195
    .line 196
    goto :goto_d

    .line 197
    :cond_11
    and-int v20, v11, v20

    .line 198
    .line 199
    move-object/from16 v3, p6

    .line 200
    .line 201
    if-nez v20, :cond_13

    .line 202
    .line 203
    invoke-virtual {v7, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v21

    .line 207
    if-eqz v21, :cond_12

    .line 208
    .line 209
    const/high16 v21, 0x100000

    .line 210
    .line 211
    goto :goto_c

    .line 212
    :cond_12
    const/high16 v21, 0x80000

    .line 213
    .line 214
    :goto_c
    or-int v8, v8, v21

    .line 215
    .line 216
    :cond_13
    :goto_d
    and-int/2addr v0, v12

    .line 217
    const/high16 v21, 0xc00000

    .line 218
    .line 219
    if-eqz v0, :cond_15

    .line 220
    .line 221
    or-int v8, v8, v21

    .line 222
    .line 223
    :cond_14
    :goto_e
    move/from16 v22, v0

    .line 224
    .line 225
    const/16 v0, 0x100

    .line 226
    .line 227
    goto :goto_10

    .line 228
    :cond_15
    and-int v21, v11, v21

    .line 229
    .line 230
    move-object/from16 v1, p7

    .line 231
    .line 232
    if-nez v21, :cond_14

    .line 233
    .line 234
    invoke-virtual {v7, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v22

    .line 238
    if-eqz v22, :cond_16

    .line 239
    .line 240
    const/high16 v22, 0x800000

    .line 241
    .line 242
    goto :goto_f

    .line 243
    :cond_16
    const/high16 v22, 0x400000

    .line 244
    .line 245
    :goto_f
    or-int v8, v8, v22

    .line 246
    .line 247
    goto :goto_e

    .line 248
    :goto_10
    and-int/lit16 v1, v12, 0x100

    .line 249
    .line 250
    const/high16 v0, 0x6000000

    .line 251
    .line 252
    if-eqz v1, :cond_18

    .line 253
    .line 254
    or-int/2addr v8, v0

    .line 255
    :cond_17
    move-object/from16 v0, p8

    .line 256
    .line 257
    goto :goto_12

    .line 258
    :cond_18
    and-int/2addr v0, v11

    .line 259
    if-nez v0, :cond_17

    .line 260
    .line 261
    move-object/from16 v0, p8

    .line 262
    .line 263
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v23

    .line 267
    if-eqz v23, :cond_19

    .line 268
    .line 269
    const/high16 v23, 0x4000000

    .line 270
    .line 271
    goto :goto_11

    .line 272
    :cond_19
    const/high16 v23, 0x2000000

    .line 273
    .line 274
    :goto_11
    or-int v8, v8, v23

    .line 275
    .line 276
    :goto_12
    const/high16 v23, 0x30000000

    .line 277
    .line 278
    and-int v23, v11, v23

    .line 279
    .line 280
    if-nez v23, :cond_1b

    .line 281
    .line 282
    invoke-virtual {v7, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v23

    .line 286
    if-eqz v23, :cond_1a

    .line 287
    .line 288
    const/high16 v23, 0x20000000

    .line 289
    .line 290
    goto :goto_13

    .line 291
    :cond_1a
    const/high16 v23, 0x10000000

    .line 292
    .line 293
    :goto_13
    or-int v8, v8, v23

    .line 294
    .line 295
    :cond_1b
    const v23, 0x12492493

    .line 296
    .line 297
    .line 298
    and-int v0, v8, v23

    .line 299
    .line 300
    move/from16 v23, v1

    .line 301
    .line 302
    const v1, 0x12492492

    .line 303
    .line 304
    .line 305
    move/from16 p10, v2

    .line 306
    .line 307
    const/4 v2, 0x0

    .line 308
    if-eq v0, v1, :cond_1c

    .line 309
    .line 310
    move/from16 v0, v18

    .line 311
    .line 312
    goto :goto_14

    .line 313
    :cond_1c
    move v0, v2

    .line 314
    :goto_14
    and-int/lit8 v1, v8, 0x1

    .line 315
    .line 316
    invoke-virtual {v7, v1, v0}, Lz0/q;->s(IZ)Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    if-eqz v0, :cond_41

    .line 321
    .line 322
    invoke-virtual {v7}, Lz0/q;->z0()V

    .line 323
    .line 324
    .line 325
    and-int/lit8 v0, v11, 0x1

    .line 326
    .line 327
    const v24, -0x70001

    .line 328
    .line 329
    .line 330
    const v25, -0xe001

    .line 331
    .line 332
    .line 333
    if-eqz v0, :cond_22

    .line 334
    .line 335
    invoke-virtual {v7}, Lz0/q;->g0()Z

    .line 336
    .line 337
    .line 338
    move-result v0

    .line 339
    if-eqz v0, :cond_1d

    .line 340
    .line 341
    goto :goto_15

    .line 342
    :cond_1d
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 343
    .line 344
    .line 345
    and-int/lit8 v0, v12, 0x8

    .line 346
    .line 347
    if-eqz v0, :cond_1e

    .line 348
    .line 349
    and-int/lit16 v8, v8, -0x1c01

    .line 350
    .line 351
    :cond_1e
    and-int/lit8 v0, v12, 0x10

    .line 352
    .line 353
    if-eqz v0, :cond_1f

    .line 354
    .line 355
    and-int v8, v8, v25

    .line 356
    .line 357
    :cond_1f
    and-int/lit8 v0, v12, 0x20

    .line 358
    .line 359
    if-eqz v0, :cond_20

    .line 360
    .line 361
    and-int v8, v8, v24

    .line 362
    .line 363
    :cond_20
    move-object/from16 v0, p7

    .line 364
    .line 365
    move-object/from16 v22, v3

    .line 366
    .line 367
    move-object/from16 v16, v5

    .line 368
    .line 369
    :cond_21
    move-object/from16 v3, p8

    .line 370
    .line 371
    goto :goto_17

    .line 372
    :cond_22
    :goto_15
    if-eqz p10, :cond_23

    .line 373
    .line 374
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 375
    .line 376
    move-object v9, v0

    .line 377
    :cond_23
    if-eqz v14, :cond_24

    .line 378
    .line 379
    move/from16 v15, v18

    .line 380
    .line 381
    :cond_24
    and-int/lit8 v0, v12, 0x8

    .line 382
    .line 383
    if-eqz v0, :cond_25

    .line 384
    .line 385
    sget-object v0, Lw0/C;->a:LS/T0;

    .line 386
    .line 387
    sget-object v0, Ly0/h;->b:Ly0/J;

    .line 388
    .line 389
    invoke-static {v0, v7}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    and-int/lit16 v8, v8, -0x1c01

    .line 394
    .line 395
    move-object v5, v0

    .line 396
    :cond_25
    and-int/lit8 v0, v12, 0x10

    .line 397
    .line 398
    if-eqz v0, :cond_26

    .line 399
    .line 400
    sget-object v0, Lw0/C;->a:LS/T0;

    .line 401
    .line 402
    sget-object v0, Lw0/q0;->a:Lz0/E1;

    .line 403
    .line 404
    invoke-virtual {v7, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    check-cast v0, Lw0/o0;

    .line 409
    .line 410
    invoke-static {v0}, Lw0/C;->c(Lw0/o0;)Lw0/B;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    and-int v8, v8, v25

    .line 415
    .line 416
    move-object v6, v0

    .line 417
    :cond_26
    and-int/lit8 v0, v12, 0x20

    .line 418
    .line 419
    if-eqz v0, :cond_27

    .line 420
    .line 421
    const/16 v0, 0x1f

    .line 422
    .line 423
    const/4 v4, 0x0

    .line 424
    invoke-static {v4, v0}, Lw0/C;->b(FI)Lw0/F;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    and-int v4, v8, v24

    .line 429
    .line 430
    move v8, v4

    .line 431
    move-object v4, v0

    .line 432
    :cond_27
    if-eqz v19, :cond_28

    .line 433
    .line 434
    const/4 v3, 0x0

    .line 435
    :cond_28
    if-eqz v22, :cond_29

    .line 436
    .line 437
    sget-object v0, Lw0/C;->a:LS/T0;

    .line 438
    .line 439
    goto :goto_16

    .line 440
    :cond_29
    move-object/from16 v0, p7

    .line 441
    .line 442
    :goto_16
    move-object/from16 v22, v3

    .line 443
    .line 444
    move-object/from16 v16, v5

    .line 445
    .line 446
    if-eqz v23, :cond_21

    .line 447
    .line 448
    const/4 v3, 0x0

    .line 449
    :goto_17
    invoke-virtual {v7}, Lz0/q;->Z()V

    .line 450
    .line 451
    .line 452
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 453
    .line 454
    if-nez v3, :cond_2b

    .line 455
    .line 456
    const v14, 0x64d5e04b

    .line 457
    .line 458
    .line 459
    invoke-virtual {v7, v14}, Lz0/q;->P(I)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v14

    .line 466
    if-ne v14, v5, :cond_2a

    .line 467
    .line 468
    invoke-static {v7}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 469
    .line 470
    .line 471
    move-result-object v14

    .line 472
    :cond_2a
    check-cast v14, LQ/k;

    .line 473
    .line 474
    invoke-virtual {v7, v2}, Lz0/q;->Y(Z)V

    .line 475
    .line 476
    .line 477
    goto :goto_18

    .line 478
    :cond_2b
    const v14, -0x1dc78ff4

    .line 479
    .line 480
    .line 481
    invoke-virtual {v7, v14}, Lz0/q;->P(I)V

    .line 482
    .line 483
    .line 484
    invoke-virtual {v7, v2}, Lz0/q;->Y(Z)V

    .line 485
    .line 486
    .line 487
    move-object v14, v3

    .line 488
    :goto_18
    if-eqz v15, :cond_2c

    .line 489
    .line 490
    iget-wide v1, v6, Lw0/B;->a:J

    .line 491
    .line 492
    goto :goto_19

    .line 493
    :cond_2c
    iget-wide v1, v6, Lw0/B;->c:J

    .line 494
    .line 495
    :goto_19
    move-wide/from16 v23, v1

    .line 496
    .line 497
    if-eqz v15, :cond_2d

    .line 498
    .line 499
    iget-wide v1, v6, Lw0/B;->b:J

    .line 500
    .line 501
    goto :goto_1a

    .line 502
    :cond_2d
    iget-wide v1, v6, Lw0/B;->d:J

    .line 503
    .line 504
    :goto_1a
    move-object/from16 p8, v3

    .line 505
    .line 506
    if-nez v4, :cond_2e

    .line 507
    .line 508
    const v3, 0x64d8ada6

    .line 509
    .line 510
    .line 511
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 512
    .line 513
    .line 514
    const/4 v3, 0x0

    .line 515
    invoke-virtual {v7, v3}, Lz0/q;->Y(Z)V

    .line 516
    .line 517
    .line 518
    move-object/from16 v29, v0

    .line 519
    .line 520
    move-object/from16 v28, v6

    .line 521
    .line 522
    move/from16 v25, v8

    .line 523
    .line 524
    move-object/from16 v19, v14

    .line 525
    .line 526
    const/4 v0, 0x0

    .line 527
    goto/16 :goto_1f

    .line 528
    .line 529
    :cond_2e
    const v3, -0x1dc77645

    .line 530
    .line 531
    .line 532
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 533
    .line 534
    .line 535
    shr-int/lit8 v3, v8, 0x6

    .line 536
    .line 537
    and-int/lit8 v3, v3, 0xe

    .line 538
    .line 539
    move/from16 p1, v3

    .line 540
    .line 541
    shr-int/lit8 v3, v8, 0x9

    .line 542
    .line 543
    and-int/lit16 v3, v3, 0x380

    .line 544
    .line 545
    or-int v3, p1, v3

    .line 546
    .line 547
    move-object/from16 v28, v6

    .line 548
    .line 549
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v6

    .line 553
    if-ne v6, v5, :cond_2f

    .line 554
    .line 555
    new-instance v6, LM0/q;

    .line 556
    .line 557
    invoke-direct {v6}, LM0/q;-><init>()V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v7, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 561
    .line 562
    .line 563
    :cond_2f
    check-cast v6, LM0/q;

    .line 564
    .line 565
    invoke-virtual {v7, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 566
    .line 567
    .line 568
    move-result v19

    .line 569
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 570
    .line 571
    .line 572
    move-result-object v11

    .line 573
    if-nez v19, :cond_30

    .line 574
    .line 575
    if-ne v11, v5, :cond_31

    .line 576
    .line 577
    :cond_30
    new-instance v11, Lw0/D;

    .line 578
    .line 579
    const/4 v12, 0x0

    .line 580
    invoke-direct {v11, v14, v6, v12}, Lw0/D;-><init>(LQ/k;LM0/q;Lkotlin/coroutines/Continuation;)V

    .line 581
    .line 582
    .line 583
    invoke-virtual {v7, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 584
    .line 585
    .line 586
    :cond_31
    check-cast v11, Loi/p;

    .line 587
    .line 588
    invoke-static {v14, v11, v7}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 589
    .line 590
    .line 591
    invoke-static {v6}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 592
    .line 593
    .line 594
    move-result-object v6

    .line 595
    check-cast v6, LQ/j;

    .line 596
    .line 597
    if-nez v15, :cond_32

    .line 598
    .line 599
    iget v11, v4, Lw0/F;->e:F

    .line 600
    .line 601
    goto :goto_1b

    .line 602
    :cond_32
    instance-of v11, v6, LQ/m$b;

    .line 603
    .line 604
    if-eqz v11, :cond_33

    .line 605
    .line 606
    iget v11, v4, Lw0/F;->b:F

    .line 607
    .line 608
    goto :goto_1b

    .line 609
    :cond_33
    instance-of v11, v6, LQ/g;

    .line 610
    .line 611
    if-eqz v11, :cond_34

    .line 612
    .line 613
    iget v11, v4, Lw0/F;->d:F

    .line 614
    .line 615
    goto :goto_1b

    .line 616
    :cond_34
    instance-of v11, v6, LQ/d;

    .line 617
    .line 618
    if-eqz v11, :cond_35

    .line 619
    .line 620
    iget v11, v4, Lw0/F;->c:F

    .line 621
    .line 622
    goto :goto_1b

    .line 623
    :cond_35
    iget v11, v4, Lw0/F;->a:F

    .line 624
    .line 625
    :goto_1b
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    move-result-object v12

    .line 629
    if-ne v12, v5, :cond_36

    .line 630
    .line 631
    new-instance v12, LI/c;

    .line 632
    .line 633
    new-instance v13, LO1/f;

    .line 634
    .line 635
    invoke-direct {v13, v11}, LO1/f;-><init>(F)V

    .line 636
    .line 637
    .line 638
    move-object/from16 v19, v14

    .line 639
    .line 640
    sget-object v14, LI/i1;->c:LI/T0;

    .line 641
    .line 642
    move/from16 v25, v8

    .line 643
    .line 644
    const/16 v8, 0xc

    .line 645
    .line 646
    move-object/from16 v29, v0

    .line 647
    .line 648
    const/4 v0, 0x0

    .line 649
    invoke-direct {v12, v13, v14, v0, v8}, LI/c;-><init>(Ljava/lang/Object;LI/S0;Ljava/lang/Object;I)V

    .line 650
    .line 651
    .line 652
    invoke-virtual {v7, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 653
    .line 654
    .line 655
    goto :goto_1c

    .line 656
    :cond_36
    move-object/from16 v29, v0

    .line 657
    .line 658
    move/from16 v25, v8

    .line 659
    .line 660
    move-object/from16 v19, v14

    .line 661
    .line 662
    :goto_1c
    check-cast v12, LI/c;

    .line 663
    .line 664
    new-instance v0, LO1/f;

    .line 665
    .line 666
    invoke-direct {v0, v11}, LO1/f;-><init>(F)V

    .line 667
    .line 668
    .line 669
    invoke-virtual {v7, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 670
    .line 671
    .line 672
    move-result v8

    .line 673
    invoke-virtual {v7, v11}, Lz0/q;->d(F)Z

    .line 674
    .line 675
    .line 676
    move-result v13

    .line 677
    or-int/2addr v8, v13

    .line 678
    and-int/lit8 v13, v3, 0xe

    .line 679
    .line 680
    xor-int/lit8 v13, v13, 0x6

    .line 681
    .line 682
    const/4 v14, 0x4

    .line 683
    if-le v13, v14, :cond_37

    .line 684
    .line 685
    invoke-virtual {v7, v15}, Lz0/q;->c(Z)Z

    .line 686
    .line 687
    .line 688
    move-result v13

    .line 689
    if-nez v13, :cond_38

    .line 690
    .line 691
    :cond_37
    and-int/lit8 v13, v3, 0x6

    .line 692
    .line 693
    if-ne v13, v14, :cond_39

    .line 694
    .line 695
    :cond_38
    move/from16 v13, v18

    .line 696
    .line 697
    goto :goto_1d

    .line 698
    :cond_39
    const/4 v13, 0x0

    .line 699
    :goto_1d
    or-int/2addr v8, v13

    .line 700
    and-int/lit16 v13, v3, 0x380

    .line 701
    .line 702
    xor-int/lit16 v13, v13, 0x180

    .line 703
    .line 704
    const/16 v14, 0x100

    .line 705
    .line 706
    if-le v13, v14, :cond_3a

    .line 707
    .line 708
    invoke-virtual {v7, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 709
    .line 710
    .line 711
    move-result v13

    .line 712
    if-nez v13, :cond_3b

    .line 713
    .line 714
    :cond_3a
    and-int/lit16 v3, v3, 0x180

    .line 715
    .line 716
    if-ne v3, v14, :cond_3c

    .line 717
    .line 718
    :cond_3b
    move/from16 v3, v18

    .line 719
    .line 720
    goto :goto_1e

    .line 721
    :cond_3c
    const/4 v3, 0x0

    .line 722
    :goto_1e
    or-int/2addr v3, v8

    .line 723
    invoke-virtual {v7, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 724
    .line 725
    .line 726
    move-result v8

    .line 727
    or-int/2addr v3, v8

    .line 728
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 729
    .line 730
    .line 731
    move-result-object v8

    .line 732
    if-nez v3, :cond_3d

    .line 733
    .line 734
    if-ne v8, v5, :cond_3e

    .line 735
    .line 736
    :cond_3d
    new-instance v3, Lw0/E;

    .line 737
    .line 738
    const/4 v8, 0x0

    .line 739
    move-object/from16 p1, v3

    .line 740
    .line 741
    move-object/from16 p5, v4

    .line 742
    .line 743
    move-object/from16 p6, v6

    .line 744
    .line 745
    move-object/from16 p7, v8

    .line 746
    .line 747
    move/from16 p3, v11

    .line 748
    .line 749
    move-object/from16 p2, v12

    .line 750
    .line 751
    move/from16 p4, v15

    .line 752
    .line 753
    invoke-direct/range {p1 .. p7}, Lw0/E;-><init>(LI/c;FZLw0/F;LQ/j;Lkotlin/coroutines/Continuation;)V

    .line 754
    .line 755
    .line 756
    move-object/from16 v8, p1

    .line 757
    .line 758
    invoke-virtual {v7, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 759
    .line 760
    .line 761
    :cond_3e
    check-cast v8, Loi/p;

    .line 762
    .line 763
    invoke-static {v0, v8, v7}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 764
    .line 765
    .line 766
    iget-object v0, v12, LI/c;->c:LI/n;

    .line 767
    .line 768
    const/4 v3, 0x0

    .line 769
    invoke-virtual {v7, v3}, Lz0/q;->Y(Z)V

    .line 770
    .line 771
    .line 772
    :goto_1f
    if-eqz v0, :cond_3f

    .line 773
    .line 774
    iget-object v0, v0, LI/n;->b:Lz0/C0;

    .line 775
    .line 776
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    move-result-object v0

    .line 780
    check-cast v0, LO1/f;

    .line 781
    .line 782
    iget v0, v0, LO1/f;->a:F

    .line 783
    .line 784
    :goto_20
    move/from16 v21, v0

    .line 785
    .line 786
    goto :goto_21

    .line 787
    :cond_3f
    const/4 v3, 0x0

    .line 788
    int-to-float v0, v3

    .line 789
    goto :goto_20

    .line 790
    :goto_21
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 791
    .line 792
    .line 793
    move-result-object v0

    .line 794
    if-ne v0, v5, :cond_40

    .line 795
    .line 796
    new-instance v0, LO/p0;

    .line 797
    .line 798
    const/4 v3, 0x7

    .line 799
    invoke-direct {v0, v3}, LO/p0;-><init>(I)V

    .line 800
    .line 801
    .line 802
    invoke-virtual {v7, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 803
    .line 804
    .line 805
    :cond_40
    check-cast v0, Loi/l;

    .line 806
    .line 807
    const/4 v3, 0x0

    .line 808
    invoke-static {v9, v3, v0}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 809
    .line 810
    .line 811
    move-result-object v14

    .line 812
    new-instance v0, Lw0/K;

    .line 813
    .line 814
    move-object/from16 v3, v29

    .line 815
    .line 816
    invoke-direct {v0, v1, v2, v3, v10}, Lw0/K;-><init>(JLS/T0;Loi/q;)V

    .line 817
    .line 818
    .line 819
    const v5, -0x1fed37a5

    .line 820
    .line 821
    .line 822
    move/from16 v6, v18

    .line 823
    .line 824
    invoke-static {v5, v6, v0, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 825
    .line 826
    .line 827
    move-result-object v0

    .line 828
    move/from16 v8, v25

    .line 829
    .line 830
    and-int/lit16 v5, v8, 0x1f8e

    .line 831
    .line 832
    const/high16 v6, 0xe000000

    .line 833
    .line 834
    shl-int/lit8 v8, v8, 0x6

    .line 835
    .line 836
    and-int/2addr v6, v8

    .line 837
    or-int v26, v5, v6

    .line 838
    .line 839
    const/16 v27, 0x40

    .line 840
    .line 841
    move-object/from16 v13, p0

    .line 842
    .line 843
    move-object/from16 v25, v7

    .line 844
    .line 845
    move-wide/from16 v17, v23

    .line 846
    .line 847
    move-object/from16 v24, v0

    .line 848
    .line 849
    move-object/from16 v23, v19

    .line 850
    .line 851
    move-wide/from16 v19, v1

    .line 852
    .line 853
    invoke-static/range {v13 .. v27}, Lw0/m5;->c(Loi/a;LO0/i;ZLV0/f0;JJFLK/M;LQ/k;LH0/h;Lz0/n;II)V

    .line 854
    .line 855
    .line 856
    move-object v8, v3

    .line 857
    move-object v6, v4

    .line 858
    move-object/from16 v4, v16

    .line 859
    .line 860
    move-object/from16 v7, v22

    .line 861
    .line 862
    move-object/from16 v5, v28

    .line 863
    .line 864
    :goto_22
    move-object v2, v9

    .line 865
    move v3, v15

    .line 866
    move-object/from16 v9, p8

    .line 867
    .line 868
    goto :goto_23

    .line 869
    :cond_41
    move-object/from16 v25, v7

    .line 870
    .line 871
    invoke-virtual/range {v25 .. v25}, Lz0/q;->I()V

    .line 872
    .line 873
    .line 874
    move-object v2, v6

    .line 875
    move-object v6, v4

    .line 876
    move-object v4, v5

    .line 877
    move-object v5, v2

    .line 878
    move-object/from16 v8, p7

    .line 879
    .line 880
    move-object v7, v3

    .line 881
    goto :goto_22

    .line 882
    :goto_23
    invoke-virtual/range {v25 .. v25}, Lz0/q;->a0()Lz0/S0;

    .line 883
    .line 884
    .line 885
    move-result-object v13

    .line 886
    if-eqz v13, :cond_42

    .line 887
    .line 888
    new-instance v0, Lw0/H;

    .line 889
    .line 890
    move-object/from16 v1, p0

    .line 891
    .line 892
    move/from16 v11, p11

    .line 893
    .line 894
    move/from16 v12, p12

    .line 895
    .line 896
    invoke-direct/range {v0 .. v12}, Lw0/H;-><init>(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;II)V

    .line 897
    .line 898
    .line 899
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 900
    .line 901
    :cond_42
    return-void
.end method

.method public static final b(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LK/M;LS/T0;LQ/k;LH0/h;Lz0/n;I)V
    .locals 14

    .line 1
    const v0, 0x17d7208e

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p9

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v11

    .line 10
    invoke-virtual {v11, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x4

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x2

    .line 19
    :goto_0
    or-int v0, p10, v0

    .line 20
    .line 21
    invoke-virtual {v11, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    const/16 v3, 0x20

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/16 v3, 0x10

    .line 31
    .line 32
    :goto_1
    or-int/2addr v0, v3

    .line 33
    or-int/lit16 v0, v0, 0x180

    .line 34
    .line 35
    move-object/from16 v4, p3

    .line 36
    .line 37
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    const/16 v3, 0x800

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v3, 0x400

    .line 47
    .line 48
    :goto_2
    or-int/2addr v0, v3

    .line 49
    move-object/from16 v5, p4

    .line 50
    .line 51
    invoke-virtual {v11, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_3

    .line 56
    .line 57
    const/16 v3, 0x4000

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_3
    const/16 v3, 0x2000

    .line 61
    .line 62
    :goto_3
    or-int/2addr v0, v3

    .line 63
    const/high16 v3, 0x30000

    .line 64
    .line 65
    or-int/2addr v0, v3

    .line 66
    move-object/from16 v6, p5

    .line 67
    .line 68
    invoke-virtual {v11, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_4

    .line 73
    .line 74
    const/high16 v3, 0x100000

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_4
    const/high16 v3, 0x80000

    .line 78
    .line 79
    :goto_4
    or-int/2addr v0, v3

    .line 80
    const v3, 0x12492493

    .line 81
    .line 82
    .line 83
    and-int/2addr v3, v0

    .line 84
    const v7, 0x12492492

    .line 85
    .line 86
    .line 87
    const/4 v8, 0x1

    .line 88
    if-eq v3, v7, :cond_5

    .line 89
    .line 90
    move v3, v8

    .line 91
    goto :goto_5

    .line 92
    :cond_5
    const/4 v3, 0x0

    .line 93
    :goto_5
    and-int/lit8 v7, v0, 0x1

    .line 94
    .line 95
    invoke-virtual {v11, v7, v3}, Lz0/q;->s(IZ)Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_8

    .line 100
    .line 101
    invoke-virtual {v11}, Lz0/q;->z0()V

    .line 102
    .line 103
    .line 104
    and-int/lit8 v3, p10, 0x1

    .line 105
    .line 106
    if-eqz v3, :cond_7

    .line 107
    .line 108
    invoke-virtual {v11}, Lz0/q;->g0()Z

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    if-eqz v3, :cond_6

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_6
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 116
    .line 117
    .line 118
    move/from16 v3, p2

    .line 119
    .line 120
    goto :goto_7

    .line 121
    :cond_7
    :goto_6
    move v3, v8

    .line 122
    :goto_7
    invoke-virtual {v11}, Lz0/q;->Z()V

    .line 123
    .line 124
    .line 125
    const v7, 0x7ffffffe

    .line 126
    .line 127
    .line 128
    and-int v12, v0, v7

    .line 129
    .line 130
    const/4 v13, 0x0

    .line 131
    const/4 v6, 0x0

    .line 132
    move-object v1, p0

    .line 133
    move-object v2, p1

    .line 134
    move-object/from16 v7, p5

    .line 135
    .line 136
    move-object/from16 v8, p6

    .line 137
    .line 138
    move-object/from16 v9, p7

    .line 139
    .line 140
    move-object/from16 v10, p8

    .line 141
    .line 142
    invoke-static/range {v1 .. v13}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 143
    .line 144
    .line 145
    goto :goto_8

    .line 146
    :cond_8
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 147
    .line 148
    .line 149
    move/from16 v3, p2

    .line 150
    .line 151
    :goto_8
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    if-eqz v11, :cond_9

    .line 156
    .line 157
    new-instance v0, Lw0/G;

    .line 158
    .line 159
    move-object v1, p0

    .line 160
    move-object v2, p1

    .line 161
    move-object/from16 v4, p3

    .line 162
    .line 163
    move-object/from16 v5, p4

    .line 164
    .line 165
    move-object/from16 v6, p5

    .line 166
    .line 167
    move-object/from16 v7, p6

    .line 168
    .line 169
    move-object/from16 v8, p7

    .line 170
    .line 171
    move-object/from16 v9, p8

    .line 172
    .line 173
    move/from16 v10, p10

    .line 174
    .line 175
    invoke-direct/range {v0 .. v10}, Lw0/G;-><init>(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LK/M;LS/T0;LQ/k;LH0/h;I)V

    .line 176
    .line 177
    .line 178
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 179
    .line 180
    :cond_9
    return-void
.end method

.method public static final c(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LS/T0;Loi/q;Lz0/n;II)V
    .locals 22

    .line 1
    move/from16 v8, p8

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    const/4 v1, 0x1

    .line 5
    const/16 v2, 0x10

    .line 6
    .line 7
    const v3, -0x3f43489d

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p7

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    and-int/lit8 v4, v8, 0x6

    .line 17
    .line 18
    move-object/from16 v9, p0

    .line 19
    .line 20
    if-nez v4, :cond_1

    .line 21
    .line 22
    invoke-virtual {v3, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    const/4 v4, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v4, v0

    .line 31
    :goto_0
    or-int/2addr v4, v8

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v4, v8

    .line 34
    :goto_1
    and-int/lit8 v0, p9, 0x2

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    or-int/lit8 v4, v4, 0x30

    .line 39
    .line 40
    :cond_2
    move-object/from16 v5, p1

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v5, v8, 0x30

    .line 44
    .line 45
    if-nez v5, :cond_2

    .line 46
    .line 47
    move-object/from16 v5, p1

    .line 48
    .line 49
    invoke-virtual {v3, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_4

    .line 54
    .line 55
    const/16 v6, 0x20

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_4
    move v6, v2

    .line 59
    :goto_2
    or-int/2addr v4, v6

    .line 60
    :goto_3
    or-int/lit16 v6, v4, 0x180

    .line 61
    .line 62
    and-int/lit16 v7, v8, 0xc00

    .line 63
    .line 64
    if-nez v7, :cond_5

    .line 65
    .line 66
    or-int/lit16 v6, v4, 0x580

    .line 67
    .line 68
    :cond_5
    and-int/lit16 v4, v8, 0x6000

    .line 69
    .line 70
    if-nez v4, :cond_8

    .line 71
    .line 72
    and-int/lit8 v4, p9, 0x10

    .line 73
    .line 74
    if-nez v4, :cond_6

    .line 75
    .line 76
    move-object/from16 v4, p4

    .line 77
    .line 78
    invoke-virtual {v3, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-eqz v7, :cond_7

    .line 83
    .line 84
    const/16 v7, 0x4000

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_6
    move-object/from16 v4, p4

    .line 88
    .line 89
    :cond_7
    const/16 v7, 0x2000

    .line 90
    .line 91
    :goto_4
    or-int/2addr v6, v7

    .line 92
    goto :goto_5

    .line 93
    :cond_8
    move-object/from16 v4, p4

    .line 94
    .line 95
    :goto_5
    const/high16 v7, 0x6db0000

    .line 96
    .line 97
    or-int/2addr v6, v7

    .line 98
    const/high16 v7, 0x30000000

    .line 99
    .line 100
    and-int/2addr v7, v8

    .line 101
    if-nez v7, :cond_a

    .line 102
    .line 103
    move-object/from16 v7, p6

    .line 104
    .line 105
    invoke-virtual {v3, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v10

    .line 109
    if-eqz v10, :cond_9

    .line 110
    .line 111
    const/high16 v10, 0x20000000

    .line 112
    .line 113
    goto :goto_6

    .line 114
    :cond_9
    const/high16 v10, 0x10000000

    .line 115
    .line 116
    :goto_6
    or-int/2addr v6, v10

    .line 117
    goto :goto_7

    .line 118
    :cond_a
    move-object/from16 v7, p6

    .line 119
    .line 120
    :goto_7
    const v10, 0x12492493

    .line 121
    .line 122
    .line 123
    and-int/2addr v10, v6

    .line 124
    const v11, 0x12492492

    .line 125
    .line 126
    .line 127
    if-eq v10, v11, :cond_b

    .line 128
    .line 129
    move v10, v1

    .line 130
    goto :goto_8

    .line 131
    :cond_b
    const/4 v10, 0x0

    .line 132
    :goto_8
    and-int/lit8 v11, v6, 0x1

    .line 133
    .line 134
    invoke-virtual {v3, v11, v10}, Lz0/q;->s(IZ)Z

    .line 135
    .line 136
    .line 137
    move-result v10

    .line 138
    if-eqz v10, :cond_11

    .line 139
    .line 140
    invoke-virtual {v3}, Lz0/q;->z0()V

    .line 141
    .line 142
    .line 143
    and-int/lit8 v10, v8, 0x1

    .line 144
    .line 145
    const v11, -0xfc01

    .line 146
    .line 147
    .line 148
    if-eqz v10, :cond_e

    .line 149
    .line 150
    invoke-virtual {v3}, Lz0/q;->g0()Z

    .line 151
    .line 152
    .line 153
    move-result v10

    .line 154
    if-eqz v10, :cond_c

    .line 155
    .line 156
    goto :goto_9

    .line 157
    :cond_c
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 158
    .line 159
    .line 160
    and-int/lit16 v0, v6, -0x1c01

    .line 161
    .line 162
    and-int/lit8 v1, p9, 0x10

    .line 163
    .line 164
    if-eqz v1, :cond_d

    .line 165
    .line 166
    and-int v0, v6, v11

    .line 167
    .line 168
    :cond_d
    move/from16 v11, p2

    .line 169
    .line 170
    move-object/from16 v12, p3

    .line 171
    .line 172
    move-object/from16 v16, p5

    .line 173
    .line 174
    move-object v13, v4

    .line 175
    move-object v10, v5

    .line 176
    goto :goto_c

    .line 177
    :cond_e
    :goto_9
    if-eqz v0, :cond_f

    .line 178
    .line 179
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 180
    .line 181
    goto :goto_a

    .line 182
    :cond_f
    move-object v0, v5

    .line 183
    :goto_a
    sget-object v5, Lw0/C;->a:LS/T0;

    .line 184
    .line 185
    sget-object v5, Ly0/h;->b:Ly0/J;

    .line 186
    .line 187
    invoke-static {v5, v3}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    and-int/lit16 v10, v6, -0x1c01

    .line 192
    .line 193
    and-int/lit8 v2, p9, 0x10

    .line 194
    .line 195
    if-eqz v2, :cond_10

    .line 196
    .line 197
    sget-object v2, Lw0/q0;->a:Lz0/E1;

    .line 198
    .line 199
    invoke-virtual {v3, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    check-cast v2, Lw0/o0;

    .line 204
    .line 205
    invoke-static {v2}, Lw0/C;->d(Lw0/o0;)Lw0/B;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    and-int v4, v6, v11

    .line 210
    .line 211
    move v10, v4

    .line 212
    goto :goto_b

    .line 213
    :cond_10
    move-object v2, v4

    .line 214
    :goto_b
    sget-object v4, Lw0/C;->b:LS/T0;

    .line 215
    .line 216
    move v11, v10

    .line 217
    move-object v10, v0

    .line 218
    move v0, v11

    .line 219
    move v11, v1

    .line 220
    move-object v13, v2

    .line 221
    move-object/from16 v16, v4

    .line 222
    .line 223
    move-object v12, v5

    .line 224
    :goto_c
    invoke-virtual {v3}, Lz0/q;->Z()V

    .line 225
    .line 226
    .line 227
    const v1, 0x7ffffffe

    .line 228
    .line 229
    .line 230
    and-int v20, v0, v1

    .line 231
    .line 232
    const/16 v21, 0x0

    .line 233
    .line 234
    const/4 v14, 0x0

    .line 235
    const/4 v15, 0x0

    .line 236
    const/16 v17, 0x0

    .line 237
    .line 238
    move-object/from16 v19, v3

    .line 239
    .line 240
    move-object/from16 v18, v7

    .line 241
    .line 242
    invoke-static/range {v9 .. v21}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 243
    .line 244
    .line 245
    move-object v2, v10

    .line 246
    move v3, v11

    .line 247
    move-object v4, v12

    .line 248
    move-object v5, v13

    .line 249
    move-object/from16 v6, v16

    .line 250
    .line 251
    goto :goto_d

    .line 252
    :cond_11
    move-object/from16 v19, v3

    .line 253
    .line 254
    invoke-virtual/range {v19 .. v19}, Lz0/q;->I()V

    .line 255
    .line 256
    .line 257
    move/from16 v3, p2

    .line 258
    .line 259
    move-object/from16 v6, p5

    .line 260
    .line 261
    move-object v2, v5

    .line 262
    move-object v5, v4

    .line 263
    move-object/from16 v4, p3

    .line 264
    .line 265
    :goto_d
    invoke-virtual/range {v19 .. v19}, Lz0/q;->a0()Lz0/S0;

    .line 266
    .line 267
    .line 268
    move-result-object v10

    .line 269
    if-eqz v10, :cond_12

    .line 270
    .line 271
    new-instance v0, Lw0/I;

    .line 272
    .line 273
    move-object/from16 v1, p0

    .line 274
    .line 275
    move-object/from16 v7, p6

    .line 276
    .line 277
    move/from16 v9, p9

    .line 278
    .line 279
    invoke-direct/range {v0 .. v9}, Lw0/I;-><init>(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LS/T0;Loi/q;II)V

    .line 280
    .line 281
    .line 282
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 283
    .line 284
    :cond_12
    return-void
.end method
