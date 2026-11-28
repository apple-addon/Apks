.class public final LA1/E;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a([FII)F
    .locals 0

    .line 1
    sub-int/2addr p1, p2

    .line 2
    mul-int/lit8 p1, p1, 0x2

    .line 3
    .line 4
    add-int/lit8 p1, p1, 0x1

    .line 5
    .line 6
    aget p0, p0, p1

    .line 7
    .line 8
    return p0
.end method

.method public static final b(LA1/D;Landroid/text/Layout;LA1/o;ILandroid/graphics/RectF;LB1/c;Lz1/a;Z)I
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineTop(I)I

    .line 16
    .line 17
    .line 18
    move-result v7

    .line 19
    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineBottom(I)I

    .line 20
    .line 21
    .line 22
    move-result v8

    .line 23
    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineStart(I)I

    .line 24
    .line 25
    .line 26
    move-result v9

    .line 27
    invoke-virtual {v1, v3}, Landroid/text/Layout;->getLineEnd(I)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-ne v9, v1, :cond_1

    .line 32
    .line 33
    :cond_0
    const/4 v10, -0x1

    .line 34
    goto/16 :goto_1e

    .line 35
    .line 36
    :cond_1
    sub-int/2addr v1, v9

    .line 37
    mul-int/lit8 v1, v1, 0x2

    .line 38
    .line 39
    new-array v11, v1, [F

    .line 40
    .line 41
    iget-object v12, v0, LA1/D;->f:Landroid/text/Layout;

    .line 42
    .line 43
    invoke-virtual {v12, v3}, Landroid/text/Layout;->getLineStart(I)I

    .line 44
    .line 45
    .line 46
    move-result v13

    .line 47
    invoke-virtual {v0, v3}, LA1/D;->f(I)I

    .line 48
    .line 49
    .line 50
    move-result v14

    .line 51
    sub-int v15, v14, v13

    .line 52
    .line 53
    mul-int/lit8 v15, v15, 0x2

    .line 54
    .line 55
    if-lt v1, v15, :cond_2

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    const-string v1, "array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2"

    .line 59
    .line 60
    invoke-static {v1}, LF1/a;->a(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :goto_0
    new-instance v1, LA1/m;

    .line 64
    .line 65
    invoke-direct {v1, v0}, LA1/m;-><init>(LA1/D;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v12, v3}, Landroid/text/Layout;->getParagraphDirection(I)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    const/4 v15, 0x0

    .line 73
    const/4 v10, 0x1

    .line 74
    if-ne v0, v10, :cond_3

    .line 75
    .line 76
    move v0, v10

    .line 77
    goto :goto_1

    .line 78
    :cond_3
    move v0, v15

    .line 79
    :goto_1
    move/from16 v16, v15

    .line 80
    .line 81
    :goto_2
    if-ge v13, v14, :cond_7

    .line 82
    .line 83
    invoke-virtual {v12, v13}, Landroid/text/Layout;->isRtlCharAt(I)Z

    .line 84
    .line 85
    .line 86
    move-result v17

    .line 87
    if-eqz v0, :cond_4

    .line 88
    .line 89
    if-nez v17, :cond_4

    .line 90
    .line 91
    invoke-virtual {v1, v15, v15, v10, v13}, LA1/m;->a(ZZZI)F

    .line 92
    .line 93
    .line 94
    move-result v17

    .line 95
    add-int/lit8 v15, v13, 0x1

    .line 96
    .line 97
    invoke-virtual {v1, v10, v10, v10, v15}, LA1/m;->a(ZZZI)F

    .line 98
    .line 99
    .line 100
    move-result v15

    .line 101
    move/from16 v18, v0

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_4
    if-eqz v0, :cond_5

    .line 105
    .line 106
    if-eqz v17, :cond_5

    .line 107
    .line 108
    const/4 v15, 0x0

    .line 109
    invoke-virtual {v1, v15, v15, v15, v13}, LA1/m;->a(ZZZI)F

    .line 110
    .line 111
    .line 112
    move-result v17

    .line 113
    move/from16 v18, v0

    .line 114
    .line 115
    add-int/lit8 v0, v13, 0x1

    .line 116
    .line 117
    invoke-virtual {v1, v10, v10, v15, v0}, LA1/m;->a(ZZZI)F

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    move/from16 v15, v17

    .line 122
    .line 123
    move/from16 v17, v0

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_5
    move/from16 v18, v0

    .line 127
    .line 128
    const/4 v15, 0x0

    .line 129
    if-eqz v17, :cond_6

    .line 130
    .line 131
    invoke-virtual {v1, v15, v15, v10, v13}, LA1/m;->a(ZZZI)F

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    add-int/lit8 v15, v13, 0x1

    .line 136
    .line 137
    invoke-virtual {v1, v10, v10, v10, v15}, LA1/m;->a(ZZZI)F

    .line 138
    .line 139
    .line 140
    move-result v17

    .line 141
    :goto_3
    move v15, v0

    .line 142
    goto :goto_4

    .line 143
    :cond_6
    invoke-virtual {v1, v15, v15, v15, v13}, LA1/m;->a(ZZZI)F

    .line 144
    .line 145
    .line 146
    move-result v17

    .line 147
    add-int/lit8 v0, v13, 0x1

    .line 148
    .line 149
    invoke-virtual {v1, v10, v10, v15, v0}, LA1/m;->a(ZZZI)F

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    goto :goto_3

    .line 154
    :goto_4
    aput v17, v11, v16

    .line 155
    .line 156
    add-int/lit8 v0, v16, 0x1

    .line 157
    .line 158
    aput v15, v11, v0

    .line 159
    .line 160
    add-int/lit8 v16, v16, 0x2

    .line 161
    .line 162
    add-int/lit8 v13, v13, 0x1

    .line 163
    .line 164
    move/from16 v0, v18

    .line 165
    .line 166
    const/4 v15, 0x0

    .line 167
    goto :goto_2

    .line 168
    :cond_7
    iget-object v0, v2, LA1/o;->a:Landroid/text/Layout;

    .line 169
    .line 170
    invoke-virtual {v0, v3}, Landroid/text/Layout;->getLineStart(I)I

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    invoke-virtual {v0, v3}, Landroid/text/Layout;->getLineEnd(I)I

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    const/4 v15, 0x0

    .line 179
    invoke-virtual {v2, v1, v15}, LA1/o;->d(IZ)I

    .line 180
    .line 181
    .line 182
    move-result v12

    .line 183
    invoke-virtual {v2, v12}, LA1/o;->e(I)I

    .line 184
    .line 185
    .line 186
    move-result v13

    .line 187
    sub-int v14, v1, v13

    .line 188
    .line 189
    sub-int v13, v3, v13

    .line 190
    .line 191
    invoke-virtual {v2, v12}, LA1/o;->a(I)Ljava/text/Bidi;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    if-eqz v2, :cond_a

    .line 196
    .line 197
    invoke-virtual {v2, v14, v13}, Ljava/text/Bidi;->createLineBidi(II)Ljava/text/Bidi;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    if-nez v2, :cond_8

    .line 202
    .line 203
    goto :goto_7

    .line 204
    :cond_8
    invoke-virtual {v2}, Ljava/text/Bidi;->getRunCount()I

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    new-array v3, v0, [LA1/o$a;

    .line 209
    .line 210
    const/4 v15, 0x0

    .line 211
    :goto_5
    if-ge v15, v0, :cond_b

    .line 212
    .line 213
    new-instance v12, LA1/o$a;

    .line 214
    .line 215
    invoke-virtual {v2, v15}, Ljava/text/Bidi;->getRunStart(I)I

    .line 216
    .line 217
    .line 218
    move-result v13

    .line 219
    add-int/2addr v13, v1

    .line 220
    invoke-virtual {v2, v15}, Ljava/text/Bidi;->getRunLimit(I)I

    .line 221
    .line 222
    .line 223
    move-result v14

    .line 224
    add-int/2addr v14, v1

    .line 225
    invoke-virtual {v2, v15}, Ljava/text/Bidi;->getRunLevel(I)I

    .line 226
    .line 227
    .line 228
    move-result v16

    .line 229
    move/from16 p2, v0

    .line 230
    .line 231
    rem-int/lit8 v0, v16, 0x2

    .line 232
    .line 233
    if-ne v0, v10, :cond_9

    .line 234
    .line 235
    move v0, v10

    .line 236
    goto :goto_6

    .line 237
    :cond_9
    const/4 v0, 0x0

    .line 238
    :goto_6
    invoke-direct {v12, v13, v14, v0}, LA1/o$a;-><init>(IIZ)V

    .line 239
    .line 240
    .line 241
    aput-object v12, v3, v15

    .line 242
    .line 243
    add-int/lit8 v15, v15, 0x1

    .line 244
    .line 245
    move/from16 v0, p2

    .line 246
    .line 247
    goto :goto_5

    .line 248
    :cond_a
    :goto_7
    new-instance v2, LA1/o$a;

    .line 249
    .line 250
    invoke-virtual {v0, v1}, Landroid/text/Layout;->isRtlCharAt(I)Z

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    invoke-direct {v2, v1, v3, v0}, LA1/o$a;-><init>(IIZ)V

    .line 255
    .line 256
    .line 257
    filled-new-array {v2}, [LA1/o$a;

    .line 258
    .line 259
    .line 260
    move-result-object v3

    .line 261
    :cond_b
    if-eqz p7, :cond_c

    .line 262
    .line 263
    new-instance v0, Lui/f;

    .line 264
    .line 265
    array-length v1, v3

    .line 266
    sub-int/2addr v1, v10

    .line 267
    const/4 v15, 0x0

    .line 268
    invoke-direct {v0, v15, v1, v10}, Lui/d;-><init>(III)V

    .line 269
    .line 270
    .line 271
    goto :goto_8

    .line 272
    :cond_c
    const/4 v15, 0x0

    .line 273
    array-length v0, v3

    .line 274
    sub-int/2addr v0, v10

    .line 275
    new-instance v1, Lui/d;

    .line 276
    .line 277
    const/4 v2, -0x1

    .line 278
    invoke-direct {v1, v0, v15, v2}, Lui/d;-><init>(III)V

    .line 279
    .line 280
    .line 281
    move-object v0, v1

    .line 282
    :goto_8
    iget v1, v0, Lui/d;->a:I

    .line 283
    .line 284
    iget v2, v0, Lui/d;->b:I

    .line 285
    .line 286
    iget v0, v0, Lui/d;->c:I

    .line 287
    .line 288
    if-lez v0, :cond_d

    .line 289
    .line 290
    if-le v1, v2, :cond_e

    .line 291
    .line 292
    :cond_d
    if-gez v0, :cond_0

    .line 293
    .line 294
    if-gt v2, v1, :cond_0

    .line 295
    .line 296
    :cond_e
    :goto_9
    aget-object v12, v3, v1

    .line 297
    .line 298
    iget-boolean v13, v12, LA1/o$a;->c:Z

    .line 299
    .line 300
    iget v14, v12, LA1/o$a;->a:I

    .line 301
    .line 302
    iget v15, v12, LA1/o$a;->b:I

    .line 303
    .line 304
    if-eqz v13, :cond_f

    .line 305
    .line 306
    add-int/lit8 v16, v15, -0x1

    .line 307
    .line 308
    sub-int v16, v16, v9

    .line 309
    .line 310
    mul-int/lit8 v16, v16, 0x2

    .line 311
    .line 312
    aget v16, v11, v16

    .line 313
    .line 314
    goto :goto_a

    .line 315
    :cond_f
    sub-int v16, v14, v9

    .line 316
    .line 317
    mul-int/lit8 v16, v16, 0x2

    .line 318
    .line 319
    aget v16, v11, v16

    .line 320
    .line 321
    :goto_a
    if-eqz v13, :cond_10

    .line 322
    .line 323
    invoke-static {v11, v14, v9}, LA1/E;->a([FII)F

    .line 324
    .line 325
    .line 326
    move-result v13

    .line 327
    goto :goto_b

    .line 328
    :cond_10
    add-int/lit8 v13, v15, -0x1

    .line 329
    .line 330
    invoke-static {v11, v13, v9}, LA1/E;->a([FII)F

    .line 331
    .line 332
    .line 333
    move-result v13

    .line 334
    :goto_b
    iget-boolean v12, v12, LA1/o$a;->c:Z

    .line 335
    .line 336
    if-eqz p7, :cond_25

    .line 337
    .line 338
    iget v10, v4, Landroid/graphics/RectF;->left:F

    .line 339
    .line 340
    cmpl-float v17, v13, v10

    .line 341
    .line 342
    if-ltz v17, :cond_24

    .line 343
    .line 344
    move/from16 v17, v0

    .line 345
    .line 346
    iget v0, v4, Landroid/graphics/RectF;->right:F

    .line 347
    .line 348
    cmpg-float v18, v16, v0

    .line 349
    .line 350
    if-gtz v18, :cond_19

    .line 351
    .line 352
    if-nez v12, :cond_11

    .line 353
    .line 354
    cmpg-float v10, v10, v16

    .line 355
    .line 356
    if-lez v10, :cond_12

    .line 357
    .line 358
    :cond_11
    if-eqz v12, :cond_13

    .line 359
    .line 360
    cmpl-float v0, v0, v13

    .line 361
    .line 362
    if-ltz v0, :cond_13

    .line 363
    .line 364
    :cond_12
    move v0, v14

    .line 365
    goto :goto_d

    .line 366
    :cond_13
    move v10, v14

    .line 367
    move v0, v15

    .line 368
    :goto_c
    sub-int v13, v0, v10

    .line 369
    .line 370
    move/from16 p3, v0

    .line 371
    .line 372
    const/4 v0, 0x1

    .line 373
    if-le v13, v0, :cond_17

    .line 374
    .line 375
    add-int v0, p3, v10

    .line 376
    .line 377
    div-int/lit8 v0, v0, 0x2

    .line 378
    .line 379
    sub-int v13, v0, v9

    .line 380
    .line 381
    mul-int/lit8 v13, v13, 0x2

    .line 382
    .line 383
    aget v13, v11, v13

    .line 384
    .line 385
    move/from16 v16, v0

    .line 386
    .line 387
    if-nez v12, :cond_14

    .line 388
    .line 389
    iget v0, v4, Landroid/graphics/RectF;->left:F

    .line 390
    .line 391
    cmpl-float v0, v13, v0

    .line 392
    .line 393
    if-gtz v0, :cond_15

    .line 394
    .line 395
    :cond_14
    if-eqz v12, :cond_16

    .line 396
    .line 397
    iget v0, v4, Landroid/graphics/RectF;->right:F

    .line 398
    .line 399
    cmpg-float v0, v13, v0

    .line 400
    .line 401
    if-gez v0, :cond_16

    .line 402
    .line 403
    :cond_15
    move/from16 v0, v16

    .line 404
    .line 405
    goto :goto_c

    .line 406
    :cond_16
    move/from16 v0, p3

    .line 407
    .line 408
    move/from16 v10, v16

    .line 409
    .line 410
    goto :goto_c

    .line 411
    :cond_17
    if-eqz v12, :cond_18

    .line 412
    .line 413
    move/from16 v0, p3

    .line 414
    .line 415
    goto :goto_d

    .line 416
    :cond_18
    move v0, v10

    .line 417
    :goto_d
    invoke-interface {v5, v0}, LB1/c;->c(I)I

    .line 418
    .line 419
    .line 420
    move-result v0

    .line 421
    const/4 v10, -0x1

    .line 422
    if-ne v0, v10, :cond_1b

    .line 423
    .line 424
    :cond_19
    :goto_e
    move-object/from16 v18, v3

    .line 425
    .line 426
    :cond_1a
    :goto_f
    const/4 v14, -0x1

    .line 427
    goto/16 :goto_1d

    .line 428
    .line 429
    :cond_1b
    invoke-interface {v5, v0}, LB1/c;->b(I)I

    .line 430
    .line 431
    .line 432
    move-result v10

    .line 433
    if-lt v10, v15, :cond_1c

    .line 434
    .line 435
    goto :goto_e

    .line 436
    :cond_1c
    if-ge v10, v14, :cond_1d

    .line 437
    .line 438
    goto :goto_10

    .line 439
    :cond_1d
    move v14, v10

    .line 440
    :goto_10
    if-le v0, v15, :cond_1e

    .line 441
    .line 442
    move v0, v15

    .line 443
    :cond_1e
    new-instance v10, Landroid/graphics/RectF;

    .line 444
    .line 445
    int-to-float v13, v7

    .line 446
    move/from16 p3, v0

    .line 447
    .line 448
    int-to-float v0, v8

    .line 449
    move-object/from16 v18, v3

    .line 450
    .line 451
    const/4 v3, 0x0

    .line 452
    invoke-direct {v10, v3, v13, v3, v0}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 453
    .line 454
    .line 455
    move/from16 v0, p3

    .line 456
    .line 457
    :cond_1f
    :goto_11
    if-eqz v12, :cond_20

    .line 458
    .line 459
    add-int/lit8 v3, v0, -0x1

    .line 460
    .line 461
    sub-int/2addr v3, v9

    .line 462
    mul-int/lit8 v3, v3, 0x2

    .line 463
    .line 464
    aget v3, v11, v3

    .line 465
    .line 466
    goto :goto_12

    .line 467
    :cond_20
    sub-int v3, v14, v9

    .line 468
    .line 469
    mul-int/lit8 v3, v3, 0x2

    .line 470
    .line 471
    aget v3, v11, v3

    .line 472
    .line 473
    :goto_12
    iput v3, v10, Landroid/graphics/RectF;->left:F

    .line 474
    .line 475
    if-eqz v12, :cond_21

    .line 476
    .line 477
    invoke-static {v11, v14, v9}, LA1/E;->a([FII)F

    .line 478
    .line 479
    .line 480
    move-result v0

    .line 481
    goto :goto_13

    .line 482
    :cond_21
    add-int/lit8 v0, v0, -0x1

    .line 483
    .line 484
    invoke-static {v11, v0, v9}, LA1/E;->a([FII)F

    .line 485
    .line 486
    .line 487
    move-result v0

    .line 488
    :goto_13
    iput v0, v10, Landroid/graphics/RectF;->right:F

    .line 489
    .line 490
    invoke-virtual {v6, v10, v4}, Lz1/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    check-cast v0, Ljava/lang/Boolean;

    .line 495
    .line 496
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 497
    .line 498
    .line 499
    move-result v0

    .line 500
    if-eqz v0, :cond_22

    .line 501
    .line 502
    goto/16 :goto_1d

    .line 503
    .line 504
    :cond_22
    invoke-interface {v5, v14}, LB1/c;->a(I)I

    .line 505
    .line 506
    .line 507
    move-result v14

    .line 508
    const/4 v0, -0x1

    .line 509
    if-eq v14, v0, :cond_1a

    .line 510
    .line 511
    if-lt v14, v15, :cond_23

    .line 512
    .line 513
    goto :goto_f

    .line 514
    :cond_23
    invoke-interface {v5, v14}, LB1/c;->c(I)I

    .line 515
    .line 516
    .line 517
    move-result v0

    .line 518
    if-le v0, v15, :cond_1f

    .line 519
    .line 520
    move v0, v15

    .line 521
    goto :goto_11

    .line 522
    :cond_24
    move/from16 v17, v0

    .line 523
    .line 524
    goto :goto_e

    .line 525
    :cond_25
    move/from16 v17, v0

    .line 526
    .line 527
    move-object/from16 v18, v3

    .line 528
    .line 529
    iget v0, v4, Landroid/graphics/RectF;->left:F

    .line 530
    .line 531
    cmpl-float v3, v13, v0

    .line 532
    .line 533
    if-ltz v3, :cond_2e

    .line 534
    .line 535
    iget v3, v4, Landroid/graphics/RectF;->right:F

    .line 536
    .line 537
    cmpg-float v10, v16, v3

    .line 538
    .line 539
    if-gtz v10, :cond_2e

    .line 540
    .line 541
    if-nez v12, :cond_26

    .line 542
    .line 543
    cmpl-float v3, v3, v13

    .line 544
    .line 545
    if-gez v3, :cond_27

    .line 546
    .line 547
    :cond_26
    if-eqz v12, :cond_28

    .line 548
    .line 549
    cmpg-float v0, v0, v16

    .line 550
    .line 551
    if-gtz v0, :cond_28

    .line 552
    .line 553
    :cond_27
    add-int/lit8 v0, v15, -0x1

    .line 554
    .line 555
    :goto_14
    const/4 v13, 0x1

    .line 556
    goto :goto_16

    .line 557
    :cond_28
    move v3, v14

    .line 558
    move v0, v15

    .line 559
    :goto_15
    sub-int v10, v0, v3

    .line 560
    .line 561
    const/4 v13, 0x1

    .line 562
    if-le v10, v13, :cond_2c

    .line 563
    .line 564
    add-int v10, v0, v3

    .line 565
    .line 566
    div-int/lit8 v10, v10, 0x2

    .line 567
    .line 568
    sub-int v13, v10, v9

    .line 569
    .line 570
    mul-int/lit8 v13, v13, 0x2

    .line 571
    .line 572
    aget v13, v11, v13

    .line 573
    .line 574
    move/from16 p3, v0

    .line 575
    .line 576
    if-nez v12, :cond_29

    .line 577
    .line 578
    iget v0, v4, Landroid/graphics/RectF;->right:F

    .line 579
    .line 580
    cmpl-float v0, v13, v0

    .line 581
    .line 582
    if-gtz v0, :cond_2a

    .line 583
    .line 584
    :cond_29
    if-eqz v12, :cond_2b

    .line 585
    .line 586
    iget v0, v4, Landroid/graphics/RectF;->left:F

    .line 587
    .line 588
    cmpg-float v0, v13, v0

    .line 589
    .line 590
    if-gez v0, :cond_2b

    .line 591
    .line 592
    :cond_2a
    move v0, v10

    .line 593
    goto :goto_15

    .line 594
    :cond_2b
    move/from16 v0, p3

    .line 595
    .line 596
    move v3, v10

    .line 597
    goto :goto_15

    .line 598
    :cond_2c
    move/from16 p3, v0

    .line 599
    .line 600
    if-eqz v12, :cond_2d

    .line 601
    .line 602
    move/from16 v0, p3

    .line 603
    .line 604
    goto :goto_14

    .line 605
    :cond_2d
    move v0, v3

    .line 606
    goto :goto_14

    .line 607
    :goto_16
    add-int/2addr v0, v13

    .line 608
    invoke-interface {v5, v0}, LB1/c;->b(I)I

    .line 609
    .line 610
    .line 611
    move-result v0

    .line 612
    const/4 v10, -0x1

    .line 613
    if-ne v0, v10, :cond_2f

    .line 614
    .line 615
    :cond_2e
    :goto_17
    const/4 v15, -0x1

    .line 616
    goto :goto_1c

    .line 617
    :cond_2f
    invoke-interface {v5, v0}, LB1/c;->c(I)I

    .line 618
    .line 619
    .line 620
    move-result v3

    .line 621
    if-gt v3, v14, :cond_30

    .line 622
    .line 623
    goto :goto_17

    .line 624
    :cond_30
    if-ge v0, v14, :cond_31

    .line 625
    .line 626
    move v0, v14

    .line 627
    :cond_31
    if-le v3, v15, :cond_32

    .line 628
    .line 629
    goto :goto_18

    .line 630
    :cond_32
    move v15, v3

    .line 631
    :goto_18
    new-instance v3, Landroid/graphics/RectF;

    .line 632
    .line 633
    int-to-float v10, v7

    .line 634
    int-to-float v13, v8

    .line 635
    move/from16 p3, v0

    .line 636
    .line 637
    const/4 v0, 0x0

    .line 638
    invoke-direct {v3, v0, v10, v0, v13}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 639
    .line 640
    .line 641
    move/from16 v0, p3

    .line 642
    .line 643
    :cond_33
    :goto_19
    if-eqz v12, :cond_34

    .line 644
    .line 645
    add-int/lit8 v10, v15, -0x1

    .line 646
    .line 647
    sub-int/2addr v10, v9

    .line 648
    mul-int/lit8 v10, v10, 0x2

    .line 649
    .line 650
    aget v10, v11, v10

    .line 651
    .line 652
    goto :goto_1a

    .line 653
    :cond_34
    sub-int v10, v0, v9

    .line 654
    .line 655
    mul-int/lit8 v10, v10, 0x2

    .line 656
    .line 657
    aget v10, v11, v10

    .line 658
    .line 659
    :goto_1a
    iput v10, v3, Landroid/graphics/RectF;->left:F

    .line 660
    .line 661
    if-eqz v12, :cond_35

    .line 662
    .line 663
    invoke-static {v11, v0, v9}, LA1/E;->a([FII)F

    .line 664
    .line 665
    .line 666
    move-result v0

    .line 667
    goto :goto_1b

    .line 668
    :cond_35
    add-int/lit8 v0, v15, -0x1

    .line 669
    .line 670
    invoke-static {v11, v0, v9}, LA1/E;->a([FII)F

    .line 671
    .line 672
    .line 673
    move-result v0

    .line 674
    :goto_1b
    iput v0, v3, Landroid/graphics/RectF;->right:F

    .line 675
    .line 676
    invoke-virtual {v6, v3, v4}, Lz1/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 677
    .line 678
    .line 679
    move-result-object v0

    .line 680
    check-cast v0, Ljava/lang/Boolean;

    .line 681
    .line 682
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 683
    .line 684
    .line 685
    move-result v0

    .line 686
    if-eqz v0, :cond_36

    .line 687
    .line 688
    goto :goto_1c

    .line 689
    :cond_36
    invoke-interface {v5, v15}, LB1/c;->d(I)I

    .line 690
    .line 691
    .line 692
    move-result v15

    .line 693
    const/4 v10, -0x1

    .line 694
    if-eq v15, v10, :cond_2e

    .line 695
    .line 696
    if-gt v15, v14, :cond_37

    .line 697
    .line 698
    goto :goto_17

    .line 699
    :cond_37
    invoke-interface {v5, v15}, LB1/c;->b(I)I

    .line 700
    .line 701
    .line 702
    move-result v0

    .line 703
    if-ge v0, v14, :cond_33

    .line 704
    .line 705
    move v0, v14

    .line 706
    goto :goto_19

    .line 707
    :goto_1c
    move v14, v15

    .line 708
    :goto_1d
    if-ltz v14, :cond_38

    .line 709
    .line 710
    return v14

    .line 711
    :cond_38
    if-eq v1, v2, :cond_0

    .line 712
    .line 713
    add-int v1, v1, v17

    .line 714
    .line 715
    move/from16 v0, v17

    .line 716
    .line 717
    move-object/from16 v3, v18

    .line 718
    .line 719
    const/4 v10, 0x1

    .line 720
    goto/16 :goto_9

    .line 721
    .line 722
    :goto_1e
    return v10
.end method
