.class public final Lm1/j0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# instance fields
.field public final a:LS/a0;


# direct methods
.method public constructor <init>(LS/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm1/j0;->a:LS/a0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, Lm1/j0;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_1
    check-cast p1, Lm1/j0;

    .line 10
    .line 11
    iget-object p0, p0, Lm1/j0;->a:LS/a0;

    .line 12
    .line 13
    iget-object p1, p1, Lm1/j0;->a:LS/a0;

    .line 14
    .line 15
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_2

    .line 20
    .line 21
    :goto_0
    const/4 p0, 0x0

    .line 22
    return p0

    .line 23
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 24
    return p0
.end method

.method public final g(Lm1/v;Ljava/util/List;I)I
    .locals 37
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v4, 0x2

    .line 7
    const/4 v5, 0x1

    .line 8
    invoke-static {v0}, Lo1/X;->a(Lm1/v;)Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object v6

    .line 12
    move-object/from16 v7, p0

    .line 13
    .line 14
    iget-object v7, v7, Lm1/j0;->a:LS/a0;

    .line 15
    .line 16
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {v5, v6}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v8

    .line 23
    check-cast v8, Ljava/util/List;

    .line 24
    .line 25
    if-eqz v8, :cond_0

    .line 26
    .line 27
    invoke-static {v8}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v8

    .line 31
    check-cast v8, Lm1/u;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v8, 0x0

    .line 35
    :goto_0
    invoke-static {v4, v6}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v9

    .line 39
    check-cast v9, Ljava/util/List;

    .line 40
    .line 41
    if-eqz v9, :cond_1

    .line 42
    .line 43
    invoke-static {v9}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    check-cast v9, Lm1/u;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    const/4 v9, 0x0

    .line 51
    :goto_1
    const/4 v10, 0x7

    .line 52
    invoke-static {v2, v1, v10}, LO1/b;->b(III)J

    .line 53
    .line 54
    .line 55
    move-result-wide v10

    .line 56
    iget-object v12, v7, LS/a0;->g:LS/W;

    .line 57
    .line 58
    invoke-virtual {v12, v8, v9, v10, v11}, LS/W;->b(Lm1/u;Lm1/u;J)V

    .line 59
    .line 60
    .line 61
    sget-object v8, Lbi/x;->a:Lbi/x;

    .line 62
    .line 63
    invoke-static {v6}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    check-cast v6, Ljava/util/List;

    .line 68
    .line 69
    if-nez v6, :cond_2

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    move-object v8, v6

    .line 73
    :goto_2
    iget v6, v7, LS/a0;->c:F

    .line 74
    .line 75
    invoke-interface {v0, v6}, LO1/c;->x0(F)I

    .line 76
    .line 77
    .line 78
    move-result v14

    .line 79
    iget v6, v7, LS/a0;->e:F

    .line 80
    .line 81
    invoke-interface {v0, v6}, LO1/c;->x0(F)I

    .line 82
    .line 83
    .line 84
    move-result v15

    .line 85
    iget-object v10, v7, LS/a0;->g:LS/W;

    .line 86
    .line 87
    iget v13, v7, LS/a0;->f:I

    .line 88
    .line 89
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_3

    .line 97
    .line 98
    goto/16 :goto_1f

    .line 99
    .line 100
    :cond_3
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    new-array v6, v0, [I

    .line 105
    .line 106
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    new-array v9, v7, [I

    .line 111
    .line 112
    move-object/from16 v16, v8

    .line 113
    .line 114
    check-cast v16, Ljava/util/Collection;

    .line 115
    .line 116
    invoke-interface/range {v16 .. v16}, Ljava/util/Collection;->size()I

    .line 117
    .line 118
    .line 119
    move-result v11

    .line 120
    move v12, v2

    .line 121
    :goto_3
    if-ge v12, v11, :cond_4

    .line 122
    .line 123
    invoke-interface {v8, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v17

    .line 127
    move-object/from16 v3, v17

    .line 128
    .line 129
    check-cast v3, Lm1/u;

    .line 130
    .line 131
    move/from16 v17, v4

    .line 132
    .line 133
    invoke-interface {v3, v1}, Lm1/u;->v(I)I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    aput v4, v6, v12

    .line 138
    .line 139
    invoke-interface {v3, v4}, Lm1/u;->o(I)I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    aput v3, v9, v12

    .line 144
    .line 145
    add-int/2addr v12, v5

    .line 146
    move/from16 v4, v17

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_4
    move/from16 v17, v4

    .line 150
    .line 151
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    const v4, 0x7fffffff

    .line 156
    .line 157
    .line 158
    if-ge v4, v3, :cond_6

    .line 159
    .line 160
    iget-object v3, v10, LS/W;->a:LS/T$a;

    .line 161
    .line 162
    sget-object v11, LS/T$a;->ExpandIndicator:LS/T$a;

    .line 163
    .line 164
    if-eq v3, v11, :cond_5

    .line 165
    .line 166
    sget-object v11, LS/T$a;->ExpandOrCollapseIndicator:LS/T$a;

    .line 167
    .line 168
    if-ne v3, v11, :cond_6

    .line 169
    .line 170
    :cond_5
    :goto_4
    move v3, v5

    .line 171
    goto :goto_5

    .line 172
    :cond_6
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    if-lt v4, v3, :cond_7

    .line 177
    .line 178
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 179
    .line 180
    .line 181
    if-ltz v13, :cond_7

    .line 182
    .line 183
    sget-object v3, LS/T$a;->ExpandOrCollapseIndicator:LS/T$a;

    .line 184
    .line 185
    iget-object v11, v10, LS/W;->a:LS/T$a;

    .line 186
    .line 187
    if-ne v11, v3, :cond_7

    .line 188
    .line 189
    goto :goto_4

    .line 190
    :cond_7
    move v3, v2

    .line 191
    :goto_5
    sub-int v3, v4, v3

    .line 192
    .line 193
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 194
    .line 195
    .line 196
    move-result v11

    .line 197
    invoke-static {v3, v11}, Ljava/lang/Math;->min(II)I

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    move v11, v2

    .line 202
    move v12, v11

    .line 203
    :goto_6
    if-ge v11, v0, :cond_8

    .line 204
    .line 205
    aget v18, v6, v11

    .line 206
    .line 207
    add-int v12, v12, v18

    .line 208
    .line 209
    add-int/2addr v11, v5

    .line 210
    goto :goto_6

    .line 211
    :cond_8
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 212
    .line 213
    .line 214
    move-result v11

    .line 215
    sub-int/2addr v11, v5

    .line 216
    mul-int/2addr v11, v14

    .line 217
    add-int/2addr v11, v12

    .line 218
    if-eqz v7, :cond_25

    .line 219
    .line 220
    aget v12, v9, v2

    .line 221
    .line 222
    sub-int/2addr v7, v5

    .line 223
    move/from16 v18, v2

    .line 224
    .line 225
    if-gt v5, v7, :cond_a

    .line 226
    .line 227
    move v4, v5

    .line 228
    :goto_7
    aget v2, v9, v4

    .line 229
    .line 230
    if-ge v12, v2, :cond_9

    .line 231
    .line 232
    move v12, v2

    .line 233
    :cond_9
    if-eq v4, v7, :cond_a

    .line 234
    .line 235
    add-int/2addr v4, v5

    .line 236
    goto :goto_7

    .line 237
    :cond_a
    if-eqz v0, :cond_24

    .line 238
    .line 239
    aget v2, v6, v18

    .line 240
    .line 241
    sub-int/2addr v0, v5

    .line 242
    if-gt v5, v0, :cond_c

    .line 243
    .line 244
    move v4, v5

    .line 245
    :goto_8
    aget v7, v6, v4

    .line 246
    .line 247
    if-ge v2, v7, :cond_b

    .line 248
    .line 249
    move v2, v7

    .line 250
    :cond_b
    if-eq v4, v0, :cond_c

    .line 251
    .line 252
    add-int/2addr v4, v5

    .line 253
    goto :goto_8

    .line 254
    :cond_c
    move v0, v11

    .line 255
    :goto_9
    if-gt v2, v0, :cond_23

    .line 256
    .line 257
    if-ne v12, v1, :cond_d

    .line 258
    .line 259
    goto/16 :goto_1e

    .line 260
    .line 261
    :cond_d
    add-int v4, v2, v0

    .line 262
    .line 263
    div-int/lit8 v4, v4, 0x2

    .line 264
    .line 265
    sget v7, LS/S;->a:I

    .line 266
    .line 267
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 268
    .line 269
    .line 270
    move-result v7

    .line 271
    const-wide v19, 0xffffffffL

    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    if-eqz v7, :cond_e

    .line 277
    .line 278
    move/from16 v7, v18

    .line 279
    .line 280
    invoke-static {v7, v7}, LF/h;->a(II)J

    .line 281
    .line 282
    .line 283
    move-result-wide v11

    .line 284
    move/from16 v34, v2

    .line 285
    .line 286
    move/from16 v36, v4

    .line 287
    .line 288
    move/from16 p1, v5

    .line 289
    .line 290
    move-object/from16 v22, v6

    .line 291
    .line 292
    move-object/from16 v21, v9

    .line 293
    .line 294
    goto/16 :goto_1b

    .line 295
    .line 296
    :cond_e
    move/from16 v7, v18

    .line 297
    .line 298
    const v11, 0x7fffffff

    .line 299
    .line 300
    .line 301
    invoke-static {v7, v4, v7, v11}, LO1/b;->a(IIII)J

    .line 302
    .line 303
    .line 304
    move-result-wide v21

    .line 305
    new-instance v23, LS/M;

    .line 306
    .line 307
    move-wide/from16 v11, v21

    .line 308
    .line 309
    move-object/from16 v21, v9

    .line 310
    .line 311
    move-object/from16 v9, v23

    .line 312
    .line 313
    invoke-direct/range {v9 .. v15}, LS/M;-><init>(LS/W;JIII)V

    .line 314
    .line 315
    .line 316
    invoke-static {v7, v8}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v9

    .line 320
    check-cast v9, Lm1/u;

    .line 321
    .line 322
    if-eqz v9, :cond_f

    .line 323
    .line 324
    aget v18, v21, v7

    .line 325
    .line 326
    move/from16 v11, v18

    .line 327
    .line 328
    goto :goto_a

    .line 329
    :cond_f
    move v11, v7

    .line 330
    :goto_a
    if-eqz v9, :cond_10

    .line 331
    .line 332
    aget v12, v6, v7

    .line 333
    .line 334
    move v7, v12

    .line 335
    goto :goto_b

    .line 336
    :cond_10
    const/4 v7, 0x0

    .line 337
    :goto_b
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 338
    .line 339
    .line 340
    move-result v12

    .line 341
    if-le v12, v5, :cond_11

    .line 342
    .line 343
    move/from16 v24, v5

    .line 344
    .line 345
    :goto_c
    const v12, 0x7fffffff

    .line 346
    .line 347
    .line 348
    goto :goto_d

    .line 349
    :cond_11
    const/16 v24, 0x0

    .line 350
    .line 351
    goto :goto_c

    .line 352
    :goto_d
    invoke-static {v4, v12}, LF/h;->a(II)J

    .line 353
    .line 354
    .line 355
    move-result-wide v26

    .line 356
    if-nez v9, :cond_12

    .line 357
    .line 358
    move/from16 p1, v5

    .line 359
    .line 360
    move-object/from16 v22, v6

    .line 361
    .line 362
    const/16 v28, 0x0

    .line 363
    .line 364
    goto :goto_e

    .line 365
    :cond_12
    move v12, v5

    .line 366
    move-object/from16 v22, v6

    .line 367
    .line 368
    invoke-static {v7, v11}, LF/h;->a(II)J

    .line 369
    .line 370
    .line 371
    move-result-wide v5

    .line 372
    move/from16 p1, v12

    .line 373
    .line 374
    new-instance v12, LF/h;

    .line 375
    .line 376
    invoke-direct {v12, v5, v6}, LF/h;-><init>(J)V

    .line 377
    .line 378
    .line 379
    move-object/from16 v28, v12

    .line 380
    .line 381
    :goto_e
    const/16 v25, 0x0

    .line 382
    .line 383
    const/16 v29, 0x0

    .line 384
    .line 385
    const/16 v30, 0x0

    .line 386
    .line 387
    const/16 v31, 0x0

    .line 388
    .line 389
    const/16 v32, 0x0

    .line 390
    .line 391
    const/16 v33, 0x0

    .line 392
    .line 393
    invoke-virtual/range {v23 .. v33}, LS/M;->b(ZIJLF/h;IIIZZ)LS/M$b;

    .line 394
    .line 395
    .line 396
    move-result-object v5

    .line 397
    iget-boolean v5, v5, LS/M$b;->b:Z

    .line 398
    .line 399
    if-eqz v5, :cond_15

    .line 400
    .line 401
    if-eqz v9, :cond_13

    .line 402
    .line 403
    move/from16 v7, p1

    .line 404
    .line 405
    :goto_f
    const/4 v5, 0x0

    .line 406
    goto :goto_10

    .line 407
    :cond_13
    const/4 v7, 0x0

    .line 408
    goto :goto_f

    .line 409
    :goto_10
    invoke-virtual {v10, v5, v5, v7}, LS/W;->a(IIZ)LF/h;

    .line 410
    .line 411
    .line 412
    move-result-object v6

    .line 413
    if-eqz v6, :cond_14

    .line 414
    .line 415
    iget-wide v6, v6, LF/h;->a:J

    .line 416
    .line 417
    and-long v6, v6, v19

    .line 418
    .line 419
    long-to-int v7, v6

    .line 420
    goto :goto_11

    .line 421
    :cond_14
    move v7, v5

    .line 422
    :goto_11
    invoke-static {v7, v5}, LF/h;->a(II)J

    .line 423
    .line 424
    .line 425
    move-result-wide v11

    .line 426
    move/from16 v34, v2

    .line 427
    .line 428
    move/from16 v36, v4

    .line 429
    .line 430
    goto/16 :goto_1b

    .line 431
    .line 432
    :cond_15
    const/4 v5, 0x0

    .line 433
    invoke-interface/range {v16 .. v16}, Ljava/util/Collection;->size()I

    .line 434
    .line 435
    .line 436
    move-result v6

    .line 437
    move/from16 v34, v2

    .line 438
    .line 439
    move/from16 v24, v4

    .line 440
    .line 441
    move v12, v5

    .line 442
    move v9, v7

    .line 443
    move/from16 v2, v31

    .line 444
    .line 445
    move v7, v12

    .line 446
    move v5, v11

    .line 447
    move v11, v7

    .line 448
    :goto_12
    if-ge v7, v6, :cond_1e

    .line 449
    .line 450
    sub-int v9, v24, v9

    .line 451
    .line 452
    add-int/lit8 v12, v7, 0x1

    .line 453
    .line 454
    invoke-static {v2, v5}, Ljava/lang/Math;->max(II)I

    .line 455
    .line 456
    .line 457
    move-result v31

    .line 458
    invoke-static {v12, v8}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    move-result-object v2

    .line 462
    check-cast v2, Lm1/u;

    .line 463
    .line 464
    if-eqz v2, :cond_16

    .line 465
    .line 466
    aget v5, v21, v12

    .line 467
    .line 468
    goto :goto_13

    .line 469
    :cond_16
    const/4 v5, 0x0

    .line 470
    :goto_13
    if-eqz v2, :cond_17

    .line 471
    .line 472
    aget v24, v22, v12

    .line 473
    .line 474
    add-int v24, v24, v14

    .line 475
    .line 476
    move-object/from16 v35, v2

    .line 477
    .line 478
    move/from16 v2, v24

    .line 479
    .line 480
    goto :goto_14

    .line 481
    :cond_17
    move-object/from16 v35, v2

    .line 482
    .line 483
    const/4 v2, 0x0

    .line 484
    :goto_14
    add-int/lit8 v7, v7, 0x2

    .line 485
    .line 486
    move/from16 v36, v4

    .line 487
    .line 488
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 489
    .line 490
    .line 491
    move-result v4

    .line 492
    if-ge v7, v4, :cond_18

    .line 493
    .line 494
    move/from16 v24, p1

    .line 495
    .line 496
    goto :goto_15

    .line 497
    :cond_18
    const/16 v24, 0x0

    .line 498
    .line 499
    :goto_15
    sub-int v25, v12, v11

    .line 500
    .line 501
    const v4, 0x7fffffff

    .line 502
    .line 503
    .line 504
    invoke-static {v9, v4}, LF/h;->a(II)J

    .line 505
    .line 506
    .line 507
    move-result-wide v26

    .line 508
    if-nez v35, :cond_19

    .line 509
    .line 510
    move/from16 p0, v6

    .line 511
    .line 512
    const/16 v28, 0x0

    .line 513
    .line 514
    goto :goto_16

    .line 515
    :cond_19
    move/from16 p0, v6

    .line 516
    .line 517
    invoke-static {v2, v5}, LF/h;->a(II)J

    .line 518
    .line 519
    .line 520
    move-result-wide v6

    .line 521
    new-instance v4, LF/h;

    .line 522
    .line 523
    invoke-direct {v4, v6, v7}, LF/h;-><init>(J)V

    .line 524
    .line 525
    .line 526
    move-object/from16 v28, v4

    .line 527
    .line 528
    :goto_16
    const/16 v32, 0x0

    .line 529
    .line 530
    const/16 v33, 0x0

    .line 531
    .line 532
    invoke-virtual/range {v23 .. v33}, LS/M;->b(ZIJLF/h;IIIZZ)LS/M$b;

    .line 533
    .line 534
    .line 535
    move-result-object v4

    .line 536
    iget-boolean v6, v4, LS/M$b;->a:Z

    .line 537
    .line 538
    if-eqz v6, :cond_1d

    .line 539
    .line 540
    add-int v31, v31, v15

    .line 541
    .line 542
    add-int v27, v31, v30

    .line 543
    .line 544
    move/from16 v26, v29

    .line 545
    .line 546
    move/from16 v29, v25

    .line 547
    .line 548
    if-eqz v35, :cond_1a

    .line 549
    .line 550
    move/from16 v25, p1

    .line 551
    .line 552
    :goto_17
    move-object/from16 v24, v4

    .line 553
    .line 554
    move/from16 v28, v9

    .line 555
    .line 556
    goto :goto_18

    .line 557
    :cond_1a
    const/16 v25, 0x0

    .line 558
    .line 559
    goto :goto_17

    .line 560
    :goto_18
    invoke-virtual/range {v23 .. v29}, LS/M;->a(LS/M$b;ZIIII)LS/M$a;

    .line 561
    .line 562
    .line 563
    move-result-object v4

    .line 564
    move-object/from16 v6, v24

    .line 565
    .line 566
    move/from16 v29, v26

    .line 567
    .line 568
    sub-int/2addr v2, v14

    .line 569
    add-int/lit8 v29, v29, 0x1

    .line 570
    .line 571
    iget-boolean v6, v6, LS/M$b;->b:Z

    .line 572
    .line 573
    if-eqz v6, :cond_1c

    .line 574
    .line 575
    if-eqz v4, :cond_1b

    .line 576
    .line 577
    iget-boolean v2, v4, LS/M$a;->d:Z

    .line 578
    .line 579
    if-nez v2, :cond_1b

    .line 580
    .line 581
    iget-wide v4, v4, LS/M$a;->c:J

    .line 582
    .line 583
    and-long v4, v4, v19

    .line 584
    .line 585
    long-to-int v2, v4

    .line 586
    add-int/2addr v2, v15

    .line 587
    add-int v27, v2, v27

    .line 588
    .line 589
    :cond_1b
    move/from16 v30, v27

    .line 590
    .line 591
    goto :goto_1a

    .line 592
    :cond_1c
    move v9, v2

    .line 593
    move v11, v12

    .line 594
    move/from16 v30, v27

    .line 595
    .line 596
    move/from16 v24, v36

    .line 597
    .line 598
    const/4 v2, 0x0

    .line 599
    goto :goto_19

    .line 600
    :cond_1d
    move/from16 v28, v9

    .line 601
    .line 602
    move v9, v2

    .line 603
    move/from16 v24, v28

    .line 604
    .line 605
    move/from16 v2, v31

    .line 606
    .line 607
    :goto_19
    move/from16 v6, p0

    .line 608
    .line 609
    move v7, v12

    .line 610
    move/from16 v4, v36

    .line 611
    .line 612
    goto/16 :goto_12

    .line 613
    .line 614
    :cond_1e
    move/from16 v36, v4

    .line 615
    .line 616
    :goto_1a
    sub-int v2, v30, v15

    .line 617
    .line 618
    invoke-static {v2, v12}, LF/h;->a(II)J

    .line 619
    .line 620
    .line 621
    move-result-wide v11

    .line 622
    :goto_1b
    const/16 v2, 0x20

    .line 623
    .line 624
    shr-long v4, v11, v2

    .line 625
    .line 626
    long-to-int v2, v4

    .line 627
    and-long v4, v11, v19

    .line 628
    .line 629
    long-to-int v4, v4

    .line 630
    if-gt v2, v1, :cond_21

    .line 631
    .line 632
    if-ge v4, v3, :cond_1f

    .line 633
    .line 634
    goto :goto_1d

    .line 635
    :cond_1f
    if-ge v2, v1, :cond_20

    .line 636
    .line 637
    add-int/lit8 v0, v36, -0x1

    .line 638
    .line 639
    move/from16 v5, p1

    .line 640
    .line 641
    move v12, v2

    .line 642
    move-object/from16 v9, v21

    .line 643
    .line 644
    move-object/from16 v6, v22

    .line 645
    .line 646
    move/from16 v2, v34

    .line 647
    .line 648
    :goto_1c
    move/from16 v11, v36

    .line 649
    .line 650
    const/16 v18, 0x0

    .line 651
    .line 652
    goto/16 :goto_9

    .line 653
    .line 654
    :cond_20
    move/from16 v2, v36

    .line 655
    .line 656
    goto :goto_1f

    .line 657
    :cond_21
    :goto_1d
    add-int/lit8 v4, v36, 0x1

    .line 658
    .line 659
    if-le v4, v0, :cond_22

    .line 660
    .line 661
    move v2, v4

    .line 662
    goto :goto_1f

    .line 663
    :cond_22
    move/from16 v5, p1

    .line 664
    .line 665
    move v12, v2

    .line 666
    move v2, v4

    .line 667
    move-object/from16 v9, v21

    .line 668
    .line 669
    move-object/from16 v6, v22

    .line 670
    .line 671
    goto :goto_1c

    .line 672
    :cond_23
    :goto_1e
    move v2, v11

    .line 673
    :goto_1f
    return v2

    .line 674
    :cond_24
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 675
    .line 676
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 677
    .line 678
    .line 679
    throw v0

    .line 680
    :cond_25
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 681
    .line 682
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 683
    .line 684
    .line 685
    throw v0
.end method

.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 58
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    move-object/from16 v6, p1

    .line 2
    .line 3
    move-wide/from16 v0, p3

    .line 4
    .line 5
    const/4 v13, 0x0

    .line 6
    const/4 v14, 0x1

    .line 7
    invoke-static {v6}, Lo1/X;->a(Lm1/v;)Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    move-object/from16 v3, p0

    .line 12
    .line 13
    iget-object v3, v3, Lm1/j0;->a:LS/a0;

    .line 14
    .line 15
    iget v4, v3, LS/a0;->f:I

    .line 16
    .line 17
    sget-object v15, Lbi/y;->a:Lbi/y;

    .line 18
    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-nez v4, :cond_0

    .line 26
    .line 27
    invoke-static {v0, v1}, LO1/a;->g(J)I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    iget-object v5, v3, LS/a0;->g:LS/W;

    .line 32
    .line 33
    if-nez v4, :cond_1

    .line 34
    .line 35
    iget-object v4, v5, LS/W;->a:LS/T$a;

    .line 36
    .line 37
    sget-object v7, LS/T$a;->Visible:LS/T$a;

    .line 38
    .line 39
    if-eq v4, v7, :cond_1

    .line 40
    .line 41
    :cond_0
    move v1, v13

    .line 42
    move/from16 p2, v14

    .line 43
    .line 44
    move-object v3, v15

    .line 45
    goto/16 :goto_24

    .line 46
    .line 47
    :cond_1
    invoke-static {v2}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Ljava/util/List;

    .line 52
    .line 53
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    if-eqz v7, :cond_2

    .line 58
    .line 59
    new-instance v0, LS/Z;

    .line 60
    .line 61
    invoke-direct {v0, v13}, LS/Z;-><init>(I)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v6, v13, v13, v15, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    goto/16 :goto_25

    .line 69
    .line 70
    :cond_2
    invoke-static {v14, v2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    check-cast v7, Ljava/util/List;

    .line 75
    .line 76
    if-eqz v7, :cond_3

    .line 77
    .line 78
    invoke-static {v7}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    check-cast v7, Lm1/Z;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    const/4 v7, 0x0

    .line 86
    :goto_0
    const/4 v9, 0x2

    .line 87
    invoke-static {v9, v2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    check-cast v2, Ljava/util/List;

    .line 92
    .line 93
    if-eqz v2, :cond_4

    .line 94
    .line 95
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Lm1/Z;

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_4
    const/4 v2, 0x0

    .line 103
    :goto_1
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 104
    .line 105
    .line 106
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    sget-object v9, LS/w0;->Horizontal:LS/w0;

    .line 110
    .line 111
    invoke-static {v0, v1, v9}, LS/J0;->b(JLS/w0;)J

    .line 112
    .line 113
    .line 114
    move-result-wide v10

    .line 115
    const/16 v12, 0xa

    .line 116
    .line 117
    invoke-static {v12, v10, v11}, LS/J0;->c(IJ)J

    .line 118
    .line 119
    .line 120
    move-result-wide v10

    .line 121
    invoke-static {v10, v11, v9}, LS/J0;->e(JLS/w0;)J

    .line 122
    .line 123
    .line 124
    move-result-wide v10

    .line 125
    if-eqz v7, :cond_5

    .line 126
    .line 127
    new-instance v12, LS/U;

    .line 128
    .line 129
    invoke-direct {v12, v5, v3}, LS/U;-><init>(LS/W;LS/a0;)V

    .line 130
    .line 131
    .line 132
    invoke-static {v7, v3, v10, v11, v12}, LS/S;->c(Lm1/Z;LS/a0;JLoi/l;)V

    .line 133
    .line 134
    .line 135
    iput-object v7, v5, LS/W;->b:Lm1/Z;

    .line 136
    .line 137
    :cond_5
    if-eqz v2, :cond_6

    .line 138
    .line 139
    new-instance v7, LS/V;

    .line 140
    .line 141
    invoke-direct {v7, v5, v13, v3}, LS/V;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    invoke-static {v2, v3, v10, v11, v7}, LS/S;->c(Lm1/Z;LS/a0;JLoi/l;)V

    .line 145
    .line 146
    .line 147
    iput-object v2, v5, LS/W;->d:Lm1/Z;

    .line 148
    .line 149
    :cond_6
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-static {v0, v1, v9}, LS/J0;->b(JLS/w0;)J

    .line 154
    .line 155
    .line 156
    move-result-wide v18

    .line 157
    sget v0, LS/S;->a:I

    .line 158
    .line 159
    new-instance v0, LB0/c;

    .line 160
    .line 161
    const/16 v1, 0x10

    .line 162
    .line 163
    new-array v1, v1, [Lm1/b0;

    .line 164
    .line 165
    invoke-direct {v0, v13, v1}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    invoke-static/range {v18 .. v19}, LO1/a;->h(J)I

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    invoke-static/range {v18 .. v19}, LO1/a;->j(J)I

    .line 173
    .line 174
    .line 175
    move-result v4

    .line 176
    invoke-static/range {v18 .. v19}, LO1/a;->g(J)I

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    sget-object v7, LF/l;->a:LF/B;

    .line 181
    .line 182
    new-instance v7, LF/B;

    .line 183
    .line 184
    invoke-direct {v7}, LF/B;-><init>()V

    .line 185
    .line 186
    .line 187
    new-instance v10, Ljava/util/ArrayList;

    .line 188
    .line 189
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 190
    .line 191
    .line 192
    iget v11, v3, LS/a0;->c:F

    .line 193
    .line 194
    invoke-interface {v6, v11}, LO1/c;->A1(F)F

    .line 195
    .line 196
    .line 197
    move-result v11

    .line 198
    float-to-double v11, v11

    .line 199
    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    .line 200
    .line 201
    .line 202
    move-result-wide v11

    .line 203
    double-to-float v11, v11

    .line 204
    float-to-int v11, v11

    .line 205
    iget v12, v3, LS/a0;->e:F

    .line 206
    .line 207
    invoke-interface {v6, v12}, LO1/c;->A1(F)F

    .line 208
    .line 209
    .line 210
    move-result v12

    .line 211
    move/from16 p2, v14

    .line 212
    .line 213
    move-object/from16 p0, v15

    .line 214
    .line 215
    float-to-double v14, v12

    .line 216
    invoke-static {v14, v15}, Ljava/lang/Math;->ceil(D)D

    .line 217
    .line 218
    .line 219
    move-result-wide v14

    .line 220
    double-to-float v12, v14

    .line 221
    float-to-int v12, v12

    .line 222
    invoke-static {v13, v1, v13, v5}, LO1/b;->a(IIII)J

    .line 223
    .line 224
    .line 225
    move-result-wide v14

    .line 226
    const/16 v13, 0xe

    .line 227
    .line 228
    move/from16 v21, v11

    .line 229
    .line 230
    move/from16 v22, v12

    .line 231
    .line 232
    invoke-static {v13, v14, v15}, LS/J0;->c(IJ)J

    .line 233
    .line 234
    .line 235
    move-result-wide v11

    .line 236
    invoke-static {v11, v12, v9}, LS/J0;->e(JLS/w0;)J

    .line 237
    .line 238
    .line 239
    move-result-wide v11

    .line 240
    new-instance v9, Lkotlin/jvm/internal/F;

    .line 241
    .line 242
    invoke-direct {v9}, Lkotlin/jvm/internal/F;-><init>()V

    .line 243
    .line 244
    .line 245
    instance-of v13, v2, LS/E;

    .line 246
    .line 247
    if-eqz v13, :cond_7

    .line 248
    .line 249
    new-instance v13, LD0/n;

    .line 250
    .line 251
    invoke-interface {v6, v1}, LO1/c;->q1(I)F

    .line 252
    .line 253
    .line 254
    invoke-interface {v6, v5}, LO1/c;->q1(I)F

    .line 255
    .line 256
    .line 257
    const/4 v8, 0x4

    .line 258
    invoke-direct {v13, v8}, LD0/n;-><init>(I)V

    .line 259
    .line 260
    .line 261
    goto :goto_2

    .line 262
    :cond_7
    const/4 v13, 0x0

    .line 263
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 264
    .line 265
    .line 266
    move-result v8

    .line 267
    if-nez v8, :cond_8

    .line 268
    .line 269
    const/4 v8, 0x0

    .line 270
    :goto_3
    move-wide/from16 p3, v14

    .line 271
    .line 272
    goto :goto_4

    .line 273
    :cond_8
    invoke-static {v2, v13}, LS/S;->d(Ljava/util/Iterator;LD0/n;)Lm1/Z;

    .line 274
    .line 275
    .line 276
    move-result-object v8

    .line 277
    goto :goto_3

    .line 278
    :goto_4
    const/4 v15, 0x0

    .line 279
    if-eqz v8, :cond_a

    .line 280
    .line 281
    invoke-static {v8}, Lcom/apple/android/music/library3/X0;->d(Lm1/u;)LS/X0;

    .line 282
    .line 283
    .line 284
    move-result-object v16

    .line 285
    invoke-static/range {v16 .. v16}, Lcom/apple/android/music/library3/X0;->e(LS/X0;)F

    .line 286
    .line 287
    .line 288
    move-result v16

    .line 289
    cmpg-float v16, v16, v15

    .line 290
    .line 291
    if-nez v16, :cond_9

    .line 292
    .line 293
    invoke-static {v8}, Lcom/apple/android/music/library3/X0;->d(Lm1/u;)LS/X0;

    .line 294
    .line 295
    .line 296
    move/from16 v27, v15

    .line 297
    .line 298
    invoke-interface {v8, v11, v12}, Lm1/Z;->z(J)Lm1/y0;

    .line 299
    .line 300
    .line 301
    move-result-object v15

    .line 302
    iput-object v15, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 303
    .line 304
    sget-object v16, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 305
    .line 306
    invoke-interface {v3, v15}, LS/Y;->d(Lm1/y0;)I

    .line 307
    .line 308
    .line 309
    move-result v14

    .line 310
    invoke-interface {v3, v15}, LS/Y;->a(Lm1/y0;)I

    .line 311
    .line 312
    .line 313
    move-result v15

    .line 314
    invoke-static {v14, v15}, LF/h;->a(II)J

    .line 315
    .line 316
    .line 317
    move-result-wide v14

    .line 318
    :goto_5
    move-object/from16 v29, v0

    .line 319
    .line 320
    goto :goto_6

    .line 321
    :cond_9
    move/from16 v27, v15

    .line 322
    .line 323
    const v14, 0x7fffffff

    .line 324
    .line 325
    .line 326
    invoke-interface {v8, v14}, Lm1/u;->v(I)I

    .line 327
    .line 328
    .line 329
    move-result v15

    .line 330
    invoke-interface {v8, v15}, Lm1/u;->o(I)I

    .line 331
    .line 332
    .line 333
    move-result v14

    .line 334
    invoke-static {v15, v14}, LF/h;->a(II)J

    .line 335
    .line 336
    .line 337
    move-result-wide v14

    .line 338
    goto :goto_5

    .line 339
    :goto_6
    new-instance v0, LF/h;

    .line 340
    .line 341
    invoke-direct {v0, v14, v15}, LF/h;-><init>(J)V

    .line 342
    .line 343
    .line 344
    goto :goto_7

    .line 345
    :cond_a
    move-object/from16 v29, v0

    .line 346
    .line 347
    move/from16 v27, v15

    .line 348
    .line 349
    const/4 v0, 0x0

    .line 350
    :goto_7
    const/16 v41, 0x20

    .line 351
    .line 352
    if-eqz v0, :cond_b

    .line 353
    .line 354
    iget-wide v14, v0, LF/h;->a:J

    .line 355
    .line 356
    shr-long v14, v14, v41

    .line 357
    .line 358
    long-to-int v14, v14

    .line 359
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 360
    .line 361
    .line 362
    move-result-object v14

    .line 363
    goto :goto_8

    .line 364
    :cond_b
    const/4 v14, 0x0

    .line 365
    :goto_8
    const-wide v42, 0xffffffffL

    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    move-object/from16 v44, v14

    .line 371
    .line 372
    if-eqz v0, :cond_c

    .line 373
    .line 374
    iget-wide v14, v0, LF/h;->a:J

    .line 375
    .line 376
    and-long v14, v14, v42

    .line 377
    .line 378
    long-to-int v14, v14

    .line 379
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 380
    .line 381
    .line 382
    move-result-object v14

    .line 383
    goto :goto_9

    .line 384
    :cond_c
    const/4 v14, 0x0

    .line 385
    :goto_9
    new-instance v15, LF/A;

    .line 386
    .line 387
    invoke-direct {v15}, LF/A;-><init>()V

    .line 388
    .line 389
    .line 390
    move-object/from16 v45, v14

    .line 391
    .line 392
    new-instance v14, LF/A;

    .line 393
    .line 394
    invoke-direct {v14}, LF/A;-><init>()V

    .line 395
    .line 396
    .line 397
    sget-object v16, LF/n;->a:[I

    .line 398
    .line 399
    move-object/from16 v35, v0

    .line 400
    .line 401
    new-instance v0, LF/C;

    .line 402
    .line 403
    move/from16 v46, v4

    .line 404
    .line 405
    const/4 v4, 0x0

    .line 406
    invoke-direct {v0, v4}, LF/C;-><init>(Ljava/lang/Object;)V

    .line 407
    .line 408
    .line 409
    new-instance v47, LS/M;

    .line 410
    .line 411
    iget v4, v3, LS/a0;->f:I

    .line 412
    .line 413
    move/from16 v20, v4

    .line 414
    .line 415
    iget-object v4, v3, LS/a0;->g:LS/W;

    .line 416
    .line 417
    move-object/from16 v17, v4

    .line 418
    .line 419
    move-object/from16 v16, v47

    .line 420
    .line 421
    invoke-direct/range {v16 .. v22}, LS/M;-><init>(LS/W;JIII)V

    .line 422
    .line 423
    .line 424
    move/from16 v4, v21

    .line 425
    .line 426
    move/from16 v16, v22

    .line 427
    .line 428
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 429
    .line 430
    .line 431
    move-result v31

    .line 432
    invoke-static {v1, v5}, LF/h;->a(II)J

    .line 433
    .line 434
    .line 435
    move-result-wide v33

    .line 436
    const/16 v39, 0x0

    .line 437
    .line 438
    const/16 v40, 0x0

    .line 439
    .line 440
    const/16 v32, 0x0

    .line 441
    .line 442
    const/16 v36, 0x0

    .line 443
    .line 444
    const/16 v37, 0x0

    .line 445
    .line 446
    const/16 v38, 0x0

    .line 447
    .line 448
    move/from16 v25, v1

    .line 449
    .line 450
    move-object/from16 v30, v47

    .line 451
    .line 452
    invoke-virtual/range {v30 .. v40}, LS/M;->b(ZIJLF/h;IIIZZ)LS/M$b;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    move/from16 v30, v4

    .line 457
    .line 458
    iget-boolean v4, v1, LS/M$b;->b:Z

    .line 459
    .line 460
    if-eqz v4, :cond_e

    .line 461
    .line 462
    if-eqz v35, :cond_d

    .line 463
    .line 464
    move/from16 v22, p2

    .line 465
    .line 466
    goto :goto_a

    .line 467
    :cond_d
    const/16 v22, 0x0

    .line 468
    .line 469
    :goto_a
    const/16 v23, -0x1

    .line 470
    .line 471
    const/16 v24, 0x0

    .line 472
    .line 473
    const/16 v26, 0x0

    .line 474
    .line 475
    move-object/from16 v21, v1

    .line 476
    .line 477
    move-object/from16 v20, v47

    .line 478
    .line 479
    invoke-virtual/range {v20 .. v26}, LS/M;->a(LS/M$b;ZIIII)LS/M$a;

    .line 480
    .line 481
    .line 482
    move-result-object v4

    .line 483
    :goto_b
    move/from16 v1, v25

    .line 484
    .line 485
    goto :goto_c

    .line 486
    :cond_e
    move-object/from16 v21, v1

    .line 487
    .line 488
    const/4 v4, 0x0

    .line 489
    goto :goto_b

    .line 490
    :goto_c
    move-object/from16 v22, v0

    .line 491
    .line 492
    move-object/from16 v24, v4

    .line 493
    .line 494
    move/from16 v20, v5

    .line 495
    .line 496
    move-object v0, v8

    .line 497
    move-object/from16 v31, v14

    .line 498
    .line 499
    move-object/from16 v25, v15

    .line 500
    .line 501
    move-object/from16 v4, v21

    .line 502
    .line 503
    move/from16 v8, v46

    .line 504
    .line 505
    const/4 v15, 0x0

    .line 506
    const/16 v23, 0x0

    .line 507
    .line 508
    const/16 v26, 0x0

    .line 509
    .line 510
    const/16 v50, 0x0

    .line 511
    .line 512
    const/16 v54, 0x0

    .line 513
    .line 514
    move/from16 v21, v1

    .line 515
    .line 516
    move/from16 v14, v20

    .line 517
    .line 518
    const/4 v5, 0x0

    .line 519
    :goto_d
    iget-boolean v4, v4, LS/M$b;->b:Z

    .line 520
    .line 521
    if-nez v4, :cond_1e

    .line 522
    .line 523
    if-eqz v0, :cond_1e

    .line 524
    .line 525
    invoke-static/range {v44 .. v44}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 526
    .line 527
    .line 528
    invoke-virtual/range {v44 .. v44}, Ljava/lang/Integer;->intValue()I

    .line 529
    .line 530
    .line 531
    move-result v4

    .line 532
    invoke-static/range {v45 .. v45}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 533
    .line 534
    .line 535
    move/from16 v32, v4

    .line 536
    .line 537
    invoke-virtual/range {v45 .. v45}, Ljava/lang/Integer;->intValue()I

    .line 538
    .line 539
    .line 540
    move-result v4

    .line 541
    move/from16 v33, v1

    .line 542
    .line 543
    add-int v1, v23, v32

    .line 544
    .line 545
    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    .line 546
    .line 547
    .line 548
    move-result v55

    .line 549
    sub-int v4, v21, v32

    .line 550
    .line 551
    add-int/lit8 v5, v15, 0x1

    .line 552
    .line 553
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 554
    .line 555
    .line 556
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 557
    .line 558
    .line 559
    move-object/from16 v21, v0

    .line 560
    .line 561
    iget-object v0, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 562
    .line 563
    invoke-virtual {v7, v15, v0}, LF/B;->i(ILjava/lang/Object;)V

    .line 564
    .line 565
    .line 566
    invoke-interface/range {v21 .. v21}, Lm1/u;->d()Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    move-result-object v0

    .line 570
    instance-of v0, v0, LS/X0;

    .line 571
    .line 572
    sub-int v0, v5, v26

    .line 573
    .line 574
    const v15, 0x7fffffff

    .line 575
    .line 576
    .line 577
    if-ge v0, v15, :cond_f

    .line 578
    .line 579
    move/from16 v15, p2

    .line 580
    .line 581
    goto :goto_e

    .line 582
    :cond_f
    const/4 v15, 0x0

    .line 583
    :goto_e
    if-eqz v13, :cond_14

    .line 584
    .line 585
    if-eqz v15, :cond_11

    .line 586
    .line 587
    sub-int v21, v4, v30

    .line 588
    .line 589
    move/from16 v49, v0

    .line 590
    .line 591
    if-gez v21, :cond_10

    .line 592
    .line 593
    const/4 v0, 0x0

    .line 594
    goto :goto_f

    .line 595
    :cond_10
    move/from16 v0, v21

    .line 596
    .line 597
    goto :goto_f

    .line 598
    :cond_11
    move/from16 v49, v0

    .line 599
    .line 600
    move/from16 v0, v33

    .line 601
    .line 602
    :goto_f
    invoke-interface {v6, v0}, LO1/c;->q1(I)F

    .line 603
    .line 604
    .line 605
    if-eqz v15, :cond_12

    .line 606
    .line 607
    move v0, v14

    .line 608
    goto :goto_10

    .line 609
    :cond_12
    sub-int v0, v14, v55

    .line 610
    .line 611
    sub-int v0, v0, v16

    .line 612
    .line 613
    if-gez v0, :cond_13

    .line 614
    .line 615
    const/4 v0, 0x0

    .line 616
    :cond_13
    :goto_10
    invoke-interface {v6, v0}, LO1/c;->q1(I)F

    .line 617
    .line 618
    .line 619
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 620
    .line 621
    goto :goto_11

    .line 622
    :cond_14
    move/from16 v49, v0

    .line 623
    .line 624
    :goto_11
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 625
    .line 626
    .line 627
    move-result v0

    .line 628
    if-nez v0, :cond_15

    .line 629
    .line 630
    const/4 v0, 0x0

    .line 631
    :goto_12
    const/4 v15, 0x0

    .line 632
    goto :goto_13

    .line 633
    :cond_15
    invoke-static {v2, v13}, LS/S;->d(Ljava/util/Iterator;LD0/n;)Lm1/Z;

    .line 634
    .line 635
    .line 636
    move-result-object v0

    .line 637
    goto :goto_12

    .line 638
    :goto_13
    iput-object v15, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 639
    .line 640
    if-eqz v0, :cond_17

    .line 641
    .line 642
    invoke-static {v0}, Lcom/apple/android/music/library3/X0;->d(Lm1/u;)LS/X0;

    .line 643
    .line 644
    .line 645
    move-result-object v21

    .line 646
    invoke-static/range {v21 .. v21}, Lcom/apple/android/music/library3/X0;->e(LS/X0;)F

    .line 647
    .line 648
    .line 649
    move-result v21

    .line 650
    cmpg-float v21, v21, v27

    .line 651
    .line 652
    if-nez v21, :cond_16

    .line 653
    .line 654
    invoke-static {v0}, Lcom/apple/android/music/library3/X0;->d(Lm1/u;)LS/X0;

    .line 655
    .line 656
    .line 657
    invoke-interface {v0, v11, v12}, Lm1/Z;->z(J)Lm1/y0;

    .line 658
    .line 659
    .line 660
    move-result-object v15

    .line 661
    iput-object v15, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 662
    .line 663
    sget-object v21, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 664
    .line 665
    move-object/from16 v21, v2

    .line 666
    .line 667
    invoke-interface {v3, v15}, LS/Y;->d(Lm1/y0;)I

    .line 668
    .line 669
    .line 670
    move-result v2

    .line 671
    invoke-interface {v3, v15}, LS/Y;->a(Lm1/y0;)I

    .line 672
    .line 673
    .line 674
    move-result v15

    .line 675
    invoke-static {v2, v15}, LF/h;->a(II)J

    .line 676
    .line 677
    .line 678
    move-result-wide v34

    .line 679
    :goto_14
    move-object/from16 v23, v0

    .line 680
    .line 681
    move-object v15, v3

    .line 682
    move-wide/from16 v2, v34

    .line 683
    .line 684
    goto :goto_15

    .line 685
    :cond_16
    move-object/from16 v21, v2

    .line 686
    .line 687
    const v15, 0x7fffffff

    .line 688
    .line 689
    .line 690
    invoke-interface {v0, v15}, Lm1/u;->v(I)I

    .line 691
    .line 692
    .line 693
    move-result v2

    .line 694
    invoke-interface {v0, v2}, Lm1/u;->o(I)I

    .line 695
    .line 696
    .line 697
    move-result v15

    .line 698
    invoke-static {v2, v15}, LF/h;->a(II)J

    .line 699
    .line 700
    .line 701
    move-result-wide v34

    .line 702
    goto :goto_14

    .line 703
    :goto_15
    new-instance v0, LF/h;

    .line 704
    .line 705
    invoke-direct {v0, v2, v3}, LF/h;-><init>(J)V

    .line 706
    .line 707
    .line 708
    goto :goto_16

    .line 709
    :cond_17
    move-object/from16 v23, v0

    .line 710
    .line 711
    move-object/from16 v21, v2

    .line 712
    .line 713
    move-object v15, v3

    .line 714
    const/4 v0, 0x0

    .line 715
    :goto_16
    if-eqz v0, :cond_18

    .line 716
    .line 717
    iget-wide v2, v0, LF/h;->a:J

    .line 718
    .line 719
    shr-long v2, v2, v41

    .line 720
    .line 721
    long-to-int v2, v2

    .line 722
    add-int v2, v2, v30

    .line 723
    .line 724
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 725
    .line 726
    .line 727
    move-result-object v2

    .line 728
    goto :goto_17

    .line 729
    :cond_18
    const/4 v2, 0x0

    .line 730
    :goto_17
    move-object/from16 v32, v2

    .line 731
    .line 732
    if-eqz v0, :cond_19

    .line 733
    .line 734
    iget-wide v2, v0, LF/h;->a:J

    .line 735
    .line 736
    and-long v2, v2, v42

    .line 737
    .line 738
    long-to-int v2, v2

    .line 739
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 740
    .line 741
    .line 742
    move-result-object v2

    .line 743
    move-object/from16 v45, v2

    .line 744
    .line 745
    goto :goto_18

    .line 746
    :cond_19
    const/16 v45, 0x0

    .line 747
    .line 748
    :goto_18
    invoke-interface/range {v21 .. v21}, Ljava/util/Iterator;->hasNext()Z

    .line 749
    .line 750
    .line 751
    move-result v48

    .line 752
    move/from16 v53, v50

    .line 753
    .line 754
    invoke-static {v4, v14}, LF/h;->a(II)J

    .line 755
    .line 756
    .line 757
    move-result-wide v50

    .line 758
    if-nez v0, :cond_1a

    .line 759
    .line 760
    move-object/from16 v34, v0

    .line 761
    .line 762
    const/16 v52, 0x0

    .line 763
    .line 764
    goto :goto_19

    .line 765
    :cond_1a
    invoke-static/range {v32 .. v32}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 766
    .line 767
    .line 768
    invoke-virtual/range {v32 .. v32}, Ljava/lang/Integer;->intValue()I

    .line 769
    .line 770
    .line 771
    move-result v2

    .line 772
    invoke-static/range {v45 .. v45}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 773
    .line 774
    .line 775
    invoke-virtual/range {v45 .. v45}, Ljava/lang/Integer;->intValue()I

    .line 776
    .line 777
    .line 778
    move-result v3

    .line 779
    invoke-static {v2, v3}, LF/h;->a(II)J

    .line 780
    .line 781
    .line 782
    move-result-wide v2

    .line 783
    move-object/from16 v34, v0

    .line 784
    .line 785
    new-instance v0, LF/h;

    .line 786
    .line 787
    invoke-direct {v0, v2, v3}, LF/h;-><init>(J)V

    .line 788
    .line 789
    .line 790
    move-object/from16 v52, v0

    .line 791
    .line 792
    :goto_19
    const/16 v56, 0x0

    .line 793
    .line 794
    const/16 v57, 0x0

    .line 795
    .line 796
    invoke-virtual/range {v47 .. v57}, LS/M;->b(ZIJLF/h;IIIZZ)LS/M$b;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    move/from16 v2, v55

    .line 801
    .line 802
    iget-boolean v3, v0, LS/M$b;->a:Z

    .line 803
    .line 804
    if-eqz v3, :cond_1d

    .line 805
    .line 806
    invoke-static {v8, v1}, Ljava/lang/Math;->max(II)I

    .line 807
    .line 808
    .line 809
    move-result v1

    .line 810
    move/from16 v3, v33

    .line 811
    .line 812
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    .line 813
    .line 814
    .line 815
    move-result v1

    .line 816
    add-int v51, v54, v2

    .line 817
    .line 818
    move/from16 v50, v53

    .line 819
    .line 820
    move/from16 v53, v49

    .line 821
    .line 822
    if-eqz v34, :cond_1b

    .line 823
    .line 824
    move/from16 v49, p2

    .line 825
    .line 826
    :goto_1a
    move-object/from16 v48, v0

    .line 827
    .line 828
    move/from16 v52, v4

    .line 829
    .line 830
    goto :goto_1b

    .line 831
    :cond_1b
    const/16 v49, 0x0

    .line 832
    .line 833
    goto :goto_1a

    .line 834
    :goto_1b
    invoke-virtual/range {v47 .. v53}, LS/M;->a(LS/M$b;ZIIII)LS/M$a;

    .line 835
    .line 836
    .line 837
    move-result-object v0

    .line 838
    move-object/from16 v4, v31

    .line 839
    .line 840
    move/from16 v53, v50

    .line 841
    .line 842
    invoke-virtual {v4, v2}, LF/A;->e(I)V

    .line 843
    .line 844
    .line 845
    sub-int v2, v20, v51

    .line 846
    .line 847
    sub-int v14, v2, v16

    .line 848
    .line 849
    move-object/from16 v2, v25

    .line 850
    .line 851
    invoke-virtual {v2, v5}, LF/A;->e(I)V

    .line 852
    .line 853
    .line 854
    if-eqz v32, :cond_1c

    .line 855
    .line 856
    invoke-virtual/range {v32 .. v32}, Ljava/lang/Integer;->intValue()I

    .line 857
    .line 858
    .line 859
    move-result v8

    .line 860
    sub-int v8, v8, v30

    .line 861
    .line 862
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 863
    .line 864
    .line 865
    move-result-object v8

    .line 866
    goto :goto_1c

    .line 867
    :cond_1c
    const/4 v8, 0x0

    .line 868
    :goto_1c
    add-int/lit8 v50, v53, 0x1

    .line 869
    .line 870
    add-int v54, v51, v16

    .line 871
    .line 872
    move-object/from16 v24, v0

    .line 873
    .line 874
    move-object v0, v2

    .line 875
    move/from16 v52, v3

    .line 876
    .line 877
    move/from16 v26, v5

    .line 878
    .line 879
    move-object/from16 v44, v8

    .line 880
    .line 881
    const/4 v2, 0x0

    .line 882
    move v8, v1

    .line 883
    const/4 v1, 0x0

    .line 884
    goto :goto_1d

    .line 885
    :cond_1d
    move-object/from16 v48, v0

    .line 886
    .line 887
    move/from16 v52, v4

    .line 888
    .line 889
    move-object/from16 v0, v25

    .line 890
    .line 891
    move-object/from16 v4, v31

    .line 892
    .line 893
    move/from16 v3, v33

    .line 894
    .line 895
    move-object/from16 v44, v32

    .line 896
    .line 897
    move/from16 v50, v53

    .line 898
    .line 899
    :goto_1d
    move-object/from16 v25, v0

    .line 900
    .line 901
    move-object/from16 v31, v4

    .line 902
    .line 903
    move-object/from16 v0, v23

    .line 904
    .line 905
    move-object/from16 v4, v48

    .line 906
    .line 907
    move/from16 v23, v1

    .line 908
    .line 909
    move v1, v3

    .line 910
    move-object v3, v15

    .line 911
    move v15, v5

    .line 912
    move v5, v2

    .line 913
    move-object/from16 v2, v21

    .line 914
    .line 915
    move/from16 v21, v52

    .line 916
    .line 917
    goto/16 :goto_d

    .line 918
    .line 919
    :cond_1e
    move-object v15, v3

    .line 920
    move-object/from16 v0, v25

    .line 921
    .line 922
    move-object/from16 v4, v31

    .line 923
    .line 924
    if-eqz v24, :cond_20

    .line 925
    .line 926
    move-object/from16 v1, v24

    .line 927
    .line 928
    iget-object v2, v1, LS/M$a;->a:Lm1/Z;

    .line 929
    .line 930
    invoke-virtual {v10, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 931
    .line 932
    .line 933
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 934
    .line 935
    .line 936
    move-result v2

    .line 937
    add-int/lit8 v2, v2, -0x1

    .line 938
    .line 939
    iget-object v3, v1, LS/M$a;->b:Lm1/y0;

    .line 940
    .line 941
    invoke-virtual {v7, v2, v3}, LF/B;->i(ILjava/lang/Object;)V

    .line 942
    .line 943
    .line 944
    iget v2, v0, LF/i;->b:I

    .line 945
    .line 946
    add-int/lit8 v2, v2, -0x1

    .line 947
    .line 948
    iget-boolean v3, v1, LS/M$a;->d:Z

    .line 949
    .line 950
    iget-wide v11, v1, LS/M$a;->c:J

    .line 951
    .line 952
    if-eqz v3, :cond_1f

    .line 953
    .line 954
    invoke-virtual {v4, v2}, LF/i;->b(I)I

    .line 955
    .line 956
    .line 957
    move-result v1

    .line 958
    and-long v11, v11, v42

    .line 959
    .line 960
    long-to-int v3, v11

    .line 961
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 962
    .line 963
    .line 964
    move-result v1

    .line 965
    invoke-virtual {v4, v2, v1}, LF/A;->i(II)V

    .line 966
    .line 967
    .line 968
    invoke-virtual {v0}, LF/i;->c()I

    .line 969
    .line 970
    .line 971
    move-result v1

    .line 972
    add-int/lit8 v1, v1, 0x1

    .line 973
    .line 974
    invoke-virtual {v0, v2, v1}, LF/A;->i(II)V

    .line 975
    .line 976
    .line 977
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 978
    .line 979
    goto :goto_1e

    .line 980
    :cond_1f
    and-long v1, v11, v42

    .line 981
    .line 982
    long-to-int v1, v1

    .line 983
    invoke-virtual {v4, v1}, LF/A;->e(I)V

    .line 984
    .line 985
    .line 986
    invoke-virtual {v0}, LF/i;->c()I

    .line 987
    .line 988
    .line 989
    move-result v1

    .line 990
    add-int/lit8 v1, v1, 0x1

    .line 991
    .line 992
    invoke-virtual {v0, v1}, LF/A;->e(I)V

    .line 993
    .line 994
    .line 995
    :cond_20
    :goto_1e
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 996
    .line 997
    .line 998
    move-result v1

    .line 999
    move/from16 v46, v8

    .line 1000
    .line 1001
    new-array v8, v1, [Lm1/y0;

    .line 1002
    .line 1003
    const/4 v2, 0x0

    .line 1004
    :goto_1f
    if-ge v2, v1, :cond_21

    .line 1005
    .line 1006
    invoke-virtual {v7, v2}, LF/k;->b(I)Ljava/lang/Object;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v3

    .line 1010
    aput-object v3, v8, v2

    .line 1011
    .line 1012
    add-int/lit8 v2, v2, 0x1

    .line 1013
    .line 1014
    goto :goto_1f

    .line 1015
    :cond_21
    iget v13, v0, LF/i;->b:I

    .line 1016
    .line 1017
    new-array v11, v13, [I

    .line 1018
    .line 1019
    new-array v14, v13, [I

    .line 1020
    .line 1021
    iget-object v0, v0, LF/i;->a:[I

    .line 1022
    .line 1023
    move/from16 v1, v46

    .line 1024
    .line 1025
    const/4 v9, 0x0

    .line 1026
    const/4 v12, 0x0

    .line 1027
    const/16 v16, 0x0

    .line 1028
    .line 1029
    :goto_20
    if-ge v12, v13, :cond_24

    .line 1030
    .line 1031
    move-object v7, v10

    .line 1032
    aget v10, v0, v12

    .line 1033
    .line 1034
    invoke-virtual {v4, v12}, LF/i;->b(I)I

    .line 1035
    .line 1036
    .line 1037
    move-result v2

    .line 1038
    move-object/from16 v3, v22

    .line 1039
    .line 1040
    invoke-virtual {v3, v12}, LF/m;->a(I)Z

    .line 1041
    .line 1042
    .line 1043
    move-result v5

    .line 1044
    if-eqz v5, :cond_22

    .line 1045
    .line 1046
    const v5, 0x7fffffff

    .line 1047
    .line 1048
    .line 1049
    goto :goto_21

    .line 1050
    :cond_22
    invoke-static/range {p3 .. p4}, LO1/a;->g(J)I

    .line 1051
    .line 1052
    .line 1053
    move-result v2

    .line 1054
    const v5, 0x7fffffff

    .line 1055
    .line 1056
    .line 1057
    if-ne v2, v5, :cond_23

    .line 1058
    .line 1059
    move v2, v5

    .line 1060
    goto :goto_21

    .line 1061
    :cond_23
    invoke-static/range {p3 .. p4}, LO1/a;->g(J)I

    .line 1062
    .line 1063
    .line 1064
    move-result v2

    .line 1065
    sub-int v2, v2, v16

    .line 1066
    .line 1067
    :goto_21
    invoke-static/range {p3 .. p4}, LO1/a;->i(J)I

    .line 1068
    .line 1069
    .line 1070
    move-result v17

    .line 1071
    move-object/from16 v22, v3

    .line 1072
    .line 1073
    invoke-static/range {p3 .. p4}, LO1/a;->h(J)I

    .line 1074
    .line 1075
    .line 1076
    move-result v3

    .line 1077
    move-object/from16 v31, v4

    .line 1078
    .line 1079
    move/from16 v28, v5

    .line 1080
    .line 1081
    move/from16 v5, v30

    .line 1082
    .line 1083
    move v4, v2

    .line 1084
    move/from16 v2, v17

    .line 1085
    .line 1086
    move-object/from16 v17, v0

    .line 1087
    .line 1088
    move-object v0, v15

    .line 1089
    move-object/from16 v15, v29

    .line 1090
    .line 1091
    invoke-static/range {v0 .. v12}, LNj/u0;->n(LS/W0;IIIIILm1/d0;Ljava/util/List;[Lm1/y0;II[II)Lm1/b0;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v2

    .line 1095
    move/from16 v21, v5

    .line 1096
    .line 1097
    invoke-interface {v2}, Lm1/b0;->g()I

    .line 1098
    .line 1099
    .line 1100
    move-result v3

    .line 1101
    invoke-interface {v2}, Lm1/b0;->e()I

    .line 1102
    .line 1103
    .line 1104
    move-result v4

    .line 1105
    aput v4, v14, v12

    .line 1106
    .line 1107
    add-int v16, v16, v4

    .line 1108
    .line 1109
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 1110
    .line 1111
    .line 1112
    move-result v1

    .line 1113
    invoke-virtual {v15, v2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 1114
    .line 1115
    .line 1116
    add-int/lit8 v12, v12, 0x1

    .line 1117
    .line 1118
    move v9, v10

    .line 1119
    move-object/from16 v29, v15

    .line 1120
    .line 1121
    move/from16 v30, v21

    .line 1122
    .line 1123
    move-object/from16 v4, v31

    .line 1124
    .line 1125
    move-object v15, v0

    .line 1126
    move-object v10, v7

    .line 1127
    move-object/from16 v0, v17

    .line 1128
    .line 1129
    goto :goto_20

    .line 1130
    :cond_24
    move-object v0, v15

    .line 1131
    move-object/from16 v15, v29

    .line 1132
    .line 1133
    iget v2, v15, LB0/c;->c:I

    .line 1134
    .line 1135
    if-nez v2, :cond_25

    .line 1136
    .line 1137
    const/4 v1, 0x0

    .line 1138
    const/16 v16, 0x0

    .line 1139
    .line 1140
    :cond_25
    iget-object v0, v0, LS/a0;->b:LS/e$m;

    .line 1141
    .line 1142
    invoke-interface {v0}, LS/e$m;->a()F

    .line 1143
    .line 1144
    .line 1145
    move-result v2

    .line 1146
    invoke-interface {v6, v2}, LO1/c;->x0(F)I

    .line 1147
    .line 1148
    .line 1149
    move-result v2

    .line 1150
    iget v3, v15, LB0/c;->c:I

    .line 1151
    .line 1152
    add-int/lit8 v3, v3, -0x1

    .line 1153
    .line 1154
    mul-int/2addr v3, v2

    .line 1155
    add-int v3, v3, v16

    .line 1156
    .line 1157
    invoke-static/range {v18 .. v19}, LO1/a;->i(J)I

    .line 1158
    .line 1159
    .line 1160
    move-result v2

    .line 1161
    invoke-static/range {v18 .. v19}, LO1/a;->g(J)I

    .line 1162
    .line 1163
    .line 1164
    move-result v4

    .line 1165
    if-ge v3, v2, :cond_26

    .line 1166
    .line 1167
    move v3, v2

    .line 1168
    :cond_26
    if-le v3, v4, :cond_27

    .line 1169
    .line 1170
    goto :goto_22

    .line 1171
    :cond_27
    move v4, v3

    .line 1172
    :goto_22
    invoke-interface {v0, v6, v4, v14, v11}, LS/e$m;->b(LO1/c;I[I[I)V

    .line 1173
    .line 1174
    .line 1175
    invoke-static/range {v18 .. v19}, LO1/a;->j(J)I

    .line 1176
    .line 1177
    .line 1178
    move-result v0

    .line 1179
    invoke-static/range {v18 .. v19}, LO1/a;->h(J)I

    .line 1180
    .line 1181
    .line 1182
    move-result v2

    .line 1183
    if-ge v1, v0, :cond_28

    .line 1184
    .line 1185
    move v1, v0

    .line 1186
    :cond_28
    if-le v1, v2, :cond_29

    .line 1187
    .line 1188
    goto :goto_23

    .line 1189
    :cond_29
    move v2, v1

    .line 1190
    :goto_23
    new-instance v0, LS/Q;

    .line 1191
    .line 1192
    const/4 v1, 0x0

    .line 1193
    invoke-direct {v0, v15, v1}, LS/Q;-><init>(Ljava/lang/Object;I)V

    .line 1194
    .line 1195
    .line 1196
    move-object/from16 v3, p0

    .line 1197
    .line 1198
    invoke-interface {v6, v2, v4, v3, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v0

    .line 1202
    goto :goto_25

    .line 1203
    :goto_24
    new-instance v0, LI/H0;

    .line 1204
    .line 1205
    move/from16 v2, p2

    .line 1206
    .line 1207
    invoke-direct {v0, v2}, LI/H0;-><init>(I)V

    .line 1208
    .line 1209
    .line 1210
    invoke-interface {v6, v1, v1, v3, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v0

    .line 1214
    :goto_25
    return-object v0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/j0;->a:LS/a0;

    .line 2
    .line 3
    invoke-virtual {p0}, LS/a0;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final j(Lm1/v;Ljava/util/List;I)I
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lo1/X;->a(Lm1/v;)Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, Lm1/j0;->a:LS/a0;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    invoke-static {p0, p2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/util/List;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lm1/u;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object p0, v1

    .line 28
    :goto_0
    const/4 v2, 0x2

    .line 29
    invoke-static {v2, p2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Ljava/util/List;

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lm1/u;

    .line 42
    .line 43
    :cond_1
    const/16 v2, 0xd

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-static {p3, v3, v2}, LO1/b;->b(III)J

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    iget-object v4, v0, LS/a0;->g:LS/W;

    .line 51
    .line 52
    invoke-virtual {v4, p0, v1, v2, v3}, LS/W;->b(Lm1/u;Lm1/u;J)V

    .line 53
    .line 54
    .line 55
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 56
    .line 57
    invoke-static {p2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    check-cast p2, Ljava/util/List;

    .line 62
    .line 63
    if-nez p2, :cond_2

    .line 64
    .line 65
    move-object v1, p0

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    move-object v1, p2

    .line 68
    :goto_1
    iget p0, v0, LS/a0;->c:F

    .line 69
    .line 70
    invoke-interface {p1, p0}, LO1/c;->x0(F)I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    iget p0, v0, LS/a0;->e:F

    .line 75
    .line 76
    invoke-interface {p1, p0}, LO1/c;->x0(F)I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    iget-object v6, v0, LS/a0;->g:LS/W;

    .line 81
    .line 82
    iget v5, v0, LS/a0;->f:I

    .line 83
    .line 84
    move v2, p3

    .line 85
    invoke-virtual/range {v0 .. v6}, LS/a0;->g(Ljava/util/List;IIIILS/W;)I

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    return p0
.end method

.method public final k(Lm1/v;Ljava/util/List;I)I
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lo1/X;->a(Lm1/v;)Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, Lm1/j0;->a:LS/a0;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    invoke-static {p0, p2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/util/List;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lm1/u;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object p0, v1

    .line 28
    :goto_0
    const/4 v2, 0x2

    .line 29
    invoke-static {v2, p2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Ljava/util/List;

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lm1/u;

    .line 42
    .line 43
    :cond_1
    const/16 v2, 0xd

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-static {p3, v3, v2}, LO1/b;->b(III)J

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    iget-object v4, v0, LS/a0;->g:LS/W;

    .line 51
    .line 52
    invoke-virtual {v4, p0, v1, v2, v3}, LS/W;->b(Lm1/u;Lm1/u;J)V

    .line 53
    .line 54
    .line 55
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 56
    .line 57
    invoke-static {p2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    check-cast p2, Ljava/util/List;

    .line 62
    .line 63
    if-nez p2, :cond_2

    .line 64
    .line 65
    move-object v1, p0

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    move-object v1, p2

    .line 68
    :goto_1
    iget p0, v0, LS/a0;->c:F

    .line 69
    .line 70
    invoke-interface {p1, p0}, LO1/c;->x0(F)I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    iget p0, v0, LS/a0;->e:F

    .line 75
    .line 76
    invoke-interface {p1, p0}, LO1/c;->x0(F)I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    iget-object v6, v0, LS/a0;->g:LS/W;

    .line 81
    .line 82
    iget v5, v0, LS/a0;->f:I

    .line 83
    .line 84
    move v2, p3

    .line 85
    invoke-virtual/range {v0 .. v6}, LS/a0;->g(Ljava/util/List;IIIILS/W;)I

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    return p0
.end method

.method public final l(Lm1/v;Ljava/util/List;I)I
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/v;",
            "Ljava/util/List<",
            "+",
            "Lm1/u;",
            ">;I)I"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lo1/X;->a(Lm1/v;)Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object p0, p0, Lm1/j0;->a:LS/a0;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-static {v0, p2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/util/List;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lm1/u;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v0, v1

    .line 28
    :goto_0
    const/4 v2, 0x2

    .line 29
    invoke-static {v2, p2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Ljava/util/List;

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lm1/u;

    .line 42
    .line 43
    :cond_1
    const/4 v2, 0x7

    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-static {v3, p3, v2}, LO1/b;->b(III)J

    .line 46
    .line 47
    .line 48
    move-result-wide v2

    .line 49
    iget-object v4, p0, LS/a0;->g:LS/W;

    .line 50
    .line 51
    invoke-virtual {v4, v0, v1, v2, v3}, LS/W;->b(Lm1/u;Lm1/u;J)V

    .line 52
    .line 53
    .line 54
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 55
    .line 56
    invoke-static {p2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    check-cast p2, Ljava/util/List;

    .line 61
    .line 62
    if-nez p2, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    move-object v0, p2

    .line 66
    :goto_1
    iget p2, p0, LS/a0;->c:F

    .line 67
    .line 68
    invoke-interface {p1, p2}, LO1/c;->x0(F)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    move-object p0, v0

    .line 76
    check-cast p0, Ljava/util/Collection;

    .line 77
    .line 78
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    const/4 p2, 0x0

    .line 83
    move v1, p2

    .line 84
    move v2, v1

    .line 85
    move v3, v2

    .line 86
    move v4, v3

    .line 87
    :goto_2
    if-ge v1, p0, :cond_5

    .line 88
    .line 89
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    check-cast v5, Lm1/u;

    .line 94
    .line 95
    invoke-interface {v5, p3}, Lm1/u;->x(I)I

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    add-int/2addr v5, p1

    .line 100
    add-int/lit8 v6, v1, 0x1

    .line 101
    .line 102
    sub-int v7, v6, v3

    .line 103
    .line 104
    const v8, 0x7fffffff

    .line 105
    .line 106
    .line 107
    if-eq v7, v8, :cond_4

    .line 108
    .line 109
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    if-ne v6, v7, :cond_3

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_3
    add-int/2addr v4, v5

    .line 117
    goto :goto_4

    .line 118
    :cond_4
    :goto_3
    add-int/2addr v4, v5

    .line 119
    sub-int/2addr v4, p1

    .line 120
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    move v4, p2

    .line 125
    move v3, v1

    .line 126
    :goto_4
    move v1, v6

    .line 127
    goto :goto_2

    .line 128
    :cond_5
    return v2
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "MultiContentMeasurePolicyImpl(measurePolicy="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lm1/j0;->a:LS/a0;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 p0, 0x29

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
