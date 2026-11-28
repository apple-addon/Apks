.class public final LSb/t3;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LSb/t3$b;
    }
.end annotation


# static fields
.field public static final a:F

.field public static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x24

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, LSb/t3;->a:F

    .line 5
    .line 6
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 7
    .line 8
    double-to-float v0, v0

    .line 9
    sput v0, LSb/t3;->b:F

    .line 10
    .line 11
    return-void
.end method

.method public static final a(Ljava/lang/String;Loi/a;LO0/i;ZJLSb/u3;Lz0/n;II)V
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
            "ZJ",
            "LSb/u3;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v0, p8

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/16 v4, 0x20

    .line 9
    .line 10
    const/4 v5, 0x4

    .line 11
    const/16 v6, 0x10

    .line 12
    .line 13
    const-string v7, "text"

    .line 14
    .line 15
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v7, "onClick"

    .line 19
    .line 20
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const v7, -0x502ef0d3

    .line 24
    .line 25
    .line 26
    move-object/from16 v8, p7

    .line 27
    .line 28
    invoke-interface {v8, v7}, Lz0/n;->i(I)Lz0/q;

    .line 29
    .line 30
    .line 31
    move-result-object v12

    .line 32
    and-int/lit8 v7, v0, 0x6

    .line 33
    .line 34
    const/4 v8, 0x2

    .line 35
    if-nez v7, :cond_1

    .line 36
    .line 37
    invoke-virtual {v12, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-eqz v7, :cond_0

    .line 42
    .line 43
    move v7, v5

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move v7, v8

    .line 46
    :goto_0
    or-int/2addr v7, v0

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move v7, v0

    .line 49
    :goto_1
    and-int/lit8 v9, v0, 0x30

    .line 50
    .line 51
    if-nez v9, :cond_3

    .line 52
    .line 53
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v9

    .line 57
    if-eqz v9, :cond_2

    .line 58
    .line 59
    move v9, v4

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    move v9, v6

    .line 62
    :goto_2
    or-int/2addr v7, v9

    .line 63
    :cond_3
    and-int/lit8 v5, p9, 0x4

    .line 64
    .line 65
    if-eqz v5, :cond_5

    .line 66
    .line 67
    or-int/lit16 v7, v7, 0x180

    .line 68
    .line 69
    :cond_4
    move-object/from16 v9, p2

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_5
    and-int/lit16 v9, v0, 0x180

    .line 73
    .line 74
    if-nez v9, :cond_4

    .line 75
    .line 76
    move-object/from16 v9, p2

    .line 77
    .line 78
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v10

    .line 82
    if-eqz v10, :cond_6

    .line 83
    .line 84
    const/16 v10, 0x100

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_6
    const/16 v10, 0x80

    .line 88
    .line 89
    :goto_3
    or-int/2addr v7, v10

    .line 90
    :goto_4
    or-int/lit16 v7, v7, 0xc00

    .line 91
    .line 92
    and-int/lit16 v10, v0, 0x6000

    .line 93
    .line 94
    if-nez v10, :cond_9

    .line 95
    .line 96
    and-int/lit8 v10, p9, 0x10

    .line 97
    .line 98
    if-nez v10, :cond_7

    .line 99
    .line 100
    move-wide/from16 v10, p4

    .line 101
    .line 102
    invoke-virtual {v12, v10, v11}, Lz0/q;->f(J)Z

    .line 103
    .line 104
    .line 105
    move-result v13

    .line 106
    if-eqz v13, :cond_8

    .line 107
    .line 108
    const/16 v13, 0x4000

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_7
    move-wide/from16 v10, p4

    .line 112
    .line 113
    :cond_8
    const/16 v13, 0x2000

    .line 114
    .line 115
    :goto_5
    or-int/2addr v7, v13

    .line 116
    goto :goto_6

    .line 117
    :cond_9
    move-wide/from16 v10, p4

    .line 118
    .line 119
    :goto_6
    and-int/lit8 v4, p9, 0x20

    .line 120
    .line 121
    const/high16 v13, 0x30000

    .line 122
    .line 123
    if-eqz v4, :cond_b

    .line 124
    .line 125
    or-int/2addr v7, v13

    .line 126
    :cond_a
    move-object/from16 v13, p6

    .line 127
    .line 128
    goto :goto_8

    .line 129
    :cond_b
    and-int/2addr v13, v0

    .line 130
    if-nez v13, :cond_a

    .line 131
    .line 132
    move-object/from16 v13, p6

    .line 133
    .line 134
    invoke-virtual {v12, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v14

    .line 138
    if-eqz v14, :cond_c

    .line 139
    .line 140
    const/high16 v14, 0x20000

    .line 141
    .line 142
    goto :goto_7

    .line 143
    :cond_c
    const/high16 v14, 0x10000

    .line 144
    .line 145
    :goto_7
    or-int/2addr v7, v14

    .line 146
    :goto_8
    const v14, 0x12493

    .line 147
    .line 148
    .line 149
    and-int/2addr v14, v7

    .line 150
    const v15, 0x12492

    .line 151
    .line 152
    .line 153
    if-ne v14, v15, :cond_e

    .line 154
    .line 155
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 156
    .line 157
    .line 158
    move-result v14

    .line 159
    if-nez v14, :cond_d

    .line 160
    .line 161
    goto :goto_9

    .line 162
    :cond_d
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 163
    .line 164
    .line 165
    move/from16 v4, p3

    .line 166
    .line 167
    move-object v3, v9

    .line 168
    move-wide v5, v10

    .line 169
    move-object v7, v13

    .line 170
    goto/16 :goto_14

    .line 171
    .line 172
    :cond_e
    :goto_9
    invoke-virtual {v12}, Lz0/q;->z0()V

    .line 173
    .line 174
    .line 175
    and-int/lit8 v14, v0, 0x1

    .line 176
    .line 177
    const v15, -0xe001

    .line 178
    .line 179
    .line 180
    if-eqz v14, :cond_11

    .line 181
    .line 182
    invoke-virtual {v12}, Lz0/q;->g0()Z

    .line 183
    .line 184
    .line 185
    move-result v14

    .line 186
    if-eqz v14, :cond_f

    .line 187
    .line 188
    goto :goto_b

    .line 189
    :cond_f
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 190
    .line 191
    .line 192
    and-int/lit8 v4, p9, 0x10

    .line 193
    .line 194
    if-eqz v4, :cond_10

    .line 195
    .line 196
    and-int/2addr v7, v15

    .line 197
    :cond_10
    move/from16 v5, p3

    .line 198
    .line 199
    :goto_a
    move/from16 v18, v7

    .line 200
    .line 201
    move-object v4, v9

    .line 202
    move-wide v6, v10

    .line 203
    move-object v9, v13

    .line 204
    goto :goto_c

    .line 205
    :cond_11
    :goto_b
    if-eqz v5, :cond_12

    .line 206
    .line 207
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 208
    .line 209
    move-object v9, v5

    .line 210
    :cond_12
    and-int/lit8 v5, p9, 0x10

    .line 211
    .line 212
    if-eqz v5, :cond_13

    .line 213
    .line 214
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 215
    .line 216
    invoke-virtual {v12, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    check-cast v5, Lbc/a;

    .line 221
    .line 222
    iget-wide v5, v5, Lbc/a;->i:J

    .line 223
    .line 224
    and-int/2addr v7, v15

    .line 225
    move-wide v10, v5

    .line 226
    :cond_13
    if-eqz v4, :cond_14

    .line 227
    .line 228
    sget-object v4, LSb/u3;->Filled:LSb/u3;

    .line 229
    .line 230
    move-object v5, v9

    .line 231
    move-object v9, v4

    .line 232
    move-object v4, v5

    .line 233
    move v5, v3

    .line 234
    move/from16 v18, v7

    .line 235
    .line 236
    move-wide v6, v10

    .line 237
    goto :goto_c

    .line 238
    :cond_14
    move v5, v3

    .line 239
    goto :goto_a

    .line 240
    :goto_c
    invoke-virtual {v12}, Lz0/q;->Z()V

    .line 241
    .line 242
    .line 243
    sget-object v10, LRb/n;->d:Lz0/E1;

    .line 244
    .line 245
    invoke-virtual {v12, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v11

    .line 249
    check-cast v11, Lbc/a;

    .line 250
    .line 251
    iget-wide v13, v11, Lbc/a;->A:J

    .line 252
    .line 253
    sget-object v11, LSb/t3$b;->a:[I

    .line 254
    .line 255
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 256
    .line 257
    .line 258
    move-result v15

    .line 259
    aget v15, v11, v15

    .line 260
    .line 261
    const/4 v0, 0x3

    .line 262
    if-eq v15, v3, :cond_17

    .line 263
    .line 264
    if-eq v15, v8, :cond_16

    .line 265
    .line 266
    if-ne v15, v0, :cond_15

    .line 267
    .line 268
    move-wide v15, v13

    .line 269
    goto :goto_d

    .line 270
    :cond_15
    new-instance v0, Lai/n;

    .line 271
    .line 272
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 273
    .line 274
    .line 275
    throw v0

    .line 276
    :cond_16
    move-wide v15, v6

    .line 277
    goto :goto_d

    .line 278
    :cond_17
    sget-wide v15, LV0/y;->e:J

    .line 279
    .line 280
    :goto_d
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 281
    .line 282
    .line 283
    move-result v17

    .line 284
    aget v11, v11, v17

    .line 285
    .line 286
    const/16 v17, 0x0

    .line 287
    .line 288
    if-eq v11, v3, :cond_1a

    .line 289
    .line 290
    if-eq v11, v8, :cond_19

    .line 291
    .line 292
    if-ne v11, v0, :cond_18

    .line 293
    .line 294
    new-instance v8, LV0/y;

    .line 295
    .line 296
    invoke-direct {v8, v13, v14}, LV0/y;-><init>(J)V

    .line 297
    .line 298
    .line 299
    goto :goto_e

    .line 300
    :cond_18
    new-instance v0, Lai/n;

    .line 301
    .line 302
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 303
    .line 304
    .line 305
    throw v0

    .line 306
    :cond_19
    new-instance v8, LV0/y;

    .line 307
    .line 308
    invoke-direct {v8, v6, v7}, LV0/y;-><init>(J)V

    .line 309
    .line 310
    .line 311
    goto :goto_e

    .line 312
    :cond_1a
    move-object/from16 v8, v17

    .line 313
    .line 314
    :goto_e
    sget-object v11, LSb/u3;->Filled:LSb/u3;

    .line 315
    .line 316
    const/4 v13, 0x0

    .line 317
    if-ne v9, v11, :cond_1b

    .line 318
    .line 319
    move v11, v3

    .line 320
    goto :goto_f

    .line 321
    :cond_1b
    move v11, v13

    .line 322
    :goto_f
    sget v14, LSb/t3;->a:F

    .line 323
    .line 324
    invoke-static {v4, v14}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 325
    .line 326
    .line 327
    move-result-object v19

    .line 328
    sget-object v14, LRb/n;->f:Lz0/E1;

    .line 329
    .line 330
    invoke-virtual {v12, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v14

    .line 334
    check-cast v14, Lbc/f;

    .line 335
    .line 336
    iget-object v14, v14, Lbc/f;->k:La0/g;

    .line 337
    .line 338
    move/from16 p2, v0

    .line 339
    .line 340
    const/16 v0, 0x14

    .line 341
    .line 342
    int-to-float v0, v0

    .line 343
    int-to-float v13, v13

    .line 344
    new-instance v3, LS/T0;

    .line 345
    .line 346
    invoke-direct {v3, v0, v13, v0, v13}, LS/T0;-><init>(FFFF)V

    .line 347
    .line 348
    .line 349
    if-eqz v8, :cond_1c

    .line 350
    .line 351
    sget v0, LSb/t3;->b:F

    .line 352
    .line 353
    move-object/from16 p3, v3

    .line 354
    .line 355
    iget-wide v2, v8, LV0/y;->a:J

    .line 356
    .line 357
    invoke-static {v2, v3, v0}, LBd/c;->b(JF)LK/M;

    .line 358
    .line 359
    .line 360
    move-result-object v17

    .line 361
    :goto_10
    move-object/from16 v0, v17

    .line 362
    .line 363
    goto :goto_11

    .line 364
    :cond_1c
    move-object/from16 p3, v3

    .line 365
    .line 366
    goto :goto_10

    .line 367
    :goto_11
    sget-object v2, Lw0/C;->a:LS/T0;

    .line 368
    .line 369
    if-eqz v11, :cond_1d

    .line 370
    .line 371
    move-wide v2, v6

    .line 372
    goto :goto_12

    .line 373
    :cond_1d
    sget-wide v2, LV0/y;->h:J

    .line 374
    .line 375
    :goto_12
    if-eqz v11, :cond_1e

    .line 376
    .line 377
    const v8, 0x3ecccccd    # 0.4f

    .line 378
    .line 379
    .line 380
    invoke-static {v6, v7, v8}, LV0/y;->b(JF)J

    .line 381
    .line 382
    .line 383
    move-result-wide v20

    .line 384
    goto :goto_13

    .line 385
    :cond_1e
    sget-wide v20, LV0/y;->h:J

    .line 386
    .line 387
    :goto_13
    invoke-virtual {v12, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v8

    .line 391
    check-cast v8, Lbc/a;

    .line 392
    .line 393
    iget-wide v10, v8, Lbc/a;->C:J

    .line 394
    .line 395
    const/16 v17, 0x0

    .line 396
    .line 397
    move-wide/from16 v22, v2

    .line 398
    .line 399
    move-object v2, v4

    .line 400
    move v4, v5

    .line 401
    move-object v5, v14

    .line 402
    move-wide/from16 v24, v20

    .line 403
    .line 404
    move-object/from16 v20, v9

    .line 405
    .line 406
    move-wide/from16 v8, v22

    .line 407
    .line 408
    move-wide/from16 v22, v15

    .line 409
    .line 410
    move-object/from16 v16, v12

    .line 411
    .line 412
    move-wide v14, v10

    .line 413
    move-wide/from16 v10, v22

    .line 414
    .line 415
    move-wide/from16 v12, v24

    .line 416
    .line 417
    invoke-static/range {v8 .. v17}, Lw0/C;->a(JJJJLz0/n;I)Lw0/B;

    .line 418
    .line 419
    .line 420
    move-result-object v3

    .line 421
    move-object/from16 v12, v16

    .line 422
    .line 423
    new-instance v8, LSb/t3$a;

    .line 424
    .line 425
    invoke-direct {v8, v1, v10, v11}, LSb/t3$a;-><init>(Ljava/lang/String;J)V

    .line 426
    .line 427
    .line 428
    const v9, 0x3c9c631d

    .line 429
    .line 430
    .line 431
    const/4 v10, 0x1

    .line 432
    invoke-static {v9, v10, v8, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 433
    .line 434
    .line 435
    move-result-object v11

    .line 436
    shr-int/lit8 v8, v18, 0x3

    .line 437
    .line 438
    and-int/lit8 v9, v8, 0xe

    .line 439
    .line 440
    const/high16 v10, 0x30c00000

    .line 441
    .line 442
    or-int/2addr v9, v10

    .line 443
    and-int/lit16 v8, v8, 0x380

    .line 444
    .line 445
    or-int v13, v9, v8

    .line 446
    .line 447
    move-wide v8, v6

    .line 448
    const/4 v7, 0x0

    .line 449
    const/4 v10, 0x0

    .line 450
    const/16 v14, 0x120

    .line 451
    .line 452
    move-object v6, v3

    .line 453
    move-wide v15, v8

    .line 454
    move-object/from16 v3, v19

    .line 455
    .line 456
    move-object/from16 v9, p3

    .line 457
    .line 458
    move-object v8, v0

    .line 459
    move-object v0, v2

    .line 460
    move-object/from16 v2, p1

    .line 461
    .line 462
    invoke-static/range {v2 .. v14}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 463
    .line 464
    .line 465
    move-object v3, v0

    .line 466
    move-wide v5, v15

    .line 467
    move-object/from16 v7, v20

    .line 468
    .line 469
    :goto_14
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 470
    .line 471
    .line 472
    move-result-object v10

    .line 473
    if-eqz v10, :cond_1f

    .line 474
    .line 475
    new-instance v0, LSb/s3;

    .line 476
    .line 477
    move-object/from16 v2, p1

    .line 478
    .line 479
    move/from16 v8, p8

    .line 480
    .line 481
    move/from16 v9, p9

    .line 482
    .line 483
    invoke-direct/range {v0 .. v9}, LSb/s3;-><init>(Ljava/lang/String;Loi/a;LO0/i;ZJLSb/u3;II)V

    .line 484
    .line 485
    .line 486
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 487
    .line 488
    :cond_1f
    return-void
.end method
