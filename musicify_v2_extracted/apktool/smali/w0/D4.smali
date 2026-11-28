.class public final Lw0/D4;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:J

.field public static final d:F

.field public static final e:F

.field public static final f:Lm1/Q0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget v0, Ly0/M;->n:F

    .line 2
    .line 3
    sput v0, Lw0/D4;->a:F

    .line 4
    .line 5
    sget v0, Ly0/M;->l:F

    .line 6
    .line 7
    sput v0, Lw0/D4;->b:F

    .line 8
    .line 9
    sget v1, Ly0/M;->j:F

    .line 10
    .line 11
    invoke-static {v0, v1}, LEi/k0;->b(FF)J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    sput-wide v2, Lw0/D4;->c:J

    .line 16
    .line 17
    invoke-static {v1, v0}, LEi/k0;->b(FF)J

    .line 18
    .line 19
    .line 20
    sget v0, Ly0/M;->a:F

    .line 21
    .line 22
    sput v0, Lw0/D4;->d:F

    .line 23
    .line 24
    const/4 v0, 0x2

    .line 25
    int-to-float v0, v0

    .line 26
    sput v0, Lw0/D4;->e:F

    .line 27
    .line 28
    new-instance v0, Lm1/Q0;

    .line 29
    .line 30
    sget-object v1, Lw0/D4$a;->a:Lw0/D4$a;

    .line 31
    .line 32
    invoke-direct {v0, v1}, Lm1/a;-><init>(Loi/p;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lw0/D4;->f:Lm1/Q0;

    .line 36
    .line 37
    return-void
.end method

.method public static final a(FLoi/l;LO0/i;ZLoi/a;Lw0/r4;LQ/k;ILH0/h;LH0/h;Lui/b;Lz0/n;III)V
    .locals 25

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v11, p10

    .line 6
    .line 7
    move/from16 v12, p12

    .line 8
    .line 9
    move/from16 v14, p14

    .line 10
    .line 11
    const/16 v0, 0x80

    .line 12
    .line 13
    const/16 v3, 0x10

    .line 14
    .line 15
    const/16 v5, 0x20

    .line 16
    .line 17
    const v6, 0x3ac3ab6f

    .line 18
    .line 19
    .line 20
    move-object/from16 v7, p11

    .line 21
    .line 22
    invoke-interface {v7, v6}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    and-int/lit8 v7, v12, 0x6

    .line 27
    .line 28
    if-nez v7, :cond_1

    .line 29
    .line 30
    invoke-virtual {v6, v1}, Lz0/q;->d(F)Z

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    if-eqz v7, :cond_0

    .line 35
    .line 36
    const/4 v7, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v7, 0x2

    .line 39
    :goto_0
    or-int/2addr v7, v12

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v7, v12

    .line 42
    :goto_1
    and-int/lit8 v10, v12, 0x30

    .line 43
    .line 44
    if-nez v10, :cond_3

    .line 45
    .line 46
    invoke-virtual {v6, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v10

    .line 50
    if-eqz v10, :cond_2

    .line 51
    .line 52
    move v10, v5

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    move v10, v3

    .line 55
    :goto_2
    or-int/2addr v7, v10

    .line 56
    :cond_3
    and-int/lit16 v10, v12, 0x180

    .line 57
    .line 58
    if-nez v10, :cond_5

    .line 59
    .line 60
    move-object/from16 v10, p2

    .line 61
    .line 62
    invoke-virtual {v6, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v13

    .line 66
    if-eqz v13, :cond_4

    .line 67
    .line 68
    const/16 v13, 0x100

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    move v13, v0

    .line 72
    :goto_3
    or-int/2addr v7, v13

    .line 73
    goto :goto_4

    .line 74
    :cond_5
    move-object/from16 v10, p2

    .line 75
    .line 76
    :goto_4
    and-int/lit16 v13, v12, 0xc00

    .line 77
    .line 78
    if-nez v13, :cond_7

    .line 79
    .line 80
    move/from16 v13, p3

    .line 81
    .line 82
    invoke-virtual {v6, v13}, Lz0/q;->c(Z)Z

    .line 83
    .line 84
    .line 85
    move-result v15

    .line 86
    if-eqz v15, :cond_6

    .line 87
    .line 88
    const/16 v15, 0x800

    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_6
    const/16 v15, 0x400

    .line 92
    .line 93
    :goto_5
    or-int/2addr v7, v15

    .line 94
    goto :goto_6

    .line 95
    :cond_7
    move/from16 v13, p3

    .line 96
    .line 97
    :goto_6
    and-int/2addr v3, v14

    .line 98
    if-eqz v3, :cond_9

    .line 99
    .line 100
    or-int/lit16 v7, v7, 0x6000

    .line 101
    .line 102
    :cond_8
    move-object/from16 v15, p4

    .line 103
    .line 104
    goto :goto_8

    .line 105
    :cond_9
    and-int/lit16 v15, v12, 0x6000

    .line 106
    .line 107
    if-nez v15, :cond_8

    .line 108
    .line 109
    move-object/from16 v15, p4

    .line 110
    .line 111
    invoke-virtual {v6, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v16

    .line 115
    if-eqz v16, :cond_a

    .line 116
    .line 117
    const/16 v16, 0x4000

    .line 118
    .line 119
    goto :goto_7

    .line 120
    :cond_a
    const/16 v16, 0x2000

    .line 121
    .line 122
    :goto_7
    or-int v7, v7, v16

    .line 123
    .line 124
    :goto_8
    const/high16 v16, 0x30000

    .line 125
    .line 126
    and-int v16, v12, v16

    .line 127
    .line 128
    if-nez v16, :cond_d

    .line 129
    .line 130
    and-int/lit8 v16, v14, 0x20

    .line 131
    .line 132
    move-object/from16 v4, p5

    .line 133
    .line 134
    if-nez v16, :cond_b

    .line 135
    .line 136
    const/16 v16, 0x1

    .line 137
    .line 138
    invoke-virtual {v6, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v17

    .line 142
    if-eqz v17, :cond_c

    .line 143
    .line 144
    const/high16 v17, 0x20000

    .line 145
    .line 146
    goto :goto_9

    .line 147
    :cond_b
    const/16 v16, 0x1

    .line 148
    .line 149
    :cond_c
    const/high16 v17, 0x10000

    .line 150
    .line 151
    :goto_9
    or-int v7, v7, v17

    .line 152
    .line 153
    goto :goto_a

    .line 154
    :cond_d
    move-object/from16 v4, p5

    .line 155
    .line 156
    const/16 v16, 0x1

    .line 157
    .line 158
    :goto_a
    and-int/lit8 v17, v14, 0x40

    .line 159
    .line 160
    const/high16 v18, 0x180000

    .line 161
    .line 162
    if-eqz v17, :cond_f

    .line 163
    .line 164
    or-int v7, v7, v18

    .line 165
    .line 166
    :cond_e
    move/from16 v18, v5

    .line 167
    .line 168
    move-object/from16 v5, p6

    .line 169
    .line 170
    goto :goto_c

    .line 171
    :cond_f
    and-int v18, v12, v18

    .line 172
    .line 173
    if-nez v18, :cond_e

    .line 174
    .line 175
    move/from16 v18, v5

    .line 176
    .line 177
    move-object/from16 v5, p6

    .line 178
    .line 179
    invoke-virtual {v6, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v19

    .line 183
    if-eqz v19, :cond_10

    .line 184
    .line 185
    const/high16 v19, 0x100000

    .line 186
    .line 187
    goto :goto_b

    .line 188
    :cond_10
    const/high16 v19, 0x80000

    .line 189
    .line 190
    :goto_b
    or-int v7, v7, v19

    .line 191
    .line 192
    :goto_c
    and-int/2addr v0, v14

    .line 193
    const/high16 v19, 0xc00000

    .line 194
    .line 195
    if-eqz v0, :cond_11

    .line 196
    .line 197
    or-int v7, v7, v19

    .line 198
    .line 199
    move/from16 v9, p7

    .line 200
    .line 201
    goto :goto_e

    .line 202
    :cond_11
    and-int v19, v12, v19

    .line 203
    .line 204
    move/from16 v9, p7

    .line 205
    .line 206
    if-nez v19, :cond_13

    .line 207
    .line 208
    invoke-virtual {v6, v9}, Lz0/q;->e(I)Z

    .line 209
    .line 210
    .line 211
    move-result v20

    .line 212
    if-eqz v20, :cond_12

    .line 213
    .line 214
    const/high16 v20, 0x800000

    .line 215
    .line 216
    goto :goto_d

    .line 217
    :cond_12
    const/high16 v20, 0x400000

    .line 218
    .line 219
    :goto_d
    or-int v7, v7, v20

    .line 220
    .line 221
    :cond_13
    :goto_e
    const/high16 v20, 0x6000000

    .line 222
    .line 223
    and-int v20, v12, v20

    .line 224
    .line 225
    move-object/from16 v8, p8

    .line 226
    .line 227
    if-nez v20, :cond_15

    .line 228
    .line 229
    invoke-virtual {v6, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v21

    .line 233
    if-eqz v21, :cond_14

    .line 234
    .line 235
    const/high16 v21, 0x4000000

    .line 236
    .line 237
    goto :goto_f

    .line 238
    :cond_14
    const/high16 v21, 0x2000000

    .line 239
    .line 240
    :goto_f
    or-int v7, v7, v21

    .line 241
    .line 242
    :cond_15
    const/high16 v21, 0x30000000

    .line 243
    .line 244
    and-int v21, v12, v21

    .line 245
    .line 246
    if-nez v21, :cond_17

    .line 247
    .line 248
    move/from16 v21, v0

    .line 249
    .line 250
    move-object/from16 v0, p9

    .line 251
    .line 252
    invoke-virtual {v6, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v22

    .line 256
    if-eqz v22, :cond_16

    .line 257
    .line 258
    const/high16 v22, 0x20000000

    .line 259
    .line 260
    goto :goto_10

    .line 261
    :cond_16
    const/high16 v22, 0x10000000

    .line 262
    .line 263
    :goto_10
    or-int v7, v7, v22

    .line 264
    .line 265
    goto :goto_11

    .line 266
    :cond_17
    move/from16 v21, v0

    .line 267
    .line 268
    move-object/from16 v0, p9

    .line 269
    .line 270
    :goto_11
    and-int/lit8 v22, p13, 0x6

    .line 271
    .line 272
    if-nez v22, :cond_19

    .line 273
    .line 274
    invoke-virtual {v6, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v22

    .line 278
    if-eqz v22, :cond_18

    .line 279
    .line 280
    const/16 v22, 0x4

    .line 281
    .line 282
    goto :goto_12

    .line 283
    :cond_18
    const/16 v22, 0x2

    .line 284
    .line 285
    :goto_12
    or-int v22, p13, v22

    .line 286
    .line 287
    goto :goto_13

    .line 288
    :cond_19
    move/from16 v22, p13

    .line 289
    .line 290
    :goto_13
    const v23, 0x12492493

    .line 291
    .line 292
    .line 293
    and-int v0, v7, v23

    .line 294
    .line 295
    move/from16 v23, v3

    .line 296
    .line 297
    const v3, 0x12492492

    .line 298
    .line 299
    .line 300
    const/16 v24, 0x0

    .line 301
    .line 302
    if-ne v0, v3, :cond_1b

    .line 303
    .line 304
    and-int/lit8 v0, v22, 0x3

    .line 305
    .line 306
    const/4 v3, 0x2

    .line 307
    if-eq v0, v3, :cond_1a

    .line 308
    .line 309
    goto :goto_14

    .line 310
    :cond_1a
    move/from16 v0, v24

    .line 311
    .line 312
    goto :goto_15

    .line 313
    :cond_1b
    :goto_14
    move/from16 v0, v16

    .line 314
    .line 315
    :goto_15
    and-int/lit8 v3, v7, 0x1

    .line 316
    .line 317
    invoke-virtual {v6, v3, v0}, Lz0/q;->s(IZ)Z

    .line 318
    .line 319
    .line 320
    move-result v0

    .line 321
    if-eqz v0, :cond_29

    .line 322
    .line 323
    invoke-virtual {v6}, Lz0/q;->z0()V

    .line 324
    .line 325
    .line 326
    and-int/lit8 v0, v12, 0x1

    .line 327
    .line 328
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 329
    .line 330
    const v20, -0x70001

    .line 331
    .line 332
    .line 333
    if-eqz v0, :cond_1e

    .line 334
    .line 335
    invoke-virtual {v6}, Lz0/q;->g0()Z

    .line 336
    .line 337
    .line 338
    move-result v0

    .line 339
    if-eqz v0, :cond_1c

    .line 340
    .line 341
    goto :goto_17

    .line 342
    :cond_1c
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 343
    .line 344
    .line 345
    and-int/lit8 v0, v14, 0x20

    .line 346
    .line 347
    if-eqz v0, :cond_1d

    .line 348
    .line 349
    and-int v7, v7, v20

    .line 350
    .line 351
    :cond_1d
    :goto_16
    move-object/from16 v19, v5

    .line 352
    .line 353
    move-object v0, v15

    .line 354
    const/high16 v5, 0x800000

    .line 355
    .line 356
    goto :goto_18

    .line 357
    :cond_1e
    :goto_17
    if-eqz v23, :cond_1f

    .line 358
    .line 359
    const/4 v0, 0x0

    .line 360
    move-object v15, v0

    .line 361
    :cond_1f
    and-int/lit8 v0, v14, 0x20

    .line 362
    .line 363
    if-eqz v0, :cond_20

    .line 364
    .line 365
    sget-object v0, Lw0/y4;->a:Lw0/y4;

    .line 366
    .line 367
    invoke-static {v6}, Lw0/y4;->d(Lz0/n;)Lw0/r4;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    and-int v7, v7, v20

    .line 372
    .line 373
    move-object v4, v0

    .line 374
    :cond_20
    if-eqz v17, :cond_22

    .line 375
    .line 376
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    if-ne v0, v3, :cond_21

    .line 381
    .line 382
    invoke-static {v6}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    :cond_21
    check-cast v0, LQ/k;

    .line 387
    .line 388
    move-object v5, v0

    .line 389
    :cond_22
    if-eqz v21, :cond_1d

    .line 390
    .line 391
    move/from16 v9, v24

    .line 392
    .line 393
    goto :goto_16

    .line 394
    :goto_18
    invoke-virtual {v6}, Lz0/q;->Z()V

    .line 395
    .line 396
    .line 397
    const/high16 v15, 0x1c00000

    .line 398
    .line 399
    and-int/2addr v15, v7

    .line 400
    if-ne v15, v5, :cond_23

    .line 401
    .line 402
    move/from16 v5, v16

    .line 403
    .line 404
    goto :goto_19

    .line 405
    :cond_23
    move/from16 v5, v24

    .line 406
    .line 407
    :goto_19
    and-int/lit8 v15, v22, 0xe

    .line 408
    .line 409
    xor-int/lit8 v15, v15, 0x6

    .line 410
    .line 411
    move-object/from16 p4, v4

    .line 412
    .line 413
    const/4 v4, 0x4

    .line 414
    if-le v15, v4, :cond_24

    .line 415
    .line 416
    invoke-virtual {v6, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    move-result v15

    .line 420
    if-nez v15, :cond_25

    .line 421
    .line 422
    :cond_24
    and-int/lit8 v15, v22, 0x6

    .line 423
    .line 424
    if-ne v15, v4, :cond_26

    .line 425
    .line 426
    :cond_25
    move/from16 v4, v16

    .line 427
    .line 428
    goto :goto_1a

    .line 429
    :cond_26
    move/from16 v4, v24

    .line 430
    .line 431
    :goto_1a
    or-int/2addr v4, v5

    .line 432
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v5

    .line 436
    if-nez v4, :cond_27

    .line 437
    .line 438
    if-ne v5, v3, :cond_28

    .line 439
    .line 440
    :cond_27
    new-instance v5, Lw0/M4;

    .line 441
    .line 442
    invoke-direct {v5, v1, v9, v0, v11}, Lw0/M4;-><init>(FILoi/a;Lui/b;)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v6, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 446
    .line 447
    .line 448
    :cond_28
    move-object v15, v5

    .line 449
    check-cast v15, Lw0/M4;

    .line 450
    .line 451
    iput-object v0, v15, Lw0/M4;->b:Loi/a;

    .line 452
    .line 453
    iput-object v2, v15, Lw0/M4;->e:Loi/l;

    .line 454
    .line 455
    invoke-virtual {v15, v1}, Lw0/M4;->d(F)V

    .line 456
    .line 457
    .line 458
    shr-int/lit8 v3, v7, 0x3

    .line 459
    .line 460
    and-int/lit16 v3, v3, 0x3f0

    .line 461
    .line 462
    shr-int/lit8 v4, v7, 0x6

    .line 463
    .line 464
    const v5, 0xe000

    .line 465
    .line 466
    .line 467
    and-int/2addr v4, v5

    .line 468
    or-int/2addr v3, v4

    .line 469
    shr-int/lit8 v4, v7, 0x9

    .line 470
    .line 471
    const/high16 v5, 0x70000

    .line 472
    .line 473
    and-int/2addr v5, v4

    .line 474
    or-int/2addr v3, v5

    .line 475
    const/high16 v5, 0x380000

    .line 476
    .line 477
    and-int/2addr v4, v5

    .line 478
    or-int v23, v3, v4

    .line 479
    .line 480
    const/16 v18, 0x0

    .line 481
    .line 482
    move-object/from16 v21, p9

    .line 483
    .line 484
    move-object/from16 v22, v6

    .line 485
    .line 486
    move-object/from16 v20, v8

    .line 487
    .line 488
    move-object/from16 v16, v10

    .line 489
    .line 490
    move/from16 v17, v13

    .line 491
    .line 492
    invoke-static/range {v15 .. v23}, Lw0/D4;->c(Lw0/M4;LO0/i;ZLw0/r4;LQ/k;LH0/h;LH0/h;Lz0/n;I)V

    .line 493
    .line 494
    .line 495
    move-object/from16 v6, p4

    .line 496
    .line 497
    move-object v5, v0

    .line 498
    move-object/from16 v7, v19

    .line 499
    .line 500
    :goto_1b
    move v8, v9

    .line 501
    goto :goto_1c

    .line 502
    :cond_29
    move-object/from16 v22, v6

    .line 503
    .line 504
    invoke-virtual/range {v22 .. v22}, Lz0/q;->I()V

    .line 505
    .line 506
    .line 507
    move-object v6, v4

    .line 508
    move-object v7, v5

    .line 509
    move-object v5, v15

    .line 510
    goto :goto_1b

    .line 511
    :goto_1c
    invoke-virtual/range {v22 .. v22}, Lz0/q;->a0()Lz0/S0;

    .line 512
    .line 513
    .line 514
    move-result-object v15

    .line 515
    if-eqz v15, :cond_2a

    .line 516
    .line 517
    new-instance v0, Lw0/A4;

    .line 518
    .line 519
    move-object/from16 v3, p2

    .line 520
    .line 521
    move/from16 v4, p3

    .line 522
    .line 523
    move-object/from16 v9, p8

    .line 524
    .line 525
    move-object/from16 v10, p9

    .line 526
    .line 527
    move/from16 v13, p13

    .line 528
    .line 529
    invoke-direct/range {v0 .. v14}, Lw0/A4;-><init>(FLoi/l;LO0/i;ZLoi/a;Lw0/r4;LQ/k;ILH0/h;LH0/h;Lui/b;III)V

    .line 530
    .line 531
    .line 532
    iput-object v0, v15, Lz0/S0;->d:Loi/p;

    .line 533
    .line 534
    :cond_2a
    return-void
.end method

.method public static final b(FLoi/l;LO0/i;ZLui/b;Lw0/r4;LQ/k;Lz0/n;I)V
    .locals 24

    .line 1
    move/from16 v8, p8

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const v1, -0xc0af27b

    .line 5
    .line 6
    .line 7
    move-object/from16 v2, p7

    .line 8
    .line 9
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    and-int/lit8 v2, v8, 0x6

    .line 14
    .line 15
    move/from16 v9, p0

    .line 16
    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {v1, v9}, Lz0/q;->d(F)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    const/4 v2, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x2

    .line 28
    :goto_0
    or-int/2addr v2, v8

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v2, v8

    .line 31
    :goto_1
    and-int/lit8 v3, v8, 0x30

    .line 32
    .line 33
    move-object/from16 v10, p1

    .line 34
    .line 35
    if-nez v3, :cond_3

    .line 36
    .line 37
    invoke-virtual {v1, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    const/16 v3, 0x20

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v3, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr v2, v3

    .line 49
    :cond_3
    and-int/lit16 v3, v8, 0x180

    .line 50
    .line 51
    move-object/from16 v11, p2

    .line 52
    .line 53
    if-nez v3, :cond_5

    .line 54
    .line 55
    invoke-virtual {v1, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    const/16 v3, 0x100

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    const/16 v3, 0x80

    .line 65
    .line 66
    :goto_3
    or-int/2addr v2, v3

    .line 67
    :cond_5
    or-int/lit16 v2, v2, 0xc00

    .line 68
    .line 69
    and-int/lit16 v3, v8, 0x6000

    .line 70
    .line 71
    move-object/from16 v5, p4

    .line 72
    .line 73
    if-nez v3, :cond_7

    .line 74
    .line 75
    invoke-virtual {v1, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-eqz v3, :cond_6

    .line 80
    .line 81
    const/16 v3, 0x4000

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_6
    const/16 v3, 0x2000

    .line 85
    .line 86
    :goto_4
    or-int/2addr v2, v3

    .line 87
    :cond_7
    const/high16 v3, 0x1b0000

    .line 88
    .line 89
    or-int/2addr v3, v2

    .line 90
    const/high16 v4, 0xc00000

    .line 91
    .line 92
    and-int/2addr v4, v8

    .line 93
    if-nez v4, :cond_8

    .line 94
    .line 95
    const/high16 v3, 0x5b0000

    .line 96
    .line 97
    or-int/2addr v3, v2

    .line 98
    :cond_8
    const/high16 v2, 0x6000000

    .line 99
    .line 100
    or-int/2addr v2, v3

    .line 101
    const v3, 0x2492493

    .line 102
    .line 103
    .line 104
    and-int/2addr v3, v2

    .line 105
    const v4, 0x2492492

    .line 106
    .line 107
    .line 108
    if-eq v3, v4, :cond_9

    .line 109
    .line 110
    move v3, v0

    .line 111
    goto :goto_5

    .line 112
    :cond_9
    const/4 v3, 0x0

    .line 113
    :goto_5
    and-int/lit8 v4, v2, 0x1

    .line 114
    .line 115
    invoke-virtual {v1, v4, v3}, Lz0/q;->s(IZ)Z

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-eqz v3, :cond_d

    .line 120
    .line 121
    invoke-virtual {v1}, Lz0/q;->z0()V

    .line 122
    .line 123
    .line 124
    and-int/lit8 v3, v8, 0x1

    .line 125
    .line 126
    const v4, -0x1c00001

    .line 127
    .line 128
    .line 129
    if-eqz v3, :cond_b

    .line 130
    .line 131
    invoke-virtual {v1}, Lz0/q;->g0()Z

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    if-eqz v3, :cond_a

    .line 136
    .line 137
    goto :goto_6

    .line 138
    :cond_a
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 139
    .line 140
    .line 141
    and-int/2addr v2, v4

    .line 142
    move/from16 v12, p3

    .line 143
    .line 144
    move-object/from16 v14, p5

    .line 145
    .line 146
    move-object/from16 v15, p6

    .line 147
    .line 148
    goto :goto_7

    .line 149
    :cond_b
    :goto_6
    sget-object v3, Lw0/y4;->a:Lw0/y4;

    .line 150
    .line 151
    invoke-static {v1}, Lw0/y4;->d(Lz0/n;)Lw0/r4;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    and-int/2addr v2, v4

    .line 156
    invoke-virtual {v1}, Lz0/q;->A()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 161
    .line 162
    if-ne v4, v6, :cond_c

    .line 163
    .line 164
    invoke-static {v1}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    :cond_c
    check-cast v4, LQ/k;

    .line 169
    .line 170
    move v12, v0

    .line 171
    move-object v14, v3

    .line 172
    move-object v15, v4

    .line 173
    :goto_7
    invoke-virtual {v1}, Lz0/q;->Z()V

    .line 174
    .line 175
    .line 176
    new-instance v3, Lw0/E4;

    .line 177
    .line 178
    invoke-direct {v3, v15, v14, v12}, Lw0/E4;-><init>(LQ/k;Lw0/r4;Z)V

    .line 179
    .line 180
    .line 181
    const v4, 0x125f81c1

    .line 182
    .line 183
    .line 184
    invoke-static {v4, v0, v3, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 185
    .line 186
    .line 187
    move-result-object v17

    .line 188
    new-instance v3, Lw0/F4;

    .line 189
    .line 190
    invoke-direct {v3, v14, v12}, Lw0/F4;-><init>(Lw0/r4;Z)V

    .line 191
    .line 192
    .line 193
    const v4, -0x6ddd853e

    .line 194
    .line 195
    .line 196
    invoke-static {v4, v0, v3, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 197
    .line 198
    .line 199
    move-result-object v18

    .line 200
    and-int/lit8 v0, v2, 0xe

    .line 201
    .line 202
    const/high16 v3, 0x36000000

    .line 203
    .line 204
    or-int/2addr v0, v3

    .line 205
    and-int/lit8 v3, v2, 0x70

    .line 206
    .line 207
    or-int/2addr v0, v3

    .line 208
    and-int/lit16 v3, v2, 0x380

    .line 209
    .line 210
    or-int/2addr v0, v3

    .line 211
    and-int/lit16 v3, v2, 0x1c00

    .line 212
    .line 213
    or-int/2addr v0, v3

    .line 214
    shr-int/lit8 v3, v2, 0x6

    .line 215
    .line 216
    const v4, 0xe000

    .line 217
    .line 218
    .line 219
    and-int/2addr v4, v3

    .line 220
    or-int/2addr v0, v4

    .line 221
    const/high16 v4, 0x380000

    .line 222
    .line 223
    and-int/2addr v3, v4

    .line 224
    or-int/2addr v0, v3

    .line 225
    shl-int/lit8 v3, v2, 0x6

    .line 226
    .line 227
    const/high16 v4, 0x1c00000

    .line 228
    .line 229
    and-int/2addr v3, v4

    .line 230
    or-int v21, v0, v3

    .line 231
    .line 232
    shr-int/lit8 v0, v2, 0xc

    .line 233
    .line 234
    and-int/lit8 v22, v0, 0xe

    .line 235
    .line 236
    const/16 v23, 0x0

    .line 237
    .line 238
    const/4 v13, 0x0

    .line 239
    const/16 v16, 0x0

    .line 240
    .line 241
    move-object/from16 v20, v1

    .line 242
    .line 243
    move-object/from16 v19, v5

    .line 244
    .line 245
    invoke-static/range {v9 .. v23}, Lw0/D4;->a(FLoi/l;LO0/i;ZLoi/a;Lw0/r4;LQ/k;ILH0/h;LH0/h;Lui/b;Lz0/n;III)V

    .line 246
    .line 247
    .line 248
    move v4, v12

    .line 249
    move-object v6, v14

    .line 250
    move-object v7, v15

    .line 251
    goto :goto_8

    .line 252
    :cond_d
    move-object/from16 v20, v1

    .line 253
    .line 254
    invoke-virtual/range {v20 .. v20}, Lz0/q;->I()V

    .line 255
    .line 256
    .line 257
    move/from16 v4, p3

    .line 258
    .line 259
    move-object/from16 v6, p5

    .line 260
    .line 261
    move-object/from16 v7, p6

    .line 262
    .line 263
    :goto_8
    invoke-virtual/range {v20 .. v20}, Lz0/q;->a0()Lz0/S0;

    .line 264
    .line 265
    .line 266
    move-result-object v9

    .line 267
    if-eqz v9, :cond_e

    .line 268
    .line 269
    new-instance v0, Lw0/z4;

    .line 270
    .line 271
    move/from16 v1, p0

    .line 272
    .line 273
    move-object/from16 v2, p1

    .line 274
    .line 275
    move-object/from16 v3, p2

    .line 276
    .line 277
    move-object/from16 v5, p4

    .line 278
    .line 279
    invoke-direct/range {v0 .. v8}, Lw0/z4;-><init>(FLoi/l;LO0/i;ZLui/b;Lw0/r4;LQ/k;I)V

    .line 280
    .line 281
    .line 282
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 283
    .line 284
    :cond_e
    return-void
.end method

.method public static final c(Lw0/M4;LO0/i;ZLw0/r4;LQ/k;LH0/h;LH0/h;Lz0/n;I)V
    .locals 13

    .line 1
    move/from16 v8, p8

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const v2, 0x186dff48

    .line 5
    .line 6
    .line 7
    move-object/from16 v3, p7

    .line 8
    .line 9
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    and-int/lit8 v2, v8, 0x6

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v6, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v2, 0x2

    .line 26
    :goto_0
    or-int/2addr v2, v8

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move v2, v8

    .line 29
    :goto_1
    and-int/lit8 v3, v8, 0x30

    .line 30
    .line 31
    if-nez v3, :cond_3

    .line 32
    .line 33
    invoke-virtual {v6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    const/16 v4, 0x20

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    const/16 v4, 0x10

    .line 43
    .line 44
    :goto_2
    or-int/2addr v2, v4

    .line 45
    :cond_3
    and-int/lit16 v4, v8, 0x180

    .line 46
    .line 47
    if-nez v4, :cond_5

    .line 48
    .line 49
    invoke-virtual {v6, p2}, Lz0/q;->c(Z)Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-eqz v5, :cond_4

    .line 54
    .line 55
    const/16 v5, 0x100

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_4
    const/16 v5, 0x80

    .line 59
    .line 60
    :goto_3
    or-int/2addr v2, v5

    .line 61
    :cond_5
    and-int/lit16 v5, v8, 0xc00

    .line 62
    .line 63
    if-nez v5, :cond_6

    .line 64
    .line 65
    or-int/lit16 v2, v2, 0x400

    .line 66
    .line 67
    :cond_6
    and-int/lit16 v5, v8, 0x6000

    .line 68
    .line 69
    if-nez v5, :cond_8

    .line 70
    .line 71
    move-object/from16 v5, p4

    .line 72
    .line 73
    invoke-virtual {v6, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    if-eqz v7, :cond_7

    .line 78
    .line 79
    const/16 v7, 0x4000

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_7
    const/16 v7, 0x2000

    .line 83
    .line 84
    :goto_4
    or-int/2addr v2, v7

    .line 85
    goto :goto_5

    .line 86
    :cond_8
    move-object/from16 v5, p4

    .line 87
    .line 88
    :goto_5
    const/high16 v7, 0x30000

    .line 89
    .line 90
    and-int/2addr v7, v8

    .line 91
    if-nez v7, :cond_a

    .line 92
    .line 93
    move-object/from16 v7, p5

    .line 94
    .line 95
    invoke-virtual {v6, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    if-eqz v9, :cond_9

    .line 100
    .line 101
    const/high16 v9, 0x20000

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_9
    const/high16 v9, 0x10000

    .line 105
    .line 106
    :goto_6
    or-int/2addr v2, v9

    .line 107
    goto :goto_7

    .line 108
    :cond_a
    move-object/from16 v7, p5

    .line 109
    .line 110
    :goto_7
    const/high16 v9, 0x180000

    .line 111
    .line 112
    and-int/2addr v9, v8

    .line 113
    if-nez v9, :cond_c

    .line 114
    .line 115
    move-object/from16 v9, p6

    .line 116
    .line 117
    invoke-virtual {v6, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v10

    .line 121
    if-eqz v10, :cond_b

    .line 122
    .line 123
    const/high16 v10, 0x100000

    .line 124
    .line 125
    goto :goto_8

    .line 126
    :cond_b
    const/high16 v10, 0x80000

    .line 127
    .line 128
    :goto_8
    or-int/2addr v2, v10

    .line 129
    goto :goto_9

    .line 130
    :cond_c
    move-object/from16 v9, p6

    .line 131
    .line 132
    :goto_9
    const v10, 0x92493

    .line 133
    .line 134
    .line 135
    and-int/2addr v10, v2

    .line 136
    const v11, 0x92492

    .line 137
    .line 138
    .line 139
    if-eq v10, v11, :cond_d

    .line 140
    .line 141
    move v10, v0

    .line 142
    goto :goto_a

    .line 143
    :cond_d
    const/4 v10, 0x0

    .line 144
    :goto_a
    and-int/lit8 v11, v2, 0x1

    .line 145
    .line 146
    invoke-virtual {v6, v11, v10}, Lz0/q;->s(IZ)Z

    .line 147
    .line 148
    .line 149
    move-result v10

    .line 150
    if-eqz v10, :cond_11

    .line 151
    .line 152
    invoke-virtual {v6}, Lz0/q;->z0()V

    .line 153
    .line 154
    .line 155
    and-int/2addr v0, v8

    .line 156
    if-eqz v0, :cond_f

    .line 157
    .line 158
    invoke-virtual {v6}, Lz0/q;->g0()Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_e

    .line 163
    .line 164
    goto :goto_b

    .line 165
    :cond_e
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 166
    .line 167
    .line 168
    and-int/lit16 v0, v2, -0x1c01

    .line 169
    .line 170
    move-object/from16 v10, p3

    .line 171
    .line 172
    goto :goto_c

    .line 173
    :cond_f
    :goto_b
    sget-object v0, Lw0/y4;->a:Lw0/y4;

    .line 174
    .line 175
    invoke-static {v6}, Lw0/y4;->d(Lz0/n;)Lw0/r4;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    and-int/lit16 v2, v2, -0x1c01

    .line 180
    .line 181
    move-object v10, v0

    .line 182
    move v0, v2

    .line 183
    :goto_c
    invoke-virtual {v6}, Lz0/q;->Z()V

    .line 184
    .line 185
    .line 186
    iget v2, p0, Lw0/M4;->a:I

    .line 187
    .line 188
    if-ltz v2, :cond_10

    .line 189
    .line 190
    shr-int/lit8 v2, v0, 0x3

    .line 191
    .line 192
    and-int/lit8 v11, v2, 0xe

    .line 193
    .line 194
    shl-int/lit8 v12, v0, 0x3

    .line 195
    .line 196
    and-int/lit8 v12, v12, 0x70

    .line 197
    .line 198
    or-int/2addr v11, v12

    .line 199
    and-int/lit16 v0, v0, 0x380

    .line 200
    .line 201
    or-int/2addr v0, v11

    .line 202
    and-int/lit16 v11, v2, 0x1c00

    .line 203
    .line 204
    or-int/2addr v0, v11

    .line 205
    const v11, 0xe000

    .line 206
    .line 207
    .line 208
    and-int/2addr v11, v2

    .line 209
    or-int/2addr v0, v11

    .line 210
    const/high16 v11, 0x70000

    .line 211
    .line 212
    and-int/2addr v2, v11

    .line 213
    or-int/2addr v0, v2

    .line 214
    move-object v1, p0

    .line 215
    move v2, p2

    .line 216
    move-object v3, v5

    .line 217
    move-object v4, v7

    .line 218
    move-object v5, v9

    .line 219
    move v7, v0

    .line 220
    move-object v0, p1

    .line 221
    invoke-static/range {v0 .. v7}, Lw0/D4;->d(LO0/i;Lw0/M4;ZLQ/k;LH0/h;LH0/h;Lz0/n;I)V

    .line 222
    .line 223
    .line 224
    move-object v4, v10

    .line 225
    goto :goto_d

    .line 226
    :cond_10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 227
    .line 228
    const-string v1, "steps should be >= 0"

    .line 229
    .line 230
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    throw v0

    .line 234
    :cond_11
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 235
    .line 236
    .line 237
    move-object/from16 v4, p3

    .line 238
    .line 239
    :goto_d
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 240
    .line 241
    .line 242
    move-result-object v9

    .line 243
    if-eqz v9, :cond_12

    .line 244
    .line 245
    new-instance v0, Lw0/B4;

    .line 246
    .line 247
    move-object v1, p0

    .line 248
    move-object v2, p1

    .line 249
    move v3, p2

    .line 250
    move-object/from16 v5, p4

    .line 251
    .line 252
    move-object/from16 v6, p5

    .line 253
    .line 254
    move-object/from16 v7, p6

    .line 255
    .line 256
    invoke-direct/range {v0 .. v8}, Lw0/B4;-><init>(Lw0/M4;LO0/i;ZLw0/r4;LQ/k;LH0/h;LH0/h;I)V

    .line 257
    .line 258
    .line 259
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 260
    .line 261
    :cond_12
    return-void
.end method

.method public static final d(LO0/i;Lw0/M4;ZLQ/k;LH0/h;LH0/h;Lz0/n;I)V
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move/from16 v0, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v11, p4

    .line 10
    .line 11
    move-object/from16 v12, p5

    .line 12
    .line 13
    move/from16 v13, p7

    .line 14
    .line 15
    const/4 v15, 0x1

    .line 16
    const v2, 0x358907a3

    .line 17
    .line 18
    .line 19
    move-object/from16 v5, p6

    .line 20
    .line 21
    invoke-interface {v5, v2}, Lz0/n;->i(I)Lz0/q;

    .line 22
    .line 23
    .line 24
    move-result-object v8

    .line 25
    const/4 v9, 0x6

    .line 26
    and-int/lit8 v2, v13, 0x6

    .line 27
    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    invoke-virtual {v8, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v2, 0x2

    .line 39
    :goto_0
    or-int/2addr v2, v13

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v2, v13

    .line 42
    :goto_1
    and-int/lit8 v5, v13, 0x30

    .line 43
    .line 44
    if-nez v5, :cond_3

    .line 45
    .line 46
    invoke-virtual {v8, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_2

    .line 51
    .line 52
    const/16 v5, 0x20

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v5, 0x10

    .line 56
    .line 57
    :goto_2
    or-int/2addr v2, v5

    .line 58
    :cond_3
    and-int/lit16 v5, v13, 0x180

    .line 59
    .line 60
    if-nez v5, :cond_5

    .line 61
    .line 62
    invoke-virtual {v8, v0}, Lz0/q;->c(Z)Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_4

    .line 67
    .line 68
    const/16 v5, 0x100

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/16 v5, 0x80

    .line 72
    .line 73
    :goto_3
    or-int/2addr v2, v5

    .line 74
    :cond_5
    and-int/lit16 v5, v13, 0xc00

    .line 75
    .line 76
    if-nez v5, :cond_7

    .line 77
    .line 78
    invoke-virtual {v8, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-eqz v5, :cond_6

    .line 83
    .line 84
    const/16 v5, 0x800

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_6
    const/16 v5, 0x400

    .line 88
    .line 89
    :goto_4
    or-int/2addr v2, v5

    .line 90
    :cond_7
    and-int/lit16 v5, v13, 0x6000

    .line 91
    .line 92
    if-nez v5, :cond_9

    .line 93
    .line 94
    invoke-virtual {v8, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    if-eqz v5, :cond_8

    .line 99
    .line 100
    const/16 v5, 0x4000

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_8
    const/16 v5, 0x2000

    .line 104
    .line 105
    :goto_5
    or-int/2addr v2, v5

    .line 106
    :cond_9
    const/high16 v5, 0x30000

    .line 107
    .line 108
    and-int/2addr v5, v13

    .line 109
    if-nez v5, :cond_b

    .line 110
    .line 111
    invoke-virtual {v8, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-eqz v5, :cond_a

    .line 116
    .line 117
    const/high16 v5, 0x20000

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_a
    const/high16 v5, 0x10000

    .line 121
    .line 122
    :goto_6
    or-int/2addr v2, v5

    .line 123
    :cond_b
    move/from16 v16, v2

    .line 124
    .line 125
    const v2, 0x12493

    .line 126
    .line 127
    .line 128
    and-int v2, v16, v2

    .line 129
    .line 130
    const v5, 0x12492

    .line 131
    .line 132
    .line 133
    const/4 v10, 0x0

    .line 134
    if-eq v2, v5, :cond_c

    .line 135
    .line 136
    move v2, v15

    .line 137
    goto :goto_7

    .line 138
    :cond_c
    move v2, v10

    .line 139
    :goto_7
    and-int/lit8 v5, v16, 0x1

    .line 140
    .line 141
    invoke-virtual {v8, v5, v2}, Lz0/q;->s(IZ)Z

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    if-eqz v2, :cond_25

    .line 146
    .line 147
    sget-object v2, Lp1/o0;->n:Lz0/E1;

    .line 148
    .line 149
    invoke-virtual {v8, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    sget-object v5, LO1/n;->Rtl:LO1/n;

    .line 154
    .line 155
    if-ne v2, v5, :cond_d

    .line 156
    .line 157
    move v2, v15

    .line 158
    goto :goto_8

    .line 159
    :cond_d
    move v2, v10

    .line 160
    :goto_8
    iput-boolean v2, v3, Lw0/M4;->j:Z

    .line 161
    .line 162
    sget-object v5, LO/D0;->Horizontal:LO/D0;

    .line 163
    .line 164
    iget-object v6, v3, Lw0/M4;->m:LO/D0;

    .line 165
    .line 166
    if-ne v6, v5, :cond_f

    .line 167
    .line 168
    if-nez v2, :cond_e

    .line 169
    .line 170
    goto :goto_9

    .line 171
    :cond_e
    move/from16 v17, v9

    .line 172
    .line 173
    move v9, v15

    .line 174
    goto :goto_a

    .line 175
    :cond_f
    :goto_9
    move/from16 v17, v9

    .line 176
    .line 177
    move v9, v10

    .line 178
    :goto_a
    sget-object v18, LO0/i$a;->a:LO0/i$a;

    .line 179
    .line 180
    if-eqz v0, :cond_10

    .line 181
    .line 182
    move-object v2, v6

    .line 183
    new-instance v6, Lw0/K4;

    .line 184
    .line 185
    invoke-direct {v6, v3}, Lw0/K4;-><init>(Lw0/M4;)V

    .line 186
    .line 187
    .line 188
    sget-object v5, Li1/M;->a:Li1/o;

    .line 189
    .line 190
    move-object v5, v2

    .line 191
    new-instance v2, Li1/L;

    .line 192
    .line 193
    const/4 v7, 0x4

    .line 194
    move-object/from16 v19, v5

    .line 195
    .line 196
    const/4 v5, 0x0

    .line 197
    move-object/from16 v15, v19

    .line 198
    .line 199
    invoke-direct/range {v2 .. v7}, Li1/L;-><init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;I)V

    .line 200
    .line 201
    .line 202
    goto :goto_b

    .line 203
    :cond_10
    move-object v15, v6

    .line 204
    move-object/from16 v2, v18

    .line 205
    .line 206
    :goto_b
    iget-object v4, v3, Lw0/M4;->n:Lz0/C0;

    .line 207
    .line 208
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    check-cast v4, Ljava/lang/Boolean;

    .line 213
    .line 214
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 215
    .line 216
    .line 217
    move-result v7

    .line 218
    invoke-virtual {v8, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 227
    .line 228
    const/4 v14, 0x0

    .line 229
    if-nez v4, :cond_11

    .line 230
    .line 231
    if-ne v5, v6, :cond_12

    .line 232
    .line 233
    :cond_11
    new-instance v5, Lw0/I4;

    .line 234
    .line 235
    invoke-direct {v5, v3, v14}, Lw0/I4;-><init>(Lw0/M4;Lkotlin/coroutines/Continuation;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v8, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    :cond_12
    check-cast v5, Loi/q;

    .line 242
    .line 243
    move v4, v10

    .line 244
    const/16 v10, 0x20

    .line 245
    .line 246
    move/from16 v20, v4

    .line 247
    .line 248
    iget-object v4, v3, Lw0/M4;->m:LO/D0;

    .line 249
    .line 250
    move-object/from16 v21, v5

    .line 251
    .line 252
    move v5, v0

    .line 253
    move-object v0, v8

    .line 254
    move-object/from16 v8, v21

    .line 255
    .line 256
    move-object/from16 v21, v2

    .line 257
    .line 258
    move-object/from16 v22, v6

    .line 259
    .line 260
    move-object/from16 v2, v18

    .line 261
    .line 262
    move-object/from16 v6, p3

    .line 263
    .line 264
    invoke-static/range {v2 .. v10}, LO/a0;->a(LO0/i;LO/e0;LO/D0;ZLQ/k;ZLoi/q;ZI)LO0/i;

    .line 265
    .line 266
    .line 267
    move-result-object v10

    .line 268
    move v4, v5

    .line 269
    move-object v5, v2

    .line 270
    move-object v2, v3

    .line 271
    move v3, v4

    .line 272
    move-object v4, v6

    .line 273
    sget-object v6, LO/D0;->Vertical:LO/D0;

    .line 274
    .line 275
    if-ne v15, v6, :cond_13

    .line 276
    .line 277
    sget-object v7, Lw0/s4;->THUMB:Lw0/s4;

    .line 278
    .line 279
    invoke-static {v5, v7}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 280
    .line 281
    .line 282
    move-result-object v7

    .line 283
    const/4 v8, 0x3

    .line 284
    invoke-static {v7, v14, v8}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 285
    .line 286
    .line 287
    move-result-object v7

    .line 288
    :goto_c
    move-object v14, v7

    .line 289
    goto :goto_d

    .line 290
    :cond_13
    const/4 v8, 0x3

    .line 291
    sget-object v7, Lw0/s4;->THUMB:Lw0/s4;

    .line 292
    .line 293
    invoke-static {v5, v7}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 294
    .line 295
    .line 296
    move-result-object v7

    .line 297
    invoke-static {v7, v8}, LS/f1;->x(LO0/i;I)LO0/i;

    .line 298
    .line 299
    .line 300
    move-result-object v7

    .line 301
    goto :goto_c

    .line 302
    :goto_d
    sget-object v7, Lw0/W1;->a:Lm1/o;

    .line 303
    .line 304
    sget-object v7, Lw0/k2;->a:Lw0/k2;

    .line 305
    .line 306
    invoke-interface {v1, v7}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 307
    .line 308
    .line 309
    move-result-object v23

    .line 310
    sget v7, Lw0/D4;->b:F

    .line 311
    .line 312
    sget v8, Lw0/D4;->a:F

    .line 313
    .line 314
    if-ne v15, v6, :cond_14

    .line 315
    .line 316
    move/from16 v24, v8

    .line 317
    .line 318
    goto :goto_e

    .line 319
    :cond_14
    move/from16 v24, v7

    .line 320
    .line 321
    :goto_e
    if-ne v15, v6, :cond_15

    .line 322
    .line 323
    move/from16 v25, v7

    .line 324
    .line 325
    goto :goto_f

    .line 326
    :cond_15
    move/from16 v25, v8

    .line 327
    .line 328
    :goto_f
    const/16 v26, 0x0

    .line 329
    .line 330
    const/16 v27, 0x0

    .line 331
    .line 332
    const/16 v28, 0xc

    .line 333
    .line 334
    invoke-static/range {v23 .. v28}, LS/f1;->m(LO0/i;FFFFI)LO0/i;

    .line 335
    .line 336
    .line 337
    move-result-object v7

    .line 338
    new-instance v8, Lcom/apple/android/music/player/y;

    .line 339
    .line 340
    const/4 v1, 0x1

    .line 341
    invoke-direct {v8, v1, v2, v3}, Lcom/apple/android/music/player/y;-><init>(ILjava/lang/Object;Z)V

    .line 342
    .line 343
    .line 344
    const/4 v1, 0x0

    .line 345
    invoke-static {v7, v1, v8}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 346
    .line 347
    .line 348
    move-result-object v7

    .line 349
    if-ne v15, v6, :cond_16

    .line 350
    .line 351
    sget-object v6, Lx0/e;->d:LO0/i;

    .line 352
    .line 353
    goto :goto_10

    .line 354
    :cond_16
    sget-object v6, Lx0/e;->c:LO0/i;

    .line 355
    .line 356
    :goto_10
    invoke-interface {v7, v6}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 357
    .line 358
    .line 359
    move-result-object v6

    .line 360
    iget-object v7, v2, Lw0/M4;->d:Lz0/z0;

    .line 361
    .line 362
    invoke-virtual {v7}, Lz0/p1;->a()F

    .line 363
    .line 364
    .line 365
    move-result v8

    .line 366
    iget-object v15, v2, Lw0/M4;->c:Lui/b;

    .line 367
    .line 368
    invoke-interface {v15}, Lui/c;->e()Ljava/lang/Comparable;

    .line 369
    .line 370
    .line 371
    move-result-object v17

    .line 372
    check-cast v17, Ljava/lang/Number;

    .line 373
    .line 374
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Number;->floatValue()F

    .line 375
    .line 376
    .line 377
    move-result v1

    .line 378
    invoke-interface {v15}, Lui/c;->f()Ljava/lang/Comparable;

    .line 379
    .line 380
    .line 381
    move-result-object v15

    .line 382
    check-cast v15, Ljava/lang/Number;

    .line 383
    .line 384
    invoke-virtual {v15}, Ljava/lang/Number;->floatValue()F

    .line 385
    .line 386
    .line 387
    move-result v15

    .line 388
    move-object/from16 v17, v5

    .line 389
    .line 390
    new-instance v5, Lui/a;

    .line 391
    .line 392
    invoke-direct {v5, v1, v15}, Lui/a;-><init>(FF)V

    .line 393
    .line 394
    .line 395
    new-instance v1, LK/g1;

    .line 396
    .line 397
    iget v15, v2, Lw0/M4;->a:I

    .line 398
    .line 399
    invoke-direct {v1, v8, v5, v15}, LK/g1;-><init>(FLui/a;I)V

    .line 400
    .line 401
    .line 402
    const/4 v5, 0x1

    .line 403
    invoke-static {v6, v5, v1}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    invoke-static {v1, v3, v4}, LK/i0;->a(LO0/i;ZLQ/k;)LO0/i;

    .line 408
    .line 409
    .line 410
    move-result-object v1

    .line 411
    invoke-virtual {v7}, Lz0/p1;->a()F

    .line 412
    .line 413
    .line 414
    move-result v8

    .line 415
    iget-object v4, v2, Lw0/M4;->e:Loi/l;

    .line 416
    .line 417
    move v7, v9

    .line 418
    iget-object v9, v2, Lw0/M4;->b:Loi/a;

    .line 419
    .line 420
    iget v6, v2, Lw0/M4;->a:I

    .line 421
    .line 422
    if-ltz v6, :cond_24

    .line 423
    .line 424
    new-instance v5, Lw0/J4;

    .line 425
    .line 426
    move-object v15, v5

    .line 427
    iget-object v5, v2, Lw0/M4;->c:Lui/b;

    .line 428
    .line 429
    move-object v13, v15

    .line 430
    move-object v15, v2

    .line 431
    move-object v2, v13

    .line 432
    move-object/from16 v13, v17

    .line 433
    .line 434
    invoke-direct/range {v2 .. v9}, Lw0/J4;-><init>(ZLoi/l;Lui/b;IZFLoi/a;)V

    .line 435
    .line 436
    .line 437
    invoke-static {v1, v2}, Lg1/e;->a(LO0/i;Loi/l;)LO0/i;

    .line 438
    .line 439
    .line 440
    move-result-object v1

    .line 441
    move-object/from16 v2, v21

    .line 442
    .line 443
    invoke-interface {v1, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 444
    .line 445
    .line 446
    move-result-object v1

    .line 447
    invoke-interface {v1, v10}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 448
    .line 449
    .line 450
    move-result-object v1

    .line 451
    invoke-virtual {v0, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    move-result v2

    .line 455
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v3

    .line 459
    if-nez v2, :cond_17

    .line 460
    .line 461
    move-object/from16 v2, v22

    .line 462
    .line 463
    if-ne v3, v2, :cond_18

    .line 464
    .line 465
    goto :goto_11

    .line 466
    :cond_17
    move-object/from16 v2, v22

    .line 467
    .line 468
    :goto_11
    new-instance v3, Lw0/H4;

    .line 469
    .line 470
    invoke-direct {v3, v15}, Lw0/H4;-><init>(Lw0/M4;)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v0, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 474
    .line 475
    .line 476
    :cond_18
    check-cast v3, Lm1/a0;

    .line 477
    .line 478
    invoke-interface {v0}, Lz0/n;->K()I

    .line 479
    .line 480
    .line 481
    move-result v4

    .line 482
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 483
    .line 484
    .line 485
    move-result-object v5

    .line 486
    invoke-static {v1, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 487
    .line 488
    .line 489
    move-result-object v1

    .line 490
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 491
    .line 492
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 493
    .line 494
    .line 495
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 496
    .line 497
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 498
    .line 499
    .line 500
    iget-boolean v7, v0, Lz0/q;->S:Z

    .line 501
    .line 502
    if-eqz v7, :cond_19

    .line 503
    .line 504
    invoke-virtual {v0, v6}, Lz0/q;->H(Loi/a;)V

    .line 505
    .line 506
    .line 507
    goto :goto_12

    .line 508
    :cond_19
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 509
    .line 510
    .line 511
    :goto_12
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 512
    .line 513
    invoke-static {v3, v7, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 514
    .line 515
    .line 516
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 517
    .line 518
    invoke-static {v5, v3, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 519
    .line 520
    .line 521
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 522
    .line 523
    iget-boolean v8, v0, Lz0/q;->S:Z

    .line 524
    .line 525
    if-nez v8, :cond_1a

    .line 526
    .line 527
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    move-result-object v8

    .line 531
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 532
    .line 533
    .line 534
    move-result-object v9

    .line 535
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 536
    .line 537
    .line 538
    move-result v8

    .line 539
    if-nez v8, :cond_1b

    .line 540
    .line 541
    :cond_1a
    invoke-static {v4, v0, v4, v5}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 542
    .line 543
    .line 544
    :cond_1b
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 545
    .line 546
    invoke-static {v1, v4, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v0, v15}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 550
    .line 551
    .line 552
    move-result v1

    .line 553
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v8

    .line 557
    if-nez v1, :cond_1c

    .line 558
    .line 559
    if-ne v8, v2, :cond_1d

    .line 560
    .line 561
    :cond_1c
    new-instance v8, LSa/J;

    .line 562
    .line 563
    const/4 v1, 0x6

    .line 564
    invoke-direct {v8, v15, v1}, LSa/J;-><init>(Ljava/lang/Object;I)V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v0, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 568
    .line 569
    .line 570
    :cond_1d
    check-cast v8, Loi/l;

    .line 571
    .line 572
    invoke-static {v14, v8}, Lm1/r0;->a(LO0/i;Loi/l;)LO0/i;

    .line 573
    .line 574
    .line 575
    move-result-object v1

    .line 576
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 577
    .line 578
    const/4 v8, 0x0

    .line 579
    invoke-static {v2, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 580
    .line 581
    .line 582
    move-result-object v9

    .line 583
    invoke-interface {v0}, Lz0/n;->K()I

    .line 584
    .line 585
    .line 586
    move-result v8

    .line 587
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 588
    .line 589
    .line 590
    move-result-object v10

    .line 591
    invoke-static {v1, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 592
    .line 593
    .line 594
    move-result-object v1

    .line 595
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 596
    .line 597
    .line 598
    iget-boolean v14, v0, Lz0/q;->S:Z

    .line 599
    .line 600
    if-eqz v14, :cond_1e

    .line 601
    .line 602
    invoke-virtual {v0, v6}, Lz0/q;->H(Loi/a;)V

    .line 603
    .line 604
    .line 605
    goto :goto_13

    .line 606
    :cond_1e
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 607
    .line 608
    .line 609
    :goto_13
    invoke-static {v9, v7, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 610
    .line 611
    .line 612
    invoke-static {v10, v3, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 613
    .line 614
    .line 615
    iget-boolean v9, v0, Lz0/q;->S:Z

    .line 616
    .line 617
    if-nez v9, :cond_1f

    .line 618
    .line 619
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    move-result-object v9

    .line 623
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 624
    .line 625
    .line 626
    move-result-object v10

    .line 627
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 628
    .line 629
    .line 630
    move-result v9

    .line 631
    if-nez v9, :cond_20

    .line 632
    .line 633
    :cond_1f
    invoke-static {v8, v0, v8, v5}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 634
    .line 635
    .line 636
    :cond_20
    invoke-static {v1, v4, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 637
    .line 638
    .line 639
    const/16 v19, 0x3

    .line 640
    .line 641
    shr-int/lit8 v1, v16, 0x3

    .line 642
    .line 643
    and-int/lit8 v1, v1, 0xe

    .line 644
    .line 645
    shr-int/lit8 v8, v16, 0x9

    .line 646
    .line 647
    and-int/lit8 v8, v8, 0x70

    .line 648
    .line 649
    or-int/2addr v8, v1

    .line 650
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 651
    .line 652
    .line 653
    move-result-object v8

    .line 654
    invoke-virtual {v11, v15, v0, v8}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    const/4 v8, 0x1

    .line 658
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 659
    .line 660
    .line 661
    sget-object v8, Lw0/s4;->TRACK:Lw0/s4;

    .line 662
    .line 663
    invoke-static {v13, v8}, Lm1/D;->b(LO0/i;Ljava/lang/Object;)LO0/i;

    .line 664
    .line 665
    .line 666
    move-result-object v8

    .line 667
    const/4 v9, 0x0

    .line 668
    invoke-static {v2, v9}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 669
    .line 670
    .line 671
    move-result-object v2

    .line 672
    invoke-interface {v0}, Lz0/n;->K()I

    .line 673
    .line 674
    .line 675
    move-result v9

    .line 676
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 677
    .line 678
    .line 679
    move-result-object v10

    .line 680
    invoke-static {v8, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 681
    .line 682
    .line 683
    move-result-object v8

    .line 684
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 685
    .line 686
    .line 687
    iget-boolean v13, v0, Lz0/q;->S:Z

    .line 688
    .line 689
    if-eqz v13, :cond_21

    .line 690
    .line 691
    invoke-virtual {v0, v6}, Lz0/q;->H(Loi/a;)V

    .line 692
    .line 693
    .line 694
    goto :goto_14

    .line 695
    :cond_21
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 696
    .line 697
    .line 698
    :goto_14
    invoke-static {v2, v7, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 699
    .line 700
    .line 701
    invoke-static {v10, v3, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 702
    .line 703
    .line 704
    iget-boolean v2, v0, Lz0/q;->S:Z

    .line 705
    .line 706
    if-nez v2, :cond_22

    .line 707
    .line 708
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    move-result-object v2

    .line 712
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 713
    .line 714
    .line 715
    move-result-object v3

    .line 716
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 717
    .line 718
    .line 719
    move-result v2

    .line 720
    if-nez v2, :cond_23

    .line 721
    .line 722
    :cond_22
    invoke-static {v9, v0, v9, v5}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 723
    .line 724
    .line 725
    :cond_23
    invoke-static {v8, v4, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 726
    .line 727
    .line 728
    shr-int/lit8 v2, v16, 0xc

    .line 729
    .line 730
    and-int/lit8 v2, v2, 0x70

    .line 731
    .line 732
    or-int/2addr v1, v2

    .line 733
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 734
    .line 735
    .line 736
    move-result-object v1

    .line 737
    invoke-virtual {v12, v15, v0, v1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 738
    .line 739
    .line 740
    const/4 v8, 0x1

    .line 741
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 742
    .line 743
    .line 744
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 745
    .line 746
    .line 747
    goto :goto_15

    .line 748
    :cond_24
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 749
    .line 750
    const-string v1, "steps should be >= 0"

    .line 751
    .line 752
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 753
    .line 754
    .line 755
    throw v0

    .line 756
    :cond_25
    move-object v15, v3

    .line 757
    move-object v0, v8

    .line 758
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 759
    .line 760
    .line 761
    :goto_15
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 762
    .line 763
    .line 764
    move-result-object v8

    .line 765
    if-eqz v8, :cond_26

    .line 766
    .line 767
    new-instance v0, Lw0/C4;

    .line 768
    .line 769
    move-object/from16 v1, p0

    .line 770
    .line 771
    move/from16 v3, p2

    .line 772
    .line 773
    move-object/from16 v4, p3

    .line 774
    .line 775
    move/from16 v7, p7

    .line 776
    .line 777
    move-object v5, v11

    .line 778
    move-object v6, v12

    .line 779
    move-object v2, v15

    .line 780
    invoke-direct/range {v0 .. v7}, Lw0/C4;-><init>(LO0/i;Lw0/M4;ZLQ/k;LH0/h;LH0/h;I)V

    .line 781
    .line 782
    .line 783
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 784
    .line 785
    :cond_26
    return-void
.end method

.method public static final e(F[FFF)F
    .locals 7

    .line 1
    array-length v0, p1

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    aget v0, p1, v0

    .line 8
    .line 9
    array-length v1, p1

    .line 10
    const/4 v2, 0x1

    .line 11
    sub-int/2addr v1, v2

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-static {p2, p3, v0}, LO1/q;->m(FFF)F

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    sub-float/2addr v3, p0

    .line 24
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-gt v2, v1, :cond_3

    .line 29
    .line 30
    :goto_0
    aget v4, p1, v2

    .line 31
    .line 32
    invoke-static {p2, p3, v4}, LO1/q;->m(FFF)F

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    sub-float/2addr v5, p0

    .line 37
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    invoke-static {v3, v5}, Ljava/lang/Float;->compare(FF)I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-lez v6, :cond_2

    .line 46
    .line 47
    move v0, v4

    .line 48
    move v3, v5

    .line 49
    :cond_2
    if-eq v2, v1, :cond_3

    .line 50
    .line 51
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    :goto_1
    if-eqz p1, :cond_4

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    invoke-static {p2, p3, p0}, LO1/q;->m(FFF)F

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    :cond_4
    return p0
.end method
