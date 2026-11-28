.class public final synthetic Lw0/w4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lw0/M4;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:F

.field public final synthetic g:F

.field public final synthetic h:Loi/p;

.field public final synthetic j:Loi/q;


# direct methods
.method public synthetic constructor <init>(Lw0/M4;JJJJFFLoi/p;Loi/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/w4;->a:Lw0/M4;

    .line 5
    .line 6
    iput-wide p2, p0, Lw0/w4;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, Lw0/w4;->c:J

    .line 9
    .line 10
    iput-wide p6, p0, Lw0/w4;->d:J

    .line 11
    .line 12
    iput-wide p8, p0, Lw0/w4;->e:J

    .line 13
    .line 14
    iput p10, p0, Lw0/w4;->f:F

    .line 15
    .line 16
    iput p11, p0, Lw0/w4;->g:F

    .line 17
    .line 18
    iput-object p12, p0, Lw0/w4;->h:Loi/p;

    .line 19
    .line 20
    iput-object p13, p0, Lw0/w4;->j:Loi/q;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    check-cast v2, LX0/e;

    .line 6
    .line 7
    const/high16 v3, 0x7fc00000    # Float.NaN

    .line 8
    .line 9
    invoke-static {v3, v3}, LO1/f;->e(FF)Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    iget-object v5, v0, Lw0/w4;->a:Lw0/M4;

    .line 14
    .line 15
    const-wide v12, 0xffffffffL

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    const/16 v14, 0x20

    .line 21
    .line 22
    const/4 v6, 0x2

    .line 23
    if-eqz v4, :cond_1

    .line 24
    .line 25
    iget-object v3, v5, Lw0/M4;->m:LO/D0;

    .line 26
    .line 27
    sget-object v4, LO/D0;->Vertical:LO/D0;

    .line 28
    .line 29
    if-ne v3, v4, :cond_0

    .line 30
    .line 31
    invoke-interface {v2}, LX0/e;->c()J

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    shr-long/2addr v3, v14

    .line 36
    long-to-int v3, v3

    .line 37
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    :goto_0
    int-to-float v4, v6

    .line 42
    div-float/2addr v3, v4

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-interface {v2}, LX0/e;->c()J

    .line 45
    .line 46
    .line 47
    move-result-wide v3

    .line 48
    and-long/2addr v3, v12

    .line 49
    long-to-int v3, v3

    .line 50
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-interface {v2, v3}, LO1/c;->A1(F)F

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    :goto_1
    sget-object v4, Lw0/y4;->a:Lw0/y4;

    .line 60
    .line 61
    iget-object v15, v5, Lw0/M4;->g:[F

    .line 62
    .line 63
    invoke-virtual {v5}, Lw0/M4;->c()F

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    const/4 v7, 0x0

    .line 68
    invoke-interface {v2, v7}, LO1/c;->q1(I)F

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    invoke-interface {v2, v7}, LO1/c;->q1(I)F

    .line 73
    .line 74
    .line 75
    move-result v9

    .line 76
    iget-object v10, v5, Lw0/M4;->k:Lz0/A0;

    .line 77
    .line 78
    invoke-virtual {v10}, Lz0/q1;->p()I

    .line 79
    .line 80
    .line 81
    move-result v10

    .line 82
    invoke-interface {v2, v10}, LO1/c;->q1(I)F

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    iget-object v11, v5, Lw0/M4;->l:Lz0/A0;

    .line 87
    .line 88
    invoke-virtual {v11}, Lz0/q1;->p()I

    .line 89
    .line 90
    .line 91
    move-result v11

    .line 92
    invoke-interface {v2, v11}, LO1/c;->q1(I)F

    .line 93
    .line 94
    .line 95
    move-result v11

    .line 96
    invoke-interface {v2, v3}, LO1/c;->r1(F)F

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    const/16 v16, 0x1

    .line 101
    .line 102
    sget-object v1, LO/D0;->Vertical:LO/D0;

    .line 103
    .line 104
    iget-object v5, v5, Lw0/M4;->m:LO/D0;

    .line 105
    .line 106
    if-ne v5, v1, :cond_2

    .line 107
    .line 108
    move/from16 v1, v16

    .line 109
    .line 110
    :goto_2
    move-wide/from16 v17, v12

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_2
    move v1, v7

    .line 114
    goto :goto_2

    .line 115
    :goto_3
    invoke-interface {v2}, LX0/e;->getLayoutDirection()LO1/n;

    .line 116
    .line 117
    .line 118
    move-result-object v12

    .line 119
    sget-object v13, LO1/n;->Rtl:LO1/n;

    .line 120
    .line 121
    if-ne v12, v13, :cond_3

    .line 122
    .line 123
    move/from16 v12, v16

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_3
    move v12, v7

    .line 127
    :goto_4
    if-eqz v12, :cond_4

    .line 128
    .line 129
    if-nez v1, :cond_4

    .line 130
    .line 131
    move/from16 v13, v16

    .line 132
    .line 133
    goto :goto_5

    .line 134
    :cond_4
    move v13, v7

    .line 135
    :goto_5
    invoke-interface {v2, v3}, LO1/c;->A1(F)F

    .line 136
    .line 137
    .line 138
    move-result v19

    .line 139
    if-eqz v1, :cond_5

    .line 140
    .line 141
    invoke-interface {v2}, LX0/e;->c()J

    .line 142
    .line 143
    .line 144
    move-result-wide v20

    .line 145
    move v3, v8

    .line 146
    and-long v7, v20, v17

    .line 147
    .line 148
    :goto_6
    long-to-int v7, v7

    .line 149
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    goto :goto_7

    .line 154
    :cond_5
    move v3, v8

    .line 155
    invoke-interface {v2}, LX0/e;->c()J

    .line 156
    .line 157
    .line 158
    move-result-wide v7

    .line 159
    shr-long/2addr v7, v14

    .line 160
    goto :goto_6

    .line 161
    :goto_7
    invoke-static {v15}, Lbi/n;->R([F)Ljava/lang/Float;

    .line 162
    .line 163
    .line 164
    move-result-object v8

    .line 165
    move/from16 v20, v14

    .line 166
    .line 167
    const/4 v14, 0x0

    .line 168
    invoke-static {v14, v8}, Lkotlin/jvm/internal/l;->a(FLjava/lang/Float;)Z

    .line 169
    .line 170
    .line 171
    move-result v8

    .line 172
    if-nez v8, :cond_7

    .line 173
    .line 174
    invoke-static {v15}, Lbi/n;->d0([F)Ljava/lang/Float;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    invoke-static {v14, v8}, Lkotlin/jvm/internal/l;->a(FLjava/lang/Float;)Z

    .line 179
    .line 180
    .line 181
    move-result v8

    .line 182
    if-eqz v8, :cond_6

    .line 183
    .line 184
    goto :goto_9

    .line 185
    :cond_6
    const/4 v8, 0x0

    .line 186
    :goto_8
    move/from16 v21, v14

    .line 187
    .line 188
    goto :goto_a

    .line 189
    :cond_7
    :goto_9
    move/from16 v8, v16

    .line 190
    .line 191
    goto :goto_8

    .line 192
    :goto_a
    invoke-static {v15}, Lbi/n;->R([F)Ljava/lang/Float;

    .line 193
    .line 194
    .line 195
    move-result-object v14

    .line 196
    invoke-static {v4, v14}, Lkotlin/jvm/internal/l;->a(FLjava/lang/Float;)Z

    .line 197
    .line 198
    .line 199
    move-result v14

    .line 200
    if-nez v14, :cond_9

    .line 201
    .line 202
    invoke-static {v15}, Lbi/n;->d0([F)Ljava/lang/Float;

    .line 203
    .line 204
    .line 205
    move-result-object v14

    .line 206
    invoke-static {v4, v14}, Lkotlin/jvm/internal/l;->a(FLjava/lang/Float;)Z

    .line 207
    .line 208
    .line 209
    move-result v14

    .line 210
    if-eqz v14, :cond_8

    .line 211
    .line 212
    goto :goto_b

    .line 213
    :cond_8
    const/4 v14, 0x0

    .line 214
    goto :goto_c

    .line 215
    :cond_9
    :goto_b
    move/from16 v14, v16

    .line 216
    .line 217
    :goto_c
    array-length v6, v15

    .line 218
    if-nez v6, :cond_b

    .line 219
    .line 220
    :cond_a
    move/from16 v23, v1

    .line 221
    .line 222
    move/from16 v1, v21

    .line 223
    .line 224
    goto :goto_e

    .line 225
    :cond_b
    if-nez v14, :cond_a

    .line 226
    .line 227
    sub-float v6, v7, v21

    .line 228
    .line 229
    move/from16 v23, v1

    .line 230
    .line 231
    const/4 v14, 0x2

    .line 232
    int-to-float v1, v14

    .line 233
    mul-float v1, v1, v19

    .line 234
    .line 235
    sub-float/2addr v6, v1

    .line 236
    mul-float/2addr v6, v4

    .line 237
    add-float v6, v6, v21

    .line 238
    .line 239
    add-float v6, v6, v19

    .line 240
    .line 241
    :goto_d
    move v1, v6

    .line 242
    goto :goto_f

    .line 243
    :goto_e
    invoke-static {v7, v1, v4, v1}, LI6/P;->a(FFFF)F

    .line 244
    .line 245
    .line 246
    move-result v6

    .line 247
    goto :goto_d

    .line 248
    :goto_f
    array-length v4, v15

    .line 249
    iget v4, v0, Lw0/w4;->g:F

    .line 250
    .line 251
    invoke-interface {v2, v4}, LO1/c;->A1(F)F

    .line 252
    .line 253
    .line 254
    move-result v14

    .line 255
    const/4 v4, 0x0

    .line 256
    int-to-float v6, v4

    .line 257
    iget v8, v0, Lw0/w4;->f:F

    .line 258
    .line 259
    invoke-static {v8, v6}, LO1/f;->a(FF)I

    .line 260
    .line 261
    .line 262
    move-result v6

    .line 263
    if-lez v6, :cond_d

    .line 264
    .line 265
    if-eqz v23, :cond_c

    .line 266
    .line 267
    invoke-interface {v2, v9}, LO1/c;->A1(F)F

    .line 268
    .line 269
    .line 270
    const/4 v3, 0x2

    .line 271
    int-to-float v3, v3

    .line 272
    invoke-interface {v2, v8}, LO1/c;->A1(F)F

    .line 273
    .line 274
    .line 275
    invoke-interface {v2, v11}, LO1/c;->A1(F)F

    .line 276
    .line 277
    .line 278
    move-result v6

    .line 279
    div-float/2addr v6, v3

    .line 280
    invoke-interface {v2, v8}, LO1/c;->A1(F)F

    .line 281
    .line 282
    .line 283
    move-result v3

    .line 284
    :goto_10
    add-float/2addr v3, v6

    .line 285
    move/from16 v22, v3

    .line 286
    .line 287
    goto :goto_11

    .line 288
    :cond_c
    move v6, v3

    .line 289
    const/4 v3, 0x2

    .line 290
    invoke-interface {v2, v6}, LO1/c;->A1(F)F

    .line 291
    .line 292
    .line 293
    int-to-float v3, v3

    .line 294
    invoke-interface {v2, v8}, LO1/c;->A1(F)F

    .line 295
    .line 296
    .line 297
    invoke-interface {v2, v10}, LO1/c;->A1(F)F

    .line 298
    .line 299
    .line 300
    move-result v6

    .line 301
    div-float/2addr v6, v3

    .line 302
    invoke-interface {v2, v8}, LO1/c;->A1(F)F

    .line 303
    .line 304
    .line 305
    move-result v3

    .line 306
    goto :goto_10

    .line 307
    :cond_d
    const/16 v22, 0x0

    .line 308
    .line 309
    :goto_11
    invoke-interface {v2}, LX0/e;->t()J

    .line 310
    .line 311
    .line 312
    move-result-wide v8

    .line 313
    if-eqz v23, :cond_e

    .line 314
    .line 315
    and-long v8, v8, v17

    .line 316
    .line 317
    :goto_12
    long-to-int v3, v8

    .line 318
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 319
    .line 320
    .line 321
    goto :goto_13

    .line 322
    :cond_e
    shr-long v8, v8, v20

    .line 323
    .line 324
    goto :goto_12

    .line 325
    :goto_13
    sub-float v3, v7, v22

    .line 326
    .line 327
    sub-float v3, v3, v19

    .line 328
    .line 329
    cmpg-float v3, v1, v3

    .line 330
    .line 331
    iget-object v6, v0, Lw0/w4;->h:Loi/p;

    .line 332
    .line 333
    if-gez v3, :cond_17

    .line 334
    .line 335
    if-eqz v13, :cond_f

    .line 336
    .line 337
    move/from16 v10, v19

    .line 338
    .line 339
    goto :goto_14

    .line 340
    :cond_f
    move v10, v14

    .line 341
    :goto_14
    if-eqz v13, :cond_10

    .line 342
    .line 343
    move v11, v14

    .line 344
    goto :goto_15

    .line 345
    :cond_10
    move/from16 v11, v19

    .line 346
    .line 347
    :goto_15
    add-float v3, v1, v22

    .line 348
    .line 349
    sub-float v8, v7, v3

    .line 350
    .line 351
    if-eqz v23, :cond_11

    .line 352
    .line 353
    const/16 v21, 0x0

    .line 354
    .line 355
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 356
    .line 357
    .line 358
    move-result v9

    .line 359
    move-object/from16 p1, v5

    .line 360
    .line 361
    int-to-long v4, v9

    .line 362
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 363
    .line 364
    .line 365
    move-result v9

    .line 366
    move/from16 v26, v1

    .line 367
    .line 368
    move-object/from16 v25, v2

    .line 369
    .line 370
    int-to-long v1, v9

    .line 371
    shl-long v4, v4, v20

    .line 372
    .line 373
    and-long v1, v1, v17

    .line 374
    .line 375
    or-long/2addr v1, v4

    .line 376
    :goto_16
    move-wide v4, v1

    .line 377
    goto :goto_18

    .line 378
    :cond_11
    move/from16 v26, v1

    .line 379
    .line 380
    move-object/from16 v25, v2

    .line 381
    .line 382
    move-object/from16 p1, v5

    .line 383
    .line 384
    const/16 v21, 0x0

    .line 385
    .line 386
    if-eqz v12, :cond_12

    .line 387
    .line 388
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 389
    .line 390
    .line 391
    move-result v1

    .line 392
    int-to-long v1, v1

    .line 393
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 394
    .line 395
    .line 396
    move-result v4

    .line 397
    :goto_17
    int-to-long v4, v4

    .line 398
    shl-long v1, v1, v20

    .line 399
    .line 400
    and-long v4, v4, v17

    .line 401
    .line 402
    or-long/2addr v1, v4

    .line 403
    goto :goto_16

    .line 404
    :cond_12
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    int-to-long v1, v1

    .line 409
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 410
    .line 411
    .line 412
    move-result v4

    .line 413
    goto :goto_17

    .line 414
    :goto_18
    if-eqz v23, :cond_13

    .line 415
    .line 416
    invoke-interface/range {v25 .. v25}, LX0/e;->c()J

    .line 417
    .line 418
    .line 419
    move-result-wide v1

    .line 420
    shr-long v1, v1, v20

    .line 421
    .line 422
    long-to-int v1, v1

    .line 423
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 428
    .line 429
    .line 430
    move-result v1

    .line 431
    int-to-long v1, v1

    .line 432
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 433
    .line 434
    .line 435
    move-result v3

    .line 436
    int-to-long v8, v3

    .line 437
    shl-long v1, v1, v20

    .line 438
    .line 439
    :goto_19
    and-long v8, v8, v17

    .line 440
    .line 441
    or-long/2addr v1, v8

    .line 442
    goto :goto_1a

    .line 443
    :cond_13
    if-eqz v12, :cond_14

    .line 444
    .line 445
    invoke-interface/range {v25 .. v25}, LX0/e;->c()J

    .line 446
    .line 447
    .line 448
    move-result-wide v1

    .line 449
    shr-long v1, v1, v20

    .line 450
    .line 451
    long-to-int v1, v1

    .line 452
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 453
    .line 454
    .line 455
    move-result v1

    .line 456
    sub-float/2addr v1, v3

    .line 457
    invoke-interface/range {v25 .. v25}, LX0/e;->c()J

    .line 458
    .line 459
    .line 460
    move-result-wide v2

    .line 461
    and-long v2, v2, v17

    .line 462
    .line 463
    long-to-int v2, v2

    .line 464
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 465
    .line 466
    .line 467
    move-result v2

    .line 468
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 469
    .line 470
    .line 471
    move-result v1

    .line 472
    int-to-long v8, v1

    .line 473
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 474
    .line 475
    .line 476
    move-result v1

    .line 477
    int-to-long v1, v1

    .line 478
    shl-long v8, v8, v20

    .line 479
    .line 480
    and-long v1, v1, v17

    .line 481
    .line 482
    or-long/2addr v1, v8

    .line 483
    goto :goto_1a

    .line 484
    :cond_14
    invoke-interface/range {v25 .. v25}, LX0/e;->c()J

    .line 485
    .line 486
    .line 487
    move-result-wide v1

    .line 488
    and-long v1, v1, v17

    .line 489
    .line 490
    long-to-int v1, v1

    .line 491
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 492
    .line 493
    .line 494
    move-result v1

    .line 495
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 496
    .line 497
    .line 498
    move-result v2

    .line 499
    int-to-long v2, v2

    .line 500
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 501
    .line 502
    .line 503
    move-result v1

    .line 504
    int-to-long v8, v1

    .line 505
    shl-long v1, v2, v20

    .line 506
    .line 507
    goto :goto_19

    .line 508
    :goto_1a
    iget-wide v8, v0, Lw0/w4;->b:J

    .line 509
    .line 510
    move-object/from16 v3, p1

    .line 511
    .line 512
    move/from16 p1, v7

    .line 513
    .line 514
    const/16 v24, 0x0

    .line 515
    .line 516
    move-wide/from16 v28, v1

    .line 517
    .line 518
    move-object v1, v6

    .line 519
    move-wide/from16 v6, v28

    .line 520
    .line 521
    move-object/from16 v2, v25

    .line 522
    .line 523
    invoke-static/range {v2 .. v11}, Lw0/y4;->f(LX0/e;LO/D0;JJJFF)V

    .line 524
    .line 525
    .line 526
    if-eqz v23, :cond_15

    .line 527
    .line 528
    invoke-interface {v2}, LX0/e;->t()J

    .line 529
    .line 530
    .line 531
    move-result-wide v4

    .line 532
    shr-long v4, v4, v20

    .line 533
    .line 534
    long-to-int v4, v4

    .line 535
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 536
    .line 537
    .line 538
    move-result v4

    .line 539
    sub-float v7, p1, v19

    .line 540
    .line 541
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 542
    .line 543
    .line 544
    move-result v4

    .line 545
    int-to-long v4, v4

    .line 546
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 547
    .line 548
    .line 549
    move-result v6

    .line 550
    int-to-long v6, v6

    .line 551
    shl-long v4, v4, v20

    .line 552
    .line 553
    and-long v6, v6, v17

    .line 554
    .line 555
    :goto_1b
    or-long/2addr v4, v6

    .line 556
    goto :goto_1d

    .line 557
    :cond_15
    if-eqz v12, :cond_16

    .line 558
    .line 559
    invoke-interface {v2}, LX0/e;->t()J

    .line 560
    .line 561
    .line 562
    move-result-wide v4

    .line 563
    and-long v4, v4, v17

    .line 564
    .line 565
    long-to-int v4, v4

    .line 566
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 567
    .line 568
    .line 569
    move-result v4

    .line 570
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 571
    .line 572
    .line 573
    move-result v5

    .line 574
    int-to-long v5, v5

    .line 575
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 576
    .line 577
    .line 578
    move-result v4

    .line 579
    :goto_1c
    int-to-long v7, v4

    .line 580
    shl-long v4, v5, v20

    .line 581
    .line 582
    and-long v6, v7, v17

    .line 583
    .line 584
    goto :goto_1b

    .line 585
    :cond_16
    sub-float v7, p1, v19

    .line 586
    .line 587
    invoke-interface {v2}, LX0/e;->t()J

    .line 588
    .line 589
    .line 590
    move-result-wide v4

    .line 591
    and-long v4, v4, v17

    .line 592
    .line 593
    long-to-int v4, v4

    .line 594
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 595
    .line 596
    .line 597
    move-result v4

    .line 598
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 599
    .line 600
    .line 601
    move-result v5

    .line 602
    int-to-long v5, v5

    .line 603
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 604
    .line 605
    .line 606
    move-result v4

    .line 607
    goto :goto_1c

    .line 608
    :goto_1d
    if-eqz v1, :cond_18

    .line 609
    .line 610
    new-instance v6, LU0/c;

    .line 611
    .line 612
    invoke-direct {v6, v4, v5}, LU0/c;-><init>(J)V

    .line 613
    .line 614
    .line 615
    invoke-interface {v1, v2, v6}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 616
    .line 617
    .line 618
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 619
    .line 620
    goto :goto_1e

    .line 621
    :cond_17
    move/from16 v26, v1

    .line 622
    .line 623
    move/from16 v24, v4

    .line 624
    .line 625
    move-object v3, v5

    .line 626
    move-object v1, v6

    .line 627
    move/from16 p1, v7

    .line 628
    .line 629
    :cond_18
    :goto_1e
    sub-float v25, v26, v22

    .line 630
    .line 631
    if-nez v13, :cond_19

    .line 632
    .line 633
    move/from16 v10, v19

    .line 634
    .line 635
    goto :goto_1f

    .line 636
    :cond_19
    move v10, v14

    .line 637
    :goto_1f
    if-eqz v13, :cond_1a

    .line 638
    .line 639
    move/from16 v11, v19

    .line 640
    .line 641
    goto :goto_20

    .line 642
    :cond_1a
    move v11, v14

    .line 643
    :goto_20
    if-eqz v13, :cond_1b

    .line 644
    .line 645
    move/from16 v4, v25

    .line 646
    .line 647
    const/16 v21, 0x0

    .line 648
    .line 649
    goto :goto_21

    .line 650
    :cond_1b
    const/16 v21, 0x0

    .line 651
    .line 652
    sub-float v4, v25, v21

    .line 653
    .line 654
    :goto_21
    cmpl-float v5, v4, v10

    .line 655
    .line 656
    if-lez v5, :cond_20

    .line 657
    .line 658
    if-eqz v23, :cond_1c

    .line 659
    .line 660
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 661
    .line 662
    .line 663
    move-result v5

    .line 664
    int-to-long v5, v5

    .line 665
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 666
    .line 667
    .line 668
    move-result v7

    .line 669
    :goto_22
    int-to-long v7, v7

    .line 670
    shl-long v5, v5, v20

    .line 671
    .line 672
    and-long v7, v7, v17

    .line 673
    .line 674
    or-long/2addr v5, v7

    .line 675
    goto :goto_23

    .line 676
    :cond_1c
    if-eqz v12, :cond_1d

    .line 677
    .line 678
    invoke-interface {v2}, LX0/e;->c()J

    .line 679
    .line 680
    .line 681
    move-result-wide v5

    .line 682
    shr-long v5, v5, v20

    .line 683
    .line 684
    long-to-int v5, v5

    .line 685
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 686
    .line 687
    .line 688
    move-result v5

    .line 689
    sub-float v5, v5, v25

    .line 690
    .line 691
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 692
    .line 693
    .line 694
    move-result v5

    .line 695
    int-to-long v5, v5

    .line 696
    const/16 v21, 0x0

    .line 697
    .line 698
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 699
    .line 700
    .line 701
    move-result v7

    .line 702
    goto :goto_22

    .line 703
    :cond_1d
    const/16 v21, 0x0

    .line 704
    .line 705
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 706
    .line 707
    .line 708
    move-result v5

    .line 709
    int-to-long v5, v5

    .line 710
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 711
    .line 712
    .line 713
    move-result v7

    .line 714
    goto :goto_22

    .line 715
    :goto_23
    if-eqz v23, :cond_1e

    .line 716
    .line 717
    invoke-interface {v2}, LX0/e;->c()J

    .line 718
    .line 719
    .line 720
    move-result-wide v7

    .line 721
    shr-long v7, v7, v20

    .line 722
    .line 723
    long-to-int v7, v7

    .line 724
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 725
    .line 726
    .line 727
    move-result v7

    .line 728
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 729
    .line 730
    .line 731
    move-result v7

    .line 732
    int-to-long v7, v7

    .line 733
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 734
    .line 735
    .line 736
    move-result v4

    .line 737
    :goto_24
    int-to-long v13, v4

    .line 738
    shl-long v7, v7, v20

    .line 739
    .line 740
    :goto_25
    and-long v13, v13, v17

    .line 741
    .line 742
    or-long/2addr v7, v13

    .line 743
    goto :goto_26

    .line 744
    :cond_1e
    if-eqz v12, :cond_1f

    .line 745
    .line 746
    invoke-interface {v2}, LX0/e;->c()J

    .line 747
    .line 748
    .line 749
    move-result-wide v7

    .line 750
    and-long v7, v7, v17

    .line 751
    .line 752
    long-to-int v4, v7

    .line 753
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 754
    .line 755
    .line 756
    move-result v4

    .line 757
    invoke-static/range {v25 .. v25}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 758
    .line 759
    .line 760
    move-result v7

    .line 761
    int-to-long v7, v7

    .line 762
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 763
    .line 764
    .line 765
    move-result v4

    .line 766
    goto :goto_24

    .line 767
    :cond_1f
    invoke-interface {v2}, LX0/e;->c()J

    .line 768
    .line 769
    .line 770
    move-result-wide v7

    .line 771
    and-long v7, v7, v17

    .line 772
    .line 773
    long-to-int v7, v7

    .line 774
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 775
    .line 776
    .line 777
    move-result v7

    .line 778
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 779
    .line 780
    .line 781
    move-result v4

    .line 782
    int-to-long v8, v4

    .line 783
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 784
    .line 785
    .line 786
    move-result v4

    .line 787
    int-to-long v13, v4

    .line 788
    shl-long v7, v8, v20

    .line 789
    .line 790
    goto :goto_25

    .line 791
    :goto_26
    iget-wide v13, v0, Lw0/w4;->c:J

    .line 792
    .line 793
    move-wide v4, v5

    .line 794
    move-wide v6, v7

    .line 795
    move-wide v8, v13

    .line 796
    invoke-static/range {v2 .. v11}, Lw0/y4;->f(LX0/e;LO/D0;JJJFF)V

    .line 797
    .line 798
    .line 799
    :cond_20
    const/16 v21, 0x0

    .line 800
    .line 801
    add-float v14, v21, v19

    .line 802
    .line 803
    sub-float v7, p1, v19

    .line 804
    .line 805
    sub-float v3, v26, v22

    .line 806
    .line 807
    add-float v4, v26, v22

    .line 808
    .line 809
    array-length v5, v15

    .line 810
    move/from16 v6, v24

    .line 811
    .line 812
    move v8, v6

    .line 813
    :goto_27
    if-ge v6, v5, :cond_26

    .line 814
    .line 815
    aget v9, v15, v6

    .line 816
    .line 817
    add-int/lit8 v10, v8, 0x1

    .line 818
    .line 819
    if-eqz v1, :cond_21

    .line 820
    .line 821
    array-length v11, v15

    .line 822
    add-int/lit8 v11, v11, -0x1

    .line 823
    .line 824
    if-ne v8, v11, :cond_21

    .line 825
    .line 826
    :goto_28
    move/from16 p1, v3

    .line 827
    .line 828
    move v9, v4

    .line 829
    const/16 v21, 0x0

    .line 830
    .line 831
    goto/16 :goto_2c

    .line 832
    .line 833
    :cond_21
    invoke-static {v14, v7, v9}, LO1/q;->m(FFF)F

    .line 834
    .line 835
    .line 836
    move-result v8

    .line 837
    cmpl-float v9, v8, v3

    .line 838
    .line 839
    if-ltz v9, :cond_22

    .line 840
    .line 841
    cmpg-float v9, v8, v4

    .line 842
    .line 843
    if-gtz v9, :cond_22

    .line 844
    .line 845
    goto :goto_28

    .line 846
    :cond_22
    if-eqz v23, :cond_23

    .line 847
    .line 848
    invoke-interface {v2}, LX0/e;->t()J

    .line 849
    .line 850
    .line 851
    move-result-wide v26

    .line 852
    move/from16 p1, v3

    .line 853
    .line 854
    move v9, v4

    .line 855
    shr-long v3, v26, v20

    .line 856
    .line 857
    long-to-int v3, v3

    .line 858
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 859
    .line 860
    .line 861
    move-result v3

    .line 862
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 863
    .line 864
    .line 865
    move-result v3

    .line 866
    int-to-long v3, v3

    .line 867
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 868
    .line 869
    .line 870
    move-result v11

    .line 871
    :goto_29
    move-wide/from16 v26, v3

    .line 872
    .line 873
    int-to-long v3, v11

    .line 874
    shl-long v26, v26, v20

    .line 875
    .line 876
    and-long v3, v3, v17

    .line 877
    .line 878
    or-long v3, v26, v3

    .line 879
    .line 880
    goto :goto_2a

    .line 881
    :cond_23
    move/from16 p1, v3

    .line 882
    .line 883
    move v9, v4

    .line 884
    if-eqz v12, :cond_24

    .line 885
    .line 886
    invoke-interface {v2}, LX0/e;->c()J

    .line 887
    .line 888
    .line 889
    move-result-wide v3

    .line 890
    shr-long v3, v3, v20

    .line 891
    .line 892
    long-to-int v3, v3

    .line 893
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 894
    .line 895
    .line 896
    move-result v3

    .line 897
    sub-float/2addr v3, v8

    .line 898
    invoke-interface {v2}, LX0/e;->t()J

    .line 899
    .line 900
    .line 901
    move-result-wide v26

    .line 902
    move v11, v3

    .line 903
    and-long v3, v26, v17

    .line 904
    .line 905
    long-to-int v3, v3

    .line 906
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 907
    .line 908
    .line 909
    move-result v3

    .line 910
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 911
    .line 912
    .line 913
    move-result v4

    .line 914
    move v11, v3

    .line 915
    int-to-long v3, v4

    .line 916
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 917
    .line 918
    .line 919
    move-result v11

    .line 920
    goto :goto_29

    .line 921
    :cond_24
    invoke-interface {v2}, LX0/e;->t()J

    .line 922
    .line 923
    .line 924
    move-result-wide v3

    .line 925
    and-long v3, v3, v17

    .line 926
    .line 927
    long-to-int v3, v3

    .line 928
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 929
    .line 930
    .line 931
    move-result v3

    .line 932
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 933
    .line 934
    .line 935
    move-result v4

    .line 936
    move v11, v3

    .line 937
    int-to-long v3, v4

    .line 938
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 939
    .line 940
    .line 941
    move-result v11

    .line 942
    goto :goto_29

    .line 943
    :goto_2a
    new-instance v11, LU0/c;

    .line 944
    .line 945
    invoke-direct {v11, v3, v4}, LU0/c;-><init>(J)V

    .line 946
    .line 947
    .line 948
    const/16 v21, 0x0

    .line 949
    .line 950
    cmpl-float v3, v8, v21

    .line 951
    .line 952
    if-ltz v3, :cond_25

    .line 953
    .line 954
    cmpg-float v3, v8, v25

    .line 955
    .line 956
    if-gtz v3, :cond_25

    .line 957
    .line 958
    iget-wide v3, v0, Lw0/w4;->e:J

    .line 959
    .line 960
    goto :goto_2b

    .line 961
    :cond_25
    iget-wide v3, v0, Lw0/w4;->d:J

    .line 962
    .line 963
    :goto_2b
    new-instance v8, LV0/y;

    .line 964
    .line 965
    invoke-direct {v8, v3, v4}, LV0/y;-><init>(J)V

    .line 966
    .line 967
    .line 968
    iget-object v3, v0, Lw0/w4;->j:Loi/q;

    .line 969
    .line 970
    invoke-interface {v3, v2, v11, v8}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 971
    .line 972
    .line 973
    :goto_2c
    add-int/lit8 v6, v6, 0x1

    .line 974
    .line 975
    move/from16 v3, p1

    .line 976
    .line 977
    move v4, v9

    .line 978
    move v8, v10

    .line 979
    goto/16 :goto_27

    .line 980
    .line 981
    :cond_26
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 982
    .line 983
    return-object v0
.end method
