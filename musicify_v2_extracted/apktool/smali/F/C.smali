.class public final LF/C;
.super LF/m;
.source "MusicApp"


# instance fields
.field public e:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, LF/m;-><init>()V

    if-ltz p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    .line 2
    invoke-static {p1}, LF/W;->e(I)I

    move-result p1

    invoke-virtual {p0, p1}, LF/C;->d(I)V

    return-void

    .line 3
    :cond_1
    const-string p0, "Capacity must be a positive value."

    .line 4
    invoke-static {p0}, LE/a;->l(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    const/4 p1, 0x6

    .line 5
    invoke-direct {p0, p1}, LF/C;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b(I)Z
    .locals 37

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, LF/m;->d:I

    .line 6
    .line 7
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const v4, -0x3361d2af    # -8.293031E7f

    .line 12
    .line 13
    .line 14
    mul-int/2addr v3, v4

    .line 15
    shl-int/lit8 v5, v3, 0x10

    .line 16
    .line 17
    xor-int/2addr v3, v5

    .line 18
    ushr-int/lit8 v5, v3, 0x7

    .line 19
    .line 20
    and-int/lit8 v3, v3, 0x7f

    .line 21
    .line 22
    iget v6, v0, LF/m;->c:I

    .line 23
    .line 24
    and-int v7, v5, v6

    .line 25
    .line 26
    const/4 v9, 0x0

    .line 27
    :goto_0
    iget-object v10, v0, LF/m;->a:[J

    .line 28
    .line 29
    shr-int/lit8 v11, v7, 0x3

    .line 30
    .line 31
    and-int/lit8 v12, v7, 0x7

    .line 32
    .line 33
    shl-int/lit8 v12, v12, 0x3

    .line 34
    .line 35
    aget-wide v13, v10, v11

    .line 36
    .line 37
    ushr-long/2addr v13, v12

    .line 38
    const/4 v15, 0x1

    .line 39
    add-int/2addr v11, v15

    .line 40
    aget-wide v10, v10, v11

    .line 41
    .line 42
    rsub-int/lit8 v16, v12, 0x40

    .line 43
    .line 44
    shl-long v10, v10, v16

    .line 45
    .line 46
    move/from16 v17, v9

    .line 47
    .line 48
    const/16 v16, 0x0

    .line 49
    .line 50
    int-to-long v8, v12

    .line 51
    neg-long v8, v8

    .line 52
    const/16 v12, 0x3f

    .line 53
    .line 54
    shr-long/2addr v8, v12

    .line 55
    and-long/2addr v8, v10

    .line 56
    or-long/2addr v8, v13

    .line 57
    int-to-long v10, v3

    .line 58
    const-wide v12, 0x101010101010101L

    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    mul-long v18, v10, v12

    .line 64
    .line 65
    move-wide/from16 v20, v12

    .line 66
    .line 67
    xor-long v12, v8, v18

    .line 68
    .line 69
    sub-long v18, v12, v20

    .line 70
    .line 71
    not-long v12, v12

    .line 72
    and-long v12, v18, v12

    .line 73
    .line 74
    const-wide v18, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    and-long v12, v12, v18

    .line 80
    .line 81
    :goto_1
    const-wide/16 v20, 0x0

    .line 82
    .line 83
    cmp-long v14, v12, v20

    .line 84
    .line 85
    if-eqz v14, :cond_1

    .line 86
    .line 87
    invoke-static {v12, v13}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 88
    .line 89
    .line 90
    move-result v14

    .line 91
    shr-int/lit8 v14, v14, 0x3

    .line 92
    .line 93
    add-int/2addr v14, v7

    .line 94
    and-int/2addr v14, v6

    .line 95
    move/from16 v22, v4

    .line 96
    .line 97
    iget-object v4, v0, LF/m;->b:[I

    .line 98
    .line 99
    aget v4, v4, v14

    .line 100
    .line 101
    if-ne v4, v1, :cond_0

    .line 102
    .line 103
    move/from16 v29, v15

    .line 104
    .line 105
    goto/16 :goto_e

    .line 106
    .line 107
    :cond_0
    const-wide/16 v20, 0x1

    .line 108
    .line 109
    sub-long v20, v12, v20

    .line 110
    .line 111
    and-long v12, v12, v20

    .line 112
    .line 113
    move/from16 v4, v22

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_1
    move/from16 v22, v4

    .line 117
    .line 118
    not-long v12, v8

    .line 119
    const/4 v4, 0x6

    .line 120
    shl-long/2addr v12, v4

    .line 121
    and-long/2addr v8, v12

    .line 122
    and-long v8, v8, v18

    .line 123
    .line 124
    cmp-long v4, v8, v20

    .line 125
    .line 126
    const/16 v8, 0x8

    .line 127
    .line 128
    if-eqz v4, :cond_10

    .line 129
    .line 130
    invoke-virtual {v0, v5}, LF/C;->c(I)I

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    iget v4, v0, LF/C;->e:I

    .line 135
    .line 136
    const-wide/16 v20, 0xff

    .line 137
    .line 138
    if-nez v4, :cond_2

    .line 139
    .line 140
    iget-object v4, v0, LF/m;->a:[J

    .line 141
    .line 142
    shr-int/lit8 v7, v3, 0x3

    .line 143
    .line 144
    aget-wide v23, v4, v7

    .line 145
    .line 146
    and-int/lit8 v4, v3, 0x7

    .line 147
    .line 148
    shl-int/lit8 v4, v4, 0x3

    .line 149
    .line 150
    shr-long v23, v23, v4

    .line 151
    .line 152
    and-long v23, v23, v20

    .line 153
    .line 154
    const-wide/16 v25, 0xfe

    .line 155
    .line 156
    cmp-long v4, v23, v25

    .line 157
    .line 158
    if-nez v4, :cond_3

    .line 159
    .line 160
    :cond_2
    move/from16 v29, v15

    .line 161
    .line 162
    const/16 v17, 0x7

    .line 163
    .line 164
    const-wide/16 v23, 0x80

    .line 165
    .line 166
    goto/16 :goto_c

    .line 167
    .line 168
    :cond_3
    iget v3, v0, LF/m;->c:I

    .line 169
    .line 170
    if-le v3, v8, :cond_b

    .line 171
    .line 172
    iget v4, v0, LF/m;->d:I

    .line 173
    .line 174
    const/4 v9, 0x7

    .line 175
    int-to-long v6, v4

    .line 176
    const-wide/16 v23, 0x20

    .line 177
    .line 178
    mul-long v6, v6, v23

    .line 179
    .line 180
    int-to-long v3, v3

    .line 181
    const-wide/16 v23, 0x19

    .line 182
    .line 183
    mul-long v3, v3, v23

    .line 184
    .line 185
    invoke-static {v6, v7, v3, v4}, Ljava/lang/Long;->compareUnsigned(JJ)I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    if-gtz v3, :cond_a

    .line 190
    .line 191
    iget-object v3, v0, LF/m;->a:[J

    .line 192
    .line 193
    iget v4, v0, LF/m;->c:I

    .line 194
    .line 195
    iget-object v6, v0, LF/m;->b:[I

    .line 196
    .line 197
    add-int/lit8 v7, v4, 0x7

    .line 198
    .line 199
    shr-int/lit8 v7, v7, 0x3

    .line 200
    .line 201
    move/from16 v14, v16

    .line 202
    .line 203
    :goto_2
    if-ge v14, v7, :cond_4

    .line 204
    .line 205
    aget-wide v23, v3, v14

    .line 206
    .line 207
    move/from16 v27, v8

    .line 208
    .line 209
    move/from16 v17, v9

    .line 210
    .line 211
    and-long v8, v23, v18

    .line 212
    .line 213
    const-wide/16 v23, 0x80

    .line 214
    .line 215
    not-long v12, v8

    .line 216
    ushr-long v8, v8, v17

    .line 217
    .line 218
    add-long/2addr v12, v8

    .line 219
    const-wide v8, -0x101010101010102L

    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    and-long/2addr v8, v12

    .line 225
    aput-wide v8, v3, v14

    .line 226
    .line 227
    add-int/lit8 v14, v14, 0x1

    .line 228
    .line 229
    move/from16 v9, v17

    .line 230
    .line 231
    move/from16 v8, v27

    .line 232
    .line 233
    goto :goto_2

    .line 234
    :cond_4
    move/from16 v27, v8

    .line 235
    .line 236
    move/from16 v17, v9

    .line 237
    .line 238
    const-wide/16 v23, 0x80

    .line 239
    .line 240
    invoke-static {v3}, Lbi/n;->U([J)I

    .line 241
    .line 242
    .line 243
    move-result v7

    .line 244
    add-int/lit8 v8, v7, -0x1

    .line 245
    .line 246
    aget-wide v12, v3, v8

    .line 247
    .line 248
    const-wide v18, 0xffffffffffffffL

    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    and-long v12, v12, v18

    .line 254
    .line 255
    const-wide/high16 v28, -0x100000000000000L

    .line 256
    .line 257
    or-long v12, v12, v28

    .line 258
    .line 259
    aput-wide v12, v3, v8

    .line 260
    .line 261
    aget-wide v8, v3, v16

    .line 262
    .line 263
    aput-wide v8, v3, v7

    .line 264
    .line 265
    move/from16 v7, v16

    .line 266
    .line 267
    :goto_3
    if-eq v7, v4, :cond_9

    .line 268
    .line 269
    shr-int/lit8 v8, v7, 0x3

    .line 270
    .line 271
    aget-wide v12, v3, v8

    .line 272
    .line 273
    and-int/lit8 v9, v7, 0x7

    .line 274
    .line 275
    shl-int/lit8 v9, v9, 0x3

    .line 276
    .line 277
    shr-long/2addr v12, v9

    .line 278
    and-long v12, v12, v20

    .line 279
    .line 280
    cmp-long v14, v12, v23

    .line 281
    .line 282
    if-nez v14, :cond_5

    .line 283
    .line 284
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 285
    .line 286
    goto :goto_3

    .line 287
    :cond_5
    cmp-long v12, v12, v25

    .line 288
    .line 289
    if-eqz v12, :cond_6

    .line 290
    .line 291
    goto :goto_4

    .line 292
    :cond_6
    aget v12, v6, v7

    .line 293
    .line 294
    invoke-static {v12}, Ljava/lang/Integer;->hashCode(I)I

    .line 295
    .line 296
    .line 297
    move-result v12

    .line 298
    mul-int v12, v12, v22

    .line 299
    .line 300
    shl-int/lit8 v13, v12, 0x10

    .line 301
    .line 302
    xor-int/2addr v12, v13

    .line 303
    ushr-int/lit8 v13, v12, 0x7

    .line 304
    .line 305
    invoke-virtual {v0, v13}, LF/C;->c(I)I

    .line 306
    .line 307
    .line 308
    move-result v14

    .line 309
    and-int/2addr v13, v4

    .line 310
    sub-int v28, v14, v13

    .line 311
    .line 312
    and-int v28, v28, v4

    .line 313
    .line 314
    move/from16 v29, v15

    .line 315
    .line 316
    div-int/lit8 v15, v28, 0x8

    .line 317
    .line 318
    sub-int v13, v7, v13

    .line 319
    .line 320
    and-int/2addr v13, v4

    .line 321
    div-int/lit8 v13, v13, 0x8

    .line 322
    .line 323
    const-wide/high16 v30, -0x8000000000000000L

    .line 324
    .line 325
    if-ne v15, v13, :cond_7

    .line 326
    .line 327
    and-int/lit8 v12, v12, 0x7f

    .line 328
    .line 329
    int-to-long v12, v12

    .line 330
    aget-wide v14, v3, v8

    .line 331
    .line 332
    move-object/from16 v28, v6

    .line 333
    .line 334
    move/from16 v32, v7

    .line 335
    .line 336
    shl-long v6, v20, v9

    .line 337
    .line 338
    not-long v6, v6

    .line 339
    and-long/2addr v6, v14

    .line 340
    shl-long/2addr v12, v9

    .line 341
    or-long/2addr v6, v12

    .line 342
    aput-wide v6, v3, v8

    .line 343
    .line 344
    array-length v6, v3

    .line 345
    add-int/lit8 v6, v6, -0x1

    .line 346
    .line 347
    aget-wide v7, v3, v16

    .line 348
    .line 349
    and-long v7, v7, v18

    .line 350
    .line 351
    or-long v7, v7, v30

    .line 352
    .line 353
    aput-wide v7, v3, v6

    .line 354
    .line 355
    add-int/lit8 v7, v32, 0x1

    .line 356
    .line 357
    :goto_5
    move-object/from16 v6, v28

    .line 358
    .line 359
    move/from16 v15, v29

    .line 360
    .line 361
    goto :goto_3

    .line 362
    :cond_7
    move-object/from16 v28, v6

    .line 363
    .line 364
    move/from16 v32, v7

    .line 365
    .line 366
    shr-int/lit8 v6, v14, 0x3

    .line 367
    .line 368
    aget-wide v33, v3, v6

    .line 369
    .line 370
    and-int/lit8 v7, v14, 0x7

    .line 371
    .line 372
    shl-int/lit8 v7, v7, 0x3

    .line 373
    .line 374
    shr-long v35, v33, v7

    .line 375
    .line 376
    and-long v35, v35, v20

    .line 377
    .line 378
    cmp-long v13, v35, v23

    .line 379
    .line 380
    if-nez v13, :cond_8

    .line 381
    .line 382
    and-int/lit8 v12, v12, 0x7f

    .line 383
    .line 384
    int-to-long v12, v12

    .line 385
    move v15, v6

    .line 386
    move/from16 v35, v7

    .line 387
    .line 388
    shl-long v6, v20, v35

    .line 389
    .line 390
    not-long v6, v6

    .line 391
    and-long v6, v33, v6

    .line 392
    .line 393
    shl-long v12, v12, v35

    .line 394
    .line 395
    or-long/2addr v6, v12

    .line 396
    aput-wide v6, v3, v15

    .line 397
    .line 398
    aget-wide v6, v3, v8

    .line 399
    .line 400
    shl-long v12, v20, v9

    .line 401
    .line 402
    not-long v12, v12

    .line 403
    and-long/2addr v6, v12

    .line 404
    shl-long v12, v23, v9

    .line 405
    .line 406
    or-long/2addr v6, v12

    .line 407
    aput-wide v6, v3, v8

    .line 408
    .line 409
    aget v6, v28, v32

    .line 410
    .line 411
    aput v6, v28, v14

    .line 412
    .line 413
    aput v16, v28, v32

    .line 414
    .line 415
    move/from16 v7, v32

    .line 416
    .line 417
    goto :goto_6

    .line 418
    :cond_8
    move v15, v6

    .line 419
    move/from16 v35, v7

    .line 420
    .line 421
    and-int/lit8 v6, v12, 0x7f

    .line 422
    .line 423
    int-to-long v6, v6

    .line 424
    shl-long v8, v20, v35

    .line 425
    .line 426
    not-long v8, v8

    .line 427
    and-long v8, v33, v8

    .line 428
    .line 429
    shl-long v6, v6, v35

    .line 430
    .line 431
    or-long/2addr v6, v8

    .line 432
    aput-wide v6, v3, v15

    .line 433
    .line 434
    aget v6, v28, v14

    .line 435
    .line 436
    aget v7, v28, v32

    .line 437
    .line 438
    aput v7, v28, v14

    .line 439
    .line 440
    aput v6, v28, v32

    .line 441
    .line 442
    add-int/lit8 v7, v32, -0x1

    .line 443
    .line 444
    :goto_6
    array-length v6, v3

    .line 445
    add-int/lit8 v6, v6, -0x1

    .line 446
    .line 447
    aget-wide v8, v3, v16

    .line 448
    .line 449
    and-long v8, v8, v18

    .line 450
    .line 451
    or-long v8, v8, v30

    .line 452
    .line 453
    aput-wide v8, v3, v6

    .line 454
    .line 455
    add-int/lit8 v7, v7, 0x1

    .line 456
    .line 457
    goto :goto_5

    .line 458
    :cond_9
    move/from16 v29, v15

    .line 459
    .line 460
    iget v3, v0, LF/m;->c:I

    .line 461
    .line 462
    invoke-static {v3}, LF/W;->a(I)I

    .line 463
    .line 464
    .line 465
    move-result v3

    .line 466
    iget v4, v0, LF/m;->d:I

    .line 467
    .line 468
    sub-int/2addr v3, v4

    .line 469
    iput v3, v0, LF/C;->e:I

    .line 470
    .line 471
    goto/16 :goto_b

    .line 472
    .line 473
    :cond_a
    move/from16 v17, v9

    .line 474
    .line 475
    :goto_7
    move/from16 v29, v15

    .line 476
    .line 477
    const-wide/16 v23, 0x80

    .line 478
    .line 479
    goto :goto_8

    .line 480
    :cond_b
    const/16 v17, 0x7

    .line 481
    .line 482
    goto :goto_7

    .line 483
    :goto_8
    iget v3, v0, LF/m;->c:I

    .line 484
    .line 485
    invoke-static {v3}, LF/W;->c(I)I

    .line 486
    .line 487
    .line 488
    move-result v3

    .line 489
    iget-object v4, v0, LF/m;->a:[J

    .line 490
    .line 491
    iget-object v6, v0, LF/m;->b:[I

    .line 492
    .line 493
    iget v7, v0, LF/m;->c:I

    .line 494
    .line 495
    invoke-virtual {v0, v3}, LF/C;->d(I)V

    .line 496
    .line 497
    .line 498
    iget-object v3, v0, LF/m;->a:[J

    .line 499
    .line 500
    iget-object v8, v0, LF/m;->b:[I

    .line 501
    .line 502
    iget v9, v0, LF/m;->c:I

    .line 503
    .line 504
    move/from16 v12, v16

    .line 505
    .line 506
    :goto_9
    if-ge v12, v7, :cond_d

    .line 507
    .line 508
    shr-int/lit8 v13, v12, 0x3

    .line 509
    .line 510
    aget-wide v13, v4, v13

    .line 511
    .line 512
    and-int/lit8 v15, v12, 0x7

    .line 513
    .line 514
    shl-int/lit8 v15, v15, 0x3

    .line 515
    .line 516
    shr-long/2addr v13, v15

    .line 517
    and-long v13, v13, v20

    .line 518
    .line 519
    cmp-long v13, v13, v23

    .line 520
    .line 521
    if-gez v13, :cond_c

    .line 522
    .line 523
    aget v13, v6, v12

    .line 524
    .line 525
    invoke-static {v13}, Ljava/lang/Integer;->hashCode(I)I

    .line 526
    .line 527
    .line 528
    move-result v14

    .line 529
    mul-int v14, v14, v22

    .line 530
    .line 531
    shl-int/lit8 v15, v14, 0x10

    .line 532
    .line 533
    xor-int/2addr v14, v15

    .line 534
    ushr-int/lit8 v15, v14, 0x7

    .line 535
    .line 536
    invoke-virtual {v0, v15}, LF/C;->c(I)I

    .line 537
    .line 538
    .line 539
    move-result v15

    .line 540
    and-int/lit8 v14, v14, 0x7f

    .line 541
    .line 542
    move-object/from16 v19, v3

    .line 543
    .line 544
    move-object/from16 v18, v4

    .line 545
    .line 546
    int-to-long v3, v14

    .line 547
    shr-int/lit8 v14, v15, 0x3

    .line 548
    .line 549
    and-int/lit8 v25, v15, 0x7

    .line 550
    .line 551
    shl-int/lit8 v25, v25, 0x3

    .line 552
    .line 553
    aget-wide v26, v19, v14

    .line 554
    .line 555
    move-wide/from16 v30, v3

    .line 556
    .line 557
    shl-long v3, v20, v25

    .line 558
    .line 559
    not-long v3, v3

    .line 560
    and-long v3, v26, v3

    .line 561
    .line 562
    shl-long v25, v30, v25

    .line 563
    .line 564
    or-long v3, v3, v25

    .line 565
    .line 566
    aput-wide v3, v19, v14

    .line 567
    .line 568
    add-int/lit8 v14, v15, -0x7

    .line 569
    .line 570
    and-int/2addr v14, v9

    .line 571
    and-int/lit8 v25, v9, 0x7

    .line 572
    .line 573
    add-int v14, v14, v25

    .line 574
    .line 575
    shr-int/lit8 v14, v14, 0x3

    .line 576
    .line 577
    aput-wide v3, v19, v14

    .line 578
    .line 579
    aput v13, v8, v15

    .line 580
    .line 581
    goto :goto_a

    .line 582
    :cond_c
    move-object/from16 v19, v3

    .line 583
    .line 584
    move-object/from16 v18, v4

    .line 585
    .line 586
    :goto_a
    add-int/lit8 v12, v12, 0x1

    .line 587
    .line 588
    move-object/from16 v4, v18

    .line 589
    .line 590
    move-object/from16 v3, v19

    .line 591
    .line 592
    goto :goto_9

    .line 593
    :cond_d
    :goto_b
    invoke-virtual {v0, v5}, LF/C;->c(I)I

    .line 594
    .line 595
    .line 596
    move-result v3

    .line 597
    :goto_c
    move v14, v3

    .line 598
    iget v3, v0, LF/m;->d:I

    .line 599
    .line 600
    add-int/lit8 v3, v3, 0x1

    .line 601
    .line 602
    iput v3, v0, LF/m;->d:I

    .line 603
    .line 604
    iget v3, v0, LF/C;->e:I

    .line 605
    .line 606
    iget-object v4, v0, LF/m;->a:[J

    .line 607
    .line 608
    shr-int/lit8 v5, v14, 0x3

    .line 609
    .line 610
    aget-wide v6, v4, v5

    .line 611
    .line 612
    and-int/lit8 v8, v14, 0x7

    .line 613
    .line 614
    shl-int/lit8 v8, v8, 0x3

    .line 615
    .line 616
    shr-long v12, v6, v8

    .line 617
    .line 618
    and-long v12, v12, v20

    .line 619
    .line 620
    cmp-long v9, v12, v23

    .line 621
    .line 622
    if-nez v9, :cond_e

    .line 623
    .line 624
    move/from16 v9, v29

    .line 625
    .line 626
    goto :goto_d

    .line 627
    :cond_e
    move/from16 v9, v16

    .line 628
    .line 629
    :goto_d
    sub-int/2addr v3, v9

    .line 630
    iput v3, v0, LF/C;->e:I

    .line 631
    .line 632
    iget v3, v0, LF/m;->c:I

    .line 633
    .line 634
    shl-long v12, v20, v8

    .line 635
    .line 636
    not-long v12, v12

    .line 637
    and-long/2addr v6, v12

    .line 638
    shl-long v8, v10, v8

    .line 639
    .line 640
    or-long/2addr v6, v8

    .line 641
    aput-wide v6, v4, v5

    .line 642
    .line 643
    add-int/lit8 v5, v14, -0x7

    .line 644
    .line 645
    and-int/2addr v5, v3

    .line 646
    and-int/lit8 v3, v3, 0x7

    .line 647
    .line 648
    add-int/2addr v5, v3

    .line 649
    shr-int/lit8 v3, v5, 0x3

    .line 650
    .line 651
    aput-wide v6, v4, v3

    .line 652
    .line 653
    :goto_e
    iget-object v3, v0, LF/m;->b:[I

    .line 654
    .line 655
    aput v1, v3, v14

    .line 656
    .line 657
    iget v0, v0, LF/m;->d:I

    .line 658
    .line 659
    if-eq v0, v2, :cond_f

    .line 660
    .line 661
    return v29

    .line 662
    :cond_f
    return v16

    .line 663
    :cond_10
    move/from16 v27, v8

    .line 664
    .line 665
    add-int/lit8 v9, v17, 0x8

    .line 666
    .line 667
    add-int/2addr v7, v9

    .line 668
    and-int/2addr v7, v6

    .line 669
    move/from16 v4, v22

    .line 670
    .line 671
    goto/16 :goto_0
.end method

.method public final c(I)I
    .locals 9

    .line 1
    iget v0, p0, LF/m;->c:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    iget-object v2, p0, LF/m;->a:[J

    .line 6
    .line 7
    shr-int/lit8 v3, p1, 0x3

    .line 8
    .line 9
    and-int/lit8 v4, p1, 0x7

    .line 10
    .line 11
    shl-int/lit8 v4, v4, 0x3

    .line 12
    .line 13
    aget-wide v5, v2, v3

    .line 14
    .line 15
    ushr-long/2addr v5, v4

    .line 16
    add-int/lit8 v3, v3, 0x1

    .line 17
    .line 18
    aget-wide v2, v2, v3

    .line 19
    .line 20
    rsub-int/lit8 v7, v4, 0x40

    .line 21
    .line 22
    shl-long/2addr v2, v7

    .line 23
    int-to-long v7, v4

    .line 24
    neg-long v7, v7

    .line 25
    const/16 v4, 0x3f

    .line 26
    .line 27
    shr-long/2addr v7, v4

    .line 28
    and-long/2addr v2, v7

    .line 29
    or-long/2addr v2, v5

    .line 30
    not-long v4, v2

    .line 31
    const/4 v6, 0x7

    .line 32
    shl-long/2addr v4, v6

    .line 33
    and-long/2addr v2, v4

    .line 34
    const-wide v4, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    and-long/2addr v2, v4

    .line 40
    const-wide/16 v4, 0x0

    .line 41
    .line 42
    cmp-long v4, v2, v4

    .line 43
    .line 44
    if-eqz v4, :cond_0

    .line 45
    .line 46
    invoke-static {v2, v3}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    shr-int/lit8 p0, p0, 0x3

    .line 51
    .line 52
    add-int/2addr p1, p0

    .line 53
    and-int p0, p1, v0

    .line 54
    .line 55
    return p0

    .line 56
    :cond_0
    add-int/lit8 v1, v1, 0x8

    .line 57
    .line 58
    add-int/2addr p1, v1

    .line 59
    and-int/2addr p1, v0

    .line 60
    goto :goto_0
.end method

.method public final d(I)V
    .locals 9

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    invoke-static {p1}, LF/W;->d(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x7

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    iput p1, p0, LF/m;->c:I

    .line 15
    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    sget-object v0, LF/W;->a:[J

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    add-int/lit8 v0, p1, 0xf

    .line 22
    .line 23
    and-int/lit8 v0, v0, -0x8

    .line 24
    .line 25
    shr-int/lit8 v0, v0, 0x3

    .line 26
    .line 27
    new-array v0, v0, [J

    .line 28
    .line 29
    const-wide v1, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    invoke-static {v0, v1, v2}, Lla/f0;->x([JJ)V

    .line 35
    .line 36
    .line 37
    :goto_1
    iput-object v0, p0, LF/m;->a:[J

    .line 38
    .line 39
    shr-int/lit8 v1, p1, 0x3

    .line 40
    .line 41
    and-int/lit8 v2, p1, 0x7

    .line 42
    .line 43
    shl-int/lit8 v2, v2, 0x3

    .line 44
    .line 45
    aget-wide v3, v0, v1

    .line 46
    .line 47
    const-wide/16 v5, 0xff

    .line 48
    .line 49
    shl-long/2addr v5, v2

    .line 50
    not-long v7, v5

    .line 51
    and-long v2, v3, v7

    .line 52
    .line 53
    or-long/2addr v2, v5

    .line 54
    aput-wide v2, v0, v1

    .line 55
    .line 56
    iget v0, p0, LF/m;->c:I

    .line 57
    .line 58
    invoke-static {v0}, LF/W;->a(I)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    iget v1, p0, LF/m;->d:I

    .line 63
    .line 64
    sub-int/2addr v0, v1

    .line 65
    iput v0, p0, LF/C;->e:I

    .line 66
    .line 67
    new-array p1, p1, [I

    .line 68
    .line 69
    iput-object p1, p0, LF/m;->b:[I

    .line 70
    .line 71
    return-void
.end method

.method public final e(I)Z
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, -0x3361d2af    # -8.293031E7f

    .line 8
    .line 9
    .line 10
    mul-int/2addr v1, v2

    .line 11
    shl-int/lit8 v2, v1, 0x10

    .line 12
    .line 13
    xor-int/2addr v1, v2

    .line 14
    and-int/lit8 v2, v1, 0x7f

    .line 15
    .line 16
    iget v3, v0, LF/m;->c:I

    .line 17
    .line 18
    ushr-int/lit8 v1, v1, 0x7

    .line 19
    .line 20
    and-int/2addr v1, v3

    .line 21
    const/4 v4, 0x0

    .line 22
    move v5, v4

    .line 23
    :goto_0
    iget-object v6, v0, LF/m;->a:[J

    .line 24
    .line 25
    shr-int/lit8 v7, v1, 0x3

    .line 26
    .line 27
    and-int/lit8 v8, v1, 0x7

    .line 28
    .line 29
    shl-int/lit8 v8, v8, 0x3

    .line 30
    .line 31
    aget-wide v9, v6, v7

    .line 32
    .line 33
    ushr-long/2addr v9, v8

    .line 34
    const/4 v11, 0x1

    .line 35
    add-int/2addr v7, v11

    .line 36
    aget-wide v6, v6, v7

    .line 37
    .line 38
    rsub-int/lit8 v12, v8, 0x40

    .line 39
    .line 40
    shl-long/2addr v6, v12

    .line 41
    int-to-long v12, v8

    .line 42
    neg-long v12, v12

    .line 43
    const/16 v8, 0x3f

    .line 44
    .line 45
    shr-long/2addr v12, v8

    .line 46
    and-long/2addr v6, v12

    .line 47
    or-long/2addr v6, v9

    .line 48
    int-to-long v8, v2

    .line 49
    const-wide v12, 0x101010101010101L

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    mul-long/2addr v8, v12

    .line 55
    xor-long/2addr v8, v6

    .line 56
    sub-long v12, v8, v12

    .line 57
    .line 58
    not-long v8, v8

    .line 59
    and-long/2addr v8, v12

    .line 60
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    and-long/2addr v8, v12

    .line 66
    :goto_1
    const-wide/16 v14, 0x0

    .line 67
    .line 68
    cmp-long v10, v8, v14

    .line 69
    .line 70
    if-eqz v10, :cond_1

    .line 71
    .line 72
    invoke-static {v8, v9}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    shr-int/lit8 v10, v10, 0x3

    .line 77
    .line 78
    add-int/2addr v10, v1

    .line 79
    and-int/2addr v10, v3

    .line 80
    iget-object v14, v0, LF/m;->b:[I

    .line 81
    .line 82
    aget v14, v14, v10

    .line 83
    .line 84
    move/from16 v15, p1

    .line 85
    .line 86
    if-ne v14, v15, :cond_0

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_0
    const-wide/16 v16, 0x1

    .line 90
    .line 91
    sub-long v16, v8, v16

    .line 92
    .line 93
    and-long v8, v8, v16

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_1
    not-long v8, v6

    .line 97
    const/4 v10, 0x6

    .line 98
    shl-long/2addr v8, v10

    .line 99
    and-long/2addr v6, v8

    .line 100
    and-long/2addr v6, v12

    .line 101
    cmp-long v6, v6, v14

    .line 102
    .line 103
    if-eqz v6, :cond_4

    .line 104
    .line 105
    const/4 v10, -0x1

    .line 106
    :goto_2
    if-ltz v10, :cond_2

    .line 107
    .line 108
    move v4, v11

    .line 109
    :cond_2
    if-eqz v4, :cond_3

    .line 110
    .line 111
    invoke-virtual {v0, v10}, LF/C;->f(I)V

    .line 112
    .line 113
    .line 114
    :cond_3
    return v4

    .line 115
    :cond_4
    add-int/lit8 v5, v5, 0x8

    .line 116
    .line 117
    add-int/2addr v1, v5

    .line 118
    and-int/2addr v1, v3

    .line 119
    goto :goto_0
.end method

.method public final f(I)V
    .locals 7

    .line 1
    iget v0, p0, LF/m;->d:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, LF/m;->d:I

    .line 6
    .line 7
    iget-object v0, p0, LF/m;->a:[J

    .line 8
    .line 9
    iget p0, p0, LF/m;->c:I

    .line 10
    .line 11
    shr-int/lit8 v1, p1, 0x3

    .line 12
    .line 13
    and-int/lit8 v2, p1, 0x7

    .line 14
    .line 15
    shl-int/lit8 v2, v2, 0x3

    .line 16
    .line 17
    aget-wide v3, v0, v1

    .line 18
    .line 19
    const-wide/16 v5, 0xff

    .line 20
    .line 21
    shl-long/2addr v5, v2

    .line 22
    not-long v5, v5

    .line 23
    and-long/2addr v3, v5

    .line 24
    const-wide/16 v5, 0xfe

    .line 25
    .line 26
    shl-long/2addr v5, v2

    .line 27
    or-long v2, v3, v5

    .line 28
    .line 29
    aput-wide v2, v0, v1

    .line 30
    .line 31
    add-int/lit8 p1, p1, -0x7

    .line 32
    .line 33
    and-int/2addr p1, p0

    .line 34
    and-int/lit8 p0, p0, 0x7

    .line 35
    .line 36
    add-int/2addr p1, p0

    .line 37
    shr-int/lit8 p0, p1, 0x3

    .line 38
    .line 39
    aput-wide v2, v0, p0

    .line 40
    .line 41
    return-void
.end method
