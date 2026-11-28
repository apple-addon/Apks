.class public final LSb/u1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZLz0/n;II)V
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
            "Ljava/lang/Integer;",
            "JJ",
            "Lg8/a;",
            "Z",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v13, p2

    .line 6
    .line 7
    move/from16 v14, p11

    .line 8
    .line 9
    move/from16 v15, p12

    .line 10
    .line 11
    const-string v2, "text"

    .line 12
    .line 13
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v2, "onClick"

    .line 17
    .line 18
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v2, 0x5e775292

    .line 22
    .line 23
    .line 24
    move-object/from16 v3, p10

    .line 25
    .line 26
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    and-int/lit8 v2, v14, 0x6

    .line 31
    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    invoke-virtual {v10, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    const/4 v2, 0x4

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v2, 0x2

    .line 43
    :goto_0
    or-int/2addr v2, v14

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v2, v14

    .line 46
    :goto_1
    and-int/lit8 v4, v14, 0x30

    .line 47
    .line 48
    if-nez v4, :cond_3

    .line 49
    .line 50
    invoke-virtual {v10, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-eqz v4, :cond_2

    .line 55
    .line 56
    const/16 v4, 0x20

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v4, 0x10

    .line 60
    .line 61
    :goto_2
    or-int/2addr v2, v4

    .line 62
    :cond_3
    and-int/lit16 v4, v14, 0x180

    .line 63
    .line 64
    if-nez v4, :cond_5

    .line 65
    .line 66
    invoke-virtual {v10, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-eqz v4, :cond_4

    .line 71
    .line 72
    const/16 v4, 0x100

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    const/16 v4, 0x80

    .line 76
    .line 77
    :goto_3
    or-int/2addr v2, v4

    .line 78
    :cond_5
    and-int/lit8 v4, v15, 0x8

    .line 79
    .line 80
    if-eqz v4, :cond_7

    .line 81
    .line 82
    or-int/lit16 v2, v2, 0xc00

    .line 83
    .line 84
    :cond_6
    move-object/from16 v5, p3

    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_7
    and-int/lit16 v5, v14, 0xc00

    .line 88
    .line 89
    if-nez v5, :cond_6

    .line 90
    .line 91
    move-object/from16 v5, p3

    .line 92
    .line 93
    invoke-virtual {v10, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-eqz v6, :cond_8

    .line 98
    .line 99
    const/16 v6, 0x800

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_8
    const/16 v6, 0x400

    .line 103
    .line 104
    :goto_4
    or-int/2addr v2, v6

    .line 105
    :goto_5
    and-int/lit16 v6, v14, 0x6000

    .line 106
    .line 107
    if-nez v6, :cond_b

    .line 108
    .line 109
    and-int/lit8 v6, v15, 0x10

    .line 110
    .line 111
    if-nez v6, :cond_9

    .line 112
    .line 113
    move-wide/from16 v6, p4

    .line 114
    .line 115
    invoke-virtual {v10, v6, v7}, Lz0/q;->f(J)Z

    .line 116
    .line 117
    .line 118
    move-result v8

    .line 119
    if-eqz v8, :cond_a

    .line 120
    .line 121
    const/16 v8, 0x4000

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_9
    move-wide/from16 v6, p4

    .line 125
    .line 126
    :cond_a
    const/16 v8, 0x2000

    .line 127
    .line 128
    :goto_6
    or-int/2addr v2, v8

    .line 129
    goto :goto_7

    .line 130
    :cond_b
    move-wide/from16 v6, p4

    .line 131
    .line 132
    :goto_7
    const/high16 v8, 0x30000

    .line 133
    .line 134
    and-int/2addr v8, v14

    .line 135
    if-nez v8, :cond_e

    .line 136
    .line 137
    and-int/lit8 v8, v15, 0x20

    .line 138
    .line 139
    if-nez v8, :cond_c

    .line 140
    .line 141
    move-wide/from16 v8, p6

    .line 142
    .line 143
    invoke-virtual {v10, v8, v9}, Lz0/q;->f(J)Z

    .line 144
    .line 145
    .line 146
    move-result v11

    .line 147
    if-eqz v11, :cond_d

    .line 148
    .line 149
    const/high16 v11, 0x20000

    .line 150
    .line 151
    goto :goto_8

    .line 152
    :cond_c
    move-wide/from16 v8, p6

    .line 153
    .line 154
    :cond_d
    const/high16 v11, 0x10000

    .line 155
    .line 156
    :goto_8
    or-int/2addr v2, v11

    .line 157
    goto :goto_9

    .line 158
    :cond_e
    move-wide/from16 v8, p6

    .line 159
    .line 160
    :goto_9
    const/high16 v11, 0x180000

    .line 161
    .line 162
    and-int/2addr v11, v14

    .line 163
    if-nez v11, :cond_11

    .line 164
    .line 165
    and-int/lit8 v11, v15, 0x40

    .line 166
    .line 167
    if-nez v11, :cond_f

    .line 168
    .line 169
    move-object/from16 v11, p8

    .line 170
    .line 171
    invoke-virtual {v10, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v12

    .line 175
    if-eqz v12, :cond_10

    .line 176
    .line 177
    const/high16 v12, 0x100000

    .line 178
    .line 179
    goto :goto_a

    .line 180
    :cond_f
    move-object/from16 v11, p8

    .line 181
    .line 182
    :cond_10
    const/high16 v12, 0x80000

    .line 183
    .line 184
    :goto_a
    or-int/2addr v2, v12

    .line 185
    goto :goto_b

    .line 186
    :cond_11
    move-object/from16 v11, p8

    .line 187
    .line 188
    :goto_b
    and-int/lit16 v12, v15, 0x80

    .line 189
    .line 190
    const/high16 v16, 0xc00000

    .line 191
    .line 192
    if-eqz v12, :cond_12

    .line 193
    .line 194
    or-int v2, v2, v16

    .line 195
    .line 196
    move/from16 v3, p9

    .line 197
    .line 198
    goto :goto_d

    .line 199
    :cond_12
    and-int v16, v14, v16

    .line 200
    .line 201
    move/from16 v3, p9

    .line 202
    .line 203
    if-nez v16, :cond_14

    .line 204
    .line 205
    invoke-virtual {v10, v3}, Lz0/q;->c(Z)Z

    .line 206
    .line 207
    .line 208
    move-result v16

    .line 209
    if-eqz v16, :cond_13

    .line 210
    .line 211
    const/high16 v16, 0x800000

    .line 212
    .line 213
    goto :goto_c

    .line 214
    :cond_13
    const/high16 v16, 0x400000

    .line 215
    .line 216
    :goto_c
    or-int v2, v2, v16

    .line 217
    .line 218
    :cond_14
    :goto_d
    const v16, 0x492493

    .line 219
    .line 220
    .line 221
    and-int v0, v2, v16

    .line 222
    .line 223
    const v1, 0x492492

    .line 224
    .line 225
    .line 226
    if-ne v0, v1, :cond_16

    .line 227
    .line 228
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-nez v0, :cond_15

    .line 233
    .line 234
    goto :goto_e

    .line 235
    :cond_15
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 236
    .line 237
    .line 238
    move-object v4, v5

    .line 239
    move-wide v5, v6

    .line 240
    move-wide v7, v8

    .line 241
    move-object v9, v11

    .line 242
    move-object v11, v10

    .line 243
    move v10, v3

    .line 244
    goto/16 :goto_11

    .line 245
    .line 246
    :cond_16
    :goto_e
    invoke-virtual {v10}, Lz0/q;->z0()V

    .line 247
    .line 248
    .line 249
    and-int/lit8 v0, v14, 0x1

    .line 250
    .line 251
    const v16, -0x380001

    .line 252
    .line 253
    .line 254
    const v17, -0x70001

    .line 255
    .line 256
    .line 257
    const v18, -0xe001

    .line 258
    .line 259
    .line 260
    const/16 v19, 0x0

    .line 261
    .line 262
    if-eqz v0, :cond_1b

    .line 263
    .line 264
    invoke-virtual {v10}, Lz0/q;->g0()Z

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    if-eqz v0, :cond_17

    .line 269
    .line 270
    goto :goto_f

    .line 271
    :cond_17
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 272
    .line 273
    .line 274
    and-int/lit8 v0, v15, 0x10

    .line 275
    .line 276
    if-eqz v0, :cond_18

    .line 277
    .line 278
    and-int v2, v2, v18

    .line 279
    .line 280
    :cond_18
    and-int/lit8 v0, v15, 0x20

    .line 281
    .line 282
    if-eqz v0, :cond_19

    .line 283
    .line 284
    and-int v2, v2, v17

    .line 285
    .line 286
    :cond_19
    and-int/lit8 v0, v15, 0x40

    .line 287
    .line 288
    if-eqz v0, :cond_1a

    .line 289
    .line 290
    and-int v2, v2, v16

    .line 291
    .line 292
    :cond_1a
    move/from16 v17, v2

    .line 293
    .line 294
    move/from16 v16, v3

    .line 295
    .line 296
    move-object v0, v5

    .line 297
    move-wide v5, v6

    .line 298
    move-wide v3, v8

    .line 299
    move-object v2, v11

    .line 300
    goto :goto_10

    .line 301
    :cond_1b
    :goto_f
    if-eqz v4, :cond_1c

    .line 302
    .line 303
    move-object/from16 v5, v19

    .line 304
    .line 305
    :cond_1c
    and-int/lit8 v0, v15, 0x10

    .line 306
    .line 307
    if-eqz v0, :cond_1d

    .line 308
    .line 309
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 310
    .line 311
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    check-cast v0, Lbc/a;

    .line 316
    .line 317
    iget-wide v6, v0, Lbc/a;->z:J

    .line 318
    .line 319
    and-int v2, v2, v18

    .line 320
    .line 321
    :cond_1d
    and-int/lit8 v0, v15, 0x20

    .line 322
    .line 323
    if-eqz v0, :cond_1e

    .line 324
    .line 325
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 326
    .line 327
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    check-cast v0, Lbc/a;

    .line 332
    .line 333
    iget-wide v8, v0, Lbc/a;->x:J

    .line 334
    .line 335
    and-int v2, v2, v17

    .line 336
    .line 337
    :cond_1e
    and-int/lit8 v0, v15, 0x40

    .line 338
    .line 339
    if-eqz v0, :cond_1f

    .line 340
    .line 341
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 342
    .line 343
    invoke-virtual {v10, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    check-cast v0, Lbc/g;

    .line 348
    .line 349
    iget-object v0, v0, Lbc/g;->u:Lg8/a;

    .line 350
    .line 351
    and-int v2, v2, v16

    .line 352
    .line 353
    move-object v11, v0

    .line 354
    :cond_1f
    if-eqz v12, :cond_1a

    .line 355
    .line 356
    move/from16 v17, v2

    .line 357
    .line 358
    move-object v0, v5

    .line 359
    move-wide v5, v6

    .line 360
    move-wide v3, v8

    .line 361
    move-object v2, v11

    .line 362
    const/16 v16, 0x1

    .line 363
    .line 364
    :goto_10
    invoke-virtual {v10}, Lz0/q;->Z()V

    .line 365
    .line 366
    .line 367
    sget v7, LSb/v1;->a:F

    .line 368
    .line 369
    const/4 v8, 0x0

    .line 370
    const/4 v9, 0x2

    .line 371
    invoke-static {v13, v7, v8, v9}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 372
    .line 373
    .line 374
    move-result-object v18

    .line 375
    const v7, -0x27c0bc9a

    .line 376
    .line 377
    .line 378
    invoke-virtual {v10, v7}, Lz0/q;->P(I)V

    .line 379
    .line 380
    .line 381
    if-eqz v16, :cond_20

    .line 382
    .line 383
    const v7, 0x7f070610

    .line 384
    .line 385
    .line 386
    invoke-static {v10, v7}, LE1/M;->f(Lz0/n;I)F

    .line 387
    .line 388
    .line 389
    move-result v7

    .line 390
    sget-object v8, LRb/n;->d:Lz0/E1;

    .line 391
    .line 392
    invoke-virtual {v10, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v8

    .line 396
    check-cast v8, Lbc/a;

    .line 397
    .line 398
    iget-wide v11, v8, Lbc/a;->P:J

    .line 399
    .line 400
    invoke-static {v11, v12, v7}, LBd/c;->b(JF)LK/M;

    .line 401
    .line 402
    .line 403
    move-result-object v19

    .line 404
    :cond_20
    const/4 v7, 0x0

    .line 405
    invoke-virtual {v10, v7}, Lz0/q;->Y(Z)V

    .line 406
    .line 407
    .line 408
    sget-object v7, LRb/n;->f:Lz0/E1;

    .line 409
    .line 410
    invoke-virtual {v10, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v7

    .line 414
    check-cast v7, Lbc/f;

    .line 415
    .line 416
    iget-object v7, v7, Lbc/f;->k:La0/g;

    .line 417
    .line 418
    move-object v11, v7

    .line 419
    const-wide/16 v7, 0x0

    .line 420
    .line 421
    move v12, v9

    .line 422
    move-object/from16 v20, v11

    .line 423
    .line 424
    move-object v11, v10

    .line 425
    const-wide/16 v9, 0x0

    .line 426
    .line 427
    move/from16 v21, v12

    .line 428
    .line 429
    const/16 v12, 0xc

    .line 430
    .line 431
    move/from16 v1, v21

    .line 432
    .line 433
    invoke-static/range {v3 .. v12}, Lw0/C;->a(JJJJLz0/n;I)Lw0/B;

    .line 434
    .line 435
    .line 436
    move-result-object v7

    .line 437
    move-wide/from16 v21, v3

    .line 438
    .line 439
    const v3, 0x7f0705ab

    .line 440
    .line 441
    .line 442
    invoke-static {v11, v3}, LE1/M;->f(Lz0/n;I)F

    .line 443
    .line 444
    .line 445
    move-result v3

    .line 446
    invoke-static {v3, v1}, LS/O0;->a(FI)LS/T0;

    .line 447
    .line 448
    .line 449
    move-result-object v1

    .line 450
    new-instance v3, LSb/u1$a;

    .line 451
    .line 452
    move-object/from16 p8, p0

    .line 453
    .line 454
    move-object/from16 p4, v0

    .line 455
    .line 456
    move-object/from16 p7, v2

    .line 457
    .line 458
    move-object/from16 p3, v3

    .line 459
    .line 460
    move-wide/from16 p5, v5

    .line 461
    .line 462
    invoke-direct/range {p3 .. p8}, LSb/u1$a;-><init>(Ljava/lang/Integer;JLg8/a;Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    move-object/from16 v0, p3

    .line 466
    .line 467
    move-object/from16 v25, p4

    .line 468
    .line 469
    move-wide/from16 v23, p5

    .line 470
    .line 471
    move-object/from16 v26, p7

    .line 472
    .line 473
    const v2, -0x49dbdb5e

    .line 474
    .line 475
    .line 476
    const/4 v3, 0x1

    .line 477
    invoke-static {v2, v3, v0, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 478
    .line 479
    .line 480
    move-result-object v9

    .line 481
    shr-int/lit8 v0, v17, 0x3

    .line 482
    .line 483
    and-int/lit8 v0, v0, 0xe

    .line 484
    .line 485
    const/high16 v2, 0x30000000

    .line 486
    .line 487
    or-int/2addr v0, v2

    .line 488
    const/4 v5, 0x0

    .line 489
    const/4 v8, 0x0

    .line 490
    const/4 v2, 0x0

    .line 491
    const/16 v12, 0x124

    .line 492
    .line 493
    move-object v4, v7

    .line 494
    move-object v10, v11

    .line 495
    move-object/from16 v6, v19

    .line 496
    .line 497
    move-object/from16 v3, v20

    .line 498
    .line 499
    move v11, v0

    .line 500
    move-object v7, v1

    .line 501
    move-object/from16 v1, v18

    .line 502
    .line 503
    move-object/from16 v0, p1

    .line 504
    .line 505
    invoke-static/range {v0 .. v12}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 506
    .line 507
    .line 508
    move-object v11, v10

    .line 509
    move/from16 v10, v16

    .line 510
    .line 511
    move-wide/from16 v7, v21

    .line 512
    .line 513
    move-wide/from16 v5, v23

    .line 514
    .line 515
    move-object/from16 v4, v25

    .line 516
    .line 517
    move-object/from16 v9, v26

    .line 518
    .line 519
    :goto_11
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    if-eqz v0, :cond_21

    .line 524
    .line 525
    move-object v1, v0

    .line 526
    new-instance v0, LSb/t1;

    .line 527
    .line 528
    move-object/from16 v2, p1

    .line 529
    .line 530
    move-object v3, v13

    .line 531
    move v11, v14

    .line 532
    move v12, v15

    .line 533
    move-object v13, v1

    .line 534
    move-object/from16 v1, p0

    .line 535
    .line 536
    invoke-direct/range {v0 .. v12}, LSb/t1;-><init>(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZII)V

    .line 537
    .line 538
    .line 539
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 540
    .line 541
    :cond_21
    return-void
.end method
