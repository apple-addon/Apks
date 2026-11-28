.class public final Ls7/G;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls7/G$a;
    }
.end annotation


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;IILUb/a;ZLjava/util/Map;Loi/a;Lz0/n;II)V
    .locals 23

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v5, p4

    .line 4
    .line 5
    move/from16 v9, p9

    .line 6
    .line 7
    move/from16 v10, p10

    .line 8
    .line 9
    const/16 v1, 0x100

    .line 10
    .line 11
    const/16 v3, 0x20

    .line 12
    .line 13
    const-string v4, "rationale"

    .line 14
    .line 15
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v4, "animationType"

    .line 19
    .line 20
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const v4, -0x7c49f3a

    .line 24
    .line 25
    .line 26
    move-object/from16 v6, p8

    .line 27
    .line 28
    invoke-interface {v6, v4}, Lz0/n;->i(I)Lz0/q;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    const/4 v6, 0x1

    .line 33
    and-int/lit8 v7, v10, 0x1

    .line 34
    .line 35
    if-eqz v7, :cond_0

    .line 36
    .line 37
    or-int/lit8 v11, v9, 0x6

    .line 38
    .line 39
    move v12, v11

    .line 40
    move-object/from16 v11, p0

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    and-int/lit8 v11, v9, 0x6

    .line 44
    .line 45
    if-nez v11, :cond_2

    .line 46
    .line 47
    move-object/from16 v11, p0

    .line 48
    .line 49
    invoke-virtual {v4, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v12

    .line 53
    if-eqz v12, :cond_1

    .line 54
    .line 55
    const/4 v12, 0x4

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const/4 v12, 0x2

    .line 58
    :goto_0
    or-int/2addr v12, v9

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    move-object/from16 v11, p0

    .line 61
    .line 62
    move v12, v9

    .line 63
    :goto_1
    and-int/lit8 v13, v9, 0x30

    .line 64
    .line 65
    if-nez v13, :cond_4

    .line 66
    .line 67
    invoke-virtual {v4, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v13

    .line 71
    if-eqz v13, :cond_3

    .line 72
    .line 73
    move v13, v3

    .line 74
    goto :goto_2

    .line 75
    :cond_3
    const/16 v13, 0x10

    .line 76
    .line 77
    :goto_2
    or-int/2addr v12, v13

    .line 78
    :cond_4
    and-int/lit16 v13, v9, 0x180

    .line 79
    .line 80
    if-nez v13, :cond_6

    .line 81
    .line 82
    move/from16 v13, p2

    .line 83
    .line 84
    invoke-virtual {v4, v13}, Lz0/q;->e(I)Z

    .line 85
    .line 86
    .line 87
    move-result v14

    .line 88
    if-eqz v14, :cond_5

    .line 89
    .line 90
    move v14, v1

    .line 91
    goto :goto_3

    .line 92
    :cond_5
    const/16 v14, 0x80

    .line 93
    .line 94
    :goto_3
    or-int/2addr v12, v14

    .line 95
    goto :goto_4

    .line 96
    :cond_6
    move/from16 v13, p2

    .line 97
    .line 98
    :goto_4
    and-int/lit16 v14, v9, 0xc00

    .line 99
    .line 100
    if-nez v14, :cond_8

    .line 101
    .line 102
    move/from16 v14, p3

    .line 103
    .line 104
    invoke-virtual {v4, v14}, Lz0/q;->e(I)Z

    .line 105
    .line 106
    .line 107
    move-result v15

    .line 108
    if-eqz v15, :cond_7

    .line 109
    .line 110
    const/16 v15, 0x800

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_7
    const/16 v15, 0x400

    .line 114
    .line 115
    :goto_5
    or-int/2addr v12, v15

    .line 116
    goto :goto_6

    .line 117
    :cond_8
    move/from16 v14, p3

    .line 118
    .line 119
    :goto_6
    and-int/lit16 v15, v9, 0x6000

    .line 120
    .line 121
    if-nez v15, :cond_a

    .line 122
    .line 123
    invoke-virtual {v4, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v15

    .line 127
    if-eqz v15, :cond_9

    .line 128
    .line 129
    const/16 v15, 0x4000

    .line 130
    .line 131
    goto :goto_7

    .line 132
    :cond_9
    const/16 v15, 0x2000

    .line 133
    .line 134
    :goto_7
    or-int/2addr v12, v15

    .line 135
    :cond_a
    and-int/lit8 v15, v10, 0x20

    .line 136
    .line 137
    const/high16 v16, 0x30000

    .line 138
    .line 139
    if-eqz v15, :cond_b

    .line 140
    .line 141
    or-int v12, v12, v16

    .line 142
    .line 143
    move/from16 v0, p5

    .line 144
    .line 145
    goto :goto_9

    .line 146
    :cond_b
    and-int v16, v9, v16

    .line 147
    .line 148
    move/from16 v0, p5

    .line 149
    .line 150
    if-nez v16, :cond_d

    .line 151
    .line 152
    invoke-virtual {v4, v0}, Lz0/q;->c(Z)Z

    .line 153
    .line 154
    .line 155
    move-result v17

    .line 156
    if-eqz v17, :cond_c

    .line 157
    .line 158
    const/high16 v17, 0x20000

    .line 159
    .line 160
    goto :goto_8

    .line 161
    :cond_c
    const/high16 v17, 0x10000

    .line 162
    .line 163
    :goto_8
    or-int v12, v12, v17

    .line 164
    .line 165
    :cond_d
    :goto_9
    and-int/lit8 v17, v10, 0x40

    .line 166
    .line 167
    const/high16 v18, 0x180000

    .line 168
    .line 169
    if-eqz v17, :cond_e

    .line 170
    .line 171
    or-int v12, v12, v18

    .line 172
    .line 173
    move-object/from16 v8, p6

    .line 174
    .line 175
    goto :goto_b

    .line 176
    :cond_e
    and-int v18, v9, v18

    .line 177
    .line 178
    move-object/from16 v8, p6

    .line 179
    .line 180
    if-nez v18, :cond_10

    .line 181
    .line 182
    invoke-virtual {v4, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v18

    .line 186
    if-eqz v18, :cond_f

    .line 187
    .line 188
    const/high16 v18, 0x100000

    .line 189
    .line 190
    goto :goto_a

    .line 191
    :cond_f
    const/high16 v18, 0x80000

    .line 192
    .line 193
    :goto_a
    or-int v12, v12, v18

    .line 194
    .line 195
    :cond_10
    :goto_b
    const/high16 v18, 0xc00000

    .line 196
    .line 197
    or-int v18, v12, v18

    .line 198
    .line 199
    and-int/2addr v1, v10

    .line 200
    if-eqz v1, :cond_12

    .line 201
    .line 202
    const/high16 v18, 0x6c00000

    .line 203
    .line 204
    or-int v18, v12, v18

    .line 205
    .line 206
    :cond_11
    move-object/from16 v12, p7

    .line 207
    .line 208
    :goto_c
    move/from16 v6, v18

    .line 209
    .line 210
    goto :goto_e

    .line 211
    :cond_12
    const/high16 v12, 0x6000000

    .line 212
    .line 213
    and-int/2addr v12, v9

    .line 214
    if-nez v12, :cond_11

    .line 215
    .line 216
    move-object/from16 v12, p7

    .line 217
    .line 218
    invoke-virtual {v4, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v19

    .line 222
    if-eqz v19, :cond_13

    .line 223
    .line 224
    const/high16 v19, 0x4000000

    .line 225
    .line 226
    goto :goto_d

    .line 227
    :cond_13
    const/high16 v19, 0x2000000

    .line 228
    .line 229
    :goto_d
    or-int v18, v18, v19

    .line 230
    .line 231
    goto :goto_c

    .line 232
    :goto_e
    const v18, 0x2492493

    .line 233
    .line 234
    .line 235
    and-int v3, v6, v18

    .line 236
    .line 237
    const v0, 0x2492492

    .line 238
    .line 239
    .line 240
    if-ne v3, v0, :cond_15

    .line 241
    .line 242
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    if-nez v0, :cond_14

    .line 247
    .line 248
    goto :goto_10

    .line 249
    :cond_14
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 250
    .line 251
    .line 252
    move/from16 v6, p5

    .line 253
    .line 254
    move-object v0, v4

    .line 255
    move-object v7, v8

    .line 256
    move-object v8, v12

    .line 257
    :goto_f
    move-object v1, v11

    .line 258
    goto/16 :goto_1c

    .line 259
    .line 260
    :cond_15
    :goto_10
    if-eqz v7, :cond_16

    .line 261
    .line 262
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 263
    .line 264
    move-object v11, v0

    .line 265
    :cond_16
    if-eqz v15, :cond_17

    .line 266
    .line 267
    const/4 v0, 0x1

    .line 268
    goto :goto_11

    .line 269
    :cond_17
    move/from16 v0, p5

    .line 270
    .line 271
    :goto_11
    if-eqz v17, :cond_18

    .line 272
    .line 273
    sget-object v3, Lbi/y;->a:Lbi/y;

    .line 274
    .line 275
    move-object/from16 v17, v3

    .line 276
    .line 277
    goto :goto_12

    .line 278
    :cond_18
    move-object/from16 v17, v8

    .line 279
    .line 280
    :goto_12
    if-eqz v1, :cond_19

    .line 281
    .line 282
    const/4 v1, 0x0

    .line 283
    goto :goto_13

    .line 284
    :cond_19
    move-object v1, v12

    .line 285
    :goto_13
    const v3, 0x712ebf04

    .line 286
    .line 287
    .line 288
    invoke-virtual {v4, v3}, Lz0/q;->P(I)V

    .line 289
    .line 290
    .line 291
    and-int/lit8 v3, v6, 0x70

    .line 292
    .line 293
    const/16 v8, 0x20

    .line 294
    .line 295
    if-ne v3, v8, :cond_1a

    .line 296
    .line 297
    const/4 v8, 0x1

    .line 298
    goto :goto_14

    .line 299
    :cond_1a
    const/4 v8, 0x0

    .line 300
    :goto_14
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v12

    .line 304
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 305
    .line 306
    const-string v7, " "

    .line 307
    .line 308
    if-nez v8, :cond_1c

    .line 309
    .line 310
    if-ne v12, v15, :cond_1b

    .line 311
    .line 312
    goto :goto_15

    .line 313
    :cond_1b
    move/from16 p5, v0

    .line 314
    .line 315
    goto :goto_18

    .line 316
    :cond_1c
    :goto_15
    new-instance v8, Lz1/c$b;

    .line 317
    .line 318
    invoke-direct {v8}, Lz1/c$b;-><init>()V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 322
    .line 323
    .line 324
    move-result v12

    .line 325
    if-lez v12, :cond_1e

    .line 326
    .line 327
    invoke-interface/range {v17 .. v17}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 328
    .line 329
    .line 330
    move-result-object v12

    .line 331
    invoke-interface {v12}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 332
    .line 333
    .line 334
    move-result-object v12

    .line 335
    :goto_16
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 336
    .line 337
    .line 338
    move-result v18

    .line 339
    if-eqz v18, :cond_1d

    .line 340
    .line 341
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v18

    .line 345
    check-cast v18, Ljava/util/Map$Entry;

    .line 346
    .line 347
    invoke-interface/range {v18 .. v18}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v18

    .line 351
    move/from16 p5, v0

    .line 352
    .line 353
    move-object/from16 v0, v18

    .line 354
    .line 355
    check-cast v0, Ljava/lang/String;

    .line 356
    .line 357
    invoke-static {v8, v0}, Lb0/M0;->a(Lz1/c$b;Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v8, v7}, Lz1/c$b;->c(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    move/from16 v0, p5

    .line 364
    .line 365
    goto :goto_16

    .line 366
    :cond_1d
    move/from16 p5, v0

    .line 367
    .line 368
    invoke-virtual {v8, v2}, Lz1/c$b;->c(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    goto :goto_17

    .line 372
    :cond_1e
    move/from16 p5, v0

    .line 373
    .line 374
    :goto_17
    invoke-virtual {v8}, Lz1/c$b;->i()Lz1/c;

    .line 375
    .line 376
    .line 377
    move-result-object v12

    .line 378
    invoke-virtual {v4, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    :goto_18
    check-cast v12, Lz1/c;

    .line 382
    .line 383
    const/4 v0, 0x0

    .line 384
    invoke-virtual {v4, v0}, Lz0/q;->Y(Z)V

    .line 385
    .line 386
    .line 387
    const v0, 0x712ef18b

    .line 388
    .line 389
    .line 390
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 391
    .line 392
    .line 393
    const/16 v8, 0x20

    .line 394
    .line 395
    if-ne v3, v8, :cond_1f

    .line 396
    .line 397
    const/4 v0, 0x1

    .line 398
    goto :goto_19

    .line 399
    :cond_1f
    const/4 v0, 0x0

    .line 400
    :goto_19
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    if-nez v0, :cond_20

    .line 405
    .line 406
    if-ne v3, v15, :cond_22

    .line 407
    .line 408
    :cond_20
    new-instance v0, Ljava/lang/StringBuilder;

    .line 409
    .line 410
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 414
    .line 415
    .line 416
    move-result v3

    .line 417
    if-lez v3, :cond_21

    .line 418
    .line 419
    invoke-interface/range {v17 .. v17}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 420
    .line 421
    .line 422
    move-result-object v3

    .line 423
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 424
    .line 425
    .line 426
    move-result-object v3

    .line 427
    :goto_1a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 428
    .line 429
    .line 430
    move-result v8

    .line 431
    if-eqz v8, :cond_21

    .line 432
    .line 433
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v8

    .line 437
    check-cast v8, Ljava/util/Map$Entry;

    .line 438
    .line 439
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v8

    .line 443
    check-cast v8, Ljava/lang/String;

    .line 444
    .line 445
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 446
    .line 447
    .line 448
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    goto :goto_1a

    .line 452
    :cond_21
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 453
    .line 454
    .line 455
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v3

    .line 459
    invoke-virtual {v4, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    :cond_22
    check-cast v3, Ljava/lang/String;

    .line 463
    .line 464
    const/4 v0, 0x0

    .line 465
    invoke-virtual {v4, v0}, Lz0/q;->Y(Z)V

    .line 466
    .line 467
    .line 468
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 469
    .line 470
    .line 471
    sget-object v0, Ls7/G$a;->a:[I

    .line 472
    .line 473
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 474
    .line 475
    .line 476
    move-result v7

    .line 477
    aget v0, v0, v7

    .line 478
    .line 479
    const/4 v7, 0x1

    .line 480
    if-eq v0, v7, :cond_26

    .line 481
    .line 482
    const/4 v7, 0x2

    .line 483
    if-eq v0, v7, :cond_25

    .line 484
    .line 485
    const/4 v7, 0x3

    .line 486
    if-ne v0, v7, :cond_24

    .line 487
    .line 488
    const v0, -0x4b3cd8e6

    .line 489
    .line 490
    .line 491
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 492
    .line 493
    .line 494
    and-int/lit16 v0, v6, 0x38e

    .line 495
    .line 496
    const/high16 v3, 0x70000

    .line 497
    .line 498
    shl-int/lit8 v8, v6, 0x6

    .line 499
    .line 500
    and-int/2addr v3, v8

    .line 501
    or-int/2addr v0, v3

    .line 502
    const/high16 v3, 0x1c00000

    .line 503
    .line 504
    shl-int/2addr v6, v7

    .line 505
    and-int/2addr v3, v6

    .line 506
    or-int v21, v0, v3

    .line 507
    .line 508
    const-wide/16 v15, 0x0

    .line 509
    .line 510
    const/16 v18, 0x0

    .line 511
    .line 512
    const/4 v14, 0x0

    .line 513
    const/16 v22, 0x58

    .line 514
    .line 515
    move-object/from16 v20, v4

    .line 516
    .line 517
    move-object/from16 v19, v17

    .line 518
    .line 519
    move/from16 v17, p3

    .line 520
    .line 521
    invoke-static/range {v11 .. v22}, LUb/p;->e(LO0/i;Lz1/c;ILz1/X;JIILjava/util/Map;Lz0/n;II)V

    .line 522
    .line 523
    .line 524
    move-object/from16 v17, v19

    .line 525
    .line 526
    move-object/from16 v0, v20

    .line 527
    .line 528
    if-eqz v1, :cond_23

    .line 529
    .line 530
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 534
    .line 535
    :cond_23
    const/4 v4, 0x0

    .line 536
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 537
    .line 538
    .line 539
    move/from16 v15, p5

    .line 540
    .line 541
    goto :goto_1b

    .line 542
    :cond_24
    move-object v0, v4

    .line 543
    const/4 v4, 0x0

    .line 544
    const v1, 0x712f294f

    .line 545
    .line 546
    .line 547
    invoke-static {v1, v0, v4}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    throw v0

    .line 552
    :cond_25
    move-object v0, v4

    .line 553
    const/4 v4, 0x0

    .line 554
    const v7, -0x4b440da4

    .line 555
    .line 556
    .line 557
    invoke-virtual {v0, v7}, Lz0/q;->P(I)V

    .line 558
    .line 559
    .line 560
    const v7, 0xfff1f8e

    .line 561
    .line 562
    .line 563
    and-int v20, v6, v7

    .line 564
    .line 565
    const/4 v15, 0x0

    .line 566
    move/from16 v13, p2

    .line 567
    .line 568
    move/from16 v14, p3

    .line 569
    .line 570
    move/from16 v16, p5

    .line 571
    .line 572
    move-object/from16 v19, v0

    .line 573
    .line 574
    move-object/from16 v18, v1

    .line 575
    .line 576
    move-object v12, v3

    .line 577
    invoke-static/range {v11 .. v20}, LUb/p;->b(LO0/i;Ljava/lang/String;IIFZLjava/util/Map;Loi/a;Lz0/n;I)V

    .line 578
    .line 579
    .line 580
    move/from16 v15, v16

    .line 581
    .line 582
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 583
    .line 584
    .line 585
    goto :goto_1b

    .line 586
    :cond_26
    move/from16 v15, p5

    .line 587
    .line 588
    move-object v0, v4

    .line 589
    const v3, -0x4b498028

    .line 590
    .line 591
    .line 592
    invoke-virtual {v0, v3}, Lz0/q;->P(I)V

    .line 593
    .line 594
    .line 595
    and-int/lit16 v3, v6, 0x1f8e

    .line 596
    .line 597
    const/16 v16, 0x3

    .line 598
    .line 599
    shr-int/lit8 v4, v6, 0x3

    .line 600
    .line 601
    const v7, 0xe000

    .line 602
    .line 603
    .line 604
    and-int/2addr v4, v7

    .line 605
    or-int/2addr v3, v4

    .line 606
    const/high16 v4, 0x380000

    .line 607
    .line 608
    and-int/2addr v4, v6

    .line 609
    or-int v19, v3, v4

    .line 610
    .line 611
    const/16 v16, 0x0

    .line 612
    .line 613
    move/from16 v13, p2

    .line 614
    .line 615
    move/from16 v14, p3

    .line 616
    .line 617
    move-object/from16 v18, v0

    .line 618
    .line 619
    invoke-static/range {v11 .. v19}, LUb/p;->c(LO0/i;Lz1/c;IIZLI/M;Ljava/util/Map;Lz0/n;I)V

    .line 620
    .line 621
    .line 622
    const/4 v4, 0x0

    .line 623
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 624
    .line 625
    .line 626
    :goto_1b
    move-object v8, v1

    .line 627
    move v6, v15

    .line 628
    move-object/from16 v7, v17

    .line 629
    .line 630
    goto/16 :goto_f

    .line 631
    .line 632
    :goto_1c
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 633
    .line 634
    .line 635
    move-result-object v11

    .line 636
    if-eqz v11, :cond_27

    .line 637
    .line 638
    new-instance v0, Ls7/F;

    .line 639
    .line 640
    move/from16 v3, p2

    .line 641
    .line 642
    move/from16 v4, p3

    .line 643
    .line 644
    invoke-direct/range {v0 .. v10}, Ls7/F;-><init>(LO0/i;Ljava/lang/String;IILUb/a;ZLjava/util/Map;Loi/a;II)V

    .line 645
    .line 646
    .line 647
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 648
    .line 649
    :cond_27
    return-void
.end method

.method public static final b(Lz0/n;)Lb0/L0;
    .locals 11

    .line 1
    const v0, -0x743d1bed

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lbc/g;

    .line 14
    .line 15
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 22
    .line 23
    sget v2, Ls7/I;->a:F

    .line 24
    .line 25
    invoke-static {v1, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const/4 v2, 0x0

    .line 30
    const/high16 v3, 0x3f800000    # 1.0f

    .line 31
    .line 32
    invoke-static {v1, v3, v2}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const-string v2, "modifier"

    .line 37
    .line 38
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const v2, -0x619e03f5

    .line 42
    .line 43
    .line 44
    invoke-interface {p0, v2}, Lz0/n;->P(I)V

    .line 45
    .line 46
    .line 47
    sget-wide v2, LV0/y;->e:J

    .line 48
    .line 49
    new-instance v4, Lb0/L0;

    .line 50
    .line 51
    new-instance v5, Lz1/A;

    .line 52
    .line 53
    iget-object v0, v0, Lz1/X;->a:Lz1/L;

    .line 54
    .line 55
    iget-wide v7, v0, Lz1/L;->b:J

    .line 56
    .line 57
    const/4 v6, 0x4

    .line 58
    move-wide v9, v7

    .line 59
    invoke-direct/range {v5 .. v10}, Lz1/A;-><init>(IJJ)V

    .line 60
    .line 61
    .line 62
    new-instance v0, Ls7/H;

    .line 63
    .line 64
    invoke-direct {v0, v2, v3, v1}, Ls7/H;-><init>(JLO0/i;)V

    .line 65
    .line 66
    .line 67
    const v1, -0x4eee0b62

    .line 68
    .line 69
    .line 70
    const/4 v2, 0x1

    .line 71
    invoke-static {v1, v2, v0, p0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-direct {v4, v5, v0}, Lb0/L0;-><init>(Lz1/A;LH0/h;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {p0}, Lz0/n;->J()V

    .line 79
    .line 80
    .line 81
    invoke-interface {p0}, Lz0/n;->J()V

    .line 82
    .line 83
    .line 84
    return-object v4
.end method
