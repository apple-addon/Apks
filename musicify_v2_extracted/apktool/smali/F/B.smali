.class public final LF/B;
.super LF/k;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "LF/k<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public f:I


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    const/4 v0, 0x6

    .line 5
    invoke-direct {p0, v0}, LF/B;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, LF/k;-><init>()V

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

    invoke-virtual {p0, p1}, LF/B;->f(I)V

    return-void

    .line 3
    :cond_1
    const-string p0, "Capacity must be a positive value."

    .line 4
    invoke-static {p0}, LE/a;->l(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final c()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LF/k;->e:I

    .line 3
    .line 4
    iget-object v1, p0, LF/k;->a:[J

    .line 5
    .line 6
    sget-object v2, LF/W;->a:[J

    .line 7
    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    const-wide v2, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    invoke-static {v1, v2, v3}, Lla/f0;->x([JJ)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LF/k;->a:[J

    .line 19
    .line 20
    iget v2, p0, LF/k;->d:I

    .line 21
    .line 22
    shr-int/lit8 v3, v2, 0x3

    .line 23
    .line 24
    and-int/lit8 v2, v2, 0x7

    .line 25
    .line 26
    shl-int/lit8 v2, v2, 0x3

    .line 27
    .line 28
    aget-wide v4, v1, v3

    .line 29
    .line 30
    const-wide/16 v6, 0xff

    .line 31
    .line 32
    shl-long/2addr v6, v2

    .line 33
    not-long v8, v6

    .line 34
    and-long/2addr v4, v8

    .line 35
    or-long/2addr v4, v6

    .line 36
    aput-wide v4, v1, v3

    .line 37
    .line 38
    :cond_0
    iget-object v1, p0, LF/k;->c:[Ljava/lang/Object;

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    iget v3, p0, LF/k;->d:I

    .line 42
    .line 43
    invoke-static {v1, v2, v0, v3}, Lla/f0;->v([Ljava/lang/Object;LUj/y;II)V

    .line 44
    .line 45
    .line 46
    iget v0, p0, LF/k;->d:I

    .line 47
    .line 48
    invoke-static {v0}, LF/W;->a(I)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iget v1, p0, LF/k;->e:I

    .line 53
    .line 54
    sub-int/2addr v0, v1

    .line 55
    iput v0, p0, LF/B;->f:I

    .line 56
    .line 57
    return-void
.end method

.method public final d(I)I
    .locals 36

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
    shl-int/lit8 v3, v1, 0x10

    .line 12
    .line 13
    xor-int/2addr v1, v3

    .line 14
    ushr-int/lit8 v3, v1, 0x7

    .line 15
    .line 16
    and-int/lit8 v1, v1, 0x7f

    .line 17
    .line 18
    iget v4, v0, LF/k;->d:I

    .line 19
    .line 20
    and-int v5, v3, v4

    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    :goto_0
    iget-object v8, v0, LF/k;->a:[J

    .line 24
    .line 25
    shr-int/lit8 v9, v5, 0x3

    .line 26
    .line 27
    and-int/lit8 v10, v5, 0x7

    .line 28
    .line 29
    shl-int/lit8 v10, v10, 0x3

    .line 30
    .line 31
    aget-wide v11, v8, v9

    .line 32
    .line 33
    ushr-long/2addr v11, v10

    .line 34
    const/4 v13, 0x1

    .line 35
    add-int/2addr v9, v13

    .line 36
    aget-wide v8, v8, v9

    .line 37
    .line 38
    rsub-int/lit8 v14, v10, 0x40

    .line 39
    .line 40
    shl-long/2addr v8, v14

    .line 41
    int-to-long v14, v10

    .line 42
    neg-long v14, v14

    .line 43
    const/16 v10, 0x3f

    .line 44
    .line 45
    shr-long/2addr v14, v10

    .line 46
    and-long/2addr v8, v14

    .line 47
    or-long/2addr v8, v11

    .line 48
    int-to-long v10, v1

    .line 49
    const-wide v14, 0x101010101010101L

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    mul-long v16, v10, v14

    .line 55
    .line 56
    move/from16 v18, v7

    .line 57
    .line 58
    const/4 v12, 0x0

    .line 59
    xor-long v6, v8, v16

    .line 60
    .line 61
    sub-long v14, v6, v14

    .line 62
    .line 63
    not-long v6, v6

    .line 64
    and-long/2addr v6, v14

    .line 65
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    and-long/2addr v6, v14

    .line 71
    :goto_1
    const-wide/16 v16, 0x0

    .line 72
    .line 73
    cmp-long v19, v6, v16

    .line 74
    .line 75
    if-eqz v19, :cond_1

    .line 76
    .line 77
    invoke-static {v6, v7}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 78
    .line 79
    .line 80
    move-result v16

    .line 81
    shr-int/lit8 v16, v16, 0x3

    .line 82
    .line 83
    add-int v16, v5, v16

    .line 84
    .line 85
    and-int v16, v16, v4

    .line 86
    .line 87
    move/from16 v19, v2

    .line 88
    .line 89
    iget-object v2, v0, LF/k;->b:[I

    .line 90
    .line 91
    aget v2, v2, v16

    .line 92
    .line 93
    move/from16 v20, v12

    .line 94
    .line 95
    move/from16 v12, p1

    .line 96
    .line 97
    if-ne v2, v12, :cond_0

    .line 98
    .line 99
    return v16

    .line 100
    :cond_0
    const-wide/16 v16, 0x1

    .line 101
    .line 102
    sub-long v16, v6, v16

    .line 103
    .line 104
    and-long v6, v6, v16

    .line 105
    .line 106
    move/from16 v2, v19

    .line 107
    .line 108
    move/from16 v12, v20

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_1
    move/from16 v19, v2

    .line 112
    .line 113
    move/from16 v20, v12

    .line 114
    .line 115
    move/from16 v12, p1

    .line 116
    .line 117
    not-long v6, v8

    .line 118
    const/4 v2, 0x6

    .line 119
    shl-long/2addr v6, v2

    .line 120
    and-long/2addr v6, v8

    .line 121
    and-long/2addr v6, v14

    .line 122
    cmp-long v2, v6, v16

    .line 123
    .line 124
    const/16 v6, 0x8

    .line 125
    .line 126
    if-eqz v2, :cond_f

    .line 127
    .line 128
    invoke-virtual {v0, v3}, LF/B;->e(I)I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    iget v2, v0, LF/B;->f:I

    .line 133
    .line 134
    const-wide/16 v16, 0xff

    .line 135
    .line 136
    if-nez v2, :cond_2

    .line 137
    .line 138
    iget-object v2, v0, LF/k;->a:[J

    .line 139
    .line 140
    shr-int/lit8 v5, v1, 0x3

    .line 141
    .line 142
    aget-wide v21, v2, v5

    .line 143
    .line 144
    and-int/lit8 v2, v1, 0x7

    .line 145
    .line 146
    shl-int/lit8 v2, v2, 0x3

    .line 147
    .line 148
    shr-long v21, v21, v2

    .line 149
    .line 150
    and-long v21, v21, v16

    .line 151
    .line 152
    const-wide/16 v23, 0xfe

    .line 153
    .line 154
    cmp-long v2, v21, v23

    .line 155
    .line 156
    if-nez v2, :cond_3

    .line 157
    .line 158
    :cond_2
    move/from16 v22, v13

    .line 159
    .line 160
    const/16 p1, 0x7

    .line 161
    .line 162
    const-wide/16 v26, 0x80

    .line 163
    .line 164
    goto/16 :goto_c

    .line 165
    .line 166
    :cond_3
    iget v1, v0, LF/k;->d:I

    .line 167
    .line 168
    if-le v1, v6, :cond_b

    .line 169
    .line 170
    iget v2, v0, LF/k;->e:I

    .line 171
    .line 172
    const/16 p1, 0x7

    .line 173
    .line 174
    int-to-long v4, v2

    .line 175
    const-wide/16 v21, 0x20

    .line 176
    .line 177
    mul-long v4, v4, v21

    .line 178
    .line 179
    int-to-long v1, v1

    .line 180
    const-wide/16 v21, 0x19

    .line 181
    .line 182
    mul-long v1, v1, v21

    .line 183
    .line 184
    invoke-static {v4, v5, v1, v2}, Ljava/lang/Long;->compareUnsigned(JJ)I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    if-gtz v1, :cond_a

    .line 189
    .line 190
    iget-object v1, v0, LF/k;->a:[J

    .line 191
    .line 192
    iget v2, v0, LF/k;->d:I

    .line 193
    .line 194
    iget-object v4, v0, LF/k;->b:[I

    .line 195
    .line 196
    iget-object v5, v0, LF/k;->c:[Ljava/lang/Object;

    .line 197
    .line 198
    add-int/lit8 v9, v2, 0x7

    .line 199
    .line 200
    shr-int/lit8 v9, v9, 0x3

    .line 201
    .line 202
    move/from16 v12, v20

    .line 203
    .line 204
    :goto_2
    if-ge v12, v9, :cond_4

    .line 205
    .line 206
    aget-wide v21, v1, v12

    .line 207
    .line 208
    move/from16 v25, v6

    .line 209
    .line 210
    const-wide/16 v26, 0x80

    .line 211
    .line 212
    and-long v6, v21, v14

    .line 213
    .line 214
    move v8, v13

    .line 215
    not-long v13, v6

    .line 216
    ushr-long v6, v6, p1

    .line 217
    .line 218
    add-long/2addr v13, v6

    .line 219
    const-wide v6, -0x101010101010102L

    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    and-long/2addr v6, v13

    .line 225
    aput-wide v6, v1, v12

    .line 226
    .line 227
    add-int/lit8 v12, v12, 0x1

    .line 228
    .line 229
    move v13, v8

    .line 230
    move/from16 v6, v25

    .line 231
    .line 232
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    goto :goto_2

    .line 238
    :cond_4
    move/from16 v25, v6

    .line 239
    .line 240
    move v8, v13

    .line 241
    const-wide/16 v26, 0x80

    .line 242
    .line 243
    invoke-static {v1}, Lbi/n;->U([J)I

    .line 244
    .line 245
    .line 246
    move-result v6

    .line 247
    add-int/lit8 v7, v6, -0x1

    .line 248
    .line 249
    aget-wide v12, v1, v7

    .line 250
    .line 251
    const-wide v14, 0xffffffffffffffL

    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    and-long/2addr v12, v14

    .line 257
    const-wide/high16 v21, -0x100000000000000L

    .line 258
    .line 259
    or-long v12, v12, v21

    .line 260
    .line 261
    aput-wide v12, v1, v7

    .line 262
    .line 263
    aget-wide v12, v1, v20

    .line 264
    .line 265
    aput-wide v12, v1, v6

    .line 266
    .line 267
    move/from16 v6, v20

    .line 268
    .line 269
    :goto_3
    if-eq v6, v2, :cond_9

    .line 270
    .line 271
    shr-int/lit8 v7, v6, 0x3

    .line 272
    .line 273
    aget-wide v12, v1, v7

    .line 274
    .line 275
    and-int/lit8 v9, v6, 0x7

    .line 276
    .line 277
    shl-int/lit8 v9, v9, 0x3

    .line 278
    .line 279
    shr-long/2addr v12, v9

    .line 280
    and-long v12, v12, v16

    .line 281
    .line 282
    cmp-long v18, v12, v26

    .line 283
    .line 284
    if-nez v18, :cond_5

    .line 285
    .line 286
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 287
    .line 288
    goto :goto_3

    .line 289
    :cond_5
    cmp-long v12, v12, v23

    .line 290
    .line 291
    if-eqz v12, :cond_6

    .line 292
    .line 293
    goto :goto_4

    .line 294
    :cond_6
    aget v12, v4, v6

    .line 295
    .line 296
    invoke-static {v12}, Ljava/lang/Integer;->hashCode(I)I

    .line 297
    .line 298
    .line 299
    move-result v12

    .line 300
    mul-int v12, v12, v19

    .line 301
    .line 302
    shl-int/lit8 v13, v12, 0x10

    .line 303
    .line 304
    xor-int/2addr v12, v13

    .line 305
    ushr-int/lit8 v13, v12, 0x7

    .line 306
    .line 307
    invoke-virtual {v0, v13}, LF/B;->e(I)I

    .line 308
    .line 309
    .line 310
    move-result v18

    .line 311
    and-int/2addr v13, v2

    .line 312
    sub-int v21, v18, v13

    .line 313
    .line 314
    and-int v21, v21, v2

    .line 315
    .line 316
    move/from16 v22, v8

    .line 317
    .line 318
    div-int/lit8 v8, v21, 0x8

    .line 319
    .line 320
    sub-int v13, v6, v13

    .line 321
    .line 322
    and-int/2addr v13, v2

    .line 323
    div-int/lit8 v13, v13, 0x8

    .line 324
    .line 325
    const-wide/high16 v28, -0x8000000000000000L

    .line 326
    .line 327
    if-ne v8, v13, :cond_7

    .line 328
    .line 329
    and-int/lit8 v8, v12, 0x7f

    .line 330
    .line 331
    int-to-long v12, v8

    .line 332
    aget-wide v30, v1, v7

    .line 333
    .line 334
    move-wide/from16 v32, v14

    .line 335
    .line 336
    shl-long v14, v16, v9

    .line 337
    .line 338
    not-long v14, v14

    .line 339
    and-long v14, v30, v14

    .line 340
    .line 341
    shl-long v8, v12, v9

    .line 342
    .line 343
    or-long/2addr v8, v14

    .line 344
    aput-wide v8, v1, v7

    .line 345
    .line 346
    array-length v7, v1

    .line 347
    add-int/lit8 v7, v7, -0x1

    .line 348
    .line 349
    aget-wide v8, v1, v20

    .line 350
    .line 351
    and-long v8, v8, v32

    .line 352
    .line 353
    or-long v8, v8, v28

    .line 354
    .line 355
    aput-wide v8, v1, v7

    .line 356
    .line 357
    add-int/lit8 v6, v6, 0x1

    .line 358
    .line 359
    move/from16 v8, v22

    .line 360
    .line 361
    :goto_5
    move-wide/from16 v14, v32

    .line 362
    .line 363
    goto :goto_3

    .line 364
    :cond_7
    move-wide/from16 v32, v14

    .line 365
    .line 366
    shr-int/lit8 v8, v18, 0x3

    .line 367
    .line 368
    aget-wide v13, v1, v8

    .line 369
    .line 370
    and-int/lit8 v15, v18, 0x7

    .line 371
    .line 372
    shl-int/lit8 v15, v15, 0x3

    .line 373
    .line 374
    shr-long v30, v13, v15

    .line 375
    .line 376
    and-long v30, v30, v16

    .line 377
    .line 378
    cmp-long v21, v30, v26

    .line 379
    .line 380
    if-nez v21, :cond_8

    .line 381
    .line 382
    and-int/lit8 v12, v12, 0x7f

    .line 383
    .line 384
    move-object/from16 v21, v4

    .line 385
    .line 386
    move-object/from16 v30, v5

    .line 387
    .line 388
    int-to-long v4, v12

    .line 389
    move-wide/from16 v34, v4

    .line 390
    .line 391
    shl-long v4, v16, v15

    .line 392
    .line 393
    not-long v4, v4

    .line 394
    and-long/2addr v4, v13

    .line 395
    shl-long v12, v34, v15

    .line 396
    .line 397
    or-long/2addr v4, v12

    .line 398
    aput-wide v4, v1, v8

    .line 399
    .line 400
    aget-wide v4, v1, v7

    .line 401
    .line 402
    shl-long v12, v16, v9

    .line 403
    .line 404
    not-long v12, v12

    .line 405
    and-long/2addr v4, v12

    .line 406
    shl-long v8, v26, v9

    .line 407
    .line 408
    or-long/2addr v4, v8

    .line 409
    aput-wide v4, v1, v7

    .line 410
    .line 411
    aget v4, v21, v6

    .line 412
    .line 413
    aput v4, v21, v18

    .line 414
    .line 415
    aput v20, v21, v6

    .line 416
    .line 417
    aget-object v4, v30, v6

    .line 418
    .line 419
    aput-object v4, v30, v18

    .line 420
    .line 421
    const/4 v4, 0x0

    .line 422
    aput-object v4, v30, v6

    .line 423
    .line 424
    goto :goto_6

    .line 425
    :cond_8
    move-object/from16 v21, v4

    .line 426
    .line 427
    move-object/from16 v30, v5

    .line 428
    .line 429
    and-int/lit8 v4, v12, 0x7f

    .line 430
    .line 431
    int-to-long v4, v4

    .line 432
    move-wide/from16 v34, v4

    .line 433
    .line 434
    shl-long v4, v16, v15

    .line 435
    .line 436
    not-long v4, v4

    .line 437
    and-long/2addr v4, v13

    .line 438
    shl-long v12, v34, v15

    .line 439
    .line 440
    or-long/2addr v4, v12

    .line 441
    aput-wide v4, v1, v8

    .line 442
    .line 443
    aget v4, v21, v18

    .line 444
    .line 445
    aget v5, v21, v6

    .line 446
    .line 447
    aput v5, v21, v18

    .line 448
    .line 449
    aput v4, v21, v6

    .line 450
    .line 451
    aget-object v4, v30, v18

    .line 452
    .line 453
    aget-object v5, v30, v6

    .line 454
    .line 455
    aput-object v5, v30, v18

    .line 456
    .line 457
    aput-object v4, v30, v6

    .line 458
    .line 459
    add-int/lit8 v6, v6, -0x1

    .line 460
    .line 461
    :goto_6
    array-length v4, v1

    .line 462
    add-int/lit8 v4, v4, -0x1

    .line 463
    .line 464
    aget-wide v7, v1, v20

    .line 465
    .line 466
    and-long v7, v7, v32

    .line 467
    .line 468
    or-long v7, v7, v28

    .line 469
    .line 470
    aput-wide v7, v1, v4

    .line 471
    .line 472
    add-int/lit8 v6, v6, 0x1

    .line 473
    .line 474
    move-object/from16 v4, v21

    .line 475
    .line 476
    move/from16 v8, v22

    .line 477
    .line 478
    move-object/from16 v5, v30

    .line 479
    .line 480
    goto :goto_5

    .line 481
    :cond_9
    move/from16 v22, v8

    .line 482
    .line 483
    iget v1, v0, LF/k;->d:I

    .line 484
    .line 485
    invoke-static {v1}, LF/W;->a(I)I

    .line 486
    .line 487
    .line 488
    move-result v1

    .line 489
    iget v2, v0, LF/k;->e:I

    .line 490
    .line 491
    sub-int/2addr v1, v2

    .line 492
    iput v1, v0, LF/B;->f:I

    .line 493
    .line 494
    goto/16 :goto_b

    .line 495
    .line 496
    :cond_a
    :goto_7
    move/from16 v22, v13

    .line 497
    .line 498
    const-wide/16 v26, 0x80

    .line 499
    .line 500
    goto :goto_8

    .line 501
    :cond_b
    const/16 p1, 0x7

    .line 502
    .line 503
    goto :goto_7

    .line 504
    :goto_8
    iget v1, v0, LF/k;->d:I

    .line 505
    .line 506
    invoke-static {v1}, LF/W;->c(I)I

    .line 507
    .line 508
    .line 509
    move-result v1

    .line 510
    iget-object v2, v0, LF/k;->a:[J

    .line 511
    .line 512
    iget-object v4, v0, LF/k;->b:[I

    .line 513
    .line 514
    iget-object v5, v0, LF/k;->c:[Ljava/lang/Object;

    .line 515
    .line 516
    iget v6, v0, LF/k;->d:I

    .line 517
    .line 518
    invoke-virtual {v0, v1}, LF/B;->f(I)V

    .line 519
    .line 520
    .line 521
    iget-object v1, v0, LF/k;->a:[J

    .line 522
    .line 523
    iget-object v7, v0, LF/k;->b:[I

    .line 524
    .line 525
    iget-object v8, v0, LF/k;->c:[Ljava/lang/Object;

    .line 526
    .line 527
    iget v9, v0, LF/k;->d:I

    .line 528
    .line 529
    move/from16 v12, v20

    .line 530
    .line 531
    :goto_9
    if-ge v12, v6, :cond_d

    .line 532
    .line 533
    shr-int/lit8 v13, v12, 0x3

    .line 534
    .line 535
    aget-wide v13, v2, v13

    .line 536
    .line 537
    and-int/lit8 v15, v12, 0x7

    .line 538
    .line 539
    shl-int/lit8 v15, v15, 0x3

    .line 540
    .line 541
    shr-long/2addr v13, v15

    .line 542
    and-long v13, v13, v16

    .line 543
    .line 544
    cmp-long v13, v13, v26

    .line 545
    .line 546
    if-gez v13, :cond_c

    .line 547
    .line 548
    aget v13, v4, v12

    .line 549
    .line 550
    invoke-static {v13}, Ljava/lang/Integer;->hashCode(I)I

    .line 551
    .line 552
    .line 553
    move-result v14

    .line 554
    mul-int v14, v14, v19

    .line 555
    .line 556
    shl-int/lit8 v15, v14, 0x10

    .line 557
    .line 558
    xor-int/2addr v14, v15

    .line 559
    ushr-int/lit8 v15, v14, 0x7

    .line 560
    .line 561
    invoke-virtual {v0, v15}, LF/B;->e(I)I

    .line 562
    .line 563
    .line 564
    move-result v15

    .line 565
    and-int/lit8 v14, v14, 0x7f

    .line 566
    .line 567
    move-object/from16 v21, v1

    .line 568
    .line 569
    move-object/from16 v18, v2

    .line 570
    .line 571
    int-to-long v1, v14

    .line 572
    shr-int/lit8 v14, v15, 0x3

    .line 573
    .line 574
    and-int/lit8 v23, v15, 0x7

    .line 575
    .line 576
    shl-int/lit8 v23, v23, 0x3

    .line 577
    .line 578
    aget-wide v24, v21, v14

    .line 579
    .line 580
    move-wide/from16 v28, v1

    .line 581
    .line 582
    shl-long v1, v16, v23

    .line 583
    .line 584
    not-long v1, v1

    .line 585
    and-long v1, v24, v1

    .line 586
    .line 587
    shl-long v23, v28, v23

    .line 588
    .line 589
    or-long v1, v1, v23

    .line 590
    .line 591
    aput-wide v1, v21, v14

    .line 592
    .line 593
    add-int/lit8 v14, v15, -0x7

    .line 594
    .line 595
    and-int/2addr v14, v9

    .line 596
    and-int/lit8 v23, v9, 0x7

    .line 597
    .line 598
    add-int v14, v14, v23

    .line 599
    .line 600
    shr-int/lit8 v14, v14, 0x3

    .line 601
    .line 602
    aput-wide v1, v21, v14

    .line 603
    .line 604
    aput v13, v7, v15

    .line 605
    .line 606
    aget-object v1, v5, v12

    .line 607
    .line 608
    aput-object v1, v8, v15

    .line 609
    .line 610
    goto :goto_a

    .line 611
    :cond_c
    move-object/from16 v21, v1

    .line 612
    .line 613
    move-object/from16 v18, v2

    .line 614
    .line 615
    :goto_a
    add-int/lit8 v12, v12, 0x1

    .line 616
    .line 617
    move-object/from16 v2, v18

    .line 618
    .line 619
    move-object/from16 v1, v21

    .line 620
    .line 621
    goto :goto_9

    .line 622
    :cond_d
    :goto_b
    invoke-virtual {v0, v3}, LF/B;->e(I)I

    .line 623
    .line 624
    .line 625
    move-result v1

    .line 626
    :goto_c
    iget v2, v0, LF/k;->e:I

    .line 627
    .line 628
    add-int/lit8 v2, v2, 0x1

    .line 629
    .line 630
    iput v2, v0, LF/k;->e:I

    .line 631
    .line 632
    iget v2, v0, LF/B;->f:I

    .line 633
    .line 634
    iget-object v3, v0, LF/k;->a:[J

    .line 635
    .line 636
    shr-int/lit8 v4, v1, 0x3

    .line 637
    .line 638
    aget-wide v5, v3, v4

    .line 639
    .line 640
    and-int/lit8 v7, v1, 0x7

    .line 641
    .line 642
    shl-int/lit8 v7, v7, 0x3

    .line 643
    .line 644
    shr-long v8, v5, v7

    .line 645
    .line 646
    and-long v8, v8, v16

    .line 647
    .line 648
    cmp-long v8, v8, v26

    .line 649
    .line 650
    if-nez v8, :cond_e

    .line 651
    .line 652
    move/from16 v20, v22

    .line 653
    .line 654
    :cond_e
    sub-int v2, v2, v20

    .line 655
    .line 656
    iput v2, v0, LF/B;->f:I

    .line 657
    .line 658
    iget v0, v0, LF/k;->d:I

    .line 659
    .line 660
    shl-long v8, v16, v7

    .line 661
    .line 662
    not-long v8, v8

    .line 663
    and-long/2addr v5, v8

    .line 664
    shl-long v7, v10, v7

    .line 665
    .line 666
    or-long/2addr v5, v7

    .line 667
    aput-wide v5, v3, v4

    .line 668
    .line 669
    add-int/lit8 v2, v1, -0x7

    .line 670
    .line 671
    and-int/2addr v2, v0

    .line 672
    and-int/lit8 v0, v0, 0x7

    .line 673
    .line 674
    add-int/2addr v2, v0

    .line 675
    shr-int/lit8 v0, v2, 0x3

    .line 676
    .line 677
    aput-wide v5, v3, v0

    .line 678
    .line 679
    return v1

    .line 680
    :cond_f
    move/from16 v25, v6

    .line 681
    .line 682
    add-int/lit8 v7, v18, 0x8

    .line 683
    .line 684
    add-int/2addr v5, v7

    .line 685
    and-int/2addr v5, v4

    .line 686
    move/from16 v2, v19

    .line 687
    .line 688
    goto/16 :goto_0
.end method

.method public final e(I)I
    .locals 9

    .line 1
    iget v0, p0, LF/k;->d:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    iget-object v2, p0, LF/k;->a:[J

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

.method public final f(I)V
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
    iput p1, p0, LF/k;->d:I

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
    iput-object v0, p0, LF/k;->a:[J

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
    iget v0, p0, LF/k;->d:I

    .line 57
    .line 58
    invoke-static {v0}, LF/W;->a(I)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    iget v1, p0, LF/k;->e:I

    .line 63
    .line 64
    sub-int/2addr v0, v1

    .line 65
    iput v0, p0, LF/B;->f:I

    .line 66
    .line 67
    new-array v0, p1, [I

    .line 68
    .line 69
    iput-object v0, p0, LF/k;->b:[I

    .line 70
    .line 71
    new-array p1, p1, [Ljava/lang/Object;

    .line 72
    .line 73
    iput-object p1, p0, LF/k;->c:[Ljava/lang/Object;

    .line 74
    .line 75
    return-void
.end method

.method public final g(I)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TV;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->hashCode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, -0x3361d2af    # -8.293031E7f

    .line 6
    .line 7
    .line 8
    mul-int/2addr v0, v1

    .line 9
    shl-int/lit8 v1, v0, 0x10

    .line 10
    .line 11
    xor-int/2addr v0, v1

    .line 12
    and-int/lit8 v1, v0, 0x7f

    .line 13
    .line 14
    iget v2, p0, LF/k;->d:I

    .line 15
    .line 16
    ushr-int/lit8 v0, v0, 0x7

    .line 17
    .line 18
    and-int/2addr v0, v2

    .line 19
    const/4 v3, 0x0

    .line 20
    :goto_0
    iget-object v4, p0, LF/k;->a:[J

    .line 21
    .line 22
    shr-int/lit8 v5, v0, 0x3

    .line 23
    .line 24
    and-int/lit8 v6, v0, 0x7

    .line 25
    .line 26
    shl-int/lit8 v6, v6, 0x3

    .line 27
    .line 28
    aget-wide v7, v4, v5

    .line 29
    .line 30
    ushr-long/2addr v7, v6

    .line 31
    add-int/lit8 v5, v5, 0x1

    .line 32
    .line 33
    aget-wide v4, v4, v5

    .line 34
    .line 35
    rsub-int/lit8 v9, v6, 0x40

    .line 36
    .line 37
    shl-long/2addr v4, v9

    .line 38
    int-to-long v9, v6

    .line 39
    neg-long v9, v9

    .line 40
    const/16 v6, 0x3f

    .line 41
    .line 42
    shr-long/2addr v9, v6

    .line 43
    and-long/2addr v4, v9

    .line 44
    or-long/2addr v4, v7

    .line 45
    int-to-long v6, v1

    .line 46
    const-wide v8, 0x101010101010101L

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    mul-long/2addr v6, v8

    .line 52
    xor-long/2addr v6, v4

    .line 53
    sub-long v8, v6, v8

    .line 54
    .line 55
    not-long v6, v6

    .line 56
    and-long/2addr v6, v8

    .line 57
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    and-long/2addr v6, v8

    .line 63
    :goto_1
    const-wide/16 v10, 0x0

    .line 64
    .line 65
    cmp-long v12, v6, v10

    .line 66
    .line 67
    if-eqz v12, :cond_1

    .line 68
    .line 69
    invoke-static {v6, v7}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    shr-int/lit8 v10, v10, 0x3

    .line 74
    .line 75
    add-int/2addr v10, v0

    .line 76
    and-int/2addr v10, v2

    .line 77
    iget-object v11, p0, LF/k;->b:[I

    .line 78
    .line 79
    aget v11, v11, v10

    .line 80
    .line 81
    if-ne v11, p1, :cond_0

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_0
    const-wide/16 v10, 0x1

    .line 85
    .line 86
    sub-long v10, v6, v10

    .line 87
    .line 88
    and-long/2addr v6, v10

    .line 89
    goto :goto_1

    .line 90
    :cond_1
    not-long v6, v4

    .line 91
    const/4 v12, 0x6

    .line 92
    shl-long/2addr v6, v12

    .line 93
    and-long/2addr v4, v6

    .line 94
    and-long/2addr v4, v8

    .line 95
    cmp-long v4, v4, v10

    .line 96
    .line 97
    if-eqz v4, :cond_3

    .line 98
    .line 99
    const/4 v10, -0x1

    .line 100
    :goto_2
    if-ltz v10, :cond_2

    .line 101
    .line 102
    invoke-virtual {p0, v10}, LF/B;->h(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0

    .line 107
    :cond_2
    const/4 p0, 0x0

    .line 108
    return-object p0

    .line 109
    :cond_3
    add-int/lit8 v3, v3, 0x8

    .line 110
    .line 111
    add-int/2addr v0, v3

    .line 112
    and-int/2addr v0, v2

    .line 113
    goto :goto_0
.end method

.method public final h(I)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TV;"
        }
    .end annotation

    .line 1
    iget v0, p0, LF/k;->e:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, LF/k;->e:I

    .line 6
    .line 7
    iget-object v0, p0, LF/k;->a:[J

    .line 8
    .line 9
    iget v1, p0, LF/k;->d:I

    .line 10
    .line 11
    shr-int/lit8 v2, p1, 0x3

    .line 12
    .line 13
    and-int/lit8 v3, p1, 0x7

    .line 14
    .line 15
    shl-int/lit8 v3, v3, 0x3

    .line 16
    .line 17
    aget-wide v4, v0, v2

    .line 18
    .line 19
    const-wide/16 v6, 0xff

    .line 20
    .line 21
    shl-long/2addr v6, v3

    .line 22
    not-long v6, v6

    .line 23
    and-long/2addr v4, v6

    .line 24
    const-wide/16 v6, 0xfe

    .line 25
    .line 26
    shl-long/2addr v6, v3

    .line 27
    or-long v3, v4, v6

    .line 28
    .line 29
    aput-wide v3, v0, v2

    .line 30
    .line 31
    add-int/lit8 v2, p1, -0x7

    .line 32
    .line 33
    and-int/2addr v2, v1

    .line 34
    and-int/lit8 v1, v1, 0x7

    .line 35
    .line 36
    add-int/2addr v2, v1

    .line 37
    shr-int/lit8 v1, v2, 0x3

    .line 38
    .line 39
    aput-wide v3, v0, v1

    .line 40
    .line 41
    iget-object p0, p0, LF/k;->c:[Ljava/lang/Object;

    .line 42
    .line 43
    aget-object v0, p0, p1

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    aput-object v1, p0, p1

    .line 47
    .line 48
    return-object v0
.end method

.method public final i(ILjava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITV;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LF/B;->d(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, LF/k;->b:[I

    .line 6
    .line 7
    aput p1, v1, v0

    .line 8
    .line 9
    iget-object p0, p0, LF/k;->c:[Ljava/lang/Object;

    .line 10
    .line 11
    aput-object p2, p0, v0

    .line 12
    .line 13
    return-void
.end method
