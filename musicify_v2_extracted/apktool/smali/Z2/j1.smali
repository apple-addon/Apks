.class public final LZ2/j1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(IJLZ2/k1;Loi/p;Lz0/n;)V
    .locals 18

    .line 1
    move-wide/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v5, 0x4

    .line 7
    const/4 v6, 0x2

    .line 8
    const v7, 0x158f9873

    .line 9
    .line 10
    .line 11
    move-object/from16 v8, p5

    .line 12
    .line 13
    invoke-interface {v8, v7}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v9

    .line 17
    invoke-virtual {v9, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v7

    .line 21
    if-eqz v7, :cond_0

    .line 22
    .line 23
    move v7, v5

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v7, v6

    .line 26
    :goto_0
    or-int v7, p0, v7

    .line 27
    .line 28
    invoke-virtual {v9, v2, v3}, Lz0/q;->f(J)Z

    .line 29
    .line 30
    .line 31
    move-result v8

    .line 32
    const/16 v10, 0x20

    .line 33
    .line 34
    if-eqz v8, :cond_1

    .line 35
    .line 36
    move v8, v10

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v8, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v7, v8

    .line 41
    move-object/from16 v8, p4

    .line 42
    .line 43
    invoke-virtual {v9, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v11

    .line 47
    if-eqz v11, :cond_2

    .line 48
    .line 49
    const/16 v11, 0x100

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v11, 0x80

    .line 53
    .line 54
    :goto_2
    or-int/2addr v11, v7

    .line 55
    and-int/lit16 v7, v11, 0x93

    .line 56
    .line 57
    const/16 v12, 0x92

    .line 58
    .line 59
    if-ne v7, v12, :cond_4

    .line 60
    .line 61
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    if-nez v7, :cond_3

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_10

    .line 72
    .line 73
    :cond_4
    :goto_3
    instance-of v7, v4, LZ2/k1$c;

    .line 74
    .line 75
    const/16 v12, 0xa

    .line 76
    .line 77
    if-eqz v7, :cond_5

    .line 78
    .line 79
    new-instance v0, LO1/h;

    .line 80
    .line 81
    invoke-direct {v0, v2, v3}, LO1/h;-><init>(J)V

    .line 82
    .line 83
    .line 84
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Ljava/util/Collection;

    .line 89
    .line 90
    goto/16 :goto_e

    .line 91
    .line 92
    :cond_5
    instance-of v7, v4, LZ2/k1$a;

    .line 93
    .line 94
    const/16 v14, 0x1f

    .line 95
    .line 96
    if-eqz v7, :cond_14

    .line 97
    .line 98
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 99
    .line 100
    const-string v6, "appWidgetMaxWidth"

    .line 101
    .line 102
    const-string v7, "appWidgetMinWidth"

    .line 103
    .line 104
    const-string v15, "appWidgetMaxHeight"

    .line 105
    .line 106
    const/16 v16, 0x1

    .line 107
    .line 108
    const-string v0, "appWidgetMinHeight"

    .line 109
    .line 110
    if-lt v5, v14, :cond_e

    .line 111
    .line 112
    const v5, 0x1161fb4e

    .line 113
    .line 114
    .line 115
    invoke-virtual {v9, v5}, Lz0/q;->P(I)V

    .line 116
    .line 117
    .line 118
    sget-object v5, LZ2/D;->a:Lz0/T;

    .line 119
    .line 120
    invoke-virtual {v9, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    check-cast v5, Landroid/os/Bundle;

    .line 125
    .line 126
    and-int/lit8 v13, v11, 0x70

    .line 127
    .line 128
    if-ne v13, v10, :cond_6

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_6
    move/from16 v16, v1

    .line 132
    .line 133
    :goto_4
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v10

    .line 137
    if-nez v16, :cond_7

    .line 138
    .line 139
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 140
    .line 141
    if-ne v10, v13, :cond_8

    .line 142
    .line 143
    :cond_7
    new-instance v10, LZ2/f1;

    .line 144
    .line 145
    invoke-direct {v10, v2, v3}, LZ2/f1;-><init>(J)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v9, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    :cond_8
    check-cast v10, Loi/a;

    .line 152
    .line 153
    const-string v13, "appWidgetSizes"

    .line 154
    .line 155
    invoke-virtual {v5, v13}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 156
    .line 157
    .line 158
    move-result-object v13

    .line 159
    if-eqz v13, :cond_a

    .line 160
    .line 161
    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    .line 162
    .line 163
    .line 164
    move-result v14

    .line 165
    if-eqz v14, :cond_9

    .line 166
    .line 167
    goto :goto_6

    .line 168
    :cond_9
    new-instance v0, Ljava/util/ArrayList;

    .line 169
    .line 170
    invoke-static {v13, v12}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 171
    .line 172
    .line 173
    move-result v5

    .line 174
    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 175
    .line 176
    .line 177
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 182
    .line 183
    .line 184
    move-result v6

    .line 185
    if-eqz v6, :cond_d

    .line 186
    .line 187
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    check-cast v6, Landroid/util/SizeF;

    .line 192
    .line 193
    invoke-virtual {v6}, Landroid/util/SizeF;->getWidth()F

    .line 194
    .line 195
    .line 196
    move-result v7

    .line 197
    invoke-virtual {v6}, Landroid/util/SizeF;->getHeight()F

    .line 198
    .line 199
    .line 200
    move-result v6

    .line 201
    invoke-static {v7, v6}, LEi/k0;->b(FF)J

    .line 202
    .line 203
    .line 204
    move-result-wide v6

    .line 205
    new-instance v10, LO1/h;

    .line 206
    .line 207
    invoke-direct {v10, v6, v7}, LO1/h;-><init>(J)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    goto :goto_5

    .line 214
    :cond_a
    :goto_6
    invoke-virtual {v5, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    invoke-virtual {v5, v15, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 219
    .line 220
    .line 221
    move-result v13

    .line 222
    invoke-virtual {v5, v7, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 223
    .line 224
    .line 225
    move-result v7

    .line 226
    invoke-virtual {v5, v6, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 227
    .line 228
    .line 229
    move-result v5

    .line 230
    if-eqz v0, :cond_c

    .line 231
    .line 232
    if-eqz v13, :cond_c

    .line 233
    .line 234
    if-eqz v7, :cond_c

    .line 235
    .line 236
    if-nez v5, :cond_b

    .line 237
    .line 238
    goto :goto_7

    .line 239
    :cond_b
    int-to-float v6, v7

    .line 240
    int-to-float v7, v13

    .line 241
    invoke-static {v6, v7}, LEi/k0;->b(FF)J

    .line 242
    .line 243
    .line 244
    move-result-wide v6

    .line 245
    new-instance v10, LO1/h;

    .line 246
    .line 247
    invoke-direct {v10, v6, v7}, LO1/h;-><init>(J)V

    .line 248
    .line 249
    .line 250
    int-to-float v5, v5

    .line 251
    int-to-float v0, v0

    .line 252
    invoke-static {v5, v0}, LEi/k0;->b(FF)J

    .line 253
    .line 254
    .line 255
    move-result-wide v5

    .line 256
    new-instance v0, LO1/h;

    .line 257
    .line 258
    invoke-direct {v0, v5, v6}, LO1/h;-><init>(J)V

    .line 259
    .line 260
    .line 261
    filled-new-array {v10, v0}, [LO1/h;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    goto :goto_8

    .line 270
    :cond_c
    :goto_7
    invoke-interface {v10}, Loi/a;->invoke()Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    :cond_d
    :goto_8
    invoke-virtual {v9, v1}, Lz0/q;->Y(Z)V

    .line 279
    .line 280
    .line 281
    goto :goto_d

    .line 282
    :cond_e
    const v5, 0x116392e8

    .line 283
    .line 284
    .line 285
    invoke-virtual {v9, v5}, Lz0/q;->P(I)V

    .line 286
    .line 287
    .line 288
    sget-object v5, LZ2/D;->a:Lz0/T;

    .line 289
    .line 290
    invoke-virtual {v9, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v5

    .line 294
    check-cast v5, Landroid/os/Bundle;

    .line 295
    .line 296
    invoke-virtual {v5, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    invoke-virtual {v5, v6, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 301
    .line 302
    .line 303
    move-result v6

    .line 304
    if-eqz v0, :cond_10

    .line 305
    .line 306
    if-nez v6, :cond_f

    .line 307
    .line 308
    goto :goto_9

    .line 309
    :cond_f
    int-to-float v6, v6

    .line 310
    int-to-float v0, v0

    .line 311
    invoke-static {v6, v0}, LEi/k0;->b(FF)J

    .line 312
    .line 313
    .line 314
    move-result-wide v13

    .line 315
    new-instance v0, LO1/h;

    .line 316
    .line 317
    invoke-direct {v0, v13, v14}, LO1/h;-><init>(J)V

    .line 318
    .line 319
    .line 320
    goto :goto_a

    .line 321
    :cond_10
    :goto_9
    const/4 v0, 0x0

    .line 322
    :goto_a
    invoke-virtual {v5, v15, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 323
    .line 324
    .line 325
    move-result v6

    .line 326
    invoke-virtual {v5, v7, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 327
    .line 328
    .line 329
    move-result v5

    .line 330
    if-eqz v6, :cond_12

    .line 331
    .line 332
    if-nez v5, :cond_11

    .line 333
    .line 334
    goto :goto_b

    .line 335
    :cond_11
    int-to-float v5, v5

    .line 336
    int-to-float v6, v6

    .line 337
    invoke-static {v5, v6}, LEi/k0;->b(FF)J

    .line 338
    .line 339
    .line 340
    move-result-wide v5

    .line 341
    new-instance v13, LO1/h;

    .line 342
    .line 343
    invoke-direct {v13, v5, v6}, LO1/h;-><init>(J)V

    .line 344
    .line 345
    .line 346
    goto :goto_c

    .line 347
    :cond_12
    :goto_b
    const/4 v13, 0x0

    .line 348
    :goto_c
    filled-new-array {v0, v13}, [LO1/h;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    invoke-static {v0}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 357
    .line 358
    .line 359
    move-result v5

    .line 360
    if-eqz v5, :cond_13

    .line 361
    .line 362
    new-instance v0, LO1/h;

    .line 363
    .line 364
    invoke-direct {v0, v2, v3}, LO1/h;-><init>(J)V

    .line 365
    .line 366
    .line 367
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    :cond_13
    check-cast v0, Ljava/util/List;

    .line 372
    .line 373
    invoke-virtual {v9, v1}, Lz0/q;->Y(Z)V

    .line 374
    .line 375
    .line 376
    :goto_d
    check-cast v0, Ljava/util/Collection;

    .line 377
    .line 378
    goto :goto_e

    .line 379
    :cond_14
    const/16 v16, 0x1

    .line 380
    .line 381
    instance-of v0, v4, LZ2/k1$b;

    .line 382
    .line 383
    if-eqz v0, :cond_18

    .line 384
    .line 385
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 386
    .line 387
    if-lt v0, v14, :cond_17

    .line 388
    .line 389
    const v0, 0x1167aaf9

    .line 390
    .line 391
    .line 392
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v9, v1}, Lz0/q;->Y(Z)V

    .line 396
    .line 397
    .line 398
    move-object v0, v4

    .line 399
    check-cast v0, LZ2/k1$b;

    .line 400
    .line 401
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 402
    .line 403
    .line 404
    const/4 v0, 0x0

    .line 405
    :goto_e
    check-cast v0, Ljava/lang/Iterable;

    .line 406
    .line 407
    invoke-static {v0}, Lbi/v;->U(Ljava/lang/Iterable;)Ljava/util/List;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    check-cast v0, Ljava/lang/Iterable;

    .line 412
    .line 413
    new-instance v1, Ljava/util/ArrayList;

    .line 414
    .line 415
    invoke-static {v0, v12}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 416
    .line 417
    .line 418
    move-result v5

    .line 419
    invoke-direct {v1, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 420
    .line 421
    .line 422
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 427
    .line 428
    .line 429
    move-result v5

    .line 430
    if-eqz v5, :cond_15

    .line 431
    .line 432
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v5

    .line 436
    check-cast v5, LO1/h;

    .line 437
    .line 438
    iget-wide v5, v5, LO1/h;->a:J

    .line 439
    .line 440
    shl-int/lit8 v7, v11, 0x3

    .line 441
    .line 442
    and-int/lit8 v7, v7, 0x70

    .line 443
    .line 444
    and-int/lit16 v10, v11, 0x380

    .line 445
    .line 446
    or-int/2addr v7, v10

    .line 447
    move/from16 v17, v7

    .line 448
    .line 449
    move-object v7, v4

    .line 450
    move/from16 v4, v17

    .line 451
    .line 452
    invoke-static/range {v4 .. v9}, LZ2/j1;->b(IJLZ2/k1;Loi/p;Lz0/n;)V

    .line 453
    .line 454
    .line 455
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 456
    .line 457
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 458
    .line 459
    .line 460
    move-object/from16 v4, p3

    .line 461
    .line 462
    move-object/from16 v8, p4

    .line 463
    .line 464
    goto :goto_f

    .line 465
    :cond_15
    :goto_10
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 466
    .line 467
    .line 468
    move-result-object v6

    .line 469
    if-eqz v6, :cond_16

    .line 470
    .line 471
    new-instance v0, LZ2/g1;

    .line 472
    .line 473
    move/from16 v1, p0

    .line 474
    .line 475
    move-object/from16 v4, p3

    .line 476
    .line 477
    move-object/from16 v5, p4

    .line 478
    .line 479
    invoke-direct/range {v0 .. v5}, LZ2/g1;-><init>(IJLZ2/k1;Loi/p;)V

    .line 480
    .line 481
    .line 482
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 483
    .line 484
    :cond_16
    return-void

    .line 485
    :cond_17
    const v0, 0x1168b6d5

    .line 486
    .line 487
    .line 488
    invoke-virtual {v9, v0}, Lz0/q;->P(I)V

    .line 489
    .line 490
    .line 491
    move-object/from16 v0, p3

    .line 492
    .line 493
    check-cast v0, LZ2/k1$b;

    .line 494
    .line 495
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 496
    .line 497
    .line 498
    new-instance v0, LI/V0;

    .line 499
    .line 500
    invoke-direct {v0, v5}, LI/V0;-><init>(I)V

    .line 501
    .line 502
    .line 503
    new-instance v2, LI/W0;

    .line 504
    .line 505
    invoke-direct {v2, v6}, LI/W0;-><init>(I)V

    .line 506
    .line 507
    .line 508
    new-array v3, v6, [Loi/l;

    .line 509
    .line 510
    aput-object v0, v3, v1

    .line 511
    .line 512
    aput-object v2, v3, v16

    .line 513
    .line 514
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/o;->f([Loi/l;)Ldi/a;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    const/4 v1, 0x0

    .line 519
    invoke-static {v1, v0}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 520
    .line 521
    .line 522
    throw v1

    .line 523
    :cond_18
    new-instance v0, Lai/n;

    .line 524
    .line 525
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 526
    .line 527
    .line 528
    throw v0
.end method

.method public static final b(IJLZ2/k1;Loi/p;Lz0/n;)V
    .locals 6

    .line 1
    const v0, -0x2dff18fa

    .line 2
    .line 3
    .line 4
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p5

    .line 8
    invoke-virtual {p5, p1, p2}, Lz0/q;->f(J)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p0

    .line 18
    and-int/lit8 v1, p0, 0x30

    .line 19
    .line 20
    if-nez v1, :cond_3

    .line 21
    .line 22
    and-int/lit8 v1, p0, 0x40

    .line 23
    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p5, p3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {p5, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    :goto_1
    if-eqz v1, :cond_2

    .line 36
    .line 37
    const/16 v1, 0x20

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    const/16 v1, 0x10

    .line 41
    .line 42
    :goto_2
    or-int/2addr v0, v1

    .line 43
    :cond_3
    invoke-virtual {p5, p4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    const/16 v1, 0x100

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    const/16 v1, 0x80

    .line 53
    .line 54
    :goto_3
    or-int/2addr v0, v1

    .line 55
    and-int/lit16 v0, v0, 0x93

    .line 56
    .line 57
    const/16 v1, 0x92

    .line 58
    .line 59
    if-ne v0, v1, :cond_6

    .line 60
    .line 61
    invoke-virtual {p5}, Lz0/q;->j()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_5

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_5
    invoke-virtual {p5}, Lz0/q;->I()V

    .line 69
    .line 70
    .line 71
    goto :goto_5

    .line 72
    :cond_6
    :goto_4
    sget-object v0, LX2/j;->a:Lz0/E1;

    .line 73
    .line 74
    new-instance v1, LO1/h;

    .line 75
    .line 76
    invoke-direct {v1, p1, p2}, LO1/h;-><init>(J)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v1}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    new-instance v1, LZ2/h1;

    .line 84
    .line 85
    invoke-direct {v1, p4, p1, p2, p3}, LZ2/h1;-><init>(Loi/p;JLZ2/k1;)V

    .line 86
    .line 87
    .line 88
    const v2, -0x15ebb5ba

    .line 89
    .line 90
    .line 91
    const/4 v3, 0x1

    .line 92
    invoke-static {v2, v3, v1, p5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    const/16 v2, 0x38

    .line 97
    .line 98
    invoke-static {v0, v1, p5, v2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 99
    .line 100
    .line 101
    :goto_5
    invoke-virtual {p5}, Lz0/q;->a0()Lz0/S0;

    .line 102
    .line 103
    .line 104
    move-result-object p5

    .line 105
    if-eqz p5, :cond_7

    .line 106
    .line 107
    new-instance v0, LZ2/i1;

    .line 108
    .line 109
    move v1, p0

    .line 110
    move-wide v2, p1

    .line 111
    move-object v4, p3

    .line 112
    move-object v5, p4

    .line 113
    invoke-direct/range {v0 .. v5}, LZ2/i1;-><init>(IJLZ2/k1;Loi/p;)V

    .line 114
    .line 115
    .line 116
    iput-object v0, p5, Lz0/S0;->d:Loi/p;

    .line 117
    .line 118
    :cond_7
    return-void
.end method
