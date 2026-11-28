.class public final Lz0/o1$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz0/o1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(Lz0/o1;ILz0/o1;ZZZ)Ljava/util/List;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    invoke-virtual/range {p0 .. p1}, Lz0/o1;->u(I)I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    add-int v4, v1, v3

    .line 12
    .line 13
    invoke-virtual/range {p0 .. p1}, Lz0/o1;->f(I)I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    invoke-virtual {v0, v4}, Lz0/o1;->f(I)I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    sub-int v7, v6, v5

    .line 22
    .line 23
    const/4 v8, 0x1

    .line 24
    if-ltz v1, :cond_0

    .line 25
    .line 26
    iget-object v10, v0, Lz0/o1;->b:[I

    .line 27
    .line 28
    invoke-virtual/range {p0 .. p1}, Lz0/o1;->r(I)I

    .line 29
    .line 30
    .line 31
    move-result v11

    .line 32
    mul-int/lit8 v11, v11, 0x5

    .line 33
    .line 34
    add-int/2addr v11, v8

    .line 35
    aget v10, v10, v11

    .line 36
    .line 37
    const/high16 v11, 0xc000000

    .line 38
    .line 39
    and-int/2addr v10, v11

    .line 40
    if-eqz v10, :cond_0

    .line 41
    .line 42
    move v10, v8

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v10, 0x0

    .line 45
    :goto_0
    invoke-virtual {v2, v3}, Lz0/o1;->w(I)V

    .line 46
    .line 47
    .line 48
    iget v11, v2, Lz0/o1;->t:I

    .line 49
    .line 50
    invoke-virtual {v2, v7, v11}, Lz0/o1;->x(II)V

    .line 51
    .line 52
    .line 53
    iget v11, v0, Lz0/o1;->g:I

    .line 54
    .line 55
    if-ge v11, v4, :cond_1

    .line 56
    .line 57
    invoke-virtual {v0, v4}, Lz0/o1;->B(I)V

    .line 58
    .line 59
    .line 60
    :cond_1
    iget v11, v0, Lz0/o1;->k:I

    .line 61
    .line 62
    if-ge v11, v6, :cond_2

    .line 63
    .line 64
    invoke-virtual {v0, v6, v4}, Lz0/o1;->C(II)V

    .line 65
    .line 66
    .line 67
    :cond_2
    iget-object v6, v2, Lz0/o1;->b:[I

    .line 68
    .line 69
    iget v11, v2, Lz0/o1;->t:I

    .line 70
    .line 71
    iget-object v12, v0, Lz0/o1;->b:[I

    .line 72
    .line 73
    mul-int/lit8 v13, v11, 0x5

    .line 74
    .line 75
    mul-int/lit8 v14, v1, 0x5

    .line 76
    .line 77
    mul-int/lit8 v15, v4, 0x5

    .line 78
    .line 79
    invoke-static {v13, v14, v15, v12, v6}, Lla/f0;->f(III[I[I)V

    .line 80
    .line 81
    .line 82
    iget-object v12, v2, Lz0/o1;->c:[Ljava/lang/Object;

    .line 83
    .line 84
    iget v14, v2, Lz0/o1;->i:I

    .line 85
    .line 86
    iget-object v15, v0, Lz0/o1;->c:[Ljava/lang/Object;

    .line 87
    .line 88
    invoke-static {v15, v5, v12, v14, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 89
    .line 90
    .line 91
    iget v15, v2, Lz0/o1;->v:I

    .line 92
    .line 93
    add-int/lit8 v16, v13, 0x2

    .line 94
    .line 95
    aput v15, v6, v16

    .line 96
    .line 97
    sub-int v16, v11, v1

    .line 98
    .line 99
    move/from16 v17, v8

    .line 100
    .line 101
    add-int v8, v11, v3

    .line 102
    .line 103
    invoke-virtual {v2, v11, v6}, Lz0/o1;->g(I[I)I

    .line 104
    .line 105
    .line 106
    move-result v18

    .line 107
    sub-int v18, v14, v18

    .line 108
    .line 109
    iget v9, v2, Lz0/o1;->m:I

    .line 110
    .line 111
    move/from16 v19, v9

    .line 112
    .line 113
    iget v9, v2, Lz0/o1;->l:I

    .line 114
    .line 115
    array-length v12, v12

    .line 116
    move/from16 v20, v10

    .line 117
    .line 118
    move/from16 v10, v19

    .line 119
    .line 120
    move/from16 v19, v13

    .line 121
    .line 122
    move v13, v11

    .line 123
    :goto_1
    if-ge v13, v8, :cond_6

    .line 124
    .line 125
    if-eq v13, v11, :cond_3

    .line 126
    .line 127
    mul-int/lit8 v21, v13, 0x5

    .line 128
    .line 129
    add-int/lit8 v21, v21, 0x2

    .line 130
    .line 131
    aget v22, v6, v21

    .line 132
    .line 133
    add-int v22, v22, v16

    .line 134
    .line 135
    aput v22, v6, v21

    .line 136
    .line 137
    :cond_3
    invoke-virtual {v2, v13, v6}, Lz0/o1;->g(I[I)I

    .line 138
    .line 139
    .line 140
    move-result v21

    .line 141
    move-object/from16 v22, v6

    .line 142
    .line 143
    add-int v6, v21, v18

    .line 144
    .line 145
    if-ge v10, v13, :cond_4

    .line 146
    .line 147
    move/from16 v21, v11

    .line 148
    .line 149
    const/4 v11, 0x0

    .line 150
    goto :goto_2

    .line 151
    :cond_4
    move/from16 v21, v11

    .line 152
    .line 153
    iget v11, v2, Lz0/o1;->k:I

    .line 154
    .line 155
    :goto_2
    invoke-static {v6, v11, v9, v12}, Lz0/o1;->i(IIII)I

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    mul-int/lit8 v11, v13, 0x5

    .line 160
    .line 161
    add-int/lit8 v11, v11, 0x4

    .line 162
    .line 163
    aput v6, v22, v11

    .line 164
    .line 165
    if-ne v13, v10, :cond_5

    .line 166
    .line 167
    add-int/lit8 v10, v10, 0x1

    .line 168
    .line 169
    :cond_5
    add-int/lit8 v13, v13, 0x1

    .line 170
    .line 171
    move/from16 v11, v21

    .line 172
    .line 173
    move-object/from16 v6, v22

    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_6
    move-object/from16 v22, v6

    .line 177
    .line 178
    iput v10, v2, Lz0/o1;->m:I

    .line 179
    .line 180
    iget-object v6, v0, Lz0/o1;->d:Ljava/util/ArrayList;

    .line 181
    .line 182
    invoke-virtual {v0}, Lz0/o1;->p()I

    .line 183
    .line 184
    .line 185
    move-result v9

    .line 186
    invoke-static {v6, v1, v9}, Lz0/n1;->b(Ljava/util/ArrayList;II)I

    .line 187
    .line 188
    .line 189
    move-result v6

    .line 190
    iget-object v9, v0, Lz0/o1;->d:Ljava/util/ArrayList;

    .line 191
    .line 192
    invoke-virtual {v0}, Lz0/o1;->p()I

    .line 193
    .line 194
    .line 195
    move-result v10

    .line 196
    invoke-static {v9, v4, v10}, Lz0/n1;->b(Ljava/util/ArrayList;II)I

    .line 197
    .line 198
    .line 199
    move-result v4

    .line 200
    if-ge v6, v4, :cond_8

    .line 201
    .line 202
    iget-object v9, v0, Lz0/o1;->d:Ljava/util/ArrayList;

    .line 203
    .line 204
    new-instance v10, Ljava/util/ArrayList;

    .line 205
    .line 206
    sub-int v11, v4, v6

    .line 207
    .line 208
    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 209
    .line 210
    .line 211
    move v11, v6

    .line 212
    :goto_3
    if-ge v11, v4, :cond_7

    .line 213
    .line 214
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v12

    .line 218
    check-cast v12, Lz0/a;

    .line 219
    .line 220
    iget v13, v12, Lz0/a;->a:I

    .line 221
    .line 222
    add-int v13, v13, v16

    .line 223
    .line 224
    iput v13, v12, Lz0/a;->a:I

    .line 225
    .line 226
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    add-int/lit8 v11, v11, 0x1

    .line 230
    .line 231
    goto :goto_3

    .line 232
    :cond_7
    iget-object v11, v2, Lz0/o1;->d:Ljava/util/ArrayList;

    .line 233
    .line 234
    iget v12, v2, Lz0/o1;->t:I

    .line 235
    .line 236
    invoke-virtual {v2}, Lz0/o1;->p()I

    .line 237
    .line 238
    .line 239
    move-result v13

    .line 240
    invoke-static {v11, v12, v13}, Lz0/n1;->b(Ljava/util/ArrayList;II)I

    .line 241
    .line 242
    .line 243
    move-result v11

    .line 244
    iget-object v12, v2, Lz0/o1;->d:Ljava/util/ArrayList;

    .line 245
    .line 246
    invoke-virtual {v12, v11, v10}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    .line 247
    .line 248
    .line 249
    invoke-virtual {v9, v6, v4}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    invoke-interface {v4}, Ljava/util/List;->clear()V

    .line 254
    .line 255
    .line 256
    goto :goto_4

    .line 257
    :cond_8
    sget-object v10, Lbi/x;->a:Lbi/x;

    .line 258
    .line 259
    :goto_4
    move-object v4, v10

    .line 260
    check-cast v4, Ljava/util/Collection;

    .line 261
    .line 262
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 263
    .line 264
    .line 265
    move-result v6

    .line 266
    if-nez v6, :cond_a

    .line 267
    .line 268
    iget-object v6, v0, Lz0/o1;->e:Ljava/util/HashMap;

    .line 269
    .line 270
    iget-object v9, v2, Lz0/o1;->e:Ljava/util/HashMap;

    .line 271
    .line 272
    if-eqz v6, :cond_a

    .line 273
    .line 274
    if-eqz v9, :cond_a

    .line 275
    .line 276
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 277
    .line 278
    .line 279
    move-result v4

    .line 280
    const/4 v11, 0x0

    .line 281
    :goto_5
    if-ge v11, v4, :cond_a

    .line 282
    .line 283
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v12

    .line 287
    check-cast v12, Lz0/a;

    .line 288
    .line 289
    invoke-virtual {v6, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v13

    .line 293
    check-cast v13, Lz0/a0;

    .line 294
    .line 295
    if-eqz v13, :cond_9

    .line 296
    .line 297
    invoke-virtual {v6, v12}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    invoke-virtual {v9, v12, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    :cond_9
    add-int/lit8 v11, v11, 0x1

    .line 304
    .line 305
    goto :goto_5

    .line 306
    :cond_a
    iget v4, v2, Lz0/o1;->v:I

    .line 307
    .line 308
    invoke-virtual {v2, v15}, Lz0/o1;->Q(I)Lz0/a0;

    .line 309
    .line 310
    .line 311
    move-result-object v6

    .line 312
    if-eqz v6, :cond_11

    .line 313
    .line 314
    add-int/lit8 v4, v4, 0x1

    .line 315
    .line 316
    iget v9, v2, Lz0/o1;->t:I

    .line 317
    .line 318
    const/4 v12, -0x1

    .line 319
    :goto_6
    if-ge v4, v9, :cond_b

    .line 320
    .line 321
    iget-object v12, v2, Lz0/o1;->b:[I

    .line 322
    .line 323
    mul-int/lit8 v13, v4, 0x5

    .line 324
    .line 325
    add-int/lit8 v13, v13, 0x3

    .line 326
    .line 327
    aget v12, v12, v13

    .line 328
    .line 329
    add-int/2addr v12, v4

    .line 330
    move/from16 v23, v12

    .line 331
    .line 332
    move v12, v4

    .line 333
    move/from16 v4, v23

    .line 334
    .line 335
    goto :goto_6

    .line 336
    :cond_b
    iget-object v4, v6, Lz0/a0;->a:Ljava/util/ArrayList;

    .line 337
    .line 338
    if-nez v4, :cond_c

    .line 339
    .line 340
    new-instance v4, Ljava/util/ArrayList;

    .line 341
    .line 342
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 343
    .line 344
    .line 345
    iput-object v4, v6, Lz0/a0;->a:Ljava/util/ArrayList;

    .line 346
    .line 347
    :cond_c
    if-ltz v12, :cond_10

    .line 348
    .line 349
    invoke-virtual {v2, v12}, Lz0/o1;->T(I)Lz0/a;

    .line 350
    .line 351
    .line 352
    move-result-object v6

    .line 353
    if-eqz v6, :cond_10

    .line 354
    .line 355
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 356
    .line 357
    .line 358
    move-result v12

    .line 359
    const/4 v13, 0x0

    .line 360
    :goto_7
    if-ge v13, v12, :cond_f

    .line 361
    .line 362
    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v11

    .line 366
    invoke-static {v11, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v18

    .line 370
    if-nez v18, :cond_e

    .line 371
    .line 372
    move-object/from16 v18, v10

    .line 373
    .line 374
    instance-of v10, v11, Lz0/a0;

    .line 375
    .line 376
    if-eqz v10, :cond_d

    .line 377
    .line 378
    check-cast v11, Lz0/a0;

    .line 379
    .line 380
    invoke-virtual {v11, v6}, Lz0/a0;->a(Lz0/a;)Z

    .line 381
    .line 382
    .line 383
    move-result v10

    .line 384
    if-eqz v10, :cond_d

    .line 385
    .line 386
    goto :goto_8

    .line 387
    :cond_d
    add-int/lit8 v13, v13, 0x1

    .line 388
    .line 389
    move-object/from16 v10, v18

    .line 390
    .line 391
    goto :goto_7

    .line 392
    :cond_e
    move-object/from16 v18, v10

    .line 393
    .line 394
    :goto_8
    move v11, v13

    .line 395
    goto :goto_9

    .line 396
    :cond_f
    move-object/from16 v18, v10

    .line 397
    .line 398
    const/4 v11, -0x1

    .line 399
    goto :goto_9

    .line 400
    :cond_10
    move-object/from16 v18, v10

    .line 401
    .line 402
    const/4 v11, 0x0

    .line 403
    :goto_9
    invoke-virtual {v2, v9}, Lz0/o1;->b(I)Lz0/a;

    .line 404
    .line 405
    .line 406
    move-result-object v6

    .line 407
    invoke-virtual {v4, v11, v6}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    goto :goto_a

    .line 411
    :cond_11
    move-object/from16 v18, v10

    .line 412
    .line 413
    :goto_a
    iget-object v4, v0, Lz0/o1;->b:[I

    .line 414
    .line 415
    invoke-virtual {v0, v1, v4}, Lz0/o1;->G(I[I)I

    .line 416
    .line 417
    .line 418
    move-result v4

    .line 419
    if-nez p5, :cond_12

    .line 420
    .line 421
    const/4 v9, 0x0

    .line 422
    goto :goto_c

    .line 423
    :cond_12
    if-eqz p3, :cond_16

    .line 424
    .line 425
    if-ltz v4, :cond_13

    .line 426
    .line 427
    move/from16 v9, v17

    .line 428
    .line 429
    goto :goto_b

    .line 430
    :cond_13
    const/4 v9, 0x0

    .line 431
    :goto_b
    if-eqz v9, :cond_14

    .line 432
    .line 433
    invoke-virtual {v0}, Lz0/o1;->R()V

    .line 434
    .line 435
    .line 436
    iget v3, v0, Lz0/o1;->t:I

    .line 437
    .line 438
    sub-int/2addr v4, v3

    .line 439
    invoke-virtual {v0, v4}, Lz0/o1;->a(I)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v0}, Lz0/o1;->R()V

    .line 443
    .line 444
    .line 445
    :cond_14
    iget v3, v0, Lz0/o1;->t:I

    .line 446
    .line 447
    sub-int/2addr v1, v3

    .line 448
    invoke-virtual {v0, v1}, Lz0/o1;->a(I)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v0}, Lz0/o1;->J()Z

    .line 452
    .line 453
    .line 454
    move-result v1

    .line 455
    if-eqz v9, :cond_15

    .line 456
    .line 457
    invoke-virtual {v0}, Lz0/o1;->O()V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v0}, Lz0/o1;->j()V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v0}, Lz0/o1;->O()V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v0}, Lz0/o1;->j()V

    .line 467
    .line 468
    .line 469
    :cond_15
    move v9, v1

    .line 470
    goto :goto_c

    .line 471
    :cond_16
    invoke-virtual {v0, v1, v3}, Lz0/o1;->K(II)Z

    .line 472
    .line 473
    .line 474
    move-result v9

    .line 475
    add-int/lit8 v1, v1, -0x1

    .line 476
    .line 477
    invoke-virtual {v0, v5, v7, v1}, Lz0/o1;->L(III)V

    .line 478
    .line 479
    .line 480
    :goto_c
    if-eqz v9, :cond_17

    .line 481
    .line 482
    const-string v0, "Unexpectedly removed anchors"

    .line 483
    .line 484
    invoke-static {v0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    :cond_17
    iget v0, v2, Lz0/o1;->o:I

    .line 488
    .line 489
    add-int/lit8 v13, v19, 0x1

    .line 490
    .line 491
    aget v1, v22, v13

    .line 492
    .line 493
    const/high16 v3, 0x40000000    # 2.0f

    .line 494
    .line 495
    and-int/2addr v3, v1

    .line 496
    if-eqz v3, :cond_18

    .line 497
    .line 498
    goto :goto_d

    .line 499
    :cond_18
    const v3, 0x3ffffff

    .line 500
    .line 501
    .line 502
    and-int/2addr v1, v3

    .line 503
    move/from16 v17, v1

    .line 504
    .line 505
    :goto_d
    add-int v0, v0, v17

    .line 506
    .line 507
    iput v0, v2, Lz0/o1;->o:I

    .line 508
    .line 509
    if-eqz p4, :cond_19

    .line 510
    .line 511
    iput v8, v2, Lz0/o1;->t:I

    .line 512
    .line 513
    add-int/2addr v14, v7

    .line 514
    iput v14, v2, Lz0/o1;->i:I

    .line 515
    .line 516
    :cond_19
    if-eqz v20, :cond_1a

    .line 517
    .line 518
    invoke-virtual {v2, v15}, Lz0/o1;->W(I)V

    .line 519
    .line 520
    .line 521
    :cond_1a
    return-object v18
.end method
