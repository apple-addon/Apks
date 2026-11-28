.class public final Lk8/M0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;ZLjava/util/Set;Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;Lz0/n;I)V
    .locals 31
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;",
            "Lkotlin/Unit;",
            ">;[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v5, p3

    .line 6
    .line 7
    move-object/from16 v4, p4

    .line 8
    .line 9
    move-object/from16 v0, p5

    .line 10
    .line 11
    move-object/from16 v6, p6

    .line 12
    .line 13
    move/from16 v10, p8

    .line 14
    .line 15
    const/4 v7, 0x3

    .line 16
    const-string v8, "filterLabel"

    .line 17
    .line 18
    invoke-static {v1, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v8, "genreFilterState"

    .line 22
    .line 23
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v8, "onUpdateSelection"

    .line 27
    .line 28
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v8, "showGenresBottomSheet"

    .line 32
    .line 33
    invoke-static {v0, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v8, "dismissGenresBottomSheet"

    .line 37
    .line 38
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const v8, 0x27699ef5

    .line 42
    .line 43
    .line 44
    move-object/from16 v9, p7

    .line 45
    .line 46
    invoke-interface {v9, v8}, Lz0/n;->i(I)Lz0/q;

    .line 47
    .line 48
    .line 49
    move-result-object v8

    .line 50
    and-int/lit8 v9, v10, 0x6

    .line 51
    .line 52
    if-nez v9, :cond_1

    .line 53
    .line 54
    invoke-virtual {v8, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v9

    .line 58
    if-eqz v9, :cond_0

    .line 59
    .line 60
    const/4 v9, 0x4

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const/4 v9, 0x2

    .line 63
    :goto_0
    or-int/2addr v9, v10

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move v9, v10

    .line 66
    :goto_1
    and-int/lit8 v11, v10, 0x30

    .line 67
    .line 68
    if-nez v11, :cond_3

    .line 69
    .line 70
    move/from16 v11, p1

    .line 71
    .line 72
    invoke-virtual {v8, v11}, Lz0/q;->c(Z)Z

    .line 73
    .line 74
    .line 75
    move-result v12

    .line 76
    if-eqz v12, :cond_2

    .line 77
    .line 78
    const/16 v12, 0x20

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_2
    const/16 v12, 0x10

    .line 82
    .line 83
    :goto_2
    or-int/2addr v9, v12

    .line 84
    goto :goto_3

    .line 85
    :cond_3
    move/from16 v11, p1

    .line 86
    .line 87
    :goto_3
    and-int/lit16 v12, v10, 0x180

    .line 88
    .line 89
    if-nez v12, :cond_5

    .line 90
    .line 91
    invoke-virtual {v8, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v12

    .line 95
    if-eqz v12, :cond_4

    .line 96
    .line 97
    const/16 v12, 0x100

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_4
    const/16 v12, 0x80

    .line 101
    .line 102
    :goto_4
    or-int/2addr v9, v12

    .line 103
    :cond_5
    and-int/lit16 v12, v10, 0xc00

    .line 104
    .line 105
    if-nez v12, :cond_7

    .line 106
    .line 107
    invoke-virtual {v8, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v12

    .line 111
    if-eqz v12, :cond_6

    .line 112
    .line 113
    const/16 v12, 0x800

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_6
    const/16 v12, 0x400

    .line 117
    .line 118
    :goto_5
    or-int/2addr v9, v12

    .line 119
    :cond_7
    and-int/lit16 v12, v10, 0x6000

    .line 120
    .line 121
    if-nez v12, :cond_9

    .line 122
    .line 123
    invoke-virtual {v8, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v12

    .line 127
    if-eqz v12, :cond_8

    .line 128
    .line 129
    const/16 v12, 0x4000

    .line 130
    .line 131
    goto :goto_6

    .line 132
    :cond_8
    const/16 v12, 0x2000

    .line 133
    .line 134
    :goto_6
    or-int/2addr v9, v12

    .line 135
    :cond_9
    const/high16 v12, 0x30000

    .line 136
    .line 137
    and-int/2addr v12, v10

    .line 138
    if-nez v12, :cond_b

    .line 139
    .line 140
    invoke-virtual {v8, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v12

    .line 144
    if-eqz v12, :cond_a

    .line 145
    .line 146
    const/high16 v12, 0x20000

    .line 147
    .line 148
    goto :goto_7

    .line 149
    :cond_a
    const/high16 v12, 0x10000

    .line 150
    .line 151
    :goto_7
    or-int/2addr v9, v12

    .line 152
    :cond_b
    const/high16 v12, 0x180000

    .line 153
    .line 154
    and-int/2addr v12, v10

    .line 155
    if-nez v12, :cond_d

    .line 156
    .line 157
    invoke-virtual {v8, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v12

    .line 161
    if-eqz v12, :cond_c

    .line 162
    .line 163
    const/high16 v12, 0x100000

    .line 164
    .line 165
    goto :goto_8

    .line 166
    :cond_c
    const/high16 v12, 0x80000

    .line 167
    .line 168
    :goto_8
    or-int/2addr v9, v12

    .line 169
    :cond_d
    const v12, 0x92493

    .line 170
    .line 171
    .line 172
    and-int/2addr v12, v9

    .line 173
    const v15, 0x92492

    .line 174
    .line 175
    .line 176
    if-ne v12, v15, :cond_f

    .line 177
    .line 178
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 179
    .line 180
    .line 181
    move-result v12

    .line 182
    if-nez v12, :cond_e

    .line 183
    .line 184
    goto :goto_9

    .line 185
    :cond_e
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 186
    .line 187
    .line 188
    goto/16 :goto_c

    .line 189
    .line 190
    :cond_f
    :goto_9
    sget-object v12, LRb/n;->i:Lz0/E1;

    .line 191
    .line 192
    invoke-virtual {v8, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v12

    .line 196
    check-cast v12, LN8/q;

    .line 197
    .line 198
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 199
    .line 200
    const-string v13, "concert_hub_genre_filter_chip"

    .line 201
    .line 202
    invoke-static {v15, v13, v8}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 203
    .line 204
    .line 205
    move-result-object v25

    .line 206
    move-object v13, v3

    .line 207
    check-cast v13, Ljava/util/Collection;

    .line 208
    .line 209
    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    .line 210
    .line 211
    .line 212
    move-result v13

    .line 213
    const/4 v15, 0x1

    .line 214
    xor-int/lit8 v26, v13, 0x1

    .line 215
    .line 216
    sget v13, Lw0/G1;->a:F

    .line 217
    .line 218
    sget-object v13, LRb/n;->d:Lz0/E1;

    .line 219
    .line 220
    invoke-virtual {v8, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v16

    .line 224
    move-object/from16 v14, v16

    .line 225
    .line 226
    check-cast v14, Lbc/a;

    .line 227
    .line 228
    iget-wide v2, v14, Lbc/a;->l:J

    .line 229
    .line 230
    invoke-virtual {v8, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v14

    .line 234
    check-cast v14, Lbc/a;

    .line 235
    .line 236
    move-wide/from16 v19, v2

    .line 237
    .line 238
    iget-wide v2, v14, Lbc/a;->l:J

    .line 239
    .line 240
    invoke-virtual {v8, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v14

    .line 244
    check-cast v14, Lbc/a;

    .line 245
    .line 246
    move-wide/from16 v21, v2

    .line 247
    .line 248
    iget-wide v2, v14, Lbc/a;->J:J

    .line 249
    .line 250
    invoke-virtual {v8, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v14

    .line 254
    check-cast v14, Lbc/a;

    .line 255
    .line 256
    move-wide/from16 v23, v2

    .line 257
    .line 258
    iget-wide v2, v14, Lbc/a;->p:J

    .line 259
    .line 260
    invoke-virtual {v8, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v14

    .line 264
    check-cast v14, Lbc/a;

    .line 265
    .line 266
    move-wide/from16 v27, v2

    .line 267
    .line 268
    iget-wide v2, v14, Lbc/a;->C:J

    .line 269
    .line 270
    invoke-virtual {v8, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v13

    .line 274
    check-cast v13, Lbc/a;

    .line 275
    .line 276
    iget-wide v13, v13, Lbc/a;->z:J

    .line 277
    .line 278
    move-wide/from16 v17, v23

    .line 279
    .line 280
    const/high16 v16, 0x100000

    .line 281
    .line 282
    const/16 v24, 0x96c

    .line 283
    .line 284
    move-wide/from16 v29, v2

    .line 285
    .line 286
    move v2, v15

    .line 287
    move-wide/from16 v15, v29

    .line 288
    .line 289
    move-object/from16 v23, v8

    .line 290
    .line 291
    move-object v8, v12

    .line 292
    move-wide/from16 v11, v27

    .line 293
    .line 294
    const/high16 v3, 0x20000

    .line 295
    .line 296
    invoke-static/range {v11 .. v24}, Lw0/G1;->a(JJJJJJLz0/n;I)Lw0/V3;

    .line 297
    .line 298
    .line 299
    move-result-object v18

    .line 300
    move-object/from16 v11, v23

    .line 301
    .line 302
    sget-object v12, LRb/n;->f:Lz0/E1;

    .line 303
    .line 304
    invoke-virtual {v11, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v12

    .line 308
    check-cast v12, Lbc/f;

    .line 309
    .line 310
    iget-object v12, v12, Lbc/f;->k:La0/g;

    .line 311
    .line 312
    const v13, 0x2789021b

    .line 313
    .line 314
    .line 315
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 316
    .line 317
    .line 318
    const/high16 v13, 0x70000

    .line 319
    .line 320
    and-int/2addr v13, v9

    .line 321
    const/4 v14, 0x0

    .line 322
    if-ne v13, v3, :cond_10

    .line 323
    .line 324
    move v15, v2

    .line 325
    goto :goto_a

    .line 326
    :cond_10
    move v15, v14

    .line 327
    :goto_a
    invoke-virtual {v11, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v3

    .line 331
    or-int/2addr v3, v15

    .line 332
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v13

    .line 336
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 337
    .line 338
    if-nez v3, :cond_11

    .line 339
    .line 340
    if-ne v13, v15, :cond_12

    .line 341
    .line 342
    :cond_11
    new-instance v13, LRb/F;

    .line 343
    .line 344
    invoke-direct {v13, v0, v7, v8}, LRb/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    :cond_12
    check-cast v13, Loi/a;

    .line 351
    .line 352
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 353
    .line 354
    .line 355
    new-instance v3, Lk8/M0$a;

    .line 356
    .line 357
    invoke-direct {v3, v1}, Lk8/M0$a;-><init>(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    move/from16 v24, v7

    .line 361
    .line 362
    const v7, 0x2ce5562

    .line 363
    .line 364
    .line 365
    invoke-static {v7, v2, v3, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    shl-int/lit8 v7, v9, 0x9

    .line 370
    .line 371
    const v28, 0xe000

    .line 372
    .line 373
    .line 374
    and-int v7, v7, v28

    .line 375
    .line 376
    or-int/lit16 v7, v7, 0x180

    .line 377
    .line 378
    const/16 v19, 0x0

    .line 379
    .line 380
    const/16 v20, 0x0

    .line 381
    .line 382
    const/16 v16, 0x0

    .line 383
    .line 384
    const/16 v23, 0xe60

    .line 385
    .line 386
    move/from16 v22, v7

    .line 387
    .line 388
    move-object/from16 v21, v11

    .line 389
    .line 390
    move-object/from16 v17, v12

    .line 391
    .line 392
    move-object v12, v13

    .line 393
    move-object v7, v15

    .line 394
    move/from16 v11, v26

    .line 395
    .line 396
    move/from16 v15, p1

    .line 397
    .line 398
    move-object v13, v3

    .line 399
    move v3, v14

    .line 400
    move-object/from16 v14, v25

    .line 401
    .line 402
    invoke-static/range {v11 .. v23}, Lw0/l0;->b(ZLoi/a;LH0/h;LO0/i;ZLH0/h;LV0/f0;Lw0/V3;Lw0/Y3;LK/M;Lz0/n;II)V

    .line 403
    .line 404
    .line 405
    move-object/from16 v11, v21

    .line 406
    .line 407
    if-eqz v4, :cond_19

    .line 408
    .line 409
    const v12, 0x27898c4f

    .line 410
    .line 411
    .line 412
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v11, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v12

    .line 419
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v13

    .line 423
    if-nez v12, :cond_13

    .line 424
    .line 425
    if-ne v13, v7, :cond_14

    .line 426
    .line 427
    :cond_13
    new-instance v13, LO4/u;

    .line 428
    .line 429
    const/16 v12, 0x8

    .line 430
    .line 431
    invoke-direct {v13, v8, v12}, LO4/u;-><init>(Ljava/lang/Object;I)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 435
    .line 436
    .line 437
    :cond_14
    check-cast v13, Loi/a;

    .line 438
    .line 439
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 440
    .line 441
    .line 442
    invoke-static {v11}, LRb/I;->a(Lz0/n;)Z

    .line 443
    .line 444
    .line 445
    move-result v12

    .line 446
    if-eqz v12, :cond_18

    .line 447
    .line 448
    const v12, -0x36537790    # -1413390.0f

    .line 449
    .line 450
    .line 451
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 452
    .line 453
    .line 454
    const v12, 0x2789d9ee

    .line 455
    .line 456
    .line 457
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 458
    .line 459
    .line 460
    const/high16 v12, 0x380000

    .line 461
    .line 462
    and-int/2addr v12, v9

    .line 463
    const/high16 v14, 0x100000

    .line 464
    .line 465
    if-ne v12, v14, :cond_15

    .line 466
    .line 467
    move v15, v2

    .line 468
    goto :goto_b

    .line 469
    :cond_15
    move v15, v3

    .line 470
    :goto_b
    invoke-virtual {v11, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 471
    .line 472
    .line 473
    move-result v2

    .line 474
    or-int/2addr v2, v15

    .line 475
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v12

    .line 479
    if-nez v2, :cond_16

    .line 480
    .line 481
    if-ne v12, v7, :cond_17

    .line 482
    .line 483
    :cond_16
    new-instance v12, Lcom/apple/android/music/library/fragments/N;

    .line 484
    .line 485
    const/4 v2, 0x2

    .line 486
    invoke-direct {v12, v6, v2, v13}, Lcom/apple/android/music/library/fragments/N;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 487
    .line 488
    .line 489
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 490
    .line 491
    .line 492
    :cond_17
    move-object v7, v12

    .line 493
    check-cast v7, Loi/a;

    .line 494
    .line 495
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 496
    .line 497
    .line 498
    shr-int/lit8 v2, v9, 0x3

    .line 499
    .line 500
    and-int/lit8 v2, v2, 0x70

    .line 501
    .line 502
    shr-int/lit8 v12, v9, 0x6

    .line 503
    .line 504
    and-int/lit16 v13, v12, 0x380

    .line 505
    .line 506
    or-int/2addr v2, v13

    .line 507
    and-int/lit16 v9, v9, 0x1c00

    .line 508
    .line 509
    or-int/2addr v2, v9

    .line 510
    and-int v9, v12, v28

    .line 511
    .line 512
    or-int/2addr v9, v2

    .line 513
    move-object v2, v8

    .line 514
    move-object v8, v11

    .line 515
    move v11, v3

    .line 516
    move-object/from16 v3, p2

    .line 517
    .line 518
    invoke-static/range {v2 .. v9}, Lk8/M0;->d(LN8/q;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/a;Loi/a;Lz0/n;I)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {v8, v11}, Lz0/q;->Y(Z)V

    .line 522
    .line 523
    .line 524
    goto :goto_c

    .line 525
    :cond_18
    move-object v2, v8

    .line 526
    move-object v8, v11

    .line 527
    move v11, v3

    .line 528
    const v3, -0x364c7b21

    .line 529
    .line 530
    .line 531
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 532
    .line 533
    .line 534
    shr-int/lit8 v3, v9, 0x3

    .line 535
    .line 536
    and-int/lit8 v3, v3, 0x70

    .line 537
    .line 538
    shr-int/lit8 v4, v9, 0x6

    .line 539
    .line 540
    and-int/lit16 v5, v4, 0x380

    .line 541
    .line 542
    or-int/2addr v3, v5

    .line 543
    and-int/lit16 v5, v9, 0x1c00

    .line 544
    .line 545
    or-int/2addr v3, v5

    .line 546
    and-int v4, v4, v28

    .line 547
    .line 548
    or-int v9, v3, v4

    .line 549
    .line 550
    move-object/from16 v3, p2

    .line 551
    .line 552
    move-object/from16 v5, p3

    .line 553
    .line 554
    move-object/from16 v4, p4

    .line 555
    .line 556
    move-object/from16 v6, p6

    .line 557
    .line 558
    move-object v7, v13

    .line 559
    invoke-static/range {v2 .. v9}, Lk8/M0;->b(LN8/q;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/a;Loi/a;Lz0/n;I)V

    .line 560
    .line 561
    .line 562
    invoke-virtual {v8, v11}, Lz0/q;->Y(Z)V

    .line 563
    .line 564
    .line 565
    goto :goto_c

    .line 566
    :cond_19
    move-object v8, v11

    .line 567
    :goto_c
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 568
    .line 569
    .line 570
    move-result-object v9

    .line 571
    if-eqz v9, :cond_1a

    .line 572
    .line 573
    new-instance v0, Lb0/l0;

    .line 574
    .line 575
    move/from16 v2, p1

    .line 576
    .line 577
    move-object/from16 v3, p2

    .line 578
    .line 579
    move-object/from16 v4, p3

    .line 580
    .line 581
    move-object/from16 v5, p4

    .line 582
    .line 583
    move-object/from16 v6, p5

    .line 584
    .line 585
    move-object/from16 v7, p6

    .line 586
    .line 587
    move v8, v10

    .line 588
    invoke-direct/range {v0 .. v8}, Lb0/l0;-><init>(Ljava/lang/String;ZLjava/util/Set;Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;I)V

    .line 589
    .line 590
    .line 591
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 592
    .line 593
    :cond_1a
    return-void
.end method

.method public static final b(LN8/q;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/a;Loi/a;Lz0/n;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN8/q;",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Loi/l<",
            "-",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, -0x7eb0e34b

    .line 2
    .line 3
    .line 4
    invoke-interface {p6, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    and-int/lit8 p6, p7, 0x6

    .line 9
    .line 10
    if-nez p6, :cond_1

    .line 11
    .line 12
    invoke-virtual {v6, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p6

    .line 16
    if-eqz p6, :cond_0

    .line 17
    .line 18
    const/4 p6, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p6, 0x2

    .line 21
    :goto_0
    or-int/2addr p6, p7

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p6, p7

    .line 24
    :goto_1
    and-int/lit8 v0, p7, 0x30

    .line 25
    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    const/16 v0, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v0, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr p6, v0

    .line 40
    :cond_3
    and-int/lit16 v0, p7, 0x180

    .line 41
    .line 42
    if-nez v0, :cond_5

    .line 43
    .line 44
    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    const/16 v0, 0x100

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v0, 0x80

    .line 54
    .line 55
    :goto_3
    or-int/2addr p6, v0

    .line 56
    :cond_5
    and-int/lit16 v0, p7, 0xc00

    .line 57
    .line 58
    if-nez v0, :cond_7

    .line 59
    .line 60
    invoke-virtual {v6, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_6

    .line 65
    .line 66
    const/16 v0, 0x800

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_6
    const/16 v0, 0x400

    .line 70
    .line 71
    :goto_4
    or-int/2addr p6, v0

    .line 72
    :cond_7
    and-int/lit16 v0, p7, 0x6000

    .line 73
    .line 74
    if-nez v0, :cond_9

    .line 75
    .line 76
    invoke-virtual {v6, p4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_8

    .line 81
    .line 82
    const/16 v0, 0x4000

    .line 83
    .line 84
    goto :goto_5

    .line 85
    :cond_8
    const/16 v0, 0x2000

    .line 86
    .line 87
    :goto_5
    or-int/2addr p6, v0

    .line 88
    :cond_9
    const/high16 v0, 0x30000

    .line 89
    .line 90
    and-int/2addr v0, p7

    .line 91
    if-nez v0, :cond_b

    .line 92
    .line 93
    invoke-virtual {v6, p5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_a

    .line 98
    .line 99
    const/high16 v0, 0x20000

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_a
    const/high16 v0, 0x10000

    .line 103
    .line 104
    :goto_6
    or-int/2addr p6, v0

    .line 105
    :cond_b
    const v0, 0x12493

    .line 106
    .line 107
    .line 108
    and-int/2addr v0, p6

    .line 109
    const v1, 0x12492

    .line 110
    .line 111
    .line 112
    if-ne v0, v1, :cond_d

    .line 113
    .line 114
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-nez v0, :cond_c

    .line 119
    .line 120
    goto :goto_7

    .line 121
    :cond_c
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 122
    .line 123
    .line 124
    move-object p6, p5

    .line 125
    move-object p5, p4

    .line 126
    goto :goto_8

    .line 127
    :cond_d
    :goto_7
    new-instance v0, Lk8/M0$b;

    .line 128
    .line 129
    invoke-direct {v0, p0, p1, p3, p2}, Lk8/M0$b;-><init>(LN8/q;Ljava/util/Set;Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 130
    .line 131
    .line 132
    const v1, 0x71b2518c

    .line 133
    .line 134
    .line 135
    const/4 v2, 0x1

    .line 136
    invoke-static {v1, v2, v0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    shr-int/lit8 p6, p6, 0xc

    .line 141
    .line 142
    and-int/lit8 v0, p6, 0xe

    .line 143
    .line 144
    or-int/lit16 v0, v0, 0xc00

    .line 145
    .line 146
    and-int/lit8 p6, p6, 0x70

    .line 147
    .line 148
    or-int v7, v0, p6

    .line 149
    .line 150
    const-wide/16 v3, 0x0

    .line 151
    .line 152
    move-object v1, p4

    .line 153
    move-object v2, p5

    .line 154
    invoke-static/range {v1 .. v7}, LEi/k0;->c(Loi/a;Loi/a;JLH0/h;Lz0/n;I)V

    .line 155
    .line 156
    .line 157
    move-object p5, v1

    .line 158
    move-object p6, v2

    .line 159
    :goto_8
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    if-eqz v0, :cond_e

    .line 164
    .line 165
    move-object p4, p3

    .line 166
    move-object p3, p2

    .line 167
    move-object p2, p1

    .line 168
    move-object p1, p0

    .line 169
    new-instance p0, Lk8/K0;

    .line 170
    .line 171
    invoke-direct/range {p0 .. p7}, Lk8/K0;-><init>(LN8/q;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/a;Loi/a;I)V

    .line 172
    .line 173
    .line 174
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 175
    .line 176
    :cond_e
    return-void
.end method

.method public static final c(LS/A;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;LN8/q;Loi/l;Loi/a;LO1/f;Lz0/n;II)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS/A;",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "LN8/q;",
            "Loi/l<",
            "-",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO1/f;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move-object/from16 v5, p4

    .line 6
    .line 7
    move-object/from16 v6, p5

    .line 8
    .line 9
    move/from16 v8, p8

    .line 10
    .line 11
    const v0, 0x76ad748e

    .line 12
    .line 13
    .line 14
    move-object/from16 v1, p7

    .line 15
    .line 16
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v14

    .line 20
    and-int/lit8 v0, v8, 0x30

    .line 21
    .line 22
    move-object/from16 v2, p1

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v14, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const/16 v0, 0x20

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/16 v0, 0x10

    .line 36
    .line 37
    :goto_0
    or-int/2addr v0, v8

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v0, v8

    .line 40
    :goto_1
    and-int/lit16 v1, v8, 0x180

    .line 41
    .line 42
    if-nez v1, :cond_3

    .line 43
    .line 44
    invoke-virtual {v14, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    const/16 v1, 0x100

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v1, 0x80

    .line 54
    .line 55
    :goto_2
    or-int/2addr v0, v1

    .line 56
    :cond_3
    and-int/lit16 v1, v8, 0xc00

    .line 57
    .line 58
    if-nez v1, :cond_5

    .line 59
    .line 60
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_4

    .line 65
    .line 66
    const/16 v1, 0x800

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v1, 0x400

    .line 70
    .line 71
    :goto_3
    or-int/2addr v0, v1

    .line 72
    :cond_5
    and-int/lit16 v1, v8, 0x6000

    .line 73
    .line 74
    const/16 v7, 0x4000

    .line 75
    .line 76
    if-nez v1, :cond_7

    .line 77
    .line 78
    invoke-virtual {v14, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_6

    .line 83
    .line 84
    move v1, v7

    .line 85
    goto :goto_4

    .line 86
    :cond_6
    const/16 v1, 0x2000

    .line 87
    .line 88
    :goto_4
    or-int/2addr v0, v1

    .line 89
    :cond_7
    const/high16 v1, 0x30000

    .line 90
    .line 91
    and-int/2addr v1, v8

    .line 92
    if-nez v1, :cond_9

    .line 93
    .line 94
    invoke-virtual {v14, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_8

    .line 99
    .line 100
    const/high16 v1, 0x20000

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_8
    const/high16 v1, 0x10000

    .line 104
    .line 105
    :goto_5
    or-int/2addr v0, v1

    .line 106
    :cond_9
    and-int/lit8 v1, p9, 0x20

    .line 107
    .line 108
    const/high16 v10, 0x180000

    .line 109
    .line 110
    if-eqz v1, :cond_b

    .line 111
    .line 112
    or-int/2addr v0, v10

    .line 113
    :cond_a
    move-object/from16 v10, p6

    .line 114
    .line 115
    goto :goto_7

    .line 116
    :cond_b
    and-int/2addr v10, v8

    .line 117
    if-nez v10, :cond_a

    .line 118
    .line 119
    move-object/from16 v10, p6

    .line 120
    .line 121
    invoke-virtual {v14, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v11

    .line 125
    if-eqz v11, :cond_c

    .line 126
    .line 127
    const/high16 v11, 0x100000

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_c
    const/high16 v11, 0x80000

    .line 131
    .line 132
    :goto_6
    or-int/2addr v0, v11

    .line 133
    :goto_7
    const v11, 0x92491

    .line 134
    .line 135
    .line 136
    and-int/2addr v11, v0

    .line 137
    const v12, 0x92490

    .line 138
    .line 139
    .line 140
    if-ne v11, v12, :cond_e

    .line 141
    .line 142
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 143
    .line 144
    .line 145
    move-result v11

    .line 146
    if-nez v11, :cond_d

    .line 147
    .line 148
    goto :goto_8

    .line 149
    :cond_d
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 150
    .line 151
    .line 152
    move-object v7, v10

    .line 153
    goto/16 :goto_c

    .line 154
    .line 155
    :cond_e
    :goto_8
    if-eqz v1, :cond_f

    .line 156
    .line 157
    const/4 v1, 0x0

    .line 158
    move-object v13, v1

    .line 159
    goto :goto_9

    .line 160
    :cond_f
    move-object v13, v10

    .line 161
    :goto_9
    const v1, 0x3c0cf8d2

    .line 162
    .line 163
    .line 164
    invoke-virtual {v14, v1}, Lz0/q;->P(I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 172
    .line 173
    if-ne v1, v10, :cond_10

    .line 174
    .line 175
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-virtual {v14, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    :cond_10
    check-cast v1, Lz0/t0;

    .line 183
    .line 184
    const/4 v11, 0x0

    .line 185
    const v12, 0x3c0d018a

    .line 186
    .line 187
    .line 188
    invoke-static {v12, v14, v11}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v12

    .line 192
    if-ne v12, v10, :cond_11

    .line 193
    .line 194
    new-instance v12, LO/f1;

    .line 195
    .line 196
    const/4 v15, 0x2

    .line 197
    invoke-direct {v12, v1, v15}, LO/f1;-><init>(Lz0/t0;I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v14, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    :cond_11
    check-cast v12, Loi/l;

    .line 204
    .line 205
    invoke-virtual {v14, v11}, Lz0/q;->Y(Z)V

    .line 206
    .line 207
    .line 208
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v15

    .line 212
    check-cast v15, Ljava/util/Set;

    .line 213
    .line 214
    check-cast v15, Ljava/util/Collection;

    .line 215
    .line 216
    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    .line 217
    .line 218
    .line 219
    move-result v15

    .line 220
    const/4 v11, 0x1

    .line 221
    xor-int/2addr v15, v11

    .line 222
    new-instance v9, Lk8/M0$c;

    .line 223
    .line 224
    invoke-direct {v9, v12, v3, v1}, Lk8/M0$c;-><init>(Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;)V

    .line 225
    .line 226
    .line 227
    const v12, 0x3fff57a0

    .line 228
    .line 229
    .line 230
    invoke-static {v12, v11, v9, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 231
    .line 232
    .line 233
    move-result-object v9

    .line 234
    const v12, 0x3c0d3cb9

    .line 235
    .line 236
    .line 237
    invoke-virtual {v14, v12}, Lz0/q;->P(I)V

    .line 238
    .line 239
    .line 240
    const v12, 0xe000

    .line 241
    .line 242
    .line 243
    and-int v11, v0, v12

    .line 244
    .line 245
    if-ne v11, v7, :cond_12

    .line 246
    .line 247
    const/4 v7, 0x1

    .line 248
    goto :goto_a

    .line 249
    :cond_12
    const/4 v7, 0x0

    .line 250
    :goto_a
    const/high16 v11, 0x70000

    .line 251
    .line 252
    and-int/2addr v11, v0

    .line 253
    move/from16 v17, v12

    .line 254
    .line 255
    const/high16 v12, 0x20000

    .line 256
    .line 257
    if-ne v11, v12, :cond_13

    .line 258
    .line 259
    const/16 v16, 0x1

    .line 260
    .line 261
    goto :goto_b

    .line 262
    :cond_13
    const/16 v16, 0x0

    .line 263
    .line 264
    :goto_b
    or-int v7, v7, v16

    .line 265
    .line 266
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v11

    .line 270
    or-int/2addr v7, v11

    .line 271
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v11

    .line 275
    if-nez v7, :cond_14

    .line 276
    .line 277
    if-ne v11, v10, :cond_15

    .line 278
    .line 279
    :cond_14
    new-instance v11, Lk8/L0;

    .line 280
    .line 281
    invoke-direct {v11, v5, v6, v4, v1}, Lk8/L0;-><init>(Loi/l;Loi/a;LN8/q;Lz0/t0;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v14, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    :cond_15
    check-cast v11, Loi/a;

    .line 288
    .line 289
    const/4 v7, 0x0

    .line 290
    invoke-virtual {v14, v7}, Lz0/q;->Y(Z)V

    .line 291
    .line 292
    .line 293
    const v7, 0x3c0d712a

    .line 294
    .line 295
    .line 296
    invoke-virtual {v14, v7}, Lz0/q;->P(I)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v14, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    move-result v7

    .line 303
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v12

    .line 307
    if-nez v7, :cond_16

    .line 308
    .line 309
    if-ne v12, v10, :cond_17

    .line 310
    .line 311
    :cond_16
    new-instance v12, LV/t;

    .line 312
    .line 313
    const/4 v7, 0x1

    .line 314
    invoke-direct {v12, v4, v7, v1}, LV/t;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v14, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    :cond_17
    check-cast v12, Loi/a;

    .line 321
    .line 322
    const/4 v7, 0x0

    .line 323
    invoke-virtual {v14, v7}, Lz0/q;->Y(Z)V

    .line 324
    .line 325
    .line 326
    shr-int/lit8 v0, v0, 0x6

    .line 327
    .line 328
    and-int v0, v0, v17

    .line 329
    .line 330
    or-int/lit8 v0, v0, 0x6

    .line 331
    .line 332
    move-object v10, v11

    .line 333
    move v11, v15

    .line 334
    move v15, v0

    .line 335
    invoke-static/range {v9 .. v15}, Lk8/G0;->a(LH0/h;Loi/a;ZLoi/a;LO1/f;Lz0/n;I)V

    .line 336
    .line 337
    .line 338
    move-object v7, v13

    .line 339
    :goto_c
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 340
    .line 341
    .line 342
    move-result-object v10

    .line 343
    if-eqz v10, :cond_18

    .line 344
    .line 345
    new-instance v0, Lk8/I0;

    .line 346
    .line 347
    move-object/from16 v1, p0

    .line 348
    .line 349
    move/from16 v9, p9

    .line 350
    .line 351
    invoke-direct/range {v0 .. v9}, Lk8/I0;-><init>(LS/A;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;LN8/q;Loi/l;Loi/a;LO1/f;II)V

    .line 352
    .line 353
    .line 354
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 355
    .line 356
    :cond_18
    return-void
.end method

.method public static final d(LN8/q;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/a;Loi/a;Lz0/n;I)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN8/q;",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Loi/l<",
            "-",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v6, p5

    .line 2
    .line 3
    move/from16 v7, p7

    .line 4
    .line 5
    const v0, 0x6a37aa15

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p6

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v12

    .line 14
    and-int/lit8 v0, v7, 0x6

    .line 15
    .line 16
    move-object/from16 v1, p0

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v12, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x2

    .line 29
    :goto_0
    or-int/2addr v0, v7

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v0, v7

    .line 32
    :goto_1
    and-int/lit8 v2, v7, 0x30

    .line 33
    .line 34
    move-object/from16 v14, p1

    .line 35
    .line 36
    if-nez v2, :cond_3

    .line 37
    .line 38
    invoke-virtual {v12, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    const/16 v2, 0x20

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 v2, 0x10

    .line 48
    .line 49
    :goto_2
    or-int/2addr v0, v2

    .line 50
    :cond_3
    and-int/lit16 v2, v7, 0x180

    .line 51
    .line 52
    move-object/from16 v15, p2

    .line 53
    .line 54
    if-nez v2, :cond_5

    .line 55
    .line 56
    invoke-virtual {v12, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_4

    .line 61
    .line 62
    const/16 v2, 0x100

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v2, 0x80

    .line 66
    .line 67
    :goto_3
    or-int/2addr v0, v2

    .line 68
    :cond_5
    and-int/lit16 v2, v7, 0xc00

    .line 69
    .line 70
    move-object/from16 v4, p3

    .line 71
    .line 72
    if-nez v2, :cond_7

    .line 73
    .line 74
    invoke-virtual {v12, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_6

    .line 79
    .line 80
    const/16 v2, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v2, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v0, v2

    .line 86
    :cond_7
    and-int/lit16 v2, v7, 0x6000

    .line 87
    .line 88
    move-object/from16 v5, p4

    .line 89
    .line 90
    if-nez v2, :cond_9

    .line 91
    .line 92
    invoke-virtual {v12, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_8

    .line 97
    .line 98
    const/16 v2, 0x4000

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_8
    const/16 v2, 0x2000

    .line 102
    .line 103
    :goto_5
    or-int/2addr v0, v2

    .line 104
    :cond_9
    const/high16 v2, 0x30000

    .line 105
    .line 106
    and-int/2addr v2, v7

    .line 107
    const/high16 v3, 0x20000

    .line 108
    .line 109
    if-nez v2, :cond_b

    .line 110
    .line 111
    invoke-virtual {v12, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-eqz v2, :cond_a

    .line 116
    .line 117
    move v2, v3

    .line 118
    goto :goto_6

    .line 119
    :cond_a
    const/high16 v2, 0x10000

    .line 120
    .line 121
    :goto_6
    or-int/2addr v0, v2

    .line 122
    :cond_b
    const v2, 0x12493

    .line 123
    .line 124
    .line 125
    and-int/2addr v2, v0

    .line 126
    const v8, 0x12492

    .line 127
    .line 128
    .line 129
    if-ne v2, v8, :cond_d

    .line 130
    .line 131
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-nez v2, :cond_c

    .line 136
    .line 137
    goto :goto_7

    .line 138
    :cond_c
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 139
    .line 140
    .line 141
    goto :goto_9

    .line 142
    :cond_d
    :goto_7
    const v2, -0xb359955

    .line 143
    .line 144
    .line 145
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    .line 146
    .line 147
    .line 148
    const/high16 v2, 0x70000

    .line 149
    .line 150
    and-int/2addr v0, v2

    .line 151
    const/4 v2, 0x0

    .line 152
    const/4 v8, 0x1

    .line 153
    if-ne v0, v3, :cond_e

    .line 154
    .line 155
    move v0, v8

    .line 156
    goto :goto_8

    .line 157
    :cond_e
    move v0, v2

    .line 158
    :goto_8
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    if-nez v0, :cond_f

    .line 163
    .line 164
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 165
    .line 166
    if-ne v3, v0, :cond_10

    .line 167
    .line 168
    :cond_f
    new-instance v3, LF7/n;

    .line 169
    .line 170
    const/16 v0, 0x8

    .line 171
    .line 172
    invoke-direct {v3, v6, v0}, LF7/n;-><init>(Ljava/lang/Object;I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v12, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    :cond_10
    check-cast v3, Loi/a;

    .line 179
    .line 180
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    .line 181
    .line 182
    .line 183
    new-instance v13, Lk8/M0$d;

    .line 184
    .line 185
    move-object/from16 v16, v1

    .line 186
    .line 187
    move-object/from16 v17, v4

    .line 188
    .line 189
    move-object/from16 v18, v5

    .line 190
    .line 191
    invoke-direct/range {v13 .. v18}, Lk8/M0$d;-><init>(Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;LN8/q;Loi/l;Loi/a;)V

    .line 192
    .line 193
    .line 194
    const v0, -0x4ebc0531

    .line 195
    .line 196
    .line 197
    invoke-static {v0, v8, v13, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 198
    .line 199
    .line 200
    move-result-object v11

    .line 201
    const/4 v9, 0x0

    .line 202
    const/4 v10, 0x0

    .line 203
    const/16 v13, 0xc00

    .line 204
    .line 205
    const/4 v14, 0x6

    .line 206
    move-object v8, v3

    .line 207
    invoke-static/range {v8 .. v14}, Lw0/l;->d(Loi/a;LO0/i;LS1/H;LH0/h;Lz0/n;II)V

    .line 208
    .line 209
    .line 210
    :goto_9
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 211
    .line 212
    .line 213
    move-result-object v8

    .line 214
    if-eqz v8, :cond_11

    .line 215
    .line 216
    new-instance v0, Lk8/J0;

    .line 217
    .line 218
    move-object/from16 v1, p0

    .line 219
    .line 220
    move-object/from16 v2, p1

    .line 221
    .line 222
    move-object/from16 v3, p2

    .line 223
    .line 224
    move-object/from16 v4, p3

    .line 225
    .line 226
    move-object/from16 v5, p4

    .line 227
    .line 228
    invoke-direct/range {v0 .. v7}, Lk8/J0;-><init>(LN8/q;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/a;Loi/a;I)V

    .line 229
    .line 230
    .line 231
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 232
    .line 233
    :cond_11
    return-void
.end method
