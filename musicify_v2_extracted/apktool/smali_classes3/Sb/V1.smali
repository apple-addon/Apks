.class public final LSb/V1;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LSb/V1$c;
    }
.end annotation


# direct methods
.method public static final a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSb/O1;Loi/l;Lz0/n;II)V
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LSb/O1;",
            "Loi/l<",
            "-",
            "LSb/P1;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v7, p3

    .line 6
    .line 7
    move-object/from16 v9, p4

    .line 8
    .line 9
    move/from16 v10, p8

    .line 10
    .line 11
    const-string v1, "videoAssetUrl"

    .line 12
    .line 13
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const v1, -0x61bd965d

    .line 17
    .line 18
    .line 19
    move-object/from16 v3, p7

    .line 20
    .line 21
    invoke-interface {v3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 22
    .line 23
    .line 24
    move-result-object v11

    .line 25
    and-int/lit8 v1, v10, 0x6

    .line 26
    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {v11, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    const/4 v1, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v1, 0x2

    .line 38
    :goto_0
    or-int/2addr v1, v10

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v1, v10

    .line 41
    :goto_1
    and-int/lit8 v3, v10, 0x30

    .line 42
    .line 43
    const/16 v13, 0x20

    .line 44
    .line 45
    if-nez v3, :cond_3

    .line 46
    .line 47
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    move v3, v13

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v3, 0x10

    .line 56
    .line 57
    :goto_2
    or-int/2addr v1, v3

    .line 58
    :cond_3
    and-int/lit16 v3, v10, 0x180

    .line 59
    .line 60
    move-object/from16 v6, p2

    .line 61
    .line 62
    if-nez v3, :cond_5

    .line 63
    .line 64
    invoke-virtual {v11, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_4

    .line 69
    .line 70
    const/16 v3, 0x100

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_4
    const/16 v3, 0x80

    .line 74
    .line 75
    :goto_3
    or-int/2addr v1, v3

    .line 76
    :cond_5
    and-int/lit16 v3, v10, 0xc00

    .line 77
    .line 78
    const/16 v4, 0x800

    .line 79
    .line 80
    if-nez v3, :cond_7

    .line 81
    .line 82
    invoke-virtual {v11, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-eqz v3, :cond_6

    .line 87
    .line 88
    move v3, v4

    .line 89
    goto :goto_4

    .line 90
    :cond_6
    const/16 v3, 0x400

    .line 91
    .line 92
    :goto_4
    or-int/2addr v1, v3

    .line 93
    :cond_7
    and-int/lit16 v3, v10, 0x6000

    .line 94
    .line 95
    if-nez v3, :cond_9

    .line 96
    .line 97
    invoke-virtual {v11, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-eqz v3, :cond_8

    .line 102
    .line 103
    const/16 v3, 0x4000

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_8
    const/16 v3, 0x2000

    .line 107
    .line 108
    :goto_5
    or-int/2addr v1, v3

    .line 109
    :cond_9
    and-int/lit8 v3, p9, 0x20

    .line 110
    .line 111
    const/high16 v5, 0x30000

    .line 112
    .line 113
    if-eqz v3, :cond_b

    .line 114
    .line 115
    or-int/2addr v1, v5

    .line 116
    :cond_a
    move-object/from16 v5, p5

    .line 117
    .line 118
    goto :goto_7

    .line 119
    :cond_b
    and-int/2addr v5, v10

    .line 120
    if-nez v5, :cond_a

    .line 121
    .line 122
    move-object/from16 v5, p5

    .line 123
    .line 124
    invoke-virtual {v11, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    if-eqz v8, :cond_c

    .line 129
    .line 130
    const/high16 v8, 0x20000

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_c
    const/high16 v8, 0x10000

    .line 134
    .line 135
    :goto_6
    or-int/2addr v1, v8

    .line 136
    :goto_7
    and-int/lit8 v8, p9, 0x40

    .line 137
    .line 138
    const/high16 v16, 0x180000

    .line 139
    .line 140
    if-eqz v8, :cond_d

    .line 141
    .line 142
    or-int v1, v1, v16

    .line 143
    .line 144
    move-object/from16 v15, p6

    .line 145
    .line 146
    goto :goto_9

    .line 147
    :cond_d
    and-int v17, v10, v16

    .line 148
    .line 149
    move-object/from16 v15, p6

    .line 150
    .line 151
    if-nez v17, :cond_f

    .line 152
    .line 153
    invoke-virtual {v11, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v17

    .line 157
    if-eqz v17, :cond_e

    .line 158
    .line 159
    const/high16 v17, 0x100000

    .line 160
    .line 161
    goto :goto_8

    .line 162
    :cond_e
    const/high16 v17, 0x80000

    .line 163
    .line 164
    :goto_8
    or-int v1, v1, v17

    .line 165
    .line 166
    :cond_f
    :goto_9
    const v17, 0x92493

    .line 167
    .line 168
    .line 169
    and-int v12, v1, v17

    .line 170
    .line 171
    const v14, 0x92492

    .line 172
    .line 173
    .line 174
    if-ne v12, v14, :cond_11

    .line 175
    .line 176
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 177
    .line 178
    .line 179
    move-result v12

    .line 180
    if-nez v12, :cond_10

    .line 181
    .line 182
    goto :goto_a

    .line 183
    :cond_10
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 184
    .line 185
    .line 186
    move-object v6, v5

    .line 187
    move-object v0, v11

    .line 188
    move-object v7, v15

    .line 189
    goto/16 :goto_1c

    .line 190
    .line 191
    :cond_11
    :goto_a
    if-eqz v3, :cond_12

    .line 192
    .line 193
    sget-object v3, LSb/O1;->ExternalSurface:LSb/O1;

    .line 194
    .line 195
    move-object v12, v3

    .line 196
    goto :goto_b

    .line 197
    :cond_12
    move-object v12, v5

    .line 198
    :goto_b
    if-eqz v8, :cond_13

    .line 199
    .line 200
    const/4 v15, 0x0

    .line 201
    :cond_13
    sget-object v5, LRb/n;->j:Lz0/E1;

    .line 202
    .line 203
    invoke-virtual {v11, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    move-object v14, v5

    .line 208
    check-cast v14, LY7/a;

    .line 209
    .line 210
    const v5, 0x4c94a145    # 7.7924904E7f

    .line 211
    .line 212
    .line 213
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 214
    .line 215
    .line 216
    and-int/lit16 v5, v1, 0x1c00

    .line 217
    .line 218
    if-ne v5, v4, :cond_14

    .line 219
    .line 220
    const/16 v18, 0x1

    .line 221
    .line 222
    goto :goto_c

    .line 223
    :cond_14
    const/16 v18, 0x0

    .line 224
    .line 225
    :goto_c
    and-int/lit8 v8, v1, 0x70

    .line 226
    .line 227
    if-ne v8, v13, :cond_15

    .line 228
    .line 229
    const/16 v19, 0x1

    .line 230
    .line 231
    goto :goto_d

    .line 232
    :cond_15
    const/16 v19, 0x0

    .line 233
    .line 234
    :goto_d
    or-int v18, v18, v19

    .line 235
    .line 236
    const/16 v19, 0x0

    .line 237
    .line 238
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 243
    .line 244
    if-nez v18, :cond_17

    .line 245
    .line 246
    if-ne v3, v13, :cond_16

    .line 247
    .line 248
    goto :goto_e

    .line 249
    :cond_16
    move/from16 v20, v5

    .line 250
    .line 251
    goto :goto_f

    .line 252
    :cond_17
    :goto_e
    new-instance v3, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 253
    .line 254
    invoke-direct {v3, v7, v9}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    move/from16 v20, v5

    .line 258
    .line 259
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 260
    .line 261
    .line 262
    move-result-wide v4

    .line 263
    invoke-virtual {v3, v4, v5}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->setComponentPlaceholderAppearTime(J)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v11, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    :goto_f
    move-object v5, v3

    .line 270
    check-cast v5, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 271
    .line 272
    const v3, 0x4c95143c    # 7.816035E7f

    .line 273
    .line 274
    .line 275
    const/4 v4, 0x0

    .line 276
    invoke-static {v3, v11, v4}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    if-ne v3, v13, :cond_18

    .line 281
    .line 282
    invoke-static/range {v19 .. v19}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    invoke-virtual {v11, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    :cond_18
    check-cast v3, Lz0/t0;

    .line 290
    .line 291
    invoke-virtual {v11, v4}, Lz0/q;->Y(Z)V

    .line 292
    .line 293
    .line 294
    sget-object v4, Lq3/c;->a:Lz0/O0;

    .line 295
    .line 296
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v4

    .line 300
    check-cast v4, Landroidx/lifecycle/C;

    .line 301
    .line 302
    invoke-interface {v4}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 303
    .line 304
    .line 305
    move-result-object v4

    .line 306
    invoke-virtual {v4}, Landroidx/lifecycle/u;->c()LQj/l0;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    invoke-static {v4, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 311
    .line 312
    .line 313
    move-result-object v4

    .line 314
    sget-object v2, LRb/n;->n:Lz0/E1;

    .line 315
    .line 316
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    check-cast v2, Loi/a;

    .line 321
    .line 322
    move-object/from16 v19, v3

    .line 323
    .line 324
    const v3, 0x4c9584a7    # 7.8390584E7f

    .line 325
    .line 326
    .line 327
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    move-result v3

    .line 334
    move/from16 v21, v3

    .line 335
    .line 336
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    if-nez v21, :cond_1a

    .line 341
    .line 342
    if-ne v3, v13, :cond_19

    .line 343
    .line 344
    goto :goto_10

    .line 345
    :cond_19
    move-object/from16 v21, v5

    .line 346
    .line 347
    goto :goto_11

    .line 348
    :cond_1a
    :goto_10
    new-instance v3, LRb/F;

    .line 349
    .line 350
    move-object/from16 v21, v5

    .line 351
    .line 352
    const/4 v5, 0x1

    .line 353
    invoke-direct {v3, v2, v5, v4}, LRb/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    invoke-static {v3}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    invoke-virtual {v11, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    :goto_11
    move-object v5, v3

    .line 364
    check-cast v5, Lz0/D1;

    .line 365
    .line 366
    const/4 v4, 0x0

    .line 367
    invoke-virtual {v11, v4}, Lz0/q;->Y(Z)V

    .line 368
    .line 369
    .line 370
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 371
    .line 372
    const v3, 0x4c95cc05    # 7.8536744E7f

    .line 373
    .line 374
    .line 375
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v11, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v3

    .line 382
    move/from16 p5, v8

    .line 383
    .line 384
    and-int/lit16 v8, v1, 0x380

    .line 385
    .line 386
    const/16 v4, 0x100

    .line 387
    .line 388
    if-ne v8, v4, :cond_1b

    .line 389
    .line 390
    const/4 v4, 0x1

    .line 391
    goto :goto_12

    .line 392
    :cond_1b
    const/4 v4, 0x0

    .line 393
    :goto_12
    or-int/2addr v3, v4

    .line 394
    move/from16 v18, v1

    .line 395
    .line 396
    move/from16 v1, v20

    .line 397
    .line 398
    const/16 v4, 0x800

    .line 399
    .line 400
    if-ne v1, v4, :cond_1c

    .line 401
    .line 402
    const/4 v4, 0x1

    .line 403
    goto :goto_13

    .line 404
    :cond_1c
    const/4 v4, 0x0

    .line 405
    :goto_13
    or-int v1, v3, v4

    .line 406
    .line 407
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v3

    .line 411
    if-nez v1, :cond_1e

    .line 412
    .line 413
    if-ne v3, v13, :cond_1d

    .line 414
    .line 415
    goto :goto_14

    .line 416
    :cond_1d
    move/from16 v22, p5

    .line 417
    .line 418
    move/from16 v24, v8

    .line 419
    .line 420
    move-object/from16 v8, v19

    .line 421
    .line 422
    move-object/from16 v23, v21

    .line 423
    .line 424
    const/4 v1, 0x0

    .line 425
    goto :goto_15

    .line 426
    :cond_1e
    :goto_14
    new-instance v3, LSb/V1$a;

    .line 427
    .line 428
    move v1, v8

    .line 429
    const/4 v8, 0x0

    .line 430
    move/from16 v22, p5

    .line 431
    .line 432
    move/from16 v24, v1

    .line 433
    .line 434
    move-object/from16 v4, v19

    .line 435
    .line 436
    move-object/from16 v23, v21

    .line 437
    .line 438
    const/4 v1, 0x0

    .line 439
    invoke-direct/range {v3 .. v8}, LSb/V1$a;-><init>(Lz0/t0;Lz0/D1;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 440
    .line 441
    .line 442
    move-object v8, v4

    .line 443
    invoke-virtual {v11, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 444
    .line 445
    .line 446
    :goto_15
    check-cast v3, Loi/p;

    .line 447
    .line 448
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 449
    .line 450
    .line 451
    invoke-static {v2, v3, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 452
    .line 453
    .line 454
    sget-object v2, LSb/V1$c;->a:[I

    .line 455
    .line 456
    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    .line 457
    .line 458
    .line 459
    move-result v3

    .line 460
    aget v2, v2, v3

    .line 461
    .line 462
    const/4 v3, 0x1

    .line 463
    if-eq v2, v3, :cond_27

    .line 464
    .line 465
    const/4 v4, 0x2

    .line 466
    if-ne v2, v4, :cond_26

    .line 467
    .line 468
    const v2, 0x46363649

    .line 469
    .line 470
    .line 471
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 472
    .line 473
    .line 474
    const v2, 0x4c96628d    # 7.884503E7f

    .line 475
    .line 476
    .line 477
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v2

    .line 484
    if-ne v2, v13, :cond_20

    .line 485
    .line 486
    sget-object v2, LY7/e;->a:LY7/e;

    .line 487
    .line 488
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 489
    .line 490
    .line 491
    sget-object v2, LY7/e;->b:Lw2/c;

    .line 492
    .line 493
    invoke-virtual {v2}, Lw2/c;->a()Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v2

    .line 497
    check-cast v2, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 498
    .line 499
    if-nez v2, :cond_1f

    .line 500
    .line 501
    new-instance v2, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 502
    .line 503
    invoke-direct {v2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;-><init>()V

    .line 504
    .line 505
    .line 506
    :cond_1f
    invoke-virtual {v11, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 507
    .line 508
    .line 509
    :cond_20
    check-cast v2, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 510
    .line 511
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 512
    .line 513
    .line 514
    const v4, 0x4c9678ca    # 7.889058E7f

    .line 515
    .line 516
    .line 517
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 518
    .line 519
    .line 520
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 521
    .line 522
    .line 523
    move-result v4

    .line 524
    move/from16 v6, v22

    .line 525
    .line 526
    const/16 v5, 0x20

    .line 527
    .line 528
    if-ne v6, v5, :cond_21

    .line 529
    .line 530
    move v5, v3

    .line 531
    goto :goto_16

    .line 532
    :cond_21
    move v5, v1

    .line 533
    :goto_16
    or-int/2addr v4, v5

    .line 534
    invoke-virtual {v11, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 535
    .line 536
    .line 537
    move-result v5

    .line 538
    or-int/2addr v4, v5

    .line 539
    move-object/from16 v5, v23

    .line 540
    .line 541
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 542
    .line 543
    .line 544
    move-result v6

    .line 545
    or-int/2addr v4, v6

    .line 546
    move/from16 v7, v24

    .line 547
    .line 548
    const/16 v6, 0x100

    .line 549
    .line 550
    if-ne v7, v6, :cond_22

    .line 551
    .line 552
    move v6, v3

    .line 553
    goto :goto_17

    .line 554
    :cond_22
    move v6, v1

    .line 555
    :goto_17
    or-int/2addr v4, v6

    .line 556
    const/high16 v6, 0x380000

    .line 557
    .line 558
    and-int v6, v18, v6

    .line 559
    .line 560
    const/high16 v7, 0x100000

    .line 561
    .line 562
    if-ne v6, v7, :cond_23

    .line 563
    .line 564
    goto :goto_18

    .line 565
    :cond_23
    move v3, v1

    .line 566
    :goto_18
    or-int/2addr v3, v4

    .line 567
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    move-result-object v4

    .line 571
    if-nez v3, :cond_24

    .line 572
    .line 573
    if-ne v4, v13, :cond_25

    .line 574
    .line 575
    :cond_24
    move v4, v1

    .line 576
    goto :goto_19

    .line 577
    :cond_25
    move v14, v1

    .line 578
    move-object v7, v15

    .line 579
    goto :goto_1a

    .line 580
    :goto_19
    new-instance v1, LSb/Q1;

    .line 581
    .line 582
    move-object v3, v14

    .line 583
    move v14, v4

    .line 584
    move-object v4, v3

    .line 585
    move-object/from16 v3, p1

    .line 586
    .line 587
    move-object/from16 v6, p2

    .line 588
    .line 589
    move-object v7, v15

    .line 590
    invoke-direct/range {v1 .. v8}, LSb/Q1;-><init>(Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;Ljava/lang/String;LY7/a;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Ljava/lang/String;Loi/l;Lz0/t0;)V

    .line 591
    .line 592
    .line 593
    invoke-virtual {v11, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 594
    .line 595
    .line 596
    move-object v4, v1

    .line 597
    :goto_1a
    check-cast v4, Loi/l;

    .line 598
    .line 599
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 600
    .line 601
    .line 602
    and-int/lit8 v1, v18, 0xe

    .line 603
    .line 604
    invoke-static {v0, v14, v4, v11, v1}, LK/s;->a(LO0/i;ZLoi/l;Lz0/n;I)V

    .line 605
    .line 606
    .line 607
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 608
    .line 609
    .line 610
    move-object v5, v7

    .line 611
    move-object v7, v11

    .line 612
    goto :goto_1b

    .line 613
    :cond_26
    move v14, v1

    .line 614
    const v0, 0x4c960fbe    # 7.867544E7f

    .line 615
    .line 616
    .line 617
    invoke-static {v0, v11, v14}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 618
    .line 619
    .line 620
    move-result-object v0

    .line 621
    throw v0

    .line 622
    :cond_27
    move-object v3, v14

    .line 623
    move-object v7, v15

    .line 624
    move-object/from16 v5, v23

    .line 625
    .line 626
    move v14, v1

    .line 627
    const v1, 0x462bff25

    .line 628
    .line 629
    .line 630
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    .line 631
    .line 632
    .line 633
    const v1, 0x4c965244    # 7.881168E7f

    .line 634
    .line 635
    .line 636
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    .line 637
    .line 638
    .line 639
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v1

    .line 643
    if-ne v1, v13, :cond_28

    .line 644
    .line 645
    new-instance v1, LD1/g;

    .line 646
    .line 647
    const/4 v2, 0x3

    .line 648
    invoke-direct {v1, v8, v2}, LD1/g;-><init>(Ljava/lang/Object;I)V

    .line 649
    .line 650
    .line 651
    invoke-virtual {v11, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 652
    .line 653
    .line 654
    :cond_28
    move-object v6, v1

    .line 655
    check-cast v6, Loi/l;

    .line 656
    .line 657
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 658
    .line 659
    .line 660
    and-int/lit8 v1, v18, 0xe

    .line 661
    .line 662
    or-int v1, v1, v16

    .line 663
    .line 664
    shr-int/lit8 v2, v18, 0x3

    .line 665
    .line 666
    and-int/lit8 v4, v2, 0x70

    .line 667
    .line 668
    or-int/2addr v1, v4

    .line 669
    shl-int/lit8 v4, v18, 0x9

    .line 670
    .line 671
    const v8, 0xe000

    .line 672
    .line 673
    .line 674
    and-int/2addr v4, v8

    .line 675
    or-int/2addr v1, v4

    .line 676
    const/high16 v4, 0x70000

    .line 677
    .line 678
    and-int/2addr v2, v4

    .line 679
    or-int v8, v1, v2

    .line 680
    .line 681
    move-object/from16 v4, p1

    .line 682
    .line 683
    move-object/from16 v1, p2

    .line 684
    .line 685
    move-object v2, v5

    .line 686
    move-object v5, v7

    .line 687
    move-object v7, v11

    .line 688
    invoke-static/range {v0 .. v8}, LSb/V1;->b(LO0/i;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;LY7/a;Ljava/lang/String;Loi/l;Loi/l;Lz0/n;I)V

    .line 689
    .line 690
    .line 691
    invoke-virtual {v7, v14}, Lz0/q;->Y(Z)V

    .line 692
    .line 693
    .line 694
    :goto_1b
    move-object v0, v7

    .line 695
    move-object v6, v12

    .line 696
    move-object v7, v5

    .line 697
    :goto_1c
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 698
    .line 699
    .line 700
    move-result-object v11

    .line 701
    if-eqz v11, :cond_29

    .line 702
    .line 703
    new-instance v0, LSb/R1;

    .line 704
    .line 705
    move-object/from16 v1, p0

    .line 706
    .line 707
    move-object/from16 v2, p1

    .line 708
    .line 709
    move-object/from16 v3, p2

    .line 710
    .line 711
    move-object/from16 v4, p3

    .line 712
    .line 713
    move-object v5, v9

    .line 714
    move v8, v10

    .line 715
    move/from16 v9, p9

    .line 716
    .line 717
    invoke-direct/range {v0 .. v9}, LSb/R1;-><init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSb/O1;Loi/l;II)V

    .line 718
    .line 719
    .line 720
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 721
    .line 722
    :cond_29
    return-void
.end method

.method public static final b(LO0/i;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;LY7/a;Ljava/lang/String;Loi/l;Loi/l;Lz0/n;I)V
    .locals 18

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v7, p5

    .line 8
    .line 9
    move-object/from16 v8, p6

    .line 10
    .line 11
    move/from16 v9, p8

    .line 12
    .line 13
    const v0, 0x6b9912a5

    .line 14
    .line 15
    .line 16
    move-object/from16 v1, p7

    .line 17
    .line 18
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 19
    .line 20
    .line 21
    move-result-object v15

    .line 22
    and-int/lit8 v0, v9, 0x6

    .line 23
    .line 24
    move-object/from16 v11, p0

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v15, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const/4 v0, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x2

    .line 37
    :goto_0
    or-int/2addr v0, v9

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v0, v9

    .line 40
    :goto_1
    and-int/lit8 v1, v9, 0x30

    .line 41
    .line 42
    move-object/from16 v5, p1

    .line 43
    .line 44
    if-nez v1, :cond_3

    .line 45
    .line 46
    invoke-virtual {v15, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    const/16 v1, 0x20

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v1, 0x10

    .line 56
    .line 57
    :goto_2
    or-int/2addr v0, v1

    .line 58
    :cond_3
    and-int/lit16 v1, v9, 0x180

    .line 59
    .line 60
    if-nez v1, :cond_5

    .line 61
    .line 62
    invoke-virtual {v15, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_4

    .line 67
    .line 68
    const/16 v1, 0x100

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/16 v1, 0x80

    .line 72
    .line 73
    :goto_3
    or-int/2addr v0, v1

    .line 74
    :cond_5
    and-int/lit16 v1, v9, 0xc00

    .line 75
    .line 76
    if-nez v1, :cond_8

    .line 77
    .line 78
    and-int/lit16 v1, v9, 0x1000

    .line 79
    .line 80
    if-nez v1, :cond_6

    .line 81
    .line 82
    invoke-virtual {v15, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    goto :goto_4

    .line 87
    :cond_6
    invoke-virtual {v15, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    :goto_4
    if-eqz v1, :cond_7

    .line 92
    .line 93
    const/16 v1, 0x800

    .line 94
    .line 95
    goto :goto_5

    .line 96
    :cond_7
    const/16 v1, 0x400

    .line 97
    .line 98
    :goto_5
    or-int/2addr v0, v1

    .line 99
    :cond_8
    and-int/lit16 v1, v9, 0x6000

    .line 100
    .line 101
    if-nez v1, :cond_a

    .line 102
    .line 103
    invoke-virtual {v15, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_9

    .line 108
    .line 109
    const/16 v1, 0x4000

    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_9
    const/16 v1, 0x2000

    .line 113
    .line 114
    :goto_6
    or-int/2addr v0, v1

    .line 115
    :cond_a
    const/high16 v1, 0x30000

    .line 116
    .line 117
    and-int/2addr v1, v9

    .line 118
    if-nez v1, :cond_c

    .line 119
    .line 120
    invoke-virtual {v15, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-eqz v1, :cond_b

    .line 125
    .line 126
    const/high16 v1, 0x20000

    .line 127
    .line 128
    goto :goto_7

    .line 129
    :cond_b
    const/high16 v1, 0x10000

    .line 130
    .line 131
    :goto_7
    or-int/2addr v0, v1

    .line 132
    :cond_c
    const/high16 v1, 0x180000

    .line 133
    .line 134
    and-int/2addr v1, v9

    .line 135
    const/high16 v12, 0x100000

    .line 136
    .line 137
    if-nez v1, :cond_e

    .line 138
    .line 139
    invoke-virtual {v15, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-eqz v1, :cond_d

    .line 144
    .line 145
    move v1, v12

    .line 146
    goto :goto_8

    .line 147
    :cond_d
    const/high16 v1, 0x80000

    .line 148
    .line 149
    :goto_8
    or-int/2addr v0, v1

    .line 150
    :cond_e
    move v13, v0

    .line 151
    const v0, 0x92493

    .line 152
    .line 153
    .line 154
    and-int/2addr v0, v13

    .line 155
    const v1, 0x92492

    .line 156
    .line 157
    .line 158
    if-ne v0, v1, :cond_10

    .line 159
    .line 160
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-nez v0, :cond_f

    .line 165
    .line 166
    goto :goto_9

    .line 167
    :cond_f
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 168
    .line 169
    .line 170
    goto/16 :goto_e

    .line 171
    .line 172
    :cond_10
    :goto_9
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 173
    .line 174
    const v0, 0x6e39dd8f

    .line 175
    .line 176
    .line 177
    invoke-virtual {v15, v0, v2}, Lz0/q;->F(ILjava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    const v0, 0x6e39d967

    .line 181
    .line 182
    .line 183
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    if-ne v0, v14, :cond_12

    .line 191
    .line 192
    sget-object v0, LY7/e;->a:LY7/e;

    .line 193
    .line 194
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 195
    .line 196
    .line 197
    sget-object v0, LY7/e;->b:Lw2/c;

    .line 198
    .line 199
    invoke-virtual {v0}, Lw2/c;->a()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    check-cast v0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 204
    .line 205
    if-nez v0, :cond_11

    .line 206
    .line 207
    new-instance v0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 208
    .line 209
    invoke-direct {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;-><init>()V

    .line 210
    .line 211
    .line 212
    :cond_11
    invoke-virtual {v15, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    :cond_12
    move-object v1, v0

    .line 216
    check-cast v1, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 217
    .line 218
    const/4 v0, 0x0

    .line 219
    const v6, 0x6e39e23e

    .line 220
    .line 221
    .line 222
    invoke-static {v6, v15, v0}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v6

    .line 226
    if-ne v6, v14, :cond_13

    .line 227
    .line 228
    move/from16 v16, v0

    .line 229
    .line 230
    new-instance v0, LRb/q;

    .line 231
    .line 232
    new-instance v6, LF7/m;

    .line 233
    .line 234
    const/4 v10, 0x2

    .line 235
    invoke-direct {v6, v7, v10}, LF7/m;-><init>(Ljava/lang/Object;I)V

    .line 236
    .line 237
    .line 238
    move-object v10, v4

    .line 239
    move-object v4, v3

    .line 240
    move-object v3, v10

    .line 241
    move/from16 v10, v16

    .line 242
    .line 243
    invoke-direct/range {v0 .. v6}, LRb/q;-><init>(Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;Ljava/lang/String;LY7/a;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Ljava/lang/String;Loi/a;)V

    .line 244
    .line 245
    .line 246
    move-object v3, v4

    .line 247
    invoke-virtual {v15, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    move-object v6, v0

    .line 251
    goto :goto_a

    .line 252
    :cond_13
    move v10, v0

    .line 253
    :goto_a
    check-cast v6, LRb/q;

    .line 254
    .line 255
    invoke-virtual {v15, v10}, Lz0/q;->Y(Z)V

    .line 256
    .line 257
    .line 258
    const v0, 0x6e3a1811

    .line 259
    .line 260
    .line 261
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v15, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    const/high16 v1, 0x380000

    .line 269
    .line 270
    and-int/2addr v1, v13

    .line 271
    const/4 v2, 0x1

    .line 272
    if-ne v1, v12, :cond_14

    .line 273
    .line 274
    move v4, v2

    .line 275
    goto :goto_b

    .line 276
    :cond_14
    move v4, v10

    .line 277
    :goto_b
    or-int/2addr v0, v4

    .line 278
    invoke-virtual {v15, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v4

    .line 282
    or-int/2addr v0, v4

    .line 283
    const/high16 v4, 0x70000

    .line 284
    .line 285
    and-int/2addr v4, v13

    .line 286
    const/high16 v5, 0x20000

    .line 287
    .line 288
    if-ne v4, v5, :cond_15

    .line 289
    .line 290
    move v4, v2

    .line 291
    goto :goto_c

    .line 292
    :cond_15
    move v4, v10

    .line 293
    :goto_c
    or-int/2addr v0, v4

    .line 294
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    if-nez v0, :cond_16

    .line 299
    .line 300
    if-ne v4, v14, :cond_17

    .line 301
    .line 302
    :cond_16
    new-instance v4, LSb/S1;

    .line 303
    .line 304
    invoke-direct {v4, v6, v8, v3, v7}, LSb/S1;-><init>(LRb/q;Loi/l;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Loi/l;)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v15, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    :cond_17
    check-cast v4, Loi/l;

    .line 311
    .line 312
    invoke-virtual {v15, v10}, Lz0/q;->Y(Z)V

    .line 313
    .line 314
    .line 315
    const v0, 0x6e3afdba

    .line 316
    .line 317
    .line 318
    invoke-virtual {v15, v0}, Lz0/q;->P(I)V

    .line 319
    .line 320
    .line 321
    if-ne v1, v12, :cond_18

    .line 322
    .line 323
    move v0, v2

    .line 324
    goto :goto_d

    .line 325
    :cond_18
    move v0, v10

    .line 326
    :goto_d
    invoke-virtual {v15, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v1

    .line 330
    or-int/2addr v0, v1

    .line 331
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    if-nez v0, :cond_19

    .line 336
    .line 337
    if-ne v1, v14, :cond_1a

    .line 338
    .line 339
    :cond_19
    new-instance v1, LO/X0;

    .line 340
    .line 341
    const/4 v0, 0x1

    .line 342
    invoke-direct {v1, v8, v0, v6}, LO/X0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v15, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    :cond_1a
    check-cast v1, Loi/l;

    .line 349
    .line 350
    invoke-virtual {v15, v10}, Lz0/q;->Y(Z)V

    .line 351
    .line 352
    .line 353
    shl-int/lit8 v0, v13, 0x3

    .line 354
    .line 355
    and-int/lit8 v16, v0, 0x70

    .line 356
    .line 357
    const/4 v12, 0x0

    .line 358
    const/4 v14, 0x0

    .line 359
    const/16 v17, 0x14

    .line 360
    .line 361
    move-object v13, v1

    .line 362
    move v0, v10

    .line 363
    move-object v10, v4

    .line 364
    invoke-static/range {v10 .. v17}, LR1/e;->a(Loi/l;LO0/i;Loi/l;Loi/l;Loi/l;Lz0/n;II)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 368
    .line 369
    .line 370
    :goto_e
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 371
    .line 372
    .line 373
    move-result-object v10

    .line 374
    if-eqz v10, :cond_1b

    .line 375
    .line 376
    new-instance v0, LSb/T1;

    .line 377
    .line 378
    move-object/from16 v1, p0

    .line 379
    .line 380
    move-object/from16 v2, p1

    .line 381
    .line 382
    move-object/from16 v4, p3

    .line 383
    .line 384
    move-object/from16 v5, p4

    .line 385
    .line 386
    move-object v6, v7

    .line 387
    move-object v7, v8

    .line 388
    move v8, v9

    .line 389
    invoke-direct/range {v0 .. v8}, LSb/T1;-><init>(LO0/i;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;LY7/a;Ljava/lang/String;Loi/l;Loi/l;I)V

    .line 390
    .line 391
    .line 392
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 393
    .line 394
    :cond_1b
    return-void
.end method
