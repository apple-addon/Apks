.class public final Lz4/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw4/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz4/a$a;
    }
.end annotation


# instance fields
.field public final a:LC3/K;

.field public final b:LC3/K;

.field public final c:Lz4/a$a;

.field public d:Ljava/util/zip/Inflater;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC3/K;

    .line 5
    .line 6
    invoke-direct {v0}, LC3/K;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lz4/a;->a:LC3/K;

    .line 10
    .line 11
    new-instance v0, LC3/K;

    .line 12
    .line 13
    invoke-direct {v0}, LC3/K;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lz4/a;->b:LC3/K;

    .line 17
    .line 18
    new-instance v0, Lz4/a$a;

    .line 19
    .line 20
    invoke-direct {v0}, Lz4/a$a;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lz4/a;->c:Lz4/a$a;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final b([BIILw4/n$b;LC3/o;)V
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Lw4/n$b;",
            "LC3/o<",
            "Lw4/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    const/16 v3, 0x80

    .line 7
    .line 8
    add-int v5, v1, p3

    .line 9
    .line 10
    iget-object v6, v0, Lz4/a;->a:LC3/K;

    .line 11
    .line 12
    move-object/from16 v7, p1

    .line 13
    .line 14
    invoke-virtual {v6, v7, v5}, LC3/K;->L([BI)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v6, v1}, LC3/K;->N(I)V

    .line 18
    .line 19
    .line 20
    iget-object v1, v0, Lz4/a;->d:Ljava/util/zip/Inflater;

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    new-instance v1, Ljava/util/zip/Inflater;

    .line 25
    .line 26
    invoke-direct {v1}, Ljava/util/zip/Inflater;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v1, v0, Lz4/a;->d:Ljava/util/zip/Inflater;

    .line 30
    .line 31
    :cond_0
    iget-object v1, v0, Lz4/a;->d:Ljava/util/zip/Inflater;

    .line 32
    .line 33
    sget v5, LC3/d0;->a:I

    .line 34
    .line 35
    invoke-virtual {v6}, LC3/K;->a()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    if-lez v5, :cond_1

    .line 40
    .line 41
    invoke-virtual {v6}, LC3/K;->j()I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    const/16 v7, 0x78

    .line 46
    .line 47
    if-ne v5, v7, :cond_1

    .line 48
    .line 49
    iget-object v5, v0, Lz4/a;->b:LC3/K;

    .line 50
    .line 51
    invoke-static {v6, v5, v1}, LC3/d0;->G(LC3/K;LC3/K;Ljava/util/zip/Inflater;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    iget-object v1, v5, LC3/K;->a:[B

    .line 58
    .line 59
    iget v5, v5, LC3/K;->c:I

    .line 60
    .line 61
    invoke-virtual {v6, v1, v5}, LC3/K;->L([BI)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v0, v0, Lz4/a;->c:Lz4/a$a;

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    iput v1, v0, Lz4/a$a;->d:I

    .line 68
    .line 69
    iput v1, v0, Lz4/a$a;->e:I

    .line 70
    .line 71
    iput v1, v0, Lz4/a$a;->f:I

    .line 72
    .line 73
    iput v1, v0, Lz4/a$a;->g:I

    .line 74
    .line 75
    iput v1, v0, Lz4/a$a;->h:I

    .line 76
    .line 77
    iput v1, v0, Lz4/a$a;->i:I

    .line 78
    .line 79
    iget-object v5, v0, Lz4/a$a;->a:LC3/K;

    .line 80
    .line 81
    invoke-virtual {v5, v1}, LC3/K;->K(I)V

    .line 82
    .line 83
    .line 84
    iput-boolean v1, v0, Lz4/a$a;->c:Z

    .line 85
    .line 86
    new-instance v8, Ljava/util/ArrayList;

    .line 87
    .line 88
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 89
    .line 90
    .line 91
    :goto_0
    invoke-virtual {v6}, LC3/K;->a()I

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    const/4 v9, 0x3

    .line 96
    if-lt v7, v9, :cond_16

    .line 97
    .line 98
    iget v7, v6, LC3/K;->c:I

    .line 99
    .line 100
    invoke-virtual {v6}, LC3/K;->A()I

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    invoke-virtual {v6}, LC3/K;->H()I

    .line 105
    .line 106
    .line 107
    move-result v11

    .line 108
    iget v12, v6, LC3/K;->b:I

    .line 109
    .line 110
    add-int/2addr v12, v11

    .line 111
    if-le v12, v7, :cond_2

    .line 112
    .line 113
    invoke-virtual {v6, v7}, LC3/K;->N(I)V

    .line 114
    .line 115
    .line 116
    move v2, v1

    .line 117
    move v10, v3

    .line 118
    move-object v1, v5

    .line 119
    const/4 v13, 0x0

    .line 120
    const/4 v15, 0x1

    .line 121
    goto/16 :goto_f

    .line 122
    .line 123
    :cond_2
    iget-object v7, v0, Lz4/a$a;->b:[I

    .line 124
    .line 125
    if-eq v10, v3, :cond_c

    .line 126
    .line 127
    packed-switch v10, :pswitch_data_0

    .line 128
    .line 129
    .line 130
    :cond_3
    :goto_1
    move/from16 v18, v3

    .line 131
    .line 132
    move-object/from16 p1, v5

    .line 133
    .line 134
    goto/16 :goto_4

    .line 135
    .line 136
    :pswitch_0
    const/16 v7, 0x13

    .line 137
    .line 138
    if-ge v11, v7, :cond_4

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_4
    invoke-virtual {v6}, LC3/K;->H()I

    .line 142
    .line 143
    .line 144
    move-result v7

    .line 145
    iput v7, v0, Lz4/a$a;->d:I

    .line 146
    .line 147
    invoke-virtual {v6}, LC3/K;->H()I

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    iput v7, v0, Lz4/a$a;->e:I

    .line 152
    .line 153
    const/16 v7, 0xb

    .line 154
    .line 155
    invoke-virtual {v6, v7}, LC3/K;->O(I)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v6}, LC3/K;->H()I

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    iput v7, v0, Lz4/a$a;->f:I

    .line 163
    .line 164
    invoke-virtual {v6}, LC3/K;->H()I

    .line 165
    .line 166
    .line 167
    move-result v7

    .line 168
    iput v7, v0, Lz4/a$a;->g:I

    .line 169
    .line 170
    goto :goto_1

    .line 171
    :pswitch_1
    if-ge v11, v2, :cond_5

    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_5
    invoke-virtual {v6, v9}, LC3/K;->O(I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v6}, LC3/K;->A()I

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    and-int/2addr v7, v3

    .line 182
    if-eqz v7, :cond_6

    .line 183
    .line 184
    const/4 v7, 0x1

    .line 185
    goto :goto_2

    .line 186
    :cond_6
    move v7, v1

    .line 187
    :goto_2
    add-int/lit8 v9, v11, -0x4

    .line 188
    .line 189
    if-eqz v7, :cond_9

    .line 190
    .line 191
    const/4 v7, 0x7

    .line 192
    if-ge v9, v7, :cond_7

    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_7
    invoke-virtual {v6}, LC3/K;->D()I

    .line 196
    .line 197
    .line 198
    move-result v7

    .line 199
    if-ge v7, v2, :cond_8

    .line 200
    .line 201
    goto :goto_1

    .line 202
    :cond_8
    invoke-virtual {v6}, LC3/K;->H()I

    .line 203
    .line 204
    .line 205
    move-result v9

    .line 206
    iput v9, v0, Lz4/a$a;->h:I

    .line 207
    .line 208
    invoke-virtual {v6}, LC3/K;->H()I

    .line 209
    .line 210
    .line 211
    move-result v9

    .line 212
    iput v9, v0, Lz4/a$a;->i:I

    .line 213
    .line 214
    sub-int/2addr v7, v2

    .line 215
    invoke-virtual {v5, v7}, LC3/K;->K(I)V

    .line 216
    .line 217
    .line 218
    add-int/lit8 v9, v11, -0xb

    .line 219
    .line 220
    :cond_9
    iget v7, v5, LC3/K;->b:I

    .line 221
    .line 222
    iget v10, v5, LC3/K;->c:I

    .line 223
    .line 224
    if-ge v7, v10, :cond_3

    .line 225
    .line 226
    if-lez v9, :cond_3

    .line 227
    .line 228
    sub-int/2addr v10, v7

    .line 229
    invoke-static {v9, v10}, Ljava/lang/Math;->min(II)I

    .line 230
    .line 231
    .line 232
    move-result v9

    .line 233
    iget-object v10, v5, LC3/K;->a:[B

    .line 234
    .line 235
    invoke-virtual {v6, v10, v7, v9}, LC3/K;->k([BII)V

    .line 236
    .line 237
    .line 238
    add-int/2addr v7, v9

    .line 239
    invoke-virtual {v5, v7}, LC3/K;->N(I)V

    .line 240
    .line 241
    .line 242
    goto :goto_1

    .line 243
    :pswitch_2
    rem-int/lit8 v9, v11, 0x5

    .line 244
    .line 245
    const/4 v10, 0x2

    .line 246
    if-eq v9, v10, :cond_a

    .line 247
    .line 248
    goto :goto_1

    .line 249
    :cond_a
    invoke-virtual {v6, v10}, LC3/K;->O(I)V

    .line 250
    .line 251
    .line 252
    invoke-static {v7, v1}, Ljava/util/Arrays;->fill([II)V

    .line 253
    .line 254
    .line 255
    div-int/lit8 v11, v11, 0x5

    .line 256
    .line 257
    move v9, v1

    .line 258
    :goto_3
    if-ge v9, v11, :cond_b

    .line 259
    .line 260
    invoke-virtual {v6}, LC3/K;->A()I

    .line 261
    .line 262
    .line 263
    move-result v10

    .line 264
    invoke-virtual {v6}, LC3/K;->A()I

    .line 265
    .line 266
    .line 267
    move-result v14

    .line 268
    invoke-virtual {v6}, LC3/K;->A()I

    .line 269
    .line 270
    .line 271
    move-result v15

    .line 272
    invoke-virtual {v6}, LC3/K;->A()I

    .line 273
    .line 274
    .line 275
    move-result v16

    .line 276
    invoke-virtual {v6}, LC3/K;->A()I

    .line 277
    .line 278
    .line 279
    move-result v17

    .line 280
    int-to-double v13, v14

    .line 281
    sub-int/2addr v15, v3

    .line 282
    move/from16 v18, v3

    .line 283
    .line 284
    int-to-double v2, v15

    .line 285
    const-wide v19, 0x3ff66e978d4fdf3bL    # 1.402

    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    mul-double v19, v19, v2

    .line 291
    .line 292
    move-object/from16 p1, v5

    .line 293
    .line 294
    const/4 v15, 0x1

    .line 295
    add-double v4, v19, v13

    .line 296
    .line 297
    double-to-int v4, v4

    .line 298
    add-int/lit8 v5, v16, -0x80

    .line 299
    .line 300
    move-wide/from16 v19, v2

    .line 301
    .line 302
    int-to-double v1, v5

    .line 303
    const-wide v21, 0x3fd60663c74fb54aL    # 0.34414

    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    mul-double v21, v21, v1

    .line 309
    .line 310
    sub-double v21, v13, v21

    .line 311
    .line 312
    const-wide v23, 0x3fe6da3c21187e7cL    # 0.71414

    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    mul-double v19, v19, v23

    .line 318
    .line 319
    move-wide/from16 v23, v1

    .line 320
    .line 321
    sub-double v1, v21, v19

    .line 322
    .line 323
    double-to-int v1, v1

    .line 324
    const-wide v2, 0x3ffc5a1cac083127L    # 1.772

    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    mul-double v2, v2, v23

    .line 330
    .line 331
    add-double/2addr v2, v13

    .line 332
    double-to-int v2, v2

    .line 333
    shl-int/lit8 v3, v17, 0x18

    .line 334
    .line 335
    const/16 v5, 0xff

    .line 336
    .line 337
    const/4 v13, 0x0

    .line 338
    invoke-static {v4, v13, v5}, LC3/d0;->j(III)I

    .line 339
    .line 340
    .line 341
    move-result v4

    .line 342
    shl-int/lit8 v4, v4, 0x10

    .line 343
    .line 344
    or-int/2addr v3, v4

    .line 345
    invoke-static {v1, v13, v5}, LC3/d0;->j(III)I

    .line 346
    .line 347
    .line 348
    move-result v1

    .line 349
    shl-int/lit8 v1, v1, 0x8

    .line 350
    .line 351
    or-int/2addr v1, v3

    .line 352
    invoke-static {v2, v13, v5}, LC3/d0;->j(III)I

    .line 353
    .line 354
    .line 355
    move-result v2

    .line 356
    or-int/2addr v1, v2

    .line 357
    aput v1, v7, v10

    .line 358
    .line 359
    add-int/2addr v9, v15

    .line 360
    move-object/from16 v5, p1

    .line 361
    .line 362
    move/from16 v3, v18

    .line 363
    .line 364
    const/4 v1, 0x0

    .line 365
    const/4 v2, 0x4

    .line 366
    goto :goto_3

    .line 367
    :cond_b
    move/from16 v18, v3

    .line 368
    .line 369
    move-object/from16 p1, v5

    .line 370
    .line 371
    const/4 v15, 0x1

    .line 372
    iput-boolean v15, v0, Lz4/a$a;->c:Z

    .line 373
    .line 374
    :goto_4
    move-object/from16 v1, p1

    .line 375
    .line 376
    move/from16 v10, v18

    .line 377
    .line 378
    const/4 v2, 0x0

    .line 379
    const/4 v13, 0x0

    .line 380
    const/4 v15, 0x1

    .line 381
    goto/16 :goto_e

    .line 382
    .line 383
    :cond_c
    move/from16 v18, v3

    .line 384
    .line 385
    move-object/from16 p1, v5

    .line 386
    .line 387
    iget v1, v0, Lz4/a$a;->d:I

    .line 388
    .line 389
    if-eqz v1, :cond_14

    .line 390
    .line 391
    iget v1, v0, Lz4/a$a;->e:I

    .line 392
    .line 393
    if-eqz v1, :cond_14

    .line 394
    .line 395
    iget v1, v0, Lz4/a$a;->h:I

    .line 396
    .line 397
    if-eqz v1, :cond_14

    .line 398
    .line 399
    iget v1, v0, Lz4/a$a;->i:I

    .line 400
    .line 401
    if-eqz v1, :cond_14

    .line 402
    .line 403
    move-object/from16 v1, p1

    .line 404
    .line 405
    iget v2, v1, LC3/K;->c:I

    .line 406
    .line 407
    if-eqz v2, :cond_d

    .line 408
    .line 409
    iget v3, v1, LC3/K;->b:I

    .line 410
    .line 411
    if-ne v3, v2, :cond_d

    .line 412
    .line 413
    iget-boolean v2, v0, Lz4/a$a;->c:Z

    .line 414
    .line 415
    if-nez v2, :cond_e

    .line 416
    .line 417
    :cond_d
    :goto_5
    move/from16 v10, v18

    .line 418
    .line 419
    const/4 v2, 0x0

    .line 420
    const/4 v15, 0x1

    .line 421
    goto/16 :goto_c

    .line 422
    .line 423
    :cond_e
    const/4 v13, 0x0

    .line 424
    invoke-virtual {v1, v13}, LC3/K;->N(I)V

    .line 425
    .line 426
    .line 427
    iget v2, v0, Lz4/a$a;->h:I

    .line 428
    .line 429
    iget v3, v0, Lz4/a$a;->i:I

    .line 430
    .line 431
    mul-int/2addr v2, v3

    .line 432
    new-array v3, v2, [I

    .line 433
    .line 434
    const/4 v4, 0x0

    .line 435
    :goto_6
    if-ge v4, v2, :cond_13

    .line 436
    .line 437
    invoke-virtual {v1}, LC3/K;->A()I

    .line 438
    .line 439
    .line 440
    move-result v5

    .line 441
    if-eqz v5, :cond_10

    .line 442
    .line 443
    const/4 v15, 0x1

    .line 444
    add-int/lit8 v9, v4, 0x1

    .line 445
    .line 446
    aget v5, v7, v5

    .line 447
    .line 448
    aput v5, v3, v4

    .line 449
    .line 450
    move v4, v9

    .line 451
    :cond_f
    move/from16 v10, v18

    .line 452
    .line 453
    goto :goto_a

    .line 454
    :cond_10
    const/4 v15, 0x1

    .line 455
    invoke-virtual {v1}, LC3/K;->A()I

    .line 456
    .line 457
    .line 458
    move-result v5

    .line 459
    if-eqz v5, :cond_f

    .line 460
    .line 461
    and-int/lit8 v9, v5, 0x40

    .line 462
    .line 463
    if-nez v9, :cond_11

    .line 464
    .line 465
    and-int/lit8 v9, v5, 0x3f

    .line 466
    .line 467
    :goto_7
    move/from16 v10, v18

    .line 468
    .line 469
    goto :goto_8

    .line 470
    :cond_11
    and-int/lit8 v9, v5, 0x3f

    .line 471
    .line 472
    shl-int/lit8 v9, v9, 0x8

    .line 473
    .line 474
    invoke-virtual {v1}, LC3/K;->A()I

    .line 475
    .line 476
    .line 477
    move-result v10

    .line 478
    or-int/2addr v9, v10

    .line 479
    goto :goto_7

    .line 480
    :goto_8
    and-int/2addr v5, v10

    .line 481
    if-nez v5, :cond_12

    .line 482
    .line 483
    const/4 v13, 0x0

    .line 484
    aget v5, v7, v13

    .line 485
    .line 486
    goto :goto_9

    .line 487
    :cond_12
    invoke-virtual {v1}, LC3/K;->A()I

    .line 488
    .line 489
    .line 490
    move-result v5

    .line 491
    aget v5, v7, v5

    .line 492
    .line 493
    :goto_9
    add-int/2addr v9, v4

    .line 494
    invoke-static {v3, v4, v9, v5}, Ljava/util/Arrays;->fill([IIII)V

    .line 495
    .line 496
    .line 497
    move v4, v9

    .line 498
    :goto_a
    move/from16 v18, v10

    .line 499
    .line 500
    goto :goto_6

    .line 501
    :cond_13
    move/from16 v10, v18

    .line 502
    .line 503
    const/4 v15, 0x1

    .line 504
    iget v2, v0, Lz4/a$a;->h:I

    .line 505
    .line 506
    iget v4, v0, Lz4/a$a;->i:I

    .line 507
    .line 508
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 509
    .line 510
    invoke-static {v3, v2, v4, v5}, Landroid/graphics/Bitmap;->createBitmap([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    new-instance v3, LB3/a$a;

    .line 515
    .line 516
    invoke-direct {v3}, LB3/a$a;-><init>()V

    .line 517
    .line 518
    .line 519
    iput-object v2, v3, LB3/a$a;->b:Landroid/graphics/Bitmap;

    .line 520
    .line 521
    const/4 v2, 0x0

    .line 522
    iput-object v2, v3, LB3/a$a;->a:Ljava/lang/CharSequence;

    .line 523
    .line 524
    iget v2, v0, Lz4/a$a;->f:I

    .line 525
    .line 526
    int-to-float v2, v2

    .line 527
    iget v4, v0, Lz4/a$a;->d:I

    .line 528
    .line 529
    int-to-float v4, v4

    .line 530
    div-float/2addr v2, v4

    .line 531
    iput v2, v3, LB3/a$a;->h:F

    .line 532
    .line 533
    const/4 v13, 0x0

    .line 534
    iput v13, v3, LB3/a$a;->i:I

    .line 535
    .line 536
    iget v2, v0, Lz4/a$a;->g:I

    .line 537
    .line 538
    int-to-float v2, v2

    .line 539
    iget v5, v0, Lz4/a$a;->e:I

    .line 540
    .line 541
    int-to-float v5, v5

    .line 542
    div-float/2addr v2, v5

    .line 543
    iput v2, v3, LB3/a$a;->e:F

    .line 544
    .line 545
    iput v13, v3, LB3/a$a;->f:I

    .line 546
    .line 547
    iput v13, v3, LB3/a$a;->g:I

    .line 548
    .line 549
    iget v2, v0, Lz4/a$a;->h:I

    .line 550
    .line 551
    int-to-float v2, v2

    .line 552
    div-float/2addr v2, v4

    .line 553
    iput v2, v3, LB3/a$a;->l:F

    .line 554
    .line 555
    iget v2, v0, Lz4/a$a;->i:I

    .line 556
    .line 557
    int-to-float v2, v2

    .line 558
    div-float/2addr v2, v5

    .line 559
    iput v2, v3, LB3/a$a;->m:F

    .line 560
    .line 561
    invoke-virtual {v3}, LB3/a$a;->a()LB3/a;

    .line 562
    .line 563
    .line 564
    move-result-object v13

    .line 565
    :goto_b
    const/4 v2, 0x0

    .line 566
    goto :goto_d

    .line 567
    :cond_14
    move-object/from16 v1, p1

    .line 568
    .line 569
    goto/16 :goto_5

    .line 570
    .line 571
    :goto_c
    move-object v13, v2

    .line 572
    goto :goto_b

    .line 573
    :goto_d
    iput v2, v0, Lz4/a$a;->d:I

    .line 574
    .line 575
    iput v2, v0, Lz4/a$a;->e:I

    .line 576
    .line 577
    iput v2, v0, Lz4/a$a;->f:I

    .line 578
    .line 579
    iput v2, v0, Lz4/a$a;->g:I

    .line 580
    .line 581
    iput v2, v0, Lz4/a$a;->h:I

    .line 582
    .line 583
    iput v2, v0, Lz4/a$a;->i:I

    .line 584
    .line 585
    invoke-virtual {v1, v2}, LC3/K;->K(I)V

    .line 586
    .line 587
    .line 588
    iput-boolean v2, v0, Lz4/a$a;->c:Z

    .line 589
    .line 590
    :goto_e
    invoke-virtual {v6, v12}, LC3/K;->N(I)V

    .line 591
    .line 592
    .line 593
    :goto_f
    if-eqz v13, :cond_15

    .line 594
    .line 595
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 596
    .line 597
    .line 598
    :cond_15
    move-object v5, v1

    .line 599
    move v1, v2

    .line 600
    move v3, v10

    .line 601
    const/4 v2, 0x4

    .line 602
    goto/16 :goto_0

    .line 603
    .line 604
    :cond_16
    new-instance v7, Lw4/c;

    .line 605
    .line 606
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    invoke-direct/range {v7 .. v12}, Lw4/c;-><init>(Ljava/util/List;JJ)V

    .line 617
    .line 618
    .line 619
    move-object/from16 v0, p5

    .line 620
    .line 621
    invoke-interface {v0, v7}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 622
    .line 623
    .line 624
    return-void

    .line 625
    :pswitch_data_0
    .packed-switch 0x14
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
